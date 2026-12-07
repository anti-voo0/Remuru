package com.qiniu.android.utils;

import java.util.Arrays;
import java.util.Vector;

/* JADX INFO: compiled from: ListVector.java */
/* JADX INFO: loaded from: classes5.dex */
public class p<E> extends Vector<E> {

    /* JADX INFO: compiled from: ListVector.java */
    public interface a<T> {
        boolean a(T t10);
    }

    public p() {
    }

    public synchronized void b(a<? super E> aVar) {
        if (aVar == null) {
            return;
        }
        Object[] objArr = ((Vector) this).elementData;
        int i10 = ((Vector) this).elementCount;
        for (int i11 = 0; i11 < i10; i11++) {
            if (aVar.a(objArr[i11])) {
                break;
            }
        }
    }

    @Override // java.util.Vector, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public synchronized p<E> subList(int i10, int i11) {
        p<E> pVar;
        try {
            pVar = new p<>();
            if (((Vector) this).elementData.getClass() != Object[].class) {
                Object[] objArrCopyOf = Arrays.copyOf(((Vector) this).elementData, ((Vector) this).elementCount, Object[].class);
                ((Vector) pVar).elementData = objArrCopyOf;
                ((Vector) pVar).elementCount = objArrCopyOf.length;
            } else {
                ((Vector) pVar).elementData = Arrays.copyOf(((Vector) this).elementData, ((Vector) this).elementCount);
                ((Vector) pVar).elementCount = ((Vector) this).elementCount;
            }
        } catch (Throwable th) {
            throw th;
        }
        return pVar;
    }

    public p(int i10, int i11) {
        super(i10, i11);
    }
}