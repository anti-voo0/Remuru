package androidx.compose.ui.text.font;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FontFamilyResolver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JF\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0012J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b\"\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010#\u001a\u0004\b$\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010%\u001a\u0004\b&\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0013\u0010%\u001a\u0004\b'\u0010\u0012R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0014\u0010(\u001a\u0004\b)\u0010\u0015¨\u0006*"}, d2 = {"Landroidx/compose/ui/text/font/s1;", "", "Landroidx/compose/ui/text/font/y;", "fontFamily", "Landroidx/compose/ui/text/font/v0;", "fontWeight", "Landroidx/compose/ui/text/font/q0;", "fontStyle", "Landroidx/compose/ui/text/font/r0;", "fontSynthesis", "resourceLoaderCacheKey", "<init>", "(Landroidx/compose/ui/text/font/y;Landroidx/compose/ui/text/font/v0;IILjava/lang/Object;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()Landroidx/compose/ui/text/font/y;", "b", "()Landroidx/compose/ui/text/font/v0;", "c", "()I", "d", "e", "()Ljava/lang/Object;", "f", "(Landroidx/compose/ui/text/font/y;Landroidx/compose/ui/text/font/v0;IILjava/lang/Object;)Landroidx/compose/ui/text/font/s1;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/text/font/y;", "h", "Landroidx/compose/ui/text/font/v0;", "k", "I", "i", "j", "Ljava/lang/Object;", "l", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class s1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f36527f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final y f36528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final v0 f36529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f36530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f36531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final Object f36532e;

    public /* synthetic */ s1(y yVar, v0 v0Var, int i10, int i11, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(yVar, v0Var, i10, i11, obj);
    }

    public static s1 g(s1 s1Var, y yVar, v0 v0Var, int i10, int i11, Object obj, int i12, Object obj2) {
        if ((i12 & 1) != 0) {
            yVar = s1Var.f36528a;
        }
        if ((i12 & 2) != 0) {
            v0Var = s1Var.f36529b;
        }
        if ((i12 & 4) != 0) {
            i10 = s1Var.f36530c;
        }
        if ((i12 & 8) != 0) {
            i11 = s1Var.f36531d;
        }
        if ((i12 & 16) != 0) {
            obj = s1Var.f36532e;
        }
        Object obj3 = obj;
        s1Var.getClass();
        int i13 = i10;
        return new s1(yVar, v0Var, i13, i11, obj3);
    }

    @qd.m
    public final y a() {
        return this.f36528a;
    }

    @qd.l
    public final v0 b() {
        return this.f36529b;
    }

    public final int c() {
        return this.f36530c;
    }

    public final int d() {
        return this.f36531d;
    }

    @qd.m
    public final Object e() {
        return this.f36532e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) obj;
        return Intrinsics.g(this.f36528a, s1Var.f36528a) && Intrinsics.g(this.f36529b, s1Var.f36529b) && this.f36530c == s1Var.f36530c && this.f36531d == s1Var.f36531d && Intrinsics.g(this.f36532e, s1Var.f36532e);
    }

    @qd.l
    public final s1 f(@qd.m y yVar, @qd.l v0 v0Var, int i10, int i11, @qd.m Object obj) {
        return new s1(yVar, v0Var, i10, i11, obj);
    }

    @qd.m
    public final y h() {
        return this.f36528a;
    }

    public int hashCode() {
        y yVar = this.f36528a;
        int iA = androidx.compose.animation.core.r1.a(this.f36531d, androidx.compose.animation.core.r1.a(this.f36530c, (this.f36529b.hashCode() + ((yVar == null ? 0 : yVar.hashCode()) * 31)) * 31, 31), 31);
        Object obj = this.f36532e;
        return iA + (obj != null ? obj.hashCode() : 0);
    }

    public final int i() {
        return this.f36530c;
    }

    public final int j() {
        return this.f36531d;
    }

    @qd.l
    public final v0 k() {
        return this.f36529b;
    }

    @qd.m
    public final Object l() {
        return this.f36532e;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("TypefaceRequest(fontFamily=");
        sb2.append(this.f36528a);
        sb2.append(", fontWeight=");
        sb2.append(this.f36529b);
        sb2.append(", fontStyle=");
        sb2.append((Object) q0.i(this.f36530c));
        sb2.append(", fontSynthesis=");
        sb2.append((Object) r0.m(this.f36531d));
        sb2.append(", resourceLoaderCacheKey=");
        return androidx.compose.foundation.text.modifiers.g.a(sb2, this.f36532e, ')');
    }

    private s1(y yVar, v0 v0Var, int i10, int i11, Object obj) {
        this.f36528a = yVar;
        this.f36529b = v0Var;
        this.f36530c = i10;
        this.f36531d = i11;
        this.f36532e = obj;
    }
}