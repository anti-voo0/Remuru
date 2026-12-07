package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import androidx.annotation.b0;
import androidx.annotation.c1;
import androidx.annotation.n1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.core.graphics.a0;
import androidx.core.graphics.h0;
import androidx.core.provider.h;
import androidx.emoji2.text.g;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public class m extends g.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final b f45658k = new b();

    /* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
    public static class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f45659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f45660b;

        public a(long j10) {
            this.f45659a = j10;
        }

        @Override // androidx.emoji2.text.m.d
        public long a() {
            if (this.f45660b == 0) {
                this.f45660b = SystemClock.uptimeMillis();
                return 0L;
            }
            long jUptimeMillis = SystemClock.uptimeMillis() - this.f45660b;
            if (jUptimeMillis > this.f45659a) {
                return -1L;
            }
            return Math.min(Math.max(jUptimeMillis, 1000L), this.f45659a - jUptimeMillis);
        }
    }

    /* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
    @c1({c1.a.LIBRARY})
    public static class b {
        @q0
        public Typeface a(@o0 Context context, @o0 h.c cVar) throws PackageManager.NameNotFoundException {
            return a0.d(context, null, new h.c[]{cVar}, 0);
        }

        @o0
        public h.b b(@o0 Context context, @o0 androidx.core.provider.f fVar) throws PackageManager.NameNotFoundException {
            return androidx.core.provider.h.b(context, null, fVar);
        }

        public void c(@o0 Context context, @o0 Uri uri, @o0 ContentObserver contentObserver) {
            context.getContentResolver().registerContentObserver(uri, false, contentObserver);
        }

        public void d(@o0 Context context, @o0 ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
    static class c implements g.j {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f45661l = "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        private final Context f45662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @o0
        private final androidx.core.provider.f f45663b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @o0
        private final b f45664c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @o0
        private final Object f45665d = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @q0
        @b0("mLock")
        private Handler f45666e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @q0
        @b0("mLock")
        private Executor f45667f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @q0
        @b0("mLock")
        private ThreadPoolExecutor f45668g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @q0
        @b0("mLock")
        private d f45669h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @q0
        @b0("mLock")
        g.k f45670i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @q0
        @b0("mLock")
        private ContentObserver f45671j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @q0
        @b0("mLock")
        private Runnable f45672k;

        /* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
        class a extends ContentObserver {
            a(Handler handler) {
                super(handler);
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z10, Uri uri) {
                c.this.d();
            }
        }

        c(@o0 Context context, @o0 androidx.core.provider.f fVar, @o0 b bVar) {
            androidx.core.util.t.m(context, "Context cannot be null");
            androidx.core.util.t.m(fVar, "FontRequest cannot be null");
            this.f45662a = context.getApplicationContext();
            this.f45663b = fVar;
            this.f45664c = bVar;
        }

        private void b() {
            synchronized (this.f45665d) {
                try {
                    this.f45670i = null;
                    ContentObserver contentObserver = this.f45671j;
                    if (contentObserver != null) {
                        this.f45664c.d(this.f45662a, contentObserver);
                        this.f45671j = null;
                    }
                    Handler handler = this.f45666e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f45672k);
                    }
                    this.f45666e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f45668g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f45667f = null;
                    this.f45668g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @n1
        private h.c e() {
            try {
                h.b bVarB = this.f45664c.b(this.f45662a, this.f45663b);
                if (bVarB.e() != 0) {
                    throw new RuntimeException("fetchFonts failed (" + bVarB.e() + ")");
                }
                h.c[] cVarArrC = bVarB.c();
                if (cVarArrC == null || cVarArrC.length == 0) {
                    throw new RuntimeException("fetchFonts failed (empty result)");
                }
                return cVarArrC[0];
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException("provider not found", e10);
            }
        }

        @n1
        @x0(19)
        private void f(Uri uri, long j10) {
            synchronized (this.f45665d) {
                try {
                    Handler handlerD = this.f45666e;
                    if (handlerD == null) {
                        handlerD = androidx.emoji2.text.d.d();
                        this.f45666e = handlerD;
                    }
                    if (this.f45671j == null) {
                        a aVar = new a(handlerD);
                        this.f45671j = aVar;
                        this.f45664c.c(this.f45662a, uri, aVar);
                    }
                    if (this.f45672k == null) {
                        this.f45672k = new Runnable() { // from class: androidx.emoji2.text.o
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f45675a.d();
                            }
                        };
                    }
                    handlerD.postDelayed(this.f45672k, j10);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.emoji2.text.g.j
        @x0(19)
        public void a(@o0 g.k kVar) {
            androidx.core.util.t.m(kVar, "LoaderCallback cannot be null");
            synchronized (this.f45665d) {
                this.f45670i = kVar;
            }
            d();
        }

        @n1
        @x0(19)
        void c() {
            synchronized (this.f45665d) {
                try {
                    if (this.f45670i == null) {
                        return;
                    }
                    try {
                        h.c cVarE = e();
                        int iB = cVarE.b();
                        if (iB == 2) {
                            synchronized (this.f45665d) {
                                try {
                                    d dVar = this.f45669h;
                                    if (dVar != null) {
                                        long jA = dVar.a();
                                        if (jA >= 0) {
                                            f(cVarE.d(), jA);
                                            return;
                                        }
                                    }
                                } finally {
                                }
                            }
                        }
                        if (iB != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iB + ")");
                        }
                        try {
                            androidx.core.os.q0.b("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceA = this.f45664c.a(this.f45662a, cVarE);
                            ByteBuffer byteBufferF = h0.f(this.f45662a, null, cVarE.d());
                            if (byteBufferF == null || typefaceA == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            q qVarE = q.e(typefaceA, byteBufferF);
                            Trace.endSection();
                            synchronized (this.f45665d) {
                                try {
                                    g.k kVar = this.f45670i;
                                    if (kVar != null) {
                                        kVar.b(qVarE);
                                    }
                                } finally {
                                }
                            }
                            b();
                        } catch (Throwable th) {
                            androidx.core.os.q0.d();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        synchronized (this.f45665d) {
                            try {
                                g.k kVar2 = this.f45670i;
                                if (kVar2 != null) {
                                    kVar2.a(th2);
                                }
                                b();
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        @x0(19)
        void d() {
            synchronized (this.f45665d) {
                try {
                    if (this.f45670i == null) {
                        return;
                    }
                    if (this.f45667f == null) {
                        ThreadPoolExecutor threadPoolExecutorC = androidx.emoji2.text.d.c("emojiCompat");
                        this.f45668g = threadPoolExecutorC;
                        this.f45667f = threadPoolExecutorC;
                    }
                    this.f45667f.execute(new Runnable() { // from class: androidx.emoji2.text.n
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f45674a.c();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void g(@o0 Executor executor) {
            synchronized (this.f45665d) {
                this.f45667f = executor;
            }
        }

        public void h(@q0 d dVar) {
            synchronized (this.f45665d) {
                this.f45669h = dVar;
            }
        }
    }

    /* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
    public static abstract class d {
        public abstract long a();
    }

    public m(@o0 Context context, @o0 androidx.core.provider.f fVar) {
        super(new c(context, fVar, f45658k));
    }

    @o0
    @Deprecated
    public m l(@q0 Handler handler) {
        if (handler == null) {
            return this;
        }
        m(new androidx.emoji2.text.a(handler));
        return this;
    }

    @o0
    public m m(@o0 Executor executor) {
        ((c) this.f45610a).g(executor);
        return this;
    }

    @o0
    public m n(@q0 d dVar) {
        ((c) this.f45610a).h(dVar);
        return this;
    }

    @c1({c1.a.LIBRARY})
    public m(@o0 Context context, @o0 androidx.core.provider.f fVar, @o0 b bVar) {
        super(new c(context, fVar, bVar));
    }
}