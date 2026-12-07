package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: GeneratedMessageInfoFactory.java */
/* JADX INFO: loaded from: classes2.dex */
class h1 implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final h1 f44864a = new h1();

    private h1() {
    }

    public static h1 c() {
        return f44864a;
    }

    @Override // androidx.datastore.preferences.protobuf.h2
    public g2 a(Class<?> cls) {
        if (!i1.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (g2) i1.P0(cls.asSubclass(i1.class)).g0();
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.h2
    public boolean b(Class<?> cls) {
        return i1.class.isAssignableFrom(cls);
    }
}