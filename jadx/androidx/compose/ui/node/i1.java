package androidx.compose.ui.node;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MutableVectorWithMutationTracking.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\r\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0015\u001a\u00020\u00062\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0013H\u0086\b¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0086\b¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\fH\u0086\n¢\u0006\u0004\b\u001a\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0012\u0010#\u001a\u00020\f8Æ\u0002¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Landroidx/compose/ui/node/i1;", "T", "", "Landroidx/compose/runtime/collection/d;", "vector", "Lkotlin/Function0;", "", "onVectorMutated", "<init>", "(Landroidx/compose/runtime/collection/d;Lkotlin/jvm/functions/Function0;)V", "c", "()V", "", "index", "element", "a", "(ILjava/lang/Object;)V", "i", "(I)Ljava/lang/Object;", "Lkotlin/Function1;", "block", "d", "(Lkotlin/jvm/functions/Function1;)V", "", "b", "()Ljava/util/List;", "e", "Landroidx/compose/runtime/collection/d;", "h", "()Landroidx/compose/runtime/collection/d;", "Lkotlin/jvm/functions/Function0;", "f", "()Lkotlin/jvm/functions/Function0;", "g", "()I", "size", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nMutableVectorWithMutationTracking.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutableVectorWithMutationTracking.kt\nandroidx/compose/ui/node/MutableVectorWithMutationTracking\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,52:1\n1#2:53\n424#3,8:54\n472#3:62\n*S KotlinDebug\n*F\n+ 1 MutableVectorWithMutationTracking.kt\nandroidx/compose/ui/node/MutableVectorWithMutationTracking\n*L\n46#1:54,8\n50#1:62\n*E\n"})
public final class i1<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f34611c = androidx.compose.runtime.collection.d.f29586d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<T> f34612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f34613b;

    public i1(@qd.l androidx.compose.runtime.collection.d<T> dVar, @qd.l Function0<Unit> function0) {
        this.f34612a = dVar;
        this.f34613b = function0;
    }

    public final void a(int i10, T t10) {
        this.f34612a.add(i10, t10);
        this.f34613b.invoke();
    }

    @qd.l
    public final List<T> b() {
        return this.f34612a.i();
    }

    public final void c() {
        this.f34612a.clear();
        this.f34613b.invoke();
    }

    public final void d(@qd.l Function1<? super T, Unit> function1) {
        androidx.compose.runtime.collection.d<T> dVar = this.f34612a;
        Object[] objArr = dVar.f29587a;
        int iJ = dVar.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            function1.invoke(objArr[i10]);
        }
    }

    public final T e(int i10) {
        return (T) this.f34612a.f29587a[i10];
    }

    @qd.l
    public final Function0<Unit> f() {
        return this.f34613b;
    }

    public final int g() {
        return this.f34612a.J();
    }

    @qd.l
    public final androidx.compose.runtime.collection.d<T> h() {
        return this.f34612a;
    }

    public final T i(int i10) {
        T t10 = (T) this.f34612a.g0(i10);
        this.f34613b.invoke();
        return t10;
    }
}