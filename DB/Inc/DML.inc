
insert into tb_ad_group_role_mapping (GROUP_ID, ROLE_ID)
values ('Branch Managers', 'BRANCHMGR');

insert into tb_ad_group_role_mapping (GROUP_ID, ROLE_ID)
values ('CCO', 'CUSTOMERCARE');

insert into tb_ad_group_role_mapping (GROUP_ID, ROLE_ID)
values ('CCQR', 'CCINPUT');

insert into tb_ad_group_role_mapping (GROUP_ID, ROLE_ID)
values ('Contact Center Authorizers ', 'CCAUTH');

insert into tb_ad_group_role_mapping (GROUP_ID, ROLE_ID)
values ('Contact Center Inputers', 'CCINPUT');

insert into tb_ad_group_role_mapping (GROUP_ID, ROLE_ID)
values ('Contact Center Supervisors', 'CCAUTH');

insert into tb_ad_group_role_mapping (GROUP_ID, ROLE_ID)
values ('Contact Center Unit', 'CCINPUT');

insert into tb_ad_group_role_mapping (GROUP_ID, ROLE_ID)
values ('Payments Platform Support (Retail)', 'APPMGR');

------------------------------------------------------------------------------------------------------------

insert into tb_charge_maint (CHARGE_CLASS, CHARGE_CLASS_DESC, CHARGE_TYPE, FREE_NOTIFICATIONS, SLAB_VAL1, SLAB_CHG1, SLAB_VAL2, SLAB_CHG2, SLAB_VAL3, SLAB_CHG3, SLAB_VAL4, SLAB_CHG4, SLAB_VAL5, SLAB_CHG5, CURRENCY, VERSION, MOD_NO, ONCE_AUTH, AUTH_STAT, RECORD_STAT, MAKER_ID, MAKER_DT_STAMP, CHECKER_ID, CHECKER_DT_STAMP, ID, CHARGE_FREQUENCY, SMS_ALERT, EMAIL_ALERT, APP_ALERT, FEE_OR_PER_TXN, MSG_SOURCE, ACCOUNT_CLASS)
values ('DEFAULT', 'DEFAULT', 'S', 0, 999999999999, 4, null, null, null, null, null, null, null, null, 'NGN', 1, 1, 'Y', 'A', 'O', 'SYSTEM', SYSDATE, 'SYSTEM', SYSDATE, 1, 'M', 'Y', 'N', 'N', 'P', 'ALL', null);
-----------------------------------------------------------------------------------------------------------------
insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('070018', 'BETA SAVINGS ACCOUNT');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020028', 'EVERYDAY BANKING SAVINGS - ETRANZACT');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020014', 'ACCESS MONEY AGENT ');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010023', 'GOLD CURRENT ACCOUNT');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('050032', 'ACCESS E-CARD ACCOUNT-DIGITAL');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020004', 'PREMIER SAVINGS - PRIVATE');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010006', 'DOMICILIARY ACCOUNTS');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010010', 'DOMICILIARY ACCOUNT - PRIVATE');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020008', 'INSTANT SAVINGS TIER 1');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020010', 'DIASPORA SAVINGS ACCOUNT');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010009', 'DOMICILIARY ACCOUNT EXPORT PROCEED');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010018', 'EX-STAFF ACCOUNT');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020007', 'INSTANT SAVINGS TIER 2');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010014', 'BDC CURRENT ACCOUNT - NGN');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010015', 'MPOWER BIZ PLATINUM');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010016', 'MPOWER BIZ GOLD');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010017', 'MPOWER BIZ');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010020', 'PREMIUM SALARY A/C (EVERYDAY BANKING)');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010021', 'CURRENT ACCOUNT - PREMIER (PRIVATE)');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('050031', 'NIMC PREPAID CARD');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010002', 'CURRENT ACC. - INDIVIDUAL');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010012', 'PARASTATAL OPERATION ACCOUNT');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020005', 'TARGET SAVINGS ACCOUNT');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010024', 'CURRENT ACCOUNT - PREMIER');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020006', 'SOLO');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010001', 'CURRENT ACC. - CORPORATE');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010004', 'CURRENT ACC. - INDIVIDUAL PRIVATE');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020002', 'EARLY SAVERS');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020009', 'EVERYDAY BANKING (SAVINGS)');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010011', 'CORPORATE DOM ACC');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020003', 'PREMIER SAVINGS');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010019', 'DIASPORA CURRENT ACCOUNT');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020013', 'DOM SAVINGS CLASSIC');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('050033', 'NBA CARD PROGRAM');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020012', 'DOM SAVINGS PLUS');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020015', 'PREMIER SAVINGS-DIGITAL');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020036', 'DIAMONDXTRA TIER 1');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020018', 'E-ACCOUNT');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010038', 'DIAMOND XCLUSIVE');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010040', 'DBA-BASIC (Ind)');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020017', 'INSTANT SAVINGS TIER 2-DIGITAL');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020033', 'DIAMONDXTRA');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020034', 'HIGH INTEREST DEPOSIT ACCOUNT (HIDA)');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010043', 'DBA - ESTABLISHED');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010044', 'DIAMOND SCHOOL ADVANTAGE (DSA)');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('090006', 'DIAMOND OTHER ACCOUNTS');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010034', 'COMMUNITY CURRENT ACCOUNT');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020032', 'EARLY SAVERS TIER 2');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020019', 'PREPAID CARD-BASIC');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020020', 'PREPAID CARD-PREMIUM');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020021', 'PREPAID PAYROLL CARD');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020022', 'PREPAID FUEL/FLEET CARD');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010050', 'EB CORPORATE DOM ACC');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020016', 'SOLO-DIGITAL');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020024', 'PREPAID CARD EARLY SAVERS TEEN ACCOUNT');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010031', 'SME GOLD CURRENT ACCOUNT');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010005', 'MSME CURRENT ACCOUNT');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010058', 'DB-BUSINESS DEPOSIT ACCOUNTS');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010057', 'CURRENT PRIVATE BANKING');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020035', 'COMMUNITY - SAVINGS ACCOUNTS');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010039', 'PREMIUM CURRENT ACCOUNT');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010041', 'DBA - BASIC');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010042', 'DBA - GROWING');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020023', 'ACCESS DIGI BUSINESS ACCOUNT');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020027', 'EVERYDAY BANKING SAVINGS - REMITA');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('070013', 'ACCESS MONEY WALLET');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020037', 'DIAMONDXTRA TIER 2');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('070016', 'ACCESS MONEY WALLET TIER 2');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020040', 'ACCESS YELLO ACCOUNT REGULAR TIER 1');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020042', 'ACCESS YELLO REGULAR TIER 3 ACCOUNT');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('070015', 'ACCESS YELLO WALLET');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010061', 'DBA-SPECIAL SCHEME');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010060', 'DBA-TRADER LITE (Business)');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('010059', 'DBA-TRADER LITE (Ind)');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('070014', 'DIAMONDXTRA WALLET');

insert into tb_chargeable_products (ACCOUNT_CLASS, ACCOUNT_CLASS_DESC)
values ('020041', 'ACCESS YELLO ACCOUNT REGULAR TIER 2');
---------------------------------------------------------------------------------------------------------------
insert into tb_customer_category (CATEGORY_CODE, CATEGORY_DESC)
values ('OTHER', 'OTHER');

