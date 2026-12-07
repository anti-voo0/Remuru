package androidx.media3.exoplayer.video.spherical;

import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.i5;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: CameraMotionRenderer.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b extends androidx.media3.exoplayer.b {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f54881w = "CameraMotionRenderer";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f54882x = 100000;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final DecoderInputBuffer f54883s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final s0 f54884t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @q0
    private a f54885u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f54886v;

    public b() {
        super(6);
        this.f54883s = new DecoderInputBuffer(1, 0);
        this.f54884t = new s0();
    }

    @q0
    private float[] u0(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f54884t.h0(byteBuffer.array(), byteBuffer.limit());
        this.f54884t.j0(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i10 = 0; i10 < 3; i10++) {
            fArr[i10] = Float.intBitsToFloat(this.f54884t.F());
        }
        return fArr;
    }

    private void v0() {
        a aVar = this.f54885u;
        if (aVar != null) {
            aVar.c();
        }
    }

    @Override // androidx.media3.exoplayer.i5
    public int a(m0 m0Var) {
        return "application/x-camera-motion".equals(m0Var.f48328p) ? i5.l(4, 0, 0, 0) : i5.l(0, 0, 0, 0);
    }

    @Override // androidx.media3.exoplayer.h5
    public boolean b() {
        return i();
    }

    @Override // androidx.media3.exoplayer.h5
    public void f(long j10, long j11) {
        while (!i() && this.f54886v < 100000 + j10) {
            this.f54883s.f();
            if (r0(X(), this.f54883s, 0) != -4 || this.f54883s.j()) {
                return;
            }
            long j12 = this.f54883s.f50214f;
            this.f54886v = j12;
            boolean z10 = j12 < Z();
            if (this.f54885u != null && !z10) {
                this.f54883s.r();
                ByteBuffer byteBuffer = this.f54883s.f50212d;
                r1.o(byteBuffer);
                float[] fArrU0 = u0(byteBuffer);
                if (fArrU0 != null) {
                    this.f54885u.a(this.f54886v - d0(), fArrU0);
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.b
    protected void g0() {
        v0();
    }

    @Override // androidx.media3.exoplayer.h5, androidx.media3.exoplayer.i5
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // androidx.media3.exoplayer.h5
    public boolean isReady() {
        return true;
    }

    @Override // androidx.media3.exoplayer.b
    protected void j0(long j10, boolean z10, boolean z11) {
        this.f54886v = Long.MIN_VALUE;
        v0();
    }

    @Override // androidx.media3.exoplayer.b, androidx.media3.exoplayer.e5.b
    public void o(int i10, @q0 Object obj) throws ExoPlaybackException {
        if (i10 == 8) {
            this.f54885u = (a) obj;
        }
    }
}