package androidx.media3.exoplayer.trackselection;

import android.os.SystemClock;
import androidx.annotation.q0;
import androidx.media3.common.o4;
import androidx.media3.common.q4;
import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.trackselection.a0;
import androidx.media3.exoplayer.trackselection.d0;
import androidx.media3.exoplayer.trackselection.v;
import java.util.List;
import java.util.Random;

/* JADX INFO: compiled from: RandomTrackSelection.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a0 extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Random f53910k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f53911l;

    public a0(q4 q4Var, int[] iArr, int i10, Random random) {
        super(q4Var, iArr, i10);
        this.f53910k = random;
        this.f53911l = random.nextInt(this.f53916d);
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public int c() {
        return this.f53911l;
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public void r(long j10, long j11, long j12, List<? extends androidx.media3.exoplayer.source.chunk.n> list, androidx.media3.exoplayer.source.chunk.o[] oVarArr) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i10 = 0;
        for (int i11 = 0; i11 < this.f53916d; i11++) {
            if (!b(i11, jElapsedRealtime)) {
                i10++;
            }
        }
        this.f53911l = this.f53910k.nextInt(i10);
        if (i10 != this.f53916d) {
            int i12 = 0;
            for (int i13 = 0; i13 < this.f53916d; i13++) {
                if (!b(i13, jElapsedRealtime)) {
                    int i14 = i12 + 1;
                    if (this.f53911l == i12) {
                        this.f53911l = i13;
                        return;
                    }
                    i12 = i14;
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    @q0
    public Object t() {
        return null;
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public int v() {
        return 3;
    }

    /* JADX INFO: compiled from: RandomTrackSelection.java */
    public static final class a implements v.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Random f53912a;

        public a() {
            this.f53912a = new Random();
        }

        public static /* synthetic */ v b(a aVar, v.a aVar2) {
            aVar.getClass();
            return new a0(aVar2.f54044a, aVar2.f54045b, aVar2.f54046c, aVar.f53912a);
        }

        @Override // androidx.media3.exoplayer.trackselection.v.b
        public v[] a(v.a[] aVarArr, androidx.media3.exoplayer.upstream.d dVar, s0.b bVar, o4 o4Var) {
            return d0.c(aVarArr, new d0.a() { // from class: androidx.media3.exoplayer.trackselection.z
                @Override // androidx.media3.exoplayer.trackselection.d0.a
                public final v a(v.a aVar) {
                    return a0.a.b(this.f54062a, aVar);
                }
            });
        }

        public a(int i10) {
            this.f53912a = new Random(i10);
        }
    }
}