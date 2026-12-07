package androidx.compose.runtime.retain;

import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.media3.exoplayer.i5;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RetainedEffect.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a(\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a2\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a<\u0010\r\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\b2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aF\u0010\u0010\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a@\u0010\u0014\u001a\u00020\u00052\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\b0\u0012\"\u0004\u0018\u00010\b2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0018\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/runtime/retain/x;", "Landroidx/compose/runtime/retain/w;", "Lkotlin/ExtensionFunctionType;", "effect", "", "h", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V", "", "key1", "g", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V", "key2", "f", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V", "key3", "e", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V", "", "keys", "i", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V", "a", "Landroidx/compose/runtime/retain/x;", "InternalRetainedEffectScope", "", "b", "Ljava/lang/String;", "RetainedEffectNoParamError", "runtime-retain"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRetainedEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RetainedEffect.kt\nandroidx/compose/runtime/retain/RetainedEffectKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Retain.kt\nandroidx/compose/runtime/retain/RetainKt\n+ 4 ClassHash.jvmAndAndroid.kt\nandroidx/compose/runtime/retain/ClassHash_jvmKt\n*L\n1#1,297:1\n1047#2,6:298\n1047#2,6:307\n1047#2,6:316\n1047#2,6:325\n190#3,2:304\n190#3,2:313\n190#3,2:322\n190#3,2:331\n23#4:306\n23#4:315\n23#4:324\n23#4:333\n*S KotlinDebug\n*F\n+ 1 RetainedEffect.kt\nandroidx/compose/runtime/retain/RetainedEffectKt\n*L\n140#1:298,6\n192#1:307,6\n245#1:316,6\n295#1:325,6\n140#1:304,2\n192#1:313,2\n245#1:322,2\n295#1:331,2\n140#1:306\n192#1:315\n245#1:324\n295#1:333\n*E\n"})
public final class v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f31084b = "RetainedEffect must provide one or more 'key' parameters that define the identity of the RetainedEffect and determine when its previous effect should be disposed and a new effect started for the new key.";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final x f31083a = new x();

    public static q a(Function1 function1) {
        return new q(function1);
    }

    public static q b(Function1 function1) {
        return new q(function1);
    }

    public static q c(Function1 function1) {
        return new q(function1);
    }

    public static q d(Function1 function1) {
        return new q(function1);
    }

    @k0(endOffset = 12047, key = 130977115, startOffset = 11854)
    @androidx.compose.runtime.q
    public static final void e(@qd.m Object obj, @qd.m Object obj2, @qd.m Object obj3, @qd.l final Function1<? super x, ? extends w> function1, @qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(130977115, i10, -1, "androidx.compose.runtime.retain.RetainedEffect (RetainedEffect.kt:243)");
        }
        Object[] objArr = {obj, obj2, obj3};
        boolean z10 = (((i10 & 7168) ^ 3072) > 2048 && h0Var.M(function1)) || (i10 & 3072) == 2048;
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.compose.runtime.retain.t
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return new q(function1);
                }
            };
            h0Var.h0(objR0);
        }
        n.c(q.class.getName().hashCode(), Arrays.copyOf(objArr, 3), (Function0) objR0, h0Var, 0);
        if (j0.G()) {
            j0.P();
        }
    }

    @k0(endOffset = 9070, key = -593547589, startOffset = 8899)
    @androidx.compose.runtime.q
    public static final void f(@qd.m Object obj, @qd.m Object obj2, @qd.l final Function1<? super x, ? extends w> function1, @qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-593547589, i10, -1, "androidx.compose.runtime.retain.RetainedEffect (RetainedEffect.kt:190)");
        }
        Object[] objArr = {obj, obj2};
        boolean z10 = (((i10 & 896) ^ i5.R0) > 256 && h0Var.M(function1)) || (i10 & i5.R0) == 256;
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.compose.runtime.retain.r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return new q(function1);
                }
            };
            h0Var.h0(objR0);
        }
        n.c(q.class.getName().hashCode(), Arrays.copyOf(objArr, 2), (Function0) objR0, h0Var, 0);
        if (j0.G()) {
            j0.P();
        }
    }

    @k0(endOffset = 6133, key = 45580315, startOffset = 5995)
    @androidx.compose.runtime.q
    public static final void g(@qd.m Object obj, @qd.l final Function1<? super x, ? extends w> function1, @qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(45580315, i10, -1, "androidx.compose.runtime.retain.RetainedEffect (RetainedEffect.kt:138)");
        }
        Object[] objArr = {obj};
        boolean z10 = (((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(function1)) || (i10 & 48) == 32;
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.compose.runtime.retain.s
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return new q(function1);
                }
            };
            h0Var.h0(objR0);
        }
        n.c(q.class.getName().hashCode(), Arrays.copyOf(objArr, 1), (Function0) objR0, h0Var, 0);
        if (j0.G()) {
            j0.P();
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "RetainedEffect must provide one or more 'key' parameters that define the identity of the RetainedEffect and determine when its previous effect should be disposed and a new effect started for the new key.")
    @k0(endOffset = 2965, key = 829391227, startOffset = 2845)
    @androidx.compose.runtime.q
    public static final void h(@qd.l Function1<? super x, ? extends w> function1, @qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(829391227, i10, -1, "androidx.compose.runtime.retain.RetainedEffect (RetainedEffect.kt:87)");
        }
        throw new IllegalStateException("RetainedEffect must provide one or more 'key' parameters that define the identity of the RetainedEffect and determine when its previous effect should be disposed and a new effect started for the new key.");
    }

    @k0(endOffset = 14920, key = 712993160, startOffset = 14763)
    @androidx.compose.runtime.q
    public static final void i(@qd.l Object[] objArr, @qd.l final Function1<? super x, ? extends w> function1, @qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(712993160, i10, -1, "androidx.compose.runtime.retain.RetainedEffect (RetainedEffect.kt:293)");
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        boolean z10 = (((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(function1)) || (i10 & 48) == 32;
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.compose.runtime.retain.u
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return new q(function1);
                }
            };
            h0Var.h0(objR0);
        }
        n.c(q.class.getName().hashCode(), Arrays.copyOf(objArrCopyOf, objArrCopyOf.length), (Function0) objR0, h0Var, 0);
        if (j0.G()) {
            j0.P();
        }
    }

    private static final q j(Function1 function1) {
        return new q(function1);
    }

    private static final q k(Function1 function1) {
        return new q(function1);
    }

    private static final q l(Function1 function1) {
        return new q(function1);
    }

    private static final q m(Function1 function1) {
        return new q(function1);
    }
}