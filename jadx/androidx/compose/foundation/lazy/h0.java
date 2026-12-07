package androidx.compose.foundation.lazy;

import android.os.Trace;
import androidx.compose.foundation.f5;
import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.gestures.y2;
import androidx.compose.foundation.layout.d8;
import androidx.compose.foundation.layout.g8;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.lazy.h0;
import androidx.compose.foundation.lazy.layout.b2;
import androidx.compose.foundation.lazy.layout.c2;
import androidx.compose.foundation.lazy.layout.n3;
import androidx.compose.foundation.o6;
import androidx.compose.foundation.w2;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.f3;
import androidx.compose.ui.layout.t2;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a¤\u0001\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0017\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018¢\u0006\u0002\b\u001bH\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0087\u0001\u0010)\u001a\u00020(2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0003¢\u0006\u0004\b)\u0010*\u001a)\u00101\u001a\u00020\u001a*\u00020+2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102¨\u00063"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/foundation/lazy/o1;", "state", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "", "reverseLayout", "isVertical", "Landroidx/compose/foundation/gestures/y2;", "flingBehavior", "userScrollEnabled", "Landroidx/compose/foundation/f5;", "overscrollEffect", "", "beyondBoundsItemCount", "Landroidx/compose/ui/e$b;", "horizontalAlignment", "Landroidx/compose/foundation/layout/t$n;", "verticalArrangement", "Landroidx/compose/ui/e$c;", "verticalAlignment", "Landroidx/compose/foundation/layout/t$e;", "horizontalArrangement", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/b1;", "", "Lkotlin/ExtensionFunctionType;", "content", "b", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/layout/g8;ZZLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;ILandroidx/compose/ui/e$b;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/layout/t$e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/y;", "itemProviderLambda", "Lkotlinx/coroutines/r0;", "coroutineScope", "Landroidx/compose/ui/graphics/f3;", "graphicsContext", "Landroidx/compose/foundation/lazy/layout/n3;", "stickyItemsPlacement", "Landroidx/compose/foundation/lazy/layout/f1;", "f", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/layout/g8;ZZILandroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Lkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/f3;Landroidx/compose/foundation/lazy/layout/n3;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/layout/f1;", "Landroidx/compose/foundation/lazy/layout/i;", "", "Landroidx/compose/foundation/lazy/q0;", "visibleItemsList", "Landroidx/compose/foundation/lazy/s0;", "measuredItemProvider", "e", "(Landroidx/compose/foundation/lazy/layout/i;Ljava/util/List;Landroidx/compose/foundation/lazy/s0;)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyList.kt\nandroidx/compose/foundation/lazy/LazyListKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,423:1\n615#2:424\n612#2,6:425\n1047#3,3:431\n1050#3,3:435\n1047#3,6:440\n613#4:434\n75#5:438\n75#5:439\n27#6,5:446\n*S KotlinDebug\n*F\n+ 1 LazyList.kt\nandroidx/compose/foundation/lazy/LazyListKt\n*L\n90#1:424\n90#1:425,6\n90#1:431,3\n90#1:435,3\n188#1:440,6\n90#1:434\n91#1:438\n92#1:439\n404#1:446,5\n*E\n"})
public final class h0 {

