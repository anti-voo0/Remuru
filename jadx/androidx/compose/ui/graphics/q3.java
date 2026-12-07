package androidx.compose.ui.graphics;

import androidx.annotation.c1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IntervalTree.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010 ¨\u0006!"}, d2 = {"Landroidx/compose/ui/graphics/q3;", "T", "", "", "start", "end", "data", "<init>", "(FFLjava/lang/Object;)V", "other", "", "f", "(Landroidx/compose/ui/graphics/q3;)Z", "e", "(FF)Z", "value", "a", "(F)Z", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "F", "d", "()F", "b", "c", "Ljava/lang/Object;", "()Ljava/lang/Object;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public class q3<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f32861d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f32862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f32863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final T f32864c;

    public q3(float f10, float f11, @qd.m T t10) {
        this.f32862a = f10;
        this.f32863b = f11;
        this.f32864c = t10;
    }

    public final boolean a(float f10) {
        return f10 <= this.f32863b && this.f32862a <= f10;
    }

    @qd.m
    public final T b() {
        return this.f32864c;
    }

    public final float c() {
        return this.f32863b;
    }

    public final float d() {
        return this.f32862a;
    }

    public final boolean e(float f10, float f11) {
        return this.f32862a <= f11 && this.f32863b >= f10;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            q3 q3Var = (q3) obj;
            return this.f32862a == q3Var.f32862a && this.f32863b == q3Var.f32863b && Intrinsics.g(this.f32864c, q3Var.f32864c);
        }
        return false;
    }

    public final boolean f(@qd.l q3<T> q3Var) {
        return this.f32862a <= q3Var.f32863b && this.f32863b >= q3Var.f32862a;
    }

    public int hashCode() {
        int iA = androidx.compose.animation.v0.a(this.f32863b, Float.hashCode(this.f32862a) * 31, 31);
        T t10 = this.f32864c;
        return iA + (t10 != null ? t10.hashCode() : 0);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("Interval(start=");
        sb2.append(this.f32862a);
        sb2.append(", end=");
        sb2.append(this.f32863b);
        sb2.append(", data=");
        return androidx.compose.foundation.text.modifiers.g.a(sb2, this.f32864c, ')');
    }

    public /* synthetic */ q3(float f10, float f11, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, (i10 & 4) != 0 ? null : obj);
    }
}