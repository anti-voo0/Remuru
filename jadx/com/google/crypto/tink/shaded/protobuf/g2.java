package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: ManifestSchemaFactory.java */
/* JADX INFO: loaded from: classes5.dex */
@y
final class g2 implements p3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final n2 f86833b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n2 f86834a;

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    class a implements n2 {
        a() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n2
        public m2 a(Class<?> clazz) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n2
        public boolean b(Class<?> clazz) {
            return false;
        }
    }

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86835a;

        static {
            int[] iArr = new int[h3.values().length];
            f86835a = iArr;
            try {
                iArr[h3.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    private static class c implements n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private n2[] f86836a;

        c(n2... factories) {
            this.f86836a = factories;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n2
        public m2 a(Class<?> clazz) {
            for (n2 n2Var : this.f86836a) {
                if (n2Var.b(clazz)) {
                    return n2Var.a(clazz);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: ".concat(clazz.getName()));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n2
        public boolean b(Class<?> clazz) {
            for (n2 n2Var : this.f86836a) {
                if (n2Var.b(clazz)) {
                    return true;
                }
            }
            return false;
        }
    }

    public g2() {
        this(c());
    }

    private static boolean b(m2 messageInfo) {
        return b.f86835a[messageInfo.i().ordinal()] != 1;
    }

    private static n2 c() {
        return new c(j1.c(), d());
    }

    private static n2 d() {
        if (i3.f86854d) {
            return f86833b;
        }
        try {
            return (n2) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f86833b;
        }
    }

    private static <T> o3<T> e(Class<T> messageType, m2 messageInfo) {
        if (f(messageType)) {
            return r2.S(messageType, messageInfo, a3.b(), c2.b(), q3.R(), b(messageInfo) ? x0.b() : null, l2.b());
        }
        y2 y2VarA = a3.a();
        v0<?> v0VarA = null;
        a2 a2VarA = c2.a();
        n4<?, ?> n4VarQ = q3.Q();
        if (b(messageInfo)) {
            v0VarA = x0.a();
        }
        return r2.S(messageType, messageInfo, y2VarA, a2VarA, n4VarQ, v0VarA, l2.a());
    }

    private static boolean f(Class<?> messageType) {
        return i3.f86854d || k1.class.isAssignableFrom(messageType);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p3
    public <T> o3<T> a(Class<T> messageType) {
        q3.K(messageType);
        m2 m2VarA = this.f86834a.a(messageType);
        return m2VarA.a() ? f(messageType) ? s2.k(q3.R(), x0.b(), m2VarA.b()) : s2.k(q3.Q(), x0.a(), m2VarA.b()) : e(messageType, m2VarA);
    }

    private g2(n2 messageInfoFactory) {
        r1.e(messageInfoFactory, "messageInfoFactory");
        this.f86834a = messageInfoFactory;
    }
}