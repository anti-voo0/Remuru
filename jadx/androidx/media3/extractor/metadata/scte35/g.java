package androidx.media3.extractor.metadata.scte35;

import androidx.media3.common.util.c1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;

/* JADX INFO: compiled from: TimeSignalCommand.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class g extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f55748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f55749b;

    private g(long j10, long j11) {
        this.f55748a = j10;
        this.f55749b = j11;
    }

    static g d(s0 s0Var, long j10, c1 c1Var) {
        long jE = e(s0Var, j10);
        return new g(jE, c1Var.b(jE));
    }

    static long e(s0 s0Var, long j10) {
        long jU = s0Var.U();
        if ((128 & jU) != 0) {
            return 8589934591L & ((((jU & 1) << 32) | s0Var.W()) + j10);
        }
        return -9223372036854775807L;
    }

    @Override // androidx.media3.extractor.metadata.scte35.b
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
        sb2.append(this.f55748a);
        sb2.append(", playbackPositionUs= ");
        return android.support.v4.media.session.b.a(sb2, this.f55749b, " }");
    }
}