insert into tb_customer_category (CATEGORY_CODE, CATEGORY_DESC)
values ('HNC', 'High Networth Customer');
-----------------------------------------------------------------------------------------------------------------
insert into tb_event_details (MESSAGE_GROUP, EVENT, DESCRIPTION)
values ('TRANSACTIONAL', 'TRANSACTIONAL', 'Transactional');
------------------------------------------------------------------------------------------------------------------
insert into tb_language (LANG_CODE, LANG_NAME)
values ('ENG', 'ENGLISH');
------------------------------------------------------------------------------------------------------------------
insert into tb_message_maint (TBL_ID, OPERATION, DESCRIPTION, SMS_MESSAGE, MAKER_ID, MAKER_DT_STAMP, CHECKER_ID, CHECKER_DT_STAMP, AUTH_STAT, RECORD_STAT, VERSION_NO, LANG_CODE, MOD_NO, ONCE_AUTH, FILE_NAME, ID, PUSH_MESSAGE, EMAIL_MESSAGE, SMS_HEADER, PUSH_HEADER, EMAIL_HEADER, SHOW_BALANCE, CUSTOMER_CATEGORY)
values ('DLYLOG', 'TRANSACTIONAL', 'Transaction', '^DC^
Amt:^CCY^^AMT^ ^DCI^
Acc:^ACC^
Desc:^TRN^
Time:^DTT^
Avail Bal:^CCY^^AVLBAL^
Total Bal:^CCY^^TOTBAL^', 'SYSTEM', SYSDATE, 'SYSTEM', SYSDATE, 'A', 'O', 1, 'ENG', 1, 'Y', 'EmailAlertTemplate_Client', SQ_RECORD_ID.NEXTVAL, '^DC^
Amt:^CCY^^AMT^ ^DC^
Acc:^ACC^
Desc:^TRN^
Time:^DTT^
Avail Bal:^CCY^^AVLBAL^
Total Bal:^CCY^^TOTBAL^', '^DC^
Amt:^CCY^^AMT^ ^DC^
Acc:^ACC^
Desc:^TRN^
Time:^DTT^
Avail Bal:^CCY^^AVLBAL^
Total Bal:^CCY^^TOTBAL^', 'AccessBank', 'AccessBank', 'Transaction Alert', 'Y', 'OTHER');

insert into tb_message_maint (TBL_ID, OPERATION, DESCRIPTION, SMS_MESSAGE, MAKER_ID, MAKER_DT_STAMP, CHECKER_ID, CHECKER_DT_STAMP, AUTH_STAT, RECORD_STAT, VERSION_NO, LANG_CODE, MOD_NO, ONCE_AUTH, FILE_NAME, ID, PUSH_MESSAGE, EMAIL_MESSAGE, SMS_HEADER, PUSH_HEADER, EMAIL_HEADER, SHOW_BALANCE, CUSTOMER_CATEGORY)
values ('DLYLOG', 'TRANSACTIONAL', 'Transaction', '^DC^
Amt:^CCY^^AMT^ ^DCI^
Acc:^ACC^
Desc:^TRN^
Time:^DTT^', 'SYSTEM', SYSDATE, 'SYSTEM', SYSDATE, 'A', 'O', 1, 'ENG', 1, 'Y', 'EmailAlertTemplate_Client', SQ_RECORD_ID.NEXTVAL, '^DC^
Amt:^CCY^^AMT^ ^DC^
Acc:^ACC^
Desc:^TRN^
Time:^DTT^', '^DC^
Amt:^CCY^^AMT^ ^DC^
Acc:^ACC^
Desc:^TRN^
Time:^DTT^', 'AccessBank', 'AccessBank', 'Transaction Alert', 'N', 'OTHER');

insert into tb_message_maint (TBL_ID, OPERATION, DESCRIPTION, SMS_MESSAGE, MAKER_ID, MAKER_DT_STAMP, CHECKER_ID, CHECKER_DT_STAMP, AUTH_STAT, RECORD_STAT, VERSION_NO, LANG_CODE, MOD_NO, ONCE_AUTH, FILE_NAME, ID, PUSH_MESSAGE, EMAIL_MESSAGE, SMS_HEADER, PUSH_HEADER, EMAIL_HEADER, SHOW_BALANCE, CUSTOMER_CATEGORY)
values ('DLYLOG', 'TRANSACTIONAL', 'Transaction', '^DC^
Amt:^CCY^^AMT^ ^DCI^
Acc:^ACC^
Desc:^TRN^
Time:^DTT^
Avail Bal:^CCY^^AVLBAL^
Total Bal:^CCY^^TOTBAL^', 'SYSTEM', SYSDATE, 'SYSTEM', SYSDATE, 'A', 'O', 1, 'ENG', 1, 'Y', 'EmailAlertTemplate_Client', SQ_RECORD_ID.NEXTVAL, '^DC^
Amt:^CCY^^AMT^ ^DC^
Acc:^ACC^
Desc:^TRN^
Time:^DTT^
Avail Bal:^CCY^^AVLBAL^
Total Bal:^CCY^^TOTBAL^', '^DC^
Amt:^CCY^^AMT^ ^DC^
Acc:^ACC^
Desc:^TRN^
Time:^DTT^
Avail Bal:^CCY^^AVLBAL^
Total Bal:^CCY^^TOTBAL^', 'AccessBank', 'AccessBank', 'Transaction Alert', 'Y', 'HNC');

insert into tb_message_maint (TBL_ID, OPERATION, DESCRIPTION, SMS_MESSAGE, MAKER_ID, MAKER_DT_STAMP, CHECKER_ID, CHECKER_DT_STAMP, AUTH_STAT, RECORD_STAT, VERSION_NO, LANG_CODE, MOD_NO, ONCE_AUTH, FILE_NAME, ID, PUSH_MESSAGE, EMAIL_MESSAGE, SMS_HEADER, PUSH_HEADER, EMAIL_HEADER, SHOW_BALANCE, CUSTOMER_CATEGORY)
values ('DLYLOG', 'TRANSACTIONAL', 'Transaction', '^DC^
Amt:^CCY^^AMT^ ^DCI^
Acc:^ACC^
Desc:^TRN^
Time:^DTT^', 'SYSTEM', SYSDATE, 'SYSTEM', SYSDATE, 'A', 'O', 1, 'ENG', 1, 'Y', 'EmailAlertTemplate_Client', SQ_RECORD_ID.NEXTVAL, '^DC^
Amt:^CCY^^AMT^ ^DC^
Acc:^ACC^
Desc:^TRN^
Time:^DTT^', '^DC^
Amt:^CCY^^AMT^ ^DC^
Acc:^ACC^
Desc:^TRN^
Time:^DTT^', 'AccessBank', 'AccessBank', 'Transaction Alert', 'N', 'HNC');
-----------------------------------------------------------------------------------------------------------------------------

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0725455851');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250799');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250809');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250816');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250823');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250830');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250847');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250854');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250861');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250878');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250885');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250892');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250902');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250919');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250926');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250933');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250940');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250957');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250964');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250971');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250988');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250995');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763251002');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763251019');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763251026');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763251033');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763251040');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250218');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250225');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250232');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250249');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250256');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250263');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250270');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250287');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250294');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250304');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250311');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250328');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250335');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250342');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250359');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250366');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250373');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250380');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250397');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250407');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250414');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250421');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250438');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250445');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250452');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763250469');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763255471');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763255488');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763255440');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763726874');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763726881');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763726898');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763726908');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763726915');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763726922');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763726939');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763726946');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763726953');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763726960');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763726977');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763726984');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763726991');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763727008');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763727015');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763727022');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763727039');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763727046');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763985916');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763985923');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763985930');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763985947');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763985954');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763985961');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763985978');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763985985');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763985992');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986009');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986016');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986023');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986030');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986047');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986054');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986061');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986078');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986085');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986092');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986102');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986119');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986126');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986133');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986140');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986157');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986164');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986171');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986188');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986195');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986205');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986212');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986229');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986236');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986243');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986250');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986267');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986274');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986281');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986298');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986308');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986315');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986322');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986339');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986346');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986353');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986360');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986377');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986384');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986391');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986401');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986418');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986425');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986432');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986449');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986456');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763986463');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763985844');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763985851');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763985868');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763985875');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763985882');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763985899');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763985909');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763991685');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0763991764');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0005103085');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764071502');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764071519');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764071526');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764071533');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764071540');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764071557');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764071564');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764071571');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764264760');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764264777');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764264784');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764264791');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764264681');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764264698');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764264708');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764264715');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764264722');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764264739');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764264746');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764264753');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764348183');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764348190');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764348200');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764348217');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764348224');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764348231');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764348248');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764348255');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764348262');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0764348279');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0003223764');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0009053541');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0013495038');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0013497922');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0013407369');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0013426115');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0013485684');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0013485103');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0013485244');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0013485646');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0013485921');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0013486162');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0013486636');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0013486739');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0013486849');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0013488135');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0013425682');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0013421842');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0018430627');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0019870985');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0020345012');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0020538342');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0020756733');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0007056658');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0001795421');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0013496451');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0013486045');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0013486485');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0021460554');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0023307789');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0022350180');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0034904010');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0048823868');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0086994108');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0063849021');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0004237467');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0075756977');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0037041750');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0029281737');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0034186920');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0062086278');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0016991490');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0028747155');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0017038772');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0013453926');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0006635957');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0013494055');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0013515138');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0018428640');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0018428406');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0018428592');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0019895087');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0020515543');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0020516014');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0020540783');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0020540790');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0020540972');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0020540776');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0020540831');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0022532959');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0027727123');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0028093601');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0015061275');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0051956160');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0730296546');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0730295116');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0730272788');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0730259202');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0730236087');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0730204958');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0730204855');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0730194312');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0730157504');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0730130604');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0730121453');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0730103116');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0730102896');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0730101758');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0730100720');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0730099967');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0730098403');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729984315');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729982098');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729966346');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729927307');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729926647');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729894450');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729891466');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729878083');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729876247');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729874700');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729873909');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729873260');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729873246');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729873181');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729869083');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729868880');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729862974');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729862950');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729861977');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729854720');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729844761');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729843520');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729829937');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729832124');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729801645');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729800260');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729653624');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729780335');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729777636');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729773683');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729769293');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729764126');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729758615');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729751180');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729742496');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729740210');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729739388');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729734338');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729733609');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729733829');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729729642');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729728937');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729727851');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729711625');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729698256');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729696537');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729800796');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729689799');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729686839');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729677327');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729646611');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729638285');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729626064');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729602433');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729601326');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729582687');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729573395');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729571607');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729570954');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729543002');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729542483');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729624352');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729524304');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729516363');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729514060');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729483784');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729481577');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729476874');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729476070');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729466406');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729465289');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729694148');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729463522');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729461085');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729460208');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729459716');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729457334');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729447052');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729442291');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729438818');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729438155');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729434793');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729434092');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729433590');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729432218');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729428598');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729426068');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729397669');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729396813');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729395593');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729394400');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729394259');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729393348');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729393214');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729392554');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729391155');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729387947');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729383451');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729381691');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729376747');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729368287');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729363615');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729363220');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729358022');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729350741');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729346533');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729339104');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729336574');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729335168');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729332662');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729331108');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729321730');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729313397');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729311654');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729309392');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729284840');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729276122');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729275534');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729275493');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729266541');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729264664');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729242790');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729222624');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729220871');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729220833');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729206501');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729201812');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729201623');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729201128');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729197962');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729196824');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729196501');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729196484');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729196446');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729193108');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729191506');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729191465');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729190767');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729189426');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729189385');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729189062');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729184139');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729182740');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729182623');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729178831');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729056964');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729163035');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729150570');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729133814');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729129204');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729114996');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729105721');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729105587');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729104906');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729102641');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729097385');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729096704');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729092885');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729083373');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729069553');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729061320');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729060581');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729054393');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729049913');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729037754');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729028833');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729028558');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729049418');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0729021700');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728996261');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728996058');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728995453');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728987838');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728987814');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728986051');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728976827');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728972850');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728969560');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728966387');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728963393');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728962633');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728959879');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728955383');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728947861');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728940075');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728934760');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728928998');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728924471');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728912425');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728897241');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728897007');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728877333');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728870468');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728857803');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728851100');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728848748');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728848009');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728847356');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728843585');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728842928');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728841866');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728841787');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728841567');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728841426');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728841402');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728841323');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728840845');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728840687');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728840663');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728840649');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728841804');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728840625');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728840340');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728840302');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728840223');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728840144');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728830848');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728827534');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728825138');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728820298');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728803972');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728788547');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728788138');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728779279');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728779114');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728709421');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728767900');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728767027');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728762321');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728762242');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728739594');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728738085');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728727397');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728724011');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728708929');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728706059');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728702594');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728702491');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728702374');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728702336');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728701683');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728701229');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728700648');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728700040');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728699940');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728697104');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728677980');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728677382');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728666003');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728650413');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728648601');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728643462');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728642726');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728635270');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728635373');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728632808');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728631409');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728630127');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728629460');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728628188');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728620058');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728603323');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728603206');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728601903');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728593880');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728593639');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728590171');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728577918');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728577743');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728577602');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728576739');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728573233');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728572803');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728571916');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728571325');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728570500');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728570483');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728565106');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728564965');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728564848');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728564628');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728564446');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728564226');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728570641');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728560204');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728559406');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728559286');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728558681');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728557464');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728557440');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728556041');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728555903');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728553765');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728552380');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728551486');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728551101');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728551084');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728550843');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728550362');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728548141');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728547481');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728547182');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728546903');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728546501');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728544600');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728570586');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728543548');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728542747');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728542620');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728541506');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728541025');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728539804');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728531815');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728530337');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728527968');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728525146');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728519491');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728517404');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728515895');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728508758');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728502086');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728501649');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728495939');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728489909');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728488029');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728488184');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728570627');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728529656');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728488160');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728473649');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728471968');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728465718');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728460940');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728459616');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728459513');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728458554');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728454721');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728439076');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728435542');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728321991');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728431537');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728421970');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728420492');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728419151');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728418271');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728418219');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728417418');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728415713');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728415658');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728413324');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728407923');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728404049');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728403743');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728403585');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728403444');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728402461');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728402227');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728397882');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728373440');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728372027');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728361494');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728361157');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728360442');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728360222');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728360026');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728359084');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728358111');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728357963');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728356887');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728355897');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728353893');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728352085');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728347337');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728346684');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728344563');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728344154');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728343834');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728342868');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728341658');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728339956');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728339396');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728339224');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728339145');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728338409');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728331747');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728331644');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728331620');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728330317');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728329447');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728323036');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728321874');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728321692');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728317295');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728314469');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728314342');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728307267');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728307229');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728306693');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728305146');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728304929');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728304840');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728303489');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728302822');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728301162');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728301100');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728300127');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728300048');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728300000');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728299429');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728299364');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728299285');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728298783');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728298226');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728297786');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728297281');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728297188');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728294493');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728294431');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728294204');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728289680');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728289305');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728289185');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728289161');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728289147');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728289044');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728288762');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728570665');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728287370');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728277885');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728570689');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728277517');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728276046');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728273911');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728268270');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728265822');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728250583');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728250143');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728249039');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728248647');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728248348');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728529728');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728246492');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728246179');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728244625');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728243666');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728240263');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728239427');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728239063');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728238389');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728238341');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728238303');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728237966');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728237069');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728237021');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728236309');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728235285');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728234972');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728234783');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728234068');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728232260');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728230967');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728229884');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728227237');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728223662');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728219674');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728219612');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728219186');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728216518');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728218464');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728216927');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728216903');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728216824');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728203864');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728216154');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728213294');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728212929');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728212046');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728210781');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728206858');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728205181');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728204902');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728202207');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728201925');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728201341');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728201262');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728201169');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728200643');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728195985');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728195875');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728193156');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728190588');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728190368');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728189467');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728189340');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728189261');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728189168');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728188862');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728184943');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728184864');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728184754');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728183403');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728182987');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728182877');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728180299');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728177662');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728174317');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728173468');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728172832');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728172533');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728172045');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728162172');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728158809');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728158397');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728157510');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728157682');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728157235');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728156238');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728154887');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728154258');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728154117');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728146372');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728141865');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728141504');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728140789');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728138771');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728137949');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728137444');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728137073');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728135938');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728135914');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728135756');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728135732');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728135615');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728135598');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728135536');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728134656');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728132573');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728131978');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728130452');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728130081');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728127038');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728125429');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728124051');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728123645');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728123016');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728121421');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728112476');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728109203');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728109100');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728109007');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728108505');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728108347');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728107883');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728107450');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728106783');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728106518');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728106161');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728105487');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728105391');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728105360');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728104837');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728101609');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728101221');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728100262');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728098684');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728098660');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728098282');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728093050');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728092613');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728092510');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728109186');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728091427');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728089701');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728089361');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728089017');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728088993');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728088632');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728088412');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728088278');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728088254');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728088230');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728088199');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728087202');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728086511');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728086470');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728086298');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728086078');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728086030');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728085693');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728085181');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728085002');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728084689');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728084706');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728084627');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728084586');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728084483');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728084067');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728083826');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728082544');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728082348');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728082142');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728081963');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728081901');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728081860');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728081808');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728080760');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728080681');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728080564');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728080502');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728080289');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728080186');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728080124');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728079924');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728079845');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728079780');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728079766');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728079687');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728079663');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728079601');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728079388');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728079326');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728079261');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728079168');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728078769');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728078745');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728078666');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728078680');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728078398');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728078020');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728077669');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728077614');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728077511');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728077009');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728076961');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728076947');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728075445');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728074259');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728074156');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728074118');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728073630');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728073719');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728073616');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728073582');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728073135');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728073214');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728073070');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728072891');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728072877');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728072712');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728072231');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728072114');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728071870');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728071818');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728071715');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728071643');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728071399');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728071430');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728071337');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728069790');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728069721');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728069707');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728069680');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728069642');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728069484');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728069422');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728069381');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728069343');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728069161');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728069109');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728068865');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728068841');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728068827');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728068690');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728068652');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728068597');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728068456');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728068195');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728068133');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728068078');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728186882');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728067978');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728067916');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728067837');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728067813');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728067758');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728067734');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728067569');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728067538');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728067497');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728067363');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728067246');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728067181');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728064025');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728067095');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728067019');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728066971');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728066892');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728066861');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728066809');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728066737');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728066672');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728066634');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728066610');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728066593');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728066438');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728066335');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728066311');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728066153');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728066098');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728065950');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728066074');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728065981');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728065936');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728065709');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728065606');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728065503');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728065486');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728065338');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728065297');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728065273');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728065259');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728065235');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728065053');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728064630');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728064458');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728063963');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728063585');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728063468');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728078226');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728058569');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728051876');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728050855');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728050329');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728038888');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728038675');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728038637');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728038534');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728037513');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728037496');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728036949');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728031401');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728038967');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728038747');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728038943');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0728038929');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0727963200');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0727907608');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0727879426');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0727859666');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0727806048');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0727804154');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0727797193');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0727755452');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0727782122');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0727778206');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0727769031');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0727757229');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0727751801');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0727749642');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0727748535');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0727748353');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0727743444');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0727740797');

