package androidx.compose.ui.graphics;

import android.graphics.RenderEffect;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidRenderEffect.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0007¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/graphics/d1;", "Landroidx/compose/ui/graphics/x4;", "Landroid/graphics/RenderEffect;", "androidRenderEffect", "<init>", "(Landroid/graphics/RenderEffect;)V", "b", "()Landroid/graphics/RenderEffect;", "c", "Landroid/graphics/RenderEffect;", "d", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d1 extends x4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f32371d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final RenderEffect f32372c;

    public d1(@qd.l RenderEffect renderEffect) {
        super(null);
        this.f32372c = renderEffect;
    }

    @Override // androidx.compose.ui.graphics.x4
    @qd.l
    protected RenderEffect b() {
        return this.f32372c;
    }

    @qd.l
    public final RenderEffect d() {
        return this.f32372c;
    }
}