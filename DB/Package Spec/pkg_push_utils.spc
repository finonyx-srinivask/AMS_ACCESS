CREATE OR REPLACE PACKAGE PKG_PUSH_UTILS IS
  PROCEDURE PR_REGISTER_DEVICE(P_CUSTOMER_NO       IN STTMS_CUSTOMER.CUSTOMER_NO%TYPE,
                               P_DEVICE_ID         VARCHAR2,
                               P_REGISTRATION_TIME VARCHAR2,
                               P_RESPONSE          OUT VARCHAR2);
  PROCEDURE PR_POPULATE_PUSH_TXNS(P_JOB_ID VARCHAR2);
  PROCEDURE PR_SUBMIT_PUSH_TXNS;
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
    RETURN VARCHAR2;
END;
/

