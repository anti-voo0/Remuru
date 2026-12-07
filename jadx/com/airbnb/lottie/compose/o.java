package com.airbnb.lottie.compose;

import androidx.compose.runtime.d9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.t8;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LottieDynamicProperties.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00001\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004*\u0001\u0015\u001a+\u0010\u0004\u001a\u00020\u00032\u001a\u0010\u0002\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000\"\u0006\u0012\u0002\b\u00030\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a?\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u00002\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u0000\"\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a`\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u00028\u00002\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u0000\"\u00020\t2'\u0010\u0012\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00028\u00000\rH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a@\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015\"\u0004\b\u0000\u0010\u0006*#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00028\u00000\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"", "Lcom/airbnb/lottie/compose/p;", "properties", "Lcom/airbnb/lottie/compose/n;", "c", "([Lcom/airbnb/lottie/compose/p;Landroidx/compose/runtime/h0;I)Lcom/airbnb/lottie/compose/n;", "T", "property", "value", "", "keyPath", "d", "(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/String;Landroidx/compose/runtime/h0;I)Lcom/airbnb/lottie/compose/p;", "Lkotlin/Function1;", "Lcom/airbnb/lottie/value/b;", "Lkotlin/ParameterName;", "name", "frameInfo", "callback", "e", "(Ljava/lang/Object;[Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Lcom/airbnb/lottie/compose/p;", "com/airbnb/lottie/compose/o$b", "g", "(Lkotlin/jvm/functions/Function1;)Lcom/airbnb/lottie/compose/o$b;", "lottie-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLottieDynamicProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LottieDynamicProperties.kt\ncom/airbnb/lottie/compose/LottieDynamicPropertiesKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,184:1\n36#2:185\n36#2:192\n67#2,3:199\n66#2:202\n36#2:209\n50#2:216\n49#2:217\n1114#3,6:186\n1114#3,6:193\n1114#3,6:203\n1114#3,6:210\n1114#3,6:218\n76#4:224\n*S KotlinDebug\n*F\n+ 1 LottieDynamicProperties.kt\ncom/airbnb/lottie/compose/LottieDynamicPropertiesKt\n*L\n28#1:185\n47#1:192\n48#1:199,3\n48#1:202\n70#1:209\n72#1:216\n72#1:217\n28#1:186,6\n47#1:193,6\n48#1:203,6\n70#1:210,6\n72#1:218,6\n71#1:224\n*E\n"})
public final class o {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: LottieDynamicProperties.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class a<T> extends Lambda implements Function1<com.airbnb.lottie.value.b<T>, T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d9<Function1<com.airbnb.lottie.value.b<T>, T>> f70194b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(d9<? extends Function1<? super com.airbnb.lottie.value.b<T>, ? extends T>> d9Var) {
            super(1);
            this.f70194b = d9Var;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final T invoke(@qd.l com.airbnb.lottie.value.b<T> it) {
            Intrinsics.p(it, "it");
            return (T) ((Function1) this.f70194b.getValue()).invoke(it);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: LottieDynamicProperties.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001d\u0010\u0004\u001a\u00028\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"com/airbnb/lottie/compose/o$b", "Lcom/airbnb/lottie/value/j;", "Lcom/airbnb/lottie/value/b;", "frameInfo", "a", "(Lcom/airbnb/lottie/value/b;)Ljava/lang/Object;", "lottie-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b<T> extends com.airbnb.lottie.value.j<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<com.airbnb.lottie.value.b<T>, T> f70195d;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super com.airbnb.lottie.value.b<T>, ? extends T> function1) {
            this.f70195d = function1;
        }

        @Override // com.airbnb.lottie.value.j
        public T a(@qd.l com.airbnb.lottie.value.b<T> frameInfo) {
            Intrinsics.p(frameInfo, "frameInfo");
            return this.f70195d.invoke(frameInfo);
        }
    }

    public static final Function1 a(d9 d9Var) {
        return (Function1) d9Var.getValue();
    }

    public static final b b(Function1 function1) {
        return new b(function1);
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final n c(@qd.l p<?>[] properties, @qd.m h0 h0Var, int i10) {
        Intrinsics.p(properties, "properties");
        h0Var.q0(-395574495);
        if (j0.G()) {
            j0.Q(-395574495, i10, -1, "com.airbnb.lottie.compose.rememberLottieDynamicProperties (LottieDynamicProperties.kt:24)");
        }
        Integer numValueOf = Integer.valueOf(Arrays.hashCode(properties));
        h0Var.q0(1157296644);
        boolean zM = h0Var.M(numValueOf);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == h0.f30440a.a()) {
            objR0 = new n(ArraysKt.cz(properties));
            h0Var.h0(objR0);
        }
        h0Var.F0();
        n nVar = (n) objR0;
        if (j0.G()) {
            j0.P();
        }
        h0Var.F0();
        return nVar;
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final <T> p<T> d(T t10, T t11, @qd.l String[] keyPath, @qd.m h0 h0Var, int i10) {
        Intrinsics.p(keyPath, "keyPath");
        h0Var.q0(-1788530187);
        if (j0.G()) {
            j0.Q(-1788530187, i10, -1, "com.airbnb.lottie.compose.rememberLottieDynamicProperty (LottieDynamicProperties.kt:41)");
        }
        h0Var.q0(1157296644);
        boolean zM = h0Var.M(keyPath);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == h0.f30440a.a()) {
            objR0 = new com.airbnb.lottie.model.e((String[]) Arrays.copyOf(keyPath, keyPath.length));
            h0Var.h0(objR0);
        }
        h0Var.F0();
        com.airbnb.lottie.model.e eVar = (com.airbnb.lottie.model.e) objR0;
        h0Var.q0(1618982084);
        boolean zM2 = h0Var.M(eVar) | h0Var.M(t10) | h0Var.M(t11);
        Object objR02 = h0Var.r0();
        if (zM2 || objR02 == h0.f30440a.a()) {
            objR02 = new p(t10, eVar, t11);
            h0Var.h0(objR02);
        }
        h0Var.F0();
        p<T> pVar = (p) objR02;
        if (j0.G()) {
            j0.P();
        }
        h0Var.F0();
        return pVar;
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final <T> p<T> e(T t10, @qd.l String[] keyPath, @qd.l Function1<? super com.airbnb.lottie.value.b<T>, ? extends T> callback, @qd.m h0 h0Var, int i10) {
        Intrinsics.p(keyPath, "keyPath");
        Intrinsics.p(callback, "callback");
        h0Var.q0(1331897370);
        if (j0.G()) {
            j0.Q(1331897370, i10, -1, "com.airbnb.lottie.compose.rememberLottieDynamicProperty (LottieDynamicProperties.kt:64)");
        }
        Object objValueOf = Integer.valueOf(Arrays.hashCode(keyPath));
        h0Var.q0(1157296644);
        boolean zM = h0Var.M(objValueOf);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == h0.f30440a.a()) {
            objR0 = new com.airbnb.lottie.model.e((String[]) Arrays.copyOf(keyPath, keyPath.length));
            h0Var.h0(objR0);
        }
        h0Var.F0();
        com.airbnb.lottie.model.e eVar = (com.airbnb.lottie.model.e) objR0;
        d9 d9VarW = t8.w(callback, h0Var, (i10 >> 6) & 14);
        h0Var.q0(511388516);
        boolean zM2 = h0Var.M(eVar) | h0Var.M(t10);
        Object objR02 = h0Var.r0();
        if (zM2 || objR02 == h0.f30440a.a()) {
            objR02 = new p((Object) t10, eVar, (Function1) new a(d9VarW));
            h0Var.h0(objR02);
        }
        h0Var.F0();
        p<T> pVar = (p) objR02;
        if (j0.G()) {
            j0.P();
        }
        h0Var.F0();
        return pVar;
    }

    private static final <T> Function1<com.airbnb.lottie.value.b<T>, T> f(d9<? extends Function1<? super com.airbnb.lottie.value.b<T>, ? extends T>> d9Var) {
        return (Function1) d9Var.getValue();
    }

    private static final <T> b g(Function1<? super com.airbnb.lottie.value.b<T>, ? extends T> function1) {
        return new b(function1);
    }
}