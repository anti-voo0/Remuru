package androidx.media3.exoplayer.source;

import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.o5;
import androidx.media3.exoplayer.source.r1;
import androidx.media3.exoplayer.w3;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MediaPeriod.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public interface r0 extends r1 {

    /* JADX INFO: compiled from: MediaPeriod.java */
    public interface a extends r1.a<r0> {
        void h(r0 r0Var);
    }

    @Override // androidx.media3.exoplayer.source.r1
    boolean a();

    long c(long j10, o5 o5Var);

    @Override // androidx.media3.exoplayer.source.r1
    long d();

    @Override // androidx.media3.exoplayer.source.r1
    void e(long j10);

    @Override // androidx.media3.exoplayer.source.r1
    boolean f(w3 w3Var);

    @Override // androidx.media3.exoplayer.source.r1
    long g();

    default List<StreamKey> i(List<androidx.media3.exoplayer.trackselection.v> list) {
        return Collections.EMPTY_LIST;
    }

    long j(long j10);

    long k();

    default long l(long j10) {
        return Long.MIN_VALUE;
    }

    f2 p();

    long s(androidx.media3.exoplayer.trackselection.v[] vVarArr, boolean[] zArr, q1[] q1VarArr, boolean[] zArr2, long j10);

    void u() throws IOException;

    void v(a aVar, long j10);

    void x(long j10, boolean z10);
}