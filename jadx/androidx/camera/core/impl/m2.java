package androidx.camera.core.impl;

import android.util.ArrayMap;
import androidx.camera.core.impl.w0;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: OptionsBundle.java */
/* JADX INFO: loaded from: classes.dex */
public class m2 implements w0 {
    protected static final Comparator<w0.a<?>> N;
    private static final m2 O;
    protected final TreeMap<w0.a<?>, Map<w0.c, Object>> M;

    static {
        l2 l2Var = new l2();
        N = l2Var;
        O = new m2(new TreeMap(l2Var));
    }

    m2(TreeMap<w0.a<?>, Map<w0.c, Object>> treeMap) {
        this.M = treeMap;
    }

    @androidx.annotation.o0
    public static m2 q0() {
        return O;
    }

    @androidx.annotation.o0
    public static m2 r0(@androidx.annotation.o0 w0 w0Var) {
        if (m2.class.equals(w0Var.getClass())) {
            return (m2) w0Var;
        }
        TreeMap treeMap = new TreeMap(N);
        for (w0.a<?> aVar : w0Var.i()) {
            Set<w0.c> setE = w0Var.e(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (w0.c cVar : setE) {
                arrayMap.put(cVar, w0Var.h(aVar, cVar));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new m2(treeMap);
    }

    @Override // androidx.camera.core.impl.w0
    @androidx.annotation.q0
    public <ValueT> ValueT c(@androidx.annotation.o0 w0.a<ValueT> aVar) {
        Map<w0.c, Object> map = this.M.get(aVar);
        if (map != null) {
            return (ValueT) map.get((w0.c) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }

    @Override // androidx.camera.core.impl.w0
    public void d(@androidx.annotation.o0 String str, @androidx.annotation.o0 w0.b bVar) {
        for (Map.Entry<w0.a<?>, Map<w0.c, Object>> entry : this.M.tailMap(w0.a.a(str, Void.class)).entrySet()) {
            if (!entry.getKey().c().startsWith(str)) {
                return;
            } else {
                bVar.a(entry.getKey());
            }
        }
    }

    @Override // androidx.camera.core.impl.w0
    @androidx.annotation.o0
    public Set<w0.c> e(@androidx.annotation.o0 w0.a<?> aVar) {
        Map<w0.c, Object> map = this.M.get(aVar);
        return map == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(map.keySet());
    }

    @Override // androidx.camera.core.impl.w0
    @androidx.annotation.q0
    public <ValueT> ValueT f(@androidx.annotation.o0 w0.a<ValueT> aVar, @androidx.annotation.q0 ValueT valuet) {
        try {
            return (ValueT) c(aVar);
        } catch (IllegalArgumentException unused) {
            return valuet;
        }
    }

    @Override // androidx.camera.core.impl.w0
    public boolean g(@androidx.annotation.o0 w0.a<?> aVar) {
        return this.M.containsKey(aVar);
    }

    @Override // androidx.camera.core.impl.w0
    @androidx.annotation.q0
    public <ValueT> ValueT h(@androidx.annotation.o0 w0.a<ValueT> aVar, @androidx.annotation.o0 w0.c cVar) {
        Map<w0.c, Object> map = this.M.get(aVar);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + aVar);
        }
        if (map.containsKey(cVar)) {
            return (ValueT) map.get(cVar);
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar + " with priority=" + cVar);
    }

    @Override // androidx.camera.core.impl.w0
    @androidx.annotation.o0
    public Set<w0.a<?>> i() {
        return Collections.unmodifiableSet(this.M.keySet());
    }

    @Override // androidx.camera.core.impl.w0
    @androidx.annotation.o0
    public w0.c j(@androidx.annotation.o0 w0.a<?> aVar) {
        Map<w0.c, Object> map = this.M.get(aVar);
        if (map != null) {
            return (w0.c) Collections.min(map.keySet());
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }
}