package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DateRangePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0001\u0018\u0000 \u00122\u00020\u0001:\u0001\nB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\n\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000f\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0013"}, d2 = {"Landroidx/compose/material3/yw;", "", "Landroidx/compose/ui/unit/r;", "gridStartCoordinates", "gridEndCoordinates", "", "firstIsSelectionStart", "lastIsSelectionEnd", "<init>", "(JJZZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "J", "c", "()J", "b", "Z", "()Z", "d", "e", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class yw {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f29241e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f29242f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f29243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f29244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f29245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f29246d;

    /* JADX INFO: compiled from: DateRangePicker.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/material3/yw$a;", "", "<init>", "()V", "Landroidx/compose/material3/internal/l1;", "month", "Landroidx/compose/material3/internal/g1;", "startDate", "endDate", "Landroidx/compose/material3/yw;", "a", "(Landroidx/compose/material3/internal/l1;Landroidx/compose/material3/internal/g1;Landroidx/compose/material3/internal/g1;)Landroidx/compose/material3/yw;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDateRangePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/SelectedRangeInfo$Companion\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1118:1\n32#2:1119\n32#2:1121\n80#3:1120\n80#3:1122\n*S KotlinDebug\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/SelectedRangeInfo$Companion\n*L\n982#1:1119\n987#1:1121\n982#1:1120\n987#1:1122\n*E\n"})
    public static final class a {
        private a() {
        }

        @qd.m
        public final yw a(@qd.l androidx.compose.material3.internal.l1 l1Var, @qd.l androidx.compose.material3.internal.g1 g1Var, @qd.l androidx.compose.material3.internal.g1 g1Var2) {
            if (g1Var.k() > l1Var.j() || g1Var2.k() < l1Var.m()) {
                return null;
            }
            boolean z10 = g1Var.k() >= l1Var.m();
            boolean z11 = g1Var2.k() <= l1Var.j();
            int i10 = z10 ? (g1Var.i() + l1Var.i()) - 1 : l1Var.i();
            int i11 = z11 ? (g1Var2.i() + l1Var.i()) - 1 : (l1Var.l() + l1Var.i()) - 1;
            return new yw((((long) (i10 % 7)) << 32) | (((long) (i10 / 7)) & 4294967295L), (((long) (i11 % 7)) << 32) | (((long) (i11 / 7)) & 4294967295L), z10, z11, null);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ yw(long j10, long j11, boolean z10, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, z10, z11);
    }

    public final boolean a() {
        return this.f29245c;
    }

    public final long b() {
        return this.f29244b;
    }

    public final long c() {
        return this.f29243a;
    }

    public final boolean d() {
        return this.f29246d;
    }

    private yw(long j10, long j11, boolean z10, boolean z11) {
        this.f29243a = j10;
        this.f29244b = j11;
        this.f29245c = z10;
        this.f29246d = z11;
    }
}