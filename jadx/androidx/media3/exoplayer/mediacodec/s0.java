package androidx.media3.exoplayer.mediacodec;

import android.annotation.SuppressLint;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.PersistableBundle;
import android.os.Trace;
import android.view.Surface;
import androidx.annotation.x0;
import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.mediacodec.u;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: SynchronousMediaCodecAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class s0 implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f52327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    private final s f52328b;

    /* JADX INFO: compiled from: SynchronousMediaCodecAdapter.java */
    public static class b implements u.b {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
        /* JADX WARN: Type inference failed for: r0v0, types: [androidx.media3.exoplayer.mediacodec.s0$a] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        @Override // androidx.media3.exoplayer.mediacodec.u.b
        @SuppressLint({"WrongConstant"})
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public u a(u.a aVar) throws Throwable {
            MediaCodec mediaCodec = 0;
            mediaCodec = 0;
            try {
                MediaCodec mediaCodecC = c(aVar);
                try {
                    Trace.beginSection("configureCodec");
                    Surface surface = aVar.f52333d;
                    mediaCodecC.configure(aVar.f52331b, surface, aVar.f52334e, (surface == null && aVar.f52330a.f52349k && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
                    Trace.endSection();
                    Trace.beginSection("startCodec");
                    mediaCodecC.start();
                    Trace.endSection();
                    return new s0(mediaCodecC, aVar.f52335f);
                } catch (IOException e10) {
                    e = e10;
                    mediaCodec = mediaCodecC;
                    if (mediaCodec != 0) {
                        mediaCodec.release();
                    }
                    throw e;
                } catch (RuntimeException e11) {
                    e = e11;
                    mediaCodec = mediaCodecC;
                    if (mediaCodec != 0) {
                    }
                    throw e;
                }
            } catch (IOException e12) {
                e = e12;
            } catch (RuntimeException e13) {
                e = e13;
            }
        }

        protected MediaCodec c(u.a aVar) throws IOException {
            aVar.f52330a.getClass();
            String str = aVar.f52330a.f52339a;
            Trace.beginSection("createCodec:" + str);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            Trace.endSection();
            return mediaCodecCreateByCodecName;
        }
    }

    public static /* synthetic */ void n(s0 s0Var, u.d dVar, MediaCodec mediaCodec, long j10, long j11) {
        s0Var.getClass();
        dVar.a(s0Var, j10, j11);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void a(int i10, int i11, androidx.media3.decoder.c cVar, long j10, int i12) {
        this.f52327a.queueSecureInputBuffer(i10, i11, cVar.a(), j10, i12);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    @x0(31)
    public void b(List<String> list) {
        c.a(this.f52327a, list);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public boolean c() {
        return false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void e(int i10, long j10) {
        this.f52327a.releaseOutputBuffer(i10, j10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public int f(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f52327a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void flush() {
        this.f52327a.flush();
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    @androidx.annotation.q0
    public ByteBuffer getInputBuffer(int i10) {
        return this.f52327a.getInputBuffer(i10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    @x0(26)
    public PersistableBundle getMetrics() {
        return this.f52327a.getMetrics();
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    @androidx.annotation.q0
    public ByteBuffer getOutputBuffer(int i10) {
        return this.f52327a.getOutputBuffer(i10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public MediaFormat getOutputFormat() {
        return this.f52327a.getOutputFormat();
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void h(final u.d dVar, Handler handler) {
        this.f52327a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: androidx.media3.exoplayer.mediacodec.r0
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                s0.n(this.f52320a, dVar, mediaCodec, j10, j11);
            }
        }, handler);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void i(int i10) {
        this.f52327a.setVideoScalingMode(i10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    @x0(35)
    public void j() {
        androidx.media3.exoplayer.mediacodec.a.a(this.f52327a);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    @x0(31)
    public void k(List<String> list) {
        androidx.media3.exoplayer.mediacodec.b.a(this.f52327a, list);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void l(Surface surface) {
        this.f52327a.setOutputSurface(surface);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public int m() {
        return this.f52327a.dequeueInputBuffer(0L);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void queueInputBuffer(int i10, int i11, int i12, long j10, int i13) {
        this.f52327a.queueInputBuffer(i10, i11, i12, j10, i13);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void release() {
        s sVar;
        s sVar2;
        try {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30 && i10 < 33) {
                this.f52327a.stop();
            }
            if (i10 >= 35 && (sVar2 = this.f52328b) != null) {
                sVar2.d(this.f52327a);
            }
            this.f52327a.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && (sVar = this.f52328b) != null) {
                sVar.d(this.f52327a);
            }
            this.f52327a.release();
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void releaseOutputBuffer(int i10, boolean z10) {
        this.f52327a.releaseOutputBuffer(i10, z10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void setParameters(Bundle bundle) {
        this.f52327a.setParameters(bundle);
    }

    private s0(MediaCodec mediaCodec, @androidx.annotation.q0 s sVar) {
        this.f52327a = mediaCodec;
        this.f52328b = sVar;
        if (Build.VERSION.SDK_INT < 35 || sVar == null) {
            return;
        }
        sVar.b(mediaCodec);
    }
}