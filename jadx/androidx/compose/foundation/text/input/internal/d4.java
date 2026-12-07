package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b!\u0018\u00002\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\u0003R(\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00048\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/text/input/internal/d4;", "Landroidx/compose/ui/text/input/q0;", "<init>", "()V", "Landroidx/compose/foundation/text/input/internal/d4$a;", "node", "", "j", "(Landroidx/compose/foundation/text/input/internal/d4$a;)V", "l", "f", "e", "k", "value", "a", "Landroidx/compose/foundation/text/input/internal/d4$a;", "i", "()Landroidx/compose/foundation/text/input/internal/d4$a;", "textInputModifierNode", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLegacyPlatformTextInputServiceAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyPlatformTextInputServiceAdapter.kt\nandroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,84:1\n51#2,4:85\n51#2,4:89\n*S KotlinDebug\n*F\n+ 1 LegacyPlatformTextInputServiceAdapter.kt\nandroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter\n*L\n51#1:85,4\n58#1:89,4\n*E\n"})
public abstract class d4 implements androidx.compose.ui.text.input.q0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f13848b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private a f13849a;

    /* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J:\u0010\t\u001a\u0004\u0018\u00010\b2'\u0010\u0007\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002¢\u0006\u0002\b\u0006H&¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001fÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text/input/internal/d4$a;", "", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/h3;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "Lkotlinx/coroutines/m2;", "q9", "(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/m2;", "Landroidx/compose/ui/platform/v4;", "W", "()Landroidx/compose/ui/platform/v4;", "softwareKeyboardController", "Landroidx/compose/ui/layout/j0;", "O", "()Landroidx/compose/ui/layout/j0;", "layoutCoordinates", "Landroidx/compose/foundation/text/s5;", "Q5", "()Landroidx/compose/foundation/text/s5;", "legacyTextFieldState", "Landroidx/compose/foundation/text/selection/s4;", "r4", "()Landroidx/compose/foundation/text/selection/s4;", "textFieldSelectionManager", "Landroidx/compose/ui/platform/l5;", "c", "()Landroidx/compose/ui/platform/l5;", "viewConfiguration", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        @qd.m
        androidx.compose.ui.layout.j0 O();

        @qd.m
        androidx.compose.foundation.text.s5 Q5();

        @qd.m
        androidx.compose.ui.platform.v4 W();

        @qd.l
        androidx.compose.ui.platform.l5 c();

        @qd.m
        kotlinx.coroutines.m2 q9(@qd.l Function2<? super androidx.compose.ui.platform.h3, ? super Continuation<?>, ? extends Object> function2);

        @qd.m
        androidx.compose.foundation.text.selection.s4 r4();
    }

    @Override // androidx.compose.ui.text.input.q0
    public final void e() {
        androidx.compose.ui.platform.v4 v4VarW;
        a aVar = this.f13849a;
        if (aVar == null || (v4VarW = aVar.W()) == null) {
            return;
        }
        v4VarW.c();
    }

    @Override // androidx.compose.ui.text.input.q0
    public final void f() {
        androidx.compose.ui.platform.v4 v4VarW;
        a aVar = this.f13849a;
        if (aVar == null || (v4VarW = aVar.W()) == null) {
            return;
        }
        v4VarW.a();
    }

    @qd.m
    protected final a i() {
        return this.f13849a;
    }

    public final void j(@qd.l a aVar) {
        if (!(this.f13849a == null)) {
            androidx.compose.foundation.internal.g.i("Expected textInputModifierNode to be null");
        }
        this.f13849a = aVar;
    }

    public abstract void k();

    public final void l(@qd.l a aVar) {
        if (!(this.f13849a == aVar)) {
            androidx.compose.foundation.internal.g.i("Expected textInputModifierNode to be " + aVar + " but was " + this.f13849a);
        }
        this.f13849a = null;
    }
}