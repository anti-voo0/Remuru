package androidx.media3.common.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import com.google.common.base.j0;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: compiled from: GainProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a0 extends q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f47613i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f47614j;

    /* JADX INFO: compiled from: GainProcessor.java */
    public interface a {
        float a(@androidx.annotation.g0(from = 0) long j10, @androidx.annotation.g0(from = 1) int i10);

        long b(@androidx.annotation.g0(from = 0) long j10, @androidx.annotation.g0(from = 1) int i10);
    }

    public a0(a aVar) {
        aVar.getClass();
        this.f47613i = aVar;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void c(ByteBuffer byteBuffer) {
        j0.h0(!Objects.equals(this.f47754b, AudioProcessor.a.f47605e), "Audio processor must be configured and flushed before calling queueInput().");
        if (byteBuffer.hasRemaining()) {
            j0.e(byteBuffer.remaining() % this.f47754b.f47609d == 0, "Queued an incomplete frame.");
            ByteBuffer byteBufferN = n(byteBuffer.remaining());
            while (byteBuffer.hasRemaining()) {
                float fA = this.f47613i.a(this.f47614j, this.f47754b.f47606a);
                if (fA != 1.0f) {
                    int i10 = 0;
                    while (true) {
                        AudioProcessor.a aVar = this.f47754b;
                        if (i10 >= aVar.f47607b) {
                            this.f47614j++;
                            break;
                        }
                        int i11 = aVar.f47608c;
                        if (i11 == 2) {
                            byteBufferN.putShort((short) (byteBuffer.getShort() * fA));
                        } else {
                            if (i11 != 4) {
                                throw new IllegalStateException("Unexpected PCM encoding: " + this.f47754b.f47608c);
                            }
                            byteBufferN.putFloat(byteBuffer.getFloat() * fA);
                        }
                        i10++;
                    }
                } else {
                    int iLimit = byteBuffer.limit();
                    long jB = this.f47613i.b(this.f47614j, this.f47754b.f47606a);
                    j0.h0(jB != androidx.media3.common.z.f49203b, "Expected a valid end boundary for unity region.");
                    if (jB != Long.MIN_VALUE) {
                        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + ((int) ((jB - this.f47614j) * ((long) this.f47754b.f47609d)))));
                    }
                    this.f47614j += (long) (byteBuffer.remaining() / this.f47754b.f47609d);
                    byteBufferN.put(byteBuffer);
                    byteBuffer.limit(iLimit);
                }
            }
            byteBufferN.flip();
        }
    }

    @Override // androidx.media3.common.audio.q
    @y5.a
    public AudioProcessor.a i(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        int i10 = aVar.f47608c;
        if (i10 == 2 || i10 == 4) {
            return aVar;
        }
        throw new AudioProcessor.UnhandledAudioFormatException("Invalid PCM encoding. Expected 16 bit PCM or float PCM.", aVar);
    }

    @Override // androidx.media3.common.audio.q, androidx.media3.common.audio.AudioProcessor
    public boolean isActive() {
        return (!super.isActive() || Objects.equals(this.f47754b, AudioProcessor.a.f47605e) || this.f47613i.b(0L, this.f47754b.f47606a) == Long.MIN_VALUE) ? false : true;
    }

    @Override // androidx.media3.common.audio.q
    public void k(AudioProcessor.b bVar) {
        this.f47614j = r1.R(bVar.f47611a, this.f47754b.f47606a);
    }

    @Override // androidx.media3.common.audio.q
    public void m() {
        this.f47614j = 0L;
    }
}