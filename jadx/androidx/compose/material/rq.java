package androidx.compose.material;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Typography.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001Bq\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011B\u0095\u0001\b\u0016\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0014J\u008f\u0001\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b)\u0010#R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010!\u001a\u0004\b+\u0010#R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010!\u001a\u0004\b-\u0010#R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b.\u0010#R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b/\u0010#R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b&\u0010#R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010!\u001a\u0004\b(\u0010#R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b*\u0010#R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010!\u001a\u0004\b,\u0010#R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010!\u001a\u0004\b0\u0010#¨\u00061"}, d2 = {"Landroidx/compose/material/rq;", "", "Landroidx/compose/ui/text/v4;", "h1", "h2", "h3", "h4", "h5", "h6", "subtitle1", "subtitle2", "body1", "body2", "button", "caption", "overline", "<init>", "(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;)V", "Landroidx/compose/ui/text/font/y;", "defaultFontFamily", "(Landroidx/compose/ui/text/font/y;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;)V", "a", "(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;)Landroidx/compose/material/rq;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/text/v4;", "g", "()Landroidx/compose/ui/text/v4;", "b", "h", "c", "i", "d", "j", "e", "k", "f", "l", "n", "o", "m", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class rq {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f19256n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f19257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f19258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f19259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f19260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f19261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f19262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f19263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f19264h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f19265i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f19266j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f19267k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f19268l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f19269m;

    public rq(@qd.l androidx.compose.ui.text.v4 v4Var, @qd.l androidx.compose.ui.text.v4 v4Var2, @qd.l androidx.compose.ui.text.v4 v4Var3, @qd.l androidx.compose.ui.text.v4 v4Var4, @qd.l androidx.compose.ui.text.v4 v4Var5, @qd.l androidx.compose.ui.text.v4 v4Var6, @qd.l androidx.compose.ui.text.v4 v4Var7, @qd.l androidx.compose.ui.text.v4 v4Var8, @qd.l androidx.compose.ui.text.v4 v4Var9, @qd.l androidx.compose.ui.text.v4 v4Var10, @qd.l androidx.compose.ui.text.v4 v4Var11, @qd.l androidx.compose.ui.text.v4 v4Var12, @qd.l androidx.compose.ui.text.v4 v4Var13) {
        this.f19257a = v4Var;
        this.f19258b = v4Var2;
        this.f19259c = v4Var3;
        this.f19260d = v4Var4;
        this.f19261e = v4Var5;
        this.f19262f = v4Var6;
        this.f19263g = v4Var7;
        this.f19264h = v4Var8;
        this.f19265i = v4Var9;
        this.f19266j = v4Var10;
        this.f19267k = v4Var11;
        this.f19268l = v4Var12;
        this.f19269m = v4Var13;
    }

    public static rq b(rq rqVar, androidx.compose.ui.text.v4 v4Var, androidx.compose.ui.text.v4 v4Var2, androidx.compose.ui.text.v4 v4Var3, androidx.compose.ui.text.v4 v4Var4, androidx.compose.ui.text.v4 v4Var5, androidx.compose.ui.text.v4 v4Var6, androidx.compose.ui.text.v4 v4Var7, androidx.compose.ui.text.v4 v4Var8, androidx.compose.ui.text.v4 v4Var9, androidx.compose.ui.text.v4 v4Var10, androidx.compose.ui.text.v4 v4Var11, androidx.compose.ui.text.v4 v4Var12, androidx.compose.ui.text.v4 v4Var13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            v4Var = rqVar.f19257a;
        }
        androidx.compose.ui.text.v4 v4Var14 = (i10 & 2) != 0 ? rqVar.f19258b : v4Var2;
        androidx.compose.ui.text.v4 v4Var15 = (i10 & 4) != 0 ? rqVar.f19259c : v4Var3;
        androidx.compose.ui.text.v4 v4Var16 = (i10 & 8) != 0 ? rqVar.f19260d : v4Var4;
        androidx.compose.ui.text.v4 v4Var17 = (i10 & 16) != 0 ? rqVar.f19261e : v4Var5;
        androidx.compose.ui.text.v4 v4Var18 = (i10 & 32) != 0 ? rqVar.f19262f : v4Var6;
        androidx.compose.ui.text.v4 v4Var19 = (i10 & 64) != 0 ? rqVar.f19263g : v4Var7;
        androidx.compose.ui.text.v4 v4Var20 = (i10 & 128) != 0 ? rqVar.f19264h : v4Var8;
        androidx.compose.ui.text.v4 v4Var21 = (i10 & 256) != 0 ? rqVar.f19265i : v4Var9;
        androidx.compose.ui.text.v4 v4Var22 = (i10 & 512) != 0 ? rqVar.f19266j : v4Var10;
        androidx.compose.ui.text.v4 v4Var23 = (i10 & 1024) != 0 ? rqVar.f19267k : v4Var11;
        androidx.compose.ui.text.v4 v4Var24 = (i10 & 2048) != 0 ? rqVar.f19268l : v4Var12;
        androidx.compose.ui.text.v4 v4Var25 = (i10 & 4096) != 0 ? rqVar.f19269m : v4Var13;
        rqVar.getClass();
        return new rq(v4Var, v4Var14, v4Var15, v4Var16, v4Var17, v4Var18, v4Var19, v4Var20, v4Var21, v4Var22, v4Var23, v4Var24, v4Var25);
    }

    @qd.l
    public final rq a(@qd.l androidx.compose.ui.text.v4 v4Var, @qd.l androidx.compose.ui.text.v4 v4Var2, @qd.l androidx.compose.ui.text.v4 v4Var3, @qd.l androidx.compose.ui.text.v4 v4Var4, @qd.l androidx.compose.ui.text.v4 v4Var5, @qd.l androidx.compose.ui.text.v4 v4Var6, @qd.l androidx.compose.ui.text.v4 v4Var7, @qd.l androidx.compose.ui.text.v4 v4Var8, @qd.l androidx.compose.ui.text.v4 v4Var9, @qd.l androidx.compose.ui.text.v4 v4Var10, @qd.l androidx.compose.ui.text.v4 v4Var11, @qd.l androidx.compose.ui.text.v4 v4Var12, @qd.l androidx.compose.ui.text.v4 v4Var13) {
        return new rq(v4Var, v4Var2, v4Var3, v4Var4, v4Var5, v4Var6, v4Var7, v4Var8, v4Var9, v4Var10, v4Var11, v4Var12, v4Var13);
    }

    @qd.l
    public final androidx.compose.ui.text.v4 c() {
        return this.f19265i;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 d() {
        return this.f19266j;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 e() {
        return this.f19267k;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rq)) {
            return false;
        }
        rq rqVar = (rq) obj;
        return Intrinsics.g(this.f19257a, rqVar.f19257a) && Intrinsics.g(this.f19258b, rqVar.f19258b) && Intrinsics.g(this.f19259c, rqVar.f19259c) && Intrinsics.g(this.f19260d, rqVar.f19260d) && Intrinsics.g(this.f19261e, rqVar.f19261e) && Intrinsics.g(this.f19262f, rqVar.f19262f) && Intrinsics.g(this.f19263g, rqVar.f19263g) && Intrinsics.g(this.f19264h, rqVar.f19264h) && Intrinsics.g(this.f19265i, rqVar.f19265i) && Intrinsics.g(this.f19266j, rqVar.f19266j) && Intrinsics.g(this.f19267k, rqVar.f19267k) && Intrinsics.g(this.f19268l, rqVar.f19268l) && Intrinsics.g(this.f19269m, rqVar.f19269m);
    }

    @qd.l
    public final androidx.compose.ui.text.v4 f() {
        return this.f19268l;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 g() {
        return this.f19257a;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 h() {
        return this.f19258b;
    }

    public int hashCode() {
        return this.f19269m.hashCode() + androidx.compose.foundation.text.input.internal.x6.a(this.f19268l, androidx.compose.foundation.text.input.internal.x6.a(this.f19267k, androidx.compose.foundation.text.input.internal.x6.a(this.f19266j, androidx.compose.foundation.text.input.internal.x6.a(this.f19265i, androidx.compose.foundation.text.input.internal.x6.a(this.f19264h, androidx.compose.foundation.text.input.internal.x6.a(this.f19263g, androidx.compose.foundation.text.input.internal.x6.a(this.f19262f, androidx.compose.foundation.text.input.internal.x6.a(this.f19261e, androidx.compose.foundation.text.input.internal.x6.a(this.f19260d, androidx.compose.foundation.text.input.internal.x6.a(this.f19259c, androidx.compose.foundation.text.input.internal.x6.a(this.f19258b, this.f19257a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @qd.l
    public final androidx.compose.ui.text.v4 i() {
        return this.f19259c;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 j() {
        return this.f19260d;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 k() {
        return this.f19261e;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 l() {
        return this.f19262f;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 m() {
        return this.f19269m;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 n() {
        return this.f19263g;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 o() {
        return this.f19264h;
    }

    @qd.l
    public String toString() {
        return "Typography(h1=" + this.f19257a + ", h2=" + this.f19258b + ", h3=" + this.f19259c + ", h4=" + this.f19260d + ", h5=" + this.f19261e + ", h6=" + this.f19262f + ", subtitle1=" + this.f19263g + ", subtitle2=" + this.f19264h + ", body1=" + this.f19265i + ", body2=" + this.f19266j + ", button=" + this.f19267k + ", caption=" + this.f19268l + ", overline=" + this.f19269m + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public rq(androidx.compose.ui.text.font.y yVar, androidx.compose.ui.text.v4 v4Var, androidx.compose.ui.text.v4 v4Var2, androidx.compose.ui.text.v4 v4Var3, androidx.compose.ui.text.v4 v4Var4, androidx.compose.ui.text.v4 v4Var5, androidx.compose.ui.text.v4 v4Var6, androidx.compose.ui.text.v4 v4Var7, androidx.compose.ui.text.v4 v4Var8, androidx.compose.ui.text.v4 v4Var9, androidx.compose.ui.text.v4 v4Var10, androidx.compose.ui.text.v4 v4Var11, androidx.compose.ui.text.v4 v4Var12, androidx.compose.ui.text.v4 v4Var13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        androidx.compose.ui.text.font.y yVar2;
        androidx.compose.ui.text.v4 v4VarM;
        androidx.compose.ui.text.v4 v4VarM2;
        androidx.compose.ui.text.v4 v4VarM3;
        androidx.compose.ui.text.v4 v4VarM4;
        androidx.compose.ui.text.v4 v4VarM5;
        androidx.compose.ui.text.v4 v4VarM6;
        androidx.compose.ui.text.v4 v4VarM7;
        androidx.compose.ui.text.v4 v4VarM8;
        androidx.compose.ui.text.v4 v4VarM9;
        androidx.compose.ui.text.v4 v4VarM10;
        androidx.compose.ui.text.v4 v4VarM11;
        androidx.compose.ui.text.v4 v4VarM12;
        androidx.compose.ui.text.v4 v4VarM13;
        if ((i10 & 1) != 0) {
            androidx.compose.ui.text.font.y.f36592b.getClass();
            yVar2 = androidx.compose.ui.text.font.y.f36594d;
        } else {
            yVar2 = yVar;
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.text.v4 v4VarE = tq.e();
            androidx.compose.ui.text.font.v0.f36556b.getClass();
            androidx.compose.ui.text.font.v0 v0Var = androidx.compose.ui.text.font.v0.f36569o;
            v4VarM = androidx.compose.ui.text.v4.m(v4VarE, 0L, androidx.compose.ui.unit.b0.m(96), v0Var, null, null, null, null, androidx.compose.ui.unit.b0.k(-1.5d), null, null, null, 0L, null, null, null, 0, 0, androidx.compose.ui.unit.b0.m(org.objectweb.asm.w.Y1), null, null, null, 0, 0, null, 16646009, null);
        } else {
            v4VarM = v4Var;
        }
        if ((i10 & 4) != 0) {
            androidx.compose.ui.text.v4 v4VarE2 = tq.e();
            androidx.compose.ui.text.font.v0.f36556b.getClass();
            androidx.compose.ui.text.font.v0 v0Var2 = androidx.compose.ui.text.font.v0.f36569o;
            v4VarM2 = androidx.compose.ui.text.v4.m(v4VarE2, 0L, androidx.compose.ui.unit.b0.m(60), v0Var2, null, null, null, null, androidx.compose.ui.unit.b0.k(-0.5d), null, null, null, 0L, null, null, null, 0, 0, androidx.compose.ui.unit.b0.m(72), null, null, null, 0, 0, null, 16646009, null);
        } else {
            v4VarM2 = v4Var2;
        }
        if ((i10 & 8) != 0) {
            androidx.compose.ui.text.v4 v4VarE3 = tq.e();
            androidx.compose.ui.text.font.v0.f36556b.getClass();
            androidx.compose.ui.text.font.v0 v0Var3 = androidx.compose.ui.text.font.v0.f36570p;
            v4VarM3 = androidx.compose.ui.text.v4.m(v4VarE3, 0L, androidx.compose.ui.unit.b0.m(48), v0Var3, null, null, null, null, androidx.compose.ui.unit.b0.m(0), null, null, null, 0L, null, null, null, 0, 0, androidx.compose.ui.unit.b0.m(56), null, null, null, 0, 0, null, 16646009, null);
        } else {
            v4VarM3 = v4Var3;
        }
        if ((i10 & 16) != 0) {
            androidx.compose.ui.text.v4 v4VarE4 = tq.e();
            androidx.compose.ui.text.font.v0.f36556b.getClass();
            androidx.compose.ui.text.font.v0 v0Var4 = androidx.compose.ui.text.font.v0.f36570p;
            v4VarM4 = androidx.compose.ui.text.v4.m(v4VarE4, 0L, androidx.compose.ui.unit.b0.m(34), v0Var4, null, null, null, null, androidx.compose.ui.unit.b0.k(0.25d), null, null, null, 0L, null, null, null, 0, 0, androidx.compose.ui.unit.b0.m(36), null, null, null, 0, 0, null, 16646009, null);
        } else {
            v4VarM4 = v4Var4;
        }
        if ((i10 & 32) != 0) {
            androidx.compose.ui.text.v4 v4VarE5 = tq.e();
            androidx.compose.ui.text.font.v0.f36556b.getClass();
            androidx.compose.ui.text.font.v0 v0Var5 = androidx.compose.ui.text.font.v0.f36570p;
            v4VarM5 = androidx.compose.ui.text.v4.m(v4VarE5, 0L, androidx.compose.ui.unit.b0.m(24), v0Var5, null, null, null, null, androidx.compose.ui.unit.b0.m(0), null, null, null, 0L, null, null, null, 0, 0, androidx.compose.ui.unit.b0.m(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            v4VarM5 = v4Var5;
        }
        if ((i10 & 64) != 0) {
            androidx.compose.ui.text.v4 v4VarE6 = tq.e();
            androidx.compose.ui.text.font.v0.f36556b.getClass();
            androidx.compose.ui.text.font.v0 v0Var6 = androidx.compose.ui.text.font.v0.f36571q;
            v4VarM6 = androidx.compose.ui.text.v4.m(v4VarE6, 0L, androidx.compose.ui.unit.b0.m(20), v0Var6, null, null, null, null, androidx.compose.ui.unit.b0.k(0.15d), null, null, null, 0L, null, null, null, 0, 0, androidx.compose.ui.unit.b0.m(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            v4VarM6 = v4Var6;
        }
        if ((i10 & 128) != 0) {
            androidx.compose.ui.text.v4 v4VarE7 = tq.e();
            androidx.compose.ui.text.font.v0.f36556b.getClass();
            androidx.compose.ui.text.font.v0 v0Var7 = androidx.compose.ui.text.font.v0.f36570p;
            v4VarM7 = androidx.compose.ui.text.v4.m(v4VarE7, 0L, androidx.compose.ui.unit.b0.m(16), v0Var7, null, null, null, null, androidx.compose.ui.unit.b0.k(0.15d), null, null, null, 0L, null, null, null, 0, 0, androidx.compose.ui.unit.b0.m(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            v4VarM7 = v4Var7;
        }
        if ((i10 & 256) != 0) {
            androidx.compose.ui.text.v4 v4VarE8 = tq.e();
            androidx.compose.ui.text.font.v0.f36556b.getClass();
            androidx.compose.ui.text.font.v0 v0Var8 = androidx.compose.ui.text.font.v0.f36571q;
            v4VarM8 = androidx.compose.ui.text.v4.m(v4VarE8, 0L, androidx.compose.ui.unit.b0.m(14), v0Var8, null, null, null, null, androidx.compose.ui.unit.b0.k(0.1d), null, null, null, 0L, null, null, null, 0, 0, androidx.compose.ui.unit.b0.m(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            v4VarM8 = v4Var8;
        }
        if ((i10 & 512) != 0) {
            androidx.compose.ui.text.v4 v4VarE9 = tq.e();
            androidx.compose.ui.text.font.v0.f36556b.getClass();
            androidx.compose.ui.text.font.v0 v0Var9 = androidx.compose.ui.text.font.v0.f36570p;
            v4VarM9 = androidx.compose.ui.text.v4.m(v4VarE9, 0L, androidx.compose.ui.unit.b0.m(16), v0Var9, null, null, null, null, androidx.compose.ui.unit.b0.k(0.5d), null, null, null, 0L, null, null, null, 0, 0, androidx.compose.ui.unit.b0.m(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            v4VarM9 = v4Var9;
        }
        if ((i10 & 1024) != 0) {
            androidx.compose.ui.text.v4 v4VarE10 = tq.e();
            androidx.compose.ui.text.font.v0.f36556b.getClass();
            androidx.compose.ui.text.font.v0 v0Var10 = androidx.compose.ui.text.font.v0.f36570p;
            v4VarM10 = androidx.compose.ui.text.v4.m(v4VarE10, 0L, androidx.compose.ui.unit.b0.m(14), v0Var10, null, null, null, null, androidx.compose.ui.unit.b0.k(0.25d), null, null, null, 0L, null, null, null, 0, 0, androidx.compose.ui.unit.b0.m(20), null, null, null, 0, 0, null, 16646009, null);
        } else {
            v4VarM10 = v4Var10;
        }
        if ((i10 & 2048) != 0) {
            androidx.compose.ui.text.v4 v4VarE11 = tq.e();
            androidx.compose.ui.text.font.v0.f36556b.getClass();
            androidx.compose.ui.text.font.v0 v0Var11 = androidx.compose.ui.text.font.v0.f36571q;
            v4VarM11 = androidx.compose.ui.text.v4.m(v4VarE11, 0L, androidx.compose.ui.unit.b0.m(14), v0Var11, null, null, null, null, androidx.compose.ui.unit.b0.k(1.25d), null, null, null, 0L, null, null, null, 0, 0, androidx.compose.ui.unit.b0.m(16), null, null, null, 0, 0, null, 16646009, null);
        } else {
            v4VarM11 = v4Var11;
        }
        if ((i10 & 4096) != 0) {
            androidx.compose.ui.text.v4 v4VarE12 = tq.e();
            androidx.compose.ui.text.font.v0.f36556b.getClass();
            androidx.compose.ui.text.font.v0 v0Var12 = androidx.compose.ui.text.font.v0.f36570p;
            v4VarM12 = androidx.compose.ui.text.v4.m(v4VarE12, 0L, androidx.compose.ui.unit.b0.m(12), v0Var12, null, null, null, null, androidx.compose.ui.unit.b0.k(0.4d), null, null, null, 0L, null, null, null, 0, 0, androidx.compose.ui.unit.b0.m(16), null, null, null, 0, 0, null, 16646009, null);
        } else {
            v4VarM12 = v4Var12;
        }
        if ((i10 & 8192) != 0) {
            androidx.compose.ui.text.v4 v4VarE13 = tq.e();
            androidx.compose.ui.text.font.v0.f36556b.getClass();
            androidx.compose.ui.text.font.v0 v0Var13 = androidx.compose.ui.text.font.v0.f36570p;
            v4VarM13 = androidx.compose.ui.text.v4.m(v4VarE13, 0L, androidx.compose.ui.unit.b0.m(10), v0Var13, null, null, null, null, androidx.compose.ui.unit.b0.k(1.5d), null, null, null, 0L, null, null, null, 0, 0, androidx.compose.ui.unit.b0.m(16), null, null, null, 0, 0, null, 16646009, null);
        } else {
            v4VarM13 = v4Var13;
        }
        this(yVar2, v4VarM, v4VarM2, v4VarM3, v4VarM4, v4VarM5, v4VarM6, v4VarM7, v4VarM8, v4VarM9, v4VarM10, v4VarM11, v4VarM12, v4VarM13);
    }

    public rq(@qd.l androidx.compose.ui.text.font.y yVar, @qd.l androidx.compose.ui.text.v4 v4Var, @qd.l androidx.compose.ui.text.v4 v4Var2, @qd.l androidx.compose.ui.text.v4 v4Var3, @qd.l androidx.compose.ui.text.v4 v4Var4, @qd.l androidx.compose.ui.text.v4 v4Var5, @qd.l androidx.compose.ui.text.v4 v4Var6, @qd.l androidx.compose.ui.text.v4 v4Var7, @qd.l androidx.compose.ui.text.v4 v4Var8, @qd.l androidx.compose.ui.text.v4 v4Var9, @qd.l androidx.compose.ui.text.v4 v4Var10, @qd.l androidx.compose.ui.text.v4 v4Var11, @qd.l androidx.compose.ui.text.v4 v4Var12, @qd.l androidx.compose.ui.text.v4 v4Var13) {
        this(tq.g(v4Var, yVar), tq.g(v4Var2, yVar), tq.g(v4Var3, yVar), tq.g(v4Var4, yVar), tq.g(v4Var5, yVar), tq.g(v4Var6, yVar), tq.g(v4Var7, yVar), tq.g(v4Var8, yVar), tq.g(v4Var9, yVar), tq.g(v4Var10, yVar), tq.g(v4Var11, yVar), tq.g(v4Var12, yVar), tq.g(v4Var13, yVar));
    }
}