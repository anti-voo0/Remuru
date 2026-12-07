package androidx.media3.common.audio;

import androidx.annotation.q0;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.h1;
import com.google.common.base.j0;
import com.google.common.collect.k6;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: AudioProcessingPipeline.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k6<AudioProcessor> f47748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<AudioProcessor> f47749b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer[] f47750c = new ByteBuffer[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AudioProcessor.a f47751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AudioProcessor.a f47752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f47753f;

    public o(k6<AudioProcessor> k6Var) {
        this.f47748a = k6Var;
        AudioProcessor.a aVar = AudioProcessor.a.f47605e;
        this.f47751d = aVar;
        this.f47752e = aVar;
        this.f47753f = false;
    }

    private int d() {
        return this.f47750c.length - 1;
    }

    private void i(ByteBuffer byteBuffer) {
        boolean z10;
        for (boolean z11 = true; z11; z11 = z10) {
            z10 = false;
            int i10 = 0;
            while (i10 <= d()) {
                if (!this.f47750c[i10].hasRemaining()) {
                    AudioProcessor audioProcessor = this.f47749b.get(i10);
                    if (!audioProcessor.b()) {
                        ByteBuffer byteBuffer2 = i10 > 0 ? this.f47750c[i10 - 1] : byteBuffer.hasRemaining() ? byteBuffer : AudioProcessor.f47603a;
                        long jRemaining = byteBuffer2.remaining();
                        audioProcessor.c(byteBuffer2);
                        this.f47750c[i10] = audioProcessor.e();
                        z10 |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.f47750c[i10].hasRemaining();
                    } else if (!this.f47750c[i10].hasRemaining() && i10 < d()) {
                        this.f47749b.get(i10 + 1).d();
                    }
                }
                i10++;
            }
        }
    }

    @y5.a
    public AudioProcessor.a a(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (aVar.equals(AudioProcessor.a.f47605e)) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        for (int i10 = 0; i10 < this.f47748a.size(); i10++) {
            AudioProcessor audioProcessor = this.f47748a.get(i10);
            AudioProcessor.a aVarG = audioProcessor.g(aVar);
            if (audioProcessor.isActive()) {
                j0.g0(!aVarG.equals(AudioProcessor.a.f47605e));
                aVar = aVarG;
            }
        }
        this.f47752e = aVar;
        return aVar;
    }

    @Deprecated
    public void b() {
        c(AudioProcessor.b.f47610b);
    }

    public void c(AudioProcessor.b bVar) {
        this.f47749b.clear();
        this.f47751d = this.f47752e;
        this.f47753f = false;
        long jH = bVar.f47611a;
        for (int i10 = 0; i10 < this.f47748a.size(); i10++) {
            AudioProcessor audioProcessor = this.f47748a.get(i10);
            audioProcessor.f(new AudioProcessor.b(jH));
            if (audioProcessor.isActive()) {
                jH = audioProcessor.h(jH);
                j0.g0(jH >= 0);
                this.f47749b.add(audioProcessor);
            }
        }
        this.f47750c = new ByteBuffer[this.f47749b.size()];
        for (int i11 = 0; i11 <= d(); i11++) {
            this.f47750c[i11] = this.f47749b.get(i11).e();
        }
    }

    public ByteBuffer e() {
        if (!h()) {
            return AudioProcessor.f47603a;
        }
        ByteBuffer byteBuffer = this.f47750c[d()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        i(AudioProcessor.f47603a);
        return this.f47750c[d()];
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (this.f47748a.size() != oVar.f47748a.size()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f47748a.size(); i10++) {
            if (this.f47748a.get(i10) != oVar.f47748a.get(i10)) {
                return false;
            }
        }
        return true;
    }

    public AudioProcessor.a f() {
        return this.f47751d;
    }

    public boolean g() {
        return this.f47753f && this.f47749b.get(d()).b() && !this.f47750c[d()].hasRemaining();
    }

    public boolean h() {
        return !this.f47749b.isEmpty();
    }

    public int hashCode() {
        return this.f47748a.hashCode();
    }

    public void j() {
        if (!h() || this.f47753f) {
            return;
        }
        this.f47753f = true;
        this.f47749b.get(0).d();
    }

    public void k(ByteBuffer byteBuffer) {
        if (!h() || this.f47753f) {
            return;
        }
        i(byteBuffer);
    }

    public void l() {
        for (int i10 = 0; i10 < this.f47748a.size(); i10++) {
            AudioProcessor audioProcessor = this.f47748a.get(i10);
            audioProcessor.f(AudioProcessor.b.f47610b);
            audioProcessor.reset();
        }
        this.f47749b.clear();
        this.f47750c = new ByteBuffer[0];
        AudioProcessor.a aVar = AudioProcessor.a.f47605e;
        this.f47751d = aVar;
        this.f47752e = aVar;
        this.f47753f = false;
    }
}