CREATE OR REPLACE TRIGGER 
TR_TXN_POPULATE_SMS_MSG_BATCH
  BEFORE INSERT ON TB_TXN_SMS_ALERT_LOG
  FOR EACH ROW
    WHEN (NEW.Job_Id = 10)
DECLARE
  L_SMS_MSG     TB_MESSAGE_MAINT.SMS_MESSAGE%TYPE;
  L_SMS_HEADER  TB_MESSAGE_MAINT.SMS_HEADER%TYPE;
  L_BRANCH_NAME FCUBSLIVE.STTM_BRANCH.BRANCH_NAME%TYPE;
  L_DRCR        VARCHAR2(10);
  L_MSG         VARCHAR2(500);
BEGIN
   
    IF (:NEW.DR_CR = 'C' AND :NEW.SMS_CR = 'Y' AND
       :NEW.SMS_CR_LIMIT <= ABS(:NEW.TRN_AMT)) OR
       (:NEW.DR_CR = 'D' AND :NEW.SMS_DR = 'Y' AND
       :NEW.SMS_DR_LIMIT <= ABS(:NEW.TRN_AMT)) THEN  

 SELECT CASE
             WHEN :NEW.DR_CR = 'D' AND :NEW.EVENT <> 'REVR' THEN
              'Debit'
             WHEN :NEW.DR_CR = 'D' AND :NEW.EVENT = 'REVR' THEN
              'Credit'
             WHEN :NEW.DR_CR = 'C' AND :NEW.EVENT <> 'REVR' THEN
              'Credit'
             WHEN :NEW.DR_CR = 'C' AND :NEW.EVENT = 'REVR' THEN
              'Debit'
             ELSE
              ''
           END CASE
      INTO L_DRCR
      FROM DUAL;


    BEGIN
      SELECT SMS_HEADER, SMS_MESSAGE
        INTO L_SMS_HEADER, L_SMS_MSG
        FROM TB_MESSAGE_MAINT
       WHERE TBL_ID = 'DLYLOG'
         AND OPERATION = 'TRANSACTIONAL'
         AND LANG_CODE = NVL(:NEW.LANG_CODE, 'ENG')
         AND AUTH_STAT = 'A'
         AND RECORD_STAT = 'O'
         AND SHOW_BALANCE = NVL(:NEW.SMS_SHOW_BALANCE, 'Y')
         AND CUSTOMER_CATEGORY = NVL(:NEW.CUSTOMER_CATEGORY, 'OTHER');
    EXCEPTION
      WHEN OTHERS THEN
        L_MSG := SQLERRM;
        INSERT INTO TB_EXCEPTION_LOG A
        VALUES
          ('22',
           'TR_TXN_POPULATE_SMS_MESSAGE',
           L_MSG,
           'SMS Message Pickup-' || :NEW.AC_NO,
           SYSDATE);
    END;
  
    -- SMS Code Starts Here
  
      L_SMS_MSG := REPLACE(L_SMS_MSG,
                           '^AMT^',
                           TRIM(TO_CHAR(ABS(:NEW.TRN_AMT),
                                        '999,999,999,999,999.00'))); --Transaction Amount      
      L_SMS_MSG := REPLACE(L_SMS_MSG,
                           '^ACC^',
                           CASE
                             WHEN :NEW.SMS_ACC_MASK = 'Y' THEN
                              :NEW.MASKED_ACC_NO
                             ELSE
                              :NEW.AC_NO
                           END); --Account Number
      L_SMS_MSG := REPLACE(L_SMS_MSG,
                           '^DTT^',
                           TO_CHAR(:NEW.Flex_Time, 'DD/MM/YYYY @HH24:MI:SS')); --Timestamp
      L_SMS_MSG := REPLACE(L_SMS_MSG, '^DC^', L_DRCR); --Debit Credit
      L_SMS_MSG := REPLACE(L_SMS_MSG, '^DCI^', :NEW.DR_CR || 'r'); --Debit Credit Indicator      
      L_SMS_MSG := REPLACE(L_SMS_MSG, '^CCY^', :NEW.TRN_CCY);
      L_SMS_MSG := REPLACE(L_SMS_MSG, '^NAM^', :NEW.CUSTOMER_FULL_NAME);
      
      IF INSTR(L_SMS_MSG,'^BRN^',0)>0 THEN
      BEGIN
        SELECT BRANCH_NAME
          INTO L_BRANCH_NAME
          FROM FCUBSLIVE.STTM_BRANCH
         WHERE BRANCH_CODE = :NEW.TRN_BRN;
         L_SMS_MSG := REPLACE(L_SMS_MSG, '^BRN^', L_BRANCH_NAME); --Transaction branch
      EXCEPTION
        WHEN OTHERS THEN
          NULL;
      END;
    END IF;
      
      
      L_SMS_MSG := REPLACE(L_SMS_MSG, '^CHQ^', :NEW.INSTRUMENT); --Instrument Number
      L_SMS_MSG := REPLACE(L_SMS_MSG, '^REF^', :NEW.TRN_REF_NO); --Reference Number
      L_SMS_MSG := REPLACE(L_SMS_MSG, '^DATE^', :NEW.VALUE_DATE);
      L_SMS_MSG := REPLACE(L_SMS_MSG, '^TRN^', :NEW.NARRATIVE); --Transaction Code Description        
      L_SMS_MSG := REPLACE(L_SMS_MSG,
                           '^AVLBAL^',
                           TRIM(TO_CHAR(:NEW.AVAIL_BAL,
                                        '999,999,999,999,999.00')));
      L_SMS_MSG := REPLACE(L_SMS_MSG,
                           '^TOTBAL^',
                           TRIM(TO_CHAR(:NEW.LEDGER_BAL,
                                        '999,999,999,999,999.00')));
    
      :NEW.SMS_MSG        := SUBSTR(L_SMS_MSG, 1, 160);
      :NEW.SMS_STATUS     := 'U';
      :NEW.SMS_AGGREGATOR := CASE
                               WHEN (SUBSTR(:NEW.MOBILE_NUMBER, 1, 3) IN
                                    ('234', '080', '070', '081', '090')) THEN
                                 --SQ_DOM_SMS_VENDOR.NEXTVAL
                                2    --local (1 IP, 2 BBC, 3 VAN)
                               ELSE
                                4    --International (4 VAN, 9 IP)
                             END;
    ELSE
      :NEW.SMS_STATUS     := 'R';
    END IF;
EXCEPTION
  WHEN OTHERS THEN
    L_MSG := SQLERRM;
    INSERT INTO TB_EXCEPTION_LOG A
    VALUES
      ('23',
       'TR_TXN_POPULATE_SMS_MESSAGE',
       L_MSG,
       'Trigger Failed',
       SYSDATE);
END;
/

