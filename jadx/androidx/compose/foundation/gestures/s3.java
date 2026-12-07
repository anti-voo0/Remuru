package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/gestures/s3;", "", "<init>", "()V", "Lo0/g;", "offset", "d", "(J)J", "", "c", "", "a", "I", "eventRotatingIndex", "Landroidx/collection/f2;", "b", "Landroidx/collection/f2;", "eventRotatingArray", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nIndirectPointerInputDragCycleDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IndirectPointerInputDragCycleDetector.kt\nandroidx/compose/foundation/gestures/OffsetSmoother\n+ 2 LongList.kt\nandroidx/collection/LongListKt\n+ 3 LongList.kt\nandroidx/collection/LongList\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,779:1\n908#2:780\n65#3:781\n237#3,6:786\n65#3:792\n30#4:782\n53#5,3:783\n60#5:794\n70#5:797\n65#6:793\n69#6:796\n23#7:795\n23#7:798\n*S KotlinDebug\n*F\n+ 1 IndirectPointerInputDragCycleDetector.kt\nandroidx/compose/foundation/gestures/OffsetSmoother\n*L\n747#1:780\n750#1:781\n761#1:786,6\n762#1:792\n767#1:782\n767#1:783,3\n764#1:794\n765#1:797\n764#1:793\n765#1:796\n764#1:795\n765#1:798\n*E\n"})
public final class s3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f9048c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f9049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private androidx.collection.f2 f9050b = new androidx.collection.f2(0, 1, null);

    private static final float e(androidx.collection.z0 z0Var, Function1<? super Long, Float> function1) {
        long[] jArr = z0Var.f6294a;
        int i10 = z0Var.f6295b;
        float fFloatValue = 0.0f;
        for (int i11 = 0; i11 < i10; i11++) {
            fFloatValue += function1.invoke(Long.valueOf(jArr[i11])).floatValue();
        }
        return fFloatValue / z0Var.f6295b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float f(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float g(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    public final void c() {
        this.f9049a = 0;
        this.f9050b.f6295b = 0;
    }

    public final long d(long j10) {
        androidx.collection.f2 f2Var = this.f9050b;
        if (f2Var.f6295b == 3) {
            int i10 = this.f9049a;
            this.f9049a = i10 + 1;
            f2Var.w0(i10, j10);
        } else {
            f2Var.b0(j10);
        }
        if (this.f9049a == 3) {
            this.f9049a = 0;
        }
        float fE = e(this.f9050b, new q3());
        return (((long) Float.floatToRawIntBits(e(this.f9050b, new r3()))) & 4294967295L) | (Float.floatToRawIntBits(fE) << 32);
    }
}