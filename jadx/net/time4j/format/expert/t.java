package net.time4j.format.expert;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: NonAmbivalentMap.java */
/* JADX INFO: loaded from: classes7.dex */
class t extends HashMap<net.time4j.engine.q<?>, Object> {
    private static final long serialVersionUID = 1245025551222311435L;

    t(Map<? extends net.time4j.engine.q<?>, ?> map) {
        super(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Object put(net.time4j.engine.q<?> qVar, Object obj) {
        Object objPut = super.put(qVar, obj);
        if (qVar == null || objPut == null || objPut.equals(obj)) {
            return objPut;
        }
        throw new a(qVar);
    }
}