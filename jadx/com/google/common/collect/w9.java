package com.google.common.collect;

import com.google.common.collect.p8;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Serialization.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
@com.google.common.annotations.d
final class w9 {

    /* JADX INFO: compiled from: Serialization.java */
    static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Field f83474a;

        void a(T instance, int value) {
            try {
                this.f83474a.set(instance, Integer.valueOf(value));
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        }

        void b(T instance, Object value) {
            try {
                this.f83474a.set(instance, value);
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        }

        private b(Field field) {
            this.f83474a = field;
            field.setAccessible(true);
        }
    }

    private w9() {
    }

    static <T> b<T> a(Class<T> clazz, String fieldName) {
        try {
            return new b<>(clazz.getDeclaredField(fieldName));
        } catch (NoSuchFieldException e10) {
            throw new AssertionError(e10);
        }
    }

    static <K, V> void b(Map<K, V> map, ObjectInputStream stream) throws IOException, ClassNotFoundException {
        c(map, stream, stream.readInt());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <K, V> void c(Map<K, V> map, ObjectInputStream stream, int size) throws IOException, ClassNotFoundException {
        for (int i10 = 0; i10 < size; i10++) {
            map.put(stream.readObject(), stream.readObject());
        }
    }

    static <K, V> void d(j8<K, V> multimap, ObjectInputStream stream) throws IOException, ClassNotFoundException {
        e(multimap, stream, stream.readInt());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <K, V> void e(j8<K, V> multimap, ObjectInputStream stream, int distinctKeys) throws IOException, ClassNotFoundException {
        for (int i10 = 0; i10 < distinctKeys; i10++) {
            Collection collectionV = multimap.v(stream.readObject());
            int i11 = stream.readInt();
            for (int i12 = 0; i12 < i11; i12++) {
                collectionV.add(stream.readObject());
            }
        }
    }

    static <E> void f(p8<E> multiset, ObjectInputStream stream) throws IOException, ClassNotFoundException {
        g(multiset, stream, stream.readInt());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <E> void g(p8<E> multiset, ObjectInputStream stream, int distinctElements) throws IOException, ClassNotFoundException {
        for (int i10 = 0; i10 < distinctElements; i10++) {
            multiset.F1(stream.readObject(), stream.readInt());
        }
    }

    static int h(ObjectInputStream stream) throws IOException {
        return stream.readInt();
    }

    static <K, V> void i(Map<K, V> map, ObjectOutputStream stream) throws IOException {
        stream.writeInt(map.size());
        for (Map.Entry<K, V> entry : map.entrySet()) {
            stream.writeObject(entry.getKey());
            stream.writeObject(entry.getValue());
        }
    }

    static <K, V> void j(j8<K, V> multimap, ObjectOutputStream stream) throws IOException {
        stream.writeInt(multimap.e().size());
        for (Map.Entry<K, Collection<V>> entry : multimap.e().entrySet()) {
            stream.writeObject(entry.getKey());
            stream.writeInt(entry.getValue().size());
            Iterator<V> it = entry.getValue().iterator();
            while (it.hasNext()) {
                stream.writeObject(it.next());
            }
        }
    }

    static <E> void k(p8<E> multiset, ObjectOutputStream stream) throws IOException {
        stream.writeInt(multiset.entrySet().size());
        for (p8.a<E> aVar : multiset.entrySet()) {
            stream.writeObject(aVar.a());
            stream.writeInt(aVar.getCount());
        }
    }
}