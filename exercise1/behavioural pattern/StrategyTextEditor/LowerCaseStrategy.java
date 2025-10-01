package StrategyTextEditor;

public class LowerCaseStrategy implements TextFormatStrategy {
    @Override
    public String format(String text) {
        return text.toLowerCase();
    }
}
