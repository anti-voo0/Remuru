package androidx.media3.common.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.h1;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: BaseAudioProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class q implements AudioProcessor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected AudioProcessor.a f47754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected AudioProcessor.a f47755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AudioProcessor.a f47756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AudioProcessor.a f47757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ByteBuffer f47758f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ByteBuffer f47759g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f47760h;

    public q() {
        ByteBuffer byteBuffer = AudioProcessor.f47603a;
        this.f47758f = byteBuffer;
        this.f47759g = byteBuffer;
        AudioProcessor.a aVar = AudioProcessor.a.f47605e;
        this.f47756d = aVar;
        this.f47757e = aVar;
        this.f47754b = aVar;
        this.f47755c = aVar;
    }

    protected final boolean a() {
        return this.f47759g.hasRemaining();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    @androidx.annotation.i
    public boolean b() {
        return this.f47760h && this.f47759g == AudioProcessor.f47603a;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void d() {
        this.f47760h = true;
        l();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    @androidx.annotation.i
    public ByteBuffer e() {
        ByteBuffer byteBuffer = this.f47759g;
        this.f47759g = AudioProcessor.f47603a;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void f(AudioProcessor.b bVar) {
        this.f47759g = AudioProcessor.f47603a;
        this.f47760h = false;
        this.f47754b = this.f47756d;
        this.f47755c = this.f47757e;
        k(bVar);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    @Deprecated
    public final void flush() {
        f(AudioProcessor.b.f47610b);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final AudioProcessor.a g(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        this.f47756d = aVar;
        this.f47757e = i(aVar);
        return isActive() ? this.f47757e : AudioProcessor.a.f47605e;
    }

    protected AudioProcessor.a i(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        return AudioProcessor.a.f47605e;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    @androidx.annotation.i
    public boolean isActive() {
        return this.f47757e != AudioProcessor.a.f47605e;
    }

    @Deprecated
    protected void j() {
    }

    protected void k(AudioProcessor.b bVar) {
    }

    protected void l() {
    }

    protected void m() {
    }

    protected final ByteBuffer n(int i10) {
        if (this.f47758f.capacity() < i10) {
            this.f47758f = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
        } else {
            this.f47758f.clear();
        }
        ByteBuffer byteBuffer = this.f47758f;
        this.f47759g = byteBuffer;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void reset() {
        ByteBuffer byteBuffer = AudioProcessor.f47603a;
        this.f47759g = byteBuffer;
        this.f47760h = false;
        this.f47758f = byteBuffer;
        AudioProcessor.a aVar = AudioProcessor.a.f47605e;
        this.f47756d = aVar;
        this.f47757e = aVar;
        this.f47754b = aVar;
        this.f47755c = aVar;
        m();
    }
}