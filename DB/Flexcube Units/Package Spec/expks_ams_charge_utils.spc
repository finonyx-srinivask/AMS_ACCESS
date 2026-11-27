CREATE OR REPLACE PACKAGE EXPKS_AMS_CHARGE_UTILS IS
  FUNCTION FN_MAIN(P_ACCOUNT_NO  IN VARCHAR2,
                   P_BRANCH_CODE IN VARCHAR2,
                   P_TXN_AMOUNT  IN NUMBER,
                   P_ACC_CCY     IN VARCHAR2,
                   P_TRN_REF_NO  OUT VARCHAR2,
                   P_ERR_CODE    OUT VARCHAR2,
                   P_ERR_PARAM   OUT VARCHAR2) RETURN BOOLEAN;

  FUNCTION FN_VALIDATE_ACCOUNT(P_ACCOUNT_NO  IN VARCHAR2,
                               P_BRANCH_CODE IN VARCHAR2,
                               P_ERR_CODE    OUT VARCHAR2,
                               P_ERR_PARAM   OUT VARCHAR2) RETURN BOOLEAN;

  FUNCTION FN_POST_ACCOUNTING(P_ACCOUNT_NO    IN VARCHAR2,
                              P_BRANCH_CODE   IN VARCHAR2,
                              P_TXN_AMOUNT    IN NUMBER,
                              P_ACC_CCY       IN VARCHAR2,
                              P_ACCOUNT_CLASS IN VARCHAR2,
                              P_TRN_REF_NO    IN OUT VARCHAR2,
                              P_EXT_REF_NO    IN VARCHAR2,
                              P_CHG_AMT       OUT NUMBER,
                              P_ERR_CODE      OUT VARCHAR2,
                              P_ERR_PARAM     OUT VARCHAR2) RETURN BOOLEAN;
  FUNCTION FN_GET_TRN_REF_NO RETURN VARCHAR2;
  PROCEDURE PR_POPULATE_NARRATIVE(P_TRN_REF_NO IN VARCHAR2,
                                  P_NARRATION  IN VARCHAR2);
END; 