    /* JADX INFO: compiled from: LazyList.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyList.kt\nandroidx/compose/foundation/lazy/LazyListKt$rememberLazyListMeasurePolicy$1$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,423:1\n109#2,5:424\n109#2,5:429\n32#3:434\n32#3:436\n80#4:435\n80#4:437\n614#5,7:438\n*S KotlinDebug\n*F\n+ 1 LazyList.kt\nandroidx/compose/foundation/lazy/LazyListKt$rememberLazyListMeasurePolicy$1$1\n*L\n252#1:424,5\n257#1:429,5\n275#1:434\n282#1:436\n275#1:435\n282#1:437\n329#1:438,7\n*E\n"})
    static final class a implements androidx.compose.foundation.lazy.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o1 f11270a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f11271b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g8 f11272c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f11273d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0<y> f11274e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ t.n f11275f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ t.e f11276g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f11277h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.r0 f11278i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ f3 f11279j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ n3 f11280k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ e.b f11281l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ e.c f11282m;

        /* JADX INFO: renamed from: androidx.compose.foundation.lazy.h0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LazyList.kt */
        @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J?\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"androidx/compose/foundation/lazy/h0$a$a", "Landroidx/compose/foundation/lazy/s0;", "", "index", "", "key", "contentType", "", "Landroidx/compose/ui/layout/t2;", "placeables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/foundation/lazy/q0;", "c", "(ILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)Landroidx/compose/foundation/lazy/q0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0081a extends s0 {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ boolean f11283g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.lazy.layout.g1 f11284h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ int f11285i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ int f11286j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ e.b f11287k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ e.c f11288l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ boolean f11289m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ int f11290n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ int f11291o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ long f11292p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ o1 f11293q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0081a(long j10, boolean z10, y yVar, androidx.compose.foundation.lazy.layout.g1 g1Var, int i10, int i11, e.b bVar, e.c cVar, boolean z11, int i12, int i13, long j11, o1 o1Var) {
                super(j10, z10, yVar, g1Var, null);
                this.f11283g = z10;
                this.f11284h = g1Var;
                this.f11285i = i10;
                this.f11286j = i11;
                this.f11287k = bVar;
                this.f11288l = cVar;
                this.f11289m = z11;
                this.f11290n = i12;
                this.f11291o = i13;
                this.f11292p = j11;
                this.f11293q = o1Var;
            }

            @Override // androidx.compose.foundation.lazy.s0
            public q0 c(int i10, Object obj, Object obj2, List<? extends t2> list, long j10) {
                return new q0(i10, list, this.f11283g, this.f11287k, this.f11288l, this.f11284h.getLayoutDirection(), this.f11289m, this.f11290n, this.f11291o, i10 == this.f11285i + (-1) ? 0 : this.f11286j, this.f11292p, obj, obj2, this.f11293q.N(), j10, null);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(o1 o1Var, boolean z10, g8 g8Var, boolean z11, Function0<? extends y> function0, t.n nVar, t.e eVar, int i10, kotlinx.coroutines.r0 r0Var, f3 f3Var, n3 n3Var, e.b bVar, e.c cVar) {
            this.f11270a = o1Var;
            this.f11271b = z10;
            this.f11272c = g8Var;
            this.f11273d = z11;
            this.f11274e = function0;
            this.f11275f = nVar;
            this.f11276g = eVar;
            this.f11277h = i10;
            this.f11278i = r0Var;
            this.f11279j = f3Var;
            this.f11280k = n3Var;
            this.f11281l = bVar;
            this.f11282m = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final androidx.compose.ui.layout.g1 c(androidx.compose.foundation.lazy.layout.g1 g1Var, long j10, int i10, int i11, int i12, int i13, Function1 function1) {
            return g1Var.k9(androidx.compose.ui.unit.d.i(j10, i12 + i10), androidx.compose.ui.unit.d.h(j10, i13 + i11), MapsKt.z(), function1);
        }

        @Override // androidx.compose.foundation.lazy.layout.f1
        public final androidx.compose.ui.layout.g1 a(final androidx.compose.foundation.lazy.layout.g1 g1Var, final long j10) {
            float fA;
            y yVar;
            long j11;
            this.f11270a.P().getValue();
            boolean z10 = this.f11270a.K() || g1Var.M7();
            androidx.compose.foundation.r1.a(j10, this.f11271b ? u3.Vertical : u3.Horizontal);
            int iF8 = this.f11271b ? g1Var.f8(this.f11272c.b(g1Var.getLayoutDirection())) : g1Var.f8(d8.o(this.f11272c, g1Var.getLayoutDirection()));
            int iF82 = this.f11271b ? g1Var.f8(this.f11272c.c(g1Var.getLayoutDirection())) : g1Var.f8(d8.n(this.f11272c, g1Var.getLayoutDirection()));
            int iF83 = g1Var.f8(this.f11272c.d());
            int iF84 = g1Var.f8(this.f11272c.a());
            final int i10 = iF83 + iF84;
            final int i11 = iF8 + iF82;
            boolean z11 = this.f11271b;
            int i12 = z11 ? i10 : i11;
            int i13 = (!z11 || this.f11273d) ? (z11 && this.f11273d) ? iF84 : (z11 || this.f11273d) ? iF82 : iF8 : iF83;
            int i14 = i12 - i13;
            long jQ = androidx.compose.ui.unit.d.q(j10, -i11, -i10);
            y yVarInvoke = this.f11274e.invoke();
            yVarInvoke.e().j(androidx.compose.ui.unit.c.p(jQ), androidx.compose.ui.unit.c.o(jQ));
            if (this.f11271b) {
                t.n nVar = this.f11275f;
                if (nVar == null) {
                    throw androidx.compose.foundation.internal.f.a("null verticalArrangement when isVertical == true");
                }
                fA = nVar.a();
            } else {
                t.e eVar = this.f11276g;
                if (eVar == null) {
                    throw androidx.compose.foundation.internal.f.a("null horizontalAlignment when isVertical == false");
                }
                fA = eVar.a();
            }
            int iF85 = g1Var.f8(fA);
            int iA = yVarInvoke.a();
            int iO = this.f11271b ? androidx.compose.ui.unit.c.o(j10) - i10 : androidx.compose.ui.unit.c.p(j10) - i11;
            boolean z12 = this.f11273d;
            if (!z12 || iO > 0) {
                yVar = yVarInvoke;
                j11 = jQ;
            } else {
                boolean z13 = this.f11271b;
                if (!z13) {
                    iF8 += iO;
                }
                if (z13) {
                    iF83 += iO;
                }
                yVar = yVarInvoke;
                j11 = jQ;
            }
            long j12 = (((long) iF8) << 32) | (((long) iF83) & 4294967295L);
            y yVar2 = yVar;
            C0081a c0081a = new C0081a(j11, this.f11271b, yVar2, g1Var, iA, iF85, this.f11281l, this.f11282m, z12, i13, i14, j12, this.f11270a);
            m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
            o1 o1Var = this.f11270a;
            androidx.compose.runtime.snapshots.m mVarG = aVar.g();
            Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
            androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
            try {
                int iS0 = o1Var.s0(yVar2, o1Var.I());
                int iJ = o1Var.J();
                Unit unit = Unit.f107790a;
                aVar.z(mVarG, mVarM, function1L);
                p0 p0VarI = o0.i(iA, c0081a, iO, i13, i14, iF85, iS0, iJ, (g1Var.M7() || !z10) ? this.f11270a.c0() : this.f11270a.b0(), j11, this.f11271b, this.f11275f, this.f11276g, this.f11273d, g1Var, this.f11270a.N(), this.f11277h, androidx.compose.foundation.lazy.layout.a0.a(yVar2, this.f11270a.T(), this.f11270a.G()), z10, g1Var.M7(), this.f11278i, this.f11270a.U(), this.f11279j, this.f11280k, !this.f11270a.d0(), new Function3() { // from class: androidx.compose.foundation.lazy.g0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object r(Object obj, Object obj2, Object obj3) {
                        return h0.a.c(g1Var, j10, i11, i10, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (Function1) obj3);
                    }
                });
                o1.C(this.f11270a, p0VarI, g1Var.M7(), false, 4, null);
                Object objX = this.f11270a.X();
                androidx.compose.foundation.lazy.layout.i iVar = objX instanceof androidx.compose.foundation.lazy.layout.i ? (androidx.compose.foundation.lazy.layout.i) objX : null;
                if (iVar != null) {
                    h0.e(iVar, p0VarI.i(), c0081a);
                }
                return p0VarI;
            } catch (Throwable th) {
                aVar.z(mVarG, mVarM, function1L);
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:185:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 6759, key = 924924659, startOffset = 2643)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(@qd.l final androidx.compose.ui.g0 g0Var, @qd.l final o1 o1Var, @qd.l final g8 g8Var, final boolean z10, final boolean z11, @qd.l final y2 y2Var, final boolean z12, @qd.m final f5 f5Var, int i10, @qd.m e.b bVar, @qd.m t.n nVar, @qd.m e.c cVar, @qd.m t.e eVar, @qd.l final Function1<? super b1, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
        int i14;
        g8 g8Var2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        final e.b bVar2;
        final t.n nVar2;
        final t.e eVar2;
        final int i21;
        final e.c cVar2;
        o7 o7VarC0;
        e.b bVar3;
        t.n nVar3;
        int i22;
        e.c cVar3;
        t.e eVar3;
        Object objR0;
        androidx.compose.ui.g0 g0VarB;
        int i23;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(924924659);
        if ((i11 & 6) == 0) {
            i14 = (h0VarA0.M(g0Var) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= h0VarA0.M(o1Var) ? 32 : 16;
        }
        if ((i11 & i5.R0) == 0) {
            g8Var2 = g8Var;
            i14 |= h0VarA0.M(g8Var2) ? 256 : 128;
        } else {
            g8Var2 = g8Var;
        }
        if ((i11 & 3072) == 0) {
            i14 |= h0VarA0.P(z10) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i14 |= h0VarA0.P(z11) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i14 |= h0VarA0.M(y2Var) ? 131072 : 65536;
        }
        if ((i11 & 1572864) == 0) {
            i14 |= h0VarA0.P(z12) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i14 |= h0VarA0.M(f5Var) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            if ((i13 & 256) == 0) {
                i15 = i10;
                if (h0VarA0.T(i15)) {
                    i23 = 67108864;
                }
                i14 |= i23;
            } else {
                i15 = i10;
            }
            i23 = androidx.compose.runtime.composer.linkbuffer.f.f30044c;
            i14 |= i23;
        } else {
            i15 = i10;
        }
        int i24 = i13 & 512;
        if (i24 != 0) {
            i14 |= 805306368;
        } else if ((i11 & 805306368) == 0) {
            i14 |= h0VarA0.M(bVar) ? 536870912 : 268435456;
        }
        int i25 = i13 & 1024;
        if (i25 != 0) {
            i17 = i12 | 6;
            i16 = i25;
        } else if ((i12 & 6) == 0) {
            i16 = i25;
            i17 = i12 | (h0VarA0.M(nVar) ? 4 : 2);
        } else {
            i16 = i25;
            i17 = i12;
        }
        int i26 = i13 & 2048;
        if (i26 != 0) {
            i17 |= 48;
            i18 = i26;
        } else if ((i12 & 48) == 0) {
            i18 = i26;
            i17 |= h0VarA0.M(cVar) ? 32 : 16;
        } else {
            i18 = i26;
        }
        int i27 = i17;
        int i28 = i13 & 4096;
        if (i28 == 0) {
            i19 = i27;
            if ((i12 & i5.R0) == 0) {
                i19 |= h0VarA0.M(eVar) ? 256 : 128;
            }
            if ((i12 & 3072) == 0) {
                i19 |= h0VarA0.t0(function1) ? 2048 : 1024;
            }
            i20 = i19;
            int i29 = 0;
            if (h0VarA0.r((i14 & 306783379) == 306783378 || (i20 & 1171) != 1170, i14 & 1)) {
                h0VarA0.E();
                bVar2 = bVar;
                nVar2 = nVar;
                eVar2 = eVar;
                i21 = i15;
                cVar2 = cVar;
            } else {
                h0VarA0.u0();
                if ((i11 & 1) == 0 || h0VarA0.H()) {
                    if ((i13 & 256) != 0) {
                        u1.a(h0VarA0, 0);
                        i14 &= -234881025;
                    } else {
                        i29 = i15;
                    }
                    bVar3 = i24 != 0 ? null : bVar;
                    nVar3 = i16 != 0 ? null : nVar;
                    i22 = i14;
                    cVar3 = i18 != 0 ? null : cVar;
                    if (i28 != 0) {
                        eVar3 = null;
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(924924659, i22, i20, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:85)");
                    }
                    int i30 = (i22 >> 3) & 14;
                    Function0 function0C = e0.c(o1Var, function1, h0VarA0, i30 | ((i20 >> 6) & org.objectweb.asm.w.Y1));
                    int i31 = i22 >> 9;
                    b2 b2VarA = f1.a(o1Var, z11, h0VarA0, i30 | (i31 & org.objectweb.asm.w.Y1));
                    objR0 = h0VarA0.r0();
                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                        h0VarA0.h0(objR0);
                    }
                    kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
                    f3 f3Var = (f3) h0VarA0.f0(androidx.compose.ui.platform.o1.r());
                    n3 n3VarA = ((Boolean) h0VarA0.f0(androidx.compose.ui.platform.o1.A())).booleanValue() ? null : n3.f11578a.a();
                    int i32 = (65520 & i22) | (i31 & org.objectweb.asm.w.f117652d) | (i31 & 3670016);
                    int i33 = i20 << 18;
                    int i34 = i32 | (i33 & 29360128) | (i33 & 234881024) | ((i20 << 27) & androidx.media3.common.z.J);
                    int i35 = i22;
                    androidx.compose.foundation.lazy.layout.f1 f1VarF = f(function0C, o1Var, g8Var2, z10, z11, i29, bVar3, cVar3, eVar3, nVar3, r0Var, f3Var, n3VarA, h0VarA0, i34, 0);
                    int i36 = i29;
                    e.b bVar4 = bVar3;
                    e.c cVar4 = cVar3;
                    t.e eVar4 = eVar3;
                    t.n nVar4 = nVar3;
                    u3 u3Var = !z11 ? u3.Vertical : u3.Horizontal;
                    if (z12) {
                        h0VarA0.N(-2076718545);
                        h0VarA0.J();
                        g0VarB = androidx.compose.ui.g0.O;
                    } else {
                        h0VarA0.N(-2077147368);
                        g0VarB = androidx.compose.foundation.lazy.layout.w.b(androidx.compose.ui.g0.O, m.a(o1Var, i36, h0VarA0, i30 | ((i35 >> 21) & org.objectweb.asm.w.Y1)), o1Var.G(), z10, u3Var);
                        h0VarA0.J();
                    }
                    androidx.compose.foundation.lazy.layout.e1.g(function0C, o6.c(c2.c(g0Var.w3(o1Var.a0()).w3(o1Var.F()), function0C, b2VarA, u3Var, z12, z10, h0VarA0, ((i35 >> 6) & 57344) | ((i35 << 6) & org.objectweb.asm.w.f117652d)).w3(g0VarB).w3(o1Var.N().j()), o1Var, u3Var, f5Var, z12, z10, y2Var, o1Var.M(), null, 128, null), o1Var.V(), f1VarF, h0VarA0, 0, 0);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    i21 = i36;
                    bVar2 = bVar4;
                    cVar2 = cVar4;
                    eVar2 = eVar4;
                    nVar2 = nVar4;
                } else {
                    h0VarA0.E();
                    if ((i13 & 256) != 0) {
                        i14 &= -234881025;
                    }
                    bVar3 = bVar;
                    nVar3 = nVar;
                    cVar3 = cVar;
                    i22 = i14;
                    i29 = i15;
                }
                eVar3 = eVar;
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                int i302 = (i22 >> 3) & 14;
                Function0 function0C2 = e0.c(o1Var, function1, h0VarA0, i302 | ((i20 >> 6) & org.objectweb.asm.w.Y1));
                int i312 = i22 >> 9;
                b2 b2VarA2 = f1.a(o1Var, z11, h0VarA0, i302 | (i312 & org.objectweb.asm.w.Y1));
                objR0 = h0VarA0.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                }
                kotlinx.coroutines.r0 r0Var2 = (kotlinx.coroutines.r0) objR0;
                f3 f3Var2 = (f3) h0VarA0.f0(androidx.compose.ui.platform.o1.r());
                if (((Boolean) h0VarA0.f0(androidx.compose.ui.platform.o1.A())).booleanValue()) {
                }
                int i322 = (65520 & i22) | (i312 & org.objectweb.asm.w.f117652d) | (i312 & 3670016);
                int i332 = i20 << 18;
                int i342 = i322 | (i332 & 29360128) | (i332 & 234881024) | ((i20 << 27) & androidx.media3.common.z.J);
                int i352 = i22;
                androidx.compose.foundation.lazy.layout.f1 f1VarF2 = f(function0C2, o1Var, g8Var2, z10, z11, i29, bVar3, cVar3, eVar3, nVar3, r0Var2, f3Var2, n3VarA, h0VarA0, i342, 0);
                int i362 = i29;
                e.b bVar42 = bVar3;
                e.c cVar42 = cVar3;
                t.e eVar42 = eVar3;
                t.n nVar42 = nVar3;
                u3 u3Var2 = !z11 ? u3.Vertical : u3.Horizontal;
                if (z12) {
                }
                androidx.compose.foundation.lazy.layout.e1.g(function0C2, o6.c(c2.c(g0Var.w3(o1Var.a0()).w3(o1Var.F()), function0C2, b2VarA2, u3Var2, z12, z10, h0VarA0, ((i352 >> 6) & 57344) | ((i352 << 6) & org.objectweb.asm.w.f117652d)).w3(g0VarB).w3(o1Var.N().j()), o1Var, u3Var2, f5Var, z12, z10, y2Var, o1Var.M(), null, 128, null), o1Var.V(), f1VarF2, h0VarA0, 0, 0);
                if (androidx.compose.runtime.j0.G()) {
                }
                i21 = i362;
                bVar2 = bVar42;
                cVar2 = cVar42;
                eVar2 = eVar42;
                nVar2 = nVar42;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.f0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return h0.c(g0Var, o1Var, g8Var, z10, z11, y2Var, z12, f5Var, i21, bVar2, nVar2, cVar2, eVar2, function1, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i19 = i27 | i5.R0;
        if ((i12 & 3072) == 0) {
        }
        i20 = i19;
        int i292 = 0;
        if (h0VarA0.r((i14 & 306783379) == 306783378 || (i20 & 1171) != 1170, i14 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(androidx.compose.ui.g0 g0Var, o1 o1Var, g8 g8Var, boolean z10, boolean z11, y2 y2Var, boolean z12, f5 f5Var, int i10, e.b bVar, t.n nVar, e.c cVar, t.e eVar, Function1 function1, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        b(g0Var, o1Var, g8Var, z10, z11, y2Var, z12, f5Var, i10, bVar, nVar, cVar, eVar, function1, h0Var, n6.a(i11 | 1), n6.a(i12), i13);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(androidx.compose.foundation.lazy.layout.i iVar, List<q0> list, s0 s0Var) {
        Trace.beginSection("compose:lazy:cache_window:keepAroundItems");
        try {
            if (iVar.u() && !list.isEmpty()) {
                int index = ((q0) CollectionsKt.G2(list)).getIndex();
                int index2 = ((q0) CollectionsKt.u3(list)).getIndex();
                for (int iT = iVar.t(); iT < index; iT++) {
                    s0Var.j(iT);
                }
                int i10 = index2 + 1;
                int iS = iVar.s();
                if (i10 <= iS) {
                    while (true) {
                        s0Var.j(i10);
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

    /* JADX WARN: Removed duplicated region for block: B:101:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074 A[PHI: r4
      0x0074: PHI (r4v17 boolean) = (r4v15 boolean), (r4v18 boolean) binds: [B:36:0x0072, B:32:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00aa A[PHI: r9
      0x00aa: PHI (r9v17 androidx.compose.ui.e$b) = (r9v14 androidx.compose.ui.e$b), (r9v18 androidx.compose.ui.e$b) binds: [B:54:0x00a8, B:50:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c6 A[PHI: r12
      0x00c6: PHI (r12v13 androidx.compose.ui.e$c) = (r12v10 androidx.compose.ui.e$c), (r12v14 androidx.compose.ui.e$c) binds: [B:64:0x00c4, B:60:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e2 A[PHI: r13
      0x00e2: PHI (r13v13 androidx.compose.foundation.layout.t$e) = (r13v10 androidx.compose.foundation.layout.t$e), (r13v14 androidx.compose.foundation.layout.t$e) binds: [B:74:0x00e0, B:70:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fe A[PHI: r5
      0x00fe: PHI (r5v9 androidx.compose.foundation.layout.t$n) = (r5v7 androidx.compose.foundation.layout.t$n), (r5v10 androidx.compose.foundation.layout.t$n) binds: [B:84:0x00fc, B:80:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011e A[PHI: r6
      0x011e: PHI (r6v7 androidx.compose.foundation.lazy.layout.n3) = (r6v5 androidx.compose.foundation.lazy.layout.n3), (r6v8 androidx.compose.foundation.lazy.layout.n3) binds: [B:94:0x011c, B:90:0x0115] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012b  */
    @androidx.compose.runtime.internal.k0(endOffset = 17868, key = 406165748, startOffset = 6808)
    @w2
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final androidx.compose.foundation.lazy.layout.f1 f(Function0<? extends y> function0, o1 o1Var, g8 g8Var, boolean z10, boolean z11, int i10, e.b bVar, e.c cVar, t.e eVar, t.n nVar, kotlinx.coroutines.r0 r0Var, f3 f3Var, n3 n3Var, androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        boolean z12;
        boolean z13;
        e.b bVar2;
        boolean z14;
        e.c cVar2;
        boolean z15;
        t.e eVar2;
        boolean z16;
        t.n nVar2;
        boolean z17;
        n3 n3Var2;
        boolean z18;
        boolean z19;
        Object objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(406165748, i11, i12, "androidx.compose.foundation.lazy.rememberLazyListMeasurePolicy (LazyList.kt:187)");
        }
        boolean z20 = ((((i11 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(o1Var)) || (i11 & 48) == 32) | ((((i11 & 896) ^ i5.R0) > 256 && h0Var.M(g8Var)) || (i11 & i5.R0) == 256) | ((((i11 & 7168) ^ 3072) > 2048 && h0Var.P(z10)) || (i11 & 3072) == 2048);
        if (((57344 & i11) ^ 24576) > 16384) {
            z12 = z11;
            if (h0Var.P(z12)) {
                z13 = true;
            }
            boolean z21 = z20 | z13 | ((((458752 & i11) ^ n.c.f61245m) <= 131072 && h0Var.T(i10)) || (i11 & n.c.f61245m) == 131072);
            if (((3670016 & i11) ^ 1572864) <= 1048576) {
                bVar2 = bVar;
                if (h0Var.M(bVar2)) {
                    z14 = true;
                }
                boolean z22 = z21 | z14;
                if (((29360128 & i11) ^ 12582912) > 8388608) {
                    cVar2 = cVar;
                    if (h0Var.M(cVar2)) {
                        z15 = true;
                    }
                    boolean z23 = z22 | z15;
                    if (((234881024 & i11) ^ 100663296) <= 67108864) {
                        eVar2 = eVar;
                        if (h0Var.M(eVar2)) {
                            z16 = true;
                        }
                        boolean z24 = z23 | z16;
                        if (((1879048192 & i11) ^ 805306368) > 536870912) {
                            nVar2 = nVar;
                            if (h0Var.M(nVar2)) {
                                z17 = true;
                            }
                            boolean zM = z17 | z24 | h0Var.M(f3Var);
                            if (((i12 & 896) ^ i5.R0) <= 256) {
                                n3Var2 = n3Var;
                                if (h0Var.M(n3Var2)) {
                                    z18 = true;
                                }
                                z19 = zM | z18;
                                objR0 = h0Var.r0();
                                if (z19 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    a aVar = new a(o1Var, z12, g8Var, z10, function0, nVar2, eVar2, i10, r0Var, f3Var, n3Var2, bVar2, cVar2);
                                    h0Var.h0(aVar);
                                    objR0 = aVar;
                                }
                                androidx.compose.foundation.lazy.layout.f1 f1Var = (androidx.compose.foundation.lazy.layout.f1) objR0;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                return f1Var;
                            }
                            n3Var2 = n3Var;
                            if ((i12 & i5.R0) == 256) {
                                z18 = false;
                            }
                            z19 = zM | z18;
                            objR0 = h0Var.r0();
                            if (z19) {
                                a aVar2 = new a(o1Var, z12, g8Var, z10, function0, nVar2, eVar2, i10, r0Var, f3Var, n3Var2, bVar2, cVar2);
                                h0Var.h0(aVar2);
                                objR0 = aVar2;
                            }
                            androidx.compose.foundation.lazy.layout.f1 f1Var2 = (androidx.compose.foundation.lazy.layout.f1) objR0;
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            return f1Var2;
                        }
                        nVar2 = nVar;
                        if ((i11 & 805306368) != 536870912) {
                            z17 = false;
                        }
                        boolean zM2 = z17 | z24 | h0Var.M(f3Var);
                        if (((i12 & 896) ^ i5.R0) <= 256) {
                        }
                        if ((i12 & i5.R0) == 256) {
                        }
                        z19 = zM2 | z18;
                        objR0 = h0Var.r0();
                        if (z19) {
                        }
                        androidx.compose.foundation.lazy.layout.f1 f1Var22 = (androidx.compose.foundation.lazy.layout.f1) objR0;
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        return f1Var22;
                    }
                    eVar2 = eVar;
                    if ((100663296 & i11) == 67108864) {
                        z16 = false;
                    }
                    boolean z242 = z23 | z16;
                    if (((1879048192 & i11) ^ 805306368) > 536870912) {
                    }
                    if ((i11 & 805306368) != 536870912) {
                    }
                    boolean zM22 = z17 | z242 | h0Var.M(f3Var);
                    if (((i12 & 896) ^ i5.R0) <= 256) {
                    }
                    if ((i12 & i5.R0) == 256) {
                    }
                    z19 = zM22 | z18;
                    objR0 = h0Var.r0();
                    if (z19) {
                    }
                    androidx.compose.foundation.lazy.layout.f1 f1Var222 = (androidx.compose.foundation.lazy.layout.f1) objR0;
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    return f1Var222;
                }
                cVar2 = cVar;
                if ((12582912 & i11) != 8388608) {
                    z15 = false;
                }
                boolean z232 = z22 | z15;
                if (((234881024 & i11) ^ 100663296) <= 67108864) {
                }
                if ((100663296 & i11) == 67108864) {
                }
                boolean z2422 = z232 | z16;
                if (((1879048192 & i11) ^ 805306368) > 536870912) {
                }
                if ((i11 & 805306368) != 536870912) {
                }
                boolean zM222 = z17 | z2422 | h0Var.M(f3Var);
                if (((i12 & 896) ^ i5.R0) <= 256) {
                }
                if ((i12 & i5.R0) == 256) {
                }
                z19 = zM222 | z18;
                objR0 = h0Var.r0();
                if (z19) {
                }
                androidx.compose.foundation.lazy.layout.f1 f1Var2222 = (androidx.compose.foundation.lazy.layout.f1) objR0;
                if (androidx.compose.runtime.j0.G()) {
                }
                return f1Var2222;
            }
            bVar2 = bVar;
            if ((1572864 & i11) == 1048576) {
                z14 = false;
            }
            boolean z222 = z21 | z14;
            if (((29360128 & i11) ^ 12582912) > 8388608) {
            }
            if ((12582912 & i11) != 8388608) {
            }
            boolean z2322 = z222 | z15;
            if (((234881024 & i11) ^ 100663296) <= 67108864) {
            }
            if ((100663296 & i11) == 67108864) {
            }
            boolean z24222 = z2322 | z16;
            if (((1879048192 & i11) ^ 805306368) > 536870912) {
            }
            if ((i11 & 805306368) != 536870912) {
            }
            boolean zM2222 = z17 | z24222 | h0Var.M(f3Var);
            if (((i12 & 896) ^ i5.R0) <= 256) {
            }
            if ((i12 & i5.R0) == 256) {
            }
            z19 = zM2222 | z18;
            objR0 = h0Var.r0();
            if (z19) {
            }
            androidx.compose.foundation.lazy.layout.f1 f1Var22222 = (androidx.compose.foundation.lazy.layout.f1) objR0;
            if (androidx.compose.runtime.j0.G()) {
            }
            return f1Var22222;
        }
        z12 = z11;
        if ((i11 & 24576) != 16384) {
            z13 = false;
        }
        boolean z212 = z20 | z13 | ((((458752 & i11) ^ n.c.f61245m) <= 131072 && h0Var.T(i10)) || (i11 & n.c.f61245m) == 131072);
        if (((3670016 & i11) ^ 1572864) <= 1048576) {
        }
        if ((1572864 & i11) == 1048576) {
        }
        boolean z2222 = z212 | z14;
        if (((29360128 & i11) ^ 12582912) > 8388608) {
        }
        if ((12582912 & i11) != 8388608) {
        }
        boolean z23222 = z2222 | z15;
        if (((234881024 & i11) ^ 100663296) <= 67108864) {
        }
        if ((100663296 & i11) == 67108864) {
        }
        boolean z242222 = z23222 | z16;
        if (((1879048192 & i11) ^ 805306368) > 536870912) {
        }
        if ((i11 & 805306368) != 536870912) {
        }
        boolean zM22222 = z17 | z242222 | h0Var.M(f3Var);
        if (((i12 & 896) ^ i5.R0) <= 256) {
        }
        if ((i12 & i5.R0) == 256) {
        }
        z19 = zM22222 | z18;
        objR0 = h0Var.r0();
        if (z19) {
        }
        androidx.compose.foundation.lazy.layout.f1 f1Var222222 = (androidx.compose.foundation.lazy.layout.f1) objR0;
        if (androidx.compose.runtime.j0.G()) {
        }
        return f1Var222222;
    }
}