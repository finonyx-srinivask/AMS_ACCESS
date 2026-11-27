CREATE OR REPLACE PACKAGE BODY PKG_GET_BALANCE_NARRATIVE IS
  FUNCTION FN_GET_AVLBAL(P_ACC_NO IN VARCHAR2, P_BRANCH IN VARCHAR2)
    RETURN NUMBER AS
    L_AVL_BAL NUMBER;
  BEGIN
    L_AVL_BAL := CASAPKS.FN_POPULATE_NET_BALANCE@FCUBS2(P_ACC_NO, P_BRANCH);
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
      FROM STTM_CUST_ACCOUNT@FCUBS2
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
    SELECT WEBSERVE.FN_GET_DESC@FCUBS2(P_MODULE,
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

  FUNCTION FN_GET_NARRTIVE_ATMPOS(P_XREF     IN VARCHAR2,
                                  P_PRODUCT  VARCHAR2,
                                  P_DR_CR    VARCHAR2,
                                  P_TRN_CODE VARCHAR2) RETURN VARCHAR2 AS
    L_RET_VAL   VARCHAR2(1000);
    L_RET_VAL2  VARCHAR2(1000);
    L_PROD_TYPE CHAR(1);
  BEGIN
    L_PROD_TYPE := SUBSTR(P_PRODUCT, 1, 1);
  
    L_RET_VAL := CASE L_PROD_TYPE
                   WHEN 'A' THEN
                    'ATM '
                   WHEN 'P' THEN
                    'POS '
                   WHEN 'W' THEN
                    'POS/WEB PMT '
                 END;
  
    IF L_PROD_TYPE IN ('A', 'P') THEN
      SELECT DECODE(P_DR_CR, 'D', 'WDL ', 'DEP ') || '@' || TERM_ID || ' ' ||
             REGEXP_REPLACE(TERM_ADDR, '\s{2,}', ' ') || ' REF:' || STAN || '/' || RRN
        INTO L_RET_VAL2
        FROM FCUBSLIVE.SWTB_TXN_LOG
       WHERE XREF = P_XREF;
    ELSE
      SELECT REGEXP_REPLACE(TERM_ADDR, '\s{2,}', ' ')
        INTO L_RET_VAL2
        FROM FCUBSLIVE.SWTB_TXN_LOG
       WHERE XREF = P_XREF;
    END IF;
  
    L_RET_VAL := L_RET_VAL || UPPER(L_RET_VAL2);
    RETURN L_RET_VAL;
  
  EXCEPTION
    WHEN OTHERS THEN
      BEGIN
        SELECT TRN_DESC
          INTO L_RET_VAL
          FROM FCUBSLIVE.STTM_TRN_CODE
         WHERE TRN_CODE = P_TRN_CODE;
        RETURN L_RET_VAL;
      EXCEPTION
        WHEN NO_DATA_FOUND THEN
          L_RET_VAL := NULL;
          RETURN L_RET_VAL;
      END;
      RETURN '';
  END;
END;
/

