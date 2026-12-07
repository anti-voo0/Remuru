package net.time4j.history;

import androidx.datastore.preferences.protobuf.n2;
import net.time4j.engine.b0;
import net.time4j.l0;

/* JADX INFO: compiled from: Computus.java */
/* JADX INFO: loaded from: classes7.dex */
public enum e {
    WESTERN,
    EASTERN;

    public l0 a(int i10) {
        int i11;
        int iB = b(i10);
        if (iB > 31) {
            iB -= 31;
            i11 = 4;
        } else {
            i11 = 3;
        }
        return (this != WESTERN || i10 <= 1582) ? l0.C1(m.h(i10, i11, iB), b0.MODIFIED_JULIAN_DATE) : l0.x1(i10, i11, iB);
    }

    int b(int i10) {
        int i11;
        int i12;
        if (i10 < 532) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
        }
        int i13 = i10 / 100;
        if (this != WESTERN || i10 <= 1582) {
            i11 = 15;
            i12 = 0;
        } else {
            int i14 = ((i13 * 3) + 3) / 4;
            i11 = (i14 + 15) - (((i13 * 8) + 13) / 25);
            i12 = 2 - i14;
        }
        int i15 = i10 % 19;
        int i16 = ((i15 * 19) + i11) % 30;
        int i17 = i16 / 29;
        int iA = (i16 + 21) - n2.a(i15, 11, (i16 / 28) - i17, i17);
        return (7 - ((iA - (7 - ((((i10 / 4) + i10) + i12) % 7))) % 7)) + iA;
    }
}