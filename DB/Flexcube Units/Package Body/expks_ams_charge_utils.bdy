CREATE OR REPLACE PACKAGE BODY EXPKS_AMS_CHARGE_UTILS IS
  FUNCTION FN_MAIN(P_ACCOUNT_NO  IN VARCHAR2,
                   P_BRANCH_CODE IN VARCHAR2,
                   P_TXN_AMOUNT  IN NUMBER,
                   P_ACC_CCY     IN VARCHAR2,
                   P_TRN_REF_NO  OUT VARCHAR2,
                   P_ERR_CODE    OUT VARCHAR2,
                   P_ERR_PARAM   OUT VARCHAR2) RETURN BOOLEAN IS
  BEGIN
    RETURN TRUE;
  END;

  FUNCTION FN_VALIDATE_ACCOUNT(P_ACCOUNT_NO  IN VARCHAR2,
                               P_BRANCH_CODE IN VARCHAR2,
                               P_ERR_CODE    OUT VARCHAR2,
                               P_ERR_PARAM   OUT VARCHAR2) RETURN BOOLEAN IS
    L_AC_STAT_NO_DR   CHAR(1);
    L_AC_STAT_BLOCK   CHAR(1);
    L_AC_STAT_DORMANT CHAR(1);
    L_RECORD_STAT     CHAR(1);
    L_AUTH_STAT       CHAR(1);
  BEGIN
    SELECT AC_STAT_NO_DR,
           AC_STAT_BLOCK,
           AC_STAT_DORMANT,
           RECORD_STAT,
           AUTH_STAT
      INTO L_AC_STAT_NO_DR,
           L_AC_STAT_BLOCK,
           L_AC_STAT_DORMANT,
           L_RECORD_STAT,
           L_AUTH_STAT
      FROM STTMS_CUST_ACCOUNT
     WHERE CUST_AC_NO = P_ACCOUNT_NO
       AND BRANCH_CODE = P_BRANCH_CODE;
  
    /*IF L_AUTH_STAT = 'U' THEN
      P_ERR_CODE  := 'UNAUTH';
      P_ERR_PARAM := 'Account is in Un Auth';
      RETURN FALSE;
    END IF;*/
  
    IF L_RECORD_STAT = 'C' THEN
      P_ERR_CODE  := 'CLOSED';
      P_ERR_PARAM := 'Account Closed';
      RETURN FALSE;
    END IF;
  
    /*IF L_AC_STAT_DORMANT = 'Y' THEN
      P_ERR_CODE  := 'DORMANT';
      P_ERR_PARAM := 'Account Dormant';
      RETURN FALSE;
    END IF;
    
    /*IF L_AC_STAT_NO_DR = 'Y' THEN
      P_ERR_CODE  := 'NODR';
      P_ERR_PARAM := 'Marked for no Debit';
      RETURN FALSE;
    END IF;*/
  
    IF L_AC_STAT_BLOCK = 'Y' THEN
      P_ERR_CODE  := 'FROZEN';
      P_ERR_PARAM := 'Account is Frozen';
      RETURN FALSE;
    END IF;
  
    IF P_ERR_CODE IS NULL THEN
      P_ERR_CODE  := 'VALID';
      P_ERR_PARAM := 'Validation Successful';
    END IF;
  
    /*BEGIN
      UPDATE EXTB_ATMCARD_TIME_LOG A
         SET A.VALIDATION_OUT = SYSDATE
       WHERE A.CUST_AC_NO = P_ACCOUNT_NO
         AND A.BRANCH_CODE = P_BRANCH_CODE;
      COMMIT;
    EXCEPTION
      WHEN OTHERS THEN
        DBG('FN_VALIDATE_ACCOUNT: FAILED IN UPDATING IN LOG TABLE...');
    END;*/
    RETURN TRUE;
  END FN_VALIDATE_ACCOUNT;

  FUNCTION FN_POST_ACCOUNTING(P_ACCOUNT_NO    IN VARCHAR2,
                              P_BRANCH_CODE   IN VARCHAR2,
                              P_TXN_AMOUNT    IN NUMBER,
                              P_ACC_CCY       IN VARCHAR2,
                              P_ACCOUNT_CLASS IN VARCHAR2,
                              P_TRN_REF_NO    IN OUT VARCHAR2,
                              P_EXT_REF_NO    IN VARCHAR2,
                              P_CHG_AMT       OUT NUMBER,
                              P_ERR_CODE      OUT VARCHAR2,
                              P_ERR_PARAM     OUT VARCHAR2) RETURN BOOLEAN IS
    --    L_COLLECTED_AMT   NUMBER := 0;
    L_AVL_BAL       NUMBER := 0;
    L_INIT_ACC_HOFF ACTBS_HANDOFF%ROWTYPE;
    L_ACC_HOFF      ACPKSS.TBL_ACHOFF;
    --    L_EVENT_SR_NO     CSTBS_CONTRACT_EVENT_LOG.EVENT_SEQ_NO%TYPE;
    L_EVENT     ACTBS_DAILY_LOG.EVENT%TYPE := 'INIT';
    L_MISHEAD   ACTBS_DAILY_LOG.MIS_HEAD%TYPE := '';
    L_ERR_CODE  VARCHAR2(100);
    L_ERR_PARAM VARCHAR2(200);
    --    L_EXCH_RATE       ACTB_DAILY_LOG.EXCH_RATE%TYPE := '';
    L_MIN_BAL         NUMBER := 0;
    L_TAX             NUMBER := 0;
    L_INCOME          NUMBER := 0;
    L_CHG_AMT         NUMBER := 0;
    L_TRN_REF_NO      ACTBS_DAILY_LOG.TRN_REF_NO%TYPE;
    L_FINANCIAL_CYCLE ACTBS_DAILY_LOG.FINANCIAL_CYCLE%TYPE;
    L_PERIOD_CODE     ACTBS_DAILY_LOG.PERIOD_CODE%TYPE;
  BEGIN
    CVPKSS_UTILS.PR_INIT_GLOBAL_VARIABLES();
    GLOBAL.PR_INIT(P_BRANCH_CODE, 'SMSALERTUSER');
    --    GLOBAL.PR_INIT(P_BRANCH_CODE, 'SYSTEM');
    GLOBAL.SET_FUNC_TYPE('B');
    BEGIN
      SELECT CURRENT_CYCLE, CURRENT_PERIOD
        INTO L_FINANCIAL_CYCLE, L_PERIOD_CODE
        FROM STTM_BRANCH
       WHERE BRANCH_CODE = GLOBAL.CURRENT_BRANCH;
    
      L_TRN_REF_NO := P_TRN_REF_NO;
    
      L_INIT_ACC_HOFF := NULL;
      -------------------------------------------------------------------------------
      L_ACC_HOFF(1) := L_INIT_ACC_HOFF;
      L_ACC_HOFF(1).TRN_REF_NO := L_TRN_REF_NO;
      L_ACC_HOFF(1).MODULE := 'DE';
      L_ACC_HOFF(1).EVENT_SR_NO := 1;
      L_ACC_HOFF(1).EVENT := L_EVENT;
      L_ACC_HOFF(1).AC_BRANCH := P_BRANCH_CODE;
      L_ACC_HOFF(1).AC_NO := P_ACCOUNT_NO;
      L_ACC_HOFF(1).AC_CCY := P_ACC_CCY;
      L_ACC_HOFF(1).DRCR_IND := 'D';
      L_ACC_HOFF(1).TRN_CODE := 'SAC';
      L_ACC_HOFF(1).AMOUNT_TAG := 'TXN_AMT';
      L_ACC_HOFF(1).FCY_AMOUNT := NULL;
      L_ACC_HOFF(1).EXCH_RATE := NULL;
      L_ACC_HOFF(1).RELATED_CUSTOMER := '';
      L_ACC_HOFF(1).RELATED_ACCOUNT := '';
      L_ACC_HOFF(1).TRN_DT := GLOBAL.APPLICATION_DATE;
      L_ACC_HOFF(1).VALUE_DT := GLOBAL.APPLICATION_DATE;
      L_ACC_HOFF(1).INSTRUMENT_CODE := '';
      L_ACC_HOFF(1).NETTING_IND := 'N';
      L_ACC_HOFF(1).USER_ID := GLOBAL.USER_ID;
      L_ACC_HOFF(1).MIS_HEAD := L_MISHEAD;
      L_ACC_HOFF(1).RELATED_REFERENCE := 'AMSCHARGE';
      L_ACC_HOFF(1).BATCH_NO := '';
      L_ACC_HOFF(1).FINANCIAL_CYCLE := L_FINANCIAL_CYCLE;
      L_ACC_HOFF(1).PERIOD_CODE := L_PERIOD_CODE;
      L_ACC_HOFF(1).EXTERNAL_REF_NO := P_EXT_REF_NO;
      -----------------------------------------------------------------------------
      L_ACC_HOFF(2) := L_INIT_ACC_HOFF;
      L_ACC_HOFF(2).TRN_REF_NO := L_TRN_REF_NO;
      L_ACC_HOFF(2).MODULE := 'DE';
      L_ACC_HOFF(2).EVENT_SR_NO := 1;
      L_ACC_HOFF(2).EVENT := L_EVENT;
      L_ACC_HOFF(2).AC_BRANCH := P_BRANCH_CODE;
      L_ACC_HOFF(2).AC_NO := '420199940';
      L_ACC_HOFF(2).AC_CCY := P_ACC_CCY;
      L_ACC_HOFF(2).DRCR_IND := 'C';
      L_ACC_HOFF(2).TRN_CODE := 'SAC';
      L_ACC_HOFF(2).AMOUNT_TAG := 'OFS_AMT';
      L_ACC_HOFF(2).FCY_AMOUNT := NULL;
      L_ACC_HOFF(2).EXCH_RATE := NULL;
      L_ACC_HOFF(2).RELATED_CUSTOMER := '';
      L_ACC_HOFF(2).RELATED_ACCOUNT := P_ACCOUNT_NO;
      L_ACC_HOFF(2).TRN_DT := GLOBAL.APPLICATION_DATE;
      L_ACC_HOFF(2).VALUE_DT := GLOBAL.APPLICATION_DATE;
      L_ACC_HOFF(2).INSTRUMENT_CODE := '';
      L_ACC_HOFF(2).NETTING_IND := 'N';
      L_ACC_HOFF(2).USER_ID := GLOBAL.USER_ID;
      L_ACC_HOFF(2).MIS_HEAD := L_MISHEAD;
      L_ACC_HOFF(2).RELATED_REFERENCE := 'AMSCHARGE';
      L_ACC_HOFF(2).BATCH_NO := '';
      L_ACC_HOFF(2).FINANCIAL_CYCLE := L_FINANCIAL_CYCLE;
      L_ACC_HOFF(2).PERIOD_CODE := L_PERIOD_CODE;
      L_ACC_HOFF(2).EXTERNAL_REF_NO := P_EXT_REF_NO;
      --------------------------------------------------------------------------------      
      L_ACC_HOFF(3) := L_INIT_ACC_HOFF;
      L_ACC_HOFF(3).TRN_REF_NO := L_TRN_REF_NO;
      L_ACC_HOFF(3).MODULE := 'DE';
      L_ACC_HOFF(3).EVENT_SR_NO := 1;
      L_ACC_HOFF(3).EVENT := L_EVENT;
      L_ACC_HOFF(3).AC_BRANCH := P_BRANCH_CODE;
      L_ACC_HOFF(3).AC_NO := '250081600';
      L_ACC_HOFF(3).AC_CCY := P_ACC_CCY;
      L_ACC_HOFF(3).DRCR_IND := 'C';
      L_ACC_HOFF(3).TRN_CODE := 'SAC';
      L_ACC_HOFF(3).AMOUNT_TAG := 'OFS_AMT';
      L_ACC_HOFF(3).FCY_AMOUNT := NULL;
      L_ACC_HOFF(3).EXCH_RATE := NULL;
      L_ACC_HOFF(3).RELATED_CUSTOMER := '';
      L_ACC_HOFF(3).RELATED_ACCOUNT := P_ACCOUNT_NO;
      L_ACC_HOFF(3).TRN_DT := GLOBAL.APPLICATION_DATE;
      L_ACC_HOFF(3).VALUE_DT := GLOBAL.APPLICATION_DATE;
      L_ACC_HOFF(3).INSTRUMENT_CODE := '';
      L_ACC_HOFF(3).NETTING_IND := 'N';
      L_ACC_HOFF(3).USER_ID := GLOBAL.USER_ID;
      L_ACC_HOFF(3).MIS_HEAD := L_MISHEAD;
      L_ACC_HOFF(3).RELATED_REFERENCE := 'AMSCHARGE';
      L_ACC_HOFF(3).BATCH_NO := '';
      L_ACC_HOFF(3).FINANCIAL_CYCLE := L_FINANCIAL_CYCLE;
      L_ACC_HOFF(3).PERIOD_CODE := L_PERIOD_CODE;
      L_ACC_HOFF(3).EXTERNAL_REF_NO := P_EXT_REF_NO;
      --------------------------------------------------------------------------------
      --L_TRN_REF_NO := SQ_TRN_REF_NO.NEXTVAL;
    
      L_AVL_BAL := FCUBSLIVE.CASAPKS.FN_POPULATE_NET_BALANCE(P_ACCOUNT_NO,
                                                             P_BRANCH_CODE);
      /*BEGIN
        SELECT NVL(A.MIN_BALANCE, 0)
          INTO L_MIN_BAL
          FROM STTMS_ACCLS_CCY_BALANCES A
         WHERE ACCOUNT_CLASS = P_ACCOUNT_CLASS
              \*IN
              (SELECT B.ACCOUNT_CLASS
                 FROM STTM_CUST_ACCOUNT B
                WHERE B.CUST_AC_NO = P_ACCOUNT_NO)*\
           AND A.CCY_CODE = P_ACC_CCY;
      EXCEPTION
        WHEN OTHERS THEN
          L_MIN_BAL := 0;
      END;
      
      L_AVL_BAL := L_AVL_BAL - L_MIN_BAL;*/
      L_CHG_AMT := LEAST(P_TXN_AMOUNT, L_AVL_BAL);
    
      IF L_CHG_AMT <= 0 THEN
        -- Add All out Parameters
        P_CHG_AMT    := P_TXN_AMOUNT;
        P_TRN_REF_NO := '';
        P_ERR_CODE   := '51';
        P_ERR_PARAM  := 'Insufficient Funds';
        RETURN FALSE;
      END IF;
    
      L_INCOME := ROUND(L_CHG_AMT * 0.925, 2);
      L_TAX    := L_CHG_AMT - NVL(L_INCOME, 0);
    
      L_ACC_HOFF(1).LCY_AMOUNT := L_CHG_AMT;
      L_ACC_HOFF(2).LCY_AMOUNT := L_INCOME;
      L_ACC_HOFF(3).LCY_AMOUNT := L_TAX;
    
      ------------------------------------------------------------------- 
      IF NOT ACPKSS.FN_ACHANDOFF(L_TRN_REF_NO,
                                 1,
                                 GLOBAL.APPLICATION_DATE,
                                 L_ACC_HOFF,
                                 'B',
                                 'N', --SUSPENSE
                                 'Y', --BALANCING
                                 GLOBAL.USER_ID,
                                 L_ERR_CODE,
                                 L_ERR_PARAM) THEN
        P_ERR_CODE   := L_ERR_CODE;
        P_ERR_PARAM  := L_ERR_PARAM;
        P_CHG_AMT    := P_TXN_AMOUNT;
        P_TRN_REF_NO := '';
      
        RETURN FALSE;
      ELSE
        P_ERR_CODE  := '00';
        P_ERR_PARAM := 'Posted Successfully';
      
        P_CHG_AMT    := P_TXN_AMOUNT - L_CHG_AMT;
        P_TRN_REF_NO := L_TRN_REF_NO;
      END IF;
    EXCEPTION
      WHEN OTHERS THEN
        P_ERR_CODE  := 'EX-OTH-01';
        P_ERR_PARAM := SQLERRM;
        RETURN FALSE;
    END;
    /*BEGIN
      UPDATE EXTB_ATMCARD_TIME_LOG A
         SET A.POSTING_OUT = SYSDATE
       WHERE A.CUST_AC_NO = P_ACCOUNT_NO
         AND A.BRANCH_CODE = P_BRANCH_CODE;
      COMMIT;
    EXCEPTION
      WHEN OTHERS THEN
        DBG('FN_POST_ACCOUNTING: <OUT>FAILED IN UPDATING IN LOG TABLE...');
    END;*/
    RETURN TRUE;
  EXCEPTION
    WHEN OTHERS THEN
      P_ERR_CODE  := 'EX-OTH-01';
      P_ERR_PARAM := SQLERRM;
      RETURN FALSE;
  END;

  FUNCTION FN_GET_TRN_REF_NO RETURN VARCHAR2 IS
    L_TRN_REF_NO VARCHAR2(16);
    L_SERIAL     NUMBER;
    L_ERR_CODE   VARCHAR2(100);
  BEGIN
    GLOBAL.PR_INIT('099', 'SMSALERTUSER');
    IF NOT TRPKS.FN_GET_PRODUCT_REFNO(PBRANCHCODE  => GLOBAL.CURRENT_BRANCH,
                                      PPRODUCTCODE => 'MJRL',
                                      PDATE        => GLOBAL.APPLICATION_DATE,
                                      PSERIAL      => L_SERIAL,
                                      PREFERENCENO => L_TRN_REF_NO,
                                      PERRORCODE   => L_ERR_CODE) THEN
      L_TRN_REF_NO := '0';
    END IF;
    RETURN L_TRN_REF_NO;
  END;

  PROCEDURE PR_POPULATE_NARRATIVE(P_TRN_REF_NO IN VARCHAR2,
                                  P_NARRATION  IN VARCHAR2) IS
  BEGIN
    INSERT INTO CSTB_ADDL_TEXT
      (REFERENCE_NO, EVNT_SEQ_NO, ADDL_TEXT)
    VALUES
      (P_TRN_REF_NO, 1, P_NARRATION);
    COMMIT;
  EXCEPTION
    WHEN OTHERS THEN
      NULL;
  END;
END; 
