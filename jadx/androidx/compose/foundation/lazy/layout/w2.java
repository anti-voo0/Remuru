package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IntervalList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0082\b¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00028\u0000¢\u0006\u0004\b\u0013\u0010\u0014J9\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0018\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0004\u0012\u00020\u000b0\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\tR \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR$\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00058\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\u0019\u0010 \u001a\u0004\b!\u0010\"R\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010#¨\u0006%"}, d2 = {"Landroidx/compose/foundation/lazy/layout/w2;", "T", "Landroidx/compose/foundation/lazy/layout/p;", "<init>", "()V", "", "itemIndex", "Landroidx/compose/foundation/lazy/layout/p$a;", "f", "(I)Landroidx/compose/foundation/lazy/layout/p$a;", "index", "", "d", "(I)V", "", "e", "(Landroidx/compose/foundation/lazy/layout/p$a;I)Z", "size", "value", "c", "(ILjava/lang/Object;)V", "fromIndex", "toIndex", "Lkotlin/Function1;", "block", "b", "(IILkotlin/jvm/functions/Function1;)V", "get", "Landroidx/compose/runtime/collection/d;", "a", "Landroidx/compose/runtime/collection/d;", "intervals", "I", "m", "()I", "Landroidx/compose/foundation/lazy/layout/p$a;", "lastInterval", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nIntervalList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntervalList.kt\nandroidx/compose/foundation/lazy/layout/MutableIntervalList\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,204:1\n165#1,4:212\n165#1,4:216\n165#1,4:226\n1107#2:205\n1085#2,2:206\n97#3,4:208\n97#3,4:220\n472#4:224\n472#4:225\n472#4:230\n1#5:231\n*S KotlinDebug\n*F\n+ 1 IntervalList.kt\nandroidx/compose/foundation/lazy/layout/MutableIntervalList\n*L\n133#1:212,4\n134#1:216,4\n150#1:226,4\n94#1:205\n94#1:206,2\n112#1:208,4\n135#1:220,4\n140#1:224\n142#1:225\n159#1:230\n*E\n"})
public final class w2<T> implements p<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f11681d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<p.a<T>> f11682a = new androidx.compose.runtime.collection.d<>(new p.a[16], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private p.a<? extends T> f11684c;

    private final void d(int i10) {
        if (i10 < 0 || i10 >= this.f11683b) {
            StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Index ", i10, ", size ");
            sbA.append(this.f11683b);
            androidx.compose.foundation.internal.g.k(sbA.toString());
        }
    }

    private final boolean e(p.a<? extends T> aVar, int i10) {
        return i10 < aVar.a() + aVar.b() && aVar.b() <= i10;
    }

    private final p.a<T> f(int i10) {
        p.a<? extends T> aVar = this.f11684c;
        if (aVar != null && e(aVar, i10)) {
            return aVar;
        }
        androidx.compose.runtime.collection.d<p.a<T>> dVar = this.f11682a;
        p.a aVar2 = (p.a<? extends T>) dVar.f29587a[q.b(dVar, i10)];
        this.f11684c = aVar2;
        return aVar2;
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    public void b(int i10, int i11, @qd.l Function1<? super p.a<? extends T>, Unit> function1) {
        if (i10 < 0 || i10 >= this.f11683b) {
            StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Index ", i10, ", size ");
            sbA.append(this.f11683b);
            androidx.compose.foundation.internal.g.k(sbA.toString());
        }
        if (i11 < 0 || i11 >= this.f11683b) {
            StringBuilder sbA2 = androidx.camera.camera2.internal.o3.a("Index ", i11, ", size ");
            sbA2.append(this.f11683b);
            androidx.compose.foundation.internal.g.k(sbA2.toString());
        }
        if (!(i11 >= i10)) {
            androidx.compose.foundation.internal.g.g("toIndex (" + i11 + ") should be not smaller than fromIndex (" + i10 + ')');
        }
        int iB = q.b(this.f11682a, i10);
        int iB2 = this.f11682a.f29587a[iB].b();
        while (iB2 <= i11) {
            p.a<T> aVar = this.f11682a.f29587a[iB];
            function1.invoke(aVar);
            iB2 += aVar.a();
            iB++;
        }
    }

    public final void c(int i10, T t10) {
        if (!(i10 >= 0)) {
            androidx.compose.foundation.internal.g.g("size should be >=0");
        }
        if (i10 == 0) {
            return;
        }
        p.a<T> aVar = new p.a<>(this.f11683b, i10, t10);
        this.f11683b += i10;
        this.f11682a.add(aVar);
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    @qd.l
    public p.a<T> get(int i10) {
        if (i10 < 0 || i10 >= this.f11683b) {
            StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Index ", i10, ", size ");
            sbA.append(this.f11683b);
            androidx.compose.foundation.internal.g.k(sbA.toString());
        }
        return f(i10);
    }

    @Override // androidx.compose.foundation.lazy.layout.p
    public int m() {
        return this.f11683b;
    }
}