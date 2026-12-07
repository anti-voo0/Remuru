package androidx.media3.extractor.heif;

import androidx.media3.common.util.s0;
import androidx.media3.extractor.t;
import java.io.IOException;

/* JADX INFO: compiled from: HeifSniffer.java */
/* JADX INFO: loaded from: classes3.dex */
final class c {
    private c() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006b, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(t tVar, boolean z10) throws IOException {
        int i10;
        s0 s0Var = new s0(16);
        boolean z11 = true;
        while (true) {
            s0Var.f0(8);
            if (!tVar.n(s0Var.f(), 0, 8, true)) {
                return false;
            }
            long jW = s0Var.W();
            int iB = s0Var.B();
            if (jW != 1) {
                i10 = 8;
            } else {
                if (!tVar.n(s0Var.f(), 8, 8, true)) {
                    return false;
                }
                jW = s0Var.b0();
                i10 = 16;
            }
            long j10 = i10;
            if (jW < j10) {
                return false;
            }
            int i11 = (int) (jW - j10);
            if (z11) {
                if (iB != 1718909296 || i11 < 8) {
                    break;
                }
                s0Var.f0(4);
                tVar.j(s0Var.f(), 0, 4);
                if (s0Var.B() != 1751476579) {
                    return false;
                }
                if (!z10) {
                    return true;
                }
                tVar.q(i11 - 4);
                z11 = false;
            } else {
                if (iB == 1836086884) {
                    return true;
                }
                if (i11 != 0) {
                    tVar.q(i11);
                }
            }
        }
    }
}