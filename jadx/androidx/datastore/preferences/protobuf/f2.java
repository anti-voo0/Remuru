package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: MapFieldSchemas.java */
/* JADX INFO: loaded from: classes2.dex */
final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d2 f44858a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d2 f44859b = new e2();

    f2() {
    }

    static d2 a() {
        return f44858a;
    }

    static d2 b() {
        return f44859b;
    }

    private static d2 c() {
        try {
            return (d2) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}