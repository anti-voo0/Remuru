package androidx.compose.ui.platform;

import android.view.View;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NestedScrollInteropConnection.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Landroidx/compose/ui/platform/y2;", "Landroidx/compose/ui/input/nestedscroll/a;", "Landroid/view/View;", "view", "", "minFlingVelocity", "<init>", "(Landroid/view/View;F)V", "", "a", "()V", "Lo0/g;", "available", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "ja", "(JI)J", "consumed", "L2", "(JJI)J", "Landroidx/compose/ui/unit/d0;", "k5", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M0", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/View;", "b", "F", "Landroidx/core/view/y0;", "c", "Landroidx/core/view/y0;", "nestedScrollChildHelper", "", "d", "[I", "consumedScrollCache", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nNestedScrollInteropConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NestedScrollInteropConnection.android.kt\nandroidx/compose/ui/platform/NestedScrollInteropConnection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,285:1\n1#2:286\n65#3:287\n69#3:290\n65#3:293\n69#3:296\n65#3:299\n69#3:302\n60#4:288\n70#4:291\n60#4:294\n70#4:297\n60#4:300\n70#4:303\n23#5:289\n23#5:292\n23#5:295\n23#5:298\n23#5:301\n23#5:304\n*S KotlinDebug\n*F\n+ 1 NestedScrollInteropConnection.android.kt\nandroidx/compose/ui/platform/NestedScrollInteropConnection\n*L\n70#1:287\n71#1:290\n94#1:293\n95#1:296\n98#1:299\n99#1:302\n70#1:288\n71#1:291\n94#1:294\n95#1:297\n98#1:300\n99#1:303\n70#1:289\n71#1:292\n94#1:295\n95#1:298\n98#1:301\n99#1:304\n*E\n"})
public final class y2 implements androidx.compose.ui.input.nestedscroll.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f35802e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final View f35803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f35804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.core.view.y0 f35805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final int[] f35806d;

    public y2(@qd.l View view, float f10) {
        this.f35803a = view;
        this.f35804b = f10;
        androidx.core.view.y0 y0Var = new androidx.core.view.y0(view);
        y0Var.p(true);
        this.f35805c = y0Var;
        this.f35806d = new int[2];
        androidx.core.view.y1.j2(view, true);
    }

    private final void a() {
        if (this.f35805c.l(0)) {
            this.f35805c.u(0);
        }
        if (this.f35805c.l(1)) {
            this.f35805c.u(1);
        }
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public long L2(long j10, long j11, int i10) {
        if (!this.f35805c.s(z2.h(j11), z2.m(i10))) {
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }
        ArraysKt.T1(this.f35806d, 0, 0, 0, 6, null);
        int iF = z2.f(Float.intBitsToFloat((int) (j11 >> 32)));
        int iF2 = z2.f(Float.intBitsToFloat((int) (j11 & 4294967295L)));
        this.f35805c.e(z2.f(Float.intBitsToFloat((int) (j10 >> 32))), z2.f(Float.intBitsToFloat((int) (j10 & 4294967295L))), iF, iF2, null, z2.m(i10), this.f35806d);
        return z2.l(iF, iF2, this.f35806d, j11);
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    @qd.m
    public Object M0(long j10, long j11, @qd.l Continuation<? super androidx.compose.ui.unit.d0> continuation) {
        a();
        androidx.compose.ui.unit.d0.f37227b.getClass();
        return androidx.compose.ui.unit.d0.b(androidx.compose.ui.unit.d0.f37228c);
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public long ja(long j10, int i10) {
        if (!this.f35805c.s(z2.h(j10), z2.m(i10))) {
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }
        ArraysKt.T1(this.f35806d, 0, 0, 0, 6, null);
        int iF = z2.f(Float.intBitsToFloat((int) (j10 >> 32)));
        int iF2 = z2.f(Float.intBitsToFloat((int) (4294967295L & j10)));
        this.f35805c.d(iF, iF2, this.f35806d, null, z2.m(i10));
        return z2.l(iF, iF2, this.f35806d, j10);
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    @qd.m
    public Object k5(long j10, @qd.l Continuation<? super androidx.compose.ui.unit.d0> continuation) {
        if (!this.f35805c.b(androidx.compose.ui.unit.d0.l(j10) * (-1.0f), androidx.compose.ui.unit.d0.n(j10) * (-1.0f)) && !this.f35805c.a(androidx.compose.ui.unit.d0.l(j10) * (-1.0f), androidx.compose.ui.unit.d0.n(j10) * (-1.0f), true)) {
            androidx.compose.ui.unit.d0.f37227b.getClass();
            j10 = androidx.compose.ui.unit.d0.f37228c;
        }
        return androidx.compose.ui.unit.d0.b(j10);
    }
}