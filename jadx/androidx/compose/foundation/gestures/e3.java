package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/gestures/e3;", "", "<init>", "()V", "Ls0/f;", "change", "Lo0/g;", "c", "(Ls0/f;)J", "", "a", "I", "eventRotatingIndex", "Landroidx/collection/n2;", "b", "Landroidx/collection/n2;", "eventRotatingArray", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nIndirectPointerInputDragCycleDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IndirectPointerInputDragCycleDetector.kt\nandroidx/compose/foundation/gestures/IndirectPointerInputEventSmoother\n+ 2 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,779:1\n1516#2:780\n65#3:781\n69#3:784\n65#3:797\n69#3:800\n60#4:782\n70#4:785\n53#4,3:788\n60#4:798\n70#4:801\n23#5:783\n23#5:786\n23#5:799\n23#5:802\n30#6:787\n287#7,6:791\n*S KotlinDebug\n*F\n+ 1 IndirectPointerInputDragCycleDetector.kt\nandroidx/compose/foundation/gestures/IndirectPointerInputEventSmoother\n*L\n702#1:780\n706#1:781\n707#1:784\n729#1:797\n730#1:800\n706#1:782\n707#1:785\n733#1:788,3\n729#1:798\n730#1:801\n706#1:783\n707#1:786\n729#1:799\n730#1:802\n733#1:787\n726#1:791,6\n*E\n"})
public final class e3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f8430c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f8431d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f8432e = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f8433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private androidx.collection.n2<s0.f> f8434b = new androidx.collection.n2<>(0, 1, null);

    /* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/gestures/e3$a;", "", "<init>", "()V", "", "SmoothingFactor", "I", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private static final <T> float d(androidx.collection.z2<T> z2Var, Function1<? super T, Float> function1) {
        Object[] objArr = z2Var.f6297a;
        int i10 = z2Var.f6298b;
        float fFloatValue = 0.0f;
        for (int i11 = 0; i11 < i10; i11++) {
            fFloatValue += function1.invoke(objArr[i11]).floatValue();
        }
        return fFloatValue / z2Var.f6298b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float e(s0.f fVar) {
        return Float.intBitsToFloat((int) (fVar.c() >> 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float f(s0.f fVar) {
        return Float.intBitsToFloat((int) (fVar.c() & 4294967295L));
    }

    public final long c(@qd.l s0.f fVar) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.c() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (fVar.c() & 4294967295L));
        if (b3.h(fVar)) {
            this.f8433a = 0;
            this.f8434b.l0();
        }
        if (!b3.i(fVar) && !b3.h(fVar)) {
            androidx.collection.n2<s0.f> n2Var = this.f8434b;
            if (n2Var.f6298b == 3) {
                int i10 = this.f8433a;
                this.f8433a = i10 + 1;
                n2Var.S0(i10, fVar);
            } else {
                n2Var.a0(fVar);
            }
            if (this.f8433a == 3) {
                this.f8433a = 0;
            }
            fIntBitsToFloat = d(this.f8434b, new c3());
            fIntBitsToFloat2 = d(this.f8434b, new d3());
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }
}