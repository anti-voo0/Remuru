package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Easing.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0004\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018¨\u0006\u001d"}, d2 = {"Landroidx/compose/animation/core/e0;", "Landroidx/compose/animation/core/l0;", "", "a", "b", "c", "d", "<init>", "(FFFF)V", "fraction", "", "(F)V", "(F)F", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "F", "e", "min", "f", "max", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEasing.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Easing.kt\nandroidx/compose/animation/core/CubicBezierEasing\n+ 2 Preconditions.kt\nandroidx/compose/animation/core/PreconditionsKt\n+ 3 FloatFloatPair.kt\nandroidx/collection/FloatFloatPair\n+ 4 PackingHelpers.jvm.kt\nandroidx/collection/internal/PackingHelpers_jvmKt\n+ 5 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,173:1\n34#2,4:174\n51#3:178\n55#3:180\n22#4:179\n22#4:181\n65#5,10:182\n*S KotlinDebug\n*F\n+ 1 Easing.kt\nandroidx/compose/animation/core/CubicBezierEasing\n*L\n114#1:174,4\n119#1:178\n120#1:180\n119#1:179\n120#1:181\n147#1:182,10\n*E\n"})
public final class e0 implements l0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f6536g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f6537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f6538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f6539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f6540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f6541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f6542f;

    public e0(float f10, float f11, float f12, float f13) {
        this.f6537a = f10;
        this.f6538b = f11;
        this.f6539c = f12;
        this.f6540d = f13;
        if (!((Float.isNaN(f10) || Float.isNaN(f11) || Float.isNaN(f12) || Float.isNaN(f13)) ? false : true)) {
            d2.d("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f10 + ", " + f11 + ", " + f12 + ", " + f13 + org.apache.commons.io.j.f116242a);
        }
        long jE = androidx.compose.ui.graphics.m1.e(0.0f, f11, f13, 1.0f, new float[5], 0);
        this.f6541e = Float.intBitsToFloat((int) (jE >> 32));
        this.f6542f = Float.intBitsToFloat((int) (jE & 4294967295L));
    }

    private final void b(float f10) {
        throw new IllegalArgumentException("The cubic curve with parameters (" + this.f6537a + ", " + this.f6538b + ", " + this.f6539c + ", " + this.f6540d + ") has no solution at " + f10);
    }

    @Override // androidx.compose.animation.core.l0
    public float a(float f10) {
        if (f10 <= 0.0f || f10 >= 1.0f) {
            return f10;
        }
        float fMax = Math.max(f10, 1.1920929E-7f);
        float fV = androidx.compose.ui.graphics.m1.v(0.0f - fMax, this.f6537a - fMax, this.f6539c - fMax, 1.0f - fMax);
        if (Float.isNaN(fV)) {
            b(f10);
            throw null;
        }
        float fN = androidx.compose.ui.graphics.m1.n(this.f6538b, this.f6540d, fV);
        float f11 = this.f6541e;
        float f12 = this.f6542f;
        if (fN < f11) {
            fN = f11;
        }
        return fN > f12 ? f12 : fN;
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f6537a == e0Var.f6537a && this.f6538b == e0Var.f6538b && this.f6539c == e0Var.f6539c && this.f6540d == e0Var.f6540d;
    }

    public int hashCode() {
        return Float.hashCode(this.f6540d) + androidx.compose.animation.v0.a(this.f6539c, androidx.compose.animation.v0.a(this.f6538b, Float.hashCode(this.f6537a) * 31, 31), 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CubicBezierEasing(a=");
        sb2.append(this.f6537a);
        sb2.append(", b=");
        sb2.append(this.f6538b);
        sb2.append(", c=");
        sb2.append(this.f6539c);
        sb2.append(", d=");
        return androidx.compose.animation.e.a(sb2, this.f6540d, ')');
    }
}