package org.example.operations.processors;

import org.example.operations.ConsoleOperationType;
import org.example.operations.OperationCommandProcessor;

import java.sql.SQLOutput;

public class ExitProcessor implements OperationCommandProcessor
{
    @Override
    public void processOperation() {
        System.out.println("Вызвано завершение работы программы!");
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return ConsoleOperationType.EXIT;
    }
}
