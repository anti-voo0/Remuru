package androidx.compose.material3.carousel;

import androidx.compose.runtime.e5;
import androidx.compose.runtime.y8;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Carousel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001BO\u00126\u0010\t\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0002\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012RD\u0010\t\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\n\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u000b\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R+\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0016\u0010\u001b\"\u0004\b\u0019\u0010\u001cR\u0011\u0010\u001e\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u001b¨\u0006\u001f"}, d2 = {"Landroidx/compose/material3/carousel/b0;", "Landroidx/compose/foundation/pager/q;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "availableSpace", "itemSpacing", "Landroidx/compose/material3/carousel/p0;", "keylineList", "beforeContentPadding", "afterContentPadding", "<init>", "(Lkotlin/jvm/functions/Function2;FF)V", "Landroidx/compose/ui/unit/e;", "", "pageSpacing", "a", "(Landroidx/compose/ui/unit/e;II)I", "Lkotlin/jvm/functions/Function2;", "b", "F", "c", "Landroidx/compose/material3/carousel/y0;", "<set-?>", "d", "Landroidx/compose/runtime/e5;", "()Landroidx/compose/material3/carousel/y0;", "(Landroidx/compose/material3/carousel/y0;)V", "strategyState", "strategy", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nCarousel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Carousel.kt\nandroidx/compose/material3/carousel/CarouselPageSize\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,865:1\n85#2:866\n117#2,2:867\n*S KotlinDebug\n*F\n+ 1 Carousel.kt\nandroidx/compose/material3/carousel/CarouselPageSize\n*L\n514#1:866\n514#1:867,2\n*E\n"})
public final class b0 implements androidx.compose.foundation.pager.q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f20836e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function2<Float, Float, p0> f20837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f20838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f20839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final e5 f20840d;

    /* JADX WARN: Multi-variable type inference failed */
    public b0(@qd.l Function2<? super Float, ? super Float, p0> function2, float f10, float f11) {
        this.f20837a = function2;
        this.f20838b = f10;
        this.f20839c = f11;
        y0.f21015n.getClass();
        this.f20840d = y8.g(y0.f21017p, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final y0 c() {
        return (y0) this.f20840d.getValue();
    }

    private final void d(y0 y0Var) {
        this.f20840d.setValue(y0Var);
    }

    @Override // androidx.compose.foundation.pager.q
    public int a(@qd.l androidx.compose.ui.unit.e eVar, int i10, int i11) {
        float f10 = i10;
        float f11 = i11;
        d(new y0(this.f20837a.invoke(Float.valueOf(f10), Float.valueOf(f11)), f10, f11, this.f20838b, this.f20839c));
        return c().l() ? MathKt.L0(c().g()) : i10;
    }

    @qd.l
    public final y0 b() {
        return c();
    }
}