package br.ufes.circularmarketplace.command;

import java.util.ArrayDeque;
import java.util.Deque;

public class CommandHistory {
    private final Deque<Command> stack = new ArrayDeque<>();

    public void execute(Command c) {
        c.execute();
        stack.push(c);
    }

    public boolean undo() {
        if (stack.isEmpty()) return false;
        stack.pop().undo();
        return true;
    }
}
