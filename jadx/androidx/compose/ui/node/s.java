package androidx.compose.ui.node;

import androidx.camera.core.impl.r3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TouchBoundsExpansion.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0010B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016JB\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\"\u001a\u0004\b#\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\"\u001a\u0004\b$\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\"\u001a\u0004\b%\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\"\u001a\u0004\b&\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010'\u001a\u0004\b(\u0010\u0016¨\u0006)"}, d2 = {"Landroidx/compose/ui/node/s;", "", "Landroidx/compose/ui/unit/i;", "start", "top", "end", "bottom", "", "isLayoutDirectionAware", "<init>", "(FFFFZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/node/p2;", "m", "(Landroidx/compose/ui/unit/e;)J", "a", "()F", "b", "c", "d", "e", "()Z", "f", "(FFFFZ)Landroidx/compose/ui/node/s;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "F", "j", "k", "i", "h", "Z", "l", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nTouchBoundsExpansion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TouchBoundsExpansion.kt\nandroidx/compose/ui/node/DpTouchBoundsExpansion\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,249:1\n103#2,4:250\n103#2,4:254\n103#2,4:258\n103#2,4:262\n*S KotlinDebug\n*F\n+ 1 TouchBoundsExpansion.kt\nandroidx/compose/ui/node/DpTouchBoundsExpansion\n*L\n165#1:250,4\n166#1:254,4\n167#1:258,4\n168#1:262,4\n*E\n"})
public final class s {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final a f34788f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f34789g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f34790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f34791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f34792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f34793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f34794e;

    /* JADX INFO: compiled from: TouchBoundsExpansion.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/node/s$a;", "", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "left", "top", "right", "bottom", "Landroidx/compose/ui/node/s;", "a", "(FFFF)Landroidx/compose/ui/node/s;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTouchBoundsExpansion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TouchBoundsExpansion.kt\nandroidx/compose/ui/node/DpTouchBoundsExpansion$Companion\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,249:1\n118#2:250\n118#2:251\n118#2:252\n118#2:253\n*S KotlinDebug\n*F\n+ 1 TouchBoundsExpansion.kt\nandroidx/compose/ui/node/DpTouchBoundsExpansion$Companion\n*L\n192#1:250\n193#1:251\n194#1:252\n195#1:253\n*E\n"})
    public static final class a {
        private a() {
        }

        public static s b(a aVar, float f10, float f11, float f12, float f13, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = 0;
            }
            if ((i10 & 2) != 0) {
                f11 = 0;
            }
            if ((i10 & 4) != 0) {
                f12 = 0;
            }
            if ((i10 & 8) != 0) {
                f13 = 0;
            }
            return aVar.a(f10, f11, f12, f13);
        }

        @qd.l
        public final s a(float f10, float f11, float f12, float f13) {
            return new s(f10, f11, f12, f13, false, null);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ s(float f10, float f11, float f12, float f13, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, z10);
    }

    public static s g(s sVar, float f10, float f11, float f12, float f13, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = sVar.f34790a;
        }
        if ((i10 & 2) != 0) {
            f11 = sVar.f34791b;
        }
        if ((i10 & 4) != 0) {
            f12 = sVar.f34792c;
        }
        if ((i10 & 8) != 0) {
            f13 = sVar.f34793d;
        }
        if ((i10 & 16) != 0) {
            z10 = sVar.f34794e;
        }
        boolean z11 = z10;
        sVar.getClass();
        float f14 = f12;
        return new s(f10, f11, f14, f13, z11);
    }

    public final float a() {
        return this.f34790a;
    }

    public final float b() {
        return this.f34791b;
    }

    public final float c() {
        return this.f34792c;
    }

    public final float d() {
        return this.f34793d;
    }

    public final boolean e() {
        return this.f34794e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return androidx.compose.ui.unit.i.l(this.f34790a, sVar.f34790a) && androidx.compose.ui.unit.i.l(this.f34791b, sVar.f34791b) && androidx.compose.ui.unit.i.l(this.f34792c, sVar.f34792c) && androidx.compose.ui.unit.i.l(this.f34793d, sVar.f34793d) && this.f34794e == sVar.f34794e;
    }

    @qd.l
    public final s f(float f10, float f11, float f12, float f13, boolean z10) {
        return new s(f10, f11, f12, f13, z10);
    }

    public final float h() {
        return this.f34793d;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f34794e) + androidx.compose.animation.v0.a(this.f34793d, androidx.compose.animation.v0.a(this.f34792c, androidx.compose.animation.v0.a(this.f34791b, Float.hashCode(this.f34790a) * 31, 31), 31), 31);
    }

    public final float i() {
        return this.f34792c;
    }

    public final float j() {
        return this.f34790a;
    }

    public final float k() {
        return this.f34791b;
    }

    public final boolean l() {
        return this.f34794e;
    }

    public final long m(@qd.l androidx.compose.ui.unit.e eVar) {
        return p2.f34753b.e(eVar.f8(this.f34790a), eVar.f8(this.f34791b), eVar.f8(this.f34792c), eVar.f8(this.f34793d), this.f34794e);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("DpTouchBoundsExpansion(start=");
        androidx.compose.foundation.j1.a(this.f34790a, sb2, ", top=");
        androidx.compose.foundation.j1.a(this.f34791b, sb2, ", end=");
        androidx.compose.foundation.j1.a(this.f34792c, sb2, ", bottom=");
        androidx.compose.foundation.j1.a(this.f34793d, sb2, ", isLayoutDirectionAware=");
        return r3.a(sb2, this.f34794e, ')');
    }

    private s(float f10, float f11, float f12, float f13, boolean z10) {
        this.f34790a = f10;
        this.f34791b = f11;
        this.f34792c = f12;
        this.f34793d = f13;
        this.f34794e = z10;
        if (!(f10 >= 0.0f)) {
            u0.a.g("Left must be non-negative");
        }
        if (!(f11 >= 0.0f)) {
            u0.a.g("Top must be non-negative");
        }
        if (!(f12 >= 0.0f)) {
            u0.a.g("Right must be non-negative");
        }
        if (f13 >= 0.0f) {
            return;
        }
        u0.a.g("Bottom must be non-negative");
    }
}