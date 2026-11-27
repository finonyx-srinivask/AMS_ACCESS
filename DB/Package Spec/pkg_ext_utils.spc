CREATE OR REPLACE PACKAGE PKG_EXT_UTILS IS
  PROCEDURE PR_POPULATE_EXT_TXNS;
  FUNCTION FN_GET_BRANCH_NAME(P_BRANCH_CODE IN VARCHAR2) RETURN VARCHAR2;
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
    RETURN CLOB;

  PROCEDURE PR_CALL_URL(P_REQUEST  IN CLOB,
                        P_URL      IN VARCHAR2,
                        P_RESPONSE OUT VARCHAR2);
  PROCEDURE PR_SUBMIT_EXT_TXNS;
  FUNCTION FN_GET_XREF(P_TRN_REF_NO IN VARCHAR2) RETURN VARCHAR2;
END;
/