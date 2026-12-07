package androidx.compose.ui.graphics;

import android.graphics.RenderEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidRenderEffect.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0015¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/graphics/x3;", "Landroidx/compose/ui/graphics/x4;", "renderEffect", "Lo0/g;", "offset", "<init>", "(Landroidx/compose/ui/graphics/x4;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroid/graphics/RenderEffect;", "b", "()Landroid/graphics/RenderEffect;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "c", "Landroidx/compose/ui/graphics/x4;", "d", "J", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class x3 extends x4 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f33466e = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final x4 f33467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f33468d;

    public /* synthetic */ x3(x4 x4Var, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(x4Var, j10);
    }

    @Override // androidx.compose.ui.graphics.x4
    @qd.l
    @androidx.annotation.x0(31)
    protected RenderEffect b() {
        return d5.f32390a.b(this.f33467c, this.f33468d);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x3)) {
            return false;
        }
        x3 x3Var = (x3) obj;
        return Intrinsics.g(this.f33467c, x3Var.f33467c) && o0.g.l(this.f33468d, x3Var.f33468d);
    }

    public int hashCode() {
        x4 x4Var = this.f33467c;
        return Long.hashCode(this.f33468d) + ((x4Var != null ? x4Var.hashCode() : 0) * 31);
    }

    @qd.l
    public String toString() {
        return "OffsetEffect(renderEffect=" + this.f33467c + ", offset=" + ((Object) o0.g.z(this.f33468d)) + ')';
    }

    private x3(x4 x4Var, long j10) {
        super(null);
        this.f33467c = x4Var;
        this.f33468d = j10;
    }
}