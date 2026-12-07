package h3;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import qd.l;

/* JADX INFO: compiled from: Atomics.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\bJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lh3/c;", "T", "", "<init>", "()V", "value", "", "add", "(Ljava/lang/Object;)Z", "remove", "", "iterator", "()Ljava/util/Iterator;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "a", "Ljava/util/concurrent/CopyOnWriteArrayList;", "delegate", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c<T> implements Iterable<T>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final CopyOnWriteArrayList<T> f98338a = new CopyOnWriteArrayList<>();

    public final boolean add(T t10) {
        return this.f98338a.add(t10);
    }

    @Override // java.lang.Iterable
    @l
    public Iterator<T> iterator() {
        Iterator<T> it = this.f98338a.iterator();
        Intrinsics.o(it, "iterator(...)");
        return it;
    }

    public final boolean remove(T t10) {
        return this.f98338a.remove(t10);
    }
}