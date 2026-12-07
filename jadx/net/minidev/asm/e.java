package net.minidev.asm;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import org.objectweb.asm.b0;
import org.objectweb.asm.r;
import org.objectweb.asm.s;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: BeansAccessBuilder.java */
/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f112323j = b0.o(d.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Class<?> f112324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b[] f112325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final i f112326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f112327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final String f112328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f112329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final String f112330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final HashMap<Class<?>, Method> f112331h = new HashMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Class<? extends Exception> f112332i = NoSuchFieldException.class;

    public e(Class<?> cls, b[] bVarArr, i iVar) {
        this.f112324a = cls;
        this.f112325b = bVarArr;
        this.f112326c = iVar;
        String name = cls.getName();
        this.f112327d = name;
        if (name.startsWith("java.")) {
            this.f112328e = android.support.v4.media.d.a("net.minidev.asm.", name, "AccAccess");
        } else {
            this.f112328e = name.concat("AccAccess");
        }
        this.f112329f = this.f112328e.replace(org.apache.commons.io.j.f116242a, '/');
        this.f112330g = name.replace(org.apache.commons.io.j.f116242a, '/');
    }

    private void d(byte[] bArr, String str) {
    }

    private void e(s sVar, int i10, int i11, r rVar) {
        sVar.F(21, i10);
        if (i11 == 0) {
            sVar.n(w.O2, rVar);
            return;
        }
        if (i11 == 1) {
            sVar.j(4);
            sVar.n(160, rVar);
            return;
        }
        if (i11 == 2) {
            sVar.j(5);
            sVar.n(160, rVar);
            return;
        }
        if (i11 == 3) {
            sVar.j(6);
            sVar.n(160, rVar);
            return;
        }
        if (i11 == 4) {
            sVar.j(7);
            sVar.n(160, rVar);
        } else if (i11 == 5) {
            sVar.j(8);
            sVar.n(160, rVar);
        } else {
            if (i11 < 6) {
                throw new RuntimeException("non supported negative values");
            }
            sVar.l(16, i11);
            sVar.n(160, rVar);
        }
    }

    private void f(s sVar, b bVar) {
        Method method;
        s sVar2 = sVar;
        sVar2.F(25, 1);
        sVar2.E(192, this.f112330g);
        sVar2.F(25, 3);
        b0 b0VarB = b0.B(bVar.d());
        Class clsD = bVar.d();
        String strO = b0.o(clsD);
        Method method2 = this.f112331h.get(clsD);
        if (method2 != null) {
            sVar2.w(184, b0.o(method2.getDeclaringClass()), method2.getName(), b0.p(method2), false);
        } else if (bVar.e()) {
            r rVar = new r();
            sVar2.n(w.F3, rVar);
            sVar2.F(25, 3);
            sVar2.w(w.f117721q3, "java/lang/Object", "toString", "()Ljava/lang/String;", false);
            sVar2 = sVar;
            sVar2.w(184, strO, "valueOf", android.support.v4.media.d.a("(Ljava/lang/String;)L", strO, ";"), false);
            sVar2.F(58, 3);
            sVar2.o(rVar);
            sVar2.h(3, 0, null, 0, null);
            sVar2.F(25, 1);
            sVar2.E(192, this.f112330g);
            sVar2.F(25, 3);
            sVar2.E(192, strO);
        } else if (clsD.equals(String.class)) {
            r rVar2 = new r();
            sVar2.n(w.F3, rVar2);
            sVar2.F(25, 3);
            sVar2.w(w.f117721q3, "java/lang/Object", "toString", "()Ljava/lang/String;", false);
            sVar2.F(58, 3);
            sVar2.o(rVar2);
            sVar2.h(3, 0, null, 0, null);
            sVar2.F(25, 1);
            sVar2.E(192, this.f112330g);
            sVar2.F(25, 3);
            sVar2.E(192, strO);
        } else {
            sVar2.E(192, strO);
        }
        if (bVar.f() || (method = bVar.f112313b) == null) {
            sVar2.g(w.f117716p3, this.f112330g, bVar.c(), b0VarB.j());
        } else {
            sVar2.w(w.f117721q3, this.f112330g, bVar.f112313b.getName(), b0.p(method), false);
        }
        sVar2.j(w.f117696l3);
    }

    private void g(s sVar, Class<?> cls) {
        String strO = b0.o(cls);
        sVar.E(w.f117746v3, strO);
        sVar.j(89);
        sVar.p("mapping " + this.f112327d + " failed to map field:");
        sVar.F(21, 2);
        sVar.w(184, "java/lang/Integer", "toString", "(I)Ljava/lang/String;", false);
        sVar.w(w.f117721q3, "java/lang/String", "concat", "(Ljava/lang/String;)Ljava/lang/String;", false);
        sVar.w(w.f117726r3, strO, "<init>", "(Ljava/lang/String;)V", false);
        sVar.j(w.f117766z3);
    }

    private void h(s sVar, Class<?> cls) {
        String strO = b0.o(cls);
        sVar.E(w.f117746v3, strO);
        sVar.j(89);
        sVar.p("mapping " + this.f112327d + " failed to map field:");
        sVar.F(25, 2);
        sVar.w(w.f117721q3, "java/lang/String", "concat", "(Ljava/lang/String;)Ljava/lang/String;", false);
        sVar.w(w.f117726r3, strO, "<init>", "(Ljava/lang/String;)V", false);
        sVar.j(w.f117766z3);
    }

    public void a(Class<?> cls) {
        if (cls == null) {
            return;
        }
        for (Method method : cls.getMethods()) {
            if ((method.getModifiers() & 8) != 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0].equals(Object.class)) {
                    Class<?> returnType = method.getReturnType();
                    if (!returnType.equals(Void.TYPE)) {
                        this.f112331h.put(returnType, method);
                    }
                }
            }
        }
    }

    public void b(Iterable<Class<?>> iterable) {
        if (iterable == null) {
            return;
        }
        Iterator<Class<?>> it = iterable.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }

    public Class<?> c() {
        Method method;
        b0 b0Var;
        Method method2;
        int i10;
        int i11;
        int i12;
        b0 b0Var2;
        Method method3;
        int i13 = 1;
        org.objectweb.asm.g gVar = new org.objectweb.asm.g(null, 1);
        boolean z10 = this.f112325b.length > 10;
        gVar.a(50, 33, this.f112329f, android.support.v4.media.c.a(new StringBuilder("Lnet/minidev/asm/BeansAccess<L"), this.f112330g, ";>;"), f112323j, null);
        s sVarG = gVar.g(1, "<init>", "()V", null, null);
        sVarG.F(25, 0);
        sVarG.w(w.f117726r3, f112323j, "<init>", "()V", false);
        sVarG.j(w.f117696l3);
        sVarG.u(1, 1);
        s sVarG2 = gVar.g(1, "set", "(Ljava/lang/Object;ILjava/lang/Object;)V", null, null);
        b[] bVarArr = this.f112325b;
        if (bVarArr.length != 0) {
            if (bVarArr.length > 14) {
                sVarG2.F(21, 2);
                r[] rVarArrI = a.i(this.f112325b.length);
                r rVar = new r();
                sVarG2.A(0, rVarArrI.length - 1, rVar, rVarArrI);
                b[] bVarArr2 = this.f112325b;
                int length = bVarArr2.length;
                int i14 = 0;
                int i15 = 0;
                while (i14 < length) {
                    b bVar = bVarArr2[i14];
                    int i16 = i15 + 1;
                    sVarG2.o(rVarArrI[i15]);
                    if (bVar.i()) {
                        f(sVarG2, bVar);
                    } else {
                        sVarG2.j(w.f117696l3);
                    }
                    i14++;
                    i15 = i16;
                }
                sVarG2.o(rVar);
            } else {
                r[] rVarArrI2 = a.i(bVarArr.length);
                int i17 = 0;
                for (b bVar2 : this.f112325b) {
                    e(sVarG2, 2, i17, rVarArrI2[i17]);
                    f(sVarG2, bVar2);
                    sVarG2.o(rVarArrI2[i17]);
                    sVarG2.h(3, 0, null, 0, null);
                    i17++;
                }
            }
        }
        Class<? extends Exception> cls = this.f112332i;
        if (cls != null) {
            g(sVarG2, cls);
        } else {
            sVarG2.j(w.f117696l3);
        }
        sVarG2.u(0, 0);
        s sVarG3 = gVar.g(1, "get", "(Ljava/lang/Object;I)Ljava/lang/Object;", null, null);
        b[] bVarArr3 = this.f112325b;
        int i18 = 192;
        if (bVarArr3.length == 0) {
            sVarG3.h(3, 0, null, 0, null);
        } else if (bVarArr3.length > 14) {
            sVarG3.F(21, 2);
            r[] rVarArrI3 = a.i(this.f112325b.length);
            r rVar2 = new r();
            sVarG3.A(0, rVarArrI3.length - 1, rVar2, rVarArrI3);
            b[] bVarArr4 = this.f112325b;
            int length2 = bVarArr4.length;
            int i19 = 0;
            int i20 = 0;
            while (i19 < length2) {
                b bVar3 = bVarArr4[i19];
                int i21 = i20 + 1;
                sVarG3.o(rVarArrI3[i20]);
                int i22 = i19;
                sVarG3.h(3, 0, null, 0, null);
                if (bVar3.g()) {
                    sVarG3.F(25, i13);
                    sVarG3.E(i18, this.f112330g);
                    b0 b0VarB = b0.B(bVar3.d());
                    if (bVar3.f() || (method2 = bVar3.f112314c) == null) {
                        b0Var = b0VarB;
                        sVarG3.g(w.f117711o3, this.f112330g, bVar3.c(), b0Var.j());
                    } else {
                        String strP = b0.p(method2);
                        b0Var = b0VarB;
                        sVarG3.w(w.f117721q3, this.f112330g, bVar3.f112314c.getName(), strP, false);
                    }
                    a.b(sVarG3, b0Var);
                    sVarG3.j(176);
                } else {
                    sVarG3.j(i13);
                    sVarG3.j(176);
                }
                i19 = i22 + 1;
                i20 = i21;
                i18 = 192;
                i13 = 1;
            }
            sVarG3.o(rVar2);
            sVarG3.h(3, 0, null, 0, null);
        } else {
            r[] rVarArrI4 = a.i(bVarArr3.length);
            int i23 = 0;
            for (b bVar4 : this.f112325b) {
                e(sVarG3, 2, i23, rVarArrI4[i23]);
                sVarG3.F(25, 1);
                sVarG3.E(192, this.f112330g);
                b0 b0VarB2 = b0.B(bVar4.d());
                if (bVar4.f() || (method = bVar4.f112314c) == null) {
                    sVarG3.g(w.f117711o3, this.f112330g, bVar4.c(), b0VarB2.j());
                } else {
                    sVarG3.w(w.f117721q3, this.f112330g, bVar4.f112314c.getName(), b0.p(method), false);
                }
                a.b(sVarG3, b0VarB2);
                sVarG3.j(176);
                sVarG3.o(rVarArrI4[i23]);
                sVarG3.h(3, 0, null, 0, null);
                i23++;
            }
        }
        Class<? extends Exception> cls2 = this.f112332i;
        if (cls2 != null) {
            g(sVarG3, cls2);
        } else {
            sVarG3.j(1);
            sVarG3.j(176);
        }
        sVarG3.u(0, 0);
        int i24 = 153;
        if (z10) {
            i10 = 180;
            i11 = 176;
            i12 = 192;
        } else {
            i10 = 180;
            i11 = 176;
            i12 = 192;
            s sVarG4 = gVar.g(1, "set", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)V", null, null);
            r[] rVarArrI5 = a.i(this.f112325b.length);
            int i25 = 0;
            for (b bVar5 : this.f112325b) {
                sVarG4.F(25, 2);
                sVarG4.p(bVar5.f112318g);
                sVarG4.w(w.f117721q3, "java/lang/String", "equals", "(Ljava/lang/Object;)Z", false);
                sVarG4.n(153, rVarArrI5[i25]);
                f(sVarG4, bVar5);
                sVarG4.o(rVarArrI5[i25]);
                sVarG4.h(3, 0, null, 0, null);
                i25++;
            }
            Class<? extends Exception> cls3 = this.f112332i;
            if (cls3 != null) {
                h(sVarG4, cls3);
            } else {
                sVarG4.j(w.f117696l3);
            }
            sVarG4.u(0, 0);
        }
        if (!z10) {
            s sVarG5 = gVar.g(1, "get", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", null, null);
            r[] rVarArrI6 = a.i(this.f112325b.length);
            b[] bVarArr5 = this.f112325b;
            int length3 = bVarArr5.length;
            int i26 = 0;
            int i27 = 0;
            while (i26 < length3) {
                b bVar6 = bVarArr5[i26];
                sVarG5.F(25, 2);
                sVarG5.p(bVar6.f112318g);
                sVarG5.w(w.f117721q3, "java/lang/String", "equals", "(Ljava/lang/Object;)Z", false);
                sVarG5.n(i24, rVarArrI6[i27]);
                sVarG5.F(25, 1);
                sVarG5.E(i12, this.f112330g);
                b0 b0VarB3 = b0.B(bVar6.d());
                if (bVar6.f() || (method3 = bVar6.f112314c) == null) {
                    b0Var2 = b0VarB3;
                    sVarG5.g(i10, this.f112330g, bVar6.c(), b0Var2.j());
                } else {
                    String strP2 = b0.p(method3);
                    b0Var2 = b0VarB3;
                    sVarG5.w(w.f117721q3, this.f112330g, bVar6.f112314c.getName(), strP2, false);
                }
                a.b(sVarG5, b0Var2);
                sVarG5.j(i11);
                sVarG5.o(rVarArrI6[i27]);
                sVarG5.h(3, 0, null, 0, null);
                i27++;
                i26++;
                i24 = 153;
            }
            Class<? extends Exception> cls4 = this.f112332i;
            if (cls4 != null) {
                h(sVarG5, cls4);
            } else {
                sVarG5.j(1);
                sVarG5.j(i11);
            }
            sVarG5.u(0, 0);
        }
        s sVarG6 = gVar.g(1, "newInstance", "()Ljava/lang/Object;", null, null);
        sVarG6.E(w.f117746v3, this.f112330g);
        sVarG6.j(89);
        sVarG6.w(w.f117726r3, this.f112330g, "<init>", "()V", false);
        sVarG6.j(i11);
        sVarG6.u(2, 1);
        return this.f112326c.a(this.f112328e, gVar.H());
    }
}