package okhttp3.internal.concurrent;

import gc.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: TaskQueue.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001dB\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\u000e\b\u0004\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u000fH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J?\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u000e\b\u0004\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000fH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001b\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u0013H\u0000¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010'\u001a\u0004\b(\u0010#R\"\u0010-\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010)\u001a\u0004\b*\u0010!\"\u0004\b+\u0010,R$\u00104\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R \u00109\u001a\b\u0012\u0004\u0012\u00020\b058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u00106\u001a\u0004\b7\u00108R\"\u0010<\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b:\u0010)\u001a\u0004\b:\u0010!\"\u0004\b;\u0010,R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020\b0=8F¢\u0006\u0006\u001a\u0004\b>\u00108\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006@"}, d2 = {"Lokhttp3/internal/concurrent/c;", "", "Lokhttp3/internal/concurrent/d;", "taskRunner", "", "name", "<init>", "(Lokhttp3/internal/concurrent/d;Ljava/lang/String;)V", "Lokhttp3/internal/concurrent/a;", "task", "", "delayNanos", "", "n", "(Lokhttp3/internal/concurrent/a;J)V", "Lkotlin/Function0;", "block", "m", "(Ljava/lang/String;JLkotlin/jvm/functions/Function0;)V", "", "cancelable", "c", "(Ljava/lang/String;JZLkotlin/jvm/functions/Function0;)V", "Ljava/util/concurrent/CountDownLatch;", "l", "()Ljava/util/concurrent/CountDownLatch;", "recurrence", "q", "(Lokhttp3/internal/concurrent/a;JZ)Z", "a", "()V", "u", "b", "()Z", "toString", "()Ljava/lang/String;", "Lokhttp3/internal/concurrent/d;", "k", "()Lokhttp3/internal/concurrent/d;", "Ljava/lang/String;", "h", "Z", "j", "t", "(Z)V", "shutdown", "d", "Lokhttp3/internal/concurrent/a;", "e", "()Lokhttp3/internal/concurrent/a;", "r", "(Lokhttp3/internal/concurrent/a;)V", "activeTask", "", "Ljava/util/List;", "g", "()Ljava/util/List;", "futureTasks", "f", "s", "cancelActiveTask", "", "i", "scheduledTasks", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TaskLogger.kt\nokhttp3/internal/concurrent/TaskLoggerKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Util.kt\nokhttp3/internal/Util\n*L\n1#1,218:1\n1#2:219\n25#3,4:220\n25#3,4:224\n25#3,4:228\n25#3,4:232\n25#3,4:251\n350#4,7:236\n615#5,4:243\n615#5,4:247\n*S KotlinDebug\n*F\n+ 1 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue\n*L\n65#1:220,4\n68#1:224,4\n153#1:228,4\n159#1:232,4\n208#1:251,4\n165#1:236,7\n179#1:243,4\n189#1:247,4\n*E\n"})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final d f114943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final String f114944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f114945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private okhttp3.internal.concurrent.a f114946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final List<okhttp3.internal.concurrent.a> f114947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f114948f;

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lokhttp3/internal/concurrent/c$a;", "Lokhttp3/internal/concurrent/a;", "<init>", "()V", "", "f", "()J", "Ljava/util/concurrent/CountDownLatch;", "e", "Ljava/util/concurrent/CountDownLatch;", "i", "()Ljava/util/concurrent/CountDownLatch;", "latch", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class a extends okhttp3.internal.concurrent.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @l
        private final CountDownLatch f114949e;

        public a() {
            super(android.support.v4.media.c.a(new StringBuilder(), f.f98162i, " awaitIdle"), false);
            this.f114949e = new CountDownLatch(1);
        }

        @Override // okhttp3.internal.concurrent.a
        public long f() {
            this.f114949e.countDown();
            return -1L;
        }

        @l
        public final CountDownLatch i() {
            return this.f114949e;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"okhttp3/internal/concurrent/c$b", "Lokhttp3/internal/concurrent/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue$execute$1\n*L\n1#1,218:1\n*E\n"})
    public static final class b extends okhttp3.internal.concurrent.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f114950e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, boolean z10, Function0<Unit> function0) {
            super(str, z10);
            this.f114950e = function0;
        }

        @Override // okhttp3.internal.concurrent.a
        public long f() {
            this.f114950e.invoke();
            return -1L;
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.concurrent.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"okhttp3/internal/concurrent/c$c", "Lokhttp3/internal/concurrent/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue$schedule$2\n*L\n1#1,218:1\n*E\n"})
    public static final class C1257c extends okhttp3.internal.concurrent.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0<Long> f114951e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1257c(String str, Function0<Long> function0) {
            super(str, false, 2, null);
            this.f114951e = function0;
        }

        @Override // okhttp3.internal.concurrent.a
        public long f() {
            return this.f114951e.invoke().longValue();
        }
    }

    public c(@l d taskRunner, @l String name) {
        Intrinsics.p(taskRunner, "taskRunner");
        Intrinsics.p(name, "name");
        this.f114943a = taskRunner;
        this.f114944b = name;
        this.f114947e = new ArrayList();
    }

    public static /* synthetic */ void d(c cVar, String name, long j10, boolean z10, Function0 block, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        Intrinsics.p(name, "name");
        Intrinsics.p(block, "block");
        cVar.n(new b(name, z10, block), j10);
    }

    public static /* synthetic */ void o(c cVar, String name, long j10, Function0 block, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        Intrinsics.p(name, "name");
        Intrinsics.p(block, "block");
        cVar.n(new C1257c(name, block), j10);
    }

    public static /* synthetic */ void p(c cVar, okhttp3.internal.concurrent.a aVar, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        cVar.n(aVar, j10);
    }

    public final void a() {
        if (f.f98161h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this.f114943a) {
            try {
                if (b()) {
                    this.f114943a.i(this);
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        okhttp3.internal.concurrent.a aVar = this.f114946d;
        if (aVar != null) {
            Intrinsics.m(aVar);
            if (aVar.a()) {
                this.f114948f = true;
            }
        }
        boolean z10 = false;
        for (int size = this.f114947e.size() - 1; -1 < size; size--) {
            if (this.f114947e.get(size).a()) {
                okhttp3.internal.concurrent.a aVar2 = this.f114947e.get(size);
                d.f114952h.getClass();
                if (d.f114954j.isLoggable(Level.FINE)) {
                    okhttp3.internal.concurrent.b.c(aVar2, this, "canceled");
                }
                this.f114947e.remove(size);
                z10 = true;
            }
        }
        return z10;
    }

    public final void c(@l String name, long j10, boolean z10, @l Function0<Unit> block) {
        Intrinsics.p(name, "name");
        Intrinsics.p(block, "block");
        n(new b(name, z10, block), j10);
    }

    @m
    public final okhttp3.internal.concurrent.a e() {
        return this.f114946d;
    }

    public final boolean f() {
        return this.f114948f;
    }

    @l
    public final List<okhttp3.internal.concurrent.a> g() {
        return this.f114947e;
    }

    @l
    public final String h() {
        return this.f114944b;
    }

    @l
    public final List<okhttp3.internal.concurrent.a> i() {
        List<okhttp3.internal.concurrent.a> listA6;
        synchronized (this.f114943a) {
            listA6 = CollectionsKt.a6(this.f114947e);
        }
        return listA6;
    }

    public final boolean j() {
        return this.f114945c;
    }

    @l
    public final d k() {
        return this.f114943a;
    }

    @l
    public final CountDownLatch l() {
        synchronized (this.f114943a) {
            if (this.f114946d == null && this.f114947e.isEmpty()) {
                return new CountDownLatch(0);
            }
            okhttp3.internal.concurrent.a aVar = this.f114946d;
            if (aVar instanceof a) {
                return ((a) aVar).i();
            }
            for (okhttp3.internal.concurrent.a aVar2 : this.f114947e) {
                if (aVar2 instanceof a) {
                    return ((a) aVar2).i();
                }
            }
            a aVar3 = new a();
            if (q(aVar3, 0L, false)) {
                this.f114943a.i(this);
            }
            return aVar3.i();
        }
    }

    public final void m(@l String name, long j10, @l Function0<Long> block) {
        Intrinsics.p(name, "name");
        Intrinsics.p(block, "block");
        n(new C1257c(name, block), j10);
    }

    public final void n(@l okhttp3.internal.concurrent.a task, long j10) {
        Intrinsics.p(task, "task");
        synchronized (this.f114943a) {
            if (!this.f114945c) {
                if (q(task, j10, false)) {
                    this.f114943a.i(this);
                }
                Unit unit = Unit.f107790a;
            } else if (task.a()) {
                d.f114952h.getClass();
                if (d.f114954j.isLoggable(Level.FINE)) {
                    okhttp3.internal.concurrent.b.c(task, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                d.f114952h.getClass();
                if (d.f114954j.isLoggable(Level.FINE)) {
                    okhttp3.internal.concurrent.b.c(task, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean q(@l okhttp3.internal.concurrent.a task, long j10, boolean z10) {
        Intrinsics.p(task, "task");
        task.e(this);
        long jNanoTime = this.f114943a.h().nanoTime();
        long j11 = jNanoTime + j10;
        int iIndexOf = this.f114947e.indexOf(task);
        if (iIndexOf != -1) {
            if (task.c() <= j11) {
                d.f114952h.getClass();
                if (d.f114954j.isLoggable(Level.FINE)) {
                    okhttp3.internal.concurrent.b.c(task, this, "already scheduled");
                }
                return false;
            }
            this.f114947e.remove(iIndexOf);
        }
        task.g(j11);
        d.f114952h.getClass();
        if (d.f114954j.isLoggable(Level.FINE)) {
            okhttp3.internal.concurrent.b.c(task, this, z10 ? "run again after ".concat(okhttp3.internal.concurrent.b.b(j11 - jNanoTime)) : "scheduled after ".concat(okhttp3.internal.concurrent.b.b(j11 - jNanoTime)));
        }
        Iterator<okhttp3.internal.concurrent.a> it = this.f114947e.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (it.next().c() - jNanoTime > j10) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = this.f114947e.size();
        }
        this.f114947e.add(size, task);
        return size == 0;
    }

    public final void r(@m okhttp3.internal.concurrent.a aVar) {
        this.f114946d = aVar;
    }

    public final void s(boolean z10) {
        this.f114948f = z10;
    }

    public final void t(boolean z10) {
        this.f114945c = z10;
    }

    @l
    public String toString() {
        return this.f114944b;
    }

    public final void u() {
        if (f.f98161h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this.f114943a) {
            try {
                this.f114945c = true;
                if (b()) {
                    this.f114943a.i(this);
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}