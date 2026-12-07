package androidx.compose.runtime;

import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Effects.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a(\u0010\t\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\t\u0010\n\u001a2\u0010\r\u001a\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a<\u0010\u0010\u001a\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aF\u0010\u0013\u001a\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a@\u0010\u0017\u001a\u00020\u00012\u0016\u0010\u0016\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000b0\u0015\"\u0004\u0018\u00010\u000b2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a8\u0010\u001d\u001a\u00020\u00012'\u0010\u001c\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0019¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001aB\u0010\u001f\u001a\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u000b2'\u0010\u001c\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0019¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\u001f\u0010 \u001aL\u0010!\u001a\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2'\u0010\u001c\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0019¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b!\u0010\"\u001aV\u0010#\u001a\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2'\u0010\u001c\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0019¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b#\u0010$\u001aP\u0010%\u001a\u00020\u00012\u0016\u0010\u0016\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000b0\u0015\"\u0004\u0018\u00010\u000b2'\u0010\u001c\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0019¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b%\u0010&\u001a\u001f\u0010+\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0001¢\u0006\u0004\b+\u0010,\u001a%\u0010/\u001a\u00020\u001a2\u0013\b\u0006\u0010.\u001a\r\u0012\u0004\u0012\u00020'0\u0000¢\u0006\u0002\b-H\u0087\b¢\u0006\u0004\b/\u00100\"\u0014\u00103\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102\"\u0014\u00106\u001a\u0002048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u00105\"\u0014\u00107\u001a\u0002048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u00105¨\u00068"}, d2 = {"Lkotlin/Function0;", "", "effect", "m", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V", "Lkotlin/Function1;", "Landroidx/compose/runtime/s1;", "Landroidx/compose/runtime/r1;", "Lkotlin/ExtensionFunctionType;", "e", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V", "", "key1", "d", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V", "key2", "c", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V", "key3", "b", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V", "", "keys", "f", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V", "Lkotlin/Function2;", "Lkotlinx/coroutines/r0;", "Lkotlin/coroutines/Continuation;", "block", "j", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "i", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "h", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "g", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "k", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Landroidx/compose/runtime/h0;", "composer", "o", "(Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;)Lkotlinx/coroutines/r0;", "Landroidx/compose/runtime/p1;", "getContext", "p", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Lkotlinx/coroutines/r0;", "a", "Landroidx/compose/runtime/s1;", "InternalDisposableEffectScope", "", "Ljava/lang/String;", "DisposableEffectNoParamError", "LaunchedEffectNoParamError", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,629:1\n1047#2,6:630\n1047#2,6:636\n1047#2,6:642\n1047#2,6:652\n1047#2,6:658\n1047#2,6:664\n1047#2,6:670\n1047#2,6:680\n1047#2,6:686\n85#3,4:648\n85#3,4:676\n*S KotlinDebug\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/EffectsKt\n*L\n157#1:630,6\n194#1:636,6\n232#1:642,6\n268#1:652,6\n347#1:658,6\n366#1:664,6\n390#1:670,6\n413#1:680,6\n617#1:686,6\n268#1:648,4\n413#1:676,4\n*E\n"})
public final class y1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f31630b = "DisposableEffect must provide one or more 'key' parameters that define the identity of the DisposableEffect and determine when its previous effect should be disposed and a new effect started for the new key.";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final String f31631c = "LaunchedEffect must provide one or more 'key' parameters that define the identity of the LaunchedEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final s1 f31629a = new s1();

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n*L\n1#1,629:1\n*E\n"})
    public static final class a implements Function0<EmptyCoroutineContext> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f31632a = new a();

        public final EmptyCoroutineContext d() {
            return EmptyCoroutineContext.f108033a;
        }

        @Override // kotlin.jvm.functions.Function0
        public EmptyCoroutineContext invoke() {
            return EmptyCoroutineContext.f108033a;
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 10603, key = -1239538271, startOffset = 10400)
    @q
    public static final void b(@qd.m Object obj, @qd.m Object obj2, @qd.m Object obj3, @qd.l Function1<? super s1, ? extends r1> function1, @qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-1239538271, i10, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:230)");
        }
        boolean zM = h0Var.M(obj) | h0Var.M(obj2) | h0Var.M(obj3);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == h0.f30440a.a()) {
            objR0 = new q1(function1);
            h0Var.h0(objR0);
        }
        if (j0.G()) {
            j0.P();
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 8674, key = 1429097729, startOffset = 8493)
    @q
    public static final void c(@qd.m Object obj, @qd.m Object obj2, @qd.l Function1<? super s1, ? extends r1> function1, @qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(1429097729, i10, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:192)");
        }
        boolean zM = h0Var.M(obj) | h0Var.M(obj2);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == h0.f30440a.a()) {
            objR0 = new q1(function1);
            h0Var.h0(objR0);
        }
        if (j0.G()) {
            j0.P();
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 6783, key = -1371986847, startOffset = 6624)
    @q
    public static final void d(@qd.m Object obj, @qd.l Function1<? super s1, ? extends r1> function1, @qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-1371986847, i10, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:155)");
        }
        boolean zM = h0Var.M(obj);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == h0.f30440a.a()) {
            objR0 = new q1(function1);
            h0Var.h0(objR0);
        }
        if (j0.G()) {
            j0.P();
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "DisposableEffect must provide one or more 'key' parameters that define the identity of the DisposableEffect and determine when its previous effect should be disposed and a new effect started for the new key.")
    @androidx.compose.runtime.internal.k0(endOffset = 4938, key = -904483903, startOffset = 4810)
    @q
    public static final void e(@qd.l Function1<? super s1, ? extends r1> function1, @qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-904483903, i10, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:122)");
        }
        throw new IllegalStateException("DisposableEffect must provide one or more 'key' parameters that define the identity of the DisposableEffect and determine when its previous effect should be disposed and a new effect started for the new key.");
    }

    @androidx.compose.runtime.internal.k0(endOffset = 12484, key = -1307627122, startOffset = 12317)
    @q
    public static final void f(@qd.l Object[] objArr, @qd.l Function1<? super s1, ? extends r1> function1, @qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-1307627122, i10, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:266)");
        }
        boolean zM = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zM |= h0Var.M(obj);
        }
        Object objR0 = h0Var.r0();
        if (zM || objR0 == h0.f30440a.a()) {
            h0Var.h0(new q1(function1));
        }
        if (j0.G()) {
            j0.P();
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 17722, key = -54093371, startOffset = 17467)
    @q
    public static final void g(@qd.m Object obj, @qd.m Object obj2, @qd.m Object obj3, @qd.l Function2<? super kotlinx.coroutines.r0, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-54093371, i10, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:387)");
        }
        CoroutineContext coroutineContextG0 = h0Var.g0();
        boolean zM = h0Var.M(obj) | h0Var.M(obj2) | h0Var.M(obj3);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == h0.f30440a.a()) {
            objR0 = new j3(coroutineContextG0, function2);
            h0Var.h0(objR0);
        }
        if (j0.G()) {
            j0.P();
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 16670, key = 590241125, startOffset = 16452)
    @q
    public static final void h(@qd.m Object obj, @qd.m Object obj2, @qd.l Function2<? super kotlinx.coroutines.r0, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(590241125, i10, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:363)");
        }
        CoroutineContext coroutineContextG0 = h0Var.g0();
        boolean zM = h0Var.M(obj) | h0Var.M(obj2);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == h0.f30440a.a()) {
            objR0 = new j3(coroutineContextG0, function2);
            h0Var.h0(objR0);
        }
        if (j0.G()) {
            j0.P();
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 15663, key = 1179185413, startOffset = 15463)
    @q
    public static final void i(@qd.m Object obj, @qd.l Function2<? super kotlinx.coroutines.r0, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(1179185413, i10, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:344)");
        }
        CoroutineContext coroutineContextG0 = h0Var.g0();
        boolean zM = h0Var.M(obj);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == h0.f30440a.a()) {
            objR0 = new j3(coroutineContextG0, function2);
            h0Var.h0(objR0);
        }
        if (j0.G()) {
            j0.P();
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "LaunchedEffect must provide one or more 'key' parameters that define the identity of the LaunchedEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.")
    @androidx.compose.runtime.internal.k0(endOffset = 14683, key = -805415771, startOffset = 14577)
    @q
    public static final void j(@qd.l final Function2<? super kotlinx.coroutines.r0, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.m h0 h0Var, final int i10) {
        h0 h0VarA0 = h0Var.a0(-805415771);
        int i11 = i10 & 1;
        if (h0VarA0.r(i11 != 0, i11)) {
            if (j0.G()) {
                j0.Q(-805415771, i10, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:328)");
            }
            throw new IllegalStateException("LaunchedEffect must provide one or more 'key' parameters that define the identity of the LaunchedEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.");
        }
        h0VarA0.E();
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.runtime.x1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return y1.l(function2, i10, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 18877, key = -139560008, startOffset = 18669)
    @q
    public static final void k(@qd.l Object[] objArr, @qd.l Function2<? super kotlinx.coroutines.r0, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-139560008, i10, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:410)");
        }
        CoroutineContext coroutineContextG0 = h0Var.g0();
        boolean zM = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zM |= h0Var.M(obj);
        }
        Object objR0 = h0Var.r0();
        if (zM || objR0 == h0.f30440a.a()) {
            h0Var.h0(new j3(coroutineContextG0, function2));
        }
        if (j0.G()) {
            j0.P();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Function2 function2, int i10, h0 h0Var, int i11) {
        j(function2, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 2493, key = -1288466761, startOffset = 2410)
    @q
    public static final void m(@qd.l Function0<Unit> function0, @qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-1288466761, i10, -1, "androidx.compose.runtime.SideEffect (Effects.kt:53)");
        }
        h0Var.z(function0);
        if (j0.G()) {
            j0.P();
        }
    }

    @qd.l
    @PublishedApi
    public static final kotlinx.coroutines.r0 o(@qd.l CoroutineContext coroutineContext, @qd.l h0 h0Var) {
        if (coroutineContext.e(kotlinx.coroutines.m2.Z1) == null) {
            return new h7(h0Var.g0(), coroutineContext);
        }
        kotlinx.coroutines.a0 a0VarC = kotlinx.coroutines.q2.c(null, 1, null);
        ((kotlinx.coroutines.n2) a0VarC).g(new IllegalArgumentException("CoroutineContext supplied to rememberCoroutineScope may not include a parent job"));
        return kotlinx.coroutines.s0.a(a0VarC);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 28109, key = 773894976, startOffset = 27829)
    @qd.l
    @q
    public static final kotlinx.coroutines.r0 p(@qd.m Function0<? extends CoroutineContext> function0, @qd.m h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            function0 = a.f31632a;
        }
        Object objR0 = h0Var.r0();
        if (objR0 == h0.f30440a.a()) {
            objR0 = o(function0.invoke(), h0Var);
            h0Var.h0(objR0);
        }
        return (kotlinx.coroutines.r0) objR0;
    }
}