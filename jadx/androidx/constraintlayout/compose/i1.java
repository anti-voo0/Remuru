package androidx.constraintlayout.compose;

import androidx.compose.foundation.layout.f7;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: TransitionScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@f7
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR+\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR+\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\t\"\u0004\b\u0013\u0010\u000bR+\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR+\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u0007\u001a\u0004\b\u001a\u0010\t\"\u0004\b\u001b\u0010\u000bR+\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\b\u0010\u0007\u001a\u0004\b\u001d\u0010\t\"\u0004\b\u001e\u0010\u000bR1\u0010$\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020 8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b!\u0010\u0007\u001a\u0004\b\"\u0010\t\"\u0004\b#\u0010\u000bR1\u0010(\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020 8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b%\u0010\u0007\u001a\u0004\b&\u0010\t\"\u0004\b'\u0010\u000bR1\u0010,\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020 8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b)\u0010\u0007\u001a\u0004\b*\u0010\t\"\u0004\b+\u0010\u000bR+\u0010.\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0007\u001a\u0004\b%\u0010\t\"\u0004\b-\u0010\u000bR+\u00100\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u0007\u001a\u0004\b!\u0010\t\"\u0004\b/\u0010\u000bR+\u00102\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u0007\u001a\u0004\b)\u0010\t\"\u0004\b1\u0010\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00063"}, d2 = {"Landroidx/constraintlayout/compose/i1;", "Landroidx/constraintlayout/compose/e;", "<init>", "()V", "", "<set-?>", "d", "Lkotlin/properties/ObservableProperty;", "i", "()F", "u", "(F)V", "alpha", "e", "p", "B", "scaleX", "f", "q", "C", "scaleY", "g", "m", "y", "rotationX", "h", "n", "z", "rotationY", "o", "A", "rotationZ", "Landroidx/compose/ui/unit/i;", "j", "r", "D", "translationX", "k", "s", "E", "translationY", "l", "t", "F", "translationZ", "w", "period", "v", "offset", "x", "phase", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@s0
@SourceDebugExtension({"SMAP\nTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransitionScope.kt\nandroidx/constraintlayout/compose/KeyCycleScope\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,969:1\n149#2:970\n149#2:971\n149#2:972\n*S KotlinDebug\n*F\n+ 1 TransitionScope.kt\nandroidx/constraintlayout/compose/KeyCycleScope\n*L\n594#1:970\n595#1:971\n596#1:972\n*E\n"})
public final class i1 extends e {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final /* synthetic */ KProperty<Object>[] f38071p = {f.a(i1.class, "alpha", "getAlpha()F", 0), f.a(i1.class, "scaleX", "getScaleX()F", 0), f.a(i1.class, "scaleY", "getScaleY()F", 0), f.a(i1.class, "rotationX", "getRotationX()F", 0), f.a(i1.class, "rotationY", "getRotationY()F", 0), f.a(i1.class, "rotationZ", "getRotationZ()F", 0), f.a(i1.class, "translationX", "getTranslationX-D9Ej5fM()F", 0), f.a(i1.class, "translationY", "getTranslationY-D9Ej5fM()F", 0), f.a(i1.class, "translationZ", "getTranslationZ-D9Ej5fM()F", 0), f.a(i1.class, "period", "getPeriod()F", 0), f.a(i1.class, "offset", "getOffset()F", 0), f.a(i1.class, "phase", "getPhase()F", 0)};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f38072q = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38077h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38078i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38079j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38080k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38081l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38082m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38083n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38084o;

    public i1() {
        super(null);
        Float fValueOf = Float.valueOf(1.0f);
        this.f38073d = e.e(this, fValueOf, null, 2, null);
        this.f38074e = e.e(this, fValueOf, null, 2, null);
        this.f38075f = e.e(this, fValueOf, null, 2, null);
        Float fValueOf2 = Float.valueOf(0.0f);
        this.f38076g = e.e(this, fValueOf2, null, 2, null);
        this.f38077h = e.e(this, fValueOf2, null, 2, null);
        this.f38078i = e.e(this, fValueOf2, null, 2, null);
        float f10 = 0;
        this.f38079j = e.e(this, androidx.compose.ui.unit.i.d(f10), null, 2, null);
        this.f38080k = e.e(this, androidx.compose.ui.unit.i.d(f10), null, 2, null);
        this.f38081l = e.e(this, androidx.compose.ui.unit.i.d(f10), null, 2, null);
        this.f38082m = e.e(this, fValueOf2, null, 2, null);
        this.f38083n = e.e(this, fValueOf2, null, 2, null);
        this.f38084o = e.e(this, fValueOf2, null, 2, null);
    }

    public final void A(float f10) {
        this.f38078i.b(this, f38071p[5], Float.valueOf(f10));
    }

    public final void B(float f10) {
        this.f38074e.b(this, f38071p[1], Float.valueOf(f10));
    }

    public final void C(float f10) {
        this.f38075f.b(this, f38071p[2], Float.valueOf(f10));
    }

    public final void D(float f10) {
        this.f38079j.b(this, f38071p[6], androidx.compose.ui.unit.i.d(f10));
    }

    public final void E(float f10) {
        this.f38080k.b(this, f38071p[7], androidx.compose.ui.unit.i.d(f10));
    }

    public final void F(float f10) {
        this.f38081l.b(this, f38071p[8], androidx.compose.ui.unit.i.d(f10));
    }

    public final float i() {
        return ((Number) this.f38073d.a(this, f38071p[0])).floatValue();
    }

    public final float j() {
        return ((Number) this.f38083n.a(this, f38071p[10])).floatValue();
    }

    public final float k() {
        return ((Number) this.f38082m.a(this, f38071p[9])).floatValue();
    }

    public final float l() {
        return ((Number) this.f38084o.a(this, f38071p[11])).floatValue();
    }

    public final float m() {
        return ((Number) this.f38076g.a(this, f38071p[3])).floatValue();
    }

    public final float n() {
        return ((Number) this.f38077h.a(this, f38071p[4])).floatValue();
    }

    public final float o() {
        return ((Number) this.f38078i.a(this, f38071p[5])).floatValue();
    }

    public final float p() {
        return ((Number) this.f38074e.a(this, f38071p[1])).floatValue();
    }

    public final float q() {
        return ((Number) this.f38075f.a(this, f38071p[2])).floatValue();
    }

    public final float r() {
        return ((androidx.compose.ui.unit.i) this.f38079j.a(this, f38071p[6])).u();
    }

    public final float s() {
        return ((androidx.compose.ui.unit.i) this.f38080k.a(this, f38071p[7])).u();
    }

    public final float t() {
        return ((androidx.compose.ui.unit.i) this.f38081l.a(this, f38071p[8])).u();
    }

    public final void u(float f10) {
        this.f38073d.b(this, f38071p[0], Float.valueOf(f10));
    }

    public final void v(float f10) {
        this.f38083n.b(this, f38071p[10], Float.valueOf(f10));
    }

    public final void w(float f10) {
        this.f38082m.b(this, f38071p[9], Float.valueOf(f10));
    }

    public final void x(float f10) {
        this.f38084o.b(this, f38071p[11], Float.valueOf(f10));
    }

    public final void y(float f10) {
        this.f38076g.b(this, f38071p[3], Float.valueOf(f10));
    }

    public final void z(float f10) {
        this.f38077h.b(this, f38071p[4], Float.valueOf(f10));
    }
}