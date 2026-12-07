package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: ChannelMappingAudioProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class g1 extends androidx.media3.common.audio.q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private int[] f50960i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    private int[] f50961j;

    /* JADX WARN: Removed duplicated region for block: B:27:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    @Override // androidx.media3.common.audio.AudioProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(ByteBuffer byteBuffer) {
        int[] iArr = this.f50961j;
        iArr.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferN = n(((iLimit - iPosition) / this.f47754b.f47609d) * this.f47755c.f47609d);
        while (iPosition < iLimit) {
            for (int i10 : iArr) {
                int iJ0 = (androidx.media3.common.util.r1.j0(this.f47754b.f47608c) * i10) + iPosition;
                int i11 = this.f47754b.f47608c;
                if (i11 == 2) {
                    byteBufferN.putShort(byteBuffer.getShort(iJ0));
                } else if (i11 == 3) {
                    byteBufferN.put(byteBuffer.get(iJ0));
                } else if (i11 == 4) {
                    byteBufferN.putFloat(byteBuffer.getFloat(iJ0));
                } else if (i11 == 21) {
                    androidx.media3.common.util.r1.d2(byteBufferN, androidx.media3.common.util.r1.B0(byteBuffer, iJ0));
                } else if (i11 == 22) {
                    byteBufferN.putInt(byteBuffer.getInt(iJ0));
                } else if (i11 != 268435456) {
                    if (i11 != 1342177280) {
                        if (i11 != 1610612736) {
                            if (i11 != 1879048192) {
                                throw new IllegalStateException("Unexpected encoding: " + this.f47754b.f47608c);
                            }
                            byteBufferN.putDouble(byteBuffer.getDouble(iJ0));
                        }
                    }
                }
            }
            iPosition += this.f47754b.f47609d;
        }
        byteBuffer.position(iLimit);
        byteBufferN.flip();
    }

    @Override // androidx.media3.common.audio.q
    public AudioProcessor.a i(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        int[] iArr = this.f50960i;
        if (iArr == null) {
            return AudioProcessor.a.f47605e;
        }
        if (!androidx.media3.common.util.r1.p1(aVar.f47608c)) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        boolean z10 = aVar.f47607b != iArr.length;
        int i10 = 0;
        while (i10 < iArr.length) {
            int i11 = iArr[i10];
            if (i11 >= aVar.f47607b) {
                throw new AudioProcessor.UnhandledAudioFormatException("Channel map (" + Arrays.toString(iArr) + ") trying to access non-existent input channel.", aVar);
            }
            z10 |= i11 != i10;
            i10++;
        }
        return z10 ? new AudioProcessor.a(aVar.f47606a, iArr.length, aVar.f47608c) : AudioProcessor.a.f47605e;
    }

    @Override // androidx.media3.common.audio.q
    protected void k(AudioProcessor.b bVar) {
        this.f50961j = this.f50960i;
    }

    @Override // androidx.media3.common.audio.q
    protected void m() {
        this.f50961j = null;
        this.f50960i = null;
    }

    public void o(@androidx.annotation.q0 int[] iArr) {
        this.f50960i = iArr;
    }
}