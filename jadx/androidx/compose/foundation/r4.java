package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BasicMarquee.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÂ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\tHÂ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000bHÂ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001f\u001a\u00020\u001b*\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 JL\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b&\u0010\u0010J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010,R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010,R\u0014\u0010\u0007\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010,R\u0014\u0010\b\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010,R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010.R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010/¨\u00060"}, d2 = {"Landroidx/compose/foundation/r4;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/v4;", "", "iterations", "Landroidx/compose/foundation/p4;", "animationMode", "delayMillis", "initialDelayMillis", "Landroidx/compose/foundation/y4;", "spacing", "Landroidx/compose/ui/unit/i;", "velocity", "<init>", "(IIIILandroidx/compose/foundation/y4;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "e", "()I", "f", "g", "h", "j", "()Landroidx/compose/foundation/y4;", "k", "()F", "n", "()Landroidx/compose/foundation/v4;", "node", "", "p", "(Landroidx/compose/foundation/v4;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "l", "(IIIILandroidx/compose/foundation/y4;F)Landroidx/compose/foundation/r4;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "d", "Landroidx/compose/foundation/y4;", "F", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class r4 extends androidx.compose.ui.node.g1<v4> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f12725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f12726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f12727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f12728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final y4 f12729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f12730h;

    public /* synthetic */ r4(int i10, int i11, int i12, int i13, y4 y4Var, float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, i13, y4Var, f10);
    }

    private final int e() {
        return this.f12725c;
    }

    private final int f() {
        return this.f12726d;
    }

    private final int g() {
        return this.f12727e;
    }

    private final int h() {
        return this.f12728f;
    }

    private final y4 j() {
        return this.f12729g;
    }

    private final float k() {
        return this.f12730h;
    }

    public static r4 m(r4 r4Var, int i10, int i11, int i12, int i13, y4 y4Var, float f10, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = r4Var.f12725c;
        }
        if ((i14 & 2) != 0) {
            i11 = r4Var.f12726d;
        }
        if ((i14 & 4) != 0) {
            i12 = r4Var.f12727e;
        }
        if ((i14 & 8) != 0) {
            i13 = r4Var.f12728f;
        }
        if ((i14 & 16) != 0) {
            y4Var = r4Var.f12729g;
        }
        if ((i14 & 32) != 0) {
            f10 = r4Var.f12730h;
        }
        float f11 = f10;
        r4Var.getClass();
        y4 y4Var2 = y4Var;
        int i15 = i12;
        return new r4(i10, i11, i15, i13, y4Var2, f11);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("basicMarquee");
        n2Var.b().c("iterations", Integer.valueOf(this.f12725c));
        n2Var.b().c("animationMode", p4.c(this.f12726d));
        n2Var.b().c("delayMillis", Integer.valueOf(this.f12727e));
        n2Var.b().c("initialDelayMillis", Integer.valueOf(this.f12728f));
        n2Var.b().c("spacing", this.f12729g);
        n2Var.b().c("velocity", androidx.compose.ui.unit.i.d(this.f12730h));
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r4)) {
            return false;
        }
        r4 r4Var = (r4) obj;
        return this.f12725c == r4Var.f12725c && this.f12726d == r4Var.f12726d && this.f12727e == r4Var.f12727e && this.f12728f == r4Var.f12728f && Intrinsics.g(this.f12729g, r4Var.f12729g) && androidx.compose.ui.unit.i.l(this.f12730h, r4Var.f12730h);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return Float.hashCode(this.f12730h) + ((this.f12729g.hashCode() + androidx.compose.animation.core.r1.a(this.f12728f, androidx.compose.animation.core.r1.a(this.f12727e, androidx.compose.animation.core.r1.a(this.f12726d, Integer.hashCode(this.f12725c) * 31, 31), 31), 31)) * 31);
    }

    @qd.l
    public final r4 l(int i10, int i11, int i12, int i13, @qd.l y4 y4Var, float f10) {
        return new r4(i10, i11, i12, i13, y4Var, f10);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public v4 a() {
        return new v4(this.f12725c, this.f12726d, this.f12727e, this.f12728f, this.f12729g, this.f12730h, null);
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l v4 v4Var) {
        v4Var.Jc(this.f12725c, this.f12726d, this.f12727e, this.f12728f, this.f12729g, this.f12730h);
    }

    @qd.l
    public String toString() {
        return "MarqueeModifierElement(iterations=" + this.f12725c + ", animationMode=" + ((Object) p4.h(this.f12726d)) + ", delayMillis=" + this.f12727e + ", initialDelayMillis=" + this.f12728f + ", spacing=" + this.f12729g + ", velocity=" + ((Object) androidx.compose.ui.unit.i.s(this.f12730h)) + ')';
    }

    private r4(int i10, int i11, int i12, int i13, y4 y4Var, float f10) {
        this.f12725c = i10;
        this.f12726d = i11;
        this.f12727e = i12;
        this.f12728f = i13;
        this.f12729g = y4Var;
        this.f12730h = f10;
    }
}