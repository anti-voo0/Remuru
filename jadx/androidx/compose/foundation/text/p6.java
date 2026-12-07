package androidx.compose.foundation.text;

import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.y;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TextDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u0000 42\u00020\u0001:\u0001%Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001f\u0010 J)\u0010#\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b2\u00100R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b/\u00103\u001a\u0004\b4\u00105R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b6\u0010.\u001a\u0004\b7\u00100R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b2\u00108\u001a\u0004\b%\u00109R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b)\u0010<R#\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00118\u0006¢\u0006\f\n\u0004\b7\u0010=\u001a\u0004\b>\u0010?R$\u0010F\u001a\u0004\u0018\u00010@8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bA\u0010C\"\u0004\bD\u0010ER$\u0010J\u001a\u0004\u0018\u00010\u00198\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b>\u0010G\u001a\u0004\b-\u0010H\"\u0004\bI\u0010 R\u0014\u0010K\u001a\u00020@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010CR\u0011\u0010L\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b6\u00100R\u0011\u0010M\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b1\u00100¨\u0006N"}, d2 = {"Landroidx/compose/foundation/text/p6;", "", "Landroidx/compose/ui/text/f;", "text", "Landroidx/compose/ui/text/v4;", "style", "", "maxLines", "minLines", "", "softWrap", "Landroidx/compose/ui/text/style/z;", "overflow", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/w0;", "placeholders", "<init>", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;IIZILandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/text/g0;", "r", "(JLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/g0;", "", "q", "(Landroidx/compose/ui/unit/x;)V", "Landroidx/compose/ui/text/m4;", "prevResult", "o", "(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/text/m4;)Landroidx/compose/ui/text/m4;", "a", "Landroidx/compose/ui/text/f;", "n", "()Landroidx/compose/ui/text/f;", "b", "Landroidx/compose/ui/text/v4;", "m", "()Landroidx/compose/ui/text/v4;", "c", "I", "e", "()I", "d", "g", "Z", "l", "()Z", "f", "i", "Landroidx/compose/ui/unit/e;", "()Landroidx/compose/ui/unit/e;", "h", "Landroidx/compose/ui/text/font/y$b;", "()Landroidx/compose/ui/text/font/y$b;", "Ljava/util/List;", "k", "()Ljava/util/List;", "Landroidx/compose/ui/text/j0;", "j", "Landroidx/compose/ui/text/j0;", "()Landroidx/compose/ui/text/j0;", "t", "(Landroidx/compose/ui/text/j0;)V", "paragraphIntrinsics", "Landroidx/compose/ui/unit/x;", "()Landroidx/compose/ui/unit/x;", "s", "intrinsicsLayoutDirection", "nonNullIntrinsics", "minIntrinsicWidth", "maxIntrinsicWidth", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextDelegate.kt\nandroidx/compose/foundation/text/TextDelegate\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,356:1\n97#2,4:357\n97#2,4:361\n97#2,4:365\n30#3:369\n30#3:371\n80#4:370\n80#4:372\n*S KotlinDebug\n*F\n+ 1 TextDelegate.kt\nandroidx/compose/foundation/text/TextDelegate\n*L\n116#1:357,4\n117#1:361,4\n118#1:365,4\n252#1:369\n265#1:371\n252#1:370\n265#1:372\n*E\n"})
public final class p6 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    public static final a f15105l = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f15106m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.f f15107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f15108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f15111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f15112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.e f15113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final y.b f15114h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final List<f.e<androidx.compose.ui.text.w0>> f15115i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.text.j0 f15116j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.x f15117k;

    /* JADX INFO: compiled from: TextDelegate.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/text/p6$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/z1;", "canvas", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "", "a", "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/text/m4;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final void a(@qd.l androidx.compose.ui.graphics.z1 z1Var, @qd.l androidx.compose.ui.text.m4 m4Var) {
            androidx.compose.ui.text.r4.f36982a.a(z1Var, m4Var);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ p6(androidx.compose.ui.text.f fVar, androidx.compose.ui.text.v4 v4Var, int i10, int i11, boolean z10, int i12, androidx.compose.ui.unit.e eVar, y.b bVar, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, v4Var, i10, i11, z10, i12, eVar, bVar, list);
    }

    private final androidx.compose.ui.text.j0 h() {
        androidx.compose.ui.text.j0 j0Var = this.f15116j;
        if (j0Var != null) {
            return j0Var;
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }

    public static /* synthetic */ androidx.compose.ui.text.m4 p(p6 p6Var, long j10, androidx.compose.ui.unit.x xVar, androidx.compose.ui.text.m4 m4Var, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            m4Var = null;
        }
        return p6Var.o(j10, xVar, m4Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final androidx.compose.ui.text.g0 r(long j10, androidx.compose.ui.unit.x xVar) {
        int iP;
        int i10;
        q(xVar);
        int iR = androidx.compose.ui.unit.c.r(j10);
        if (!this.f15111e) {
            int i11 = this.f15112f;
            androidx.compose.ui.text.style.z.f37097b.getClass();
            if (i11 == androidx.compose.ui.text.style.z.f37099d) {
                iP = androidx.compose.ui.unit.c.j(j10) ? androidx.compose.ui.unit.c.p(j10) : Integer.MAX_VALUE;
            }
        }
        if (!this.f15111e) {
            int i12 = this.f15112f;
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i10 = i12 == androidx.compose.ui.text.style.z.f37099d ? 1 : this.f15109c;
        }
        int i13 = i10;
        if (iR != iP) {
            iP = RangesKt.I(d(), iR, iP);
        }
        return new androidx.compose.ui.text.g0(h(), androidx.compose.ui.unit.c.f37204b.b(0, iP, 0, androidx.compose.ui.unit.c.o(j10)), i13, this.f15112f, (DefaultConstructorMarker) null);
    }

    @qd.l
    public final androidx.compose.ui.unit.e a() {
        return this.f15113g;
    }

    @qd.l
    public final y.b b() {
        return this.f15114h;
    }

    @qd.m
    public final androidx.compose.ui.unit.x c() {
        return this.f15117k;
    }

    public final int d() {
        return q6.a(h().e());
    }

    public final int e() {
        return this.f15109c;
    }

    public final int f() {
        return q6.a(h().b());
    }

    public final int g() {
        return this.f15110d;
    }

    public final int i() {
        return this.f15112f;
    }

    @qd.m
    public final androidx.compose.ui.text.j0 j() {
        return this.f15116j;
    }

    @qd.l
    public final List<f.e<androidx.compose.ui.text.w0>> k() {
        return this.f15115i;
    }

    public final boolean l() {
        return this.f15111e;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 m() {
        return this.f15108b;
    }

    @qd.l
    public final androidx.compose.ui.text.f n() {
        return this.f15107a;
    }

    @qd.l
    public final androidx.compose.ui.text.m4 o(long j10, @qd.l androidx.compose.ui.unit.x xVar, @qd.m androidx.compose.ui.text.m4 m4Var) {
        if (m4Var != null && q8.a(m4Var, this.f15107a, this.f15108b, this.f15115i, this.f15109c, this.f15111e, this.f15112f, this.f15113g, xVar, this.f15114h, j10)) {
            return m4Var.a(new androidx.compose.ui.text.l4(m4Var.l().n(), this.f15108b, m4Var.l().i(), m4Var.l().g(), m4Var.l().l(), m4Var.l().h(), m4Var.l().d(), m4Var.l().f(), m4Var.l().e(), j10, (DefaultConstructorMarker) null), androidx.compose.ui.unit.d.f(j10, (((long) q6.a(m4Var.x().k())) & 4294967295L) | (((long) q6.a(m4Var.x().L())) << 32)));
        }
        androidx.compose.ui.text.g0 g0VarR = r(j10, xVar);
        return new androidx.compose.ui.text.m4(new androidx.compose.ui.text.l4(this.f15107a, this.f15108b, this.f15115i, this.f15109c, this.f15111e, this.f15112f, this.f15113g, xVar, this.f15114h, j10, (DefaultConstructorMarker) null), g0VarR, androidx.compose.ui.unit.d.f(j10, (((long) q6.a(g0VarR.k())) & 4294967295L) | (((long) q6.a(g0VarR.L())) << 32)), null);
    }

    public final void q(@qd.l androidx.compose.ui.unit.x xVar) {
        androidx.compose.ui.text.j0 j0Var = this.f15116j;
        if (j0Var == null || xVar != this.f15117k || j0Var.a()) {
            this.f15117k = xVar;
            j0Var = new androidx.compose.ui.text.j0(this.f15107a, androidx.compose.ui.text.w4.d(this.f15108b, xVar), this.f15115i, this.f15113g, this.f15114h);
        }
        this.f15116j = j0Var;
    }

    public final void s(@qd.m androidx.compose.ui.unit.x xVar) {
        this.f15117k = xVar;
    }

    public final void t(@qd.m androidx.compose.ui.text.j0 j0Var) {
        this.f15116j = j0Var;
    }

    private p6(androidx.compose.ui.text.f fVar, androidx.compose.ui.text.v4 v4Var, int i10, int i11, boolean z10, int i12, androidx.compose.ui.unit.e eVar, y.b bVar, List<f.e<androidx.compose.ui.text.w0>> list) {
        this.f15107a = fVar;
        this.f15108b = v4Var;
        this.f15109c = i10;
        this.f15110d = i11;
        this.f15111e = z10;
        this.f15112f = i12;
        this.f15113g = eVar;
        this.f15114h = bVar;
        this.f15115i = list;
        if (!(i10 > 0)) {
            androidx.compose.foundation.internal.g.g("no maxLines");
        }
        if (!(i11 > 0)) {
            androidx.compose.foundation.internal.g.g("no minLines");
        }
        if (i11 <= i10) {
            return;
        }
        androidx.compose.foundation.internal.g.g("minLines greater than maxLines");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public p6(androidx.compose.ui.text.f fVar, androidx.compose.ui.text.v4 v4Var, int i10, int i11, boolean z10, int i12, androidx.compose.ui.unit.e eVar, y.b bVar, List list, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        int i14;
        int i15 = (i13 & 4) != 0 ? Integer.MAX_VALUE : i10;
        int i16 = (i13 & 8) != 0 ? 1 : i11;
        boolean z11 = (i13 & 16) != 0 ? true : z10;
        if ((i13 & 32) != 0) {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i14 = androidx.compose.ui.text.style.z.f37098c;
        } else {
            i14 = i12;
        }
        this(fVar, v4Var, i15, i16, z11, i14, eVar, bVar, (i13 & 256) != 0 ? EmptyList.f107855a : list);
    }
}