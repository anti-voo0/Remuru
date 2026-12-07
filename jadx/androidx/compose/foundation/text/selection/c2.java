package androidx.compose.foundation.text.selection;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SelectionHandles.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J8\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010!\u001a\u0004\b\"\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010#\u001a\u0004\b$\u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010%\u001a\u0004\b&\u0010\u0013¨\u0006'"}, d2 = {"Landroidx/compose/foundation/text/selection/c2;", "", "Landroidx/compose/foundation/text/m4;", "handle", "Lo0/g;", "position", "Landroidx/compose/foundation/text/selection/b2;", "anchor", "", "visible", "<init>", "(Landroidx/compose/foundation/text/m4;JLandroidx/compose/foundation/text/selection/b2;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()Landroidx/compose/foundation/text/m4;", "b", "()J", "c", "()Landroidx/compose/foundation/text/selection/b2;", "d", "()Z", "e", "(Landroidx/compose/foundation/text/m4;JLandroidx/compose/foundation/text/selection/b2;Z)Landroidx/compose/foundation/text/selection/c2;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/foundation/text/m4;", "h", "J", "i", "Landroidx/compose/foundation/text/selection/b2;", "g", "Z", "j", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class c2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f15323e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.text.m4 f15324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f15325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final b2 f15326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f15327d;

    public /* synthetic */ c2(androidx.compose.foundation.text.m4 m4Var, long j10, b2 b2Var, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(m4Var, j10, b2Var, z10);
    }

    public static c2 f(c2 c2Var, androidx.compose.foundation.text.m4 m4Var, long j10, b2 b2Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            m4Var = c2Var.f15324a;
        }
        if ((i10 & 2) != 0) {
            j10 = c2Var.f15325b;
        }
        if ((i10 & 4) != 0) {
            b2Var = c2Var.f15326c;
        }
        if ((i10 & 8) != 0) {
            z10 = c2Var.f15327d;
        }
        c2Var.getClass();
        b2 b2Var2 = b2Var;
        return new c2(m4Var, j10, b2Var2, z10);
    }

    @qd.l
    public final androidx.compose.foundation.text.m4 a() {
        return this.f15324a;
    }

    public final long b() {
        return this.f15325b;
    }

    @qd.l
    public final b2 c() {
        return this.f15326c;
    }

    public final boolean d() {
        return this.f15327d;
    }

    @qd.l
    public final c2 e(@qd.l androidx.compose.foundation.text.m4 m4Var, long j10, @qd.l b2 b2Var, boolean z10) {
        return new c2(m4Var, j10, b2Var, z10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c2)) {
            return false;
        }
        c2 c2Var = (c2) obj;
        return this.f15324a == c2Var.f15324a && o0.g.l(this.f15325b, c2Var.f15325b) && this.f15326c == c2Var.f15326c && this.f15327d == c2Var.f15327d;
    }

    @qd.l
    public final b2 g() {
        return this.f15326c;
    }

    @qd.l
    public final androidx.compose.foundation.text.m4 h() {
        return this.f15324a;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f15327d) + ((this.f15326c.hashCode() + androidx.compose.foundation.h4.a(this.f15325b, this.f15324a.hashCode() * 31, 31)) * 31);
    }

    public final long i() {
        return this.f15325b;
    }

    public final boolean j() {
        return this.f15327d;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SelectionHandleInfo(handle=");
        sb2.append(this.f15324a);
        sb2.append(", position=");
        sb2.append((Object) o0.g.z(this.f15325b));
        sb2.append(", anchor=");
        sb2.append(this.f15326c);
        sb2.append(", visible=");
        return androidx.camera.core.impl.r3.a(sb2, this.f15327d, ')');
    }

    private c2(androidx.compose.foundation.text.m4 m4Var, long j10, b2 b2Var, boolean z10) {
        this.f15324a = m4Var;
        this.f15325b = j10;
        this.f15326c = b2Var;
        this.f15327d = z10;
    }
}