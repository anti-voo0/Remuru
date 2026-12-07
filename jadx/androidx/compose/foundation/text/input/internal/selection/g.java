package androidx.compose.foundation.text.input.internal.selection;

import androidx.camera.core.impl.r3;
import androidx.compose.animation.v0;
import androidx.compose.foundation.h4;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TextFieldHandleState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0081\b\u0018\u0000 \u00152\u00020\u0001:\u0001!B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJB\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b%\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010&\u001a\u0004\b'\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010(\u001a\u0004\b)\u0010\u0014R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\"\u001a\u0004\b*\u0010\u000e¨\u0006+"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/g;", "", "", "visible", "Lo0/g;", "position", "", "lineHeight", "Landroidx/compose/ui/text/style/k;", "direction", "handlesCrossed", "<init>", "(ZJFLandroidx/compose/ui/text/style/k;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "()Z", "c", "()J", "d", "()F", "e", "()Landroidx/compose/ui/text/style/k;", "f", "g", "(ZJFLandroidx/compose/ui/text/style/k;Z)Landroidx/compose/foundation/text/input/internal/selection/g;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "m", "J", "l", "F", "k", "Landroidx/compose/ui/text/style/k;", "i", "j", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final a f14347f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f14348g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final g f14349h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f14350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f14351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f14352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.style.k f14353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f14354e;

    /* JADX INFO: compiled from: TextFieldHandleState.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/g$a;", "", "<init>", "()V", "Landroidx/compose/foundation/text/input/internal/selection/g;", "Hidden", "Landroidx/compose/foundation/text/input/internal/selection/g;", "a", "()Landroidx/compose/foundation/text/input/internal/selection/g;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final g a() {
            return g.f14349h;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        o0.g.f114490b.getClass();
        f14349h = new g(false, o0.g.f114493e, 0.0f, androidx.compose.ui.text.style.k.Ltr, false);
    }

    public /* synthetic */ g(boolean z10, long j10, float f10, androidx.compose.ui.text.style.k kVar, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, j10, f10, kVar, z11);
    }

    public static g h(g gVar, boolean z10, long j10, float f10, androidx.compose.ui.text.style.k kVar, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = gVar.f14350a;
        }
        if ((i10 & 2) != 0) {
            j10 = gVar.f14351b;
        }
        if ((i10 & 4) != 0) {
            f10 = gVar.f14352c;
        }
        if ((i10 & 8) != 0) {
            kVar = gVar.f14353d;
        }
        if ((i10 & 16) != 0) {
            z11 = gVar.f14354e;
        }
        boolean z12 = z11;
        gVar.getClass();
        return new g(z10, j10, f10, kVar, z12);
    }

    public final boolean b() {
        return this.f14350a;
    }

    public final long c() {
        return this.f14351b;
    }

    public final float d() {
        return this.f14352c;
    }

    @qd.l
    public final androidx.compose.ui.text.style.k e() {
        return this.f14353d;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f14350a == gVar.f14350a && o0.g.l(this.f14351b, gVar.f14351b) && Float.compare(this.f14352c, gVar.f14352c) == 0 && this.f14353d == gVar.f14353d && this.f14354e == gVar.f14354e;
    }

    public final boolean f() {
        return this.f14354e;
    }

    @qd.l
    public final g g(boolean z10, long j10, float f10, @qd.l androidx.compose.ui.text.style.k kVar, boolean z11) {
        return new g(z10, j10, f10, kVar, z11);
    }

    public int hashCode() {
        return Boolean.hashCode(this.f14354e) + ((this.f14353d.hashCode() + v0.a(this.f14352c, h4.a(this.f14351b, Boolean.hashCode(this.f14350a) * 31, 31), 31)) * 31);
    }

    @qd.l
    public final androidx.compose.ui.text.style.k i() {
        return this.f14353d;
    }

    public final boolean j() {
        return this.f14354e;
    }

    public final float k() {
        return this.f14352c;
    }

    public final long l() {
        return this.f14351b;
    }

    public final boolean m() {
        return this.f14350a;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("TextFieldHandleState(visible=");
        sb2.append(this.f14350a);
        sb2.append(", position=");
        sb2.append((Object) o0.g.z(this.f14351b));
        sb2.append(", lineHeight=");
        sb2.append(this.f14352c);
        sb2.append(", direction=");
        sb2.append(this.f14353d);
        sb2.append(", handlesCrossed=");
        return r3.a(sb2, this.f14354e, ')');
    }

    private g(boolean z10, long j10, float f10, androidx.compose.ui.text.style.k kVar, boolean z11) {
        this.f14350a = z10;
        this.f14351b = j10;
        this.f14352c = f10;
        this.f14353d = kVar;
        this.f14354e = z11;
    }
}