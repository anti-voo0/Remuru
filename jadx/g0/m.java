package g0;

import androidx.compose.runtime.external.kotlinx.collections.immutable.g;
import androidx.compose.runtime.internal.y0;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SmallPersistentVector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010*\n\u0002\b\u000b\b\u0001\u0018\u0000 /*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u00010B\u0017\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u001a\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u001cJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u001dJ\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000 H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\t2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\t2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b%\u0010$J\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&2\u0006\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b'\u0010(J\u0018\u0010)\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b)\u0010*J%\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b+\u0010\u001dR\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\n\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010.¨\u00061"}, d2 = {"Lg0/m;", "E", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/c;", "Lg0/d;", "", "", "buffer", "<init>", "([Ljava/lang/Object;)V", "", "size", "o", "(I)[Ljava/lang/Object;", "element", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "add", "(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "", "elements", "addAll", "(Ljava/util/Collection;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "Lkotlin/Function1;", "", "predicate", "k", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "index", "c", "(ILjava/util/Collection;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "(ILjava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "Y2", "(I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g$a;", "builder", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/g$a;", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "", "listIterator", "(I)Ljava/util/ListIterator;", "get", "(I)Ljava/lang/Object;", "set", "d", "[Ljava/lang/Object;", "()I", "e", "a", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSmallPersistentVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmallPersistentVector.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/SmallPersistentVector\n+ 2 extensions.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/ExtensionsKt\n*L\n1#1,161:1\n41#2:162\n41#2:163\n*S KotlinDebug\n*F\n+ 1 SmallPersistentVector.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/SmallPersistentVector\n*L\n48#1:162\n91#1:163\n*E\n"})
public final class m<E> extends d<E> implements androidx.compose.runtime.external.kotlinx.collections.immutable.c<E> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f96774f = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Object[] f96776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f96773e = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final m f96775g = new m(new Object[0]);

    /* JADX INFO: compiled from: SmallPersistentVector.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lg0/m$a;", "", "<init>", "()V", "Lg0/m;", "", "EMPTY", "Lg0/m;", "a", "()Lg0/m;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final m a() {
            return m.f96775g;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public m(@qd.l Object[] objArr) {
        this.f96776d = objArr;
        int length = objArr.length;
    }

    private final Object[] o(int i10) {
        return new Object[i10];
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.g
    @qd.l
    public androidx.compose.runtime.external.kotlinx.collections.immutable.g<E> Y2(int i10) {
        i0.e.a(i10, c());
        if (c() == 1) {
            return f96775g;
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f96776d, c() - 1);
        Intrinsics.o(objArrCopyOf, "copyOf(...)");
        ArraysKt.B0(this.f96776d, objArrCopyOf, i10, i10 + 1, c());
        return new m(objArrCopyOf);
    }

    @Override // java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.g
    @qd.l
    public androidx.compose.runtime.external.kotlinx.collections.immutable.g<E> add(int i10, E e10) {
        i0.e.b(i10, c());
        if (i10 == c()) {
            return add((Object) e10);
        }
        if (c() < 32) {
            Object[] objArr = new Object[c() + 1];
            ArraysKt.K0(this.f96776d, objArr, 0, 0, i10, 6, null);
            ArraysKt.B0(this.f96776d, objArr, i10 + 1, i10, c());
            objArr[i10] = e10;
            return new m(objArr);
        }
        Object[] objArr2 = this.f96776d;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
        Intrinsics.o(objArrCopyOf, "copyOf(...)");
        ArraysKt.B0(this.f96776d, objArrCopyOf, i10 + 1, i10, c() - 1);
        objArrCopyOf[i10] = e10;
        return new g(objArrCopyOf, o.c(this.f96776d[31]), c() + 1, 0);
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int c() {
        return this.f96776d.length;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public E get(int i10) {
        i0.e.a(i10, c());
        return (E) this.f96776d[i10];
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public int indexOf(Object obj) {
        return ArraysKt.ag(this.f96776d, obj);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        return ArraysKt.ei(this.f96776d, obj);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    @qd.l
    public ListIterator<E> listIterator(int i10) {
        i0.e.b(i10, c());
        return new e(this.f96776d, i10, c());
    }

    @Override // kotlin.collections.AbstractList, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.g
    @qd.l
    public androidx.compose.runtime.external.kotlinx.collections.immutable.g<E> set(int i10, E e10) {
        i0.e.a(i10, c());
        Object[] objArr = this.f96776d;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.o(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10] = e10;
        return new m(objArrCopyOf);
    }

    @Override // g0.d, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.g
    @qd.l
    public androidx.compose.runtime.external.kotlinx.collections.immutable.g<E> addAll(int i10, @qd.l Collection<? extends E> collection) {
        i0.e.b(i10, this.f96776d.length);
        if (collection.size() + this.f96776d.length > 32) {
            i iVar = (i) builder();
            iVar.addAll(i10, collection);
            return iVar.build();
        }
        Object[] objArr = new Object[collection.size() + this.f96776d.length];
        int i11 = i10;
        ArraysKt.K0(this.f96776d, objArr, 0, 0, i11, 6, null);
        ArraysKt.B0(this.f96776d, objArr, collection.size() + i11, i11, this.f96776d.length);
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            objArr[i11] = it.next();
            i11++;
        }
        return new m(objArr);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.f
    @qd.l
    public g.a<E> builder() {
        return new i(this, null, this.f96776d, 0);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.f
    @qd.l
    public androidx.compose.runtime.external.kotlinx.collections.immutable.g<E> k(@qd.l Function1<? super E, Boolean> function1) {
        Object[] objArrCopyOf = this.f96776d;
        int iC = c();
        int iC2 = c();
        boolean z10 = false;
        for (int i10 = 0; i10 < iC2; i10++) {
            Object obj = this.f96776d[i10];
            if (function1.invoke(obj).booleanValue()) {
                if (!z10) {
                    Object[] objArr = this.f96776d;
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    Intrinsics.o(objArrCopyOf, "copyOf(...)");
                    z10 = true;
                    iC = i10;
                }
            } else if (z10) {
                objArrCopyOf[iC] = obj;
                iC++;
            }
        }
        return iC == c() ? this : iC == 0 ? f96775g : new m(ArraysKt.l1(objArrCopyOf, 0, iC));
    }

    @Override // g0.d, java.util.Collection, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.f
    @qd.l
    public androidx.compose.runtime.external.kotlinx.collections.immutable.g<E> addAll(@qd.l Collection<? extends E> collection) {
        if (collection.size() + this.f96776d.length <= 32) {
            Object[] objArr = this.f96776d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            int length = this.f96776d.length;
            Iterator<? extends E> it = collection.iterator();
            while (it.hasNext()) {
                objArrCopyOf[length] = it.next();
                length++;
            }
            return new m(objArrCopyOf);
        }
        i iVar = (i) builder();
        iVar.addAll(collection);
        return iVar.build();
    }

    @Override // java.util.Collection, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.f
    @qd.l
    public androidx.compose.runtime.external.kotlinx.collections.immutable.g<E> add(E e10) {
        if (c() < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(this.f96776d, c() + 1);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            objArrCopyOf[c()] = e10;
            return new m(objArrCopyOf);
        }
        return new g(this.f96776d, o.c(e10), c() + 1, 0);
    }
}