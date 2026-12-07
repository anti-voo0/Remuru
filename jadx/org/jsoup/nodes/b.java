package org.jsoup.nodes;

import androidx.camera.camera2.internal.q2;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import org.jsoup.nodes.a0;
import org.jsoup.nodes.f;

/* JADX INFO: compiled from: Attributes.java */
/* JADX INFO: loaded from: classes7.dex */
public class b implements Iterable<org.jsoup.nodes.a>, Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final char f116893d = '/';

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f116895f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f116896g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f116897h = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final /* synthetic */ boolean f116899j = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f116900a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String[] f116901b = new String[3];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Object[] f116902c = new Object[3];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final String f116894e = "data-";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f116898i = "";

    /* JADX INFO: compiled from: Attributes.java */
    class a implements Iterator<org.jsoup.nodes.a> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final /* synthetic */ boolean f116903d = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f116904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f116905b = 0;

        a() {
            this.f116904a = b.this.f116900a;
        }

        private void a() {
            if (b.this.f116900a != this.f116904a) {
                throw new ConcurrentModificationException("Use Iterator#remove() instead to remove attributes while iterating.");
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public org.jsoup.nodes.a next() {
            a();
            if (this.f116905b >= b.this.f116900a) {
                throw new NoSuchElementException();
            }
            String str = b.this.f116901b[this.f116905b];
            b bVar = b.this;
            org.jsoup.nodes.a aVar = new org.jsoup.nodes.a(str, (String) bVar.f116902c[this.f116905b], bVar);
            this.f116905b++;
            return aVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            while (this.f116905b < b.this.f116900a && b.Y(b.this.f116901b[this.f116905b])) {
                this.f116905b++;
            }
            return this.f116905b < b.this.f116900a;
        }

        @Override // java.util.Iterator
        public void remove() {
            b bVar = b.this;
            int i10 = this.f116905b - 1;
            this.f116905b = i10;
            bVar.i0(i10);
            this.f116904a--;
        }
    }

    /* JADX INFO: renamed from: org.jsoup.nodes.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Attributes.java */
    private static class C1283b extends AbstractMap<String, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f116907a;

        /* JADX INFO: renamed from: org.jsoup.nodes.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Attributes.java */
        private class C1284b extends AbstractSet<Map.Entry<String, String>> {
            private C1284b() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<String, String>> iterator() {
                return new a(C1283b.this, null);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                int i10 = 0;
                while (new a(C1283b.this, null).hasNext()) {
                    i10++;
                }
                return i10;
            }

            /* synthetic */ C1284b(C1283b c1283b, a aVar) {
                this();
            }
        }

        /* synthetic */ C1283b(b bVar, a aVar) {
            this(bVar);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String put(String str, String str2) {
            String strS = b.s(str);
            String strX = this.f116907a.M(strS) ? this.f116907a.x(strS) : null;
            this.f116907a.c0(strS, str2);
            return strX;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<String, String>> entrySet() {
            return new C1284b(this, null);
        }

        /* JADX INFO: renamed from: org.jsoup.nodes.b$b$a */
        /* JADX INFO: compiled from: Attributes.java */
        private class a implements Iterator<Map.Entry<String, String>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Iterator<org.jsoup.nodes.a> f116908a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private org.jsoup.nodes.a f116909b;

            private a() {
                this.f116908a = C1283b.this.f116907a.iterator();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry<String, String> next() {
                return new org.jsoup.nodes.a(this.f116909b.getKey().substring(5), this.f116909b.getValue(), null);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                while (this.f116908a.hasNext()) {
                    org.jsoup.nodes.a next = this.f116908a.next();
                    this.f116909b = next;
                    if (next.n()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // java.util.Iterator
            public void remove() {
                C1283b.this.f116907a.j0(this.f116909b.getKey());
            }

            /* synthetic */ a(C1283b c1283b, a aVar) {
                this();
            }
        }

        private C1283b(b bVar) {
            this.f116907a = bVar;
        }
    }

    private int U(String str) {
        org.jsoup.helper.k.q(str);
        for (int i10 = 0; i10 < this.f116900a; i10++) {
            if (str.equalsIgnoreCase(this.f116901b[i10])) {
                return i10;
            }
        }
        return -1;
    }

    static String X(String str) {
        return q2.a("/", str);
    }

    static boolean Y(String str) {
        return str.length() > 1 && str.charAt(0) == '/';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(int i10) {
        org.jsoup.helper.k.h(i10 >= this.f116900a);
        int i11 = (this.f116900a - i10) - 1;
        if (i11 > 0) {
            String[] strArr = this.f116901b;
            int i12 = i10 + 1;
            System.arraycopy(strArr, i12, strArr, i10, i11);
            Object[] objArr = this.f116902c;
            System.arraycopy(objArr, i12, objArr, i10, i11);
        }
        int i13 = this.f116900a - 1;
        this.f116900a = i13;
        this.f116901b[i13] = null;
        this.f116902c[i13] = null;
    }

    private void j(String str, Object obj) {
        n(this.f116900a + 1);
        String[] strArr = this.f116901b;
        int i10 = this.f116900a;
        strArr[i10] = str;
        this.f116902c[i10] = obj;
        this.f116900a = i10 + 1;
    }

    private void n(int i10) {
        org.jsoup.helper.k.j(i10 >= this.f116900a);
        String[] strArr = this.f116901b;
        int length = strArr.length;
        if (length >= i10) {
            return;
        }
        int i11 = length >= 3 ? this.f116900a * 2 : 3;
        if (i10 <= i11) {
            i10 = i11;
        }
        this.f116901b = (String[]) Arrays.copyOf(strArr, i10);
        this.f116902c = Arrays.copyOf(this.f116902c, i10);
    }

    static String o(Object obj) {
        return obj == null ? "" : (String) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String s(String str) {
        return q2.a("data-", str);
    }

    public String B(String str) {
        int iU = U(str);
        return iU == -1 ? "" : o(this.f116902c[iU]);
    }

    Map<String, a0.a> E() {
        return (Map) o0("jsoup.attrs");
    }

    public boolean G(String str) {
        int iT = T(str);
        return (iT == -1 || this.f116902c[iT] == null) ? false : true;
    }

    public boolean J(String str) {
        int iU = U(str);
        return (iU == -1 || this.f116902c[iU] == null) ? false : true;
    }

    public boolean M(String str) {
        return T(str) != -1;
    }

    public boolean O(String str) {
        return U(str) != -1;
    }

    public String Q() {
        StringBuilder sbE = org.jsoup.internal.w.e();
        S(org.jsoup.internal.h.d(sbE), new f.a());
        return org.jsoup.internal.w.x(sbE);
    }

    final void S(org.jsoup.internal.h hVar, f.a aVar) {
        String strD;
        int i10 = this.f116900a;
        for (int i11 = 0; i11 < i10; i11++) {
            String str = this.f116901b[i11];
            if (!Y(str) && (strD = org.jsoup.nodes.a.d(str, aVar.o())) != null) {
                org.jsoup.nodes.a.l(strD, (String) this.f116902c[i11], hVar.a(' '), aVar);
            }
        }
    }

    int T(String str) {
        org.jsoup.helper.k.q(str);
        for (int i10 = 0; i10 < this.f116900a; i10++) {
            if (str.equals(this.f116901b[i10])) {
                return i10;
            }
        }
        return -1;
    }

    public void a0() {
        for (int i10 = 0; i10 < this.f116900a; i10++) {
            String str = this.f116901b[i10];
            if (!Y(str)) {
                this.f116901b[i10] = org.jsoup.internal.g.a(str);
            }
        }
    }

    public b c0(String str, String str2) {
        org.jsoup.helper.k.q(str);
        int iT = T(str);
        if (iT != -1) {
            this.f116902c[iT] = str2;
            return this;
        }
        f(str, str2);
        return this;
    }

    public b e0(String str, boolean z10) {
        if (z10) {
            h0(str, null);
            return this;
        }
        j0(str);
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f116900a == bVar.f116900a) {
                for (int i10 = 0; i10 < this.f116900a; i10++) {
                    int iT = bVar.T(this.f116901b[i10]);
                    if (iT != -1 && Objects.equals(this.f116902c[i10], bVar.f116902c[iT])) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public b f(String str, String str2) {
        j(str, str2);
        return this;
    }

    public b f0(org.jsoup.nodes.a aVar) {
        org.jsoup.helper.k.q(aVar);
        c0(aVar.getKey(), aVar.getValue());
        aVar.f116882c = this;
        return this;
    }

    void h0(String str, String str2) {
        int iU = U(str);
        if (iU == -1) {
            f(str, str2);
            return;
        }
        this.f116902c[iU] = str2;
        if (this.f116901b[iU].equals(str)) {
            return;
        }
        this.f116901b[iU] = str;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f116902c) + (((this.f116900a * 31) + Arrays.hashCode(this.f116901b)) * 31);
    }

    public void i(b bVar) {
        if (bVar.size() == 0) {
            return;
        }
        n(this.f116900a + bVar.f116900a);
        boolean z10 = this.f116900a != 0;
        Iterator<org.jsoup.nodes.a> it = bVar.iterator();
        while (true) {
            a aVar = (a) it;
            if (!aVar.hasNext()) {
                return;
            }
            org.jsoup.nodes.a next = aVar.next();
            if (z10) {
                f0(next);
            } else {
                f(next.getKey(), next.getValue());
            }
        }
    }

    public boolean isEmpty() {
        return this.f116900a == 0;
    }

    @Override // java.lang.Iterable
    public Iterator<org.jsoup.nodes.a> iterator() {
        return new a();
    }

    public void j0(String str) {
        int iT = T(str);
        if (iT != -1) {
            i0(iT);
        }
    }

    public List<org.jsoup.nodes.a> l() {
        ArrayList arrayList = new ArrayList(this.f116900a);
        for (int i10 = 0; i10 < this.f116900a; i10++) {
            String str = this.f116901b[i10];
            if (!Y(str)) {
                arrayList.add(new org.jsoup.nodes.a(str, (String) this.f116902c[i10], this));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public void l0(String str) {
        int iU = U(str);
        if (iU != -1) {
            i0(iU);
        }
    }

    public org.jsoup.nodes.a m(String str) {
        int iT = T(str);
        if (iT == -1) {
            return null;
        }
        return new org.jsoup.nodes.a(str, o(this.f116902c[iT]), this);
    }

    public b m0(String str, a0.a aVar) {
        org.jsoup.helper.k.q(str);
        org.jsoup.helper.k.q(aVar);
        Map<String, a0.a> mapE = E();
        if (mapE == null) {
            mapE = new HashMap<>();
            q0("jsoup.attrs", mapE);
        }
        mapE.put(str, aVar);
        return this;
    }

    public a0.a n0(String str) {
        if (!M(str)) {
            return a0.a.f116887c;
        }
        Map<String, a0.a> mapE = E();
        if (mapE == null) {
            return a0.a.f116887c;
        }
        a0.a aVar = mapE.get(str);
        return aVar != null ? aVar : a0.a.f116887c;
    }

    public Object o0(String str) {
        org.jsoup.helper.k.q(str);
        if (M("/jsoup.userdata")) {
            return p0().get(str);
        }
        return null;
    }

    Map<String, Object> p0() {
        int iT = T("/jsoup.userdata");
        if (iT != -1) {
            return (Map) this.f116902c[iT];
        }
        HashMap map = new HashMap();
        j("/jsoup.userdata", map);
        return map;
    }

    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public b clone() {
        try {
            b bVar = (b) super.clone();
            bVar.f116900a = this.f116900a;
            bVar.f116901b = (String[]) Arrays.copyOf(this.f116901b, this.f116900a);
            bVar.f116902c = Arrays.copyOf(this.f116902c, this.f116900a);
            int iT = T("/jsoup.userdata");
            if (iT != -1) {
                this.f116902c[iT] = new HashMap((Map) this.f116902c[iT]);
            }
            return bVar;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public b q0(String str, Object obj) {
        org.jsoup.helper.k.q(str);
        p0().put(str, obj);
        return this;
    }

    public int size() {
        return this.f116900a;
    }

    public Map<String, String> t() {
        return new C1283b(this, null);
    }

    public String toString() {
        return Q();
    }

    public int w(org.jsoup.parser.q qVar) {
        int i10 = 0;
        if (isEmpty()) {
            return 0;
        }
        boolean zE = qVar.e();
        int i11 = 0;
        while (i10 < this.f116900a) {
            String str = this.f116901b[i10];
            i10++;
            int i12 = i10;
            while (i12 < this.f116900a) {
                if ((zE && str.equals(this.f116901b[i12])) || (!zE && str.equalsIgnoreCase(this.f116901b[i12]))) {
                    i11++;
                    i0(i12);
                    i12--;
                }
                i12++;
            }
        }
        return i11;
    }

    public String x(String str) {
        int iT = T(str);
        return iT == -1 ? "" : o(this.f116902c[iT]);
    }
}