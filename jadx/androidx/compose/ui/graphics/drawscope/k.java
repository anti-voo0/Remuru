package androidx.compose.ui.graphics.drawscope;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DrawTransform.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a(\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\b\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\b\u0010\t\u001a&\u0010\r\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0086\b¢\u0006\u0004\b\r\u0010\u000e\u001a&\u0010\u0010\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0086\b¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/j;", "", "horizontal", "vertical", "", "b", "(Landroidx/compose/ui/graphics/drawscope/j;FF)V", "inset", "a", "(Landroidx/compose/ui/graphics/drawscope/j;F)V", "radians", "Lo0/g;", "pivot", "d", "(Landroidx/compose/ui/graphics/drawscope/j;FJ)V", "scale", "f", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawTransform.kt\nandroidx/compose/ui/graphics/drawscope/DrawTransformKt\n*L\n1#1,164:1\n37#1:165\n*S KotlinDebug\n*F\n+ 1 DrawTransform.kt\nandroidx/compose/ui/graphics/drawscope/DrawTransformKt\n*L\n46#1:165\n*E\n"})
public final class k {
    public static final void a(@qd.l j jVar, float f10) {
        jVar.i(f10, f10, f10, f10);
    }

    public static final void b(@qd.l j jVar, float f10, float f11) {
        jVar.i(f10, f11, f10, f11);
    }

    public static /* synthetic */ void c(j jVar, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        jVar.i(f10, f11, f10, f11);
    }

    public static final void d(@qd.l j jVar, float f10, long j10) {
        jVar.h(f10 * 57.29578f, j10);
    }

    public static void e(j jVar, float f10, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = jVar.d0();
        }
        jVar.h(f10 * 57.29578f, j10);
    }

    public static final void f(@qd.l j jVar, float f10, long j10) {
        jVar.g(f10, f10, j10);
    }

    public static /* synthetic */ void g(j jVar, float f10, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = jVar.d0();
        }
        jVar.g(f10, f10, j10);
    }
}