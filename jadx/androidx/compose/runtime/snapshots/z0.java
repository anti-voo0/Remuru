package androidx.compose.runtime.snapshots;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SnapshotStateMap.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0010&\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0010\b\"\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B5\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u0011\u0010\rJ$\u0010\u0015\u001a\u00028\u0002\"\u0004\b\u0002\u0010\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00020\u0013H\u0084\b¢\u0006\u0004\b\u0015\u0010\u0016R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR)\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\"\u0010%\u001a\u00020\u001f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R0\u0010+\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(\"\u0004\b)\u0010*R0\u0010.\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010'\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*¨\u0006/"}, d2 = {"Landroidx/compose/runtime/snapshots/z0;", "K", "V", "", "Landroidx/compose/runtime/snapshots/k0;", "map", "", "", "iterator", "<init>", "(Landroidx/compose/runtime/snapshots/k0;Ljava/util/Iterator;)V", "", "remove", "()V", "", "hasNext", "()Z", "c", "T", "Lkotlin/Function0;", "block", "j", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "a", "Landroidx/compose/runtime/snapshots/k0;", "g", "()Landroidx/compose/runtime/snapshots/k0;", "b", "Ljava/util/Iterator;", "e", "()Ljava/util/Iterator;", "", "I", "h", "()I", "m", "(I)V", "modification", "d", "Ljava/util/Map$Entry;", "()Ljava/util/Map$Entry;", "l", "(Ljava/util/Map$Entry;)V", "current", "i", "n", "next", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotStateMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/StateMapMutableIterator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,416:1\n360#1,4:417\n1#2:421\n1#2:422\n*S KotlinDebug\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/StateMapMutableIterator\n*L\n341#1:417,4\n341#1:421\n*E\n"})
abstract class z0<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final k0<K, V> f31356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Iterator<Map.Entry<K, V>> f31357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f31358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Map.Entry<? extends K, ? extends V> f31359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private Map.Entry<? extends K, ? extends V> f31360e;

    /* JADX WARN: Multi-variable type inference failed */
    public z0(@qd.l k0<K, V> k0Var, @qd.l Iterator<? extends Map.Entry<? extends K, ? extends V>> it) {
        this.f31356a = k0Var;
        this.f31357b = it;
        this.f31358c = k0Var.m();
        c();
    }

    protected final void c() {
        this.f31359d = this.f31360e;
        this.f31360e = this.f31357b.hasNext() ? this.f31357b.next() : null;
    }

    @qd.m
    protected final Map.Entry<K, V> d() {
        return this.f31359d;
    }

    @qd.l
    public final Iterator<Map.Entry<K, V>> e() {
        return this.f31357b;
    }

    @qd.l
    public final k0<K, V> g() {
        return this.f31356a;
    }

    protected final int h() {
        return this.f31358c;
    }

    public final boolean hasNext() {
        return this.f31360e != null;
    }

    @qd.m
    protected final Map.Entry<K, V> i() {
        return this.f31360e;
    }

    protected final <T> T j(@qd.l Function0<? extends T> function0) {
        if (this.f31356a.m() != this.f31358c) {
            throw new ConcurrentModificationException();
        }
        T tInvoke = function0.invoke();
        this.f31358c = this.f31356a.m();
        return tInvoke;
    }

    protected final void l(@qd.m Map.Entry<? extends K, ? extends V> entry) {
        this.f31359d = entry;
    }

    protected final void m(int i10) {
        this.f31358c = i10;
    }

    protected final void n(@qd.m Map.Entry<? extends K, ? extends V> entry) {
        this.f31360e = entry;
    }

    public final void remove() {
        if (this.f31356a.m() != this.f31358c) {
            throw new ConcurrentModificationException();
        }
        Map.Entry<? extends K, ? extends V> entry = this.f31359d;
        if (entry == null) {
            throw new IllegalStateException();
        }
        this.f31356a.remove(entry.getKey());
        this.f31359d = null;
        Unit unit = Unit.f107790a;
        this.f31358c = this.f31356a.m();
    }
}