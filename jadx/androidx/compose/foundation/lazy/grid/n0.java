package androidx.compose.foundation.lazy.grid;

import android.os.Trace;
import androidx.compose.foundation.f5;
import androidx.compose.foundation.gestures.q4;
import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.gestures.y2;
import androidx.compose.foundation.layout.d8;
import androidx.compose.foundation.layout.g8;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.lazy.grid.n0;
import androidx.compose.foundation.lazy.grid.p1;
import androidx.compose.foundation.lazy.layout.n3;
import androidx.compose.foundation.o6;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.ui.graphics.f3;
import androidx.compose.ui.layout.t2;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyGrid.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u008a\u0001\u0010\u0019\u001a\u00020\u00162\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014¢\u0006\u0002\b\u0017H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001as\u0010%\u001a\u00020$2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0003¢\u0006\u0004\b%\u0010&\u001a1\u0010/\u001a\u00020\u0016*\u00020'2\u0006\u0010)\u001a\u00020(2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100¨\u00061"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/foundation/lazy/grid/y1;", "state", "Landroidx/compose/foundation/lazy/grid/m1;", "slots", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "", "reverseLayout", "isVertical", "Landroidx/compose/foundation/gestures/y2;", "flingBehavior", "userScrollEnabled", "Landroidx/compose/foundation/f5;", "overscrollEffect", "Landroidx/compose/foundation/layout/t$n;", "verticalArrangement", "Landroidx/compose/foundation/layout/t$e;", "horizontalArrangement", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/grid/g1;", "", "Lkotlin/ExtensionFunctionType;", "content", "b", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/lazy/grid/m1;Landroidx/compose/foundation/layout/g8;ZZLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/grid/z;", "itemProviderLambda", "Lkotlinx/coroutines/r0;", "coroutineScope", "Landroidx/compose/ui/graphics/f3;", "graphicsContext", "Landroidx/compose/foundation/lazy/layout/n3;", "stickyItemsScrollBehavior", "Landroidx/compose/foundation/lazy/layout/f1;", "f", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/lazy/grid/m1;Landroidx/compose/foundation/layout/g8;ZZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Lkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/f3;Landroidx/compose/foundation/lazy/layout/n3;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/layout/f1;", "Landroidx/compose/foundation/lazy/layout/i;", "Landroidx/compose/foundation/gestures/u3;", "orientation", "", "Landroidx/compose/foundation/lazy/grid/w0;", "visibleItemsList", "Landroidx/compose/foundation/lazy/grid/a1;", "measuredLineProvider", "e", "(Landroidx/compose/foundation/lazy/layout/i;Landroidx/compose/foundation/gestures/u3;Ljava/util/List;Landroidx/compose/foundation/lazy/grid/a1;)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGrid.kt\nandroidx/compose/foundation/lazy/grid/LazyGridKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,457:1\n118#2:458\n615#3:459\n612#3,6:460\n1047#4,3:466\n1050#4,3:470\n1047#4,6:475\n613#5:469\n75#6:473\n75#6:474\n27#7,5:481\n*S KotlinDebug\n*F\n+ 1 LazyGrid.kt\nandroidx/compose/foundation/lazy/grid/LazyGridKt\n*L\n67#1:458\n89#1:459\n89#1:460,6\n89#1:466,3\n89#1:470,3\n180#1:475,6\n89#1:469\n90#1:473\n91#1:474\n440#1:481,5\n*E\n"})
public final class n0 {

