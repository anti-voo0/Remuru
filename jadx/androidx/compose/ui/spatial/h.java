package androidx.compose.ui.spatial;

import androidx.compose.runtime.a0;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.y;
import androidx.compose.runtime.z0;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RectListDebugger.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "", "a", "(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRectListDebugger.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectListDebugger.android.kt\nandroidx/compose/ui/spatial/RectListDebugger_androidKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,93:1\n124#2,6:94\n131#2,6:109\n138#2:117\n327#3,9:100\n336#3,2:115\n*S KotlinDebug\n*F\n+ 1 RectListDebugger.android.kt\nandroidx/compose/ui/spatial/RectListDebugger_androidKt\n*L\n41#1:94,6\n41#1:109,6\n41#1:117\n41#1:100,9\n41#1:115,2\n*E\n"})
public final class h {

    /* JADX INFO: compiled from: RectListDebugger.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a extends Lambda implements Function2<h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g0 f36073b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f36074c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f36075d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(g0 g0Var, int i10, int i11) {
            super(2);
            this.f36073b = g0Var;
            this.f36074c = i10;
            this.f36075d = i11;
        }

        public final void d(h0 h0Var, int i10) {
            h.a(this.f36073b, h0Var, n6.a(this.f36074c | 1), this.f36075d);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    @k0(endOffset = 1692, key = 949081399, startOffset = 1554)
    @q
    @y(applier = "androidx.compose.ui.UiComposable")
    public static final void a(@qd.m g0 g0Var, @qd.m h0 h0Var, int i10, int i11) {
        int i12;
        h0 h0VarA0 = h0Var.a0(949081399);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if (h0VarA0.r((i12 & 3) != 2, i12 & 1)) {
            if (i13 != 0) {
                g0Var = g0.O;
            }
            if (j0.G()) {
                j0.Q(949081399, i12, -1, "androidx.compose.ui.spatial.RectListDebugger (RectListDebugger.android.kt:39)");
            }
            g0 g0VarW3 = g0Var.w3(f.f36069c);
            androidx.compose.ui.spatial.a aVar = androidx.compose.ui.spatial.a.f36062a;
            int iHashCode = Long.hashCode(a0.l(h0VarA0, 0));
            g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarW3);
            z0 z0VarU = h0VarA0.u();
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0 function0B = aVar2.b();
            if (h0VarA0.b0() == null) {
                a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B);
            } else {
                h0VarA0.v();
            }
            q9.o(h0VarA0, aVar, aVar2.f());
            q9.o(h0VarA0, z0VarU, aVar2.h());
            q9.l(h0VarA0, aVar2.a());
            q9.o(h0VarA0, g0VarN, aVar2.g());
            q9.o(h0VarA0, Integer.valueOf(iHashCode), aVar2.c());
            h0VarA0.y();
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new a(g0Var, i10, i11));
        }
    }
}