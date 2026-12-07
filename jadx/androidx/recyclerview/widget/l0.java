package androidx.recyclerview.widget;

import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.collection.i1;
import androidx.collection.o3;
import androidx.core.util.s;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: ViewInfoStore.java */
/* JADX INFO: loaded from: classes3.dex */
class l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f61788c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m1
    final o3<RecyclerView.e0, a> f61789a = new o3<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m1
    final i1<RecyclerView.e0> f61790b = new i1<>();

    /* JADX INFO: compiled from: ViewInfoStore.java */
    static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final int f61791d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final int f61792e = 2;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final int f61793f = 4;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final int f61794g = 8;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final int f61795h = 3;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final int f61796i = 12;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final int f61797j = 14;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static s.a<a> f61798k = new s.b(20);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61799a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        RecyclerView.m.d f61800b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        RecyclerView.m.d f61801c;

        private a() {
        }

        static void a() {
            while (f61798k.a() != null) {
            }
        }

        static a b() {
            a aVar = (a) f61798k.a();
            return aVar == null ? new a() : aVar;
        }

        static void c(a aVar) {
            aVar.f61799a = 0;
            aVar.f61800b = null;
            aVar.f61801c = null;
            f61798k.b(aVar);
        }
    }

    /* JADX INFO: compiled from: ViewInfoStore.java */
    interface b {
        void a(RecyclerView.e0 e0Var, @q0 RecyclerView.m.d dVar, RecyclerView.m.d dVar2);

        void b(RecyclerView.e0 e0Var);

        void c(RecyclerView.e0 e0Var, @o0 RecyclerView.m.d dVar, @q0 RecyclerView.m.d dVar2);

        void d(RecyclerView.e0 e0Var, @o0 RecyclerView.m.d dVar, @o0 RecyclerView.m.d dVar2);
    }

    l0() {
    }

    private RecyclerView.m.d l(RecyclerView.e0 e0Var, int i10) {
        a aVar;
        RecyclerView.m.d dVar;
        int iE = this.f61789a.e(e0Var);
        if (iE >= 0 && (aVar = (a) this.f61789a.l(iE)) != null) {
            int i11 = aVar.f61799a;
            if ((i11 & i10) != 0) {
                int i12 = (~i10) & i11;
                aVar.f61799a = i12;
                if (i10 == 4) {
                    dVar = aVar.f61800b;
                } else {
                    if (i10 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    dVar = aVar.f61801c;
                }
                if ((i12 & 12) == 0) {
                    this.f61789a.j(iE);
                    a.c(aVar);
                }
                return dVar;
            }
        }
        return null;
    }

    void a(RecyclerView.e0 e0Var, RecyclerView.m.d dVar) {
        a aVarB = (a) this.f61789a.get(e0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f61789a.put(e0Var, aVarB);
        }
        aVarB.f61799a |= 2;
        aVarB.f61800b = dVar;
    }

    void b(RecyclerView.e0 e0Var) {
        a aVarB = (a) this.f61789a.get(e0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f61789a.put(e0Var, aVarB);
        }
        aVarB.f61799a |= 1;
    }

    void c(long j10, RecyclerView.e0 e0Var) {
        this.f61790b.m(j10, e0Var);
    }

    void d(RecyclerView.e0 e0Var, RecyclerView.m.d dVar) {
        a aVarB = (a) this.f61789a.get(e0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f61789a.put(e0Var, aVarB);
        }
        aVarB.f61801c = dVar;
        aVarB.f61799a |= 8;
    }

    void e(RecyclerView.e0 e0Var, RecyclerView.m.d dVar) {
        a aVarB = (a) this.f61789a.get(e0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f61789a.put(e0Var, aVarB);
        }
        aVarB.f61800b = dVar;
        aVarB.f61799a |= 4;
    }

    void f() {
        this.f61789a.clear();
        this.f61790b.b();
    }

    RecyclerView.e0 g(long j10) {
        return (RecyclerView.e0) this.f61790b.g(j10);
    }

    boolean h(RecyclerView.e0 e0Var) {
        a aVar = (a) this.f61789a.get(e0Var);
        return (aVar == null || (aVar.f61799a & 1) == 0) ? false : true;
    }

    boolean i(RecyclerView.e0 e0Var) {
        a aVar = (a) this.f61789a.get(e0Var);
        return (aVar == null || (aVar.f61799a & 4) == 0) ? false : true;
    }

    void j() {
        a.a();
    }

    public void k(RecyclerView.e0 e0Var) {
        p(e0Var);
    }

    @q0
    RecyclerView.m.d m(RecyclerView.e0 e0Var) {
        return l(e0Var, 8);
    }

    @q0
    RecyclerView.m.d n(RecyclerView.e0 e0Var) {
        return l(e0Var, 4);
    }

    void o(b bVar) {
        for (int size = this.f61789a.size() - 1; size >= 0; size--) {
            RecyclerView.e0 e0Var = (RecyclerView.e0) this.f61789a.h(size);
            a aVar = (a) this.f61789a.j(size);
            int i10 = aVar.f61799a;
            if ((i10 & 3) == 3) {
                bVar.b(e0Var);
            } else if ((i10 & 1) != 0) {
                RecyclerView.m.d dVar = aVar.f61800b;
                if (dVar == null) {
                    bVar.b(e0Var);
                } else {
                    bVar.c(e0Var, dVar, aVar.f61801c);
                }
            } else if ((i10 & 14) == 14) {
                bVar.a(e0Var, aVar.f61800b, aVar.f61801c);
            } else if ((i10 & 12) == 12) {
                bVar.d(e0Var, aVar.f61800b, aVar.f61801c);
            } else if ((i10 & 4) != 0) {
                bVar.c(e0Var, aVar.f61800b, null);
            } else if ((i10 & 8) != 0) {
                bVar.a(e0Var, aVar.f61800b, aVar.f61801c);
            }
            a.c(aVar);
        }
    }

    void p(RecyclerView.e0 e0Var) {
        a aVar = (a) this.f61789a.get(e0Var);
        if (aVar == null) {
            return;
        }
        aVar.f61799a &= -2;
    }

    void q(RecyclerView.e0 e0Var) {
        int iV = this.f61790b.v() - 1;
        while (true) {
            if (iV < 0) {
                break;
            }
            if (e0Var == this.f61790b.w(iV)) {
                this.f61790b.r(iV);
                break;
            }
            iV--;
        }
        a aVar = (a) this.f61789a.remove(e0Var);
        if (aVar != null) {
            a.c(aVar);
        }
    }
}