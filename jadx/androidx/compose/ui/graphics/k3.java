package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GraphicsLayerScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0004\u0010\u0007\"\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/graphics/layer/c;", "c", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/layer/c;", "Landroidx/compose/ui/graphics/j3;", "a", "()Landroidx/compose/ui/graphics/j3;", "", "F", "DefaultCameraDistance", "Landroidx/compose/ui/graphics/h2;", "b", "J", "()J", "DefaultShadowColor", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGraphicsLayerScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerScope.kt\nandroidx/compose/ui/graphics/GraphicsLayerScopeKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,492:1\n75#2:493\n1047#3,6:494\n*S KotlinDebug\n*F\n+ 1 GraphicsLayerScope.kt\nandroidx/compose/ui/graphics/GraphicsLayerScopeKt\n*L\n251#1:493\n252#1:494,6\n*E\n"})
public final class k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f32550a = 8.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f32551b;

    static {
        h2.f32494b.getClass();
        f32551b = h2.f32495c;
    }

    @qd.l
    public static final j3 a() {
        return new e5();
    }

    public static final long b() {
        return f32551b;
    }

    @androidx.compose.runtime.s(index = -1)
    @androidx.compose.runtime.internal.k0(endOffset = 10963, key = 158092365, startOffset = 10783)
    @qd.l
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.graphics.layer.c c(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(158092365, i10, -1, "androidx.compose.ui.graphics.rememberGraphicsLayer (GraphicsLayerScope.kt:249)");
        }
        f3 f3Var = (f3) h0Var.f0(androidx.compose.ui.platform.o1.r());
        Object objR0 = h0Var.r0();
        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new g3(f3Var);
            h0Var.h0(objR0);
        }
        androidx.compose.ui.graphics.layer.c cVarA = ((g3) objR0).a();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return cVarA;
    }
}