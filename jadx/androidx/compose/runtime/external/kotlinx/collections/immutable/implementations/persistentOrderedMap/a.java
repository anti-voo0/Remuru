package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: PersistentOrderedMap.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\bB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\tJ\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\fR\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u001a\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0019R\u0011\u0010\u001b\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0019¨\u0006\u001c"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/a;", "V", "", "value", "previous", "next", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "(Ljava/lang/Object;)V", "(Ljava/lang/Object;Ljava/lang/Object;)V", "newValue", "h", "(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/a;", "newPrevious", "g", "newNext", "f", "a", "Ljava/lang/Object;", "e", "()Ljava/lang/Object;", "b", "d", "c", "", "()Z", "hasNext", "hasPrevious", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class a<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f30359d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V f30360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final Object f30361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final Object f30362c;

    public a(V v10, @qd.m Object obj, @qd.m Object obj2) {
        this.f30360a = v10;
        this.f30361b = obj;
        this.f30362c = obj2;
    }

    public final boolean a() {
        return this.f30362c != i0.c.f98396a;
    }

    public final boolean b() {
        return this.f30361b != i0.c.f98396a;
    }

    @qd.m
    public final Object c() {
        return this.f30362c;
    }

    @qd.m
    public final Object d() {
        return this.f30361b;
    }

    public final V e() {
        return this.f30360a;
    }

    @qd.l
    public final a<V> f(@qd.m Object obj) {
        return new a<>(this.f30360a, this.f30361b, obj);
    }

    @qd.l
    public final a<V> g(@qd.m Object obj) {
        return new a<>(this.f30360a, obj, this.f30362c);
    }

    @qd.l
    public final a<V> h(V v10) {
        return new a<>(v10, this.f30361b, this.f30362c);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(V v10) {
        i0.c cVar = i0.c.f98396a;
        this(v10, cVar, cVar);
    }

    public a(V v10, @qd.m Object obj) {
        this(v10, obj, i0.c.f98396a);
    }
}