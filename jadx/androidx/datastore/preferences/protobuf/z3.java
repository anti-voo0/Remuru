package androidx.datastore.preferences.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: StructuralMessageInfo.java */
/* JADX INFO: loaded from: classes2.dex */
final class z3 implements g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f3 f45295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f45296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f45297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x0[] f45298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i2 f45299e;

    z3(f3 f3Var, boolean z10, int[] iArr, x0[] x0VarArr, Object obj) {
        this.f45295a = f3Var;
        this.f45296b = z10;
        this.f45297c = iArr;
        this.f45298d = x0VarArr;
        p1.e(obj, "defaultInstance");
        this.f45299e = (i2) obj;
    }

    public static a e() {
        return new a();
    }

    public static a f(int i10) {
        return new a(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.g2
    public boolean a() {
        return this.f45296b;
    }

    @Override // androidx.datastore.preferences.protobuf.g2
    public i2 b() {
        return this.f45299e;
    }

    public int[] c() {
        return this.f45297c;
    }

    public x0[] d() {
        return this.f45298d;
    }

    @Override // androidx.datastore.preferences.protobuf.g2
    public f3 i() {
        return this.f45295a;
    }

    /* JADX INFO: compiled from: StructuralMessageInfo.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<x0> f45300a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private f3 f45301b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f45302c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f45303d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f45304e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Object f45305f;

        public a() {
            this.f45304e = null;
            this.f45300a = new ArrayList();
        }

        public z3 a() {
            if (this.f45302c) {
                throw new IllegalStateException("Builder can only build once");
            }
            if (this.f45301b == null) {
                throw new IllegalStateException("Must specify a proto syntax");
            }
            this.f45302c = true;
            Collections.sort(this.f45300a);
            return new z3(this.f45301b, this.f45303d, this.f45304e, (x0[]) this.f45300a.toArray(new x0[0]), this.f45305f);
        }

        public void b(int[] iArr) {
            this.f45304e = iArr;
        }

        public void c(Object obj) {
            this.f45305f = obj;
        }

        public void d(x0 x0Var) {
            if (this.f45302c) {
                throw new IllegalStateException("Builder can only build once");
            }
            this.f45300a.add(x0Var);
        }

        public void e(boolean z10) {
            this.f45303d = z10;
        }

        public void f(f3 f3Var) {
            p1.e(f3Var, "syntax");
            this.f45301b = f3Var;
        }

        public a(int i10) {
            this.f45304e = null;
            this.f45300a = new ArrayList(i10);
        }
    }
}