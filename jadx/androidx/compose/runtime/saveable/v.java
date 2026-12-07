package androidx.compose.runtime.saveable;

import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.media3.exoplayer.i5;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SaveableStateHolder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/saveable/n;", "b", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/saveable/n;", "runtime-saveable"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,129:1\n1047#2,6:130\n1#3:136\n75#4:137\n*S KotlinDebug\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderKt\n*L\n58#1:130,6\n59#1:137\n*E\n"})
public final class v {
    @k0(endOffset = 2724, key = 15454635, startOffset = 2494)
    @qd.l
    @androidx.compose.runtime.q
    public static final n b(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(15454635, i10, -1, "androidx.compose.runtime.saveable.rememberSaveableStateHolder (SaveableStateHolder.kt:57)");
        }
        h0Var.N(1967007413);
        Object[] objArr = new Object[0];
        t.f31144e.getClass();
        d0 d0Var = t.f31145f;
        Object objR0 = h0Var.r0();
        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new u();
            h0Var.h0(objR0);
        }
        t tVar = (t) j.l(objArr, d0Var, (Function0) objR0, h0Var, i5.R0);
        tVar.t((w) h0Var.f0(z.g()));
        h0Var.J();
        if (j0.G()) {
            j0.P();
        }
        return tVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final t c() {
        return new t(null, 1, 0 == true ? 1 : 0);
    }
}