package androidx.compose.material3;

import androidx.compose.material3.cb;
import androidx.compose.material3.qs;
import androidx.compose.runtime.h0;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.profileinstaller.n;
import com.amap.api.services.core.AMapException;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: DateRangePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ay\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\u0015\b\u0002\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aQ\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a[\u0010\"\u001a\u00020\u00002\n\u0010!\u001a\u00060\u001fj\u0002` 2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\"\u0010#\u001aÄ\u0001\u00103\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u00132\b\u0010%\u001a\u0004\u0018\u00010\u00132\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00192:\u0010-\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\t0(2!\u00100\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\t0.2\u0006\u00102\u001a\u0002012\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0003¢\u0006\u0004\b3\u00104\u001a²\u0001\u00105\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u00132\b\u0010%\u001a\u0004\u0018\u00010\u00132\u0006\u0010&\u001a\u00020\u00132:\u0010-\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\t0(2!\u00100\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\t0.2\u0006\u00102\u001a\u0002012\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b5\u00106\u001a²\u0001\u00109\u001a\u00020\t2\u0006\u00108\u001a\u0002072\b\u0010$\u001a\u0004\u0018\u00010\u00132\b\u0010%\u001a\u0004\u0018\u00010\u00132:\u0010-\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\t0(2!\u00100\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\t0.2\u0006\u00102\u001a\u0002012\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b9\u0010:\u001ag\u0010>\u001a\u00020\t2\u0006\u0010;\u001a\u00020\u00132\b\u0010<\u001a\u0004\u0018\u00010\u00132\b\u0010=\u001a\u0004\u0018\u00010\u00132:\u0010-\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\t0(H\u0002¢\u0006\u0004\b>\u0010?\u001a#\u0010E\u001a\u00020\t*\u00020@2\u0006\u0010B\u001a\u00020A2\u0006\u0010D\u001a\u00020CH\u0000¢\u0006\u0004\bE\u0010F\u001a5\u0010N\u001a\b\u0012\u0004\u0012\u00020M0L2\u0006\u0010\u0001\u001a\u0002072\u0006\u0010H\u001a\u00020G2\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020IH\u0002¢\u0006\u0004\bN\u0010O\"\u001a\u0010U\u001a\u00020P8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0014\u0010W\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010R\"\u0014\u0010Y\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010R\"\u0014\u0010]\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006^"}, d2 = {"Landroidx/compose/material3/kb;", "state", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/material3/b8;", "dateFormatter", "Landroidx/compose/material3/u7;", "colors", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "title", "headline", "", "showModeToggle", "Landroidx/compose/ui/focus/k0;", "focusRequester", "i", "(Landroidx/compose/material3/kb;Landroidx/compose/ui/g0;Landroidx/compose/material3/b8;Landroidx/compose/material3/u7;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/focus/k0;Landroidx/compose/runtime/h0;II)V", "", "initialSelectedStartDateMillis", "initialSelectedEndDateMillis", "initialDisplayedMonthMillis", "Lkotlin/ranges/IntRange;", "yearRange", "Landroidx/compose/material3/hd;", "initialDisplayMode", "Landroidx/compose/material3/xw;", "selectableDates", "E", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/xw;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/kb;", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "m", "(Ljava/util/Locale;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/xw;)Landroidx/compose/material3/kb;", "selectedStartDateMillis", "selectedEndDateMillis", "displayedMonthMillis", "displayMode", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "startDateMillis", "endDateMillis", "onDatesSelectionChange", "Lkotlin/Function1;", "monthInMillis", "onDisplayedMonthChange", "Landroidx/compose/material3/internal/h1;", "calendarModel", "o", "(Ljava/lang/Long;Ljava/lang/Long;JILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/ui/focus/k0;Landroidx/compose/runtime/h0;II)V", "k", "(Ljava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/foundation/lazy/o1;", "lazyListState", "r", "(Landroidx/compose/foundation/lazy/o1;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/runtime/h0;I)V", "dateInMillis", "currentStartDateMillis", "currentEndDateMillis", "G", "(JLjava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/graphics/drawscope/c;", "Landroidx/compose/material3/yw;", "selectedRangeInfo", "Landroidx/compose/ui/graphics/h2;", "color", "C", "(Landroidx/compose/ui/graphics/drawscope/c;Landroidx/compose/material3/yw;J)V", "Lkotlinx/coroutines/r0;", "coroutineScope", "", "scrollUpLabel", "scrollDownLabel", "", "Landroidx/compose/ui/semantics/g;", "z", "(Landroidx/compose/foundation/lazy/o1;Lkotlinx/coroutines/r0;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "Landroidx/compose/foundation/layout/g8;", "a", "Landroidx/compose/foundation/layout/g8;", "D", "()Landroidx/compose/foundation/layout/g8;", "CalendarMonthSubheadPadding", "b", "DateRangePickerTitlePadding", "c", "DateRangePickerHeadlinePadding", "Landroidx/compose/ui/unit/i;", "d", "F", "HeaderHeightOffset", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDateRangePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 11 IntOffset.kt\nandroidx/compose/ui/unit/IntOffset\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 13 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 14 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1118:1\n1282#2,6:1119\n1282#2,6:1125\n1282#2,6:1131\n1282#2,6:1138\n1282#2,6:1144\n1282#2,6:1150\n1282#2,6:1197\n1282#2,6:1203\n52#3:1137\n87#4:1156\n84#4,9:1157\n94#4:1196\n79#5,6:1166\n86#5,3:1181\n89#5,2:1190\n93#5:1195\n347#6,9:1172\n356#6,3:1192\n4206#7,6:1184\n57#8:1209\n57#8:1218\n57#8:1221\n57#8:1228\n57#8:1239\n57#8:1246\n57#8:1253\n60#9:1210\n60#9:1219\n60#9:1222\n53#9,3:1225\n60#9:1229\n53#9,3:1232\n53#9,3:1236\n60#9:1240\n53#9,3:1243\n60#9:1247\n53#9,3:1250\n60#9:1254\n53#9,3:1257\n22#10:1211\n22#10:1220\n22#10:1223\n22#10:1230\n22#10:1241\n22#10:1248\n22#10:1255\n61#11,3:1212\n61#11,3:1215\n30#12:1224\n30#12:1235\n30#12:1249\n33#13:1231\n33#13:1242\n33#13:1256\n113#14:1260\n113#14:1261\n113#14:1262\n113#14:1263\n*S KotlinDebug\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerKt\n*L\n103#1:1119,6\n123#1:1125,6\n126#1:1131,6\n286#1:1138,6\n717#1:1144,6\n771#1:1150,6\n816#1:1197,6\n900#1:1203,6\n152#1:1137\n779#1:1156\n779#1:1157,9\n779#1:1196\n779#1:1166,6\n779#1:1181,3\n779#1:1190,2\n779#1:1195\n779#1:1172,9\n779#1:1192,3\n779#1:1184,6\n1018#1:1209\n1039#1:1218\n1040#1:1221\n1053#1:1228\n1065#1:1239\n1069#1:1246\n1075#1:1253\n1018#1:1210\n1039#1:1219\n1040#1:1222\n1046#1:1225,3\n1053#1:1229\n1048#1:1232,3\n1064#1:1236,3\n1065#1:1240\n1065#1:1243,3\n1069#1:1247\n1072#1:1250,3\n1075#1:1254\n1074#1:1257,3\n1018#1:1211\n1039#1:1220\n1040#1:1223\n1053#1:1230\n1065#1:1241\n1069#1:1248\n1075#1:1255\n1020#1:1212,3\n1021#1:1215,3\n1046#1:1224\n1064#1:1235\n1072#1:1249\n1048#1:1231\n1065#1:1242\n1074#1:1256\n931#1:1260\n1110#1:1261\n1112#1:1262\n1117#1:1263\n*E\n"})
public final class cb {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f21043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f21044c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f21042a = androidx.compose.foundation.layout.d8.j(24, 20, 0.0f, 8, 4, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f21045d = 60;

    /* JADX INFO: compiled from: DateRangePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kb f21046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u7 f21047b;

        a(kb kbVar, u7 u7Var) {
            this.f21046a = kbVar;
            this.f21047b = u7Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-803011924, i10, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:105)");
            }
            sa.f27111a.j(this.f21046a.e(), androidx.compose.foundation.layout.d8.q(androidx.compose.ui.g0.O, cb.f21043b), this.f21047b.A(), h0Var, 3120, 0);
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
        final /* synthetic */ kb f21048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b8 f21049b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ u7 f21050c;

        b(kb kbVar, b8 b8Var, u7 u7Var) {
            this.f21048a = kbVar;
            this.f21049b = b8Var;
            this.f21050c = u7Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-331385278, i10, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:112)");
            }
            sa.f27111a.f(this.f21048a.k(), this.f21048a.h(), this.f21048a.e(), this.f21049b, androidx.compose.foundation.layout.d8.q(androidx.compose.ui.g0.O, cb.f21044c), this.f21050c.t(), h0Var, 1597440, 0);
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
    @SourceDebugExtension({"SMAP\nDateRangePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerKt$DateRangePicker$5\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1118:1\n1282#2,6:1119\n*S KotlinDebug\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerKt$DateRangePicker$5\n*L\n143#1:1119,6\n*E\n"})
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kb f21051a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u7 f21052b;

