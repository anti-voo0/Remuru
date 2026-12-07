package androidx.media3.exoplayer.audio;

import android.util.SparseArray;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.exoplayer.audio.e2;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: WaveformAudioBufferSink.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class h2 implements e2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f50985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f50986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray<b> f50987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ByteBuffer f50988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AudioProcessor.a f50989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AudioProcessor.a f50990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private androidx.media3.common.audio.s f50991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f50992h;

    /* JADX INFO: compiled from: WaveformAudioBufferSink.java */
    public interface a {
        void a(int i10, b bVar);
    }

    /* JADX INFO: compiled from: WaveformAudioBufferSink.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f50993a = 1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f50994b = -1.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private double f50995c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f50996d;

        public void a(@androidx.annotation.x(from = -1.0d, to = 1.0d) float f10) {
            com.google.common.base.j0.d(f10 >= -1.0f && f10 <= 1.0f);
            this.f50993a = Math.min(this.f50993a, f10);
            this.f50994b = Math.max(this.f50994b, f10);
            double d10 = f10;
            this.f50995c = (d10 * d10) + this.f50995c;
            this.f50996d++;
        }

        public double b() {
            return this.f50994b;
        }

        public double c() {
            return this.f50993a;
        }

        public double d() {
            return Math.sqrt(this.f50995c / ((double) this.f50996d));
        }

        public int e() {
            return this.f50996d;
        }
    }

    public h2(int i10, int i11, a aVar) {
        this.f50985a = i10;
        this.f50986b = aVar;
        this.f50988d = ByteBuffer.allocate(androidx.media3.common.util.r1.L0(4, i11));
        this.f50987c = new SparseArray<>(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            this.f50987c.append(i12, new b());
        }
    }

    @Override // androidx.media3.exoplayer.audio.e2.a
    public void a(ByteBuffer byteBuffer) {
        this.f50989e.getClass();
        this.f50990f.getClass();
        this.f50991g.getClass();
        while (byteBuffer.hasRemaining()) {
            this.f50988d.rewind();
            ByteBuffer byteBuffer2 = byteBuffer;
            androidx.media3.common.audio.n.f(byteBuffer2, this.f50989e, this.f50988d, this.f50990f, this.f50991g, 1, false, true);
            this.f50988d.rewind();
            for (int i10 = 0; i10 < this.f50987c.size(); i10++) {
                b bVar = this.f50987c.get(i10);
                bVar.a(this.f50988d.getFloat());
                if (bVar.e() >= this.f50992h) {
                    this.f50986b.a(i10, bVar);
                    this.f50987c.put(i10, new b());
                }
            }
            byteBuffer = byteBuffer2;
        }
    }

    @Override // androidx.media3.exoplayer.audio.e2.a
    public void b(int i10, int i11, int i12) {
        this.f50992h = i10 / this.f50985a;
        this.f50989e = new AudioProcessor.a(i10, i11, i12);
        this.f50990f = new AudioProcessor.a(i10, this.f50987c.size(), 4);
        this.f50991g = androidx.media3.common.audio.s.d(i11, this.f50987c.size());
    }
}