package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: AppBarDsl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001JB\u0010\u000b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00052\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJP\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\t2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\u000e2\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00052\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0010\u0010\u0011J;\u0010\u0015\u001a\u00020\u00032\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00052\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\u0002\b\u0005H&¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0001\u0005\u0017\u0018\u0019\u001a\u001bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001cÀ\u0006\u0001"}, d2 = {"Landroidx/compose/material3/b2;", "", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/runtime/q;", "icon", "", "label", "", "enabled", "f", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Z)V", "checked", "Lkotlin/Function1;", "onCheckedChange", "c", "(ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Z)V", "appbarContent", "Landroidx/compose/material3/q1;", "menuContent", "g", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)V", "Landroidx/compose/material3/y;", "Landroidx/compose/material3/z;", "Landroidx/compose/material3/z1;", "Landroidx/compose/material3/a2;", "Landroidx/compose/material3/c2;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface b2 {
    static /* synthetic */ void b(b2 b2Var, Function0 function0, Function2 function2, String str, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clickableItem");
        }
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        b2Var.f(function0, function2, str, z10);
    }

    static /* synthetic */ void e(b2 b2Var, boolean z10, Function1 function1, Function2 function2, String str, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toggleableItem");
        }
        if ((i10 & 16) != 0) {
            z11 = true;
        }
        b2Var.c(z10, function1, function2, str, z11);
    }

    void c(boolean z10, @qd.l Function1<? super Boolean, Unit> function1, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l String str, boolean z11);

    void f(@qd.l Function0<Unit> function0, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l String str, boolean z10);

    void g(@qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l Function3<? super q1, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3);
}