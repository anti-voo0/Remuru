package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\r\"\b\b\u0001\u0010\n*\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Landroidx/compose/animation/core/s2;", "T", "Landroidx/compose/animation/core/z0;", "", "dampingRatio", "stiffness", "visibilityThreshold", "<init>", "(FFLjava/lang/Object;)V", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/b4;", "converter", "Landroidx/compose/animation/core/j5;", "k", "(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/j5;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "F", "h", "()F", "b", "i", "c", "Ljava/lang/Object;", "j", "()Ljava/lang/Object;", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class s2<T> implements z0<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f6912d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f6913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f6914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final T f6915c;

    public s2() {
        this(0.0f, 0.0f, null, 7, null);
    }

    public boolean equals(@qd.m Object obj) {
        if (obj instanceof s2) {
            s2 s2Var = (s2) obj;
            if (s2Var.f6913a == this.f6913a && s2Var.f6914b == this.f6914b && Intrinsics.g(s2Var.f6915c, this.f6915c)) {
                return true;
            }
        }
        return false;
    }

    public final float h() {
        return this.f6913a;
    }

    public int hashCode() {
        T t10 = this.f6915c;
        return Float.hashCode(this.f6914b) + androidx.compose.animation.v0.a(this.f6913a, (t10 != null ? t10.hashCode() : 0) * 31, 31);
    }

    public final float i() {
        return this.f6914b;
    }

    @qd.m
    public final T j() {
        return this.f6915c;
    }

    @Override // androidx.compose.animation.core.n
    @qd.l
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public <V extends v> j5<V> a(@qd.l b4<T, V> b4Var) {
        return new j5<>(this.f6913a, this.f6914b, o.b(b4Var, this.f6915c));
    }

    public s2(float f10, float f11, @qd.m T t10) {
        this.f6913a = f10;
        this.f6914b = f11;
        this.f6915c = t10;
    }

    public /* synthetic */ s2(float f10, float f11, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 1.0f : f10, (i10 & 2) != 0 ? 1500.0f : f11, (i10 & 4) != 0 ? null : obj);
    }
}