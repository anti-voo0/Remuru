package androidx.arch.core.internal;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.arch.core.internal.b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: FastSafeIterableMap.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public class a<K, V> extends b<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<K, b.c<K, V>> f3119e = new HashMap<>();

    @Override // androidx.arch.core.internal.b
    @q0
    protected b.c<K, V> c(K k10) {
        return this.f3119e.get(k10);
    }

    public boolean contains(K k10) {
        return this.f3119e.containsKey(k10);
    }

    @Override // androidx.arch.core.internal.b
    public V j(@o0 K k10, @o0 V v10) {
        b.c<K, V> cVarC = c(k10);
        if (cVarC != null) {
            return cVarC.f3125b;
        }
        this.f3119e.put(k10, i(k10, v10));
        return null;
    }

    @Override // androidx.arch.core.internal.b
    public V l(@o0 K k10) {
        V v10 = (V) super.l(k10);
        this.f3119e.remove(k10);
        return v10;
    }

    @q0
    public Map.Entry<K, V> m(K k10) {
        if (contains(k10)) {
            return this.f3119e.get(k10).f3127d;
        }
        return null;
    }
}