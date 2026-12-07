package androidx.constraintlayout.compose;

import androidx.compose.foundation.layout.f7;
import androidx.constraintlayout.compose.e;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: TransitionScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@f7
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR+\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR+\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\t\"\u0004\b\u0013\u0010\u000bR+\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR+\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u0007\u001a\u0004\b\u001a\u0010\t\"\u0004\b\u001b\u0010\u000bR+\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\b\u0010\u0007\u001a\u0004\b\u001d\u0010\t\"\u0004\b\u001e\u0010\u000bR1\u0010#\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020 8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0016\u0010\u0007\u001a\u0004\b!\u0010\t\"\u0004\b\"\u0010\u000bR1\u0010&\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020 8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001a\u0010\u0007\u001a\u0004\b$\u0010\t\"\u0004\b%\u0010\u000bR1\u0010)\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020 8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001d\u0010\u0007\u001a\u0004\b'\u0010\t\"\u0004\b(\u0010\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006*"}, d2 = {"Landroidx/constraintlayout/compose/g1;", "Landroidx/constraintlayout/compose/e;", "<init>", "()V", "", "<set-?>", "d", "Lkotlin/properties/ObservableProperty;", "i", "()F", "r", "(F)V", "alpha", "e", "m", "v", "scaleX", "f", "n", "w", "scaleY", "g", "j", "s", "rotationX", "h", "k", "t", "rotationY", "l", "u", "rotationZ", "Landroidx/compose/ui/unit/i;", "o", "x", "translationX", "p", "y", "translationY", "q", "z", "translationZ", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@s0
@SourceDebugExtension({"SMAP\nTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransitionScope.kt\nandroidx/constraintlayout/compose/KeyAttributeScope\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,969:1\n149#2:970\n149#2:971\n149#2:972\n*S KotlinDebug\n*F\n+ 1 TransitionScope.kt\nandroidx/constraintlayout/compose/KeyAttributeScope\n*L\n535#1:970\n536#1:971\n537#1:972\n*E\n"})
public final class g1 extends e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final /* synthetic */ KProperty<Object>[] f38006m = {f.a(g1.class, "alpha", "getAlpha()F", 0), f.a(g1.class, "scaleX", "getScaleX()F", 0), f.a(g1.class, "scaleY", "getScaleY()F", 0), f.a(g1.class, "rotationX", "getRotationX()F", 0), f.a(g1.class, "rotationY", "getRotationY()F", 0), f.a(g1.class, "rotationZ", "getRotationZ()F", 0), f.a(g1.class, "translationX", "getTranslationX-D9Ej5fM()F", 0), f.a(g1.class, "translationY", "getTranslationY-D9Ej5fM()F", 0), f.a(g1.class, "translationZ", "getTranslationZ-D9Ej5fM()F", 0)};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f38007n = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38011g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38012h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38013i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38014j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38015k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38016l;

    public g1() {
        super(null);
        Float fValueOf = Float.valueOf(1.0f);
        this.f38008d = new e.b(fValueOf, this, "alpha");
        this.f38009e = new e.b(fValueOf, this, "scaleX");
        this.f38010f = new e.b(fValueOf, this, "scaleY");
        this.f38011g = new e.b(Float.valueOf(0.0f), this, "rotationX");
        this.f38012h = new e.b(Float.valueOf(0.0f), this, "rotationY");
        this.f38013i = new e.b(Float.valueOf(0.0f), this, "rotationZ");
        float f10 = 0;
        this.f38014j = new e.b(androidx.compose.ui.unit.i.d(f10), this, "translationX");
        this.f38015k = new e.b(androidx.compose.ui.unit.i.d(f10), this, "translationY");
        this.f38016l = new e.b(androidx.compose.ui.unit.i.d(f10), this, "translationZ");
    }

    public final float i() {
        return ((Number) this.f38008d.a(this, f38006m[0])).floatValue();
    }

    public final float j() {
        return ((Number) this.f38011g.a(this, f38006m[3])).floatValue();
    }

    public final float k() {
        return ((Number) this.f38012h.a(this, f38006m[4])).floatValue();
    }

    public final float l() {
        return ((Number) this.f38013i.a(this, f38006m[5])).floatValue();
    }

    public final float m() {
        return ((Number) this.f38009e.a(this, f38006m[1])).floatValue();
    }

    public final float n() {
        return ((Number) this.f38010f.a(this, f38006m[2])).floatValue();
    }

    public final float o() {
        return ((androidx.compose.ui.unit.i) this.f38014j.a(this, f38006m[6])).u();
    }

    public final float p() {
        return ((androidx.compose.ui.unit.i) this.f38015k.a(this, f38006m[7])).u();
    }

    public final float q() {
        return ((androidx.compose.ui.unit.i) this.f38016l.a(this, f38006m[8])).u();
    }

    public final void r(float f10) {
        this.f38008d.b(this, f38006m[0], Float.valueOf(f10));
    }

    public final void s(float f10) {
        this.f38011g.b(this, f38006m[3], Float.valueOf(f10));
    }

    public final void t(float f10) {
        this.f38012h.b(this, f38006m[4], Float.valueOf(f10));
    }

    public final void u(float f10) {
        this.f38013i.b(this, f38006m[5], Float.valueOf(f10));
    }

    public final void v(float f10) {
        this.f38009e.b(this, f38006m[1], Float.valueOf(f10));
    }

    public final void w(float f10) {
        this.f38010f.b(this, f38006m[2], Float.valueOf(f10));
    }

    public final void x(float f10) {
        this.f38014j.b(this, f38006m[6], androidx.compose.ui.unit.i.d(f10));
    }

    public final void y(float f10) {
        this.f38015k.b(this, f38006m[7], androidx.compose.ui.unit.i.d(f10));
    }

    public final void z(float f10) {
        this.f38016l.b(this, f38006m[8], androidx.compose.ui.unit.i.d(f10));
    }
}