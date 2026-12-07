package coil3.compose;

import androidx.camera.core.impl.r3;
import androidx.compose.animation.v0;
import androidx.compose.runtime.a9;
import androidx.compose.ui.graphics.i2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubcomposeAsyncImage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001c\u0010\u0015\u001a\u00020\u0014*\u00020\u00142\u0006\u0010\t\u001a\u00020\bH\u0097\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u0014*\u00020\u0014H\u0097\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001dR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b\u001b\u0010&R\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u001a\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b!\u0010/¨\u00060"}, d2 = {"Lcoil3/compose/y;", "Lcoil3/compose/i0;", "Landroidx/compose/foundation/layout/h0;", "parentScope", "Lcoil3/compose/g;", "painter", "", "contentDescription", "Landroidx/compose/ui/e;", "alignment", "Landroidx/compose/ui/layout/n;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "", "clipToBounds", "<init>", "(Landroidx/compose/foundation/layout/h0;Lcoil3/compose/g;Ljava/lang/String;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;Z)V", "Landroidx/compose/ui/g0;", "c", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/e;)Landroidx/compose/ui/g0;", "f", "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;", "a", "Landroidx/compose/foundation/layout/h0;", "b", "Lcoil3/compose/g;", "()Lcoil3/compose/g;", "Ljava/lang/String;", "getContentDescription", "()Ljava/lang/String;", "d", "Landroidx/compose/ui/e;", "e", "()Landroidx/compose/ui/e;", "Landroidx/compose/ui/layout/n;", "()Landroidx/compose/ui/layout/n;", "F", "getAlpha", "()F", "g", "Landroidx/compose/ui/graphics/i2;", "()Landroidx/compose/ui/graphics/i2;", "h", "Z", "()Z", "coil-compose-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class y implements i0, androidx.compose.foundation.layout.h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.layout.h0 f68872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final g f68873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final String f68874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.e f68875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.layout.n f68876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f68877f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final i2 f68878g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f68879h;

    public y(@qd.l androidx.compose.foundation.layout.h0 h0Var, @qd.l g gVar, @qd.m String str, @qd.l androidx.compose.ui.e eVar, @qd.l androidx.compose.ui.layout.n nVar, float f10, @qd.m i2 i2Var, boolean z10) {
        this.f68872a = h0Var;
        this.f68873b = gVar;
        this.f68874c = str;
        this.f68875d = eVar;
        this.f68876e = nVar;
        this.f68877f = f10;
        this.f68878g = i2Var;
        this.f68879h = z10;
    }

    @Override // coil3.compose.i0
    @qd.l
    public g a() {
        return this.f68873b;
    }

    @Override // coil3.compose.i0
    @qd.l
    public androidx.compose.ui.layout.n b() {
        return this.f68876e;
    }

    @Override // androidx.compose.foundation.layout.h0
    @a9
    @qd.l
    public androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.ui.e eVar) {
        return this.f68872a.c(g0Var, eVar);
    }

    @Override // coil3.compose.i0
    public boolean d() {
        return this.f68879h;
    }

    @Override // coil3.compose.i0
    @qd.l
    public androidx.compose.ui.e e() {
        return this.f68875d;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Intrinsics.g(this.f68872a, yVar.f68872a) && Intrinsics.g(this.f68873b, yVar.f68873b) && Intrinsics.g(this.f68874c, yVar.f68874c) && Intrinsics.g(this.f68875d, yVar.f68875d) && Intrinsics.g(this.f68876e, yVar.f68876e) && Float.compare(this.f68877f, yVar.f68877f) == 0 && Intrinsics.g(this.f68878g, yVar.f68878g) && this.f68879h == yVar.f68879h;
    }

    @Override // androidx.compose.foundation.layout.h0
    @a9
    @qd.l
    public androidx.compose.ui.g0 f(@qd.l androidx.compose.ui.g0 g0Var) {
        return this.f68872a.f(g0Var);
    }

    @Override // coil3.compose.i0
    @qd.m
    public i2 g() {
        return this.f68878g;
    }

    @Override // coil3.compose.i0
    public float getAlpha() {
        return this.f68877f;
    }

    @Override // coil3.compose.i0
    @qd.m
    public String getContentDescription() {
        return this.f68874c;
    }

    public int hashCode() {
        int iHashCode = (this.f68873b.hashCode() + (this.f68872a.hashCode() * 31)) * 31;
        String str = this.f68874c;
        int iA = v0.a(this.f68877f, (this.f68876e.hashCode() + ((this.f68875d.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31, 31);
        i2 i2Var = this.f68878g;
        return Boolean.hashCode(this.f68879h) + ((iA + (i2Var != null ? i2Var.hashCode() : 0)) * 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("RealSubcomposeAsyncImageScope(parentScope=");
        sb2.append(this.f68872a);
        sb2.append(", painter=");
        sb2.append(this.f68873b);
        sb2.append(", contentDescription=");
        sb2.append(this.f68874c);
        sb2.append(", alignment=");
        sb2.append(this.f68875d);
        sb2.append(", contentScale=");
        sb2.append(this.f68876e);
        sb2.append(", alpha=");
        sb2.append(this.f68877f);
        sb2.append(", colorFilter=");
        sb2.append(this.f68878g);
        sb2.append(", clipToBounds=");
        return r3.a(sb2, this.f68879h, ')');
    }
}