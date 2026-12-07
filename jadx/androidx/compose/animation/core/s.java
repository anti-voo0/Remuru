package androidx.compose.animation.core;

import kotlin.Metadata;

/* JADX INFO: compiled from: AnimationVectors.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0090\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0011\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0090\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR*\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00028\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00028\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R\u001a\u0010'\u001a\u00020\f8\u0010X\u0090D¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b\u001d\u0010\u001c¨\u0006("}, d2 = {"Landroidx/compose/animation/core/s;", "Landroidx/compose/animation/core/v;", "", "v1", "v2", "<init>", "(FF)V", "", "d", "()V", "h", "()Landroidx/compose/animation/core/s;", "", "index", "a", "(I)F", "value", "e", "(IF)V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "b", "F", "f", "()F", "i", "(F)V", "c", "g", "j", "I", "size", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class s extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f6903e = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f6904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f6905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6906d;

    public s(float f10, float f11) {
        super(null);
        this.f6904b = f10;
        this.f6905c = f11;
        this.f6906d = 2;
    }

    @Override // androidx.compose.animation.core.v
    public float a(int i10) {
        if (i10 == 0) {
            return this.f6904b;
        }
        if (i10 != 1) {
            return 0.0f;
        }
        return this.f6905c;
    }

    @Override // androidx.compose.animation.core.v
    public int b() {
        return this.f6906d;
    }

    @Override // androidx.compose.animation.core.v
    public void d() {
        this.f6904b = 0.0f;
        this.f6905c = 0.0f;
    }

    @Override // androidx.compose.animation.core.v
    public void e(int i10, float f10) {
        if (i10 == 0) {
            this.f6904b = f10;
        } else {
            if (i10 != 1) {
                return;
            }
            this.f6905c = f10;
        }
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return sVar.f6904b == this.f6904b && sVar.f6905c == this.f6905c;
    }

    public final float f() {
        return this.f6904b;
    }

    public final float g() {
        return this.f6905c;
    }

    @Override // androidx.compose.animation.core.v
    @qd.l
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public s c() {
        return new s(0.0f, 0.0f);
    }

    public int hashCode() {
        return Float.hashCode(this.f6905c) + (Float.hashCode(this.f6904b) * 31);
    }

    public final void i(float f10) {
        this.f6904b = f10;
    }

    public final void j(float f10) {
        this.f6905c = f10;
    }

    @qd.l
    public String toString() {
        return "AnimationVector2D: v1 = " + this.f6904b + ", v2 = " + this.f6905c;
    }
}