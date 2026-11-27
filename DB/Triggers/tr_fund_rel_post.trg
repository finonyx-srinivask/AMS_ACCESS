CREATE OR REPLACE TRIGGER TR_FUND_REL_POST
  BEFORE UPDATE OF POSTING_STATUS ON TB_CHARGE_POST
  REFERENCING NEW AS NEW OLD AS OLD
  FOR EACH ROW
  WHEN (OLD.POSTING_STATUS != 'B' AND NEW.POSTING_STATUS = 'B')
DECLARE
  L_MSG            VARCHAR2(2000);
  L_BALANCE_AMOUNT NUMBER := 0;
  L_TRN_REF_NO     TB_CHARGE_POST.TRN_REF_NO%TYPE;
  L_ERR_CODE       VARCHAR2(1000);
  L_ERR_MSG        VARCHAR2(1000);
  L_COLLECTED_AMT  NUMBER := 0;
  L_TOT_CHG        NUMBER := 0;

BEGIN
  L_TRN_REF_NO := :NEW.TRN_REF_NO;
  IF PKG_CHARGE_UTILS.FN_RELEASE_AMT_BLK(P_ACCOUNT_NO  => :NEW.AC_NO,
                                         P_BRANCH_CODE => :NEW.AC_BRANCH,
                                         P_BLOCK_NO    => :NEW.AMOUNT_BLOCK_NO,
                                         P_ERR_CODE    => :NEW.ERR_CODE,
                                         P_ERR_PARAM   => :NEW.ERR_MSG) THEN
    BEGIN
      IF FCUBSLIVE.EXPKS_AMS_CHARGE_UTILS.FN_POST_ACCOUNTING(P_ACCOUNT_NO    => :NEW.AC_NO,
                                                             P_BRANCH_CODE   => :NEW.AC_BRANCH,
                                                             P_TXN_AMOUNT    => :NEW.BLOCKED_AMT,
                                                             P_ACC_CCY       => :NEW.AC_CCY,
                                                             P_ACCOUNT_CLASS => :NEW.ACCOUNT_CLASS,
                                                             P_TRN_REF_NO    => L_TRN_REF_NO,
                                                             P_EXT_REF_NO    => :NEW.ID,
                                                             P_CHG_AMT       => :NEW.BALANCE_AMOUNT,
                                                             P_ERR_CODE      => L_ERR_CODE,
                                                             P_ERR_PARAM     => L_ERR_MSG) THEN
      
        :NEW.COLLECTED_AMOUNT := :OLD.COLLECTED_AMOUNT + :NEW.BLOCKED_AMT;
        :NEW.POSTED_DATE      := SYSDATE;
        L_COLLECTED_AMT       := :NEW.COLLECTED_AMOUNT;
        L_TOT_CHG             := :OLD.TOTAL_CHARGE;
        L_BALANCE_AMOUNT      := :OLD.TOTAL_CHARGE - :NEW.COLLECTED_AMOUNT;
        :NEW.BALANCE_AMOUNT   := L_BALANCE_AMOUNT;
        :NEW.POSTING_STATUS   := CASE L_BALANCE_AMOUNT
                                   WHEN 0 THEN
                                    'S'
                                   ELSE
                                    'P'
                                 END;
        :NEW.AMOUNT_BLOCK_NO  := NULL;
        :NEW.BLOCKED_AMT      := 0;
        --Add amount block no,block amount to history table and in insert statement
        --insert into posting History table
        BEGIN
          INSERT INTO TB_CHARGE_POST_HIST
            (ID,
             MEDIA,
             ALERT_CATEGORY,
             CUST_NO,
             AC_NO,
             AC_BRANCH,
             CHARGE_CLASS,
             AC_CCY,
             CHARGE_TYPE,
             ALERT_COUNT,
             FREE_NOTIFICATIONS,
             SLAB_VAL1,
             SLAB_CHG1,
             SLAB_VAL2,
             SLAB_CHG2,
             SLAB_VAL3,
             SLAB_CHG3,
             SLAB_VAL4,
             SLAB_CHG4,
             SLAB_VAL5,
             SLAB_CHG5,
             CHARGE_DATE,
             POSTED_DATE,
             CHARGE_FREQUENCY,
             FEE_OR_COUNT,
             TOTAL_CHARGE,
             COLLECTED_AMOUNT,
             BALANCE_AMOUNT,
             WAIVED_AMOUNT,
             TRN_REF_NO,
             ERR_CODE,
             ERR_MSG,
             DATE_TIME,
             POSTING_STATUS,
             AMOUNT_BLOCK_NO,
             BLOCKED_AMT)
          VALUES
            (:OLD.ID,
             :OLD.MEDIA,
             :NEW.ALERT_CATEGORY,
             :NEW.CUST_NO,
             :NEW.AC_NO,
             :NEW.AC_BRANCH,
             :NEW.CHARGE_CLASS,
             :NEW.AC_CCY,
             :NEW.CHARGE_TYPE,
             :NEW.ALERT_COUNT,
             :NEW.FREE_NOTIFICATIONS,
             :NEW.SLAB_VAL1,
             :NEW.SLAB_CHG1,
             :NEW.SLAB_VAL2,
             :NEW.SLAB_CHG2,
             :NEW.SLAB_VAL3,
             :NEW.SLAB_CHG3,
             :NEW.SLAB_VAL4,
             :NEW.SLAB_CHG4,
             :NEW.SLAB_VAL5,
             :NEW.SLAB_CHG5,
             :NEW.CHARGE_DATE,
             :NEW.POSTED_DATE,
             :NEW.CHARGE_FREQUENCY,
             :NEW.FEE_OR_COUNT,
             :NEW.TOTAL_CHARGE,
             :NEW.COLLECTED_AMOUNT,
             :NEW.BALANCE_AMOUNT,
             :NEW.WAIVED_AMOUNT,
             :NEW.TRN_REF_NO,
             :NEW.ERR_CODE,
             :NEW.ERR_MSG,
             :NEW.DATE_TIME,
             :NEW.POSTING_STATUS,
             :NEW.AMOUNT_BLOCK_NO,
             :NEW.BLOCKED_AMT);
        EXCEPTION
          WHEN OTHERS THEN
            L_MSG := SQLERRM;
            INSERT INTO TB_EXCEPTION_LOG_CHARGE
              (ERROR_OBJECT, ERROR_MSG)
            VALUES
              ('TR_FUND_REL_POST', 'WOT INS' || L_MSG);
        END;
      
      ELSE
        :NEW.POSTING_STATUS := 'P';
        :NEW.ERR_CODE       := L_ERR_CODE;
        :NEW.ERR_MSG        := L_ERR_MSG;
        --Re create amount block and update the block amount and block no
      
        IF NOT
            CASAPKS.FN_CREATE_AMOUNT_BLOCK(P_BRANCH_DATE    => GLOBAL.APPLICATION_DATE,
                                           P_ACC_BRANCH     => :NEW.AC_BRANCH,
                                           P_ACCOUNT        => :NEW.AC_NO,
                                           P_AMOUNT         => :NEW.BLOCKED_AMT,
                                           P_EFFECTIVE_DATE => GLOBAL.APPLICATION_DATE,
                                           P_EXPIRY_DATE    => NULL,
                                           P_REMARKS        => 'AMS Charge for ' ||
                                                               :NEW.CHARGE_DATE,
                                           P_ERROR_CODES    => :NEW.ERR_CODE,
                                           P_ERROR_PARAMS   => :NEW.ERR_MSG,
                                           P_BLOCK_NO       => :NEW.AMOUNT_BLOCK_NO) THEN
        
          INSERT INTO TB_EXCEPTION_LOG_AMTBLK_REL
            (ERROR_OBJECT, ERROR_MSG, AC_NO, CHARGE_DATE, AMOUNT_BLOCK_NO)
          VALUES
            ('TR_FUND_REL_POST1',
             :NEW.ERR_CODE || '~' || :NEW.ERR_MSG,
             :NEW.AC_NO,
             :NEW.CHARGE_DATE,
             :NEW.AMOUNT_BLOCK_NO);
        ELSE
          :NEW.POSTING_STATUS := CASE :NEW.BALANCE_AMOUNT - :NEW.BLOCKED_AMT
                                   WHEN 0 THEN
                                    'H'
                                   ELSE
                                    'P'
                                 END;
          :NEW.BALANCE_AMOUNT := :NEW.BALANCE_AMOUNT - :NEW.BLOCKED_AMT;
        
        END IF;
      
      END IF;
    EXCEPTION
      WHEN OTHERS THEN
        --Re create amount block and update the block amount and block no
      
        IF NOT
            CASAPKS.FN_CREATE_AMOUNT_BLOCK(P_BRANCH_DATE    => GLOBAL.APPLICATION_DATE,
                                           P_ACC_BRANCH     => :NEW.AC_BRANCH,
                                           P_ACCOUNT        => :NEW.AC_NO,
                                           P_AMOUNT         => :NEW.BLOCKED_AMT,
                                           P_EFFECTIVE_DATE => GLOBAL.APPLICATION_DATE,
                                           P_EXPIRY_DATE    => NULL,
                                           P_REMARKS        => 'AMS Charge for ' ||
                                                               :NEW.CHARGE_DATE,
                                           P_ERROR_CODES    => :NEW.ERR_CODE,
                                           P_ERROR_PARAMS   => :NEW.ERR_MSG,
                                           P_BLOCK_NO       => :NEW.AMOUNT_BLOCK_NO) THEN
        
          INSERT INTO TB_EXCEPTION_LOG_AMTBLK_REL
            (ERROR_OBJECT, ERROR_MSG, AC_NO, CHARGE_DATE, AMOUNT_BLOCK_NO)
          VALUES
            ('TR_FUND_REL_POST2',
             :NEW.ERR_CODE || '~' || :NEW.ERR_MSG,
             :NEW.AC_NO,
             :NEW.CHARGE_DATE,
             :NEW.AMOUNT_BLOCK_NO);
        ELSE
          :NEW.POSTING_STATUS := CASE :NEW.BALANCE_AMOUNT - :NEW.BLOCKED_AMT
                                   WHEN 0 THEN
                                    'H'
                                   ELSE
                                    'P'
                                 END;
          :NEW.BALANCE_AMOUNT := :NEW.BALANCE_AMOUNT - :NEW.BLOCKED_AMT;
        
        END IF;
    END;
  
  ELSE
    :NEW.POSTING_STATUS := 'P';
    INSERT INTO TB_EXCEPTION_LOG_AMTBLK_REL
      (ERROR_OBJECT, ERROR_MSG, AC_NO, CHARGE_DATE, AMOUNT_BLOCK_NO)
    VALUES
      ('TR_FUND_REL_POST RELEASING BLOCK',
       :NEW.ERR_CODE || '~' || :NEW.ERR_MSG,
       :NEW.AC_NO,
       :NEW.CHARGE_DATE,
       :NEW.AMOUNT_BLOCK_NO);
  END IF;
EXCEPTION
  WHEN OTHERS THEN
    L_MSG := SQLERRM;
    INSERT INTO TB_EXCEPTION_LOG_CHARGE
      (ERROR_OBJECT, ERROR_MSG)
    VALUES
      ('TR_FUND_REL_POST', 'WOT ' || L_MSG);
END TR_FUND_REL_POST;