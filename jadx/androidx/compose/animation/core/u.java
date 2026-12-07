package androidx.compose.animation.core;

import kotlin.Metadata;

/* JADX INFO: compiled from: AnimationVectors.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0090\u0002¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0013\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0002H\u0090\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR*\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00028\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00028\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R*\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00028\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010 \u001a\u0004\b(\u0010\"\"\u0004\b)\u0010$R*\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00028\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010 \u001a\u0004\b*\u0010\"\"\u0004\b+\u0010$R\u001a\u0010-\u001a\u00020\u000e8\u0010X\u0090D¢\u0006\f\n\u0004\b!\u0010,\u001a\u0004\b\u001f\u0010\u001e¨\u0006."}, d2 = {"Landroidx/compose/animation/core/u;", "Landroidx/compose/animation/core/v;", "", "v1", "v2", "v3", "v4", "<init>", "(FFFF)V", "", "d", "()V", "j", "()Landroidx/compose/animation/core/u;", "", "index", "a", "(I)F", "value", "e", "(IF)V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "b", "F", "f", "()F", "k", "(F)V", "c", "g", "l", "h", "m", "i", "n", "I", "size", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class u extends v {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f6957g = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f6958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f6959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f6960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f6961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f6962f;

    public u(float f10, float f11, float f12, float f13) {
        super(null);
        this.f6958b = f10;
        this.f6959c = f11;
        this.f6960d = f12;
        this.f6961e = f13;
        this.f6962f = 4;
    }

    @Override // androidx.compose.animation.core.v
    public float a(int i10) {
        if (i10 == 0) {
            return this.f6958b;
        }
        if (i10 == 1) {
            return this.f6959c;
        }
        if (i10 == 2) {
            return this.f6960d;
        }
        if (i10 != 3) {
            return 0.0f;
        }
        return this.f6961e;
    }

    @Override // androidx.compose.animation.core.v
    public int b() {
        return this.f6962f;
    }

    @Override // androidx.compose.animation.core.v
    public void d() {
        this.f6958b = 0.0f;
        this.f6959c = 0.0f;
        this.f6960d = 0.0f;
        this.f6961e = 0.0f;
    }

    @Override // androidx.compose.animation.core.v
    public void e(int i10, float f10) {
        if (i10 == 0) {
            this.f6958b = f10;
            return;
        }
        if (i10 == 1) {
            this.f6959c = f10;
        } else if (i10 == 2) {
            this.f6960d = f10;
        } else {
            if (i10 != 3) {
                return;
            }
            this.f6961e = f10;
        }
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return uVar.f6958b == this.f6958b && uVar.f6959c == this.f6959c && uVar.f6960d == this.f6960d && uVar.f6961e == this.f6961e;
    }

    public final float f() {
        return this.f6958b;
    }

    public final float g() {
        return this.f6959c;
    }

    public final float h() {
        return this.f6960d;
    }

    public int hashCode() {
        return Float.hashCode(this.f6961e) + androidx.compose.animation.v0.a(this.f6960d, androidx.compose.animation.v0.a(this.f6959c, Float.hashCode(this.f6958b) * 31, 31), 31);
    }

    public final float i() {
        return this.f6961e;
    }

    @Override // androidx.compose.animation.core.v
    @qd.l
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public u c() {
        return new u(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public final void k(float f10) {
        this.f6958b = f10;
    }

    public final void l(float f10) {
        this.f6959c = f10;
    }

    public final void m(float f10) {
        this.f6960d = f10;
    }

    public final void n(float f10) {
        this.f6961e = f10;
    }

    @qd.l
    public String toString() {
        return "AnimationVector4D: v1 = " + this.f6958b + ", v2 = " + this.f6959c + ", v3 = " + this.f6960d + ", v4 = " + this.f6961e;
    }
}