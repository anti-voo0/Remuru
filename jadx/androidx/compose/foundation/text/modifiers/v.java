package androidx.compose.foundation.text.modifiers;

import androidx.compose.animation.core.r1;
import androidx.compose.animation.y2;
import androidx.compose.foundation.text.input.internal.x6;
import androidx.compose.foundation.text.m6;
import androidx.compose.foundation.text.modifiers.b0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.o2;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.y;
import androidx.compose.ui.text.m4;
import androidx.compose.ui.text.v4;
import androidx.compose.ui.text.w0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextAnnotatedStringElement.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BÓ\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u0014\u0012\u001e\b\u0002\u0010\u0019\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0002H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u0002H\u0016¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\u000f2\b\u0010*\u001a\u0004\u0018\u00010)H\u0096\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0011H\u0016¢\u0006\u0004\b-\u0010.J\u0013\u00100\u001a\u00020\u000b*\u00020/H\u0016¢\u0006\u0004\b0\u00101R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00102R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00105R\"\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00106R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00108R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00108R\"\u0010\u0017\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R*\u0010\u0019\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00106R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\"\u0010!\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u00106¨\u0006G"}, d2 = {"Landroidx/compose/foundation/text/modifiers/v;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/text/modifiers/b0;", "Landroidx/compose/ui/text/f;", "text", "Landroidx/compose/ui/text/v4;", "style", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Lkotlin/Function1;", "Landroidx/compose/ui/text/m4;", "", "onTextLayout", "Landroidx/compose/ui/text/style/z;", "overflow", "", "softWrap", "", "maxLines", "minLines", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/w0;", "placeholders", "Lo0/j;", "onPlaceholderLayout", "Landroidx/compose/foundation/text/modifiers/p;", "selectionController", "Landroidx/compose/ui/graphics/o2;", "color", "Landroidx/compose/foundation/text/m6;", "autoSize", "Landroidx/compose/foundation/text/modifiers/b0$a;", "onShowTranslation", "<init>", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "e", "()Landroidx/compose/foundation/text/modifiers/b0;", "node", "f", "(Landroidx/compose/foundation/text/modifiers/b0;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "Landroidx/compose/ui/text/f;", "d", "Landroidx/compose/ui/text/v4;", "Landroidx/compose/ui/text/font/y$b;", "Lkotlin/jvm/functions/Function1;", "g", "I", "h", "Z", "i", "j", "k", "Ljava/util/List;", "l", "m", "Landroidx/compose/foundation/text/modifiers/p;", "n", "Landroidx/compose/ui/graphics/o2;", "o", "Landroidx/compose/foundation/text/m6;", "p", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class v extends g1<b0> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f14976q = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.f f14977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final v4 f14978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final y.b f14979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final Function1<m4, Unit> f14980f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f14981g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f14982h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f14983i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f14984j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private final List<f.e<w0>> f14985k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private final Function1<List<o0.j>, Unit> f14986l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private final p f14987m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private final o2 f14988n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.m
    private final m6 f14989o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private final Function1<b0.a, Unit> f14990p;

    public /* synthetic */ v(androidx.compose.ui.text.f fVar, v4 v4Var, y.b bVar, Function1 function1, int i10, boolean z10, int i11, int i12, List list, Function1 function12, p pVar, o2 o2Var, m6 m6Var, Function1 function13, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, v4Var, bVar, function1, i10, z10, i11, i12, list, function12, pVar, o2Var, m6Var, function13);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public b0 a() {
        return new b0(this.f14977c, this.f14978d, this.f14979e, this.f14980f, this.f14981g, this.f14982h, this.f14983i, this.f14984j, this.f14985k, this.f14986l, this.f14987m, this.f14988n, this.f14989o, this.f14990p, null);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Intrinsics.g(this.f14988n, vVar.f14988n) && Intrinsics.g(this.f14977c, vVar.f14977c) && Intrinsics.g(this.f14978d, vVar.f14978d) && Intrinsics.g(this.f14985k, vVar.f14985k) && Intrinsics.g(this.f14979e, vVar.f14979e) && this.f14980f == vVar.f14980f && this.f14990p == vVar.f14990p && this.f14981g == vVar.f14981g && this.f14982h == vVar.f14982h && this.f14983i == vVar.f14983i && this.f14984j == vVar.f14984j && this.f14986l == vVar.f14986l && Intrinsics.g(this.f14987m, vVar.f14987m);
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l b0 b0Var) {
        b0Var.qc(b0Var.Gc(this.f14988n, this.f14978d), b0Var.Ic(this.f14977c), b0Var.Hc(this.f14978d, this.f14985k, this.f14984j, this.f14983i, this.f14982h, this.f14979e, this.f14981g, this.f14989o), b0Var.Fc(this.f14980f, this.f14986l, this.f14987m, this.f14990p));
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iHashCode = (this.f14979e.hashCode() + x6.a(this.f14978d, this.f14977c.hashCode() * 31, 31)) * 31;
        Function1<m4, Unit> function1 = this.f14980f;
        int iA = (((y2.a(this.f14982h, r1.a(this.f14981g, (iHashCode + (function1 != null ? function1.hashCode() : 0)) * 31, 31), 31) + this.f14983i) * 31) + this.f14984j) * 31;
        List<f.e<w0>> list = this.f14985k;
        int iHashCode2 = (iA + (list != null ? list.hashCode() : 0)) * 31;
        Function1<List<o0.j>, Unit> function12 = this.f14986l;
        int iHashCode3 = (iHashCode2 + (function12 != null ? function12.hashCode() : 0)) * 31;
        p pVar = this.f14987m;
        int iHashCode4 = (iHashCode3 + (pVar != null ? pVar.hashCode() : 0)) * 31;
        o2 o2Var = this.f14988n;
        int iHashCode5 = (iHashCode4 + (o2Var != null ? o2Var.hashCode() : 0)) * 31;
        Function1<b0.a, Unit> function13 = this.f14990p;
        return iHashCode5 + (function13 != null ? function13.hashCode() : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private v(androidx.compose.ui.text.f fVar, v4 v4Var, y.b bVar, Function1<? super m4, Unit> function1, int i10, boolean z10, int i11, int i12, List<f.e<w0>> list, Function1<? super List<o0.j>, Unit> function12, p pVar, o2 o2Var, m6 m6Var, Function1<? super b0.a, Unit> function13) {
        this.f14977c = fVar;
        this.f14978d = v4Var;
        this.f14979e = bVar;
        this.f14980f = function1;
        this.f14981g = i10;
        this.f14982h = z10;
        this.f14983i = i11;
        this.f14984j = i12;
        this.f14985k = list;
        this.f14986l = function12;
        this.f14987m = pVar;
        this.f14988n = o2Var;
        this.f14989o = m6Var;
        this.f14990p = function13;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public v(androidx.compose.ui.text.f fVar, v4 v4Var, y.b bVar, Function1 function1, int i10, boolean z10, int i11, int i12, List list, Function1 function12, p pVar, o2 o2Var, m6 m6Var, Function1 function13, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        int i14;
        Function1 function14 = (i13 & 8) != 0 ? null : function1;
        if ((i13 & 16) != 0) {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i14 = androidx.compose.ui.text.style.z.f37098c;
        } else {
            i14 = i10;
        }
        this(fVar, v4Var, bVar, function14, i14, (i13 & 32) != 0 ? true : z10, (i13 & 64) != 0 ? Integer.MAX_VALUE : i11, (i13 & 128) != 0 ? 1 : i12, (i13 & 256) != 0 ? null : list, (i13 & 512) != 0 ? null : function12, (i13 & 1024) != 0 ? null : pVar, (i13 & 2048) != 0 ? null : o2Var, (i13 & 4096) != 0 ? null : m6Var, (i13 & 8192) != 0 ? null : function13);
    }
}