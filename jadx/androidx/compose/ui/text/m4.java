package androidx.compose.ui.text;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextLayoutResult.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u0016J\u0015\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\rJ\u0015\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u000e¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b&\u0010%J\u0015\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020+2\u0006\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020.2\u0006\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\u00020+2\u0006\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b1\u0010-J\u001d\u00105\u001a\u0002042\u0006\u00102\u001a\u00020\n2\u0006\u00103\u001a\u00020\n¢\u0006\u0004\b5\u00106J!\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b7\u00108J\u001a\u0010:\u001a\u00020\u000e2\b\u00109\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\nH\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010N\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b,\u0010K\u001a\u0004\bL\u0010MR\u0017\u0010P\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b1\u0010K\u001a\u0004\bO\u0010MR\u001f\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0Q8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0011\u0010X\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bR\u0010WR\u0011\u0010Z\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bY\u0010WR\u0011\u0010\\\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b[\u0010WR\u0011\u0010^\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b]\u0010=¨\u0006_"}, d2 = {"Landroidx/compose/ui/text/m4;", "", "Landroidx/compose/ui/text/l4;", "layoutInput", "Landroidx/compose/ui/text/g0;", "multiParagraph", "Landroidx/compose/ui/unit/v;", "size", "<init>", "(Landroidx/compose/ui/text/l4;Landroidx/compose/ui/text/g0;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "lineIndex", "v", "(I)I", "", "visibleEnd", "p", "(IZ)I", "E", "(I)Z", "", "w", "(I)F", "m", "n", "t", "u", "offset", "r", "vertical", "s", "(F)I", "usePrimaryDirection", "j", "(IZ)F", "Landroidx/compose/ui/text/style/k;", "z", "(I)Landroidx/compose/ui/text/style/k;", "c", "Lo0/g;", "position", "y", "(J)I", "Lo0/j;", "d", "(I)Lo0/j;", "Landroidx/compose/ui/text/t4;", "D", "(I)J", "e", "start", "end", "Landroidx/compose/ui/graphics/d4;", "A", "(II)Landroidx/compose/ui/graphics/d4;", "a", "(Landroidx/compose/ui/text/l4;J)Landroidx/compose/ui/text/m4;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/text/l4;", "l", "()Landroidx/compose/ui/text/l4;", "b", "Landroidx/compose/ui/text/g0;", "x", "()Landroidx/compose/ui/text/g0;", "J", "C", "()J", "F", "h", "()F", "firstBaseline", "k", "lastBaseline", "", "f", "Ljava/util/List;", "B", "()Ljava/util/List;", "placeholderRects", "()Z", "didOverflowHeight", "g", "didOverflowWidth", "i", "hasVisualOverflow", "o", "lineCount", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextLayoutResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayoutResult.kt\nandroidx/compose/ui/text/TextLayoutResult\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,581:1\n59#2:582\n54#2:584\n90#3:583\n85#3:585\n*S KotlinDebug\n*F\n+ 1 TextLayoutResult.kt\nandroidx/compose/ui/text/TextLayoutResult\n*L\n314#1:582\n318#1:584\n314#1:583\n318#1:585\n*E\n"})
public final class m4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f36832g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final l4 f36833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final g0 f36834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f36835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f36836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f36837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final List<o0.j> f36838f;

    public /* synthetic */ m4(l4 l4Var, g0 g0Var, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(l4Var, g0Var, j10);
    }

    public static /* synthetic */ m4 b(m4 m4Var, l4 l4Var, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l4Var = m4Var.f36833a;
        }
        if ((i10 & 2) != 0) {
            j10 = m4Var.f36835c;
        }
        return m4Var.a(l4Var, j10);
    }

    public static int q(m4 m4Var, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return m4Var.f36834b.r(i10, z10);
    }

    @qd.l
    public final androidx.compose.ui.graphics.d4 A(int i10, int i11) {
        return this.f36834b.H(i10, i11);
    }

    @qd.l
    public final List<o0.j> B() {
        return this.f36838f;
    }

    public final long C() {
        return this.f36835c;
    }

    public final long D(int i10) {
        return this.f36834b.M(i10);
    }

    public final boolean E(int i10) {
        return this.f36834b.N(i10);
    }

    @qd.l
    public final m4 a(@qd.l l4 l4Var, long j10) {
        return new m4(l4Var, this.f36834b, j10);
    }

    @qd.l
    public final androidx.compose.ui.text.style.k c(int i10) {
        return this.f36834b.f(i10);
    }

    @qd.l
    public final o0.j d(int i10) {
        return this.f36834b.g(i10);
    }

    @qd.l
    public final o0.j e(int i10) {
        return this.f36834b.h(i10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m4)) {
            return false;
        }
        m4 m4Var = (m4) obj;
        return Intrinsics.g(this.f36833a, m4Var.f36833a) && Intrinsics.g(this.f36834b, m4Var.f36834b) && androidx.compose.ui.unit.v.h(this.f36835c, m4Var.f36835c) && this.f36836d == m4Var.f36836d && this.f36837e == m4Var.f36837e && Intrinsics.g(this.f36838f, m4Var.f36838f);
    }

    public final boolean f() {
        return this.f36834b.i() || ((float) ((int) (this.f36835c & 4294967295L))) < this.f36834b.k();
    }

    public final boolean g() {
        return ((float) ((int) (this.f36835c >> 32))) < this.f36834b.L();
    }

    public final float h() {
        return this.f36836d;
    }

    public int hashCode() {
        return this.f36838f.hashCode() + androidx.compose.animation.v0.a(this.f36837e, androidx.compose.animation.v0.a(this.f36836d, androidx.compose.foundation.h4.a(this.f36835c, (this.f36834b.hashCode() + (this.f36833a.hashCode() * 31)) * 31, 31), 31), 31);
    }

    public final boolean i() {
        return g() || f();
    }

    public final float j(int i10, boolean z10) {
        return this.f36834b.l(i10, z10);
    }

    public final float k() {
        return this.f36837e;
    }

    @qd.l
    public final l4 l() {
        return this.f36833a;
    }

    public final float m(int i10) {
        return this.f36834b.o(i10);
    }

    public final float n(int i10) {
        return this.f36834b.p(i10);
    }

    public final int o() {
        return this.f36834b.q();
    }

    public final int p(int i10, boolean z10) {
        return this.f36834b.r(i10, z10);
    }

    public final int r(int i10) {
        return this.f36834b.t(i10);
    }

    public final int s(float f10) {
        return this.f36834b.u(f10);
    }

    public final float t(int i10) {
        return this.f36834b.w(i10);
    }

    @qd.l
    public String toString() {
        return "TextLayoutResult(layoutInput=" + this.f36833a + ", multiParagraph=" + this.f36834b + ", size=" + ((Object) androidx.compose.ui.unit.v.p(this.f36835c)) + ", firstBaseline=" + this.f36836d + ", lastBaseline=" + this.f36837e + ", placeholderRects=" + this.f36838f + ')';
    }

    public final float u(int i10) {
        return this.f36834b.x(i10);
    }

    public final int v(int i10) {
        return this.f36834b.y(i10);
    }

    public final float w(int i10) {
        return this.f36834b.z(i10);
    }

    @qd.l
    public final g0 x() {
        return this.f36834b;
    }

    public final int y(long j10) {
        return this.f36834b.E(j10);
    }

    @qd.l
    public final androidx.compose.ui.text.style.k z(int i10) {
        return this.f36834b.F(i10);
    }

    private m4(l4 l4Var, g0 g0Var, long j10) {
        this.f36833a = l4Var;
        this.f36834b = g0Var;
        this.f36835c = j10;
        this.f36836d = g0Var.j();
        this.f36837e = g0Var.n();
        this.f36838f = g0Var.J();
    }
}