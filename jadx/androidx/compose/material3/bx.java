package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Shapes.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001BY\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fB;\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\rJ_\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b!\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010\u001eR\u001a\u0010\b\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u001eR\u001a\u0010\t\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b(\u0010\u001eR\u001a\u0010\n\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010\u001c\u001a\u0004\b&\u0010\u001eR$\u0010.\u001a\u0004\u0018\u00010)8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010*\u001a\u0004\b$\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Landroidx/compose/material3/bx;", "", "Landroidx/compose/foundation/shape/e;", "extraSmall", "small", "medium", "large", "extraLarge", "largeIncreased", "extraLargeIncreased", "extraExtraLarge", "<init>", "(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;)V", "(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;)V", "c", "(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;)Landroidx/compose/material3/bx;", "a", "(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;)Landroidx/compose/material3/bx;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/shape/e;", "i", "()Landroidx/compose/foundation/shape/e;", "b", "m", "l", "d", "j", "e", "g", "f", "k", "h", "Landroidx/compose/material3/yd;", "Landroidx/compose/material3/yd;", "()Landroidx/compose/material3/yd;", "n", "(Landroidx/compose/material3/yd;)V", "defaultVerticalDragHandleShapesCached", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class bx {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f20683j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.shape.e f20684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.shape.e f20685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.shape.e f20686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.shape.e f20687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.shape.e f20688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.shape.e f20689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.shape.e f20690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.shape.e f20691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private yd f20692i;

    public bx() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static bx b(bx bxVar, androidx.compose.foundation.shape.e eVar, androidx.compose.foundation.shape.e eVar2, androidx.compose.foundation.shape.e eVar3, androidx.compose.foundation.shape.e eVar4, androidx.compose.foundation.shape.e eVar5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = bxVar.f20684a;
        }
        if ((i10 & 2) != 0) {
            eVar2 = bxVar.f20685b;
        }
        if ((i10 & 4) != 0) {
            eVar3 = bxVar.f20686c;
        }
        if ((i10 & 8) != 0) {
            eVar4 = bxVar.f20687d;
        }
        if ((i10 & 16) != 0) {
            eVar5 = bxVar.f20688e;
        }
        androidx.compose.foundation.shape.e eVar6 = eVar5;
        bxVar.getClass();
        androidx.compose.foundation.shape.e eVar7 = eVar3;
        return new bx(eVar, eVar2, eVar7, eVar4, eVar6);
    }

    public static bx d(bx bxVar, androidx.compose.foundation.shape.e eVar, androidx.compose.foundation.shape.e eVar2, androidx.compose.foundation.shape.e eVar3, androidx.compose.foundation.shape.e eVar4, androidx.compose.foundation.shape.e eVar5, androidx.compose.foundation.shape.e eVar6, androidx.compose.foundation.shape.e eVar7, androidx.compose.foundation.shape.e eVar8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = bxVar.f20684a;
        }
        if ((i10 & 2) != 0) {
            eVar2 = bxVar.f20685b;
        }
        if ((i10 & 4) != 0) {
            eVar3 = bxVar.f20686c;
        }
        if ((i10 & 8) != 0) {
            eVar4 = bxVar.f20687d;
        }
        if ((i10 & 16) != 0) {
            eVar5 = bxVar.f20688e;
        }
        if ((i10 & 32) != 0) {
            eVar6 = bxVar.f20689f;
        }
        if ((i10 & 64) != 0) {
            eVar7 = bxVar.f20690g;
        }
        if ((i10 & 128) != 0) {
            eVar8 = bxVar.f20691h;
        }
        androidx.compose.foundation.shape.e eVar9 = eVar8;
        bxVar.getClass();
        androidx.compose.foundation.shape.e eVar10 = eVar6;
        androidx.compose.foundation.shape.e eVar11 = eVar7;
        androidx.compose.foundation.shape.e eVar12 = eVar5;
        androidx.compose.foundation.shape.e eVar13 = eVar3;
        return new bx(eVar, eVar2, eVar13, eVar4, eVar12, eVar10, eVar11, eVar9);
    }

    @qd.l
    public final bx a(@qd.l androidx.compose.foundation.shape.e eVar, @qd.l androidx.compose.foundation.shape.e eVar2, @qd.l androidx.compose.foundation.shape.e eVar3, @qd.l androidx.compose.foundation.shape.e eVar4, @qd.l androidx.compose.foundation.shape.e eVar5) {
        return new bx(eVar, eVar2, eVar3, eVar4, eVar5);
    }

    @qd.l
    public final bx c(@qd.l androidx.compose.foundation.shape.e eVar, @qd.l androidx.compose.foundation.shape.e eVar2, @qd.l androidx.compose.foundation.shape.e eVar3, @qd.l androidx.compose.foundation.shape.e eVar4, @qd.l androidx.compose.foundation.shape.e eVar5, @qd.l androidx.compose.foundation.shape.e eVar6, @qd.l androidx.compose.foundation.shape.e eVar7, @qd.l androidx.compose.foundation.shape.e eVar8) {
        return new bx(eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8);
    }

    @qd.m
    public final yd e() {
        return this.f20692i;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bx)) {
            return false;
        }
        bx bxVar = (bx) obj;
        return Intrinsics.g(this.f20684a, bxVar.f20684a) && Intrinsics.g(this.f20685b, bxVar.f20685b) && Intrinsics.g(this.f20686c, bxVar.f20686c) && Intrinsics.g(this.f20687d, bxVar.f20687d) && Intrinsics.g(this.f20688e, bxVar.f20688e) && Intrinsics.g(this.f20689f, bxVar.f20689f) && Intrinsics.g(this.f20690g, bxVar.f20690g) && Intrinsics.g(this.f20691h, bxVar.f20691h);
    }

    @qd.l
    public final androidx.compose.foundation.shape.e f() {
        return this.f20691h;
    }

    @qd.l
    public final androidx.compose.foundation.shape.e g() {
        return this.f20688e;
    }

    @qd.l
    public final androidx.compose.foundation.shape.e h() {
        return this.f20690g;
    }

    public int hashCode() {
        return this.f20691h.hashCode() + ((this.f20690g.hashCode() + ((this.f20689f.hashCode() + ((this.f20688e.hashCode() + ((this.f20687d.hashCode() + ((this.f20686c.hashCode() + ((this.f20685b.hashCode() + (this.f20684a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    @qd.l
    public final androidx.compose.foundation.shape.e i() {
        return this.f20684a;
    }

    @qd.l
    public final androidx.compose.foundation.shape.e j() {
        return this.f20687d;
    }

    @qd.l
    public final androidx.compose.foundation.shape.e k() {
        return this.f20689f;
    }

    @qd.l
    public final androidx.compose.foundation.shape.e l() {
        return this.f20686c;
    }

    @qd.l
    public final androidx.compose.foundation.shape.e m() {
        return this.f20685b;
    }

    public final void n(@qd.m yd ydVar) {
        this.f20692i = ydVar;
    }

    @qd.l
    public String toString() {
        return "Shapes(extraSmall=" + this.f20684a + ", small=" + this.f20685b + ", medium=" + this.f20686c + ", large=" + this.f20687d + ", largeIncreased=" + this.f20689f + ", extraLarge=" + this.f20688e + ", extralargeIncreased=" + this.f20690g + ", extraExtraLarge=" + this.f20691h + ')';
    }

    public bx(@qd.l androidx.compose.foundation.shape.e eVar, @qd.l androidx.compose.foundation.shape.e eVar2, @qd.l androidx.compose.foundation.shape.e eVar3, @qd.l androidx.compose.foundation.shape.e eVar4, @qd.l androidx.compose.foundation.shape.e eVar5, @qd.l androidx.compose.foundation.shape.e eVar6, @qd.l androidx.compose.foundation.shape.e eVar7, @qd.l androidx.compose.foundation.shape.e eVar8) {
        this.f20684a = eVar;
        this.f20685b = eVar2;
        this.f20686c = eVar3;
        this.f20687d = eVar4;
        this.f20688e = eVar5;
        this.f20689f = eVar6;
        this.f20690g = eVar7;
        this.f20691h = eVar8;
    }

    public /* synthetic */ bx(androidx.compose.foundation.shape.e eVar, androidx.compose.foundation.shape.e eVar2, androidx.compose.foundation.shape.e eVar3, androidx.compose.foundation.shape.e eVar4, androidx.compose.foundation.shape.e eVar5, androidx.compose.foundation.shape.e eVar6, androidx.compose.foundation.shape.e eVar7, androidx.compose.foundation.shape.e eVar8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? zw.f29499a.n() : eVar, (i10 & 2) != 0 ? zw.f29499a.r() : eVar2, (i10 & 4) != 0 ? zw.f29499a.q() : eVar3, (i10 & 8) != 0 ? zw.f29499a.o() : eVar4, (i10 & 16) != 0 ? zw.f29499a.l() : eVar5, (i10 & 32) != 0 ? zw.f29499a.p() : eVar6, (i10 & 64) != 0 ? zw.f29499a.m() : eVar7, (i10 & 128) != 0 ? zw.f29499a.k() : eVar8);
    }

    public /* synthetic */ bx(androidx.compose.foundation.shape.e eVar, androidx.compose.foundation.shape.e eVar2, androidx.compose.foundation.shape.e eVar3, androidx.compose.foundation.shape.e eVar4, androidx.compose.foundation.shape.e eVar5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? zw.f29499a.n() : eVar, (i10 & 2) != 0 ? zw.f29499a.r() : eVar2, (i10 & 4) != 0 ? zw.f29499a.q() : eVar3, (i10 & 8) != 0 ? zw.f29499a.o() : eVar4, (i10 & 16) != 0 ? zw.f29499a.l() : eVar5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public bx(@qd.l androidx.compose.foundation.shape.e eVar, @qd.l androidx.compose.foundation.shape.e eVar2, @qd.l androidx.compose.foundation.shape.e eVar3, @qd.l androidx.compose.foundation.shape.e eVar4, @qd.l androidx.compose.foundation.shape.e eVar5) {
        zw zwVar = zw.f29499a;
        this(eVar, eVar2, eVar3, eVar4, eVar5, zwVar.p(), zwVar.m(), zwVar.k());
    }
}