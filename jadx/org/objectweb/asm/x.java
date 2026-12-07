package org.objectweb.asm;

/* JADX INFO: compiled from: RecordComponentVisitor.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f117767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    x f117768b;

    protected x(int i10) {
        this(i10, null);
    }

    public x a() {
        return this.f117768b;
    }

    public a b(String str, boolean z10) {
        x xVar = this.f117768b;
        if (xVar != null) {
            return xVar.b(str, z10);
        }
        return null;
    }

    public void c(c cVar) {
        x xVar = this.f117768b;
        if (xVar != null) {
            xVar.c(cVar);
        }
    }

    public void d() {
        x xVar = this.f117768b;
        if (xVar != null) {
            xVar.d();
        }
    }

    public a e(int i10, c0 c0Var, String str, boolean z10) {
        x xVar = this.f117768b;
        if (xVar != null) {
            return xVar.e(i10, c0Var, str, z10);
        }
        return null;
    }

    protected x(int i10, x xVar) {
        if (i10 != 589824 && i10 != 524288 && i10 != 458752 && i10 != 393216 && i10 != 327680 && i10 != 262144 && i10 != 17432576) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Unsupported api ", i10));
        }
        if (i10 == 17432576) {
            i.a(this);
        }
        this.f117767a = i10;
        this.f117768b = xVar;
    }
}