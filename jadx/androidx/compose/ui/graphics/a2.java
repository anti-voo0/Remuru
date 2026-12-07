package androidx.compose.ui.graphics;

import android.graphics.Canvas;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: AndroidCanvas.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0086\b¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0012\u001a\u00020\r8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u000e\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/graphics/a2;", "", "<init>", "()V", "Landroid/graphics/Canvas;", "targetCanvas", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/z1;", "", "Lkotlin/ExtensionFunctionType;", "block", "a", "(Landroid/graphics/Canvas;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/g0;", "Landroidx/compose/ui/graphics/g0;", "b", "()Landroidx/compose/ui/graphics/g0;", "c", "androidCanvas", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class a2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f32192b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final g0 f32193a = new g0();

    @PublishedApi
    public static /* synthetic */ void c() {
    }

    public final void a(@qd.l Canvas canvas, @qd.l Function1<? super z1, Unit> function1) {
        Canvas canvasT = this.f32193a.T();
        this.f32193a.V(canvas);
        function1.invoke(this.f32193a);
        this.f32193a.V(canvasT);
    }

    @qd.l
    public final g0 b() {
        return this.f32193a;
    }
}