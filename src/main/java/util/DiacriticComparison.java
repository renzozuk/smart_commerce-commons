package util;

import java.text.Collator;
import java.text.Normalizer;

public class DiacriticComparison {

    private static String removeDiacritics(String text) {
        if (text == null) {
            return null;
        }

        String normalized = Normalizer.normalize(text, Normalizer.Form.NFD);

        return normalized
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "")
                .toLowerCase();
    }

    public static boolean containsIgnoreDiacritics(String mainString, String subString) {
        if (mainString == null || subString == null) {
            return false;
        }

        String normalizedMain = removeDiacritics(mainString);
        String normalizedSub = removeDiacritics(subString);

        return normalizedMain.contains(normalizedSub);
    }

    public static boolean equalsIgnoreDiacritics(String str1, String str2) {
        Collator collator = Collator.getInstance();
        collator.setStrength(Collator.PRIMARY);
        return collator.compare(str1, str2) == 0;
    }
}
