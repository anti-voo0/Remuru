package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: NewInstanceSchemas.java */
/* JADX INFO: loaded from: classes2.dex */
final class x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final v2 f45231a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final v2 f45232b = new w2();

    x2() {
    }

    static v2 a() {
        return f45231a;
    }

    static v2 b() {
        return f45232b;
    }

    private static v2 c() {
        try {
            return (v2) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}