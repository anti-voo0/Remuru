package androidx.compose.ui.graphics.vector;

import androidx.compose.animation.v0;
import androidx.compose.animation.y2;
import androidx.compose.runtime.z2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PathNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0013\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u0007B\u001d\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t\u0082\u0001\u0013\u001c\u001d\u001e\u001f !\"#$%&'()*+,-.¨\u0006/"}, d2 = {"Landroidx/compose/ui/graphics/vector/h;", "", "", "isCurve", "isQuad", "<init>", "(ZZ)V", "a", "Z", "()Z", "b", "n", "f", "m", "e", "l", "d", "r", "s", "k", "c", "p", "h", "o", "g", "q", "i", "j", "Landroidx/compose/ui/graphics/vector/h$a;", "Landroidx/compose/ui/graphics/vector/h$b;", "Landroidx/compose/ui/graphics/vector/h$c;", "Landroidx/compose/ui/graphics/vector/h$d;", "Landroidx/compose/ui/graphics/vector/h$e;", "Landroidx/compose/ui/graphics/vector/h$f;", "Landroidx/compose/ui/graphics/vector/h$g;", "Landroidx/compose/ui/graphics/vector/h$h;", "Landroidx/compose/ui/graphics/vector/h$i;", "Landroidx/compose/ui/graphics/vector/h$j;", "Landroidx/compose/ui/graphics/vector/h$k;", "Landroidx/compose/ui/graphics/vector/h$l;", "Landroidx/compose/ui/graphics/vector/h$m;", "Landroidx/compose/ui/graphics/vector/h$n;", "Landroidx/compose/ui/graphics/vector/h$o;", "Landroidx/compose/ui/graphics/vector/h$p;", "Landroidx/compose/ui/graphics/vector/h$q;", "Landroidx/compose/ui/graphics/vector/h$r;", "Landroidx/compose/ui/graphics/vector/h$s;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f33159c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f33160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f33161b;

    /* JADX INFO: compiled from: PathNode.kt */
    @z2
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJV\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b#\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\"\u001a\u0004\b$\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\"\u001a\u0004\b%\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010&\u001a\u0004\b'\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010&\u001a\u0004\b(\u0010\u0012R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\"\u001a\u0004\b)\u0010\u000eR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\"\u001a\u0004\b*\u0010\u000e¨\u0006+"}, d2 = {"Landroidx/compose/ui/graphics/vector/h$a;", "Landroidx/compose/ui/graphics/vector/h;", "", "horizontalEllipseRadius", "verticalEllipseRadius", "theta", "", "isMoreThanHalf", "isPositiveArc", "arcStartX", "arcStartY", "<init>", "(FFFZZFF)V", "c", "()F", "d", "e", "f", "()Z", "g", "h", "i", "j", "(FFFZZFF)Landroidx/compose/ui/graphics/vector/h$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "F", "n", "p", "o", "Z", "q", "r", "l", "m", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends h {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final int f33162k = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f33163d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f33164e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f33165f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f33166g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f33167h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final float f33168i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final float f33169j;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            boolean z12 = false;
            super(z12, z12, 3, null);
            this.f33163d = f10;
            this.f33164e = f11;
            this.f33165f = f12;
            this.f33166g = z10;
            this.f33167h = z11;
            this.f33168i = f13;
            this.f33169j = f14;
        }

        public static a k(a aVar, float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = aVar.f33163d;
            }
            if ((i10 & 2) != 0) {
                f11 = aVar.f33164e;
            }
            if ((i10 & 4) != 0) {
                f12 = aVar.f33165f;
            }
            if ((i10 & 8) != 0) {
                z10 = aVar.f33166g;
            }
            if ((i10 & 16) != 0) {
                z11 = aVar.f33167h;
            }
            if ((i10 & 32) != 0) {
                f13 = aVar.f33168i;
            }
            if ((i10 & 64) != 0) {
                f14 = aVar.f33169j;
            }
            float f15 = f14;
            aVar.getClass();
            float f16 = f13;
            boolean z12 = z11;
            float f17 = f12;
            return new a(f10, f11, f17, z10, z12, f16, f15);
        }

        public final float c() {
            return this.f33163d;
        }

        public final float d() {
            return this.f33164e;
        }

        public final float e() {
            return this.f33165f;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Float.compare(this.f33163d, aVar.f33163d) == 0 && Float.compare(this.f33164e, aVar.f33164e) == 0 && Float.compare(this.f33165f, aVar.f33165f) == 0 && this.f33166g == aVar.f33166g && this.f33167h == aVar.f33167h && Float.compare(this.f33168i, aVar.f33168i) == 0 && Float.compare(this.f33169j, aVar.f33169j) == 0;
        }

        public final boolean f() {
            return this.f33166g;
        }

        public final boolean g() {
            return this.f33167h;
        }

        public final float h() {
            return this.f33168i;
        }

        public int hashCode() {
            return Float.hashCode(this.f33169j) + v0.a(this.f33168i, y2.a(this.f33167h, y2.a(this.f33166g, v0.a(this.f33165f, v0.a(this.f33164e, Float.hashCode(this.f33163d) * 31, 31), 31), 31), 31), 31);
        }

        public final float i() {
            return this.f33169j;
        }

        @qd.l
        public final a j(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            return new a(f10, f11, f12, z10, z11, f13, f14);
        }

        public final float l() {
            return this.f33168i;
        }

        public final float m() {
            return this.f33169j;
        }

        public final float n() {
            return this.f33163d;
        }

        public final float o() {
            return this.f33165f;
        }

        public final float p() {
            return this.f33164e;
        }

        public final boolean q() {
            return this.f33166g;
        }

        public final boolean r() {
            return this.f33167h;
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("ArcTo(horizontalEllipseRadius=");
            sb2.append(this.f33163d);
            sb2.append(", verticalEllipseRadius=");
            sb2.append(this.f33164e);
            sb2.append(", theta=");
            sb2.append(this.f33165f);
            sb2.append(", isMoreThanHalf=");
            sb2.append(this.f33166g);
            sb2.append(", isPositiveArc=");
            sb2.append(this.f33167h);
            sb2.append(", arcStartX=");
            sb2.append(this.f33168i);
            sb2.append(", arcStartY=");
            return androidx.compose.animation.e.a(sb2, this.f33169j, ')');
        }
    }

    /* JADX INFO: compiled from: PathNode.kt */
    @z2
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/vector/h$b;", "Landroidx/compose/ui/graphics/vector/h;", "<init>", "()V", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends h {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final b f33170d = new b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f33171e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private b() {
            boolean z10 = false;
            super(z10, z10, 3, null);
        }
    }

    /* JADX INFO: compiled from: PathNode.kt */
    @z2
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJL\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b!\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b\"\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b#\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b$\u0010\fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001f\u001a\u0004\b%\u0010\f¨\u0006&"}, d2 = {"Landroidx/compose/ui/graphics/vector/h$c;", "Landroidx/compose/ui/graphics/vector/h;", "", "x1", "y1", "x2", "y2", "x3", "y3", "<init>", "(FFFFFF)V", "c", "()F", "d", "e", "f", "g", "h", "i", "(FFFFFF)Landroidx/compose/ui/graphics/vector/h$c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "k", "n", "l", "o", "m", "p", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends h {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f33172j = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f33173d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f33174e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f33175f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final float f33176g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final float f33177h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final float f33178i;

        public c(float f10, float f11, float f12, float f13, float f14, float f15) {
            super(true, false, 2, null);
            this.f33173d = f10;
            this.f33174e = f11;
            this.f33175f = f12;
            this.f33176g = f13;
            this.f33177h = f14;
            this.f33178i = f15;
        }

        public static c j(c cVar, float f10, float f11, float f12, float f13, float f14, float f15, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = cVar.f33173d;
            }
            if ((i10 & 2) != 0) {
                f11 = cVar.f33174e;
            }
            if ((i10 & 4) != 0) {
                f12 = cVar.f33175f;
            }
            if ((i10 & 8) != 0) {
                f13 = cVar.f33176g;
            }
            if ((i10 & 16) != 0) {
                f14 = cVar.f33177h;
            }
            if ((i10 & 32) != 0) {
                f15 = cVar.f33178i;
            }
            float f16 = f15;
            cVar.getClass();
            float f17 = f14;
            float f18 = f12;
            return new c(f10, f11, f18, f13, f17, f16);
        }

        public final float c() {
            return this.f33173d;
        }

        public final float d() {
            return this.f33174e;
        }

        public final float e() {
            return this.f33175f;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Float.compare(this.f33173d, cVar.f33173d) == 0 && Float.compare(this.f33174e, cVar.f33174e) == 0 && Float.compare(this.f33175f, cVar.f33175f) == 0 && Float.compare(this.f33176g, cVar.f33176g) == 0 && Float.compare(this.f33177h, cVar.f33177h) == 0 && Float.compare(this.f33178i, cVar.f33178i) == 0;
        }

        public final float f() {
            return this.f33176g;
        }

        public final float g() {
            return this.f33177h;
        }

        public final float h() {
            return this.f33178i;
        }

        public int hashCode() {
            return Float.hashCode(this.f33178i) + v0.a(this.f33177h, v0.a(this.f33176g, v0.a(this.f33175f, v0.a(this.f33174e, Float.hashCode(this.f33173d) * 31, 31), 31), 31), 31);
        }

        @qd.l
        public final c i(float f10, float f11, float f12, float f13, float f14, float f15) {
            return new c(f10, f11, f12, f13, f14, f15);
        }

        public final float k() {
            return this.f33173d;
        }

        public final float l() {
            return this.f33175f;
        }

        public final float m() {
            return this.f33177h;
        }

        public final float n() {
            return this.f33174e;
        }

        public final float o() {
            return this.f33176g;
        }

        public final float p() {
            return this.f33178i;
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("CurveTo(x1=");
            sb2.append(this.f33173d);
            sb2.append(", y1=");
            sb2.append(this.f33174e);
            sb2.append(", x2=");
            sb2.append(this.f33175f);
            sb2.append(", y2=");
            sb2.append(this.f33176g);
            sb2.append(", x3=");
            sb2.append(this.f33177h);
            sb2.append(", y3=");
            return androidx.compose.animation.e.a(sb2, this.f33178i, ')');
        }
    }

    /* JADX INFO: compiled from: PathNode.kt */
    @z2
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/graphics/vector/h$d;", "Landroidx/compose/ui/graphics/vector/h;", "", "x", "<init>", "(F)V", "c", "()F", "d", "(F)Landroidx/compose/ui/graphics/vector/h$d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "f", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f33179e = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f33180d;

        /* JADX WARN: Illegal instructions before constructor call */
        public d(float f10) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.f33180d = f10;
        }

        public static d e(d dVar, float f10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = dVar.f33180d;
            }
            dVar.getClass();
            return new d(f10);
        }

        public final float c() {
            return this.f33180d;
        }

        @qd.l
        public final d d(float f10) {
            return new d(f10);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Float.compare(this.f33180d, ((d) obj).f33180d) == 0;
        }

        public final float f() {
            return this.f33180d;
        }

        public int hashCode() {
            return Float.hashCode(this.f33180d);
        }

        @qd.l
        public String toString() {
            return androidx.compose.animation.e.a(new StringBuilder("HorizontalTo(x="), this.f33180d, ')');
        }
    }

    /* JADX INFO: compiled from: PathNode.kt */
    @z2
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/graphics/vector/h$e;", "Landroidx/compose/ui/graphics/vector/h;", "", "x", "y", "<init>", "(FF)V", "c", "()F", "d", "e", "(FF)Landroidx/compose/ui/graphics/vector/h$e;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "g", "h", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e extends h {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f33181f = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f33182d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f33183e;

        /* JADX WARN: Illegal instructions before constructor call */
        public e(float f10, float f11) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.f33182d = f10;
            this.f33183e = f11;
        }

        public static e f(e eVar, float f10, float f11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = eVar.f33182d;
            }
            if ((i10 & 2) != 0) {
                f11 = eVar.f33183e;
            }
            eVar.getClass();
            return new e(f10, f11);
        }

        public final float c() {
            return this.f33182d;
        }

        public final float d() {
            return this.f33183e;
        }

        @qd.l
        public final e e(float f10, float f11) {
            return new e(f10, f11);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Float.compare(this.f33182d, eVar.f33182d) == 0 && Float.compare(this.f33183e, eVar.f33183e) == 0;
        }

        public final float g() {
            return this.f33182d;
        }

        public final float h() {
            return this.f33183e;
        }

        public int hashCode() {
            return Float.hashCode(this.f33183e) + (Float.hashCode(this.f33182d) * 31);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("LineTo(x=");
            sb2.append(this.f33182d);
            sb2.append(", y=");
            return androidx.compose.animation.e.a(sb2, this.f33183e, ')');
        }
    }

    /* JADX INFO: compiled from: PathNode.kt */
    @z2
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/graphics/vector/h$f;", "Landroidx/compose/ui/graphics/vector/h;", "", "x", "y", "<init>", "(FF)V", "c", "()F", "d", "e", "(FF)Landroidx/compose/ui/graphics/vector/h$f;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "g", "h", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f extends h {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f33184f = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f33185d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f33186e;

        /* JADX WARN: Illegal instructions before constructor call */
        public f(float f10, float f11) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.f33185d = f10;
            this.f33186e = f11;
        }

        public static f f(f fVar, float f10, float f11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = fVar.f33185d;
            }
            if ((i10 & 2) != 0) {
                f11 = fVar.f33186e;
            }
            fVar.getClass();
            return new f(f10, f11);
        }

        public final float c() {
            return this.f33185d;
        }

        public final float d() {
            return this.f33186e;
        }

        @qd.l
        public final f e(float f10, float f11) {
            return new f(f10, f11);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Float.compare(this.f33185d, fVar.f33185d) == 0 && Float.compare(this.f33186e, fVar.f33186e) == 0;
        }

        public final float g() {
            return this.f33185d;
        }

        public final float h() {
            return this.f33186e;
        }

        public int hashCode() {
            return Float.hashCode(this.f33186e) + (Float.hashCode(this.f33185d) * 31);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("MoveTo(x=");
            sb2.append(this.f33185d);
            sb2.append(", y=");
            return androidx.compose.animation.e.a(sb2, this.f33186e, ')');
        }
    }

    /* JADX INFO: compiled from: PathNode.kt */
    @z2
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001d\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u001e\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b\u001f\u0010\n¨\u0006 "}, d2 = {"Landroidx/compose/ui/graphics/vector/h$g;", "Landroidx/compose/ui/graphics/vector/h;", "", "x1", "y1", "x2", "y2", "<init>", "(FFFF)V", "c", "()F", "d", "e", "f", "g", "(FFFF)Landroidx/compose/ui/graphics/vector/h$g;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "i", "k", "j", "l", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g extends h {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f33187h = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f33188d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f33189e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f33190f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final float f33191g;

        public g(float f10, float f11, float f12, float f13) {
            super(false, true, 1 == true ? 1 : 0, null);
            this.f33188d = f10;
            this.f33189e = f11;
            this.f33190f = f12;
            this.f33191g = f13;
        }

        public static g h(g gVar, float f10, float f11, float f12, float f13, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = gVar.f33188d;
            }
            if ((i10 & 2) != 0) {
                f11 = gVar.f33189e;
            }
            if ((i10 & 4) != 0) {
                f12 = gVar.f33190f;
            }
            if ((i10 & 8) != 0) {
                f13 = gVar.f33191g;
            }
            gVar.getClass();
            return new g(f10, f11, f12, f13);
        }

        public final float c() {
            return this.f33188d;
        }

        public final float d() {
            return this.f33189e;
        }

        public final float e() {
            return this.f33190f;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Float.compare(this.f33188d, gVar.f33188d) == 0 && Float.compare(this.f33189e, gVar.f33189e) == 0 && Float.compare(this.f33190f, gVar.f33190f) == 0 && Float.compare(this.f33191g, gVar.f33191g) == 0;
        }

        public final float f() {
            return this.f33191g;
        }

        @qd.l
        public final g g(float f10, float f11, float f12, float f13) {
            return new g(f10, f11, f12, f13);
        }

        public int hashCode() {
            return Float.hashCode(this.f33191g) + v0.a(this.f33190f, v0.a(this.f33189e, Float.hashCode(this.f33188d) * 31, 31), 31);
        }

        public final float i() {
            return this.f33188d;
        }

        public final float j() {
            return this.f33190f;
        }

        public final float k() {
            return this.f33189e;
        }

        public final float l() {
            return this.f33191g;
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("QuadTo(x1=");
            sb2.append(this.f33188d);
            sb2.append(", y1=");
            sb2.append(this.f33189e);
            sb2.append(", x2=");
            sb2.append(this.f33190f);
            sb2.append(", y2=");
            return androidx.compose.animation.e.a(sb2, this.f33191g, ')');
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.vector.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PathNode.kt */
    @z2
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001d\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u001e\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b\u001f\u0010\n¨\u0006 "}, d2 = {"Landroidx/compose/ui/graphics/vector/h$h;", "Landroidx/compose/ui/graphics/vector/h;", "", "x1", "y1", "x2", "y2", "<init>", "(FFFF)V", "c", "()F", "d", "e", "f", "g", "(FFFF)Landroidx/compose/ui/graphics/vector/h$h;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "i", "k", "j", "l", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0240h extends h {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f33192h = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f33193d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f33194e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f33195f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final float f33196g;

        public C0240h(float f10, float f11, float f12, float f13) {
            super(true, false, 2, null);
            this.f33193d = f10;
            this.f33194e = f11;
            this.f33195f = f12;
            this.f33196g = f13;
        }

        public static C0240h h(C0240h c0240h, float f10, float f11, float f12, float f13, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = c0240h.f33193d;
            }
            if ((i10 & 2) != 0) {
                f11 = c0240h.f33194e;
            }
            if ((i10 & 4) != 0) {
                f12 = c0240h.f33195f;
            }
            if ((i10 & 8) != 0) {
                f13 = c0240h.f33196g;
            }
            c0240h.getClass();
            return new C0240h(f10, f11, f12, f13);
        }

        public final float c() {
            return this.f33193d;
        }

        public final float d() {
            return this.f33194e;
        }

        public final float e() {
            return this.f33195f;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0240h)) {
                return false;
            }
            C0240h c0240h = (C0240h) obj;
            return Float.compare(this.f33193d, c0240h.f33193d) == 0 && Float.compare(this.f33194e, c0240h.f33194e) == 0 && Float.compare(this.f33195f, c0240h.f33195f) == 0 && Float.compare(this.f33196g, c0240h.f33196g) == 0;
        }

        public final float f() {
            return this.f33196g;
        }

        @qd.l
        public final C0240h g(float f10, float f11, float f12, float f13) {
            return new C0240h(f10, f11, f12, f13);
        }

        public int hashCode() {
            return Float.hashCode(this.f33196g) + v0.a(this.f33195f, v0.a(this.f33194e, Float.hashCode(this.f33193d) * 31, 31), 31);
        }

        public final float i() {
            return this.f33193d;
        }

        public final float j() {
            return this.f33195f;
        }

        public final float k() {
            return this.f33194e;
        }

        public final float l() {
            return this.f33196g;
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("ReflectiveCurveTo(x1=");
            sb2.append(this.f33193d);
            sb2.append(", y1=");
            sb2.append(this.f33194e);
            sb2.append(", x2=");
            sb2.append(this.f33195f);
            sb2.append(", y2=");
            return androidx.compose.animation.e.a(sb2, this.f33196g, ')');
        }
    }

    /* JADX INFO: compiled from: PathNode.kt */
    @z2
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/graphics/vector/h$i;", "Landroidx/compose/ui/graphics/vector/h;", "", "x", "y", "<init>", "(FF)V", "c", "()F", "d", "e", "(FF)Landroidx/compose/ui/graphics/vector/h$i;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "g", "h", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class i extends h {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f33197f = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f33198d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f33199e;

        public i(float f10, float f11) {
            super(false, true, 1 == true ? 1 : 0, null);
            this.f33198d = f10;
            this.f33199e = f11;
        }

        public static i f(i iVar, float f10, float f11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = iVar.f33198d;
            }
            if ((i10 & 2) != 0) {
                f11 = iVar.f33199e;
            }
            iVar.getClass();
            return new i(f10, f11);
        }

        public final float c() {
            return this.f33198d;
        }

        public final float d() {
            return this.f33199e;
        }

        @qd.l
        public final i e(float f10, float f11) {
            return new i(f10, f11);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Float.compare(this.f33198d, iVar.f33198d) == 0 && Float.compare(this.f33199e, iVar.f33199e) == 0;
        }

        public final float g() {
            return this.f33198d;
        }

        public final float h() {
            return this.f33199e;
        }

        public int hashCode() {
            return Float.hashCode(this.f33199e) + (Float.hashCode(this.f33198d) * 31);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("ReflectiveQuadTo(x=");
            sb2.append(this.f33198d);
            sb2.append(", y=");
            return androidx.compose.animation.e.a(sb2, this.f33199e, ')');
        }
    }

    /* JADX INFO: compiled from: PathNode.kt */
    @z2
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJV\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b#\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\"\u001a\u0004\b$\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\"\u001a\u0004\b%\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010&\u001a\u0004\b'\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010&\u001a\u0004\b(\u0010\u0012R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\"\u001a\u0004\b)\u0010\u000eR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\"\u001a\u0004\b*\u0010\u000e¨\u0006+"}, d2 = {"Landroidx/compose/ui/graphics/vector/h$j;", "Landroidx/compose/ui/graphics/vector/h;", "", "horizontalEllipseRadius", "verticalEllipseRadius", "theta", "", "isMoreThanHalf", "isPositiveArc", "arcStartDx", "arcStartDy", "<init>", "(FFFZZFF)V", "c", "()F", "d", "e", "f", "()Z", "g", "h", "i", "j", "(FFFZZFF)Landroidx/compose/ui/graphics/vector/h$j;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "F", "n", "p", "o", "Z", "q", "r", "l", "m", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class j extends h {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final int f33200k = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f33201d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f33202e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f33203f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f33204g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f33205h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final float f33206i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final float f33207j;

        /* JADX WARN: Illegal instructions before constructor call */
        public j(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            boolean z12 = false;
            super(z12, z12, 3, null);
            this.f33201d = f10;
            this.f33202e = f11;
            this.f33203f = f12;
            this.f33204g = z10;
            this.f33205h = z11;
            this.f33206i = f13;
            this.f33207j = f14;
        }

        public static j k(j jVar, float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = jVar.f33201d;
            }
            if ((i10 & 2) != 0) {
                f11 = jVar.f33202e;
            }
            if ((i10 & 4) != 0) {
                f12 = jVar.f33203f;
            }
            if ((i10 & 8) != 0) {
                z10 = jVar.f33204g;
            }
            if ((i10 & 16) != 0) {
                z11 = jVar.f33205h;
            }
            if ((i10 & 32) != 0) {
                f13 = jVar.f33206i;
            }
            if ((i10 & 64) != 0) {
                f14 = jVar.f33207j;
            }
            float f15 = f14;
            jVar.getClass();
            float f16 = f13;
            boolean z12 = z11;
            float f17 = f12;
            return new j(f10, f11, f17, z10, z12, f16, f15);
        }

        public final float c() {
            return this.f33201d;
        }

        public final float d() {
            return this.f33202e;
        }

        public final float e() {
            return this.f33203f;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return Float.compare(this.f33201d, jVar.f33201d) == 0 && Float.compare(this.f33202e, jVar.f33202e) == 0 && Float.compare(this.f33203f, jVar.f33203f) == 0 && this.f33204g == jVar.f33204g && this.f33205h == jVar.f33205h && Float.compare(this.f33206i, jVar.f33206i) == 0 && Float.compare(this.f33207j, jVar.f33207j) == 0;
        }

        public final boolean f() {
            return this.f33204g;
        }

        public final boolean g() {
            return this.f33205h;
        }

        public final float h() {
            return this.f33206i;
        }

        public int hashCode() {
            return Float.hashCode(this.f33207j) + v0.a(this.f33206i, y2.a(this.f33205h, y2.a(this.f33204g, v0.a(this.f33203f, v0.a(this.f33202e, Float.hashCode(this.f33201d) * 31, 31), 31), 31), 31), 31);
        }

        public final float i() {
            return this.f33207j;
        }

        @qd.l
        public final j j(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            return new j(f10, f11, f12, z10, z11, f13, f14);
        }

        public final float l() {
            return this.f33206i;
        }

        public final float m() {
            return this.f33207j;
        }

        public final float n() {
            return this.f33201d;
        }

        public final float o() {
            return this.f33203f;
        }

        public final float p() {
            return this.f33202e;
        }

        public final boolean q() {
            return this.f33204g;
        }

        public final boolean r() {
            return this.f33205h;
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("RelativeArcTo(horizontalEllipseRadius=");
            sb2.append(this.f33201d);
            sb2.append(", verticalEllipseRadius=");
            sb2.append(this.f33202e);
            sb2.append(", theta=");
            sb2.append(this.f33203f);
            sb2.append(", isMoreThanHalf=");
            sb2.append(this.f33204g);
            sb2.append(", isPositiveArc=");
            sb2.append(this.f33205h);
            sb2.append(", arcStartDx=");
            sb2.append(this.f33206i);
            sb2.append(", arcStartDy=");
            return androidx.compose.animation.e.a(sb2, this.f33207j, ')');
        }
    }

    /* JADX INFO: compiled from: PathNode.kt */
    @z2
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJL\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b!\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b\"\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b#\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b$\u0010\fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001f\u001a\u0004\b%\u0010\f¨\u0006&"}, d2 = {"Landroidx/compose/ui/graphics/vector/h$k;", "Landroidx/compose/ui/graphics/vector/h;", "", "dx1", "dy1", "dx2", "dy2", "dx3", "dy3", "<init>", "(FFFFFF)V", "c", "()F", "d", "e", "f", "g", "h", "i", "(FFFFFF)Landroidx/compose/ui/graphics/vector/h$k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "k", "n", "l", "o", "m", "p", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class k extends h {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f33208j = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f33209d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f33210e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f33211f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final float f33212g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final float f33213h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final float f33214i;

        public k(float f10, float f11, float f12, float f13, float f14, float f15) {
            super(true, false, 2, null);
            this.f33209d = f10;
            this.f33210e = f11;
            this.f33211f = f12;
            this.f33212g = f13;
            this.f33213h = f14;
            this.f33214i = f15;
        }

        public static k j(k kVar, float f10, float f11, float f12, float f13, float f14, float f15, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = kVar.f33209d;
            }
            if ((i10 & 2) != 0) {
                f11 = kVar.f33210e;
            }
            if ((i10 & 4) != 0) {
                f12 = kVar.f33211f;
            }
            if ((i10 & 8) != 0) {
                f13 = kVar.f33212g;
            }
            if ((i10 & 16) != 0) {
                f14 = kVar.f33213h;
            }
            if ((i10 & 32) != 0) {
                f15 = kVar.f33214i;
            }
            float f16 = f15;
            kVar.getClass();
            float f17 = f14;
            float f18 = f12;
            return new k(f10, f11, f18, f13, f17, f16);
        }

        public final float c() {
            return this.f33209d;
        }

        public final float d() {
            return this.f33210e;
        }

        public final float e() {
            return this.f33211f;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return Float.compare(this.f33209d, kVar.f33209d) == 0 && Float.compare(this.f33210e, kVar.f33210e) == 0 && Float.compare(this.f33211f, kVar.f33211f) == 0 && Float.compare(this.f33212g, kVar.f33212g) == 0 && Float.compare(this.f33213h, kVar.f33213h) == 0 && Float.compare(this.f33214i, kVar.f33214i) == 0;
        }

        public final float f() {
            return this.f33212g;
        }

        public final float g() {
            return this.f33213h;
        }

        public final float h() {
            return this.f33214i;
        }

        public int hashCode() {
            return Float.hashCode(this.f33214i) + v0.a(this.f33213h, v0.a(this.f33212g, v0.a(this.f33211f, v0.a(this.f33210e, Float.hashCode(this.f33209d) * 31, 31), 31), 31), 31);
        }

        @qd.l
        public final k i(float f10, float f11, float f12, float f13, float f14, float f15) {
            return new k(f10, f11, f12, f13, f14, f15);
        }

        public final float k() {
            return this.f33209d;
        }

        public final float l() {
            return this.f33211f;
        }

        public final float m() {
            return this.f33213h;
        }

        public final float n() {
            return this.f33210e;
        }

        public final float o() {
            return this.f33212g;
        }

        public final float p() {
            return this.f33214i;
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("RelativeCurveTo(dx1=");
            sb2.append(this.f33209d);
            sb2.append(", dy1=");
            sb2.append(this.f33210e);
            sb2.append(", dx2=");
            sb2.append(this.f33211f);
            sb2.append(", dy2=");
            sb2.append(this.f33212g);
            sb2.append(", dx3=");
            sb2.append(this.f33213h);
            sb2.append(", dy3=");
            return androidx.compose.animation.e.a(sb2, this.f33214i, ')');
        }
    }

    /* JADX INFO: compiled from: PathNode.kt */
    @z2
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/graphics/vector/h$l;", "Landroidx/compose/ui/graphics/vector/h;", "", "dx", "<init>", "(F)V", "c", "()F", "d", "(F)Landroidx/compose/ui/graphics/vector/h$l;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "f", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class l extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f33215e = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f33216d;

        /* JADX WARN: Illegal instructions before constructor call */
        public l(float f10) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.f33216d = f10;
        }

        public static l e(l lVar, float f10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = lVar.f33216d;
            }
            lVar.getClass();
            return new l(f10);
        }

        public final float c() {
            return this.f33216d;
        }

        @qd.l
        public final l d(float f10) {
            return new l(f10);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof l) && Float.compare(this.f33216d, ((l) obj).f33216d) == 0;
        }

        public final float f() {
            return this.f33216d;
        }

        public int hashCode() {
            return Float.hashCode(this.f33216d);
        }

        @qd.l
        public String toString() {
            return androidx.compose.animation.e.a(new StringBuilder("RelativeHorizontalTo(dx="), this.f33216d, ')');
        }
    }

    /* JADX INFO: compiled from: PathNode.kt */
    @z2
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/graphics/vector/h$m;", "Landroidx/compose/ui/graphics/vector/h;", "", "dx", "dy", "<init>", "(FF)V", "c", "()F", "d", "e", "(FF)Landroidx/compose/ui/graphics/vector/h$m;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "g", "h", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class m extends h {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f33217f = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f33218d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f33219e;

        /* JADX WARN: Illegal instructions before constructor call */
        public m(float f10, float f11) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.f33218d = f10;
            this.f33219e = f11;
        }

        public static m f(m mVar, float f10, float f11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = mVar.f33218d;
            }
            if ((i10 & 2) != 0) {
                f11 = mVar.f33219e;
            }
            mVar.getClass();
            return new m(f10, f11);
        }

        public final float c() {
            return this.f33218d;
        }

        public final float d() {
            return this.f33219e;
        }

        @qd.l
        public final m e(float f10, float f11) {
            return new m(f10, f11);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof m)) {
                return false;
            }
            m mVar = (m) obj;
            return Float.compare(this.f33218d, mVar.f33218d) == 0 && Float.compare(this.f33219e, mVar.f33219e) == 0;
        }

        public final float g() {
            return this.f33218d;
        }

        public final float h() {
            return this.f33219e;
        }

        public int hashCode() {
            return Float.hashCode(this.f33219e) + (Float.hashCode(this.f33218d) * 31);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("RelativeLineTo(dx=");
            sb2.append(this.f33218d);
            sb2.append(", dy=");
            return androidx.compose.animation.e.a(sb2, this.f33219e, ')');
        }
    }

    /* JADX INFO: compiled from: PathNode.kt */
    @z2
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/graphics/vector/h$n;", "Landroidx/compose/ui/graphics/vector/h;", "", "dx", "dy", "<init>", "(FF)V", "c", "()F", "d", "e", "(FF)Landroidx/compose/ui/graphics/vector/h$n;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "g", "h", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class n extends h {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f33220f = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f33221d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f33222e;

        /* JADX WARN: Illegal instructions before constructor call */
        public n(float f10, float f11) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.f33221d = f10;
            this.f33222e = f11;
        }

        public static n f(n nVar, float f10, float f11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = nVar.f33221d;
            }
            if ((i10 & 2) != 0) {
                f11 = nVar.f33222e;
            }
            nVar.getClass();
            return new n(f10, f11);
        }

        public final float c() {
            return this.f33221d;
        }

        public final float d() {
            return this.f33222e;
        }

        @qd.l
        public final n e(float f10, float f11) {
            return new n(f10, f11);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof n)) {
                return false;
            }
            n nVar = (n) obj;
            return Float.compare(this.f33221d, nVar.f33221d) == 0 && Float.compare(this.f33222e, nVar.f33222e) == 0;
        }

        public final float g() {
            return this.f33221d;
        }

        public final float h() {
            return this.f33222e;
        }

        public int hashCode() {
            return Float.hashCode(this.f33222e) + (Float.hashCode(this.f33221d) * 31);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("RelativeMoveTo(dx=");
            sb2.append(this.f33221d);
            sb2.append(", dy=");
            return androidx.compose.animation.e.a(sb2, this.f33222e, ')');
        }
    }

    /* JADX INFO: compiled from: PathNode.kt */
    @z2
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001d\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u001e\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b\u001f\u0010\n¨\u0006 "}, d2 = {"Landroidx/compose/ui/graphics/vector/h$o;", "Landroidx/compose/ui/graphics/vector/h;", "", "dx1", "dy1", "dx2", "dy2", "<init>", "(FFFF)V", "c", "()F", "d", "e", "f", "g", "(FFFF)Landroidx/compose/ui/graphics/vector/h$o;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "i", "k", "j", "l", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class o extends h {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f33223h = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f33224d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f33225e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f33226f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final float f33227g;

        public o(float f10, float f11, float f12, float f13) {
            super(false, true, 1 == true ? 1 : 0, null);
            this.f33224d = f10;
            this.f33225e = f11;
            this.f33226f = f12;
            this.f33227g = f13;
        }

        public static o h(o oVar, float f10, float f11, float f12, float f13, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = oVar.f33224d;
            }
            if ((i10 & 2) != 0) {
                f11 = oVar.f33225e;
            }
            if ((i10 & 4) != 0) {
                f12 = oVar.f33226f;
            }
            if ((i10 & 8) != 0) {
                f13 = oVar.f33227g;
            }
            oVar.getClass();
            return new o(f10, f11, f12, f13);
        }

        public final float c() {
            return this.f33224d;
        }

        public final float d() {
            return this.f33225e;
        }

        public final float e() {
            return this.f33226f;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof o)) {
                return false;
            }
            o oVar = (o) obj;
            return Float.compare(this.f33224d, oVar.f33224d) == 0 && Float.compare(this.f33225e, oVar.f33225e) == 0 && Float.compare(this.f33226f, oVar.f33226f) == 0 && Float.compare(this.f33227g, oVar.f33227g) == 0;
        }

        public final float f() {
            return this.f33227g;
        }

        @qd.l
        public final o g(float f10, float f11, float f12, float f13) {
            return new o(f10, f11, f12, f13);
        }

        public int hashCode() {
            return Float.hashCode(this.f33227g) + v0.a(this.f33226f, v0.a(this.f33225e, Float.hashCode(this.f33224d) * 31, 31), 31);
        }

        public final float i() {
            return this.f33224d;
        }

        public final float j() {
            return this.f33226f;
        }

        public final float k() {
            return this.f33225e;
        }

        public final float l() {
            return this.f33227g;
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("RelativeQuadTo(dx1=");
            sb2.append(this.f33224d);
            sb2.append(", dy1=");
            sb2.append(this.f33225e);
            sb2.append(", dx2=");
            sb2.append(this.f33226f);
            sb2.append(", dy2=");
            return androidx.compose.animation.e.a(sb2, this.f33227g, ')');
        }
    }

    /* JADX INFO: compiled from: PathNode.kt */
    @z2
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001d\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u001e\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b\u001f\u0010\n¨\u0006 "}, d2 = {"Landroidx/compose/ui/graphics/vector/h$p;", "Landroidx/compose/ui/graphics/vector/h;", "", "dx1", "dy1", "dx2", "dy2", "<init>", "(FFFF)V", "c", "()F", "d", "e", "f", "g", "(FFFF)Landroidx/compose/ui/graphics/vector/h$p;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "i", "k", "j", "l", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class p extends h {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f33228h = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f33229d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f33230e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f33231f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final float f33232g;

        public p(float f10, float f11, float f12, float f13) {
            super(true, false, 2, null);
            this.f33229d = f10;
            this.f33230e = f11;
            this.f33231f = f12;
            this.f33232g = f13;
        }

        public static p h(p pVar, float f10, float f11, float f12, float f13, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = pVar.f33229d;
            }
            if ((i10 & 2) != 0) {
                f11 = pVar.f33230e;
            }
            if ((i10 & 4) != 0) {
                f12 = pVar.f33231f;
            }
            if ((i10 & 8) != 0) {
                f13 = pVar.f33232g;
            }
            pVar.getClass();
            return new p(f10, f11, f12, f13);
        }

        public final float c() {
            return this.f33229d;
        }

        public final float d() {
            return this.f33230e;
        }

        public final float e() {
            return this.f33231f;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof p)) {
                return false;
            }
            p pVar = (p) obj;
            return Float.compare(this.f33229d, pVar.f33229d) == 0 && Float.compare(this.f33230e, pVar.f33230e) == 0 && Float.compare(this.f33231f, pVar.f33231f) == 0 && Float.compare(this.f33232g, pVar.f33232g) == 0;
        }

        public final float f() {
            return this.f33232g;
        }

        @qd.l
        public final p g(float f10, float f11, float f12, float f13) {
            return new p(f10, f11, f12, f13);
        }

        public int hashCode() {
            return Float.hashCode(this.f33232g) + v0.a(this.f33231f, v0.a(this.f33230e, Float.hashCode(this.f33229d) * 31, 31), 31);
        }

        public final float i() {
            return this.f33229d;
        }

        public final float j() {
            return this.f33231f;
        }

        public final float k() {
            return this.f33230e;
        }

        public final float l() {
            return this.f33232g;
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("RelativeReflectiveCurveTo(dx1=");
            sb2.append(this.f33229d);
            sb2.append(", dy1=");
            sb2.append(this.f33230e);
            sb2.append(", dx2=");
            sb2.append(this.f33231f);
            sb2.append(", dy2=");
            return androidx.compose.animation.e.a(sb2, this.f33232g, ')');
        }
    }

    /* JADX INFO: compiled from: PathNode.kt */
    @z2
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/graphics/vector/h$q;", "Landroidx/compose/ui/graphics/vector/h;", "", "dx", "dy", "<init>", "(FF)V", "c", "()F", "d", "e", "(FF)Landroidx/compose/ui/graphics/vector/h$q;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "g", "h", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class q extends h {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f33233f = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f33234d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f33235e;

        public q(float f10, float f11) {
            super(false, true, 1 == true ? 1 : 0, null);
            this.f33234d = f10;
            this.f33235e = f11;
        }

        public static q f(q qVar, float f10, float f11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = qVar.f33234d;
            }
            if ((i10 & 2) != 0) {
                f11 = qVar.f33235e;
            }
            qVar.getClass();
            return new q(f10, f11);
        }

        public final float c() {
            return this.f33234d;
        }

        public final float d() {
            return this.f33235e;
        }

        @qd.l
        public final q e(float f10, float f11) {
            return new q(f10, f11);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof q)) {
                return false;
            }
            q qVar = (q) obj;
            return Float.compare(this.f33234d, qVar.f33234d) == 0 && Float.compare(this.f33235e, qVar.f33235e) == 0;
        }

        public final float g() {
            return this.f33234d;
        }

        public final float h() {
            return this.f33235e;
        }

        public int hashCode() {
            return Float.hashCode(this.f33235e) + (Float.hashCode(this.f33234d) * 31);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("RelativeReflectiveQuadTo(dx=");
            sb2.append(this.f33234d);
            sb2.append(", dy=");
            return androidx.compose.animation.e.a(sb2, this.f33235e, ')');
        }
    }

    /* JADX INFO: compiled from: PathNode.kt */
    @z2
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/graphics/vector/h$r;", "Landroidx/compose/ui/graphics/vector/h;", "", "dy", "<init>", "(F)V", "c", "()F", "d", "(F)Landroidx/compose/ui/graphics/vector/h$r;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "f", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class r extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f33236e = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f33237d;

        /* JADX WARN: Illegal instructions before constructor call */
        public r(float f10) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.f33237d = f10;
        }

        public static r e(r rVar, float f10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = rVar.f33237d;
            }
            rVar.getClass();
            return new r(f10);
        }

        public final float c() {
            return this.f33237d;
        }

        @qd.l
        public final r d(float f10) {
            return new r(f10);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof r) && Float.compare(this.f33237d, ((r) obj).f33237d) == 0;
        }

        public final float f() {
            return this.f33237d;
        }

        public int hashCode() {
            return Float.hashCode(this.f33237d);
        }

        @qd.l
        public String toString() {
            return androidx.compose.animation.e.a(new StringBuilder("RelativeVerticalTo(dy="), this.f33237d, ')');
        }
    }

    /* JADX INFO: compiled from: PathNode.kt */
    @z2
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/graphics/vector/h$s;", "Landroidx/compose/ui/graphics/vector/h;", "", "y", "<init>", "(F)V", "c", "()F", "d", "(F)Landroidx/compose/ui/graphics/vector/h$s;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "f", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class s extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f33238e = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f33239d;

        /* JADX WARN: Illegal instructions before constructor call */
        public s(float f10) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.f33239d = f10;
        }

        public static s e(s sVar, float f10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = sVar.f33239d;
            }
            sVar.getClass();
            return new s(f10);
        }

        public final float c() {
            return this.f33239d;
        }

        @qd.l
        public final s d(float f10) {
            return new s(f10);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof s) && Float.compare(this.f33239d, ((s) obj).f33239d) == 0;
        }

        public final float f() {
            return this.f33239d;
        }

        public int hashCode() {
            return Float.hashCode(this.f33239d);
        }

        @qd.l
        public String toString() {
            return androidx.compose.animation.e.a(new StringBuilder("VerticalTo(y="), this.f33239d, ')');
        }
    }

    public /* synthetic */ h(boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11);
    }

    public final boolean a() {
        return this.f33160a;
    }

    public final boolean b() {
        return this.f33161b;
    }

    public /* synthetic */ h(boolean z10, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, z11);
    }

    private h(boolean z10, boolean z11) {
        this.f33160a = z10;
        this.f33161b = z11;
    }
}