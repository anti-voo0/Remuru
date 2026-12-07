package t0;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.unit.e0;
import kotlin.Metadata;
import qd.l;

/* JADX INFO: compiled from: VelocityTracker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0003R\u001a\u0010\u0016\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lt0/h;", "", "<init>", "()V", "", "timeMillis", "Lo0/g;", "position", "", "a", "(JJ)V", "Landroidx/compose/ui/unit/d0;", "b", "()J", "maximumVelocity", "c", "(J)J", "e", "Lt0/d;", "Lt0/d;", "d", "()Lt0/d;", "platformVelocityTracker", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f118600b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final d f118601a = new b();

    public final void a(long j10, long j11) {
        this.f118601a.b(j10, j11);
    }

    public final long b() {
        return this.f118601a.a(e0.a(Float.MAX_VALUE, Float.MAX_VALUE));
    }

    public final long c(long j10) {
        return this.f118601a.a(j10);
    }

    @l
    public final d d() {
        return this.f118601a;
    }

    public final void e() {
        this.f118601a.d();
    }
}