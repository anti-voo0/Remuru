package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.media3.exoplayer.i5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: LazyLayoutItemContentFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a;\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/lazy/layout/t0;", "itemProvider", "Landroidx/compose/foundation/lazy/layout/m3;", "Landroidx/compose/runtime/saveable/n;", "saveableStateHolder", "", "index", "", "key", "", "c", "(Landroidx/compose/foundation/lazy/layout/t0;Ljava/lang/Object;ILjava/lang/Object;Landroidx/compose/runtime/h0;I)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class s0 {
    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 4762, key = 1439843069, startOffset = 4479)
    @androidx.compose.runtime.q
    public static final void c(final t0 t0Var, final Object obj, final int i10, final Object obj2, androidx.compose.runtime.h0 h0Var, final int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1439843069);
        if ((i11 & 6) == 0) {
            i12 = (h0VarA0.M(t0Var) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= h0VarA0.M(obj) ? 32 : 16;
        }
        if ((i11 & i5.R0) == 0) {
            i12 |= h0VarA0.T(i10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= h0VarA0.M(obj2) ? 2048 : 1024;
        }
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1439843069, i12, -1, "androidx.compose.foundation.lazy.layout.SkippableItem (LazyLayoutItemContentFactory.kt:124)");
            }
            ((androidx.compose.runtime.saveable.n) obj).e(obj2, androidx.compose.runtime.internal.a0.e(980966366, true, new Function2() { // from class: androidx.compose.foundation.lazy.layout.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return s0.d(t0Var, i10, obj2, (androidx.compose.runtime.h0) obj3, ((Integer) obj4).intValue());
                }
            }, h0VarA0, 54), h0VarA0, 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.layout.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return s0.e(t0Var, obj, i10, obj2, i11, (androidx.compose.runtime.h0) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 4760, key = 980966366, startOffset = 4709)
    @androidx.compose.runtime.q
    public static final Unit d(t0 t0Var, int i10, Object obj, androidx.compose.runtime.h0 h0Var, int i11) {
        if (h0Var.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(980966366, i11, -1, "androidx.compose.foundation.lazy.layout.SkippableItem.<anonymous> (LazyLayoutItemContentFactory.kt:126)");
            }
            t0Var.j0(i10, obj, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(t0 t0Var, Object obj, int i10, Object obj2, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        c(t0Var, obj, i10, obj2, h0Var, n6.a(i11 | 1));
        return Unit.f107790a;
    }
}