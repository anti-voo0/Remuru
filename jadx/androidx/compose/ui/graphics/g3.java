package androidx.compose.ui.graphics;

import androidx.compose.runtime.f7;
import kotlin.Metadata;

/* JADX INFO: compiled from: GraphicsLayerScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000b\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/graphics/g3;", "Landroidx/compose/runtime/f7;", "Landroidx/compose/ui/graphics/f3;", "graphicsContext", "<init>", "(Landroidx/compose/ui/graphics/f3;)V", "", "j", "()V", "w", "q", "a", "Landroidx/compose/ui/graphics/f3;", "Landroidx/compose/ui/graphics/layer/c;", "b", "Landroidx/compose/ui/graphics/layer/c;", "()Landroidx/compose/ui/graphics/layer/c;", "graphicsLayer", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class g3 implements f7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final f3 f32490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.layer.c f32491b;

    public g3(@qd.l f3 f3Var) {
        this.f32490a = f3Var;
        this.f32491b = f3Var.b();
    }

    @qd.l
    public final androidx.compose.ui.graphics.layer.c a() {
        return this.f32491b;
    }

    @Override // androidx.compose.runtime.f7
    public void j() {
    }

    @Override // androidx.compose.runtime.f7
    public void q() {
        this.f32490a.c(this.f32491b);
    }

    @Override // androidx.compose.runtime.f7
    public void w() {
        this.f32490a.c(this.f32491b);
    }
}