package com.google.accompanist.drawablepainter;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.q;
import androidx.compose.ui.graphics.j2;
import androidx.compose.ui.graphics.painter.e;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.n;
import o0.o;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: DrawablePainter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\"\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0018\u0010\u000e\u001a\u00020\u000b*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Landroid/graphics/drawable/Drawable;", "drawable", "Landroidx/compose/ui/graphics/painter/e;", "e", "(Landroid/graphics/drawable/Drawable;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/painter/e;", "Landroid/os/Handler;", "a", "Lkotlin/Lazy;", "d", "()Landroid/os/Handler;", "MAIN_HANDLER", "Lo0/n;", "c", "(Landroid/graphics/drawable/Drawable;)J", "intrinsicSize", "drawablepainter_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawablePainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawablePainter.kt\ncom/google/accompanist/drawablepainter/DrawablePainterKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,175:1\n1223#2,6:176\n*S KotlinDebug\n*F\n+ 1 DrawablePainter.kt\ncom/google/accompanist/drawablepainter/DrawablePainterKt\n*L\n152#1:176,6\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private static final Lazy f77210a = LazyKt.b(LazyThreadSafetyMode.NONE, a.f77211b);

    /* JADX INFO: compiled from: DrawablePainter.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/os/Handler;", "d", "()Landroid/os/Handler;"}, k = 3, mv = {1, 9, 0})
    static final class a extends Lambda implements Function0<Handler> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f77211b = new a(0);

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long c(Drawable drawable) {
        if (drawable.getIntrinsicWidth() >= 0 && drawable.getIntrinsicHeight() >= 0) {
            return o.a(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
        n.f114514b.getClass();
        return n.f114516d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler d() {
        return (Handler) f77210a.getValue();
    }

    @l
    @q
    public static final e e(@m Drawable drawable, @m h0 h0Var, int i10) {
        Object aVar;
        h0Var.q0(1756822313);
        if (j0.G()) {
            j0.Q(1756822313, i10, -1, "com.google.accompanist.drawablepainter.rememberDrawablePainter (DrawablePainter.kt:151)");
        }
        h0Var.q0(-1791785024);
        boolean zM = h0Var.M(drawable);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == h0.f30440a.a()) {
            if (drawable == null) {
                objR0 = c.f77212h;
            } else {
                if (drawable instanceof ColorDrawable) {
                    aVar = new androidx.compose.ui.graphics.painter.d(j2.b(((ColorDrawable) drawable).getColor()), null);
                } else {
                    Drawable drawableMutate = drawable.mutate();
                    Intrinsics.o(drawableMutate, "mutate(...)");
                    aVar = new com.google.accompanist.drawablepainter.a(drawableMutate);
                }
                objR0 = aVar;
            }
            h0Var.h0(objR0);
        }
        e eVar = (e) objR0;
        h0Var.F0();
        if (j0.G()) {
            j0.P();
        }
        h0Var.F0();
        return eVar;
    }
}