    /* JADX INFO: compiled from: LazyGrid.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGrid.kt\nandroidx/compose/foundation/lazy/grid/LazyGridKt$rememberLazyGridMeasurePolicy$1$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,457:1\n109#2,5:458\n109#2,5:463\n32#3:468\n32#3:470\n80#4:469\n80#4:471\n614#5,7:472\n35#6,5:479\n*S KotlinDebug\n*F\n+ 1 LazyGrid.kt\nandroidx/compose/foundation/lazy/grid/LazyGridKt$rememberLazyGridMeasurePolicy$1$1\n*L\n240#1:458,5\n245#1:463,5\n262#1:468\n269#1:470\n262#1:469\n269#1:471\n353#1:472,7\n337#1:479,5\n*E\n"})
    static final class a implements androidx.compose.foundation.lazy.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ y1 f11008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f11009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g8 f11010c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f11011d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0<z> f11012e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ m1 f11013f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ t.n f11014g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ t.e f11015h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.r0 f11016i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ f3 f11017j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ n3 f11018k;

        /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.n0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LazyGrid.kt */
        @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J_\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"androidx/compose/foundation/lazy/grid/n0$a$a", "Landroidx/compose/foundation/lazy/grid/y0;", "", "index", "", "key", "contentType", "crossAxisSize", "mainAxisSpacing", "", "Landroidx/compose/ui/layout/t2;", "placeables", "Landroidx/compose/ui/unit/c;", "constraints", "lane", "span", "Landroidx/compose/foundation/lazy/grid/w0;", "c", "(ILjava/lang/Object;Ljava/lang/Object;IILjava/util/List;JII)Landroidx/compose/foundation/lazy/grid/w0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0078a extends y0 {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.lazy.layout.g1 f11019g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ y1 f11020h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ boolean f11021i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ boolean f11022j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ int f11023k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ int f11024l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ long f11025m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0078a(z zVar, androidx.compose.foundation.lazy.layout.g1 g1Var, int i10, y1 y1Var, boolean z10, boolean z11, int i11, int i12, long j10) {
                super(zVar, g1Var, i10);
                this.f11019g = g1Var;
                this.f11020h = y1Var;
                this.f11021i = z10;
                this.f11022j = z11;
                this.f11023k = i11;
                this.f11024l = i12;
                this.f11025m = j10;
            }

            @Override // androidx.compose.foundation.lazy.grid.y0
            public w0 c(int i10, Object obj, Object obj2, int i11, int i12, List<? extends t2> list, long j10, int i13, int i14) {
                return new w0(i10, obj, this.f11021i, i11, i12, this.f11022j, this.f11019g.getLayoutDirection(), this.f11023k, this.f11024l, list, this.f11025m, obj2, this.f11020h.O(), j10, i13, i14, null);
            }
        }

        /* JADX INFO: compiled from: LazyGrid.kt */
        @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J;\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"androidx/compose/foundation/lazy/grid/n0$a$b", "Landroidx/compose/foundation/lazy/grid/a1;", "", "index", "", "Landroidx/compose/foundation/lazy/grid/w0;", "items", "", "Landroidx/compose/foundation/lazy/grid/c;", "spans", "mainAxisSpacing", "Landroidx/compose/foundation/lazy/grid/z0;", "b", "(I[Landroidx/compose/foundation/lazy/grid/w0;Ljava/util/List;I)Landroidx/compose/foundation/lazy/grid/z0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class b extends a1 {

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ boolean f11026h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ l1 f11027i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(boolean z10, l1 l1Var, int i10, int i11, C0078a c0078a, p1 p1Var) {
                super(z10, l1Var, i10, i11, c0078a, p1Var);
                this.f11026h = z10;
                this.f11027i = l1Var;
            }

            @Override // androidx.compose.foundation.lazy.grid.a1
            public z0 b(int i10, w0[] w0VarArr, List<c> list, int i11) {
                return new z0(i10, w0VarArr, this.f11027i, list, this.f11026h, i11);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(y1 y1Var, boolean z10, g8 g8Var, boolean z11, Function0<? extends z> function0, m1 m1Var, t.n nVar, t.e eVar, kotlinx.coroutines.r0 r0Var, f3 f3Var, n3 n3Var) {
            this.f11008a = y1Var;
            this.f11009b = z10;
            this.f11010c = g8Var;
            this.f11011d = z11;
            this.f11012e = function0;
            this.f11013f = m1Var;
            this.f11014g = nVar;
            this.f11015h = eVar;
            this.f11016i = r0Var;
            this.f11017j = f3Var;
            this.f11018k = n3Var;
        }

        public static int d(p1 p1Var, int i10) {
            return p1Var.e(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ArrayList e(p1 p1Var, b bVar, int i10) {
            p1.c cVarD = p1Var.d(i10);
            int iA = cVarD.a();
            ArrayList arrayList = new ArrayList(cVarD.b().size());
            List<c> listB = cVarD.b();
            int size = listB.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                int iH = (int) listB.get(i12).h();
                arrayList.add(new Pair(Integer.valueOf(iA), androidx.compose.ui.unit.c.a(bVar.a(i11, iH))));
                iA++;
                i11 += iH;
            }
            return arrayList;
        }

        private static final int f(p1 p1Var, int i10) {
            return p1Var.e(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final androidx.compose.ui.layout.g1 g(androidx.compose.foundation.lazy.layout.g1 g1Var, long j10, int i10, int i11, int i12, int i13, Function1 function1) {
            return g1Var.k9(androidx.compose.ui.unit.d.i(j10, i12 + i10), androidx.compose.ui.unit.d.h(j10, i13 + i11), MapsKt.z(), function1);
        }

        @Override // androidx.compose.foundation.lazy.layout.f1
        public final androidx.compose.ui.layout.g1 a(final androidx.compose.foundation.lazy.layout.g1 g1Var, final long j10) {
            float fA;
            int i10;
            char c10;
            Function1 function1;
            Function1<Object, Unit> function1L;
            int iE;
            int i11;
            int iK;
            this.f11008a.Q().getValue();
            boolean z10 = this.f11008a.L() || g1Var.M7();
            androidx.compose.foundation.r1.a(j10, this.f11009b ? u3.Vertical : u3.Horizontal);
            int iF8 = this.f11009b ? g1Var.f8(this.f11010c.b(g1Var.getLayoutDirection())) : g1Var.f8(d8.o(this.f11010c, g1Var.getLayoutDirection()));
            int iF82 = this.f11009b ? g1Var.f8(this.f11010c.c(g1Var.getLayoutDirection())) : g1Var.f8(d8.n(this.f11010c, g1Var.getLayoutDirection()));
            int iF83 = g1Var.f8(this.f11010c.d());
            int iF84 = g1Var.f8(this.f11010c.a());
            final int i12 = iF83 + iF84;
            final int i13 = iF8 + iF82;
            boolean z11 = this.f11009b;
            int i14 = z11 ? i12 : i13;
            if (z11 && !this.f11011d) {
                iF82 = iF83;
            } else if (z11 && this.f11011d) {
                iF82 = iF84;
            } else if (!z11 && !this.f11011d) {
                iF82 = iF8;
            }
            int i15 = i14 - iF82;
            long jQ = androidx.compose.ui.unit.d.q(j10, -i13, -i12);
            z zVarInvoke = this.f11012e.invoke();
            final p1 p1VarF = zVarInvoke.f();
            l1 l1VarA = this.f11013f.a(g1Var, jQ);
            int length = l1VarA.b().length;
            p1VarF.j(length);
            if (this.f11009b) {
                t.n nVar = this.f11014g;
                if (nVar == null) {
                    throw androidx.compose.foundation.internal.f.a("null verticalArrangement when isVertical == true");
                }
                fA = nVar.a();
            } else {
                t.e eVar = this.f11015h;
                if (eVar == null) {
                    throw androidx.compose.foundation.internal.f.a("null horizontalArrangement when isVertical == false");
                }
                fA = eVar.a();
            }
            int iF85 = g1Var.f8(fA);
            int iA = zVarInvoke.a();
            int iO = this.f11009b ? androidx.compose.ui.unit.c.o(j10) - i12 : androidx.compose.ui.unit.c.p(j10) - i13;
            boolean z12 = this.f11011d;
            if (!z12 || iO > 0) {
                i10 = iF82;
                c10 = StringUtil.SPACE;
            } else {
                c10 = StringUtil.SPACE;
                boolean z13 = this.f11009b;
                if (!z13) {
                    iF8 += iO;
                }
                if (z13) {
                    iF83 += iO;
                }
                i10 = iF82;
            }
            C0078a c0078a = new C0078a(zVarInvoke, g1Var, iF85, this.f11008a, this.f11009b, z12, i10, i15, (((long) iF8) << c10) | (((long) iF83) & 4294967295L));
            final b bVar = new b(this.f11009b, l1VarA, iA, iF85, c0078a, p1VarF);
            Function1 function12 = new Function1() { // from class: androidx.compose.foundation.lazy.grid.k0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return n0.a.e(p1VarF, bVar, ((Integer) obj).intValue());
                }
            };
            Function1 function13 = new Function1() { // from class: androidx.compose.foundation.lazy.grid.l0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(p1VarF.e(((Integer) obj).intValue()));
                }
            };
            m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
            y1 y1Var = this.f11008a;
            androidx.compose.runtime.snapshots.m mVarG = aVar.g();
            if (mVarG != null) {
                function1 = function13;
                function1L = mVarG.l();
            } else {
                function1 = function13;
                function1L = null;
            }
            androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
            try {
                int iS0 = y1Var.s0(zVarInvoke, y1Var.J());
                if (iS0 < iA || iA <= 0) {
                    iE = p1VarF.e(iS0);
                    i11 = i15;
                    iK = y1Var.K();
                } else {
                    iE = p1VarF.e(iA - 1);
                    i11 = i15;
                    iK = 0;
                }
                Unit unit = Unit.f107790a;
                aVar.z(mVarG, mVarM, function1L);
                List<Integer> listA = androidx.compose.foundation.lazy.layout.a0.a(zVarInvoke, this.f11008a.V(), this.f11008a.H());
                float fE0 = (g1Var.M7() || !z10) ? this.f11008a.e0() : this.f11008a.d0();
                int i16 = iO;
                v0 v0VarJ = u0.j(iA, bVar, c0078a, i16, i10, i11, iF85, iE, iK, fE0, jQ, this.f11009b, this.f11014g, this.f11015h, this.f11011d, g1Var, this.f11008a.O(), length, listA, z10, g1Var.M7(), this.f11008a.F(), this.f11016i, this.f11008a.W(), this.f11017j, function12, function1, this.f11018k, new Function3() { // from class: androidx.compose.foundation.lazy.grid.m0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object r(Object obj, Object obj2, Object obj3) {
                        return n0.a.g(g1Var, j10, i13, i12, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (Function1) obj3);
                    }
                });
                y1.D(this.f11008a, v0VarJ, g1Var.M7(), false, 4, null);
                Object objZ = this.f11008a.Z();
                androidx.compose.foundation.lazy.layout.i iVar = objZ instanceof androidx.compose.foundation.lazy.layout.i ? (androidx.compose.foundation.lazy.layout.i) objZ : null;
                if (iVar != null) {
                    n0.e(iVar, v0VarJ.a(), v0VarJ.i(), bVar);
                }
                return v0VarJ;
            } catch (Throwable th) {
                aVar.z(mVarG, mVarM, function1L);
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0114  */
    @androidx.compose.runtime.internal.k0(endOffset = 6371, key = 708740370, startOffset = 2753)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(@qd.m androidx.compose.ui.g0 g0Var, @qd.l final y1 y1Var, @qd.l final m1 m1Var, @qd.m g8 g8Var, boolean z10, final boolean z11, @qd.m y2 y2Var, final boolean z12, @qd.m final f5 f5Var, @qd.l final t.n nVar, @qd.l final t.e eVar, @qd.l final Function1<? super g1, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        androidx.compose.ui.g0 g0Var2;
        int i13;
        g8 g8VarF;
        int i14;
        boolean z13;
        y2 y2Var2;
        int i15;
        int i16;
        final g8 g8Var2;
        final boolean z14;
        final androidx.compose.ui.g0 g0Var3;
        final y2 y2Var3;
        o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        boolean z15;
        g8 g8Var3;
        y2 y2VarA;
        int i17;
        Object objR0;
        androidx.compose.ui.g0 g0VarB;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(708740370);
        int i18 = i12 & 1;
        if (i18 != 0) {
            i13 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i13 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i13 = i10;
        }
        if ((i10 & 48) == 0) {
            i13 |= h0VarA0.M(y1Var) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i13 |= (i10 & 512) == 0 ? h0VarA0.M(m1Var) : h0VarA0.t0(m1Var) ? 256 : 128;
        }
        int i19 = i12 & 8;
        if (i19 != 0) {
            i13 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                g8VarF = g8Var;
                i13 |= h0VarA0.M(g8VarF) ? 2048 : 1024;
            }
            i14 = i12 & 16;
            if (i14 != 0) {
                if ((i10 & 24576) == 0) {
                    z13 = z10;
                    i13 |= h0VarA0.P(z13) ? 16384 : 8192;
                }
                if ((i10 & n.c.f61245m) == 0) {
                    i13 |= h0VarA0.P(z11) ? 131072 : 65536;
                }
                if ((i10 & 1572864) == 0) {
                    y2Var2 = y2Var;
                    i13 |= ((i12 & 64) == 0 && h0VarA0.M(y2Var2)) ? 1048576 : 524288;
                } else {
                    y2Var2 = y2Var;
                }
                if ((i10 & 12582912) == 0) {
                    i13 |= h0VarA0.P(z12) ? 8388608 : 4194304;
                }
                if ((i10 & 100663296) == 0) {
                    i13 |= h0VarA0.M(f5Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                }
                if ((i10 & 805306368) == 0) {
                    i13 |= h0VarA0.M(nVar) ? 536870912 : 268435456;
                }
                if ((i11 & 6) == 0) {
                    i15 = i11 | (h0VarA0.M(eVar) ? 4 : 2);
                } else {
                    i15 = i11;
                }
                if ((i11 & 48) == 0) {
                    i15 |= h0VarA0.t0(function1) ? 32 : 16;
                }
                i16 = i15;
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i16 & 19) == 18) ? false : true, i13 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        g0Var4 = i18 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if (i19 != 0) {
                            g8VarF = d8.f(0);
                        }
                        z15 = i14 == 0 ? z13 : false;
                        if ((i12 & 64) != 0) {
                            g8Var3 = g8VarF;
                            y2VarA = q4.f8984a.a(h0VarA0, 6);
                            i17 = i13 & (-3670017);
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(708740370, i17, i16, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:83)");
                            }
                            int i20 = (i17 >> 3) & 14;
                            Function0 function0C = f0.c(y1Var, function1, h0VarA0, (i16 & org.objectweb.asm.w.Y1) | i20);
                            int i21 = i17 >> 9;
                            androidx.compose.foundation.lazy.layout.b2 b2VarA = g2.a(y1Var, z15, h0VarA0, (i21 & org.objectweb.asm.w.Y1) | i20);
                            objR0 = h0VarA0.r0();
                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                                h0VarA0.h0(objR0);
                            }
                            androidx.compose.ui.g0 g0Var5 = g0Var4;
                            int i22 = i17;
                            androidx.compose.foundation.lazy.layout.f1 f1VarF = f(function0C, y1Var, m1Var, g8Var3, z15, z11, eVar, nVar, (kotlinx.coroutines.r0) objR0, (f3) h0VarA0.f0(androidx.compose.ui.platform.o1.r()), ((Boolean) h0VarA0.f0(androidx.compose.ui.platform.o1.A())).booleanValue() ? n3.f11578a.a() : null, h0VarA0, (i17 & 524272) | ((i16 << 18) & 3670016) | ((i17 >> 6) & 29360128), 0);
                            boolean z16 = z15;
                            g8 g8Var4 = g8Var3;
                            u3 u3Var = !z11 ? u3.Vertical : u3.Horizontal;
                            if (z12) {
                                h0VarA0.N(27577840);
                                h0VarA0.J();
                                g0VarB = androidx.compose.ui.g0.O;
                            } else {
                                h0VarA0.N(27281635);
                                g0VarB = androidx.compose.foundation.lazy.layout.w.b(androidx.compose.ui.g0.O, e.a(y1Var, h0VarA0, i20), y1Var.H(), z16, u3Var);
                                h0VarA0.J();
                            }
                            y2 y2Var4 = y2VarA;
                            androidx.compose.foundation.lazy.layout.e1.g(function0C, o6.c(androidx.compose.foundation.lazy.layout.c2.c(g0Var5.w3(y1Var.c0()).w3(y1Var.G()), function0C, b2VarA, u3Var, z12, z16, h0VarA0, (i21 & 57344) | (458752 & (i22 << 3))).w3(g0VarB).w3(y1Var.O().j()), y1Var, u3Var, f5Var, z12, z16, y2Var4, y1Var.N(), null, 128, null), y1Var.X(), f1VarF, h0VarA0, 0, 0);
                            h0VarA0 = h0VarA0;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            z14 = z16;
                            y2Var3 = y2Var4;
                            g8Var2 = g8Var4;
                            g0Var3 = g0Var5;
                        } else {
                            g8Var3 = g8VarF;
                        }
                    } else {
                        h0VarA0.E();
                        if ((i12 & 64) != 0) {
                            i13 &= -3670017;
                        }
                        g8Var3 = g8VarF;
                        z15 = z13;
                        g0Var4 = g0Var2;
                    }
                    i17 = i13;
                    y2VarA = y2Var2;
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    int i202 = (i17 >> 3) & 14;
                    Function0 function0C2 = f0.c(y1Var, function1, h0VarA0, (i16 & org.objectweb.asm.w.Y1) | i202);
                    int i212 = i17 >> 9;
                    androidx.compose.foundation.lazy.layout.b2 b2VarA2 = g2.a(y1Var, z15, h0VarA0, (i212 & org.objectweb.asm.w.Y1) | i202);
                    objR0 = h0VarA0.r0();
                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    }
                    androidx.compose.ui.g0 g0Var52 = g0Var4;
                    int i222 = i17;
                    androidx.compose.foundation.lazy.layout.f1 f1VarF2 = f(function0C2, y1Var, m1Var, g8Var3, z15, z11, eVar, nVar, (kotlinx.coroutines.r0) objR0, (f3) h0VarA0.f0(androidx.compose.ui.platform.o1.r()), ((Boolean) h0VarA0.f0(androidx.compose.ui.platform.o1.A())).booleanValue() ? n3.f11578a.a() : null, h0VarA0, (i17 & 524272) | ((i16 << 18) & 3670016) | ((i17 >> 6) & 29360128), 0);
                    boolean z162 = z15;
                    g8 g8Var42 = g8Var3;
                    u3 u3Var2 = !z11 ? u3.Vertical : u3.Horizontal;
                    if (z12) {
                    }
                    y2 y2Var42 = y2VarA;
                    androidx.compose.foundation.lazy.layout.e1.g(function0C2, o6.c(androidx.compose.foundation.lazy.layout.c2.c(g0Var52.w3(y1Var.c0()).w3(y1Var.G()), function0C2, b2VarA2, u3Var2, z12, z162, h0VarA0, (i212 & 57344) | (458752 & (i222 << 3))).w3(g0VarB).w3(y1Var.O().j()), y1Var, u3Var2, f5Var, z12, z162, y2Var42, y1Var.N(), null, 128, null), y1Var.X(), f1VarF2, h0VarA0, 0, 0);
                    h0VarA0 = h0VarA0;
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    z14 = z162;
                    y2Var3 = y2Var42;
                    g8Var2 = g8Var42;
                    g0Var3 = g0Var52;
                } else {
                    h0VarA0.E();
                    g8Var2 = g8VarF;
                    z14 = z13;
                    g0Var3 = g0Var2;
                    y2Var3 = y2Var2;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.grid.j0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return n0.c(g0Var3, y1Var, m1Var, g8Var2, z14, z11, y2Var3, z12, f5Var, nVar, eVar, function1, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i13 |= 24576;
            z13 = z10;
            if ((i10 & n.c.f61245m) == 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            if ((i10 & 805306368) == 0) {
            }
            if ((i11 & 6) == 0) {
            }
            if ((i11 & 48) == 0) {
            }
            i16 = i15;
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i16 & 19) == 18) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g8VarF = g8Var;
        i14 = i12 & 16;
        if (i14 != 0) {
        }
        z13 = z10;
        if ((i10 & n.c.f61245m) == 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        if ((i10 & 805306368) == 0) {
        }
        if ((i11 & 6) == 0) {
        }
        if ((i11 & 48) == 0) {
        }
        i16 = i15;
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i16 & 19) == 18) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(androidx.compose.ui.g0 g0Var, y1 y1Var, m1 m1Var, g8 g8Var, boolean z10, boolean z11, y2 y2Var, boolean z12, f5 f5Var, t.n nVar, t.e eVar, Function1 function1, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        b(g0Var, y1Var, m1Var, g8Var, z10, z11, y2Var, z12, f5Var, nVar, eVar, function1, h0Var, n6.a(i10 | 1), n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(androidx.compose.foundation.lazy.layout.i iVar, u3 u3Var, List<w0> list, a1 a1Var) {
        Trace.beginSection("compose:lazy:cache_window:keepAroundItems");
        try {
            if (iVar.u() && !list.isEmpty()) {
                int iA = y.a((x) CollectionsKt.G2(list), u3Var);
                int iA2 = y.a((x) CollectionsKt.u3(list), u3Var);
                for (int iT = iVar.t(); iT < iA; iT++) {
                    a1Var.c(iT);
                }
                int i10 = iA2 + 1;
                int iS = iVar.s();
                if (i10 <= iS) {
                    while (true) {
                        a1Var.c(i10);
                        if (i10 == iS) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
            Unit unit = Unit.f107790a;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x008f A[PHI: r3
      0x008f: PHI (r3v23 boolean) = (r3v21 boolean), (r3v24 boolean) binds: [B:44:0x008d, B:40:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f4  */
    @androidx.compose.runtime.internal.k0(endOffset = 19664, key = -1030995717, startOffset = 6547)
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final androidx.compose.foundation.lazy.layout.f1 f(Function0<? extends z> function0, y1 y1Var, m1 m1Var, g8 g8Var, boolean z10, boolean z11, t.e eVar, t.n nVar, kotlinx.coroutines.r0 r0Var, f3 f3Var, n3 n3Var, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        boolean z12;
        boolean z13;
        boolean zM;
        Object objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1030995717, i10, i11, "androidx.compose.foundation.lazy.grid.rememberLazyGridMeasurePolicy (LazyGrid.kt:179)");
        }
        boolean z14 = ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(y1Var)) || (i10 & 48) == 32) | ((((i10 & 896) ^ i5.R0) > 256 && h0Var.M(m1Var)) || (i10 & i5.R0) == 256) | ((((i10 & 7168) ^ 3072) > 2048 && h0Var.M(g8Var)) || (i10 & 3072) == 2048) | ((((57344 & i10) ^ 24576) > 16384 && h0Var.P(z10)) || (i10 & 24576) == 16384);
        if (((458752 & i10) ^ n.c.f61245m) > 131072) {
            z12 = z11;
            if (h0Var.P(z12)) {
                z13 = true;
            }
            zM = z14 | z13 | ((((3670016 & i10) ^ 1572864) <= 1048576 && h0Var.M(eVar)) || (i10 & 1572864) == 1048576) | ((((29360128 & i10) ^ 12582912) <= 8388608 && h0Var.M(nVar)) || (i10 & 12582912) == 8388608) | h0Var.M(f3Var);
            objR0 = h0Var.r0();
            if (!zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                a aVar = new a(y1Var, z12, g8Var, z10, function0, m1Var, nVar, eVar, r0Var, f3Var, n3Var);
                h0Var.h0(aVar);
                objR0 = aVar;
            }
            androidx.compose.foundation.lazy.layout.f1 f1Var = (androidx.compose.foundation.lazy.layout.f1) objR0;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            return f1Var;
        }
        z12 = z11;
        if ((196608 & i10) != 131072) {
            z13 = false;
        }
        zM = z14 | z13 | ((((3670016 & i10) ^ 1572864) <= 1048576 && h0Var.M(eVar)) || (i10 & 1572864) == 1048576) | ((((29360128 & i10) ^ 12582912) <= 8388608 && h0Var.M(nVar)) || (i10 & 12582912) == 8388608) | h0Var.M(f3Var);
        objR0 = h0Var.r0();
        if (!zM) {
            a aVar2 = new a(y1Var, z12, g8Var, z10, function0, m1Var, nVar, eVar, r0Var, f3Var, n3Var);
            h0Var.h0(aVar2);
            objR0 = aVar2;
        }
        androidx.compose.foundation.lazy.layout.f1 f1Var2 = (androidx.compose.foundation.lazy.layout.f1) objR0;
        if (androidx.compose.runtime.j0.G()) {
        }
        return f1Var2;
    }
}