package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;

/* JADX INFO: compiled from: ForwardingSortedSet.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class r5<E> extends n5<E> implements SortedSet<E> {
    protected r5() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.u4
    protected boolean S4(@tb.a Object object) {
        return p5.b5(comparator(), tailSet(object).first(), object) == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.u4
    protected boolean V4(@tb.a Object object) {
        try {
            Iterator<E> it = tailSet(object).iterator();
            if (it.hasNext()) {
                if (p5.b5(comparator(), it.next(), object) == 0) {
                    it.remove();
                    return true;
                }
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    @Override // java.util.SortedSet
    @tb.a
    public Comparator<? super E> comparator() {
        return P4().comparator();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.n5
    /* JADX INFO: renamed from: e5, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public abstract SortedSet<E> P4();

    protected SortedSet<E> f5(@a9 E fromElement, @a9 E toElement) {
        return tailSet(fromElement).headSet(toElement);
    }

    @Override // java.util.SortedSet
    @a9
    public E first() {
        return P4().first();
    }

    public SortedSet<E> headSet(@a9 E toElement) {
        return P4().headSet(toElement);
    }

    @Override // java.util.SortedSet
    @a9
    public E last() {
        return P4().last();
    }

    public SortedSet<E> subSet(@a9 E fromElement, @a9 E toElement) {
        return P4().subSet(fromElement, toElement);
    }

    public SortedSet<E> tailSet(@a9 E fromElement) {
        return P4().tailSet(fromElement);
    }
}