package androidx.compose.ui.graphics.colorspace;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TransferParameters.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0004\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0004\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0005\u0010\fJ\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\fJ\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\fJ\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\fJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJV\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001e\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001f\u0010\fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b \u0010\fR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b!\u0010\fR\u0014\u0010$\u001a\u00020\u00178@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00178@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b%\u0010#¨\u0006'"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/m0;", "", "", "gamma", "a", "b", "c", "d", "e", "f", "<init>", "(DDDDDDD)V", "()D", "g", "h", "(DDDDDDD)Landroidx/compose/ui/graphics/colorspace/m0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "D", "p", "j", "k", "l", "m", "n", "o", "q", "()Z", "isHLGish", "r", "isPQish", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class m0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f32320h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f32321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f32322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f32323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f32324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f32325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final double f32326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final double f32327g;

    public m0(double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
        this.f32321a = d10;
        this.f32322b = d11;
        this.f32323c = d12;
        this.f32324d = d13;
        this.f32325e = d14;
        this.f32326f = d15;
        this.f32327g = d16;
        if (Double.isNaN(d11) || Double.isNaN(d12) || Double.isNaN(d13) || Double.isNaN(d14) || Double.isNaN(d15) || Double.isNaN(d16) || Double.isNaN(d10)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (n0.b(d10)) {
            return;
        }
        if (d14 < 0.0d || d14 > 1.0d) {
            throw new IllegalArgumentException(k0.a("Parameter d must be in the range [0..1], was ", d14));
        }
        if (d14 == 0.0d && (d11 == 0.0d || d10 == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d14 >= 1.0d && d13 == 0.0d) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d11 == 0.0d || d10 == 0.0d) && d13 == 0.0d) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d13 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d11 < 0.0d || d10 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }

    public static m0 i(m0 m0Var, double d10, double d11, double d12, double d13, double d14, double d15, double d16, int i10, Object obj) {
        double d17 = (i10 & 1) != 0 ? m0Var.f32321a : d10;
        double d18 = (i10 & 2) != 0 ? m0Var.f32322b : d11;
        double d19 = (i10 & 4) != 0 ? m0Var.f32323c : d12;
        double d20 = (i10 & 8) != 0 ? m0Var.f32324d : d13;
        double d21 = (i10 & 16) != 0 ? m0Var.f32325e : d14;
        double d22 = (i10 & 32) != 0 ? m0Var.f32326f : d15;
        double d23 = (i10 & 64) != 0 ? m0Var.f32327g : d16;
        m0Var.getClass();
        return new m0(d17, d18, d19, d20, d21, d22, d23);
    }

    public final double a() {
        return this.f32321a;
    }

    public final double b() {
        return this.f32322b;
    }

    public final double c() {
        return this.f32323c;
    }

    public final double d() {
        return this.f32324d;
    }

    public final double e() {
        return this.f32325e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return Double.compare(this.f32321a, m0Var.f32321a) == 0 && Double.compare(this.f32322b, m0Var.f32322b) == 0 && Double.compare(this.f32323c, m0Var.f32323c) == 0 && Double.compare(this.f32324d, m0Var.f32324d) == 0 && Double.compare(this.f32325e, m0Var.f32325e) == 0 && Double.compare(this.f32326f, m0Var.f32326f) == 0 && Double.compare(this.f32327g, m0Var.f32327g) == 0;
    }

    public final double f() {
        return this.f32326f;
    }

    public final double g() {
        return this.f32327g;
    }

    @qd.l
    public final m0 h(double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
        return new m0(d10, d11, d12, d13, d14, d15, d16);
    }

    public int hashCode() {
        return Double.hashCode(this.f32327g) + l0.a(this.f32326f, l0.a(this.f32325e, l0.a(this.f32324d, l0.a(this.f32323c, l0.a(this.f32322b, Double.hashCode(this.f32321a) * 31, 31), 31), 31), 31), 31);
    }

    public final double j() {
        return this.f32322b;
    }

    public final double k() {
        return this.f32323c;
    }

    public final double l() {
        return this.f32324d;
    }

    public final double m() {
        return this.f32325e;
    }

    public final double n() {
        return this.f32326f;
    }

    public final double o() {
        return this.f32327g;
    }

    public final double p() {
        return this.f32321a;
    }

    public final boolean q() {
        return this.f32321a == -3.0d;
    }

    public final boolean r() {
        return this.f32321a == -2.0d;
    }

    @qd.l
    public String toString() {
        return "TransferParameters(gamma=" + this.f32321a + ", a=" + this.f32322b + ", b=" + this.f32323c + ", c=" + this.f32324d + ", d=" + this.f32325e + ", e=" + this.f32326f + ", f=" + this.f32327g + ')';
    }

    public /* synthetic */ m0(double d10, double d11, double d12, double d13, double d14, double d15, double d16, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(d10, d11, d12, d13, d14, (i10 & 32) != 0 ? 0.0d : d15, (i10 & 64) != 0 ? 0.0d : d16);
    }
}