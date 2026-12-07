package org.objectweb.asm;

/* JADX INFO: compiled from: ModuleVisitor.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f117618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected u f117619b;

    protected u(int i10) {
        this(i10, null);
    }

    public void a() {
        u uVar = this.f117619b;
        if (uVar != null) {
            uVar.a();
        }
    }

    public void b(String str, int i10, String... strArr) {
        u uVar = this.f117619b;
        if (uVar != null) {
            uVar.b(str, i10, strArr);
        }
    }

    public void c(String str) {
        u uVar = this.f117619b;
        if (uVar != null) {
            uVar.c(str);
        }
    }

    public void d(String str, int i10, String... strArr) {
        u uVar = this.f117619b;
        if (uVar != null) {
            uVar.d(str, i10, strArr);
        }
    }

    public void e(String str) {
        u uVar = this.f117619b;
        if (uVar != null) {
            uVar.e(str);
        }
    }

    public void f(String str, String... strArr) {
        u uVar = this.f117619b;
        if (uVar != null) {
            uVar.f(str, strArr);
        }
    }

    public void g(String str, int i10, String str2) {
        u uVar = this.f117619b;
        if (uVar != null) {
            uVar.g(str, i10, str2);
        }
    }

    public void h(String str) {
        u uVar = this.f117619b;
        if (uVar != null) {
            uVar.h(str);
        }
    }

    protected u(int i10, u uVar) {
        if (i10 != 589824 && i10 != 524288 && i10 != 458752 && i10 != 393216 && i10 != 327680 && i10 != 262144 && i10 != 17432576) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Unsupported api ", i10));
        }
        if (i10 == 17432576) {
            i.a(this);
        }
        this.f117618a = i10;
        this.f117619b = uVar;
    }
}