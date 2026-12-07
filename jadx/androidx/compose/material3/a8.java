package androidx.compose.material3;

import androidx.compose.foundation.layout.t;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DatePickerDialog.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0097\u0001\u0010\u0014\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0015\b\u0002\u0010\u0007\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001a\"\u0014\u0010\u001d\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001a¨\u0006\u001e"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/runtime/q;", "confirmButton", "Landroidx/compose/ui/g0;", "modifier", "dismissButton", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/unit/i;", "tonalElevation", "Landroidx/compose/material3/u7;", "colors", "Landroidx/compose/ui/window/l;", "properties", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s0;", "Lkotlin/ExtensionFunctionType;", "content", "b", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/material3/u7;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/foundation/layout/g8;", "a", "Landroidx/compose/foundation/layout/g8;", "DialogButtonsPadding", "F", "DialogButtonsMainAxisSpacing", "c", "DialogButtonsCrossAxisSpacing", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatePickerDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePickerDialog.android.kt\nandroidx/compose/material3/DatePickerDialog_androidKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,119:1\n113#2:120\n113#2:121\n113#2:122\n*S KotlinDebug\n*F\n+ 1 DatePickerDialog.android.kt\nandroidx/compose/material3/DatePickerDialog_androidKt\n*L\n116#1:120\n117#1:121\n118#1:122\n*E\n"})
public final class a8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f20183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f20184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f20185c = 12;

    /* JADX INFO: compiled from: DatePickerDialog.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f20186a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u7 f20187b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f20188c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f20189d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f20190e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f20191f;

        /* JADX INFO: renamed from: androidx.compose.material3.a8$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DatePickerDialog.android.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nDatePickerDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePickerDialog.android.kt\nandroidx/compose/material3/DatePickerDialog_androidKt$DatePickerDialog$1$1\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,119:1\n87#2:120\n83#2,10:121\n94#2:243\n79#3,6:131\n86#3,3:146\n89#3,2:155\n79#3,6:168\n86#3,3:183\n89#3,2:192\n93#3:197\n79#3,6:209\n86#3,3:224\n89#3,2:233\n93#3:238\n93#3:242\n347#4,9:137\n356#4:157\n347#4,9:174\n356#4,3:194\n347#4,9:215\n356#4,3:235\n357#4,2:240\n4206#5,6:149\n4206#5,6:186\n4206#5,6:227\n70#6:158\n67#6,9:159\n77#6:198\n70#6:199\n67#6,9:200\n77#6:239\n*S KotlinDebug\n*F\n+ 1 DatePickerDialog.android.kt\nandroidx/compose/material3/DatePickerDialog_androidKt$DatePickerDialog$1$1\n*L\n89#1:120\n89#1:121,10\n89#1:243\n89#1:131,6\n89#1:146,3\n89#1:155,2\n95#1:168,6\n95#1:183,3\n95#1:192,2\n95#1:197\n97#1:209,6\n97#1:224,3\n97#1:233,2\n97#1:238\n89#1:242\n89#1:137,9\n89#1:157\n95#1:174,9\n95#1:194,3\n97#1:215,9\n97#1:235,3\n89#1:240,2\n89#1:149,6\n95#1:186,6\n97#1:227,6\n95#1:158\n95#1:159,9\n95#1:198\n97#1:199\n97#1:200,9\n97#1:239\n*E\n"})
        static final class C0150a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f20192a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f20193b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f20194c;

            /* JADX INFO: renamed from: androidx.compose.material3.a8$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DatePickerDialog.android.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C0151a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f20195a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f20196b;

                /* JADX INFO: renamed from: androidx.compose.material3.a8$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: DatePickerDialog.android.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                static final class C0152a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f20197a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f20198b;

                    /* JADX WARN: Multi-variable type inference failed */
                    C0152a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
                        this.f20197a = function2;
                        this.f20198b = function22;
                    }

                    @androidx.compose.runtime.q
                    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
                    public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                        if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                            h0Var.E();
                            return;
                        }
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-1980163584, i10, -1, "androidx.compose.material3.DatePickerDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DatePickerDialog.android.kt:105)");
                        }
                        Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f20197a;
                        if (function2 == null) {
                            h0Var.N(322524505);
                        } else {
                            h0Var.N(-266690648);
                            function2.invoke(h0Var, 0);
                        }
                        h0Var.J();
                        this.f20198b.invoke(h0Var, 0);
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

                /* JADX WARN: Multi-variable type inference failed */
                C0151a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
                    this.f20195a = function2;
                    this.f20196b = function22;
                }

                @androidx.compose.runtime.q
                @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
                public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                    if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                        h0Var.E();
                        return;
                    }
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(-1103927529, i10, -1, "androidx.compose.material3.DatePickerDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DatePickerDialog.android.kt:101)");
                    }
                    i.k(a8.f20184b, a8.f20185c, androidx.compose.runtime.internal.a0.e(-1980163584, true, new C0152a(this.f20195a, this.f20196b), h0Var, 54), h0Var, 438);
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

            /* JADX WARN: Multi-variable type inference failed */
            C0150a(Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
                this.f20192a = function3;
                this.f20193b = function2;
                this.f20194c = function22;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1782015378, i10, -1, "androidx.compose.material3.DatePickerDialog.<anonymous>.<anonymous> (DatePickerDialog.android.kt:88)");
                }
                t.f fVarS = androidx.compose.foundation.layout.t.f10416a.s();
                Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f20192a;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f20193b;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f20194c;
                g0.a aVar = androidx.compose.ui.g0.O;
                e.a aVar2 = androidx.compose.ui.e.f31990a;
                androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(fVarS, aVar2.u(), h0Var, 6);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
                g.a aVar3 = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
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
                Function2 function2A = androidx.compose.material.n.a(aVar3, h0Var, f1VarB, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar3.g());
                androidx.compose.foundation.layout.u0 u0Var = androidx.compose.foundation.layout.u0.f10483a;
                androidx.compose.ui.g0 g0VarG = u0Var.g(aVar, 1.0f, false);
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
                int iJ2 = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0Var.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0Var, g0VarG);
                Function0<androidx.compose.ui.node.g> function0B2 = aVar3.b();
                if (h0Var.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0B2);
                } else {
                    h0Var.v();
                }
                Function2 function2A2 = androidx.compose.material.n.a(aVar3, h0Var, f1VarK, h0Var, z0VarU2);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ2))) {
                    androidx.compose.material.o.a(iJ2, h0Var, iJ2, function2A2);
                }
                function3.r(u0Var, h0Var, androidx.compose.material.j.a(aVar3, h0Var, g0VarN2, 6));
                h0Var.y();
                androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.d8.q(u0Var.p(aVar, aVar2.s()), a8.f20183a);
                androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
                int iJ3 = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU3 = h0Var.u();
                androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0Var, g0VarQ);
                Function0<androidx.compose.ui.node.g> function0B3 = aVar3.b();
                if (h0Var.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0B3);
                } else {
                    h0Var.v();
                }
                Function2 function2A3 = androidx.compose.material.n.a(aVar3, h0Var, f1VarK2, h0Var, z0VarU3);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ3))) {
                    androidx.compose.material.o.a(iJ3, h0Var, iJ3, function2A3);
                }
                androidx.compose.runtime.q9.o(h0Var, g0VarN3, aVar3.g());
                c0.y yVar = c0.y.f68306a;
                androidx.compose.material3.internal.k3.b(r6.r(yVar.c(), h0Var, 6), ma0.e(yVar.d(), h0Var, 6), androidx.compose.runtime.internal.a0.e(-1103927529, true, new C0151a(function2, function22), h0Var, 54), h0Var, androidx.media3.exoplayer.i5.R0);
                if (h.a(h0Var)) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                d(h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.ui.graphics.j5 j5Var, u7 u7Var, float f10, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
            this.f20186a = j5Var;
            this.f20187b = u7Var;
            this.f20188c = f10;
            this.f20189d = function3;
            this.f20190e = function2;
            this.f20191f = function22;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1108953335, i10, -1, "androidx.compose.material3.DatePickerDialog.<anonymous> (DatePickerDialog.android.kt:80)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            c0.x xVar = c0.x.f68207a;
            t10.c(androidx.compose.foundation.layout.u9.k(androidx.compose.foundation.layout.u9.t(aVar, xVar.e()), 0.0f, xVar.c(), 1, null), this.f20186a, this.f20187b.g(), 0L, this.f20188c, 0.0f, null, androidx.compose.runtime.internal.a0.e(1782015378, true, new C0150a(this.f20189d, this.f20190e, this.f20191f), h0Var, 54), h0Var, 12582918, 104);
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

    static {
        float f10 = 8;
        f20183a = androidx.compose.foundation.layout.d8.j(0.0f, 0.0f, 6, f10, 3, null);
        f20184b = f10;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f7  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(@qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.ui.graphics.j5 j5Var, float f10, @qd.m u7 u7Var, @qd.m androidx.compose.ui.window.l lVar, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        androidx.compose.ui.graphics.j5 j5VarO;
        int i15;
        float fP;
        u7 u7VarI;
        int i16;
        int i17;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final float f11;
        final androidx.compose.ui.window.l lVar2;
        androidx.compose.runtime.o7 o7VarC0;
        int i18;
        int i19;
        androidx.compose.ui.window.l lVar3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        float f12;
        int i20;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(219718641);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    g0Var2 = g0Var;
                    i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function23 = function22;
                        i12 |= h0VarA0.t0(function23) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        if ((i11 & 16) == 0) {
                            j5VarO = j5Var;
                            int i21 = h0VarA0.M(j5VarO) ? 16384 : 8192;
                            i12 |= i21;
                        } else {
                            j5VarO = j5Var;
                        }
                        i12 |= i21;
                    } else {
                        j5VarO = j5Var;
                    }
                    i15 = i11 & 32;
                    if (i15 == 0) {
                        i12 |= n.c.f61245m;
                    } else {
                        if ((196608 & i10) == 0) {
                            fP = f10;
                            i12 |= h0VarA0.R(fP) ? 131072 : 65536;
                        }
                        if ((1572864 & i10) == 0) {
                            if ((i11 & 64) == 0) {
                                u7VarI = u7Var;
                                int i22 = h0VarA0.M(u7VarI) ? 1048576 : 524288;
                                i12 |= i22;
                            } else {
                                u7VarI = u7Var;
                            }
                            i12 |= i22;
                        } else {
                            u7VarI = u7Var;
                        }
                        i16 = i11 & 128;
                        if (i16 != 0) {
                            i12 |= 12582912;
                        } else if ((i10 & 12582912) == 0) {
                            i12 |= h0VarA0.M(lVar) ? 8388608 : 4194304;
                        }
                        if ((i11 & 256) == 0) {
                            if ((i10 & 100663296) == 0) {
                                i12 |= h0VarA0.t0(function3) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            i17 = i12;
                            if (h0VarA0.r((i12 & 38347923) == 38347922, i17 & 1)) {
                                h0VarA0.E();
                                h0Var2 = h0VarA0;
                                g0Var3 = g0Var2;
                                function24 = function23;
                                j5Var2 = j5VarO;
                                f11 = fP;
                                lVar2 = lVar;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    if (i13 != 0) {
                                        g0Var2 = androidx.compose.ui.g0.O;
                                    }
                                    if (i14 != 0) {
                                        function23 = null;
                                    }
                                    if ((i11 & 16) != 0) {
                                        i18 = i17 & (-57345);
                                        j5VarO = y7.f29124a.o(h0VarA0, 6);
                                    } else {
                                        i18 = i17;
                                    }
                                    if (i15 != 0) {
                                        fP = y7.f29124a.p();
                                    }
                                    if ((i11 & 64) != 0) {
                                        u7VarI = y7.f29124a.i(h0VarA0, 6);
                                        i19 = i18 & (-3670017);
                                    } else {
                                        i19 = i18;
                                    }
                                    if (i16 != 0) {
                                        lVar3 = new androidx.compose.ui.window.l(false, false, false, 3, (DefaultConstructorMarker) null);
                                        function25 = function23;
                                        f12 = fP;
                                        i20 = i19;
                                        g0Var4 = g0Var2;
                                    }
                                    androidx.compose.ui.graphics.j5 j5Var3 = j5VarO;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(219718641, i20, -1, "androidx.compose.material3.DatePickerDialog (DatePickerDialog.android.kt:74)");
                                    }
                                    i.o(function0, androidx.compose.foundation.layout.u9.F(g0Var4, null, false, 3, null), lVar3, androidx.compose.runtime.internal.a0.e(1108953335, true, new a(j5Var3, u7VarI, f12, function3, function25, function2), h0VarA0, 54), h0VarA0, (i20 & 14) | 3072 | ((i20 >> 15) & 896), 0);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    lVar2 = lVar3;
                                    f11 = f12;
                                    function24 = function25;
                                    g0Var3 = g0Var4;
                                    h0Var2 = h0VarA0;
                                    j5Var2 = j5Var3;
                                } else {
                                    h0VarA0.E();
                                    i19 = (i11 & 16) != 0 ? i17 & (-57345) : i17;
                                    if ((i11 & 64) != 0) {
                                        i19 &= -3670017;
                                    }
                                }
                                lVar3 = lVar;
                                i20 = i19;
                                g0Var4 = g0Var2;
                                function25 = function23;
                                f12 = fP;
                                androidx.compose.ui.graphics.j5 j5Var32 = j5VarO;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                i.o(function0, androidx.compose.foundation.layout.u9.F(g0Var4, null, false, 3, null), lVar3, androidx.compose.runtime.internal.a0.e(1108953335, true, new a(j5Var32, u7VarI, f12, function3, function25, function2), h0VarA0, 54), h0VarA0, (i20 & 14) | 3072 | ((i20 >> 15) & 896), 0);
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                lVar2 = lVar3;
                                f11 = f12;
                                function24 = function25;
                                g0Var3 = g0Var4;
                                h0Var2 = h0VarA0;
                                j5Var2 = j5Var32;
                            }
                            final u7 u7Var2 = u7VarI;
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.z7
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return a8.c(function0, function2, g0Var3, function24, j5Var2, f11, u7Var2, lVar2, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 100663296;
                        i17 = i12;
                        if (h0VarA0.r((i12 & 38347923) == 38347922, i17 & 1)) {
                        }
                        final u7 u7Var22 = u7VarI;
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    fP = f10;
                    if ((1572864 & i10) == 0) {
                    }
                    i16 = i11 & 128;
                    if (i16 != 0) {
                    }
                    if ((i11 & 256) == 0) {
                    }
                    i17 = i12;
                    if (h0VarA0.r((i12 & 38347923) == 38347922, i17 & 1)) {
                    }
                    final u7 u7Var222 = u7VarI;
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                function23 = function22;
                if ((i10 & 24576) != 0) {
                }
                i15 = i11 & 32;
                if (i15 == 0) {
                }
                fP = f10;
                if ((1572864 & i10) == 0) {
                }
                i16 = i11 & 128;
                if (i16 != 0) {
                }
                if ((i11 & 256) == 0) {
                }
                i17 = i12;
                if (h0VarA0.r((i12 & 38347923) == 38347922, i17 & 1)) {
                }
                final u7 u7Var2222 = u7VarI;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            g0Var2 = g0Var;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            function23 = function22;
            if ((i10 & 24576) != 0) {
            }
            i15 = i11 & 32;
            if (i15 == 0) {
            }
            fP = f10;
            if ((1572864 & i10) == 0) {
            }
            i16 = i11 & 128;
            if (i16 != 0) {
            }
            if ((i11 & 256) == 0) {
            }
            i17 = i12;
            if (h0VarA0.r((i12 & 38347923) == 38347922, i17 & 1)) {
            }
            final u7 u7Var22222 = u7VarI;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        g0Var2 = g0Var;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        function23 = function22;
        if ((i10 & 24576) != 0) {
        }
        i15 = i11 & 32;
        if (i15 == 0) {
        }
        fP = f10;
        if ((1572864 & i10) == 0) {
        }
        i16 = i11 & 128;
        if (i16 != 0) {
        }
        if ((i11 & 256) == 0) {
        }
        i17 = i12;
        if (h0VarA0.r((i12 & 38347923) == 38347922, i17 & 1)) {
        }
        final u7 u7Var222222 = u7VarI;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Function0 function0, Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, androidx.compose.ui.graphics.j5 j5Var, float f10, u7 u7Var, androidx.compose.ui.window.l lVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        b(function0, function2, g0Var, function22, j5Var, f10, u7Var, lVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}