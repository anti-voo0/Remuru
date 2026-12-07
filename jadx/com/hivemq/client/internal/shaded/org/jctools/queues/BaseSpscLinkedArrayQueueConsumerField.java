package com.hivemq.client.internal.shaded.org.jctools.queues;

import com.hivemq.client.internal.shaded.org.jctools.util.UnsafeAccess;

/* JADX INFO: compiled from: BaseSpscLinkedArrayQueue.java */
/* JADX INFO: loaded from: classes5.dex */
abstract class BaseSpscLinkedArrayQueueConsumerField<E> extends BaseSpscLinkedArrayQueueConsumerColdFields<E> {
    private static final long C_INDEX_OFFSET = UnsafeAccess.fieldOffset(BaseSpscLinkedArrayQueueConsumerField.class, "consumerIndex");
    protected long consumerIndex;

    BaseSpscLinkedArrayQueueConsumerField() {
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.IndexedQueueSizeUtil.IndexedQueue
    public final long lvConsumerIndex() {
        return UnsafeAccess.UNSAFE.getLongVolatile(this, C_INDEX_OFFSET);
    }

    final void soConsumerIndex(long j10) {
        UnsafeAccess.UNSAFE.putOrderedLong(this, C_INDEX_OFFSET, j10);
    }
}