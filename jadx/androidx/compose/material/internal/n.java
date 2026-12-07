package androidx.compose.material.internal;

import android.view.View;
import androidx.compose.material.sb;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.g6;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.z;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.r1;
import androidx.compose.runtime.s1;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y;
import androidx.compose.runtime.y0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z0;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.e1;
import androidx.compose.ui.layout.f1;
import androidx.compose.ui.layout.g1;
import androidx.compose.ui.layout.h1;
import androidx.compose.ui.layout.h2;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.layout.x1;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.o1;
import androidx.compose.ui.semantics.h0;
import androidx.compose.ui.semantics.k0;
import androidx.compose.ui.unit.x;
import androidx.media3.exoplayer.i5;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: ExposedDropdownMenuPopup.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a<\u0010\u0007\u001a\u00020\u00012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\u000b\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\u0013\b\b\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0005H\u0083\b¢\u0006\u0004\b\u000b\u0010\f\" \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015²\u0006\u0017\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00058\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/window/v;", "popupPositionProvider", "Landroidx/compose/runtime/q;", "content", "k", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/g0;", "modifier", "w", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/runtime/g6;", "", "a", "Landroidx/compose/runtime/g6;", "x", "()Landroidx/compose/runtime/g6;", "LocalPopupTestTag", "currentContent", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExposedDropdownMenuPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenuPopup.android.kt\nandroidx/compose/material/internal/ExposedDropdownMenuPopup_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 11 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,460:1\n175#1,2:585\n201#1:623\n75#2:461\n75#2:462\n75#2:463\n75#2:464\n1047#3,6:465\n1047#3,6:471\n1047#3,6:477\n1047#3,6:483\n1047#3,6:489\n1047#3,6:495\n1047#3,6:501\n1047#3,6:537\n1047#3,6:573\n1047#3,6:579\n1047#3,6:587\n79#4,6:507\n86#4,3:522\n89#4,2:531\n93#4:536\n79#4,6:543\n86#4,3:558\n89#4,2:567\n93#4:572\n79#4,6:593\n86#4,3:608\n89#4,2:617\n93#4:622\n347#5,9:513\n356#5,3:533\n347#5,9:549\n356#5,3:569\n347#5,9:599\n356#5,3:619\n4206#6,6:525\n4206#6,6:561\n4206#6,6:611\n68#7,5:624\n68#7,5:629\n65#8:634\n69#8:637\n60#9:635\n70#9:638\n80#9:640\n22#10:636\n32#11:639\n85#12:641\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenuPopup.android.kt\nandroidx/compose/material/internal/ExposedDropdownMenuPopup_androidKt\n*L\n100#1:585,2\n100#1:623\n82#1:461\n83#1:462\n84#1:463\n85#1:464\n88#1:465,6\n89#1:471,6\n115#1:477,6\n129#1:483,6\n137#1:489,6\n149#1:495,6\n160#1:501,6\n176#1:537,6\n101#1:573,6\n103#1:579,6\n100#1:587,6\n146#1:507,6\n146#1:522,3\n146#1:531,2\n146#1:536\n176#1:543,6\n176#1:558,3\n176#1:567,2\n176#1:572\n100#1:593,6\n100#1:608,3\n100#1:617,2\n100#1:622\n146#1:513,9\n146#1:533,3\n176#1:549,9\n176#1:569,3\n100#1:599,9\n100#1:619,3\n146#1:525,6\n176#1:561,6\n100#1:611,6\n122#1:624,5\n140#1:629,5\n154#1:634\n154#1:637\n154#1:635\n154#1:638\n154#1:640\n154#1:636\n154#1:639\n87#1:641\n*E\n"})
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final g6<String> f17686a = y0.l(null, new l(), 1, null);

    /* JADX INFO: compiled from: ExposedDropdownMenuPopup.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v f17687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x f17688b;

        a(v vVar, x xVar) {
            this.f17687a = vVar;
            this.f17688b = xVar;
        }

        public static Unit f(t2.a aVar) {
            return Unit.f107790a;
        }

        private static final Unit g(t2.a aVar) {
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final g1 a(h1 h1Var, List<? extends e1> list, long j10) {
            this.f17687a.b0(this.f17688b);
            return h1.h8(h1Var, 0, 0, null, new m(), 4, null);
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 ExposedDropdownMenuPopup.android.kt\nandroidx/compose/material/internal/ExposedDropdownMenuPopup_androidKt\n*L\n1#1,629:1\n123#2,4:630\n*E\n"})
    public static final class b implements r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v f17689a;

        public b(v vVar) {
            this.f17689a = vVar;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f17689a.l();
            this.f17689a.P();
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 ExposedDropdownMenuPopup.android.kt\nandroidx/compose/material/internal/ExposedDropdownMenuPopup_androidKt\n*L\n1#1,629:1\n140#2:630\n*E\n"})
    public static final class c implements r1 {
        @Override // androidx.compose.runtime.r1
        public void dispose() {
        }
    }

    /* JADX INFO: compiled from: ExposedDropdownMenuPopup.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nExposedDropdownMenuPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenuPopup.android.kt\nandroidx/compose/material/internal/ExposedDropdownMenuPopup_androidKt$SimpleStack$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,460:1\n150#2,3:461\n34#2,6:464\n153#2:470\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenuPopup.android.kt\nandroidx/compose/material/internal/ExposedDropdownMenuPopup_androidKt$SimpleStack$1$1\n*L\n184#1:461,3\n184#1:464,6\n184#1:470\n*E\n"})
    public static final class d implements f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f17690a = new d();

        /* JADX INFO: compiled from: ExposedDropdownMenuPopup.android.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Function1<t2.a, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f17691a = new a();

            public final void d(t2.a aVar) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: ExposedDropdownMenuPopup.android.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class b implements Function1<t2.a, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ t2 f17692a;

            public b(t2 t2Var) {
                this.f17692a = t2Var;
            }

            public final void d(t2.a aVar) {
                t2.a.e0(aVar, this.f17692a, 0, 0, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
                d(aVar);
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: ExposedDropdownMenuPopup.android.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class c implements Function1<t2.a, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List<t2> f17693a;

            /* JADX WARN: Multi-variable type inference failed */
            public c(List<? extends t2> list) {
                this.f17693a = list;
            }

            public final void d(t2.a aVar) {
                int iL = CollectionsKt.L(this.f17693a);
                if (iL < 0) {
                    return;
                }
                int i10 = 0;
                while (true) {
                    t2.a aVar2 = aVar;
                    t2.a.e0(aVar2, this.f17693a.get(i10), 0, 0, 0.0f, 4, null);
                    if (i10 == iL) {
                        return;
                    }
                    i10++;
                    aVar = aVar2;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
                d(aVar);
                return Unit.f107790a;
            }
        }

        @Override // androidx.compose.ui.layout.f1
        public final g1 a(h1 h1Var, List<? extends e1> list, long j10) {
            int i10;
            int i11;
            int size = list.size();
            if (size == 0) {
                return h1.h8(h1Var, 0, 0, null, a.f17691a, 4, null);
            }
            int i12 = 0;
            if (size == 1) {
                t2 t2VarZ0 = list.get(0).Z0(j10);
                return h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new b(t2VarZ0), 4, null);
            }
            ArrayList arrayList = new ArrayList(list.size());
            int size2 = list.size();
            int iA = 0;
            while (iA < size2) {
                iA = androidx.compose.foundation.lazy.layout.h1.a(list.get(iA), j10, arrayList, iA, 1);
            }
            int iL = CollectionsKt.L(arrayList);
            if (iL >= 0) {
                int iMax = 0;
                int iMax2 = 0;
                while (true) {
                    t2 t2Var = (t2) arrayList.get(i12);
                    iMax = Math.max(iMax, t2Var.w1());
                    iMax2 = Math.max(iMax2, t2Var.t1());
                    if (i12 == iL) {
                        break;
                    }
                    i12++;
                }
                i10 = iMax;
                i11 = iMax2;
            } else {
                i10 = 0;
                i11 = 0;
            }
            return h1.h8(h1Var, i10, i11, null, new c(arrayList), 4, null);
        }
    }

    public static /* synthetic */ String a() {
        return "DEFAULT_TEST_TAG";
    }

    public static UUID b() {
        return UUID.randomUUID();
    }

    public static Unit c(v vVar, Function0 function0, String str, x xVar) {
        vVar.i0(function0, str, xVar);
        return Unit.f107790a;
    }

    public static Unit e(k0 k0Var) {
        h0.q1(k0Var);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 6251, key = 1705178815, startOffset = 3140)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void k(@qd.m Function0<Unit> function0, @qd.l androidx.compose.ui.window.v vVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0<Unit> function02;
        int i12;
        final Function0<Unit> function03;
        final String str;
        final x xVar;
        final androidx.compose.ui.window.v vVar2 = vVar;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1705178815);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            function02 = function0;
        } else if ((i10 & 6) == 0) {
            function02 = function0;
            i12 = (h0VarA0.t0(function02) ? 4 : 2) | i10;
        } else {
            function02 = function0;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(vVar2) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        int i14 = i12;
        if (h0VarA0.r((i14 & org.objectweb.asm.w.H2) != 146, i14 & 1)) {
            function03 = i13 != 0 ? null : function02;
            if (j0.G()) {
                j0.Q(1705178815, i14, -1, "androidx.compose.material.internal.ExposedDropdownMenuPopup (ExposedDropdownMenuPopup.android.kt:80)");
            }
            View view = (View) h0VarA0.f0(AndroidCompositionLocals_androidKt.i());
            androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(o1.m());
            String str2 = (String) h0VarA0.f0(f17686a);
            x xVar2 = (x) h0VarA0.f0(o1.u());
            m0 m0VarY = a0.y(h0VarA0, 0);
            final d9 d9VarW = t8.w(function2, h0VarA0, (i14 >> 6) & 14);
            Object[] objArr = new Object[0];
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = new androidx.compose.material.internal.c();
                h0VarA0.h0(objR0);
            }
            UUID uuid = (UUID) androidx.compose.runtime.saveable.j.m(objArr, (Function0) objR0, h0VarA0, 48);
            Object objR02 = h0VarA0.r0();
            if (objR02 == aVar.a()) {
                xVar = xVar2;
                final v vVar3 = new v(function03, str2, view, eVar, vVar, uuid);
                str = str2;
                vVar2 = vVar;
                vVar3.Y(m0VarY, new z(1879981140, true, new Function2() { // from class: androidx.compose.material.internal.d
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return n.n(vVar3, d9VarW, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                }));
                h0VarA0.h0(vVar3);
                objR02 = vVar3;
            } else {
                str = str2;
                xVar = xVar2;
            }
            final v vVar4 = (v) objR02;
            int i15 = i14 & 14;
            boolean zT0 = h0VarA0.t0(vVar4) | (i15 == 4) | h0VarA0.M(str) | h0VarA0.T(xVar.ordinal());
            Object objR03 = h0VarA0.r0();
            if (zT0 || objR03 == aVar.a()) {
                objR03 = new Function1() { // from class: androidx.compose.material.internal.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return n.q(vVar4, function03, str, xVar, (s1) obj);
                    }
                };
                h0VarA0.h0(objR03);
            }
            y1.d(vVar4, (Function1) objR03, h0VarA0, 0);
            boolean zT02 = h0VarA0.t0(vVar4) | (i15 == 4) | h0VarA0.M(str) | h0VarA0.T(xVar.ordinal());
            Object objR04 = h0VarA0.r0();
            if (zT02 || objR04 == aVar.a()) {
                objR04 = new Function0() { // from class: androidx.compose.material.internal.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return n.c(vVar4, function03, str, xVar);
                    }
                };
                h0VarA0.h0(objR04);
            }
            y1.m((Function0) objR04, h0VarA0, 0);
            boolean zT03 = h0VarA0.t0(vVar4) | ((i14 & org.objectweb.asm.w.Y1) == 32);
            Object objR05 = h0VarA0.r0();
            if (zT03 || objR05 == aVar.a()) {
                objR05 = new Function1() { // from class: androidx.compose.material.internal.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return n.s(vVar4, vVar2, (s1) obj);
                    }
                };
                h0VarA0.h0(objR05);
            }
            y1.d(vVar2, (Function1) objR05, h0VarA0, (i14 >> 3) & 14);
            g0.a aVar2 = g0.O;
            boolean zT04 = h0VarA0.t0(vVar4);
            Object objR06 = h0VarA0.r0();
            if (zT04 || objR06 == aVar.a()) {
                objR06 = new Function1() { // from class: androidx.compose.material.internal.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return n.t(vVar4, (androidx.compose.ui.layout.j0) obj);
                    }
                };
                h0VarA0.h0(objR06);
            }
            g0 g0VarA = x1.a(aVar2, (Function1) objR06);
            boolean zT05 = h0VarA0.t0(vVar4) | h0VarA0.T(xVar.ordinal());
            Object objR07 = h0VarA0.r0();
            if (zT05 || objR07 == aVar.a()) {
                objR07 = new a(vVar4, xVar);
                h0VarA0.h0(objR07);
            }
            f1 f1Var = (f1) objR07;
            int iJ = a0.j(h0VarA0, 0);
            z0 z0VarU = h0VarA0.u();
            g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarA);
            g.a aVar3 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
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
            Function2 function2A = androidx.compose.material.n.a(aVar3, h0VarA0, f1Var, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            q9.o(h0VarA0, g0VarN, aVar3.g());
            h0VarA0.y();
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0VarA0.E();
            function03 = function02;
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.internal.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return n.u(function03, vVar2, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Function2<androidx.compose.runtime.h0, Integer, Unit> l(d9<? extends Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>> d9Var) {
        return (Function2) d9Var.getValue();
    }

    private static final UUID m() {
        return UUID.randomUUID();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 4601, key = 1879981140, startOffset = 4033)
    @androidx.compose.runtime.q
    @y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit n(final v vVar, d9 d9Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (j0.G()) {
                j0.Q(1879981140, i10, -1, "androidx.compose.material.internal.ExposedDropdownMenuPopup.<anonymous>.<anonymous>.<anonymous> (ExposedDropdownMenuPopup.android.kt:99)");
            }
            g0.a aVar = g0.O;
            Object objR0 = h0Var.r0();
            h0.a aVar2 = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar2.a()) {
                objR0 = new j();
                h0Var.h0(objR0);
            }
            g0 g0VarF = androidx.compose.ui.semantics.y.f(aVar, false, (Function1) objR0, 1, null);
            boolean zT0 = h0Var.t0(vVar);
            Object objR02 = h0Var.r0();
            if (zT0 || objR02 == aVar2.a()) {
                objR02 = new Function1() { // from class: androidx.compose.material.internal.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return n.p(vVar, (androidx.compose.ui.unit.v) obj);
                    }
                };
                h0Var.h0(objR02);
            }
            g0 g0VarA = androidx.compose.ui.draw.a.a(h2.a(g0VarF, (Function1) objR02), vVar.R() ? 1.0f : 0.0f);
            Function2 function2 = (Function2) d9Var.getValue();
            Object objR03 = h0Var.r0();
            if (objR03 == aVar2.a()) {
                objR03 = d.f17690a;
                h0Var.h0(objR03);
            }
            f1 f1Var = (f1) objR03;
            int iJ = a0.j(h0Var, 0);
            z0 z0VarU = h0Var.u();
            g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarA);
            g.a aVar3 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
            if (h0Var.b0() == null) {
                a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar3, h0Var, f1Var, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            if (sb.a(function2, h0Var, androidx.compose.material.j.a(aVar3, h0Var, g0VarN, 0))) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    private static final Unit o(k0 k0Var) {
        androidx.compose.ui.semantics.h0.q1(k0Var);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(v vVar, androidx.compose.ui.unit.v vVar2) {
        vVar.c0(vVar2);
        vVar.j0();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r1 q(v vVar, Function0 function0, String str, x xVar, s1 s1Var) {
        vVar.f0();
        vVar.i0(function0, str, xVar);
        return new b(vVar);
    }

    private static final Unit r(v vVar, Function0 function0, String str, x xVar) {
        vVar.i0(function0, str, xVar);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r1 s(v vVar, androidx.compose.ui.window.v vVar2, s1 s1Var) {
        vVar.d0(vVar2);
        vVar.j0();
        return new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(v vVar, androidx.compose.ui.layout.j0 j0Var) {
        androidx.compose.ui.layout.j0 j0VarH0 = j0Var.h0();
        Intrinsics.m(j0VarH0);
        long jB = j0VarH0.b();
        long jI = androidx.compose.ui.layout.k0.i(j0VarH0);
        vVar.a0(androidx.compose.ui.unit.u.b((((long) MathKt.L0(Float.intBitsToFloat((int) (jI >> 32)))) << 32) | (4294967295L & ((long) MathKt.L0(Float.intBitsToFloat((int) (jI & 4294967295L))))), jB));
        vVar.j0();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(Function0 function0, androidx.compose.ui.window.v vVar, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        k(function0, vVar, function2, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final String v() {
        return "DEFAULT_TEST_TAG";
    }

    @androidx.compose.runtime.internal.k0(endOffset = 7738, key = -780896836, startOffset = 6709)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void w(g0 g0Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, int i10) {
        Object objR0 = h0Var.r0();
        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = d.f17690a;
            h0Var.h0(objR0);
        }
        f1 f1Var = (f1) objR0;
        int i11 = ((i10 << 3) & org.objectweb.asm.w.Y1) | ((i10 >> 3) & 14) | i5.R0;
        int iJ = a0.j(h0Var, 0);
        z0 z0VarU = h0Var.u();
        g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0Var);
        g.a aVar = androidx.compose.ui.node.g.S;
        Function0<androidx.compose.ui.node.g> function0B = aVar.b();
        int i12 = ((i11 << 6) & 896) | 6;
        if (h0Var.b0() == null) {
            a0.r();
            throw null;
        }
        h0Var.A();
        if (h0Var.Y()) {
            h0Var.z0(function0B);
        } else {
            h0Var.v();
        }
        Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1Var, h0Var, z0VarU);
        if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
            androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
        }
        q9.o(h0Var, g0VarN, aVar.g());
        function2.invoke(h0Var, Integer.valueOf((i12 >> 6) & 14));
        h0Var.y();
    }

    @qd.l
    public static final g6<String> x() {
        return f17686a;
    }
}