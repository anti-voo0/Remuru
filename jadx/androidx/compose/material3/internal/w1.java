package androidx.compose.material3.internal;

import android.content.Context;
import android.view.Window;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.y8;
import androidx.compose.ui.platform.AbstractComposeView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BasicEdgeToEdgeDialog.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ(\u0010\u000f\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016RA\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\r2\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\r8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010$\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8\u0014@RX\u0094\u000e¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Landroidx/compose/material3/internal/w1;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroidx/compose/ui/window/m;", "Landroid/content/Context;", "context", "Landroid/view/Window;", "window", "<init>", "(Landroid/content/Context;Landroid/view/Window;)V", "Landroidx/compose/runtime/m0;", "parent", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "M", "(Landroidx/compose/runtime/m0;Lkotlin/jvm/functions/Function2;)V", "f", "(Landroidx/compose/runtime/h0;I)V", "k", "Landroid/view/Window;", "getWindow", "()Landroid/view/Window;", "<set-?>", "l", "Landroidx/compose/runtime/e5;", "L", "()Lkotlin/jvm/functions/Function2;", "N", "(Lkotlin/jvm/functions/Function2;)V", "", "value", "m", "Z", "s", "()Z", "shouldCreateCompositionOnAttachedToWindow", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicEdgeToEdgeDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicEdgeToEdgeDialog.android.kt\nandroidx/compose/material3/internal/DialogLayout\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,343:1\n85#2:344\n117#2,2:345\n*S KotlinDebug\n*F\n+ 1 BasicEdgeToEdgeDialog.android.kt\nandroidx/compose/material3/internal/DialogLayout\n*L\n317#1:344\n317#1:345,2\n*E\n"})
final class w1 extends AbstractComposeView implements androidx.compose.ui.window.m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final Window f23546k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final e5 f23547l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f23548m;

    public w1(@qd.l Context context, @qd.l Window window) {
        super(context, null, 0, 6, null);
        this.f23546k = window;
        this.f23547l = y8.g(s1.f23460a.a(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(w1 w1Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        w1Var.f(h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private final Function2<androidx.compose.runtime.h0, Integer, Unit> L() {
        return (Function2) this.f23547l.getValue();
    }

    private final void N(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
        this.f23547l.setValue(function2);
    }

    public final void M(@qd.l androidx.compose.runtime.m0 m0Var, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
        D(m0Var);
        N(function2);
        this.f23548m = true;
        j();
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    @androidx.compose.runtime.q
    public void f(@qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2017021053);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2017021053, i11, -1, "androidx.compose.material3.internal.DialogLayout.Content (BasicEdgeToEdgeDialog.android.kt:329)");
            }
            if (androidx.compose.foundation.s0.a(0, L(), h0VarA0)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.internal.v1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return w1.K(this.f23517a, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // androidx.compose.ui.window.m
    @qd.l
    public Window getWindow() {
        return this.f23546k;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    protected boolean s() {
        return this.f23548m;
    }
}