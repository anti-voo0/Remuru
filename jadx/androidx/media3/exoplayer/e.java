package androidx.media3.exoplayer;

/* JADX INFO: compiled from: DecoderCounters.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f51809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f51810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f51811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f51812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f51813f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f51814g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f51815h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f51816i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f51817j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f51818k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f51819l;

    private void b(long j10, int i10) {
        this.f51818k += j10;
        this.f51819l += i10;
    }

    public void a(long j10) {
        b(j10, 1);
    }

    public synchronized void c() {
    }

    public void d(e eVar) {
        this.f51808a += eVar.f51808a;
        this.f51809b += eVar.f51809b;
        this.f51810c += eVar.f51810c;
        this.f51811d += eVar.f51811d;
        this.f51812e += eVar.f51812e;
        this.f51813f += eVar.f51813f;
        this.f51814g += eVar.f51814g;
        this.f51815h += eVar.f51815h;
        this.f51816i = Math.max(this.f51816i, eVar.f51816i);
        this.f51817j += eVar.f51817j;
        b(eVar.f51818k, eVar.f51819l);
    }

    public String toString() {
        return androidx.media3.common.util.r1.V("DecoderCounters {\n decoderInits=%s,\n decoderReleases=%s\n queuedInputBuffers=%s\n skippedInputBuffers=%s\n renderedOutputBuffers=%s\n skippedOutputBuffers=%s\n droppedBuffers=%s\n droppedInputBuffers=%s\n maxConsecutiveDroppedBuffers=%s\n droppedToKeyframeEvents=%s\n totalVideoFrameProcessingOffsetUs=%s\n videoFrameProcessingOffsetCount=%s\n}", Integer.valueOf(this.f51808a), Integer.valueOf(this.f51809b), Integer.valueOf(this.f51810c), Integer.valueOf(this.f51811d), Integer.valueOf(this.f51812e), Integer.valueOf(this.f51813f), Integer.valueOf(this.f51814g), Integer.valueOf(this.f51815h), Integer.valueOf(this.f51816i), Integer.valueOf(this.f51817j), Long.valueOf(this.f51818k), Integer.valueOf(this.f51819l));
    }
}