package androidx.camera.core.impl;

import android.util.ArrayMap;
import androidx.camera.core.impl.w0;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: MutableOptionsBundle.java */
/* JADX INFO: loaded from: classes.dex */
public final class h2 extends m2 implements g2 {

    @androidx.annotation.o0
    private static final w0.c P = w0.c.OPTIONAL;

    private h2(TreeMap<w0.a<?>, Map<w0.c, Object>> treeMap) {
        super(treeMap);
    }

    @androidx.annotation.o0
    public static h2 s0() {
        return new h2(new TreeMap(m2.N));
    }

    @androidx.annotation.o0
    public static h2 t0(@androidx.annotation.o0 w0 w0Var) {
        TreeMap treeMap = new TreeMap(m2.N);
        for (w0.a<?> aVar : w0Var.i()) {
            Set<w0.c> setE = w0Var.e(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (w0.c cVar : setE) {
                arrayMap.put(cVar, w0Var.h(aVar, cVar));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new h2(treeMap);
    }

    @Override // androidx.camera.core.impl.g2
    public <ValueT> void U(@androidx.annotation.o0 w0.a<ValueT> aVar, @androidx.annotation.q0 ValueT valuet) {
        o(aVar, P, valuet);
    }

    @Override // androidx.camera.core.impl.g2
    @androidx.annotation.q0
    public <ValueT> ValueT c0(@androidx.annotation.o0 w0.a<ValueT> aVar) {
        return (ValueT) this.M.remove(aVar);
    }

    @Override // androidx.camera.core.impl.g2
    public <ValueT> void o(@androidx.annotation.o0 w0.a<ValueT> aVar, @androidx.annotation.o0 w0.c cVar, @androidx.annotation.q0 ValueT valuet) {
        Map<w0.c, Object> map = this.M.get(aVar);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            this.M.put(aVar, arrayMap);
            arrayMap.put(cVar, valuet);
            return;
        }
        w0.c cVar2 = (w0.c) Collections.min(map.keySet());
        if (Objects.equals(map.get(cVar2), valuet) || !w0.e0(cVar2, cVar)) {
            map.put(cVar, valuet);
            return;
        }
        throw new IllegalArgumentException("Option values conflicts: " + aVar.c() + ", existing value (" + cVar2 + ")=" + map.get(cVar2) + ", conflicting (" + cVar + ")=" + valuet);
    }
}