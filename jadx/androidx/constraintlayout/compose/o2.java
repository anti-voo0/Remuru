package androidx.constraintlayout.compose;

import androidx.constraintlayout.compose.z2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TransitionScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@s0
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0007\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b \u0010\u001fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0014\u001a\u0004\b\u001a\u0010\u0015R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0014\u001a\u0004\b!\u0010\u0015R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0018\u0010&\u001a\u0004\b\"\u0010'¨\u0006("}, d2 = {"Landroidx/constraintlayout/compose/o2;", "", "Landroidx/constraintlayout/compose/q;", "anchor", "Landroidx/constraintlayout/compose/a3;", "side", "Landroidx/constraintlayout/compose/y2;", "direction", "", "dragScale", "dragThreshold", "dragAround", "limitBoundsTo", "Landroidx/constraintlayout/compose/b3;", "onTouchUp", "Landroidx/constraintlayout/compose/z2;", "mode", "<init>", "(Landroidx/constraintlayout/compose/q;Landroidx/constraintlayout/compose/a3;Landroidx/constraintlayout/compose/y2;FFLandroidx/constraintlayout/compose/q;Landroidx/constraintlayout/compose/q;Landroidx/constraintlayout/compose/b3;Landroidx/constraintlayout/compose/z2;)V", "a", "Landroidx/constraintlayout/compose/q;", "()Landroidx/constraintlayout/compose/q;", "b", "Landroidx/constraintlayout/compose/a3;", "i", "()Landroidx/constraintlayout/compose/a3;", "c", "Landroidx/constraintlayout/compose/y2;", "()Landroidx/constraintlayout/compose/y2;", "d", "F", "()F", "e", "f", "g", "h", "Landroidx/constraintlayout/compose/b3;", "()Landroidx/constraintlayout/compose/b3;", "Landroidx/constraintlayout/compose/z2;", "()Landroidx/constraintlayout/compose/z2;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class o2 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f38204j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final q f38205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final a3 f38206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final y2 f38207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f38208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f38209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final q f38210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final q f38211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final b3 f38212h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final z2 f38213i;

    public o2(@qd.l q qVar, @qd.l a3 a3Var, @qd.l y2 y2Var, float f10, float f11, @qd.m q qVar2, @qd.m q qVar3, @qd.l b3 b3Var, @qd.l z2 z2Var) {
        this.f38205a = qVar;
        this.f38206b = a3Var;
        this.f38207c = y2Var;
        this.f38208d = f10;
        this.f38209e = f11;
        this.f38210f = qVar2;
        this.f38211g = qVar3;
        this.f38212h = b3Var;
        this.f38213i = z2Var;
    }

    @qd.l
    public final q a() {
        return this.f38205a;
    }

    @qd.l
    public final y2 b() {
        return this.f38207c;
    }

    @qd.m
    public final q c() {
        return this.f38210f;
    }

    public final float d() {
        return this.f38208d;
    }

    public final float e() {
        return this.f38209e;
    }

    @qd.m
    public final q f() {
        return this.f38211g;
    }

    @qd.l
    public final z2 g() {
        return this.f38213i;
    }

    @qd.l
    public final b3 h() {
        return this.f38212h;
    }

    @qd.l
    public final a3 i() {
        return this.f38206b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o2(q qVar, a3 a3Var, y2 y2Var, float f10, float f11, q qVar2, q qVar3, b3 b3Var, z2 z2Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        b3 b3VarA;
        float f12 = (i10 & 8) != 0 ? 1.0f : f10;
        float f13 = (i10 & 16) != 0 ? 10.0f : f11;
        q qVar4 = (i10 & 32) != 0 ? null : qVar2;
        q qVar5 = (i10 & 64) != 0 ? null : qVar3;
        if ((i10 & 128) != 0) {
            b3.f37641b.getClass();
            b3VarA = b3.a();
        } else {
            b3VarA = b3Var;
        }
        this(qVar, a3Var, y2Var, f12, f13, qVar4, qVar5, b3VarA, (i10 & 256) != 0 ? z2.a.f(z2.f38563i, 0.0f, 0.0f, 3, null) : z2Var);
    }
}