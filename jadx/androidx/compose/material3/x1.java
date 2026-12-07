package androidx.compose.material3;

import androidx.compose.runtime.h0;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AppBarRow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aU\u0010\f\u001a\u00020\u00022\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010²\u0006\f\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/material3/q1;", "", "Landroidx/compose/runtime/q;", "overflowIndicator", "Landroidx/compose/ui/g0;", "modifier", "", "maxItemCount", "Landroidx/compose/material3/z1;", "Lkotlin/ExtensionFunctionType;", "content", "c", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/material3/a2;", "scope", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppBarRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBarRow.kt\nandroidx/compose/material3/AppBarRowKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,100:1\n1282#2,6:101\n1282#2,6:107\n1282#2,6:113\n1247#2,6:124\n165#3,5:119\n79#3,6:130\n86#3,3:145\n89#3,2:154\n93#3:159\n171#3:160\n347#4,9:136\n356#4,3:156\n4206#5,6:148\n85#6:161\n*S KotlinDebug\n*F\n+ 1 AppBarRow.kt\nandroidx/compose/material3/AppBarRowKt\n*L\n59#1:101,6\n62#1:107,6\n65#1:113,6\n69#1:124,6\n69#1:119,5\n69#1:130,6\n69#1:145,3\n69#1:154,2\n69#1:159\n69#1:160\n69#1:136,9\n69#1:156,3\n69#1:148,6\n59#1:161\n*E\n"})
public final class x1 {

