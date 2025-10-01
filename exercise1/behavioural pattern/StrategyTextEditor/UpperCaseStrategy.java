package StrategyTextEditor;

public class UpperCaseStrategy implements TextFormatStrategy {
    @Override
    public String format(String text) {
        return text.toUpperCase();
    }
}
