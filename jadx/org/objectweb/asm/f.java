package org.objectweb.asm;

/* JADX INFO: compiled from: ClassVisitor.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f117384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected f f117385b;

    protected f(int i10) {
        this(i10, null);
    }

    public void a(int i10, int i11, String str, String str2, String str3, String[] strArr) {
        if (this.f117384a < 524288 && (65536 & i11) != 0) {
            throw new UnsupportedOperationException("Records requires ASM8");
        }
        f fVar = this.f117385b;
        if (fVar != null) {
            fVar.a(i10, i11, str, str2, str3, strArr);
        }
    }

    public a b(String str, boolean z10) {
        f fVar = this.f117385b;
        if (fVar != null) {
            return fVar.b(str, z10);
        }
        return null;
    }

    public void c(c cVar) {
        f fVar = this.f117385b;
        if (fVar != null) {
            fVar.c(cVar);
        }
    }

    public void d() {
        f fVar = this.f117385b;
        if (fVar != null) {
            fVar.d();
        }
    }

    public m e(int i10, String str, String str2, String str3, Object obj) {
        f fVar = this.f117385b;
        if (fVar != null) {
            return fVar.e(i10, str, str2, str3, obj);
        }
        return null;
    }

    public void f(String str, String str2, String str3, int i10) {
        f fVar = this.f117385b;
        if (fVar != null) {
            fVar.f(str, str2, str3, i10);
        }
    }

    public s g(int i10, String str, String str2, String str3, String[] strArr) {
        f fVar = this.f117385b;
        if (fVar != null) {
            return fVar.g(i10, str, str2, str3, strArr);
        }
        return null;
    }

    public u h(String str, int i10, String str2) {
        if (this.f117384a < 393216) {
            throw new UnsupportedOperationException("Module requires ASM6");
        }
        f fVar = this.f117385b;
        if (fVar != null) {
            return fVar.h(str, i10, str2);
        }
        return null;
    }

    public void i(String str) {
        if (this.f117384a < 458752) {
            throw new UnsupportedOperationException("NestHost requires ASM7");
        }
        f fVar = this.f117385b;
        if (fVar != null) {
            fVar.i(str);
        }
    }

    public void j(String str) {
        if (this.f117384a < 458752) {
            throw new UnsupportedOperationException("NestMember requires ASM7");
        }
        f fVar = this.f117385b;
        if (fVar != null) {
            fVar.j(str);
        }
    }

    public void k(String str, String str2, String str3) {
        f fVar = this.f117385b;
        if (fVar != null) {
            fVar.k(str, str2, str3);
        }
    }

    public void l(String str) {
        if (this.f117384a < 589824) {
            throw new UnsupportedOperationException("PermittedSubclasses requires ASM9");
        }
        f fVar = this.f117385b;
        if (fVar != null) {
            fVar.l(str);
        }
    }

    public x m(String str, String str2, String str3) {
        if (this.f117384a < 524288) {
            throw new UnsupportedOperationException("Record requires ASM8");
        }
        f fVar = this.f117385b;
        if (fVar != null) {
            return fVar.m(str, str2, str3);
        }
        return null;
    }

    public void n(String str, String str2) {
        f fVar = this.f117385b;
        if (fVar != null) {
            fVar.n(str, str2);
        }
    }

    public a o(int i10, c0 c0Var, String str, boolean z10) {
        if (this.f117384a < 327680) {
            throw new UnsupportedOperationException("TypeAnnotation requires ASM5");
        }
        f fVar = this.f117385b;
        if (fVar != null) {
            return fVar.o(i10, c0Var, str, z10);
        }
        return null;
    }

    protected f(int i10, f fVar) {
        if (i10 != 589824 && i10 != 524288 && i10 != 458752 && i10 != 393216 && i10 != 327680 && i10 != 262144 && i10 != 17432576) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Unsupported api ", i10));
        }
        if (i10 == 17432576) {
            i.a(this);
        }
        this.f117384a = i10;
        this.f117385b = fVar;
    }
}