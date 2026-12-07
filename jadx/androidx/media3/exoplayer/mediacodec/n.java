package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.PersistableBundle;
import android.view.Surface;
import androidx.annotation.x0;
import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.mediacodec.u;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: ForwardingMediaCodecAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class n implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f52314a;

    public n(u uVar) {
        this.f52314a = uVar;
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void a(int i10, int i11, androidx.media3.decoder.c cVar, long j10, int i12) {
        this.f52314a.a(i10, i11, cVar, j10, i12);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    @x0(31)
    public void b(List<String> list) {
        this.f52314a.b(list);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public boolean c() {
        return this.f52314a.c();
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void d(Runnable runnable) {
        this.f52314a.d(runnable);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void e(int i10, long j10) {
        this.f52314a.e(i10, j10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public int f(MediaCodec.BufferInfo bufferInfo) {
        return this.f52314a.f(bufferInfo);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void flush() {
        this.f52314a.flush();
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public boolean g(u.c cVar) {
        return this.f52314a.g(cVar);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    @androidx.annotation.q0
    public ByteBuffer getInputBuffer(int i10) {
        return this.f52314a.getInputBuffer(i10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    @x0(26)
    public PersistableBundle getMetrics() {
        return this.f52314a.getMetrics();
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    @androidx.annotation.q0
    public ByteBuffer getOutputBuffer(int i10) {
        return this.f52314a.getOutputBuffer(i10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public MediaFormat getOutputFormat() {
        return this.f52314a.getOutputFormat();
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void h(u.d dVar, Handler handler) {
        this.f52314a.h(dVar, handler);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void i(int i10) {
        this.f52314a.i(i10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    @x0(35)
    public void j() {
        this.f52314a.j();
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    @x0(31)
    public void k(List<String> list) {
        this.f52314a.k(list);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void l(Surface surface) {
        this.f52314a.l(surface);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public int m() {
        return this.f52314a.m();
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void queueInputBuffer(int i10, int i11, int i12, long j10, int i13) {
        this.f52314a.queueInputBuffer(i10, i11, i12, j10, i13);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void release() {
        this.f52314a.release();
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void releaseOutputBuffer(int i10, boolean z10) {
        this.f52314a.releaseOutputBuffer(i10, z10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.u
    public void setParameters(Bundle bundle) {
        this.f52314a.setParameters(bundle);
    }
}