package androidx.compose.material3;

import androidx.compose.material3.qs;
import androidx.profileinstaller.n;
import com.amap.api.services.core.AMapException;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: DatePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u008b\u0002\u0010\"\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u00072\b\b\u0002\u0010\u001c\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00072\b\b\u0002\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010\u001f\u001a\u00020\u00072\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0004\b\"\u0010#J+\u0010)\u001a\u00020(2\b\b\u0002\u0010%\u001a\u00020$2\b\b\u0002\u0010&\u001a\u00020$2\b\b\u0002\u0010'\u001a\u00020$¢\u0006\u0004\b)\u0010*J+\u00101\u001a\u0002002\u0006\u0010,\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020-2\b\b\u0002\u0010/\u001a\u00020\u0007H\u0007¢\u0006\u0004\b1\u00102J=\u00106\u001a\u0002002\b\u00104\u001a\u0004\u0018\u0001032\u0006\u0010,\u001a\u00020+2\u0006\u00105\u001a\u00020(2\b\b\u0002\u0010.\u001a\u00020-2\b\b\u0002\u0010/\u001a\u00020\u0007H\u0007¢\u0006\u0004\b6\u00107J'\u0010>\u001a\u00020=2\u0006\u00109\u001a\u0002082\u000e\b\u0002\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:H\u0001¢\u0006\u0004\b>\u0010?R\u0017\u0010E\u001a\u00020@8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010K\u001a\u00020F8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010P\u001a\u00020L8\u0006¢\u0006\f\n\u0004\b6\u0010M\u001a\u0004\bN\u0010OR\u0014\u0010S\u001a\u00020$8\u0006X\u0086T¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010U\u001a\u00020$8\u0006X\u0086T¢\u0006\u0006\n\u0004\bT\u0010RR\u0014\u0010V\u001a\u00020$8\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010RR\u0018\u0010Z\u001a\u00020\u0004*\u00020W8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bX\u0010YR\u0011\u0010^\u001a\u00020[8G¢\u0006\u0006\u001a\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Landroidx/compose/material3/y7;", "", "<init>", "()V", "Landroidx/compose/material3/u7;", "i", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/u7;", "Landroidx/compose/ui/graphics/h2;", "containerColor", "titleContentColor", "headlineContentColor", "weekdayContentColor", "subheadContentColor", "navigationContentColor", "yearContentColor", "disabledYearContentColor", "currentYearContentColor", "selectedYearContentColor", "disabledSelectedYearContentColor", "selectedYearContainerColor", "disabledSelectedYearContainerColor", "dayContentColor", "disabledDayContentColor", "selectedDayContentColor", "disabledSelectedDayContentColor", "selectedDayContainerColor", "disabledSelectedDayContainerColor", "todayContentColor", "todayDateBorderColor", "dayInSelectionRangeContentColor", "dayInSelectionRangeContainerColor", "dividerColor", "Landroidx/compose/material3/j40;", "dateTextFieldColors", "j", "(JJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/material3/j40;Landroidx/compose/runtime/h0;IIII)Landroidx/compose/material3/u7;", "", "yearSelectionSkeleton", "selectedDateSkeleton", "selectedDateDescriptionSkeleton", "Landroidx/compose/material3/b8;", "k", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroidx/compose/material3/b8;", "Landroidx/compose/material3/hd;", "displayMode", "Landroidx/compose/ui/g0;", "modifier", "contentColor", "", "g", "(ILandroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V", "", "selectedDateMillis", "dateFormatter", "d", "(Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V", "Landroidx/compose/foundation/lazy/o1;", "lazyListState", "Landroidx/compose/animation/core/g0;", "", "decayAnimationSpec", "Landroidx/compose/foundation/gestures/y2;", "r", "(Landroidx/compose/foundation/lazy/o1;Landroidx/compose/animation/core/g0;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/gestures/y2;", "Lkotlin/ranges/IntRange;", "b", "Lkotlin/ranges/IntRange;", "q", "()Lkotlin/ranges/IntRange;", "YearRange", "Landroidx/compose/ui/unit/i;", "c", "F", "p", "()F", "TonalElevation", "Landroidx/compose/material3/xw;", "Landroidx/compose/material3/xw;", "m", "()Landroidx/compose/material3/xw;", "AllDates", "e", "Ljava/lang/String;", "YearMonthSkeleton", "f", "YearAbbrMonthDaySkeleton", "YearMonthWeekdayDaySkeleton", "Landroidx/compose/material3/o6;", "n", "(Landroidx/compose/material3/o6;Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/u7;", "defaultDatePickerColors", "Landroidx/compose/ui/graphics/j5;", "o", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;", "shape", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 4 DatePicker.jvm.kt\nandroidx/compose/material3/DatePicker_jvmKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n1#2:2306\n87#3:2307\n126#3:2308\n114#3:2309\n138#3:2310\n90#3:2311\n129#3:2312\n111#3:2313\n135#3:2314\n35#4:2315\n1282#5,6:2316\n1282#5,6:2322\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerDefaults\n*L\n654#1:2307\n660#1:2308\n696#1:2309\n697#1:2310\n704#1:2311\n705#1:2312\n712#1:2313\n713#1:2314\n710#1:2315\n722#1:2316,6\n745#1:2322,6\n*E\n"})
public final class y7 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f29131h = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final String f29128e = "yMMMM";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final String f29129f = "yMMMd";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final String f29130g = "yMMMMEEEEd";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final y7 f29124a = new y7();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final IntRange f29125b = new IntRange(AMapException.f71899s3, AMapException.A3, 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f29126c = c0.e0.f67017a.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final xw f29127d = new a();

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/material3/y7$a", "Landroidx/compose/material3/xw;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements xw {
        a() {
        }
    }

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/material3/y7$b", "Landroidx/compose/foundation/gestures/snapping/n;", "", "velocity", "decayOffset", "b", "(FF)F", "a", "(F)F", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements androidx.compose.foundation.gestures.snapping.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ androidx.compose.foundation.gestures.snapping.n f29132a;

        b(androidx.compose.foundation.gestures.snapping.n nVar) {
            this.f29132a = nVar;
        }

        @Override // androidx.compose.foundation.gestures.snapping.n
        public float a(float f10) {
            return this.f29132a.a(f10);
        }

        @Override // androidx.compose.foundation.gestures.snapping.n
        public float b(float f10, float f11) {
            return 0.0f;
        }
    }

    private y7() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.k.f35977b.getClass();
        androidx.compose.ui.semantics.h0.O1(k0Var, androidx.compose.ui.semantics.k.f35978c);
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(y7 y7Var, Long l10, int i10, b8 b8Var, androidx.compose.ui.g0 g0Var, long j10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        y7Var.d(l10, i10, b8Var, g0Var, j10, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(y7 y7Var, int i10, androidx.compose.ui.g0 g0Var, long j10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        y7Var.g(i10, g0Var, j10, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    public static b8 l(y7 y7Var, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "yMMMM";
        }
        if ((i10 & 2) != 0) {
            str2 = "yMMMd";
        }
        if ((i10 & 4) != 0) {
            str3 = "yMMMMEEEEd";
        }
        y7Var.getClass();
        return new c8(str, str2, str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c5  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(@qd.m Long l10, final int i10, @qd.l b8 b8Var, @qd.m androidx.compose.ui.g0 g0Var, long j10, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        long jT;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final long j11;
        androidx.compose.runtime.o7 o7VarC0;
        int i14;
        long j12;
        androidx.compose.ui.g0 g0Var4;
        final Long l11 = l10;
        final b8 b8Var2 = b8Var;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1913724796);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (h0VarA0.M(l11) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= h0VarA0.T(i10) ? 32 : 16;
        }
        if ((i12 & 4) != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            i13 |= (i11 & 512) == 0 ? h0VarA0.M(b8Var2) : h0VarA0.t0(b8Var2) ? 256 : 128;
        }
        int i15 = i12 & 8;
        if (i15 == 0) {
            if ((i11 & 3072) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
            }
            if ((i11 & 24576) != 0) {
                if ((i12 & 16) == 0) {
                    jT = j10;
                    int i16 = h0VarA0.U(jT) ? 16384 : 8192;
                    i13 |= i16;
                } else {
                    jT = j10;
                }
                i13 |= i16;
            } else {
                jT = j10;
            }
            if ((i12 & 32) == 0) {
                i13 |= n.c.f61245m;
            } else if ((i11 & n.c.f61245m) == 0) {
                i13 |= h0VarA0.M(this) ? 131072 : 65536;
            }
            if (h0VarA0.r((74899 & i13) == 74898, i13 & 1)) {
                h0Var2 = h0VarA0;
                h0Var2.E();
                g0Var3 = g0Var2;
                j11 = jT;
            } else {
                h0VarA0.u0();
                if ((i11 & 1) == 0 || h0VarA0.H()) {
                    androidx.compose.ui.g0 g0Var5 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i12 & 16) != 0) {
                        jT = i(h0VarA0, (i13 >> 15) & 14).t();
                        i13 &= -57345;
                    }
                    i14 = i13;
                    j12 = jT;
                    g0Var4 = g0Var5;
                } else {
                    h0VarA0.E();
                    if ((i12 & 16) != 0) {
                        i13 &= -57345;
                    }
                    i14 = i13;
                    j12 = jT;
                    g0Var4 = g0Var2;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1913724796, i14, -1, "androidx.compose.material3.DatePickerDefaults.DatePickerHeadline (DatePicker.kt:684)");
                }
                Locale localeA = c4.a(h0VarA0, 0);
                String strB = b8.b(b8Var, l11, localeA, false, 4, null);
                b8Var2 = b8Var;
                l11 = l11;
                String strC = b8Var2.c(l11, localeA, true);
                String strB2 = "";
                if (strC == null) {
                    h0VarA0.N(380185931);
                    hd.f22490b.getClass();
                    if (i10 == hd.f22491c) {
                        h0VarA0.N(843549871);
                        strC = androidx.compose.material3.internal.m3.b(qs.b.f26545q, h0VarA0, 0);
                        h0VarA0.J();
                    } else {
                        if (i10 == hd.f22492d) {
                            h0VarA0.N(843552842);
                            strC = androidx.compose.material3.internal.m3.b(qs.b.f26537l, h0VarA0, 0);
                            h0VarA0.J();
                        } else {
                            h0VarA0.N(380407362);
                            h0VarA0.J();
                            strC = "";
                        }
                    }
                    h0VarA0.J();
                } else {
                    h0VarA0.N(843542258);
                    h0VarA0.J();
                }
                if (strB == null) {
                    h0VarA0.N(380507587);
                    hd.f22490b.getClass();
                    if (i10 == hd.f22491c) {
                        h0VarA0.N(843560257);
                        strB = androidx.compose.material3.internal.m3.b(qs.b.f26541n, h0VarA0, 0);
                        h0VarA0.J();
                    } else {
                        if (i10 == hd.f22492d) {
                            h0VarA0.N(843562784);
                            strB = androidx.compose.material3.internal.m3.b(qs.b.f26525f, h0VarA0, 0);
                            h0VarA0.J();
                        } else {
                            h0VarA0.N(380705954);
                            h0VarA0.J();
                            strB = "";
                        }
                    }
                    h0VarA0.J();
                } else {
                    h0VarA0.N(843557408);
                    h0VarA0.J();
                }
                hd.f22490b.getClass();
                if (i10 == hd.f22491c) {
                    h0VarA0.N(843570444);
                    strB2 = androidx.compose.material3.internal.m3.b(qs.b.f26543o, h0VarA0, 0);
                    h0VarA0.J();
                } else {
                    if (i10 == hd.f22492d) {
                        h0VarA0.N(843573323);
                        strB2 = androidx.compose.material3.internal.m3.b(qs.b.f26527g, h0VarA0, 0);
                        h0VarA0.J();
                    } else {
                        h0VarA0.N(381043234);
                        h0VarA0.J();
                    }
                }
                final String str = String.format(strB2, Arrays.copyOf(new Object[]{strC}, 1));
                boolean zM = h0VarA0.M(str);
                Object objR0 = h0VarA0.r0();
                if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new Function1() { // from class: androidx.compose.material3.v7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return y7.e(str, (androidx.compose.ui.semantics.k0) obj);
                        }
                    };
                    h0VarA0.h0(objR0);
                }
                h0Var2 = h0VarA0;
                androidx.compose.ui.g0 g0Var6 = g0Var4;
                q50.t(strB, androidx.compose.ui.semantics.y.f(g0Var4, false, (Function1) objR0, 1, null), j12, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, h0Var2, (i14 >> 6) & 896, 24576, 245752);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var3 = g0Var6;
                j11 = j12;
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.w7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return y7.f(this.f28396a, l11, i10, b8Var2, g0Var3, j11, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i13 |= 3072;
        g0Var2 = g0Var;
        if ((i11 & 24576) != 0) {
        }
        if ((i12 & 32) == 0) {
        }
        if (h0VarA0.r((74899 & i13) == 74898, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(final int i10, @qd.m androidx.compose.ui.g0 g0Var, long j10, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        long j11;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final long j12;
        androidx.compose.runtime.o7 o7VarC0;
        long j13;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-390880814);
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
                    j11 = j10;
                    int i15 = h0VarA0.U(j11) ? 256 : 128;
                    i13 |= i15;
                } else {
                    j11 = j10;
                }
                i13 |= i15;
            } else {
                j11 = j10;
            }
            if ((i12 & 8) == 0) {
                i13 |= 3072;
            } else if ((i11 & 3072) == 0) {
                i13 |= h0VarA0.M(this) ? 2048 : 1024;
            }
            if (h0VarA0.r((i13 & 1171) == 1170, i13 & 1)) {
                h0Var2 = h0VarA0;
                h0Var2.E();
                g0Var3 = g0Var2;
                j12 = j11;
            } else {
                h0VarA0.u0();
                if ((i11 & 1) == 0 || h0VarA0.H()) {
                    androidx.compose.ui.g0 g0Var5 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i12 & 4) != 0) {
                        long jA = i(h0VarA0, (i13 >> 9) & 14).A();
                        i13 &= -897;
                        j13 = jA;
                    } else {
                        j13 = j11;
                    }
                    g0Var4 = g0Var5;
                } else {
                    h0VarA0.E();
                    if ((i12 & 4) != 0) {
                        i13 &= -897;
                    }
                    j13 = j11;
                    g0Var4 = g0Var2;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-390880814, i13, -1, "androidx.compose.material3.DatePickerDefaults.DatePickerTitle (DatePicker.kt:649)");
                }
                hd.f22490b.getClass();
                if (i10 == hd.f22491c) {
                    h0VarA0.N(-1974299164);
                    q50.t(androidx.compose.material3.internal.m3.b(qs.b.f26554z, h0VarA0, 0), g0Var4, j13, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0VarA0, i13 & 1008, 0, 262136);
                    h0Var2 = h0VarA0;
                    h0Var2.J();
                } else {
                    h0Var2 = h0VarA0;
                    if (i10 == hd.f22492d) {
                        h0Var2.N(-1974291869);
                        q50.t(androidx.compose.material3.internal.m3.b(qs.b.f26539m, h0Var2, 0), g0Var4, j13, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var2, i13 & 1008, 0, 262136);
                        h0Var2.J();
                    } else {
                        h0Var2.N(-1073325776);
                        h0Var2.J();
                    }
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var3 = g0Var4;
                j12 = j13;
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.x7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return y7.h(this.f28823a, i10, g0Var3, j12, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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
        if ((i12 & 8) == 0) {
        }
        if (h0VarA0.r((i13 & 1171) == 1170, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    @qd.l
    @androidx.compose.runtime.q
    public final u7 i(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-275219611, i10, -1, "androidx.compose.material3.DatePickerDefaults.colors (DatePicker.kt:447)");
        }
        u7 u7VarN = n(qj.f26453a.a(h0Var, 6), h0Var, (i10 << 3) & org.objectweb.asm.w.Y1);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return u7VarN;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final u7 j(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, @qd.m j40 j40Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12, int i13) {
        long j34;
        long j35;
        long j36;
        long j37;
        long j38;
        long j39;
        long j40;
        long j41;
        long j42;
        long j43;
        long j44;
        long j45;
        long j46;
        long j47;
        long j48;
        long j49;
        long j50;
        long j51;
        long j52;
        long j53;
        long j54;
        long j55;
        long j56;
        long j57;
        long j58;
        long j59;
        if ((i13 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j34 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j34 = j10;
        }
        if ((i13 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j35 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j35 = j11;
        }
        if ((i13 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j36 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j36 = j12;
        }
        if ((i13 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j37 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j37 = j13;
        }
        if ((i13 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j38 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j38 = j14;
        }
        if ((i13 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j39 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j39 = j15;
        }
        if ((i13 & 64) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j40 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j40 = j16;
        }
        long j60 = j34;
        if ((i13 & 128) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j41 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j41 = j17;
        }
        long j61 = j41;
        if ((i13 & 256) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j42 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j42 = j18;
        }
        long j62 = j42;
        if ((i13 & 512) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j43 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j43 = j19;
        }
        long j63 = j43;
        if ((i13 & 1024) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j44 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j44 = j20;
        }
        long j64 = j44;
        if ((i13 & 2048) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j45 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j45 = j21;
        }
        long j65 = j45;
        if ((i13 & 4096) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j46 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j46 = j22;
        }
        long j66 = j46;
        if ((i13 & 8192) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j47 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j47 = j23;
        }
        long j67 = j47;
        if ((i13 & 16384) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j48 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j48 = j24;
        }
        if ((i13 & 32768) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j49 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j49 = j25;
        }
        if ((i13 & 65536) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j50 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j50 = j26;
        }
        if ((i13 & 131072) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j51 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j51 = j27;
        }
        if ((i13 & 262144) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j52 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j52 = j28;
        }
        if ((i13 & 524288) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j53 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j53 = j29;
        }
        if ((i13 & 1048576) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j54 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j54 = j30;
        }
        if ((i13 & 2097152) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j55 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j55 = j31;
        }
        if ((i13 & 4194304) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j56 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j56 = j32;
        }
        if ((i13 & 8388608) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j57 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j57 = j33;
        }
        j40 j40Var2 = (i13 & 16777216) != 0 ? null : j40Var;
        if (androidx.compose.runtime.j0.G()) {
            j58 = j48;
            j59 = j35;
            androidx.compose.runtime.j0.Q(1991626358, i10, i11, "androidx.compose.material3.DatePickerDefaults.colors (DatePicker.kt:516)");
        } else {
            j58 = j48;
            j59 = j35;
        }
        u7 u7VarB = n(qj.f26453a.a(h0Var, 6), h0Var, (i12 >> 12) & org.objectweb.asm.w.Y1).b(j60, j59, j36, j37, j38, j39, j40, j61, j62, j63, j64, j65, j66, j67, j58, j49, j50, j51, j52, j53, j54, j56, j55, j57, j40Var2);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return u7VarB;
    }

    @qd.l
    public final b8 k(@qd.l String str, @qd.l String str2, @qd.l String str3) {
        return new c8(str, str2, str3);
    }

    @qd.l
    public final xw m() {
        return f29127d;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getDefaultDatePickerColors")
    public final u7 n(@qd.l o6 o6Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1180555308, i10, -1, "androidx.compose.material3.DatePickerDefaults.<get-defaultDatePickerColors> (DatePicker.kt:546)");
        }
        u7 u7VarL = o6Var.l();
        if (u7VarL == null) {
            h0Var.N(642416503);
            c0.x xVar = c0.x.f68207a;
            u7 u7Var = new u7(r6.o(o6Var, xVar.a()), r6.o(o6Var, xVar.w()), r6.o(o6Var, xVar.u()), r6.o(o6Var, xVar.R()), r6.o(o6Var, xVar.F()), o6Var.w0(), r6.o(o6Var, xVar.Q()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, xVar.Q()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, xVar.q()), r6.o(o6Var, xVar.M()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, xVar.M()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, xVar.L()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, xVar.L()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, xVar.r()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, xVar.r()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, xVar.k()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, xVar.k()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, xVar.j()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, xVar.j()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, xVar.q()), r6.o(o6Var, xVar.o()), r6.o(o6Var, xVar.y()), r6.o(o6Var, xVar.H()), r6.o(o6Var, c0.z.f68439a.a()), nq.f25238a.o(o6Var, h0Var, (i10 & 14) | 48), null);
            o6Var.e1(u7Var);
            h0Var.J();
            u7VarL = u7Var;
        } else {
            h0Var.N(642290457);
            h0Var.J();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return u7VarL;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getShape")
    public final androidx.compose.ui.graphics.j5 o(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(700927667, i10, -1, "androidx.compose.material3.DatePickerDefaults.<get-shape> (DatePicker.kt:770)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.x.f68207a.d(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    public final float p() {
        return f29126c;
    }

    @qd.l
    public final IntRange q() {
        return f29125b;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.foundation.gestures.y2 r(@qd.l androidx.compose.foundation.lazy.o1 o1Var, @qd.m androidx.compose.animation.core.g0<Float> g0Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            g0Var = androidx.compose.animation.core.i0.d(0.0f, 0.0f, 3, null);
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2036003494, i10, -1, "androidx.compose.material3.DatePickerDefaults.rememberSnapFlingBehavior (DatePicker.kt:741)");
        }
        androidx.compose.animation.core.z0 z0VarB = jm.b(c0.h1.DefaultEffects, h0Var, 6);
        boolean zM = ((((i10 & 14) ^ 6) > 4 && h0Var.M(o1Var)) || (i10 & 6) == 4) | h0Var.M(g0Var);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = androidx.compose.foundation.gestures.snapping.m.t(new b(androidx.compose.foundation.gestures.snapping.f.b(o1Var, null, 2, null)), g0Var, z0VarB);
            h0Var.h0(objR0);
        }
        androidx.compose.foundation.gestures.l5 l5Var = (androidx.compose.foundation.gestures.l5) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return l5Var;
    }
}