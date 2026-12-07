package androidx.compose.runtime.snapshots;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: compiled from: SnapshotStateSet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0006\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\u000e\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\fH\u0082\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u000bJ\u0010\u0010\u0012\u001a\u00020\u0011H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR$\u0010!\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001f\u0010 R$\u0010\u0014\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\u0015\"\u0004\b$\u0010 R\"\u0010*\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010&\u001a\u0004\b\"\u0010'\"\u0004\b(\u0010)¨\u0006+"}, d2 = {"Landroidx/compose/runtime/snapshots/f1;", "T", "", "Landroidx/compose/runtime/snapshots/SnapshotStateSet;", "set", "", "iterator", "<init>", "(Landroidx/compose/runtime/snapshots/SnapshotStateSet;Ljava/util/Iterator;)V", "", "a", "()V", "Lkotlin/Function0;", "block", "h", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "m", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "remove", "Landroidx/compose/runtime/snapshots/SnapshotStateSet;", "g", "()Landroidx/compose/runtime/snapshots/SnapshotStateSet;", "b", "Ljava/util/Iterator;", "c", "()Ljava/util/Iterator;", "Ljava/lang/Object;", "i", "(Ljava/lang/Object;)V", "current", "d", "e", "l", "", "I", "()I", "j", "(I)V", "modification", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSnapshotStateSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateSet.kt\nandroidx/compose/runtime/snapshots/StateSetIterator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,255:1\n245#1,2:256\n1#2:258\n1#2:259\n*S KotlinDebug\n*F\n+ 1 SnapshotStateSet.kt\nandroidx/compose/runtime/snapshots/StateSetIterator\n*L\n228#1:256,2\n228#1:258\n*E\n"})
public final class f1<T> implements Iterator<T>, KMutableIterator {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f31206f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final SnapshotStateSet<T> f31207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Iterator<T> f31208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private T f31209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private T f31210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f31211e;

    /* JADX WARN: Multi-variable type inference failed */
    public f1(@qd.l SnapshotStateSet<T> snapshotStateSet, @qd.l Iterator<? extends T> it) {
        this.f31207a = snapshotStateSet;
        this.f31208b = it;
        this.f31211e = s0.e(snapshotStateSet);
        a();
    }

    private final void a() {
        this.f31209c = this.f31210d;
        this.f31210d = this.f31208b.hasNext() ? this.f31208b.next() : null;
    }

    private final <T> T h(Function0<? extends T> function0) {
        m();
        T tInvoke = function0.invoke();
        this.f31211e = s0.e(this.f31207a);
        return tInvoke;
    }

    private final void m() {
        if (s0.e(this.f31207a) != this.f31211e) {
            throw new ConcurrentModificationException();
        }
    }

    @qd.m
    public final T b() {
        return this.f31209c;
    }

    @qd.l
    public final Iterator<T> c() {
        return this.f31208b;
    }

    public final int d() {
        return this.f31211e;
    }

    @qd.m
    public final T e() {
        return this.f31210d;
    }

    @qd.l
    public final SnapshotStateSet<T> g() {
        return this.f31207a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f31210d != null;
    }

    public final void i(@qd.m T t10) {
        this.f31209c = t10;
    }

    public final void j(int i10) {
        this.f31211e = i10;
    }

    public final void l(@qd.m T t10) {
        this.f31210d = t10;
    }

    @Override // java.util.Iterator
    public T next() {
        m();
        a();
        T t10 = this.f31209c;
        if (t10 != null) {
            return t10;
        }
        throw new IllegalStateException();
    }

    @Override // java.util.Iterator
    public void remove() {
        m();
        T t10 = this.f31209c;
        if (t10 == null) {
            throw new IllegalStateException();
        }
        this.f31207a.remove(t10);
        this.f31209c = null;
        Unit unit = Unit.f107790a;
        this.f31211e = s0.e(this.f31207a);
    }
}