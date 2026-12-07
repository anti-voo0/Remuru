package androidx.compose.foundation.text.selection;

import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidSelectionHandles.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u0012\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0005\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/text/selection/t;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/l3;", "b", "Landroidx/compose/ui/graphics/l3;", "c", "()Landroidx/compose/ui/graphics/l3;", "f", "(Landroidx/compose/ui/graphics/l3;)V", "imageBitmap", "Landroidx/compose/ui/graphics/z1;", "Landroidx/compose/ui/graphics/z1;", "a", "()Landroidx/compose/ui/graphics/z1;", "d", "(Landroidx/compose/ui/graphics/z1;)V", "canvas", "Landroidx/compose/ui/graphics/drawscope/a;", "Landroidx/compose/ui/graphics/drawscope/a;", "()Landroidx/compose/ui/graphics/drawscope/a;", "e", "(Landroidx/compose/ui/graphics/drawscope/a;)V", "canvasDrawScope", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final t f15692a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private static androidx.compose.ui.graphics.l3 f15693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private static androidx.compose.ui.graphics.z1 f15694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private static androidx.compose.ui.graphics.drawscope.a f15695d;

    private t() {
    }

    @qd.m
    public final androidx.compose.ui.graphics.z1 a() {
        return f15694c;
    }

    @qd.m
    public final androidx.compose.ui.graphics.drawscope.a b() {
        return f15695d;
    }

    @qd.m
    public final androidx.compose.ui.graphics.l3 c() {
        return f15693b;
    }

    public final void d(@qd.m androidx.compose.ui.graphics.z1 z1Var) {
        f15694c = z1Var;
    }

    public final void e(@qd.m androidx.compose.ui.graphics.drawscope.a aVar) {
        f15695d = aVar;
    }

    public final void f(@qd.m androidx.compose.ui.graphics.l3 l3Var) {
        f15693b = l3Var;
    }
}