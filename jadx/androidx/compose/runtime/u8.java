package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DerivedState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a*\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\u0082\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a)\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a7\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a0\u0010\u0016\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00132\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0082\b¢\u0006\u0004\b\u0016\u0010\u0017\u001a,\u0010\u001a\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u00132\u0006\u0010\u0018\u001a\u00020\u00102\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0080\b¢\u0006\u0004\b\u001a\u0010\u001b\"\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e\" \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001e¨\u0006!"}, d2 = {"T", "Lkotlin/Function1;", "Landroidx/compose/runtime/internal/m0;", "block", "g", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lkotlin/Function0;", "calculation", "Landroidx/compose/runtime/d9;", "d", "(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;", "Landroidx/compose/runtime/r8;", "policy", "c", "(Landroidx/compose/runtime/r8;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;", "Landroidx/compose/runtime/collection/d;", "Landroidx/compose/runtime/o1;", "b", "()Landroidx/compose/runtime/collection/d;", "R", "Landroidx/compose/runtime/n1;", "derivedState", "e", "(Landroidx/compose/runtime/n1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "observer", "", "f", "(Landroidx/compose/runtime/o1;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/runtime/internal/w0;", "a", "Landroidx/compose/runtime/internal/w0;", "calculationBlockNestedLevel", "derivedStateObservers", "runtime"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/compose/runtime/SnapshotStateKt")
@SourceDebugExtension({"SMAP\nDerivedState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DerivedState.kt\nandroidx/compose/runtime/SnapshotStateKt__DerivedStateKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,410:1\n1#2:411\n1086#3:412\n424#4,8:413\n424#4,8:421\n44#4:429\n*S KotlinDebug\n*F\n+ 1 DerivedState.kt\nandroidx/compose/runtime/SnapshotStateKt__DerivedStateKt\n*L\n379#1:412\n383#1:413,8\n387#1:421,8\n407#1:429\n*E\n"})
final /* synthetic */ class u8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.internal.w0<androidx.compose.runtime.internal.m0> f31474a = new androidx.compose.runtime.internal.w0<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.internal.w0<androidx.compose.runtime.collection.d<o1>> f31475b = new androidx.compose.runtime.internal.w0<>();

    @qd.l
    public static final androidx.compose.runtime.collection.d<o1> b() {
        androidx.compose.runtime.internal.w0<androidx.compose.runtime.collection.d<o1>> w0Var = f31475b;
        androidx.compose.runtime.collection.d<o1> dVar = (androidx.compose.runtime.collection.d) w0Var.a();
        if (dVar != null) {
            return dVar;
        }
        androidx.compose.runtime.collection.d<o1> dVar2 = new androidx.compose.runtime.collection.d<>(new o1[0], 0);
        w0Var.b(dVar2);
        return dVar2;
    }

    @androidx.compose.runtime.snapshots.v0
    @qd.l
    public static final <T> d9<T> c(@qd.l r8<T> r8Var, @qd.l Function0<? extends T> function0) {
        return new m1(function0, r8Var);
    }

    @androidx.compose.runtime.snapshots.v0
    @qd.l
    public static final <T> d9<T> d(@qd.l Function0<? extends T> function0) {
        return new m1(function0, null);
    }

    private static final <R> R e(n1<?> n1Var, Function0<? extends R> function0) {
        androidx.compose.runtime.collection.d<o1> dVarB = b();
        Object[] objArr = dVarB.f29587a;
        int iJ = dVarB.J();
        int i10 = 0;
        for (int i11 = 0; i11 < iJ; i11++) {
            ((o1) objArr[i11]).b(n1Var);
        }
        try {
            return function0.invoke();
        } finally {
            Object[] objArr2 = dVarB.f29587a;
            int iJ2 = dVarB.J();
            while (i10 < iJ2) {
                ((o1) objArr2[i10]).a(n1Var);
                i10++;
            }
        }
    }

    public static final <R> void f(@qd.l o1 o1Var, @qd.l Function0<? extends R> function0) {
        androidx.compose.runtime.collection.d<o1> dVarB = b();
        try {
            dVarB.add(o1Var);
            function0.invoke();
        } finally {
            dVarB.g0(dVarB.J() - 1);
        }
    }

    private static final <T> T g(Function1<? super androidx.compose.runtime.internal.m0, ? extends T> function1) {
        androidx.compose.runtime.internal.w0<androidx.compose.runtime.internal.m0> w0Var = f31474a;
        androidx.compose.runtime.internal.m0 m0Var = (androidx.compose.runtime.internal.m0) w0Var.a();
        if (m0Var == null) {
            m0Var = new androidx.compose.runtime.internal.m0(0);
            w0Var.b(m0Var);
        }
        return function1.invoke(m0Var);
    }
}