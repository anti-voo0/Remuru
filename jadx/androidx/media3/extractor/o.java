package androidx.media3.extractor;

import androidx.media3.common.util.h1;
import androidx.media3.extractor.a1;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: DiscardingTrackOutput.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class o implements a1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f56337d = new byte[4096];

    @Override // androidx.media3.extractor.a1
    public void a(androidx.media3.common.util.s0 s0Var, int i10, int i11) {
        s0Var.l0(i10);
    }

    @Override // androidx.media3.extractor.a1
    public int d(androidx.media3.common.b0 b0Var, int i10, boolean z10, int i11) throws IOException {
        int i12 = b0Var.read(this.f56337d, 0, Math.min(this.f56337d.length, i10));
        if (i12 != -1) {
            return i12;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // androidx.media3.extractor.a1
    public void e(androidx.media3.common.m0 m0Var) {
    }

    @Override // androidx.media3.extractor.a1
    public void g(long j10, int i10, int i11, int i12, @androidx.annotation.q0 a1.a aVar) {
    }
}