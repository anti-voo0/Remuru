package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DatePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b#\b\u0007\u0018\u00002\u00020\u0001BÏ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0089\u0002\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u00022\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001f\u0010 J#\u0010#\u001a\u00020\u001b*\u0004\u0018\u00010\u001b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001b0!H\u0000¢\u0006\u0004\b#\u0010$J5\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020*2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020%H\u0001¢\u0006\u0004\b+\u0010,J-\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020*2\u0006\u0010'\u001a\u00020%2\u0006\u0010)\u001a\u00020%2\u0006\u0010-\u001a\u00020%H\u0001¢\u0006\u0004\b.\u0010/J-\u00101\u001a\b\u0012\u0004\u0012\u00020\u00020*2\u0006\u00100\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010)\u001a\u00020%H\u0001¢\u0006\u0004\b1\u0010/J%\u00102\u001a\b\u0012\u0004\u0012\u00020\u00020*2\u0006\u0010'\u001a\u00020%2\u0006\u0010)\u001a\u00020%H\u0001¢\u0006\u0004\b2\u00103J\u001a\u00105\u001a\u00020%2\b\u00104\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010;\u001a\u0004\b>\u0010=R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\b@\u0010=R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bA\u0010;\u001a\u0004\bB\u0010=R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010;\u001a\u0004\bC\u0010=R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010;\u001a\u0004\bD\u0010=R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b<\u0010;\u001a\u0004\bE\u0010=R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bF\u0010;\u001a\u0004\bG\u0010=R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bH\u0010;\u001a\u0004\bF\u0010=R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bI\u0010;\u001a\u0004\bJ\u0010=R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bK\u0010;\u001a\u0004\bL\u0010=R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bM\u0010;\u001a\u0004\bN\u0010=R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bO\u0010;\u001a\u0004\bP\u0010=R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bQ\u0010;\u001a\u0004\bI\u0010=R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bR\u0010;\u001a\u0004\bO\u0010=R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bP\u0010;\u001a\u0004\bS\u0010=R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bL\u0010;\u001a\u0004\bR\u0010=R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bG\u0010;\u001a\u0004\bT\u0010=R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bU\u0010;\u001a\u0004\bQ\u0010=R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b@\u0010;\u001a\u0004\bV\u0010=R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bD\u0010;\u001a\u0004\bW\u0010=R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bT\u0010;\u001a\u0004\bK\u0010=R\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bS\u0010;\u001a\u0004\bM\u0010=R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bN\u0010;\u001a\u0004\bU\u0010=R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bJ\u0010X\u001a\u0004\bH\u0010Y¨\u0006Z"}, d2 = {"Landroidx/compose/material3/u7;", "", "Landroidx/compose/ui/graphics/h2;", "containerColor", "titleContentColor", "headlineContentColor", "weekdayContentColor", "subheadContentColor", "navigationContentColor", "yearContentColor", "disabledYearContentColor", "currentYearContentColor", "selectedYearContentColor", "disabledSelectedYearContentColor", "selectedYearContainerColor", "disabledSelectedYearContainerColor", "dayContentColor", "disabledDayContentColor", "selectedDayContentColor", "disabledSelectedDayContentColor", "selectedDayContainerColor", "disabledSelectedDayContainerColor", "todayContentColor", "todayDateBorderColor", "dayInSelectionRangeContainerColor", "dayInSelectionRangeContentColor", "dividerColor", "Landroidx/compose/material3/j40;", "dateTextFieldColors", "<init>", "(JJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/material3/j40;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "(JJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/material3/j40;)Landroidx/compose/material3/u7;", "Lkotlin/Function0;", "block", "F", "(Landroidx/compose/material3/j40;Lkotlin/jvm/functions/Function0;)Landroidx/compose/material3/j40;", "", "isToday", "selected", "inRange", "enabled", "Landroidx/compose/runtime/d9;", "f", "(ZZZZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "animate", "e", "(ZZZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "currentYear", "H", "G", "(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "J", "g", "()J", "A", "c", "t", "d", "D", "z", "u", "E", "h", "r", "i", "j", "y", "k", "q", "l", "x", "m", "p", "n", "o", "w", "v", "s", "B", "C", "Landroidx/compose/material3/j40;", "()Landroidx/compose/material3/j40;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,2305:1\n646#2:2306\n635#2:2307\n646#2:2308\n635#2:2309\n646#2:2310\n635#2:2311\n646#2:2312\n635#2:2313\n646#2:2314\n635#2:2315\n646#2:2316\n635#2:2317\n646#2:2318\n635#2:2319\n646#2:2320\n635#2:2321\n646#2:2322\n635#2:2323\n646#2:2324\n635#2:2325\n646#2:2326\n635#2:2327\n646#2:2328\n635#2:2329\n646#2:2330\n635#2:2331\n646#2:2332\n635#2:2333\n646#2:2334\n635#2:2335\n646#2:2336\n635#2:2337\n646#2:2338\n635#2:2339\n646#2:2340\n635#2:2341\n646#2:2342\n635#2:2343\n646#2:2344\n635#2:2345\n646#2:2346\n635#2:2347\n646#2:2348\n635#2:2349\n646#2:2350\n635#2:2351\n646#2:2352\n635#2:2353\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerColors\n*L\n895#1:2306\n895#1:2307\n896#1:2308\n896#1:2309\n897#1:2310\n897#1:2311\n898#1:2312\n898#1:2313\n899#1:2314\n899#1:2315\n900#1:2316\n900#1:2317\n901#1:2318\n901#1:2319\n902#1:2320\n902#1:2321\n903#1:2322\n903#1:2323\n904#1:2324\n904#1:2325\n905#1:2326\n905#1:2327\n906#1:2328\n906#1:2329\n907#1:2330\n907#1:2331\n910#1:2332\n910#1:2333\n911#1:2334\n911#1:2335\n912#1:2336\n912#1:2337\n913#1:2338\n913#1:2339\n914#1:2340\n914#1:2341\n915#1:2342\n915#1:2343\n916#1:2344\n916#1:2345\n917#1:2346\n917#1:2347\n918#1:2348\n918#1:2349\n919#1:2350\n919#1:2351\n920#1:2352\n920#1:2353\n*E\n"})
public final class u7 {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f27855z = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f27856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f27857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f27858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f27859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f27860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f27861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f27862g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f27863h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f27864i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f27865j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f27866k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f27867l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f27868m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f27869n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final long f27870o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f27871p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f27872q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long f27873r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f27874s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final long f27875t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final long f27876u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f27877v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final long f27878w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final long f27879x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private final j40 f27880y;

