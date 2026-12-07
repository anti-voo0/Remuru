package com.hivemq.client.internal.shaded.org.jctools.queues;

import com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue;
import com.hivemq.client.internal.shaded.org.jctools.util.PortableJvmInfo;
import com.hivemq.client.internal.shaded.org.jctools.util.UnsafeRefArrayAccess;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
abstract class BaseSpscLinkedArrayQueue<E> extends BaseSpscLinkedArrayQueueProducerColdFields<E> implements MessagePassingQueue<E>, QueueProgressIndicators {
    private static final Object JUMP = new Object();

    BaseSpscLinkedArrayQueue() {
    }

    private E newBufferPeek(E[] eArr, long j10) {
        E[] eArrLvNextArrayAndUnlink = lvNextArrayAndUnlink(eArr);
        this.consumerBuffer = eArrLvNextArrayAndUnlink;
        long length = LinkedArrayQueueUtil.length(eArrLvNextArrayAndUnlink) - 2;
        this.consumerMask = length;
        return (E) UnsafeRefArrayAccess.lvElement(eArrLvNextArrayAndUnlink, CircularArrayOffsetCalculator.calcElementOffset(j10, length));
    }

    private E newBufferPoll(E[] eArr, long j10) {
        E[] eArrLvNextArrayAndUnlink = lvNextArrayAndUnlink(eArr);
        this.consumerBuffer = eArrLvNextArrayAndUnlink;
        long length = LinkedArrayQueueUtil.length(eArrLvNextArrayAndUnlink) - 2;
        this.consumerMask = length;
        long jCalcElementOffset = CircularArrayOffsetCalculator.calcElementOffset(j10, length);
        E e10 = (E) UnsafeRefArrayAccess.lvElement(eArrLvNextArrayAndUnlink, jCalcElementOffset);
        if (e10 == null) {
            throw new IllegalStateException("new buffer must have at least one element");
        }
        soConsumerIndex(j10 + 1);
        UnsafeRefArrayAccess.soElement(eArrLvNextArrayAndUnlink, jCalcElementOffset, null);
        return e10;
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.QueueProgressIndicators
    public long currentConsumerIndex() {
        return lvConsumerIndex();
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.QueueProgressIndicators
    public long currentProducerIndex() {
        return lvProducerIndex();
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public int drain(MessagePassingQueue.Consumer<E> consumer) {
        return MessagePassingQueueUtil.drain(this, consumer);
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public int fill(MessagePassingQueue.Supplier<E> supplier) {
        int iCapacity = capacity();
        long j10 = 0;
        do {
            int iFill = fill(supplier, PortableJvmInfo.RECOMENDED_OFFER_BATCH);
            if (iFill == 0) {
                return (int) j10;
            }
            j10 += (long) iFill;
        } while (j10 <= iCapacity);
        return (int) j10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public final boolean isEmpty() {
        return IndexedQueueSizeUtil.isEmpty(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    final void linkOldToNew(long j10, E[] eArr, long j11, E[] eArr2, long j12, E e10) {
        UnsafeRefArrayAccess.soElement(eArr2, j12, e10);
        soNext(eArr, eArr2);
        UnsafeRefArrayAccess.soElement(eArr, j11, JUMP);
        soProducerIndex(j10 + 1);
    }

    protected final E[] lvNextArrayAndUnlink(E[] eArr) {
        long jNextArrayOffset = LinkedArrayQueueUtil.nextArrayOffset(eArr);
        E[] eArr2 = (E[]) ((Object[]) UnsafeRefArrayAccess.lvElement(eArr, jNextArrayOffset));
        UnsafeRefArrayAccess.soElement(eArr, jNextArrayOffset, null);
        return eArr2;
    }

    @Override // java.util.Queue, com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public boolean offer(E e10) {
        if (e10 == null) {
            throw null;
        }
        E[] eArr = this.producerBuffer;
        long j10 = this.producerIndex;
        long j11 = this.producerMask;
        long jCalcElementOffset = CircularArrayOffsetCalculator.calcElementOffset(j10, j11);
        if (j10 >= this.producerBufferLimit) {
            return offerColdPath(eArr, j11, j10, jCalcElementOffset, e10, null);
        }
        writeToQueue(eArr, e10, j10, jCalcElementOffset);
        return true;
    }

    abstract boolean offerColdPath(E[] eArr, long j10, long j11, long j12, E e10, MessagePassingQueue.Supplier<? extends E> supplier);

    @Override // java.util.Queue, com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public E peek() {
        E[] eArr = this.consumerBuffer;
        long j10 = this.consumerIndex;
        E e10 = (E) UnsafeRefArrayAccess.lvElement(eArr, CircularArrayOffsetCalculator.calcElementOffset(j10, this.consumerMask));
        return e10 == JUMP ? newBufferPeek(eArr, j10) : e10;
    }

    @Override // java.util.Queue, com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public E poll() {
        E[] eArr = this.consumerBuffer;
        long j10 = this.consumerIndex;
        long jCalcElementOffset = CircularArrayOffsetCalculator.calcElementOffset(j10, this.consumerMask);
        E e10 = (E) UnsafeRefArrayAccess.lvElement(eArr, jCalcElementOffset);
        boolean z10 = e10 == JUMP;
        if (e10 == null || z10) {
            if (z10) {
                return newBufferPoll(eArr, j10);
            }
            return null;
        }
        soConsumerIndex(j10 + 1);
        UnsafeRefArrayAccess.soElement(eArr, jCalcElementOffset, null);
        return e10;
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public boolean relaxedOffer(E e10) {
        return offer(e10);
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public E relaxedPeek() {
        return peek();
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public E relaxedPoll() {
        return poll();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public final int size() {
        return IndexedQueueSizeUtil.size(this);
    }

    protected final void soNext(E[] eArr, E[] eArr2) {
        UnsafeRefArrayAccess.soElement(eArr, LinkedArrayQueueUtil.nextArrayOffset(eArr), eArr2);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return getClass().getName();
    }

    final void writeToQueue(E[] eArr, E e10, long j10, long j11) {
        UnsafeRefArrayAccess.soElement(eArr, j11, e10);
        soProducerIndex(j10 + 1);
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public int drain(MessagePassingQueue.Consumer<E> consumer, int i10) {
        return MessagePassingQueueUtil.drain(this, consumer, i10);
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public void drain(MessagePassingQueue.Consumer<E> consumer, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
        MessagePassingQueueUtil.drain(this, consumer, waitStrategy, exitCondition);
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public int fill(MessagePassingQueue.Supplier<E> supplier, int i10) {
        MessagePassingQueue.Supplier<E> supplier2;
        int i11 = 0;
        while (i11 < i10) {
            E[] eArr = this.producerBuffer;
            long j10 = this.producerIndex;
            long j11 = this.producerMask;
            long jCalcElementOffset = CircularArrayOffsetCalculator.calcElementOffset(j10, j11);
            if (j10 < this.producerBufferLimit) {
                writeToQueue(eArr, supplier.get(), j10, jCalcElementOffset);
                supplier2 = supplier;
            } else {
                supplier2 = supplier;
                if (!offerColdPath(eArr, j11, j10, jCalcElementOffset, null, supplier2)) {
                    return i11;
                }
            }
            i11++;
            supplier = supplier2;
        }
        return i10;
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public void fill(MessagePassingQueue.Supplier<E> supplier, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
        while (exitCondition.keepRunning()) {
            while (fill(supplier, PortableJvmInfo.RECOMENDED_OFFER_BATCH) != 0 && exitCondition.keepRunning()) {
            }
            int iIdle = 0;
            while (exitCondition.keepRunning() && fill(supplier, PortableJvmInfo.RECOMENDED_OFFER_BATCH) == 0) {
                iIdle = waitStrategy.idle(iIdle);
            }
        }
    }
}