insert into tb_non_chargeable_acc (ACCOUNT_NO)
values ('0014281949');
-------------------------------------------------------------------------------------------------------------


insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'LANG_CODE', 'ENG', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'SHOW_MONTHLY_BALANCE_SMS', 'N', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'SHOW_WEEKLY_BALANCE_SMS', 'N', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'SHOW_MONTHLY_BALANCE_EMAIL', 'N', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'SHOW_WEEKLY_BALANCE_EMAIL', 'N', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'SHOW_MONTHLY_BALANCE_PUSH', 'N', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'SHOW_WEEKLY_BALANCE_PUSH', 'N', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'MIN_NO_OF_CAPS_ALPHA', '1', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'MIN_NO_OF_SMALL_ALPHA', '1', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'MIN_NO_OF_NUMERIC', '1', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'MIN_NO_OF_SPL_CHAR', '1', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'PASSWORD_LENGTH', '20', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'CUMULATIVE_WRONG_PWD_COUNT', '3', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'CONSECUTIVE_WRONG_PWD_COUNT', '10', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'PWD_CHGE_DAYS_COUNT', '60', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'USER_NOT_LOGGED_DAYS_COUNT', '90', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'DATASOURCE', 'AMS', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'STAFF', 'N', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'CHARGE_CLASS', 'DEFAULT', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'SMS_SHOW_BALANCE', 'Y', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'EMAIL_SHOW_BALANCE', 'Y', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'PUSH_SHOW_BALANCE', 'Y', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'EXTERNAL_SHOW_BALANCE', 'Y', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'CUSTOMER_CATEGORY', 'OTHER', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'DORMANCY', 'N', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'ALERT_ENABLED', 'Y', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'DEPOSIT', 'N', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'LOANS', 'N', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'BIRTHDAY', 'N', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'CHEQUE', 'N', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'STANDING_INST', 'N', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'DAILY_STATEMENT', 'N', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'MONTHLY_STATEMENT', 'N', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'SMS_CR', 'Y', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'SMS_CR_LIMIT', '5', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'SMS_DR', 'Y', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'SMS_DR_LIMIT', '5', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'SMS_OTHER', 'N', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'SMS_ACC_MASK', 'Y', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'EMAIL_CR', 'Y', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'EMAIL_CR_LIMIT', '5', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'EMAIL_DR', 'Y', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'EMAIL_DR_LIMIT', '5', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'EMAIL_OTHER', 'N', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'EMAIL_ACC_MASK', 'Y', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'PUSH_CR', 'Y', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'PUSH_CR_LIMIT', '5', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'PUSH_DR', 'Y', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'PUSH_DR_LIMIT', '5', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'PUSH_OTHER', 'N', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'PUSH_ACC_MASK', 'Y', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'EXTERNAL_CR', 'Y', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'EXTERNAL_CR_LIMIT', '5', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'EXTERNAL_DR', 'Y', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'EXTERNAL_DR_LIMIT', '5', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'EXTERNAL_OTHER', 'N', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

