CREATE OR REPLACE FUNCTION fn_get_last10_txns_new2(P_AC_NO IN VARCHAR2,P_ACBRANCH IN VARCHAR2)
  RETURN TYP_TB_LAST10_TXNS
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
                           NVL(SUBSTR(WEBSERVE.FN_GET_DESC/*@FCUBS*/(A.MODULE,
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
                           DRCR_IND AS TRANX_TYPE,
                           A.AC_BRANCH TRANX_BRANCH
                      FROM FCUBSLIVE.ACVW_ALL_AC_ENTRIES/*@FCUBS*/ A
                     WHERE ac_branch = P_ACBRANCH 
                     AND TRN_DT >= TRUNC(SYSDATE) - 30
                       AND A.AC_NO = P_AC_NO
                       AND A.EVENT NOT IN ('REVL')
                       AND TRN_CODE NOT IN
                           ('DTI', 'VAT', 'DIN', 'MSD', 'MCD', 'REV','PLF','CIN')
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
    DBMS_OUTPUT.PUT_LINE(SQLERRM) ;
END;
/

