package net.time4j.format.expert;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.time4j.engine.ChronoException;

/* JADX INFO: compiled from: ParsedValue.java */
/* JADX INFO: loaded from: classes7.dex */
class y extends x<y> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<net.time4j.engine.q<?>, Object> f113805b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f113804a = null;

    y() {
    }

    @Override // net.time4j.engine.r
    public Set<net.time4j.engine.q<?>> B() {
        Map<net.time4j.engine.q<?>, Object> map = this.f113805b;
        return map == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(map.keySet());
    }

    @Override // net.time4j.format.expert.x
    <E> E L() {
        return (E) this.f113804a;
    }

    @Override // net.time4j.format.expert.x
    void M(net.time4j.engine.q<?> qVar, int i10) {
        qVar.getClass();
        Map map = this.f113805b;
        if (map == null) {
            map = new HashMap();
            this.f113805b = map;
        }
        map.put(qVar, Integer.valueOf(i10));
    }

    @Override // net.time4j.format.expert.x
    void N(net.time4j.engine.q<?> qVar, Object obj) {
        qVar.getClass();
        if (obj != null) {
            Map map = this.f113805b;
            if (map == null) {
                map = new HashMap();
                this.f113805b = map;
            }
            map.put(qVar, obj);
            return;
        }
        Map<net.time4j.engine.q<?>, Object> map2 = this.f113805b;
        if (map2 != null) {
            map2.remove(qVar);
            if (this.f113805b.isEmpty()) {
                this.f113805b = null;
            }
        }
    }

    @Override // net.time4j.format.expert.x
    void O(Object obj) {
        this.f113804a = obj;
    }

    @Override // net.time4j.engine.r, net.time4j.engine.p
    public boolean o(net.time4j.engine.q<?> qVar) {
        Map<net.time4j.engine.q<?>, Object> map;
        if (qVar == null || (map = this.f113805b) == null) {
            return false;
        }
        return map.containsKey(qVar);
    }

    @Override // net.time4j.engine.r, net.time4j.engine.p
    public int s(net.time4j.engine.q<Integer> qVar) {
        qVar.getClass();
        Map<net.time4j.engine.q<?>, Object> map = this.f113805b;
        if (map == null || !map.containsKey(qVar)) {
            return Integer.MIN_VALUE;
        }
        return ((Integer) qVar.getType().cast(map.get(qVar))).intValue();
    }

    @Override // net.time4j.engine.r, net.time4j.engine.p
    public <V> V v(net.time4j.engine.q<V> qVar) {
        qVar.getClass();
        Map<net.time4j.engine.q<?>, Object> map = this.f113805b;
        if (map == null || !map.containsKey(qVar)) {
            throw new ChronoException(net.time4j.g0.a(qVar, new StringBuilder("No value found for: ")));
        }
        return (V) qVar.getType().cast(map.get(qVar));
    }
}