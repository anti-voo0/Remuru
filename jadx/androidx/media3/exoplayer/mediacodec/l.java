package androidx.media3.exoplayer.mediacodec;

import androidx.annotation.m1;
import androidx.media3.decoder.DecoderInputBuffer;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: BatchBuffer.java */
/* JADX INFO: loaded from: classes3.dex */
final class l extends DecoderInputBuffer {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f52299p = 32;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @m1
    static final int f52300q = 3072000;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f52301m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f52302n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f52303o;

    public l() {
        super(2, 0);
        this.f52303o = 32;
    }

    private boolean w(DecoderInputBuffer decoderInputBuffer) {
        ByteBuffer byteBuffer;
        if (!A()) {
            return true;
        }
        if (this.f52302n >= this.f52303o) {
            return false;
        }
        ByteBuffer byteBuffer2 = decoderInputBuffer.f50212d;
        if (byteBuffer2 != null && (byteBuffer = this.f50212d) != null) {
            if (byteBuffer2.remaining() + byteBuffer.position() > f52300q) {
                return false;
            }
        }
        return true;
    }

    public boolean A() {
        return this.f52302n > 0;
    }

    public void B(@androidx.annotation.g0(from = 1) int i10) {
        com.google.common.base.j0.d(i10 > 0);
        this.f52303o = i10;
    }

    @Override // androidx.media3.decoder.DecoderInputBuffer, androidx.media3.decoder.a
    public void f() {
        super.f();
        this.f52302n = 0;
    }

    public boolean v(DecoderInputBuffer decoderInputBuffer) {
        com.google.common.base.j0.d(!decoderInputBuffer.s());
        com.google.common.base.j0.d(!decoderInputBuffer.i());
        com.google.common.base.j0.d(!decoderInputBuffer.j());
        if (!w(decoderInputBuffer)) {
            return false;
        }
        int i10 = this.f52302n;
        this.f52302n = i10 + 1;
        if (i10 == 0) {
            this.f50214f = decoderInputBuffer.f50214f;
            if (decoderInputBuffer.l()) {
                o(1);
            }
        }
        ByteBuffer byteBuffer = decoderInputBuffer.f50212d;
        if (byteBuffer != null) {
            q(byteBuffer.remaining());
            this.f50212d.put(byteBuffer);
        }
        this.f52301m = decoderInputBuffer.f50214f;
        return true;
    }

    public long x() {
        return this.f50214f;
    }

    public long y() {
        return this.f52301m;
    }

    public int z() {
        return this.f52302n;
    }
}