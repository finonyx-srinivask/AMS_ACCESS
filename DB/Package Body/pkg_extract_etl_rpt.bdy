CREATE OR REPLACE PACKAGE BODY PKG_EXTRACT_ETL_RPT IS

  FUNCTION FN_GET_AVLBAL(P_ACC_NO IN VARCHAR2, P_BRANCH IN VARCHAR2)
    RETURN NUMBER AS
    L_AVL_BAL NUMBER;
  BEGIN
    L_AVL_BAL := CASAPKS.FN_POPULATE_NET_BALANCE@FCUBS(P_ACC_NO, P_BRANCH);
    RETURN L_AVL_BAL;
  EXCEPTION
    WHEN OTHERS THEN
      RETURN 0;
  END FN_GET_AVLBAL;

  FUNCTION FN_GET_CURBAL(P_ACC_NO IN VARCHAR2, P_BRANCH IN VARCHAR2)
    RETURN NUMBER AS
    L_CUR_BAL NUMBER;
  BEGIN
    SELECT ACY_CURR_BALANCE
      INTO L_CUR_BAL
      FROM STTM_CUST_ACCOUNT@FCUBS
     WHERE BRANCH_CODE = P_BRANCH
       AND CUST_AC_NO = P_ACC_NO;
    RETURN L_CUR_BAL;
  EXCEPTION
    WHEN OTHERS THEN
      RETURN 0;
  END FN_GET_CURBAL;

  FUNCTION FN_GET_NARRATIVE(P_MODULE           IN VARCHAR2,
                            P_TRN_REF_NO       IN VARCHAR2,
                            P_AC_ENT_SR_NO     IN VARCHAR2,
                            P_EVENT_SR_NO      IN VARCHAR2,
                            P_TRN_CODE         IN VARCHAR2,
                            P_RELATED_ACCOUNT  IN VARCHAR2,
                            P_AC_NO            IN VARCHAR2,
                            P_BRN              IN VARCHAR2,
                            P_AC_CCY           IN VARCHAR2,
                            P_AMOUNT_TAG       IN VARCHAR2,
                            P_EVENT            IN VARCHAR2,
                            P_INSTRUMENT       IN VARCHAR2,
                            P_RELATED_CUSTOMER IN VARCHAR2,
                            P_VALUE_DATE       IN VARCHAR2,
                            P_TRN_DATE         IN VARCHAR2,
                            P_RELATED_REF      IN VARCHAR2) RETURN VARCHAR2 AS
    L_NARRATIVE VARCHAR2(4000);
  BEGIN
    SELECT WEBSERVE.FN_GET_DESC@FCUBS(P_MODULE,
                                       P_TRN_REF_NO,
                                       P_AC_ENT_SR_NO,
                                       P_EVENT_SR_NO,
                                       P_TRN_CODE,
                                       P_RELATED_ACCOUNT,
                                       P_AC_NO,
                                       P_BRN,
                                       P_AC_CCY,
                                       P_AMOUNT_TAG,
                                       P_EVENT,
                                       P_INSTRUMENT,
                                       P_RELATED_CUSTOMER,
                                       P_VALUE_DATE,
                                       P_TRN_DATE,
                                       P_RELATED_REF)
      INTO L_NARRATIVE
      FROM DUAL;
    RETURN SUBSTR(L_NARRATIVE, 1, 42);
  EXCEPTION
    WHEN NO_DATA_FOUND THEN
      RETURN '';
  END;

  PROCEDURE PR_DAILY_LOG_ETL_BRANCH(P_BRN VARCHAR2) IS
    TYPE TY_AC_DAILYLOG IS RECORD(
      MODULE            ACTBS_DAILY_LOG.MODULE%TYPE,
      TRN_REF_NO        ACTBS_DAILY_LOG.TRN_REF_NO%TYPE,
      AC_ENTRY_SR_NO    ACTBS_DAILY_LOG.AC_ENTRY_SR_NO%TYPE,
      EVENT_SR_NO       ACTBS_DAILY_LOG.EVENT_SR_NO%TYPE,
      RELATED_ACCOUNT   ACTBS_DAILY_LOG.RELATED_ACCOUNT%TYPE,
      RELATED_CUSTOMER  ACTBS_DAILY_LOG.RELATED_CUSTOMER%TYPE,
      AC_BRANCH         ACTBS_DAILY_LOG.AC_BRANCH%TYPE,
      ACCOUNT_NO        ACTBS_DAILY_LOG.AC_NO%TYPE,
      DR_CR             ACTBS_DAILY_LOG.DRCR_IND%TYPE,
      TRN_BRN           STTMS_CUST_ACCOUNT.BRANCH_CODE%TYPE,
      TRN_CCY           ACTBS_DAILY_LOG.AC_CCY%TYPE,
      TRN_AMT           ACTBS_DAILY_LOG.LCY_AMOUNT%TYPE,
      TRN_CODE          ACTBS_DAILY_LOG.TRN_CODE%TYPE,
      AMOUNT_TAG        ACTBS_DAILY_LOG.AMOUNT_TAG%TYPE,
      RELATED_REFERENCE ACTBS_DAILY_LOG.RELATED_REFERENCE%TYPE,
      EVENT             ACTBS_DAILY_LOG.EVENT%TYPE,
      INSTRUMENT        ACTBS_DAILY_LOG.INSTRUMENT_CODE%TYPE,
      TRN_DATE          ACTBS_DAILY_LOG.TRN_DT%TYPE,
      VALUE_DATE        ACTBS_DAILY_LOG.VALUE_DT%TYPE,
      AVL_BAL           STTMS_CUST_ACCOUNT.ACY_AVL_BAL%TYPE,
      LED_BAL           STTMS_CUST_ACCOUNT.ACY_AVL_BAL%TYPE,
      NARRATIVE         VARCHAR2(4000),
      FLEX_TIME         ACTBS_DAILY_LOG.STMT_DT%TYPE);
  
    TYPE TBL_TY_AC_DAILYLOG IS TABLE OF TY_AC_DAILYLOG;
    L_DAILY_LOG           TBL_TY_AC_DAILYLOG;
    L_LAST_AC_ENTRY_SR_NO NUMBER := 0;
    L_MIN_AC_ENTRY_SR_NO  NUMBER := 0;
    CURSOR C1 IS
      SELECT MODULE,
             TRN_REF_NO,
             AC_ENTRY_SR_NO,
             EVENT_SR_NO,
             RELATED_ACCOUNT,
             RELATED_CUSTOMER,
             AC_BRANCH,
             AC_NO AS ACCOUNT_NO,
             DRCR_IND AS DR_CR,
             SUBSTR(TRN_REF_NO, 1, 3) AS TRN_BRN,
             AC_CCY AS TRN_CCY,
             CASE AC_CCY
               WHEN 'NGN' THEN
                LCY_AMOUNT
               ELSE
                FCY_AMOUNT
             END AS TRN_AMT,
             TRN_CODE,
             AMOUNT_TAG,
             RELATED_REFERENCE AS RELATED_REFERENCE,
             EVENT AS EVENT,
             INSTRUMENT_CODE AS INSTRUMENT,
             TRN_DT AS TRN_DATE,
             VALUE_DT AS VALUE_DATE,
             AVL_BAL,
             LED_BAL,
             NARRATIVE,
             STMT_DT
        FROM (SELECT MODULE,
                     TRN_REF_NO,
                     AC_ENTRY_SR_NO,
                     EVENT_SR_NO,
                     RELATED_ACCOUNT,
                     RELATED_CUSTOMER,
                     AC_BRANCH,
                     AC_NO,
                     DRCR_IND,
                     AC_CCY,
                     LCY_AMOUNT,
                     FCY_AMOUNT,
                     TRN_CODE,
                     AMOUNT_TAG,
                     RELATED_REFERENCE,
                     EVENT,
                     INSTRUMENT_CODE,
                     TRN_DT,
                     VALUE_DT,
                     PKG_EXTRACT_ETL_RPT.FN_GET_AVLBAL(AC_NO, AC_BRANCH) AVL_BAL,
                     PKG_EXTRACT_ETL_RPT.FN_GET_CURBAL(AC_NO, AC_BRANCH) LED_BAL,
                     PKG_EXTRACT_ETL_RPT.FN_GET_NARRATIVE(MODULE,
                                                         TRN_REF_NO,
                                                         AC_ENTRY_SR_NO,
                                                         EVENT_SR_NO,
                                                         TRN_CODE,
                                                         RELATED_ACCOUNT,
                                                         AC_NO,
                                                         AC_BRANCH,
                                                         AC_CCY,
                                                         AMOUNT_TAG,
                                                         EVENT,
                                                         INSTRUMENT_CODE,
                                                         RELATED_CUSTOMER,
                                                         VALUE_DT,
                                                         TRN_DT,
                                                         RELATED_REFERENCE) AS NARRATIVE,
                     STMT_DT
                FROM ACTBS_DAILY_LOG@FCUBS A
               WHERE AC_BRANCH = P_BRN
                 AND AC_ENTRY_SR_NO > L_LAST_AC_ENTRY_SR_NO
                 AND AUTH_STAT = 'A'
                 AND CUST_GL = 'A'
                 AND NOT EXISTS (SELECT TRN_CODE
                        FROM TB_RESTR_TRN_CODE TC
                       WHERE TC.TRN_CODE = A.TRN_CODE)
                 AND EVENT <> 'REVL'
                 AND NOT EXISTS
               (SELECT AC_ENTRY_SR_NO
                        FROM TB_TXN_ETL B
                       WHERE B.AC_ENTRY_SR_NO = A.AC_ENTRY_SR_NO)
                       AND USER_ID != 'DYMIGRATION')
       WHERE ROWNUM <= 10000;
    DML_ERRORS EXCEPTION;
    PRAGMA EXCEPTION_INIT(DML_ERRORS, -24381);
    L_ERRORS      NUMBER;
    L_ERRNO       NUMBER;
    L_MSG         VARCHAR2(4000);
    L_JOB_LOG_SEQ NUMBER;
    L_REC_CNT     NUMBER := 0;
  
  BEGIN
    L_JOB_LOG_SEQ := SQ_RECORD_ID.NEXTVAL;
    INSERT INTO TB_JOB_RUN_LOG
      (JOB_ID, JOB_NAME, START_TIME)
    VALUES
      (L_JOB_LOG_SEQ, 'ETL BATCH ' || P_BRN, SYSDATE);
    COMMIT;
  
    SELECT NVL(LAST_AC_ENTRY_SR_NO, 0), NVL(MIN_AC_ENTRY_SR_NO, 0)
      INTO L_LAST_AC_ENTRY_SR_NO, L_MIN_AC_ENTRY_SR_NO
      FROM TB_PR_TXN_ALERTS;
  
    OPEN C1;
    LOOP
      FETCH C1 BULK COLLECT
        INTO L_DAILY_LOG LIMIT 500;
      EXIT WHEN L_DAILY_LOG.COUNT = 0;
      L_REC_CNT := L_REC_CNT + L_DAILY_LOG.COUNT;
      IF L_DAILY_LOG.COUNT > 0 THEN
        BEGIN
          FORALL I IN L_DAILY_LOG.FIRST .. L_DAILY_LOG.LAST SAVE EXCEPTIONS
            INSERT INTO TB_TXN_ETL
              (JOB_ID,
               MODULE,
               TRN_REF_NO,
               AC_ENTRY_SR_NO,
               EVENT_SR_NO,
               RELATED_ACCOUNT,
               RELATED_CUSTOMER,
               AC_BRANCH,
               AC_NO,
               DR_CR,
               TRN_BRN,
               TRN_CCY,
               TRN_AMT,
               TRN_CODE,
               AMOUNT_TAG,
               RELATED_REFERENCE,
               EVENT,
               INSTRUMENT,
               TRN_DATE,
               VALUE_DATE,
               AVAIL_BAL,
               LEDGER_BAL,
               NARRATIVE,
               FLEX_TIME)
            VALUES
              (10, --SQ_JOB_ID.NEXTVAL,
               L_DAILY_LOG(I).MODULE,
               L_DAILY_LOG(I).TRN_REF_NO,
               L_DAILY_LOG(I).AC_ENTRY_SR_NO,
               L_DAILY_LOG(I).EVENT_SR_NO,
               L_DAILY_LOG(I).RELATED_ACCOUNT,
               L_DAILY_LOG(I).RELATED_CUSTOMER,
               L_DAILY_LOG(I).AC_BRANCH,
               L_DAILY_LOG(I).ACCOUNT_NO,
               L_DAILY_LOG(I).DR_CR,
               L_DAILY_LOG(I).TRN_BRN,
               L_DAILY_LOG(I).TRN_CCY,
               L_DAILY_LOG(I).TRN_AMT,
               L_DAILY_LOG(I).TRN_CODE,
               L_DAILY_LOG(I).AMOUNT_TAG,
               L_DAILY_LOG(I).RELATED_REFERENCE,
               L_DAILY_LOG(I).EVENT,
               L_DAILY_LOG(I).INSTRUMENT,
               L_DAILY_LOG(I).TRN_DATE,
               L_DAILY_LOG(I).VALUE_DATE,
               L_DAILY_LOG(I).AVL_BAL,
               L_DAILY_LOG(I).LED_BAL,
               L_DAILY_LOG(I).NARRATIVE,
               L_DAILY_LOG(I).FLEX_TIME);
          COMMIT;
        EXCEPTION
          WHEN DML_ERRORS THEN
            L_ERRORS := SQL%BULK_EXCEPTIONS.COUNT;
            FOR I IN 1 .. L_ERRORS LOOP
              L_ERRNO := SQL%BULK_EXCEPTIONS(I).ERROR_CODE;
              L_MSG   := SQLERRM(-L_ERRNO);
            
              INSERT INTO TB_EXCEPTION_LOG A
              VALUES
                (L_ERRNO,
                 'ETL Batch ' || P_BRN,
                 L_MSG,
                 L_DAILY_LOG(I).AC_ENTRY_SR_NO,
                 SYSDATE);
            END LOOP;
            COMMIT;
          WHEN OTHERS THEN
            L_MSG := SQLERRM;
            INSERT INTO TB_EXCEPTION_LOG A
            VALUES
              (P_BRN, 'ETL Batch ' || P_BRN, L_MSG, 'When Others', SYSDATE);
            COMMIT;
        END;
      END IF;
    END LOOP;
    CLOSE C1;
    UPDATE TB_JOB_RUN_LOG
       SET END_TIME = SYSDATE, NO_OF_RECORDS = L_REC_CNT
     WHERE JOB_ID = L_JOB_LOG_SEQ;
    COMMIT;
  EXCEPTION
    WHEN OTHERS THEN
      L_MSG := SQLERRM;
      INSERT INTO TB_EXCEPTION_LOG A
      VALUES
        (P_BRN,
         'ETL Batch ' || P_BRN,
         L_MSG,
         'When Others outside',
         SYSDATE);
      COMMIT;
  END;

  PROCEDURE PR_DAILY_LOG_ETL_SERIES(P_SERIES IN VARCHAR2) IS
    L_MSG VARCHAR2(2000);
  BEGIN
    FOR X IN (SELECT BRANCH_CODE
                FROM STTMS_BRANCH@FCUBS
               WHERE BRANCH_CODE LIKE P_SERIES || '%') LOOP
      PKG_EXTRACT_ETL_RPT.PR_DAILY_LOG_ETL_BRANCH(X.BRANCH_CODE);
    END LOOP;
  EXCEPTION
    WHEN OTHERS THEN
      L_MSG := SQLERRM;
      INSERT INTO TB_EXCEPTION_LOG A
      VALUES
        (P_SERIES,
         'ETL Batch ' || P_SERIES,
         L_MSG,
         'When Others Series',
         SYSDATE);
      COMMIT;
  END;

  PROCEDURE PR_DAILY_LOG_ETL IS
    L_CNT    NUMBER;
    L_JOB_ID NUMBER;
    L_JOB    VARCHAR2(4000);
  BEGIN
    FOR I IN 0 .. 9 LOOP
    
      BEGIN
        SELECT COUNT(1)
          INTO L_CNT
          FROM USER_JOBS
         WHERE TRIM(WHAT) = TRIM('BEGIN PKG_EXTRACT_ETL_RPT.PR_DAILY_LOG_ETL_SERIES(''' || I ||
                                 '''); END;');
        IF L_CNT = 0 THEN
        
          L_JOB := 'BEGIN PKG_EXTRACT_ETL_RPT.PR_DAILY_LOG_ETL_SERIES(''' || I ||
                   '''); END;';
          DBMS_JOB.SUBMIT(L_JOB_ID, L_JOB);
          COMMIT;
        END IF;
      END;
    
    END LOOP;
  END;

END;
/

