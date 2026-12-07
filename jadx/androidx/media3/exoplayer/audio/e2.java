package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: TeeAudioProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class e2 extends androidx.media3.common.audio.q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f50888i;

    /* JADX INFO: compiled from: TeeAudioProcessor.java */
    public interface a {
        void a(ByteBuffer byteBuffer);

        void b(int i10, int i11, int i12);
    }

    /* JADX INFO: compiled from: TeeAudioProcessor.java */
    public static final class b implements a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f50889j = "WaveFileAudioBufferSink";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final int f50890k = 4;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final int f50891l = 40;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final int f50892m = 44;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f50893a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f50894b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ByteBuffer f50895c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f50896d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f50897e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f50898f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @androidx.annotation.q0
        private RandomAccessFile f50899g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f50900h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f50901i;

        public b(String str) {
            this.f50893a = str;
            byte[] bArr = new byte[1024];
            this.f50894b = bArr;
            this.f50895c = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        }

        private String c() {
            String str = this.f50893a;
            int i10 = this.f50900h;
            this.f50900h = i10 + 1;
            return androidx.media3.common.util.r1.V("%s-%04d.wav", str, Integer.valueOf(i10));
        }

        private void d() throws IOException {
            if (this.f50899g != null) {
                return;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(c(), "rw");
            g(randomAccessFile);
            this.f50899g = randomAccessFile;
            this.f50901i = 44;
        }

        private void e() throws IOException {
            RandomAccessFile randomAccessFile = this.f50899g;
            if (randomAccessFile == null) {
                return;
            }
            try {
                this.f50895c.clear();
                this.f50895c.putInt(this.f50901i - 8);
                randomAccessFile.seek(4L);
                randomAccessFile.write(this.f50894b, 0, 4);
                this.f50895c.clear();
                this.f50895c.putInt(this.f50901i - 44);
                randomAccessFile.seek(40L);
                randomAccessFile.write(this.f50894b, 0, 4);
            } catch (IOException e10) {
                androidx.media3.common.util.c0.o("WaveFileAudioBufferSink", "Error updating file size", e10);
            }
            try {
                randomAccessFile.close();
            } finally {
                this.f50899g = null;
            }
        }

        private void f(ByteBuffer byteBuffer) throws IOException {
            RandomAccessFile randomAccessFile = this.f50899g;
            randomAccessFile.getClass();
            while (byteBuffer.hasRemaining()) {
                int iMin = Math.min(byteBuffer.remaining(), this.f50894b.length);
                byteBuffer.get(this.f50894b, 0, iMin);
                randomAccessFile.write(this.f50894b, 0, iMin);
                this.f50901i += iMin;
            }
        }

        private void g(RandomAccessFile randomAccessFile) throws IOException {
            randomAccessFile.writeInt(androidx.media3.extractor.f1.f55359a);
            randomAccessFile.writeInt(-1);
            randomAccessFile.writeInt(androidx.media3.extractor.f1.f55360b);
            randomAccessFile.writeInt(androidx.media3.extractor.f1.f55361c);
            this.f50895c.clear();
            this.f50895c.putInt(16);
            this.f50895c.putShort((short) androidx.media3.extractor.f1.b(this.f50898f));
            this.f50895c.putShort((short) this.f50897e);
            this.f50895c.putInt(this.f50896d);
            int iL0 = androidx.media3.common.util.r1.L0(this.f50898f, this.f50897e);
            this.f50895c.putInt(this.f50896d * iL0);
            this.f50895c.putShort((short) iL0);
            this.f50895c.putShort((short) ((iL0 * 8) / this.f50897e));
            randomAccessFile.write(this.f50894b, 0, this.f50895c.position());
            randomAccessFile.writeInt(1684108385);
            randomAccessFile.writeInt(-1);
        }

        @Override // androidx.media3.exoplayer.audio.e2.a
        public void a(ByteBuffer byteBuffer) {
            try {
                d();
                f(byteBuffer);
            } catch (IOException e10) {
                androidx.media3.common.util.c0.e("WaveFileAudioBufferSink", "Error writing data", e10);
            }
        }

        @Override // androidx.media3.exoplayer.audio.e2.a
        public void b(int i10, int i11, int i12) {
            try {
                e();
            } catch (IOException e10) {
                androidx.media3.common.util.c0.e("WaveFileAudioBufferSink", "Error resetting", e10);
            }
            this.f50896d = i10;
            this.f50897e = i11;
            this.f50898f = i12;
        }
    }

    public e2(a aVar) {
        aVar.getClass();
        this.f50888i = aVar;
    }

    private void o() {
        if (isActive()) {
            a aVar = this.f50888i;
            AudioProcessor.a aVar2 = this.f47754b;
            aVar.b(aVar2.f47606a, aVar2.f47607b, aVar2.f47608c);
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void c(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        if (iRemaining == 0) {
            return;
        }
        this.f50888i.a(androidx.media3.common.util.r1.O(byteBuffer));
        n(iRemaining).put(byteBuffer).flip();
    }

    @Override // androidx.media3.common.audio.q
    public AudioProcessor.a i(AudioProcessor.a aVar) {
        return aVar;
    }

    @Override // androidx.media3.common.audio.q
    protected void k(AudioProcessor.b bVar) {
        o();
    }

    @Override // androidx.media3.common.audio.q
    protected void l() {
        o();
    }

    @Override // androidx.media3.common.audio.q
    protected void m() {
        o();
    }
}