package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.d4;
import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.lazy.layout.x1;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyStaggeredGridScrollScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/a1;", "state", "Landroidx/compose/foundation/gestures/d4;", "scrollScope", "Landroidx/compose/foundation/lazy/layout/x1;", "a", "(Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/gestures/d4;)Landroidx/compose/foundation/lazy/layout/x1;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class s0 {

    /* JADX INFO: compiled from: LazyStaggeredGridScrollScope.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\r*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012¨\u0006\u001a"}, d2 = {"androidx/compose/foundation/lazy/staggeredgrid/s0$a", "Landroidx/compose/foundation/lazy/layout/x1;", "Landroidx/compose/foundation/gestures/d4;", "", "index", "offset", "", "e", "(II)V", "targetIndex", "targetOffset", "g", "(II)I", "", "pixels", "f", "(F)F", "c", "()I", "firstVisibleItemIndex", "i", "firstVisibleItemScrollOffset", "d", "lastVisibleItemIndex", "a", "itemCount", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridScrollScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridScrollScope.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScrollScopeKt$LazyLayoutScrollScope$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,76:1\n1#2:77\n118#3:78\n35#3,5:79\n119#3:84\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridScrollScope.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScrollScopeKt$LazyLayoutScrollScope$1\n*L\n60#1:78\n60#1:79,5\n60#1:84\n*E\n"})
    public static final class a implements x1, d4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ d4 f12150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a1 f12151b;

        a(d4 d4Var, a1 a1Var) {
            this.f12151b = a1Var;
            this.f12150a = d4Var;
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public int a() {
            return this.f12151b.P().d();
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public int c() {
            return this.f12151b.I();
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public int d() {
            p pVar = (p) CollectionsKt.A3(this.f12151b.P().i());
            if (pVar != null) {
                return pVar.getIndex();
            }
            return 0;
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public void e(int i10, int i11) {
            this.f12151b.q0(i10, i11, true);
        }

        @Override // androidx.compose.foundation.gestures.d4
        public float f(float f10) {
            return this.f12150a.f(f10);
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public int g(int i10, int i11) {
            p pVar;
            int iC;
            c0 c0VarP = this.f12151b.P();
            int i12 = 0;
            if (c0VarP.i().isEmpty()) {
                return 0;
            }
            List<p> listI = c0VarP.i();
            int size = listI.size();
            while (true) {
                if (i12 >= size) {
                    pVar = null;
                    break;
                }
                pVar = listI.get(i12);
                if (pVar.getIndex() == i10) {
                    break;
                }
                i12++;
            }
            p pVar2 = pVar;
            if (pVar2 == null) {
                int iG = m0.g(c0VarP);
                int iN = this.f12151b.N();
                iC = (((i10 / iN) - (this.f12151b.I() / iN)) * iG) - this.f12151b.J();
            } else {
                iC = (int) (c0VarP.a() == u3.Vertical ? pVar2.c() & 4294967295L : pVar2.c() >> 32);
            }
            return iC + i11;
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public int i() {
            return this.f12151b.J();
        }
    }

    @qd.l
    public static final x1 a(@qd.l a1 a1Var, @qd.l d4 d4Var) {
        return new a(d4Var, a1Var);
    }
}