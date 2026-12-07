package io.reactivex.internal.util;

import java.util.List;

/* JADX INFO: compiled from: ListAddBiConsumer.java */
/* JADX INFO: loaded from: classes7.dex */
public enum o implements qb.c<List, Object, List> {
    INSTANCE;

    public static <T> qb.c<List<T>, T, List<T>> b() {
        return INSTANCE;
    }

    public List a(List list, Object obj) throws Exception {
        list.add(obj);
        return list;
    }

    @Override // qb.c
    public List apply(List list, Object obj) throws Exception {
        List list2 = list;
        list2.add(obj);
        return list2;
    }
}