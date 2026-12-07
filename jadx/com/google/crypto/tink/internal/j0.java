package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: PrefixMap.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class j0<P> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f85964b = x5.a.a(new byte[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<x5.a, List<P>> f85965a;

    /* JADX INFO: compiled from: PrefixMap.java */
    class a implements Iterable<P> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f85966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f85967b;

        a(final List val$fiveByteEntriesOrNull, final List val$zeroByteEntriesOrNull) {
            this.f85966a = val$fiveByteEntriesOrNull;
            this.f85967b = val$zeroByteEntriesOrNull;
        }

        @Override // java.lang.Iterable
        public Iterator<P> iterator() {
            return new c(this.f85966a.iterator(), this.f85967b.iterator(), null);
        }
    }

    /* JADX INFO: compiled from: PrefixMap.java */
    public static class b<P> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<x5.a, List<P>> f85969a = new HashMap();

        public j0<P> a() {
            return new j0<>(this.f85969a, null);
        }

        @y5.a
        public b<P> b(x5.a prefix, P primitive) throws GeneralSecurityException {
            List<P> list;
            if (prefix.c() != 0 && prefix.c() != 5) {
                throw new GeneralSecurityException("PrefixMap only supports 0 and 5 byte prefixes");
            }
            if (this.f85969a.containsKey(prefix)) {
                list = this.f85969a.get(prefix);
            } else {
                ArrayList arrayList = new ArrayList();
                this.f85969a.put(prefix, arrayList);
                list = arrayList;
            }
            list.add(primitive);
            return this;
        }
    }

    /* JADX INFO: compiled from: PrefixMap.java */
    private static class c<P> implements Iterator<P> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator<P> f85970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Iterator<P> f85971b;

        /* synthetic */ c(Iterator it, Iterator it2, a aVar) {
            this(it, it2);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f85970a.hasNext() || this.f85971b.hasNext();
        }

        @Override // java.util.Iterator
        public P next() {
            return this.f85970a.hasNext() ? this.f85970a.next() : this.f85971b.next();
        }

        private c(Iterator<P> it0, Iterator<P> it1) {
            this.f85970a = it0;
            this.f85971b = it1;
        }
    }

    /* synthetic */ j0(Map map, a aVar) {
        this(map);
    }

    public Iterable<P> a(byte[] text) {
        List<P> list = this.f85965a.get(f85964b);
        List<P> list2 = text.length >= 5 ? this.f85965a.get(x5.a.b(text, 0, 5)) : null;
        return (list == null && list2 == null) ? new ArrayList() : list == null ? list2 : list2 == null ? list : new a(list2, list);
    }

    private j0(Map<x5.a, List<P>> entries) {
        this.f85965a = entries;
    }
}