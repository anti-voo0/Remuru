package kotlinx.coroutines.flow;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.BuilderInference;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.OverloadResolutionByLambdaReturnType;
import kotlin.PublishedApi;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.reflect.KClass;
import kotlin.sequences.Sequence;
import kotlin.time.Duration;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.c2;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.internal.k;
import kotlinx.coroutines.flow.l;
import kotlinx.coroutines.flow.w;
import kotlinx.coroutines.flow.x;
import kotlinx.coroutines.flow.y;
import kotlinx.coroutines.m2;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"kotlinx/coroutines/flow/l", "kotlinx/coroutines/flow/m", "kotlinx/coroutines/flow/n", "kotlinx/coroutines/flow/o", "kotlinx/coroutines/flow/p", "kotlinx/coroutines/flow/q", "kotlinx/coroutines/flow/t", "kotlinx/coroutines/flow/v", "kotlinx/coroutines/flow/w", "kotlinx/coroutines/flow/x", "kotlinx/coroutines/flow/y", "kotlinx/coroutines/flow/z", "kotlinx/coroutines/flow/b0", "kotlinx/coroutines/flow/c0", "kotlinx/coroutines/flow/d0", "kotlinx/coroutines/flow/e0", "kotlinx/coroutines/flow/f0"}, d2 = {}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final String f109970a = "kotlinx.coroutines.flow.defaultConcurrency";

    @qd.m
    public static final <T> Object A(@qd.l i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
        return n.f(iVar, function2, continuation);
    }

    @qd.l
    @a2
    public static final <T, R> i<R> A0(@qd.l i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super i<? extends R>>, ? extends Object> function2) {
        return z.a(iVar, function2);
    }

    @c2
    @qd.l
    public static final <T> i<T> A1(@qd.l i<? extends T> iVar, long j10) {
        return t.k(iVar, j10);
    }

    @qd.m
    public static final <T> Object B(@qd.l i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
        return y.b(iVar, function2, continuation);
    }

    @qd.l
    @a2
    public static final <T, R> i<R> B0(@qd.l i<? extends T> iVar, @qd.l @BuilderInference Function2<? super T, ? super Continuation<? super i<? extends R>>, ? extends Object> function2) {
        return z.b(iVar, function2);
    }

    @c2
    @qd.l
    public static final <T> i<T> B1(@qd.l i<? extends T> iVar, long j10) {
        return t.l(iVar, j10);
    }

    public static final /* synthetic */ <T, R> i<R> C(Iterable<? extends i<? extends T>> iterable, Function2<? super T[], ? super Continuation<? super R>, ? extends Object> function2) {
        f0.b(iterable, function2);
        throw null;
    }

    @qd.l
    @a2
    public static final <T, R> i<R> C0(@qd.l i<? extends T> iVar, int i10, @qd.l Function2<? super T, ? super Continuation<? super i<? extends R>>, ? extends Object> function2) {
        return z.c(iVar, i10, function2);
    }

    @qd.l
    public static final <T, R> i<R> C1(@qd.l i<? extends T> iVar, R r10, @qd.l @BuilderInference Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3) {
        return new e0.k(r10, iVar, function3);
    }

    @qd.l
    public static final <T1, T2, R> i<R> D(@qd.l i<? extends T1> iVar, @qd.l i<? extends T2> iVar2, @qd.l Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3) {
        return new f0.d(iVar, iVar2, function3);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow has less verbose 'scan' shortcut", replaceWith = @ReplaceWith(expression = "scan(initial, operation)", imports = {}))
    @qd.l
    public static final <T, R> i<R> D1(@qd.l i<? extends T> iVar, R r10, @qd.l @BuilderInference Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3) {
        b0.q();
        throw null;
    }

    @qd.l
    public static final <T1, T2, T3, R> i<R> E(@qd.l i<? extends T1> iVar, @qd.l i<? extends T2> iVar2, @qd.l i<? extends T3> iVar3, @qd.l @BuilderInference Function4<? super T1, ? super T2, ? super T3, ? super Continuation<? super R>, ? extends Object> function4) {
        return f0.d(iVar, iVar2, iVar3, function4);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'flatten' is 'flattenConcat'", replaceWith = @ReplaceWith(expression = "flattenConcat()", imports = {}))
    @qd.l
    public static final <T> i<T> E0(@qd.l i<? extends i<? extends T>> iVar) {
        b0.q();
        throw null;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "'scanReduce' was renamed to 'runningReduce' to be consistent with Kotlin standard library", replaceWith = @ReplaceWith(expression = "runningReduce(operation)", imports = {}))
    @qd.l
    public static final <T> i<T> E1(@qd.l i<? extends T> iVar, @qd.l Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> function3) {
        return new e0.m(iVar, function3);
    }

    @qd.l
    public static final <T1, T2, T3, T4, R> i<R> F(@qd.l i<? extends T1> iVar, @qd.l i<? extends T2> iVar2, @qd.l i<? extends T3> iVar3, @qd.l i<? extends T4> iVar4, @qd.l Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super R>, ? extends Object> function5) {
        return f0.e(iVar, iVar2, iVar3, iVar4, function5);
    }

    @qd.l
    @a2
    public static final <T> i<T> F0(@qd.l i<? extends i<? extends T>> iVar) {
        return z.e(iVar);
    }

    @qd.l
    public static final <T> m0<T> F1(@qd.l i<? extends T> iVar, @qd.l kotlinx.coroutines.r0 r0Var, @qd.l s0 s0Var, int i10) {
        return d0.g(iVar, r0Var, s0Var, i10);
    }

    @qd.l
    public static final <T1, T2, T3, T4, T5, R> i<R> G(@qd.l i<? extends T1> iVar, @qd.l i<? extends T2> iVar2, @qd.l i<? extends T3> iVar3, @qd.l i<? extends T4> iVar4, @qd.l i<? extends T5> iVar5, @qd.l Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super R>, ? extends Object> function6) {
        return f0.f(iVar, iVar2, iVar3, iVar4, iVar5, function6);
    }

    @qd.l
    @a2
    public static final <T> i<T> G0(@qd.l i<? extends i<? extends T>> iVar, int i10) {
        return z.f(iVar, i10);
    }

    public static final <T, R> i<R> H(i<? extends T>[] iVarArr, Function2<? super T[], ? super Continuation<? super R>, ? extends Object> function2) {
        Intrinsics.P();
        throw null;
    }

    @qd.m
    public static final <T> Object H1(@qd.l i<? extends T> iVar, @qd.l Continuation<? super T> continuation) {
        return c0.j(iVar, continuation);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @ReplaceWith(expression = "this.combine(other, transform)", imports = {}))
    @qd.l
    public static final <T1, T2, R> i<R> I(@qd.l i<? extends T1> iVar, @qd.l i<? extends T2> iVar2, @qd.l Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3) {
        return new f0.d(iVar, iVar2, function3);
    }

    @qd.l
    public static final <T> i<T> I0(@qd.l @BuilderInference Function2<? super j<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return new l0(function2);
    }

    @qd.m
    public static final <T> Object I1(@qd.l i<? extends T> iVar, @qd.l Continuation<? super T> continuation) {
        return c0.k(iVar, continuation);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @ReplaceWith(expression = "combine(this, other, other2, transform)", imports = {}))
    @qd.l
    public static final <T1, T2, T3, R> i<R> J(@qd.l i<? extends T1> iVar, @qd.l i<? extends T2> iVar2, @qd.l i<? extends T3> iVar3, @qd.l Function4<? super T1, ? super T2, ? super T3, ? super Continuation<? super R>, ? extends Object> function4) {
        return f0.d(iVar, iVar2, iVar3, function4);
    }

    @qd.l
    @JvmName(name = "flowCombine")
    public static final <T1, T2, R> i<R> J0(@qd.l i<? extends T1> iVar, @qd.l i<? extends T2> iVar2, @qd.l Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3) {
        return new f0.d(iVar, iVar2, function3);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'skip' is 'drop'", replaceWith = @ReplaceWith(expression = "drop(count)", imports = {}))
    @qd.l
    public static final <T> i<T> J1(@qd.l i<? extends T> iVar, int i10) {
        b0.q();
        throw null;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @ReplaceWith(expression = "combine(this, other, other2, other3, transform)", imports = {}))
    @qd.l
    public static final <T1, T2, T3, T4, R> i<R> K(@qd.l i<? extends T1> iVar, @qd.l i<? extends T2> iVar2, @qd.l i<? extends T3> iVar3, @qd.l i<? extends T4> iVar4, @qd.l Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super R>, ? extends Object> function5) {
        return f0.e(iVar, iVar2, iVar3, iVar4, function5);
    }

    @qd.l
    @JvmName(name = "flowCombineTransform")
    public static final <T1, T2, R> i<R> K0(@qd.l i<? extends T1> iVar, @qd.l i<? extends T2> iVar2, @qd.l @BuilderInference Function4<? super j<? super R>, ? super T1, ? super T2, ? super Continuation<? super Unit>, ? extends Object> function4) {
        return f0.q(iVar, iVar2, function4);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'startWith' is 'onStart'. Use 'onStart { emit(value) }'", replaceWith = @ReplaceWith(expression = "onStart { emit(value) }", imports = {}))
    @qd.l
    public static final <T> i<T> K1(@qd.l i<? extends T> iVar, T t10) {
        b0.q();
        throw null;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @ReplaceWith(expression = "combine(this, other, other2, other3, transform)", imports = {}))
    @qd.l
    public static final <T1, T2, T3, T4, T5, R> i<R> L(@qd.l i<? extends T1> iVar, @qd.l i<? extends T2> iVar2, @qd.l i<? extends T3> iVar3, @qd.l i<? extends T4> iVar4, @qd.l i<? extends T5> iVar5, @qd.l Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super R>, ? extends Object> function6) {
        return f0.f(iVar, iVar2, iVar3, iVar4, iVar5, function6);
    }

    @qd.l
    public static final <T> i<T> L0(T t10) {
        return new l.C1186l(t10);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'startWith' is 'onStart'. Use 'onStart { emitAll(other) }'", replaceWith = @ReplaceWith(expression = "onStart { emitAll(other) }", imports = {}))
    @qd.l
    public static final <T> i<T> L1(@qd.l i<? extends T> iVar, @qd.l i<? extends T> iVar2) {
        b0.q();
        throw null;
    }

    public static final /* synthetic */ <T, R> i<R> M(Iterable<? extends i<? extends T>> iterable, @BuilderInference Function3<? super j<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> function3) {
        f0.h(iterable, function3);
        throw null;
    }

    @qd.l
    public static final <T> i<T> M0(@qd.l T... tArr) {
        return new l.k(tArr);
    }

    @qd.m
    public static final <T> Object M1(@qd.l i<? extends T> iVar, @qd.l kotlinx.coroutines.r0 r0Var, @qd.l Continuation<? super x0<? extends T>> continuation) {
        return d0.i(iVar, r0Var, continuation);
    }

    @qd.l
    public static final <T1, T2, R> i<R> N(@qd.l i<? extends T1> iVar, @qd.l i<? extends T2> iVar2, @qd.l @BuilderInference Function4<? super j<? super R>, ? super T1, ? super T2, ? super Continuation<? super Unit>, ? extends Object> function4) {
        return f0.i(iVar, iVar2, function4);
    }

    @qd.l
    public static final <T> i<T> N0(@qd.l i<? extends T> iVar, @qd.l CoroutineContext coroutineContext) {
        return p.h(iVar, coroutineContext);
    }

    @qd.l
    public static final <T> x0<T> N1(@qd.l i<? extends T> iVar, @qd.l kotlinx.coroutines.r0 r0Var, @qd.l s0 s0Var, T t10) {
        return d0.j(iVar, r0Var, s0Var, t10);
    }

    @qd.l
    public static final <T1, T2, T3, R> i<R> O(@qd.l i<? extends T1> iVar, @qd.l i<? extends T2> iVar2, @qd.l i<? extends T3> iVar3, @qd.l @BuilderInference Function5<? super j<? super R>, ? super T1, ? super T2, ? super T3, ? super Continuation<? super Unit>, ? extends Object> function5) {
        return f0.j(iVar, iVar2, iVar3, function5);
    }

    @qd.m
    public static final <T, R> Object O0(@qd.l i<? extends T> iVar, R r10, @qd.l Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3, @qd.l Continuation<? super R> continuation) {
        return c0.e(iVar, r10, function3, continuation);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead")
    public static final <T> void O1(@qd.l i<? extends T> iVar) {
        b0.q();
        throw null;
    }

    @qd.l
    public static final <T1, T2, T3, T4, R> i<R> P(@qd.l i<? extends T1> iVar, @qd.l i<? extends T2> iVar2, @qd.l i<? extends T3> iVar3, @qd.l i<? extends T4> iVar4, @qd.l @BuilderInference Function6<? super j<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super Unit>, ? extends Object> function6) {
        return f0.k(iVar, iVar2, iVar3, iVar4, function6);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'forEach' is 'collect'", replaceWith = @ReplaceWith(expression = "collect(action)", imports = {}))
    public static final <T> void P0(@qd.l i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2) {
        b0.q();
        throw null;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead")
    public static final <T> void P1(@qd.l i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2) {
        b0.q();
        throw null;
    }

    @qd.l
    public static final <T1, T2, T3, T4, T5, R> i<R> Q(@qd.l i<? extends T1> iVar, @qd.l i<? extends T2> iVar2, @qd.l i<? extends T3> iVar3, @qd.l i<? extends T4> iVar4, @qd.l i<? extends T5> iVar5, @qd.l @BuilderInference Function7<? super j<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super Unit>, ? extends Object> function7) {
        return f0.l(iVar, iVar2, iVar3, iVar4, iVar5, function7);
    }

    public static final int Q0() {
        return z.h();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead")
    public static final <T> void Q1(@qd.l i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Function2<? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function22) {
        b0.q();
        throw null;
    }

    public static final <T, R> i<R> R(i<? extends T>[] iVarArr, @BuilderInference Function3<? super j<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> function3) {
        Intrinsics.P();
        throw null;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use 'flowOn' instead")
    @qd.l
    public static final <T> i<T> R1(@qd.l i<? extends T> iVar, @qd.l CoroutineContext coroutineContext) {
        b0.q();
        throw null;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'compose' is 'let'", replaceWith = @ReplaceWith(expression = "let(transformer)", imports = {}))
    @qd.l
    public static final <T, R> i<R> S(@qd.l i<? extends T> iVar, @qd.l Function1<? super i<? extends T>, ? extends i<? extends R>> function1) {
        b0.q();
        throw null;
    }

    @qd.m
    public static final <T> Object S0(@qd.l i<? extends T> iVar, @qd.l Continuation<? super T> continuation) {
        return c0.g(iVar, continuation);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogues of 'switchMap' are 'transformLatest', 'flatMapLatest' and 'mapLatest'", replaceWith = @ReplaceWith(expression = "this.flatMapLatest(transform)", imports = {}))
    @qd.l
    public static final <T, R> i<R> S1(@qd.l i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super i<? extends R>>, ? extends Object> function2) {
        return b0.M(iVar, function2);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'concatMap' is 'flatMapConcat'", replaceWith = @ReplaceWith(expression = "flatMapConcat(mapper)", imports = {}))
    @qd.l
    public static final <T, R> i<R> T(@qd.l i<? extends T> iVar, @qd.l Function1<? super T, ? extends i<? extends R>> function1) {
        b0.q();
        throw null;
    }

    @qd.m
    public static final <T> Object T0(@qd.l i<? extends T> iVar, @qd.l Continuation<? super T> continuation) {
        return c0.h(iVar, continuation);
    }

    @qd.l
    public static final <T> i<T> T1(@qd.l i<? extends T> iVar, int i10) {
        return y.g(iVar, i10);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'concatWith' is 'onCompletion'. Use 'onCompletion { emit(value) }'", replaceWith = @ReplaceWith(expression = "onCompletion { emit(value) }", imports = {}))
    @qd.l
    public static final <T> i<T> U(@qd.l i<? extends T> iVar, T t10) {
        b0.q();
        throw null;
    }

    @qd.l
    public static final <T> m2 U0(@qd.l i<? extends T> iVar, @qd.l kotlinx.coroutines.r0 r0Var) {
        return n.h(iVar, r0Var);
    }

    @qd.l
    public static final <T> i<T> U1(@qd.l i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return new y.j(iVar, function2);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'concatWith' is 'onCompletion'. Use 'onCompletion { if (it == null) emitAll(other) }'", replaceWith = @ReplaceWith(expression = "onCompletion { if (it == null) emitAll(other) }", imports = {}))
    @qd.l
    public static final <T> i<T> V(@qd.l i<? extends T> iVar, @qd.l i<? extends T> iVar2) {
        b0.q();
        throw null;
    }

    @qd.l
    public static final <T, R> i<R> V0(@qd.l i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2) {
        return new e0.h(iVar, function2);
    }

    @c2
    @qd.l
    public static final <T> i<T> V1(@qd.l i<? extends T> iVar, long j10) {
        return t.m(iVar, j10);
    }

    @qd.l
    public static final <T> i<T> W(@qd.l i<? extends T> iVar) {
        return p.g(iVar);
    }

    @qd.l
    @a2
    public static final <T, R> i<R> W0(@qd.l i<? extends T> iVar, @qd.l @BuilderInference Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2) {
        return z.k(iVar, function2);
    }

    @qd.m
    public static final <T, C extends Collection<? super T>> Object W1(@qd.l i<? extends T> iVar, @qd.l C c10, @qd.l Continuation<? super C> continuation) {
        return o.a(iVar, c10, continuation);
    }

    @qd.l
    public static final <T> i<T> X(@qd.l kotlinx.coroutines.channels.l0<? extends T> l0Var) {
        return m.b(l0Var);
    }

    @qd.l
    public static final <T, R> i<R> X0(@qd.l i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2) {
        return new e0.i(iVar, function2);
    }

    @qd.m
    public static final <T> Object X1(@qd.l i<? extends T> iVar, @qd.l List<T> list, @qd.l Continuation<? super List<? extends T>> continuation) {
        return o.a(iVar, list, continuation);
    }

    @qd.m
    public static final <T> Object Y(@qd.l i<? extends T> iVar, @qd.l Continuation<? super Integer> continuation) {
        return q.a(iVar, continuation);
    }

    @qd.l
    public static final <T> i<T> Y0(@qd.l Iterable<? extends i<? extends T>> iterable) {
        return z.l(iterable);
    }

    @qd.m
    public static final <T> Object Z(@qd.l i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @qd.l Continuation<? super Integer> continuation) {
        return q.b(iVar, function2, continuation);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'merge' is 'flattenConcat'", replaceWith = @ReplaceWith(expression = "flattenConcat()", imports = {}))
    @qd.l
    public static final <T> i<T> Z0(@qd.l i<? extends i<? extends T>> iVar) {
        b0.q();
        throw null;
    }

    @qd.m
    public static final <T> Object Z1(@qd.l i<? extends T> iVar, @qd.l Set<T> set, @qd.l Continuation<? super Set<? extends T>> continuation) {
        return o.a(iVar, set, continuation);
    }

    @qd.l
    public static final <T> i<T> a(@qd.l Iterable<? extends T> iterable) {
        return new l.d(iterable);
    }

    @c2
    @qd.l
    public static final <T> i<T> a0(@qd.l i<? extends T> iVar, long j10) {
        return t.c(iVar, j10);
    }

    @qd.l
    public static final <T> i<T> a1(@qd.l i<? extends T>... iVarArr) {
        return z.m(iVarArr);
    }

    @qd.l
    public static final <T> i<T> b(@qd.l Iterator<? extends T> it) {
        return new l.e(it);
    }

    @c2
    @qd.l
    @OverloadResolutionByLambdaReturnType
    public static final <T> i<T> b0(@qd.l i<? extends T> iVar, @qd.l Function1<? super T, Long> function1) {
        return t.d(iVar, function1);
    }

    @qd.l
    public static final Void b1() {
        b0.q();
        throw null;
    }

    @qd.l
    public static final <T, R> i<R> b2(@qd.l i<? extends T> iVar, @qd.l @BuilderInference Function3<? super j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return w.g(iVar, function3);
    }

    @qd.l
    public static final <T> i<T> c(@qd.l Function0<? extends T> function0) {
        return new l.b(function0);
    }

    @c2
    @qd.l
    public static final <T> i<T> c0(@qd.l i<? extends T> iVar, long j10) {
        return t.g(iVar, j10);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Collect flow in the desired context instead")
    @qd.l
    public static final <T> i<T> c1(@qd.l i<? extends T> iVar, @qd.l CoroutineContext coroutineContext) {
        b0.q();
        throw null;
    }

    @qd.l
    @a2
    public static final <T, R> i<R> c2(@qd.l i<? extends T> iVar, @qd.l @BuilderInference Function3<? super j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return z.n(iVar, function3);
    }

    @qd.l
    public static final <T> i<T> d(@qd.l Function1<? super Continuation<? super T>, ? extends Object> function1) {
        return new l.c(function1);
    }

    @c2
    @qd.l
    @JvmName(name = "debounceDuration")
    @OverloadResolutionByLambdaReturnType
    public static final <T> i<T> d0(@qd.l i<? extends T> iVar, @qd.l Function1<? super T, Duration> function1) {
        return t.h(iVar, function1);
    }

    @qd.l
    public static final <T> i<T> d1(@qd.l i<? extends T> iVar, @qd.l Function3<? super j<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return new w.b(iVar, function3);
    }

    @qd.l
    public static final <T, R> i<R> d2(@qd.l i<? extends T> iVar, @qd.l @BuilderInference Function3<? super j<? super R>, ? super T, ? super Continuation<? super Boolean>, ? extends Object> function3) {
        return y.i(iVar, function3);
    }

    @qd.l
    public static final i<Integer> e(@qd.l IntRange intRange) {
        return new l.j(intRange);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use 'onEach { delay(timeMillis) }'", replaceWith = @ReplaceWith(expression = "onEach { delay(timeMillis) }", imports = {}))
    @qd.l
    public static final <T> i<T> e0(@qd.l i<? extends T> iVar, long j10) {
        return b0.k(iVar, j10);
    }

    @qd.l
    public static final <T> i<T> e1(@qd.l i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return new e0.j(iVar, function2);
    }

    @qd.l
    @PublishedApi
    public static final <T, R> i<R> e2(@qd.l i<? extends T> iVar, @qd.l @BuilderInference Function3<? super j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return new w.g(iVar, function3);
    }

    @qd.l
    public static final i<Long> f(@qd.l LongRange longRange) {
        return new l.a(longRange);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use 'onStart { delay(timeMillis) }'", replaceWith = @ReplaceWith(expression = "onStart { delay(timeMillis) }", imports = {}))
    @qd.l
    public static final <T> i<T> f0(@qd.l i<? extends T> iVar, long j10) {
        return b0.l(iVar, j10);
    }

    @qd.l
    public static final <T> i<T> f1(@qd.l i<? extends T> iVar, @qd.l Function2<? super j<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return new w.c(iVar, function2);
    }

    @qd.l
    public static final <T> i<IndexedValue<T>> f2(@qd.l i<? extends T> iVar) {
        return new e0.o(iVar);
    }

    @qd.l
    public static final <T> i<T> g(@qd.l Sequence<? extends T> sequence) {
        return new l.f(sequence);
    }

    @qd.l
    public static final <T> i<T> g0(@qd.l i<? extends T> iVar) {
        return v.e(iVar);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emitAll(fallback) }'", replaceWith = @ReplaceWith(expression = "catch { emitAll(fallback) }", imports = {}))
    @qd.l
    public static final <T> i<T> g1(@qd.l i<? extends T> iVar, @qd.l i<? extends T> iVar2) {
        b0.q();
        throw null;
    }

    @qd.l
    public static final <T1, T2, R> i<R> g2(@qd.l i<? extends T1> iVar, @qd.l i<? extends T2> iVar2, @qd.l Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3) {
        return new k.b(iVar2, iVar, function3);
    }

    @qd.l
    public static final i<Integer> h(@qd.l int[] iArr) {
        return new l.h(iArr);
    }

    @qd.l
    public static final <T> i<T> h0(@qd.l i<? extends T> iVar, @qd.l Function2<? super T, ? super T, Boolean> function2) {
        return v.f(iVar, function2);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emitAll(fallback) }'", replaceWith = @ReplaceWith(expression = "catch { emitAll(fallback) }", imports = {}))
    @qd.l
    public static final <T> i<T> h1(@qd.l i<? extends T> iVar, @qd.l i<? extends T> iVar2) {
        b0.q();
        throw null;
    }

    @qd.l
    public static final i<Long> i(@qd.l long[] jArr) {
        return new l.i(jArr);
    }

    @qd.l
    public static final <T, K> i<T> i0(@qd.l i<? extends T> iVar, @qd.l Function1<? super T, ? extends K> function1) {
        return v.g(iVar, function1);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emit(fallback) }'", replaceWith = @ReplaceWith(expression = "catch { emit(fallback) }", imports = {}))
    @qd.l
    public static final <T> i<T> i1(@qd.l i<? extends T> iVar, T t10) {
        b0.q();
        throw null;
    }

    @qd.l
    public static final <T> i<T> j(@qd.l T[] tArr) {
        return new l.g(tArr);
    }

    @qd.l
    public static final <T> i<T> j0(@qd.l i<? extends T> iVar, int i10) {
        return y.d(iVar, i10);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { e -> if (predicate(e)) emit(fallback) else throw e }'", replaceWith = @ReplaceWith(expression = "catch { e -> if (predicate(e)) emit(fallback) else throw e }", imports = {}))
    @qd.l
    public static final <T> i<T> j1(@qd.l i<? extends T> iVar, T t10, @qd.l Function1<? super Throwable, Boolean> function1) {
        return b0.v(iVar, t10, function1);
    }

    @qd.l
    public static final <T> m0<T> k(@qd.l h0<T> h0Var) {
        return d0.a(h0Var);
    }

    @qd.l
    public static final <T> i<T> k0(@qd.l i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return new y.e(iVar, function2);
    }

    @qd.l
    public static final <T> x0<T> l(@qd.l i0<T> i0Var) {
        return d0.b(i0Var);
    }

    @qd.m
    public static final <T> Object l0(@qd.l j<? super T> jVar, @qd.l kotlinx.coroutines.channels.l0<? extends T> l0Var, @qd.l Continuation<? super Unit> continuation) {
        return m.c(jVar, l0Var, continuation);
    }

    @qd.l
    public static final <T> i<T> l1(@qd.l i<? extends T> iVar, @qd.l Function2<? super j<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return new w.e(function2, iVar);
    }

    @qd.m
    public static final <T> Object m0(@qd.l j<? super T> jVar, @qd.l i<? extends T> iVar, @qd.l Continuation<? super Unit> continuation) {
        return n.g(jVar, iVar, continuation);
    }

    @qd.l
    public static final <T> m0<T> m1(@qd.l m0<? extends T> m0Var, @qd.l Function2<? super j<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return new c1(m0Var, function2);
    }

    @qd.l
    public static final <T> i<T> n(@qd.l i<? extends T> iVar, int i10, @qd.l kotlinx.coroutines.channels.j jVar) {
        return p.b(iVar, i10, jVar);
    }

    @qd.l
    public static final <T> i<T> n0() {
        return h.f109813a;
    }

    @qd.l
    public static final <T> kotlinx.coroutines.channels.l0<T> n1(@qd.l i<? extends T> iVar, @qd.l kotlinx.coroutines.r0 r0Var) {
        return m.e(iVar, r0Var);
    }

    public static final void o0(@qd.l j<?> jVar) {
        w.b(jVar);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'publish()' is 'shareIn'. \npublish().connect() is the default strategy (no extra call is needed), \npublish().autoConnect() translates to 'started = SharingStarted.Lazily' argument, \npublish().refCount() translates to 'started = SharingStarted.WhileSubscribed()' argument.", replaceWith = @ReplaceWith(expression = "this.shareIn(scope, 0)", imports = {}))
    @qd.l
    public static final <T> i<T> o1(@qd.l i<? extends T> iVar) {
        b0.q();
        throw null;
    }

    @qd.l
    public static final <T> i<T> p0(@qd.l i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return new e0.c(iVar, function2);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'publish(bufferSize)' is 'buffer' followed by 'shareIn'. \npublish().connect() is the default strategy (no extra call is needed), \npublish().autoConnect() translates to 'started = SharingStarted.Lazily' argument, \npublish().refCount() translates to 'started = SharingStarted.WhileSubscribed()' argument.", replaceWith = @ReplaceWith(expression = "this.buffer(bufferSize).shareIn(scope, 0)", imports = {}))
    @qd.l
    public static final <T> i<T> p1(@qd.l i<? extends T> iVar, int i10) {
        b0.q();
        throw null;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'cache()' is 'shareIn' with unlimited replay and 'started = SharingStarted.Lazily' argument'", replaceWith = @ReplaceWith(expression = "this.shareIn(scope, started = SharingStarted.Lazily, replay = Int.MAX_VALUE)", imports = {}))
    @qd.l
    public static final <T> i<T> q(@qd.l i<? extends T> iVar) {
        b0.q();
        throw null;
    }

    public static final <R> i<R> q0(i<?> iVar) {
        Intrinsics.P();
        throw null;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Collect flow in the desired context instead")
    @qd.l
    public static final <T> i<T> q1(@qd.l i<? extends T> iVar, @qd.l CoroutineContext coroutineContext) {
        b0.q();
        throw null;
    }

    @qd.l
    public static final <T> i<T> r(@qd.l @BuilderInference Function2<? super kotlinx.coroutines.channels.j0<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return l.k(function2);
    }

    @qd.l
    public static final <R> i<R> r0(@qd.l i<?> iVar, @qd.l KClass<R> kClass) {
        return new e0.e(iVar, kClass);
    }

    @qd.l
    public static final <T> i<T> r1(@qd.l kotlinx.coroutines.channels.l0<? extends T> l0Var) {
        return m.f(l0Var);
    }

    @qd.l
    public static final <T> i<T> s(@qd.l i<? extends T> iVar) {
        return p.e(iVar);
    }

    @qd.l
    public static final <T> i<T> s0(@qd.l i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return new e0.f(iVar, function2);
    }

    @qd.m
    public static final <S, T extends S> Object s1(@qd.l i<? extends T> iVar, @qd.l Function3<? super S, ? super T, ? super Continuation<? super S>, ? extends Object> function3, @qd.l Continuation<? super S> continuation) {
        return c0.i(iVar, function3, continuation);
    }

    @qd.l
    public static final <T> i<T> t(@qd.l i<? extends T> iVar, @qd.l Function3<? super j<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return new x.a(iVar, function3);
    }

    @qd.l
    public static final <T> i<T> t0(@qd.l i<? extends T> iVar) {
        return new e0.g(iVar);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'replay()' is 'shareIn' with unlimited replay. \nreplay().connect() is the default strategy (no extra call is needed), \nreplay().autoConnect() translates to 'started = SharingStarted.Lazily' argument, \nreplay().refCount() translates to 'started = SharingStarted.WhileSubscribed()' argument.", replaceWith = @ReplaceWith(expression = "this.shareIn(scope, Int.MAX_VALUE)", imports = {}))
    @qd.l
    public static final <T> i<T> t1(@qd.l i<? extends T> iVar) {
        b0.q();
        throw null;
    }

    @qd.m
    public static final <T> Object u(@qd.l i<? extends T> iVar, @qd.l j<? super T> jVar, @qd.l Continuation<? super Throwable> continuation) {
        return x.b(iVar, jVar, continuation);
    }

    @qd.m
    public static final <T> Object u0(@qd.l i<? extends T> iVar, @qd.l Continuation<? super T> continuation) {
        return c0.a(iVar, continuation);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'replay(bufferSize)' is 'shareIn' with the specified replay parameter. \nreplay().connect() is the default strategy (no extra call is needed), \nreplay().autoConnect() translates to 'started = SharingStarted.Lazily' argument, \nreplay().refCount() translates to 'started = SharingStarted.WhileSubscribed()' argument.", replaceWith = @ReplaceWith(expression = "this.shareIn(scope, bufferSize)", imports = {}))
    @qd.l
    public static final <T> i<T> u1(@qd.l i<? extends T> iVar, int i10) {
        b0.q();
        throw null;
    }

    @qd.l
    public static final <T> i<T> v(@qd.l @BuilderInference Function2<? super kotlinx.coroutines.channels.j0<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return l.l(function2);
    }

    @qd.m
    public static final <T> Object v0(@qd.l i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @qd.l Continuation<? super T> continuation) {
        return c0.b(iVar, function2, continuation);
    }

    @qd.l
    public static final <T> i<T> v1(@qd.l i<? extends T> iVar, long j10, @qd.l Function2<? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return x.e(iVar, j10, function2);
    }

    @qd.l
    @a2
    public static final <T> i<List<T>> w(@qd.l i<? extends T> iVar, int i10) {
        return e0.a(iVar, i10);
    }

    @qd.m
    public static final <T> Object w0(@qd.l i<? extends T> iVar, @qd.l Continuation<? super T> continuation) {
        return c0.c(iVar, continuation);
    }

    @qd.m
    public static final Object x(@qd.l i<?> iVar, @qd.l Continuation<? super Unit> continuation) {
        return n.a(iVar, continuation);
    }

    @qd.m
    public static final <T> Object x0(@qd.l i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @qd.l Continuation<? super T> continuation) {
        return c0.d(iVar, function2, continuation);
    }

    @qd.l
    public static final <T> i<T> x1(@qd.l i<? extends T> iVar, @qd.l Function4<? super j<? super T>, ? super Throwable, ? super Long, ? super Continuation<? super Boolean>, ? extends Object> function4) {
        return new x.f(iVar, function4);
    }

    @qd.l
    public static final kotlinx.coroutines.channels.l0<Unit> y0(@qd.l kotlinx.coroutines.r0 r0Var, long j10) {
        return t.j(r0Var, j10);
    }

    @qd.l
    public static final <T, R> i<R> y1(@qd.l i<? extends T> iVar, R r10, @qd.l @BuilderInference Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3) {
        return new e0.k(r10, iVar, function3);
    }

    @qd.m
    public static final <T> Object z(@qd.l i<? extends T> iVar, @qd.l Function3<? super Integer, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, @qd.l Continuation<? super Unit> continuation) {
        return n.d(iVar, function3, continuation);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue is 'flatMapConcat'", replaceWith = @ReplaceWith(expression = "flatMapConcat(mapper)", imports = {}))
    @qd.l
    public static final <T, R> i<R> z0(@qd.l i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super i<? extends R>>, ? extends Object> function2) {
        b0.q();
        throw null;
    }

    @qd.l
    public static final <T> i<T> z1(@qd.l i<? extends T> iVar, @qd.l Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> function3) {
        return new e0.m(iVar, function3);
    }
}