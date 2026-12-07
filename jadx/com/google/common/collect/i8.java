package com.google.common.collect;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collector;
import kotlin.text.Typography;

/* JADX INFO: compiled from: MoreCollectors.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@c6
@com.google.common.annotations.b
public final class i8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Collector<Object, ?, Optional<Object>> f82685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f82686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Collector<Object, ?, Object> f82687c;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MoreCollectors.java */
    static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final int f82688c = 4;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.a
        Object f82689a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List<Object> f82690b = Collections.EMPTY_LIST;

        a() {
        }

        void a(Object o10) {
            o10.getClass();
            if (this.f82689a == null) {
                this.f82689a = o10;
                return;
            }
            if (this.f82690b.isEmpty()) {
                ArrayList arrayList = new ArrayList(4);
                this.f82690b = arrayList;
                arrayList.add(o10);
            } else if (this.f82690b.size() < 4) {
                this.f82690b.add(o10);
            } else {
                e(true);
                throw null;
            }
        }

        a b(a other) {
            if (this.f82689a == null) {
                return other;
            }
            if (other.f82689a != null) {
                if (this.f82690b.isEmpty()) {
                    this.f82690b = new ArrayList();
                }
                this.f82690b.add(other.f82689a);
                this.f82690b.addAll(other.f82690b);
                if (this.f82690b.size() > 4) {
                    List<Object> list = this.f82690b;
                    list.subList(4, list.size()).clear();
                    e(true);
                    throw null;
                }
            }
            return this;
        }

        Object c() {
            if (this.f82689a == null) {
                throw new NoSuchElementException();
            }
            if (this.f82690b.isEmpty()) {
                return this.f82689a;
            }
            e(false);
            throw null;
        }

        @c6
        Optional<Object> d() {
            if (this.f82690b.isEmpty()) {
                return Optional.ofNullable(this.f82689a);
            }
            e(false);
            throw null;
        }

        IllegalArgumentException e(boolean overflow) {
            StringBuilder sb2 = new StringBuilder("expected one element but was: <");
            sb2.append(this.f82689a);
            for (Object obj : this.f82690b) {
                sb2.append(", ");
                sb2.append(obj);
            }
            if (overflow) {
                sb2.append(", ...");
            }
            sb2.append(Typography.f108791f);
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    static {
        c8 c8Var = new c8();
        d8 d8Var = new d8();
        e8 e8Var = new e8();
        f8 f8Var = new f8();
        Collector.Characteristics characteristics = Collector.Characteristics.UNORDERED;
        f82685a = Collector.of(c8Var, d8Var, e8Var, f8Var, characteristics);
        f82686b = new Object();
        f82687c = Collector.of(new c8(), new g8(), new e8(), new h8(), characteristics);
    }

    private i8() {
    }

    public static /* synthetic */ void a(a aVar, Object obj) {
        if (obj == null) {
            obj = f82686b;
        }
        aVar.a(obj);
    }

    public static /* synthetic */ Object b(a aVar) {
        Object objC = aVar.c();
        if (objC == f82686b) {
            return null;
        }
        return objC;
    }

    public static <T> Collector<T, ?, T> c() {
        return (Collector<T, ?, T>) f82687c;
    }

    public static <T> Collector<T, ?, Optional<T>> d() {
        return (Collector<T, ?, Optional<T>>) f82685a;
    }
}