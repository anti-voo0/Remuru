package com.hivemq.client.internal.shaded.org.jctools.queues;

import com.hivemq.client.internal.shaded.org.jctools.util.UnsafeAccess;

/* JADX INFO: compiled from: BaseSpscLinkedArrayQueue.java */
/* JADX INFO: loaded from: classes5.dex */
abstract class BaseSpscLinkedArrayQueueProducerFields<E> extends BaseSpscLinkedArrayQueueL2Pad<E> {
    private static final long P_INDEX_OFFSET = UnsafeAccess.fieldOffset(BaseSpscLinkedArrayQueueProducerFields.class, "producerIndex");
    protected long producerIndex;

    BaseSpscLinkedArrayQueueProducerFields() {
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.IndexedQueueSizeUtil.IndexedQueue
    public final long lvProducerIndex() {
        return UnsafeAccess.UNSAFE.getLongVolatile(this, P_INDEX_OFFSET);
    }

    final void soProducerIndex(long j10) {
        UnsafeAccess.UNSAFE.putOrderedLong(this, P_INDEX_OFFSET, j10);
    }
}