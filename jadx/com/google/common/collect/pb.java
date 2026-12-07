package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: UsingToStringOrdering.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(serializable = true)
final class pb extends z8<Object> implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final pb f83163c = new pb();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f83164d = 0;

    private pb() {
    }

    private Object o0() {
        return f83163c;
    }

    @Override // com.google.common.collect.z8, java.util.Comparator
    public int compare(Object left, Object right) {
        return left.toString().compareTo(right.toString());
    }

    public String toString() {
        return "Ordering.usingToString()";
    }
}