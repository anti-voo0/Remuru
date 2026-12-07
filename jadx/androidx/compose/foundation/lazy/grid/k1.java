package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.d4;
import androidx.compose.foundation.gestures.u3;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyGridScrollScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/lazy/grid/y1;", "state", "Landroidx/compose/foundation/gestures/d4;", "scrollScope", "Landroidx/compose/foundation/lazy/layout/x1;", "a", "(Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/gestures/d4;)Landroidx/compose/foundation/lazy/layout/x1;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class k1 {

    /* JADX INFO: compiled from: LazyGridScrollScope.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\r*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012¨\u0006\u001a"}, d2 = {"androidx/compose/foundation/lazy/grid/k1$a", "Landroidx/compose/foundation/lazy/layout/x1;", "Landroidx/compose/foundation/gestures/d4;", "", "index", "offset", "", "e", "(II)V", "targetIndex", "targetOffset", "g", "(II)I", "", "pixels", "f", "(F)F", "c", "()I", "firstVisibleItemIndex", "i", "firstVisibleItemScrollOffset", "d", "lastVisibleItemIndex", "a", "itemCount", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyGridScrollScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridScrollScope.kt\nandroidx/compose/foundation/lazy/grid/LazyGridScrollScopeKt$LazyLayoutScrollScope$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,75:1\n118#2:76\n35#2,5:77\n119#2:82\n*S KotlinDebug\n*F\n+ 1 LazyGridScrollScope.kt\nandroidx/compose/foundation/lazy/grid/LazyGridScrollScopeKt$LazyLayoutScrollScope$1\n*L\n65#1:76\n65#1:77,5\n65#1:82\n*E\n"})
    public static final class a implements androidx.compose.foundation.lazy.layout.x1, d4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ d4 f10968a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ y1 f10969b;

        a(d4 d4Var, y1 y1Var) {
            this.f10969b = y1Var;
            this.f10968a = d4Var;
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public int a() {
            return this.f10969b.P().d();
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public int c() {
            return this.f10969b.J();
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public int d() {
            x xVar = (x) CollectionsKt.A3(this.f10969b.P().i());
            if (xVar != null) {
                return xVar.getIndex();
            }
            return 0;
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public void e(int i10, int i11) {
            this.f10969b.r0(i10, i11, true);
        }

        @Override // androidx.compose.foundation.gestures.d4
        public float f(float f10) {
            return this.f10968a.f(f10);
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public int g(int i10, int i11) {
            Integer numValueOf;
            x xVar;
            o0 o0VarP = this.f10969b.P();
            if (o0VarP.i().isEmpty()) {
                return 0;
            }
            int iJ = this.f10969b.J();
            if (i10 > d() || iJ > i10) {
                int iF0 = this.f10969b.f0();
                iJ = (((((iF0 - 1) * ((i10 < this.f10969b.J() ? 1 : 0) != 0 ? -1 : 1)) + (i10 - this.f10969b.J())) / iF0) * p0.d(o0VarP)) - this.f10969b.K();
            } else {
                List<x> listI = o0VarP.i();
                int size = listI.size();
                int i12 = 0;
                while (true) {
                    numValueOf = null;
                    if (i12 >= size) {
                        xVar = null;
                        break;
                    }
                    xVar = listI.get(i12);
                    if (xVar.getIndex() == i10) {
                        break;
                    }
                    i12++;
                }
                x xVar2 = xVar;
                if (o0VarP.a() == u3.Vertical) {
                    if (xVar2 != null) {
                        numValueOf = Integer.valueOf((int) (xVar2.c() & 4294967295L));
                    }
                } else if (xVar2 != null) {
                    numValueOf = Integer.valueOf((int) (xVar2.c() >> 32));
                }
                if (numValueOf != null) {
                    iJ = numValueOf.intValue();
                }
            }
            return iJ + i11;
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public int i() {
            return this.f10969b.K();
        }
    }

    @qd.l
    public static final androidx.compose.foundation.lazy.layout.x1 a(@qd.l y1 y1Var, @qd.l d4 d4Var) {
        return new a(d4Var, y1Var);
    }
}