package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TransformableState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0001\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0004\b\b\u0010\tJ3\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\b\b\u0000\u0010\u000b*\u00020\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/gestures/z0;", "Landroidx/compose/animation/core/n;", "Landroidx/compose/foundation/gestures/d0;", "", "zoomAnimationSpec", "Lo0/g;", "offsetAnimationSpec", "rotationAnimationSpec", "<init>", "(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;)V", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/b4;", "converter", "Landroidx/compose/animation/core/w4;", "a", "(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/w4;", "Landroidx/compose/animation/core/n;", "b", "c", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class z0 implements androidx.compose.animation.core.n<d0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.n<Float> f9484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.n<o0.g> f9485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.n<Float> f9486c;

    /* JADX INFO: Add missing generic type declarations: [V] */
    /* JADX INFO: compiled from: TransformableState.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\u0005J'\u0010\r\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, d2 = {"androidx/compose/foundation/gestures/z0$a", "Landroidx/compose/animation/core/a5;", "Landroidx/compose/foundation/gestures/d0;", "Landroidx/compose/animation/core/r;", "q", "(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/r;", "Landroidx/compose/animation/core/s;", "o", "(Landroidx/compose/foundation/gestures/d0;)Landroidx/compose/animation/core/s;", "n", "zoom", "offset", "rotation", "p", "(Landroidx/compose/animation/core/r;Landroidx/compose/animation/core/s;Landroidx/compose/animation/core/r;)Landroidx/compose/animation/core/v;", "initialValue", "targetValue", "initialVelocity", "", "c", "(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)J", "playTimeNanos", "g", "(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;", "i", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTransformableState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformableState.kt\nandroidx/compose/foundation/gestures/DelegatingAnimationSpec$vectorize$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,704:1\n65#2:705\n69#2:708\n60#3:706\n70#3:709\n53#3,3:711\n53#3,3:715\n23#4:707\n30#5:710\n30#5:714\n*S KotlinDebug\n*F\n+ 1 TransformableState.kt\nandroidx/compose/foundation/gestures/DelegatingAnimationSpec$vectorize$1\n*L\n542#1:705\n542#1:708\n542#1:706\n542#1:709\n542#1:711,3\n553#1:715,3\n542#1:707\n542#1:710\n553#1:714\n*E\n"})
    public static final class a<V> implements androidx.compose.animation.core.a5<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.b4<d0, V> f9487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.w4<androidx.compose.animation.core.r> f9488b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.w4<androidx.compose.animation.core.s> f9489c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.w4<androidx.compose.animation.core.r> f9490d;

        a(androidx.compose.animation.core.b4<d0, V> b4Var, androidx.compose.animation.core.w4<androidx.compose.animation.core.r> w4Var, androidx.compose.animation.core.w4<androidx.compose.animation.core.s> w4Var2, androidx.compose.animation.core.w4<androidx.compose.animation.core.r> w4Var3) {
            this.f9487a = b4Var;
            this.f9488b = w4Var;
            this.f9489c = w4Var2;
            this.f9490d = w4Var3;
        }

        private final androidx.compose.animation.core.r n(d0 d0Var) {
            return (androidx.compose.animation.core.r) androidx.compose.animation.core.v4.P(FloatCompanionObject.f108300a).a().invoke(Float.valueOf(d0Var.f()));
        }

        private final androidx.compose.animation.core.s o(d0 d0Var) {
            Function1 function1A = androidx.compose.animation.core.v4.R(o0.g.f114490b).a();
            float fIntBitsToFloat = Float.intBitsToFloat((int) (d0Var.g() >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (d0Var.g() & 4294967295L));
            return (androidx.compose.animation.core.s) function1A.invoke(o0.g.d((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)));
        }

        /* JADX WARN: Incorrect return type in method signature: (Landroidx/compose/animation/core/r;Landroidx/compose/animation/core/s;Landroidx/compose/animation/core/r;)TV; */
        private final androidx.compose.animation.core.v p(androidx.compose.animation.core.r rVar, androidx.compose.animation.core.s sVar, androidx.compose.animation.core.r rVar2) {
            Function1 function1A = this.f9487a.a();
            float f10 = rVar.f();
            float f11 = sVar.f();
            float fG = sVar.g();
            return (androidx.compose.animation.core.v) function1A.invoke(new d0(f10, (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(fG)) & 4294967295L), rVar2.f(), null));
        }

        private final androidx.compose.animation.core.r q(d0 d0Var) {
            return (androidx.compose.animation.core.r) androidx.compose.animation.core.v4.P(FloatCompanionObject.f108300a).a().invoke(Float.valueOf(d0Var.h()));
        }

        /* JADX WARN: Incorrect types in method signature: (TV;TV;TV;)J */
        @Override // androidx.compose.animation.core.w4
        public long c(androidx.compose.animation.core.v vVar, androidx.compose.animation.core.v vVar2, androidx.compose.animation.core.v vVar3) {
            d0 d0Var = (d0) this.f9487a.b().invoke(vVar);
            d0 d0Var2 = (d0) this.f9487a.b().invoke(vVar2);
            d0 d0Var3 = (d0) this.f9487a.b().invoke(vVar3);
            return Math.max(this.f9488b.c(q(d0Var), q(d0Var2), q(d0Var3)), Math.max(this.f9489c.c(o(d0Var), o(d0Var2), o(d0Var3)), this.f9490d.c(n(d0Var), n(d0Var2), n(d0Var3))));
        }

        /* JADX WARN: Incorrect return type in method signature: (JTV;TV;TV;)TV; */
        @Override // androidx.compose.animation.core.w4
        public androidx.compose.animation.core.v g(long j10, androidx.compose.animation.core.v vVar, androidx.compose.animation.core.v vVar2, androidx.compose.animation.core.v vVar3) {
            d0 d0Var = (d0) this.f9487a.b().invoke(vVar);
            d0 d0Var2 = (d0) this.f9487a.b().invoke(vVar2);
            d0 d0Var3 = (d0) this.f9487a.b().invoke(vVar3);
            return p((androidx.compose.animation.core.r) this.f9488b.g(j10, q(d0Var), q(d0Var2), q(d0Var3)), (androidx.compose.animation.core.s) this.f9489c.g(j10, o(d0Var), o(d0Var2), o(d0Var3)), (androidx.compose.animation.core.r) this.f9490d.g(j10, n(d0Var), n(d0Var2), n(d0Var3)));
        }

        /* JADX WARN: Incorrect return type in method signature: (JTV;TV;TV;)TV; */
        @Override // androidx.compose.animation.core.w4
        public androidx.compose.animation.core.v i(long j10, androidx.compose.animation.core.v vVar, androidx.compose.animation.core.v vVar2, androidx.compose.animation.core.v vVar3) {
            d0 d0Var = (d0) this.f9487a.b().invoke(vVar);
            d0 d0Var2 = (d0) this.f9487a.b().invoke(vVar2);
            d0 d0Var3 = (d0) this.f9487a.b().invoke(vVar3);
            return p((androidx.compose.animation.core.r) this.f9488b.i(j10, q(d0Var), q(d0Var2), q(d0Var3)), (androidx.compose.animation.core.s) this.f9489c.i(j10, o(d0Var), o(d0Var2), o(d0Var3)), (androidx.compose.animation.core.r) this.f9490d.i(j10, n(d0Var), n(d0Var2), n(d0Var3)));
        }
    }

    public z0(@qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l androidx.compose.animation.core.n<o0.g> nVar2, @qd.l androidx.compose.animation.core.n<Float> nVar3) {
        this.f9484a = nVar;
        this.f9485b = nVar2;
        this.f9486c = nVar3;
    }

    @Override // androidx.compose.animation.core.n
    @qd.l
    public <V extends androidx.compose.animation.core.v> androidx.compose.animation.core.w4<V> a(@qd.l androidx.compose.animation.core.b4<d0, V> b4Var) {
        androidx.compose.animation.core.n<Float> nVar = this.f9484a;
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.f108300a;
        return new a(b4Var, nVar.a(androidx.compose.animation.core.v4.P(floatCompanionObject)), this.f9485b.a(androidx.compose.animation.core.v4.R(o0.g.f114490b)), this.f9486c.a(androidx.compose.animation.core.v4.P(floatCompanionObject)));
    }
}