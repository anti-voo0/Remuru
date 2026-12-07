package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.m1;
import androidx.compose.animation.core.a2;
import androidx.media3.common.util.r1;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: AsynchronousMediaCodecBufferEnqueuer.java */
/* JADX INFO: loaded from: classes3.dex */
class i implements v {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f52263h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f52264i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f52265j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f52266k = 4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.b0("MESSAGE_PARAMS_INSTANCE_POOL")
    private static final ArrayDeque<b> f52267l = new ArrayDeque<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Object f52268m = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f52269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerThread f52270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f52271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReference<RuntimeException> f52272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.media3.common.util.p f52273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f52274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f52275g;

    /* JADX INFO: compiled from: AsynchronousMediaCodecBufferEnqueuer.java */
    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            i.this.i(message);
        }
    }

    /* JADX INFO: compiled from: AsynchronousMediaCodecBufferEnqueuer.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52277a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f52278b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f52279c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final MediaCodec.CryptoInfo f52280d = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f52281e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f52282f;

        b() {
        }

        public void a(int i10, int i11, int i12, long j10, int i13) {
            this.f52277a = i10;
            this.f52278b = i11;
            this.f52279c = i12;
            this.f52281e = j10;
            this.f52282f = i13;
        }
    }

    public i(MediaCodec mediaCodec, HandlerThread handlerThread, boolean z10) {
        this(mediaCodec, handlerThread, new androidx.media3.common.util.p(), z10);
    }

    private void e() throws InterruptedException {
        this.f52273e.e();
        Handler handler = this.f52271c;
        handler.getClass();
        handler.obtainMessage(3).sendToTarget();
        this.f52273e.a();
    }

    private static void f(androidx.media3.decoder.c cVar, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = cVar.f50226f;
        cryptoInfo.numBytesOfClearData = h(cVar.f50224d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = h(cVar.f50225e, cryptoInfo.numBytesOfEncryptedData);
        byte[] bArrG = g(cVar.f50222b, cryptoInfo.key);
        bArrG.getClass();
        cryptoInfo.key = bArrG;
        byte[] bArrG2 = g(cVar.f50221a, cryptoInfo.iv);
        bArrG2.getClass();
        cryptoInfo.iv = bArrG2;
        cryptoInfo.mode = cVar.f50223c;
        cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(cVar.f50227g, cVar.f50228h));
    }

    @androidx.annotation.q0
    private static byte[] g(@androidx.annotation.q0 byte[] bArr, @androidx.annotation.q0 byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    @androidx.annotation.q0
    private static int[] h(@androidx.annotation.q0 int[] iArr, @androidx.annotation.q0 int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void i(Message message) {
        b bVar;
        b bVar2;
        int i10 = message.what;
        if (i10 == 1) {
            bVar = (b) message.obj;
            j(bVar.f52277a, bVar.f52278b, bVar.f52279c, bVar.f52281e, bVar.f52282f);
        } else {
            if (i10 != 2) {
                bVar2 = null;
                if (i10 == 3) {
                    this.f52273e.g();
                } else if (i10 != 4) {
                    a2.a(this.f52272d, null, new IllegalStateException(String.valueOf(message.what)));
                } else {
                    l((Bundle) message.obj);
                }
                if (bVar2 == null) {
                    o(bVar2);
                    return;
                }
                return;
            }
            bVar = (b) message.obj;
            k(bVar.f52277a, bVar.f52278b, bVar.f52280d, bVar.f52281e, bVar.f52282f);
        }
        bVar2 = bVar;
        if (bVar2 == null) {
        }
    }

    private void j(int i10, int i11, int i12, long j10, int i13) {
        try {
            this.f52269a.queueInputBuffer(i10, i11, i12, j10, i13);
        } catch (RuntimeException e10) {
            a2.a(this.f52272d, null, e10);
        }
    }

    private void k(int i10, int i11, MediaCodec.CryptoInfo cryptoInfo, long j10, int i12) {
        try {
            if (Build.VERSION.SDK_INT >= 31 && !this.f52274f) {
                this.f52269a.queueSecureInputBuffer(i10, i11, cryptoInfo, j10, i12);
                return;
            }
            synchronized (f52268m) {
                this.f52269a.queueSecureInputBuffer(i10, i11, cryptoInfo, j10, i12);
            }
        } catch (RuntimeException e10) {
            a2.a(this.f52272d, null, e10);
        }
    }

    private void l(Bundle bundle) {
        try {
            this.f52269a.setParameters(bundle);
        } catch (RuntimeException e10) {
            a2.a(this.f52272d, null, e10);
        }
    }

    private void m() throws InterruptedException {
        Handler handler = this.f52271c;
        handler.getClass();
        handler.removeCallbacksAndMessages(null);
        e();
    }

    private static b n() {
        ArrayDeque<b> arrayDeque = f52267l;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new b();
                }
                return arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void o(b bVar) {
        ArrayDeque<b> arrayDeque = f52267l;
        synchronized (arrayDeque) {
            arrayDeque.add(bVar);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.v
    public void a(int i10, int i11, androidx.media3.decoder.c cVar, long j10, int i12) {
        b();
        b bVarN = n();
        bVarN.a(i10, i11, 0, j10, i12);
        f(cVar, bVarN.f52280d);
        Handler handler = this.f52271c;
        r1.o(handler);
        handler.obtainMessage(2, bVarN).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.mediacodec.v
    public void b() {
        RuntimeException andSet = this.f52272d.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.v
    public void c() throws InterruptedException {
        e();
    }

    @Override // androidx.media3.exoplayer.mediacodec.v
    public void flush() {
        if (this.f52275g) {
            try {
                m();
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e10);
            }
        }
    }

    @m1(otherwise = 5)
    void p(RuntimeException runtimeException) {
        this.f52272d.set(runtimeException);
    }

    @Override // androidx.media3.exoplayer.mediacodec.v
    public void queueInputBuffer(int i10, int i11, int i12, long j10, int i13) {
        b();
        b bVarN = n();
        bVarN.a(i10, i11, i12, j10, i13);
        Handler handler = this.f52271c;
        r1.o(handler);
        handler.obtainMessage(1, bVarN).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.mediacodec.v
    public void setParameters(Bundle bundle) {
        b();
        Handler handler = this.f52271c;
        r1.o(handler);
        handler.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.mediacodec.v
    public void shutdown() {
        if (this.f52275g) {
            flush();
            this.f52270b.quit();
        }
        this.f52275g = false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.v
    public void start() {
        if (this.f52275g) {
            return;
        }
        this.f52270b.start();
        this.f52271c = new a(this.f52270b.getLooper());
        this.f52275g = true;
    }

    @m1
    i(MediaCodec mediaCodec, HandlerThread handlerThread, androidx.media3.common.util.p pVar, boolean z10) {
        this.f52269a = mediaCodec;
        this.f52270b = handlerThread;
        this.f52273e = pVar;
        this.f52274f = z10;
        this.f52272d = new AtomicReference<>();
    }
}