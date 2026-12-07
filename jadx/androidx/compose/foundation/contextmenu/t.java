package androidx.compose.foundation.contextmenu;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.h5;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.font.q0;
import androidx.compose.ui.text.font.r0;
import androidx.compose.ui.text.font.v0;
import androidx.compose.ui.text.v4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ContextMenuUi.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0010\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0013\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\fR\u0017\u0010\u0016\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0018\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000b\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u001e\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010$\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010&\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b%\u0010\u000b\u001a\u0004\b \u0010\fR\u0017\u0010(\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010\u000b\u001a\u0004\b'\u0010\fR\u0017\u0010)\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b%\u0010\fR\u0017\u0010+\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b*\u0010\u000b\u001a\u0004\b\u0011\u0010\fR\u0017\u0010-\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b,\u0010\u000b\u001a\u0004\b\u0014\u0010\fR\u0017\u00101\u001a\u00020.8\u0006¢\u0006\f\n\u0004\b\u0012\u0010/\u001a\u0004\b\u0017\u00100R\u0017\u00105\u001a\u0002028\u0006¢\u0006\f\n\u0004\b\u0015\u00103\u001a\u0004\b\u001a\u00104R\u0017\u00106\u001a\u00020.8\u0006¢\u0006\f\n\u0004\b'\u0010/\u001a\u0004\b,\u00100R\u0017\u00107\u001a\u00020.8\u0006¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b*\u00100¨\u00068"}, d2 = {"Landroidx/compose/foundation/contextmenu/t;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/ui/text/v4;", "q", "(J)Landroidx/compose/ui/text/v4;", "Landroidx/compose/ui/unit/i;", "b", "F", "()F", "ContainerWidthMin", "c", "a", "ContainerWidthMax", "d", "n", "ListItemHeight", "e", "o", "MenuContainerElevation", "f", "CornerRadius", "Landroidx/compose/ui/e$c;", "g", "Landroidx/compose/ui/e$c;", "k", "()Landroidx/compose/ui/e$c;", "LabelVerticalTextAlignment", "Landroidx/compose/ui/text/style/l;", "h", "I", "j", "()I", "LabelHorizontalTextAlignment", "i", "HorizontalPadding", "p", "VerticalPadding", "IconSize", "l", "DividerHeight", "m", "DividerVerticalPadding", "Landroidx/compose/ui/unit/a0;", "J", "()J", "FontSize", "Landroidx/compose/ui/text/font/v0;", "Landroidx/compose/ui/text/font/v0;", "()Landroidx/compose/ui/text/font/v0;", "FontWeight", "LineHeight", "LetterSpacing", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nContextMenuUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuUi.kt\nandroidx/compose/foundation/contextmenu/ContextMenuSpec\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,378:1\n118#2:379\n118#2:380\n118#2:381\n118#2:382\n118#2:383\n118#2:384\n118#2:385\n118#2:386\n118#2:387\n118#2:388\n*S KotlinDebug\n*F\n+ 1 ContextMenuUi.kt\nandroidx/compose/foundation/contextmenu/ContextMenuSpec\n*L\n62#1:379\n63#1:380\n64#1:381\n65#1:382\n66#1:383\n69#1:384\n70#1:385\n71#1:386\n72#1:387\n73#1:388\n*E\n"})
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final t f7940a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f7941b = org.objectweb.asm.w.Y1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f7942c = 280;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f7943d = 48;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f7944e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f7945f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final e.c f7946g = androidx.compose.ui.e.f31990a.q();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f7947h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f7948i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f7949j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f7950k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f7951l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f7952m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f7953n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final v0 f7954o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f7955p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f7956q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f7957r = 0;

    static {
        androidx.compose.ui.text.style.l.f37047b.getClass();
        f7947h = androidx.compose.ui.text.style.l.f37052g;
        f7948i = 12;
        float f10 = 8;
        f7949j = f10;
        f7950k = 24;
        f7951l = 1;
        f7952m = f10;
        f7953n = androidx.compose.ui.unit.b0.m(14);
        v0.f36556b.getClass();
        f7954o = v0.f36571q;
        f7955p = androidx.compose.ui.unit.b0.m(20);
        f7956q = androidx.compose.ui.unit.b0.v(4294967296L, 0.1f);
    }

    private t() {
    }

    public final float a() {
        return f7942c;
    }

    public final float b() {
        return f7941b;
    }

    public final float c() {
        return f7945f;
    }

    public final float d() {
        return f7951l;
    }

    public final float e() {
        return f7952m;
    }

    public final long f() {
        return f7953n;
    }

    @qd.l
    public final v0 g() {
        return f7954o;
    }

    public final float h() {
        return f7948i;
    }

    public final float i() {
        return f7950k;
    }

    public final int j() {
        return f7947h;
    }

    @qd.l
    public final e.c k() {
        return f7946g;
    }

    public final long l() {
        return f7956q;
    }

    public final long m() {
        return f7955p;
    }

    public final float n() {
        return f7943d;
    }

    public final float o() {
        return f7944e;
    }

    public final float p() {
        return f7949j;
    }

    @qd.l
    public final v4 q(long j10) {
        int i10 = f7947h;
        return new v4(j10, f7953n, f7954o, (q0) null, (r0) null, (androidx.compose.ui.text.font.y) null, (String) null, f7956q, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (h5) null, (androidx.compose.ui.graphics.drawscope.i) null, i10, 0, f7955p, (androidx.compose.ui.text.style.w) null, (b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16613240, (DefaultConstructorMarker) null);
    }
}