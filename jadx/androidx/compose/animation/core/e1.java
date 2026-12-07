package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FloatAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\r\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u000f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\u0010\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0012\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/compose/animation/core/e1;", "Landroidx/compose/animation/core/a1;", "", "dampingRatio", "stiffness", "visibilityThreshold", "<init>", "(FFF)V", "", "playTimeNanos", "initialValue", "targetValue", "initialVelocity", "g", "(JFFF)F", "b", "f", "(FFF)F", "c", "(FFF)J", "a", "F", "h", "()F", "i", "Landroidx/compose/animation/core/q2;", "d", "Landroidx/compose/animation/core/q2;", "spring", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nFloatAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatAnimationSpec.kt\nandroidx/compose/animation/core/FloatSpringSpec\n+ 2 SpringSimulation.kt\nandroidx/compose/animation/core/Motion\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,260:1\n32#2:261\n35#2:264\n60#3:262\n70#3:265\n22#4:263\n22#4:266\n*S KotlinDebug\n*F\n+ 1 FloatAnimationSpec.kt\nandroidx/compose/animation/core/FloatSpringSpec\n*L\n154#1:261\n166#1:264\n154#1:262\n166#1:265\n154#1:263\n166#1:266\n*E\n"})
public final class e1 implements a1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f6543e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f6544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f6545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f6546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final q2 f6547d;

    public e1() {
        this(0.0f, 0.0f, 0.0f, 7, null);
    }

    @Override // androidx.compose.animation.core.a1
    public float b(long j10, float f10, float f11, float f12) {
        this.f6547d.f(f11);
        return Float.intBitsToFloat((int) (this.f6547d.h(f10, f12, j10 / 1000000) & 4294967295L));
    }

    @Override // androidx.compose.animation.core.a1
    public long c(float f10, float f11, float f12) {
        float fD = this.f6547d.d();
        float fB = this.f6547d.b();
        float f13 = f10 - f11;
        float f14 = this.f6546c;
        return p2.c(fD, fB, f12 / f14, f13 / f14, 1.0f) * 1000000;
    }

    @Override // androidx.compose.animation.core.a1
    public float f(float f10, float f11, float f12) {
        return 0.0f;
    }

    @Override // androidx.compose.animation.core.a1
    public float g(long j10, float f10, float f11, float f12) {
        this.f6547d.f(f11);
        return Float.intBitsToFloat((int) (this.f6547d.h(f10, f12, j10 / 1000000) >> 32));
    }

    public final float h() {
        return this.f6544a;
    }

    public final float i() {
        return this.f6545b;
    }

    public e1(float f10, float f11, float f12) {
        this.f6544a = f10;
        this.f6545b = f11;
        this.f6546c = f12;
        q2 q2Var = new q2(1.0f);
        q2Var.e(f10);
        q2Var.g(f11);
        this.f6547d = q2Var;
    }

    public /* synthetic */ e1(float f10, float f11, float f12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 1.0f : f10, (i10 & 2) != 0 ? 1500.0f : f11, (i10 & 4) != 0 ? 0.01f : f12);
    }
}