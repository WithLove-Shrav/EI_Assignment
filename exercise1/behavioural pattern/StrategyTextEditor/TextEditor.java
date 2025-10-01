package StrategyTextEditor;

import java.util.logging.Logger;

public class TextEditor {
    private static final Logger logger = Logger.getLogger(TextEditor.class.getName());
    private TextFormatStrategy strategy;

    public void setStrategy(TextFormatStrategy strategy) {
        this.strategy = strategy;
        logger.info("Strategy set: " + strategy.getClass().getSimpleName());
    }

    public String formatText(String text) {
        if (strategy == null) {
            logger.warning("No strategy set");
            throw new IllegalStateException("No formatting strategy selected.");
        }
        return strategy.format(text);
    }
}
