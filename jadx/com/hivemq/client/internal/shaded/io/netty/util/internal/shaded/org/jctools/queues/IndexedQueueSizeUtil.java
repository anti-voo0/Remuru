package com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues;

import androidx.collection.n3;

/* JADX INFO: loaded from: classes5.dex */
public final class IndexedQueueSizeUtil {

    public interface IndexedQueue {
        int capacity();

        long lvConsumerIndex();

        long lvProducerIndex();
    }

    public static boolean isEmpty(IndexedQueue indexedQueue) {
        return indexedQueue.lvConsumerIndex() >= indexedQueue.lvProducerIndex();
    }

    public static int size(IndexedQueue indexedQueue) {
        long jLvProducerIndex;
        long jLvConsumerIndex;
        long jLvConsumerIndex2 = indexedQueue.lvConsumerIndex();
        while (true) {
            jLvProducerIndex = indexedQueue.lvProducerIndex();
            jLvConsumerIndex = indexedQueue.lvConsumerIndex();
            if (jLvConsumerIndex2 == jLvConsumerIndex) {
                break;
            }
            jLvConsumerIndex2 = jLvConsumerIndex;
        }
        long j10 = jLvProducerIndex - jLvConsumerIndex;
        if (j10 > n3.f6103c) {
            return Integer.MAX_VALUE;
        }
        if (j10 < 0) {
            return 0;
        }
        return (indexedQueue.capacity() == -1 || j10 <= ((long) indexedQueue.capacity())) ? (int) j10 : indexedQueue.capacity();
    }
}