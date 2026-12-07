package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ForwardingTimeout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$R\"\u0010\u0002\u001a\u00020\u00018\u0007@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010%\u001a\u0004\b&\u0010\u0017\"\u0004\b'\u0010\u0004¨\u0006("}, d2 = {"Lokio/z;", "Lokio/f1;", "delegate", "<init>", "(Lokio/f1;)V", "o", "(Lokio/f1;)Lokio/z;", "", "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", "k", "(JLjava/util/concurrent/TimeUnit;)Lokio/f1;", "l", "()J", "", "h", "()Z", "f", "deadlineNanoTime", "g", "(J)Lokio/f1;", "d", "()Lokio/f1;", "c", "", "j", "()V", "b", "Ljava/util/concurrent/locks/Condition;", "condition", "a", "(Ljava/util/concurrent/locks/Condition;)V", "", "monitor", "m", "(Ljava/lang/Object;)V", "Lokio/f1;", "n", "p", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class z extends f1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private f1 f116000g;

    public z(@qd.l f1 delegate) {
        Intrinsics.p(delegate, "delegate");
        this.f116000g = delegate;
    }

    @Override // okio.f1
    public void a(@qd.l Condition condition) throws InterruptedIOException {
        Intrinsics.p(condition, "condition");
        this.f116000g.a(condition);
    }

    @Override // okio.f1
    public void b() {
        this.f116000g.b();
    }

    @Override // okio.f1
    @qd.l
    public f1 c() {
        return this.f116000g.c();
    }

    @Override // okio.f1
    @qd.l
    public f1 d() {
        return this.f116000g.d();
    }

    @Override // okio.f1
    public long f() {
        return this.f116000g.f();
    }

    @Override // okio.f1
    @qd.l
    public f1 g(long j10) {
        return this.f116000g.g(j10);
    }

    @Override // okio.f1
    public boolean h() {
        return this.f116000g.h();
    }

    @Override // okio.f1
    public void j() throws IOException {
        this.f116000g.j();
    }

    @Override // okio.f1
    @qd.l
    public f1 k(long j10, @qd.l TimeUnit unit) {
        Intrinsics.p(unit, "unit");
        return this.f116000g.k(j10, unit);
    }

    @Override // okio.f1
    public long l() {
        return this.f116000g.l();
    }

    @Override // okio.f1
    public void m(@qd.l Object monitor) throws InterruptedIOException {
        Intrinsics.p(monitor, "monitor");
        this.f116000g.m(monitor);
    }

    @qd.l
    @JvmName(name = "delegate")
    public final f1 n() {
        return this.f116000g;
    }

    @qd.l
    public final z o(@qd.l f1 delegate) {
        Intrinsics.p(delegate, "delegate");
        this.f116000g = delegate;
        return this;
    }

    public final /* synthetic */ void p(f1 f1Var) {
        Intrinsics.p(f1Var, "<set-?>");
        this.f116000g = f1Var;
    }
}