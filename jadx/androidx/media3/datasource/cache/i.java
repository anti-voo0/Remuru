package androidx.media3.datasource.cache;

import androidx.annotation.q0;
import androidx.compose.foundation.text.modifiers.k0;
import androidx.media3.common.util.c0;
import com.google.common.base.j0;
import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;

/* JADX INFO: compiled from: CachedContent.java */
/* JADX INFO: loaded from: classes3.dex */
final class i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f49977f = "CachedContent";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f49979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TreeSet<t> f49980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList<a> f49981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private n f49982e;

    /* JADX INFO: compiled from: CachedContent.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f49983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f49984b;

        public a(long j10, long j11) {
            this.f49983a = j10;
            this.f49984b = j11;
        }

        public boolean a(long j10, long j11) {
            long j12 = this.f49984b;
            if (j12 == -1) {
                return j10 >= this.f49983a;
            }
            if (j11 == -1) {
                return false;
            }
            long j13 = this.f49983a;
            return j13 <= j10 && j10 + j11 <= j13 + j12;
        }

        public boolean b(long j10, long j11) {
            long j12 = this.f49983a;
            if (j12 > j10) {
                return j11 == -1 || j10 + j11 > j12;
            }
            long j13 = this.f49984b;
            return j13 == -1 || j12 + j13 > j10;
        }
    }

    public i(int i10, String str) {
        this(i10, str, n.f50023f);
    }

    public void a(t tVar) {
        this.f49980c.add(tVar);
    }

    public boolean b(m mVar) {
        this.f49982e = this.f49982e.h(mVar);
        return !r2.equals(r0);
    }

    public long c(long j10, long j11) {
        j0.d(j10 >= 0);
        j0.d(j11 >= 0);
        t tVarE = e(j10, j11);
        if (!tVarE.f49963d) {
            return -Math.min(tVarE.c() ? Long.MAX_VALUE : tVarE.f49962c, j11);
        }
        long j12 = j10 + j11;
        long j13 = j12 >= 0 ? j12 : Long.MAX_VALUE;
        long jMax = tVarE.f49961b + tVarE.f49962c;
        if (jMax < j13) {
            for (t tVar : this.f49980c.tailSet(tVarE, false)) {
                long j14 = tVar.f49961b;
                if (j14 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, j14 + tVar.f49962c);
                if (jMax >= j13) {
                    break;
                }
            }
        }
        return Math.min(jMax - j10, j11);
    }

    public n d() {
        return this.f49982e;
    }

    public t e(long j10, long j11) {
        t tVarH = t.h(this.f49979b, j10);
        t tVarFloor = this.f49980c.floor(tVarH);
        if (tVarFloor != null && tVarFloor.f49961b + tVarFloor.f49962c > j10) {
            return tVarFloor;
        }
        t tVarCeiling = this.f49980c.ceiling(tVarH);
        if (tVarCeiling != null) {
            long j12 = tVarCeiling.f49961b - j10;
            j11 = j11 == -1 ? j12 : Math.min(j12, j11);
        }
        return t.g(this.f49979b, j10, j11);
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (this.f49978a == iVar.f49978a && this.f49979b.equals(iVar.f49979b) && this.f49980c.equals(iVar.f49980c) && this.f49982e.equals(iVar.f49982e)) {
                return true;
            }
        }
        return false;
    }

    public TreeSet<t> f() {
        return this.f49980c;
    }

    public boolean g() {
        return this.f49980c.isEmpty();
    }

    public boolean h(long j10, long j11) {
        for (int i10 = 0; i10 < this.f49981d.size(); i10++) {
            if (this.f49981d.get(i10).a(j10, j11)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f49982e.hashCode() + k0.a(this.f49979b, this.f49978a * 31, 31);
    }

    public boolean i() {
        return this.f49981d.isEmpty();
    }

    public boolean j(long j10, long j11) {
        for (int i10 = 0; i10 < this.f49981d.size(); i10++) {
            if (this.f49981d.get(i10).b(j10, j11)) {
                return false;
            }
        }
        this.f49981d.add(new a(j10, j11));
        return true;
    }

    public boolean k(g gVar) {
        if (!this.f49980c.remove(gVar)) {
            return false;
        }
        File file = gVar.f49964e;
        if (file == null) {
            return true;
        }
        file.delete();
        return true;
    }

    public t l(t tVar, long j10, boolean z10) {
        long j11;
        j0.g0(this.f49980c.remove(tVar));
        File file = tVar.f49964e;
        file.getClass();
        if (z10) {
            File parentFile = file.getParentFile();
            parentFile.getClass();
            j11 = j10;
            File fileI = t.i(parentFile, this.f49978a, tVar.f49961b, j11);
            if (file.renameTo(fileI)) {
                file = fileI;
            } else {
                c0.n("CachedContent", "Failed to rename " + file + " to " + fileI);
            }
        } else {
            j11 = j10;
        }
        t tVarD = tVar.d(file, j11);
        this.f49980c.add(tVarD);
        return tVarD;
    }

    public void m(long j10) {
        for (int i10 = 0; i10 < this.f49981d.size(); i10++) {
            if (this.f49981d.get(i10).f49983a == j10) {
                this.f49981d.remove(i10);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public i(int i10, String str, n nVar) {
        this.f49978a = i10;
        this.f49979b = str;
        this.f49982e = nVar;
        this.f49980c = new TreeSet<>();
        this.f49981d = new ArrayList<>();
    }
}