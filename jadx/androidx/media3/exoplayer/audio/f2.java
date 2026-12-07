package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ToFloatPcmAudioProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class f2 extends androidx.media3.common.audio.q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f50930i = Float.floatToIntBits(Float.NaN);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final double f50931j = 4.656612875245797E-10d;

    private static void o(int i10, ByteBuffer byteBuffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (((double) i10) * f50931j));
        if (iFloatToIntBits == f50930i) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void c(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferN;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        int i11 = this.f47754b.f47608c;
        if (i11 == 2) {
            byteBufferN = n(i10 * 2);
            while (iPosition < iLimit) {
                o(((byteBuffer.get(iPosition) & 255) << 16) | ((byteBuffer.get(iPosition + 1) & 255) << 24), byteBufferN);
                iPosition += 2;
            }
        } else if (i11 == 1342177280) {
            byteBufferN = n((i10 / 3) * 4);
            while (iPosition < iLimit) {
                o(((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24), byteBufferN);
                iPosition += 3;
            }
        } else if (i11 == 1610612736) {
            byteBufferN = n(i10);
            while (iPosition < iLimit) {
                o((byteBuffer.get(iPosition + 3) & 255) | ((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24), byteBufferN);
                iPosition += 4;
            }
        } else if (i11 == 1879048192) {
            byteBufferN = n(i10 / 2);
            while (iPosition < iLimit) {
                byteBufferN.putFloat((float) byteBuffer.getDouble(iPosition));
                iPosition += 8;
            }
        } else if (i11 == 21) {
            byteBufferN = n((i10 / 3) * 4);
            while (iPosition < iLimit) {
                o(((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24), byteBufferN);
                iPosition += 3;
            }
        } else {
            if (i11 != 22) {
                throw new IllegalStateException();
            }
            byteBufferN = n(i10);
            while (iPosition < iLimit) {
                o((byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24), byteBufferN);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferN.flip();
    }

    @Override // androidx.media3.common.audio.q
    public AudioProcessor.a i(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        int i10 = aVar.f47608c;
        if (androidx.media3.common.util.r1.o1(i10) || i10 == 2) {
            return i10 != 4 ? new AudioProcessor.a(aVar.f47606a, aVar.f47607b, 4) : AudioProcessor.a.f47605e;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(aVar);
    }
}