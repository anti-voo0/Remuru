package androidx.media3.exoplayer.source;

import androidx.media3.exoplayer.w3;
import com.google.common.collect.k6;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: CompositeSequenceableLoader.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class g implements r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k6<a> f53202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f53203b;

    /* JADX INFO: compiled from: CompositeSequenceableLoader.java */
    private static final class a implements r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r1 f53204a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final k6<Integer> f53205b;

        public a(r1 r1Var, List<Integer> list) {
            this.f53204a = r1Var;
            this.f53205b = k6.z(list);
        }

        @Override // androidx.media3.exoplayer.source.r1
        public boolean a() {
            return this.f53204a.a();
        }

        public k6<Integer> b() {
            return this.f53205b;
        }

        @Override // androidx.media3.exoplayer.source.r1
        public long d() {
            return this.f53204a.d();
        }

        @Override // androidx.media3.exoplayer.source.r1
        public void e(long j10) {
            this.f53204a.e(j10);
        }

        @Override // androidx.media3.exoplayer.source.r1
        public boolean f(w3 w3Var) {
            return this.f53204a.f(w3Var);
        }

        @Override // androidx.media3.exoplayer.source.r1
        public long g() {
            return this.f53204a.g();
        }
    }

    @Deprecated
    public g(r1[] r1VarArr) {
        this(k6.E(r1VarArr), Collections.nCopies(r1VarArr.length, k6.J(-1)));
    }

    @Override // androidx.media3.exoplayer.source.r1
    public boolean a() {
        for (int i10 = 0; i10 < this.f53202a.size(); i10++) {
            if (this.f53202a.get(i10).a()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.r1
    public long d() {
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        for (int i10 = 0; i10 < this.f53202a.size(); i10++) {
            a aVar = this.f53202a.get(i10);
            long jD = aVar.d();
            if ((aVar.b().contains(1) || aVar.b().contains(2) || aVar.b().contains(4)) && jD != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jD);
            }
            if (jD != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jD);
            }
        }
        if (jMin != Long.MAX_VALUE) {
            this.f53203b = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j10 = this.f53203b;
        return j10 != -9223372036854775807L ? j10 : jMin2;
    }

    @Override // androidx.media3.exoplayer.source.r1
    public void e(long j10) {
        for (int i10 = 0; i10 < this.f53202a.size(); i10++) {
            this.f53202a.get(i10).e(j10);
        }
    }

    @Override // androidx.media3.exoplayer.source.r1
    public boolean f(w3 w3Var) {
        boolean zF;
        boolean z10 = false;
        do {
            long jG = g();
            if (jG == Long.MIN_VALUE) {
                return z10;
            }
            zF = false;
            for (int i10 = 0; i10 < this.f53202a.size(); i10++) {
                long jG2 = this.f53202a.get(i10).g();
                boolean z11 = jG2 != Long.MIN_VALUE && jG2 <= w3Var.f55035a;
                if (jG2 == jG || z11) {
                    zF |= this.f53202a.get(i10).f(w3Var);
                }
            }
            z10 |= zF;
        } while (zF);
        return z10;
    }

    @Override // androidx.media3.exoplayer.source.r1
    public long g() {
        long jMin = Long.MAX_VALUE;
        for (int i10 = 0; i10 < this.f53202a.size(); i10++) {
            long jG = this.f53202a.get(i10).g();
            if (jG != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jG);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    public g(List<? extends r1> list, List<List<Integer>> list2) {
        k6.a aVarS = k6.s();
        com.google.common.base.j0.d(list.size() == list2.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            aVarS.j(new a(list.get(i10), list2.get(i10)));
        }
        this.f53202a = aVarS.e();
        this.f53203b = -9223372036854775807L;
    }
}