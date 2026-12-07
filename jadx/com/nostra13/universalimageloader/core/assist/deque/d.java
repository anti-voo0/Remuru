package com.nostra13.universalimageloader.core.assist.deque;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractQueue;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: LinkedBlockingDeque.java */
/* JADX INFO: loaded from: classes5.dex */
public class d<E> extends AbstractQueue<E> implements com.nostra13.universalimageloader.core.assist.deque.a<E>, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f93117h = -387911632671998426L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    transient e<E> f93118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient e<E> f93119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient int f93120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f93121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final ReentrantLock f93122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Condition f93123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Condition f93124g;

    /* JADX INFO: compiled from: LinkedBlockingDeque.java */
    private abstract class b implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e<E> f93125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        E f93126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private e<E> f93127c;

        b() {
            ReentrantLock reentrantLock = d.this.f93122e;
            reentrantLock.lock();
            try {
                e<E> eVarB = b();
                this.f93125a = eVarB;
                this.f93126b = eVarB == null ? null : eVarB.f93131a;
            } finally {
                reentrantLock.unlock();
            }
        }

        private e<E> d(e<E> eVar) {
            while (true) {
                e<E> eVarC = c(eVar);
                if (eVarC == null) {
                    return null;
                }
                if (eVarC.f93131a != null) {
                    return eVarC;
                }
                if (eVarC == eVar) {
                    return b();
                }
                eVar = eVarC;
            }
        }

        void a() {
            ReentrantLock reentrantLock = d.this.f93122e;
            reentrantLock.lock();
            try {
                e<E> eVarD = d(this.f93125a);
                this.f93125a = eVarD;
                this.f93126b = eVarD == null ? null : eVarD.f93131a;
            } finally {
                reentrantLock.unlock();
            }
        }

        abstract e<E> b();

        abstract e<E> c(e<E> eVar);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f93125a != null;
        }

        @Override // java.util.Iterator
        public E next() {
            e<E> eVar = this.f93125a;
            if (eVar == null) {
                throw new NoSuchElementException();
            }
            this.f93127c = eVar;
            E e10 = this.f93126b;
            a();
            return e10;
        }

        @Override // java.util.Iterator
        public void remove() {
            e<E> eVar = this.f93127c;
            if (eVar == null) {
                throw new IllegalStateException();
            }
            this.f93127c = null;
            ReentrantLock reentrantLock = d.this.f93122e;
            reentrantLock.lock();
            try {
                if (eVar.f93131a != null) {
                    d.this.f(eVar);
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    /* JADX INFO: compiled from: LinkedBlockingDeque.java */
    private class c extends d<E>.b {
        private c() {
            super();
        }

        @Override // com.nostra13.universalimageloader.core.assist.deque.d.b
        e<E> b() {
            return d.this.f93119b;
        }

        @Override // com.nostra13.universalimageloader.core.assist.deque.d.b
        e<E> c(e<E> eVar) {
            return eVar.f93132b;
        }
    }

    /* JADX INFO: renamed from: com.nostra13.universalimageloader.core.assist.deque.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LinkedBlockingDeque.java */
    private class C0994d extends d<E>.b {
        private C0994d() {
            super();
        }

        @Override // com.nostra13.universalimageloader.core.assist.deque.d.b
        e<E> b() {
            return d.this.f93118a;
        }

        @Override // com.nostra13.universalimageloader.core.assist.deque.d.b
        e<E> c(e<E> eVar) {
            return eVar.f93133c;
        }
    }

    /* JADX INFO: compiled from: LinkedBlockingDeque.java */
    static final class e<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        E f93131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        e<E> f93132b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e<E> f93133c;

        e(E e10) {
            this.f93131a = e10;
        }
    }

    public d() {
        this(Integer.MAX_VALUE);
    }

    private boolean b(e<E> eVar) {
        int i10 = this.f93120c;
        if (i10 >= this.f93121d) {
            return false;
        }
        e<E> eVar2 = this.f93118a;
        eVar.f93133c = eVar2;
        this.f93118a = eVar;
        if (this.f93119b == null) {
            this.f93119b = eVar;
        } else {
            eVar2.f93132b = eVar;
        }
        this.f93120c = i10 + 1;
        this.f93123f.signal();
        return true;
    }

    private boolean c(e<E> eVar) {
        int i10 = this.f93120c;
        if (i10 >= this.f93121d) {
            return false;
        }
        e<E> eVar2 = this.f93119b;
        eVar.f93132b = eVar2;
        this.f93119b = eVar;
        if (this.f93118a == null) {
            this.f93118a = eVar;
        } else {
            eVar2.f93133c = eVar;
        }
        this.f93120c = i10 + 1;
        this.f93123f.signal();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void e(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f93120c = 0;
        this.f93118a = null;
        this.f93119b = null;
        while (true) {
            Object object = objectInputStream.readObject();
            if (object == null) {
                return;
            } else {
                add(object);
            }
        }
    }

    private E i() {
        e<E> eVar = this.f93118a;
        if (eVar == null) {
            return null;
        }
        e<E> eVar2 = eVar.f93133c;
        E e10 = eVar.f93131a;
        eVar.f93131a = null;
        eVar.f93133c = eVar;
        this.f93118a = eVar2;
        if (eVar2 == null) {
            this.f93119b = null;
        } else {
            eVar2.f93132b = null;
        }
        this.f93120c--;
        this.f93124g.signal();
        return e10;
    }

    private E j() {
        e<E> eVar = this.f93119b;
        if (eVar == null) {
            return null;
        }
        e<E> eVar2 = eVar.f93132b;
        E e10 = eVar.f93131a;
        eVar.f93131a = null;
        eVar.f93132b = eVar;
        this.f93119b = eVar2;
        if (eVar2 == null) {
            this.f93118a = null;
        } else {
            eVar2.f93133c = null;
        }
        this.f93120c--;
        this.f93124g.signal();
        return e10;
    }

    private void l(ObjectOutputStream objectOutputStream) throws IOException {
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lock();
        try {
            objectOutputStream.defaultWriteObject();
            for (e<E> eVar = this.f93118a; eVar != null; eVar = eVar.f93133c) {
                objectOutputStream.writeObject(eVar.f93131a);
            }
            objectOutputStream.writeObject(null);
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue, com.nostra13.universalimageloader.core.assist.deque.a, java.util.concurrent.BlockingQueue, com.nostra13.universalimageloader.core.assist.deque.b
    public boolean add(E e10) {
        addLast(e10);
        return true;
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.a, com.nostra13.universalimageloader.core.assist.deque.b
    public void addFirst(E e10) {
        if (!offerFirst(e10)) {
            throw new IllegalStateException("Deque full");
        }
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.a, com.nostra13.universalimageloader.core.assist.deque.b
    public void addLast(E e10) {
        if (!offerLast(e10)) {
            throw new IllegalStateException("Deque full");
        }
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lock();
        try {
            e<E> eVar = this.f93118a;
            while (eVar != null) {
                eVar.f93131a = null;
                e<E> eVar2 = eVar.f93133c;
                eVar.f93132b = null;
                eVar.f93133c = null;
                eVar = eVar2;
            }
            this.f93119b = null;
            this.f93118a = null;
            this.f93120c = 0;
            this.f93124g.signalAll();
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.nostra13.universalimageloader.core.assist.deque.a, java.util.concurrent.BlockingQueue, com.nostra13.universalimageloader.core.assist.deque.b
    public boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lock();
        try {
            for (e<E> eVar = this.f93118a; eVar != null; eVar = eVar.f93133c) {
                if (obj.equals(eVar.f93131a)) {
                    reentrantLock.unlock();
                    return true;
                }
            }
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.b
    public Iterator<E> descendingIterator() {
        return new c();
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> collection) {
        return drainTo(collection, Integer.MAX_VALUE);
    }

    @Override // java.util.AbstractQueue, java.util.Queue, com.nostra13.universalimageloader.core.assist.deque.a, com.nostra13.universalimageloader.core.assist.deque.b
    public E element() {
        return getFirst();
    }

    void f(e<E> eVar) {
        e<E> eVar2 = eVar.f93132b;
        e<E> eVar3 = eVar.f93133c;
        if (eVar2 == null) {
            i();
            return;
        }
        if (eVar3 == null) {
            j();
            return;
        }
        eVar2.f93133c = eVar3;
        eVar3.f93132b = eVar2;
        eVar.f93131a = null;
        this.f93120c--;
        this.f93124g.signal();
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.b
    public E getFirst() {
        E ePeekFirst = peekFirst();
        if (ePeekFirst != null) {
            return ePeekFirst;
        }
        throw new NoSuchElementException();
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.b
    public E getLast() {
        E ePeekLast = peekLast();
        if (ePeekLast != null) {
            return ePeekLast;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.nostra13.universalimageloader.core.assist.deque.a, com.nostra13.universalimageloader.core.assist.deque.b
    public Iterator<E> iterator() {
        return new C0994d();
    }

    public boolean offer(E e10) {
        return offerLast(e10);
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.a, com.nostra13.universalimageloader.core.assist.deque.b
    public boolean offerFirst(E e10) {
        e10.getClass();
        e<E> eVar = new e<>(e10);
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lock();
        try {
            return b(eVar);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.a, com.nostra13.universalimageloader.core.assist.deque.b
    public boolean offerLast(E e10) {
        e10.getClass();
        e<E> eVar = new e<>(e10);
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lock();
        try {
            return c(eVar);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.Queue, com.nostra13.universalimageloader.core.assist.deque.a, com.nostra13.universalimageloader.core.assist.deque.b
    public E peek() {
        return peekFirst();
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.b
    public E peekFirst() {
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lock();
        try {
            e<E> eVar = this.f93118a;
            return eVar == null ? null : eVar.f93131a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.b
    public E peekLast() {
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lock();
        try {
            e<E> eVar = this.f93119b;
            return eVar == null ? null : eVar.f93131a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.Queue, com.nostra13.universalimageloader.core.assist.deque.a, com.nostra13.universalimageloader.core.assist.deque.b
    public E poll() {
        return pollFirst();
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.b
    public E pollFirst() {
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lock();
        try {
            return i();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.b
    public E pollLast() {
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lock();
        try {
            return j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.b
    public E pop() {
        return removeFirst();
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.a, com.nostra13.universalimageloader.core.assist.deque.b
    public void push(E e10) {
        addFirst(e10);
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.a, java.util.concurrent.BlockingQueue
    public void put(E e10) throws InterruptedException {
        putLast(e10);
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.a
    public void putFirst(E e10) throws InterruptedException {
        e10.getClass();
        e<E> eVar = new e<>(e10);
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lock();
        while (!b(eVar)) {
            try {
                this.f93124g.await();
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.a
    public void putLast(E e10) throws InterruptedException {
        e10.getClass();
        e<E> eVar = new e<>(e10);
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lock();
        while (!c(eVar)) {
            try {
                this.f93124g.await();
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lock();
        try {
            return this.f93121d - this.f93120c;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.AbstractQueue, java.util.Queue, com.nostra13.universalimageloader.core.assist.deque.a, com.nostra13.universalimageloader.core.assist.deque.b
    public E remove() {
        return removeFirst();
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.b
    public E removeFirst() {
        E ePollFirst = pollFirst();
        if (ePollFirst != null) {
            return ePollFirst;
        }
        throw new NoSuchElementException();
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.a, com.nostra13.universalimageloader.core.assist.deque.b
    public boolean removeFirstOccurrence(Object obj) {
        if (obj == null) {
            return false;
        }
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lock();
        try {
            for (e<E> eVar = this.f93118a; eVar != null; eVar = eVar.f93133c) {
                if (obj.equals(eVar.f93131a)) {
                    f(eVar);
                    reentrantLock.unlock();
                    return true;
                }
            }
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.b
    public E removeLast() {
        E ePollLast = pollLast();
        if (ePollLast != null) {
            return ePollLast;
        }
        throw new NoSuchElementException();
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.a, com.nostra13.universalimageloader.core.assist.deque.b
    public boolean removeLastOccurrence(Object obj) {
        if (obj == null) {
            return false;
        }
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lock();
        try {
            for (e<E> eVar = this.f93119b; eVar != null; eVar = eVar.f93132b) {
                if (obj.equals(eVar.f93131a)) {
                    f(eVar);
                    reentrantLock.unlock();
                    return true;
                }
            }
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.nostra13.universalimageloader.core.assist.deque.a, com.nostra13.universalimageloader.core.assist.deque.b
    public int size() {
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lock();
        try {
            return this.f93120c;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.a, java.util.concurrent.BlockingQueue
    public E take() throws InterruptedException {
        return takeFirst();
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.a
    public E takeFirst() throws InterruptedException {
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lock();
        while (true) {
            try {
                E eI = i();
                if (eI != null) {
                    return eI;
                }
                this.f93123f.await();
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.a
    public E takeLast() throws InterruptedException {
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lock();
        while (true) {
            try {
                E eJ = j();
                if (eJ != null) {
                    return eJ;
                }
                this.f93123f.await();
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lock();
        try {
            Object[] objArr = new Object[this.f93120c];
            e<E> eVar = this.f93118a;
            int i10 = 0;
            while (eVar != null) {
                int i11 = i10 + 1;
                objArr[i10] = eVar.f93131a;
                eVar = eVar.f93133c;
                i10 = i11;
            }
            return objArr;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lock();
        try {
            e<E> eVar = this.f93118a;
            if (eVar == null) {
                return "[]";
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            while (true) {
                Object obj = eVar.f93131a;
                if (obj == this) {
                    obj = "(this Collection)";
                }
                sb2.append(obj);
                eVar = eVar.f93133c;
                if (eVar == null) {
                    sb2.append(']');
                    return sb2.toString();
                }
                sb2.append(',');
                sb2.append(' ');
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public d(int i10) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f93122e = reentrantLock;
        this.f93123f = reentrantLock.newCondition();
        this.f93124g = reentrantLock.newCondition();
        if (i10 <= 0) {
            throw new IllegalArgumentException();
        }
        this.f93121d = i10;
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> collection, int i10) {
        collection.getClass();
        if (collection == this) {
            throw new IllegalArgumentException();
        }
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lock();
        try {
            int iMin = Math.min(i10, this.f93120c);
            for (int i11 = 0; i11 < iMin; i11++) {
                collection.add(this.f93118a.f93131a);
                i();
            }
            return iMin;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.a, java.util.concurrent.BlockingQueue
    public boolean offer(E e10, long j10, TimeUnit timeUnit) throws InterruptedException {
        return offerLast(e10, j10, timeUnit);
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.a, java.util.concurrent.BlockingQueue
    public E poll(long j10, TimeUnit timeUnit) throws InterruptedException {
        return pollFirst(j10, timeUnit);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.nostra13.universalimageloader.core.assist.deque.a, java.util.concurrent.BlockingQueue, com.nostra13.universalimageloader.core.assist.deque.b
    public boolean remove(Object obj) {
        return removeFirstOccurrence(obj);
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.a
    public E pollFirst(long j10, TimeUnit timeUnit) throws InterruptedException {
        long nanos = timeUnit.toNanos(j10);
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lockInterruptibly();
        while (true) {
            try {
                E eI = i();
                if (eI != null) {
                    return eI;
                }
                if (nanos <= 0) {
                    reentrantLock.unlock();
                    return null;
                }
                nanos = this.f93123f.awaitNanos(nanos);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.a
    public E pollLast(long j10, TimeUnit timeUnit) throws InterruptedException {
        long nanos = timeUnit.toNanos(j10);
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lockInterruptibly();
        while (true) {
            try {
                E eJ = j();
                if (eJ != null) {
                    return eJ;
                }
                if (nanos <= 0) {
                    reentrantLock.unlock();
                    return null;
                }
                nanos = this.f93123f.awaitNanos(nanos);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.a
    public boolean offerFirst(E e10, long j10, TimeUnit timeUnit) throws InterruptedException {
        e10.getClass();
        e<E> eVar = new e<>(e10);
        long nanos = timeUnit.toNanos(j10);
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lockInterruptibly();
        while (!b(eVar)) {
            try {
                if (nanos <= 0) {
                    reentrantLock.unlock();
                    return false;
                }
                nanos = this.f93124g.awaitNanos(nanos);
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        reentrantLock.unlock();
        return true;
    }

    @Override // com.nostra13.universalimageloader.core.assist.deque.a
    public boolean offerLast(E e10, long j10, TimeUnit timeUnit) throws InterruptedException {
        e10.getClass();
        e<E> eVar = new e<>(e10);
        long nanos = timeUnit.toNanos(j10);
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lockInterruptibly();
        while (!c(eVar)) {
            try {
                if (nanos <= 0) {
                    reentrantLock.unlock();
                    return false;
                }
                nanos = this.f93124g.awaitNanos(nanos);
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        reentrantLock.unlock();
        return true;
    }

    public d(Collection<? extends E> collection) {
        this(Integer.MAX_VALUE);
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lock();
        try {
            for (E e10 : collection) {
                if (e10 != null) {
                    if (!c(new e<>(e10))) {
                        throw new IllegalStateException("Deque full");
                    }
                } else {
                    throw new NullPointerException();
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        ReentrantLock reentrantLock = this.f93122e;
        reentrantLock.lock();
        try {
            if (tArr.length < this.f93120c) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f93120c));
            }
            e<E> eVar = this.f93118a;
            int i10 = 0;
            while (eVar != null) {
                tArr[i10] = eVar.f93131a;
                eVar = eVar.f93133c;
                i10++;
            }
            if (tArr.length > i10) {
                tArr[i10] = null;
            }
            reentrantLock.unlock();
            return tArr;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}