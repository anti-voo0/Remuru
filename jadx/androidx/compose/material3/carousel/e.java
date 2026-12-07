package androidx.compose.material3.carousel;

import androidx.compose.runtime.a6;
import androidx.compose.runtime.b5;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.y8;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CarouselState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR+\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR+\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\t\"\u0004\b\u0013\u0010\u000bR+\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00158F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\tR\u0014\u0010\u001e\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0014\u0010\u001f\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\tR\u0014\u0010 \u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0018¨\u0006!"}, d2 = {"Landroidx/compose/material3/carousel/e;", "Landroidx/compose/material3/carousel/d;", "<init>", "()V", "", "<set-?>", "a", "Landroidx/compose/runtime/b5;", "g", "()F", "k", "(F)V", "sizeState", "b", "f", "j", "minSizeState", "c", "e", "i", "maxSizeState", "Lo0/j;", "d", "Landroidx/compose/runtime/e5;", "()Lo0/j;", "h", "(Lo0/j;)V", "maskRectState", "m", "size", "minSize", "maxSize", "maskRect", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nCarouselState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarouselState.kt\nandroidx/compose/material3/carousel/CarouselItemDrawInfoImpl\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,343:1\n81#2:344\n114#2,2:345\n81#2:347\n114#2,2:348\n81#2:350\n114#2,2:351\n85#3:353\n117#3,2:354\n*S KotlinDebug\n*F\n+ 1 CarouselState.kt\nandroidx/compose/material3/carousel/CarouselItemDrawInfoImpl\n*L\n326#1:344\n326#1:345,2\n327#1:347\n327#1:348,2\n328#1:350\n328#1:351,2\n329#1:353\n329#1:354,2\n*E\n"})
public final class e implements d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f20848e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final b5 f20849a = a6.b(0.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final b5 f20850b = a6.b(0.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final b5 f20851c = a6.b(0.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final e5 f20852d;

    public e() {
        o0.j.f114495e.getClass();
        this.f20852d = y8.g(o0.j.f114497g, null, 2, null);
    }

    @Override // androidx.compose.material3.carousel.d
    public float a() {
        return this.f20851c.d();
    }

    @Override // androidx.compose.material3.carousel.d
    public float b() {
        return this.f20850b.d();
    }

    @Override // androidx.compose.material3.carousel.d
    @qd.l
    public o0.j c() {
        return d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final o0.j d() {
        return (o0.j) this.f20852d.getValue();
    }

    public final float e() {
        return this.f20851c.d();
    }

    public final float f() {
        return this.f20850b.d();
    }

    public final float g() {
        return this.f20849a.d();
    }

    public final void h(@qd.l o0.j jVar) {
        this.f20852d.setValue(jVar);
    }

    public final void i(float f10) {
        this.f20851c.A(f10);
    }

    public final void j(float f10) {
        this.f20850b.A(f10);
    }

    public final void k(float f10) {
        this.f20849a.A(f10);
    }

    @Override // androidx.compose.material3.carousel.d
    public float m() {
        return this.f20849a.d();
    }
}