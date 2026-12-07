package androidx.compose.material3;

import androidx.compose.material3.ka;
import androidx.compose.material3.qs;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: DateRangeInput.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0091\u0001\u0010\u0016\u001a\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002:\u0010\t\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0000¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0015\u0012\u0013\u0018\u00010\u0000¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"", "selectedStartDateMillis", "selectedEndDateMillis", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "startDateMillis", "endDateMillis", "", "onDatesSelectionChange", "Landroidx/compose/material3/internal/h1;", "calendarModel", "Lkotlin/ranges/IntRange;", "yearRange", "Landroidx/compose/material3/b8;", "dateFormatter", "Landroidx/compose/material3/xw;", "selectableDates", "Landroidx/compose/material3/u7;", "colors", "Landroidx/compose/ui/focus/k0;", "focusRequester", "d", "(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/ui/focus/k0;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/unit/i;", "a", "F", "TextFieldSpacing", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDateRangeInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangeInput.kt\nandroidx/compose/material3/DateRangeInputKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,129:1\n1282#2,6:130\n1282#2,6:140\n1282#2,6:183\n1282#2,6:190\n144#3:136\n147#3:137\n141#3:138\n177#3:139\n159#3:182\n162#3:189\n99#4:146\n97#4,8:147\n106#4:199\n79#5,6:155\n86#5,3:170\n89#5,2:179\n93#5:198\n347#6,9:161\n356#6:181\n357#6,2:196\n4206#7,6:173\n113#8:200\n*S KotlinDebug\n*F\n+ 1 DateRangeInput.kt\nandroidx/compose/material3/DateRangeInputKt\n*L\n48#1:130,6\n54#1:140,6\n89#1:183,6\n112#1:190,6\n49#1:136\n50#1:137\n51#1:138\n52#1:139\n76#1:182\n100#1:189\n71#1:146\n71#1:147,8\n71#1:199\n71#1:155,6\n71#1:170,3\n71#1:179,2\n71#1:198\n71#1:161,9\n71#1:181\n71#1:196,2\n71#1:173,6\n128#1:200\n*E\n"})
public final class ka {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f24278a = 8;

