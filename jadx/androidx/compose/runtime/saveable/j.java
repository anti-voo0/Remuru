package androidx.compose.runtime.saveable;

import androidx.compose.runtime.e5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.r8;
import androidx.compose.runtime.saveable.g0;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y1;
import androidx.media3.exoplayer.i5;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: RememberSaveable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u001ac\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u0002\"\u0004\u0018\u00010\u00002\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a?\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u0002\"\u0004\u0018\u00010\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001aU\u0010\u000e\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u0002\"\u0004\u0018\u00010\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a]\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u00012\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u0002\"\u0004\u0018\u00010\u00002\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001ai\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u00012\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u0002\"\u0004\u0018\u00010\u00002\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aE\u0010\u0017\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0011\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00110\u0004\"\u0004\b\u0000\u0010\u00012\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u0004H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001d\u0010\u001c\u001a\u00020\u001b*\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001e\u0010\u001f\"\u0014\u0010#\u001a\u00020 8\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"", "T", "", "inputs", "Landroidx/compose/runtime/saveable/d0;", "saver", "", "key", "Lkotlin/Function0;", "init", "k", "([Ljava/lang/Object;Landroidx/compose/runtime/saveable/d0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Ljava/lang/Object;", "m", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;", "l", "([Ljava/lang/Object;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;", "stateSaver", "Landroidx/compose/runtime/e5;", "j", "([Ljava/lang/Object;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/e5;", "i", "([Ljava/lang/Object;Landroidx/compose/runtime/saveable/d0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/e5;", "inner", "f", "(Landroidx/compose/runtime/saveable/d0;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/runtime/saveable/w;", "value", "", "o", "(Landroidx/compose/runtime/saveable/w;Ljava/lang/Object;)V", "e", "(Ljava/lang/Object;)Ljava/lang/String;", "", "a", "I", "MaxSupportedRadix", "runtime-saveable"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRememberSaveable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RememberSaveable.kt\nandroidx/compose/runtime/saveable/RememberSaveableKt\n+ 2 CompositeKeyHashCode.jvmAndAndroid.kt\nandroidx/compose/runtime/CompositeKeyHashCode_jvmKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,386:1\n29#2:387\n75#3:388\n1047#4,3:389\n1050#4,3:393\n1047#4,6:396\n1#5:392\n*S KotlinDebug\n*F\n+ 1 RememberSaveable.kt\nandroidx/compose/runtime/saveable/RememberSaveableKt\n*L\n87#1:387\n91#1:388\n93#1:389,3\n93#1:393,3\n101#1:396,6\n*E\n"})
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f31127a = 36;

    public static Unit b(m mVar, d0 d0Var, w wVar, String str, Object obj, Object[] objArr) {
        mVar.e(d0Var, wVar, str, obj, objArr);
        return Unit.f107790a;
    }

    @qd.l
    public static final String e(@qd.l Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    @qd.l
    public static final <T> d0<e5<T>, e5<Object>> f(@qd.l final d0<T, ? extends Object> d0Var) {
        Intrinsics.n(d0Var, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver, kotlin.Any>");
        return new g0.a(new Function2() { // from class: androidx.compose.runtime.saveable.g
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return j.g(d0Var, (h0) obj, (e5) obj2);
            }
        }, new Function1() { // from class: androidx.compose.runtime.saveable.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return j.h(d0Var, (e5) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e5 g(d0 d0Var, h0 h0Var, e5 e5Var) {
        if (!(e5Var instanceof androidx.compose.runtime.snapshots.f0)) {
            throw new IllegalArgumentException("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()");
        }
        androidx.compose.runtime.snapshots.f0 f0Var = (androidx.compose.runtime.snapshots.f0) e5Var;
        Object objA = d0Var.a(h0Var, f0Var.getValue());
        if (objA == null) {
            return null;
        }
        r8 r8VarG = f0Var.g();
        Intrinsics.n(r8VarG, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<kotlin.Any?>");
        return t8.k(objA, r8VarG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e5 h(d0 d0Var, e5 e5Var) {
        Object objB;
        if (!(e5Var instanceof androidx.compose.runtime.snapshots.f0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        androidx.compose.runtime.snapshots.f0 f0Var = (androidx.compose.runtime.snapshots.f0) e5Var;
        if (f0Var.getValue() != 0) {
            T value = f0Var.getValue();
            Intrinsics.m(value);
            objB = d0Var.b(value);
        } else {
            objB = null;
        }
        r8 r8VarG = f0Var.g();
        Intrinsics.n(r8VarG, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver?>");
        return t8.k(objB, r8VarG);
    }

    @k0(endOffset = 11478, key = -202053668, startOffset = 11183)
    @qd.l
    @Deprecated(message = " 'rememberSaveable' with a custom 'key' is no longer supported. It bypasses positional scoping, leading to state bugs and inconsistent behavior (e.g., unintentional state sharing or loss, issues in nested LazyLayouts). Please remove the 'key' parameter to use positional scoping for consistent, locally-scoped state. See https://r.android.com/3610053 for details.")
    @androidx.compose.runtime.q
    public static final <T> e5<T> i(@qd.l Object[] objArr, @qd.l d0<T, ? extends Object> d0Var, @qd.m String str, @qd.l Function0<? extends e5<T>> function0, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 4) != 0) {
            str = null;
        }
        String str2 = str;
        if (j0.G()) {
            j0.Q(-202053668, i10, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:243)");
        }
        e5<T> e5Var = (e5) k(Arrays.copyOf(objArr, objArr.length), f(d0Var), str2, function0, h0Var, i10 & 8064, 0);
        if (j0.G()) {
            j0.P();
        }
        return e5Var;
    }

    @k0(endOffset = 9489, key = -746165481, startOffset = 9218)
    @qd.l
    @androidx.compose.runtime.q
    public static final <T> e5<T> j(@qd.l Object[] objArr, @qd.l d0<T, ? extends Object> d0Var, @qd.l Function0<? extends e5<T>> function0, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-746165481, i10, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:203)");
        }
        e5<T> e5Var = (e5) k(Arrays.copyOf(objArr, objArr.length), f(d0Var), null, function0, h0Var, ((i10 << 3) & 7168) | i5.R0, 0);
        if (j0.G()) {
            j0.P();
        }
        return e5Var;
    }

    @k0(endOffset = 4661, key = 441892779, startOffset = 3632)
    @qd.l
    @Deprecated(message = " 'rememberSaveable' with a custom 'key' is no longer supported. It bypasses positional scoping, leading to state bugs and inconsistent behavior (e.g., unintentional state sharing or loss, issues in nested LazyLayouts). Please remove the 'key' parameter to use positional scoping for consistent, locally-scoped state. See https://r.android.com/3610053 for details.")
    @androidx.compose.runtime.q
    public static final <T> T k(@qd.l Object[] objArr, @qd.m d0<T, ? extends Object> d0Var, @qd.m String str, @qd.l Function0<? extends T> function0, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        Object[] objArr2;
        final T t10;
        Object objF;
        if ((i11 & 2) != 0) {
            d0Var = g0.f();
        }
        final d0<T, ? extends Object> d0Var2 = d0Var;
        int i12 = i11 & 4;
        T tInvoke = null;
        if (i12 != 0) {
            str = null;
        }
        if (j0.G()) {
            j0.Q(441892779, i10, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:79)");
        }
        long jL = androidx.compose.runtime.a0.l(h0Var, 0);
        if (str == null || str.length() == 0) {
            int i13 = f31127a;
            CharsKt.a(i13);
            str = Long.toString(jL, i13);
            Intrinsics.o(str, "toString(...)");
        }
        final String str2 = str;
        Intrinsics.n(d0Var2, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        final w wVar = (w) h0Var.f0(z.g());
        Object objR0 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR0 == aVar.a()) {
            if (wVar != null && (objF = wVar.f(str2)) != null) {
                tInvoke = d0Var2.b(objF);
            }
            if (tInvoke == null) {
                tInvoke = function0.invoke();
            }
            objArr2 = objArr;
            Object mVar = new m(d0Var2, wVar, str2, tInvoke, objArr2);
            h0Var.h0(mVar);
            objR0 = mVar;
        } else {
            objArr2 = objArr;
        }
        final m mVar2 = (m) objR0;
        Object objC = mVar2.c(objArr2);
        if (objC == null) {
            objC = function0.invoke();
        }
        boolean zT0 = h0Var.t0(mVar2) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.t0(d0Var2)) || (i10 & 48) == 32) | h0Var.t0(wVar) | h0Var.M(str2) | h0Var.t0(objC) | h0Var.t0(objArr2);
        Object objR02 = h0Var.r0();
        if (zT0 || objR02 == aVar.a()) {
            final Object[] objArr3 = objArr2;
            t10 = (T) objC;
            Object obj = new Function0() { // from class: androidx.compose.runtime.saveable.i
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    mVar2.e(d0Var2, wVar, str2, t10, objArr3);
                    return Unit.f107790a;
                }
            };
            h0Var.h0(obj);
            objR02 = obj;
        } else {
            t10 = (T) objC;
        }
        y1.m((Function0) objR02, h0Var, 0);
        if (j0.G()) {
            j0.P();
        }
        return t10;
    }

    @k0(endOffset = 8224, key = 674689872, startOffset = 8004)
    @qd.l
    @androidx.compose.runtime.q
    public static final <T> T l(@qd.l Object[] objArr, @qd.l d0<T, ? extends Object> d0Var, @qd.l Function0<? extends T> function0, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(674689872, i10, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:175)");
        }
        T t10 = (T) k(Arrays.copyOf(objArr, objArr.length), d0Var, null, function0, h0Var, (i10 & org.objectweb.asm.w.Y1) | i5.R0 | ((i10 << 3) & 7168), 0);
        if (j0.G()) {
            j0.P();
        }
        return t10;
    }

    @k0(endOffset = 6382, key = 1564532345, startOffset = 6197)
    @qd.l
    @androidx.compose.runtime.q
    public static final <T> T m(@qd.l Object[] objArr, @qd.l Function0<? extends T> function0, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(1564532345, i10, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:135)");
        }
        T t10 = (T) k(Arrays.copyOf(objArr, objArr.length), g0.f(), null, function0, h0Var, ((i10 << 6) & 7168) | i5.R0, 0);
        if (j0.G()) {
            j0.P();
        }
        return t10;
    }

    private static final Unit n(m mVar, d0 d0Var, w wVar, String str, Object obj, Object[] objArr) {
        mVar.e(d0Var, wVar, str, obj, objArr);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(w wVar, Object obj) {
        String strE;
        if (obj == null || wVar.a(obj)) {
            return;
        }
        if (obj instanceof androidx.compose.runtime.snapshots.f0) {
            androidx.compose.runtime.snapshots.f0 f0Var = (androidx.compose.runtime.snapshots.f0) obj;
            if (f0Var.g() == t8.o() || f0Var.g() == t8.A() || f0Var.g() == t8.v()) {
                strE = "MutableState containing " + f0Var.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
            } else {
                strE = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
            }
        } else {
            strE = e(obj);
        }
        throw new IllegalArgumentException(strE);
    }
}