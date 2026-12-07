package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Brush.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001c\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Landroidx/compose/ui/graphics/l5;", "Landroidx/compose/ui/graphics/x1;", "Landroidx/compose/ui/graphics/p3;", "Landroidx/compose/ui/graphics/h2;", "value", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lo0/n;", "size", "Landroidx/compose/ui/graphics/a4;", "p", "", "alpha", "", "a", "(JLandroidx/compose/ui/graphics/a4;F)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "t", "b", "(Ljava/lang/Object;F)Ljava/lang/Object;", "e", "J", "d", "()J", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l5 extends x1 implements p3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f32572f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f32573e;

    public /* synthetic */ l5(long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10);
    }

    @Override // androidx.compose.ui.graphics.x1
    public void a(long j10, @qd.l a4 a4Var, float f10) {
        long jW;
        a4Var.setAlpha(1.0f);
        if (f10 == 1.0f) {
            jW = this.f32573e;
        } else {
            long j11 = this.f32573e;
            jW = h2.w(j11, h2.A(j11) * f10, 0.0f, 0.0f, 0.0f, 14, null);
        }
        a4Var.R(jW);
        if (a4Var.n() != null) {
            a4Var.u(null);
        }
    }

    @Override // androidx.compose.ui.graphics.p3
    @qd.m
    public Object b(@qd.m Object obj, float f10) {
        if (obj == null) {
            h2.f32494b.getClass();
            obj = new l5(h2.f32506n);
        }
        if (obj instanceof l5) {
            return new l5(j2.q(this.f32573e, ((l5) obj).f32573e, f10));
        }
        return null;
    }

    public final long d() {
        return this.f32573e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l5) && h2.y(this.f32573e, ((l5) obj).f32573e);
    }

    public int hashCode() {
        return h2.K(this.f32573e);
    }

    @qd.l
    public String toString() {
        return "SolidColor(value=" + ((Object) h2.L(this.f32573e)) + ')';
    }

    private l5(long j10) {
        super(null);
        this.f32573e = j10;
    }
}