package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.h1;
import com.google.common.collect.k6;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: VvcConfig.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<byte[]> f55347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f55348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f55349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f55350d;

    private e1(List<byte[]> list, int i10, String str, int i11) {
        this.f55347a = list;
        this.f55348b = i10;
        this.f55349c = str;
        this.f55350d = i11;
    }

    public static e1 a(androidx.media3.common.util.s0 s0Var) throws ParserException {
        String str;
        int iU;
        int iU2;
        int i10;
        int i11;
        int i12;
        try {
            if (s0Var.B() != 0) {
                throw ParserException.a("Unsupported VVC version", null);
            }
            int iU3 = s0Var.U();
            int i13 = 1;
            int i14 = ((iU3 >> 1) & 3) + 1;
            str = "L";
            if ((iU3 & 1) != 0) {
                s0Var.l0(1);
                int iU4 = (s0Var.U() >> 4) & 7;
                iU = (s0Var.U() >> 5) & 7;
                int iU5 = s0Var.U() & 63;
                int iU6 = s0Var.U();
                i10 = (iU6 >> 1) & 127;
                str = (iU6 & 1) != 0 ? "H" : "L";
                iU2 = s0Var.U();
                s0Var.l0(iU5);
                if (iU4 > 1) {
                    int iU7 = s0Var.U();
                    for (int i15 = 0; i15 < iU4 - 1; i15++) {
                        if (((iU7 >> (7 - i15)) & 1) != 0) {
                            s0Var.l0(1);
                        }
                    }
                }
                s0Var.l0(s0Var.U() * 4);
                s0Var.l0(6);
            } else {
                iU = 0;
                iU2 = 0;
                i10 = 0;
            }
            int iU8 = s0Var.U();
            int iG = s0Var.g();
            int i16 = 0;
            int i17 = 0;
            while (true) {
                i11 = 12;
                i12 = 13;
                if (i16 >= iU8) {
                    break;
                }
                int iU9 = s0Var.U() & 31;
                int iC0 = (iU9 == 13 || iU9 == 12) ? 1 : s0Var.c0();
                for (int i18 = 0; i18 < iC0; i18++) {
                    int iC02 = s0Var.c0();
                    i17 = iC02 + 4 + i17;
                    s0Var.l0(iC02);
                }
                i16++;
            }
            s0Var.j0(iG);
            byte[] bArr = new byte[i17];
            int i19 = 0;
            int i20 = 0;
            while (i19 < iU8) {
                int iU10 = s0Var.U() & 31;
                int iC03 = (iU10 == i12 || iU10 == i11) ? i13 : s0Var.c0();
                for (int i21 = 0; i21 < iC03; i21++) {
                    int iC04 = s0Var.c0();
                    System.arraycopy(androidx.media3.container.h.F, 0, bArr, i20, 4);
                    int i22 = i20 + 4;
                    s0Var.w(bArr, i22, iC04);
                    i20 = i22 + iC04;
                }
                i19++;
                i13 = 1;
                i11 = 12;
                i12 = 13;
            }
            return new e1(k6.J(bArr), i14, String.format(Locale.US, "vvc1.%d.%s%d", Integer.valueOf(i10), str, Integer.valueOf(iU2)), iU + 8);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw ParserException.a("Error parsing VVC configuration", e10);
        }
    }
}