package androidx.compose.runtime.retain;

import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ManagedRetainedValuesStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/retain/f;", "b", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/retain/f;", "runtime-retain"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nManagedRetainedValuesStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ManagedRetainedValuesStore.kt\nandroidx/compose/runtime/retain/ManagedRetainedValuesStoreKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Retain.kt\nandroidx/compose/runtime/retain/RetainKt\n+ 4 ClassHash.jvmAndAndroid.kt\nandroidx/compose/runtime/retain/ClassHash_jvmKt\n*L\n1#1,194:1\n1047#2,6:195\n99#3,2:201\n23#4:203\n*S KotlinDebug\n*F\n+ 1 ManagedRetainedValuesStore.kt\nandroidx/compose/runtime/retain/ManagedRetainedValuesStoreKt\n*L\n174#1:195,6\n174#1:201,2\n174#1:203\n*E\n"})
public final class h {
    public static o a() {
        return new o();
    }

    @k0(endOffset = 7422, key = 847199873, startOffset = 7268)
    @qd.l
    @androidx.compose.runtime.q
    public static final f b(@qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(847199873, i10, -1, "androidx.compose.runtime.retain.retainManagedRetainedValuesStore (ManagedRetainedValuesStore.kt:172)");
        }
        Object objR0 = h0Var.r0();
        if (objR0 == h0.f30440a.a()) {
            objR0 = new g();
            h0Var.h0(objR0);
        }
        f fVarF = ((o) n.b(o.class.getName().hashCode(), (Function0) objR0, h0Var, 48)).f();
        if (j0.G()) {
            j0.P();
        }
        return fVarF;
    }

    private static final o c() {
        return new o();
    }
}