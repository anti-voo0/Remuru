package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.graphics.z1;
import androidx.compose.ui.unit.x;
import kotlin.Metadata;

/* JADX INFO: compiled from: DrawContext.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R$\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u00138V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001e\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u00198V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010$\u001a\u0004\u0018\u00010\u001f2\b\u0010\t\u001a\u0004\u0018\u00010\u001f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006%À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/d;", "", "Lo0/n;", "e", "()J", "h", "(J)V", "size", "Landroidx/compose/ui/graphics/z1;", "_", "g", "()Landroidx/compose/ui/graphics/z1;", "l", "(Landroidx/compose/ui/graphics/z1;)V", "canvas", "Landroidx/compose/ui/graphics/drawscope/j;", "j", "()Landroidx/compose/ui/graphics/drawscope/j;", "transform", "Landroidx/compose/ui/unit/x;", "getLayoutDirection", "()Landroidx/compose/ui/unit/x;", "d", "(Landroidx/compose/ui/unit/x;)V", "layoutDirection", "Landroidx/compose/ui/unit/e;", "a", "()Landroidx/compose/ui/unit/e;", "f", "(Landroidx/compose/ui/unit/e;)V", "density", "Landroidx/compose/ui/graphics/layer/c;", "i", "()Landroidx/compose/ui/graphics/layer/c;", "k", "(Landroidx/compose/ui/graphics/layer/c;)V", "graphicsLayer", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface d {
    @qd.l
    default androidx.compose.ui.unit.e a() {
        return e.a();
    }

    default void d(@qd.l x xVar) {
    }

    long e();

    default void f(@qd.l androidx.compose.ui.unit.e eVar) {
    }

    @qd.l
    default z1 g() {
        return l.f32412a;
    }

    @qd.l
    default x getLayoutDirection() {
        return x.Ltr;
    }

    void h(long j10);

    @qd.m
    default androidx.compose.ui.graphics.layer.c i() {
        return null;
    }

    @qd.l
    j j();

    default void k(@qd.m androidx.compose.ui.graphics.layer.c cVar) {
    }

    default void l(@qd.l z1 z1Var) {
    }
}