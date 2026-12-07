package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.k2;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Pager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\r*\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u0018\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/compose/foundation/pager/a;", "Landroidx/compose/ui/input/nestedscroll/a;", "Landroidx/compose/foundation/pager/o1;", "state", "Landroidx/compose/foundation/gestures/u3;", "orientation", "<init>", "(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/gestures/u3;)V", "Lo0/g;", "", "e", "(J)F", "d", "Landroidx/compose/ui/unit/d0;", "a", "(JLandroidx/compose/foundation/gestures/u3;)J", "available", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "ja", "(JI)J", "consumed", "L2", "(JJI)J", "M0", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/pager/o1;", "c", "()Landroidx/compose/foundation/pager/o1;", "b", "Landroidx/compose/foundation/gestures/u3;", "()Landroidx/compose/foundation/gestures/u3;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/DefaultPagerNestedScrollConnection\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,613:1\n65#2:614\n69#2:617\n65#2:620\n69#2:623\n65#2:625\n69#2:628\n60#3:615\n70#3:618\n60#3:621\n70#3:624\n60#3:626\n70#3:629\n23#4:616\n23#4:619\n23#4:622\n23#4:627\n*S KotlinDebug\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/DefaultPagerNestedScrollConnection\n*L\n529#1:614\n530#1:617\n537#1:620\n537#1:623\n555#1:625\n555#1:628\n529#1:615\n530#1:618\n537#1:621\n537#1:624\n555#1:626\n555#1:629\n529#1:616\n530#1:619\n537#1:622\n555#1:627\n*E\n"})
final class a implements androidx.compose.ui.input.nestedscroll.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final o1 f12326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final u3 f12327b;

    public a(@qd.l o1 o1Var, @qd.l u3 u3Var) {
        this.f12326a = o1Var;
        this.f12327b = u3Var;
    }

    private final float d(long j10) {
        return Float.intBitsToFloat((int) (this.f12327b == u3.Horizontal ? j10 >> 32 : j10 & 4294967295L));
    }

    private final float e(long j10) {
        return Float.intBitsToFloat((int) (this.f12327b == u3.Horizontal ? j10 >> 32 : j10 & 4294967295L));
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public long L2(long j10, long j11, int i10) {
        androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
        if (i10 == androidx.compose.ui.input.nestedscroll.g.f33761d && d(j11) != 0.0f) {
            throw new CancellationException("Scroll cancelled");
        }
        o0.g.f114490b.getClass();
        return o0.g.f114491c;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    @qd.m
    public Object M0(long j10, long j11, @qd.l Continuation<? super androidx.compose.ui.unit.d0> continuation) {
        return androidx.compose.ui.unit.d0.b(a(j11, this.f12327b));
    }

    public final long a(long j10, @qd.l u3 u3Var) {
        return u3Var == u3.Vertical ? androidx.compose.ui.unit.d0.g(j10, 0.0f, 0.0f, 2, null) : androidx.compose.ui.unit.d0.g(j10, 0.0f, 0.0f, 1, null);
    }

    @qd.l
    public final u3 b() {
        return this.f12327b;
    }

    @qd.l
    public final o1 c() {
        return this.f12326a;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public long ja(long j10, int i10) {
        androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
        if (i10 != androidx.compose.ui.input.nestedscroll.g.f33760c || Math.abs(this.f12326a.M()) <= 1.0E-6d || Math.abs(e(j10)) <= 0.0f) {
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }
        l0 l0VarU = this.f12326a.U();
        float fM = this.f12326a.M() * this.f12326a.e0();
        float fY = ((l0VarU.Y() + l0VarU.U()) * (-Math.signum(this.f12326a.M()))) + fM;
        if (this.f12326a.M() > 0.0f) {
            fY = fM;
            fM = fY;
        }
        float fH = RangesKt.H(e(j10), fM, fY);
        u3 u3Var = this.f12327b;
        u3 u3Var2 = u3.Horizontal;
        float fB = (u3Var == u3Var2 && l0VarU.j() && k2.f9704p) ? this.f12326a.b(fH) : -this.f12326a.b(-fH);
        float fIntBitsToFloat = this.f12327b == u3Var2 ? fB : Float.intBitsToFloat((int) (j10 >> 32));
        if (this.f12327b != u3.Vertical) {
            fB = Float.intBitsToFloat((int) (4294967295L & j10));
        }
        return o0.g.h(j10, fIntBitsToFloat, fB);
    }
}