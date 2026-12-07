package ec;

import net.time4j.format.j;

/* JADX INFO: compiled from: DualFormatHelper.java */
/* JADX INFO: loaded from: classes7.dex */
public class b {
    public static String a(j jVar, char c10, int i10) {
        if (!jVar.l()) {
            return jVar.q(i10);
        }
        int i11 = c10 - '0';
        String string = Integer.toString(i10);
        if (i11 == 0) {
            return string;
        }
        StringBuilder sb2 = new StringBuilder();
        int length = string.length();
        for (int i12 = 0; i12 < length; i12++) {
            sb2.append((char) (string.charAt(i12) + i11));
        }
        return sb2.toString();
    }
}