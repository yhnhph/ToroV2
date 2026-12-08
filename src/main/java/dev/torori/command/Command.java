package dev.torori.command;

public interface Command {
    String name();

     void execute(String[] args);
}