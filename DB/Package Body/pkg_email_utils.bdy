CREATE OR REPLACE PACKAGE BODY PKG_EMAIL_UTILS IS

  PROCEDURE PR_POPULATE_EMAIL_TXNS(P_JOB_ID NUMBER) IS
    TYPE TY_EMAIL_TXNS IS RECORD(
      MODULE           TB_TXN_ETL.MODULE%TYPE,
      TRN_REF_NO       TB_TXN_ETL.TRN_REF_NO%TYPE,
      AC_ENTRY_SR_NO   TB_TXN_ETL.AC_ENTRY_SR_NO%TYPE,
      RELATED_CUSTOMER TB_TXN_ETL.RELATED_CUSTOMER%TYPE,
      AC_BRANCH        TB_TXN_ETL.AC_BRANCH%TYPE,
      AC_NO            TB_TXN_ETL.AC_NO%TYPE,
      DR_CR            TB_TXN_ETL.DR_CR%TYPE,
      AVAIL_BAL        TB_TXN_ETL.AVAIL_BAL%TYPE,
      LEDGER_BAL       TB_TXN_ETL.LEDGER_BAL%TYPE,
      TRN_BRN          TB_TXN_ETL.TRN_BRN%TYPE,
      TRN_CCY          TB_TXN_ETL.TRN_CCY%TYPE,
      TRN_AMT          TB_TXN_ETL.TRN_AMT%TYPE,
      TRN_CODE         TB_TXN_ETL.TRN_CODE%TYPE,
      NARRATIVE        TB_TXN_ETL.NARRATIVE%TYPE,
      INSTRUMENT       TB_TXN_ETL.INSTRUMENT%TYPE,
      TRN_DATE         TB_TXN_ETL.TRN_DATE%TYPE,
      VALUE_DATE       TB_TXN_ETL.VALUE_DATE%TYPE,
      EVENT            TB_TXN_ETL.EVENT%TYPE,
      FLEX_TIME        TB_TXN_ETL.FLEX_TIME%TYPE);
    TYPE TY_TBL_EMAIL_TXNS IS TABLE OF TY_EMAIL_TXNS;
    T TY_TBL_EMAIL_TXNS;
    TYPE TY_CUST_DTLS IS TABLE OF TB_CUSTOMER_DETAILS%ROWTYPE;
    T1 TY_CUST_DTLS;
    DML_ERRORS EXCEPTION;
    PRAGMA EXCEPTION_INIT(DML_ERRORS, -24381);
    L_ERRORS     NUMBER;
    L_ERRNO      NUMBER;
    L_MSG        VARCHAR2(4000);
    L_REC_CNT    NUMBER := 0;
    L_JOB_LOG_ID NUMBER;
    --L_URL        VARCHAR2(1000);
    --L_RESPONSE   VARCHAR2(1000);
    L_MIN_AC_ENTRY_SR_NO NUMBER := 0;
    CURSOR C1 IS
      SELECT *
        FROM (SELECT MODULE,
                     TRN_REF_NO,
                     AC_ENTRY_SR_NO,
                     RELATED_CUSTOMER,
                     AC_BRANCH,
                     AC_NO,
                     DR_CR,
                     AVAIL_BAL,
                     LEDGER_BAL,
                     TRN_BRN,
                     TRN_CCY,
                     TRN_AMT,
                     TRN_CODE,
                     /*PKG_GET_BALANCE_NARRATIVE.FN_GET_NARRATIVE(E.MODULE,
                     E.TRN_REF_NO,
                     E.AC_ENTRY_SR_NO,
                     E.EVENT_SR_NO,
                     E.TRN_CODE,
                     E.RELATED_ACCOUNT,
                     E.AC_NO,
                     E.AC_BRANCH,
                     E.TRN_CCY,
                     E.AMOUNT_TAG,
                     E.EVENT,
                     E.INSTRUMENT,
                     E.RELATED_CUSTOMER,
                     E.VALUE_DATE,
                     E.TRN_DATE,
                     E.RELATED_REFERENCE) AS NARRATIVE,*/
                     NARRATIVE,
                     INSTRUMENT,
                     TRN_DATE,
                     VALUE_DATE,
                     E.EVENT,
                     E.FLEX_TIME
                FROM TB_TXN_ETL E
               WHERE IN_DATE = TRUNC(SYSDATE)
                    --AND AC_ENTRY_SR_NO > L_MIN_AC_ENTRY_SR_NO
                 AND JOB_ID = P_JOB_ID
                 AND EXISTS (SELECT ACCOUNT_NUMBER
                        FROM TB_CUSTOMER_DETAILS C
                       WHERE C.ACCOUNT_NUMBER = E.AC_NO
                         AND C.EMAIL_ID IS NOT NULL
                         AND C.CUSTOMER_CATEGORY != 'HNC'
                         AND C.ALERT_ENABLED = 'Y'
                         AND C.EMAIL_ENABLED = 'Y')
                 AND NOT EXISTS
               (SELECT AC_ENTRY_SR_NO
                        FROM TB_TXN_EMAIL_ALERT_LOG T
                       WHERE IN_DATE = TRUNC(SYSDATE)
                         AND T.AC_ENTRY_SR_NO = E.AC_ENTRY_SR_NO))
       WHERE ROWNUM <= 5000;
  BEGIN
    L_JOB_LOG_ID := SQ_RECORD_ID_EMAIL_LOG.NEXTVAL;
    INSERT INTO TB_JOB_RUN_LOG_EMAIL
      (JOB_ID, JOB_NAME, START_TIME)
    VALUES
      (L_JOB_LOG_ID, P_JOB_ID || 'EMAIL JOB ' || P_JOB_ID, SYSDATE);
    COMMIT;
  
    SELECT NVL(MIN_AC_ENTRY_SR_NO, 0)
      INTO L_MIN_AC_ENTRY_SR_NO
      FROM TB_PR_TXN_ALERTS;
  
    OPEN C1;
    LOOP
      FETCH C1 BULK COLLECT
        INTO T LIMIT 500;
      EXIT WHEN T.COUNT = 0;
      IF T.COUNT > 0 THEN
        L_REC_CNT := L_REC_CNT + T.COUNT;
        FOR I IN 1 .. T.LAST LOOP
          BEGIN
            FOR X IN (SELECT *
                        FROM TB_CUSTOMER_DETAILS
                       WHERE ACCOUNT_NUMBER = T(I).AC_NO
                         AND EMAIL_ID IS NOT NULL) LOOP
              BEGIN
                INSERT INTO TB_TXN_EMAIL_ALERT_LOG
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
                   EMAIL_ID,
                   TRN_BRN,
                   TRN_CCY,
                   TRN_AMT,
                   TRN_CODE,
                   NARRATIVE,
                   INSTRUMENT,
                   TRN_DATE,
                   VALUE_DATE,
                   --JOB_ID,
                   EMAIL_SHOW_BALANCE,
                   EMAIL_CR,
                   EMAIL_CR_LIMIT,
                   EMAIL_DR,
                   EMAIL_DR_LIMIT,
                   EMAIL_ACC_MASK,
                   EVENT,
                   LANG_CODE,
                   CUSTOMER_CATEGORY,
                   MASKED_ACC_NO,
                   CUSTOMER_FULL_NAME,
                   FLEX_TIME,
                   ALERT_ENABLED,
                   EMAIL_ENABLED,
                   LAST10)
                VALUES
                  (SQ_RECORD_ID_EMAIL.NEXTVAL,
                   T                         (I).MODULE,
                   T                         (I).TRN_REF_NO,
                   T                         (I).AC_ENTRY_SR_NO,
                   T                         (I).RELATED_CUSTOMER,
                   T                         (I).AC_BRANCH,
                   T                         (I).AC_NO,
                   T                         (I).DR_CR,
                   T                         (I).AVAIL_BAL,
                   T                         (I).LEDGER_BAL,
                   X.EMAIL_ID,
                   T                         (I).TRN_BRN,
                   T                         (I).TRN_CCY,
                   T                         (I).TRN_AMT,
                   T                         (I).TRN_CODE,
                   T                         (I).NARRATIVE,
                   T                         (I).INSTRUMENT,
                   T                         (I).TRN_DATE,
                   T                         (I).VALUE_DATE,
                   --SQ_JOB_ID.NEXTVAL,
                   X.EMAIL_SHOW_BALANCE,
                   X.EMAIL_CR,
                   X.EMAIL_CR_LIMIT,
                   X.EMAIL_DR,
                   X.EMAIL_DR_LIMIT,
                   X.EMAIL_ACC_MASK,
                   T                   (I).EVENT,
                   X.LANG_CODE,
                   X.CUSTOMER_CATEGORY,
                   X.MASKED_ACC_NO,
                   X.CUSTOMER_FULL_NAME,
                   T                   (I).FLEX_TIME,
                   X.ALERT_ENABLED,
                   X.EMAIL_ENABLED,
                   NVL(X.LAST10,'N'));
                COMMIT;
              EXCEPTION
                WHEN OTHERS THEN
                  L_MSG := SQLERRM;
                  INSERT INTO TB_EXCEPTION_LOG_EMAIL
                    (ACC_SR_NO, EMAIL, ERR_OBJ, MSG)
                  VALUES
                    (T(I).AC_ENTRY_SR_NO,
                     X.EMAIL_ID,
                     'PR_POPULATE_EMAIL_TXNS WOT Insert' || P_JOB_ID,
                     L_MSG);
                  COMMIT;
              END;
            END LOOP;
          EXCEPTION
            WHEN OTHERS THEN
              L_MSG := SQLERRM;
              INSERT INTO TB_EXCEPTION_LOG_EMAIL
                (ACC_SR_NO, EMAIL, ERR_OBJ, MSG)
              VALUES
                (0,
                 P_JOB_ID,
                 'PR_POPULATE_EMAIL_TXNS WOT ' || P_JOB_ID,
                 L_MSG);
              COMMIT;
          END;
        END LOOP;
      END IF;
    END LOOP;
    CLOSE C1;
  
    UPDATE TB_JOB_RUN_LOG_EMAIL
       SET END_TIME = SYSDATE, NO_OF_RECORDS = L_REC_CNT
     WHERE JOB_ID = L_JOB_LOG_ID;
    COMMIT;
  END;
  -----------------------------------
  PROCEDURE PR_POPULATE_EMAIL_TXNS_HNC(P_JOB_ID NUMBER) IS
    TYPE TY_EMAIL_TXNS IS RECORD(
      MODULE           TB_TXN_ETL.MODULE%TYPE,
      TRN_REF_NO       TB_TXN_ETL.TRN_REF_NO%TYPE,
      AC_ENTRY_SR_NO   TB_TXN_ETL.AC_ENTRY_SR_NO%TYPE,
      RELATED_CUSTOMER TB_TXN_ETL.RELATED_CUSTOMER%TYPE,
      AC_BRANCH        TB_TXN_ETL.AC_BRANCH%TYPE,
      AC_NO            TB_TXN_ETL.AC_NO%TYPE,
      DR_CR            TB_TXN_ETL.DR_CR%TYPE,
      AVAIL_BAL        TB_TXN_ETL.AVAIL_BAL%TYPE,
      LEDGER_BAL       TB_TXN_ETL.LEDGER_BAL%TYPE,
      TRN_BRN          TB_TXN_ETL.TRN_BRN%TYPE,
      TRN_CCY          TB_TXN_ETL.TRN_CCY%TYPE,
      TRN_AMT          TB_TXN_ETL.TRN_AMT%TYPE,
      TRN_CODE         TB_TXN_ETL.TRN_CODE%TYPE,
      NARRATIVE        TB_TXN_ETL.NARRATIVE%TYPE,
      INSTRUMENT       TB_TXN_ETL.INSTRUMENT%TYPE,
      TRN_DATE         TB_TXN_ETL.TRN_DATE%TYPE,
      VALUE_DATE       TB_TXN_ETL.VALUE_DATE%TYPE,
      EVENT            TB_TXN_ETL.EVENT%TYPE,
      FLEX_TIME        TB_TXN_ETL.FLEX_TIME%TYPE);
    TYPE TY_TBL_EMAIL_TXNS IS TABLE OF TY_EMAIL_TXNS;
    T TY_TBL_EMAIL_TXNS;
    TYPE TY_CUST_DTLS IS TABLE OF TB_CUSTOMER_DETAILS%ROWTYPE;
    T1 TY_CUST_DTLS;
    DML_ERRORS EXCEPTION;
    PRAGMA EXCEPTION_INIT(DML_ERRORS, -24381);
    L_ERRORS     NUMBER;
    L_ERRNO      NUMBER;
    L_MSG        VARCHAR2(4000);
    L_REC_CNT    NUMBER := 0;
    L_JOB_LOG_ID NUMBER;
    --L_URL        VARCHAR2(1000);
    --L_RESPONSE   VARCHAR2(1000);
    L_MIN_AC_ENTRY_SR_NO NUMBER := 0;
    CURSOR C1 IS
      SELECT *
        FROM (SELECT MODULE,
                     TRN_REF_NO,
                     AC_ENTRY_SR_NO,
                     RELATED_CUSTOMER,
                     AC_BRANCH,
                     AC_NO,
                     DR_CR,
                     AVAIL_BAL,
                     LEDGER_BAL,
                     TRN_BRN,
                     TRN_CCY,
                     TRN_AMT,
                     TRN_CODE,
                     /*PKG_GET_BALANCE_NARRATIVE.FN_GET_NARRATIVE(E.MODULE,
                     E.TRN_REF_NO,
                     E.AC_ENTRY_SR_NO,
                     E.EVENT_SR_NO,
                     E.TRN_CODE,
                     E.RELATED_ACCOUNT,
                     E.AC_NO,
                     E.AC_BRANCH,
                     E.TRN_CCY,
                     E.AMOUNT_TAG,
                     E.EVENT,
                     E.INSTRUMENT,
                     E.RELATED_CUSTOMER,
                     E.VALUE_DATE,
                     E.TRN_DATE,
                     E.RELATED_REFERENCE) AS NARRATIVE,*/
                     NARRATIVE,
                     INSTRUMENT,
                     TRN_DATE,
                     VALUE_DATE,
                     E.EVENT,
                     E.FLEX_TIME
                FROM TB_TXN_ETL E
               WHERE IN_DATE = TRUNC(SYSDATE)
                    --AND AC_ENTRY_SR_NO > L_MIN_AC_ENTRY_SR_NO
                 AND JOB_ID = P_JOB_ID
                 AND EXISTS (SELECT ACCOUNT_NUMBER
                        FROM TB_CUSTOMER_DETAILS C
                       WHERE C.ACCOUNT_NUMBER = E.AC_NO
                         AND C.EMAIL_ID IS NOT NULL
                         AND C.CUSTOMER_CATEGORY = 'HNC'
                         AND C.ALERT_ENABLED = 'Y'
                         AND C.EMAIL_ENABLED = 'Y')
                 AND NOT EXISTS
               (SELECT AC_ENTRY_SR_NO
                        FROM TB_TXN_EMAIL_ALERT_LOG T
                       WHERE IN_DATE = TRUNC(SYSDATE)
                         AND T.AC_ENTRY_SR_NO = E.AC_ENTRY_SR_NO))
       WHERE ROWNUM <= 3000;
  BEGIN
    L_JOB_LOG_ID := SQ_RECORD_ID_EMAIL_LOG.NEXTVAL;
    INSERT INTO TB_JOB_RUN_LOG_EMAIL
      (JOB_ID, JOB_NAME, START_TIME)
    VALUES
      (L_JOB_LOG_ID, P_JOB_ID || 'EMAIL JOB HNC ' || P_JOB_ID, SYSDATE);
    COMMIT;
  
    SELECT NVL(MIN_AC_ENTRY_SR_NO, 0)
      INTO L_MIN_AC_ENTRY_SR_NO
      FROM TB_PR_TXN_ALERTS;
  
    OPEN C1;
    LOOP
      FETCH C1 BULK COLLECT
        INTO T LIMIT 400;
      EXIT WHEN T.COUNT = 0;
      IF T.COUNT > 0 THEN
        L_REC_CNT := L_REC_CNT + T.COUNT;
        FOR I IN 1 .. T.LAST LOOP
          BEGIN
            FOR X IN (SELECT *
                        FROM TB_CUSTOMER_DETAILS
                       WHERE ACCOUNT_NUMBER = T(I).AC_NO
                         AND EMAIL_ID IS NOT NULL) LOOP
              BEGIN
                INSERT INTO TB_TXN_EMAIL_ALERT_LOG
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
                   EMAIL_ID,
                   TRN_BRN,
                   TRN_CCY,
                   TRN_AMT,
                   TRN_CODE,
                   NARRATIVE,
                   INSTRUMENT,
                   TRN_DATE,
                   VALUE_DATE,
                   --JOB_ID,
                   EMAIL_SHOW_BALANCE,
                   EMAIL_CR,
                   EMAIL_CR_LIMIT,
                   EMAIL_DR,
                   EMAIL_DR_LIMIT,
                   EMAIL_ACC_MASK,
                   EVENT,
                   LANG_CODE,
                   CUSTOMER_CATEGORY,
                   MASKED_ACC_NO,
                   CUSTOMER_FULL_NAME,
                   FLEX_TIME,
                   ALERT_ENABLED,
                   EMAIL_ENABLED,
                   LAST10)
                VALUES
                  (SQ_RECORD_ID_EMAIL.NEXTVAL,
                   T                         (I).MODULE,
                   T                         (I).TRN_REF_NO,
                   T                         (I).AC_ENTRY_SR_NO,
                   T                         (I).RELATED_CUSTOMER,
                   T                         (I).AC_BRANCH,
                   T                         (I).AC_NO,
                   T                         (I).DR_CR,
                   T                         (I).AVAIL_BAL,
                   T                         (I).LEDGER_BAL,
                   X.EMAIL_ID,
                   T                         (I).TRN_BRN,
                   T                         (I).TRN_CCY,
                   T                         (I).TRN_AMT,
                   T                         (I).TRN_CODE,
                   T                         (I).NARRATIVE,
                   T                         (I).INSTRUMENT,
                   T                         (I).TRN_DATE,
                   T                         (I).VALUE_DATE,
                   --SQ_JOB_ID.NEXTVAL,
                   X.EMAIL_SHOW_BALANCE,
                   X.EMAIL_CR,
                   X.EMAIL_CR_LIMIT,
                   X.EMAIL_DR,
                   X.EMAIL_DR_LIMIT,
                   X.EMAIL_ACC_MASK,
                   T                   (I).EVENT,
                   X.LANG_CODE,
                   X.CUSTOMER_CATEGORY,
                   X.MASKED_ACC_NO,
                   X.CUSTOMER_FULL_NAME,
                   T                   (I).FLEX_TIME,
                   X.ALERT_ENABLED,
                   X.EMAIL_ENABLED,
                   NVL(X.LAST10,'N'));
                COMMIT;
              EXCEPTION
                WHEN OTHERS THEN
                  L_MSG := SQLERRM;
                  INSERT INTO TB_EXCEPTION_LOG_EMAIL
                    (ACC_SR_NO, EMAIL, ERR_OBJ, MSG)
                  VALUES
                    (T(I).AC_ENTRY_SR_NO,
                     X.EMAIL_ID,
                     'PR_POPULATE_EMAIL_TXNS WOT Insert' || P_JOB_ID,
                     L_MSG);
                  COMMIT;
              END;
            END LOOP;
          EXCEPTION
            WHEN OTHERS THEN
              L_MSG := SQLERRM;
              INSERT INTO TB_EXCEPTION_LOG_EMAIL
                (ACC_SR_NO, EMAIL, ERR_OBJ, MSG)
              VALUES
                (0,
                 P_JOB_ID,
                 'PR_POPULATE_EMAIL_TXNS WOT ' || P_JOB_ID,
                 L_MSG);
              COMMIT;
          END;
        END LOOP;
      END IF;
    END LOOP;
    CLOSE C1;
  
    UPDATE TB_JOB_RUN_LOG_EMAIL
       SET END_TIME = SYSDATE, NO_OF_RECORDS = L_REC_CNT
     WHERE JOB_ID = L_JOB_LOG_ID;
    COMMIT;
  END;

  ------------------------------
  PROCEDURE PR_SUBMIT_EMAIL_TXNS IS
    L_JOB    VARCHAR2(1000);
    L_JOB_ID NUMBER;
    L_CNT1   NUMBER := 0;
    I        NUMBER := 0;
  BEGIN
  
    BEGIN
      I := 1;
      SELECT COUNT(1)
        INTO L_CNT1
        FROM USER_JOBS
       WHERE TRIM(WHAT) = TRIM('BEGIN PKG_EMAIL_UTILS.PR_POPULATE_EMAIL_TXNS(''' || I ||
                               '''); END;');
      IF L_CNT1 = 0 THEN
      
        L_JOB := 'BEGIN PKG_EMAIL_UTILS.PR_POPULATE_EMAIL_TXNS(''' || I ||
                 '''); END;';
        DBMS_JOB.SUBMIT(L_JOB_ID, L_JOB);
        COMMIT;
      END IF;
    END;
  
    BEGIN
      I := 1;
      SELECT COUNT(1)
        INTO L_CNT1
        FROM USER_JOBS
       WHERE TRIM(WHAT) = TRIM('BEGIN PKG_EMAIL_UTILS.PR_POPULATE_EMAIL_TXNS_HNC(''' || I ||
                               '''); END;');
      IF L_CNT1 = 0 THEN
      
        L_JOB := 'BEGIN PKG_EMAIL_UTILS.PR_POPULATE_EMAIL_TXNS_HNC(''' || I ||
                 '''); END;';
        DBMS_JOB.SUBMIT(L_JOB_ID, L_JOB);
        COMMIT;
      END IF;
    END;
  
    BEGIN
      I := 10;
      SELECT COUNT(1)
        INTO L_CNT1
        FROM USER_JOBS
       WHERE TRIM(WHAT) = TRIM('BEGIN PKG_EMAIL_UTILS.PR_POPULATE_EMAIL_TXNS(''' || I ||
                               '''); END;');
      IF L_CNT1 = 0 THEN
      
        L_JOB := 'BEGIN PKG_EMAIL_UTILS.PR_POPULATE_EMAIL_TXNS(''' || I ||
                 '''); END;';
        DBMS_JOB.SUBMIT(L_JOB_ID, L_JOB);
        COMMIT;
      END IF;
    END;
  
    BEGIN
      I := 10;
      SELECT COUNT(1)
        INTO L_CNT1
        FROM USER_JOBS
       WHERE TRIM(WHAT) = TRIM('BEGIN PKG_EMAIL_UTILS.PR_POPULATE_EMAIL_TXNS_HNC(''' || I ||
                               '''); END;');
      IF L_CNT1 = 0 THEN
      
        L_JOB := 'BEGIN PKG_EMAIL_UTILS.PR_POPULATE_EMAIL_TXNS_HNC(''' || I ||
                 '''); END;';
        DBMS_JOB.SUBMIT(L_JOB_ID, L_JOB);
        COMMIT;
      END IF;
    END;
  
    /*BEGIN
      I := 1;
      SELECT COUNT(1)
        INTO L_CNT1
        FROM USER_JOBS
       WHERE TRIM(WHAT) = TRIM('BEGIN PKG_EMAIL_UTILS.PR_POPULATE_EMAIL_TXNS_BACKLOG(''' || I ||
                               '''); END;');
      IF L_CNT1 = 0 THEN
      
        L_JOB := 'BEGIN PKG_EMAIL_UTILS.PR_POPULATE_EMAIL_TXNS_BACKLOG(''' || I ||
                 '''); END;';
        DBMS_JOB.SUBMIT(L_JOB_ID, L_JOB);
        COMMIT;
      END IF;
    END;
  
    BEGIN
      I := 10;
      SELECT COUNT(1)
        INTO L_CNT1
        FROM USER_JOBS
       WHERE TRIM(WHAT) = TRIM('BEGIN PKG_EMAIL_UTILS.PR_POPULATE_EMAIL_TXNS_BACKLOG(''' || I ||
                               '''); END;');
      IF L_CNT1 = 0 THEN
      
        L_JOB := 'BEGIN PKG_EMAIL_UTILS.PR_POPULATE_EMAIL_TXNS_BACKLOG(''' || I ||
                 '''); END;';
        DBMS_JOB.SUBMIT(L_JOB_ID, L_JOB);
        COMMIT;
      END IF;
    END;*/
  
  END;

  PROCEDURE PR_SEND_EMAIL(P_MAILID         IN VARCHAR2,
                          P_CUST_NAME      IN VARCHAR2,
                          P_DRCR_IND       IN VARCHAR2,
                          P_CCY            IN VARCHAR2,
                          P_TXN_AMOUNT     IN VARCHAR2,
                          P_AC_ENTRY_SR_NO IN NUMBER,
                          P_AC_NO          IN VARCHAR2,
                          P_AC_NO_M        IN VARCHAR2,
                          P_NARRATION      IN VARCHAR2,
                          P_TRN_REF_NO     IN VARCHAR2,
                          P_TXN_BRANCH     IN VARCHAR2,
                          P_ACBRANCH       IN VARCHAR2,
                          P_TXN_DATE       DATE,
                          P_VALUE_DATE     DATE,
                          P_SUBJECT        IN VARCHAR2,
                          P_FILENAME       IN VARCHAR2,
                          P_ALERT_REF_NO   IN VARCHAR2,
                          P_URL            IN VARCHAR2,
                          P_AVAIL_BAL      IN NUMBER,
                          P_LEDGER_BAL     IN NUMBER,
                          P_RESPONSE       OUT VARCHAR2) IS
    REQ        UTL_HTTP.REQ;
    RES        UTL_HTTP.RESP;
    BUFFER     VARCHAR2(32767);
    CONTENT    VARCHAR2(32767) := '';
    L_RESPONSE VARCHAR2(32767);
    L_MSG      VARCHAR2(4000);
  BEGIN
  
    CONTENT := '{"MAILID":"' || P_MAILID || '","NAME":"' ||
               TRIM(P_CUST_NAME) || '","TRANTYPE":"' || P_DRCR_IND ||
               '","CURENCY":"' || P_CCY || '","AMOUNT":"' || P_TXN_AMOUNT ||
               '","AVLBALANCE":"' || P_AVAIL_BAL || '","AC_ENTRY_SR_NO":"' ||
               P_AC_ENTRY_SR_NO || '","ACCTNO":"' || P_AC_NO ||
               '","ACCTNO_M":"' || P_AC_NO_M || '","NARRATION":"' ||
               REPLACE(P_NARRATION, '\', '==') || '","REFNO":"' ||
               P_TRN_REF_NO || '","TRANBRANCH":"' || P_TXN_BRANCH ||
               '","TRANDATE":"' || P_TXN_DATE || '","VALUEDATE":"' ||
               P_VALUE_DATE || '","SUBJECT":"' || P_SUBJECT ||
               '","FILENAME":"' || P_FILENAME || '","ALERTREFNO":"' ||
               P_ALERT_REF_NO || '","ACBRANCH":"' ||P_ACBRANCH || '"}'; 
  
    BEGIN
      REQ := UTL_HTTP.BEGIN_REQUEST(P_URL, 'POST', ' HTTP/1.1');
      UTL_HTTP.SET_HEADER(REQ, 'user-agent', 'mozilla/4.0');
      UTL_HTTP.SET_HEADER(REQ, 'content-type', 'application/json');
      UTL_HTTP.SET_HEADER(REQ, 'Content-Length', LENGTH(CONTENT));
      UTL_HTTP.WRITE_TEXT(REQ, CONTENT);
      RES := UTL_HTTP.GET_RESPONSE(REQ);
    EXCEPTION
      WHEN OTHERS THEN
        L_MSG      := SQLERRM;
        P_RESPONSE := 'WOT URL' || L_MSG;
    END;
    BEGIN
      LOOP
        UTL_HTTP.READ_LINE(RES, BUFFER);
        L_RESPONSE := L_RESPONSE || BUFFER;
      END LOOP;
    
      INSERT INTO TB_EXCEPTION_LOG_EMAIL
        (ACC_SR_NO, EMAIL, ERR_OBJ, MSG)
      VALUES
        (P_AC_ENTRY_SR_NO,
         P_MAILID,
         'PKG_EMAIL_UTILSSS ',
         SUBSTR(L_RESPONSE, 1, 1000));
      COMMIT;
    
      UTL_HTTP.END_RESPONSE(RES);
    EXCEPTION
      WHEN UTL_HTTP.END_OF_BODY THEN
        UTL_HTTP.END_RESPONSE(RES);
      WHEN OTHERS THEN
        L_MSG      := SQLERRM;
        P_RESPONSE := 'Wott ' || L_MSG;
    END;
    P_RESPONSE := REGEXP_SUBSTR(L_RESPONSE, '\"(.*?)\"', 1, 2, NULL, 1);
  EXCEPTION
    WHEN OTHERS THEN
      L_MSG      := SQLERRM;
      P_RESPONSE := 'WOT ' || L_MSG;
  END;

  PROCEDURE PR_POPULATE_EMAIL_TXNS_BACKLOG(P_JOB_ID NUMBER) IS
    TYPE TY_EMAIL_TXNS IS RECORD(
      MODULE           TB_TXN_ETL.MODULE%TYPE,
      TRN_REF_NO       TB_TXN_ETL.TRN_REF_NO%TYPE,
      AC_ENTRY_SR_NO   TB_TXN_ETL.AC_ENTRY_SR_NO%TYPE,
      RELATED_CUSTOMER TB_TXN_ETL.RELATED_CUSTOMER%TYPE,
      AC_BRANCH        TB_TXN_ETL.AC_BRANCH%TYPE,
      AC_NO            TB_TXN_ETL.AC_NO%TYPE,
      DR_CR            TB_TXN_ETL.DR_CR%TYPE,
      AVAIL_BAL        TB_TXN_ETL.AVAIL_BAL%TYPE,
      LEDGER_BAL       TB_TXN_ETL.LEDGER_BAL%TYPE,
      TRN_BRN          TB_TXN_ETL.TRN_BRN%TYPE,
      TRN_CCY          TB_TXN_ETL.TRN_CCY%TYPE,
      TRN_AMT          TB_TXN_ETL.TRN_AMT%TYPE,
      TRN_CODE         TB_TXN_ETL.TRN_CODE%TYPE,
      NARRATIVE        TB_TXN_ETL.NARRATIVE%TYPE,
      INSTRUMENT       TB_TXN_ETL.INSTRUMENT%TYPE,
      TRN_DATE         TB_TXN_ETL.TRN_DATE%TYPE,
      VALUE_DATE       TB_TXN_ETL.VALUE_DATE%TYPE,
      EVENT            TB_TXN_ETL.EVENT%TYPE,
      FLEX_TIME        TB_TXN_ETL.FLEX_TIME%TYPE);
    TYPE TY_TBL_EMAIL_TXNS IS TABLE OF TY_EMAIL_TXNS;
    T TY_TBL_EMAIL_TXNS;
    TYPE TY_CUST_DTLS IS TABLE OF TB_CUSTOMER_DETAILS%ROWTYPE;
    T1 TY_CUST_DTLS;
    DML_ERRORS EXCEPTION;
    PRAGMA EXCEPTION_INIT(DML_ERRORS, -24381);
    L_ERRORS     NUMBER;
    L_ERRNO      NUMBER;
    L_MSG        VARCHAR2(4000);
    L_REC_CNT    NUMBER := 0;
    L_JOB_LOG_ID NUMBER;
    --L_URL        VARCHAR2(1000);
    --L_RESPONSE   VARCHAR2(1000);
    L_MIN_AC_ENTRY_SR_NO NUMBER := 0;
    CURSOR C1 IS
      SELECT *
        FROM (SELECT MODULE,
                     TRN_REF_NO,
                     AC_ENTRY_SR_NO,
                     RELATED_CUSTOMER,
                     AC_BRANCH,
                     AC_NO,
                     DR_CR,
                     AVAIL_BAL,
                     LEDGER_BAL,
                     TRN_BRN,
                     TRN_CCY,
                     TRN_AMT,
                     TRN_CODE,
                     /*PKG_GET_BALANCE_NARRATIVE.FN_GET_NARRATIVE(E.MODULE,
                     E.TRN_REF_NO,
                     E.AC_ENTRY_SR_NO,
                     E.EVENT_SR_NO,
                     E.TRN_CODE,
                     E.RELATED_ACCOUNT,
                     E.AC_NO,
                     E.AC_BRANCH,
                     E.TRN_CCY,
                     E.AMOUNT_TAG,
                     E.EVENT,
                     E.INSTRUMENT,
                     E.RELATED_CUSTOMER,
                     E.VALUE_DATE,
                     E.TRN_DATE,
                     E.RELATED_REFERENCE) AS NARRATIVE,*/
                     NARRATIVE,
                     INSTRUMENT,
                     TRN_DATE,
                     VALUE_DATE,
                     E.EVENT,
                     E.FLEX_TIME
                FROM TB_TXN_ETL E
               WHERE IN_DATE = TRUNC(SYSDATE) - 1
                    --AND AC_ENTRY_SR_NO > L_MIN_AC_ENTRY_SR_NO
                 AND JOB_ID = P_JOB_ID
                 AND EXISTS (SELECT ACCOUNT_NUMBER
                        FROM TB_CUSTOMER_DETAILS C
                       WHERE C.ACCOUNT_NUMBER = E.AC_NO
                         AND C.EMAIL_ID IS NOT NULL
                         AND C.CUSTOMER_CATEGORY != 'HNC'
                         AND C.ALERT_ENABLED = 'Y'
                         AND C.EMAIL_ENABLED = 'Y')
                 AND NOT EXISTS
               (SELECT AC_ENTRY_SR_NO
                        FROM TB_TXN_EMAIL_ALERT_LOG T
                       WHERE T.AC_ENTRY_SR_NO = E.AC_ENTRY_SR_NO))
       WHERE ROWNUM <= 25000;
  BEGIN
    L_JOB_LOG_ID := SQ_RECORD_ID_EMAIL_LOG.NEXTVAL;
    INSERT INTO TB_JOB_RUN_LOG_EMAIL
      (JOB_ID, JOB_NAME, START_TIME)
    VALUES
      (L_JOB_LOG_ID, P_JOB_ID || 'EMAIL JOB BKG ' || P_JOB_ID, SYSDATE);
    COMMIT;
  
    SELECT NVL(MIN_AC_ENTRY_SR_NO, 0)
      INTO L_MIN_AC_ENTRY_SR_NO
      FROM TB_PR_TXN_ALERTS;
  
    OPEN C1;
    LOOP
      FETCH C1 BULK COLLECT
        INTO T LIMIT 500;
      EXIT WHEN T.COUNT = 0;
      IF T.COUNT > 0 THEN
        L_REC_CNT := L_REC_CNT + T.COUNT;
        FOR I IN 1 .. T.LAST LOOP
          BEGIN
            FOR X IN (SELECT *
                        FROM TB_CUSTOMER_DETAILS
                       WHERE ACCOUNT_NUMBER = T(I).AC_NO
                         AND EMAIL_ID IS NOT NULL) LOOP
              BEGIN
                INSERT INTO TB_TXN_EMAIL_ALERT_LOG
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
                   EMAIL_ID,
                   TRN_BRN,
                   TRN_CCY,
                   TRN_AMT,
                   TRN_CODE,
                   NARRATIVE,
                   INSTRUMENT,
                   TRN_DATE,
                   VALUE_DATE,
                   --JOB_ID,
                   EMAIL_SHOW_BALANCE,
                   EMAIL_CR,
                   EMAIL_CR_LIMIT,
                   EMAIL_DR,
                   EMAIL_DR_LIMIT,
                   EMAIL_ACC_MASK,
                   EVENT,
                   LANG_CODE,
                   CUSTOMER_CATEGORY,
                   MASKED_ACC_NO,
                   CUSTOMER_FULL_NAME,
                   FLEX_TIME,
                   ALERT_ENABLED,
                   EMAIL_ENABLED,
                   LAST10)
                VALUES
                  (SQ_RECORD_ID_EMAIL.NEXTVAL,
                   T                         (I).MODULE,
                   T                         (I).TRN_REF_NO,
                   T                         (I).AC_ENTRY_SR_NO,
                   T                         (I).RELATED_CUSTOMER,
                   T                         (I).AC_BRANCH,
                   T                         (I).AC_NO,
                   T                         (I).DR_CR,
                   T                         (I).AVAIL_BAL,
                   T                         (I).LEDGER_BAL,
                   X.EMAIL_ID,
                   T                         (I).TRN_BRN,
                   T                         (I).TRN_CCY,
                   T                         (I).TRN_AMT,
                   T                         (I).TRN_CODE,
                   T                         (I).NARRATIVE,
                   T                         (I).INSTRUMENT,
                   T                         (I).TRN_DATE,
                   T                         (I).VALUE_DATE,
                   --SQ_JOB_ID.NEXTVAL,
                   X.EMAIL_SHOW_BALANCE,
                   X.EMAIL_CR,
                   X.EMAIL_CR_LIMIT,
                   X.EMAIL_DR,
                   X.EMAIL_DR_LIMIT,
                   X.EMAIL_ACC_MASK,
                   T                   (I).EVENT,
                   X.LANG_CODE,
                   X.CUSTOMER_CATEGORY,
                   X.MASKED_ACC_NO,
                   X.CUSTOMER_FULL_NAME,
                   T                   (I).FLEX_TIME,
                   X.ALERT_ENABLED,
                   X.EMAIL_ENABLED,
                   NVL(X.LAST10,'N'));
                COMMIT;
              EXCEPTION
                WHEN OTHERS THEN
                  L_MSG := SQLERRM;
                  INSERT INTO TB_EXCEPTION_LOG_EMAIL
                    (ACC_SR_NO, EMAIL, ERR_OBJ, MSG)
                  VALUES
                    (T(I).AC_ENTRY_SR_NO,
                     X.EMAIL_ID,
                     'PR_POPULATE_EMAIL_TXNS WOT Insert' || P_JOB_ID,
                     L_MSG);
                  COMMIT;
              END;
            END LOOP;
          EXCEPTION
            WHEN OTHERS THEN
              L_MSG := SQLERRM;
              INSERT INTO TB_EXCEPTION_LOG_EMAIL
                (ACC_SR_NO, EMAIL, ERR_OBJ, MSG)
              VALUES
                (0,
                 P_JOB_ID,
                 'PR_POPULATE_EMAIL_TXNS WOT ' || P_JOB_ID,
                 L_MSG);
              COMMIT;
          END;
        END LOOP;
      END IF;
    END LOOP;
    CLOSE C1;
  
    UPDATE TB_JOB_RUN_LOG_EMAIL
       SET END_TIME = SYSDATE, NO_OF_RECORDS = L_REC_CNT
     WHERE JOB_ID = L_JOB_LOG_ID;
    COMMIT;
  END;

  FUNCTION FN_GET_LAST10_TXNS(P_AC_NO IN VARCHAR2) RETURN TYP_TB_LAST10_TXNS
    PIPELINED IS
  BEGIN
    FOR I IN (SELECT *
                FROM (SELECT A.AC_NO ACCOUNT_NO,
                             CASE
                               WHEN A.AC_CCY = 'NGN' THEN
                                NVL(A.LCY_AMOUNT, 0)
                               ELSE
                                NVL(A.FCY_AMOUNT, 0)
                             END AS TRANX_AMOUNT,
                             A.TRN_DT AS TRANX_DATE,
                             A.VALUE_DT VALUE_DATE,
                             NVL(A.INSTRUMENT_CODE, ' ') INSTRUMENT_CODE,
                             --NULL AS narrative,
                             NVL(SUBSTR(WEBSERVE.FN_GET_DESC(A.MODULE,
                                                             A.TRN_REF_NO,
                                                             A.AC_ENTRY_SR_NO,
                                                             A.EVENT_SR_NO,
                                                             A.TRN_CODE,
                                                             A.RELATED_ACCOUNT,
                                                             A.AC_NO,
                                                             A.AC_BRANCH,
                                                             A.AC_CCY,
                                                             A.AMOUNT_TAG,
                                                             A.EVENT,
                                                             A.INSTRUMENT_CODE,
                                                             A.RELATED_CUSTOMER,
                                                             A.VALUE_DT,
                                                             A.TRN_DT,
                                                             A.RELATED_REFERENCE),
                                        1,
                                        60),
                                 ' ') AS NARRATIVE,
                             DRCR_IND || 'R' AS TRANX_TYPE,
                             A.AC_BRANCH TRANX_BRANCH
                        FROM FCUBSLIVE.ACVW_ALL_AC_ENTRIES A
                       WHERE TRN_DT >= TRUNC(SYSDATE) - 30
                         AND A.AC_NO = P_AC_NO
                         AND A.EVENT NOT IN ('REVL')
                         AND TRN_CODE NOT IN
                             ('DTI', 'VAT', 'DIN', 'MSD', 'MCD', 'REV','PLF')
                       ORDER BY TRN_DT DESC, AC_ENTRY_SR_NO DESC)
               WHERE ROWNUM <= 10) LOOP
      PIPE ROW(TYP_LAST10_TXNS(I.TRANX_DATE,
                               I.NARRATIVE,
                               I.TRANX_TYPE,
                               I.TRANX_AMOUNT));
    END LOOP;
    RETURN;
  EXCEPTION
    WHEN OTHERS THEN
      NULL;
  END FN_GET_LAST10_TXNS;

END;
/

