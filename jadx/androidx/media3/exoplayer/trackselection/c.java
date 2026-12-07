package androidx.media3.exoplayer.trackselection;

import android.os.SystemClock;
import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.q4;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import com.google.common.base.j0;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: BaseTrackSelection.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class c implements v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final q4 f53915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f53916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final int[] f53917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f53918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final m0[] f53919g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long[] f53920h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f53921i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f53922j;

    public c(q4 q4Var, int... iArr) {
        this(q4Var, iArr, 0);
    }

    public static /* synthetic */ int w(m0 m0Var, m0 m0Var2) {
        return m0Var2.f48322j - m0Var.f48322j;
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public boolean b(int i10, long j10) {
        return this.f53920h[i10] > j10;
    }

    @Override // androidx.media3.exoplayer.trackselection.b0
    public final int d(int i10) {
        return this.f53917e[i10];
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public void e() {
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f53915c.equals(cVar.f53915c) && Arrays.equals(this.f53917e, cVar.f53917e)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public boolean f(int i10, long j10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zB = b(i10, jElapsedRealtime);
        int i11 = 0;
        while (i11 < this.f53916d && !zB) {
            zB = (i11 == i10 || b(i11, jElapsedRealtime)) ? false : true;
            i11++;
        }
        if (!zB) {
            return false;
        }
        long[] jArr = this.f53920h;
        jArr[i10] = Math.max(jArr[i10], r1.f(jElapsedRealtime, j10, Long.MAX_VALUE));
        return true;
    }

    @Override // androidx.media3.exoplayer.trackselection.b0
    public final int getType() {
        return this.f53918f;
    }

    @Override // androidx.media3.exoplayer.trackselection.b0
    public final int h(int i10) {
        for (int i11 = 0; i11 < this.f53916d; i11++) {
            if (this.f53917e[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    public int hashCode() {
        if (this.f53921i == 0) {
            this.f53921i = Arrays.hashCode(this.f53917e) + (System.identityHashCode(this.f53915c) * 31);
        }
        return this.f53921i;
    }

    @Override // androidx.media3.exoplayer.trackselection.b0
    public final q4 i() {
        return this.f53915c;
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public void k() {
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public int l(long j10, List<? extends androidx.media3.exoplayer.source.chunk.n> list) {
        return list.size();
    }

    @Override // androidx.media3.exoplayer.trackselection.b0
    public final int length() {
        return this.f53917e.length;
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public final int m() {
        return this.f53917e[c()];
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public final m0 n() {
        return this.f53919g[c()];
    }

    @Override // androidx.media3.exoplayer.trackselection.b0
    public final int p(m0 m0Var) {
        for (int i10 = 0; i10 < this.f53916d; i10++) {
            if (this.f53919g[i10] == m0Var) {
                return i10;
            }
        }
        return -1;
    }

    @Override // androidx.media3.exoplayer.trackselection.b0
    public final m0 q(int i10) {
        return this.f53919g[i10];
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public void s(float f10) {
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    @androidx.annotation.i
    public void u(boolean z10) {
        this.f53922j = z10;
    }

    protected final boolean x() {
        return this.f53922j;
    }

    public c(q4 q4Var, int[] iArr, int i10) {
        j0.g0(iArr.length > 0);
        this.f53918f = i10;
        q4Var.getClass();
        this.f53915c = q4Var;
        int length = iArr.length;
        this.f53916d = length;
        this.f53919g = new m0[length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            this.f53919g[i11] = q4Var.c(iArr[i11]);
        }
        Arrays.sort(this.f53919g, new b());
        this.f53917e = new int[this.f53916d];
        int i12 = 0;
        while (true) {
            int i13 = this.f53916d;
            if (i12 >= i13) {
                this.f53920h = new long[i13];
                this.f53922j = false;
                return;
            } else {
                this.f53917e[i12] = q4Var.d(this.f53919g[i12]);
                i12++;
            }
        }
    }
}