package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GapComposer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\u000b\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\u0011\u001a\u00020\n*\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a7\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0016\"\b\b\u0000\u0010\u0013*\u00020\u000f\"\b\b\u0001\u0010\u0014*\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a/\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a!\u0010!\u001a\u00020\r*\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b!\u0010\"\u001a!\u0010#\u001a\u00020\r*\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b#\u0010\"\u001a3\u0010(\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\u001f0$2\u0006\u0010 \u001a\u00020\r2\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b(\u0010)\u001a+\u0010,\u001a\u0004\u0018\u00010\u001f*\b\u0012\u0004\u0012\u00020\u001f0$2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\rH\u0002¢\u0006\u0004\b,\u0010-\u001a#\u0010.\u001a\u0004\u0018\u00010\u001f*\b\u0012\u0004\u0012\u00020\u001f0$2\u0006\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010/\u001a)\u0010\u0013\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\u001f0$2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u00100\u001a>\u00103\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\r2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\n01H\u0082\b¢\u0006\u0004\b3\u00104\u001a\u0013\u00106\u001a\u00020\r*\u000205H\u0002¢\u0006\u0004\b6\u00107\u001a\u0013\u00108\u001a\u000205*\u00020\rH\u0002¢\u0006\u0004\b8\u00109\u001a#\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u001e*\u00020:2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>\u001a#\u0010A\u001a\u00020\r*\u00020?2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010@\u001a\u00020\rH\u0002¢\u0006\u0004\bA\u0010B\u001a+\u0010F\u001a\u00020\r*\u00020?2\u0006\u0010C\u001a\u00020\r2\u0006\u0010D\u001a\u00020\r2\u0006\u0010E\u001a\u00020\rH\u0002¢\u0006\u0004\bF\u0010G\"$\u0010K\u001a\u0012\u0012\u0004\u0012\u00020\u001f0Hj\b\u0012\u0004\u0012\u00020\u001f`I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010J\"\u0014\u0010L\u001a\u00020\r8\u0000X\u0080T¢\u0006\u0006\n\u0004\bD\u0010\u0011\"\u0014\u0010N\u001a\u00020\r8\u0000X\u0080T¢\u0006\u0006\n\u0004\bM\u0010\u0011\"\u0018\u0010R\u001a\u00020\u000f*\u00020O8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010Q¨\u0006S"}, d2 = {"Landroidx/compose/runtime/g7;", "Landroidx/compose/runtime/s2;", "r", "(Landroidx/compose/runtime/g7;)Landroidx/compose/runtime/s2;", "Landroidx/compose/runtime/k7;", "s", "(Landroidx/compose/runtime/k7;)Landroidx/compose/runtime/k7;", "Landroidx/compose/runtime/composer/gapbuffer/q;", "Le0/e;", "rememberManager", "", "w", "(Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;)V", "", "index", "", "data", "I", "(Landroidx/compose/runtime/composer/gapbuffer/q;ILjava/lang/Object;)V", "K", "V", "initialCapacity", "Landroidx/compose/runtime/collection/c;", "G", "(I)Landroidx/collection/r2;", "value", "left", "right", "E", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "Landroidx/compose/runtime/f3;", "location", "A", "(Ljava/util/List;I)I", "z", "", "Landroidx/compose/runtime/m6;", "scope", "instance", "F", "(Ljava/util/List;ILandroidx/compose/runtime/m6;Ljava/lang/Object;)V", "start", "end", "B", "(Ljava/util/List;II)Landroidx/compose/runtime/f3;", "J", "(Ljava/util/List;I)Landroidx/compose/runtime/f3;", "(Ljava/util/List;II)V", "Lkotlin/Function1;", "block", "C", "(Ljava/util/List;IILkotlin/jvm/functions/Function1;)V", "", "t", "(Z)I", "q", "(I)Z", "Landroidx/compose/runtime/composer/gapbuffer/n;", "Landroidx/compose/runtime/composer/gapbuffer/e;", "anchor", "u", "(Landroidx/compose/runtime/composer/gapbuffer/n;Landroidx/compose/runtime/composer/gapbuffer/e;)Ljava/util/List;", "Landroidx/compose/runtime/composer/gapbuffer/l;", "root", "y", "(Landroidx/compose/runtime/composer/gapbuffer/l;II)I", "a", "b", "common", "H", "(Landroidx/compose/runtime/composer/gapbuffer/l;III)I", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "Ljava/util/Comparator;", "InvalidationLocationAscending", "rootKey", "c", "nodeKey", "Landroidx/compose/runtime/composer/gapbuffer/i;", "D", "(Landroidx/compose/runtime/composer/gapbuffer/i;)Ljava/lang/Object;", "joinedKey", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGapComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GapComposer.kt\nandroidx/compose/runtime/GapComposerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTable\n*L\n1#1,3423:1\n1395#2,4:3424\n1#3:3428\n191#4,7:3429\n*S KotlinDebug\n*F\n+ 1 GapComposer.kt\nandroidx/compose/runtime/GapComposerKt\n*L\n3232#1:3424,4\n3348#1:3429,7\n*E\n"})
public final class p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Comparator<f3> f30994a = new o2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f30995b = 100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f30996c = 125;

    private static final int A(List<f3> list, int i10) {
        int size = list.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            int iT = Intrinsics.t(list.get(i12).b(), i10);
            if (iT < 0) {
                i11 = i12 + 1;
            } else {
                if (iT <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f3 B(List<f3> list, int i10, int i11) {
        int iZ = z(list, i10);
        if (iZ >= list.size()) {
            return null;
        }
        f3 f3Var = list.get(iZ);
        if (f3Var.b() < i11) {
            return f3Var;
        }
        return null;
    }

    private static final void C(List<f3> list, int i10, int i11, Function1<? super f3, Unit> function1) {
        for (int iZ = z(list, i10); iZ < list.size(); iZ++) {
            f3 f3Var = list.get(iZ);
            if (f3Var.b() >= i11) {
                return;
            }
            function1.invoke(f3Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object D(androidx.compose.runtime.composer.gapbuffer.i iVar) {
        return iVar.e() != null ? new h3(Integer.valueOf(iVar.b()), iVar.e()) : Integer.valueOf(iVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object E(Object obj, Object obj2, Object obj3) {
        h3 h3Var = obj instanceof h3 ? (h3) obj : null;
        if (h3Var == null) {
            return null;
        }
        if (Intrinsics.g(h3Var.e(), obj2) && Intrinsics.g(h3Var.f(), obj3)) {
            return obj;
        }
        Object objE = E(h3Var.e(), obj2, obj3);
        return objE == null ? E(h3Var.f(), obj2, obj3) : objE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(List<f3> list, int i10, m6 m6Var, Object obj) {
        int iA = A(list, i10);
        if (iA < 0) {
            int i11 = -(iA + 1);
            if (!(obj instanceof n1)) {
                obj = null;
            }
            list.add(i11, new f3(m6Var, i10, obj));
            return;
        }
        f3 f3Var = list.get(iA);
        if (!(obj instanceof n1)) {
            f3Var.e(null);
            return;
        }
        Object objA = f3Var.a();
        if (objA == null) {
            f3Var.e(obj);
        } else if (objA instanceof androidx.collection.s2) {
            ((androidx.collection.s2) objA).C(obj);
        } else {
            f3Var.e(androidx.collection.k3.d(objA, obj));
        }
    }

    private static final <K, V> androidx.collection.r2<Object, Object> G(int i10) {
        return new androidx.collection.r2<>(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int H(androidx.compose.runtime.composer.gapbuffer.l lVar, int i10, int i11, int i12) {
        if (i10 != i11) {
            if (i10 == i12 || i11 == i12) {
                return i12;
            }
            if (lVar.X(i10) == i11) {
                return i11;
            }
            if (lVar.X(i11) != i10) {
                if (lVar.X(i10) == lVar.X(i11)) {
                    return lVar.X(i10);
                }
                int iY = y(lVar, i10, i12);
                int iY2 = y(lVar, i11, i12);
                int i13 = iY - iY2;
                for (int i14 = 0; i14 < i13; i14++) {
                    i10 = lVar.X(i10);
                }
                int i15 = iY2 - iY;
                for (int i16 = 0; i16 < i15; i16++) {
                    i11 = lVar.X(i11);
                }
                while (i10 != i11) {
                    i10 = lVar.X(i10);
                    i11 = lVar.X(i11);
                }
                return i10;
            }
        }
        return i10;
    }

    private static final void I(androidx.compose.runtime.composer.gapbuffer.q qVar, int i10, Object obj) {
        Object objL = qVar.L(i10);
        if (obj == objL) {
            return;
        }
        j0.d("Slot table is out of sync (expected " + obj + ", got " + objL + ')');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f3 J(List<f3> list, int i10) {
        int iA = A(list, i10);
        if (iA >= 0) {
            return list.remove(iA);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(List<f3> list, int i10, int i11) {
        int iZ = z(list, i10);
        while (iZ < list.size() && list.get(iZ).b() < i11) {
            list.remove(iZ);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(f3 f3Var, f3 f3Var2) {
        return Intrinsics.t(f3Var.b(), f3Var2.b());
    }

    public static final boolean d(int i10) {
        return i10 != 0;
    }

    public static final int e(boolean z10) {
        return z10 ? 1 : 0;
    }

    public static final androidx.collection.r2 m(int i10) {
        return new androidx.collection.r2(i10);
    }

    private static final boolean q(int i10) {
        return i10 != 0;
    }

    @qd.l
    public static final s2 r(@qd.l g7 g7Var) {
        s2 s2Var = g7Var instanceof s2 ? (s2) g7Var : null;
        if (s2Var != null) {
            return s2Var;
        }
        throw o0.a("Inconsistent composition");
    }

    @qd.l
    public static final k7 s(@qd.l k7 k7Var) {
        if (k7Var == null) {
            k7Var = null;
        }
        if (k7Var != null) {
            return k7Var;
        }
        throw o0.a("Inconsistent composition");
    }

    private static final int t(boolean z10) {
        return z10 ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Object> u(androidx.compose.runtime.composer.gapbuffer.n nVar, androidx.compose.runtime.composer.gapbuffer.e eVar) {
        ArrayList arrayList = new ArrayList();
        androidx.compose.runtime.composer.gapbuffer.l lVarD0 = nVar.D0();
        try {
            v(lVarD0, arrayList, nVar.a0(eVar));
            Unit unit = Unit.f107790a;
            return arrayList;
        } finally {
            lVarD0.e();
        }
    }

    private static final void v(androidx.compose.runtime.composer.gapbuffer.l lVar, List<Object> list, int i10) {
        if (lVar.R(i10)) {
            list.add(lVar.T(i10));
            return;
        }
        int iM = i10 + 1;
        int iM2 = lVar.M(i10) + i10;
        while (iM < iM2) {
            v(lVar, list, iM);
            iM += lVar.M(iM);
        }
    }

    public static final void w(@qd.l final androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l final e0.e eVar) {
        qVar.c0(qVar.i0(), new Function2() { // from class: androidx.compose.runtime.n2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return p2.x(eVar, qVar, ((Integer) obj).intValue(), obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(e0.e eVar, androidx.compose.runtime.composer.gapbuffer.q qVar, int i10, Object obj) {
        if (obj instanceof c0) {
            eVar.b((c0) obj);
        } else if (!(obj instanceof m7)) {
            if (obj instanceof g7) {
                I(qVar, i10, obj);
                eVar.d((g7) obj);
            } else if (obj instanceof m6) {
                I(qVar, i10, obj);
                ((m6) obj).E();
            }
        }
        return Unit.f107790a;
    }

    private static final int y(androidx.compose.runtime.composer.gapbuffer.l lVar, int i10, int i11) {
        int i12 = 0;
        while (i10 > 0 && i10 != i11) {
            i10 = lVar.X(i10);
            i12++;
        }
        return i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int z(List<f3> list, int i10) {
        int iA = A(list, i10);
        return iA < 0 ? -(iA + 1) : iA;
    }
}