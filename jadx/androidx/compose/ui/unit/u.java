package androidx.compose.ui.unit;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IntRect.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\u0006\u001a\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0018\u001a\u00020\u0004*\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/unit/r;", "offset", "Landroidx/compose/ui/unit/v;", "size", "Landroidx/compose/ui/unit/t;", "b", "(JJ)Landroidx/compose/ui/unit/t;", "topLeft", "bottomRight", "a", "center", "", "radius", "c", "(JI)Landroidx/compose/ui/unit/t;", "start", "stop", "", "fraction", "d", "(Landroidx/compose/ui/unit/t;Landroidx/compose/ui/unit/t;F)Landroidx/compose/ui/unit/t;", "Lo0/j;", "f", "(Landroidx/compose/ui/unit/t;)Lo0/j;", "e", "(Lo0/j;)Landroidx/compose/ui/unit/t;", "ui-unit"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIntRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntRect.kt\nandroidx/compose/ui/unit/IntRectKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,276:1\n54#2:277\n59#2:279\n85#3:278\n90#3:280\n27#4:281\n27#4:282\n27#4:283\n27#4:284\n*S KotlinDebug\n*F\n+ 1 IntRect.kt\nandroidx/compose/ui/unit/IntRectKt\n*L\n209#1:277\n210#1:279\n209#1:278\n210#1:280\n271#1:281\n272#1:282\n273#1:283\n274#1:284\n*E\n"})
public final class u {
    @a9
    @qd.l
    public static final t a(long j10, long j11) {
        return new t((int) (j10 >> 32), (int) (j10 & 4294967295L), (int) (j11 >> 32), (int) (j11 & 4294967295L));
    }

    @a9
    @qd.l
    public static final t b(long j10, long j11) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        return new t(i10, i11, ((int) (j11 >> 32)) + i10, ((int) (j11 & 4294967295L)) + i11);
    }

    @a9
    @qd.l
    public static final t c(long j10, int i10) {
        int i11 = (int) (j10 >> 32);
        int i12 = (int) (j10 & 4294967295L);
        return new t(i11 - i10, i12 - i10, i11 + i10, i12 + i10);
    }

    @a9
    @qd.l
    public static final t d(@qd.l t tVar, @qd.l t tVar2, float f10) {
        return new t(androidx.compose.ui.util.f.s(tVar.t(), tVar2.t(), f10), androidx.compose.ui.util.f.s(tVar.B(), tVar2.B(), f10), androidx.compose.ui.util.f.s(tVar.x(), tVar2.x(), f10), androidx.compose.ui.util.f.s(tVar.j(), tVar2.j(), f10));
    }

    @a9
    @qd.l
    public static final t e(@qd.l o0.j jVar) {
        return new t(Math.round(jVar.t()), Math.round(jVar.B()), Math.round(jVar.x()), Math.round(jVar.j()));
    }

    @a9
    @qd.l
    public static final o0.j f(@qd.l t tVar) {
        return new o0.j(tVar.t(), tVar.B(), tVar.x(), tVar.j());
    }
}