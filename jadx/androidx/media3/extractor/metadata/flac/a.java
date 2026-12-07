package androidx.media3.extractor.metadata.flac;

import androidx.annotation.q0;
import androidx.compose.foundation.text.modifiers.k0;
import androidx.media3.common.f1;
import androidx.media3.common.g1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: PictureFrame.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a implements g1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f55596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f55597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f55598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f55599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f55600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f55601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f55602g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f55603h;

    public a(int i10, String str, String str2, int i11, int i12, int i13, int i14, byte[] bArr) {
        this.f55596a = i10;
        this.f55597b = str;
        this.f55598c = str2;
        this.f55599d = i11;
        this.f55600e = i12;
        this.f55601f = i13;
        this.f55602g = i14;
        this.f55603h = bArr;
    }

    public static a d(s0 s0Var) {
        int iB = s0Var.B();
        String strX = androidx.media3.common.h1.x(s0Var.S(s0Var.B(), StandardCharsets.US_ASCII));
        String strS = s0Var.S(s0Var.B(), StandardCharsets.UTF_8);
        int iB2 = s0Var.B();
        int iB3 = s0Var.B();
        int iB4 = s0Var.B();
        int iB5 = s0Var.B();
        int iB6 = s0Var.B();
        byte[] bArr = new byte[iB6];
        s0Var.w(bArr, 0, iB6);
        return new a(iB, strX, strS, iB2, iB3, iB4, iB5, bArr);
    }

    @Override // androidx.media3.common.g1.a
    public void c(f1.b bVar) {
        bVar.M(this.f55603h, this.f55596a);
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f55596a == aVar.f55596a && this.f55597b.equals(aVar.f55597b) && this.f55598c.equals(aVar.f55598c) && this.f55599d == aVar.f55599d && this.f55600e == aVar.f55600e && this.f55601f == aVar.f55601f && this.f55602g == aVar.f55602g && Arrays.equals(this.f55603h, aVar.f55603h)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f55603h) + ((((((((k0.a(this.f55598c, k0.a(this.f55597b, (527 + this.f55596a) * 31, 31), 31) + this.f55599d) * 31) + this.f55600e) * 31) + this.f55601f) * 31) + this.f55602g) * 31);
    }

    public String toString() {
        return "Picture: mimeType=" + this.f55597b + ", description=" + this.f55598c;
    }
}