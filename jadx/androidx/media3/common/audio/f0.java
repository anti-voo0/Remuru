package androidx.media3.common.audio;

import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: SynchronizedSonicAudioProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
class f0 implements AudioProcessor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f47697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c0 f47698c;

    public f0(Object obj, boolean z10) {
        this.f47697b = obj;
        this.f47698c = new c0(z10);
    }

    public final long a(long j10) {
        long jI;
        synchronized (this.f47697b) {
            jI = this.f47698c.i(j10);
        }
        return jI;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final boolean b() {
        boolean zB;
        synchronized (this.f47697b) {
            zB = this.f47698c.b();
        }
        return zB;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void c(ByteBuffer byteBuffer) {
        synchronized (this.f47697b) {
            this.f47698c.c(byteBuffer);
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void d() {
        synchronized (this.f47697b) {
            this.f47698c.d();
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final ByteBuffer e() {
        ByteBuffer byteBufferE;
        synchronized (this.f47697b) {
            byteBufferE = this.f47698c.e();
        }
        return byteBufferE;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void f(AudioProcessor.b bVar) {
        synchronized (this.f47697b) {
            this.f47698c.f(bVar);
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final AudioProcessor.a g(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        AudioProcessor.a aVarG;
        synchronized (this.f47697b) {
            aVarG = this.f47698c.g(aVar);
        }
        return aVarG;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public long h(long j10) {
        return i(j10);
    }

    public final long i(long j10) {
        long j11;
        synchronized (this.f47697b) {
            j11 = this.f47698c.j(j10);
        }
        return j11;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final boolean isActive() {
        boolean zIsActive;
        synchronized (this.f47697b) {
            zIsActive = this.f47698c.isActive();
        }
        return zIsActive;
    }

    public final long j() {
        long jK;
        synchronized (this.f47697b) {
            jK = this.f47698c.k();
        }
        return jK;
    }

    public final void k(int i10) {
        synchronized (this.f47697b) {
            this.f47698c.l(i10);
        }
    }

    public final void l(float f10) {
        synchronized (this.f47697b) {
            this.f47698c.m(f10);
        }
    }

    public final void m(float f10) {
        synchronized (this.f47697b) {
            this.f47698c.n(f10);
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void reset() {
        synchronized (this.f47697b) {
            this.f47698c.reset();
        }
    }
}