    public /* synthetic */ u7(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, j40 j40Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j40Var);
    }

    public static j40 a(u7 u7Var) {
        return u7Var.f27880y;
    }

    private static final j40 d(u7 u7Var) {
        return u7Var.f27880y;
    }

    public final long A() {
        return this.f27857b;
    }

    public final long B() {
        return this.f27875t;
    }

    public final long C() {
        return this.f27876u;
    }

    public final long D() {
        return this.f27859d;
    }

    public final long E() {
        return this.f27862g;
    }

    @qd.l
    public final j40 F(@qd.m j40 j40Var, @qd.l Function0<j40> function0) {
        return j40Var == null ? function0.invoke() : j40Var;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> G(boolean z10, boolean z11, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        long j10;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1306331107, i10, -1, "androidx.compose.material3.DatePickerColors.yearContainerColor (DatePicker.kt:1030)");
        }
        if (z10) {
            j10 = z11 ? this.f27867l : this.f27868m;
        } else {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.f32506n;
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarC = androidx.compose.animation.i2.c(j10, jm.b(c0.h1.DefaultEffects, h0Var, 6), null, null, h0Var, 0, 12);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> H(boolean z10, boolean z11, boolean z12, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(874111097, i10, -1, "androidx.compose.material3.DatePickerColors.yearContentColor (DatePicker.kt:1006)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarC = androidx.compose.animation.i2.c((z11 && z12) ? this.f27865j : (!z11 || z12) ? (z10 && z12) ? this.f27864i : z12 ? this.f27862g : this.f27863h : this.f27866k, jm.b(c0.h1.DefaultEffects, h0Var, 6), null, null, h0Var, 0, 12);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarC;
    }

    @qd.l
    public final u7 b(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, @qd.m j40 j40Var) {
        return new u7(j10 != 16 ? j10 : this.f27856a, j11 != 16 ? j11 : this.f27857b, j12 != 16 ? j12 : this.f27858c, j13 != 16 ? j13 : this.f27859d, j14 != 16 ? j14 : this.f27860e, j15 != 16 ? j15 : this.f27861f, j16 != 16 ? j16 : this.f27862g, j17 != 16 ? j17 : this.f27863h, j18 != 16 ? j18 : this.f27864i, j19 != 16 ? j19 : this.f27865j, j20 != 16 ? j20 : this.f27866k, j21 != 16 ? j21 : this.f27867l, j22 != 16 ? j22 : this.f27868m, j23 != 16 ? j23 : this.f27869n, j24 != 16 ? j24 : this.f27870o, j25 != 16 ? j25 : this.f27871p, j26 != 16 ? j26 : this.f27872q, j27 != 16 ? j27 : this.f27873r, j28 != 16 ? j28 : this.f27874s, j29 != 16 ? j29 : this.f27875t, j30 != 16 ? j30 : this.f27876u, j31 != 16 ? j31 : this.f27877v, j32 != 16 ? j32 : this.f27878w, j33 != 16 ? j33 : this.f27879x, F(j40Var, new Function0() { // from class: androidx.compose.material3.t7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return u7.a(this.f27466a);
            }
        }));
    }

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> e(boolean z10, boolean z11, boolean z12, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        long j10;
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1240482658, i10, -1, "androidx.compose.material3.DatePickerColors.dayContainerColor (DatePicker.kt:976)");
        }
        if (z10) {
            j10 = z11 ? this.f27873r : this.f27874s;
        } else {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.f32506n;
        }
        long j11 = j10;
        if (z12) {
            h0Var.N(-1319856736);
            d9VarW = androidx.compose.animation.i2.c(j11, jm.b(c0.h1.DefaultEffects, h0Var, 6), null, null, h0Var, 0, 12);
            h0Var.J();
        } else {
            h0Var.N(-1319630064);
            d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(j11), h0Var, 0);
            h0Var.J();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarW;
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof u7)) {
            return false;
        }
        u7 u7Var = (u7) obj;
        return androidx.compose.ui.graphics.h2.y(this.f27856a, u7Var.f27856a) && ULong.o(this.f27857b, u7Var.f27857b) && ULong.o(this.f27858c, u7Var.f27858c) && ULong.o(this.f27859d, u7Var.f27859d) && ULong.o(this.f27860e, u7Var.f27860e) && ULong.o(this.f27862g, u7Var.f27862g) && ULong.o(this.f27863h, u7Var.f27863h) && ULong.o(this.f27864i, u7Var.f27864i) && ULong.o(this.f27865j, u7Var.f27865j) && ULong.o(this.f27866k, u7Var.f27866k) && ULong.o(this.f27867l, u7Var.f27867l) && ULong.o(this.f27868m, u7Var.f27868m) && ULong.o(this.f27869n, u7Var.f27869n) && ULong.o(this.f27870o, u7Var.f27870o) && ULong.o(this.f27871p, u7Var.f27871p) && ULong.o(this.f27872q, u7Var.f27872q) && ULong.o(this.f27873r, u7Var.f27873r) && ULong.o(this.f27874s, u7Var.f27874s) && ULong.o(this.f27875t, u7Var.f27875t) && ULong.o(this.f27876u, u7Var.f27876u) && ULong.o(this.f27877v, u7Var.f27877v) && ULong.o(this.f27878w, u7Var.f27878w);
    }

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> f(boolean z10, boolean z11, boolean z12, boolean z13, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarC;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1233694918, i10, -1, "androidx.compose.material3.DatePickerColors.dayContentColor (DatePicker.kt:940)");
        }
        long j10 = (z11 && z13) ? this.f27871p : (!z11 || z13) ? (z12 && z13) ? this.f27878w : (!z12 || z13) ? (z10 && z13) ? this.f27875t : z13 ? this.f27869n : this.f27870o : this.f27870o : this.f27872q;
        if (z12) {
            h0Var.N(-969483020);
            d9VarC = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(j10), h0Var, 0);
            h0Var.J();
        } else {
            h0Var.N(-969417610);
            d9VarC = androidx.compose.animation.i2.c(j10, jm.b(c0.h1.DefaultEffects, h0Var, 6), null, null, h0Var, 0, 12);
            h0Var.J();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarC;
    }

    public final long g() {
        return this.f27856a;
    }

    public final long h() {
        return this.f27864i;
    }

    public int hashCode() {
        return ULong.u(this.f27878w) + androidx.compose.animation.d1.a(this.f27877v, androidx.compose.animation.d1.a(this.f27876u, androidx.compose.animation.d1.a(this.f27875t, androidx.compose.animation.d1.a(this.f27874s, androidx.compose.animation.d1.a(this.f27873r, androidx.compose.animation.d1.a(this.f27872q, androidx.compose.animation.d1.a(this.f27871p, androidx.compose.animation.d1.a(this.f27870o, androidx.compose.animation.d1.a(this.f27869n, androidx.compose.animation.d1.a(this.f27868m, androidx.compose.animation.d1.a(this.f27867l, androidx.compose.animation.d1.a(this.f27866k, androidx.compose.animation.d1.a(this.f27865j, androidx.compose.animation.d1.a(this.f27864i, androidx.compose.animation.d1.a(this.f27863h, androidx.compose.animation.d1.a(this.f27862g, androidx.compose.animation.d1.a(this.f27860e, androidx.compose.animation.d1.a(this.f27859d, androidx.compose.animation.d1.a(this.f27858c, androidx.compose.animation.d1.a(this.f27857b, androidx.compose.ui.graphics.h2.K(this.f27856a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @qd.l
    public final j40 i() {
        return this.f27880y;
    }

    public final long j() {
        return this.f27869n;
    }

    public final long k() {
        return this.f27877v;
    }

    public final long l() {
        return this.f27878w;
    }

    public final long m() {
        return this.f27870o;
    }

    public final long n() {
        return this.f27874s;
    }

    public final long o() {
        return this.f27872q;
    }

    public final long p() {
        return this.f27868m;
    }

    public final long q() {
        return this.f27866k;
    }

    public final long r() {
        return this.f27863h;
    }

    public final long s() {
        return this.f27879x;
    }

    public final long t() {
        return this.f27858c;
    }

    public final long u() {
        return this.f27861f;
    }

    public final long v() {
        return this.f27873r;
    }

    public final long w() {
        return this.f27871p;
    }

    public final long x() {
        return this.f27867l;
    }

    public final long y() {
        return this.f27865j;
    }

    public final long z() {
        return this.f27860e;
    }

    private u7(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, j40 j40Var) {
        this.f27856a = j10;
        this.f27857b = j11;
        this.f27858c = j12;
        this.f27859d = j13;
        this.f27860e = j14;
        this.f27861f = j15;
        this.f27862g = j16;
        this.f27863h = j17;
        this.f27864i = j18;
        this.f27865j = j19;
        this.f27866k = j20;
        this.f27867l = j21;
        this.f27868m = j22;
        this.f27869n = j23;
        this.f27870o = j24;
        this.f27871p = j25;
        this.f27872q = j26;
        this.f27873r = j27;
        this.f27874s = j28;
        this.f27875t = j29;
        this.f27876u = j30;
        this.f27877v = j31;
        this.f27878w = j32;
        this.f27879x = j33;
        this.f27880y = j40Var;
    }
}