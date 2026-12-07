package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: ExtensionSchemas.java */
/* JADX INFO: loaded from: classes2.dex */
final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final t0<?> f45169a = new u0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final t0<?> f45170b = c();

    v0() {
    }

    static t0<?> a() {
        t0<?> t0Var = f45170b;
        if (t0Var != null) {
            return t0Var;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static t0<?> b() {
        return f45169a;
    }

    private static t0<?> c() {
        try {
            return (t0) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}