package androidx.media3.container;

import androidx.annotation.q0;
import androidx.compose.material3.ob;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.q1;
import androidx.media3.common.util.s0;

/* JADX INFO: compiled from: DolbyVisionConfig.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f49492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f49493c;

    private a(int i10, int i11, String str) {
        this.f49491a = i10;
        this.f49492b = i11;
        this.f49493c = str;
    }

    @q0
    public static a a(s0 s0Var) {
        String str;
        s0Var.l0(2);
        int iU = s0Var.U();
        int i10 = iU >> 1;
        int iU2 = ((s0Var.U() >> 3) & 31) | ((iU & 1) << 5);
        if (i10 == 4 || i10 == 5 || i10 == 7 || i10 == 8) {
            str = "dvhe";
        } else if (i10 == 9) {
            str = "dvav";
        } else {
            if (i10 != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sbA = ob.a(str);
        sbA.append(i10 < 10 ? ".0" : ".");
        sbA.append(i10);
        return new a(i10, iU2, q1.a(sbA, iU2 < 10 ? ".0" : ".", iU2));
    }
}