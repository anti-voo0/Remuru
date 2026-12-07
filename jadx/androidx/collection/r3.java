package androidx.collection;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SparseArrayCompat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a<\u0010\u0006\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\n\b\u0001\u0010\u0001*\u0004\u0018\u00018\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u0001H\u0082\b¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\n\u0010\u0007\u001a'\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\f\u0010\r\u001a2\u0010\u0011\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0080\b¢\u0006\u0004\b\u0011\u0010\u0012\u001a(\u0010\u0014\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0013\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b\u0014\u0010\r\u001a0\u0010\u0016\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b\u0016\u0010\u0017\u001a2\u0010\u0018\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b\u0018\u0010\u0007\u001a8\u0010\u001b\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010\u001d\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a0\u0010\u001f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b\u001f\u0010 \u001a0\u0010\"\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u000e\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002H\u0080\b¢\u0006\u0004\b\"\u0010#\u001a2\u0010$\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b$\u0010\u0007\u001a \u0010%\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0080\b¢\u0006\u0004\b%\u0010&\u001a \u0010'\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0080\b¢\u0006\u0004\b'\u0010(\u001a(\u0010)\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0013\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b)\u0010*\u001a(\u0010+\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0013\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b+\u0010\t\u001a0\u0010,\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b,\u0010 \u001a(\u0010-\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b-\u0010*\u001a(\u0010.\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u000f\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b.\u0010/\u001a(\u00100\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b0\u00101\u001a(\u00102\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u000f\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b2\u00103\u001a \u00104\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0080\b¢\u0006\u0004\b4\u0010\u001e\u001a0\u00105\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b5\u0010 \u001a \u00107\u001a\u000206\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0080\b¢\u0006\u0004\b7\u00108\"\u0014\u0010;\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006<"}, d2 = {"E", "T", "Landroidx/collection/q3;", "", "key", "defaultValue", "A", "(Landroidx/collection/q3;ILjava/lang/Object;)Ljava/lang/Object;", "g", "(Landroidx/collection/q3;I)Ljava/lang/Object;", "h", "", "p", "(Landroidx/collection/q3;I)V", "", "value", "", "q", "(Landroidx/collection/q3;ILjava/lang/Object;)Z", "index", "r", "size", "s", "(Landroidx/collection/q3;II)V", "t", "oldValue", "newValue", "u", "(Landroidx/collection/q3;ILjava/lang/Object;Ljava/lang/Object;)Z", "z", "(Landroidx/collection/q3;)V", "m", "(Landroidx/collection/q3;ILjava/lang/Object;)V", "other", "n", "(Landroidx/collection/q3;Landroidx/collection/q3;)V", "o", "w", "(Landroidx/collection/q3;)I", "k", "(Landroidx/collection/q3;)Z", "l", "(Landroidx/collection/q3;I)I", "y", "v", "i", "j", "(Landroidx/collection/q3;Ljava/lang/Object;)I", "e", "(Landroidx/collection/q3;I)Z", "f", "(Landroidx/collection/q3;Ljava/lang/Object;)Z", "d", "c", "", "x", "(Landroidx/collection/q3;)Ljava/lang/String;", "a", "Ljava/lang/Object;", "DELETED", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSparseArrayCompat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SparseArrayCompat.kt\nandroidx/collection/SparseArrayCompatKt\n+ 2 CollectionPlatformUtils.jvm.kt\nandroidx/collection/CollectionPlatformUtils\n*L\n1#1,498:1\n217#1,6:499\n217#1,6:505\n327#1,30:511\n327#1,30:541\n422#1,9:572\n24#2:571\n*S KotlinDebug\n*F\n+ 1 SparseArrayCompat.kt\nandroidx/collection/SparseArrayCompatKt\n*L\n229#1:499,6\n235#1:505,6\n361#1:511,30\n369#1:541,30\n440#1:572,9\n399#1:571\n*E\n"})
public final class r3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Object f6185a = new Object();

    private static final <E, T extends E> T A(q3<E> q3Var, int i10, T t10) {
        T t11;
        int iA = r.a.a(q3Var.f6174b, q3Var.f6176d, i10);
        return (iA < 0 || (t11 = (T) q3Var.f6175c[iA]) == f6185a) ? t10 : t11;
    }

    public static final <E> void c(@qd.l q3<E> q3Var, int i10, E e10) {
        Intrinsics.p(q3Var, "<this>");
        int i11 = q3Var.f6176d;
        if (i11 != 0 && i10 <= q3Var.f6174b[i11 - 1]) {
            q3Var.n(i10, e10);
            return;
        }
        if (q3Var.f6173a && i11 >= q3Var.f6174b.length) {
            z(q3Var);
        }
        int i12 = q3Var.f6176d;
        if (i12 >= q3Var.f6174b.length) {
            int iE = r.a.e(i12 + 1);
            int[] iArrCopyOf = Arrays.copyOf(q3Var.f6174b, iE);
            Intrinsics.o(iArrCopyOf, "copyOf(...)");
            q3Var.f6174b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(q3Var.f6175c, iE);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            q3Var.f6175c = objArrCopyOf;
        }
        q3Var.f6174b[i12] = i10;
        q3Var.f6175c[i12] = e10;
        q3Var.f6176d = i12 + 1;
    }

    public static final <E> void d(@qd.l q3<E> q3Var) {
        Intrinsics.p(q3Var, "<this>");
        int i10 = q3Var.f6176d;
        Object[] objArr = q3Var.f6175c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        q3Var.f6176d = 0;
        q3Var.f6173a = false;
    }

    public static final <E> boolean e(@qd.l q3<E> q3Var, int i10) {
        Intrinsics.p(q3Var, "<this>");
        return q3Var.j(i10) >= 0;
    }

    public static final <E> boolean f(@qd.l q3<E> q3Var, E e10) {
        Intrinsics.p(q3Var, "<this>");
        if (q3Var.f6173a) {
            z(q3Var);
        }
        int i10 = q3Var.f6176d;
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                i11 = -1;
                break;
            }
            if (q3Var.f6175c[i11] == e10) {
                break;
            }
            i11++;
        }
        return i11 >= 0;
    }

    @qd.m
    public static final <E> E g(@qd.l q3<E> q3Var, int i10) {
        E e10;
        Intrinsics.p(q3Var, "<this>");
        int iA = r.a.a(q3Var.f6174b, q3Var.f6176d, i10);
        if (iA < 0 || (e10 = (E) q3Var.f6175c[iA]) == f6185a) {
            return null;
        }
        return e10;
    }

    public static final <E> E h(@qd.l q3<E> q3Var, int i10, E e10) {
        E e11;
        Intrinsics.p(q3Var, "<this>");
        int iA = r.a.a(q3Var.f6174b, q3Var.f6176d, i10);
        return (iA < 0 || (e11 = (E) q3Var.f6175c[iA]) == f6185a) ? e10 : e11;
    }

    public static final <E> int i(@qd.l q3<E> q3Var, int i10) {
        Intrinsics.p(q3Var, "<this>");
        if (q3Var.f6173a) {
            z(q3Var);
        }
        return r.a.a(q3Var.f6174b, q3Var.f6176d, i10);
    }

    public static final <E> int j(@qd.l q3<E> q3Var, E e10) {
        Intrinsics.p(q3Var, "<this>");
        if (q3Var.f6173a) {
            z(q3Var);
        }
        int i10 = q3Var.f6176d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (q3Var.f6175c[i11] == e10) {
                return i11;
            }
        }
        return -1;
    }

    public static final <E> boolean k(@qd.l q3<E> q3Var) {
        Intrinsics.p(q3Var, "<this>");
        return q3Var.x() == 0;
    }

    public static final <E> int l(@qd.l q3<E> q3Var, int i10) {
        Intrinsics.p(q3Var, "<this>");
        if (q3Var.f6173a) {
            z(q3Var);
        }
        return q3Var.f6174b[i10];
    }

    public static final <E> void m(@qd.l q3<E> q3Var, int i10, E e10) {
        Intrinsics.p(q3Var, "<this>");
        int iA = r.a.a(q3Var.f6174b, q3Var.f6176d, i10);
        if (iA >= 0) {
            q3Var.f6175c[iA] = e10;
            return;
        }
        int i11 = ~iA;
        int i12 = q3Var.f6176d;
        if (i11 < i12) {
            Object[] objArr = q3Var.f6175c;
            if (objArr[i11] == f6185a) {
                q3Var.f6174b[i11] = i10;
                objArr[i11] = e10;
                return;
            }
        }
        if (q3Var.f6173a && i12 >= q3Var.f6174b.length) {
            z(q3Var);
            i11 = ~r.a.a(q3Var.f6174b, q3Var.f6176d, i10);
        }
        int i13 = q3Var.f6176d;
        if (i13 >= q3Var.f6174b.length) {
            int iE = r.a.e(i13 + 1);
            int[] iArrCopyOf = Arrays.copyOf(q3Var.f6174b, iE);
            Intrinsics.o(iArrCopyOf, "copyOf(...)");
            q3Var.f6174b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(q3Var.f6175c, iE);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            q3Var.f6175c = objArrCopyOf;
        }
        int i14 = q3Var.f6176d;
        if (i14 - i11 != 0) {
            int[] iArr = q3Var.f6174b;
            int i15 = i11 + 1;
            ArraysKt.z0(iArr, iArr, i15, i11, i14);
            Object[] objArr2 = q3Var.f6175c;
            ArraysKt.B0(objArr2, objArr2, i15, i11, q3Var.f6176d);
        }
        q3Var.f6174b[i11] = i10;
        q3Var.f6175c[i11] = e10;
        q3Var.f6176d++;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> void n(@qd.l q3<E> q3Var, @qd.l q3<? extends E> other) {
        Intrinsics.p(q3Var, "<this>");
        Intrinsics.p(other, "other");
        int iX = other.x();
        for (int i10 = 0; i10 < iX; i10++) {
            int iM = other.m(i10);
            E eY = other.y(i10);
            int iA = r.a.a(q3Var.f6174b, q3Var.f6176d, iM);
            if (iA >= 0) {
                q3Var.f6175c[iA] = eY;
            } else {
                int i11 = ~iA;
                int i12 = q3Var.f6176d;
                if (i11 < i12) {
                    Object[] objArr = q3Var.f6175c;
                    if (objArr[i11] == f6185a) {
                        q3Var.f6174b[i11] = iM;
                        objArr[i11] = eY;
                    } else {
                        if (q3Var.f6173a && i12 >= q3Var.f6174b.length) {
                            z(q3Var);
                            i11 = ~r.a.a(q3Var.f6174b, q3Var.f6176d, iM);
                        }
                        int i13 = q3Var.f6176d;
                        if (i13 >= q3Var.f6174b.length) {
                            int iE = r.a.e(i13 + 1);
                            int[] iArrCopyOf = Arrays.copyOf(q3Var.f6174b, iE);
                            Intrinsics.o(iArrCopyOf, "copyOf(...)");
                            q3Var.f6174b = iArrCopyOf;
                            Object[] objArrCopyOf = Arrays.copyOf(q3Var.f6175c, iE);
                            Intrinsics.o(objArrCopyOf, "copyOf(...)");
                            q3Var.f6175c = objArrCopyOf;
                        }
                        int i14 = q3Var.f6176d;
                        if (i14 - i11 != 0) {
                            int[] iArr = q3Var.f6174b;
                            int i15 = i11 + 1;
                            ArraysKt.z0(iArr, iArr, i15, i11, i14);
                            Object[] objArr2 = q3Var.f6175c;
                            ArraysKt.B0(objArr2, objArr2, i15, i11, q3Var.f6176d);
                        }
                        q3Var.f6174b[i11] = iM;
                        q3Var.f6175c[i11] = eY;
                        q3Var.f6176d++;
                    }
                }
            }
        }
    }

    @qd.m
    public static final <E> E o(@qd.l q3<E> q3Var, int i10, E e10) {
        Intrinsics.p(q3Var, "<this>");
        E e11 = (E) g(q3Var, i10);
        if (e11 == null) {
            int iA = r.a.a(q3Var.f6174b, q3Var.f6176d, i10);
            if (iA >= 0) {
                q3Var.f6175c[iA] = e10;
                return e11;
            }
            int i11 = ~iA;
            int i12 = q3Var.f6176d;
            if (i11 < i12) {
                Object[] objArr = q3Var.f6175c;
                if (objArr[i11] == f6185a) {
                    q3Var.f6174b[i11] = i10;
                    objArr[i11] = e10;
                    return e11;
                }
            }
            if (q3Var.f6173a && i12 >= q3Var.f6174b.length) {
                z(q3Var);
                i11 = ~r.a.a(q3Var.f6174b, q3Var.f6176d, i10);
            }
            int i13 = q3Var.f6176d;
            if (i13 >= q3Var.f6174b.length) {
                int iE = r.a.e(i13 + 1);
                int[] iArrCopyOf = Arrays.copyOf(q3Var.f6174b, iE);
                Intrinsics.o(iArrCopyOf, "copyOf(...)");
                q3Var.f6174b = iArrCopyOf;
                Object[] objArrCopyOf = Arrays.copyOf(q3Var.f6175c, iE);
                Intrinsics.o(objArrCopyOf, "copyOf(...)");
                q3Var.f6175c = objArrCopyOf;
            }
            int i14 = q3Var.f6176d;
            if (i14 - i11 != 0) {
                int[] iArr = q3Var.f6174b;
                int i15 = i11 + 1;
                ArraysKt.z0(iArr, iArr, i15, i11, i14);
                Object[] objArr2 = q3Var.f6175c;
                ArraysKt.B0(objArr2, objArr2, i15, i11, q3Var.f6176d);
            }
            q3Var.f6174b[i11] = i10;
            q3Var.f6175c[i11] = e10;
            q3Var.f6176d++;
        }
        return e11;
    }

    public static final <E> void p(@qd.l q3<E> q3Var, int i10) {
        Intrinsics.p(q3Var, "<this>");
        int iA = r.a.a(q3Var.f6174b, q3Var.f6176d, i10);
        if (iA >= 0) {
            Object[] objArr = q3Var.f6175c;
            Object obj = objArr[iA];
            Object obj2 = f6185a;
            if (obj != obj2) {
                objArr[iA] = obj2;
                q3Var.f6173a = true;
            }
        }
    }

    public static final <E> boolean q(@qd.l q3<E> q3Var, int i10, @qd.m Object obj) {
        Intrinsics.p(q3Var, "<this>");
        int iJ = q3Var.j(i10);
        if (iJ < 0 || !Intrinsics.g(obj, q3Var.y(iJ))) {
            return false;
        }
        q3Var.s(iJ);
        return true;
    }

    public static final <E> void r(@qd.l q3<E> q3Var, int i10) {
        Intrinsics.p(q3Var, "<this>");
        Object[] objArr = q3Var.f6175c;
        Object obj = objArr[i10];
        Object obj2 = f6185a;
        if (obj != obj2) {
            objArr[i10] = obj2;
            q3Var.f6173a = true;
        }
    }

    public static final <E> void s(@qd.l q3<E> q3Var, int i10, int i11) {
        Intrinsics.p(q3Var, "<this>");
        int iMin = Math.min(i11, i10 + i11);
        while (i10 < iMin) {
            q3Var.s(i10);
            i10++;
        }
    }

    @qd.m
    public static final <E> E t(@qd.l q3<E> q3Var, int i10, E e10) {
        Intrinsics.p(q3Var, "<this>");
        int iJ = q3Var.j(i10);
        if (iJ < 0) {
            return null;
        }
        Object[] objArr = q3Var.f6175c;
        E e11 = (E) objArr[iJ];
        objArr[iJ] = e10;
        return e11;
    }

    public static final <E> boolean u(@qd.l q3<E> q3Var, int i10, E e10, E e11) {
        Intrinsics.p(q3Var, "<this>");
        int iJ = q3Var.j(i10);
        if (iJ < 0 || !Intrinsics.g(q3Var.f6175c[iJ], e10)) {
            return false;
        }
        q3Var.f6175c[iJ] = e11;
        return true;
    }

    public static final <E> void v(@qd.l q3<E> q3Var, int i10, E e10) {
        Intrinsics.p(q3Var, "<this>");
        if (q3Var.f6173a) {
            z(q3Var);
        }
        q3Var.f6175c[i10] = e10;
    }

    public static final <E> int w(@qd.l q3<E> q3Var) {
        Intrinsics.p(q3Var, "<this>");
        if (q3Var.f6173a) {
            z(q3Var);
        }
        return q3Var.f6176d;
    }

    @qd.l
    public static final <E> String x(@qd.l q3<E> q3Var) {
        Intrinsics.p(q3Var, "<this>");
        if (q3Var.x() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(q3Var.f6176d * 28);
        sb2.append('{');
        int i10 = q3Var.f6176d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(q3Var.m(i11));
            sb2.append(org.objectweb.asm.signature.b.f117579d);
            E eY = q3Var.y(i11);
            if (eY != q3Var) {
                sb2.append(eY);
            } else {
                sb2.append("(this Map)");
            }
        }
        return c.a(sb2, '}', "toString(...)");
    }

    public static final <E> E y(@qd.l q3<E> q3Var, int i10) {
        Intrinsics.p(q3Var, "<this>");
        if (q3Var.f6173a) {
            z(q3Var);
        }
        Object[] objArr = q3Var.f6175c;
        if (i10 < objArr.length) {
            return (E) objArr[i10];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <E> void z(q3<E> q3Var) {
        int i10 = q3Var.f6176d;
        int[] iArr = q3Var.f6174b;
        Object[] objArr = q3Var.f6175c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f6185a) {
                if (i12 != i11) {
                    iArr[i11] = iArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        q3Var.f6173a = false;
        q3Var.f6176d = i11;
    }
}