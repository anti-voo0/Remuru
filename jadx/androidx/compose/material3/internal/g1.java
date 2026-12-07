package androidx.compose.material3.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CalendarModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J8\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0014J\u001a\u0010 \u001a\u00020\u001f2\b\u0010\n\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b#\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\"\u001a\u0004\b$\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\"\u001a\u0004\b%\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010&\u001a\u0004\b'\u0010\u0018¨\u0006("}, d2 = {"Landroidx/compose/material3/internal/g1;", "", "", "year", "month", "dayOfMonth", "", "utcTimeMillis", "<init>", "(IIIJ)V", "other", "a", "(Landroidx/compose/material3/internal/g1;)I", "Landroidx/compose/material3/internal/h1;", "calendarModel", "", "skeleton", "h", "(Landroidx/compose/material3/internal/h1;Ljava/lang/String;)Ljava/lang/String;", "b", "()I", "c", "d", "e", "()J", "f", "(IIIJ)Landroidx/compose/material3/internal/g1;", "toString", "()Ljava/lang/String;", "hashCode", "", "", "equals", "(Ljava/lang/Object;)Z", "I", "l", "j", "i", "J", "k", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class g1 implements Comparable<g1> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f23257e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f23260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f23261d;

    public g1(int i10, int i11, int i12, long j10) {
        this.f23258a = i10;
        this.f23259b = i11;
        this.f23260c = i12;
        this.f23261d = j10;
    }

    public static g1 g(g1 g1Var, int i10, int i11, int i12, long j10, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = g1Var.f23258a;
        }
        if ((i13 & 2) != 0) {
            i11 = g1Var.f23259b;
        }
        if ((i13 & 4) != 0) {
            i12 = g1Var.f23260c;
        }
        if ((i13 & 8) != 0) {
            j10 = g1Var.f23261d;
        }
        long j11 = j10;
        g1Var.getClass();
        int i14 = i12;
        return new g1(i10, i11, i14, j11);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@qd.l g1 g1Var) {
        return Intrinsics.u(this.f23261d, g1Var.f23261d);
    }

    public final int b() {
        return this.f23258a;
    }

    public final int c() {
        return this.f23259b;
    }

    public final int d() {
        return this.f23260c;
    }

    public final long e() {
        return this.f23261d;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        return this.f23258a == g1Var.f23258a && this.f23259b == g1Var.f23259b && this.f23260c == g1Var.f23260c && this.f23261d == g1Var.f23261d;
    }

    @qd.l
    public final g1 f(int i10, int i11, int i12, long j10) {
        return new g1(i10, i11, i12, j10);
    }

    @qd.l
    public final String h(@qd.l h1 h1Var, @qd.l String str) {
        return h1Var.b(this, str, h1Var.l());
    }

    public int hashCode() {
        return Long.hashCode(this.f23261d) + androidx.compose.animation.core.r1.a(this.f23260c, androidx.compose.animation.core.r1.a(this.f23259b, Integer.hashCode(this.f23258a) * 31, 31), 31);
    }

    public final int i() {
        return this.f23260c;
    }

    public final int j() {
        return this.f23259b;
    }

    public final long k() {
        return this.f23261d;
    }

    public final int l() {
        return this.f23258a;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CalendarDate(year=");
        sb2.append(this.f23258a);
        sb2.append(", month=");
        sb2.append(this.f23259b);
        sb2.append(", dayOfMonth=");
        sb2.append(this.f23260c);
        sb2.append(", utcTimeMillis=");
        return androidx.activity.l.a(sb2, this.f23261d, ')');
    }
}