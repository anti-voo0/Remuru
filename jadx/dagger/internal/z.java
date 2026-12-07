package dagger.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: SetFactory.java */
/* JADX INFO: loaded from: classes7.dex */
public final class z<T> implements h<Set<T>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final h<Set<Object>> f96497c = l.a(Collections.EMPTY_SET);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<t<T>> f96498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<t<Collection<T>>> f96499b;

    /* JADX INFO: compiled from: SetFactory.java */
    public static final class b<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ boolean f96500c = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<t<T>> f96501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<t<Collection<T>>> f96502b;

        public b<T> a(t<? extends Collection<? extends T>> collectionProvider) {
            this.f96502b.add(collectionProvider);
            return this;
        }

        @Deprecated
        public b<T> b(wb.c<? extends Collection<? extends T>> collectionProvider) {
            this.f96502b.add(v.a(collectionProvider));
            return this;
        }

        public b<T> c(t<? extends T> individualProvider) {
            this.f96501a.add(individualProvider);
            return this;
        }

        @Deprecated
        public b<T> d(wb.c<? extends T> individualProvider) {
            this.f96501a.add(v.a(individualProvider));
            return this;
        }

        public z<T> e() {
            return new z<>(this.f96501a, this.f96502b);
        }

        private b(int individualProviderSize, int collectionProviderSize) {
            this.f96501a = d.e(individualProviderSize);
            this.f96502b = d.e(collectionProviderSize);
        }
    }

    public static <T> b<T> a(int individualProviderSize, int collectionProviderSize) {
        return new b<>(individualProviderSize, collectionProviderSize);
    }

    public static <T> h<Set<T>> b() {
        return (h<Set<T>>) f96497c;
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Set<T> get() {
        int size = this.f96498a.size();
        ArrayList arrayList = new ArrayList(this.f96499b.size());
        int size2 = this.f96499b.size();
        for (int i10 = 0; i10 < size2; i10++) {
            Collection<T> collection = this.f96499b.get(i10).get();
            size += collection.size();
            arrayList.add(collection);
        }
        HashSet hashSetC = d.c(size);
        int size3 = this.f96498a.size();
        for (int i11 = 0; i11 < size3; i11++) {
            T t10 = this.f96498a.get(i11).get();
            t10.getClass();
            hashSetC.add(t10);
        }
        int size4 = arrayList.size();
        for (int i12 = 0; i12 < size4; i12++) {
            for (Object obj : (Collection) arrayList.get(i12)) {
                obj.getClass();
                hashSetC.add(obj);
            }
        }
        return Collections.unmodifiableSet(hashSetC);
    }

    private z(List<t<T>> individualProviders, List<t<Collection<T>>> collectionProviders) {
        this.f96498a = individualProviders;
        this.f96499b = collectionProviders;
    }
}