package androidx.compose.runtime.retain;

import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RetainedValuesStoreRegistry.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/retain/b0;", "b", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/retain/b0;", "runtime-retain"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRetainedValuesStoreRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RetainedValuesStoreRegistry.kt\nandroidx/compose/runtime/retain/RetainedValuesStoreRegistryKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Retain.kt\nandroidx/compose/runtime/retain/RetainKt\n+ 4 ClassHash.jvmAndAndroid.kt\nandroidx/compose/runtime/retain/ClassHash_jvmKt\n*L\n1#1,167:1\n1047#2,6:168\n99#3,2:174\n23#4:176\n*S KotlinDebug\n*F\n+ 1 RetainedValuesStoreRegistry.kt\nandroidx/compose/runtime/retain/RetainedValuesStoreRegistryKt\n*L\n147#1:168,6\n147#1:174,2\n147#1:176\n*E\n"})
public final class d0 {
    public static e0 a() {
        return new e0();
    }

    @k0(endOffset = 7476, key = -1800021473, startOffset = 7317)
    @qd.l
    @androidx.compose.runtime.q
    public static final b0 b(@qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-1800021473, i10, -1, "androidx.compose.runtime.retain.retainRetainedValuesStoreRegistry (RetainedValuesStoreRegistry.kt:145)");
        }
        Object objR0 = h0Var.r0();
        if (objR0 == h0.f30440a.a()) {
            objR0 = new c0();
            h0Var.h0(objR0);
        }
        b0 b0VarF = ((e0) n.b(e0.class.getName().hashCode(), (Function0) objR0, h0Var, 48)).f();
        if (j0.G()) {
            j0.P();
        }
        return b0VarF;
    }

    private static final e0 c() {
        return new e0();
    }
}