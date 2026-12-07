package okhttp3.internal.connection;

import androidx.camera.camera2.internal.u;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.h0;
import okhttp3.internal.connection.e;
import okhttp3.internal.platform.j;
import okhttp3.k;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: RealConnectionPool.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000g\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001.\u0018\u0000 \u00112\u00020\u0001:\u0001\u001dB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0012J5\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u001f¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010(R\u0014\u0010*\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010/R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\f018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00102¨\u00064"}, d2 = {"Lokhttp3/internal/connection/g;", "", "Lokhttp3/internal/concurrent/d;", "taskRunner", "", "maxIdleConnections", "", "keepAliveDuration", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "<init>", "(Lokhttp3/internal/concurrent/d;IJLjava/util/concurrent/TimeUnit;)V", "Lokhttp3/internal/connection/f;", "connection", "now", "g", "(Lokhttp3/internal/connection/f;J)I", "f", "()I", "d", "Lokhttp3/a;", "address", "Lokhttp3/internal/connection/e;", "call", "", "Lokhttp3/h0;", "routes", "", "requireMultiplexed", "a", "(Lokhttp3/a;Lokhttp3/internal/connection/e;Ljava/util/List;Z)Z", "", "h", "(Lokhttp3/internal/connection/f;)V", "c", "(Lokhttp3/internal/connection/f;)Z", "e", "()V", "b", "(J)J", "I", "J", "keepAliveDurationNs", "Lokhttp3/internal/concurrent/c;", "Lokhttp3/internal/concurrent/c;", "cleanupQueue", "okhttp3/internal/connection/g$b", "Lokhttp3/internal/connection/g$b;", "cleanupTask", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "connections", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealConnectionPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealConnectionPool.kt\nokhttp3/internal/connection/RealConnectionPool\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Util.kt\nokhttp3/internal/Util\n*L\n1#1,250:1\n1#2:251\n1774#3,4:252\n608#4,4:256\n608#4,4:260\n608#4,4:264\n*S KotlinDebug\n*F\n+ 1 RealConnectionPool.kt\nokhttp3/internal/connection/RealConnectionPool\n*L\n60#1:252,4\n95#1:256,4\n106#1:260,4\n215#1:264,4\n*E\n"})
public final class g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    public static final a f115049f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f115050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f115051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final okhttp3.internal.concurrent.c f115052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final b f115053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final ConcurrentLinkedQueue<f> f115054e;

    /* JADX INFO: compiled from: RealConnectionPool.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lokhttp3/internal/connection/g$a;", "", "<init>", "()V", "Lokhttp3/k;", "connectionPool", "Lokhttp3/internal/connection/g;", "a", "(Lokhttp3/k;)Lokhttp3/internal/connection/g;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @l
        public final g a(@l k connectionPool) {
            Intrinsics.p(connectionPool, "connectionPool");
            return connectionPool.c();
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: RealConnectionPool.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"okhttp3/internal/connection/g$b", "Lokhttp3/internal/concurrent/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b extends okhttp3.internal.concurrent.a {
        b(String str) {
            super(str, false, 2, null);
        }

        @Override // okhttp3.internal.concurrent.a
        public long f() {
            return g.this.b(System.nanoTime());
        }
    }

    public g(@l okhttp3.internal.concurrent.d taskRunner, int i10, long j10, @l TimeUnit timeUnit) {
        Intrinsics.p(taskRunner, "taskRunner");
        Intrinsics.p(timeUnit, "timeUnit");
        this.f115050a = i10;
        this.f115051b = timeUnit.toNanos(j10);
        this.f115052c = taskRunner.j();
        this.f115053d = new b(android.support.v4.media.c.a(new StringBuilder(), gc.f.f98162i, " ConnectionPool"));
        this.f115054e = new ConcurrentLinkedQueue<>();
        if (j10 <= 0) {
            throw new IllegalArgumentException(u.a("keepAliveDuration <= 0: ", j10).toString());
        }
    }

    private final int g(f fVar, long j10) {
        if (gc.f.f98161h && !Thread.holdsLock(fVar)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + fVar);
        }
        List<Reference<e>> listR = fVar.r();
        int i10 = 0;
        while (i10 < listR.size()) {
            Reference<e> reference = listR.get(i10);
            if (reference.get() != null) {
                i10++;
            } else {
                String str = "A connection to " + fVar.a().d().w() + " was leaked. Did you forget to close a response body?";
                j.f115432a.getClass();
                j.f115433b.o(str, ((e.b) reference).a());
                listR.remove(i10);
                fVar.G(true);
                if (listR.isEmpty()) {
                    fVar.F(j10 - this.f115051b);
                    return 0;
                }
            }
        }
        return listR.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0033 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(@l okhttp3.a address, @l e call, @m List<h0> list, boolean z10) {
        Intrinsics.p(address, "address");
        Intrinsics.p(call, "call");
        for (f connection : this.f115054e) {
            Intrinsics.o(connection, "connection");
            synchronized (connection) {
                if (z10) {
                    try {
                        if (connection.z()) {
                            if (connection.x(address, list)) {
                                call.c(connection);
                                return true;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else if (connection.x(address, list)) {
                }
                Unit unit = Unit.f107790a;
            }
        }
        return false;
    }

    public final long b(long j10) {
        int i10 = 0;
        long j11 = Long.MIN_VALUE;
        f fVar = null;
        int i11 = 0;
        for (f connection : this.f115054e) {
            Intrinsics.o(connection, "connection");
            synchronized (connection) {
                if (g(connection, j10) > 0) {
                    i11++;
                } else {
                    i10++;
                    long jT = j10 - connection.t();
                    if (jT > j11) {
                        fVar = connection;
                        j11 = jT;
                    }
                    Unit unit = Unit.f107790a;
                }
            }
        }
        long j12 = this.f115051b;
        if (j11 < j12 && i10 <= this.f115050a) {
            if (i10 > 0) {
                return j12 - j11;
            }
            if (i11 > 0) {
                return j12;
            }
            return -1L;
        }
        Intrinsics.m(fVar);
        synchronized (fVar) {
            if (!fVar.r().isEmpty()) {
                return 0L;
            }
            if (fVar.t() + j11 != j10) {
                return 0L;
            }
            fVar.G(true);
            this.f115054e.remove(fVar);
            gc.f.q(fVar.c());
            if (this.f115054e.isEmpty()) {
                this.f115052c.a();
            }
            return 0L;
        }
    }

    public final boolean c(@l f connection) {
        Intrinsics.p(connection, "connection");
        if (gc.f.f98161h && !Thread.holdsLock(connection)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
        }
        if (!connection.u() && this.f115050a != 0) {
            okhttp3.internal.concurrent.c.p(this.f115052c, this.f115053d, 0L, 2, null);
            return false;
        }
        connection.G(true);
        this.f115054e.remove(connection);
        if (this.f115054e.isEmpty()) {
            this.f115052c.a();
        }
        return true;
    }

    public final int d() {
        return this.f115054e.size();
    }

    public final void e() {
        Socket socketC;
        Iterator<f> it = this.f115054e.iterator();
        Intrinsics.o(it, "connections.iterator()");
        while (it.hasNext()) {
            f connection = it.next();
            Intrinsics.o(connection, "connection");
            synchronized (connection) {
                if (connection.r().isEmpty()) {
                    it.remove();
                    connection.G(true);
                    socketC = connection.c();
                } else {
                    socketC = null;
                }
            }
            if (socketC != null) {
                gc.f.q(socketC);
            }
        }
        if (this.f115054e.isEmpty()) {
            this.f115052c.a();
        }
    }

    public final int f() {
        boolean zIsEmpty;
        ConcurrentLinkedQueue<f> concurrentLinkedQueue = this.f115054e;
        int i10 = 0;
        if (concurrentLinkedQueue != null && concurrentLinkedQueue.isEmpty()) {
            return 0;
        }
        for (f it : concurrentLinkedQueue) {
            Intrinsics.o(it, "it");
            synchronized (it) {
                zIsEmpty = it.r().isEmpty();
            }
            if (zIsEmpty && (i10 = i10 + 1) < 0) {
                CollectionsKt.a0();
                throw null;
            }
        }
        return i10;
    }

    public final void h(@l f connection) {
        Intrinsics.p(connection, "connection");
        if (!gc.f.f98161h || Thread.holdsLock(connection)) {
            this.f115054e.add(connection);
            okhttp3.internal.concurrent.c.p(this.f115052c, this.f115053d, 0L, 2, null);
        } else {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
        }
    }
}