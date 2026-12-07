package org.objectweb.asm;

/* JADX INFO: compiled from: MethodVisitor.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f117573c = "This feature requires ASM5";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f117574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected s f117575b;

    protected s(int i10) {
        this(i10, null);
    }

    public void A(int i10, int i11, r rVar, r... rVarArr) {
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.A(i10, i11, rVar, rVarArr);
        }
    }

    public a B(int i10, c0 c0Var, String str, boolean z10) {
        if (this.f117574a < 327680) {
            throw new UnsupportedOperationException("This feature requires ASM5");
        }
        s sVar = this.f117575b;
        if (sVar != null) {
            return sVar.B(i10, c0Var, str, z10);
        }
        return null;
    }

    public void C(r rVar, r rVar2, r rVar3, String str) {
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.C(rVar, rVar2, rVar3, str);
        }
    }

    public a D(int i10, c0 c0Var, String str, boolean z10) {
        if (this.f117574a < 327680) {
            throw new UnsupportedOperationException("This feature requires ASM5");
        }
        s sVar = this.f117575b;
        if (sVar != null) {
            return sVar.D(i10, c0Var, str, z10);
        }
        return null;
    }

    public void E(int i10, String str) {
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.E(i10, str);
        }
    }

    public void F(int i10, int i11) {
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.F(i10, i11);
        }
    }

    public void a(int i10, boolean z10) {
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.a(i10, z10);
        }
    }

    public a b(String str, boolean z10) {
        s sVar = this.f117575b;
        if (sVar != null) {
            return sVar.b(str, z10);
        }
        return null;
    }

    public a c() {
        s sVar = this.f117575b;
        if (sVar != null) {
            return sVar.c();
        }
        return null;
    }

    public void d(c cVar) {
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.d(cVar);
        }
    }

    public void e() {
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.e();
        }
    }

    public void f() {
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.f();
        }
    }

    public void g(int i10, String str, String str2, String str3) {
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.g(i10, str, str2, str3);
        }
    }

    public void h(int i10, int i11, Object[] objArr, int i12, Object[] objArr2) {
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.h(i10, i11, objArr, i12, objArr2);
        }
    }

    public void i(int i10, int i11) {
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.i(i10, i11);
        }
    }

    public void j(int i10) {
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.j(i10);
        }
    }

    public a k(int i10, c0 c0Var, String str, boolean z10) {
        if (this.f117574a < 327680) {
            throw new UnsupportedOperationException("This feature requires ASM5");
        }
        s sVar = this.f117575b;
        if (sVar != null) {
            return sVar.k(i10, c0Var, str, z10);
        }
        return null;
    }

    public void l(int i10, int i11) {
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.l(i10, i11);
        }
    }

    public void m(String str, String str2, p pVar, Object... objArr) {
        if (this.f117574a < 327680) {
            throw new UnsupportedOperationException("This feature requires ASM5");
        }
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.m(str, str2, pVar, objArr);
        }
    }

    public void n(int i10, r rVar) {
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.n(i10, rVar);
        }
    }

    public void o(r rVar) {
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.o(rVar);
        }
    }

    public void p(Object obj) {
        if (this.f117574a < 327680 && ((obj instanceof p) || ((obj instanceof b0) && ((b0) obj).A() == 11))) {
            throw new UnsupportedOperationException("This feature requires ASM5");
        }
        if (this.f117574a < 458752 && (obj instanceof h)) {
            throw new UnsupportedOperationException("This feature requires ASM7");
        }
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.p(obj);
        }
    }

    public void q(int i10, r rVar) {
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.q(i10, rVar);
        }
    }

    public void r(String str, String str2, String str3, r rVar, r rVar2, int i10) {
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.r(str, str2, str3, rVar, rVar2, i10);
        }
    }

    public a s(int i10, c0 c0Var, r[] rVarArr, r[] rVarArr2, int[] iArr, String str, boolean z10) {
        if (this.f117574a < 327680) {
            throw new UnsupportedOperationException("This feature requires ASM5");
        }
        s sVar = this.f117575b;
        if (sVar != null) {
            return sVar.s(i10, c0Var, rVarArr, rVarArr2, iArr, str, z10);
        }
        return null;
    }

    public void t(r rVar, int[] iArr, r[] rVarArr) {
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.t(rVar, iArr, rVarArr);
        }
    }

    public void u(int i10, int i11) {
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.u(i10, i11);
        }
    }

    @Deprecated
    public void v(int i10, String str, String str2, String str3) {
        w(i10 | (this.f117574a < 327680 ? 256 : 0), str, str2, str3, i10 == 185);
    }

    public void w(int i10, String str, String str2, String str3, boolean z10) {
        if (this.f117574a < 327680 && (i10 & 256) == 0) {
            if (z10 != (i10 == 185)) {
                throw new UnsupportedOperationException("INVOKESPECIAL/STATIC on interfaces requires ASM5");
            }
            v(i10, str, str2, str3);
        } else {
            s sVar = this.f117575b;
            if (sVar != null) {
                sVar.w(i10 & (-257), str, str2, str3, z10);
            }
        }
    }

    public void x(String str, int i10) {
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.x(str, i10);
        }
    }

    public void y(String str, int i10) {
        if (this.f117574a < 327680) {
            throw new UnsupportedOperationException("This feature requires ASM5");
        }
        s sVar = this.f117575b;
        if (sVar != null) {
            sVar.y(str, i10);
        }
    }

    public a z(int i10, String str, boolean z10) {
        s sVar = this.f117575b;
        if (sVar != null) {
            return sVar.z(i10, str, z10);
        }
        return null;
    }

    protected s(int i10, s sVar) {
        if (i10 != 589824 && i10 != 524288 && i10 != 458752 && i10 != 393216 && i10 != 327680 && i10 != 262144 && i10 != 17432576) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Unsupported api ", i10));
        }
        if (i10 == 17432576) {
            i.a(this);
        }
        this.f117574a = i10;
        this.f117575b = sVar;
    }
}