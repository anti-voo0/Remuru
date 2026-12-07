package com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues;

import android.support.v4.media.a;
import com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue;

/* JADX INFO: loaded from: classes5.dex */
public class SpscLinkedQueue<E> extends BaseLinkedQueue<E> {
    public SpscLinkedQueue() {
        LinkedQueueNode<E> linkedQueueNodeNewNode = newNode();
        spProducerNode(linkedQueueNodeNewNode);
        spConsumerNode(linkedQueueNodeNewNode);
        linkedQueueNodeNewNode.soNext(null);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue, com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ int capacity() {
        return super.capacity();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue, com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ int drain(MessagePassingQueue.Consumer consumer) {
        return super.drain(consumer);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public int fill(MessagePassingQueue.Supplier<E> supplier) {
        return MessagePassingQueueUtil.fillUnbounded(this, supplier);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue, java.util.AbstractCollection, java.util.Collection, com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.Queue, com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public boolean offer(E e10) {
        if (e10 == null) {
            throw null;
        }
        LinkedQueueNode<E> linkedQueueNodeNewNode = newNode(e10);
        LinkedQueueNode<E> linkedQueueNodeLpProducerNode = lpProducerNode();
        soProducerNode(linkedQueueNodeNewNode);
        linkedQueueNodeLpProducerNode.soNext(linkedQueueNodeNewNode);
        return true;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue, java.util.Queue, com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ Object peek() {
        return super.peek();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue, java.util.Queue, com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ Object poll() {
        return super.poll();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue, com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ boolean relaxedOffer(Object obj) {
        return super.relaxedOffer(obj);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue, com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ Object relaxedPeek() {
        return super.relaxedPeek();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue, com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ Object relaxedPoll() {
        return super.relaxedPoll();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue, java.util.AbstractCollection
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue, com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ int drain(MessagePassingQueue.Consumer consumer, int i10) {
        return super.drain(consumer, i10);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public int fill(MessagePassingQueue.Supplier<E> supplier, int i10) {
        if (supplier == null) {
            throw new IllegalArgumentException("supplier is null");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(a.a("limit is negative:", i10));
        }
        if (i10 == 0) {
            return 0;
        }
        LinkedQueueNode<E> linkedQueueNodeNewNode = newNode(supplier.get());
        int i11 = 1;
        LinkedQueueNode<E> linkedQueueNode = linkedQueueNodeNewNode;
        while (i11 < i10) {
            LinkedQueueNode<E> linkedQueueNodeNewNode2 = newNode(supplier.get());
            linkedQueueNode.spNext(linkedQueueNodeNewNode2);
            i11++;
            linkedQueueNode = linkedQueueNodeNewNode2;
        }
        LinkedQueueNode<E> linkedQueueNodeLpProducerNode = lpProducerNode();
        soProducerNode(linkedQueueNode);
        linkedQueueNodeLpProducerNode.soNext(linkedQueueNodeNewNode);
        return i10;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue, com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ void drain(MessagePassingQueue.Consumer consumer, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
        super.drain(consumer, waitStrategy, exitCondition);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public void fill(MessagePassingQueue.Supplier<E> supplier, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
        MessagePassingQueueUtil.fill(this, supplier, waitStrategy, exitCondition);
    }
}