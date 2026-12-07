package androidx.compose.foundation.text.selection;

import android.content.Context;
import android.os.Build;
import androidx.compose.runtime.e9;
import androidx.compose.runtime.g6;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u001a#\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\r\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001aZ\u0010\u0018\u001a\u00020\u0015*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0002\b\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\"\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0014\u0010$\u001a\u00020!8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#\"\u0014\u0010&\u001a\u00020!8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010#\"J\u00100\u001a$\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040'8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b(\u0010)\u0012\u0004\b.\u0010/\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u00061"}, d2 = {"Landroidx/compose/foundation/text/selection/v0;", "selectedTextType", "La1/e;", "localeList", "Landroidx/compose/foundation/text/selection/b0;", "k", "(Landroidx/compose/foundation/text/selection/v0;La1/e;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/text/selection/b0;", "Landroidx/compose/foundation/text/selection/j4;", "", "text", "Landroidx/compose/ui/text/t4;", "selection", "", "g", "(Landroidx/compose/foundation/text/selection/j4;Ljava/lang/CharSequence;J)Z", "Lz/a;", "Landroid/content/Context;", "context", "editable", "platformSelectionBehaviors", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "child", "f", "(Lz/a;Landroid/content/Context;ZLjava/lang/CharSequence;Landroidx/compose/ui/text/t4;Landroidx/compose/foundation/text/selection/b0;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/runtime/g6;", "Lkotlin/coroutines/CoroutineContext;", "a", "Landroidx/compose/runtime/g6;", "h", "()Landroidx/compose/runtime/g6;", "LocalTextClassifierCoroutineContext", "", "b", "J", "TEXT_CLASSIFIER_INITIALIZATION_TIMEOUT_MILLIS", "c", "TEXT_CLASSIFICATION_TIMEOUT_MILLIS", "Lkotlin/Function4;", "d", "Lkotlin/jvm/functions/Function4;", "i", "()Lkotlin/jvm/functions/Function4;", "l", "(Lkotlin/jvm/functions/Function4;)V", "j", "()V", "PlatformSelectionBehaviorsFactory", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlatformSelectionBehaviors.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviors_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,363:1\n75#2:364\n75#2:365\n1047#3,6:366\n*S KotlinDebug\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviors_androidKt\n*L\n101#1:364\n102#1:365\n103#1:366,6\n*E\n"})
public final class s0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f15607b = 300;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f15608c = 200;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final g6<CoroutineContext> f15606a = new e9(new q0(), null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @androidx.annotation.x0(28)
    private static Function4<? super CoroutineContext, ? super Context, ? super v0, ? super a1.e, ? extends b0> f15609d = new r0();

    public static CoroutineContext a() {
        return kotlinx.coroutines.j1.c();
    }

    public static h0 b(CoroutineContext coroutineContext, Context context, v0 v0Var, a1.e eVar) {
        return new h0(coroutineContext, context, v0Var, eVar);
    }

    private static final CoroutineContext c() {
        return kotlinx.coroutines.j1.c();
    }

    private static final h0 d(CoroutineContext coroutineContext, Context context, v0 v0Var, a1.e eVar) {
        return new h0(coroutineContext, context, v0Var, eVar);
    }

    public static final void f(@qd.l z.a aVar, @qd.l Context context, boolean z10, @qd.m CharSequence charSequence, @qd.m androidx.compose.ui.text.t4 t4Var, @qd.m b0 b0Var, @qd.l Function1<? super z.a, Unit> function1) {
        if (Build.VERSION.SDK_INT >= 28 && charSequence != null && t4Var != null && b0Var != null && (b0Var instanceof h0)) {
            ((h0) b0Var).n(aVar, charSequence, t4Var.r(), function1);
            y.e.b(aVar, context, z10, charSequence, t4Var.r());
            return;
        }
        function1.invoke(aVar);
        if (charSequence == null || t4Var == null) {
            return;
        }
        y.e.b(aVar, context, z10, charSequence, t4Var.r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(j4 j4Var, CharSequence charSequence, long j10) {
        return androidx.compose.ui.text.t4.g(j10, j4Var.f()) && Intrinsics.g(charSequence, j4Var.g());
    }

    @qd.l
    public static final g6<CoroutineContext> h() {
        return f15606a;
    }

    @qd.l
    public static final Function4<CoroutineContext, Context, v0, a1.e, b0> i() {
        return f15609d;
    }

    @androidx.annotation.m1
    public static /* synthetic */ void j() {
    }

    @qd.m
    @androidx.compose.runtime.internal.k0(endOffset = 4862, key = 430530635, startOffset = 4293)
    @androidx.compose.runtime.q
    public static final b0 k(@qd.l v0 v0Var, @qd.m a1.e eVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(430530635);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(430530635, i10, -1, "androidx.compose.foundation.text.selection.rememberPlatformSelectionBehaviors (PlatformSelectionBehaviors.android.kt:95)");
        }
        if (Build.VERSION.SDK_INT < 28) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return null;
        }
        Context context = (Context) h0Var.f0(AndroidCompositionLocals_androidKt.c());
        CoroutineContext coroutineContext = (CoroutineContext) h0Var.f0(f15606a);
        boolean zM = h0Var.M(coroutineContext) | h0Var.M(context) | ((((i10 & 14) ^ 6) > 4 && h0Var.T(v0Var.ordinal())) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(eVar)) || (i10 & 48) == 32);
        b0 b0VarR0 = h0Var.r0();
        if (zM || b0VarR0 == androidx.compose.runtime.h0.f30440a.a()) {
            b0VarR0 = f15609d.H(coroutineContext, context, v0Var, eVar);
            h0Var.h0(b0VarR0);
        }
        b0 b0Var = (b0) b0VarR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return b0Var;
    }

    public static final void l(@qd.l Function4<? super CoroutineContext, ? super Context, ? super v0, ? super a1.e, ? extends b0> function4) {
        f15609d = function4;
    }
}