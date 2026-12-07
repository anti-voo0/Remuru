package org.jsoup.nodes;

import java.util.Objects;

/* JADX INFO: compiled from: Range.java */
/* JADX INFO: loaded from: classes7.dex */
public class a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b f116883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final a0 f116884d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f116885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f116886b;

    /* JADX INFO: compiled from: Range.java */
    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final a f116887c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a0 f116888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a0 f116889b;

        static {
            a0 a0Var = a0.f116884d;
            f116887c = new a(a0Var, a0Var);
        }

        public a(a0 a0Var, a0 a0Var2) {
            this.f116888a = a0Var;
            this.f116889b = a0Var2;
        }

        public a0 a() {
            return this.f116888a;
        }

        public a0 b() {
            return this.f116889b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f116888a.equals(aVar.f116888a)) {
                return this.f116889b.equals(aVar.f116889b);
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(this.f116888a, this.f116889b);
        }

        public String toString() {
            StringBuilder sbE = org.jsoup.internal.w.e();
            sbE.append(this.f116888a);
            sbE.append(org.objectweb.asm.signature.b.f117579d);
            sbE.append(this.f116889b);
            return org.jsoup.internal.w.x(sbE);
        }
    }

    /* JADX INFO: compiled from: Range.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f116890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f116891b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f116892c;

        public b(int i10, int i11, int i12) {
            this.f116890a = i10;
            this.f116891b = i11;
            this.f116892c = i12;
        }

        public int b() {
            return this.f116892c;
        }

        public boolean c() {
            return this != a0.f116883c;
        }

        public int d() {
            return this.f116891b;
        }

        public int e() {
            return this.f116890a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                b bVar = (b) obj;
                if (this.f116890a == bVar.f116890a && this.f116891b == bVar.f116891b && this.f116892c == bVar.f116892c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f116890a), Integer.valueOf(this.f116891b), Integer.valueOf(this.f116892c));
        }

        public String toString() {
            return this.f116891b + "," + this.f116892c + ":" + this.f116890a;
        }
    }

    static {
        b bVar = new b(-1, -1, -1);
        f116883c = bVar;
        f116884d = new a0(bVar, bVar);
    }

    public a0(b bVar, b bVar2) {
        this.f116885a = bVar;
        this.f116886b = bVar2;
    }

    static a0 f(v vVar, boolean z10) {
        String str = z10 ? "jsoup.start" : "jsoup.end";
        if (!vVar.f0()) {
            return f116884d;
        }
        Object objO0 = vVar.n().o0(str);
        return objO0 != null ? (a0) objO0 : f116884d;
    }

    public b b() {
        return this.f116886b;
    }

    public int c() {
        return this.f116886b.f116890a;
    }

    public boolean d() {
        if (e()) {
            return this.f116885a.equals(this.f116886b);
        }
        return false;
    }

    public boolean e() {
        return this != f116884d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a0 a0Var = (a0) obj;
        if (this.f116885a.equals(a0Var.f116885a)) {
            return this.f116886b.equals(a0Var.f116886b);
        }
        return false;
    }

    public b g() {
        return this.f116885a;
    }

    public int h() {
        return this.f116885a.f116890a;
    }

    public int hashCode() {
        return Objects.hash(this.f116885a, this.f116886b);
    }

    public String toString() {
        return this.f116885a + "-" + this.f116886b;
    }
}