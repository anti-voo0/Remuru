package androidx.compose.animation.core;

import kotlin.Metadata;

/* JADX INFO: compiled from: AnimationVectors.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0090\u0002¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0010\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0002H\u0090\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR*\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00028\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\u0005R\u001a\u0010#\u001a\u00020\u000b8\u0010X\u0090D¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001c\u0010\u001b¨\u0006$"}, d2 = {"Landroidx/compose/animation/core/r;", "Landroidx/compose/animation/core/v;", "", "initVal", "<init>", "(F)V", "", "d", "()V", "g", "()Landroidx/compose/animation/core/r;", "", "index", "a", "(I)F", "value", "e", "(IF)V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "b", "F", "f", "()F", "h", "c", "I", "size", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class r extends v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f6898d = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f6899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6900c;

    public r(float f10) {
        super(null);
        this.f6899b = f10;
        this.f6900c = 1;
    }

    @Override // androidx.compose.animation.core.v
    public float a(int i10) {
        if (i10 == 0) {
            return this.f6899b;
        }
        return 0.0f;
    }

    @Override // androidx.compose.animation.core.v
    public int b() {
        return this.f6900c;
    }

    @Override // androidx.compose.animation.core.v
    public void d() {
        this.f6899b = 0.0f;
    }

    @Override // androidx.compose.animation.core.v
    public void e(int i10, float f10) {
        if (i10 == 0) {
            this.f6899b = f10;
        }
    }

    public boolean equals(@qd.m Object obj) {
        return (obj instanceof r) && ((r) obj).f6899b == this.f6899b;
    }

    public final float f() {
        return this.f6899b;
    }

    @Override // androidx.compose.animation.core.v
    @qd.l
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public r c() {
        return new r(0.0f);
    }

    public final void h(float f10) {
        this.f6899b = f10;
    }

    public int hashCode() {
        return Float.hashCode(this.f6899b);
    }

    @qd.l
    public String toString() {
        return "AnimationVector1D: value = " + this.f6899b;
    }
}