package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TransformableState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\b¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/gestures/g0;", "Landroidx/compose/animation/core/b4;", "Landroidx/compose/foundation/gestures/d0;", "Landroidx/compose/animation/core/u;", "<init>", "()V", "Lkotlin/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "convertToVector", "b", "convertFromVector", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransformableState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformableState.kt\nandroidx/compose/foundation/gestures/AnimationDataConverter\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,704:1\n65#2:705\n69#2:708\n60#3:706\n70#3:709\n53#3,3:711\n23#4:707\n30#5:710\n*S KotlinDebug\n*F\n+ 1 TransformableState.kt\nandroidx/compose/foundation/gestures/AnimationDataConverter\n*L\n561#1:705\n561#1:708\n561#1:706\n561#1:709\n564#1:711,3\n561#1:707\n564#1:710\n*E\n"})
final class g0 implements androidx.compose.animation.core.b4<d0, androidx.compose.animation.core.u> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final g0 f8462a = new g0();

    private g0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 e(androidx.compose.animation.core.u uVar) {
        float f10 = uVar.f();
        float fG = uVar.g();
        return new d0(f10, (((long) Float.floatToRawIntBits(uVar.h())) & 4294967295L) | (Float.floatToRawIntBits(fG) << 32), uVar.i(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.core.u f(d0 d0Var) {
        return new androidx.compose.animation.core.u(d0Var.h(), Float.intBitsToFloat((int) (d0Var.g() >> 32)), Float.intBitsToFloat((int) (d0Var.g() & 4294967295L)), d0Var.f());
    }

    @Override // androidx.compose.animation.core.b4
    @qd.l
    public Function1<d0, androidx.compose.animation.core.u> a() {
        return new e0();
    }

    @Override // androidx.compose.animation.core.b4
    @qd.l
    public Function1<androidx.compose.animation.core.u, d0> b() {
        return new f0();
    }
}