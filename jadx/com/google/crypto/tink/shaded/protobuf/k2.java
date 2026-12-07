package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.h2;
import java.util.Map;

/* JADX INFO: compiled from: MapFieldSchemaLite.java */
/* JADX INFO: loaded from: classes5.dex */
@y
final class k2 implements j2 {
    k2() {
    }

    private static <K, V> int i(int fieldNumber, Object mapField, Object defaultEntry) {
        i2 i2Var = (i2) mapField;
        h2 h2Var = (h2) defaultEntry;
        int iA = 0;
        if (i2Var.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : i2Var.entrySet()) {
            iA += h2Var.a(fieldNumber, entry.getKey(), entry.getValue());
        }
        return iA;
    }

    private static <K, V> i2<K, V> j(Object destMapField, Object srcMapField) {
        i2<K, V> i2VarN = (i2) destMapField;
        i2 i2Var = (i2) srcMapField;
        if (!i2Var.isEmpty()) {
            if (!i2VarN.k()) {
                i2VarN = i2VarN.n();
            }
            i2VarN.m(i2Var);
        }
        return i2VarN;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j2
    public Object a(Object destMapField, Object srcMapField) {
        return j(destMapField, srcMapField);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j2
    public h2.b<?, ?> b(Object mapDefaultEntry) {
        return ((h2) mapDefaultEntry).d();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j2
    public Object c(Object mapField) {
        ((i2) mapField).l();
        return mapField;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j2
    public int d(int fieldNumber, Object mapField, Object mapDefaultEntry) {
        return i(fieldNumber, mapField, mapDefaultEntry);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j2
    public Map<?, ?> e(Object mapField) {
        return (i2) mapField;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j2
    public Object f(Object unused) {
        return i2.g().n();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j2
    public Map<?, ?> g(Object mapField) {
        return (i2) mapField;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j2
    public boolean h(Object mapField) {
        return !((i2) mapField).k();
    }
}