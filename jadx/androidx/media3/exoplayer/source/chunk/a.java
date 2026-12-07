package androidx.media3.exoplayer.source.chunk;

import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.datasource.v;

/* JADX INFO: compiled from: BaseMediaChunk.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class a extends n {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f53022k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f53023l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private c f53024m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int[] f53025n;

    public a(androidx.media3.datasource.o oVar, v vVar, m0 m0Var, int i10, @q0 Object obj, long j10, long j11, long j12, long j13, long j14) {
        super(oVar, vVar, m0Var, i10, obj, j10, j11, j14);
        this.f53022k = j12;
        this.f53023l = j13;
    }

    public final int i(int i10) {
        int[] iArr = this.f53025n;
        iArr.getClass();
        return iArr[i10];
    }

    protected final c j() {
        c cVar = this.f53024m;
        cVar.getClass();
        return cVar;
    }

    public void k(c cVar) {
        this.f53024m = cVar;
        this.f53025n = cVar.a();
    }
}