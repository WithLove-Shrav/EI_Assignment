package StrategyTextEditor;

public class CapitalizeStrategy implements TextFormatStrategy {
    @Override
    public String format(String text) {
        if (text == null || text.isEmpty())
            return text;
        String[] words = text.split(" ");
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                sb.append(Character.toUpperCase(word.charAt(0)));
                if (word.length() > 1)
                    sb.append(word.substring(1).toLowerCase());
                sb.append(" ");
            }
        }
        return sb.toString().trim();
    }
}
