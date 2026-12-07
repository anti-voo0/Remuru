package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: LazyField.java */
/* JADX INFO: loaded from: classes5.dex */
public class w1 extends x1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o2 f87167e;

    /* JADX INFO: compiled from: LazyField.java */
    static class b<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map.Entry<K, w1> f87168a;

        public w1 a() {
            return this.f87168a.getValue();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f87168a.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            w1 value = this.f87168a.getValue();
            if (value == null) {
                return null;
            }
            return value.p();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object value) {
            if (value instanceof o2) {
                return this.f87168a.getValue().m((o2) value);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        private b(Map.Entry<K, w1> entry) {
            this.f87168a = entry;
        }
    }

    /* JADX INFO: compiled from: LazyField.java */
    static class c<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterator<Map.Entry<K, Object>> f87169a;

        public c(Iterator<Map.Entry<K, Object>> iterator) {
            this.f87169a = iterator;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.f87169a.next();
            return next.getValue() instanceof w1 ? new b(next) : next;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f87169a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f87169a.remove();
        }
    }

    public w1(o2 defaultInstance, u0 extensionRegistry, u bytes) {
        super(extensionRegistry, bytes);
        this.f87167e = defaultInstance;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.x1
    public boolean c() {
        return super.c() || this.f87195c == this.f87167e;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.x1
    public boolean equals(Object obj) {
        return p().equals(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.x1
    public int hashCode() {
        return p().hashCode();
    }

    public o2 p() {
        return g(this.f87167e);
    }

    public String toString() {
        return p().toString();
    }
}