package androidx.compose.ui.graphics.colorspace;

import androidx.annotation.e1;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: WhitePoint.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\bB)\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ$\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b\u001e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001d\u001a\u0004\b\u001f\u0010\u000f¨\u0006 "}, d2 = {"Landroidx/compose/ui/graphics/colorspace/o0;", "", "", "x", "y", "<init>", "(FF)V", "z", "(FFF)V", "sum", "(FFFF)V", "", "g", "()[F", "a", "()F", "b", "c", "(FF)Landroidx/compose/ui/graphics/colorspace/o0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "e", "f", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class o0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f32342c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f32343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f32344b;

    public o0(float f10, float f11) {
        this.f32343a = f10;
        this.f32344b = f11;
    }

    public static o0 d(o0 o0Var, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = o0Var.f32343a;
        }
        if ((i10 & 2) != 0) {
            f11 = o0Var.f32344b;
        }
        o0Var.getClass();
        return new o0(f10, f11);
    }

    public final float a() {
        return this.f32343a;
    }

    public final float b() {
        return this.f32344b;
    }

    @qd.l
    public final o0 c(float f10, float f11) {
        return new o0(f10, f11);
    }

    public final float e() {
        return this.f32343a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return Float.compare(this.f32343a, o0Var.f32343a) == 0 && Float.compare(this.f32344b, o0Var.f32344b) == 0;
    }

    public final float f() {
        return this.f32344b;
    }

    @e1(3)
    @qd.l
    public final float[] g() {
        float f10 = this.f32343a;
        float f11 = this.f32344b;
        return new float[]{f10 / f11, 1.0f, ((1.0f - f10) - f11) / f11};
    }

    public int hashCode() {
        return Float.hashCode(this.f32344b) + (Float.hashCode(this.f32343a) * 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("WhitePoint(x=");
        sb2.append(this.f32343a);
        sb2.append(", y=");
        return androidx.compose.animation.e.a(sb2, this.f32344b, ')');
    }

    public o0(float f10, float f11, float f12) {
        this(f10, f11, f12, f10 + f11 + f12);
    }

    private o0(float f10, float f11, float f12, float f13) {
        this(f10 / f13, f11 / f13);
    }
}