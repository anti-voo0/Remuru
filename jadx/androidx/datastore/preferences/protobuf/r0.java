package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: ExtensionRegistryFactory.java */
/* JADX INFO: loaded from: classes2.dex */
final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f45102a = "androidx.datastore.preferences.protobuf.ExtensionRegistry";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Class<?> f45103b = e();

    r0() {
    }

    public static s0 a() {
        if (f45103b != null) {
            try {
                return c("newInstance");
            } catch (Exception unused) {
            }
        }
        return new s0();
    }

    public static s0 b() {
        if (f45103b != null) {
            try {
                return c("getEmptyRegistry");
            } catch (Exception unused) {
            }
        }
        return s0.f45119g;
    }

    private static final s0 c(String str) throws Exception {
        return (s0) f45103b.getDeclaredMethod(str, null).invoke(null, null);
    }

    static boolean d(s0 s0Var) {
        Class<?> cls = f45103b;
        return cls != null && cls.isAssignableFrom(s0Var.getClass());
    }

    static Class<?> e() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}