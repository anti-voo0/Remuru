package com.hivemq.client.internal.util.collections;

import com.hivemq.client.internal.annotations.NotThreadSafe;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
@NotThreadSafe
public class ChunkedArrayQueue<E> implements Iterable<E> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final int chunkSize;

    @Nullable
    private Object[] consumerChunk;
    private int consumerIndex;

    @Nullable
    private Object[] producerChunk;
    private int producerIndex;

    @Nullable
    private E single;
    private int size;

    public class Iterator implements java.util.Iterator<E> {
        private int iterated;

        @Nullable
        private Object[] iteratorChunk;
        private int iteratorIndex;

        Iterator() {
            reset();
        }

        public int getIterated() {
            return this.iterated;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.iterated < ChunkedArrayQueue.this.size;
        }

        @Override // java.util.Iterator
        @NotNull
        public E next() {
            E e10 = (E) ChunkedArrayQueue.this.single;
            if (e10 != null) {
                if (this.iterated > 0) {
                    throw new NoSuchElementException();
                }
                this.iterated = 1;
                return e10;
            }
            Object[] objArr = this.iteratorChunk;
            if (objArr == null) {
                throw new NoSuchElementException();
            }
            Object obj = (E) objArr[this.iteratorIndex];
            if (obj == null) {
                throw new NoSuchElementException();
            }
            if (obj.getClass() == Object[].class) {
                Object[] objArr2 = (Object[]) obj;
                this.iteratorChunk = objArr2;
                this.iteratorIndex = 1;
                obj = (E) objArr2[0];
            } else {
                int i10 = this.iteratorIndex + 1;
                this.iteratorIndex = i10;
                if (i10 == ChunkedArrayQueue.this.chunkSize) {
                    this.iteratorIndex = 0;
                }
            }
            this.iterated++;
            return (E) obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            for (int i10 = 0; i10 < this.iterated; i10++) {
                ChunkedArrayQueue.this.poll();
            }
            this.iterated = 0;
        }

        public void reset() {
            this.iteratorChunk = ChunkedArrayQueue.this.consumerChunk;
            this.iteratorIndex = ChunkedArrayQueue.this.consumerIndex;
            this.iterated = 0;
        }
    }

    public ChunkedArrayQueue(int i10) {
        this.chunkSize = i10;
    }

    private void offerQueue(@NotNull E e10) {
        Object[] objArr = this.producerChunk;
        int i10 = this.producerIndex;
        int i11 = this.chunkSize;
        if (i10 == i11 || (objArr == this.consumerChunk && objArr[i10] != null)) {
            if (this.size >= i11) {
                Object[] objArr2 = new Object[i11];
                int i12 = i10 - 1;
                Object obj = objArr[i12];
                objArr[i12] = objArr2;
                objArr2[0] = obj;
                this.producerChunk = objArr2;
                objArr = objArr2;
                i10 = 1;
            } else {
                i10 = 0;
            }
        }
        objArr[i10] = e10;
        this.producerIndex = i10 + 1;
        this.size++;
    }

    public void clear() {
        while (poll() != null) {
        }
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public void offer(@NotNull E e10) {
        int i10 = this.size;
        if (i10 == 0) {
            this.size = 1;
            this.single = e10;
            return;
        }
        if (i10 == 1) {
            if (this.producerChunk == null) {
                Object[] objArr = new Object[this.chunkSize];
                this.consumerChunk = objArr;
                this.producerChunk = objArr;
            }
            E e11 = this.single;
            if (e11 != null) {
                this.size = 0;
                this.single = null;
                offerQueue(e11);
            }
        }
        offerQueue(e10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public E peek() {
        E e10;
        E e11 = this.single;
        if (e11 != null) {
            return e11;
        }
        Object[] objArr = this.consumerChunk;
        if (objArr == null || (e10 = (E) objArr[this.consumerIndex]) == 0) {
            return null;
        }
        return e10.getClass() == Object[].class ? (E) ((Object[]) e10)[0] : e10;
    }

    @Nullable
    public E poll() {
        E e10 = this.single;
        int i10 = 0;
        if (e10 != null) {
            this.size = 0;
            this.single = null;
            return e10;
        }
        Object[] objArr = this.consumerChunk;
        if (objArr == null) {
            return null;
        }
        int i11 = this.consumerIndex;
        Object obj = (E) objArr[i11];
        if (obj == null) {
            return null;
        }
        objArr[i11] = null;
        if (obj.getClass() == Object[].class) {
            Object[] objArr2 = (Object[]) obj;
            this.consumerChunk = objArr2;
            Object obj2 = objArr2[0];
            objArr2[0] = null;
            obj = (E) obj2;
            i10 = 1;
        } else {
            int i12 = i11 + 1;
            if (i12 != this.chunkSize) {
                i10 = i12;
            }
        }
        this.size--;
        this.consumerIndex = i10;
        return (E) obj;
    }

    public int size() {
        return this.size;
    }

    @Override // java.lang.Iterable
    @NotNull
    public ChunkedArrayQueue<E>.Iterator iterator() {
        return new Iterator();
    }
}