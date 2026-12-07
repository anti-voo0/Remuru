package androidx.recyclerview.widget;

import androidx.core.util.s;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: AdapterHelper.java */
/* JADX INFO: loaded from: classes3.dex */
final class a implements y.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f61516i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f61517j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final boolean f61518k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f61519l = "AHT";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private s.a<b> f61520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<b> f61521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList<b> f61522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final InterfaceC0570a f61523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Runnable f61524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f61525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final y f61526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f61527h;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdapterHelper.java */
    interface InterfaceC0570a {
        void a(int i10, int i11);

        void b(b bVar);

        void c(b bVar);

        RecyclerView.e0 d(int i10);

        void e(int i10, int i11);

        void f(int i10, int i11);

        void g(int i10, int i11);

        void h(int i10, int i11, Object obj);
    }

    /* JADX INFO: compiled from: AdapterHelper.java */
    static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final int f61528e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final int f61529f = 2;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final int f61530g = 4;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final int f61531h = 8;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final int f61532i = 30;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f61534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f61535c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f61536d;

        b(int i10, int i11, int i12, Object obj) {
            this.f61533a = i10;
            this.f61534b = i11;
            this.f61536d = i12;
            this.f61535c = obj;
        }

        String a() {
            int i10 = this.f61533a;
            return i10 != 1 ? i10 != 2 ? i10 != 4 ? i10 != 8 ? "??" : "mv" : "up" : "rm" : "add";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i10 = this.f61533a;
            if (i10 != bVar.f61533a) {
                return false;
            }
            if (i10 == 8 && Math.abs(this.f61536d - this.f61534b) == 1 && this.f61536d == bVar.f61534b && this.f61534b == bVar.f61536d) {
                return true;
            }
            if (this.f61536d != bVar.f61536d || this.f61534b != bVar.f61534b) {
                return false;
            }
            Object obj2 = this.f61535c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f61535c)) {
                    return false;
                }
            } else if (bVar.f61535c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f61533a * 31) + this.f61534b) * 31) + this.f61536d;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append("[");
            sb2.append(a());
            sb2.append(",s:");
            sb2.append(this.f61534b);
            sb2.append("c:");
            sb2.append(this.f61536d);
            sb2.append(",p:");
            return androidx.camera.core.impl.d.a(sb2, this.f61535c, "]");
        }
    }

    a(InterfaceC0570a interfaceC0570a) {
        this(interfaceC0570a, false);
    }

    private int A(int i10, int i11) {
        int i12;
        int i13;
        for (int size = this.f61522c.size() - 1; size >= 0; size--) {
            b bVar = this.f61522c.get(size);
            int i14 = bVar.f61533a;
            if (i14 == 8) {
                int i15 = bVar.f61534b;
                int i16 = bVar.f61536d;
                if (i15 < i16) {
                    i13 = i15;
                    i12 = i16;
                } else {
                    i12 = i15;
                    i13 = i16;
                }
                if (i10 < i13 || i10 > i12) {
                    if (i10 < i15) {
                        if (i11 == 1) {
                            bVar.f61534b = i15 + 1;
                            bVar.f61536d = i16 + 1;
                        } else if (i11 == 2) {
                            bVar.f61534b = i15 - 1;
                            bVar.f61536d = i16 - 1;
                        }
                    }
                } else if (i13 == i15) {
                    if (i11 == 1) {
                        bVar.f61536d = i16 + 1;
                    } else if (i11 == 2) {
                        bVar.f61536d = i16 - 1;
                    }
                    i10++;
                } else {
                    if (i11 == 1) {
                        bVar.f61534b = i15 + 1;
                    } else if (i11 == 2) {
                        bVar.f61534b = i15 - 1;
                    }
                    i10--;
                }
            } else {
                int i17 = bVar.f61534b;
                if (i17 <= i10) {
                    if (i14 == 1) {
                        i10 -= bVar.f61536d;
                    } else if (i14 == 2) {
                        i10 += bVar.f61536d;
                    }
                } else if (i11 == 1) {
                    bVar.f61534b = i17 + 1;
                } else if (i11 == 2) {
                    bVar.f61534b = i17 - 1;
                }
            }
        }
        for (int size2 = this.f61522c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f61522c.get(size2);
            if (bVar2.f61533a == 8) {
                int i18 = bVar2.f61536d;
                if (i18 == bVar2.f61534b || i18 < 0) {
                    this.f61522c.remove(size2);
                    b(bVar2);
                }
            } else if (bVar2.f61536d <= 0) {
                this.f61522c.remove(size2);
                b(bVar2);
            }
        }
        return i10;
    }

    private void d(b bVar) {
        w(bVar);
    }

    private void e(b bVar) {
        w(bVar);
    }

    private void g(b bVar) {
        boolean z10;
        byte b10;
        int i10 = bVar.f61534b;
        int i11 = bVar.f61536d + i10;
        byte b11 = -1;
        int i12 = i10;
        int i13 = 0;
        while (i12 < i11) {
            if (this.f61523d.d(i12) != null || i(i12)) {
                if (b11 == 0) {
                    l(a(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                b10 = 1;
            } else {
                if (b11 == 1) {
                    w(a(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                b10 = 0;
            }
            if (z10) {
                i12 -= i13;
                i11 -= i13;
                i13 = 1;
            } else {
                i13++;
            }
            i12++;
            b11 = b10;
        }
        if (i13 != bVar.f61536d) {
            b(bVar);
            bVar = a(2, i10, i13, null);
        }
        if (b11 == 0) {
            l(bVar);
        } else {
            w(bVar);
        }
    }

    private void h(b bVar) {
        int i10 = bVar.f61534b;
        int i11 = bVar.f61536d + i10;
        int i12 = 0;
        byte b10 = -1;
        int i13 = i10;
        while (i10 < i11) {
            if (this.f61523d.d(i10) != null || i(i10)) {
                if (b10 == 0) {
                    l(a(4, i13, i12, bVar.f61535c));
                    i13 = i10;
                    i12 = 0;
                }
                b10 = 1;
            } else {
                if (b10 == 1) {
                    w(a(4, i13, i12, bVar.f61535c));
                    i13 = i10;
                    i12 = 0;
                }
                b10 = 0;
            }
            i12++;
            i10++;
        }
        if (i12 != bVar.f61536d) {
            Object obj = bVar.f61535c;
            b(bVar);
            bVar = a(4, i13, i12, obj);
        }
        if (b10 == 0) {
            l(bVar);
        } else {
            w(bVar);
        }
    }

    private boolean i(int i10) {
        int size = this.f61522c.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f61522c.get(i11);
            int i12 = bVar.f61533a;
            if (i12 == 8) {
                if (o(bVar.f61536d, i11 + 1) == i10) {
                    return true;
                }
            } else if (i12 == 1) {
                int i13 = bVar.f61534b;
                int i14 = bVar.f61536d + i13;
                while (i13 < i14) {
                    if (o(i13, i11 + 1) == i10) {
                        return true;
                    }
                    i13++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private void l(b bVar) {
        int i10;
        int i11 = bVar.f61533a;
        if (i11 == 1 || i11 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iA = A(bVar.f61534b, i11);
        int i12 = bVar.f61534b;
        int i13 = bVar.f61533a;
        if (i13 == 2) {
            i10 = 0;
        } else {
            if (i13 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i10 = 1;
        }
        int i14 = 1;
        for (int i15 = 1; i15 < bVar.f61536d; i15++) {
            int iA2 = A((i10 * i15) + bVar.f61534b, bVar.f61533a);
            int i16 = bVar.f61533a;
            if (i16 == 2 ? iA2 != iA : !(i16 == 4 && iA2 == iA + 1)) {
                b bVarA = a(i16, iA, i14, bVar.f61535c);
                m(bVarA, i12);
                b(bVarA);
                if (bVar.f61533a == 4) {
                    i12 += i14;
                }
                i14 = 1;
                iA = iA2;
            } else {
                i14++;
            }
        }
        Object obj = bVar.f61535c;
        b(bVar);
        if (i14 > 0) {
            b bVarA2 = a(bVar.f61533a, iA, i14, obj);
            m(bVarA2, i12);
            b(bVarA2);
        }
    }

    private void w(b bVar) {
        this.f61522c.add(bVar);
        int i10 = bVar.f61533a;
        if (i10 == 1) {
            this.f61523d.e(bVar.f61534b, bVar.f61536d);
            return;
        }
        if (i10 == 2) {
            this.f61523d.g(bVar.f61534b, bVar.f61536d);
            return;
        }
        if (i10 == 4) {
            this.f61523d.h(bVar.f61534b, bVar.f61536d, bVar.f61535c);
        } else if (i10 == 8) {
            this.f61523d.a(bVar.f61534b, bVar.f61536d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    @Override // androidx.recyclerview.widget.y.a
    public b a(int i10, int i11, int i12, Object obj) {
        b bVar = (b) this.f61520a.a();
        if (bVar == null) {
            return new b(i10, i11, i12, obj);
        }
        bVar.f61533a = i10;
        bVar.f61534b = i11;
        bVar.f61536d = i12;
        bVar.f61535c = obj;
        return bVar;
    }

    @Override // androidx.recyclerview.widget.y.a
    public void b(b bVar) {
        if (this.f61525f) {
            return;
        }
        bVar.f61535c = null;
        this.f61520a.b(bVar);
    }

    a c(b... bVarArr) {
        Collections.addAll(this.f61521b, bVarArr);
        return this;
    }

    public int f(int i10) {
        int size = this.f61521b.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f61521b.get(i11);
            int i12 = bVar.f61533a;
            if (i12 != 1) {
                if (i12 == 2) {
                    int i13 = bVar.f61534b;
                    if (i13 <= i10) {
                        int i14 = bVar.f61536d;
                        if (i13 + i14 > i10) {
                            return -1;
                        }
                        i10 -= i14;
                    } else {
                        continue;
                    }
                } else if (i12 == 8) {
                    int i15 = bVar.f61534b;
                    if (i15 == i10) {
                        i10 = bVar.f61536d;
                    } else {
                        if (i15 < i10) {
                            i10--;
                        }
                        if (bVar.f61536d <= i10) {
                            i10++;
                        }
                    }
                }
            } else if (bVar.f61534b <= i10) {
                i10 += bVar.f61536d;
            }
        }
        return i10;
    }

    void j() {
        int size = this.f61522c.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f61523d.c(this.f61522c.get(i10));
        }
        y(this.f61522c);
        this.f61527h = 0;
    }

    void k() {
        j();
        int size = this.f61521b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f61521b.get(i10);
            int i11 = bVar.f61533a;
            if (i11 == 1) {
                this.f61523d.c(bVar);
                this.f61523d.e(bVar.f61534b, bVar.f61536d);
            } else if (i11 == 2) {
                this.f61523d.c(bVar);
                this.f61523d.f(bVar.f61534b, bVar.f61536d);
            } else if (i11 == 4) {
                this.f61523d.c(bVar);
                this.f61523d.h(bVar.f61534b, bVar.f61536d, bVar.f61535c);
            } else if (i11 == 8) {
                this.f61523d.c(bVar);
                this.f61523d.a(bVar.f61534b, bVar.f61536d);
            }
            Runnable runnable = this.f61524e;
            if (runnable != null) {
                runnable.run();
            }
        }
        y(this.f61521b);
        this.f61527h = 0;
    }

    void m(b bVar, int i10) {
        this.f61523d.b(bVar);
        int i11 = bVar.f61533a;
        if (i11 == 2) {
            this.f61523d.f(i10, bVar.f61536d);
        } else {
            if (i11 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f61523d.h(i10, bVar.f61536d, bVar.f61535c);
        }
    }

    int n(int i10) {
        return o(i10, 0);
    }

    int o(int i10, int i11) {
        int size = this.f61522c.size();
        while (i11 < size) {
            b bVar = this.f61522c.get(i11);
            int i12 = bVar.f61533a;
            if (i12 == 8) {
                int i13 = bVar.f61534b;
                if (i13 == i10) {
                    i10 = bVar.f61536d;
                } else {
                    if (i13 < i10) {
                        i10--;
                    }
                    if (bVar.f61536d <= i10) {
                        i10++;
                    }
                }
            } else {
                int i14 = bVar.f61534b;
                if (i14 > i10) {
                    continue;
                } else if (i12 == 2) {
                    int i15 = bVar.f61536d;
                    if (i10 < i14 + i15) {
                        return -1;
                    }
                    i10 -= i15;
                } else if (i12 == 1) {
                    i10 += bVar.f61536d;
                }
            }
            i11++;
        }
        return i10;
    }

    boolean p(int i10) {
        return (i10 & this.f61527h) != 0;
    }

    boolean q() {
        return this.f61521b.size() > 0;
    }

    boolean r() {
        return (this.f61522c.isEmpty() || this.f61521b.isEmpty()) ? false : true;
    }

    boolean s(int i10, int i11, Object obj) {
        if (i11 < 1) {
            return false;
        }
        this.f61521b.add(a(4, i10, i11, obj));
        this.f61527h |= 4;
        return this.f61521b.size() == 1;
    }

    boolean t(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.f61521b.add(a(1, i10, i11, null));
        this.f61527h |= 1;
        return this.f61521b.size() == 1;
    }

    boolean u(int i10, int i11, int i12) {
        if (i10 == i11) {
            return false;
        }
        if (i12 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.f61521b.add(a(8, i10, i11, null));
        this.f61527h |= 8;
        return this.f61521b.size() == 1;
    }

    boolean v(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.f61521b.add(a(2, i10, i11, null));
        this.f61527h |= 2;
        return this.f61521b.size() == 1;
    }

    void x() {
        this.f61526g.b(this.f61521b);
        int size = this.f61521b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f61521b.get(i10);
            int i11 = bVar.f61533a;
            if (i11 == 1) {
                w(bVar);
            } else if (i11 == 2) {
                g(bVar);
            } else if (i11 == 4) {
                h(bVar);
            } else if (i11 == 8) {
                w(bVar);
            }
            Runnable runnable = this.f61524e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f61521b.clear();
    }

    void y(List<b> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            b(list.get(i10));
        }
        list.clear();
    }

    void z() {
        y(this.f61521b);
        y(this.f61522c);
        this.f61527h = 0;
    }

    a(InterfaceC0570a interfaceC0570a, boolean z10) {
        this.f61520a = new s.b(30);
        this.f61521b = new ArrayList<>();
        this.f61522c = new ArrayList<>();
        this.f61527h = 0;
        this.f61523d = interfaceC0570a;
        this.f61525f = z10;
        this.f61526g = new y(this);
    }
}