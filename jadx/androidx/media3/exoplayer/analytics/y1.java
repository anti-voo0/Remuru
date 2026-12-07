package androidx.media3.exoplayer.analytics;

import android.util.Base64;
import androidx.media3.common.o4;
import androidx.media3.exoplayer.analytics.b;
import androidx.media3.exoplayer.analytics.g4;
import androidx.media3.exoplayer.source.s0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: compiled from: DefaultPlaybackSessionManager.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class y1 implements g4 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.google.common.base.s0<String> f50697i = new x1();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Random f50698j = new Random();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f50699k = 12;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o4.d f50700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o4.b f50701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, a> f50702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.common.base.s0<String> f50703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private g4.a f50704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private o4 f50705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private String f50706g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f50707h;

    /* JADX INFO: compiled from: DefaultPlaybackSessionManager.java */
    private final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f50708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f50709b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f50710c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private s0.b f50711d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f50712e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f50713f;

        public a(String str, int i10, @androidx.annotation.q0 s0.b bVar) {
            this.f50708a = str;
            this.f50709b = i10;
            this.f50710c = bVar == null ? -1L : bVar.f53725d;
            if (bVar == null || !bVar.c()) {
                return;
            }
            this.f50711d = bVar;
        }

        private int l(o4 o4Var, o4 o4Var2, int i10) {
            if (i10 >= o4Var.y()) {
                if (i10 < o4Var2.y()) {
                    return i10;
                }
                return -1;
            }
            o4Var.w(i10, y1.this.f50700a);
            for (int i11 = y1.this.f50700a.f48533n; i11 <= y1.this.f50700a.f48534o; i11++) {
                int i12 = o4Var2.i(o4Var.v(i11));
                if (i12 != -1) {
                    return o4Var2.n(i12, y1.this.f50701b, false).f48501c;
                }
            }
            return -1;
        }

        public boolean i(int i10, @androidx.annotation.q0 s0.b bVar) {
            if (bVar != null) {
                long j10 = bVar.f53725d;
                if (j10 != -1) {
                    s0.b bVar2 = this.f50711d;
                    return bVar2 == null ? !bVar.c() && bVar.f53725d == this.f50710c : j10 == bVar2.f53725d && bVar.f53723b == bVar2.f53723b && bVar.f53724c == bVar2.f53724c;
                }
            }
            return i10 == this.f50709b;
        }

        public boolean j(b.C0437b c0437b) {
            s0.b bVar = c0437b.f50411d;
            if (bVar == null) {
                return this.f50709b != c0437b.f50410c;
            }
            long j10 = this.f50710c;
            if (j10 == -1) {
                return false;
            }
            if (bVar.f53725d > j10) {
                return true;
            }
            if (this.f50711d == null) {
                return false;
            }
            int i10 = c0437b.f50409b.i(bVar.f53722a);
            int i11 = c0437b.f50409b.i(this.f50711d.f53722a);
            s0.b bVar2 = c0437b.f50411d;
            if (bVar2.f53725d < this.f50711d.f53725d || i10 < i11) {
                return false;
            }
            if (i10 > i11) {
                return true;
            }
            if (!bVar2.c()) {
                int i12 = c0437b.f50411d.f53726e;
                return i12 == -1 || i12 > this.f50711d.f53723b;
            }
            s0.b bVar3 = c0437b.f50411d;
            int i13 = bVar3.f53723b;
            int i14 = bVar3.f53724c;
            s0.b bVar4 = this.f50711d;
            int i15 = bVar4.f53723b;
            return i13 > i15 || (i13 == i15 && i14 > bVar4.f53724c);
        }

        public void k(int i10, @androidx.annotation.q0 s0.b bVar) {
            if (this.f50710c != -1 || i10 != this.f50709b || bVar == null || bVar.f53725d < y1.this.o()) {
                return;
            }
            this.f50710c = bVar.f53725d;
        }

        public boolean m(o4 o4Var, o4 o4Var2) {
            int iL = l(o4Var, o4Var2, this.f50709b);
            this.f50709b = iL;
            if (iL == -1) {
                return false;
            }
            s0.b bVar = this.f50711d;
            return bVar == null || o4Var2.i(bVar.f53722a) != -1;
        }
    }

    public y1() {
        this(f50697i);
    }

    private void m(a aVar) {
        if (aVar.f50710c != -1 && aVar.f50712e) {
            this.f50707h = aVar.f50710c;
        }
        this.f50706g = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String n() {
        byte[] bArr = new byte[12];
        f50698j.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long o() {
        a aVar = this.f50702c.get(this.f50706g);
        return (aVar == null || aVar.f50710c == -1) ? this.f50707h + 1 : aVar.f50710c;
    }

    private a p(int i10, @androidx.annotation.q0 s0.b bVar) {
        a aVar = null;
        long j10 = Long.MAX_VALUE;
        for (a aVar2 : this.f50702c.values()) {
            aVar2.k(i10, bVar);
            if (aVar2.i(i10, bVar)) {
                long j11 = aVar2.f50710c;
                if (j11 == -1 || j11 < j10) {
                    aVar = aVar2;
                    j10 = j11;
                } else if (j11 == j10) {
                    androidx.media3.common.util.r1.o(aVar);
                    if (aVar.f50711d != null && aVar2.f50711d != null) {
                        aVar = aVar2;
                    }
                }
            }
        }
        if (aVar != null) {
            return aVar;
        }
        String str = this.f50703d.get();
        a aVar3 = new a(str, i10, bVar);
        this.f50702c.put(str, aVar3);
        return aVar3;
    }

    @xc.m({"listener"})
    private void q(b.C0437b c0437b) {
        if (c0437b.f50409b.z()) {
            String str = this.f50706g;
            if (str != null) {
                a aVar = this.f50702c.get(str);
                aVar.getClass();
                m(aVar);
                return;
            }
            return;
        }
        a aVar2 = this.f50702c.get(this.f50706g);
        a aVarP = p(c0437b.f50410c, c0437b.f50411d);
        this.f50706g = aVarP.f50708a;
        a(c0437b);
        s0.b bVar = c0437b.f50411d;
        if (bVar == null || !bVar.c()) {
            return;
        }
        if (aVar2 != null && aVar2.f50710c == c0437b.f50411d.f53725d && aVar2.f50711d != null && aVar2.f50711d.f53723b == c0437b.f50411d.f53723b && aVar2.f50711d.f53724c == c0437b.f50411d.f53724c) {
            return;
        }
        s0.b bVar2 = c0437b.f50411d;
        this.f50704e.a(c0437b, p(c0437b.f50410c, new s0.b(bVar2.f53722a, bVar2.f53725d)).f50708a, aVarP.f50708a);
    }

    @Override // androidx.media3.exoplayer.analytics.g4
    public synchronized void a(b.C0437b c0437b) {
        this.f50704e.getClass();
        if (c0437b.f50409b.z()) {
            return;
        }
        s0.b bVar = c0437b.f50411d;
        if (bVar != null) {
            long j10 = bVar.f53725d;
            if (j10 != -1 && j10 < o()) {
                return;
            }
            a aVar = this.f50702c.get(this.f50706g);
            if (aVar != null && aVar.f50710c == -1 && aVar.f50709b != c0437b.f50410c) {
                return;
            }
        }
        a aVarP = p(c0437b.f50410c, c0437b.f50411d);
        if (this.f50706g == null) {
            this.f50706g = aVarP.f50708a;
        }
        s0.b bVar2 = c0437b.f50411d;
        if (bVar2 != null && bVar2.c()) {
            s0.b bVar3 = c0437b.f50411d;
            s0.b bVar4 = new s0.b(bVar3.f53722a, bVar3.f53725d, bVar3.f53723b);
            a aVarP2 = p(c0437b.f50410c, bVar4);
            if (!aVarP2.f50712e) {
                aVarP2.f50712e = true;
                c0437b.f50409b.o(c0437b.f50411d.f53722a, this.f50701b);
                this.f50704e.B0(new b.C0437b(c0437b.f50408a, c0437b.f50409b, c0437b.f50410c, bVar4, Math.max(0L, androidx.media3.common.util.r1.Q2(this.f50701b.h(c0437b.f50411d.f53723b)) + androidx.media3.common.util.r1.Q2(this.f50701b.f48503e)), c0437b.f50413f, c0437b.f50414g, c0437b.f50415h, c0437b.f50416i, c0437b.f50417j), aVarP2.f50708a);
            }
        }
        if (!aVarP.f50712e) {
            aVarP.f50712e = true;
            this.f50704e.B0(c0437b, aVarP.f50708a);
        }
        if (aVarP.f50708a.equals(this.f50706g) && !aVarP.f50713f) {
            aVarP.f50713f = true;
            this.f50704e.D0(c0437b, aVarP.f50708a);
        }
    }

    @Override // androidx.media3.exoplayer.analytics.g4
    public void b(g4.a aVar) {
        this.f50704e = aVar;
    }

    @Override // androidx.media3.exoplayer.analytics.g4
    public synchronized void c(b.C0437b c0437b, int i10) {
        try {
            this.f50704e.getClass();
            boolean z10 = i10 == 0;
            Iterator<a> it = this.f50702c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next.j(c0437b)) {
                    it.remove();
                    boolean zEquals = next.f50708a.equals(this.f50706g);
                    if (zEquals) {
                        m(next);
                    }
                    if (next.f50712e) {
                        this.f50704e.G(c0437b, next.f50708a, z10 && zEquals && next.f50713f);
                    }
                }
            }
            q(c0437b);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.analytics.g4
    @androidx.annotation.q0
    public synchronized String d() {
        return this.f50706g;
    }

    @Override // androidx.media3.exoplayer.analytics.g4
    public synchronized String e(o4 o4Var, s0.b bVar) {
        return p(o4Var.o(bVar.f53722a, this.f50701b).f48501c, bVar).f50708a;
    }

    @Override // androidx.media3.exoplayer.analytics.g4
    public synchronized boolean f(b.C0437b c0437b, String str) {
        a aVar = this.f50702c.get(str);
        if (aVar == null) {
            return false;
        }
        aVar.k(c0437b.f50410c, c0437b.f50411d);
        return aVar.i(c0437b.f50410c, c0437b.f50411d);
    }

    @Override // androidx.media3.exoplayer.analytics.g4
    public synchronized void g(b.C0437b c0437b) {
        try {
            this.f50704e.getClass();
            o4 o4Var = this.f50705f;
            this.f50705f = c0437b.f50409b;
            Iterator<a> it = this.f50702c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (!next.m(o4Var, this.f50705f) || next.j(c0437b)) {
                    it.remove();
                    if (next.f50708a.equals(this.f50706g)) {
                        m(next);
                    }
                    if (next.f50712e) {
                        this.f50704e.G(c0437b, next.f50708a, false);
                    }
                }
            }
            q(c0437b);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.analytics.g4
    public synchronized void h(b.C0437b c0437b) {
        g4.a aVar;
        try {
            String str = this.f50706g;
            if (str != null) {
                a aVar2 = this.f50702c.get(str);
                aVar2.getClass();
                m(aVar2);
            }
            Iterator<a> it = this.f50702c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                it.remove();
                if (next.f50712e && (aVar = this.f50704e) != null) {
                    aVar.G(c0437b, next.f50708a, false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public y1(com.google.common.base.s0<String> s0Var) {
        this.f50703d = s0Var;
        this.f50700a = new o4.d();
        this.f50701b = new o4.b();
        this.f50702c = new HashMap<>();
        this.f50705f = o4.f48490a;
        this.f50707h = -1L;
    }
}