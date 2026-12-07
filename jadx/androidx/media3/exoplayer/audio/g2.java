package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: TrimmingAudioProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class g2 extends androidx.media3.common.audio.q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f50962i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f50963j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f50964k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f50965l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f50966m = androidx.media3.common.util.r1.f48988f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f50967n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f50968o;

    @Override // androidx.media3.common.audio.q, androidx.media3.common.audio.AudioProcessor
    public boolean b() {
        return super.b() && this.f50967n == 0;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void c(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        if (i10 == 0) {
            return;
        }
        int iMin = Math.min(i10, this.f50965l);
        this.f50968o += (long) (iMin / this.f47754b.f47609d);
        this.f50965l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f50965l > 0) {
            return;
        }
        int i11 = i10 - iMin;
        int length = (this.f50967n + i11) - this.f50966m.length;
        ByteBuffer byteBufferN = n(length);
        int iX = androidx.media3.common.util.r1.x(length, 0, this.f50967n);
        byteBufferN.put(this.f50966m, 0, iX);
        int iX2 = androidx.media3.common.util.r1.x(length - iX, 0, i11);
        byteBuffer.limit(byteBuffer.position() + iX2);
        byteBufferN.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i12 = i11 - iX2;
        int i13 = this.f50967n - iX;
        this.f50967n = i13;
        byte[] bArr = this.f50966m;
        System.arraycopy(bArr, iX, bArr, 0, i13);
        byteBuffer.get(this.f50966m, this.f50967n, i12);
        this.f50967n += i12;
        byteBufferN.flip();
    }

    @Override // androidx.media3.common.audio.q, androidx.media3.common.audio.AudioProcessor
    public ByteBuffer e() {
        int i10;
        if (super.b() && (i10 = this.f50967n) > 0) {
            n(i10).put(this.f50966m, 0, this.f50967n).flip();
            this.f50967n = 0;
        }
        return super.e();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public long h(long j10) {
        return Math.max(0L, j10 - androidx.media3.common.util.r1.k2(this.f50963j + this.f50962i, this.f47754b.f47606a));
    }

    @Override // androidx.media3.common.audio.q
    public AudioProcessor.a i(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (!androidx.media3.common.util.r1.p1(aVar.f47608c)) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        this.f50964k = true;
        return (this.f50962i == 0 && this.f50963j == 0) ? AudioProcessor.a.f47605e : aVar;
    }

    @Override // androidx.media3.common.audio.q
    protected void k(AudioProcessor.b bVar) {
        if (this.f50964k) {
            this.f50964k = false;
            int i10 = this.f50963j;
            int i11 = this.f47754b.f47609d;
            this.f50966m = new byte[i10 * i11];
            this.f50965l = this.f50962i * i11;
        }
        this.f50967n = 0;
    }

    @Override // androidx.media3.common.audio.q
    protected void l() {
        if (this.f50964k) {
            int i10 = this.f50967n;
            if (i10 > 0) {
                this.f50968o += (long) (i10 / this.f47754b.f47609d);
            }
            this.f50967n = 0;
        }
    }

    @Override // androidx.media3.common.audio.q
    protected void m() {
        this.f50966m = androidx.media3.common.util.r1.f48988f;
    }

    public long o() {
        return this.f50968o;
    }

    public void p() {
        this.f50968o = 0L;
    }

    public void q(int i10, int i11) {
        this.f50962i = i10;
        this.f50963j = i11;
    }
}