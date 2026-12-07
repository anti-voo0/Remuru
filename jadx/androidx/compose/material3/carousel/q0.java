package androidx.compose.material3.carousel;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: KeylineList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a@\u0010\r\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001aH\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00032\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a'\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/material3/carousel/p0;", "a", "()Landroidx/compose/material3/carousel/p0;", "", "carouselMainAxisSize", "itemSpacing", "Landroidx/compose/material3/carousel/b;", "carouselAlignment", "Lkotlin/Function1;", "Landroidx/compose/material3/carousel/r0;", "", "Lkotlin/ExtensionFunctionType;", "keylines", "c", "(FFILkotlin/jvm/functions/Function1;)Landroidx/compose/material3/carousel/p0;", "", "pivotIndex", "pivotOffset", "b", "(FFIFLkotlin/jvm/functions/Function1;)Landroidx/compose/material3/carousel/p0;", "Landroidx/compose/material3/carousel/o0;", "start", "end", "fraction", "d", "(Landroidx/compose/material3/carousel/o0;Landroidx/compose/material3/carousel/o0;F)Landroidx/compose/material3/carousel/o0;", "from", "to", "e", "(Landroidx/compose/material3/carousel/p0;Landroidx/compose/material3/carousel/p0;F)Landroidx/compose/material3/carousel/p0;", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKeylineList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeylineList.kt\nandroidx/compose/material3/carousel/KeylineListKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,569:1\n286#2,3:570\n70#2,6:573\n289#2:579\n*S KotlinDebug\n*F\n+ 1 KeylineList.kt\nandroidx/compose/material3/carousel/KeylineListKt\n*L\n566#1:570,3\n566#1:573,6\n566#1:579\n*E\n"})
public final class q0 {
    @qd.l
    public static final p0 a() {
        p0.f20939h.getClass();
        return p0.f20941j;
    }

    @qd.l
    public static final p0 b(float f10, float f11, int i10, float f12, @qd.l Function1<? super r0, Unit> function1) {
        s0 s0Var = new s0();
        function1.invoke(s0Var);
        return s0Var.e(f10, f11, i10, f12);
    }

    @qd.l
    public static final p0 c(float f10, float f11, int i10, @qd.l Function1<? super r0, Unit> function1) {
        s0 s0Var = new s0();
        function1.invoke(s0Var);
        return s0Var.d(f10, f11, i10);
    }

    @qd.l
    public static final o0 d(@qd.l o0 o0Var, @qd.l o0 o0Var2, float f10) {
        return new o0(androidx.compose.ui.util.f.r(o0Var.l(), o0Var2.l(), f10), androidx.compose.ui.util.f.r(o0Var.k(), o0Var2.k(), f10), androidx.compose.ui.util.f.r(o0Var.m(), o0Var2.m(), f10), f10 < 0.5f ? o0Var.o() : o0Var2.o(), f10 < 0.5f ? o0Var.n() : o0Var2.n(), f10 < 0.5f ? o0Var.p() : o0Var2.p(), androidx.compose.ui.util.f.r(o0Var.j(), o0Var2.j(), f10));
    }

    @qd.l
    public static final p0 e(@qd.l p0 p0Var, @qd.l p0 p0Var2, float f10) {
        ArrayList arrayList = new ArrayList(p0Var.size());
        int size = p0Var.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(d(p0Var.get(i10), p0Var2.get(i10), f10));
        }
        return new p0(arrayList);
    }
}