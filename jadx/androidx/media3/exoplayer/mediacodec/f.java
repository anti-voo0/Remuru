package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.PersistableBundle;
import android.os.Trace;
import android.view.Surface;
import androidx.annotation.m1;
import androidx.annotation.x0;
import androidx.media3.exoplayer.mediacodec.f;
import androidx.media3.exoplayer.mediacodec.u;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: AsynchronousMediaCodecAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
final class f implements u {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f52246g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f52247h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f52248i = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f52249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f52250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f52251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private final s f52252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f52253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f52254f;

    /* JADX INFO: compiled from: AsynchronousMediaCodecAdapter.java */
    public static final class b implements u.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.common.base.s0<HandlerThread> f52255b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.common.base.s0<HandlerThread> f52256c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f52257d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f52258e;

        public b(final int i10) {
            this(new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.mediacodec.g
                @Override // com.google.common.base.s0
                public final Object get() {
                    return f.b.d(i10);
                }
            }, new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.mediacodec.h
                @Override // com.google.common.base.s0
                public final Object get() {
                    return f.b.c(i10);
                }
            });
        }

        public static /* synthetic */ HandlerThread c(int i10) {
            return new HandlerThread(f.q(i10));
        }

        public static /* synthetic */ HandlerThread d(int i10) {
            return new HandlerThread(f.r(i10));
        }

        @androidx.annotation.k(api = 36)
        private static boolean h() {
            return Build.VERSION.SDK_INT >= 36;
        }

        @Override // androidx.media3.exoplayer.mediacodec.u.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public f a(u.a aVar) throws Exception {
            Exception exc;
            MediaCodec mediaCodecCreateByCodecName;
            v iVar;
            int i10;
            f fVar;
            String str = aVar.f52330a.f52339a;
            f fVar2 = null;
            try {
                Trace.beginSection("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    if (this.f52257d && h()) {
                        iVar = new t0(mediaCodecCreateByCodecName);
                        i10 = 4;
                    } else {
                        iVar = new i(mediaCodecCreateByCodecName, this.f52256c.get(), this.f52258e);
                        i10 = 0;
                    }
                    fVar = new f(mediaCodecCreateByCodecName, this.f52255b.get(), iVar, aVar.f52335f);
                } catch (Exception e10) {
                    exc = e10;
                }
                try {
                    Trace.endSection();
                    Surface surface = aVar.f52333d;
                    if (surface == null && aVar.f52330a.f52349k && Build.VERSION.SDK_INT >= 35) {
                        i10 |= 8;
                    }
                    fVar.v(aVar.f52331b, surface, aVar.f52334e, i10);
                    return fVar;
                } catch (Exception e11) {
                    exc = e11;
                    fVar2 = fVar;
                    if (fVar2 != null) {
                        fVar2.release();
                        throw exc;
                    }
                    if (mediaCodecCreateByCodecName == null) {
                        throw exc;
                    }
                    mediaCodecCreateByCodecName.release();
                    throw exc;
                }
            } catch (Exception e12) {
                exc = e12;
                mediaCodecCreateByCodecName = null;
            }
        }

        @androidx.media3.common.util.u
        public void f(boolean z10) {
            this.f52257d = z10;
        }

        @androidx.media3.common.util.u
        public void g(boolean z10) {
            this.f52258e = z10;
        }

        public b(com.google.common.base.s0<HandlerThread> s0Var, com.google.common.base.s0<HandlerThread> s0Var2) {
            this.f52255b = s0Var;
            this.f52256c = s0Var2;
            this.f52257d = true;
        }
    }

    public static /* synthetic */ void n(f fVar, u.d dVar, MediaCodec mediaCodec, long j10, long j11) {
        fVar.getClass();
        dVar.a(fVar, j10, j11);
    }

    public static /* synthetic */ void o(f fVar, Runnable runnable) {
        fVar.f52251c.b();
        fVar.f52250b.r(runnable);
    }

    static String q(int i10) {
        return u(i10, "ExoPlayer:MediaCodecQueueingThread:");
    }

    static String r(int i10) {
        return u(i10, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    private static String s(int i10) {
        return u(i10, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    private static String t(int i10) {
        return u(i10, "ExoPlayer:MediaCodecQueueingThread:");
    }

    private static String u(int i10, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        if (i10 == 1) {
            sb2.append("Audio");
        } else if (i10 == 2) {
            sb2.append("Video");
        } else {
            sb2.append("Unknown(");
            sb2.append(i10);
            sb2.append(")");
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(@androidx.annotation.q0 MediaFormat mediaFormat, @androidx.annotation.q0 Surface surface, @androidx.annotation.q0 MediaCrypto mediaCrypto, int i10) {
        s sVar;
        this.f52250b.h(this.f52249a);
        Trace.beginSection("configureCodec");
        this.f52249a.configure(mediaFormat, surface, mediaCrypto, i10);
        Trace.endSection();
        this.f52251c.start();
        Trace.beginSection("startCodec");
        this.f52249a.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (sVar = this.f52252d) != null) {
            sVar.b(this.f52249a);
        }
        this.f52254f = 1;
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void a(int i10, int i11, androidx.media3.decoder.c cVar, long j10, int i12) {
        this.f52251c.a(i10, i11, cVar, j10, i12);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    @x0(31)
    public void b(List<String> list) {
        c.a(this.f52249a, list);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public boolean c() {
        return false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void d(final Runnable runnable) {
        this.f52250b.r(new Runnable() { // from class: androidx.media3.exoplayer.mediacodec.d
            @Override // java.lang.Runnable
            public final void run() {
                f.o(this.f52240a, runnable);
            }
        });
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void e(int i10, long j10) {
        this.f52249a.releaseOutputBuffer(i10, j10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public int f(MediaCodec.BufferInfo bufferInfo) {
        this.f52251c.b();
        return this.f52250b.d(bufferInfo);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void flush() {
        this.f52251c.flush();
        this.f52249a.flush();
        this.f52250b.e();
        this.f52249a.start();
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public boolean g(u.c cVar) {
        this.f52250b.p(cVar);
        return true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    @androidx.annotation.q0
    public ByteBuffer getInputBuffer(int i10) {
        return this.f52249a.getInputBuffer(i10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    @x0(26)
    public PersistableBundle getMetrics() {
        return this.f52249a.getMetrics();
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    @androidx.annotation.q0
    public ByteBuffer getOutputBuffer(int i10) {
        return this.f52249a.getOutputBuffer(i10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public MediaFormat getOutputFormat() {
        return this.f52250b.g();
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void h(final u.d dVar, Handler handler) {
        this.f52249a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: androidx.media3.exoplayer.mediacodec.e
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                f.n(this.f52244a, dVar, mediaCodec, j10, j11);
            }
        }, handler);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void i(int i10) {
        this.f52249a.setVideoScalingMode(i10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    @x0(35)
    public void j() {
        androidx.media3.exoplayer.mediacodec.a.a(this.f52249a);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    @x0(31)
    public void k(List<String> list) {
        androidx.media3.exoplayer.mediacodec.b.a(this.f52249a, list);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void l(Surface surface) {
        this.f52249a.setOutputSurface(surface);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public int m() {
        this.f52251c.b();
        return this.f52250b.c();
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void queueInputBuffer(int i10, int i11, int i12, long j10, int i13) {
        this.f52251c.queueInputBuffer(i10, i11, i12, j10, i13);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void release() {
        s sVar;
        s sVar2;
        try {
            if (this.f52254f == 1) {
                this.f52251c.shutdown();
                this.f52250b.q();
            }
            this.f52254f = 2;
            if (this.f52253e) {
                return;
            }
            try {
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 30 && i10 < 33) {
                    this.f52249a.stop();
                }
                if (i10 >= 35 && (sVar2 = this.f52252d) != null) {
                    sVar2.d(this.f52249a);
                }
                this.f52249a.release();
                this.f52253e = true;
            } finally {
            }
        } catch (Throwable th) {
            if (!this.f52253e) {
                try {
                    int i11 = Build.VERSION.SDK_INT;
                    if (i11 >= 30 && i11 < 33) {
                        this.f52249a.stop();
                    }
                    if (i11 >= 35 && (sVar = this.f52252d) != null) {
                        sVar.d(this.f52249a);
                    }
                    this.f52249a.release();
                    this.f52253e = true;
                } finally {
                }
            }
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void releaseOutputBuffer(int i10, boolean z10) {
        this.f52249a.releaseOutputBuffer(i10, z10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void setParameters(Bundle bundle) {
        this.f52251c.setParameters(bundle);
    }

    @m1
    void w(MediaCodec.CodecException codecException) {
        this.f52250b.onError(this.f52249a, codecException);
    }

    @m1
    void x(MediaFormat mediaFormat) {
        this.f52250b.onOutputFormatChanged(this.f52249a, mediaFormat);
    }

    private f(MediaCodec mediaCodec, HandlerThread handlerThread, v vVar, @androidx.annotation.q0 s sVar) {
        this.f52249a = mediaCodec;
        this.f52250b = new k(handlerThread);
        this.f52251c = vVar;
        this.f52252d = sVar;
        this.f52254f = 0;
    }
}