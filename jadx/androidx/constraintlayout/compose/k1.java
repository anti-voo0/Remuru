package androidx.constraintlayout.compose;

import androidx.compose.foundation.layout.f7;
import kotlin.Metadata;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: TransitionScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@f7
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR+\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR+\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\t\"\u0004\b\u0013\u0010\u000bR+\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR/\u0010\u001f\u001a\u0004\u0018\u00010\u00192\b\u0010\u0005\u001a\u0004\u0018\u00010\u00198F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u0007\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/constraintlayout/compose/k1;", "Landroidx/constraintlayout/compose/e;", "<init>", "()V", "", "<set-?>", "d", "Lkotlin/properties/ObservableProperty;", "l", "()F", "q", "(F)V", "percentX", "e", "m", "r", "percentY", "f", "k", "p", "percentWidth", "g", "j", "o", "percentHeight", "Landroidx/constraintlayout/compose/g0;", "h", "i", "()Landroidx/constraintlayout/compose/g0;", "n", "(Landroidx/constraintlayout/compose/g0;)V", "curveFit", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@s0
public final class k1 extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ KProperty<Object>[] f38108i = {f.a(k1.class, "percentX", "getPercentX()F", 0), f.a(k1.class, "percentY", "getPercentY()F", 0), f.a(k1.class, "percentWidth", "getPercentWidth()F", 0), f.a(k1.class, "percentHeight", "getPercentHeight()F", 0), f.a(k1.class, "curveFit", "getCurveFit()Landroidx/constraintlayout/compose/CurveFit;", 0)};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f38109j = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38114h;

    public k1() {
        super(null);
        Float fValueOf = Float.valueOf(1.0f);
        this.f38110d = e.e(this, fValueOf, null, 2, null);
        this.f38111e = e.e(this, fValueOf, null, 2, null);
        this.f38112f = e.e(this, fValueOf, null, 2, null);
        this.f38113g = e.e(this, Float.valueOf(0.0f), null, 2, null);
        this.f38114h = e.c(this, null, null, 2, null);
    }

    @qd.m
    public final g0 i() {
        return (g0) this.f38114h.a(this, f38108i[4]);
    }

    public final float j() {
        return ((Number) this.f38113g.a(this, f38108i[3])).floatValue();
    }

    public final float k() {
        return ((Number) this.f38112f.a(this, f38108i[2])).floatValue();
    }

    public final float l() {
        return ((Number) this.f38110d.a(this, f38108i[0])).floatValue();
    }

    public final float m() {
        return ((Number) this.f38111e.a(this, f38108i[1])).floatValue();
    }

    public final void n(@qd.m g0 g0Var) {
        this.f38114h.b(this, f38108i[4], g0Var);
    }

    public final void o(float f10) {
        this.f38113g.b(this, f38108i[3], Float.valueOf(f10));
    }

    public final void p(float f10) {
        this.f38112f.b(this, f38108i[2], Float.valueOf(f10));
    }

    public final void q(float f10) {
        this.f38110d.b(this, f38108i[0], Float.valueOf(f10));
    }

    public final void r(float f10) {
        this.f38111e.b(this, f38108i[1], Float.valueOf(f10));
    }
}