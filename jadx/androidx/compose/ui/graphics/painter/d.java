package androidx.compose.ui.graphics.painter;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.i2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o0.n;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ColorPainter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010'\u001a\u00020%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b!\u0010 ¨\u0006("}, d2 = {"Landroidx/compose/ui/graphics/painter/d;", "Landroidx/compose/ui/graphics/painter/e;", "Landroidx/compose/ui/graphics/h2;", "color", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/graphics/drawscope/f;", "", "l", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "", "alpha", "", "a", "(F)Z", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "b", "(Landroidx/compose/ui/graphics/i2;)Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "h", "J", "m", "()J", "i", "F", "j", "Landroidx/compose/ui/graphics/i2;", "Lo0/n;", "k", "intrinsicSize", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class d extends e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f32845l = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f32846h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f32847i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @m
    private i2 f32848j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f32849k;

    public /* synthetic */ d(long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10);
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected boolean a(float f10) {
        this.f32847i = f10;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected boolean b(@m i2 i2Var) {
        this.f32848j = i2Var;
        return true;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && h2.y(this.f32846h, ((d) obj).f32846h);
    }

    public int hashCode() {
        return h2.K(this.f32846h);
    }

    @Override // androidx.compose.ui.graphics.painter.e
    public long i() {
        return this.f32849k;
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected void l(@l f fVar) {
        f.e5(fVar, this.f32846h, 0L, 0L, this.f32847i, null, this.f32848j, 0, 86, null);
    }

    public final long m() {
        return this.f32846h;
    }

    @l
    public String toString() {
        return "ColorPainter(color=" + ((Object) h2.L(this.f32846h)) + ')';
    }

    private d(long j10) {
        this.f32846h = j10;
        this.f32847i = 1.0f;
        n.f114514b.getClass();
        this.f32849k = n.f114516d;
    }
}