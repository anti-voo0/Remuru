package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.h1;
import androidx.media3.container.h;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: HevcConfig.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<byte[]> f55555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f55556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f55557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f55558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f55559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f55560f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f55561g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f55562h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f55563i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f55564j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f55565k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f55566l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f55567m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f55568n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f55569o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.q0
    public final String f55570p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.annotation.q0
    public final h.k f55571q;

    private l0(List<byte[]> list, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, float f10, int i22, @androidx.annotation.q0 String str, @androidx.annotation.q0 h.k kVar) {
        this.f55555a = list;
        this.f55556b = i10;
        this.f55557c = i11;
        this.f55558d = i12;
        this.f55559e = i13;
        this.f55560f = i14;
        this.f55561g = i15;
        this.f55562h = i16;
        this.f55563i = i17;
        this.f55564j = i18;
        this.f55565k = i19;
        this.f55566l = i20;
        this.f55567m = i21;
        this.f55568n = f10;
        this.f55569o = i22;
        this.f55570p = str;
        this.f55571q = kVar;
    }

    public static l0 a(androidx.media3.common.util.s0 s0Var) throws ParserException {
        return b(s0Var, false, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static l0 b(androidx.media3.common.util.s0 s0Var, boolean z10, @androidx.annotation.q0 h.k kVar) throws ParserException {
        boolean z11;
        int i10;
        h.g gVarX;
        int i11;
        try {
            if (z10) {
                s0Var.l0(4);
            } else {
                s0Var.l0(21);
            }
            int iU = s0Var.U() & 3;
            int iU2 = s0Var.U();
            int iG = s0Var.g();
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            while (true) {
                z11 = true;
                if (i13 >= iU2) {
                    break;
                }
                s0Var.l0(1);
                int iC0 = s0Var.c0();
                for (int i15 = 0; i15 < iC0; i15++) {
                    int iC02 = s0Var.c0();
                    i14 += iC02 + 4;
                    s0Var.l0(iC02);
                }
                i13++;
            }
            s0Var.j0(iG);
            byte[] bArr = new byte[i14];
            h.k kVar2 = kVar;
            int i16 = -1;
            int i17 = -1;
            int i18 = -1;
            int i19 = -1;
            int i20 = -1;
            int i21 = -1;
            int i22 = -1;
            int i23 = -1;
            int i24 = -1;
            int i25 = -1;
            int i26 = -1;
            int i27 = -1;
            float f10 = 1.0f;
            String strL = null;
            int i28 = 0;
            int i29 = 0;
            while (i28 < iU2) {
                int iU3 = s0Var.U() & 63;
                int iC03 = s0Var.c0();
                int i30 = i12;
                h.k kVarC = kVar2;
                while (i30 < iC03) {
                    int iC04 = s0Var.c0();
                    boolean z12 = z11;
                    byte[] bArr2 = androidx.media3.container.h.F;
                    int i31 = iU;
                    System.arraycopy(bArr2, i12, bArr, i29, bArr2.length);
                    int length = i29 + bArr2.length;
                    System.arraycopy(s0Var.f(), s0Var.g(), bArr, length, iC04);
                    if (iU3 == 32 && i30 == 0) {
                        kVarC = androidx.media3.container.h.C(bArr, length, length + iC04);
                        i10 = iU2;
                    } else {
                        if (iU3 == 33 && i30 == 0) {
                            h.C0433h c0433hY = androidx.media3.container.h.y(bArr, length, length + iC04, kVarC);
                            i16 = c0433hY.f49660b + 1;
                            i17 = c0433hY.f49666h;
                            int i32 = c0433hY.f49667i;
                            int i33 = c0433hY.f49668j;
                            i10 = iU2;
                            int i34 = c0433hY.f49669k;
                            i21 = c0433hY.f49663e + 8;
                            i22 = c0433hY.f49664f + 8;
                            int i35 = c0433hY.f49672n;
                            int i36 = c0433hY.f49673o;
                            int i37 = c0433hY.f49674p;
                            float f11 = c0433hY.f49670l;
                            int i38 = c0433hY.f49671m;
                            h.c cVar = c0433hY.f49661c;
                            if (cVar != null) {
                                i11 = i38;
                                strL = androidx.media3.common.util.m.l(cVar.f49635a, cVar.f49636b, cVar.f49637c, cVar.f49638d, cVar.f49639e, cVar.f49640f);
                            } else {
                                i11 = i38;
                            }
                            f10 = f11;
                            i27 = i11;
                            i24 = i36;
                            i25 = i37;
                            i20 = i34;
                            i23 = i35;
                            i19 = i33;
                            i18 = i32;
                        } else {
                            i10 = iU2;
                            if (iU3 == 39 && i30 == 0 && (gVarX = androidx.media3.container.h.x(bArr, length, length + iC04)) != null && kVarC != null) {
                                i12 = 0;
                                i26 = gVarX.f49653d == ((h.a) kVarC.f49681b.get(0)).f49631b ? 4 : 5;
                            }
                        }
                        i12 = 0;
                    }
                    i29 = length + iC04;
                    s0Var.l0(iC04);
                    i30++;
                    z11 = z12;
                    iU = i31;
                    iU2 = i10;
                }
                i28++;
                kVar2 = kVarC;
            }
            return new l0(i14 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iU + 1, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, f10, i27, strL, kVar2);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw ParserException.a("Error parsing".concat(z10 ? "L-HEVC config" : "HEVC config"), e10);
        }
    }

    public static l0 c(androidx.media3.common.util.s0 s0Var, h.k kVar) throws ParserException {
        return b(s0Var, true, kVar);
    }
}