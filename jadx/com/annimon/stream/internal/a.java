package com.annimon.stream.internal;

import java.lang.reflect.Array;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: compiled from: Compat.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f73154a = 2147483639;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f73155b = "Stream size exceeds max array size";

    static void a(long j10) {
        if (j10 >= f73154a) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
    }

    @SafeVarargs
    public static <E> E[] b(int i10, E... eArr) {
        try {
            return (E[]) Arrays.copyOf(eArr, i10);
        } catch (NoSuchMethodError unused) {
            return (E[]) c(eArr, i10);
        }
    }

    public static <E> E[] c(E[] eArr, int i10) {
        E[] eArr2 = (E[]) ((Object[]) Array.newInstance(eArr.getClass().getComponentType(), i10));
        System.arraycopy(eArr, 0, eArr2, 0, Math.min(i10, eArr.length));
        return eArr2;
    }

    public static <T> Queue<T> d() {
        try {
            return new ArrayDeque();
        } catch (NoClassDefFoundError unused) {
            return new LinkedList();
        }
    }
}