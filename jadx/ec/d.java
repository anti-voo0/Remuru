package ec;

import androidx.core.content.g;

/* JADX INFO: compiled from: FormatUtils.java */
/* JADX INFO: loaded from: classes7.dex */
public class d {
    private d() {
    }

    public static String a(String str) {
        int i10;
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        int i11 = 0;
        boolean z10 = false;
        while (i11 < length) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '\'') {
                int i12 = i11 + 1;
                if (i12 >= length || str.charAt(i12) != '\'') {
                    z10 = !z10;
                } else {
                    sb2.append(cCharAt);
                    i11 = i12;
                }
                sb2.append(cCharAt);
            } else if (z10) {
                sb2.append(cCharAt);
            } else if (cCharAt != 'z' && cCharAt != 'Z' && cCharAt != 'v' && cCharAt != 'V' && cCharAt != 'x' && cCharAt != 'X') {
                sb2.append(cCharAt);
            }
            i11++;
        }
        int i13 = 0;
        while (i13 < sb2.length()) {
            char cCharAt2 = sb2.charAt(i13);
            if ((cCharAt2 == ' ' && (i10 = i13 + 1) < sb2.length() && sb2.charAt(i10) == ' ') || cCharAt2 == '[' || cCharAt2 == ']' || cCharAt2 == '(' || cCharAt2 == ')') {
                sb2.deleteCharAt(i13);
                i13--;
                i13++;
            } else {
                i13++;
            }
        }
        String strTrim = sb2.toString().trim();
        if (!strTrim.endsWith(" '")) {
            return strTrim.endsWith(",") ? g.a(strTrim, 1, 0) : strTrim;
        }
        return strTrim.substring(0, strTrim.length() - 2) + "'";
    }
}