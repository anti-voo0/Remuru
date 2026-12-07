package com.annimon.stream.operator;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: compiled from: ObjMerge.java */
/* JADX INFO: loaded from: classes3.dex */
public class m2<T> extends com.annimon.stream.iterator.d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator<? extends T> f73363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Iterator<? extends T> f73364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.annimon.stream.function.b<? super T, ? super T, b> f73365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Queue<T> f73366d = new LinkedList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Queue<T> f73367e = new LinkedList();

    /* JADX INFO: compiled from: ObjMerge.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f73368a;

        static {
            int[] iArr = new int[b.values().length];
            f73368a = iArr;
            try {
                iArr[b.TAKE_FIRST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f73368a[b.TAKE_SECOND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: ObjMerge.java */
    public enum b {
        TAKE_FIRST,
        TAKE_SECOND
    }

    public m2(Iterator<? extends T> it, Iterator<? extends T> it2, com.annimon.stream.function.b<? super T, ? super T, b> bVar) {
        this.f73363a = it;
        this.f73364b = it2;
        this.f73365c = bVar;
    }

    private T b(T t10, T t11) {
        if (a.f73368a[((b) this.f73365c.apply(t10, t11)).ordinal()] != 1) {
            this.f73366d.add(t10);
            return t11;
        }
        this.f73367e.add(t11);
        return t10;
    }

    @Override // com.annimon.stream.iterator.d
    public T a() {
        if (!this.f73366d.isEmpty()) {
            T tPoll = this.f73366d.poll();
            return this.f73364b.hasNext() ? b(tPoll, this.f73364b.next()) : tPoll;
        }
        if (this.f73367e.isEmpty()) {
            return !this.f73363a.hasNext() ? this.f73364b.next() : !this.f73364b.hasNext() ? this.f73363a.next() : b(this.f73363a.next(), this.f73364b.next());
        }
        T tPoll2 = this.f73367e.poll();
        return this.f73363a.hasNext() ? b(this.f73363a.next(), tPoll2) : tPoll2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return !this.f73366d.isEmpty() || !this.f73367e.isEmpty() || this.f73363a.hasNext() || this.f73364b.hasNext();
    }
}