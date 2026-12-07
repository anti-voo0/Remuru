package androidx.compose.material3.carousel;

import androidx.compose.animation.y2;
import kotlin.Metadata;

/* JADX INFO: compiled from: KeylineList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJV\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b\"\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010!\u001a\u0004\b#\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010!\u001a\u0004\b$\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010%\u001a\u0004\b&\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010%\u001a\u0004\b'\u0010\u0012R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010%\u001a\u0004\b(\u0010\u0012R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010!\u001a\u0004\b)\u0010\u000e¨\u0006*"}, d2 = {"Landroidx/compose/material3/carousel/o0;", "", "", "size", "offset", "unadjustedOffset", "", "isFocal", "isAnchor", "isPivot", "cutoff", "<init>", "(FFFZZZF)V", "a", "()F", "b", "c", "d", "()Z", "e", "f", "g", "h", "(FFFZZZF)Landroidx/compose/material3/carousel/o0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "F", "l", "k", "m", "Z", "o", "n", "p", "j", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class o0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f20922h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f20923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f20924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f20925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f20926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f20927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f20928f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f20929g;

    public o0(float f10, float f11, float f12, boolean z10, boolean z11, boolean z12, float f13) {
        this.f20923a = f10;
        this.f20924b = f11;
        this.f20925c = f12;
        this.f20926d = z10;
        this.f20927e = z11;
        this.f20928f = z12;
        this.f20929g = f13;
    }

    public static o0 i(o0 o0Var, float f10, float f11, float f12, boolean z10, boolean z11, boolean z12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = o0Var.f20923a;
        }
        if ((i10 & 2) != 0) {
            f11 = o0Var.f20924b;
        }
        if ((i10 & 4) != 0) {
            f12 = o0Var.f20925c;
        }
        if ((i10 & 8) != 0) {
            z10 = o0Var.f20926d;
        }
        if ((i10 & 16) != 0) {
            z11 = o0Var.f20927e;
        }
        if ((i10 & 32) != 0) {
            z12 = o0Var.f20928f;
        }
        if ((i10 & 64) != 0) {
            f13 = o0Var.f20929g;
        }
        float f14 = f13;
        o0Var.getClass();
        boolean z13 = z12;
        boolean z14 = z11;
        float f15 = f12;
        return new o0(f10, f11, f15, z10, z14, z13, f14);
    }

    public final float a() {
        return this.f20923a;
    }

    public final float b() {
        return this.f20924b;
    }

    public final float c() {
        return this.f20925c;
    }

    public final boolean d() {
        return this.f20926d;
    }

    public final boolean e() {
        return this.f20927e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return Float.compare(this.f20923a, o0Var.f20923a) == 0 && Float.compare(this.f20924b, o0Var.f20924b) == 0 && Float.compare(this.f20925c, o0Var.f20925c) == 0 && this.f20926d == o0Var.f20926d && this.f20927e == o0Var.f20927e && this.f20928f == o0Var.f20928f && Float.compare(this.f20929g, o0Var.f20929g) == 0;
    }

    public final boolean f() {
        return this.f20928f;
    }

    public final float g() {
        return this.f20929g;
    }

    @qd.l
    public final o0 h(float f10, float f11, float f12, boolean z10, boolean z11, boolean z12, float f13) {
        return new o0(f10, f11, f12, z10, z11, z12, f13);
    }

    public int hashCode() {
        return Float.hashCode(this.f20929g) + y2.a(this.f20928f, y2.a(this.f20927e, y2.a(this.f20926d, androidx.compose.animation.v0.a(this.f20925c, androidx.compose.animation.v0.a(this.f20924b, Float.hashCode(this.f20923a) * 31, 31), 31), 31), 31), 31);
    }

    public final float j() {
        return this.f20929g;
    }

    public final float k() {
        return this.f20924b;
    }

    public final float l() {
        return this.f20923a;
    }

    public final float m() {
        return this.f20925c;
    }

    public final boolean n() {
        return this.f20927e;
    }

    public final boolean o() {
        return this.f20926d;
    }

    public final boolean p() {
        return this.f20928f;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("Keyline(size=");
        sb2.append(this.f20923a);
        sb2.append(", offset=");
        sb2.append(this.f20924b);
        sb2.append(", unadjustedOffset=");
        sb2.append(this.f20925c);
        sb2.append(", isFocal=");
        sb2.append(this.f20926d);
        sb2.append(", isAnchor=");
        sb2.append(this.f20927e);
        sb2.append(", isPivot=");
        sb2.append(this.f20928f);
        sb2.append(", cutoff=");
        return androidx.compose.animation.e.a(sb2, this.f20929g, ')');
    }
}