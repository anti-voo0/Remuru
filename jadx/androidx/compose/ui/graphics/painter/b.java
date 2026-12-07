package androidx.compose.ui.graphics.painter;

import androidx.compose.ui.graphics.c3;
import androidx.compose.ui.graphics.l3;
import androidx.compose.ui.unit.r;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: BitmapPainter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/graphics/l3;", "image", "Landroidx/compose/ui/unit/r;", "srcOffset", "Landroidx/compose/ui/unit/v;", "srcSize", "Landroidx/compose/ui/graphics/c3;", "filterQuality", "Landroidx/compose/ui/graphics/painter/a;", "a", "(Landroidx/compose/ui/graphics/l3;JJI)Landroidx/compose/ui/graphics/painter/a;", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBitmapPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapPainter.kt\nandroidx/compose/ui/graphics/painter/BitmapPainterKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,155:1\n1#2:156\n30#3:157\n80#4:158\n*S KotlinDebug\n*F\n+ 1 BitmapPainter.kt\nandroidx/compose/ui/graphics/painter/BitmapPainterKt\n*L\n49#1:157\n49#1:158\n*E\n"})
public final class b {
    @l
    public static final a a(@l l3 l3Var, long j10, long j11, int i10) {
        a aVar = new a(l3Var, j10, j11, null);
        aVar.n(i10);
        return aVar;
    }

    public static a b(l3 l3Var, long j10, long j11, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            r.f37255b.getClass();
            j10 = r.f37256c;
        }
        long j12 = j10;
        if ((i11 & 4) != 0) {
            j11 = (((long) l3Var.getWidth()) << 32) | (((long) l3Var.getHeight()) & 4294967295L);
        }
        long j13 = j11;
        if ((i11 & 8) != 0) {
            c3.f32223b.getClass();
            i10 = c3.f32225d;
        }
        return a(l3Var, j12, j13, i10);
    }
}