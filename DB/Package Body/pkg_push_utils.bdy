CREATE OR REPLACE PACKAGE BODY PKG_PUSH_UTILS IS
  PROCEDURE PR_REGISTER_DEVICE(P_CUSTOMER_NO       IN STTMS_CUSTOMER.CUSTOMER_NO%TYPE,
                               P_DEVICE_ID         VARCHAR2,
                               P_REGISTRATION_TIME VARCHAR2,
                               P_RESPONSE          OUT VARCHAR2) IS
    TYPE TY_TB_SMS_PARAM IS TABLE OF TB_PARAM.PARAM_VALUE%TYPE INDEX BY TB_PARAM.PARAM_NAME%TYPE;
    L_SMS_PARAM TY_TB_SMS_PARAM;

    TYPE TY_CUST_DTLS IS RECORD(
      CUSTOMER_NUMBER    TB_CUSTOMER_DETAILS.CUSTOMER_NUMBER%TYPE,
      CUSTOMER_FULL_NAME TB_CUSTOMER_DETAILS.CUSTOMER_FULL_NAME%TYPE,
      CUSTOMER_TYPE      TB_CUSTOMER_DETAILS.CUSTOMER_TYPE%TYPE,
      DATE_OF_BIRTH      TB_CUSTOMER_DETAILS.DATE_OF_BIRTH%TYPE,
      BRANCH_CODE        TB_CUSTOMER_DETAILS.BRANCH_CODE%TYPE,
      ACCOUNT_CLASS      TB_CUSTOMER_DETAILS.ACCOUNT_CLASS%TYPE,
      ACCOUNT_CURRENCY   TB_CUSTOMER_DETAILS.ACCOUNT_CURRENCY%TYPE,
      ACCOUNT_NUMBER     TB_CUSTOMER_DETAILS.ACCOUNT_NUMBER%TYPE,
      MASKED_ACC_NO      TB_CUSTOMER_DETAILS.MASKED_ACC_NO%TYPE,
      ACC_OPEN_DATE      TB_CUSTOMER_DETAILS.ACC_OPEN_DATE%TYPE,
      ACC_TYPE           TB_CUSTOMER_DETAILS.ACC_TYPE%TYPE);
    TYPE TY_TBL_CUST_DTLS IS TABLE OF TY_CUST_DTLS;
    T TY_TBL_CUST_DTLS;

    L_MSG VARCHAR2(1000);

  BEGIN

    FOR X IN (SELECT PARAM_NAME, PARAM_VALUE
                FROM TB_PARAM
               WHERE PARAM_NAME IN ('ALERT_ENABLED',
                                    'LANG_CODE',
                                    'CUSTOMER_CATEGORY',
                                    'PUSH_CR',
                                    'PUSH_CR_LIMIT',
                                    'PUSH_DR',
                                    'PUSH_DR_LIMIT',
                                    --'PUSH_OTHER',
                                    'PUSH_ACC_MASK',
                                    'CHARGE_CLASS',
                                    'PUSH_SHOW_BALANCE',
                                    'SHOW_MONTHLY_BALANCE_PUSH',
                                    'SHOW_WEEKLY_BALANCE_PUSH',
                                    'PUSH_ENABLED')
                 AND AUTH_STAT = 'A'
                 AND RECORD_STAT = 'O') LOOP
      BEGIN
        L_SMS_PARAM(X.PARAM_NAME) := X.PARAM_VALUE;
      EXCEPTION
        WHEN OTHERS THEN
          L_SMS_PARAM(X.PARAM_NAME) := '';
          P_RESPONSE := 'FAILED';
      END;
    END LOOP;

    SELECT DISTINCT CUSTOMER_NUMBER,
                    CUSTOMER_FULL_NAME,
                    CUSTOMER_TYPE,
                    DATE_OF_BIRTH,
                    BRANCH_CODE,
                    ACCOUNT_CLASS,
                    ACCOUNT_CURRENCY,
                    ACCOUNT_NUMBER,
                    MASKED_ACC_NO,
                    ACC_OPEN_DATE,
                    ACC_TYPE
      BULK COLLECT
      INTO T
      FROM TB_CUSTOMER_DETAILS
     WHERE CUSTOMER_NUMBER = P_CUSTOMER_NO
       AND AUTH_STAT = 'A'
       AND RECORD_STAT = 'O';
    IF T.COUNT > 0 THEN
      FOR I IN T.FIRST .. T.LAST LOOP
        BEGIN
          INSERT INTO TB_CUSTOMER_DETAILS_PUSH
            (ID,
             CUSTOMER_NUMBER,
             CUSTOMER_FULL_NAME,
             CUSTOMER_TYPE,
             CUSTOMER_CATEGORY,
             DATE_OF_BIRTH,
             BRANCH_CODE,
             ACCOUNT_CLASS,
             ACCOUNT_CURRENCY,
             ACCOUNT_NUMBER,
             MASKED_ACC_NO,
             ACC_OPEN_DATE,
             ACC_TYPE,
             LANG_CODE,
             CHARGE_CLASS,
             STAFF,
             AUTH_STAT,
             ONCE_AUTH,
             RECORD_STAT,
             VERSION_NO,
             MOD_NO,
             MAKER_ID,
             MAKER_DT_STAMP,
             CHECKER_ID,
             CHECKER_DT_STAMP,
             ALERT_ENABLED,
             PUSH_SHOW_BALANCE,
             PUSH_CR,
             PUSH_CR_LIMIT,
             PUSH_DR,
             PUSH_DR_LIMIT,
             --PUSH_OTHER,
             PUSH_ACC_MASK,
             SHOW_MONTHLY_BALANCE_PUSH,
             SHOW_WEEKLY_BALANCE_PUSH,
             PUSH_ENABLED,
             DEVICE_ID,
             REG_TIME)
          VALUES
            (SQ_PROFILE_ID_PUSH.NEXTVAL,
             T(I).CUSTOMER_NUMBER,
             T(I).CUSTOMER_FULL_NAME,
             T(I).CUSTOMER_TYPE,
             L_SMS_PARAM('CUSTOMER_CATEGORY'),
             T(I).DATE_OF_BIRTH,
             T(I).BRANCH_CODE,
             T(I).ACCOUNT_CLASS,
             T(I).ACCOUNT_CURRENCY,
             T(I).ACCOUNT_NUMBER,
             T(I).MASKED_ACC_NO,
             T(I).ACC_OPEN_DATE,
             T(I).ACC_TYPE,
             L_SMS_PARAM('LANG_CODE'),
             L_SMS_PARAM('CHARGE_CLASS'),
             'N',
             'A',
             'Y',
             'O',
             1,
             1,
             'SYSTEM',
             SYSDATE,
             'SYSTEM',
             SYSDATE,
             L_SMS_PARAM('ALERT_ENABLED'),
             L_SMS_PARAM('PUSH_SHOW_BALANCE'),
             L_SMS_PARAM('PUSH_CR'),
             L_SMS_PARAM('PUSH_CR_LIMIT'),
             L_SMS_PARAM('PUSH_DR'),
             L_SMS_PARAM('PUSH_DR_LIMIT'),
             --L_SMS_PARAM('PUSH_OTHER'),
             L_SMS_PARAM('PUSH_ACC_MASK'),
             L_SMS_PARAM('SHOW_MONTHLY_BALANCE_PUSH'),
             L_SMS_PARAM('SHOW_WEEKLY_BALANCE_PUSH'),
             L_SMS_PARAM('PUSH_ENABLED'),
             P_DEVICE_ID,
             TO_DATE(P_REGISTRATION_TIME, 'DD-MM-YYYY HH24:MI'));
          COMMIT;
          P_RESPONSE := 'SUCCESS';
        EXCEPTION
          WHEN DUP_VAL_ON_INDEX THEN
            UPDATE TB_CUSTOMER_DETAILS_PUSH
               SET DEVICE_ID        = P_DEVICE_ID,
                   CHECKER_DT_STAMP = SYSDATE,
                   REG_TIME         = TO_DATE(P_REGISTRATION_TIME,
                                              'DD-MM-YYYY HH24:MI')
             WHERE CUSTOMER_NUMBER = P_CUSTOMER_NO;
            COMMIT;
            P_RESPONSE := 'SUCCESS';
          WHEN OTHERS THEN
            L_MSG := SQLERRM;
            INSERT INTO TB_EXCEPTION_LOG_PUSH
              (ACC_SR_NO, DEVICE_ID, ERR_OBJ, MSG)
            VALUES
              (P_CUSTOMER_NO,
               P_DEVICE_ID,
               'PR_REGISTER_DEVICE WOT ',
               L_MSG);
            COMMIT;
            P_RESPONSE := 'FAILED';
        END;
      END LOOP;
    END IF;
  EXCEPTION
    WHEN OTHERS THEN
      L_MSG := SQLERRM;
      INSERT INTO TB_EXCEPTION_LOG_PUSH
        (ACC_SR_NO, DEVICE_ID, ERR_OBJ, MSG)
      VALUES
        (P_CUSTOMER_NO, P_DEVICE_ID, 'PR_REGISTER_DEVICE WOT FINAL', L_MSG);
      COMMIT;
      P_RESPONSE := 'FAILED';
  END;
  FUNCTION FN_POPULATE_PUSH_MSG(P_AC_NO             IN VARCHAR2,
                                P_TRN_BRN           IN VARCHAR2,
                                P_CCY               IN VARCHAR2,
                                P_TRN_AMT           IN NUMBER,
                                P_DR_CR             IN VARCHAR2,
                                P_TRN_REF_NO        IN VARCHAR2,
                                P_EVENT             IN VARCHAR2,
                                P_TXN_TIME          IN DATE,
                                P_VALUE_DATE        IN DATE,
                                P_CUST_NAME         IN VARCHAR2,
                                P_CHQ               IN VARCHAR2,
                                P_NARRATIVE         IN VARCHAR2,
                                P_AVL_BAL           IN NUMBER,
                                P_TOT_BAL           IN NUMBER,
                                P_LANG_CODE         IN VARCHAR2,
                                P_SHOWBAL           IN VARCHAR2,
                                P_CUSTOMER_CATEGORY IN VARCHAR2,
                                P_PUSH_ACC_MASK     IN VARCHAR2,
                                P_MASKED_AC_NO      IN VARCHAR2)
    RETURN VARCHAR2 IS
    L_PUSH_MSG    TB_MESSAGE_MAINT.PUSH_MESSAGE%TYPE;
    L_PUSH_HEADER TB_MESSAGE_MAINT.PUSH_HEADER%TYPE;
    L_BRANCH_NAME STTMS_BRANCH.BRANCH_NAME%TYPE;
    L_DRCR        VARCHAR2(10);
    L_MSG         VARCHAR2(500);

  BEGIN

    SELECT CASE
             WHEN P_DR_CR = 'D' AND P_EVENT <> 'REVR' THEN
              'Debit'
             WHEN P_DR_CR = 'D' AND P_EVENT = 'REVR' THEN
              'Credit'
             WHEN P_DR_CR = 'C' AND P_EVENT <> 'REVR' THEN
              'Credit'
             WHEN P_DR_CR = 'C' AND P_EVENT = 'REVR' THEN
              'Debit'
             ELSE
              ''
           END
      INTO L_DRCR
      FROM DUAL;

    BEGIN
      SELECT PUSH_HEADER, PUSH_MESSAGE
        INTO L_PUSH_HEADER, L_PUSH_MSG
        FROM TB_MESSAGE_MAINT
       WHERE TBL_ID = 'DLYLOG'
         AND OPERATION = 'TRANSACTIONAL'
         AND LANG_CODE = NVL(P_LANG_CODE, 'ENG')
         AND AUTH_STAT = 'A'
         AND RECORD_STAT = 'O'
         AND SHOW_BALANCE = NVL(P_SHOWBAL, 'Y')
         AND CUSTOMER_CATEGORY = NVL(P_CUSTOMER_CATEGORY, 'OTHER');
      EXCEPTION
      WHEN OTHERS THEN
        L_MSG := SQLERRM;
        INSERT INTO TB_EXCEPTION_LOG_PUSH A
          (ACC_SR_NO, DEVICE_ID, ERR_OBJ, MSG)
        VALUES
          (1,
           '',
           'PKG_PUSH_UTILS',
           'Push Message Pickup ' || L_MSG);
    END;

    L_PUSH_MSG := REPLACE(L_PUSH_MSG,
                          '^AMT^',
                          TRIM(TO_CHAR(ABS(P_TRN_AMT),
                                       '999,999,999,999,999.00'))); --Transaction Amount
    L_PUSH_MSG := REPLACE(L_PUSH_MSG,
                          '^ACC^',
                          CASE
                            WHEN P_PUSH_ACC_MASK = 'Y' THEN
                             P_MASKED_AC_NO
                            ELSE
                             P_AC_NO
                          END);

    L_PUSH_MSG := REPLACE(L_PUSH_MSG,
                          '^DTT^',
                          TO_CHAR(P_TXN_TIME, 'DD/MM/YYYY @HH24:MI:SS')); --Timestamp
    L_PUSH_MSG := REPLACE(L_PUSH_MSG, '^DC^', L_DRCR); --Debit Credit
    L_PUSH_MSG := REPLACE(L_PUSH_MSG, '^DCI^', P_DR_CR || 'r'); --Debit Credit Indicator
    L_PUSH_MSG := REPLACE(L_PUSH_MSG, '^CCY^', P_CCY);
    L_PUSH_MSG := REPLACE(L_PUSH_MSG, '^NAM^', P_CUST_NAME);

    IF INSTR(L_PUSH_MSG, '^BRN^', 0) > 0 THEN
      BEGIN
        SELECT BRANCH_NAME
          INTO L_BRANCH_NAME
          FROM STTMS_BRANCH
         WHERE BRANCH_CODE = P_TRN_BRN;
        L_PUSH_MSG := REPLACE(L_PUSH_MSG, '^BRN^', L_BRANCH_NAME); --Transaction branch
      EXCEPTION
        WHEN OTHERS THEN
        L_MSG := SQLERRM;
        INSERT INTO TB_EXCEPTION_LOG_PUSH A
          (ACC_SR_NO, DEVICE_ID, ERR_OBJ, MSG)
        VALUES
          (2,
           '',
           'PKG_PUSH_UTILS.FN_POPULATE_PUSH_MSG',
           'Selecting Branch ' || L_MSG);
      END;
    END IF;

    L_PUSH_MSG := REPLACE(L_PUSH_MSG, '^CHQ^', P_CHQ); --Instrument Number
    L_PUSH_MSG := REPLACE(L_PUSH_MSG, '^REF^', P_TRN_REF_NO); --Reference Number
    L_PUSH_MSG := REPLACE(L_PUSH_MSG, '^DATE^', P_VALUE_DATE);
    L_PUSH_MSG := REPLACE(L_PUSH_MSG, '^TRN^', P_NARRATIVE); --Transaction Code Description
    L_PUSH_MSG := REPLACE(L_PUSH_MSG,
                          '^AVLBAL^',
                          TRIM(TO_CHAR(P_AVL_BAL, '999,999,999,999,999.00')));
    L_PUSH_MSG := REPLACE(L_PUSH_MSG,
                          '^TOTBAL^',
                          TRIM(TO_CHAR(P_TOT_BAL, '999,999,999,999,999.00')));
    RETURN L_PUSH_MSG;
  EXCEPTION
    WHEN OTHERS THEN
       L_MSG := SQLERRM;
        INSERT INTO TB_EXCEPTION_LOG_PUSH A
          (ACC_SR_NO, DEVICE_ID, ERR_OBJ, MSG)
        VALUES
          (3,
           '',
           'PKG_PUSH_UTILS.FN_POPULATE_PUSH_MSG',
           'WOT' || L_MSG);
  END;

  PROCEDURE PR_POPULATE_PUSH_TXNS(P_JOB_ID VARCHAR2) IS
    TYPE TY_PUSH_TXNS IS RECORD(
      MODULE             TB_TXN_ETL.MODULE%TYPE,
      TRN_REF_NO         TB_TXN_ETL.TRN_REF_NO%TYPE,
      AC_ENTRY_SR_NO     TB_TXN_ETL.AC_ENTRY_SR_NO%TYPE,
      CUSTOMER_NO        TB_CUSTOMER_DETAILS_PUSH.CUSTOMER_NUMBER%TYPE,
      AC_BRANCH          TB_TXN_ETL.AC_BRANCH%TYPE,
      AC_NO              TB_TXN_ETL.AC_NO%TYPE,
      DR_CR              TB_TXN_ETL.DR_CR%TYPE,
      AVAIL_BAL          TB_TXN_ETL.AVAIL_BAL%TYPE,
      LEDGER_BAL         TB_TXN_ETL.LEDGER_BAL%TYPE,
      DEVICE_ID          TB_CUSTOMER_DETAILS_PUSH.DEVICE_ID%TYPE,
      TRN_BRN            TB_TXN_ETL.TRN_BRN%TYPE,
      TRN_CCY            TB_TXN_ETL.TRN_CCY%TYPE,
      TRN_AMT            TB_TXN_ETL.TRN_AMT%TYPE,
      TRN_CODE           TB_TXN_ETL.TRN_CODE%TYPE,
      NARRATIVE          TB_TXN_ETL.NARRATIVE%TYPE,
      INSTRUMENT         TB_TXN_ETL.INSTRUMENT%TYPE,
      TRN_DATE           TB_TXN_ETL.TRN_DATE%TYPE,
      VALUE_DATE         TB_TXN_ETL.VALUE_DATE%TYPE,
      PUSH_SHOW_BALANCE  TB_CUSTOMER_DETAILS_PUSH.PUSH_SHOW_BALANCE%TYPE,
      PUSH_CR            TB_CUSTOMER_DETAILS_PUSH.PUSH_CR%TYPE,
      PUSH_CR_LIMIT      TB_CUSTOMER_DETAILS_PUSH.PUSH_CR_LIMIT%TYPE,
      PUSH_DR            TB_CUSTOMER_DETAILS_PUSH.PUSH_DR%TYPE,
      PUSH_DR_LIMIT      TB_CUSTOMER_DETAILS_PUSH.PUSH_DR_LIMIT%TYPE,
      PUSH_ACC_MASK      TB_CUSTOMER_DETAILS_PUSH.PUSH_ACC_MASK%TYPE,
      PUSH_MSG           TB_TXN_PUSH_ALERT_LOG.PUSH_MSG%TYPE,
      EVENT              TB_TXN_ETL.EVENT%TYPE,
      LANG_CODE          TB_CUSTOMER_DETAILS_PUSH.LANG_CODE%TYPE,
      CUSTOMER_CATEGORY  TB_CUSTOMER_DETAILS_PUSH.CUSTOMER_CATEGORY%TYPE,
      MASKED_ACC_NO      TB_CUSTOMER_DETAILS_PUSH.MASKED_ACC_NO%TYPE,
      CUSTOMER_FULL_NAME TB_CUSTOMER_DETAILS_PUSH.CUSTOMER_FULL_NAME%TYPE,
      FLEX_TIME          TB_TXN_ETL.FLEX_TIME%TYPE);
    TYPE TY_PUSH_TXNS_TBL IS TABLE OF TY_PUSH_TXNS;
    T TY_PUSH_TXNS_TBL;
    DML_ERRORS EXCEPTION;
    PRAGMA EXCEPTION_INIT(DML_ERRORS, -24381);
    L_ERRORS     NUMBER;
    L_ERRNO      NUMBER;
    L_MSG        VARCHAR2(4000);
    L_REC_CNT    NUMBER := 0;
    L_JOB_LOG_ID NUMBER;
    L_FILE_NAME  VARCHAR2(100);
    OUTPUT       UTL_FILE.FILE_TYPE;
    CURSOR C1 IS
      SELECT *
        FROM (SELECT E.MODULE,
                     E.TRN_REF_NO,
                     E.AC_ENTRY_SR_NO,
                     C.CUSTOMER_NUMBER,
                     E.AC_BRANCH,
                     E.AC_NO,
                     E.DR_CR,
                     E.AVAIL_BAL,
                     E.LEDGER_BAL,
                     C.DEVICE_ID,
                     E.TRN_BRN,
                     E.TRN_CCY,
                     E.TRN_AMT,
                     E.TRN_CODE,
                     E.NARRATIVE,
                     E.INSTRUMENT,
                     E.TRN_DATE,
                     E.VALUE_DATE,
                     --job_id, --sequence
                     C.PUSH_SHOW_BALANCE,
                     C.PUSH_CR,
                     C.PUSH_CR_LIMIT,
                     C.PUSH_DR,
                     C.PUSH_DR_LIMIT,
                     C.PUSH_ACC_MASK,
                     PKG_PUSH_UTILS.FN_POPULATE_PUSH_MSG(P_AC_NO             => E.AC_NO,
                                                         P_TRN_BRN           => E.TRN_BRN,
                                                         P_CCY               => E.TRN_CCY,
                                                         P_TRN_AMT           => E.TRN_AMT,
                                                         P_DR_CR             => E.DR_CR,
                                                         P_TRN_REF_NO        => E.TRN_REF_NO,
                                                         P_EVENT             => E.EVENT,
                                                         P_TXN_TIME          => E.FLEX_TIME,
                                                         P_VALUE_DATE        => E.VALUE_DATE,
                                                         P_CUST_NAME         => C.CUSTOMER_FULL_NAME,
                                                         P_CHQ               => E.INSTRUMENT,
                                                         P_NARRATIVE         => E.NARRATIVE,
                                                         P_AVL_BAL           => E.AVAIL_BAL,
                                                         P_TOT_BAL           => E.LEDGER_BAL,
                                                         P_LANG_CODE         => NVL(C.LANG_CODE,
                                                                                    'ENG'),
                                                         P_SHOWBAL           => C.PUSH_SHOW_BALANCE,
                                                         P_CUSTOMER_CATEGORY => C.CUSTOMER_CATEGORY,
                                                         P_PUSH_ACC_MASK     => C.PUSH_ACC_MASK,
                                                         P_MASKED_AC_NO      => C.MASKED_ACC_NO) PUSH_MSG,
                     E.EVENT,
                     C.LANG_CODE,
                     C.CUSTOMER_CATEGORY,
                     C.MASKED_ACC_NO,
                     C.CUSTOMER_FULL_NAME,
                     E.FLEX_TIME
                FROM TB_TXN_ETL E, TB_CUSTOMER_DETAILS_PUSH C
               WHERE IN_DATE = TRUNC(SYSDATE)
                 AND C.ACCOUNT_NUMBER = E.AC_NO
                 AND JOB_ID = P_JOB_ID
                 AND C.AUTH_STAT = 'A'
                 AND C.RECORD_STAT = 'O'
                 AND C.DEVICE_ID IS NOT NULL
                    --AND C.CUSTOMER_CATEGORY != 'HNC'
                 AND C.ALERT_ENABLED = 'Y'
                 AND C.PUSH_ENABLED = 'Y'
                 AND ((E.DR_CR = 'C' AND C.PUSH_CR = 'Y' AND
                     C.PUSH_CR_LIMIT <= ABS(E.TRN_AMT)) OR
                     (E.DR_CR = 'D' AND C.PUSH_DR = 'Y' AND
                     C.PUSH_DR_LIMIT <= ABS(E.TRN_AMT)))
                 AND NOT EXISTS
               (SELECT AC_ENTRY_SR_NO
                        FROM TB_TXN_PUSH_ALERT_LOG T
                       WHERE T.AC_ENTRY_SR_NO = E.AC_ENTRY_SR_NO))
       WHERE ROWNUM <= 50000;

  BEGIN
    L_JOB_LOG_ID := SQ_RECORD_ID_PUSH_LOG.NEXTVAL;
    INSERT INTO TB_JOB_RUN_LOG_PUSH
      (JOB_ID, JOB_NAME, START_TIME, NO_OF_RECORDS)
    VALUES
      (L_JOB_LOG_ID,
       P_JOB_ID || 'PUSH JOB ' || P_JOB_ID,
       SYSDATE,
       L_REC_CNT);
    COMMIT;
    OPEN C1;
    LOOP
      FETCH C1 BULK COLLECT
        INTO T LIMIT 1000;
      EXIT WHEN T.COUNT = 0;
      IF T.COUNT > 0 THEN
        L_REC_CNT := L_REC_CNT + T.COUNT;
        -- Write to File Code Starts Here
        L_FILE_NAME := 'PUSH_' || L_JOB_LOG_ID || '.csv';
        --EXECUTE IMMEDIATE 'alter session set nls_date_format=''YYYY/MM/DD''';
        OUTPUT := UTL_FILE.FOPEN('DATA_PUMP_DIR', L_FILE_NAME, 'w');
        UTL_FILE.PUT_LINE(OUTPUT, 'SERIAL_NO,CUSTOMER_ID,DEVICE_ID,MESSAGE,ALERT_TYPE,TIMESTAMP');
        FOR I IN 1 .. T.COUNT LOOP
          UTL_FILE.PUT_LINE(OUTPUT,
                            T(I).AC_ENTRY_SR_NO || ',' || T(I).CUSTOMER_NO || ',' || T(I)
                            .DEVICE_ID || ',"' ||T(I).PUSH_MSG||'",TXN,' || SYSDATE);
        END LOOP;
        UTL_FILE.FCLOSE(OUTPUT);

        -- Write to File Code Ends Here

        BEGIN
          FORALL I IN 1 .. T.LAST SAVE EXCEPTIONS
            INSERT INTO TB_TXN_PUSH_ALERT_LOG
              (ID,
               MODULE,
               TRN_REF_NO,
               AC_ENTRY_SR_NO,
               CUSTOMER_NO,
               AC_BRANCH,
               AC_NO,
               DR_CR,
               AVAIL_BAL,
               LEDGER_BAL,
               DEVICE_ID,
               TRN_BRN,
               TRN_CCY,
               TRN_AMT,
               TRN_CODE,
               NARRATIVE,
               INSTRUMENT,
               TRN_DATE,
               VALUE_DATE,
               JOB_ID, --sequence
               PUSH_SHOW_BALANCE,
               PUSH_CR,
               PUSH_CR_LIMIT,
               PUSH_DR,
               PUSH_DR_LIMIT,
               PUSH_ACC_MASK,
               PUSH_MSG,
               EVENT,
               LANG_CODE,
               CUSTOMER_CATEGORY,
               MASKED_ACC_NO,
               CUSTOMER_FULL_NAME,
               FLEX_TIME)
            VALUES
              (SQ_RECORD_ID_PUSH_LOG.NEXTVAL,
               T(I).MODULE,
               T(I).TRN_REF_NO,
               T(I).AC_ENTRY_SR_NO,
               T(I).CUSTOMER_NO,
               T(I).AC_BRANCH,
               T(I).AC_NO,
               T(I).DR_CR,
               T(I).AVAIL_BAL,
               T(I).LEDGER_BAL,
               T(I).DEVICE_ID,
               T(I).TRN_BRN,
               T(I).TRN_CCY,
               T(I).TRN_AMT,
               T(I).TRN_CODE,
               T(I).NARRATIVE,
               T(I).INSTRUMENT,
               T(I).TRN_DATE,
               T(I).VALUE_DATE,
               1, --job_id, --sequence
               T(I).PUSH_SHOW_BALANCE,
               T(I).PUSH_CR,
               T(I).PUSH_CR_LIMIT,
               T(I).PUSH_DR,
               T(I).PUSH_DR_LIMIT,
               T(I).PUSH_ACC_MASK,
               T(I).PUSH_MSG,
               T(I).EVENT,
               T(I).LANG_CODE,
               T(I).CUSTOMER_CATEGORY,
               T(I).MASKED_ACC_NO,
               T(I).CUSTOMER_FULL_NAME,
               T(I).FLEX_TIME);
        EXCEPTION
          WHEN DML_ERRORS THEN
            L_ERRORS := SQL%BULK_EXCEPTIONS.COUNT;
            FOR I IN 1 .. L_ERRORS LOOP
              L_ERRNO := SQL%BULK_EXCEPTIONS(I).ERROR_CODE;
              L_MSG   := SQLERRM(-L_ERRNO);

              INSERT INTO TB_EXCEPTION_LOG_PUSH
                (ACC_SR_NO, DEVICE_ID, ERR_OBJ, MSG)
              VALUES
                (T(I).AC_ENTRY_SR_NO,
                 T(I).DEVICE_ID,
                 'PR_POPULATE_PUSH_TXNS DML Error Insert ' || P_JOB_ID,
                 L_MSG);
            END LOOP;
            COMMIT;
          WHEN OTHERS THEN
            L_MSG := SQLERRM;
            INSERT INTO TB_EXCEPTION_LOG_PUSH
              (ACC_SR_NO, DEVICE_ID, ERR_OBJ, MSG)
            VALUES
              (0,
               P_JOB_ID,
               'PR_POPULATE_PUSH_TXNS WOT ' || P_JOB_ID,
               L_MSG);
            COMMIT;
        END;
      END IF;
    END LOOP;
    CLOSE C1;
    UPDATE TB_JOB_RUN_LOG_PUSH
       SET END_TIME = SYSDATE
     WHERE JOB_ID = L_JOB_LOG_ID;
    COMMIT;
  EXCEPTION
    WHEN OTHERS THEN
      L_MSG := SQLERRM;
      INSERT INTO TB_EXCEPTION_LOG_PUSH
        (ACC_SR_NO, DEVICE_ID, ERR_OBJ, MSG)
      VALUES
        (0,
         P_JOB_ID,
         'PR_POPULATE_PUSH_TXNS WOT FINAL ' || P_JOB_ID,
         L_MSG);
      COMMIT;
  END;

  PROCEDURE PR_SUBMIT_PUSH_TXNS IS
    L_JOB    VARCHAR2(1000);
    L_JOB_ID NUMBER;
    L_CNT1   NUMBER := 0;
  BEGIN

    FOR I IN 1 .. 10 LOOP
      BEGIN
        SELECT COUNT(1)
          INTO L_CNT1
          FROM USER_JOBS
         WHERE TRIM(WHAT) = TRIM('BEGIN PKG_PUSH_UTILS.PR_POPULATE_PUSH_TXNS(''' || I ||
                                 '''); END;');
        IF L_CNT1 = 0 THEN

          L_JOB := 'BEGIN PKG_PUSH_UTILS.PR_POPULATE_PUSH_TXNS(''' || I ||
                   '''); END;';
          DBMS_OUTPUT.PUT_LINE(L_JOB);
          DBMS_JOB.SUBMIT(L_JOB_ID, L_JOB);
          COMMIT;
        END IF;
      END;
    END LOOP;
  END;

END;
/

