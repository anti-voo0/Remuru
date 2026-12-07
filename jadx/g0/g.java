package g0;

import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.z5;
import java.util.Arrays;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PersistentVector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010*\n\u0002\b\f\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B7\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJE\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012JA\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0019JI\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ=\u0010\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0001\u0010 J5\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\"JA\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u001bH\u0002¢\u0006\u0004\b$\u0010%J?\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u001bH\u0002¢\u0006\u0004\b&\u0010%J\u001f\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010(JA\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b*\u0010+J\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b,\u0010-J%\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b,\u0010.J\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u00100J)\u00104\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020201H\u0016¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\b\u0012\u0004\u0012\u00028\u000006H\u0016¢\u0006\u0004\b7\u00108J\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00028\u0000092\u0006\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b:\u0010;J\u0018\u0010<\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b<\u0010=J%\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b>\u0010.R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010@R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010\u000eR\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010B¨\u0006E"}, d2 = {"Lg0/g;", "E", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "Lg0/d;", "", "", "root", "tail", "", "size", "rootShift", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;II)V", "F", "()I", "filledTail", "newTail", "x", "([Ljava/lang/Object;[Ljava/lang/Object;[Ljava/lang/Object;)Lg0/g;", "shift", "z", "([Ljava/lang/Object;I[Ljava/lang/Object;)[Ljava/lang/Object;", "tailIndex", "element", "s", "([Ljava/lang/Object;ILjava/lang/Object;)Lg0/g;", "index", "Lg0/f;", "elementCarry", "q", "([Ljava/lang/Object;IILjava/lang/Object;Lg0/f;)[Ljava/lang/Object;", "rootSize", "([Ljava/lang/Object;III)Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "w", "([Ljava/lang/Object;II)Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "tailCarry", "t", "([Ljava/lang/Object;IILg0/f;)[Ljava/lang/Object;", "B", "n", "(I)[Ljava/lang/Object;", "e", "G", "([Ljava/lang/Object;IILjava/lang/Object;)[Ljava/lang/Object;", "add", "(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "(ILjava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "Y2", "(I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "Lkotlin/Function1;", "", "predicate", "k", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "Lg0/i;", "o", "()Lg0/i;", "", "listIterator", "(I)Ljava/util/ListIterator;", "get", "(I)Ljava/lang/Object;", "set", "d", "[Ljava/lang/Object;", "f", "I", "c", "g", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nPersistentVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersistentVector.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVector\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,328:1\n34#2,4:329\n1#3:333\n*S KotlinDebug\n*F\n+ 1 PersistentVector.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVector\n*L\n30#1:329,4\n*E\n"})
public final class g<E> extends d<E> implements androidx.compose.runtime.external.kotlinx.collections.immutable.g<E> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f96748h = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Object[] f96749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Object[] f96750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f96751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f96752g;

    public g(@qd.l Object[] objArr, @qd.l Object[] objArr2, int i10, int i11) {
        this.f96749d = objArr;
        this.f96750e = objArr2;
        this.f96751f = i10;
        this.f96752g = i11;
        if (!(c() > 32)) {
            z5.d("Trie-based persistent vector should have at least 33 elements, got " + c());
        }
        int length = objArr2.length;
    }

    private final Object[] B(Object[] objArr, int i10, int i11, f fVar) {
        Object[] objArrCopyOf;
        int iA = o.a(i11, i10);
        if (i10 == 0) {
            if (iA == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                Intrinsics.o(objArrCopyOf, "copyOf(...)");
            }
            ArraysKt.B0(objArr, objArrCopyOf, iA, iA + 1, 32);
            objArrCopyOf[31] = fVar.a();
            fVar.b(objArr[iA]);
            return objArrCopyOf;
        }
        int iA2 = objArr[31] == null ? o.a(F() - 1, i10) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        Intrinsics.o(objArrCopyOf2, "copyOf(...)");
        int i12 = i10 - 5;
        int i13 = iA + 1;
        if (i13 <= iA2) {
            while (true) {
                Object obj = objArrCopyOf2[iA2];
                Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iA2] = B((Object[]) obj, i12, 0, fVar);
                if (iA2 == i13) {
                    break;
                }
                iA2--;
            }
        }
        Object obj2 = objArrCopyOf2[iA];
        Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iA] = B((Object[]) obj2, i12, i11, fVar);
        return objArrCopyOf2;
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.g<E> E(Object[] objArr, int i10, int i11, int i12) {
        int iC = c() - i10;
        if (iC == 1) {
            return w(objArr, i10, i11);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f96750e, 32);
        Intrinsics.o(objArrCopyOf, "copyOf(...)");
        int i13 = iC - 1;
        if (i12 < i13) {
            ArraysKt.B0(this.f96750e, objArrCopyOf, i12, i12 + 1, iC);
        }
        objArrCopyOf[i13] = null;
        return new g(objArr, objArrCopyOf, (i10 + iC) - 1, i11);
    }

    private final int F() {
        return o.d(c());
    }

    private final Object[] G(Object[] objArr, int i10, int i11, Object obj) {
        int iA = o.a(i11, i10);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        Intrinsics.o(objArrCopyOf, "copyOf(...)");
        if (i10 == 0) {
            objArrCopyOf[iA] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iA];
        Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf[iA] = G((Object[]) obj2, i10 - 5, i11, obj);
        return objArrCopyOf;
    }

    private final Object[] n(int i10) {
        if (F() <= i10) {
            return this.f96750e;
        }
        Object[] objArr = this.f96749d;
        for (int i11 = this.f96752g; i11 > 0; i11 -= 5) {
            Object[] objArr2 = objArr[o.a(i10, i11)];
            Intrinsics.n(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
        return objArr;
    }

    private final Object[] q(Object[] objArr, int i10, int i11, Object obj, f fVar) {
        Object[] objArrCopyOf;
        int iA = o.a(i11, i10);
        if (i10 == 0) {
            if (iA == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                Intrinsics.o(objArrCopyOf, "copyOf(...)");
            }
            ArraysKt.B0(objArr, objArrCopyOf, iA + 1, iA, 31);
            fVar.b(objArr[31]);
            objArrCopyOf[iA] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        Intrinsics.o(objArrCopyOf2, "copyOf(...)");
        int i12 = i10 - 5;
        Object obj2 = objArr[iA];
        Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iA] = q((Object[]) obj2, i12, i11, obj, fVar);
        while (true) {
            iA++;
            if (iA >= 32 || objArrCopyOf2[iA] == null) {
                break;
            }
            Object obj3 = objArr[iA];
            Intrinsics.n(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf2[iA] = q((Object[]) obj3, i12, 0, fVar.a(), fVar);
        }
        return objArrCopyOf2;
    }

    private final g<E> s(Object[] objArr, int i10, Object obj) {
        int iC = c() - F();
        Object[] objArrCopyOf = Arrays.copyOf(this.f96750e, 32);
        Intrinsics.o(objArrCopyOf, "copyOf(...)");
        if (iC < 32) {
            ArraysKt.B0(this.f96750e, objArrCopyOf, i10 + 1, i10, iC);
            objArrCopyOf[i10] = obj;
            return new g<>(objArr, objArrCopyOf, c() + 1, this.f96752g);
        }
        Object[] objArr2 = this.f96750e;
        Object obj2 = objArr2[31];
        ArraysKt.B0(objArr2, objArrCopyOf, i10 + 1, i10, iC - 1);
        objArrCopyOf[i10] = obj;
        return x(objArr, objArrCopyOf, o.c(obj2));
    }

    private final Object[] t(Object[] objArr, int i10, int i11, f fVar) {
        Object[] objArrT;
        int iA = o.a(i11, i10);
        if (i10 == 5) {
            fVar.b(objArr[iA]);
            objArrT = null;
        } else {
            Object obj = objArr[iA];
            Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrT = t((Object[]) obj, i10 - 5, i11, fVar);
        }
        if (objArrT == null && iA == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        Intrinsics.o(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[iA] = objArrT;
        return objArrCopyOf;
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.g<E> w(Object[] objArr, int i10, int i11) {
        if (i11 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                Intrinsics.o(objArr, "copyOf(...)");
            }
            return new m(objArr);
        }
        f fVar = new f(null);
        Object[] objArrT = t(objArr, i11, i10 - 1, fVar);
        Intrinsics.m(objArrT);
        Object objA = fVar.a();
        Intrinsics.n(objA, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) objA;
        if (objArrT[1] != null) {
            return new g(objArrT, objArr2, i10, i11);
        }
        Object obj = objArrT[0];
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return new g((Object[]) obj, objArr2, i10, i11 - 5);
    }

    private final g<E> x(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int iC = c() >> 5;
        int i10 = this.f96752g;
        if (iC <= (1 << i10)) {
            return new g<>(z(objArr, i10, objArr2), objArr3, c() + 1, this.f96752g);
        }
        Object[] objArrC = o.c(objArr);
        int i11 = this.f96752g + 5;
        return new g<>(z(objArrC, i11, objArr2), objArr3, c() + 1, i11);
    }

    private final Object[] z(Object[] objArr, int i10, Object[] objArr2) {
        Object[] objArrCopyOf;
        int iA = o.a(c() - 1, i10);
        if (objArr != null) {
            objArrCopyOf = Arrays.copyOf(objArr, 32);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
        } else {
            objArrCopyOf = new Object[32];
        }
        if (i10 == 5) {
            objArrCopyOf[iA] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[iA] = z((Object[]) objArrCopyOf[iA], i10 - 5, objArr2);
        return objArrCopyOf;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.g
    @qd.l
    public androidx.compose.runtime.external.kotlinx.collections.immutable.g<E> Y2(int i10) {
        i0.e.a(i10, c());
        int iF = F();
        return i10 >= iF ? E(this.f96749d, iF, this.f96752g, i10 - iF) : E(B(this.f96749d, this.f96752g, i10, new f(this.f96750e[0])), iF, this.f96752g, 0);
    }

    @Override // java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.g
    @qd.l
    public androidx.compose.runtime.external.kotlinx.collections.immutable.g<E> add(int i10, E e10) {
        i0.e.b(i10, c());
        if (i10 == c()) {
            return add((Object) e10);
        }
        int iF = F();
        if (i10 >= iF) {
            return s(this.f96749d, i10 - iF, e10);
        }
        f fVar = new f(null);
        return s(q(this.f96749d, this.f96752g, i10, e10, fVar), 0, fVar.a());
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int c() {
        return this.f96751f;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public E get(int i10) {
        i0.e.a(i10, c());
        return (E) n(i10)[i10 & 31];
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    @qd.l
    public ListIterator<E> listIterator(int i10) {
        i0.e.b(i10, c());
        return new j(this.f96749d, this.f96750e, i10, c(), (this.f96752g / 5) + 1);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.g, androidx.compose.runtime.external.kotlinx.collections.immutable.f
    @qd.l
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public i<E> builder() {
        return new i<>(this, this.f96749d, this.f96750e, this.f96752g);
    }

    @Override // kotlin.collections.AbstractList, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.g
    @qd.l
    public androidx.compose.runtime.external.kotlinx.collections.immutable.g<E> set(int i10, E e10) {
        i0.e.a(i10, c());
        if (F() > i10) {
            return new g(G(this.f96749d, this.f96752g, i10, e10), this.f96750e, c(), this.f96752g);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f96750e, 32);
        Intrinsics.o(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10 & 31] = e10;
        return new g(this.f96749d, objArrCopyOf, c(), this.f96752g);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.f
    @qd.l
    public androidx.compose.runtime.external.kotlinx.collections.immutable.g<E> k(@qd.l Function1<? super E, Boolean> function1) {
        i<E> iVarBuilder = builder();
        iVarBuilder.e0(function1);
        return iVarBuilder.build();
    }

    @Override // java.util.Collection, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.f
    @qd.l
    public androidx.compose.runtime.external.kotlinx.collections.immutable.g<E> add(E e10) {
        int iC = c() - F();
        if (iC < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(this.f96750e, 32);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            objArrCopyOf[iC] = e10;
            return new g(this.f96749d, objArrCopyOf, c() + 1, this.f96752g);
        }
        return x(this.f96749d, this.f96750e, o.c(e10));
    }
}