insert into tb_param (ID, PARAM_NAME, PARAM_VALUE, MAKER_DT_STMP, AUTH_STAT, MAKER_ID, CHECKER_ID, VERSION_NO, MOD_NO, ONCE_AUTH, RECORD_STAT, CHECKER_DT_STMP)
values (SQ_RECORD_ID.NEXTVAL, 'EXTERNAL_ACC_MASK', 'Y', SYSDATE, 'A', 'SYSTEM', 'SYSTEM', 1, 1, 'Y', 'O', SYSDATE);

-----------------------------------------------------------------------------------------------------------------------


insert into tb_partitions (TABLE_NAME, PARTITION_NAME, PREV_RUN, NEXT_RUN, PARTITION_TYPE)
values ('TB_TXN_EMAIL_ALERT_LOG', null, SYSDATE, SYSDATE, 'P');

insert into tb_partitions (TABLE_NAME, PARTITION_NAME, PREV_RUN, NEXT_RUN, PARTITION_TYPE)
values ('TB_TXN_ETL_HIST', null, SYSDATE, SYSDATE, 'P');

insert into tb_partitions (TABLE_NAME, PARTITION_NAME, PREV_RUN, NEXT_RUN, PARTITION_TYPE)
values ('TB_TXN_SMS_ALERT_LOG_HIST', null, SYSDATE, SYSDATE, 'P');

insert into tb_partitions (TABLE_NAME, PARTITION_NAME, PREV_RUN, NEXT_RUN, PARTITION_TYPE)
values ('TB_TXN_EMAIL_ALERT_LOG_HIST', null, SYSDATE, SYSDATE, 'P');

insert into tb_partitions (TABLE_NAME, PARTITION_NAME, PREV_RUN, NEXT_RUN, PARTITION_TYPE)
values ('TB_TXN_ETL', null, SYSDATE, SYSDATE, 'P');

insert into tb_partitions (TABLE_NAME, PARTITION_NAME, PREV_RUN, NEXT_RUN, PARTITION_TYPE)
values ('TB_TXN_EXT_ALERT_LOG_HIST', null, SYSDATE, SYSDATE, 'P');

insert into tb_partitions (TABLE_NAME, PARTITION_NAME, PREV_RUN, NEXT_RUN, PARTITION_TYPE)
values ('TB_TXN_EXT_ALERT_LOG', null, SYSDATE, SYSDATE, 'P');

insert into tb_partitions (TABLE_NAME, PARTITION_NAME, PREV_RUN, NEXT_RUN, PARTITION_TYPE)
values ('TB_TXN_SMS_ALERT_LOG', 'PART_1', SYSDATE, SYSDATE, 'S');

insert into tb_partitions (TABLE_NAME, PARTITION_NAME, PREV_RUN, NEXT_RUN, PARTITION_TYPE)
values ('TB_TXN_SMS_ALERT_LOG', 'PART_2', SYSDATE, SYSDATE, 'S');

insert into tb_partitions (TABLE_NAME, PARTITION_NAME, PREV_RUN, NEXT_RUN, PARTITION_TYPE)
values ('TB_TXN_SMS_ALERT_LOG', 'PART_3', SYSDATE, SYSDATE, 'S');

insert into tb_partitions (TABLE_NAME, PARTITION_NAME, PREV_RUN, NEXT_RUN, PARTITION_TYPE)
values ('TB_TXN_SMS_ALERT_LOG', 'PART_4', SYSDATE, SYSDATE, 'S');

insert into tb_partitions (TABLE_NAME, PARTITION_NAME, PREV_RUN, NEXT_RUN, PARTITION_TYPE)
values ('TB_TXN_SMS_ALERT_LOG', 'PART_9', SYSDATE, SYSDATE, 'S');

insert into tb_partitions (TABLE_NAME, PARTITION_NAME, PREV_RUN, NEXT_RUN, PARTITION_TYPE)
values ('TB_TXN_SMS_ALERT_LOG', 'PART_DEFAULT', SYSDATE, SYSDATE, 'S');
--------------------------------------------------------------------------------------------------------------

insert into tb_pr_txn_alerts (LAST_AC_ENTRY_SR_NO, MIN_AC_ENTRY_SR_NO)
values (0, 0);

