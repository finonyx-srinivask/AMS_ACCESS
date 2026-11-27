CREATE OR REPLACE PACKAGE PKG_EMAIL_UTILS IS
  PROCEDURE PR_POPULATE_EMAIL_TXNS(P_JOB_ID NUMBER);
  PROCEDURE PR_POPULATE_EMAIL_TXNS_HNC(P_JOB_ID NUMBER);
  PROCEDURE PR_SUBMIT_EMAIL_TXNS;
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
                          P_RESPONSE       OUT VARCHAR2);
  PROCEDURE PR_POPULATE_EMAIL_TXNS_BACKLOG(P_JOB_ID NUMBER);
  FUNCTION FN_GET_LAST10_TXNS(P_AC_NO IN VARCHAR2)
  RETURN TYP_TB_LAST10_TXNS
  PIPELINED;
END;
/

