package com.hivemq.client.internal.shaded.org.jctools.queues;

import com.hivemq.client.internal.shaded.org.jctools.util.UnsafeRefArrayAccess;

/* JADX INFO: loaded from: classes5.dex */
public final class CircularArrayOffsetCalculator {
    public static <E> E[] allocate(int i10) {
        return (E[]) new Object[i10];
    }

    public static long calcElementOffset(long j10, long j11) {
        return UnsafeRefArrayAccess.REF_ARRAY_BASE + ((j10 & j11) << UnsafeRefArrayAccess.REF_ELEMENT_SHIFT);
    }
}