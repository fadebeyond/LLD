package org.lld.gaurang.splitwiser.Command;

public enum CommandsEnum {
    SHOW("SHOW"),
    EXPENSE("EXPENSE"),
    CREATEUSERS("CREATEUSERS");

    private final String commandName;

    CommandsEnum(String commandName){
        this.commandName=commandName;
    }
    public String getCommandName() {
        return commandName;
    }
}
