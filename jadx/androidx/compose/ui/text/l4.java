package androidx.compose.ui.text;

import androidx.compose.foundation.layout.c5;
import androidx.compose.foundation.text.input.internal.x6;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.x;
import androidx.compose.ui.text.font.y;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextLayoutResult.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b%\b\u0007\u0018\u00002\u00020\u0001Bo\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bBe\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001cBe\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001dJ\u007f\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R#\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010$R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b:\u00104\u001a\u0004\b;\u0010$R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b5\u0010<\u001a\u0004\b3\u0010=R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b;\u0010>\u001a\u0004\b:\u0010?R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b1\u0010@\u001a\u0004\b6\u0010AR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\b/\u0010DR\u0018\u0010G\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010\u0015\u001a\u00020\u00148FX\u0087\u0004¢\u0006\f\u0012\u0004\bE\u0010I\u001a\u0004\bB\u0010H¨\u0006J"}, d2 = {"Landroidx/compose/ui/text/l4;", "", "Landroidx/compose/ui/text/f;", "text", "Landroidx/compose/ui/text/v4;", "style", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/w0;", "placeholders", "", "maxLines", "", "softWrap", "Landroidx/compose/ui/text/style/z;", "overflow", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/text/font/x$b;", "resourceLoader", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Landroidx/compose/ui/unit/c;", "constraints", "<init>", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;IZILandroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/font/x$b;Landroidx/compose/ui/text/font/y$b;J)V", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;IZILandroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/font/x$b;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;IZILandroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/font/y$b;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;IZILandroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/font/x$b;J)Landroidx/compose/ui/text/l4;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/text/f;", "n", "()Landroidx/compose/ui/text/f;", "b", "Landroidx/compose/ui/text/v4;", "m", "()Landroidx/compose/ui/text/v4;", "c", "Ljava/util/List;", "i", "()Ljava/util/List;", "d", "I", "g", "e", "Z", "l", "()Z", "f", "h", "Landroidx/compose/ui/unit/e;", "()Landroidx/compose/ui/unit/e;", "Landroidx/compose/ui/unit/x;", "()Landroidx/compose/ui/unit/x;", "Landroidx/compose/ui/text/font/y$b;", "()Landroidx/compose/ui/text/font/y$b;", "j", "J", "()J", "k", "Landroidx/compose/ui/text/font/x$b;", "_developerSuppliedResourceLoader", "()Landroidx/compose/ui/text/font/x$b;", "()V", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class l4 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f36816l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final f f36817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final v4 f36818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<f.e<w0>> f36819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f36820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f36821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f36822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.e f36823g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.x f36824h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final y.b f36825i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f36826j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private x.b f36827k;

    @Deprecated(message = "Font.ResourceLoader is replaced with FontFamily.Resolver", replaceWith = @ReplaceWith(expression = "TextLayoutInput(text, style, placeholders, maxLines, softWrap, overflow, density, layoutDirection, fontFamilyResolver, constraints", imports = {}))
    public /* synthetic */ l4(f fVar, v4 v4Var, List list, int i10, boolean z10, int i11, androidx.compose.ui.unit.e eVar, androidx.compose.ui.unit.x xVar, x.b bVar, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, v4Var, (List<f.e<w0>>) list, i10, z10, i11, eVar, xVar, bVar, j10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ l4 b(l4 l4Var, f fVar, v4 v4Var, List list, int i10, boolean z10, int i11, androidx.compose.ui.unit.e eVar, androidx.compose.ui.unit.x xVar, x.b bVar, long j10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            fVar = l4Var.f36817a;
        }
        if ((i12 & 2) != 0) {
            v4Var = l4Var.f36818b;
        }
        if ((i12 & 4) != 0) {
            list = l4Var.f36819c;
        }
        if ((i12 & 8) != 0) {
            i10 = l4Var.f36820d;
        }
        if ((i12 & 16) != 0) {
            z10 = l4Var.f36821e;
        }
        if ((i12 & 32) != 0) {
            i11 = l4Var.f36822f;
        }
        if ((i12 & 64) != 0) {
            eVar = l4Var.f36823g;
        }
        if ((i12 & 128) != 0) {
            xVar = l4Var.f36824h;
        }
        if ((i12 & 256) != 0) {
            bVar = l4Var.j();
        }
        if ((i12 & 512) != 0) {
            j10 = l4Var.f36826j;
        }
        long j11 = j10;
        androidx.compose.ui.unit.x xVar2 = xVar;
        x.b bVar2 = bVar;
        int i13 = i11;
        androidx.compose.ui.unit.e eVar2 = eVar;
        boolean z11 = z10;
        List list2 = list;
        return l4Var.a(fVar, v4Var, list2, i10, z11, i13, eVar2, xVar2, bVar2, j11);
    }

    @Deprecated(message = "Replaced with FontFamily.Resolver", replaceWith = @ReplaceWith(expression = "fontFamilyResolver", imports = {}))
    public static /* synthetic */ void k() {
    }

    @Deprecated(message = "Font.ResourceLoader is deprecated", replaceWith = @ReplaceWith(expression = "TextLayoutInput(text, style, placeholders, maxLines, softWrap, overFlow, density, layoutDirection, fontFamilyResolver, constraints)", imports = {}))
    @qd.l
    public final l4 a(@qd.l f fVar, @qd.l v4 v4Var, @qd.l List<f.e<w0>> list, int i10, boolean z10, int i11, @qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar, @qd.l x.b bVar, long j10) {
        return new l4(fVar, v4Var, list, i10, z10, i11, eVar, xVar, bVar, this.f36825i, j10);
    }

    public final long c() {
        return this.f36826j;
    }

    @qd.l
    public final androidx.compose.ui.unit.e d() {
        return this.f36823g;
    }

    @qd.l
    public final y.b e() {
        return this.f36825i;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l4)) {
            return false;
        }
        l4 l4Var = (l4) obj;
        return Intrinsics.g(this.f36817a, l4Var.f36817a) && Intrinsics.g(this.f36818b, l4Var.f36818b) && Intrinsics.g(this.f36819c, l4Var.f36819c) && this.f36820d == l4Var.f36820d && this.f36821e == l4Var.f36821e && this.f36822f == l4Var.f36822f && Intrinsics.g(this.f36823g, l4Var.f36823g) && this.f36824h == l4Var.f36824h && Intrinsics.g(this.f36825i, l4Var.f36825i) && androidx.compose.ui.unit.c.g(this.f36826j, l4Var.f36826j);
    }

    @qd.l
    public final androidx.compose.ui.unit.x f() {
        return this.f36824h;
    }

    public final int g() {
        return this.f36820d;
    }

    public final int h() {
        return this.f36822f;
    }

    public int hashCode() {
        return Long.hashCode(this.f36826j) + ((this.f36825i.hashCode() + ((this.f36824h.hashCode() + ((this.f36823g.hashCode() + androidx.compose.animation.core.r1.a(this.f36822f, androidx.compose.animation.y2.a(this.f36821e, (c5.a(this.f36819c, x6.a(this.f36818b, this.f36817a.hashCode() * 31, 31), 31) + this.f36820d) * 31, 31), 31)) * 31)) * 31)) * 31);
    }

    @qd.l
    public final List<f.e<w0>> i() {
        return this.f36819c;
    }

    @qd.l
    public final x.b j() {
        x.b bVar = this.f36827k;
        return bVar == null ? v.f37122b.a(this.f36825i) : bVar;
    }

    public final boolean l() {
        return this.f36821e;
    }

    @qd.l
    public final v4 m() {
        return this.f36818b;
    }

    @qd.l
    public final f n() {
        return this.f36817a;
    }

    @qd.l
    public String toString() {
        return "TextLayoutInput(text=" + ((Object) this.f36817a) + ", style=" + this.f36818b + ", placeholders=" + this.f36819c + ", maxLines=" + this.f36820d + ", softWrap=" + this.f36821e + ", overflow=" + ((Object) androidx.compose.ui.text.style.z.k(this.f36822f)) + ", density=" + this.f36823g + ", layoutDirection=" + this.f36824h + ", fontFamilyResolver=" + this.f36825i + ", constraints=" + ((Object) androidx.compose.ui.unit.c.w(this.f36826j)) + ')';
    }

    private l4(f fVar, v4 v4Var, List<f.e<w0>> list, int i10, boolean z10, int i11, androidx.compose.ui.unit.e eVar, androidx.compose.ui.unit.x xVar, x.b bVar, y.b bVar2, long j10) {
        this.f36817a = fVar;
        this.f36818b = v4Var;
        this.f36819c = list;
        this.f36820d = i10;
        this.f36821e = z10;
        this.f36822f = i11;
        this.f36823g = eVar;
        this.f36824h = xVar;
        this.f36825i = bVar2;
        this.f36826j = j10;
        this.f36827k = bVar;
    }

    private l4(f fVar, v4 v4Var, List<f.e<w0>> list, int i10, boolean z10, int i11, androidx.compose.ui.unit.e eVar, androidx.compose.ui.unit.x xVar, x.b bVar, long j10) {
        this(fVar, v4Var, list, i10, z10, i11, eVar, xVar, bVar, androidx.compose.ui.text.font.s.a(bVar), j10);
    }

    private l4(f fVar, v4 v4Var, List<f.e<w0>> list, int i10, boolean z10, int i11, androidx.compose.ui.unit.e eVar, androidx.compose.ui.unit.x xVar, y.b bVar, long j10) {
        this(fVar, v4Var, list, i10, z10, i11, eVar, xVar, (x.b) null, bVar, j10);
    }

    public l4(f fVar, v4 v4Var, List list, int i10, boolean z10, int i11, androidx.compose.ui.unit.e eVar, androidx.compose.ui.unit.x xVar, y.b bVar, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, v4Var, (List<f.e<w0>>) list, i10, z10, i11, eVar, xVar, (x.b) null, bVar, j10);
    }
}