    /* JADX INFO: compiled from: DateRangeInput.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDateRangeInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangeInput.kt\nandroidx/compose/material3/DateRangeInputKt$DateRangeInputContent$2$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,129:1\n1282#2,6:130\n*S KotlinDebug\n*F\n+ 1 DateRangeInput.kt\nandroidx/compose/material3/DateRangeInputKt$DateRangeInputContent$2$2\n*L\n84#1:130,6\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24280b;

        a(String str, String str2) {
            this.f24279a = str;
            this.f24280b = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(String str, String str2, androidx.compose.ui.semantics.k0 k0Var) {
            androidx.compose.ui.semantics.h0.D1(k0Var, str + ", " + str2);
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
                androidx.compose.runtime.j0.Q(1740538748, i10, -1, "androidx.compose.material3.DateRangeInputContent.<anonymous>.<anonymous> (DateRangeInput.kt:80)");
            }
            String str = this.f24279a;
            g0.a aVar = androidx.compose.ui.g0.O;
            boolean zM = h0Var.M(str) | h0Var.M(this.f24280b);
            final String str2 = this.f24279a;
            final String str3 = this.f24280b;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.ja
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ka.a.h(str2, str3, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            q50.t(str, androidx.compose.ui.semantics.y.f(aVar, false, (Function1) objR0, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 262140);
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

    /* JADX INFO: compiled from: DateRangeInput.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDateRangeInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangeInput.kt\nandroidx/compose/material3/DateRangeInputKt$DateRangeInputContent$2$3\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,129:1\n1282#2,6:130\n*S KotlinDebug\n*F\n+ 1 DateRangeInput.kt\nandroidx/compose/material3/DateRangeInputKt$DateRangeInputContent$2$3\n*L\n87#1:130,6\n*E\n"})
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24281a;

        b(String str) {
            this.f24281a = str;
        }

        public static Unit d(androidx.compose.ui.semantics.k0 k0Var) {
            return Unit.f107790a;
        }

        private static final Unit h(androidx.compose.ui.semantics.k0 k0Var) {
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
                androidx.compose.runtime.j0.Q(1229526589, i10, -1, "androidx.compose.material3.DateRangeInputContent.<anonymous>.<anonymous> (DateRangeInput.kt:86)");
            }
            String str = this.f24281a;
            g0.a aVar = androidx.compose.ui.g0.O;
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new la();
                h0Var.h0(objR0);
            }
            q50.t(str, androidx.compose.ui.semantics.y.c(aVar, (Function1) objR0), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 262140);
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

    /* JADX INFO: compiled from: DateRangeInput.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDateRangeInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangeInput.kt\nandroidx/compose/material3/DateRangeInputKt$DateRangeInputContent$2$5\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,129:1\n1282#2,6:130\n*S KotlinDebug\n*F\n+ 1 DateRangeInput.kt\nandroidx/compose/material3/DateRangeInputKt$DateRangeInputContent$2$5\n*L\n107#1:130,6\n*E\n"})
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24283b;

        c(String str, String str2) {
            this.f24282a = str;
            this.f24283b = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(String str, String str2, androidx.compose.ui.semantics.k0 k0Var) {
            androidx.compose.ui.semantics.h0.D1(k0Var, str + ", " + str2);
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
                androidx.compose.runtime.j0.Q(-882370893, i10, -1, "androidx.compose.material3.DateRangeInputContent.<anonymous>.<anonymous> (DateRangeInput.kt:104)");
            }
            String str = this.f24282a;
            g0.a aVar = androidx.compose.ui.g0.O;
            boolean zM = h0Var.M(str) | h0Var.M(this.f24283b);
            final String str2 = this.f24282a;
            final String str3 = this.f24283b;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.ma
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ka.c.h(str2, str3, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            q50.t(str, androidx.compose.ui.semantics.y.f(aVar, false, (Function1) objR0, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 262140);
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

    /* JADX INFO: compiled from: DateRangeInput.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDateRangeInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangeInput.kt\nandroidx/compose/material3/DateRangeInputKt$DateRangeInputContent$2$6\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,129:1\n1282#2,6:130\n*S KotlinDebug\n*F\n+ 1 DateRangeInput.kt\nandroidx/compose/material3/DateRangeInputKt$DateRangeInputContent$2$6\n*L\n110#1:130,6\n*E\n"})
    static final class d implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24284a;

        d(String str) {
            this.f24284a = str;
        }

        public static Unit d(androidx.compose.ui.semantics.k0 k0Var) {
            return Unit.f107790a;
        }

        private static final Unit h(androidx.compose.ui.semantics.k0 k0Var) {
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
                androidx.compose.runtime.j0.Q(1956183348, i10, -1, "androidx.compose.material3.DateRangeInputContent.<anonymous>.<anonymous> (DateRangeInput.kt:109)");
            }
            String str = this.f24284a;
            g0.a aVar = androidx.compose.ui.g0.O;
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new na();
                h0Var.h0(objR0);
            }
            q50.t(str, androidx.compose.ui.semantics.y.c(aVar, (Function1) objR0), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 262140);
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

    public static Unit a(Function2 function2, Long l10, Long l11) {
        function2.invoke(l10, l11);
        return Unit.f107790a;
    }

    public static Unit c(Function2 function2, Long l10, Long l11) {
        function2.invoke(l11, l10);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void d(@qd.m final Long l10, @qd.m final Long l11, @qd.l final Function2<? super Long, ? super Long, Unit> function2, @qd.l final androidx.compose.material3.internal.h1 h1Var, @qd.l final IntRange intRange, @qd.l final b8 b8Var, @qd.l final xw xwVar, @qd.l final u7 u7Var, @qd.m final androidx.compose.ui.focus.k0 k0Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        IntRange intRange2;
        final Function2<? super Long, ? super Long, Unit> function22;
        androidx.compose.runtime.h0 h0Var2;
        Object s7Var;
        int i12;
        int i13;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1372713366);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(l10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(l11) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.t0(h1Var) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            intRange2 = intRange;
            i11 |= h0VarA0.t0(intRange2) ? 16384 : 8192;
        } else {
            intRange2 = intRange;
        }
        if ((196608 & i10) == 0) {
            i11 |= (i10 & 262144) == 0 ? h0VarA0.M(b8Var) : h0VarA0.t0(b8Var) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.M(xwVar) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i11 |= h0VarA0.M(u7Var) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i11 |= h0VarA0.M(k0Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if (h0VarA0.r((i11 & 38347923) != 38347922, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1372713366, i11, -1, "androidx.compose.material3.DateRangeInputContent (DateRangeInput.kt:44)");
            }
            boolean zM = h0VarA0.M(h1Var.l());
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = h1Var.g(h1Var.l());
                h0VarA0.h0(objR0);
            }
            androidx.compose.material3.internal.t1 t1Var = (androidx.compose.material3.internal.t1) objR0;
            String strB = androidx.compose.material3.internal.m3.b(qs.b.f26529h, h0VarA0, 0);
            String strB2 = androidx.compose.material3.internal.m3.b(qs.b.f26533j, h0VarA0, 0);
            String strB3 = androidx.compose.material3.internal.m3.b(qs.b.f26531i, h0VarA0, 0);
            String strB4 = androidx.compose.material3.internal.m3.b(qs.b.C, h0VarA0, 0);
            boolean zM2 = h0VarA0.M(t1Var) | ((i11 & org.objectweb.asm.w.f117652d) == 131072 || ((i11 & 262144) != 0 && h0VarA0.M(b8Var)));
            Object objR02 = h0VarA0.r0();
            if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                i12 = i11;
                i13 = 256;
                s7Var = new s7(intRange2, xwVar, t1Var, b8Var, strB, strB2, strB3, strB4);
                t1Var = t1Var;
                h0VarA0.h0(s7Var);
            } else {
                s7Var = objR02;
                i12 = i11;
                i13 = 256;
            }
            s7 s7Var2 = (s7) s7Var;
            s7Var2.d(l10);
            s7Var2.c(l11);
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.d8.q(aVar, q7.r());
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.G(f24278a), androidx.compose.ui.e.f31990a.w(), h0VarA0, 6);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarQ);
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
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarE, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
            androidx.compose.foundation.layout.h9 h9Var = androidx.compose.foundation.layout.h9.f10034a;
            String upperCase = t1Var.f().toUpperCase(Locale.ROOT);
            Intrinsics.o(upperCase, "toUpperCase(...)");
            String strB5 = androidx.compose.material3.internal.m3.b(qs.b.I, h0VarA0, 0);
            androidx.compose.ui.g0 g0VarQ2 = androidx.compose.foundation.layout.f9.q(h9Var, aVar, 0.5f, false, 2, null);
            ui.f27963b.getClass();
            int i14 = ui.f27965d;
            Locale localeL = h1Var.l();
            int i15 = i12 & 896;
            boolean z10 = i15 == i13;
            int i16 = i12 & org.objectweb.asm.w.Y1;
            boolean z11 = (i16 == 32) | z10;
            Object objR03 = h0VarA0.r0();
            if (z11 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                objR03 = new Function1() { // from class: androidx.compose.material3.ga
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ka.c(function2, l11, (Long) obj);
                    }
                };
                h0VarA0.h0(objR03);
            }
            int i17 = i12 & 7168;
            int i18 = i12 >> 21;
            int i19 = i18 & 14;
            h0Var2 = h0VarA0;
            boolean z12 = false;
            int i20 = i12;
            q7.i(g0VarQ2, l10, (Function1) objR03, h1Var, androidx.compose.runtime.internal.a0.e(1740538748, true, new a(strB5, upperCase), h0VarA0, 54), androidx.compose.runtime.internal.a0.e(1229526589, true, new b(upperCase), h0VarA0, 54), i14, s7Var2, t1Var, localeL, u7Var, k0Var, h0Var2, ((i12 << 3) & org.objectweb.asm.w.Y1) | 1794048 | i17, i18 & 126);
            String strB6 = androidx.compose.material3.internal.m3.b(qs.b.F, h0Var2, 0);
            androidx.compose.ui.g0 g0VarQ3 = androidx.compose.foundation.layout.f9.q(h9Var, aVar, 0.5f, false, 2, null);
            int i21 = ui.f27966e;
            Locale localeL2 = h1Var.l();
            boolean z13 = i15 == 256;
            if ((i20 & 14) == 4) {
                z12 = true;
            }
            boolean z14 = z13 | z12;
            Object objR04 = h0Var2.r0();
            if (z14 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                function22 = function2;
                objR04 = new Function1() { // from class: androidx.compose.material3.ha
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ka.a(function22, l10, (Long) obj);
                    }
                };
                h0Var2.h0(objR04);
            } else {
                function22 = function2;
            }
            q7.i(g0VarQ3, l11, (Function1) objR04, h1Var, androidx.compose.runtime.internal.a0.e(-882370893, true, new c(strB6, upperCase), h0Var2, 54), androidx.compose.runtime.internal.a0.e(1956183348, true, new d(upperCase), h0Var2, 54), i21, s7Var2, t1Var, localeL2, u7Var, null, h0Var2, i16 | 1794048 | i17, i19 | 48);
            h0Var2.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            function22 = function2;
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            final Function2<? super Long, ? super Long, Unit> function23 = function22;
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ia
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ka.g(l10, l11, function23, h1Var, intRange, b8Var, xwVar, u7Var, k0Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Unit e(Function2 function2, Long l10, Long l11) {
        function2.invoke(l11, l10);
        return Unit.f107790a;
    }

    private static final Unit f(Function2 function2, Long l10, Long l11) {
        function2.invoke(l10, l11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Long l10, Long l11, Function2 function2, androidx.compose.material3.internal.h1 h1Var, IntRange intRange, b8 b8Var, xw xwVar, u7 u7Var, androidx.compose.ui.focus.k0 k0Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        d(l10, l11, function2, h1Var, intRange, b8Var, xwVar, u7Var, k0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }
}