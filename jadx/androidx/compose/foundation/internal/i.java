package androidx.compose.foundation.internal;

import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.h5;
import androidx.compose.ui.text.font.q0;
import androidx.compose.ui.text.font.r0;
import androidx.compose.ui.text.font.v0;
import androidx.compose.ui.text.font.y;
import androidx.compose.ui.text.style.n;
import androidx.compose.ui.text.style.u;
import androidx.compose.ui.text.z0;
import androidx.compose.ui.text.z3;
import androidx.compose.ui.unit.a0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import qd.m;

/* JADX INFO: compiled from: ClipboardUtils.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b@\b\u0002\u0018\u00002\u00020\u0001B§\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010;\u001a\u0004\b/\u0010<\"\u0004\b=\u0010>R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010?\u001a\u0004\b5\u0010@\"\u0004\bA\u0010BR\"\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010\"\u001a\u0004\bC\u0010$\"\u0004\bD\u0010&R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010E\u001a\u0004\b'\u0010F\"\u0004\bG\u0010HR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bN\u0010P\"\u0004\bQ\u0010RR\"\u0010\u0017\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010\"\u001a\u0004\b!\u0010$\"\u0004\bT\u0010&R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bU\u0010W\"\u0004\bX\u0010YR$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010Z\u001a\u0004\bS\u0010[\"\u0004\b\\\u0010]¨\u0006^"}, d2 = {"Landroidx/compose/foundation/internal/i;", "", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/ui/unit/a0;", "fontSize", "Landroidx/compose/ui/text/font/v0;", "fontWeight", "Landroidx/compose/ui/text/font/q0;", "fontStyle", "Landroidx/compose/ui/text/font/r0;", "fontSynthesis", "Landroidx/compose/ui/text/font/y;", "fontFamily", "", "fontFeatureSettings", "letterSpacing", "Landroidx/compose/ui/text/style/a;", "baselineShift", "Landroidx/compose/ui/text/style/u;", "textGeometricTransform", "La1/e;", "localeList", "background", "Landroidx/compose/ui/text/style/n;", "textDecoration", "Landroidx/compose/ui/graphics/h5;", "shadow", "<init>", "(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/text/z3;", "C", "()Landroidx/compose/ui/text/z3;", "a", "J", "c", "()J", "q", "(J)V", "b", "f", "t", "Landroidx/compose/ui/text/font/v0;", "i", "()Landroidx/compose/ui/text/font/v0;", "w", "(Landroidx/compose/ui/text/font/v0;)V", "d", "Landroidx/compose/ui/text/font/q0;", "g", "()Landroidx/compose/ui/text/font/q0;", "u", "(Landroidx/compose/ui/text/font/q0;)V", "e", "Landroidx/compose/ui/text/font/r0;", "h", "()Landroidx/compose/ui/text/font/r0;", "v", "(Landroidx/compose/ui/text/font/r0;)V", "Landroidx/compose/ui/text/font/y;", "()Landroidx/compose/ui/text/font/y;", "r", "(Landroidx/compose/ui/text/font/y;)V", "Ljava/lang/String;", "()Ljava/lang/String;", "s", "(Ljava/lang/String;)V", "j", "x", "Landroidx/compose/ui/text/style/a;", "()Landroidx/compose/ui/text/style/a;", "p", "(Landroidx/compose/ui/text/style/a;)V", "Landroidx/compose/ui/text/style/u;", "n", "()Landroidx/compose/ui/text/style/u;", "B", "(Landroidx/compose/ui/text/style/u;)V", "k", "La1/e;", "()La1/e;", "y", "(La1/e;)V", "l", "o", "m", "Landroidx/compose/ui/text/style/n;", "()Landroidx/compose/ui/text/style/n;", "A", "(Landroidx/compose/ui/text/style/n;)V", "Landroidx/compose/ui/graphics/h5;", "()Landroidx/compose/ui/graphics/h5;", "z", "(Landroidx/compose/ui/graphics/h5;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f9655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f9656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private v0 f9657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private q0 f9658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @m
    private r0 f9659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @m
    private y f9660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @m
    private String f9661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f9662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @m
    private androidx.compose.ui.text.style.a f9663i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @m
    private u f9664j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @m
    private a1.e f9665k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f9666l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @m
    private n f9667m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @m
    private h5 f9668n;

    public /* synthetic */ i(long j10, long j11, v0 v0Var, q0 q0Var, r0 r0Var, y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, u uVar, a1.e eVar, long j13, n nVar, h5 h5Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var);
    }

    public final void A(@m n nVar) {
        this.f9667m = nVar;
    }

    public final void B(@m u uVar) {
        this.f9664j = uVar;
    }

    @qd.l
    public final z3 C() {
        return new z3(this.f9655a, this.f9656b, this.f9657c, this.f9658d, this.f9659e, this.f9660f, this.f9661g, this.f9662h, this.f9663i, this.f9664j, this.f9665k, this.f9666l, this.f9667m, this.f9668n, (z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 49152, (DefaultConstructorMarker) null);
    }

    public final long a() {
        return this.f9666l;
    }

    @m
    public final androidx.compose.ui.text.style.a b() {
        return this.f9663i;
    }

    public final long c() {
        return this.f9655a;
    }

    @m
    public final y d() {
        return this.f9660f;
    }

    @m
    public final String e() {
        return this.f9661g;
    }

    public final long f() {
        return this.f9656b;
    }

    @m
    public final q0 g() {
        return this.f9658d;
    }

    @m
    public final r0 h() {
        return this.f9659e;
    }

    @m
    public final v0 i() {
        return this.f9657c;
    }

    public final long j() {
        return this.f9662h;
    }

    @m
    public final a1.e k() {
        return this.f9665k;
    }

    @m
    public final h5 l() {
        return this.f9668n;
    }

    @m
    public final n m() {
        return this.f9667m;
    }

    @m
    public final u n() {
        return this.f9664j;
    }

    public final void o(long j10) {
        this.f9666l = j10;
    }

    public final void p(@m androidx.compose.ui.text.style.a aVar) {
        this.f9663i = aVar;
    }

    public final void q(long j10) {
        this.f9655a = j10;
    }

    public final void r(@m y yVar) {
        this.f9660f = yVar;
    }

    public final void s(@m String str) {
        this.f9661g = str;
    }

    public final void t(long j10) {
        this.f9656b = j10;
    }

    public final void u(@m q0 q0Var) {
        this.f9658d = q0Var;
    }

    public final void v(@m r0 r0Var) {
        this.f9659e = r0Var;
    }

    public final void w(@m v0 v0Var) {
        this.f9657c = v0Var;
    }

    public final void x(long j10) {
        this.f9662h = j10;
    }

    public final void y(@m a1.e eVar) {
        this.f9665k = eVar;
    }

    public final void z(@m h5 h5Var) {
        this.f9668n = h5Var;
    }

    private i(long j10, long j11, v0 v0Var, q0 q0Var, r0 r0Var, y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, u uVar, a1.e eVar, long j13, n nVar, h5 h5Var) {
        this.f9655a = j10;
        this.f9656b = j11;
        this.f9657c = v0Var;
        this.f9658d = q0Var;
        this.f9659e = r0Var;
        this.f9660f = yVar;
        this.f9661g = str;
        this.f9662h = j12;
        this.f9663i = aVar;
        this.f9664j = uVar;
        this.f9665k = eVar;
        this.f9666l = j13;
        this.f9667m = nVar;
        this.f9668n = h5Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i(long j10, long j11, v0 v0Var, q0 q0Var, r0 r0Var, y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, u uVar, a1.e eVar, long j13, n nVar, h5 h5Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        long j14;
        long j15;
        long j16;
        long j17;
        if ((i10 & 1) != 0) {
            h2.f32494b.getClass();
            j14 = h2.f32507o;
        } else {
            j14 = j10;
        }
        if ((i10 & 2) != 0) {
            a0.f37194b.getClass();
            j15 = a0.f37196d;
        } else {
            j15 = j11;
        }
        v0 v0Var2 = (i10 & 4) != 0 ? null : v0Var;
        q0 q0Var2 = (i10 & 8) != 0 ? null : q0Var;
        r0 r0Var2 = (i10 & 16) != 0 ? null : r0Var;
        y yVar2 = (i10 & 32) != 0 ? null : yVar;
        String str2 = (i10 & 64) != 0 ? null : str;
        if ((i10 & 128) != 0) {
            a0.f37194b.getClass();
            j16 = a0.f37196d;
        } else {
            j16 = j12;
        }
        androidx.compose.ui.text.style.a aVar2 = (i10 & 256) != 0 ? null : aVar;
        u uVar2 = (i10 & 512) != 0 ? null : uVar;
        a1.e eVar2 = (i10 & 1024) != 0 ? null : eVar;
        if ((i10 & 2048) != 0) {
            h2.f32494b.getClass();
            j17 = h2.f32507o;
        } else {
            j17 = j13;
        }
        this(j14, j15, v0Var2, q0Var2, r0Var2, yVar2, str2, j16, aVar2, uVar2, eVar2, j17, (i10 & 4096) != 0 ? null : nVar, (i10 & 8192) != 0 ? null : h5Var);
    }
}