package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.d4;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyListScrollScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/lazy/o1;", "state", "Landroidx/compose/foundation/gestures/d4;", "scrollScope", "Landroidx/compose/foundation/lazy/layout/x1;", "a", "(Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/gestures/d4;)Landroidx/compose/foundation/lazy/layout/x1;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class e1 {

    /* JADX INFO: compiled from: LazyListScrollScope.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\r*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012¨\u0006\u001a"}, d2 = {"androidx/compose/foundation/lazy/e1$a", "Landroidx/compose/foundation/lazy/layout/x1;", "Landroidx/compose/foundation/gestures/d4;", "", "index", "offset", "", "e", "(II)V", "targetIndex", "targetOffset", "g", "(II)I", "", "pixels", "f", "(F)F", "c", "()I", "firstVisibleItemIndex", "i", "firstVisibleItemScrollOffset", "d", "lastVisibleItemIndex", "a", "itemCount", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyListScrollScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListScrollScope.kt\nandroidx/compose/foundation/lazy/LazyListScrollScopeKt$LazyLayoutScrollScope$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,67:1\n118#2:68\n35#2,5:69\n119#2:74\n*S KotlinDebug\n*F\n+ 1 LazyListScrollScope.kt\nandroidx/compose/foundation/lazy/LazyListScrollScopeKt$LazyLayoutScrollScope$1\n*L\n61#1:68\n61#1:69,5\n61#1:74\n*E\n"})
    public static final class a implements androidx.compose.foundation.lazy.layout.x1, d4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ d4 f10821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o1 f10822b;

        a(d4 d4Var, o1 o1Var) {
            this.f10822b = o1Var;
            this.f10821a = d4Var;
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public int a() {
            return this.f10822b.O().d();
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public int c() {
            return this.f10822b.I();
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public int d() {
            x xVar = (x) CollectionsKt.A3(this.f10822b.O().i());
            if (xVar != null) {
                return xVar.getIndex();
            }
            return 0;
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public void e(int i10, int i11) {
            this.f10822b.q0(i10, i11, true);
        }

        @Override // androidx.compose.foundation.gestures.d4
        public float f(float f10) {
            return this.f10821a.f(f10);
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public int g(int i10, int i11) {
            x xVar;
            i0 i0VarO = this.f10822b.O();
            int I = 0;
            if (i0VarO.i().isEmpty()) {
                return 0;
            }
            int I2 = this.f10822b.I();
            if (i10 > d() || I2 > i10) {
                I = ((i10 - this.f10822b.I()) * j0.c(i0VarO)) - this.f10822b.J();
            } else {
                List<x> listI = i0VarO.i();
                int size = listI.size();
                int i12 = 0;
                while (true) {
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
                if (xVar2 != null) {
                    I = xVar2.b();
                }
            }
            return I + i11;
        }

        @Override // androidx.compose.foundation.lazy.layout.x1
        public int i() {
            return this.f10822b.J();
        }
    }

    @qd.l
    public static final androidx.compose.foundation.lazy.layout.x1 a(@qd.l o1 o1Var, @qd.l d4 d4Var) {
        return new a(d4Var, o1Var);
    }
}