package androidx.compose.material3;

import androidx.compose.material3.qs;
import androidx.compose.ui.node.g;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DateRangePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0098\u0001\u0010\u001b\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0002\b\u00142\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0002\b\u00142\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0002\b\u00142\n\u0010\u001a\u001a\u00060\u0018j\u0002`\u0019H\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001d\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJG\u0010\u001f\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Landroidx/compose/material3/sa;", "", "<init>", "()V", "", "selectedStartDateMillis", "selectedEndDateMillis", "Landroidx/compose/material3/hd;", "displayMode", "Landroidx/compose/material3/b8;", "dateFormatter", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/h2;", "contentColor", "", "startDateText", "endDateText", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "startDatePlaceholder", "endDatePlaceholder", "datesDelimiter", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "e", "(Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/util/Locale;Landroidx/compose/runtime/h0;II)V", "j", "(ILandroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V", "f", "(Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDateRangePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerDefaults\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1118:1\n156#2:1119\n174#2:1120\n159#2:1121\n162#2:1122\n114#2:1123\n138#2:1124\n114#2:1125\n138#2:1126\n1282#3,6:1127\n113#4:1133\n99#5,6:1134\n106#5:1170\n79#6,6:1140\n86#6,3:1155\n89#6,2:1164\n93#6:1169\n347#7,9:1146\n356#7,3:1166\n4206#8,6:1158\n*S KotlinDebug\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerDefaults\n*L\n376#1:1119\n382#1:1120\n411#1:1121\n412#1:1122\n483#1:1123\n484#1:1124\n495#1:1125\n496#1:1126\n505#1:1127,6\n510#1:1133\n503#1:1134,6\n503#1:1170\n503#1:1140,6\n503#1:1155,3\n503#1:1164,2\n503#1:1169\n503#1:1146,9\n503#1:1166,3\n503#1:1158,6\n*E\n"})
public final class sa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final sa f27111a = new sa();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f27112b = 0;

    /* JADX INFO: compiled from: DateRangePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f27113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f27114b;

        a(String str, long j10) {
            this.f27113a = str;
            this.f27114b = j10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(850203865, i10, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline.<anonymous> (DateRangePicker.kt:421)");
            }
            q50.t(this.f27113a, null, this.f27114b, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 262138);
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

    /* JADX INFO: compiled from: DateRangePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f27115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f27116b;

        b(String str, long j10) {
            this.f27115a = str;
            this.f27116b = j10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(282231642, i10, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline.<anonymous> (DateRangePicker.kt:422)");
            }
            q50.t(this.f27115a, null, this.f27116b, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 262138);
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

    /* JADX INFO: compiled from: DateRangePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f27117a;

        c(long j10) {
            this.f27117a = j10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-320655704, i10, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline.<anonymous> (DateRangePicker.kt:423)");
            }
            q50.t("-", null, this.f27117a, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 6, 0, 262138);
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

    private sa() {
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private final void e(Long l10, final Long l11, final int i10, final b8 b8Var, final androidx.compose.ui.g0 g0Var, final long j10, final String str, final String str2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, final Locale locale, androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        int i14;
        Long l12;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1381313200);
        if ((i11 & 6) == 0) {
            i13 = i11 | (h0VarA0.M(l10) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= h0VarA0.M(l11) ? 32 : 16;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            i13 |= h0VarA0.T(i10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= (i11 & 4096) == 0 ? h0VarA0.M(b8Var) : h0VarA0.t0(b8Var) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= h0VarA0.M(g0Var) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= h0VarA0.U(j10) ? 131072 : 65536;
        }
        if ((i11 & 1572864) == 0) {
            i13 |= h0VarA0.M(str) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i13 |= h0VarA0.M(str2) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= h0VarA0.t0(function2) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((i11 & 805306368) == 0) {
            i13 |= h0VarA0.t0(function22) ? 536870912 : 268435456;
        }
        int i15 = i13;
        if ((i12 & 6) == 0) {
            i14 = i12 | (h0VarA0.t0(function23) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= h0VarA0.t0(locale) ? 32 : 16;
        }
        if (h0VarA0.r(((i15 & 306783379) == 306783378 && (i14 & 19) == 18) ? false : true, i15 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1381313200, i15, i14, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline (DateRangePicker.kt:468)");
            }
            int i16 = i14;
            String strB = b8.b(b8Var, l10, locale, false, 4, null);
            l12 = l10;
            String strB2 = b8.b(b8Var, l11, locale, false, 4, null);
            String strC = b8Var.c(l12, locale, true);
            String strB3 = "";
            if (strC == null) {
                h0VarA0.N(620891895);
                hd.f22490b.getClass();
                if (i10 == hd.f22491c) {
                    h0VarA0.N(297125251);
                    strC = androidx.compose.material3.internal.m3.b(qs.b.f26545q, h0VarA0, 0);
                    h0VarA0.J();
                } else {
                    if (i10 == hd.f22492d) {
                        h0VarA0.N(297128222);
                        strC = androidx.compose.material3.internal.m3.b(qs.b.f26537l, h0VarA0, 0);
                        h0VarA0.J();
                    } else {
                        h0VarA0.N(621113326);
                        h0VarA0.J();
                        strC = "";
                    }
                }
                h0VarA0.J();
            } else {
                h0VarA0.N(297117483);
                h0VarA0.J();
            }
            String str3 = strC;
            String strC2 = b8Var.c(l11, locale, true);
            if (strC2 == null) {
                h0VarA0.N(621382935);
                hd.f22490b.getClass();
                if (i10 == hd.f22491c) {
                    h0VarA0.N(297141091);
                    strB3 = androidx.compose.material3.internal.m3.b(qs.b.f26545q, h0VarA0, 0);
                    h0VarA0.J();
                } else {
                    if (i10 == hd.f22492d) {
                        h0VarA0.N(297144062);
                        strB3 = androidx.compose.material3.internal.m3.b(qs.b.f26537l, h0VarA0, 0);
                        h0VarA0.J();
                    } else {
                        h0VarA0.N(621604366);
                        h0VarA0.J();
                    }
                }
                h0VarA0.J();
            } else {
                h0VarA0.N(297133385);
                h0VarA0.J();
                strB3 = strC2;
            }
            final String strA = androidx.camera.core.impl.utils.i.a(str, ": ", str3);
            final String strA2 = androidx.camera.core.impl.utils.i.a(str2, ": ", strB3);
            boolean zM = h0VarA0.M(strA) | h0VarA0.M(strA2);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.oa
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return sa.g(strA, strA2, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarC = androidx.compose.ui.semantics.y.c(g0Var, (Function1) objR0);
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.G(4), androidx.compose.ui.e.f31990a.q(), h0VarA0, 54);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarC);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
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
            Function2 function2A = androidx.compose.material.n.a(aVar, h0VarA0, f1VarE, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
            if (strB != null) {
                h0VarA0.N(-177386503);
                q50.t(strB, null, j10, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0VarA0, (i15 >> 9) & 896, 0, 262138);
                h0Var2 = h0VarA0;
                h0Var2.J();
            } else {
                h0Var2 = h0VarA0;
                h0Var2.N(-177297192);
                function2.invoke(h0Var2, Integer.valueOf((i15 >> 24) & 14));
                h0Var2.J();
            }
            function23.invoke(h0Var2, Integer.valueOf(i16 & 14));
            if (strB2 != null) {
                h0Var2.N(-177171301);
                q50.t(strB2, null, j10, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var2, (i15 >> 9) & 896, 0, 262138);
                h0Var2.J();
            } else {
                h0Var2.N(-177083974);
                function22.invoke(h0Var2, Integer.valueOf((i15 >> 27) & 14));
                h0Var2.J();
            }
            h0Var2.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            l12 = l10;
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            final Long l13 = l12;
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.pa
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return sa.h(this.f25883a, l13, l11, i10, b8Var, g0Var, j10, str, str2, function2, function22, function23, locale, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(String str, String str2, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.k.f35977b.getClass();
        androidx.compose.ui.semantics.h0.O1(k0Var, androidx.compose.ui.semantics.k.f35978c);
        androidx.compose.ui.semantics.h0.D1(k0Var, str + ", " + str2);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(sa saVar, Long l10, Long l11, int i10, b8 b8Var, androidx.compose.ui.g0 g0Var, long j10, String str, String str2, Function2 function2, Function2 function22, Function2 function23, Locale locale, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        saVar.e(l10, l11, i10, b8Var, g0Var, j10, str, str2, function2, function22, function23, locale, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(sa saVar, Long l10, Long l11, int i10, b8 b8Var, androidx.compose.ui.g0 g0Var, long j10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        saVar.f(l10, l11, i10, b8Var, g0Var, j10, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(sa saVar, int i10, androidx.compose.ui.g0 g0Var, long j10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        saVar.j(i10, g0Var, j10, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e9  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(@qd.m final Long l10, @qd.m final Long l11, final int i10, @qd.l final b8 b8Var, @qd.m androidx.compose.ui.g0 g0Var, long j10, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        Long l12;
        int i13;
        Long l13;
        int i14;
        int i15;
        androidx.compose.ui.g0 g0Var2;
        long jT;
        sa saVar;
        final androidx.compose.ui.g0 g0Var3;
        final long j11;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1655228151);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
            l12 = l10;
        } else if ((i11 & 6) == 0) {
            l12 = l10;
            i13 = (h0VarA0.M(l12) ? 4 : 2) | i11;
        } else {
            l12 = l10;
            i13 = i11;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                l13 = l11;
                i13 |= h0VarA0.M(l13) ? 32 : 16;
            }
            if ((i12 & 4) == 0) {
                i13 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                    i14 = i10;
                    i13 |= h0VarA0.T(i14) ? 256 : 128;
                }
                if ((i12 & 8) != 0) {
                    i13 |= 3072;
                } else if ((i11 & 3072) == 0) {
                    i13 |= (i11 & 4096) == 0 ? h0VarA0.M(b8Var) : h0VarA0.t0(b8Var) ? 2048 : 1024;
                }
                i15 = i12 & 16;
                if (i15 != 0) {
                    i13 |= 24576;
                } else {
                    if ((i11 & 24576) == 0) {
                        g0Var2 = g0Var;
                        i13 |= h0VarA0.M(g0Var2) ? 16384 : 8192;
                    }
                    if ((196608 & i11) != 0) {
                        if ((i12 & 32) == 0) {
                            jT = j10;
                            int i16 = h0VarA0.U(jT) ? 131072 : 65536;
                            i13 |= i16;
                        } else {
                            jT = j10;
                        }
                        i13 |= i16;
                    } else {
                        jT = j10;
                    }
                    if ((i12 & 64) != 0) {
                        if ((i11 & 1572864) == 0) {
                            saVar = this;
                            i13 |= h0VarA0.M(saVar) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r((599187 & i13) != 599186, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i11 & 1) == 0 || h0VarA0.H()) {
                                g0Var4 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if ((i12 & 32) != 0) {
                                    i13 &= -458753;
                                    jT = y7.f29124a.i(h0VarA0, 6).t();
                                }
                            } else {
                                h0VarA0.E();
                                if ((i12 & 32) != 0) {
                                    i13 &= -458753;
                                }
                                g0Var4 = g0Var2;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1655228151, i13, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline (DateRangePicker.kt:409)");
                            }
                            String strB = androidx.compose.material3.internal.m3.b(qs.b.I, h0VarA0, 0);
                            String strB2 = androidx.compose.material3.internal.m3.b(qs.b.F, h0VarA0, 0);
                            androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(850203865, true, new a(strB, jT), h0VarA0, 54);
                            androidx.compose.runtime.internal.g gVarE2 = androidx.compose.runtime.internal.a0.e(282231642, true, new b(strB2, jT), h0VarA0, 54);
                            androidx.compose.runtime.internal.g gVarE3 = androidx.compose.runtime.internal.a0.e(-320655704, true, new c(jT), h0VarA0, 54);
                            Locale localeA = c4.a(h0VarA0, 0);
                            int i17 = (458752 & i13) | (i13 & 14) | 905969664 | (i13 & org.objectweb.asm.w.Y1) | (i13 & 896) | (i13 & 7168) | (57344 & i13);
                            int i18 = ((i13 >> 12) & 896) | 6;
                            int i19 = i14;
                            androidx.compose.ui.g0 g0Var5 = g0Var4;
                            long j12 = jT;
                            saVar.e(l12, l13, i19, b8Var, g0Var5, j12, strB, strB2, gVarE, gVarE2, gVarE3, localeA, h0VarA0, i17, i18);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            j11 = j12;
                            g0Var3 = g0Var5;
                        } else {
                            h0VarA0.E();
                            g0Var3 = g0Var2;
                            j11 = jT;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ra
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return sa.i(this.f26739a, l10, l11, i10, b8Var, g0Var3, j11, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 1572864;
                    saVar = this;
                    if (h0VarA0.r((599187 & i13) != 599186, i13 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                g0Var2 = g0Var;
                if ((196608 & i11) != 0) {
                }
                if ((i12 & 64) != 0) {
                }
                saVar = this;
                if (h0VarA0.r((599187 & i13) != 599186, i13 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            i14 = i10;
            if ((i12 & 8) != 0) {
            }
            i15 = i12 & 16;
            if (i15 != 0) {
            }
            g0Var2 = g0Var;
            if ((196608 & i11) != 0) {
            }
            if ((i12 & 64) != 0) {
            }
            saVar = this;
            if (h0VarA0.r((599187 & i13) != 599186, i13 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        l13 = l11;
        if ((i12 & 4) == 0) {
        }
        i14 = i10;
        if ((i12 & 8) != 0) {
        }
        i15 = i12 & 16;
        if (i15 != 0) {
        }
        g0Var2 = g0Var;
        if ((196608 & i11) != 0) {
        }
        if ((i12 & 64) != 0) {
        }
        saVar = this;
        if (h0VarA0.r((599187 & i13) != 599186, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(final int i10, @qd.m androidx.compose.ui.g0 g0Var, long j10, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        long jA;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final long j11;
        androidx.compose.runtime.o7 o7VarC0;
        long j12;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(694693107);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (h0VarA0.T(i10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i14 = i12 & 2;
        if (i14 == 0) {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i12 & 4) == 0) {
                    jA = j10;
                    int i15 = h0VarA0.U(jA) ? 256 : 128;
                    i13 |= i15;
                } else {
                    jA = j10;
                }
                i13 |= i15;
            } else {
                jA = j10;
            }
            if (h0VarA0.r((i13 & org.objectweb.asm.w.H2) == 146, i13 & 1)) {
                h0Var2 = h0VarA0;
                h0Var2.E();
                g0Var3 = g0Var2;
                j11 = jA;
            } else {
                h0VarA0.u0();
                if ((i11 & 1) == 0 || h0VarA0.H()) {
                    androidx.compose.ui.g0 g0Var5 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i12 & 4) != 0) {
                        jA = y7.f29124a.i(h0VarA0, 6).A();
                        i13 &= -897;
                    }
                    j12 = jA;
                    g0Var4 = g0Var5;
                } else {
                    h0VarA0.E();
                    if ((i12 & 4) != 0) {
                        i13 &= -897;
                    }
                    j12 = jA;
                    g0Var4 = g0Var2;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(694693107, i13, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerTitle (DateRangePicker.kt:371)");
                }
                hd.f22490b.getClass();
                if (i10 == hd.f22491c) {
                    h0VarA0.N(1880154051);
                    q50.t(androidx.compose.material3.internal.m3.b(qs.b.J, h0VarA0, 0), g0Var4, j12, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0VarA0, i13 & 1008, 0, 262136);
                    h0Var2 = h0VarA0;
                    h0Var2.J();
                } else {
                    h0Var2 = h0VarA0;
                    if (i10 == hd.f22492d) {
                        h0Var2.N(1880161282);
                        q50.t(androidx.compose.material3.internal.m3.b(qs.b.D, h0Var2, 0), g0Var4, j12, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var2, i13 & 1008, 0, 262136);
                        h0Var2.J();
                    } else {
                        h0Var2.N(-1844364305);
                        h0Var2.J();
                    }
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var3 = g0Var4;
                j11 = j12;
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.qa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return sa.k(this.f26403a, i10, g0Var3, j11, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i13 |= 48;
        g0Var2 = g0Var;
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if (h0VarA0.r((i13 & org.objectweb.asm.w.H2) == 146, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }
}