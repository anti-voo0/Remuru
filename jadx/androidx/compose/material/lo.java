package androidx.compose.material;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aE\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f²\u0006\f\u0010\u000e\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, d2 = {"", "enabled", "isError", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "Landroidx/compose/material/zn;", "colors", "Landroidx/compose/ui/unit/i;", "focusedBorderThickness", "unfocusedBorderThickness", "Landroidx/compose/runtime/d9;", "Landroidx/compose/foundation/l1;", "b", "(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material/zn;FFLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "focused", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material/TextFieldDefaultsKt\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,970:1\n85#2:971\n*S KotlinDebug\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material/TextFieldDefaultsKt\n*L\n957#1:971\n*E\n"})
public final class lo {
    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 43686, key = 1097899920, startOffset = 42863)
    @androidx.compose.runtime.q
    public static final androidx.compose.runtime.d9<androidx.compose.foundation.l1> b(boolean z10, boolean z11, androidx.compose.foundation.interaction.h hVar, zn znVar, float f10, float f11, androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.runtime.d9 d9VarW;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1097899920, i10, -1, "androidx.compose.material.animateBorderStrokeAsState (TextFieldDefaults.kt:955)");
        }
        androidx.compose.runtime.d9 d9VarA = androidx.compose.foundation.interaction.d.a(hVar, h0Var, (i10 >> 6) & 14);
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarE = znVar.e(z10, z11, hVar, h0Var, i10 & 8190);
        float f12 = c(d9VarA) ? f10 : f11;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (z10) {
            h0Var.N(1361082574);
            d9VarW = androidx.compose.animation.core.f.d(f12, androidx.compose.animation.core.o.t(150, 0, null, 6, null), null, null, h0Var, 48, 12);
            h0Var.J();
        } else {
            h0Var.N(1361186796);
            d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.unit.i.d(f11), h0Var, (i10 >> 15) & 14);
            h0Var.J();
        }
        androidx.compose.runtime.d9<androidx.compose.foundation.l1> d9VarW2 = androidx.compose.runtime.t8.w(new androidx.compose.foundation.l1(((androidx.compose.ui.unit.i) d9VarW.getValue()).u(), new androidx.compose.ui.graphics.l5(d9VarE.getValue().M(), defaultConstructorMarker), null), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarW2;
    }

    private static final boolean c(androidx.compose.runtime.d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }
}