package androidx.compose.animation.core;

import kotlin.Metadata;

/* JADX INFO: compiled from: AnimationVectors.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0010¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0090\u0002¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0012\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0002H\u0090\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR*\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00028\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00028\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R*\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00028\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001f\u001a\u0004\b'\u0010!\"\u0004\b(\u0010#R\u001a\u0010*\u001a\u00020\r8\u0010X\u0090D¢\u0006\f\n\u0004\b\u0012\u0010)\u001a\u0004\b\u001e\u0010\u001d¨\u0006+"}, d2 = {"Landroidx/compose/animation/core/t;", "Landroidx/compose/animation/core/v;", "", "v1", "v2", "v3", "<init>", "(FFF)V", "", "d", "()V", "i", "()Landroidx/compose/animation/core/t;", "", "index", "a", "(I)F", "value", "e", "(IF)V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "b", "F", "f", "()F", "j", "(F)V", "c", "g", "k", "h", "l", "I", "size", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class t extends v {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f6918f = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f6919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f6920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f6921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f6922e;

    public t(float f10, float f11, float f12) {
        super(null);
        this.f6919b = f10;
        this.f6920c = f11;
        this.f6921d = f12;
        this.f6922e = 3;
    }

    @Override // androidx.compose.animation.core.v
    public float a(int i10) {
        if (i10 == 0) {
            return this.f6919b;
        }
        if (i10 == 1) {
            return this.f6920c;
        }
        if (i10 != 2) {
            return 0.0f;
        }
        return this.f6921d;
    }

    @Override // androidx.compose.animation.core.v
    public int b() {
        return this.f6922e;
    }

    @Override // androidx.compose.animation.core.v
    public void d() {
        this.f6919b = 0.0f;
        this.f6920c = 0.0f;
        this.f6921d = 0.0f;
    }

    @Override // androidx.compose.animation.core.v
    public void e(int i10, float f10) {
        if (i10 == 0) {
            this.f6919b = f10;
        } else if (i10 == 1) {
            this.f6920c = f10;
        } else {
            if (i10 != 2) {
                return;
            }
            this.f6921d = f10;
        }
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return tVar.f6919b == this.f6919b && tVar.f6920c == this.f6920c && tVar.f6921d == this.f6921d;
    }

    public final float f() {
        return this.f6919b;
    }

    public final float g() {
        return this.f6920c;
    }

    public final float h() {
        return this.f6921d;
    }

    public int hashCode() {
        return Float.hashCode(this.f6921d) + androidx.compose.animation.v0.a(this.f6920c, Float.hashCode(this.f6919b) * 31, 31);
    }

    @Override // androidx.compose.animation.core.v
    @qd.l
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public t c() {
        return new t(0.0f, 0.0f, 0.0f);
    }

    public final void j(float f10) {
        this.f6919b = f10;
    }

    public final void k(float f10) {
        this.f6920c = f10;
    }

    public final void l(float f10) {
        this.f6921d = f10;
    }

    @qd.l
    public String toString() {
        return "AnimationVector3D: v1 = " + this.f6919b + ", v2 = " + this.f6920c + ", v3 = " + this.f6921d;
    }
}