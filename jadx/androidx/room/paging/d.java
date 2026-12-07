package androidx.room.paging;

import android.database.Cursor;
import androidx.annotation.c1;
import androidx.paging.f4;
import androidx.room.j2;
import androidx.room.s0;
import androidx.room.u1;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: LimitOffsetDataSource.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public abstract class d<T> extends f4<T> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f62547o = "https://issuetracker.google.com/issues/new?component=413107&template=1096568";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final j2 f62548h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f62549i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f62550j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final u1 f62551k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final s0.c f62552l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f62553m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AtomicBoolean f62554n;

    /* JADX INFO: compiled from: LimitOffsetDataSource.java */
    class a extends s0.c {
        a(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.s0.c
        public void c(Set<String> set) {
            d.this.k();
        }
    }

    protected d(u1 u1Var, v3.g gVar, boolean z10, String... strArr) {
        this(u1Var, j2.h(gVar), z10, true, strArr);
    }

    private j2 S(int i10, int i11) {
        j2 j2VarA = j2.f62379i.a(this.f62550j, this.f62548h.a() + 2);
        j2VarA.g(this.f62548h);
        j2VarA.G(j2VarA.a() - 1, i11);
        j2VarA.G(j2VarA.a(), i10);
        return j2VarA;
    }

    private void U() {
        if (this.f62554n.compareAndSet(false, true)) {
            this.f62551k.y().m(this.f62552l);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0059  */
    @Override // androidx.paging.f4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void G(f4.c cVar, f4.b<T> bVar) throws Throwable {
        j2 j2VarS;
        int iA;
        U();
        List<T> listP = Collections.EMPTY_LIST;
        this.f62551k.j();
        Cursor cursorE0 = null;
        try {
            int iR = R();
            if (iR != 0) {
                try {
                    f4.a aVar = f4.f60088g;
                    iA = aVar.a(cVar, iR);
                    j2VarS = S(iA, aVar.b(cVar, iA, iR));
                } catch (Throwable th) {
                    th = th;
                    j2VarS = null;
                    if (cursorE0 != null) {
                        cursorE0.close();
                    }
                    this.f62551k.t();
                    if (j2VarS != null) {
                        j2VarS.release();
                    }
                    throw th;
                }
                try {
                    cursorE0 = this.f62551k.e0(j2VarS);
                    listP = P(cursorE0);
                    this.f62551k.n0();
                } catch (Throwable th2) {
                    th = th2;
                    if (cursorE0 != null) {
                    }
                    this.f62551k.t();
                    if (j2VarS != null) {
                    }
                    throw th;
                }
            } else {
                iA = 0;
                j2VarS = null;
            }
            if (cursorE0 != null) {
                cursorE0.close();
            }
            this.f62551k.t();
            if (j2VarS != null) {
                j2VarS.release();
            }
            bVar.b(listP, iA, iR);
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // androidx.paging.f4
    public void J(f4.e eVar, f4.d<T> dVar) {
        dVar.a(T(eVar.f60094a, eVar.f60095b));
    }

    protected List<T> P(Cursor cursor) {
        Q(new c(cursor));
        throw null;
    }

    protected List<T> Q(u3.f fVar) {
        throw new UnsupportedOperationException("Unexpected call to a function with no implementation that Room is supposed to generate. Please file a bug at: https://issuetracker.google.com/issues/new?component=413107&template=1096568.");
    }

    @c1({c1.a.LIBRARY})
    public int R() {
        U();
        j2 j2VarA = j2.f62379i.a(this.f62549i, this.f62548h.a());
        j2VarA.g(this.f62548h);
        Cursor cursorE0 = this.f62551k.e0(j2VarA);
        try {
            if (cursorE0.moveToFirst()) {
                return cursorE0.getInt(0);
            }
            return 0;
        } finally {
            cursorE0.close();
            j2VarA.release();
        }
    }

    @c1({c1.a.LIBRARY})
    public List<T> T(int i10, int i11) {
        j2 j2VarS = S(i10, i11);
        if (!this.f62553m) {
            Cursor cursorE0 = this.f62551k.e0(j2VarS);
            try {
                return P(cursorE0);
            } finally {
                cursorE0.close();
                j2VarS.release();
            }
        }
        this.f62551k.j();
        Cursor cursorE02 = null;
        try {
            cursorE02 = this.f62551k.e0(j2VarS);
            List<T> listP = P(cursorE02);
            this.f62551k.n0();
            cursorE02.close();
            this.f62551k.t();
            j2VarS.release();
            return listP;
        } catch (Throwable th) {
            if (cursorE02 != null) {
                cursorE02.close();
            }
            this.f62551k.t();
            j2VarS.release();
            throw th;
        }
    }

    @Override // androidx.paging.d0
    public boolean o() {
        U();
        this.f62551k.y().G();
        return super.o();
    }

    protected d(u1 u1Var, v3.g gVar, boolean z10, boolean z11, String... strArr) {
        this(u1Var, j2.h(gVar), z10, z11, strArr);
    }

    protected d(u1 u1Var, j2 j2Var, boolean z10, String... strArr) {
        this(u1Var, j2Var, z10, true, strArr);
    }

    protected d(u1 u1Var, j2 j2Var, boolean z10, boolean z11, String... strArr) {
        this.f62554n = new AtomicBoolean(false);
        this.f62551k = u1Var;
        this.f62548h = j2Var;
        this.f62553m = z10;
        this.f62549i = "SELECT COUNT(*) FROM ( " + j2Var.b() + " )";
        this.f62550j = "SELECT * FROM ( " + j2Var.b() + " ) LIMIT ? OFFSET ?";
        this.f62552l = new a(strArr);
        if (z11) {
            U();
        }
    }
}