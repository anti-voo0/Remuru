package androidx.media3.exoplayer.dash.manifest;

import android.net.Uri;
import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.dash.manifest.k;
import com.google.common.base.j0;
import com.google.common.collect.k6;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Representation.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final long f51543j = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f51544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m0 f51545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k6<androidx.media3.exoplayer.dash.manifest.b> f51546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f51547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<e> f51548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<e> f51549g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<e> f51550h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private final i f51551i;

    /* JADX INFO: compiled from: Representation.java */
    public static class b extends j implements androidx.media3.exoplayer.dash.h {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @m1
        final k.a f51552k;

        public b(long j10, m0 m0Var, List<androidx.media3.exoplayer.dash.manifest.b> list, k.a aVar, @q0 List<e> list2, List<e> list3, List<e> list4) {
            super(j10, m0Var, list, aVar, list2, list3, list4);
            this.f51552k = aVar;
        }

        @Override // androidx.media3.exoplayer.dash.h
        public long a(long j10) {
            return this.f51552k.j(j10);
        }

        @Override // androidx.media3.exoplayer.dash.h
        public long b(long j10, long j11) {
            return this.f51552k.h(j10, j11);
        }

        @Override // androidx.media3.exoplayer.dash.h
        public long c(long j10, long j11) {
            return this.f51552k.d(j10, j11);
        }

        @Override // androidx.media3.exoplayer.dash.h
        public long d(long j10, long j11) {
            return this.f51552k.f(j10, j11);
        }

        @Override // androidx.media3.exoplayer.dash.h
        public long e(long j10, long j11) {
            return this.f51552k.i(j10, j11);
        }

        @Override // androidx.media3.exoplayer.dash.h
        public long f(long j10) {
            return this.f51552k.g(j10);
        }

        @Override // androidx.media3.exoplayer.dash.h
        public long g() {
            return this.f51552k.e();
        }

        @Override // androidx.media3.exoplayer.dash.h
        public i h(long j10) {
            return this.f51552k.k(this, j10);
        }

        @Override // androidx.media3.exoplayer.dash.h
        public boolean i() {
            return this.f51552k.l();
        }

        @Override // androidx.media3.exoplayer.dash.h
        public long j(long j10, long j11) {
            return this.f51552k.c(j10, j11);
        }

        @Override // androidx.media3.exoplayer.dash.manifest.j
        @q0
        public String k() {
            return null;
        }

        @Override // androidx.media3.exoplayer.dash.manifest.j
        public androidx.media3.exoplayer.dash.h l() {
            return this;
        }

        @Override // androidx.media3.exoplayer.dash.manifest.j
        @q0
        public i m() {
            return null;
        }
    }

    /* JADX INFO: compiled from: Representation.java */
    public static class c extends j {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final Uri f51553k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final long f51554l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @q0
        private final String f51555m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @q0
        private final i f51556n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @q0
        private final m f51557o;

        public c(long j10, m0 m0Var, List<androidx.media3.exoplayer.dash.manifest.b> list, k.e eVar, @q0 List<e> list2, List<e> list3, List<e> list4, @q0 String str, long j11) {
            super(j10, m0Var, list, eVar, list2, list3, list4);
            this.f51553k = Uri.parse(list.get(0).f51488a);
            i iVarC = eVar.c();
            this.f51556n = iVarC;
            this.f51555m = str;
            this.f51554l = j11;
            this.f51557o = iVarC != null ? null : new m(new i(null, 0L, j11));
        }

        public static c q(long j10, m0 m0Var, String str, long j11, long j12, long j13, long j14, List<e> list, @q0 String str2, long j15) {
            return new c(j10, m0Var, k6.J(new androidx.media3.exoplayer.dash.manifest.b(str)), new k.e(new i(null, j11, (j12 - j11) + 1), 1L, 0L, j13, (j14 - j13) + 1), list, k6.I(), k6.I(), str2, j15);
        }

        @Override // androidx.media3.exoplayer.dash.manifest.j
        @q0
        public String k() {
            return this.f51555m;
        }

        @Override // androidx.media3.exoplayer.dash.manifest.j
        @q0
        public androidx.media3.exoplayer.dash.h l() {
            return this.f51557o;
        }

        @Override // androidx.media3.exoplayer.dash.manifest.j
        @q0
        public i m() {
            return this.f51556n;
        }
    }

    public static j o(long j10, m0 m0Var, List<androidx.media3.exoplayer.dash.manifest.b> list, k kVar) {
        return p(j10, m0Var, list, kVar, null, k6.I(), k6.I(), null);
    }

    public static j p(long j10, m0 m0Var, List<androidx.media3.exoplayer.dash.manifest.b> list, k kVar, @q0 List<e> list2, List<e> list3, List<e> list4, @q0 String str) {
        if (kVar instanceof k.e) {
            return new c(j10, m0Var, list, (k.e) kVar, list2, list3, list4, str, -1L);
        }
        if (kVar instanceof k.a) {
            return new b(j10, m0Var, list, (k.a) kVar, list2, list3, list4);
        }
        throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
    }

    @q0
    public abstract String k();

    @q0
    public abstract androidx.media3.exoplayer.dash.h l();

    @q0
    public abstract i m();

    @q0
    public i n() {
        return this.f51551i;
    }

    private j(long j10, m0 m0Var, List<androidx.media3.exoplayer.dash.manifest.b> list, k kVar, @q0 List<e> list2, List<e> list3, List<e> list4) {
        j0.d(!list.isEmpty());
        this.f51544b = j10;
        this.f51545c = m0Var;
        this.f51546d = k6.z(list);
        this.f51548f = list2 == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list2);
        this.f51549g = list3;
        this.f51550h = list4;
        this.f51551i = kVar.a(this);
        this.f51547e = kVar.b();
    }
}