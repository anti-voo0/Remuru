package okio;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Pipe.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000b\u001a\u00020\b*\u00020\u00062\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH\u0082\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010%\u001a\u00020\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010(\u001a\u00020\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\"\u0010+\u001a\u00020\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010 \u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R$\u0010/\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010,\u001a\u0004\b-\u0010\u0011\"\u0004\b.\u0010\u000fR\u0017\u00104\u001a\u0002008\u0006¢\u0006\f\n\u0004\b!\u00101\u001a\u0004\b2\u00103R\u0017\u00109\u001a\u0002058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b6\u00108R\u0017\u0010\r\u001a\u00020\u00068G¢\u0006\f\n\u0004\b-\u0010,\u001a\u0004\b:\u0010\u0011R\u0017\u0010=\u001a\u00020\u00128G¢\u0006\f\n\u0004\b2\u0010;\u001a\u0004\b<\u0010\u0014¨\u0006>"}, d2 = {"Lokio/u0;", "", "", "maxBufferSize", "<init>", "(J)V", "Lokio/a1;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "block", "e", "(Lokio/a1;Lkotlin/jvm/functions/Function1;)V", "sink", "d", "(Lokio/a1;)V", "a", "()Lokio/a1;", "Lokio/c1;", "b", "()Lokio/c1;", "c", "()V", "J", "k", "()J", "Lokio/l;", "Lokio/l;", "f", "()Lokio/l;", "buffer", "", "Z", "g", "()Z", "n", "(Z)V", "canceled", "l", "p", "sinkClosed", "m", "q", "sourceClosed", "Lokio/a1;", "i", "o", "foldedSink", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "j", "()Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/Condition;", "h", "Ljava/util/concurrent/locks/Condition;", "()Ljava/util/concurrent/locks/Condition;", "condition", "r", "Lokio/c1;", "s", "source", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPipe.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pipe.kt\nokio/Pipe\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Timeout.kt\nokio/Timeout\n*L\n1#1,262:1\n1#2:263\n302#3,26:264\n*S KotlinDebug\n*F\n+ 1 Pipe.kt\nokio/Pipe\n*L\n222#1:264,26\n*E\n"})
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f115955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final l f115956b = new l();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f115957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f115958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f115959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private a1 f115960f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final ReentrantLock f115961g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Condition f115962h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final a1 f115963i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final c1 f115964j;

    /* JADX INFO: compiled from: Pipe.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"okio/u0$a", "Lokio/a1;", "Lokio/l;", "source", "", "byteCount", "", "m3", "(Lokio/l;J)V", "flush", "()V", "close", "Lokio/f1;", "I", "()Lokio/f1;", "a", "Lokio/f1;", "timeout", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPipe.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pipe.kt\nokio/Pipe$sink$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Pipe.kt\nokio/Pipe\n+ 4 Timeout.kt\nokio/Timeout\n*L\n1#1,262:1\n1#2:263\n222#3:264\n223#3:291\n222#3:292\n223#3:319\n222#3:320\n223#3:347\n302#4,26:265\n302#4,26:293\n302#4,26:321\n*S KotlinDebug\n*F\n+ 1 Pipe.kt\nokio/Pipe$sink$1\n*L\n87#1:264\n87#1:291\n106#1:292\n106#1:319\n124#1:320\n124#1:347\n87#1:265,26\n106#1:293,26\n124#1:321,26\n*E\n"})
    public static final class a implements a1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final f1 f115965a = new f1();

        a() {
        }

        @Override // okio.a1
        @qd.l
        public f1 I() {
            return this.f115965a;
        }

        @Override // okio.a1, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            ReentrantLock reentrantLockJ = u0.this.j();
            u0 u0Var = u0.this;
            reentrantLockJ.lock();
            try {
                if (u0Var.l()) {
                    reentrantLockJ.unlock();
                    return;
                }
                a1 a1VarI = u0Var.i();
                if (a1VarI == null) {
                    if (u0Var.m() && u0Var.f().size() > 0) {
                        throw new IOException("source is closed");
                    }
                    u0Var.p(true);
                    u0Var.h().signalAll();
                    a1VarI = null;
                }
                Unit unit = Unit.f107790a;
                reentrantLockJ.unlock();
                if (a1VarI != null) {
                    u0 u0Var2 = u0.this;
                    f1 f1VarI = a1VarI.I();
                    f1 f1VarI2 = u0Var2.r().I();
                    long jL = f1VarI.l();
                    long jA = f1.f115746e.a(f1VarI2.l(), f1VarI.l());
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    f1VarI.k(jA, timeUnit);
                    if (!f1VarI.h()) {
                        if (f1VarI2.h()) {
                            f1VarI.g(f1VarI2.f());
                        }
                        try {
                            a1VarI.close();
                            f1VarI.k(jL, timeUnit);
                            if (f1VarI2.h()) {
                                f1VarI.c();
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            f1VarI.k(jL, TimeUnit.NANOSECONDS);
                            if (f1VarI2.h()) {
                                f1VarI.c();
                            }
                            throw th;
                        }
                    }
                    long jF = f1VarI.f();
                    if (f1VarI2.h()) {
                        f1VarI.g(Math.min(f1VarI.f(), f1VarI2.f()));
                    }
                    try {
                        a1VarI.close();
                        f1VarI.k(jL, timeUnit);
                        if (f1VarI2.h()) {
                            f1VarI.g(jF);
                        }
                    } catch (Throwable th2) {
                        f1VarI.k(jL, TimeUnit.NANOSECONDS);
                        if (f1VarI2.h()) {
                            f1VarI.g(jF);
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                reentrantLockJ.unlock();
                throw th3;
            }
        }

        @Override // okio.a1, java.io.Flushable
        public void flush() {
            ReentrantLock reentrantLockJ = u0.this.j();
            u0 u0Var = u0.this;
            reentrantLockJ.lock();
            try {
                if (u0Var.l()) {
                    throw new IllegalStateException("closed");
                }
                if (u0Var.g()) {
                    throw new IOException("canceled");
                }
                a1 a1VarI = u0Var.i();
                if (a1VarI == null) {
                    if (u0Var.m() && u0Var.f().size() > 0) {
                        throw new IOException("source is closed");
                    }
                    a1VarI = null;
                }
                Unit unit = Unit.f107790a;
                reentrantLockJ.unlock();
                if (a1VarI != null) {
                    u0 u0Var2 = u0.this;
                    f1 f1VarI = a1VarI.I();
                    f1 f1VarI2 = u0Var2.r().I();
                    long jL = f1VarI.l();
                    long jA = f1.f115746e.a(f1VarI2.l(), f1VarI.l());
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    f1VarI.k(jA, timeUnit);
                    if (!f1VarI.h()) {
                        if (f1VarI2.h()) {
                            f1VarI.g(f1VarI2.f());
                        }
                        try {
                            a1VarI.flush();
                            f1VarI.k(jL, timeUnit);
                            if (f1VarI2.h()) {
                                f1VarI.c();
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            f1VarI.k(jL, TimeUnit.NANOSECONDS);
                            if (f1VarI2.h()) {
                                f1VarI.c();
                            }
                            throw th;
                        }
                    }
                    long jF = f1VarI.f();
                    if (f1VarI2.h()) {
                        f1VarI.g(Math.min(f1VarI.f(), f1VarI2.f()));
                    }
                    try {
                        a1VarI.flush();
                        f1VarI.k(jL, timeUnit);
                        if (f1VarI2.h()) {
                            f1VarI.g(jF);
                        }
                    } catch (Throwable th2) {
                        f1VarI.k(jL, TimeUnit.NANOSECONDS);
                        if (f1VarI2.h()) {
                            f1VarI.g(jF);
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                reentrantLockJ.unlock();
                throw th3;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0078, code lost:
        
            r1 = kotlin.Unit.f107790a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x007a, code lost:
        
            r0.unlock();
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x007d, code lost:
        
            if (r2 == null) goto L59;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
        
            r0 = r12.f115966b;
            r1 = r2.I();
            r0 = r0.r().I();
            r3 = r1.l();
            r5 = okio.f1.f115746e.a(r0.l(), r1.l());
            r7 = java.util.concurrent.TimeUnit.NANOSECONDS;
            r1.k(r5, r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00a8, code lost:
        
            if (r1.h() == false) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00aa, code lost:
        
            r5 = r1.f();
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00b2, code lost:
        
            if (r0.h() == false) goto L68;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00b4, code lost:
        
            r1.g(java.lang.Math.min(r1.f(), r0.f()));
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00c3, code lost:
        
            r2.m3(r13, r14);
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00c6, code lost:
        
            r1.k(r3, r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00cd, code lost:
        
            if (r0.h() == false) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00cf, code lost:
        
            r1.g(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00d2, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00d3, code lost:
        
            r13 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00d4, code lost:
        
            r1.k(r3, java.util.concurrent.TimeUnit.NANOSECONDS);
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00dd, code lost:
        
            if (r0.h() != false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00df, code lost:
        
            r1.g(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00e2, code lost:
        
            throw r13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00e7, code lost:
        
            if (r0.h() == false) goto L66;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00e9, code lost:
        
            r1.g(r0.f());
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00f0, code lost:
        
            r2.m3(r13, r14);
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00f3, code lost:
        
            r1.k(r3, r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00fa, code lost:
        
            if (r0.h() == false) goto L81;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00fc, code lost:
        
            r1.c();
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00ff, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x0100, code lost:
        
            r13 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x0101, code lost:
        
            r1.k(r3, java.util.concurrent.TimeUnit.NANOSECONDS);
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x010a, code lost:
        
            if (r0.h() != false) goto L57;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x010c, code lost:
        
            r1.c();
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x010f, code lost:
        
            throw r13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x0110, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:80:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:?, code lost:
        
            return;
         */
        @Override // okio.a1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m3(@qd.l l source, long j10) {
            a1 a1VarI;
            Intrinsics.p(source, "source");
            ReentrantLock reentrantLockJ = u0.this.j();
            u0 u0Var = u0.this;
            reentrantLockJ.lock();
            try {
                if (u0Var.l()) {
                    throw new IllegalStateException("closed");
                }
                if (!u0Var.g()) {
                    while (true) {
                        if (j10 <= 0) {
                            a1VarI = null;
                            break;
                        }
                        a1VarI = u0Var.i();
                        if (a1VarI != null) {
                            break;
                        }
                        if (u0Var.m()) {
                            throw new IOException("source is closed");
                        }
                        long jK = u0Var.k() - u0Var.f().size();
                        if (jK == 0) {
                            this.f115965a.a(u0Var.h());
                            if (u0Var.g()) {
                                throw new IOException("canceled");
                            }
                        } else {
                            long jMin = Math.min(jK, j10);
                            u0Var.f().m3(source, jMin);
                            j10 -= jMin;
                            u0Var.h().signalAll();
                        }
                    }
                } else {
                    throw new IOException("canceled");
                }
            } catch (Throwable th) {
                reentrantLockJ.unlock();
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: Pipe.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"okio/u0$b", "Lokio/c1;", "Lokio/l;", "sink", "", "byteCount", "D4", "(Lokio/l;J)J", "", "close", "()V", "Lokio/f1;", "I", "()Lokio/f1;", "a", "Lokio/f1;", "timeout", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPipe.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pipe.kt\nokio/Pipe$source$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,262:1\n1#2:263\n*E\n"})
    public static final class b implements c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final f1 f115967a = new f1();

        b() {
        }

        @Override // okio.c1
        public long D4(@qd.l l sink, long j10) {
            Intrinsics.p(sink, "sink");
            ReentrantLock reentrantLockJ = u0.this.j();
            u0 u0Var = u0.this;
            reentrantLockJ.lock();
            try {
                if (u0Var.m()) {
                    throw new IllegalStateException("closed");
                }
                if (u0Var.g()) {
                    throw new IOException("canceled");
                }
                while (u0Var.f().size() == 0) {
                    if (u0Var.l()) {
                        reentrantLockJ.unlock();
                        return -1L;
                    }
                    this.f115967a.a(u0Var.h());
                    if (u0Var.g()) {
                        throw new IOException("canceled");
                    }
                }
                long jD4 = u0Var.f().D4(sink, j10);
                u0Var.h().signalAll();
                reentrantLockJ.unlock();
                return jD4;
            } catch (Throwable th) {
                reentrantLockJ.unlock();
                throw th;
            }
        }

        @Override // okio.c1
        @qd.l
        public f1 I() {
            return this.f115967a;
        }

        @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            ReentrantLock reentrantLockJ = u0.this.j();
            u0 u0Var = u0.this;
            reentrantLockJ.lock();
            try {
                u0Var.q(true);
                u0Var.h().signalAll();
                Unit unit = Unit.f107790a;
            } finally {
                reentrantLockJ.unlock();
            }
        }
    }

    public u0(long j10) {
        this.f115955a = j10;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f115961g = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        Intrinsics.o(conditionNewCondition, "newCondition(...)");
        this.f115962h = conditionNewCondition;
        if (j10 < 1) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("maxBufferSize < 1: ", j10).toString());
        }
        this.f115963i = new a();
        this.f115964j = new b();
    }

    private final void e(a1 a1Var, Function1<? super a1, Unit> function1) {
        f1 f1VarI = a1Var.I();
        f1 f1VarI2 = this.f115963i.I();
        long jL = f1VarI.l();
        long jA = f1.f115746e.a(f1VarI2.l(), f1VarI.l());
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        f1VarI.k(jA, timeUnit);
        if (!f1VarI.h()) {
            if (f1VarI2.h()) {
                f1VarI.g(f1VarI2.f());
            }
            try {
                function1.invoke(a1Var);
                Unit unit = Unit.f107790a;
                f1VarI.k(jL, timeUnit);
                if (f1VarI2.h()) {
                    f1VarI.c();
                    return;
                }
                return;
            } catch (Throwable th) {
                f1VarI.k(jL, TimeUnit.NANOSECONDS);
                if (f1VarI2.h()) {
                    f1VarI.c();
                }
                throw th;
            }
        }
        long jF = f1VarI.f();
        if (f1VarI2.h()) {
            f1VarI.g(Math.min(f1VarI.f(), f1VarI2.f()));
        }
        try {
            function1.invoke(a1Var);
            Unit unit2 = Unit.f107790a;
            f1VarI.k(jL, timeUnit);
            if (f1VarI2.h()) {
                f1VarI.g(jF);
            }
        } catch (Throwable th2) {
            f1VarI.k(jL, TimeUnit.NANOSECONDS);
            if (f1VarI2.h()) {
                f1VarI.g(jF);
            }
            throw th2;
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "sink", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_sink")
    public final a1 a() {
        return this.f115963i;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "source", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_source")
    public final c1 b() {
        return this.f115964j;
    }

    public final void c() {
        ReentrantLock reentrantLock = this.f115961g;
        reentrantLock.lock();
        try {
            this.f115957c = true;
            this.f115956b.c();
            this.f115962h.signalAll();
            Unit unit = Unit.f107790a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0057, code lost:
    
        kotlin.jvm.internal.Intrinsics.S("sinkBuffer");
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(@qd.l a1 sink) throws IOException {
        l lVar;
        boolean z10;
        Intrinsics.p(sink, "sink");
        while (true) {
            this.f115961g.lock();
            try {
                if (this.f115960f != null) {
                    throw new IllegalStateException("sink already folded");
                }
                if (this.f115957c) {
                    this.f115960f = sink;
                    throw new IOException("canceled");
                }
                boolean z11 = this.f115958d;
                if (this.f115956b.c4()) {
                    this.f115959e = true;
                    this.f115960f = sink;
                    lVar = null;
                    z10 = true;
                } else {
                    lVar = new l();
                    l lVar2 = this.f115956b;
                    lVar.m3(lVar2, lVar2.size());
                    this.f115962h.signalAll();
                    z10 = false;
                }
                Unit unit = Unit.f107790a;
                if (z10) {
                    if (z11) {
                        sink.close();
                        return;
                    }
                    return;
                }
                if (lVar == null) {
                    break;
                }
                try {
                    sink.m3(lVar, lVar.size());
                    sink.flush();
                } catch (Throwable th) {
                    ReentrantLock reentrantLock = this.f115961g;
                    reentrantLock.lock();
                    this.f115959e = true;
                    this.f115962h.signalAll();
                    Unit unit2 = Unit.f107790a;
                    throw th;
                }
                ReentrantLock reentrantLock2 = this.f115961g;
                reentrantLock2.lock();
                try {
                    this.f115959e = true;
                    this.f115962h.signalAll();
                    Unit unit22 = Unit.f107790a;
                    throw th;
                } finally {
                    reentrantLock2.unlock();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @qd.l
    public final l f() {
        return this.f115956b;
    }

    public final boolean g() {
        return this.f115957c;
    }

    @qd.l
    public final Condition h() {
        return this.f115962h;
    }

    @qd.m
    public final a1 i() {
        return this.f115960f;
    }

    @qd.l
    public final ReentrantLock j() {
        return this.f115961g;
    }

    public final long k() {
        return this.f115955a;
    }

    public final boolean l() {
        return this.f115958d;
    }

    public final boolean m() {
        return this.f115959e;
    }

    public final void n(boolean z10) {
        this.f115957c = z10;
    }

    public final void o(@qd.m a1 a1Var) {
        this.f115960f = a1Var;
    }

    public final void p(boolean z10) {
        this.f115958d = z10;
    }

    public final void q(boolean z10) {
        this.f115959e = z10;
    }

    @qd.l
    @JvmName(name = "sink")
    public final a1 r() {
        return this.f115963i;
    }

    @qd.l
    @JvmName(name = "source")
    public final c1 s() {
        return this.f115964j;
    }
}