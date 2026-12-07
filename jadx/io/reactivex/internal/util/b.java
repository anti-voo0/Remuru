package io.reactivex.internal.util;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ArrayListSupplier.java */
/* JADX INFO: loaded from: classes7.dex */
public enum b implements Callable<List<Object>>, qb.o<Object, List<Object>> {
    INSTANCE;

    public static <T> Callable<List<T>> b() {
        return INSTANCE;
    }

    public static <T, O> qb.o<O, List<T>> c() {
        return INSTANCE;
    }

    public List<Object> a(Object obj) throws Exception {
        return new ArrayList();
    }

    @Override // qb.o
    public List<Object> apply(Object obj) throws Exception {
        return new ArrayList();
    }

    @Override // java.util.concurrent.Callable
    public List<Object> call() throws Exception {
        return new ArrayList();
    }

    public List<Object> d() throws Exception {
        return new ArrayList();
    }
}