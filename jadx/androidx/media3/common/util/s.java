package androidx.media3.common.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: CopyOnWriteMultiset.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class s<E> implements Iterable<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f49004a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private final Map<E, Integer> f49005b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private Set<E> f49006c = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private List<E> f49007d = Collections.EMPTY_LIST;

    public void b(E e10) {
        synchronized (this.f49004a) {
            try {
                ArrayList arrayList = new ArrayList(this.f49007d);
                arrayList.add(e10);
                this.f49007d = Collections.unmodifiableList(arrayList);
                Integer num = this.f49005b.get(e10);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.f49006c);
                    hashSet.add(e10);
                    this.f49006c = Collections.unmodifiableSet(hashSet);
                }
                this.f49005b.put(e10, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c(E e10) {
        synchronized (this.f49004a) {
            try {
                Integer num = this.f49005b.get(e10);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f49007d);
                arrayList.remove(e10);
                this.f49007d = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.f49005b.remove(e10);
                    HashSet hashSet = new HashSet(this.f49006c);
                    hashSet.remove(e10);
                    this.f49006c = Collections.unmodifiableSet(hashSet);
                } else {
                    this.f49005b.put(e10, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Set<E> d() {
        Set<E> set;
        synchronized (this.f49004a) {
            set = this.f49006c;
        }
        return set;
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.f49004a) {
            it = this.f49007d.iterator();
        }
        return it;
    }

    public int o4(E e10) {
        int iIntValue;
        synchronized (this.f49004a) {
            try {
                iIntValue = this.f49005b.containsKey(e10) ? this.f49005b.get(e10).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }
}