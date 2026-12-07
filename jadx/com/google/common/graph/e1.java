package com.google.common.graph;

import com.google.common.collect.mb;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MultiEdgesConnecting.java */
/* JADX INFO: loaded from: classes4.dex */
@g0
abstract class e1<E> extends AbstractSet<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<E, ?> f83864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f83865b;

    /* JADX INFO: compiled from: MultiEdgesConnecting.java */
    class a extends com.google.common.collect.c<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Iterator f83866c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e1 f83867d;

        a(final e1 this$0, final Iterator val$entries) {
            this.f83866c = val$entries;
            this.f83867d = this$0;
        }

        @Override // com.google.common.collect.c
        @tb.a
        protected E a() {
            while (this.f83866c.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f83866c.next();
                if (this.f83867d.f83865b.equals(entry.getValue())) {
                    return (E) entry.getKey();
                }
            }
            b();
            return null;
        }
    }

    e1(Map<E, ?> outEdgeToNode, Object targetNode) {
        outEdgeToNode.getClass();
        this.f83864a = outEdgeToNode;
        targetNode.getClass();
        this.f83865b = targetNode;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public mb<E> iterator() {
        return new a(this, this.f83864a.entrySet().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@tb.a Object edge) {
        return this.f83865b.equals(this.f83864a.get(edge));
    }
}