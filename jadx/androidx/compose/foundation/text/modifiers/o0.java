package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.node.r2;
import androidx.compose.ui.node.s2;
import androidx.compose.ui.text.v4;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: TextStyleProviderNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/node/j;", "Landroidx/compose/foundation/text/modifiers/u;", "phase", "Landroidx/compose/ui/text/v4;", "fallback", "b", "(Landroidx/compose/ui/node/j;ILandroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/v4;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class o0 {
    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public static final v4 b(@qd.l androidx.compose.ui.node.j jVar, final int i10, @qd.l final v4 v4Var) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f108336a = v4Var;
        s2.c(jVar, "StyleOuterNode", new Function1() { // from class: androidx.compose.foundation.text.modifiers.n0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(o0.c(objectRef, i10, v4Var, (r2) obj));
            }
        });
        return (v4) objectRef.f108336a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, androidx.compose.ui.text.v4] */
    public static final boolean c(Ref.ObjectRef objectRef, int i10, v4 v4Var, r2 r2Var) {
        if (!(r2Var instanceof androidx.compose.foundation.style.z)) {
            return true;
        }
        objectRef.f108336a = ((androidx.compose.foundation.style.z) r2Var).j6(i10, v4Var);
        return false;
    }
}