    /* JADX INFO: compiled from: AppBarRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAppBarRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBarRow.kt\nandroidx/compose/material3/AppBarRowKt$AppBarRow$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,100:1\n34#2,6:101\n*S KotlinDebug\n*F\n+ 1 AppBarRow.kt\nandroidx/compose/material3/AppBarRowKt$AppBarRow$1\n*L\n72#1:101,6\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<a2> f28706a;

        a(androidx.compose.runtime.d9<a2> d9Var) {
            this.f28706a = d9Var;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(68955781, i10, -1, "androidx.compose.material3.AppBarRow.<anonymous> (AppBarRow.kt:71)");
            }
            List listD = this.f28706a.getValue().d();
            int size = listD.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((c0) listD.get(i11)).b(h0Var, 0);
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AppBarRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAppBarRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBarRow.kt\nandroidx/compose/material3/AppBarRowKt$AppBarRow$2\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,100:1\n70#2:101\n66#2,10:102\n77#2:148\n79#3,6:112\n86#3,3:127\n89#3,2:136\n93#3:147\n347#4,9:118\n356#4:138\n357#4,2:145\n4206#5,6:130\n1282#6,6:139\n*S KotlinDebug\n*F\n+ 1 AppBarRow.kt\nandroidx/compose/material3/AppBarRowKt$AppBarRow$2\n*L\n74#1:101\n74#1:102,10\n74#1:148\n74#1:112,6\n74#1:127,3\n74#1:136,2\n74#1:147\n74#1:118,9\n74#1:138\n74#1:145,2\n74#1:130,6\n78#1:139,6\n*E\n"})
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<q1, androidx.compose.runtime.h0, Integer, Unit> f28707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q1 f28708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r1 f28709c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<a2> f28710d;

        /* JADX INFO: compiled from: AppBarRow.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAppBarRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBarRow.kt\nandroidx/compose/material3/AppBarRowKt$AppBarRow$2$1$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,100:1\n34#2,6:101\n*S KotlinDebug\n*F\n+ 1 AppBarRow.kt\nandroidx/compose/material3/AppBarRowKt$AppBarRow$2$1$2\n*L\n85#1:101,6\n*E\n"})
        static final class a implements Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ r1 f28711a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.d9<a2> f28712b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ q1 f28713c;

            a(r1 r1Var, androidx.compose.runtime.d9<a2> d9Var, q1 q1Var) {
                this.f28711a = r1Var;
                this.f28712b = d9Var;
                this.f28713c = q1Var;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.foundation.layout.s0 s0Var, androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 17) != 16, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1786124721, i10, -1, "androidx.compose.material3.AppBarRow.<anonymous>.<anonymous>.<anonymous> (AppBarRow.kt:79)");
                }
                List listSubList = this.f28712b.getValue().d().subList(this.f28711a.d(), this.f28711a.a());
                q1 q1Var = this.f28713c;
                int size = listSubList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((c0) listSubList.get(i11)).a(q1Var, h0Var, 6);
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit r(androidx.compose.foundation.layout.s0 s0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
                d(s0Var, h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(Function3<? super q1, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, q1 q1Var, r1 r1Var, androidx.compose.runtime.d9<a2> d9Var) {
            this.f28707a = function3;
            this.f28708b = q1Var;
            this.f28709c = r1Var;
            this.f28710d = d9Var;
        }

        public static Unit d(q1 q1Var) {
            q1Var.a();
            return Unit.f107790a;
        }

        private static final Unit h(q1 q1Var) {
            q1Var.a();
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-815780026, i10, -1, "androidx.compose.material3.AppBarRow.<anonymous> (AppBarRow.kt:73)");
            }
            Function3<q1, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f28707a;
            final q1 q1Var = this.f28708b;
            r1 r1Var = this.f28709c;
            androidx.compose.runtime.d9<a2> d9Var = this.f28710d;
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            function3.r(q1Var, h0Var, androidx.compose.material.j.a(aVar2, h0Var, g0VarN, 6));
            boolean zB = q1Var.b();
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function0() { // from class: androidx.compose.material3.y1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        q1Var.a();
                        return Unit.f107790a;
                    }
                };
                h0Var.h0(objR0);
            }
            s.h(zB, (Function0) objR0, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.a0.e(1786124721, true, new a(r1Var, d9Var, q1Var), h0Var, 54), h0Var, 48, 48, 2044);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a7  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(@qd.l final Function3<? super q1, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.ui.g0 g0Var, int i10, @qd.l final Function1<? super z1, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        int i15;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1891322548);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (h0VarA0.t0(function3) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i16 = i12 & 2;
        if (i16 != 0) {
            i13 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i14 = i12 & 4;
            if (i14 != 0) {
                if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                    i15 = i10;
                    i13 |= h0VarA0.T(i15) ? 256 : 128;
                }
                if ((i12 & 8) != 0) {
                    i13 |= 3072;
                } else if ((i11 & 3072) == 0) {
                    i13 |= h0VarA0.t0(function1) ? 2048 : 1024;
                }
                if (h0VarA0.r((i13 & 1171) != 1170, i13 & 1)) {
                    androidx.compose.ui.g0 g0Var4 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if (i14 != 0) {
                        i15 = Integer.MAX_VALUE;
                    }
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(1891322548, i13, -1, "androidx.compose.material3.AppBarRow (AppBarRow.kt:56)");
                    }
                    final androidx.compose.runtime.d9 d9VarW = androidx.compose.runtime.t8.w(function1, h0VarA0, (i13 >> 9) & 14);
                    Object objR0 = h0VarA0.r0();
                    h0.a aVar = androidx.compose.runtime.h0.f30440a;
                    if (objR0 == aVar.a()) {
                        objR0 = androidx.compose.runtime.t8.e(new Function0() { // from class: androidx.compose.material3.v1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return x1.d(d9VarW);
                            }
                        });
                        h0VarA0.h0(objR0);
                    }
                    androidx.compose.runtime.d9 d9Var = (androidx.compose.runtime.d9) objR0;
                    Object objR02 = h0VarA0.r0();
                    if (objR02 == aVar.a()) {
                        objR02 = new q1();
                        h0VarA0.h0(objR02);
                    }
                    q1 q1Var = (q1) objR02;
                    r1 r1VarB = b0.b(h0VarA0, 0);
                    boolean zM = ((i13 & 896) == 256) | h0VarA0.M(r1VarB);
                    Object objR03 = h0VarA0.r0();
                    if (zM || objR03 == aVar.a()) {
                        objR03 = new hr(r1VarB, i15, false);
                        h0VarA0.h0(objR03);
                    }
                    hr hrVar = (hr) objR03;
                    Function2<androidx.compose.runtime.h0, Integer, Unit> function2E = androidx.compose.ui.layout.s0.e(CollectionsKt.Q(androidx.compose.runtime.internal.a0.e(68955781, true, new a(d9Var), h0VarA0, 54), androidx.compose.runtime.internal.a0.e(-815780026, true, new b(function3, q1Var, r1VarB, d9Var), h0VarA0, 54)));
                    boolean zM2 = h0VarA0.M(hrVar);
                    Object objR04 = h0VarA0.r0();
                    if (zM2 || objR04 == aVar.a()) {
                        objR04 = new androidx.compose.ui.layout.n1(hrVar);
                        h0VarA0.h0(objR04);
                    }
                    androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR04;
                    int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                    androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                    androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var4);
                    g.a aVar2 = androidx.compose.ui.node.g.S;
                    Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
                    if (h0VarA0.b0() == null) {
                        androidx.compose.runtime.a0.r();
                        throw null;
                    }
                    h0VarA0.A();
                    if (h0VarA0.Y()) {
                        h0VarA0.z0(function0B);
                    } else {
                        h0VarA0.v();
                    }
                    Function2 function2A = androidx.compose.material.n.a(aVar2, h0VarA0, f1Var, h0VarA0, z0VarU);
                    if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                        androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                    }
                    ((androidx.compose.runtime.internal.z) function2E).invoke(h0VarA0, androidx.compose.material.j.a(aVar2, h0VarA0, g0VarN, 0));
                    h0VarA0.y();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    g0Var3 = g0Var4;
                } else {
                    h0VarA0.E();
                    g0Var3 = g0Var2;
                }
                final int i17 = i15;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.w1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return x1.f(function3, g0Var3, i17, function1, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i13 |= androidx.media3.exoplayer.i5.R0;
            i15 = i10;
            if ((i12 & 8) != 0) {
            }
            if (h0VarA0.r((i13 & 1171) != 1170, i13 & 1)) {
            }
            final int i172 = i15;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 4;
        if (i14 != 0) {
        }
        i15 = i10;
        if ((i12 & 8) != 0) {
        }
        if (h0VarA0.r((i13 & 1171) != 1170, i13 & 1)) {
        }
        final int i1722 = i15;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a2 d(androidx.compose.runtime.d9 d9Var) {
        a2 a2Var = new a2(new c2());
        ((Function1) d9Var.getValue()).invoke(a2Var);
        return a2Var;
    }

    private static final a2 e(androidx.compose.runtime.d9<a2> d9Var) {
        return d9Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function3 function3, androidx.compose.ui.g0 g0Var, int i10, Function1 function1, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        c(function3, g0Var, i10, function1, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    public static final a2 g(androidx.compose.runtime.d9 d9Var) {
        return (a2) d9Var.getValue();
    }
}