package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.h1;
import androidx.media3.container.h;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: AvcConfig.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<byte[]> f55287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f55288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f55289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f55290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f55291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f55292f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f55293g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f55294h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f55295i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f55296j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f55297k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.q0
    public final String f55298l;

    private d(List<byte[]> list, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, float f10, @androidx.annotation.q0 String str) {
        this.f55287a = list;
        this.f55288b = i10;
        this.f55289c = i11;
        this.f55290d = i12;
        this.f55291e = i13;
        this.f55292f = i14;
        this.f55293g = i15;
        this.f55294h = i16;
        this.f55295i = i17;
        this.f55296j = i18;
        this.f55297k = f10;
        this.f55298l = str;
    }

    private static byte[] a(androidx.media3.common.util.s0 s0Var) {
        int iC0 = s0Var.c0();
        int iG = s0Var.g();
        s0Var.l0(iC0);
        return androidx.media3.common.util.m.n(s0Var.f(), iG, iC0);
    }

    public static d b(androidx.media3.common.util.s0 s0Var) throws ParserException {
        String strG;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f10;
        int i16;
        int i17;
        try {
            s0Var.l0(4);
            int iU = (s0Var.U() & 3) + 1;
            if (iU == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iU2 = s0Var.U() & 31;
            for (int i18 = 0; i18 < iU2; i18++) {
                arrayList.add(a(s0Var));
            }
            int iU3 = s0Var.U();
            for (int i19 = 0; i19 < iU3; i19++) {
                arrayList.add(a(s0Var));
            }
            if (iU2 > 0) {
                h.m mVarG = androidx.media3.container.h.G((byte[]) arrayList.get(0), androidx.media3.container.h.F.length, ((byte[]) arrayList.get(0)).length);
                int i20 = mVarG.f49693f;
                int i21 = mVarG.f49694g;
                int i22 = mVarG.f49696i + 8;
                int i23 = mVarG.f49697j + 8;
                int i24 = mVarG.f49704q;
                int i25 = mVarG.f49705r;
                int i26 = mVarG.f49706s;
                int i27 = mVarG.f49707t;
                float f11 = mVarG.f49695h;
                strG = androidx.media3.common.util.m.g(mVarG.f49688a, mVarG.f49689b, mVarG.f49690c);
                i14 = i26;
                i15 = i27;
                f10 = f11;
                i13 = i23;
                i16 = i24;
                i17 = i25;
                i10 = i20;
                i11 = i21;
                i12 = i22;
            } else {
                strG = null;
                i10 = -1;
                i11 = -1;
                i12 = -1;
                i13 = -1;
                i14 = -1;
                i15 = 16;
                f10 = 1.0f;
                i16 = -1;
                i17 = -1;
            }
            return new d(arrayList, iU, i10, i11, i12, i13, i16, i17, i14, i15, f10, strG);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw ParserException.a("Error parsing AVC config", e10);
        }
    }
}