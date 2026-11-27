CREATE OR REPLACE PACKAGE PKG_GET_BALANCE_NARRATIVE IS
  FUNCTION FN_GET_AVLBAL(P_ACC_NO IN VARCHAR2, P_BRANCH IN VARCHAR2)
    RETURN NUMBER;
  FUNCTION FN_GET_CURBAL(P_ACC_NO IN VARCHAR2, P_BRANCH IN VARCHAR2)
    RETURN NUMBER;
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
                            P_RELATED_REF      IN VARCHAR2) RETURN VARCHAR2;
  FUNCTION FN_GET_NARRTIVE_ATMPOS(P_XREF     IN VARCHAR2,
                                  P_PRODUCT  VARCHAR2,
                                  P_DR_CR    VARCHAR2,
                                  P_TRN_CODE VARCHAR2) RETURN VARCHAR2;
END;
/

