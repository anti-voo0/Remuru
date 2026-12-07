package androidx.media3.common.audio;

import android.util.SparseArray;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.h1;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ChannelMixingAudioProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class r extends q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final SparseArray<s> f47761i = new SparseArray<>();

    @Override // androidx.media3.common.audio.AudioProcessor
    public void c(ByteBuffer byteBuffer) {
        s sVar = this.f47761i.get(this.f47754b.f47607b);
        sVar.getClass();
        int iRemaining = byteBuffer.remaining() / this.f47754b.f47609d;
        ByteBuffer byteBufferN = n(this.f47755c.f47609d * iRemaining);
        n.f(byteBuffer, this.f47754b, byteBufferN, this.f47755c, sVar, iRemaining, false, true);
        byteBufferN.flip();
    }

    @Override // androidx.media3.common.audio.q
    protected AudioProcessor.a i(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (!n.a(aVar)) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        s sVar = this.f47761i.get(aVar.f47607b);
        if (sVar != null) {
            return sVar.m() ? AudioProcessor.a.f47605e : new AudioProcessor.a(aVar.f47606a, sVar.j(), aVar.f47608c);
        }
        throw new AudioProcessor.UnhandledAudioFormatException("No mixing matrix for input channel count", aVar);
    }

    public void o(s sVar) {
        this.f47761i.put(sVar.h(), sVar);
    }
}