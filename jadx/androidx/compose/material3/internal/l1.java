package androidx.compose.material3.internal;

import kotlin.Metadata;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: CalendarModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0010\u0010\u001a\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJB\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0016J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010%\u001a\u0004\b&\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010%\u001a\u0004\b'\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010%\u001a\u0004\b(\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010%\u001a\u0004\b)\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010*\u001a\u0004\b+\u0010\u001bR\u0017\u0010-\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010*\u001a\u0004\b,\u0010\u001b¨\u0006."}, d2 = {"Landroidx/compose/material3/internal/l1;", "", "", "year", "month", "numberOfDays", "daysFromStartOfWeekToFirstOfMonth", "", "startUtcTimeMillis", "<init>", "(IIIIJ)V", "Lkotlin/ranges/IntRange;", "years", "o", "(Lkotlin/ranges/IntRange;)I", "Landroidx/compose/material3/internal/h1;", "calendarModel", "", "skeleton", "h", "(Landroidx/compose/material3/internal/h1;Ljava/lang/String;)Ljava/lang/String;", "a", "()I", "b", "c", "d", "e", "()J", "f", "(IIIIJ)Landroidx/compose/material3/internal/l1;", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "n", "k", "l", "i", "J", "m", "j", "endUtcTimeMillis", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class l1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f23323g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f23326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f23327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f23328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f23329f;

    public l1(int i10, int i11, int i12, int i13, long j10) {
        this.f23324a = i10;
        this.f23325b = i11;
        this.f23326c = i12;
        this.f23327d = i13;
        this.f23328e = j10;
        this.f23329f = ((((long) i12) * j1.f23309b) + j10) - 1;
    }

    public static l1 g(l1 l1Var, int i10, int i11, int i12, int i13, long j10, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = l1Var.f23324a;
        }
        if ((i14 & 2) != 0) {
            i11 = l1Var.f23325b;
        }
        if ((i14 & 4) != 0) {
            i12 = l1Var.f23326c;
        }
        if ((i14 & 8) != 0) {
            i13 = l1Var.f23327d;
        }
        if ((i14 & 16) != 0) {
            j10 = l1Var.f23328e;
        }
        long j11 = j10;
        l1Var.getClass();
        int i15 = i12;
        return new l1(i10, i11, i15, i13, j11);
    }

    public final int a() {
        return this.f23324a;
    }

    public final int b() {
        return this.f23325b;
    }

    public final int c() {
        return this.f23326c;
    }

    public final int d() {
        return this.f23327d;
    }

    public final long e() {
        return this.f23328e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        return this.f23324a == l1Var.f23324a && this.f23325b == l1Var.f23325b && this.f23326c == l1Var.f23326c && this.f23327d == l1Var.f23327d && this.f23328e == l1Var.f23328e;
    }

    @qd.l
    public final l1 f(int i10, int i11, int i12, int i13, long j10) {
        return new l1(i10, i11, i12, i13, j10);
    }

    @qd.l
    public final String h(@qd.l h1 h1Var, @qd.l String str) {
        return h1Var.c(this, str, h1Var.l());
    }

    public int hashCode() {
        return Long.hashCode(this.f23328e) + androidx.compose.animation.core.r1.a(this.f23327d, androidx.compose.animation.core.r1.a(this.f23326c, androidx.compose.animation.core.r1.a(this.f23325b, Integer.hashCode(this.f23324a) * 31, 31), 31), 31);
    }

    public final int i() {
        return this.f23327d;
    }

    public final long j() {
        return this.f23329f;
    }

    public final int k() {
        return this.f23325b;
    }

    public final int l() {
        return this.f23326c;
    }

    public final long m() {
        return this.f23328e;
    }

    public final int n() {
        return this.f23324a;
    }

    public final int o(@qd.l IntRange intRange) {
        return (((this.f23324a - intRange.j()) * 12) + this.f23325b) - 1;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CalendarMonth(year=");
        sb2.append(this.f23324a);
        sb2.append(", month=");
        sb2.append(this.f23325b);
        sb2.append(", numberOfDays=");
        sb2.append(this.f23326c);
        sb2.append(", daysFromStartOfWeekToFirstOfMonth=");
        sb2.append(this.f23327d);
        sb2.append(", startUtcTimeMillis=");
        return androidx.activity.l.a(sb2, this.f23328e, ')');
    }
}