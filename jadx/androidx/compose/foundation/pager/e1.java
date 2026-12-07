package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.d4;
import androidx.compose.foundation.lazy.layout.x1;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PagerScrollScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/pager/o1;", "state", "Landroidx/compose/foundation/gestures/d4;", "scrollScope", "Landroidx/compose/foundation/lazy/layout/x1;", "a", "(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/gestures/d4;)Landroidx/compose/foundation/lazy/layout/x1;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class e1 {

    /* JADX INFO: compiled from: PagerScrollScope.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\r*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012¨\u0006\u001a"}, d2 = {"androidx/compose/foundation/pager/e1$a", "Landroidx/compose/foundation/lazy/layout/x1;", "Landroidx/compose/foundation/gestures/d4;", "", "index", "offset", "", "e", "(II)V", "targetIndex", "targetOffset", "g", "(II)I", "", "pixels", "f", "(F)F", "c", "()I", "firstVisibleItemIndex", "i", "firstVisibleItemScrollOffset", "d", "lastVisibleItemIndex", "a", "itemCount", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements x1, d4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ d4 f12367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o1 f12368b;

        a(d4 d4Var, o1 o1Var) {
            this.f12368b = o1Var;
            this.f12367a = d4Var;
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public int a() {
            return this.f12368b.d0();
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public int c() {
            return this.f12368b.O();
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public int d() {
            return ((p) CollectionsKt.u3(this.f12368b.U().X())).getIndex();
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public void e(int i10, int i11) {
            float fF0 = this.f12368b.f0();
            this.f12368b.U0(i10, fF0 != 0.0f ? i11 / fF0 : 0.0f, true);
        }

        @Override // androidx.compose.foundation.gestures.d4
        public float f(float f10) {
            return this.f12367a.f(f10);
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public int g(int i10, int i11) {
            return (int) (RangesKt.K(d1.a(this.f12368b) + ((long) MathKt.L0(((this.f12368b.f0() * (i10 - this.f12368b.L())) - (this.f12368b.M() * this.f12368b.f0())) + i11)), this.f12368b.Y(), this.f12368b.W()) - d1.a(this.f12368b));
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public int i() {
            return this.f12368b.P();
        }
    }

    @qd.l
    public static final x1 a(@qd.l o1 o1Var, @qd.l d4 d4Var) {
        return new a(d4Var, o1Var);
    }
}