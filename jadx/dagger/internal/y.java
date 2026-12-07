package dagger.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: SetBuilder.java */
/* JADX INFO: loaded from: classes7.dex */
public final class y<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f96495b = "Set contributions cannot be null";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<T> f96496a;

    private y(int estimatedSize) {
        this.f96496a = new ArrayList(estimatedSize);
    }

    public static <T> y<T> d(int estimatedSize) {
        return new y<>(estimatedSize);
    }

    public y<T> a(T t10) {
        List<T> list = this.f96496a;
        s.c(t10, "Set contributions cannot be null");
        list.add(t10);
        return this;
    }

    public y<T> b(Collection<? extends T> collection) {
        Iterator<? extends T> it = collection.iterator();
        while (it.hasNext()) {
            s.c(it.next(), "Set contributions cannot be null");
        }
        this.f96496a.addAll(collection);
        return this;
    }

    public Set<T> c() {
        return this.f96496a.isEmpty() ? Collections.EMPTY_SET : this.f96496a.size() == 1 ? Collections.singleton(this.f96496a.get(0)) : Collections.unmodifiableSet(new HashSet(this.f96496a));
    }
}