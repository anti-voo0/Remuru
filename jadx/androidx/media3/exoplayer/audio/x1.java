package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.decoder.DecoderInputBuffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;

/* JADX INFO: compiled from: OggOpusAudioPacketizer.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class x1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f51182d = 22;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f51183e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f51184f = 28;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f51185g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f51186h = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.google.common.base.c.F, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, -128, -69, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f51187i = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, com.google.common.base.c.f81822m, -103, 87, 83, 1, com.google.common.base.c.f81827r, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteBuffer f51188a = AudioProcessor.f47603a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f51190c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f51189b = 2;

    private ByteBuffer b(ByteBuffer byteBuffer, @androidx.annotation.q0 byte[] bArr) {
        int i10;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i11 = iLimit - iPosition;
        int i12 = (i11 + 255) / 255;
        int length = i12 + 27 + i11;
        if (this.f51189b == 2) {
            int length2 = bArr != null ? bArr.length + 28 : f51186h.length;
            length += f51187i.length + length2;
            i10 = length2;
        } else {
            i10 = 0;
        }
        ByteBuffer byteBufferC = c(length);
        if (this.f51189b == 2) {
            if (bArr != null) {
                e(byteBufferC, bArr);
            } else {
                byteBufferC.put(f51186h);
            }
            byteBufferC.put(f51187i);
        }
        int iJ = this.f51190c + androidx.media3.container.j.j(byteBuffer);
        this.f51190c = iJ;
        f(byteBufferC, iJ, this.f51189b, i12, false);
        for (int i13 = 0; i13 < i12; i13++) {
            if (i11 >= 255) {
                byteBufferC.put((byte) -1);
                i11 -= 255;
            } else {
                byteBufferC.put((byte) i11);
                i11 = 0;
            }
        }
        while (iPosition < iLimit) {
            byteBufferC.put(byteBuffer.get(iPosition));
            iPosition++;
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferC.flip();
        if (this.f51189b == 2) {
            byte[] bArrArray = byteBufferC.array();
            int iArrayOffset = byteBufferC.arrayOffset() + i10;
            byte[] bArr2 = f51187i;
            byteBufferC.putInt(i10 + bArr2.length + 22, androidx.media3.common.util.r1.G(bArrArray, iArrayOffset + bArr2.length, byteBufferC.limit() - byteBufferC.position(), 0));
        } else {
            byteBufferC.putInt(22, androidx.media3.common.util.r1.G(byteBufferC.array(), byteBufferC.arrayOffset(), byteBufferC.limit() - byteBufferC.position(), 0));
        }
        this.f51189b++;
        return byteBufferC;
    }

    private ByteBuffer c(int i10) {
        if (this.f51188a.capacity() < i10) {
            this.f51188a = ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.f51188a.clear();
        }
        return this.f51188a;
    }

    private void e(ByteBuffer byteBuffer, byte[] bArr) {
        f(byteBuffer, 0L, 0, 1, true);
        byteBuffer.put(com.google.common.primitives.u.a(bArr.length));
        byteBuffer.put(bArr);
        byteBuffer.putInt(22, androidx.media3.common.util.r1.G(byteBuffer.array(), byteBuffer.arrayOffset(), bArr.length + 28, 0));
        byteBuffer.position(bArr.length + 28);
    }

    private void f(ByteBuffer byteBuffer, long j10, int i10, int i11, boolean z10) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z10 ? (byte) 2 : (byte) 0);
        byteBuffer.putLong(j10);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i10);
        byteBuffer.putInt(0);
        byteBuffer.put(com.google.common.primitives.u.a(i11));
    }

    public void a(DecoderInputBuffer decoderInputBuffer, List<byte[]> list) {
        decoderInputBuffer.f50212d.getClass();
        if (decoderInputBuffer.f50212d.limit() - decoderInputBuffer.f50212d.position() == 0) {
            return;
        }
        this.f51188a = b(decoderInputBuffer.f50212d, (this.f51189b == 2 && (list.size() == 1 || list.size() == 3)) ? list.get(0) : null);
        decoderInputBuffer.f();
        decoderInputBuffer.q(this.f51188a.remaining());
        decoderInputBuffer.f50212d.put(this.f51188a);
        decoderInputBuffer.r();
    }

    public void d() {
        this.f51188a = AudioProcessor.f47603a;
        this.f51190c = 0;
        this.f51189b = 2;
    }
}