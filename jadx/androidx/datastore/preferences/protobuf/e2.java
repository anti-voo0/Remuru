package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.b2;
import java.util.Map;

/* JADX INFO: compiled from: MapFieldSchemaLite.java */
/* JADX INFO: loaded from: classes2.dex */
class e2 implements d2 {
    e2() {
    }

    private static <K, V> int i(int i10, Object obj, Object obj2) {
        c2 c2Var = (c2) obj;
        b2 b2Var = (b2) obj2;
        int iA = 0;
        if (c2Var.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : c2Var.entrySet()) {
            iA += b2Var.a(i10, entry.getKey(), entry.getValue());
        }
        return iA;
    }

    private static <K, V> c2<K, V> j(Object obj, Object obj2) {
        c2<K, V> c2VarN = (c2) obj;
        c2 c2Var = (c2) obj2;
        if (!c2Var.isEmpty()) {
            if (!c2VarN.k()) {
                c2VarN = c2VarN.n();
            }
            c2VarN.m(c2Var);
        }
        return c2VarN;
    }

    @Override // androidx.datastore.preferences.protobuf.d2
    public Object a(Object obj, Object obj2) {
        return j(obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.d2
    public b2.b<?, ?> b(Object obj) {
        return ((b2) obj).d();
    }

    @Override // androidx.datastore.preferences.protobuf.d2
    public Object c(Object obj) {
        ((c2) obj).l();
        return obj;
    }

    @Override // androidx.datastore.preferences.protobuf.d2
    public int d(int i10, Object obj, Object obj2) {
        return i(i10, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.d2
    public Map<?, ?> e(Object obj) {
        return (c2) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.d2
    public Object f(Object obj) {
        return c2.g().n();
    }

    @Override // androidx.datastore.preferences.protobuf.d2
    public Map<?, ?> g(Object obj) {
        return (c2) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.d2
    public boolean h(Object obj) {
        return !((c2) obj).k();
    }
}