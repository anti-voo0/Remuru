package androidx.graphics.shapes;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RoundedPolygon.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\"\b\u0002\u0018\u00002\u00020\u0001B7\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\n\u0010\u0005\u001a\u00060\u0002j\u0002`\u0003\u0012\n\u0010\u0006\u001a\u00060\u0002j\u0002`\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJf\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\n\u0010\u0011\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u0012\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u0013\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u0014\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u0015\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0016\u001a\u00020\u000bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019JJ\u0010\u001c\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00032\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u001a\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u0005\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u001b\u001a\u00060\u0002j\u0002`\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00170 2\u0006\u0010\u001e\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b!\u0010\"R!\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010#\u001a\u0004\b$\u0010%R!\u0010\u0005\u001a\u00060\u0002j\u0002`\u00038\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0018\u0010#\u001a\u0004\b&\u0010%R!\u0010\u0006\u001a\u00060\u0002j\u0002`\u00038\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R!\u0010\u001b\u001a\u00060\u0002j\u0002`\u00038\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b-\u0010#\u001a\u0004\b.\u0010%R!\u00101\u001a\u00060\u0002j\u0002`\u00038\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b/\u0010#\u001a\u0004\b0\u0010%R\u0017\u00104\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b!\u00102\u001a\u0004\b)\u00103R\u0017\u00107\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b5\u00102\u001a\u0004\b6\u00103R\u0017\u00108\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b.\u00102\u001a\u0004\b-\u00103R\u0017\u0010:\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b0\u00102\u001a\u0004\b9\u00103R\u0017\u0010=\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b;\u00102\u001a\u0004\b<\u00103R,\u0010@\u001a\u00060\u0002j\u0002`\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b<\u0010#\u001a\u0004\b'\u0010%\"\u0004\b>\u0010?R\u0011\u0010A\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b;\u00103\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006B"}, d2 = {"Landroidx/graphics/shapes/w;", "", "Landroidx/collection/t;", "Landroidx/graphics/shapes/Point;", "p0", "p1", "p2", "Landroidx/graphics/shapes/c;", "rounding", "<init>", "(JJJLandroidx/graphics/shapes/c;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "allowedCut", "a", "(F)F", "actualRoundCut", "actualSmoothingValues", "corner", "sideStart", "circleSegmentIntersection", "otherCircleSegmentIntersection", "circleCenter", "actualR", "Landroidx/graphics/shapes/d;", "b", "(FFJJJJJF)Landroidx/graphics/shapes/d;", "d0", "d1", "s", "(JJJJ)Landroidx/collection/t;", "allowedCut0", "allowedCut1", "", "g", "(FF)Ljava/util/List;", "J", "m", "()J", "n", "c", "o", "d", "Landroidx/graphics/shapes/c;", "p", "()Landroidx/graphics/shapes/c;", "e", "i", "f", "j", "d2", "F", "()F", "cornerRadius", "h", "r", "smoothing", "cosAngle", "q", "sinAngle", "k", "l", "expectedRoundCut", "t", "(J)V", "center", "expectedCut", "graphics-shapes_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f46535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f46536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f46537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final c f46538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f46539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f46540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f46541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f46542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f46543i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f46544j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f46545k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f46546l;

    public /* synthetic */ w(long j10, long j11, long j12, c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, (i10 & 8) != 0 ? null : cVar);
    }

    private final float a(float f10) {
        if (f10 > k()) {
            return this.f46542h;
        }
        float f11 = this.f46545k;
        if (f10 <= f11) {
            return 0.0f;
        }
        return ((f10 - f11) * this.f46542h) / (k() - this.f46545k);
    }

    private final d b(float f10, float f11, long j10, long j11, long j12, long j13, long j14, float f12) {
        long jG = r.g(r.m(j11, j10));
        long jN = r.n(j10, r.p(r.p(jG, f10), 1 + f11));
        long j15 = j12;
        long jL = r.l(j15, r.d(r.n(j12, j13), 2.0f), f11);
        long jN2 = r.n(j14, r.p(b0.d(r.j(jL) - r.j(j14), r.k(jL) - r.k(j14)), f12));
        androidx.collection.t tVarS = s(j11, jG, jN2, b0.p(r.m(jN2, j14)));
        if (tVarS != null) {
            j15 = tVarS.f6196a;
        }
        return new d(jN, r.d(r.n(jN, r.p(j15, 2.0f)), 3.0f), j15, jN2, null);
    }

    public static /* synthetic */ List h(w wVar, float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = f10;
        }
        return wVar.g(f10, f11);
    }

    private final androidx.collection.t s(long j10, long j11, long j12, long j13) {
        long jP = b0.p(j13);
        float f10 = r.f(j11, jP);
        if (Math.abs(f10) < 1.0E-4f) {
            return null;
        }
        float f11 = r.f(r.m(j12, j10), jP);
        if (Math.abs(f10) < Math.abs(f11) * 1.0E-4f) {
            return null;
        }
        return androidx.collection.t.a(r.n(j10, r.p(j11, f11 / f10)));
    }

    public final long c() {
        return this.f46546l;
    }

    public final float d() {
        return this.f46541g;
    }

    public final float e() {
        return this.f46543i;
    }

    @JvmOverloads
    @qd.l
    public final List<d> f(float f10) {
        return h(this, f10, 0.0f, 2, null);
    }

    @JvmOverloads
    @qd.l
    public final List<d> g(float f10, float f11) {
        float fMin = Math.min(f10, f11);
        float f12 = this.f46545k;
        if (f12 < 1.0E-4f || fMin < 1.0E-4f || this.f46541g < 1.0E-4f) {
            long j10 = this.f46536b;
            this.f46546l = j10;
            return CollectionsKt.l(d.f46502b.b(r.j(j10), r.k(this.f46536b), r.j(this.f46536b), r.k(this.f46536b)));
        }
        float fMin2 = Math.min(fMin, f12);
        float fA = a(f10);
        float fA2 = a(f11);
        float f13 = (this.f46541g * fMin2) / this.f46545k;
        this.f46546l = r.n(this.f46536b, r.p(r.g(r.d(r.n(this.f46539e, this.f46540f), 2.0f)), (float) Math.sqrt((fMin2 * fMin2) + b0.q(f13))));
        long jN = r.n(this.f46536b, r.p(this.f46539e, fMin2));
        long jN2 = r.n(this.f46536b, r.p(this.f46540f, fMin2));
        d dVarB = b(fMin2, fA, this.f46536b, this.f46535a, jN, jN2, this.f46546l, f13);
        d dVarQ = b(fMin2, fA2, this.f46536b, this.f46537c, jN2, jN, this.f46546l, f13).q();
        return CollectionsKt.Q(dVarB, d.f46502b.a(r.j(this.f46546l), r.k(this.f46546l), dVarB.h(), dVarB.i(), dVarQ.f(), dVarQ.g()), dVarQ);
    }

    public final long i() {
        return this.f46539e;
    }

    public final long j() {
        return this.f46540f;
    }

    public final float k() {
        return (1 + this.f46542h) * this.f46545k;
    }

    public final float l() {
        return this.f46545k;
    }

    public final long m() {
        return this.f46535a;
    }

    public final long n() {
        return this.f46536b;
    }

    public final long o() {
        return this.f46537c;
    }

    @qd.m
    public final c p() {
        return this.f46538d;
    }

    public final float q() {
        return this.f46544j;
    }

    public final float r() {
        return this.f46542h;
    }

    public final void t(long j10) {
        this.f46546l = j10;
    }

    public /* synthetic */ w(long j10, long j11, long j12, c cVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, cVar);
    }

    private w(long j10, long j11, long j12, c cVar) {
        this.f46535a = j10;
        this.f46536b = j11;
        this.f46537c = j12;
        this.f46538d = cVar;
        long jG = r.g(r.m(j10, j11));
        this.f46539e = jG;
        long jG2 = r.g(r.m(j12, j11));
        this.f46540f = jG2;
        float fA = cVar != null ? cVar.a() : 0.0f;
        this.f46541g = fA;
        this.f46542h = cVar != null ? cVar.b() : 0.0f;
        float f10 = r.f(jG, jG2);
        this.f46543i = f10;
        float f11 = 1;
        float fSqrt = (float) Math.sqrt(f11 - b0.q(f10));
        this.f46544j = fSqrt;
        this.f46545k = ((double) fSqrt) > 0.001d ? ((f10 + f11) * fA) / fSqrt : 0.0f;
        this.f46546l = androidx.collection.t.d(0.0f, 0.0f);
    }
}