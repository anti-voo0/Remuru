package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: ManifestSchemaFactory.java */
/* JADX INFO: loaded from: classes2.dex */
final class a2 implements o3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final h2 f44799b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h2 f44800a;

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    static class a implements h2 {
        a() {
        }

        @Override // androidx.datastore.preferences.protobuf.h2
        public g2 a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // androidx.datastore.preferences.protobuf.h2
        public boolean b(Class<?> cls) {
            return false;
        }
    }

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    private static class b implements h2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private h2[] f44801a;

        b(h2... h2VarArr) {
            this.f44801a = h2VarArr;
        }

        @Override // androidx.datastore.preferences.protobuf.h2
        public g2 a(Class<?> cls) {
            for (h2 h2Var : this.f44801a) {
                if (h2Var.b(cls)) {
                    return h2Var.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
        }

        @Override // androidx.datastore.preferences.protobuf.h2
        public boolean b(Class<?> cls) {
            for (h2 h2Var : this.f44801a) {
                if (h2Var.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public a2() {
        this(b());
    }

    private static h2 b() {
        return new b(h1.c(), c());
    }

    private static h2 c() {
        try {
            return (h2) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f44799b;
        }
    }

    private static boolean d(g2 g2Var) {
        return g2Var.i() == f3.PROTO2;
    }

    private static <T> n3<T> e(Class<T> cls, g2 g2Var) {
        return i1.class.isAssignableFrom(cls) ? d(g2Var) ? o2.Q(cls, g2Var, x2.b(), w1.b(), p3.S(), v0.b(), f2.b()) : o2.Q(cls, g2Var, x2.b(), w1.b(), p3.S(), null, f2.b()) : d(g2Var) ? o2.Q(cls, g2Var, x2.a(), w1.a(), p3.K(), v0.a(), f2.a()) : o2.Q(cls, g2Var, x2.a(), w1.a(), p3.L(), null, f2.a());
    }

    @Override // androidx.datastore.preferences.protobuf.o3
    public <T> n3<T> a(Class<T> cls) {
        p3.M(cls);
        g2 g2VarA = this.f44800a.a(cls);
        return g2VarA.a() ? i1.class.isAssignableFrom(cls) ? p2.k(p3.S(), v0.b(), g2VarA.b()) : p2.k(p3.K(), v0.a(), g2VarA.b()) : e(cls, g2VarA);
    }

    private a2(h2 h2Var) {
        p1.e(h2Var, "messageInfoFactory");
        this.f44800a = h2Var;
    }
}