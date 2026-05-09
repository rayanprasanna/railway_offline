package com.universl.smsnotifier;

import java.util.List;

/**
 * Created by Tharindu on 10/27/2018.
 */

public class MsgOperatorFactory {

    public static MessageOperator createMessageOperator(String number,String... identifiers) {
        MessageOperator dialogOperator = new MessageOperator();
        dialogOperator.setNumber(number);
        for (String identifier : identifiers) {
            dialogOperator.getIdentifiers().add(identifier);
        }
        return dialogOperator;
    }
/*

    public static List<MessageOperator> messageOperatorList(String operators...){

    }
*/

    public static MessageOperator createDialogOperatorA() {
        MessageOperator dialogOperator = new MessageOperator();
        dialogOperator.setNumber(Constants.NUM_IDEARMART1);
        dialogOperator.getIdentifiers().add(Constants.SP_DIALOG1);
        dialogOperator.getIdentifiers().add(Constants.SP_DIALOG2);
        dialogOperator.getIdentifiers().add(Constants.SP_DIALOG3);
        return dialogOperator;
    }

    public static MessageOperator createDialogOperatorB() {
        MessageOperator dialogOperator = new MessageOperator();
        dialogOperator.setNumber(Constants.NUM_IDEARMART2);
        dialogOperator.getIdentifiers().add(Constants.SP_DIALOG1);
        dialogOperator.getIdentifiers().add(Constants.SP_DIALOG2);
        dialogOperator.getIdentifiers().add(Constants.SP_DIALOG3);
        return dialogOperator;
    }

    public static MessageOperator createMobitelOperatorA() {
        MessageOperator dialogOperator = new MessageOperator();
        dialogOperator.setNumber(Constants.NUM_MOBITEL);
        dialogOperator.getIdentifiers().add(Constants.SP_MOBITEL);
        return dialogOperator;
    }


}
