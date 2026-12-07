package androidx.compose.runtime.snapshots;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* JADX INFO: compiled from: SnapshotStateList.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u000eJ\u0010\u0010\u0018\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u000bJ\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001eR\u0016\u0010!\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0016\u0010#\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001e¨\u0006$"}, d2 = {"Landroidx/compose/runtime/snapshots/w0;", "T", "", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "list", "", "offset", "<init>", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;I)V", "", "b", "()V", "", "hasPrevious", "()Z", "nextIndex", "()I", "previous", "()Ljava/lang/Object;", "previousIndex", "element", "add", "(Ljava/lang/Object;)V", "hasNext", "next", "remove", "set", "a", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "I", "index", "c", "lastRequested", "d", "structure", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSnapshotStateList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateList.kt\nandroidx/compose/runtime/snapshots/StateListIterator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,511:1\n1#2:512\n*E\n"})
public final class w0<T> implements ListIterator<T>, KMutableListIterator {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f31341e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final SnapshotStateList<T> f31342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f31343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f31344c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f31345d;

    public w0(@qd.l SnapshotStateList<T> snapshotStateList, int i10) {
        this.f31342a = snapshotStateList;
        this.f31343b = i10 - 1;
        this.f31345d = j0.l(snapshotStateList);
    }

    private final void b() {
        if (j0.l(this.f31342a) != this.f31345d) {
            throw new ConcurrentModificationException();
        }
    }

    @qd.l
    public final SnapshotStateList<T> a() {
        return this.f31342a;
    }

    @Override // java.util.ListIterator
    public void add(T t10) {
        b();
        this.f31342a.add(this.f31343b + 1, t10);
        this.f31344c = -1;
        this.f31343b++;
        this.f31345d = j0.l(this.f31342a);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f31343b < this.f31342a.m() - 1;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f31343b >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public T next() {
        b();
        int i10 = this.f31343b + 1;
        this.f31344c = i10;
        j0.t(i10, this.f31342a.m());
        T t10 = this.f31342a.get(i10);
        this.f31343b = i10;
        return t10;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f31343b + 1;
    }

    @Override // java.util.ListIterator
    public T previous() {
        b();
        j0.t(this.f31343b, this.f31342a.m());
        int i10 = this.f31343b;
        this.f31344c = i10;
        this.f31343b--;
        return this.f31342a.get(i10);
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f31343b;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        b();
        this.f31342a.n(this.f31344c);
        this.f31343b--;
        this.f31344c = -1;
        this.f31345d = j0.l(this.f31342a);
    }

    @Override // java.util.ListIterator
    public void set(T t10) {
        b();
        int i10 = this.f31344c;
        if (i10 < 0) {
            j0.c();
            throw null;
        }
        this.f31342a.set(i10, t10);
        this.f31345d = j0.l(this.f31342a);
    }
}