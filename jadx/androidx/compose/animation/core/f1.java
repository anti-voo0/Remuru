package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FloatAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0082\b¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0015\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006!"}, d2 = {"Landroidx/compose/animation/core/f1;", "Landroidx/compose/animation/core/a1;", "", "duration", "delay", "Landroidx/compose/animation/core/l0;", "easing", "<init>", "(IILandroidx/compose/animation/core/l0;)V", "", "playTimeNanos", "h", "(J)J", "", "initialValue", "targetValue", "initialVelocity", "g", "(JFFF)F", "c", "(FFF)J", "b", "a", "I", "j", "()I", "i", "Landroidx/compose/animation/core/l0;", "d", "J", "durationNanos", "e", "delayNanos", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nFloatAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatAnimationSpec.kt\nandroidx/compose/animation/core/FloatTweenSpec\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 VectorConverters.kt\nandroidx/compose/animation/core/VectorConvertersKt\n*L\n1#1,260:1\n223#1:261\n223#1:283\n119#2,10:262\n119#2,10:273\n119#2,10:284\n71#3:272\n*S KotlinDebug\n*F\n+ 1 FloatAnimationSpec.kt\nandroidx/compose/animation/core/FloatTweenSpec\n*L\n216#1:261\n244#1:283\n216#1:262,10\n223#1:273,10\n244#1:284,10\n219#1:272\n*E\n"})
public final class f1 implements a1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f6584f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final l0 f6587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f6588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f6589e;

    public f1() {
        this(0, 0, null, 7, null);
    }

    private final long h(long j10) {
        long j11 = j10 - this.f6589e;
        long j12 = this.f6588d;
        if (j11 < 0) {
            j11 = 0;
        }
        return j11 > j12 ? j12 : j11;
    }

    @Override // androidx.compose.animation.core.a1
    public float b(long j10, float f10, float f11, float f12) {
        long j11 = j10 - this.f6589e;
        long j12 = this.f6588d;
        if (j11 < 0) {
            j11 = 0;
        }
        long j13 = j11 > j12 ? j12 : j11;
        if (j13 == 0) {
            return f12;
        }
        return (g(j13, f10, f11, f12) - g(j13 - 1000000, f10, f11, f12)) * 1000.0f;
    }

    @Override // androidx.compose.animation.core.a1
    public long c(float f10, float f11, float f12) {
        return this.f6589e + this.f6588d;
    }

    @Override // androidx.compose.animation.core.a1
    public float g(long j10, float f10, float f11, float f12) {
        long j11 = j10 - this.f6589e;
        long j12 = this.f6588d;
        if (j11 < 0) {
            j11 = 0;
        }
        if (j11 > j12) {
            j11 = j12;
        }
        float fA = this.f6587c.a(this.f6585a == 0 ? 1.0f : j11 / j12);
        return (f11 * fA) + ((1 - fA) * f10);
    }

    public final int i() {
        return this.f6586b;
    }

    public final int j() {
        return this.f6585a;
    }

    public f1(int i10, int i11, @qd.l l0 l0Var) {
        this.f6585a = i10;
        this.f6586b = i11;
        this.f6587c = l0Var;
        this.f6588d = ((long) i10) * 1000000;
        this.f6589e = ((long) i11) * 1000000;
    }

    public /* synthetic */ f1(int i10, int i11, l0 l0Var, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 300 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? v0.d() : l0Var);
    }
}