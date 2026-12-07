package androidx.compose.foundation.gestures;

import android.os.Build;
import android.view.ViewConfiguration;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidScrollable.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0001¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0007*\u00020\u0006H\u0001¢\u0006\u0004\b\n\u0010\tJ#\u0010\u0010\u001a\u00020\u000f*\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/gestures/b0;", "Landroidx/compose/foundation/gestures/y3;", "Landroid/view/ViewConfiguration;", "viewConfiguration", "<init>", "(Landroid/view/ViewConfiguration;)V", "Landroidx/compose/ui/unit/e;", "", "e", "(Landroidx/compose/ui/unit/e;)F", "d", "Landroidx/compose/ui/input/pointer/s;", "event", "Landroidx/compose/ui/unit/v;", "bounds", "Lo0/g;", "c", "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/input/pointer/s;J)J", "a", "Landroid/view/ViewConfiguration;", "f", "()Landroid/view/ViewConfiguration;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidScrollable.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidScrollable.android.kt\nandroidx/compose/foundation/gestures/AndroidConfig\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,79:1\n118#2:80\n118#2:81\n270#3,2:82\n35#3,5:84\n272#3:89\n1#4:90\n65#5:91\n69#5:94\n60#6:92\n70#6:95\n53#6,3:97\n23#7:93\n30#8:96\n*S KotlinDebug\n*F\n+ 1 AndroidScrollable.android.kt\nandroidx/compose/foundation/gestures/AndroidConfig\n*L\n42#1:80\n50#1:81\n62#1:82,2\n62#1:84,5\n62#1:89\n63#1:91\n63#1:94\n63#1:92\n63#1:95\n63#1:97,3\n63#1:93\n63#1:96\n*E\n"})
public final class b0 implements y3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f8347b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ViewConfiguration f8348a;

    public b0(@qd.l ViewConfiguration viewConfiguration) {
        this.f8348a = viewConfiguration;
    }

    @Override // androidx.compose.foundation.gestures.y3
    public long c(@qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.input.pointer.s sVar, long j10) {
        float f10 = -e(eVar);
        float f11 = -d(eVar);
        List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
        o0.g.f114490b.getClass();
        o0.g gVarD = o0.g.d(o0.g.f114491c);
        int size = listE.size();
        for (int i10 = 0; i10 < size; i10++) {
            gVarD = o0.g.d(o0.g.w(gVarD.B(), listE.get(i10).F()));
        }
        long jB = gVarD.B();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jB >> 32)) * f11;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jB & 4294967295L)) * f10;
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    @androidx.annotation.m1
    public final float d(@qd.l androidx.compose.ui.unit.e eVar) {
        if (Build.VERSION.SDK_INT <= 26) {
            return eVar.va(64);
        }
        n6 n6Var = n6.f8923a;
        ViewConfiguration viewConfiguration = this.f8348a;
        n6Var.getClass();
        return viewConfiguration.getScaledHorizontalScrollFactor();
    }

    @androidx.annotation.m1
    public final float e(@qd.l androidx.compose.ui.unit.e eVar) {
        if (Build.VERSION.SDK_INT <= 26) {
            return eVar.va(64);
        }
        n6 n6Var = n6.f8923a;
        ViewConfiguration viewConfiguration = this.f8348a;
        n6Var.getClass();
        return viewConfiguration.getScaledVerticalScrollFactor();
    }

    @qd.l
    public final ViewConfiguration f() {
        return this.f8348a;
    }
}