----------------------------------------------------------------------------------------------------------------

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050017', 'VISACARD - CLASSIC-DIGITAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050018', 'VISACARD - PLATINUM-DIGITAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050019', 'PLATINUM NAIRA CARD ACCOUNT - CREDIT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('070005', 'ACCESSPAY PAYMENTS  ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050003', 'VISACARD CLASSIC COLLATERAL ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050002', 'VISACARD PLATINUM COLLATERAL ACCOUNT-DIGITAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050001', 'VISACARD COLLATERAL ACCOUNT-DIGITAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050024', 'THE BLACK CARD-DIGITAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050025', 'PRIVATE BANK CARDS');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050006', 'MASTERCARD- PLATINUM');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050005', 'VISA CARD CORP. COLLATERAL ACCOUNT-DIGITAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050004', 'VISACARD GOLD COLLATERAL ACCOUNT-DIGITAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('100001', 'CURRENT ACCOUNT OTHER BANKS');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('060003', 'COLLECTIONS ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('060004', 'CASH BACKED FACILITIES');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('070007', 'ACCESS FIXED INCOME FUND');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('060005', 'SECURITY DEPOSIT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('070008', 'ACCESS NEFT ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('200001', 'TERM DEPOSIT-  CORPORATE');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050026', 'PREPAID CARD-DIGITAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('200002', 'TERM DEPOSIT-  RETAIL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('080004', 'IDC PROGRAM (IDCP) ');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('APBNPA', 'AFEM  PRINCIPAL BNP PARIS');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('AMSTAN', 'AFEM MAIN STAN CHART LON');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCSTAN', 'CASH COLL STAN CHART LON');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('ICMCMZ', 'MIB INT ON CASH COLL COMMERZBANK');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('GTGDOM', 'GTBANK GAMBIA DOM ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('PROJEC', 'PROJECT ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('AMJPM', 'AFEM MAIN JP MORGAN CHASE');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('MGSANY', 'MONEY GRAM SETT. ACCOUNT NEW YORK');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CITICH', 'ICB CITI LONDON INTEREST AND CHARGE');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CTNCSG', 'ICB CITI LONDON CASH COLL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('COMTCG', 'COMMERZBANK TRADING ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('AMMCNY', 'MIB FEM A/C CITIBANK (NY)');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('VISCNY', 'VISA SETT ACCOUNT CITIBANK NY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCAUK', 'CASH COLL ACCESS BANK UK');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('GLOTRC', 'GLOBAL TRADE ACCT. CONFIRMED LC');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('ISLRSR', 'GISL RECEIVABLE STAFF REDUNDANCY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('IRLRST', 'IRL RECEIVABLE STAFF REDUNDANCY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('IFILSR', 'IFIL RECEIVABLE STAFF REDUNDANCY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('ITLRSR', 'ITL RECEIVABLE STAFF REDUNDANCY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('IFCASA', 'REPLICATED ACCOUNTS');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INVASS', 'INVESTMENT IN ASSOCIATE');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DIFNES', 'DILLUX S.A FINBANK ESCROW ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('RECOV', 'RECOVERABLE EXPENSE EXPANSION PROJ');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('RECFCY', 'RECOVERABLE EXPANSION PROJ FCY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('COLL', 'COLLECTION ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('ICMLSR', 'ICML RECEIVABLE STAFF REDUNDANCY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('SMIV', 'SME INVESTMENTS');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('LTIV', 'LONG TERM INVESTMENTS');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('STBD', 'STATE GOVT BONDS');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('ICMLCP', 'ICML RECEIVABLE CUSTOMER PAYMENT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INVBMB', 'BLUE INTERCONTINENTAL MICROFINANCE');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('010032', 'TEST FOR VIDEO');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('AGLOTR', 'GLOBAL TRADE ACCOUNT: ASSET');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('300008', 'AUTO DEPOSIT TD');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('300002', 'RECURRING TERM DEPOSIT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('SCHOPG', 'STANDARD CHARTERED NIG OPERTIN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('BLFCAS', 'BANQUE LIBANO -FRA CASH COLL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('BLFOPG', 'BANQUE LIBANO -FRA OPERATNG ACC');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('ABSOPG', 'ABSA OPERATING  ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('ABSCAS', 'ABSA BANK CASH COLLATERAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('BNPOPG', 'BNP PARIS OPERATING ACCOUNT ');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('BYBOPG', 'BYBLOS BANK OPERATING ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CITSEC', 'CITIBANK TREASURY CUSTODY ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('LGLOTR', 'GLOBAL TRADE ACCT. UNCONFIRMED LC');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('BOBCC', 'BANK OF BEIRUT CC ');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('BYBCC', 'BYBLOS BANK CASH COLL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('JPMCC', 'JP MORGAN CHASE CASH COLLATERAL ');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('SUMCC', 'SUMITOMO MITSUI CASH COLL ');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('SVHCC', 'SVENSKA HANDELSBANEN CASH COLL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('MABOP', 'MASHREQ BANK MAIN ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('SUMOP', 'SUMITOMO MBC OPERATING ACC');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DTLOP', 'DEUTSCHE LONDON OPERATING');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CRSOP', 'CREDIT SUISSE OPERATING A/C');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('090003', 'PTA CASA ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('020026', 'SMARTSAVERS DIGITAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('060006', 'CORPORATE COLLECTIONS ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DEUCC', 'DEUTSCHE BANK AG CASH COLL ');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('090002', 'SETTLEMENT ACCOUNT (INTERNAL)   ');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('200007', 'ACCESS SAVINGS PLUS');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050008', 'MASTERCARD NAIRA DEBIT (EMV)');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050007', 'MASTERCARD - STANDARD-DIGITAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050027', 'PREPAID MASTER CARD ACCOUNT-USD500-DIGITAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050009', 'MASTERCARD  - CORPORATE-DIGITAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050028', 'PREPAID MASTER CARD ACCOUNT -USD100-DIGITAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050010', 'MASTERCARD- GOLD');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('040003', 'CUSTOMERS LC MARGIN ACCOUNTS');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050029', 'INTERSWITCH E CASH CARD ');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050030', 'COLLATERAL ACCOUNT - NAIRA CREDIT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('MFAUK', 'MAIN AFEM ACCESS BANK UK');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOMAUK', 'DOMICILIARY ACCOUNT ACCESS BANK UK');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DEUGMD', 'ICB DEUTSCHE BANK  FRFT DOM');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CBTA', 'CITI BANK TRADING ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DEUUKD', 'ICB DEUTSCHE BANK LONDON DOM');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CITIIN', 'ICB CITI NY INTERBANK');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('070002', ' DEPOSIT FOR FX (USD)');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('070003', 'DANGOTE FLOUR SHARE PROCEEDS');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('070006', 'POS-IN-BRANCH');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('HSBINT', 'HSBC INTEREST AND CHARGES');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('IBUKIN', 'ICB INTERCONTINENTAL BANK UK INTERE');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('IBUKCH', 'ICB INTERCONTINENTAL BANK UK INTERE');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('COMINT', 'ICB COMMERZ BANK INTEREST AND CHARG');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DEUINT', 'ICB DEUTSCHE BANK  FRFT INTEREST AN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('UBAINT', 'ICB UBA NY INTEREST AND CHARGES');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('BBINTC', 'BANK OF BEIRUT INTEREST AND CHA');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('BNPINT', 'BNP PARIBAS - BRUSSELS INTEREST');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('UBSINT', 'UBS INTEREST AND CHARGES');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('HSBCMA', 'HSBC MAIN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('IBUKMA', 'ICB INTERCONTINENTAL BANK UK MAIN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('AFEM', 'FX BALANCE - AFEM MAIN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCOVER', 'FX BALANCE - CASH COVER');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INTCOV', 'FX BALANCE - INTEREST ON CASH COVER');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050023', 'VISACARD GOLD-DIGITAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('030001', 'MONEY MARKET ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('200005', 'STRICT CALL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOM', 'FX BALANCE - DOMICILIARY ACCOUNTS');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INTDOM', 'INTEREST RECEIVABLE - DOM. ACCOUNTS');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('NODANZ', 'ANZ NON OIL EXPORT DOM');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('APCLON', 'AFEM PRINCIPAL CITIBANK LONDON');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCFBN', 'CASH COLLATERAL FBN LONDON');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INCFBN', 'INT ON CASH COLL FBN LONDON');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('AFEMM', 'AFEM PRINCIPAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CASHCO', 'CASH COLLATERAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INTCC', 'INTEREST ON CASH COLLATERAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOMACC', 'DOMICILIARY ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INTDAC', 'INTEREST DOMICILIARY ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('EXPPRO', 'EXPORT PROCEEDS');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INTEXP', 'INTEREST EXPORT PROCEEDS');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('APANZ', 'AFEM  PRINCIPAL ANZ');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCANZ', 'CASH COLLATERAL ANZ');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOMANZ', 'DOMICILIARY ACCOUNT ANZ');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('EXPANZ', 'EXPORT PROCEEDS ANZ');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('060001', 'ADVANCE PAYMENT GUARANTEE FUNDS ');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('060002', 'CASH BUILD UP ');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('080006', 'BID FINANCE FACILITY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INDANZ', 'INTEREST ON DOM ACCOUNT ANZ');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INCANZ', 'INT ON CASH COLLATERAL ANZ');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INEANZ', 'INTEREST ON EXPORT PROCEEDS ANZ');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('APCINY', 'AFEM PRINCIPAL CITIBANK NY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCCTNY', 'CASH COLLATERAL CITIBANK NY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOMCNY', 'DOMICILIARY ACCOUNT CITIBANK NY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('EXPCNY', 'TRADING ACCOUNT CITI BANK NY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INDCNY', 'INTEREST ON DOM ACCOUNT CITIBANK NY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INCCNY', 'INT ON CASH COLLATERAL CITIBANK');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INECNY', 'INT ON EXPORT PROCEEDS CITIBANK NY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('APHSBC', 'AFEM PRINCIPAL HSBC');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INCHSB', 'INT ON CASH COLLATERAL HSBC');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCHSB', 'CASH COLLATERAL HSBC');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('APCILN', 'AFEM  PRINCIPAL CITIBANK LONDON');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('APUBA', 'AFEM  PRINCIPAL UBA NY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCUBA', 'CASH COLLATERAL UBA');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('200006', 'ACCESS DIAMOND FUND ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('090001', 'CASA MANUAL INTERBRANCH ACCOUNT ');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('080001', 'ACP LOAN ACCOUNT PRODUCT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('200003', 'ACCESS GOLD INVESTMENT ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('080002', 'FACILITY UPGRADE SUPPORT SCHEME (FUSS)');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('080003', 'STAFF CAR ACQUISITION SCHEME(SCAS)');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('200004', 'SECURITY DEPOSIT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('080005', 'PAST DUE LOAN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INCUBA', 'INT ON CASH COLLATERAL ANZ');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('APBNP', 'AFEM  PRINCIPAL BNP GENEVA');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('APUBN', 'AFEM  PRINCIPAL UBN LONDON');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('APFBN', 'AFEM  PRINCIPAL FBN LONDON');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('POANZ', 'OFFSHORE PUB OFFER - ANZ');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('POCINY', 'OFFSHORE PUB OFFER CITINY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INBLG', 'INTEREST BELGOLAISE BANK');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('ACCBL', 'CBI AFEM  CBCLN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('STBCCI', 'STANDARD BANK CASH COLL INTEREST');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('STBFEM', 'STANDARD BANK AFEM PRINCIPAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INGCC', 'ING CASH COLLATERAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INGFEM', 'ING AFEM PRINCIPAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INGCCI', 'ING CASH COLLATERAL INTEREST');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('UBSFEM', 'UBS AFEM PRINCIPAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('UBSCCI', 'UBS CASH COLLATERAL INTEREST');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('UBSCC', 'UBS CASH COLLATERAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCDAN', 'CASH COLLATERAL DANSKE BANK');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('EPABUK', 'EXPORT PROCEED ACCESS BANK UK');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('IBUKCC', 'ICB INTERCONTINENTAL BANK UK');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('COMCCG', 'ICB COMMERZ BANK CASH CALL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('COMCCL', 'ICB COMMERZ BANK CASH C');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('UBSCHS', 'ICB UBS CASH CALL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('BNKCFB', 'ICB BANK BEIRUT CASH CALL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('BNPCHB', 'BNP PARIBAS - BRUSSELS');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CTCHCG', 'ICB CITI NEWYORK CASH CALL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DETCHG', 'ICB DEUTSCHE BANK CASH CALL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('HSBCHL', 'ICB HSBC LND CHECKING');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('040001', 'LC ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050021', 'CLASSIC NAIRA CARD ACCOUNT - CREDIT-DIGITAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050011', 'MASTERCARD PLATINUM CREDIT USD (EMV)');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050022', 'VISA  CLASSIC DEBIT-DIGITAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050020', 'GOLD NAIRA CARD ACCOUNT - CREDIT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('080007', 'AMCON COLLECTION ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('IBDMUK', 'ICB INTERCONTINENTAL BANK DOM');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CNNDMG', 'ICB COMMERZ BANK DOM');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DEUCCG', 'ICB DEUTSCHE BANK  FRFT CASH CALL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DETDMU', 'ICB DEUTSCHE NY DOM');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('STBMA', 'ICB STANDARD BANK SA MAIN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('IBUKMS', 'ICB INTERCONTINENTAL BANK UK MAIN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CITMAS', 'CITI NY MASTERCARD');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CILNVI', 'CITI LONDON VISA');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CILNWE', 'ICB CITI NY WESTERN UNION');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CITCNH', 'CITIBANK TRADING ACCOUNT CNH');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('ZAMESC', 'ACCESS BANK ZAMBIA ESC');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('ACSCLN', 'CBI AFEM  STAN CHART LON');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('ACHSBC', 'CBI AFEM  STAN CHART LON');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('ACDBAG', 'CBI AFEM  DEUTSCHE A.G');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCCSCL', 'CBI CASH COLL STAN CHART LON');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCCHSB', 'CBI CASH COLL HSBC');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCCDEU', 'CBI CASH COLL DEUTSCHE BANK');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('EPCHSJ', 'CBI EXPORT PRO HSBC J.B');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOMCLD', 'DOMICILIARY ACCOUNT CITIBANK LONDON');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('APDBNY', 'AFEM  PRINCIPAL DEUTSCHE BANK NY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCDBNY', 'CASH COLLATERAL DEUTSCHE BANK NY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INDBNY', 'INTEREST DEUTSCHE BANK NY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCUBN', 'CASH COLLATERAL UBN LONDON');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('EPCCBC', 'CBI EXPORT PROCEEDS CBCLN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('EPCSCL', 'CBI EXPORT PRO STAN CHART LON');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('EPCDEU', 'CBI EXPORT PRO DEUTSCHE');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('EPCDAG', 'CBI EXPORT PRO DEUTSCHE A.G');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('PCCCBC', 'CBI PLACEMENT CBCLN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOCSCL', 'DOM STAN CHART LON');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOCCBC', 'CBI DOM CBCLN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOCSCN', 'CBI DOM STAN CHART NIG');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOCHSN', 'DOM HSBC N.Y');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOCHSB', 'CBI DOM HSBC');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOCDAG', 'CBI DOM DEUTSCHE A.G');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('AMCMZB', 'MIB AFEM COMMERZBANK');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCMCTN', 'MIB CASH COLL CITIBANK NY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCMCMZ', 'MIB CASH COLL COMMERZABNK');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOMCMZ', 'MIB DOM COMMERZBANK');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOMCTN', 'MIB DOM CITIBANK NY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('EPMCMZ', 'MIB EXPORT PROCEEDS COMMERZBANK');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('PCMCTN', 'MIB PLACEMENT CITIBANK NY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('PCMCMZ', 'MIB PLACEMENT COMMERZBANK');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CAMHAB', 'MIB CALL HABIBSON');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CAMCMZ', 'MIB CALL COMMERZBANK');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('TRADLN', 'TRADE LINE');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('PAYB', 'ACC PAYABLE EXPANSION PROJECT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('EPUBS', 'EXPORT PROCEEDS');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCFOR', 'CASH COLLATERAL FORTIS');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CURR', 'CURRENT ACCT WITH OTHER BANKS');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('ANZESC', 'ANZ ESCROW');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INCDEU', 'INT ON CASH COLLATERAL DEUTSCHE NY');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DUES', 'DUE TO SUBSIDARIES');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('INABUK', 'INT  & CHARGES ACCESS BANK UK');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('BOCDA', 'BANK OF CHINA DOM ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('OPGACC', 'ACCESS UK OPERATING  ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('OPGACT', 'OPERATING ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('COMMAI', 'ICB COMMERZ BANK MAIN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DENYMA', 'ICB DEUTSCHE NY MAIN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('DELNMA', 'ICB DEUTSCHE BANK LONDON MAIN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CITIMA', 'ICB CITI NY MAIN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('FBNMAI', 'ICB CITI LONDON MAIN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('UNMAIN', 'ICB UNION BANK UK  MAIN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('UBSMAI', 'ICB UBS MAIN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('UBSMAU', 'ICB UBA NY MAIN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('WESTMA', 'WESTLB  MAIN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('BBMAIN', 'ICB BANK OF BEIRUT MAIN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('BNPMAI', 'ICB BNP PARIBAS - BRUSSELS MAIN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CILNMA', 'ICB CITI LONDON MAIN');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('STCHDO', 'STANDARD CHARTERED DOMICIL ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('APBLG', 'AFEM PRINCIPAL BANQUE BELGOLAISE');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('CALANZ', 'ANZ ACCESS FMO CALL ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('STBCC', 'STANDARD BANK CASH COLLATERAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050012', 'MASTERCARD STANDARD CREDIT USD (EMV)');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('040002', 'CUSTOMERS FEM ACCOUNT');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050013', 'MASTERCARD PLATINUM DEBIT USD (EMV)');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('070001', 'POOL CAR FUND DIGITAL');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('070004', 'PUBLIC OFFERS COLLECTIONS');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050014', 'MASTERCARD STANDARD DEBIT USD (EMV)');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050015', 'MASTERCARD GOLD DEBIT USD (EMV)');

insert into tb_restr_aclass (ACCOUNT_CLASS, ACLASS_DESC)
values ('050016', 'VISACARD  CORPORATE');

----------------------------------------------------------------------------------------------------------
insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050014', 'MASTERCARD STANDARD DEBIT USD (EMV)');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050015', 'MASTERCARD GOLD DEBIT USD (EMV)');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050016', 'VISACARD  CORPORATE');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050017', 'VISACARD - CLASSIC-DIGITAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050018', 'VISACARD - PLATINUM-DIGITAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050019', 'PLATINUM NAIRA CARD ACCOUNT - CREDIT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010025', 'EVERGREEN ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('070005', 'ACCESSPAY PAYMENTS  ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050003', 'VISACARD CLASSIC COLLATERAL ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050002', 'VISACARD PLATINUM COLLATERAL ACCOUNT-DIGITAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050001', 'VISACARD COLLATERAL ACCOUNT-DIGITAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010001', 'CURRENT ACC. -  CORPORATE');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050024', 'THE BLACK CARD-DIGITAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050025', 'PRIVATE BANK CARDS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050006', 'MASTERCARD- PLATINUM');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050005', 'VISA CARD CORP. COLLATERAL ACCOUNT-DIGITAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050004', 'VISACARD GOLD COLLATERAL ACCOUNT-DIGITAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('100001', 'CURRENT ACCOUNT OTHER BANKS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('060003', 'COLLECTIONS ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('060004', 'CASH BACKED FACILITIES');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010013', 'BDC DOMICILIARY ACCOUNT - EUR,GBP,USD');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('070007', 'ACCESS FIXED INCOME FUND');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('060005', 'SECURITY DEPOSIT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('070008', 'ACCESS NEFT ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('200001', 'TERM DEPOSIT-  CORPORATE');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('020001', 'SAVINGS ACC STAFF');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050026', 'PREPAID CARD-DIGITAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('200002', 'TERM DEPOSIT-  RETAIL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('080004', 'IDC PROGRAM (IDCP) ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010022', 'FIXED INCOME PRIME BROKERAGE');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('APBNPA', 'AFEM  PRINCIPAL BNP PARIS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('AMSTAN', 'AFEM MAIN STAN CHART LON');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCSTAN', 'CASH COLL STAN CHART LON');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('ICMCMZ', 'MIB INT ON CASH COLL COMMERZBANK');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('GTGDOM', 'GTBANK GAMBIA DOM ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('PROJEC', 'PROJECT ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('AMJPM', 'AFEM MAIN JP MORGAN CHASE');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('MGSANY', 'MONEY GRAM SETT. ACCOUNT NEW YORK');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CITICH', 'ICB CITI LONDON INTEREST AND CHARGE');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CTNCSG', 'ICB CITI LONDON CASH COLL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('COMTCG', 'COMMERZBANK TRADING ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('AMMCNY', 'MIB FEM A/C CITIBANK (NY)');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('VISCNY', 'VISA SETT ACCOUNT CITIBANK NY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCAUK', 'CASH COLL ACCESS BANK UK');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010026', 'AUTO DEPOSIT  CASA');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('GLOTRC', 'GLOBAL TRADE ACCT. CONFIRMED LC');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('ISLRSR', 'GISL RECEIVABLE STAFF REDUNDANCY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('IRLRST', 'IRL RECEIVABLE STAFF REDUNDANCY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('IFILSR', 'IFIL RECEIVABLE STAFF REDUNDANCY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('ITLRSR', 'ITL RECEIVABLE STAFF REDUNDANCY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('IFCASA', 'REPLICATED ACCOUNTS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INVASS', 'INVESTMENT IN ASSOCIATE');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DIFNES', 'DILLUX S.A FINBANK ESCROW ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('RECOV', 'RECOVERABLE EXPENSE EXPANSION PROJ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('RECFCY', 'RECOVERABLE EXPANSION PROJ FCY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('COLL', 'COLLECTION ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('ICMLSR', 'ICML RECEIVABLE STAFF REDUNDANCY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('SMIV', 'SME INVESTMENTS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('LTIV', 'LONG TERM INVESTMENTS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('STBD', 'STATE GOVT BONDS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('ICMLCP', 'ICML RECEIVABLE CUSTOMER PAYMENT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INVBMB', 'BLUE INTERCONTINENTAL MICROFINANCE');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010032', 'TEST FOR VIDEO');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('AGLOTR', 'GLOBAL TRADE ACCOUNT: ASSET');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('300008', 'AUTO DEPOSIT TD');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('300002', 'RECURRING TERM DEPOSIT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('020011', 'SOLO CHECKING ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('SCHOPG', 'STANDARD CHARTERED NIG OPERTIN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('BLFCAS', 'BANQUE LIBANO -FRA CASH COLL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('BLFOPG', 'BANQUE LIBANO -FRA OPERATNG ACC');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('ABSOPG', 'ABSA OPERATING  ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('ABSCAS', 'ABSA BANK CASH COLLATERAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('BNPOPG', 'BNP PARIS OPERATING ACCOUNT ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('BYBOPG', 'BYBLOS BANK OPERATING ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CITSEC', 'CITIBANK TREASURY CUSTODY ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050035', 'PLATINUM PLUS VISA CREDIT CARD COLLATERAL-DIGITAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('FUTPSN', 'FUTURES USD POSITION ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('LGLOTR', 'GLOBAL TRADE ACCT. UNCONFIRMED LC');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010035', 'DOMICILIARY GOVT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010037', 'DOM. ACCOUNTS - PENSION BODIES');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('060008', 'STATE GOVT CURR COLLECTION ACCT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('060009', 'LOCAL GOVT CURR COLLECTION ACCT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010062', 'EVERYDAY BANKING (DOMICILIARY)');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('BOBCC', 'BANK OF BEIRUT CC ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('BYBCC', 'BYBLOS BANK CASH COLL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('JPMCC', 'JP MORGAN CHASE CASH COLLATERAL ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('SUMCC', 'SUMITOMO MITSUI CASH COLL ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('SVHCC', 'SVENSKA HANDELSBANEN CASH COLL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('MABOP', 'MASHREQ BANK MAIN ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('SUMOP', 'SUMITOMO MBC OPERATING ACC');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DTLOP', 'DEUTSCHE LONDON OPERATING');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CRSOP', 'CREDIT SUISSE OPERATING A/C');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010030', 'WANTONG DOM CORPORATE');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('040004', 'CUSTOMERS FX OTC MARGIN ACCOUNTS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('090003', 'PTA CASA ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('090004', 'MOBILE TELLERING ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010049', 'CURRENT LOCAL GOVT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010052', 'CURRENT INSURANCE COMPANIES');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('020038', 'DB SUNDRY FIXED DEPOSITS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('200008', 'TD ACCOUNT CLASS FOR INDIVIDUALS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('200011', 'DB D - CALL INDIVIDUALS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('020026', 'SMARTSAVERS DIGITAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010036', 'DOMICILIARY STATE GOVT ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('200010', 'DB TD ACCOUNT CLASS FOR GOVT AGENCIES/PARASTATALS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('200013', 'DB TD - DIN CORPORATE BODIES');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('200016', 'DB TD - MSME ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('200017', 'DB TD NEW CASH COLLATERAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('200019', 'DB TD CASH COLLATERAL MSME');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('200018', 'DB TD PREVILEGE BANKING');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('040007', 'CASH COLLATERAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('090007', 'CREDIT CARD  - INTERNAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('020041', 'ACCESS YELLO REGULAR TIER 2 ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('020042', 'ACCESS YELLO REGULAR TIER 3 ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('060006', 'CORPORATE COLLECTIONS ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('020014', 'ACCESS MONEY AGENT ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010029', 'WANTONG DOM INDIVIDUAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('040005', 'ESCROW ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('UBOA', 'UNICREDIT BANK OPERATING ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('070011', 'ETRANZACT VIRTUAL ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('020040', 'ACCESS YELLO ACCOUNT REGULAR TIER 1');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050034', 'PLATINUM PLUS VISA CREDIT CARD-DIGITAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010047', 'CURRENT FEDERAL GOVT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010048', 'CURRENT STATE GOVT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('070014', 'DIAMONDXTRA WALLET');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DEUCC', 'DEUTSCHE BANK AG CASH COLL ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050036', 'ACCESS TRAVEL CARD-DIGITAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010028', 'WANTONG CURRENT ACCOUNT CORPORATE');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('020028', 'EVERYDAY BANKING SAVINGS - ETRANZACT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('090005', 'TRADE CONTRACTS RECEIVABLE CASA');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('080008', 'ON LENDING COLLECTION ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('FRBTA', 'FIRSTRAND BANK TRADING ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('200009', 'DB TD ACCOUNT CLASS FOR CORPORATE BODIES');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('200015', 'DB TD CORPORATE BODIES SPECIAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050038', 'DUAL TRANSACTION SERVICE (DTS) CREDIT CARD');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010060', 'DBA-TRADER LITE (Business)');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('090002', 'SETTLEMENT ACCOUNT (INTERNAL)   ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('EXPCLD', 'EXPORT PROCEED CITIBANK LONDON');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('ESCWA', 'ESCROW COLLATERAL NOSTRO ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('040006', 'CUSTOMERS FUTURES NGN ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010033', 'ACCESS DIGI SALARY ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('020030', 'AGENCY BANKING');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('020031', 'DIAMONDXTRA COLL. ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('070009', 'DIAMOND MOBILE BANK PLATFORM              ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('020037', ' DIAMONDXTRA TIER 2');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DBNOST', 'DBA NOSTRO ACCOUNT CLASS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('200012', 'DB TD - CALL FOR CORPORATE BODIES');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('200014', 'DB TD INDIVIDUAL SPECIAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('200021', 'EVERGREEN ACCOUNT SAVINGS VARIANT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('020039', 'EVERGREEN ACCOUNT SAVINGS VARIANT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('200007', 'ACCESS SAVINGS PLUS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('020025', 'NIRSAL TIER II SAVINGS ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('020029', 'EVERYDAY BANKING SAVINGS - UPPERLINK');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010055', 'CURRENT STOCKBROKERS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('060007', 'GOVT CURRENT COLLECTION ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010053', 'CURRENT FINANCE COMPANIES');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010059', 'DBA-TRADER LITE (Ind)');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010061', 'DBA-SPECIAL SCHEME');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('SLTIV', 'SUBSIDIARIES LONG TERM INVESTMENTS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010056', 'CURRENT FOREIGN BANKS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010051', 'CURRENT COMMUNITY BANKS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010045', 'CURRENT ACC. -  CORP (PRIVATE BANKING)');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('BBTA', 'BYBLOS BANK TRADING ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('070012', 'NIBSS FASTER PAYMENTS (NFP) A/C');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010027', 'WANTONG CURRENT ACCOUNT INDIVIDUAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050037', 'STUDENT CREDIT CARD NGN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010054', 'CURRENT MORTGAGE INSTITUTIONS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('FRBCC', 'FIRSTRAND BANK CASH COLLATERAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('FRBOA', 'FIRSTRAND BANK OPERATING ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('070010', 'DIAMOND VIRTUAL ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('070013', 'ACCESS MONEY WALLET');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('200020', 'TERM DEPOSIT- GOVT AGENCIES/PARASTATALS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('070015', 'ACCESS YELLO WALLET');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010046', 'DOMICILIARY ACC - CORP (PRIVATE BANKING)');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050007', 'MASTERCARD - STANDARD-DIGITAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050008', 'MASTERCARD NAIRA DEBIT (EMV)');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050027', 'PREPAID MASTER CARD ACCOUNT-USD500-DIGITAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050009', 'MASTERCARD  - CORPORATE-DIGITAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050028', 'PREPAID MASTER CARD ACCOUNT -USD100-DIGITAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050010', 'MASTERCARD- GOLD');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('040003', 'CUSTOMERS LC MARGIN ACCOUNTS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050029', 'INTERSWITCH E CASH CARD ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050030', 'COLLATERAL ACCOUNT - NAIRA CREDIT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('MFAUK', 'MAIN AFEM ACCESS BANK UK');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOMAUK', 'DOMICILIARY ACCOUNT ACCESS BANK UK');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DEUGMD', 'ICB DEUTSCHE BANK  FRFT DOM');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CBTA', 'CITI BANK TRADING ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DEUUKD', 'ICB DEUTSCHE BANK LONDON DOM');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CITIIN', 'ICB CITI NY INTERBANK');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('070002', ' DEPOSIT FOR FX (USD)');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('070003', 'DANGOTE FLOUR SHARE PROCEEDS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('070006', 'POS-IN-BRANCH');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('HSBINT', 'HSBC INTEREST AND CHARGES');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('IBUKIN', 'ICB INTERCONTINENTAL BANK UK INTERE');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('IBUKCH', 'ICB INTERCONTINENTAL BANK UK INTERE');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('COMINT', 'ICB COMMERZ BANK INTEREST AND CHARG');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DEUINT', 'ICB DEUTSCHE BANK  FRFT INTEREST AN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('UBAINT', 'ICB UBA NY INTEREST AND CHARGES');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('BBINTC', 'BANK OF BEIRUT INTEREST AND CHA');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('BNPINT', 'BNP PARIBAS - BRUSSELS INTEREST');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('UBSINT', 'UBS INTEREST AND CHARGES');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('HSBCMA', 'HSBC MAIN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('IBUKMA', 'ICB INTERCONTINENTAL BANK UK MAIN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('AFEM', 'FX BALANCE - AFEM MAIN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCOVER', 'FX BALANCE - CASH COVER');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INTCOV', 'FX BALANCE - INTEREST ON CASH COVER');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050023', 'VISACARD GOLD-DIGITAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('030001', 'MONEY MARKET ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('200005', 'STRICT CALL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOM', 'FX BALANCE - DOMICILIARY ACCOUNTS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INTDOM', 'INTEREST RECEIVABLE - DOM. ACCOUNTS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('NODANZ', 'ANZ NON OIL EXPORT DOM');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('APCLON', 'AFEM PRINCIPAL CITIBANK LONDON');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCFBN', 'CASH COLLATERAL FBN LONDON');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INCFBN', 'INT ON CASH COLL FBN LONDON');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('AFEMM', 'AFEM PRINCIPAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CASHCO', 'CASH COLLATERAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INTCC', 'INTEREST ON CASH COLLATERAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOMACC', 'DOMICILIARY ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INTDAC', 'INTEREST DOMICILIARY ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('EXPPRO', 'EXPORT PROCEEDS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INTEXP', 'INTEREST EXPORT PROCEEDS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('APANZ', 'AFEM  PRINCIPAL ANZ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCANZ', 'CASH COLLATERAL ANZ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOMANZ', 'DOMICILIARY ACCOUNT ANZ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('EXPANZ', 'EXPORT PROCEEDS ANZ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('060001', 'ADVANCE PAYMENT GUARANTEE FUNDS ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('060002', 'CASH BUILD UP ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('080006', 'BID FINANCE FACILITY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INDANZ', 'INTEREST ON DOM ACCOUNT ANZ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INCANZ', 'INT ON CASH COLLATERAL ANZ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INEANZ', 'INTEREST ON EXPORT PROCEEDS ANZ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('APCINY', 'AFEM PRINCIPAL CITIBANK NY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCCTNY', 'CASH COLLATERAL CITIBANK NY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOMCNY', 'DOMICILIARY ACCOUNT CITIBANK NY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('EXPCNY', 'TRADING ACCOUNT CITI BANK NY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INDCNY', 'INTEREST ON DOM ACCOUNT CITIBANK NY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INCCNY', 'INT ON CASH COLLATERAL CITIBANK');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INECNY', 'INT ON EXPORT PROCEEDS CITIBANK NY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('APHSBC', 'AFEM PRINCIPAL HSBC');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INCHSB', 'INT ON CASH COLLATERAL HSBC');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCHSB', 'CASH COLLATERAL HSBC');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('APCILN', 'AFEM  PRINCIPAL CITIBANK LONDON');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('APUBA', 'AFEM  PRINCIPAL UBA NY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCUBA', 'CASH COLLATERAL UBA');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('200006', 'ACCESS DIAMOND FUND ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('090001', 'CASA MANUAL INTERBRANCH ACCOUNT ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('080001', 'ACP LOAN ACCOUNT PRODUCT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('200003', 'ACCESS GOLD INVESTMENT ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('080002', 'FACILITY UPGRADE SUPPORT SCHEME (FUSS)');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('080003', 'STAFF CAR ACQUISITION SCHEME(SCAS)');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('200004', 'SECURITY DEPOSIT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('080005', 'PAST DUE LOAN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INCUBA', 'INT ON CASH COLLATERAL ANZ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('APBNP', 'AFEM  PRINCIPAL BNP GENEVA');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('APUBN', 'AFEM  PRINCIPAL UBN LONDON');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('APFBN', 'AFEM  PRINCIPAL FBN LONDON');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('POANZ', 'OFFSHORE PUB OFFER - ANZ');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('POCINY', 'OFFSHORE PUB OFFER CITINY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INBLG', 'INTEREST BELGOLAISE BANK');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('ACCBL', 'CBI AFEM  CBCLN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('STBCCI', 'STANDARD BANK CASH COLL INTEREST');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('STBFEM', 'STANDARD BANK AFEM PRINCIPAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INGCC', 'ING CASH COLLATERAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INGFEM', 'ING AFEM PRINCIPAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INGCCI', 'ING CASH COLLATERAL INTEREST');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('UBSFEM', 'UBS AFEM PRINCIPAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('UBSCCI', 'UBS CASH COLLATERAL INTEREST');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('UBSCC', 'UBS CASH COLLATERAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCDAN', 'CASH COLLATERAL DANSKE BANK');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('EPABUK', 'EXPORT PROCEED ACCESS BANK UK');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('IBUKCC', 'ICB INTERCONTINENTAL BANK UK');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('COMCCG', 'ICB COMMERZ BANK CASH CALL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('COMCCL', 'ICB COMMERZ BANK CASH C');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('UBSCHS', 'ICB UBS CASH CALL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('BNKCFB', 'ICB BANK BEIRUT CASH CALL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('BNPCHB', 'BNP PARIBAS - BRUSSELS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CTCHCG', 'ICB CITI NEWYORK CASH CALL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DETCHG', 'ICB DEUTSCHE BANK CASH CALL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('HSBCHL', 'ICB HSBC LND CHECKING');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('040001', 'LC ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050021', 'CLASSIC NAIRA CARD ACCOUNT - CREDIT-DIGITAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050011', 'MASTERCARD PLATINUM CREDIT USD (EMV)');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050022', 'VISA  CLASSIC DEBIT-DIGITAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050020', 'GOLD NAIRA CARD ACCOUNT - CREDIT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010003', 'CURRENT ACCOUNT STAFF');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('080007', 'AMCON COLLECTION ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('IBDMUK', 'ICB INTERCONTINENTAL BANK DOM');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CNNDMG', 'ICB COMMERZ BANK DOM');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DEUCCG', 'ICB DEUTSCHE BANK  FRFT CASH CALL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DETDMU', 'ICB DEUTSCHE NY DOM');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('STBMA', 'ICB STANDARD BANK SA MAIN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('IBUKMS', 'ICB INTERCONTINENTAL BANK UK MAIN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CITMAS', 'CITI NY MASTERCARD');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CILNVI', 'CITI LONDON VISA');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CILNWE', 'ICB CITI NY WESTERN UNION');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CITCNH', 'CITIBANK TRADING ACCOUNT CNH');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('ZAMESC', 'ACCESS BANK ZAMBIA ESC');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010007', 'DISTRIBUTORS CURRENT ACC-CEMENT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('010008', 'DISTRIBUTORS CURRENT ACC -TELECOMS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('ACSCLN', 'CBI AFEM  STAN CHART LON');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('ACHSBC', 'CBI AFEM  STAN CHART LON');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('ACDBAG', 'CBI AFEM  DEUTSCHE A.G');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCCSCL', 'CBI CASH COLL STAN CHART LON');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCCHSB', 'CBI CASH COLL HSBC');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCCDEU', 'CBI CASH COLL DEUTSCHE BANK');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('EPCHSJ', 'CBI EXPORT PRO HSBC J.B');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOMCLD', 'DOMICILIARY ACCOUNT CITIBANK LONDON');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('APDBNY', 'AFEM  PRINCIPAL DEUTSCHE BANK NY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCDBNY', 'CASH COLLATERAL DEUTSCHE BANK NY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INDBNY', 'INTEREST DEUTSCHE BANK NY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCUBN', 'CASH COLLATERAL UBN LONDON');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('EPCCBC', 'CBI EXPORT PROCEEDS CBCLN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('EPCSCL', 'CBI EXPORT PRO STAN CHART LON');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('EPCDEU', 'CBI EXPORT PRO DEUTSCHE');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('EPCDAG', 'CBI EXPORT PRO DEUTSCHE A.G');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('PCCCBC', 'CBI PLACEMENT CBCLN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOCSCL', 'DOM STAN CHART LON');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOCCBC', 'CBI DOM CBCLN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOCSCN', 'CBI DOM STAN CHART NIG');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOCHSN', 'DOM HSBC N.Y');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOCHSB', 'CBI DOM HSBC');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOCDAG', 'CBI DOM DEUTSCHE A.G');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('AMCMZB', 'MIB AFEM COMMERZBANK');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCMCTN', 'MIB CASH COLL CITIBANK NY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCMCMZ', 'MIB CASH COLL COMMERZABNK');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOMCMZ', 'MIB DOM COMMERZBANK');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DOMCTN', 'MIB DOM CITIBANK NY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('EPMCMZ', 'MIB EXPORT PROCEEDS COMMERZBANK');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('PCMCTN', 'MIB PLACEMENT CITIBANK NY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('PCMCMZ', 'MIB PLACEMENT COMMERZBANK');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CAMHAB', 'MIB CALL HABIBSON');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CAMCMZ', 'MIB CALL COMMERZBANK');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('TRADLN', 'TRADE LINE');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('PAYB', 'ACC PAYABLE EXPANSION PROJECT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('EPUBS', 'EXPORT PROCEEDS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CCFOR', 'CASH COLLATERAL FORTIS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CURR', 'CURRENT ACCT WITH OTHER BANKS');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('ANZESC', 'ANZ ESCROW');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INCDEU', 'INT ON CASH COLLATERAL DEUTSCHE NY');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DUES', 'DUE TO SUBSIDARIES');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('INABUK', 'INT  & CHARGES ACCESS BANK UK');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('BOCDA', 'BANK OF CHINA DOM ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('OPGACC', 'ACCESS UK OPERATING  ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('OPGACT', 'OPERATING ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('COMMAI', 'ICB COMMERZ BANK MAIN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DENYMA', 'ICB DEUTSCHE NY MAIN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('DELNMA', 'ICB DEUTSCHE BANK LONDON MAIN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CITIMA', 'ICB CITI NY MAIN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('FBNMAI', 'ICB CITI LONDON MAIN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('UNMAIN', 'ICB UNION BANK UK  MAIN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('UBSMAI', 'ICB UBS MAIN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('UBSMAU', 'ICB UBA NY MAIN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('WESTMA', 'WESTLB  MAIN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('BBMAIN', 'ICB BANK OF BEIRUT MAIN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('BNPMAI', 'ICB BNP PARIBAS - BRUSSELS MAIN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CILNMA', 'ICB CITI LONDON MAIN');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('STCHDO', 'STANDARD CHARTERED DOMICIL ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('APBLG', 'AFEM PRINCIPAL BANQUE BELGOLAISE');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('CALANZ', 'ANZ ACCESS FMO CALL ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('STBCC', 'STANDARD BANK CASH COLLATERAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050012', 'MASTERCARD STANDARD CREDIT USD (EMV)');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('040002', 'CUSTOMERS FEM ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('050013', 'MASTERCARD PLATINUM DEBIT USD (EMV)');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('070001', 'POOL CAR FUND DIGITAL');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('030002', 'CALL ACCOUNT');

insert into tb_restr_aclass_chg (ACCOUNT_CLASS, ACLASS_DESC)
values ('070004', 'PUBLIC OFFERS COLLECTIONS');

---------------------------------------------------------------------------------------------------------------

insert into tb_restr_trn_code (TRN_CODE)
values ('ABT');

insert into tb_restr_trn_code (TRN_CODE)
values ('CIN');

insert into tb_restr_trn_code (TRN_CODE)
values ('DIN');

insert into tb_restr_trn_code (TRN_CODE)
values ('DTI');

insert into tb_restr_trn_code (TRN_CODE)
values ('MCD');

insert into tb_restr_trn_code (TRN_CODE)
values ('MSD');

insert into tb_restr_trn_code (TRN_CODE)
values ('PLF');

insert into tb_restr_trn_code (TRN_CODE)
values ('SAC');

insert into tb_restr_trn_code (TRN_CODE)
values ('TAC');

insert into tb_restr_trn_code (TRN_CODE)
values ('VAT');

------------------------------------------------------------------------------------------------------------

insert into tb_screen_details (SCREEN_ID, SCREEN_NAME)
values ('CRM', 'Default Profile');

insert into tb_screen_details (SCREEN_ID, SCREEN_NAME)
values ('CRMA', 'Additional Profile');

insert into tb_screen_details (SCREEN_ID, SCREEN_NAME)
values ('CRMP', 'Push Profile');

insert into tb_screen_details (SCREEN_ID, SCREEN_NAME)
values ('CPS', 'Profile Summary');

insert into tb_screen_details (SCREEN_ID, SCREEN_NAME)
values ('CGM', 'Charge Maintenance');

insert into tb_screen_details (SCREEN_ID, SCREEN_NAME)
values ('CGS', 'Charge Statement');

insert into tb_screen_details (SCREEN_ID, SCREEN_NAME)
values ('MSM', 'Message Maintenance');

insert into tb_screen_details (SCREEN_ID, SCREEN_NAME)
values ('URM', 'User Maintenance');

insert into tb_screen_details (SCREEN_ID, SCREEN_NAME)
values ('RLM', 'Role Maintenance');

insert into tb_screen_details (SCREEN_ID, SCREEN_NAME)
values ('ADT', 'Application Audit');

insert into tb_screen_details (SCREEN_ID, SCREEN_NAME)
values ('CPD', 'Change Password');

insert into tb_screen_details (SCREEN_ID, SCREEN_NAME)
values ('TMN', 'Termination');

insert into tb_screen_details (SCREEN_ID, SCREEN_NAME)
values ('STA', 'Alert Status');

insert into tb_screen_details (SCREEN_ID, SCREEN_NAME)
values ('JOB', 'Jobs');

insert into tb_screen_details (SCREEN_ID, SCREEN_NAME)
values ('UPD', 'Uploads');

insert into tb_screen_details (SCREEN_ID, SCREEN_NAME)
values ('PRS', 'Prospects');

insert into tb_screen_details (SCREEN_ID, SCREEN_NAME)
values ('GPM', 'Group Maintenance');

insert into tb_screen_details (SCREEN_ID, SCREEN_NAME)
values ('PMT', 'Promotions');

insert into tb_screen_details (SCREEN_ID, SCREEN_NAME)
values ('CRME', 'External Profile');

COMMIT;
---------------------------------------------------------------------------------------------------------------
