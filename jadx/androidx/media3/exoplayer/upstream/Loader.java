package androidx.media3.exoplayer.upstream;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import androidx.annotation.q0;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import com.google.common.base.j0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@h1
public final class Loader implements o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f54073e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f54074f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f54075g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f54076h = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f54079k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c f54080l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.media3.exoplayer.util.c f54081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private d<? extends e> f54082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private IOException f54083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f54072d = "ExoPlayer:Loader:";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f54077i = i(false, -9223372036854775807L);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f54078j = i(true, -9223372036854775807L);

    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th) {
            String str;
            StringBuilder sb2 = new StringBuilder("Unexpected ");
            sb2.append(th.getClass().getSimpleName());
            if (th.getMessage() != null) {
                str = ": " + th.getMessage();
            } else {
                str = "";
            }
            sb2.append(str);
            super(sb2.toString(), th);
        }
    }

    public interface b<T extends e> {
        c h(T t10, long j10, long j11, IOException iOException, int i10);

        default void n(T t10, long j10, long j11, int i10) {
        }

        void q(T t10, long j10, long j11, boolean z10);

        void w(T t10, long j10, long j11);
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f54084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f54085b;

        public boolean c() {
            int i10 = this.f54084a;
            return i10 == 0 || i10 == 1;
        }

        private c(int i10, long j10) {
            this.f54084a = i10;
            this.f54085b = j10;
        }
    }

    @SuppressLint({"HandlerLeak"})
    private final class d<T extends e> extends Handler implements Runnable {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f54086k = "LoadTask";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final int f54087l = 1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final int f54088m = 2;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int f54089n = 3;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final int f54090o = 4;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f54091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f54092b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f54093c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        private b<T> f54094d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @q0
        private IOException f54095e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f54096f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @q0
        private Thread f54097g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f54098h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private volatile boolean f54099i;

        public d(Looper looper, T t10, b<T> bVar, int i10, long j10) {
            super(looper);
            this.f54092b = t10;
            this.f54094d = bVar;
            this.f54091a = i10;
            this.f54093c = j10;
        }

        private void b() {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j10 = jElapsedRealtime - this.f54093c;
            b<T> bVar = this.f54094d;
            bVar.getClass();
            bVar.n(this.f54092b, jElapsedRealtime, j10, this.f54096f);
            this.f54095e = null;
            androidx.media3.exoplayer.util.c cVar = Loader.this.f54081a;
            d dVar = Loader.this.f54082b;
            dVar.getClass();
            cVar.execute(dVar);
        }

        private void c() {
            Loader.this.f54082b = null;
        }

        private long d() {
            return Math.min((this.f54096f - 1) * 1000, 5000);
        }

        public void a(boolean z10) {
            this.f54099i = z10;
            this.f54095e = null;
            if (hasMessages(1)) {
                this.f54098h = true;
                removeMessages(1);
                if (!z10) {
                    sendEmptyMessage(2);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f54098h = true;
                        this.f54092b.c();
                        Thread thread = this.f54097g;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z10) {
                c();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                b<T> bVar = this.f54094d;
                bVar.getClass();
                bVar.q(this.f54092b, jElapsedRealtime, jElapsedRealtime - this.f54093c, true);
                this.f54094d = null;
            }
        }

        public void e(int i10) throws IOException {
            IOException iOException = this.f54095e;
            if (iOException != null && this.f54096f > i10) {
                throw iOException;
            }
        }

        public void f(long j10) {
            j0.g0(Loader.this.f54082b == null);
            Loader.this.f54082b = this;
            if (j10 > 0) {
                sendEmptyMessageDelayed(1, j10);
            } else {
                b();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f54099i) {
                return;
            }
            int i10 = message.what;
            if (i10 == 1) {
                b();
                return;
            }
            if (i10 == 4) {
                throw ((Error) message.obj);
            }
            c();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j10 = jElapsedRealtime - this.f54093c;
            b<T> bVar = this.f54094d;
            bVar.getClass();
            if (this.f54098h) {
                bVar.q(this.f54092b, jElapsedRealtime, j10, false);
                return;
            }
            int i11 = message.what;
            if (i11 == 2) {
                try {
                    bVar.w(this.f54092b, jElapsedRealtime, j10);
                    return;
                } catch (RuntimeException e10) {
                    c0.e("LoadTask", "Unexpected exception handling load completed", e10);
                    Loader.this.f54083c = new UnexpectedLoaderException(e10);
                    return;
                }
            }
            if (i11 != 3) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f54095e = iOException;
            int i12 = this.f54096f + 1;
            this.f54096f = i12;
            c cVarH = bVar.h(this.f54092b, jElapsedRealtime, j10, iOException, i12);
            if (cVarH.f54084a == 3) {
                Loader.this.f54083c = this.f54095e;
            } else if (cVarH.f54084a != 2) {
                if (cVarH.f54084a == 1) {
                    this.f54096f = 1;
                }
                f(cVarH.f54085b != -9223372036854775807L ? cVarH.f54085b : d());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            try {
                synchronized (this) {
                    z10 = this.f54098h;
                    this.f54097g = Thread.currentThread();
                }
                if (!z10) {
                    Trace.beginSection("load:".concat(this.f54092b.getClass().getSimpleName()));
                    try {
                        this.f54092b.a();
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f54097g = null;
                    Thread.interrupted();
                }
                if (this.f54099i) {
                    return;
                }
                sendEmptyMessage(2);
            } catch (IOException e10) {
                if (this.f54099i) {
                    return;
                }
                obtainMessage(3, e10).sendToTarget();
            } catch (Exception e11) {
                if (this.f54099i) {
                    return;
                }
                c0.e("LoadTask", "Unexpected exception loading stream", e11);
                obtainMessage(3, new UnexpectedLoaderException(e11)).sendToTarget();
            } catch (OutOfMemoryError e12) {
                if (this.f54099i) {
                    return;
                }
                c0.e("LoadTask", "OutOfMemory error loading stream", e12);
                obtainMessage(3, new UnexpectedLoaderException(e12)).sendToTarget();
            } catch (Error e13) {
                if (!this.f54099i) {
                    c0.e("LoadTask", "Unexpected error loading stream", e13);
                    obtainMessage(4, e13).sendToTarget();
                }
                throw e13;
            }
        }
    }

    public interface e {
        void a() throws IOException;

        void c();
    }

    public interface f {
        void m();
    }

    private static final class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f54101a;

        public g(f fVar) {
            this.f54101a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f54101a.m();
        }
    }

    static {
        long j10 = -9223372036854775807L;
        f54079k = new c(2, j10);
        f54080l = new c(3, j10);
    }

    public Loader(String str) {
        this(androidx.media3.exoplayer.util.c.Q3(r1.O1("ExoPlayer:Loader:" + str), new n()));
    }

    public static c i(boolean z10, long j10) {
        return new c(z10 ? 1 : 0, j10);
    }

    @Override // androidx.media3.exoplayer.upstream.o
    public void a(int i10) throws IOException {
        IOException iOException = this.f54083c;
        if (iOException != null) {
            throw iOException;
        }
        d<? extends e> dVar = this.f54082b;
        if (dVar != null) {
            if (i10 == Integer.MIN_VALUE) {
                i10 = dVar.f54091a;
            }
            dVar.e(i10);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.o
    public void b() throws IOException {
        a(Integer.MIN_VALUE);
    }

    public void g() {
        d<? extends e> dVar = this.f54082b;
        dVar.getClass();
        dVar.a(false);
    }

    public void h() {
        this.f54083c = null;
    }

    public boolean j() {
        return this.f54083c != null;
    }

    public boolean k() {
        return this.f54082b != null;
    }

    public void l() {
        m(null);
    }

    public void m(@q0 f fVar) {
        d<? extends e> dVar = this.f54082b;
        if (dVar != null) {
            dVar.a(true);
        }
        if (fVar != null) {
            this.f54081a.execute(new g(fVar));
        }
        this.f54081a.release();
    }

    public <T extends e> long n(T t10, b<T> bVar, int i10) {
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        this.f54083c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new d(looperMyLooper, t10, bVar, i10, jElapsedRealtime).f(0L);
        return jElapsedRealtime;
    }

    public Loader(androidx.media3.exoplayer.util.c cVar) {
        this.f54081a = cVar;
    }
}