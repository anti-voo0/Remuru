package androidx.compose.ui.graphics;

import android.graphics.Canvas;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidCanvas.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\n\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t\"\u0015\u0010\r\u001a\u00020\u0005*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f*8\b\u0007\u0010\u0016\"\u00020\u00052\u00020\u0005B*\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u001c\b\u0011\u0012\u0018\b\u000bB\u0014\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0006\b\u0015\u0012\u0002\b\f¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/graphics/l3;", "image", "Landroidx/compose/ui/graphics/z1;", "a", "(Landroidx/compose/ui/graphics/l3;)Landroidx/compose/ui/graphics/z1;", "Landroid/graphics/Canvas;", "c", "b", "(Landroid/graphics/Canvas;)Landroidx/compose/ui/graphics/z1;", "Landroid/graphics/Canvas;", "EmptyCanvas", "e", "(Landroidx/compose/ui/graphics/z1;)Landroid/graphics/Canvas;", "nativeCanvas", "Lkotlin/Deprecated;", "message", "Use android.graphics.Canvas directly instead", "replaceWith", "Lkotlin/ReplaceWith;", "expression", "android.graphics.Canvas", "imports", "NativeCanvas", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidCanvas.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/AndroidCanvas_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,368:1\n1#2:369\n*E\n"})
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Canvas f32493a = new Canvas();

    @qd.l
    public static final z1 a(@qd.l l3 l3Var) {
        g0 g0Var = new g0();
        g0Var.V(new Canvas(r0.b(l3Var)));
        return g0Var;
    }

    @qd.l
    public static final z1 b(@qd.l Canvas canvas) {
        g0 g0Var = new g0();
        g0Var.V(canvas);
        return g0Var;
    }

    @Deprecated(message = "Use android.graphics.Canvas directly instead", replaceWith = @ReplaceWith(expression = "android.graphics.Canvas", imports = {}))
    public static /* synthetic */ void c() {
    }

    @qd.l
    public static final Canvas e(@qd.l z1 z1Var) {
        Intrinsics.n(z1Var, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidCanvas");
        return ((g0) z1Var).T();
    }
}