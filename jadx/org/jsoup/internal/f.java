package org.jsoup.internal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/* JADX INFO: compiled from: Functions.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Function f116829a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Function f116830b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Function f116831c = new d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Function f116832d = new e();

    private f() {
    }

    public static /* synthetic */ Object a(Object obj) {
        return new ArrayList();
    }

    public static /* synthetic */ Object b(Object obj) {
        return new IdentityHashMap();
    }

    public static /* synthetic */ Object c(Object obj) {
        return new HashSet();
    }

    public static /* synthetic */ Object d(Object obj) {
        return new HashMap();
    }

    public static <T, K, V> Function<T, IdentityHashMap<K, V>> e() {
        return f116832d;
    }

    public static <T, U> Function<T, List<U>> f() {
        return f116829a;
    }

    public static <T, K, V> Function<T, Map<K, V>> g() {
        return f116831c;
    }

    public static <T, U> Function<T, Set<U>> h() {
        return f116830b;
    }
}