CREATE OR REPLACE PACKAGE BODY PKG_UTILS IS

  PROCEDURE PR_UPDATE_SMS_BACKLOG IS
    L_MSG VARCHAR2(1000);
  BEGIN
    UPDATE TB_TXN_SMS_ALERT_LOG
       SET IN_DATE = TRUNC(SYSDATE)
     WHERE IN_DATE = TRUNC(SYSDATE) - 1
       AND SMS_STATUS = 'U';
    COMMIT;
  EXCEPTION
    WHEN OTHERS THEN
      INSERT INTO TB_EXCEPTION_LOG
        (ERROR_COD, PROCESS, ERROR_MSG, ERROR_OBJECT, ERROR_DATE)
      VALUES
        ('PKG_UTILS', 'PR_UPDATE_SMS_BACKLOG', L_MSG, 'PKG_UTILS', SYSDATE);
      COMMIT;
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
                             NVL(SUBSTR(WEBSERVE.FN_GET_DESC@FCUBS2(A.MODULE,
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
                        FROM ACVW_ALL_AC_ENTRIES@FCUBS2 A
                       WHERE TRN_DT >= TRUNC(SYSDATE) - 30
                         AND A.AC_NO = P_AC_NO
                         AND A.EVENT NOT IN ('REVL')
                         AND TRN_CODE NOT IN
                             ('DTI', 'VAT', 'DIN', 'MSD', 'MCD', 'REV')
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
  END;
END;
/

