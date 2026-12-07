package androidx.media3.exoplayer.dash;

import androidx.media3.common.m0;
import androidx.media3.common.util.r1;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.s3;
import androidx.media3.exoplayer.source.q1;
import java.io.IOException;

/* JADX INFO: compiled from: EventSampleStream.java */
/* JADX INFO: loaded from: classes3.dex */
final class l implements q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m0 f51452a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f51454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f51455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private androidx.media3.exoplayer.dash.manifest.f f51456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f51457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f51458g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.media3.extractor.metadata.emsg.c f51453b = new androidx.media3.extractor.metadata.emsg.c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f51459h = -9223372036854775807L;

    public l(androidx.media3.exoplayer.dash.manifest.f fVar, m0 m0Var, boolean z10) {
        this.f51452a = m0Var;
        this.f51456e = fVar;
        this.f51454c = fVar.f51525b;
        d(fVar, z10);
    }

    public String a() {
        return this.f51456e.a();
    }

    @Override // androidx.media3.exoplayer.source.q1
    public void b() throws IOException {
    }

    public void c(long j10) {
        int iJ = r1.j(this.f51454c, j10, true, false);
        this.f51458g = iJ;
        if (!this.f51455d || iJ != this.f51454c.length) {
            j10 = -9223372036854775807L;
        }
        this.f51459h = j10;
    }

    public void d(androidx.media3.exoplayer.dash.manifest.f fVar, boolean z10) {
        int i10 = this.f51458g;
        long j10 = i10 == 0 ? -9223372036854775807L : this.f51454c[i10 - 1];
        this.f51455d = z10;
        this.f51456e = fVar;
        long[] jArr = fVar.f51525b;
        this.f51454c = jArr;
        long j11 = this.f51459h;
        if (j11 != -9223372036854775807L) {
            c(j11);
        } else if (j10 != -9223372036854775807L) {
            this.f51458g = r1.j(jArr, j10, false, false);
        }
    }

    @Override // androidx.media3.exoplayer.source.q1
    public boolean isReady() {
        return true;
    }

    @Override // androidx.media3.exoplayer.source.q1
    public int o(s3 s3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
        int i11 = this.f51458g;
        boolean z10 = i11 == this.f51454c.length;
        if (z10 && !this.f51455d) {
            decoderInputBuffer.o(4);
            return -4;
        }
        if ((i10 & 2) != 0 || !this.f51457f) {
            s3Var.f52820b = this.f51452a;
            this.f51457f = true;
            return -5;
        }
        if (z10) {
            return -3;
        }
        if ((i10 & 1) == 0) {
            this.f51458g = i11 + 1;
        }
        if ((i10 & 4) == 0) {
            byte[] bArrA = this.f51453b.a(this.f51456e.f51524a[i11]);
            decoderInputBuffer.q(bArrA.length);
            decoderInputBuffer.f50212d.put(bArrA);
        }
        decoderInputBuffer.f50214f = this.f51454c[i11];
        decoderInputBuffer.o(1);
        return -4;
    }

    @Override // androidx.media3.exoplayer.source.q1
    public int r(long j10) {
        int iMax = Math.max(this.f51458g, r1.j(this.f51454c, j10, true, false));
        int i10 = iMax - this.f51458g;
        this.f51458g = iMax;
        return i10;
    }
}