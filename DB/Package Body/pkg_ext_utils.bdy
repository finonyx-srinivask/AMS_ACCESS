CREATE OR REPLACE PACKAGE BODY PKG_EXT_UTILS IS
  FUNCTION FN_GET_BRANCH_NAME(P_BRANCH_CODE IN VARCHAR2) RETURN VARCHAR2 IS
    L_BRANCH_NAME VARCHAR2(200);
  BEGIN
    SELECT BRANCH_NAME
      INTO L_BRANCH_NAME
      FROM STTMS_BRANCH
     WHERE BRANCH_CODE = P_BRANCH_CODE;
    RETURN L_BRANCH_NAME;
  EXCEPTION
    WHEN OTHERS THEN
      RETURN NULL;
  END;

  FUNCTION FN_FORM_REQUEST(P_TRN_REF_NO             VARCHAR2, --TB_TXN_ETL.TRN_REF_NO%TYPE,
                           P_TRN_REF_NO_FLG         TB_CUSTOMER_DETAILS_EXT.TRN_REF_NO%TYPE,
                           P_DR_CR                  TB_TXN_ETL.DR_CR%TYPE,
                           P_DR_CR_FLG              TB_CUSTOMER_DETAILS_EXT.DR_CR%TYPE,
                           P_TRN_BRN                TB_TXN_ETL.TRN_BRN%TYPE,
                           P_TRN_BRN_FLG            TB_CUSTOMER_DETAILS_EXT.TRN_BRN%TYPE,
                           P_TRN_CCY                TB_TXN_ETL.TRN_CCY%TYPE,
                           P_TRN_CCY_FLG            TB_CUSTOMER_DETAILS_EXT.TRN_CCY%TYPE,
                           P_TRN_AMT                TB_TXN_ETL.TRN_AMT%TYPE,
                           P_TRN_AMT_FLG            TB_CUSTOMER_DETAILS_EXT.TRN_AMT%TYPE,
                           P_INSTRUMENT             TB_TXN_ETL.INSTRUMENT%TYPE,
                           P_INSTRUMENT_FLG         TB_CUSTOMER_DETAILS_EXT.INSTRUMENT%TYPE,
                           P_TRN_DATE               TB_TXN_ETL.TRN_DATE%TYPE,
                           P_TRN_DATE_FLG           TB_CUSTOMER_DETAILS_EXT.TRN_DATE%TYPE,
                           P_VALUE_DATE             TB_TXN_ETL.VALUE_DATE%TYPE,
                           P_VALUE_DATE_FLG         TB_CUSTOMER_DETAILS_EXT.VALUE_DATE%TYPE,
                           P_AVAIL_BAL              TB_TXN_ETL.AVAIL_BAL%TYPE,
                           P_AVAIL_BAL_FLG          TB_CUSTOMER_DETAILS_EXT.AVAIL_BAL%TYPE,
                           P_LEDGER_BAL             TB_TXN_ETL.LEDGER_BAL%TYPE,
                           P_LEDGER_BAL_FLG         TB_CUSTOMER_DETAILS_EXT.LEDGER_BAL%TYPE,
                           P_NARRATIVE              TB_TXN_ETL.NARRATIVE%TYPE,
                           P_NARRATIVE_FLG          TB_CUSTOMER_DETAILS_EXT.NARRATIVE%TYPE,
                           P_FLEX_TIME              TB_TXN_ETL.FLEX_TIME%TYPE,
                           P_FLEX_TIME_FLG          TB_CUSTOMER_DETAILS_EXT.FLEX_TIME%TYPE,
                           P_CUSTOMER_NUMBER        TB_CUSTOMER_DETAILS_EXT.CUSTOMER_NUMBER%TYPE,
                           P_CUSTOMER_NUMBER_FLG    TB_CUSTOMER_DETAILS_EXT.CUSTOMER_NUMBER%TYPE,
                           P_CUSTOMER_FULL_NAME     TB_CUSTOMER_DETAILS_EXT.CUSTOMER_FULL_NAME%TYPE,
                           P_CUSTOMER_FULL_NAME_FLG TB_CUSTOMER_DETAILS_EXT.FLEX_TIME%TYPE,
                           P_BRANCH_CODE            TB_TXN_ETL.AC_BRANCH%TYPE,
                           P_BRANCH_CODE_FLG        TB_CUSTOMER_DETAILS_EXT.BRANCH_CODE%TYPE,
                           P_ACCOUNT_CURRENCY       TB_TXN_ETL.TRN_CCY%TYPE,
                           P_ACCOUNT_CURRENCY_FLG   TB_CUSTOMER_DETAILS_EXT.TRN_CCY%TYPE,
                           P_ACCOUNT_NUMBER         TB_TXN_ETL.AC_NO%TYPE,
                           P_MASKED_ACC_NO          TB_CUSTOMER_DETAILS_EXT.MASKED_ACC_NO%TYPE,
                           P_ACCOUNT_NUMBER_FLG     TB_TXN_ETL.AC_NO%TYPE,
                           P_END_POINT_URL          TB_CUSTOMER_DETAILS_EXT.END_POINT_URL%TYPE,
                           P_AC_ENTRY_SR_NO         TB_TXN_ETL.AC_ENTRY_SR_NO%TYPE,
                           P_REQUEST_ID             TB_TXN_EXT_ALERT_LOG.ID%TYPE)
    RETURN CLOB IS
    L_REQUEST CLOB;
  BEGIN
  
    L_REQUEST := '{';
    IF P_TRN_REF_NO IS NOT NULL AND P_TRN_REF_NO_FLG = 'Y' THEN
      L_REQUEST := L_REQUEST || '"trn_ref_no":"' || P_TRN_REF_NO || '",';
    END IF;
  
    IF P_DR_CR IS NOT NULL AND P_DR_CR_FLG = 'Y' THEN
      L_REQUEST := L_REQUEST || '"dr_cr":"' || P_DR_CR || '",';
    END IF;
  
    IF P_TRN_BRN IS NOT NULL AND P_TRN_BRN_FLG = 'Y' THEN
      L_REQUEST := L_REQUEST || '"trn_brn":"' || P_TRN_BRN || '",';
    END IF;
  
    IF P_TRN_CCY IS NOT NULL AND P_TRN_CCY_FLG = 'Y' THEN
      L_REQUEST := L_REQUEST || '"trn_ccy":"' || P_TRN_CCY || '",';
    END IF;
  
    IF P_TRN_AMT IS NOT NULL AND P_TRN_AMT_FLG = 'Y' THEN
      L_REQUEST := L_REQUEST || '"trn_amt":"' || P_TRN_AMT || '",';
    END IF;
  
    IF P_INSTRUMENT IS NOT NULL AND P_INSTRUMENT_FLG = 'Y' THEN
      L_REQUEST := L_REQUEST || '"instrument":"' || P_INSTRUMENT || '",';
    END IF;
  
    IF P_TRN_DATE IS NOT NULL AND P_TRN_DATE_FLG = 'Y' THEN
      L_REQUEST := L_REQUEST || '"trn_date":"' || P_TRN_DATE || '",';
    END IF;
  
    IF P_VALUE_DATE IS NOT NULL AND P_VALUE_DATE_FLG = 'Y' THEN
      L_REQUEST := L_REQUEST || '"value_date":"' || P_VALUE_DATE || '",';
    END IF;
  
    IF P_AVAIL_BAL IS NOT NULL AND P_AVAIL_BAL_FLG = 'Y' THEN
      L_REQUEST := L_REQUEST || '"avail_bal":"' || P_AVAIL_BAL || '",';
    END IF;
  
    IF P_LEDGER_BAL IS NOT NULL AND P_LEDGER_BAL_FLG = 'Y' THEN
      L_REQUEST := L_REQUEST || '"ledger_bal":"' || P_LEDGER_BAL || '",';
    END IF;
  
    IF P_NARRATIVE IS NOT NULL AND P_NARRATIVE_FLG = 'Y' THEN
      L_REQUEST := L_REQUEST || '"narrative":"' || REPLACE(P_NARRATIVE,'\',' ') || '",';
    END IF;
  
    IF P_FLEX_TIME IS NOT NULL AND P_FLEX_TIME_FLG = 'Y' THEN
      L_REQUEST := L_REQUEST || '"flex_time":"' || P_FLEX_TIME || '",';
    END IF;
  
    IF P_CUSTOMER_NUMBER IS NOT NULL AND P_CUSTOMER_NUMBER_FLG = 'Y' THEN
      L_REQUEST := L_REQUEST || '"customer_number":"' || P_CUSTOMER_NUMBER || '",';
    END IF;
  
    IF P_CUSTOMER_FULL_NAME IS NOT NULL AND P_CUSTOMER_FULL_NAME_FLG = 'Y' THEN
      L_REQUEST := L_REQUEST || '"customer_full_name":"' ||
                   P_CUSTOMER_FULL_NAME || '",';
    END IF;
  
    IF P_BRANCH_CODE IS NOT NULL AND P_BRANCH_CODE_FLG = 'Y' THEN
      L_REQUEST := L_REQUEST || '"branch_code":"' || P_BRANCH_CODE || '",';
    END IF;
  
    IF P_ACCOUNT_CURRENCY IS NOT NULL AND P_ACCOUNT_CURRENCY_FLG = 'Y' THEN
      L_REQUEST := L_REQUEST || '"account_currency":"' ||
                   P_ACCOUNT_CURRENCY || '",';
    END IF;
  
    IF P_ACCOUNT_NUMBER IS NOT NULL AND P_ACCOUNT_NUMBER_FLG = 'Y' THEN
      L_REQUEST := L_REQUEST || '"account_number":"' || P_MASKED_ACC_NO || '",';
    END IF;
  
    L_REQUEST := L_REQUEST || '"URL":"' || P_END_POINT_URL || '",' ||
                 '"AC_ENTRY_SR_NO":"' || P_AC_ENTRY_SR_NO ||
                 '","requestid":"' || P_REQUEST_ID || '"}';
  
    RETURN L_REQUEST;
  EXCEPTION
    WHEN OTHERS THEN
      RETURN NULL;
  END;

  PROCEDURE PR_POPULATE_EXT_TXNS IS
    TYPE TY_EXT_TXNS IS RECORD(
      MODULE                 TB_TXN_ETL.MODULE%TYPE,
      TRN_REF_NO             TB_TXN_ETL.TRN_REF_NO%TYPE,
      AC_ENTRY_SR_NO         TB_TXN_ETL.AC_ENTRY_SR_NO%TYPE,
      CUSTOMER_NO            TB_CUSTOMER_DETAILS_EXT.CUSTOMER_NUMBER%TYPE,
      CUSTOMER_FULL_NAME     TB_CUSTOMER_DETAILS_EXT.CUSTOMER_FULL_NAME%TYPE,
      AC_BRANCH              VARCHAR2(200),
      AC_NO                  TB_TXN_ETL.AC_NO%TYPE,
      ACCOUNT_CCY            TB_CUSTOMER_DETAILS_EXT.ACCOUNT_CURRENCY%TYPE,
      DR_CR                  TB_TXN_ETL.DR_CR%TYPE,
      AVAIL_BAL              TB_TXN_ETL.AVAIL_BAL%TYPE,
      LEDGER_BAL             TB_TXN_ETL.LEDGER_BAL%TYPE,
      TRN_BRN                VARCHAR2(200),
      TRN_CCY                TB_TXN_ETL.TRN_CCY%TYPE,
      TRN_AMT                TB_TXN_ETL.TRN_AMT%TYPE,
      TRN_CODE               TB_TXN_ETL.TRN_CODE%TYPE,
      NARRATIVE              TB_TXN_ETL.NARRATIVE%TYPE,
      INSTRUMENT             TB_TXN_ETL.INSTRUMENT%TYPE,
      TRN_DATE               TB_TXN_ETL.TRN_DATE%TYPE,
      VALUE_DATE             TB_TXN_ETL.VALUE_DATE%TYPE,
      EVENT                  TB_TXN_ETL.EVENT%TYPE,
      MASKED_ACC_NO          TB_CUSTOMER_DETAILS_EXT.MASKED_ACC_NO%TYPE,
      EXT_SHOW_BALANCE       TB_CUSTOMER_DETAILS_EXT.EXT_SHOW_BALANCE%TYPE,
      EXT_CR                 TB_CUSTOMER_DETAILS_EXT.EXT_CR%TYPE,
      EXT_CR_LIMIT           TB_CUSTOMER_DETAILS_EXT.EXT_CR_LIMIT%TYPE,
      EXT_DR                 TB_CUSTOMER_DETAILS_EXT.EXT_DR%TYPE,
      EXT_DR_LIMIT           TB_CUSTOMER_DETAILS_EXT.EXT_DR_LIMIT%TYPE,
      EXT_ACC_MASK           TB_CUSTOMER_DETAILS_EXT.EXT_ACC_MASK%TYPE,
      FLEX_TIME              TB_TXN_ETL.FLEX_TIME%TYPE,
      XREF                   VARCHAR2(50),
      TRN_REF_NO_FLG         CHAR(1),
      DR_CR_FLG              CHAR(1),
      TRN_BRN_FLG            CHAR(1),
      TRN_CCY_FLG            CHAR(1),
      TRN_AMT_FLG            CHAR(1),
      INSTRUMENT_FLG         CHAR(1),
      TRN_DATE_FLG           CHAR(1),
      VALUE_DATE_FLG         CHAR(1),
      AVAIL_BAL_FLG          CHAR(1),
      LEDGER_BAL_FLG         CHAR(1),
      NARRATIVE_FLG          CHAR(1),
      FLEX_TIME_FLG          CHAR(1),
      CUSTOMER_NUMBER_FLG    CHAR(1),
      CUSTOMER_FULL_NAME_FLG CHAR(1),
      BRANCH_CODE_FLG        CHAR(1),
      ACCOUNT_CURRENCY_FLG   CHAR(1),
      ACCOUNT_NUMBER_FLG     CHAR(1),
      END_POINT_URL          VARCHAR2(1000));
    TYPE TY_EXT_TXNS_TBL IS TABLE OF TY_EXT_TXNS;
    T     TY_EXT_TXNS_TBL;
    L_MSG VARCHAR2(4000);
    CURSOR C1 IS
      SELECT *
        FROM (SELECT E.MODULE,
                     E.TRN_REF_NO,
                     E.AC_ENTRY_SR_NO,
                     C.CUSTOMER_NUMBER,
                     C.CUSTOMER_FULL_NAME,
                     FN_GET_BRANCH_NAME(E.AC_BRANCH) AS AC_BRANCH,
                     E.AC_NO,
                     C.ACCOUNT_CURRENCY,
                     E.DR_CR,
                     E.AVAIL_BAL,
                     E.LEDGER_BAL,
                     FN_GET_BRANCH_NAME(E.TRN_BRN) AS TRN_BRN,
                     E.TRN_CCY,
                     E.TRN_AMT,
                     E.TRN_CODE,
                     E.NARRATIVE,
                     E.INSTRUMENT,
                     E.TRN_DATE,
                     E.VALUE_DATE,
                     E.EVENT,
                     C.MASKED_ACC_NO,
                     C.EXT_SHOW_BALANCE,
                     C.EXT_CR,
                     C.EXT_CR_LIMIT,
                     C.EXT_DR,
                     C.EXT_DR_LIMIT,
                     C.EXT_ACC_MASK,
                     E.FLEX_TIME,
                     NVL(PKG_EXT_UTILS.FN_GET_XREF(E.TRN_REF_NO),
                         E.TRN_REF_NO) AS XREF,
                     C.TRN_REF_NO AS TRN_REF_NO_FLG,
                     C.DR_CR AS DR_CR_FLG,
                     C.TRN_BRN AS TRN_BRN_FLG,
                     C.TRN_CCY AS TRN_CCY_FLG,
                     C.TRN_AMT AS TRN_AMT_FLG,
                     C.INSTRUMENT AS INSTRUMENT_FLG,
                     C.TRN_DATE AS TRN_DATE_FLG,
                     C.VALUE_DATE AS VALUE_DATE_FLG,
                     C.AVAIL_BAL AS AVAIL_BAL_FLG,
                     C.LEDGER_BAL AS LEDGER_BAL_FLG,
                     C.NARRATIVE AS NARRATIVE_FLG,
                     C.FLEX_TIME AS FLEX_TIME_FLG,
                     C.CUSTOMER_NO AS CUSTOMER_NUMBER_FLG,
                     C.FULL_NAME AS CUSTOMER_FULL_NAME_FLG,
                     C.BRN_CODE AS BRANCH_CODE_FLG,
                     C.ACCOUNT_CCY AS ACCOUNT_CURRENCY_FLG,
                     C.ACCOUNT_NO AS ACCOUNT_NUMBER_FLG,
                     C.END_POINT_URL
                FROM TB_TXN_ETL E, TB_CUSTOMER_DETAILS_EXT C
               WHERE IN_DATE = TRUNC(SYSDATE)
                 AND C.ACCOUNT_NUMBER = E.AC_NO
                 AND C.AUTH_STAT = 'A'
                 AND C.RECORD_STAT = 'O'
                 AND C.ALERT_ENABLED = 'Y'
                 AND C.EXT_ENABLED = 'Y'
                 AND ((E.DR_CR = 'C' AND C.EXT_CR = 'Y' AND
                     C.EXT_CR_LIMIT <= ABS(E.TRN_AMT)) OR
                     (E.DR_CR = 'D' AND C.EXT_DR = 'Y' AND
                     C.EXT_DR_LIMIT <= ABS(E.TRN_AMT)))
                 AND NOT EXISTS
               (SELECT AC_ENTRY_SR_NO
                        FROM TB_TXN_EXT_ALERT_LOG T
                       WHERE IN_DATE = TRUNC(SYSDATE)
                         AND T.AC_ENTRY_SR_NO = E.AC_ENTRY_SR_NO))
       WHERE ROWNUM <= 100;
    L_REQUEST       CLOB;
    L_JOB_LOG_ID    NUMBER;
    L_REC_CNT       NUMBER := 0;
    L_EXT_RECORD_ID NUMBER;
  BEGIN
  
    L_JOB_LOG_ID := SQ_RECORD_ID_EXT_LOG.NEXTVAL;
    INSERT INTO TB_JOB_RUN_LOG_EXT
      (JOB_ID, JOB_NAME, START_TIME)
    VALUES
      (L_JOB_LOG_ID, 'External Job', SYSDATE);
    COMMIT;
  
    OPEN C1;
    LOOP
      FETCH C1 BULK COLLECT
        INTO T; -- LIMIT 1000;
      EXIT WHEN T.COUNT = 0;
      IF T.COUNT > 0 THEN
        L_REC_CNT := L_REC_CNT + T.COUNT;
        FOR I IN T.FIRST .. T.LAST LOOP
          BEGIN
            L_EXT_RECORD_ID := SQ_RECORD_ID_EXT_LOG.NEXTVAL;
            L_REQUEST       := FN_FORM_REQUEST(P_TRN_REF_NO             => T(I).XREF, --T(I).TRN_REF_NO
                                               P_TRN_REF_NO_FLG         => T(I).TRN_REF_NO_FLG,
                                               P_DR_CR                  => T(I).DR_CR,
                                               P_DR_CR_FLG              => T(I).DR_CR_FLG,
                                               P_TRN_BRN                => T(I).TRN_BRN,
                                               P_TRN_BRN_FLG            => T(I).TRN_BRN_FLG,
                                               P_TRN_CCY                => T(I).TRN_CCY,
                                               P_TRN_CCY_FLG            => T(I).TRN_CCY_FLG,
                                               P_TRN_AMT                => T(I).TRN_AMT,
                                               P_TRN_AMT_FLG            => T(I).TRN_AMT_FLG,
                                               P_INSTRUMENT             => T(I).INSTRUMENT,
                                               P_INSTRUMENT_FLG         => T(I).INSTRUMENT_FLG,
                                               P_TRN_DATE               => T(I).TRN_DATE,
                                               P_TRN_DATE_FLG           => T(I).TRN_DATE_FLG,
                                               P_VALUE_DATE             => T(I).VALUE_DATE,
                                               P_VALUE_DATE_FLG         => T(I).VALUE_DATE_FLG,
                                               P_AVAIL_BAL              => T(I).AVAIL_BAL,
                                               P_AVAIL_BAL_FLG          => T(I).AVAIL_BAL_FLG,
                                               P_LEDGER_BAL             => T(I).LEDGER_BAL,
                                               P_LEDGER_BAL_FLG         => T(I).LEDGER_BAL_FLG,
                                               P_NARRATIVE              => T(I).NARRATIVE,
                                               P_NARRATIVE_FLG          => T(I).NARRATIVE_FLG,
                                               P_FLEX_TIME              => T(I).FLEX_TIME,
                                               P_FLEX_TIME_FLG          => T(I).FLEX_TIME_FLG,
                                               P_CUSTOMER_NUMBER        => T(I).CUSTOMER_NO,
                                               P_CUSTOMER_NUMBER_FLG    => T(I).CUSTOMER_NUMBER_FLG,
                                               P_CUSTOMER_FULL_NAME     => T(I).CUSTOMER_FULL_NAME,
                                               P_CUSTOMER_FULL_NAME_FLG => T(I).CUSTOMER_FULL_NAME_FLG,
                                               P_BRANCH_CODE            => T(I).AC_BRANCH,
                                               P_BRANCH_CODE_FLG        => T(I).BRANCH_CODE_FLG,
                                               P_ACCOUNT_CURRENCY       => T(I).ACCOUNT_CCY,
                                               P_ACCOUNT_CURRENCY_FLG   => T(I).ACCOUNT_CURRENCY_FLG,
                                               P_ACCOUNT_NUMBER         => T(I).AC_NO,
                                               P_MASKED_ACC_NO          => T(I).MASKED_ACC_NO,
                                               P_ACCOUNT_NUMBER_FLG     => T(I).ACCOUNT_NUMBER_FLG,
                                               P_END_POINT_URL          => T(I).END_POINT_URL,
                                               P_AC_ENTRY_SR_NO         => T(I).AC_ENTRY_SR_NO,
                                               P_REQUEST_ID             => L_EXT_RECORD_ID);
          EXCEPTION
            WHEN OTHERS THEN
              L_MSG := SQLERRM;
              INSERT INTO TB_EXCEPTION_LOG_EXT
                (ACC_SR_NO, ERR_OBJ, MSG)
              VALUES
                (T(I).AC_ENTRY_SR_NO,
                 'PKG_EXT_UTILS.PR_POPULATE_EXT_TXNS BUILDING REQUEST',
                 L_MSG);
              COMMIT;
          END;
        
          BEGIN
            INSERT INTO TB_TXN_EXT_ALERT_LOG
              (ID, AC_ENTRY_SR_NO, REQUEST, PROCESS_STATUS)
            VALUES
              (L_EXT_RECORD_ID, T(I).AC_ENTRY_SR_NO, L_REQUEST, 'U');
            COMMIT;
          EXCEPTION
            WHEN OTHERS THEN
              L_MSG := SQLERRM;
              INSERT INTO TB_EXCEPTION_LOG_EXT
                (ACC_SR_NO, ERR_OBJ, MSG)
              VALUES
                (T(I).AC_ENTRY_SR_NO,
                 'PKG_EXT_UTILS.PR_POPULATE_EXT_TXNS INSERTING',
                 L_MSG);
              COMMIT;
          END;
        END LOOP;
      END IF;
    END LOOP;
    CLOSE C1;
  
    UPDATE TB_JOB_RUN_LOG_EXT
       SET END_TIME = SYSDATE, NO_OF_RECORDS = L_REC_CNT
     WHERE JOB_ID = L_JOB_LOG_ID;
    COMMIT;
  
  EXCEPTION
    WHEN OTHERS THEN
      L_MSG := SQLERRM;
      INSERT INTO TB_EXCEPTION_LOG_EXT
        (ACC_SR_NO, ERR_OBJ, MSG)
      VALUES
        (1, 'PKG_EXT_UTILS.PR_POPULATE_EXT_TXNS WOT', L_MSG);
      COMMIT;
  END;

  PROCEDURE PR_CALL_URL(P_REQUEST  IN CLOB,
                        P_URL      IN VARCHAR2,
                        P_RESPONSE OUT VARCHAR2) IS
    REQ        UTL_HTTP.REQ;
    RES        UTL_HTTP.RESP;
    BUFFER     VARCHAR2(32767);
    CONTENT    VARCHAR2(32767) := '';
    L_RESPONSE VARCHAR2(32767);
    L_MSG      VARCHAR2(4000);
  BEGIN
  
    CONTENT := P_REQUEST;
  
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
        ('', '', 'PKG_EXT_UTILSSS ', SUBSTR(L_RESPONSE, 1, 1000));
      COMMIT;
    
      UTL_HTTP.END_RESPONSE(RES);
    EXCEPTION
      WHEN UTL_HTTP.END_OF_BODY THEN
        UTL_HTTP.END_RESPONSE(RES);
      WHEN OTHERS THEN
        L_MSG      := SQLERRM;
        P_RESPONSE := 'Wott ' || L_MSG;
    END;
    DBMS_OUTPUT.PUT_LINE('PACKAGE RESPONSE=> ' || L_RESPONSE);
    P_RESPONSE := L_RESPONSE;
    --    P_RESPONSE := REGEXP_SUBSTR(L_RESPONSE, '\"(.*?)\"', 1, 2, NULL, 1);
    --    DBMS_OUTPUT.PUT_LINE('PACKAGE RESPONSE1=> '||P_RESPONSE);
  EXCEPTION
    WHEN OTHERS THEN
      L_MSG      := SQLERRM;
      P_RESPONSE := 'WOT ' || L_MSG;
  END;

  PROCEDURE PR_SUBMIT_EXT_TXNS IS
    L_JOB    VARCHAR2(1000);
    L_JOB_ID NUMBER;
    L_CNT1   NUMBER := 0;
  
  BEGIN
    SELECT COUNT(1)
      INTO L_CNT1
      FROM USER_JOBS
     WHERE TRIM(WHAT) =
           TRIM('BEGIN PKG_EXT_UTILS.PR_POPULATE_EXT_TXNS; END;');
  
    IF L_CNT1 = 0 THEN
      L_JOB := 'BEGIN PKG_EXT_UTILS.PR_POPULATE_EXT_TXNS; END;';
      DBMS_OUTPUT.PUT_LINE(L_JOB);
      DBMS_JOB.SUBMIT(L_JOB_ID, L_JOB);
      COMMIT;
    END IF;
  END;

  FUNCTION FN_GET_XREF(P_TRN_REF_NO IN VARCHAR2) RETURN VARCHAR2 IS
    L_XREF VARCHAR2(50);
  BEGIN
    SELECT DISTINCT EXTERNAL_REF_NO
      INTO L_XREF
      FROM ACTBS_DAILY_LOG
     WHERE TRN_REF_NO = P_TRN_REF_NO
       AND EXTERNAL_REF_NO IS NOT NULL;
    RETURN L_XREF;
  EXCEPTION
    WHEN OTHERS THEN
      RETURN NULL;
  END;

END;
/