package com.hivemq.client.internal.shaded.org.jctools.queues;

import com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue;
import com.hivemq.client.internal.shaded.org.jctools.util.Pow2;
import com.hivemq.client.internal.shaded.org.jctools.util.UnsafeRefArrayAccess;

/* JADX INFO: loaded from: classes5.dex */
public class SpscUnboundedArrayQueue<E> extends BaseSpscLinkedArrayQueue<E> {
    public SpscUnboundedArrayQueue(int i10) {
        int iMax = Math.max(Pow2.roundToPowerOfTwo(i10), 16);
        long j10 = iMax - 1;
        E[] eArr = (E[]) CircularArrayOffsetCalculator.allocate(iMax + 1);
        this.producerBuffer = eArr;
        this.producerMask = j10;
        this.consumerBuffer = eArr;
        this.consumerMask = j10;
        this.producerBufferLimit = j10 - 1;
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public int capacity() {
        return -1;
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.BaseSpscLinkedArrayQueue, com.hivemq.client.internal.shaded.org.jctools.queues.QueueProgressIndicators
    public /* bridge */ /* synthetic */ long currentConsumerIndex() {
        return super.currentConsumerIndex();
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.BaseSpscLinkedArrayQueue, com.hivemq.client.internal.shaded.org.jctools.queues.QueueProgressIndicators
    public /* bridge */ /* synthetic */ long currentProducerIndex() {
        return super.currentProducerIndex();
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.BaseSpscLinkedArrayQueue, com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ int drain(MessagePassingQueue.Consumer consumer) {
        return super.drain(consumer);
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.BaseSpscLinkedArrayQueue, com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ int fill(MessagePassingQueue.Supplier supplier) {
        return super.fill(supplier);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.BaseSpscLinkedArrayQueue, java.util.Queue, com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ boolean offer(Object obj) {
        return super.offer(obj);
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.BaseSpscLinkedArrayQueue
    final boolean offerColdPath(E[] eArr, long j10, long j11, long j12, E e10, MessagePassingQueue.Supplier<? extends E> supplier) {
        long j13 = ((j10 + 1) / 4) + j11;
        if (UnsafeRefArrayAccess.lvElement(eArr, CircularArrayOffsetCalculator.calcElementOffset(j13, j10)) == null) {
            this.producerBufferLimit = j13 - 1;
            writeToQueue(eArr, e10 == null ? supplier.get() : e10, j11, j12);
            return true;
        }
        if (UnsafeRefArrayAccess.lvElement(eArr, CircularArrayOffsetCalculator.calcElementOffset(j11 + 1, j10)) == null) {
            writeToQueue(eArr, e10 == null ? supplier.get() : e10, j11, j12);
            return true;
        }
        E[] eArr2 = (E[]) CircularArrayOffsetCalculator.allocate((int) (2 + j10));
        this.producerBuffer = eArr2;
        this.producerBufferLimit = (j10 + j11) - 1;
        linkOldToNew(j11, eArr, j12, eArr2, j12, e10 == null ? supplier.get() : e10);
        return true;
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.BaseSpscLinkedArrayQueue, java.util.Queue, com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ Object peek() {
        return super.peek();
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.BaseSpscLinkedArrayQueue, java.util.Queue, com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ Object poll() {
        return super.poll();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.BaseSpscLinkedArrayQueue, com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ boolean relaxedOffer(Object obj) {
        return super.relaxedOffer(obj);
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.BaseSpscLinkedArrayQueue, com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ Object relaxedPeek() {
        return super.relaxedPeek();
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.BaseSpscLinkedArrayQueue, com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ Object relaxedPoll() {
        return super.relaxedPoll();
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.BaseSpscLinkedArrayQueue, java.util.AbstractCollection
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.BaseSpscLinkedArrayQueue, com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ int drain(MessagePassingQueue.Consumer consumer, int i10) {
        return super.drain(consumer, i10);
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.BaseSpscLinkedArrayQueue, com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ int fill(MessagePassingQueue.Supplier supplier, int i10) {
        return super.fill(supplier, i10);
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.BaseSpscLinkedArrayQueue, com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ void drain(MessagePassingQueue.Consumer consumer, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
        super.drain(consumer, waitStrategy, exitCondition);
    }

    @Override // com.hivemq.client.internal.shaded.org.jctools.queues.BaseSpscLinkedArrayQueue, com.hivemq.client.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ void fill(MessagePassingQueue.Supplier supplier, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
        super.fill(supplier, waitStrategy, exitCondition);
    }
}