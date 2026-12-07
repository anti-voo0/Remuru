package androidx.compose.foundation.pager;

import android.os.Trace;
import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.layout.d8;
import androidx.compose.foundation.layout.g8;
import androidx.compose.foundation.pager.y0;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.ui.e;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PagerMeasurePolicy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u0087\u0001\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0000H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a)\u0010$\u001a\u00020#*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002¢\u0006\u0004\b$\u0010%\u001a\u001e\u0010(\u001a\u00020#2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0000H\u0082\b¢\u0006\u0004\b(\u0010)\"\u0014\u0010,\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lkotlin/Function0;", "Landroidx/compose/foundation/pager/q0;", "itemProviderLambda", "Landroidx/compose/foundation/pager/o1;", "state", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "", "reverseLayout", "Landroidx/compose/foundation/gestures/u3;", "orientation", "", "beyondViewportPageCount", "Landroidx/compose/ui/unit/i;", "pageSpacing", "Landroidx/compose/foundation/pager/q;", "pageSize", "Landroidx/compose/ui/e$b;", "horizontalAlignment", "Landroidx/compose/ui/e$c;", "verticalAlignment", "Landroidx/compose/foundation/gestures/snapping/o;", "snapPosition", "Lkotlinx/coroutines/r0;", "coroutineScope", "pageCount", "Landroidx/compose/foundation/lazy/layout/f1;", "d", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/gestures/u3;IFLandroidx/compose/foundation/pager/q;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/snapping/o;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/layout/f1;", "Landroidx/compose/foundation/lazy/layout/g1;", "Landroidx/compose/foundation/lazy/layout/i;", "cacheWindowLogic", "", "Landroidx/compose/foundation/pager/p;", "visiblePagesList", "", "c", "(Landroidx/compose/foundation/lazy/layout/g1;Landroidx/compose/foundation/lazy/layout/i;Ljava/util/List;)V", "", "generateMsg", "b", "(Lkotlin/jvm/functions/Function0;)V", "a", "Z", "DebugEnabled", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagerMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerMeasurePolicy.kt\nandroidx/compose/foundation/pager/PagerMeasurePolicyKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,272:1\n268#1,4:282\n268#1,4:286\n268#1,4:290\n268#1,4:294\n1047#2,6:273\n27#3,3:279\n31#3:298\n*S KotlinDebug\n*F\n+ 1 PagerMeasurePolicy.kt\nandroidx/compose/foundation/pager/PagerMeasurePolicyKt\n*L\n248#1:282,4\n249#1:286,4\n250#1:290,4\n251#1:294,4\n62#1:273,6\n242#1:279,3\n242#1:298\n*E\n"})
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f12646a = false;

    /* JADX INFO: compiled from: PagerMeasurePolicy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPagerMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerMeasurePolicy.kt\nandroidx/compose/foundation/pager/PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,272:1\n32#2:273\n32#2:275\n80#3:274\n80#3:276\n614#4,7:277\n*S KotlinDebug\n*F\n+ 1 PagerMeasurePolicy.kt\nandroidx/compose/foundation/pager/PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1\n*L\n130#1:273\n137#1:275\n130#1:274\n137#1:276\n170#1:277,7\n*E\n"})
    static final class a implements androidx.compose.foundation.lazy.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o1 f12647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u3 f12648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g8 f12649c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f12650d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f12651e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ q f12652f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function0<q0> f12653g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function0<Integer> f12654h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ e.c f12655i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ e.b f12656j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ int f12657k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.gestures.snapping.o f12658l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.r0 f12659m;

        a(o1 o1Var, u3 u3Var, g8 g8Var, boolean z10, float f10, q qVar, Function0<q0> function0, Function0<Integer> function02, e.c cVar, e.b bVar, int i10, androidx.compose.foundation.gestures.snapping.o oVar, kotlinx.coroutines.r0 r0Var) {
            this.f12647a = o1Var;
            this.f12648b = u3Var;
            this.f12649c = g8Var;
            this.f12650d = z10;
            this.f12651e = f10;
            this.f12652f = qVar;
            this.f12653g = function0;
            this.f12654h = function02;
            this.f12655i = cVar;
            this.f12656j = bVar;
            this.f12657k = i10;
            this.f12658l = oVar;
            this.f12659m = r0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final androidx.compose.ui.layout.g1 c(androidx.compose.foundation.lazy.layout.g1 g1Var, long j10, int i10, int i11, int i12, int i13, Function1 function1) {
            return g1Var.k9(androidx.compose.ui.unit.d.i(j10, i12 + i10), androidx.compose.ui.unit.d.h(j10, i13 + i11), MapsKt.z(), function1);
        }

        @Override // androidx.compose.foundation.lazy.layout.f1
        public final androidx.compose.ui.layout.g1 a(final androidx.compose.foundation.lazy.layout.g1 g1Var, final long j10) {
            long j11;
            long j12;
            this.f12647a.X().getValue();
            u3 u3Var = this.f12648b;
            u3 u3Var2 = u3.Vertical;
            boolean z10 = u3Var == u3Var2;
            androidx.compose.foundation.r1.a(j10, z10 ? u3Var2 : u3.Horizontal);
            int iF8 = z10 ? g1Var.f8(this.f12649c.b(g1Var.getLayoutDirection())) : g1Var.f8(d8.o(this.f12649c, g1Var.getLayoutDirection()));
            int iF82 = z10 ? g1Var.f8(this.f12649c.c(g1Var.getLayoutDirection())) : g1Var.f8(d8.n(this.f12649c, g1Var.getLayoutDirection()));
            int iF83 = g1Var.f8(this.f12649c.d());
            int iF84 = g1Var.f8(this.f12649c.a());
            final int i10 = iF83 + iF84;
            final int i11 = iF8 + iF82;
            int i12 = z10 ? i10 : i11;
            int i13 = (!z10 || this.f12650d) ? (z10 && this.f12650d) ? iF84 : (z10 || this.f12650d) ? iF82 : iF8 : iF83;
            int i14 = i12 - i13;
            long jQ = androidx.compose.ui.unit.d.q(j10, -i11, -i10);
            this.f12647a.J0(g1Var);
            int iF85 = g1Var.f8(this.f12651e);
            int iO = z10 ? androidx.compose.ui.unit.c.o(j10) - i10 : androidx.compose.ui.unit.c.p(j10) - i11;
            if (!this.f12650d || iO > 0) {
                j11 = 4294967295L;
                j12 = ((long) iF8) << 32;
            } else {
                if (!z10) {
                    iF8 += iO;
                }
                if (z10) {
                    iF83 += iO;
                }
                j12 = ((long) iF8) << 32;
                j11 = 4294967295L;
            }
            long j13 = j12 | (((long) iF83) & j11);
            int iA = this.f12652f.a(g1Var, iO, iF85);
            int i15 = iA < 0 ? 0 : iA;
            this.f12647a.O0(androidx.compose.ui.unit.d.b(0, this.f12648b == u3Var2 ? androidx.compose.ui.unit.c.p(jQ) : i15, 0, this.f12648b != u3Var2 ? androidx.compose.ui.unit.c.o(jQ) : i15, 5, null));
            q0 q0VarInvoke = this.f12653g.invoke();
            int i16 = iO + i13 + i14;
            m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
            o1 o1Var = this.f12647a;
            androidx.compose.foundation.gestures.snapping.o oVar = this.f12658l;
            androidx.compose.runtime.snapshots.m mVarG = aVar.g();
            Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
            androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
            try {
                int iW0 = o1Var.w0(q0VarInvoke, o1Var.L());
                int iR = k0.r(oVar, i16, i15, iF85, i13, i14, o1Var.L(), o1Var.M(), o1Var.d0());
                Unit unit = Unit.f107790a;
                aVar.z(mVarG, mVarM, function1L);
                z0 z0VarM = w0.m(g1Var, this.f12654h.invoke().intValue(), q0VarInvoke, iO, i13, i14, iF85, iW0, iR, jQ, this.f12648b, this.f12655i, this.f12656j, this.f12650d, j13, i15, this.f12657k, androidx.compose.foundation.lazy.layout.a0.a(q0VarInvoke, this.f12647a.h0(), this.f12647a.J()), this.f12658l, this.f12647a.i0(), this.f12659m, g1Var, new Function3() { // from class: androidx.compose.foundation.pager.x0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object r(Object obj, Object obj2, Object obj3) {
                        return y0.a.c(g1Var, j10, i11, i10, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (Function1) obj3);
                    }
                }, androidx.collection.r0.j());
                o1.A(this.f12647a, z0VarM, g1Var.M7(), false, 4, null);
                y0.c(g1Var, this.f12647a.K(), z0VarM.X());
                return z0VarM;
            } catch (Throwable th) {
                aVar.z(mVarG, mVarM, function1L);
                throw th;
            }
        }
    }

    private static final void b(Function0<String> function0) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(androidx.compose.foundation.lazy.layout.g1 g1Var, androidx.compose.foundation.lazy.layout.i iVar, List<? extends p> list) {
        Trace.beginSection("compose:pager:cache_window:keepAroundItems");
        try {
            if (iVar.u() && !list.isEmpty()) {
                int index = ((p) CollectionsKt.G2(list)).getIndex();
                int index2 = ((p) CollectionsKt.u3(list)).getIndex();
                for (int iT = iVar.t(); iT < index; iT++) {
                    g1Var.Na(iT);
                }
                int i10 = index2 + 1;
                int iS = iVar.s();
                if (i10 <= iS) {
                    while (true) {
                        g1Var.Na(i10);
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

    /* JADX WARN: Removed duplicated region for block: B:100:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0130 A[PHI: r3
      0x0130: PHI (r3v20 int) = (r3v18 int), (r3v21 int) binds: [B:102:0x012e, B:98:0x0128] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0090 A[PHI: r4
      0x0090: PHI (r4v23 androidx.compose.ui.e$b) = (r4v21 androidx.compose.ui.e$b), (r4v24 androidx.compose.ui.e$b) binds: [B:44:0x008e, B:40:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ac A[PHI: r9
      0x00ac: PHI (r9v13 androidx.compose.ui.e$c) = (r9v10 androidx.compose.ui.e$c), (r9v14 androidx.compose.ui.e$c) binds: [B:54:0x00aa, B:50:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c8 A[PHI: r12
      0x00c8: PHI (r12v11 float) = (r12v9 float), (r12v12 float) binds: [B:64:0x00c6, B:60:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e4 A[PHI: r13
      0x00e4: PHI (r13v11 androidx.compose.foundation.pager.q) = (r13v9 androidx.compose.foundation.pager.q), (r13v12 androidx.compose.foundation.pager.q) binds: [B:74:0x00e2, B:70:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fe A[PHI: r14
      0x00fe: PHI (r14v11 androidx.compose.foundation.gestures.snapping.o) = (r14v8 androidx.compose.foundation.gestures.snapping.o), (r14v12 androidx.compose.foundation.gestures.snapping.o) binds: [B:84:0x00fc, B:80:0x00f5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0122  */
    @androidx.compose.runtime.internal.k0(endOffset = 10329, key = -1294131537, startOffset = 2043)
    @qd.l
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final androidx.compose.foundation.lazy.layout.f1 d(@qd.l Function0<q0> function0, @qd.l o1 o1Var, @qd.l g8 g8Var, boolean z10, @qd.l u3 u3Var, int i10, float f10, @qd.l q qVar, @qd.m e.b bVar, @qd.m e.c cVar, @qd.l androidx.compose.foundation.gestures.snapping.o oVar, @qd.l kotlinx.coroutines.r0 r0Var, @qd.l Function0<Integer> function02, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        e.b bVar2;
        boolean z11;
        e.c cVar2;
        boolean z12;
        float f11;
        boolean z13;
        q qVar2;
        boolean z14;
        androidx.compose.foundation.gestures.snapping.o oVar2;
        boolean z15;
        int i13;
        boolean z16;
        boolean zM;
        Object objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1294131537, i11, i12, "androidx.compose.foundation.pager.rememberPagerMeasurePolicy (PagerMeasurePolicy.kt:61)");
        }
        boolean z17 = ((((i11 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(o1Var)) || (i11 & 48) == 32) | ((((i11 & 896) ^ i5.R0) > 256 && h0Var.M(g8Var)) || (i11 & i5.R0) == 256) | ((((i11 & 7168) ^ 3072) > 2048 && h0Var.P(z10)) || (i11 & 3072) == 2048) | ((((57344 & i11) ^ 24576) > 16384 && h0Var.T(u3Var.ordinal())) || (i11 & 24576) == 16384);
        if (((234881024 & i11) ^ 100663296) > 67108864) {
            bVar2 = bVar;
            if (h0Var.M(bVar2)) {
                z11 = true;
            }
            boolean z18 = z17 | z11;
            if (((1879048192 & i11) ^ 805306368) <= 536870912) {
                cVar2 = cVar;
                if (h0Var.M(cVar2)) {
                    z12 = true;
                }
                boolean z19 = z18 | z12;
                if (((3670016 & i11) ^ 1572864) > 1048576) {
                    f11 = f10;
                    if (h0Var.R(f11)) {
                        z13 = true;
                    }
                    boolean z20 = z19 | z13;
                    if (((29360128 & i11) ^ 12582912) <= 8388608) {
                        qVar2 = qVar;
                        if (h0Var.M(qVar2)) {
                            z14 = true;
                        }
                        boolean z21 = z20 | z14;
                        if (((i12 & 14) ^ 6) > 4) {
                            oVar2 = oVar;
                            if (h0Var.M(oVar2)) {
                                z15 = true;
                            }
                            boolean z22 = ((((i12 & 896) ^ i5.R0) <= 256 && h0Var.M(function02)) || (i12 & i5.R0) == 256) | z21 | z15;
                            if (((458752 & i11) ^ n.c.f61245m) <= 131072) {
                                i13 = i10;
                                if (h0Var.T(i13)) {
                                    z16 = true;
                                }
                                zM = z22 | z16 | h0Var.M(r0Var);
                                objR0 = h0Var.r0();
                                if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    a aVar = new a(o1Var, u3Var, g8Var, z10, f11, qVar2, function0, function02, cVar2, bVar2, i13, oVar2, r0Var);
                                    h0Var.h0(aVar);
                                    objR0 = aVar;
                                }
                                androidx.compose.foundation.lazy.layout.f1 f1Var = (androidx.compose.foundation.lazy.layout.f1) objR0;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                return f1Var;
                            }
                            i13 = i10;
                            if ((i11 & n.c.f61245m) == 131072) {
                                z16 = false;
                            }
                            zM = z22 | z16 | h0Var.M(r0Var);
                            objR0 = h0Var.r0();
                            if (zM) {
                                a aVar2 = new a(o1Var, u3Var, g8Var, z10, f11, qVar2, function0, function02, cVar2, bVar2, i13, oVar2, r0Var);
                                h0Var.h0(aVar2);
                                objR0 = aVar2;
                            }
                            androidx.compose.foundation.lazy.layout.f1 f1Var2 = (androidx.compose.foundation.lazy.layout.f1) objR0;
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            return f1Var2;
                        }
                        oVar2 = oVar;
                        if ((i12 & 6) != 4) {
                            z15 = false;
                        }
                        boolean z222 = ((((i12 & 896) ^ i5.R0) <= 256 && h0Var.M(function02)) || (i12 & i5.R0) == 256) | z21 | z15;
                        if (((458752 & i11) ^ n.c.f61245m) <= 131072) {
                        }
                        if ((i11 & n.c.f61245m) == 131072) {
                        }
                        zM = z222 | z16 | h0Var.M(r0Var);
                        objR0 = h0Var.r0();
                        if (zM) {
                        }
                        androidx.compose.foundation.lazy.layout.f1 f1Var22 = (androidx.compose.foundation.lazy.layout.f1) objR0;
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        return f1Var22;
                    }
                    qVar2 = qVar;
                    if ((12582912 & i11) == 8388608) {
                        z14 = false;
                    }
                    boolean z212 = z20 | z14;
                    if (((i12 & 14) ^ 6) > 4) {
                    }
                    if ((i12 & 6) != 4) {
                    }
                    boolean z2222 = ((((i12 & 896) ^ i5.R0) <= 256 && h0Var.M(function02)) || (i12 & i5.R0) == 256) | z212 | z15;
                    if (((458752 & i11) ^ n.c.f61245m) <= 131072) {
                    }
                    if ((i11 & n.c.f61245m) == 131072) {
                    }
                    zM = z2222 | z16 | h0Var.M(r0Var);
                    objR0 = h0Var.r0();
                    if (zM) {
                    }
                    androidx.compose.foundation.lazy.layout.f1 f1Var222 = (androidx.compose.foundation.lazy.layout.f1) objR0;
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    return f1Var222;
                }
                f11 = f10;
                if ((1572864 & i11) != 1048576) {
                    z13 = false;
                }
                boolean z202 = z19 | z13;
                if (((29360128 & i11) ^ 12582912) <= 8388608) {
                }
                if ((12582912 & i11) == 8388608) {
                }
                boolean z2122 = z202 | z14;
                if (((i12 & 14) ^ 6) > 4) {
                }
                if ((i12 & 6) != 4) {
                }
                boolean z22222 = ((((i12 & 896) ^ i5.R0) <= 256 && h0Var.M(function02)) || (i12 & i5.R0) == 256) | z2122 | z15;
                if (((458752 & i11) ^ n.c.f61245m) <= 131072) {
                }
                if ((i11 & n.c.f61245m) == 131072) {
                }
                zM = z22222 | z16 | h0Var.M(r0Var);
                objR0 = h0Var.r0();
                if (zM) {
                }
                androidx.compose.foundation.lazy.layout.f1 f1Var2222 = (androidx.compose.foundation.lazy.layout.f1) objR0;
                if (androidx.compose.runtime.j0.G()) {
                }
                return f1Var2222;
            }
            cVar2 = cVar;
            if ((805306368 & i11) == 536870912) {
                z12 = false;
            }
            boolean z192 = z18 | z12;
            if (((3670016 & i11) ^ 1572864) > 1048576) {
            }
            if ((1572864 & i11) != 1048576) {
            }
            boolean z2022 = z192 | z13;
            if (((29360128 & i11) ^ 12582912) <= 8388608) {
            }
            if ((12582912 & i11) == 8388608) {
            }
            boolean z21222 = z2022 | z14;
            if (((i12 & 14) ^ 6) > 4) {
            }
            if ((i12 & 6) != 4) {
            }
            boolean z222222 = ((((i12 & 896) ^ i5.R0) <= 256 && h0Var.M(function02)) || (i12 & i5.R0) == 256) | z21222 | z15;
            if (((458752 & i11) ^ n.c.f61245m) <= 131072) {
            }
            if ((i11 & n.c.f61245m) == 131072) {
            }
            zM = z222222 | z16 | h0Var.M(r0Var);
            objR0 = h0Var.r0();
            if (zM) {
            }
            androidx.compose.foundation.lazy.layout.f1 f1Var22222 = (androidx.compose.foundation.lazy.layout.f1) objR0;
            if (androidx.compose.runtime.j0.G()) {
            }
            return f1Var22222;
        }
        bVar2 = bVar;
        if ((100663296 & i11) != 67108864) {
            z11 = false;
        }
        boolean z182 = z17 | z11;
        if (((1879048192 & i11) ^ 805306368) <= 536870912) {
        }
        if ((805306368 & i11) == 536870912) {
        }
        boolean z1922 = z182 | z12;
        if (((3670016 & i11) ^ 1572864) > 1048576) {
        }
        if ((1572864 & i11) != 1048576) {
        }
        boolean z20222 = z1922 | z13;
        if (((29360128 & i11) ^ 12582912) <= 8388608) {
        }
        if ((12582912 & i11) == 8388608) {
        }
        boolean z212222 = z20222 | z14;
        if (((i12 & 14) ^ 6) > 4) {
        }
        if ((i12 & 6) != 4) {
        }
        boolean z2222222 = ((((i12 & 896) ^ i5.R0) <= 256 && h0Var.M(function02)) || (i12 & i5.R0) == 256) | z212222 | z15;
        if (((458752 & i11) ^ n.c.f61245m) <= 131072) {
        }
        if ((i11 & n.c.f61245m) == 131072) {
        }
        zM = z2222222 | z16 | h0Var.M(r0Var);
        objR0 = h0Var.r0();
        if (zM) {
        }
        androidx.compose.foundation.lazy.layout.f1 f1Var222222 = (androidx.compose.foundation.lazy.layout.f1) objR0;
        if (androidx.compose.runtime.j0.G()) {
        }
        return f1Var222222;
    }
}