package t0;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: VelocityTracker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lt0/a;", "", "", "time", "", "dataPoint", "<init>", "(JF)V", "a", "()J", "b", "()F", "c", "(JF)Lt0/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "f", "h", "(J)V", "F", "e", "g", "(F)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f118578c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f118579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f118580b;

    public a(long j10, float f10) {
        this.f118579a = j10;
        this.f118580b = f10;
    }

    public static a d(a aVar, long j10, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = aVar.f118579a;
        }
        if ((i10 & 2) != 0) {
            f10 = aVar.f118580b;
        }
        aVar.getClass();
        return new a(j10, f10);
    }

    public final long a() {
        return this.f118579a;
    }

    public final float b() {
        return this.f118580b;
    }

    @l
    public final a c(long j10, float f10) {
        return new a(j10, f10);
    }

    public final float e() {
        return this.f118580b;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f118579a == aVar.f118579a && Float.compare(this.f118580b, aVar.f118580b) == 0;
    }

    public final long f() {
        return this.f118579a;
    }

    public final void g(float f10) {
        this.f118580b = f10;
    }

    public final void h(long j10) {
        this.f118579a = j10;
    }

    public int hashCode() {
        return Float.hashCode(this.f118580b) + (Long.hashCode(this.f118579a) * 31);
    }

    @l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("DataPointAtTime(time=");
        sb2.append(this.f118579a);
        sb2.append(", dataPoint=");
        return androidx.compose.animation.e.a(sb2, this.f118580b, ')');
    }
}