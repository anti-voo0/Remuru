package org.objectweb.asm;

/* JADX INFO: compiled from: AnnotationWriter.java */
/* JADX INFO: loaded from: classes7.dex */
final class b extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0 f117299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f117300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f117301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f117302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f117303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b f117304h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f117305i;

    b(a0 a0Var, boolean z10, d dVar, b bVar) {
        super(w.f117662f, null);
        this.f117299c = a0Var;
        this.f117300d = z10;
        this.f117301e = dVar;
        int i10 = dVar.f117345b;
        this.f117302f = i10 == 0 ? -1 : i10 - 2;
        this.f117304h = bVar;
        if (bVar != null) {
            bVar.f117305i = this;
        }
    }

    static int g(b bVar, b bVar2, b bVar3, b bVar4) {
        int iF = bVar != null ? bVar.f("RuntimeVisibleAnnotations") : 0;
        if (bVar2 != null) {
            iF += bVar2.f("RuntimeInvisibleAnnotations");
        }
        if (bVar3 != null) {
            iF += bVar3.f("RuntimeVisibleTypeAnnotations");
        }
        return bVar4 != null ? iF + bVar4.f("RuntimeInvisibleTypeAnnotations") : iF;
    }

    static int h(String str, b[] bVarArr, int i10) {
        int iF = (i10 * 2) + 7;
        for (int i11 = 0; i11 < i10; i11++) {
            iF += bVarArr[i11] == null ? 0 : r3.f(str) - 8;
        }
        return iF;
    }

    static b i(a0 a0Var, int i10, c0 c0Var, String str, b bVar) {
        d dVar = new d();
        d0.r(i10, dVar);
        c0.e(c0Var, dVar);
        dVar.k(a0Var.D(str));
        dVar.k(0);
        return new b(a0Var, true, dVar, bVar);
    }

    static b j(a0 a0Var, String str, b bVar) {
        d dVar = new d();
        dVar.k(a0Var.D(str));
        dVar.k(0);
        return new b(a0Var, true, dVar, bVar);
    }

    static void l(a0 a0Var, b bVar, b bVar2, b bVar3, b bVar4, d dVar) {
        if (bVar != null) {
            bVar.k(a0Var.D("RuntimeVisibleAnnotations"), dVar);
        }
        if (bVar2 != null) {
            bVar2.k(a0Var.D("RuntimeInvisibleAnnotations"), dVar);
        }
        if (bVar3 != null) {
            bVar3.k(a0Var.D("RuntimeVisibleTypeAnnotations"), dVar);
        }
        if (bVar4 != null) {
            bVar4.k(a0Var.D("RuntimeInvisibleTypeAnnotations"), dVar);
        }
    }

    static void m(int i10, b[] bVarArr, int i11, d dVar) {
        int iF = (i11 * 2) + 1;
        for (int i12 = 0; i12 < i11; i12++) {
            iF += bVarArr[i12] == null ? 0 : r4.f(null) - 8;
        }
        dVar.k(i10);
        dVar.i(iF);
        dVar.g(i11);
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = 0;
            b bVar = null;
            for (b bVar2 = bVarArr[i13]; bVar2 != null; bVar2 = bVar2.f117304h) {
                bVar2.d();
                i14++;
                bVar = bVar2;
            }
            dVar.k(i14);
            while (bVar != null) {
                d dVar2 = bVar.f117301e;
                dVar.h(dVar2.f117344a, 0, dVar2.f117345b);
                bVar = bVar.f117305i;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // org.objectweb.asm.a
    public void a(String str, Object obj) {
        this.f117303g++;
        if (this.f117300d) {
            this.f117301e.k(this.f117299c.D(str));
        }
        if (obj instanceof String) {
            this.f117301e.e(w.f117645b2, this.f117299c.D((String) obj));
            return;
        }
        if (obj instanceof Byte) {
            this.f117301e.e(66, this.f117299c.l(((Byte) obj).byteValue()).f117797a);
            return;
        }
        if (obj instanceof Boolean) {
            this.f117301e.e(90, this.f117299c.l(((Boolean) obj).booleanValue() ? 1 : 0).f117797a);
            return;
        }
        if (obj instanceof Character) {
            this.f117301e.e(67, this.f117299c.l(((Character) obj).charValue()).f117797a);
            return;
        }
        if (obj instanceof Short) {
            this.f117301e.e(83, this.f117299c.l(((Short) obj).shortValue()).f117797a);
            return;
        }
        if (obj instanceof b0) {
            this.f117301e.e(99, this.f117299c.D(((b0) obj).j()));
            return;
        }
        int i10 = 0;
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            this.f117301e.e(91, bArr.length);
            int length = bArr.length;
            while (i10 < length) {
                this.f117301e.e(66, this.f117299c.l(bArr[i10]).f117797a);
                i10++;
            }
            return;
        }
        if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            this.f117301e.e(91, zArr.length);
            int length2 = zArr.length;
            while (i10 < length2) {
                this.f117301e.e(90, this.f117299c.l(zArr[i10] ? 1 : 0).f117797a);
                i10++;
            }
            return;
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            this.f117301e.e(91, sArr.length);
            int length3 = sArr.length;
            while (i10 < length3) {
                this.f117301e.e(83, this.f117299c.l(sArr[i10]).f117797a);
                i10++;
            }
            return;
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            this.f117301e.e(91, cArr.length);
            int length4 = cArr.length;
            while (i10 < length4) {
                this.f117301e.e(67, this.f117299c.l(cArr[i10]).f117797a);
                i10++;
            }
            return;
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            this.f117301e.e(91, iArr.length);
            int length5 = iArr.length;
            while (i10 < length5) {
                this.f117301e.e(73, this.f117299c.l(iArr[i10]).f117797a);
                i10++;
            }
            return;
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            this.f117301e.e(91, jArr.length);
            int length6 = jArr.length;
            while (i10 < length6) {
                this.f117301e.e(74, this.f117299c.p(jArr[i10]).f117797a);
                i10++;
            }
            return;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            this.f117301e.e(91, fArr.length);
            int length7 = fArr.length;
            while (i10 < length7) {
                this.f117301e.e(70, this.f117299c.k(fArr[i10]).f117797a);
                i10++;
            }
            return;
        }
        if (!(obj instanceof double[])) {
            z zVarD = this.f117299c.d(obj);
            this.f117301e.e(".s.IFJDCS".charAt(zVarD.f117798b), zVarD.f117797a);
            return;
        }
        double[] dArr = (double[]) obj;
        this.f117301e.e(91, dArr.length);
        int length8 = dArr.length;
        while (i10 < length8) {
            this.f117301e.e(68, this.f117299c.f(dArr[i10]).f117797a);
            i10++;
        }
    }

    @Override // org.objectweb.asm.a
    public a b(String str, String str2) {
        this.f117303g++;
        if (this.f117300d) {
            this.f117301e.k(this.f117299c.D(str));
        }
        d dVar = this.f117301e;
        dVar.e(64, this.f117299c.D(str2));
        dVar.k(0);
        return new b(this.f117299c, true, this.f117301e, null);
    }

    @Override // org.objectweb.asm.a
    public a c(String str) {
        this.f117303g++;
        if (this.f117300d) {
            this.f117301e.k(this.f117299c.D(str));
        }
        this.f117301e.e(91, 0);
        return new b(this.f117299c, false, this.f117301e, null);
    }

    @Override // org.objectweb.asm.a
    public void d() {
        int i10 = this.f117302f;
        if (i10 != -1) {
            byte[] bArr = this.f117301e.f117344a;
            int i11 = this.f117303g;
            bArr[i10] = (byte) (i11 >>> 8);
            bArr[i10 + 1] = (byte) i11;
        }
    }

    @Override // org.objectweb.asm.a
    public void e(String str, String str2, String str3) {
        this.f117303g++;
        if (this.f117300d) {
            this.f117301e.k(this.f117299c.D(str));
        }
        d dVar = this.f117301e;
        dVar.e(101, this.f117299c.D(str2));
        dVar.k(this.f117299c.D(str3));
    }

    int f(String str) {
        if (str != null) {
            this.f117299c.D(str);
        }
        int i10 = 8;
        for (b bVar = this; bVar != null; bVar = bVar.f117304h) {
            i10 += bVar.f117301e.f117345b;
        }
        return i10;
    }

    void k(int i10, d dVar) {
        int i11 = 2;
        int i12 = 0;
        b bVar = null;
        for (b bVar2 = this; bVar2 != null; bVar2 = bVar2.f117304h) {
            bVar2.d();
            i11 += bVar2.f117301e.f117345b;
            i12++;
            bVar = bVar2;
        }
        dVar.k(i10);
        dVar.i(i11);
        dVar.k(i12);
        while (bVar != null) {
            d dVar2 = bVar.f117301e;
            dVar.h(dVar2.f117344a, 0, dVar2.f117345b);
            bVar = bVar.f117305i;
        }
    }
}