        c(kb kbVar, u7 u7Var) {
            this.f21051a = kbVar;
            this.f21052b = u7Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(kb kbVar, hd hdVar) {
            kbVar.d(hdVar.i());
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
                androidx.compose.runtime.j0.Q(1343236786, i10, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:139)");
            }
            androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.d8.q(androidx.compose.ui.g0.O, l9.T0());
            int iE = this.f21051a.e();
            boolean zM = h0Var.M(this.f21051a);
            final kb kbVar = this.f21051a;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.db
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return cb.c.h(kbVar, (hd) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            l9.c0(g0VarQ, iE, (Function1) objR0, this.f21052b, h0Var, 6);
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

    /* JADX INFO: compiled from: DateRangePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDateRangePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerKt$DateRangePicker$6\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1118:1\n1282#2,6:1119\n1282#2,6:1125\n*S KotlinDebug\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerKt$DateRangePicker$6\n*L\n160#1:1119,6\n171#1:1125,6\n*E\n"})
    static final class d implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kb f21053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.h1 f21054b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b8 f21055c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ u7 f21056d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.focus.k0 f21057e;

        d(kb kbVar, androidx.compose.material3.internal.h1 h1Var, b8 b8Var, u7 u7Var, androidx.compose.ui.focus.k0 k0Var) {
            this.f21053a = kbVar;
            this.f21054b = h1Var;
            this.f21055c = b8Var;
            this.f21056d = u7Var;
            this.f21057e = k0Var;
        }

        public static Unit e(kb kbVar, long j10) {
            kbVar.a(j10);
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit i(kb kbVar, Long l10, Long l11) {
            try {
                kbVar.i(l10, l11);
            } catch (IllegalArgumentException unused) {
            }
            return Unit.f107790a;
        }

        private static final Unit j(kb kbVar, long j10) {
            kbVar.a(j10);
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void h(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(684885105, i10, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:154)");
            }
            Long lK = this.f21053a.k();
            Long lH = this.f21053a.h();
            long jF = this.f21053a.f();
            int iE = this.f21053a.e();
            boolean zM = h0Var.M(this.f21053a);
            final kb kbVar = this.f21053a;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function2() { // from class: androidx.compose.material3.eb
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return cb.d.i(kbVar, (Long) obj, (Long) obj2);
                    }
                };
                h0Var.h0(objR0);
            }
            Function2 function2 = (Function2) objR0;
            boolean zM2 = h0Var.M(this.f21053a);
            final kb kbVar2 = this.f21053a;
            Object objR02 = h0Var.r0();
            if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new Function1() { // from class: androidx.compose.material3.fb
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        kbVar2.a(((Long) obj).longValue());
                        return Unit.f107790a;
                    }
                };
                h0Var.h0(objR02);
            }
            cb.o(lK, lH, jF, iE, function2, (Function1) objR02, this.f21054b, this.f21053a.c(), this.f21055c, this.f21053a.b(), this.f21056d, this.f21057e, h0Var, 0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            h(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: DateRangePicker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DateRangePickerKt$DateRangePickerContent$1$1", f = "DateRangePicker.kt", i = {}, l = {775}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21058a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.lazy.o1 f21059b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f21060c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(androidx.compose.foundation.lazy.o1 o1Var, int i10, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f21059b = o1Var;
            this.f21060c = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f21059b, this.f21060c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f21058a;
            if (i10 == 0) {
                ResultKt.n(obj);
                int I = this.f21059b.I();
                int i11 = this.f21060c;
                if (I != i11) {
                    androidx.compose.foundation.lazy.o1 o1Var = this.f21059b;
                    this.f21058a = 1;
                    if (androidx.compose.foundation.lazy.o1.k0(o1Var, i11, 0, this, 2, null) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: DateRangePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class f implements Function3<hd, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Long f21061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Long f21062b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f21063c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<Long, Long, Unit> f21064d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<Long, Unit> f21065e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.h1 f21066f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ IntRange f21067g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ b8 f21068h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ xw f21069i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ u7 f21070j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.focus.k0 f21071k;

        /* JADX WARN: Multi-variable type inference failed */
        f(Long l10, Long l11, long j10, Function2<? super Long, ? super Long, Unit> function2, Function1<? super Long, Unit> function1, androidx.compose.material3.internal.h1 h1Var, IntRange intRange, b8 b8Var, xw xwVar, u7 u7Var, androidx.compose.ui.focus.k0 k0Var) {
            this.f21061a = l10;
            this.f21062b = l11;
            this.f21063c = j10;
            this.f21064d = function2;
            this.f21065e = function1;
            this.f21066f = h1Var;
            this.f21067g = intRange;
            this.f21068h = b8Var;
            this.f21069i = xwVar;
            this.f21070j = u7Var;
            this.f21071k = k0Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(int i10, androidx.compose.runtime.h0 h0Var, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = i11 | (h0Var.T(i10) ? 4 : 2);
            } else {
                i12 = i11;
            }
            if (!h0Var.r((i12 & 19) != 18, i12 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-773828161, i12, -1, "androidx.compose.material3.SwitchableDateEntryContent.<anonymous> (DateRangePicker.kt:721)");
            }
            hd.f22490b.getClass();
            if (i10 == hd.f22491c) {
                h0Var.N(-619517270);
                cb.k(this.f21061a, this.f21062b, this.f21063c, this.f21064d, this.f21065e, this.f21066f, this.f21067g, this.f21068h, this.f21069i, this.f21070j, h0Var, 0);
                h0Var.J();
            } else if (i10 == hd.f22492d) {
                h0Var.N(-619495944);
                ka.d(this.f21061a, this.f21062b, this.f21064d, this.f21066f, this.f21067g, this.f21068h, this.f21069i, this.f21070j, this.f21071k, h0Var, 0);
                h0Var.J();
            } else {
                h0Var.N(-2023979101);
                h0Var.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(hd hdVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(hdVar.i(), h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: DateRangePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDateRangePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerKt$VerticalMonthsList$1\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,1118:1\n607#2:1119\n604#2,6:1120\n1282#3,3:1126\n1285#3,3:1130\n1282#3,6:1135\n1282#3,6:1141\n1282#3,6:1147\n605#4:1129\n168#5:1133\n165#5:1134\n*S KotlinDebug\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerKt$VerticalMonthsList$1\n*L\n823#1:1119\n823#1:1120,6\n823#1:1126,3\n823#1:1130,3\n829#1:1135,6\n850#1:1141,6\n854#1:1147,6\n823#1:1129\n824#1:1133\n825#1:1134\n*E\n"})
    static final class g implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Long f21072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Long f21073b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<Long, Long, Unit> f21074c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.lazy.o1 f21075d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ IntRange f21076e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.h1 f21077f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.l1 f21078g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ b8 f21079h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ u7 f21080i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.g1 f21081j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ xw f21082k;

        /* JADX INFO: compiled from: DateRangePicker.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nDateRangePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerKt$VerticalMonthsList$1$2$1$1\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1118:1\n87#2:1119\n84#2,9:1120\n94#2:1165\n79#3,6:1129\n86#3,3:1144\n89#3,2:1153\n93#3:1164\n347#4,9:1135\n356#4:1155\n357#4,2:1162\n4206#5,6:1147\n1282#6,6:1156\n*S KotlinDebug\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerKt$VerticalMonthsList$1$2$1$1\n*L\n857#1:1119\n857#1:1120,9\n857#1:1165\n857#1:1129,6\n857#1:1144,3\n857#1:1153,2\n857#1:1164\n857#1:1135,9\n857#1:1155\n857#1:1162,2\n857#1:1147,6\n873#1:1156,6\n*E\n"})
        static final class a implements Function4<androidx.compose.foundation.lazy.i, Integer, androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.material3.internal.h1 f21083a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.material3.internal.l1 f21084b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Long f21085c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Long f21086d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Function1<Long, Unit> f21087e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ androidx.compose.material3.internal.g1 f21088f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ b8 f21089g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ xw f21090h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ u7 f21091i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ List<androidx.compose.ui.semantics.g> f21092j;

            /* JADX INFO: renamed from: androidx.compose.material3.cb$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DateRangePicker.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nDateRangePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerKt$VerticalMonthsList$1$2$1$1$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1118:1\n1282#2,6:1119\n*S KotlinDebug\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerKt$VerticalMonthsList$1$2$1$1$1$1\n*L\n867#1:1119,6\n*E\n"})
            static final class C0158a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ b8 f21093a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ androidx.compose.material3.internal.l1 f21094b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ androidx.compose.material3.internal.h1 f21095c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ List<androidx.compose.ui.semantics.g> f21096d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ u7 f21097e;

                C0158a(b8 b8Var, androidx.compose.material3.internal.l1 l1Var, androidx.compose.material3.internal.h1 h1Var, List<androidx.compose.ui.semantics.g> list, u7 u7Var) {
                    this.f21093a = b8Var;
                    this.f21094b = l1Var;
                    this.f21095c = h1Var;
                    this.f21096d = list;
                    this.f21097e = u7Var;
                }

                public static Unit d(List list, androidx.compose.ui.semantics.k0 k0Var) {
                    androidx.compose.ui.semantics.h0.F1(k0Var, list);
                    return Unit.f107790a;
                }

                private static final Unit h(List list, androidx.compose.ui.semantics.k0 k0Var) {
                    androidx.compose.ui.semantics.h0.F1(k0Var, list);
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
                        androidx.compose.runtime.j0.Q(-577031469, i10, -1, "androidx.compose.material3.VerticalMonthsList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DateRangePicker.kt:858)");
                    }
                    String strA = this.f21093a.a(Long.valueOf(this.f21094b.m()), this.f21095c.l());
                    if (strA == null) {
                        strA = "-";
                    }
                    androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.d8.q(androidx.compose.ui.g0.O, cb.D());
                    boolean zT0 = h0Var.t0(this.f21096d);
                    final List<androidx.compose.ui.semantics.g> list = this.f21096d;
                    Object objR0 = h0Var.r0();
                    if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR0 = new Function1() { // from class: androidx.compose.material3.jb
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                androidx.compose.ui.semantics.h0.F1((androidx.compose.ui.semantics.k0) obj, list);
                                return Unit.f107790a;
                            }
                        };
                        h0Var.h0(objR0);
                    }
                    q50.t(strA, androidx.compose.ui.semantics.y.f(g0VarQ, false, (Function1) objR0, 1, null), this.f21097e.z(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 262136);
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

            /* JADX WARN: Multi-variable type inference failed */
            a(androidx.compose.material3.internal.h1 h1Var, androidx.compose.material3.internal.l1 l1Var, Long l10, Long l11, Function1<? super Long, Unit> function1, androidx.compose.material3.internal.g1 g1Var, b8 b8Var, xw xwVar, u7 u7Var, List<androidx.compose.ui.semantics.g> list) {
                this.f21083a = h1Var;
                this.f21084b = l1Var;
                this.f21085c = l10;
                this.f21086d = l11;
                this.f21087e = function1;
                this.f21088f = g1Var;
                this.f21089g = b8Var;
                this.f21090h = xwVar;
                this.f21091i = u7Var;
                this.f21092j = list;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit H(androidx.compose.foundation.lazy.i iVar, Integer num, androidx.compose.runtime.h0 h0Var, Integer num2) {
                d(iVar, num.intValue(), h0Var, num2.intValue());
                return Unit.f107790a;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.foundation.lazy.i iVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
                int i12;
                yw ywVar;
                if ((i11 & 6) == 0) {
                    i12 = i11 | (h0Var.M(iVar) ? 4 : 2);
                } else {
                    i12 = i11;
                }
                if ((i11 & 48) == 0) {
                    i12 |= h0Var.T(i10) ? 32 : 16;
                }
                if (!h0Var.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(682334170, i12, -1, "androidx.compose.material3.VerticalMonthsList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DateRangePicker.kt:855)");
                }
                androidx.compose.material3.internal.l1 l1VarT = this.f21083a.t(this.f21084b, i10);
                androidx.compose.ui.g0 g0VarD = androidx.compose.foundation.lazy.i.d(iVar, androidx.compose.ui.g0.O, 0.0f, 1, null);
                Long l10 = this.f21085c;
                Long l11 = this.f21086d;
                Function1<Long, Unit> function1 = this.f21087e;
                androidx.compose.material3.internal.g1 g1Var = this.f21088f;
                b8 b8Var = this.f21089g;
                xw xwVar = this.f21090h;
                u7 u7Var = this.f21091i;
                androidx.compose.material3.internal.h1 h1Var = this.f21083a;
                List<androidx.compose.ui.semantics.g> list = this.f21092j;
                androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.u(), h0Var, 0);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarD);
                g.a aVar = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar.b();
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
                Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarB, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
                q50.o(ma0.e(c0.x.f68207a.G(), h0Var, 6), androidx.compose.runtime.internal.a0.e(-577031469, true, new C0158a(b8Var, l1VarT, h1Var, list, u7Var), h0Var, 54), h0Var, 48);
                if (l10 == null || l11 == null) {
                    h0Var.N(186488258);
                    h0Var.J();
                    ywVar = null;
                } else {
                    h0Var.N(185956701);
                    boolean zM = h0Var.M(l10) | h0Var.M(l11);
                    Object objR0 = h0Var.r0();
                    if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR0 = yw.f29241e.a(l1VarT, h1Var.f(l10.longValue()), h1Var.f(l11.longValue()));
                        h0Var.h0(objR0);
                    }
                    h0Var.J();
                    ywVar = (yw) objR0;
                }
                l9.i0(l1VarT, function1, g1Var.k(), l10, l11, ywVar, b8Var, xwVar, u7Var, h1Var.l(), h0Var, 0);
                h0Var.y();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        g(Long l10, Long l11, Function2<? super Long, ? super Long, Unit> function2, androidx.compose.foundation.lazy.o1 o1Var, IntRange intRange, androidx.compose.material3.internal.h1 h1Var, androidx.compose.material3.internal.l1 l1Var, b8 b8Var, u7 u7Var, androidx.compose.material3.internal.g1 g1Var, xw xwVar) {
            this.f21072a = l10;
            this.f21073b = l11;
            this.f21074c = function2;
            this.f21075d = o1Var;
            this.f21076e = intRange;
            this.f21077f = h1Var;
            this.f21078g = l1Var;
            this.f21079h = b8Var;
            this.f21080i = u7Var;
            this.f21081j = g1Var;
            this.f21082k = xwVar;
        }

        public static /* synthetic */ float e() {
            return 0.0f;
        }

        public static /* synthetic */ float h() {
            return 0.0f;
        }

        public static Unit i(Long l10, Long l11, Function2 function2, long j10) {
            cb.G(j10, l10, l11, function2);
            return Unit.f107790a;
        }

        private static final Unit n(Long l10, Long l11, Function2 function2, long j10) {
            cb.G(j10, l10, l11, function2);
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit o(androidx.compose.ui.semantics.k0 k0Var) {
            androidx.compose.ui.semantics.h0.o2(k0Var, new androidx.compose.ui.semantics.p(new w9(), new w9(), false, 4, null));
            return Unit.f107790a;
        }

        private static final float q() {
            return 0.0f;
        }

        private static final float w() {
            return 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit z(IntRange intRange, androidx.compose.material3.internal.h1 h1Var, androidx.compose.material3.internal.l1 l1Var, Long l10, Long l11, Function1 function1, androidx.compose.material3.internal.g1 g1Var, b8 b8Var, xw xwVar, u7 u7Var, List list, androidx.compose.foundation.lazy.b1 b1Var) {
            androidx.compose.foundation.lazy.b1.h(b1Var, l9.W0(intRange), null, null, new androidx.compose.runtime.internal.z(682334170, true, new a(h1Var, l1Var, l10, l11, function1, g1Var, b8Var, xwVar, u7Var, list)), 6, null);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            l(h0Var, num.intValue());
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void l(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1090773432, i10, -1, "androidx.compose.material3.VerticalMonthsList.<anonymous> (DateRangePicker.kt:822)");
            }
            Object objR0 = h0Var.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0Var);
                h0Var.h0(objR0);
            }
            kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
            String strB = androidx.compose.material3.internal.m3.b(qs.b.H, h0Var, 0);
            String strB2 = androidx.compose.material3.internal.m3.b(qs.b.G, h0Var, 0);
            boolean zM = h0Var.M(this.f21072a) | h0Var.M(this.f21073b) | h0Var.M(this.f21074c);
            final Long l10 = this.f21072a;
            final Long l11 = this.f21073b;
            final Function2<Long, Long, Unit> function2 = this.f21074c;
            Object objR02 = h0Var.r0();
            if (zM || objR02 == aVar.a()) {
                objR02 = new Function1() { // from class: androidx.compose.material3.gb
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        cb.G(((Long) obj).longValue(), l10, l11, function2);
                        return Unit.f107790a;
                    }
                };
                h0Var.h0(objR02);
            }
            final Function1 function1 = (Function1) objR02;
            final List listZ = cb.z(this.f21075d, r0Var, strB, strB2);
            g0.a aVar2 = androidx.compose.ui.g0.O;
            Object objR03 = h0Var.r0();
            if (objR03 == aVar.a()) {
                objR03 = new hb();
                h0Var.h0(objR03);
            }
            androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(aVar2, false, (Function1) objR03, 1, null);
            androidx.compose.foundation.lazy.o1 o1Var = this.f21075d;
            boolean zT0 = h0Var.t0(this.f21076e) | h0Var.t0(this.f21077f) | h0Var.M(this.f21078g) | h0Var.t0(this.f21079h) | h0Var.t0(listZ) | h0Var.M(this.f21080i) | h0Var.M(this.f21072a) | h0Var.M(this.f21073b) | h0Var.M(function1) | h0Var.M(this.f21081j) | h0Var.M(this.f21082k);
            final IntRange intRange = this.f21076e;
            final androidx.compose.material3.internal.h1 h1Var = this.f21077f;
            final androidx.compose.material3.internal.l1 l1Var = this.f21078g;
            final Long l12 = this.f21072a;
            final Long l13 = this.f21073b;
            final androidx.compose.material3.internal.g1 g1Var = this.f21081j;
            final b8 b8Var = this.f21079h;
            final xw xwVar = this.f21082k;
            final u7 u7Var = this.f21080i;
            Object objR04 = h0Var.r0();
            if (zT0 || objR04 == aVar.a()) {
                Object obj = new Function1() { // from class: androidx.compose.material3.ib
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return cb.g.z(intRange, h1Var, l1Var, l12, l13, function1, g1Var, b8Var, xwVar, u7Var, listZ, (androidx.compose.foundation.lazy.b1) obj2);
                    }
                };
                h0Var.h0(obj);
                objR04 = obj;
            }
            androidx.compose.foundation.lazy.h.h(g0VarF, o1Var, null, false, null, null, null, false, null, (Function1) objR04, h0Var, 0, v.g.f39486p);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    /* JADX INFO: compiled from: DateRangePicker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$2$1", f = "DateRangePicker.kt", i = {}, l = {v.b.f39384k}, m = "invokeSuspend", n = {}, s = {})
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.lazy.o1 f21099b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<Long, Unit> f21100c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.h1 f21101d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ IntRange f21102e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        h(androidx.compose.foundation.lazy.o1 o1Var, Function1<? super Long, Unit> function1, androidx.compose.material3.internal.h1 h1Var, IntRange intRange, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f21099b = o1Var;
            this.f21100c = function1;
            this.f21101d = h1Var;
            this.f21102e = intRange;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f21099b, this.f21100c, this.f21101d, this.f21102e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f21098a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.lazy.o1 o1Var = this.f21099b;
                Function1<Long, Unit> function1 = this.f21100c;
                androidx.compose.material3.internal.h1 h1Var = this.f21101d;
                IntRange intRange = this.f21102e;
                this.f21098a = 1;
                if (l9.Z0(o1Var, function1, h1Var, intRange, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((h) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: DateRangePicker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollDownAction$1$1", f = "DateRangePicker.kt", i = {}, l = {AMapException.Z2}, m = "invokeSuspend", n = {}, s = {})
    static final class i extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.lazy.o1 f21104b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(androidx.compose.foundation.lazy.o1 o1Var, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f21104b = o1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f21104b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f21103a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.lazy.o1 o1Var = this.f21104b;
                int I = o1Var.I() + 1;
                this.f21103a = 1;
                if (androidx.compose.foundation.lazy.o1.k0(o1Var, I, 0, this, 2, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((i) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: DateRangePicker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollUpAction$1$1", f = "DateRangePicker.kt", i = {}, l = {1092}, m = "invokeSuspend", n = {}, s = {})
    static final class j extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21105a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.lazy.o1 f21106b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(androidx.compose.foundation.lazy.o1 o1Var, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f21106b = o1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f21106b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f21105a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.lazy.o1 o1Var = this.f21106b;
                int I = o1Var.I() - 1;
                this.f21105a = 1;
                if (androidx.compose.foundation.lazy.o1.k0(o1Var, I, 0, this, 2, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((j) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    static {
        float f10 = 64;
        float f11 = 12;
        f21043b = androidx.compose.foundation.layout.d8.j(f10, 0.0f, f11, 0.0f, 10, null);
        f21044c = androidx.compose.foundation.layout.d8.j(f10, 0.0f, f11, f11, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A(androidx.compose.foundation.lazy.o1 o1Var, kotlinx.coroutines.r0 r0Var) {
        if (!o1Var.l()) {
            return false;
        }
        kotlinx.coroutines.k.f(r0Var, null, null, new j(o1Var, null), 3, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(androidx.compose.foundation.lazy.o1 o1Var, kotlinx.coroutines.r0 r0Var) {
        if (!o1Var.g()) {
            return false;
        }
        kotlinx.coroutines.k.f(r0Var, null, null, new i(o1Var, null), 3, null);
        return true;
    }

    public static final void C(@qd.l androidx.compose.ui.graphics.drawscope.c cVar, @qd.l yw ywVar, long j10) {
        float fVa = cVar.va(l9.V0());
        float fVa2 = cVar.va(l9.V0());
        float fVa3 = cVar.va(c0.x.f68207a.l());
        float f10 = 2;
        float f11 = (fVa2 - fVa3) / f10;
        float f12 = 7;
        float fA = bb.a(f12, fVa, Float.intBitsToFloat((int) (cVar.e() >> 32)), f12);
        long jC = ywVar.c();
        int i10 = (int) (jC >> 32);
        int i11 = (int) (jC & 4294967295L);
        long jB = ywVar.b();
        int i12 = (int) (jB >> 32);
        int i13 = (int) (jB & 4294967295L);
        float f13 = fVa + fA;
        float f14 = fA / f10;
        float fIntBitsToFloat = (i10 * f13) + (ywVar.a() ? fVa / f10 : 0.0f) + f14;
        float f15 = (i11 * fVa2) + f11;
        float f16 = i12 * f13;
        if (ywVar.d()) {
            fVa /= f10;
        }
        float fIntBitsToFloat2 = f16 + fVa + f14;
        float f17 = (i13 * fVa2) + f11;
        boolean z10 = cVar.getLayoutDirection() == androidx.compose.ui.unit.x.Rtl;
        if (z10) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (cVar.e() >> 32)) - fIntBitsToFloat;
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (cVar.e() >> 32)) - fIntBitsToFloat2;
        }
        float fIntBitsToFloat3 = fIntBitsToFloat2;
        androidx.compose.ui.graphics.drawscope.f.e5(cVar, j10, (((long) Float.floatToRawIntBits(f15)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), (((long) Float.floatToRawIntBits(i11 == i13 ? fIntBitsToFloat3 - fIntBitsToFloat : z10 ? -fIntBitsToFloat : Float.intBitsToFloat((int) (cVar.e() >> 32)) - fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fVa3)) & 4294967295L), 0.0f, null, null, 0, 120, null);
        if (i11 != i13) {
            for (int i14 = (i13 - i11) - 1; i14 > 0; i14--) {
                androidx.compose.ui.graphics.drawscope.f.e5(cVar, j10, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((i14 * fVa2) + f15)) & 4294967295L), (((long) Float.floatToRawIntBits(fVa3)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (cVar.e() >> 32)))) << 32), 0.0f, null, null, 0, 120, null);
            }
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(cVar.getLayoutDirection() != androidx.compose.ui.unit.x.Ltr ? Float.intBitsToFloat((int) (cVar.e() >> 32)) : 0.0f)) << 32) | (((long) Float.floatToRawIntBits(f17)) & 4294967295L);
            if (z10) {
                fIntBitsToFloat3 -= Float.intBitsToFloat((int) (cVar.e() >> 32));
            }
            androidx.compose.ui.graphics.drawscope.f.e5(cVar, j10, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(fVa3)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32), 0.0f, null, null, 0, 120, null);
        }
    }

    @qd.l
    public static final androidx.compose.foundation.layout.g8 D() {
        return f21042a;
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final kb E(@qd.m Long l10, @qd.m Long l11, @qd.m Long l12, @qd.m IntRange intRange, int i10, @qd.m xw xwVar, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        final int i13;
        final Long l13 = (i12 & 1) != 0 ? null : l10;
        final Long l14 = (i12 & 2) != 0 ? null : l11;
        final Long l15 = (i12 & 4) != 0 ? l13 : l12;
        final IntRange intRangeQ = (i12 & 8) != 0 ? y7.f29124a.q() : intRange;
        if ((i12 & 16) != 0) {
            hd.f22490b.getClass();
            i13 = hd.f22491c;
        } else {
            i13 = i10;
        }
        final xw xwVarM = (i12 & 32) != 0 ? y7.f29124a.m() : xwVar;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2012087461, i11, -1, "androidx.compose.material3.rememberDateRangePickerState (DateRangePicker.kt:283)");
        }
        final Locale localeA = c4.a(h0Var, 0);
        Object[] objArr = new Object[0];
        androidx.compose.runtime.saveable.d0<nb, Object> d0VarC = nb.f25156j.c(xwVarM, localeA);
        boolean z10 = true;
        boolean zT0 = ((((i11 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(l14)) || (i11 & 48) == 32) | ((((i11 & 14) ^ 6) > 4 && h0Var.M(l13)) || (i11 & 6) == 4) | ((((i11 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0Var.M(l15)) || (i11 & androidx.media3.exoplayer.i5.R0) == 256) | h0Var.t0(intRangeQ) | ((((57344 & i11) ^ 24576) > 16384 && h0Var.T(i13)) || (i11 & 24576) == 16384);
        if ((((458752 & i11) ^ n.c.f61245m) <= 131072 || !h0Var.M(xwVarM)) && (i11 & n.c.f61245m) != 131072) {
            z10 = false;
        }
        boolean zT02 = zT0 | z10 | h0Var.t0(localeA);
        Object objR0 = h0Var.r0();
        if (zT02 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            Object obj = new Function0() { // from class: androidx.compose.material3.xa
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return cb.F(l13, l14, l15, intRangeQ, i13, xwVarM, localeA);
                }
            };
            h0Var.h0(obj);
            objR0 = obj;
        }
        nb nbVar = (nb) androidx.compose.runtime.saveable.j.l(objArr, d0VarC, (Function0) objR0, h0Var, 0);
        nbVar.m(xwVarM);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return nbVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nb F(Long l10, Long l11, Long l12, IntRange intRange, int i10, xw xwVar, Locale locale) {
        return new nb(l10, l11, l12, intRange, i10, xwVar, locale, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(long j10, Long l10, Long l11, Function2<? super Long, ? super Long, Unit> function2) {
        if ((l10 == null && l11 == null) || (l10 != null && l11 != null)) {
            function2.invoke(Long.valueOf(j10), null);
        } else if (l10 == null || j10 < l10.longValue()) {
            function2.invoke(Long.valueOf(j10), null);
        } else {
            function2.invoke(l10, Long.valueOf(j10));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0104  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(@qd.l final kb kbVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m b8 b8Var, @qd.m u7 u7Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, boolean z10, @qd.m androidx.compose.ui.focus.k0 k0Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        u7 u7Var2;
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2E;
        int i14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        int i15;
        boolean z11;
        int i16;
        androidx.compose.runtime.h0 h0Var2;
        final b8 b8Var2;
        final androidx.compose.ui.focus.k0 k0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final u7 u7Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        final boolean z12;
        androidx.compose.runtime.o7 o7VarC0;
        b8 b8Var3;
        u7 u7VarI;
        int i17;
        boolean z13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        boolean z14;
        u7 u7Var4;
        androidx.compose.ui.g0 g0Var4;
        int i18;
        androidx.compose.ui.focus.k0 k0Var3;
        b8 b8Var4;
        androidx.compose.runtime.internal.g gVarE;
        int i19;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1969726368);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(kbVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i20 = i11 & 2;
        if (i20 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                if ((i11 & 4) != 0) {
                    i19 = 128;
                    i12 |= i19;
                } else {
                    if ((i10 & 512) == 0 ? h0VarA0.M(b8Var) : h0VarA0.t0(b8Var)) {
                        i19 = 256;
                    }
                    i12 |= i19;
                }
            }
            if ((i10 & 3072) != 0) {
                if ((i11 & 8) == 0) {
                    u7Var2 = u7Var;
                    int i21 = h0VarA0.M(u7Var2) ? 2048 : 1024;
                    i12 |= i21;
                } else {
                    u7Var2 = u7Var;
                }
                i12 |= i21;
            } else {
                u7Var2 = u7Var;
            }
            i13 = i11 & 16;
            if (i13 == 0) {
                i12 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    function2E = function2;
                    i12 |= h0VarA0.t0(function2E) ? 16384 : 8192;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((196608 & i10) == 0) {
                        function23 = function22;
                        i12 |= h0VarA0.t0(function23) ? 131072 : 65536;
                    }
                    i15 = i11 & 64;
                    if (i15 != 0) {
                        if ((1572864 & i10) == 0) {
                            z11 = z10;
                            i12 |= h0VarA0.P(z11) ? 1048576 : 524288;
                        }
                        i16 = i11 & 128;
                        if (i16 != 0) {
                            i12 |= 12582912;
                        } else if ((i10 & 12582912) == 0) {
                            i12 |= h0VarA0.M(k0Var) ? 8388608 : 4194304;
                        }
                        if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                if (i20 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if ((i11 & 4) != 0) {
                                    Object objR0 = h0VarA0.r0();
                                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = y7.l(y7.f29124a, null, null, null, 7, null);
                                        h0VarA0.h0(objR0);
                                    }
                                    b8Var3 = (b8) objR0;
                                    i12 &= -897;
                                } else {
                                    b8Var3 = b8Var;
                                }
                                if ((i11 & 8) != 0) {
                                    u7VarI = y7.f29124a.i(h0VarA0, 6);
                                    i12 &= -7169;
                                } else {
                                    u7VarI = u7Var2;
                                }
                                if (i13 != 0) {
                                    i17 = 54;
                                    function2E = androidx.compose.runtime.internal.a0.e(-803011924, true, new a(kbVar, u7VarI), h0VarA0, 54);
                                    z13 = true;
                                } else {
                                    i17 = 54;
                                    z13 = true;
                                }
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2E2 = i14 != 0 ? androidx.compose.runtime.internal.a0.e(-331385278, z13, new b(kbVar, b8Var3, u7VarI), h0VarA0, i17) : function23;
                                if (i15 != 0) {
                                    z11 = true;
                                }
                                if (i16 != 0) {
                                    Object objR02 = h0VarA0.r0();
                                    if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR02 = new androidx.compose.ui.focus.k0();
                                        h0VarA0.h0(objR02);
                                    }
                                    int i22 = i12;
                                    k0Var3 = (androidx.compose.ui.focus.k0) objR02;
                                    z14 = z11;
                                    u7Var4 = u7VarI;
                                    i18 = i22;
                                    function23 = function2E2;
                                    function25 = function2E;
                                    g0Var4 = g0Var2;
                                } else {
                                    function23 = function2E2;
                                    function25 = function2E;
                                    z14 = z11;
                                    u7Var4 = u7VarI;
                                    g0Var4 = g0Var2;
                                    i18 = i12;
                                    k0Var3 = k0Var;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i11 & 4) != 0) {
                                    i12 &= -897;
                                }
                                if ((i11 & 8) != 0) {
                                    i12 &= -7169;
                                }
                                b8Var3 = b8Var;
                                i18 = i12;
                                function25 = function2E;
                                z14 = z11;
                                k0Var3 = k0Var;
                                g0Var4 = g0Var2;
                                u7Var4 = u7Var2;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1969726368, i18, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:123)");
                            }
                            boolean zM = h0VarA0.M(kbVar.getLocale());
                            Object objR03 = h0VarA0.r0();
                            if (zM || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR03 = kbVar instanceof m2 ? ((m2) kbVar).l() : new androidx.compose.material3.internal.i1(kbVar.getLocale());
                                h0VarA0.h0(objR03);
                            }
                            androidx.compose.material3.internal.h1 h1Var = (androidx.compose.material3.internal.h1) objR03;
                            if (z14) {
                                h0VarA0.N(-2018438858);
                                b8Var4 = b8Var3;
                                gVarE = androidx.compose.runtime.internal.a0.e(1343236786, true, new c(kbVar, u7Var4), h0VarA0, 54);
                                h0VarA0.J();
                            } else {
                                b8Var4 = b8Var3;
                                h0VarA0.N(-2018051234);
                                h0VarA0.J();
                                gVarE = null;
                            }
                            androidx.compose.runtime.internal.g gVar = gVarE;
                            c0.x xVar = c0.x.f68207a;
                            androidx.compose.ui.text.v4 v4VarE = ma0.e(xVar.E(), h0VarA0, 6);
                            float fD = xVar.D() - f21045d;
                            androidx.compose.ui.focus.k0 k0Var4 = k0Var3;
                            b8 b8Var5 = b8Var4;
                            int i23 = i18 >> 9;
                            h0Var2 = h0VarA0;
                            l9.I(g0Var4, function25, function23, gVar, u7Var4, v4VarE, fD, androidx.compose.runtime.internal.a0.e(684885105, true, new d(kbVar, h1Var, b8Var4, u7Var4, k0Var4), h0VarA0, 54), h0Var2, ((i18 >> 3) & 14) | 14155776 | (i23 & org.objectweb.asm.w.Y1) | (i23 & 896) | ((i18 << 3) & 57344));
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            b8Var2 = b8Var5;
                            k0Var2 = k0Var4;
                            z12 = z14;
                            g0Var3 = g0Var4;
                            function24 = function25;
                            u7Var3 = u7Var4;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            b8Var2 = b8Var;
                            k0Var2 = k0Var;
                            g0Var3 = g0Var2;
                            u7Var3 = u7Var2;
                            function24 = function2E;
                            z12 = z11;
                        }
                        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26 = function23;
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ab
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return cb.j(kbVar, g0Var3, b8Var2, u7Var3, function24, function26, z12, k0Var2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 1572864;
                    z11 = z10;
                    i16 = i11 & 128;
                    if (i16 != 0) {
                    }
                    if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
                    }
                    final Function2 function262 = function23;
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function23 = function22;
                i15 = i11 & 64;
                if (i15 != 0) {
                }
                z11 = z10;
                i16 = i11 & 128;
                if (i16 != 0) {
                }
                if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
                }
                final Function2 function2622 = function23;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            function2E = function2;
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            function23 = function22;
            i15 = i11 & 64;
            if (i15 != 0) {
            }
            z11 = z10;
            i16 = i11 & 128;
            if (i16 != 0) {
            }
            if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
            }
            final Function2 function26222 = function23;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
        }
        if ((i10 & 3072) != 0) {
        }
        i13 = i11 & 16;
        if (i13 == 0) {
        }
        function2E = function2;
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        function23 = function22;
        i15 = i11 & 64;
        if (i15 != 0) {
        }
        z11 = z10;
        i16 = i11 & 128;
        if (i16 != 0) {
        }
        if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
        }
        final Function2 function262222 = function23;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(kb kbVar, androidx.compose.ui.g0 g0Var, b8 b8Var, u7 u7Var, Function2 function2, Function2 function22, boolean z10, androidx.compose.ui.focus.k0 k0Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        i(kbVar, g0Var, b8Var, u7Var, function2, function22, z10, k0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void k(final Long l10, final Long l11, final long j10, final Function2<? super Long, ? super Long, Unit> function2, final Function1<? super Long, Unit> function1, final androidx.compose.material3.internal.h1 h1Var, final IntRange intRange, final b8 b8Var, final xw xwVar, final u7 u7Var, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        Long l12;
        Function2<? super Long, ? super Long, Unit> function22;
        Function1<? super Long, Unit> function12;
        xw xwVar2;
        Object obj;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-787063721);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(l10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            l12 = l11;
            i11 |= h0VarA0.M(l12) ? 32 : 16;
        } else {
            l12 = l11;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.U(j10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            function22 = function2;
            i11 |= h0VarA0.t0(function22) ? 2048 : 1024;
        } else {
            function22 = function2;
        }
        if ((i10 & 24576) == 0) {
            function12 = function1;
            i11 |= h0VarA0.t0(function12) ? 16384 : 8192;
        } else {
            function12 = function1;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.t0(h1Var) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.t0(intRange) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= (16777216 & i10) == 0 ? h0VarA0.M(b8Var) : h0VarA0.t0(b8Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            xwVar2 = xwVar;
            i11 |= h0VarA0.M(xwVar2) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        } else {
            xwVar2 = xwVar;
        }
        if ((i10 & 805306368) == 0) {
            i11 |= h0VarA0.M(u7Var) ? 536870912 : 268435456;
        }
        if (h0VarA0.r((i11 & 306783379) != 306783378, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-787063721, i11, -1, "androidx.compose.material3.DateRangePickerContent (DateRangePicker.kt:764)");
            }
            int iO = h1Var.n(j10).o(intRange);
            if (iO < 0) {
                iO = 0;
            }
            androidx.compose.foundation.lazy.o1 o1VarF = androidx.compose.foundation.lazy.t1.f(iO, 0, h0VarA0, 0, 2);
            Integer numValueOf = Integer.valueOf(iO);
            boolean zM = h0VarA0.M(o1VarF) | h0VarA0.T(iO);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                obj = null;
                objR0 = new e(o1VarF, iO, null);
                h0VarA0.h0(objR0);
            } else {
                obj = null;
            }
            androidx.compose.runtime.y1.i(numValueOf, (Function2) objR0, h0VarA0, 0);
            androidx.compose.ui.g0 g0VarU = androidx.compose.foundation.layout.d8.u(androidx.compose.ui.g0.O, l9.S0(), 0.0f, 2, obj);
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.u(), h0VarA0, 0);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarU);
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
            Function2 function2A = androidx.compose.material.n.a(aVar, h0VarA0, f1VarB, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
            l9.x0(u7Var, h1Var, h0VarA0, ((i11 >> 27) & 14) | ((i11 >> 12) & org.objectweb.asm.w.Y1));
            r(o1VarF, l10, l12, function22, function12, h1Var, intRange, b8Var, xwVar2, u7Var, h0VarA0, ((i11 << 3) & 1008) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | (29360128 & i11) | (234881024 & i11) | (1879048192 & i11));
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ya
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return cb.l(l10, l11, j10, function2, function1, h1Var, intRange, b8Var, xwVar, u7Var, i10, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Long l10, Long l11, long j10, Function2 function2, Function1 function1, androidx.compose.material3.internal.h1 h1Var, IntRange intRange, b8 b8Var, xw xwVar, u7 u7Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        k(l10, l11, j10, function2, function1, h1Var, intRange, b8Var, xwVar, u7Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @qd.l
    public static final kb m(@qd.l Locale locale, @qd.m Long l10, @qd.m Long l11, @qd.m Long l12, @qd.l IntRange intRange, int i10, @qd.l xw xwVar) {
        return new nb(l10, l11, l12, intRange, i10, xwVar, locale, null);
    }

    public static kb n(Locale locale, Long l10, Long l11, Long l12, IntRange intRange, int i10, xw xwVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            l10 = null;
        }
        if ((i11 & 4) != 0) {
            l11 = null;
        }
        if ((i11 & 8) != 0) {
            l12 = l10;
        }
        if ((i11 & 16) != 0) {
            intRange = y7.f29124a.q();
        }
        if ((i11 & 32) != 0) {
            hd.f22490b.getClass();
            i10 = hd.f22491c;
        }
        if ((i11 & 64) != 0) {
            xwVar = y7.f29124a.m();
        }
        return m(locale, l10, l11, l12, intRange, i10, xwVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void o(final Long l10, final Long l11, final long j10, final int i10, final Function2<? super Long, ? super Long, Unit> function2, final Function1<? super Long, Unit> function1, final androidx.compose.material3.internal.h1 h1Var, final IntRange intRange, final b8 b8Var, final xw xwVar, final u7 u7Var, final androidx.compose.ui.focus.k0 k0Var, androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        Long l12;
        Function2<? super Long, ? super Long, Unit> function22;
        Function1<? super Long, Unit> function12;
        int i14;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(621028059);
        if ((i11 & 6) == 0) {
            i13 = (h0VarA0.M(l10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            l12 = l11;
            i13 |= h0VarA0.M(l12) ? 32 : 16;
        } else {
            l12 = l11;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            i13 |= h0VarA0.U(j10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= h0VarA0.T(i10) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            function22 = function2;
            i13 |= h0VarA0.t0(function22) ? 16384 : 8192;
        } else {
            function22 = function2;
        }
        if ((196608 & i11) == 0) {
            function12 = function1;
            i13 |= h0VarA0.t0(function12) ? 131072 : 65536;
        } else {
            function12 = function1;
        }
        if ((i11 & 1572864) == 0) {
            i13 |= h0VarA0.t0(h1Var) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i13 |= h0VarA0.t0(intRange) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= (i11 & 134217728) == 0 ? h0VarA0.M(b8Var) : h0VarA0.t0(b8Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((i11 & 805306368) == 0) {
            i13 |= h0VarA0.M(xwVar) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i14 = i12 | (h0VarA0.M(u7Var) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= h0VarA0.M(k0Var) ? 32 : 16;
        }
        int i15 = i14;
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i15 & 19) == 18) ? false : true, i13 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(621028059, i13, i15, "androidx.compose.material3.SwitchableDateEntryContent (DateRangePicker.kt:708)");
            }
            androidx.compose.animation.core.z0 z0VarB = jm.b(c0.h1.FastEffects, h0VarA0, 6);
            g0.a aVar = androidx.compose.ui.g0.O;
            Object objR0 = h0VarA0.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new ta();
                h0VarA0.h0(objR0);
            }
            h0Var2 = h0VarA0;
            androidx.compose.animation.g0.b(hd.c(i10), androidx.compose.ui.semantics.y.f(aVar, false, (Function1) objR0, 1, null), z0VarB, null, androidx.compose.runtime.internal.a0.e(-773828161, true, new f(l10, l12, j10, function22, function12, h1Var, intRange, b8Var, xwVar, u7Var, k0Var), h0VarA0, 54), h0Var2, ((i13 >> 9) & 14) | 24576, 8);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ua
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return cb.q(l10, l11, j10, i10, function2, function1, h1Var, intRange, b8Var, xwVar, u7Var, k0Var, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.B1(k0Var, true);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Long l10, Long l11, long j10, int i10, Function2 function2, Function1 function1, androidx.compose.material3.internal.h1 h1Var, IntRange intRange, b8 b8Var, xw xwVar, u7 u7Var, androidx.compose.ui.focus.k0 k0Var, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        o(l10, l11, j10, i10, function2, function1, h1Var, intRange, b8Var, xwVar, u7Var, k0Var, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void r(androidx.compose.foundation.lazy.o1 o1Var, final Long l10, final Long l11, final Function2<? super Long, ? super Long, Unit> function2, final Function1<? super Long, Unit> function1, final androidx.compose.material3.internal.h1 h1Var, final IntRange intRange, final b8 b8Var, final xw xwVar, final u7 u7Var, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        Long l12;
        Long l13;
        Function2<? super Long, ? super Long, Unit> function22;
        Object hVar;
        final androidx.compose.foundation.lazy.o1 o1Var2 = o1Var;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1257365001);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(o1Var2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            l12 = l10;
            i11 |= h0VarA0.M(l12) ? 32 : 16;
        } else {
            l12 = l10;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            l13 = l11;
            i11 |= h0VarA0.M(l13) ? 256 : 128;
        } else {
            l13 = l11;
        }
        if ((i10 & 3072) == 0) {
            function22 = function2;
            i11 |= h0VarA0.t0(function22) ? 2048 : 1024;
        } else {
            function22 = function2;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.t0(function1) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.t0(h1Var) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.t0(intRange) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= (16777216 & i10) == 0 ? h0VarA0.M(b8Var) : h0VarA0.t0(b8Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= h0VarA0.M(xwVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((805306368 & i10) == 0) {
            i11 |= h0VarA0.M(u7Var) ? 536870912 : 268435456;
        }
        if (h0VarA0.r((i11 & 306783379) != 306783378, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1257365001, i11, -1, "androidx.compose.material3.VerticalMonthsList (DateRangePicker.kt:812)");
            }
            androidx.compose.material3.internal.g1 g1VarP = h1Var.p();
            boolean zM = h0VarA0.M(intRange);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                androidx.compose.material3.internal.l1 l1VarM = h1Var.m(intRange.j(), 1);
                h0VarA0.h0(l1VarM);
                objR0 = l1VarM;
            }
            androidx.compose.material3.internal.l1 l1Var = (androidx.compose.material3.internal.l1) objR0;
            int i12 = i11;
            q50.o(ma0.e(c0.x.f68207a.i(), h0VarA0, 6), androidx.compose.runtime.internal.a0.e(1090773432, true, new g(l12, l13, function22, o1Var2, intRange, h1Var, l1Var, b8Var, u7Var, g1VarP, xwVar), h0VarA0, 54), h0VarA0, 48);
            int i13 = i12 & 14;
            boolean zT0 = (i13 == 4) | ((57344 & i12) == 16384) | h0VarA0.t0(h1Var) | h0VarA0.t0(intRange);
            Object objR02 = h0VarA0.r0();
            if (zT0 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                o1Var2 = o1Var;
                hVar = new h(o1Var2, function1, h1Var, intRange, null);
                h0VarA0.h0(hVar);
            } else {
                hVar = objR02;
                o1Var2 = o1Var;
            }
            androidx.compose.runtime.y1.i(o1Var2, (Function2) hVar, h0VarA0, i13);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.za
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return cb.s(o1Var2, l10, l11, function2, function1, h1Var, intRange, b8Var, xwVar, u7Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(androidx.compose.foundation.lazy.o1 o1Var, Long l10, Long l11, Function2 function2, Function1 function1, androidx.compose.material3.internal.h1 h1Var, IntRange intRange, b8 b8Var, xw xwVar, u7 u7Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        r(o1Var, l10, l11, function2, function1, h1Var, intRange, b8Var, xwVar, u7Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<androidx.compose.ui.semantics.g> z(final androidx.compose.foundation.lazy.o1 o1Var, final kotlinx.coroutines.r0 r0Var, String str, String str2) {
        return CollectionsKt.Q(new androidx.compose.ui.semantics.g(str, new Function0() { // from class: androidx.compose.material3.va
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(cb.A(o1Var, r0Var));
            }
        }), new androidx.compose.ui.semantics.g(str2, new Function0() { // from class: androidx.compose.material3.wa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(cb.B(o1Var, r0Var));
            }
        }));
    }
}