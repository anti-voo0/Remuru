package com.hivemq.client.internal.shaded.org.jctools.queues;

import com.hivemq.client.internal.shaded.org.jctools.util.UnsafeRefArrayAccess;

/* JADX INFO: loaded from: classes5.dex */
final class LinkedArrayQueueUtil {
    private LinkedArrayQueueUtil() {
    }

    static int length(Object[] objArr) {
        return objArr.length;
    }

    static long modifiedCalcElementOffset(long j10, long j11) {
        return UnsafeRefArrayAccess.REF_ARRAY_BASE + ((j10 & j11) << (UnsafeRefArrayAccess.REF_ELEMENT_SHIFT - 1));
    }

    static long nextArrayOffset(Object[] objArr) {
        return UnsafeRefArrayAccess.REF_ARRAY_BASE + (((long) (length(objArr) - 1)) << UnsafeRefArrayAccess.REF_ELEMENT_SHIFT);
    }
}