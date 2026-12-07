package androidx.media3.exoplayer.source;

import androidx.media3.common.StreamKey;
import androidx.media3.common.q4;
import androidx.media3.exoplayer.o5;
import androidx.media3.exoplayer.source.r0;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.w3;
import com.google.common.collect.k6;
import com.google.common.collect.y6;
import java.io.IOException;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: FilteringMediaSource.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class y extends g2 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final y6<Integer> f53846m;

    /* JADX INFO: compiled from: FilteringMediaSource.java */
    @androidx.annotation.m1
    static final class a implements r0, r0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r0 f53847a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final y6<Integer> f53848b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        private r0.a f53849c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        private f2 f53850d;

        public a(r0 r0Var, y6<Integer> y6Var) {
            this.f53847a = r0Var;
            this.f53848b = y6Var;
        }

        @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
        public boolean a() {
            return this.f53847a.a();
        }

        @Override // androidx.media3.exoplayer.source.r1.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void m(r0 r0Var) {
            r0.a aVar = this.f53849c;
            aVar.getClass();
            aVar.m(this);
        }

        @Override // androidx.media3.exoplayer.source.r0
        public long c(long j10, o5 o5Var) {
            return this.f53847a.c(j10, o5Var);
        }

        @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
        public long d() {
            return this.f53847a.d();
        }

        @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
        public void e(long j10) {
            this.f53847a.e(j10);
        }

        @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
        public boolean f(w3 w3Var) {
            return this.f53847a.f(w3Var);
        }

        @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
        public long g() {
            return this.f53847a.g();
        }

        @Override // androidx.media3.exoplayer.source.r0.a
        public void h(r0 r0Var) {
            f2 f2VarP = r0Var.p();
            k6.a aVarS = k6.s();
            for (int i10 = 0; i10 < f2VarP.f53199a; i10++) {
                q4 q4VarC = f2VarP.c(i10);
                if (this.f53848b.contains(Integer.valueOf(q4VarC.f48572c))) {
                    aVarS.j(q4VarC);
                }
            }
            this.f53850d = new f2((q4[]) aVarS.e().toArray(new q4[0]));
            r0.a aVar = this.f53849c;
            aVar.getClass();
            aVar.h(this);
        }

        @Override // androidx.media3.exoplayer.source.r0
        public List<StreamKey> i(List<androidx.media3.exoplayer.trackselection.v> list) {
            return this.f53847a.i(list);
        }

        @Override // androidx.media3.exoplayer.source.r0
        public long j(long j10) {
            return this.f53847a.j(j10);
        }

        @Override // androidx.media3.exoplayer.source.r0
        public long k() {
            return this.f53847a.k();
        }

        @Override // androidx.media3.exoplayer.source.r0
        public long l(long j10) {
            return this.f53847a.l(j10);
        }

        @Override // androidx.media3.exoplayer.source.r0
        public f2 p() {
            f2 f2Var = this.f53850d;
            f2Var.getClass();
            return f2Var;
        }

        @Override // androidx.media3.exoplayer.source.r0
        public long s(androidx.media3.exoplayer.trackselection.v[] vVarArr, boolean[] zArr, q1[] q1VarArr, boolean[] zArr2, long j10) {
            return this.f53847a.s(vVarArr, zArr, q1VarArr, zArr2, j10);
        }

        @Override // androidx.media3.exoplayer.source.r0
        public void u() throws IOException {
            this.f53847a.u();
        }

        @Override // androidx.media3.exoplayer.source.r0
        public void v(r0.a aVar, long j10) {
            this.f53849c = aVar;
            this.f53847a.v(this, j10);
        }

        @Override // androidx.media3.exoplayer.source.r0
        public void x(long j10, boolean z10) {
            this.f53847a.x(j10, z10);
        }
    }

    public y(s0 s0Var, int i10) {
        this(s0Var, y6.M(Integer.valueOf(i10)));
    }

    @Override // androidx.media3.exoplayer.source.g2, androidx.media3.exoplayer.source.s0
    public r0 D(s0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j10) {
        return new a(this.f53215k.D(bVar, bVar2, j10), this.f53846m);
    }

    @Override // androidx.media3.exoplayer.source.g2, androidx.media3.exoplayer.source.s0
    public void r(r0 r0Var) {
        super.r(((a) r0Var).f53847a);
    }

    public y(s0 s0Var, Set<Integer> set) {
        super(s0Var);
        this.f53846m = y6.B(set);
    }
}