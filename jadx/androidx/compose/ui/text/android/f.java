package androidx.compose.ui.text.android;

import android.graphics.RectF;
import android.text.Layout;
import android.text.SegmentFinder;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: TextLayout.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/text/android/f;", "", "<init>", "()V", "Landroidx/compose/ui/text/android/n1;", "layout", "Landroid/graphics/RectF;", "rectF", "", "granularity", "Lkotlin/Function2;", "", "inclusionStrategy", "", "c", "(Landroidx/compose/ui/text/android/n1;Landroid/graphics/RectF;ILkotlin/jvm/functions/Function2;)[I", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(34)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final f f36158a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f36159b = 0;

    private f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(Function2 function2, RectF rectF, RectF rectF2) {
        return ((Boolean) function2.invoke(rectF, rectF2)).booleanValue();
    }

    @qd.m
    public final int[] c(@qd.l n1 n1Var, @qd.l RectF rectF, int i10, @qd.l final Function2<? super RectF, ? super RectF, Boolean> function2) {
        SegmentFinder segmentFinderA;
        if (i10 == 1) {
            segmentFinderA = androidx.compose.ui.text.android.selection.a.f36274a.a(new androidx.compose.ui.text.android.selection.j(n1Var.P(), n1Var.T()));
        } else {
            d.a();
            segmentFinderA = a.a(c.a(n1Var.P(), n1Var.Q()));
        }
        return b.a(n1Var.k(), rectF, segmentFinderA, new Layout.TextInclusionStrategy() { // from class: androidx.compose.ui.text.android.e
            @Override // android.text.Layout.TextInclusionStrategy
            public final boolean isSegmentInside(RectF rectF2, RectF rectF3) {
                return f.b(function2, rectF2, rectF3);
            }
        });
    }
}