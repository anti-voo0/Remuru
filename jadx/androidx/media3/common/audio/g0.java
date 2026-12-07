package androidx.media3.common.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.work.z0;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ToInt16PcmAudioProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class g0 extends q {
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    @Override // androidx.media3.common.audio.AudioProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        int i11 = this.f47754b.f47608c;
        if (i11 == 3) {
            i10 *= 2;
        } else if (i11 == 4) {
            i10 /= 2;
        } else {
            if (i11 != 21) {
                if (i11 != 22) {
                    if (i11 != 268435456) {
                        if (i11 != 1342177280) {
                            if (i11 != 1610612736) {
                                if (i11 != 1879048192) {
                                    throw new IllegalStateException();
                                }
                                i10 /= 4;
                            }
                        }
                    }
                }
            }
            i10 /= 3;
            i10 *= 2;
        }
        ByteBuffer byteBufferN = n(i10);
        int i12 = this.f47754b.f47608c;
        if (i12 == 3) {
            while (iPosition < iLimit) {
                byteBufferN.put((byte) 0);
                byteBufferN.put((byte) ((byteBuffer.get(iPosition) & 255) + z0.f65976n));
                iPosition++;
            }
        } else if (i12 == 4) {
            while (iPosition < iLimit) {
                short sW = (short) (r1.w(byteBuffer.getFloat(iPosition), -1.0f, 1.0f) * 32767.0f);
                byteBufferN.put((byte) (sW & 255));
                byteBufferN.put((byte) ((sW >> 8) & 255));
                iPosition += 4;
            }
        } else if (i12 == 21) {
            while (iPosition < iLimit) {
                byteBufferN.put(byteBuffer.get(iPosition + 1));
                byteBufferN.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else if (i12 == 22) {
            while (iPosition < iLimit) {
                byteBufferN.put(byteBuffer.get(iPosition + 2));
                byteBufferN.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        } else if (i12 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferN.put(byteBuffer.get(iPosition + 1));
                byteBufferN.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i12 == 1342177280) {
            while (iPosition < iLimit) {
                byteBufferN.put(byteBuffer.get(iPosition + 1));
                byteBufferN.put(byteBuffer.get(iPosition));
                iPosition += 3;
            }
        } else if (i12 == 1610612736) {
            while (iPosition < iLimit) {
                byteBufferN.put(byteBuffer.get(iPosition + 1));
                byteBufferN.put(byteBuffer.get(iPosition));
                iPosition += 4;
            }
        } else {
            if (i12 != 1879048192) {
                throw new IllegalStateException();
            }
            while (iPosition < iLimit) {
                short sV = (short) (r1.v(byteBuffer.getDouble(iPosition), -1.0d, 1.0d) * 32767.0d);
                byteBufferN.put((byte) (sV & 255));
                byteBufferN.put((byte) ((sV >> 8) & 255));
                iPosition += 8;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferN.flip();
    }

    @Override // androidx.media3.common.audio.q
    public AudioProcessor.a i(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        int i10 = aVar.f47608c;
        if (i10 == 3 || i10 == 2 || i10 == 268435456 || i10 == 21 || i10 == 1342177280 || i10 == 22 || i10 == 1610612736 || i10 == 4 || i10 == 1879048192) {
            return i10 != 2 ? new AudioProcessor.a(aVar.f47606a, aVar.f47607b, 2) : AudioProcessor.a.f47605e;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(aVar);
    }
}