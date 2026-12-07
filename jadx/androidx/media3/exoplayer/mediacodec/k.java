package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.mediacodec.u;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: AsynchronousMediaCodecCallback.java */
/* JADX INFO: loaded from: classes3.dex */
final class k extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerThread f52285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f52286c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("lock")
    private MediaFormat f52291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("lock")
    private MediaFormat f52292i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("lock")
    private MediaCodec.CodecException f52293j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("lock")
    private MediaCodec.CryptoException f52294k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private long f52295l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private boolean f52296m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("lock")
    private IllegalStateException f52297n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("lock")
    private u.c f52298o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f52284a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private final androidx.media3.common.util.j f52287d = new androidx.media3.common.util.j();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private final androidx.media3.common.util.j f52288e = new androidx.media3.common.util.j();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private final ArrayDeque<MediaCodec.BufferInfo> f52289f = new ArrayDeque<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private final ArrayDeque<MediaFormat> f52290g = new ArrayDeque<>();

    k(HandlerThread handlerThread) {
        this.f52285b = handlerThread;
    }

    @androidx.annotation.b0("lock")
    private void b(MediaFormat mediaFormat) {
        this.f52288e.a(-2);
        this.f52290g.add(mediaFormat);
    }

    @androidx.annotation.b0("lock")
    private void f() {
        if (!this.f52290g.isEmpty()) {
            this.f52292i = this.f52290g.getLast();
        }
        this.f52287d.b();
        this.f52288e.b();
        this.f52289f.clear();
        this.f52290g.clear();
    }

    @androidx.annotation.b0("lock")
    private boolean i() {
        return this.f52295l > 0 || this.f52296m;
    }

    @androidx.annotation.b0("lock")
    private void j() {
        k();
        m();
        l();
    }

    @androidx.annotation.b0("lock")
    private void k() {
        IllegalStateException illegalStateException = this.f52297n;
        if (illegalStateException == null) {
            return;
        }
        this.f52297n = null;
        throw illegalStateException;
    }

    @androidx.annotation.b0("lock")
    private void l() {
        MediaCodec.CryptoException cryptoException = this.f52294k;
        if (cryptoException == null) {
            return;
        }
        this.f52294k = null;
        throw cryptoException;
    }

    @androidx.annotation.b0("lock")
    private void m() {
        MediaCodec.CodecException codecException = this.f52293j;
        if (codecException == null) {
            return;
        }
        this.f52293j = null;
        throw codecException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        synchronized (this.f52284a) {
            try {
                if (this.f52296m) {
                    return;
                }
                long j10 = this.f52295l - 1;
                this.f52295l = j10;
                if (j10 > 0) {
                    return;
                }
                if (j10 < 0) {
                    o(new IllegalStateException());
                } else {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void o(IllegalStateException illegalStateException) {
        synchronized (this.f52284a) {
            this.f52297n = illegalStateException;
        }
    }

    public int c() {
        synchronized (this.f52284a) {
            try {
                j();
                int iE = -1;
                if (i()) {
                    return -1;
                }
                if (!this.f52287d.d()) {
                    iE = this.f52287d.e();
                }
                return iE;
            } finally {
            }
        }
    }

    public int d(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f52284a) {
            try {
                j();
                if (i()) {
                    return -1;
                }
                if (this.f52288e.d()) {
                    return -1;
                }
                int iE = this.f52288e.e();
                if (iE >= 0) {
                    this.f52291h.getClass();
                    MediaCodec.BufferInfo bufferInfoRemove = this.f52289f.remove();
                    bufferInfo.set(bufferInfoRemove.offset, bufferInfoRemove.size, bufferInfoRemove.presentationTimeUs, bufferInfoRemove.flags);
                } else if (iE == -2) {
                    this.f52291h = this.f52290g.remove();
                }
                return iE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        synchronized (this.f52284a) {
            this.f52295l++;
            Handler handler = this.f52286c;
            r1.o(handler);
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.mediacodec.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f52283a.n();
                }
            });
        }
    }

    public MediaFormat g() {
        MediaFormat mediaFormat;
        synchronized (this.f52284a) {
            try {
                mediaFormat = this.f52291h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    public void h(MediaCodec mediaCodec) {
        com.google.common.base.j0.g0(this.f52286c == null);
        this.f52285b.start();
        Handler handler = new Handler(this.f52285b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f52286c = handler;
    }

    @Override // android.media.MediaCodec.Callback
    public void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f52284a) {
            this.f52294k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f52284a) {
            this.f52293j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
        synchronized (this.f52284a) {
            try {
                this.f52287d.a(i10);
                u.c cVar = this.f52298o;
                if (cVar != null) {
                    cVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f52284a) {
            try {
                MediaFormat mediaFormat = this.f52292i;
                if (mediaFormat != null) {
                    b(mediaFormat);
                    this.f52292i = null;
                }
                this.f52288e.a(i10);
                this.f52289f.add(bufferInfo);
                u.c cVar = this.f52298o;
                if (cVar != null) {
                    cVar.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f52284a) {
            b(mediaFormat);
            this.f52292i = null;
        }
    }

    public void p(u.c cVar) {
        synchronized (this.f52284a) {
            this.f52298o = cVar;
        }
    }

    public void q() {
        synchronized (this.f52284a) {
            this.f52296m = true;
            this.f52285b.quit();
            f();
        }
    }

    public void r(Runnable runnable) {
        synchronized (this.f52284a) {
            j();
            runnable.run();
        }
    }
}