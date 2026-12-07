package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.h1;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: ExtractorUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class v {
    private v() {
    }

    @md.d
    public static void a(boolean z10, @androidx.annotation.q0 String str) throws ParserException {
        if (!z10) {
            throw ParserException.a(str, null);
        }
    }

    public static int b(int i10) {
        if (i10 == 20) {
            return 63750;
        }
        if (i10 == 30) {
            return p.f56452g;
        }
        switch (i10) {
            case 5:
                return b.f55195a;
            case 6:
                return 768000;
            case 7:
                return p.f56451f;
            case 8:
                return p.f56452g;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return a.f55075g;
            case 12:
                return 7000;
            default:
                switch (i10) {
                    case 14:
                        return b.f55197c;
                    case 15:
                        return 8000;
                    case 16:
                        return a.f55077i;
                    case 17:
                        return c.f55264t;
                    case 18:
                        return 768000;
                    default:
                        return -2147483647;
                }
        }
    }

    public static boolean c(t tVar, byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        try {
            return tVar.n(bArr, i10, i11, z10);
        } catch (EOFException e10) {
            if (z10) {
                return false;
            }
            throw e10;
        }
    }

    public static int d(t tVar, byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        while (i12 < i11) {
            int iH = tVar.h(bArr, i10 + i12, i11 - i12);
            if (iH == -1) {
                break;
            }
            i12 += iH;
        }
        return i12;
    }

    public static boolean e(t tVar, byte[] bArr, int i10, int i11) throws IOException {
        try {
            tVar.readFully(bArr, i10, i11);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean f(t tVar, int i10) throws IOException {
        try {
            tVar.r(i10);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}