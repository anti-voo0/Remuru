package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AndroidClipboardManager.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b@\b\u0002\u0018\u00002\u00020\u0001B§\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010;\u001a\u0004\b/\u0010<\"\u0004\b=\u0010>R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010?\u001a\u0004\b5\u0010@\"\u0004\bA\u0010BR\"\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010\"\u001a\u0004\bC\u0010$\"\u0004\bD\u0010&R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010E\u001a\u0004\b'\u0010F\"\u0004\bG\u0010HR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bN\u0010P\"\u0004\bQ\u0010RR\"\u0010\u0017\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010\"\u001a\u0004\b!\u0010$\"\u0004\bT\u0010&R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bU\u0010W\"\u0004\bX\u0010YR$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010Z\u001a\u0004\bS\u0010[\"\u0004\b\\\u0010]¨\u0006^"}, d2 = {"Landroidx/compose/ui/platform/x2;", "", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/ui/unit/a0;", "fontSize", "Landroidx/compose/ui/text/font/v0;", "fontWeight", "Landroidx/compose/ui/text/font/q0;", "fontStyle", "Landroidx/compose/ui/text/font/r0;", "fontSynthesis", "Landroidx/compose/ui/text/font/y;", "fontFamily", "", "fontFeatureSettings", "letterSpacing", "Landroidx/compose/ui/text/style/a;", "baselineShift", "Landroidx/compose/ui/text/style/u;", "textGeometricTransform", "La1/e;", "localeList", "background", "Landroidx/compose/ui/text/style/n;", "textDecoration", "Landroidx/compose/ui/graphics/h5;", "shadow", "<init>", "(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/text/z3;", "C", "()Landroidx/compose/ui/text/z3;", "a", "J", "c", "()J", "q", "(J)V", "b", "f", "t", "Landroidx/compose/ui/text/font/v0;", "i", "()Landroidx/compose/ui/text/font/v0;", "w", "(Landroidx/compose/ui/text/font/v0;)V", "d", "Landroidx/compose/ui/text/font/q0;", "g", "()Landroidx/compose/ui/text/font/q0;", "u", "(Landroidx/compose/ui/text/font/q0;)V", "e", "Landroidx/compose/ui/text/font/r0;", "h", "()Landroidx/compose/ui/text/font/r0;", "v", "(Landroidx/compose/ui/text/font/r0;)V", "Landroidx/compose/ui/text/font/y;", "()Landroidx/compose/ui/text/font/y;", "r", "(Landroidx/compose/ui/text/font/y;)V", "Ljava/lang/String;", "()Ljava/lang/String;", "s", "(Ljava/lang/String;)V", "j", "x", "Landroidx/compose/ui/text/style/a;", "()Landroidx/compose/ui/text/style/a;", "p", "(Landroidx/compose/ui/text/style/a;)V", "Landroidx/compose/ui/text/style/u;", "n", "()Landroidx/compose/ui/text/style/u;", "B", "(Landroidx/compose/ui/text/style/u;)V", "k", "La1/e;", "()La1/e;", "y", "(La1/e;)V", "l", "o", "m", "Landroidx/compose/ui/text/style/n;", "()Landroidx/compose/ui/text/style/n;", "A", "(Landroidx/compose/ui/text/style/n;)V", "Landroidx/compose/ui/graphics/h5;", "()Landroidx/compose/ui/graphics/h5;", "z", "(Landroidx/compose/ui/graphics/h5;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f35756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f35757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.text.font.v0 f35758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.text.font.q0 f35759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.text.font.r0 f35760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.text.font.y f35761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private String f35762g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f35763h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.text.style.a f35764i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.text.style.u f35765j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private a1.e f35766k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f35767l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.text.style.n f35768m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.h5 f35769n;

    public /* synthetic */ x2(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.graphics.h5 h5Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var);
    }

    public final void A(@qd.m androidx.compose.ui.text.style.n nVar) {
        this.f35768m = nVar;
    }

    public final void B(@qd.m androidx.compose.ui.text.style.u uVar) {
        this.f35765j = uVar;
    }

    @qd.l
    public final androidx.compose.ui.text.z3 C() {
        return new androidx.compose.ui.text.z3(this.f35756a, this.f35757b, this.f35758c, this.f35759d, this.f35760e, this.f35761f, this.f35762g, this.f35763h, this.f35764i, this.f35765j, this.f35766k, this.f35767l, this.f35768m, this.f35769n, (androidx.compose.ui.text.z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 49152, (DefaultConstructorMarker) null);
    }

    public final long a() {
        return this.f35767l;
    }

    @qd.m
    public final androidx.compose.ui.text.style.a b() {
        return this.f35764i;
    }

    public final long c() {
        return this.f35756a;
    }

    @qd.m
    public final androidx.compose.ui.text.font.y d() {
        return this.f35761f;
    }

    @qd.m
    public final String e() {
        return this.f35762g;
    }

    public final long f() {
        return this.f35757b;
    }

    @qd.m
    public final androidx.compose.ui.text.font.q0 g() {
        return this.f35759d;
    }

    @qd.m
    public final androidx.compose.ui.text.font.r0 h() {
        return this.f35760e;
    }

    @qd.m
    public final androidx.compose.ui.text.font.v0 i() {
        return this.f35758c;
    }

    public final long j() {
        return this.f35763h;
    }

    @qd.m
    public final a1.e k() {
        return this.f35766k;
    }

    @qd.m
    public final androidx.compose.ui.graphics.h5 l() {
        return this.f35769n;
    }

    @qd.m
    public final androidx.compose.ui.text.style.n m() {
        return this.f35768m;
    }

    @qd.m
    public final androidx.compose.ui.text.style.u n() {
        return this.f35765j;
    }

    public final void o(long j10) {
        this.f35767l = j10;
    }

    public final void p(@qd.m androidx.compose.ui.text.style.a aVar) {
        this.f35764i = aVar;
    }

    public final void q(long j10) {
        this.f35756a = j10;
    }

    public final void r(@qd.m androidx.compose.ui.text.font.y yVar) {
        this.f35761f = yVar;
    }

    public final void s(@qd.m String str) {
        this.f35762g = str;
    }

    public final void t(long j10) {
        this.f35757b = j10;
    }

    public final void u(@qd.m androidx.compose.ui.text.font.q0 q0Var) {
        this.f35759d = q0Var;
    }

    public final void v(@qd.m androidx.compose.ui.text.font.r0 r0Var) {
        this.f35760e = r0Var;
    }

    public final void w(@qd.m androidx.compose.ui.text.font.v0 v0Var) {
        this.f35758c = v0Var;
    }

    public final void x(long j10) {
        this.f35763h = j10;
    }

    public final void y(@qd.m a1.e eVar) {
        this.f35766k = eVar;
    }

    public final void z(@qd.m androidx.compose.ui.graphics.h5 h5Var) {
        this.f35769n = h5Var;
    }

    private x2(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.graphics.h5 h5Var) {
        this.f35756a = j10;
        this.f35757b = j11;
        this.f35758c = v0Var;
        this.f35759d = q0Var;
        this.f35760e = r0Var;
        this.f35761f = yVar;
        this.f35762g = str;
        this.f35763h = j12;
        this.f35764i = aVar;
        this.f35765j = uVar;
        this.f35766k = eVar;
        this.f35767l = j13;
        this.f35768m = nVar;
        this.f35769n = h5Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public x2(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.graphics.h5 h5Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        long jK;
        long j14;
        long j15;
        long jK2;
        if ((i10 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            jK = androidx.compose.ui.graphics.h2.k();
        } else {
            jK = j10;
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j14 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j14 = j11;
        }
        androidx.compose.ui.text.font.v0 v0Var2 = (i10 & 4) != 0 ? null : v0Var;
        androidx.compose.ui.text.font.q0 q0Var2 = (i10 & 8) != 0 ? null : q0Var;
        androidx.compose.ui.text.font.r0 r0Var2 = (i10 & 16) != 0 ? null : r0Var;
        androidx.compose.ui.text.font.y yVar2 = (i10 & 32) != 0 ? null : yVar;
        String str2 = (i10 & 64) != 0 ? null : str;
        if ((i10 & 128) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j15 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j15 = j12;
        }
        androidx.compose.ui.text.style.a aVar2 = (i10 & 256) != 0 ? null : aVar;
        androidx.compose.ui.text.style.u uVar2 = (i10 & 512) != 0 ? null : uVar;
        a1.e eVar2 = (i10 & 1024) != 0 ? null : eVar;
        if ((i10 & 2048) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            jK2 = androidx.compose.ui.graphics.h2.k();
        } else {
            jK2 = j13;
        }
        this(jK, j14, v0Var2, q0Var2, r0Var2, yVar2, str2, j15, aVar2, uVar2, eVar2, jK2, (i10 & 4096) != 0 ? null : nVar, (i10 & 8192) != 0 ? null : h5Var);
    }
}