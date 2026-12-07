package androidx.compose.foundation.text.modifiers;

import androidx.annotation.m1;
import androidx.compose.foundation.text.modifiers.d;
import androidx.compose.foundation.text.q6;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.text.font.y;
import androidx.compose.ui.text.l4;
import androidx.compose.ui.text.m4;
import androidx.compose.ui.text.r0;
import androidx.compose.ui.text.v4;
import androidx.compose.ui.text.w4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ParagraphLayoutCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0013H\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b#\u0010 J\u001d\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b%\u0010&JE\u0010'\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020)2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b1\u00100J\u000f\u00102\u001a\u00020\u0002H\u0016¢\u0006\u0004\b2\u00103R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010;R\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010;R\u0016\u0010B\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010AR.\u0010I\u001a\u0004\u0018\u00010C2\b\u0010D\u001a\u0004\u0018\u00010C8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010E\u001a\u0004\b4\u0010F\"\u0004\bG\u0010HR$\u0010N\u001a\u0004\u0018\u00010)8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010J\u001a\u0004\b?\u0010K\"\u0004\bL\u0010MR\"\u0010R\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010=\u001a\u0004\b6\u0010O\"\u0004\bP\u0010QR\"\u0010V\u001a\u00020S8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b1\u0010A\u001a\u0004\b<\u0010T\"\u0004\bU\u0010\u0015R\u0018\u0010Y\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010XR\u0018\u0010[\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010ZR\u0018\u0010]\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\\R\u0016\u0010^\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010AR\u0016\u0010_\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010;R\u0016\u0010a\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010;R(\u0010c\u001a\u00020b8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010A\u0012\u0004\b:\u0010\"\u001a\u0004\b8\u0010T\"\u0004\b`\u0010\u0015R\u0014\u0010e\u001a\u00020\u00138@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010d¨\u0006f"}, d2 = {"Landroidx/compose/foundation/text/modifiers/j;", "", "", "text", "Landroidx/compose/ui/text/v4;", "style", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Landroidx/compose/ui/text/style/z;", "overflow", "", "softWrap", "", "maxLines", "minLines", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/text/modifiers/b;", "op", "", "o", "(J)V", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/unit/x;", "layoutDirection", "x", "(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/text/v4;)J", "Landroidx/compose/ui/text/r0;", "s", "(Landroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/r0;", "n", "(JLandroidx/compose/ui/unit/x;)Z", "k", "()V", "j", "width", "h", "(ILandroidx/compose/ui/unit/x;)I", "w", "(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZII)V", "Landroidx/compose/ui/text/o0;", "i", "(JLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/o0;", "Landroidx/compose/ui/text/m4;", "v", "(Landroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/m4;", "m", "(Landroidx/compose/ui/unit/x;)I", "l", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "Landroidx/compose/ui/text/v4;", "c", "Landroidx/compose/ui/text/font/y$b;", "d", "I", "e", "Z", "f", "g", "Landroidx/compose/foundation/text/modifiers/a;", "J", "lastDensity", "Landroidx/compose/ui/unit/e;", "value", "Landroidx/compose/ui/unit/e;", "()Landroidx/compose/ui/unit/e;", "p", "(Landroidx/compose/ui/unit/e;)V", "density", "Landroidx/compose/ui/text/o0;", "()Landroidx/compose/ui/text/o0;", "u", "(Landroidx/compose/ui/text/o0;)V", "paragraph", "()Z", "q", "(Z)V", "didOverflow", "Landroidx/compose/ui/unit/v;", "()J", "t", "layoutSize", "Landroidx/compose/foundation/text/modifiers/d;", "Landroidx/compose/foundation/text/modifiers/d;", "mMinLinesConstrainer", "Landroidx/compose/ui/text/r0;", "paragraphIntrinsics", "Landroidx/compose/ui/unit/x;", "intrinsicsLayoutDirection", "prevConstraints", "cachedIntrinsicHeightInputWidth", "r", "cachedIntrinsicHeight", "", "historyFlag", "()Lkotlin/Unit;", "observeFontChanges", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nParagraphLayoutCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParagraphLayoutCache.kt\nandroidx/compose/foundation/text/modifiers/ParagraphLayoutCache\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 Constraints.kt\nandroidx/compose/ui/unit/Constraints\n*L\n1#1,429:1\n30#2:430\n30#2:433\n30#2:439\n30#2:445\n80#3:431\n80#3:434\n85#3:436\n90#3:438\n80#3:440\n85#3:442\n90#3:444\n80#3:446\n1#4:432\n54#5:435\n59#5:437\n54#5:441\n59#5:443\n202#6:447\n*S KotlinDebug\n*F\n+ 1 ParagraphLayoutCache.kt\nandroidx/compose/foundation/text/modifiers/ParagraphLayoutCache\n*L\n99#1:430\n173#1:433\n190#1:439\n355#1:445\n99#1:431\n173#1:434\n178#1:436\n179#1:438\n190#1:440\n195#1:442\n195#1:444\n355#1:446\n178#1:435\n179#1:437\n195#1:441\n195#1:443\n373#1:447\n*E\n"})
public final class j {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f14885t = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private String f14886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private v4 f14887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private y.b f14888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f14890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f14892g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f14893h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.e f14894i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.text.o0 f14895j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f14896k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f14897l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private d f14898m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private r0 f14899n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.x f14900o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f14901p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f14902q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f14903r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f14904s;

    public /* synthetic */ j(String str, v4 v4Var, y.b bVar, int i10, boolean z10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, v4Var, bVar, i10, z10, i11, i12);
    }

    @m1
    public static /* synthetic */ void d() {
    }

    private final void k() {
        this.f14895j = null;
        this.f14899n = null;
        this.f14900o = null;
        this.f14902q = -1;
        this.f14903r = -1;
        this.f14901p = androidx.compose.ui.unit.c.f37204b.c(0, 0);
        long j10 = 0;
        this.f14897l = (j10 & 4294967295L) | (j10 << 32);
        this.f14896k = false;
    }

    private final boolean n(long j10, androidx.compose.ui.unit.x xVar) {
        r0 r0Var;
        androidx.compose.ui.text.o0 o0Var = this.f14895j;
        if (o0Var == null || (r0Var = this.f14899n) == null || r0Var.a() || xVar != this.f14900o) {
            return true;
        }
        if (androidx.compose.ui.unit.c.g(j10, this.f14901p)) {
            return false;
        }
        return androidx.compose.ui.unit.c.p(j10) != androidx.compose.ui.unit.c.p(this.f14901p) || androidx.compose.ui.unit.c.r(j10) != androidx.compose.ui.unit.c.r(this.f14901p) || ((float) androidx.compose.ui.unit.c.o(j10)) < o0Var.getHeight() || o0Var.z();
    }

    private final void o(long j10) {
        this.f14904s = j10 | (this.f14904s << 2);
    }

    private final r0 s(androidx.compose.ui.unit.x xVar) {
        r0 hVar = this.f14899n;
        if (hVar == null || xVar != this.f14900o || hVar.a()) {
            this.f14900o = xVar;
            String str = this.f14886a;
            v4 v4VarD = w4.d(this.f14887b, xVar);
            EmptyList emptyList = EmptyList.f107855a;
            androidx.compose.ui.unit.e eVar = this.f14894i;
            Intrinsics.m(eVar);
            hVar = new androidx.compose.ui.text.platform.h(str, v4VarD, emptyList, emptyList, this.f14888c, eVar);
        }
        this.f14899n = hVar;
        return hVar;
    }

    private final long x(long j10, androidx.compose.ui.unit.x xVar, v4 v4Var) {
        d.a aVar = d.f14836h;
        d dVar = this.f14898m;
        androidx.compose.ui.unit.e eVar = this.f14894i;
        Intrinsics.m(eVar);
        d dVarA = aVar.a(dVar, xVar, v4Var, eVar, this.f14888c);
        this.f14898m = dVarA;
        return dVarA.c(j10, this.f14892g);
    }

    static /* synthetic */ long y(j jVar, long j10, androidx.compose.ui.unit.x xVar, v4 v4Var, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            v4Var = jVar.f14887b;
        }
        return jVar.x(j10, xVar, v4Var);
    }

    @qd.m
    public final androidx.compose.ui.unit.e a() {
        return this.f14894i;
    }

    public final boolean b() {
        return this.f14896k;
    }

    public final long c() {
        return this.f14904s;
    }

    public final long e() {
        return this.f14897l;
    }

    @qd.l
    public final Unit f() {
        r0 r0Var = this.f14899n;
        if (r0Var != null) {
            r0Var.a();
        }
        return Unit.f107790a;
    }

    @qd.m
    public final androidx.compose.ui.text.o0 g() {
        return this.f14895j;
    }

    public final int h(int i10, @qd.l androidx.compose.ui.unit.x xVar) {
        j jVar;
        androidx.compose.ui.unit.x xVar2;
        int i11 = this.f14902q;
        int i12 = this.f14903r;
        if (i10 == i11 && i11 != -1) {
            return i12;
        }
        long jA = androidx.compose.ui.unit.d.a(0, i10, 0, Integer.MAX_VALUE);
        if (this.f14892g > 1) {
            jVar = this;
            xVar2 = xVar;
            jA = y(jVar, jA, xVar2, null, 4, null);
        } else {
            jVar = this;
            xVar2 = xVar;
        }
        int iA = q6.a(((androidx.compose.ui.text.c) i(jA, xVar2)).getHeight());
        int iQ = androidx.compose.ui.unit.c.q(jA);
        if (iA < iQ) {
            iA = iQ;
        }
        jVar.f14902q = i10;
        jVar.f14903r = iA;
        return iA;
    }

    @qd.l
    public final androidx.compose.ui.text.o0 i(long j10, @qd.l androidx.compose.ui.unit.x xVar) {
        r0 r0VarS = s(xVar);
        return androidx.compose.ui.text.platform.j.b(r0VarS, c.b(this.f14890e, this.f14889d, this.f14891f), this.f14889d, c.a(j10, this.f14890e, this.f14889d, r0VarS.e()));
    }

    public final boolean j(long j10, @qd.l androidx.compose.ui.unit.x xVar) {
        j jVar;
        androidx.compose.ui.unit.x xVar2;
        b.f14814b.getClass();
        o(b.a());
        boolean z10 = true;
        if (this.f14892g > 1) {
            jVar = this;
            xVar2 = xVar;
            j10 = y(jVar, j10, xVar2, null, 4, null);
        } else {
            jVar = this;
            xVar2 = xVar;
        }
        boolean z11 = false;
        if (!n(j10, xVar2)) {
            if (!androidx.compose.ui.unit.c.g(j10, jVar.f14901p)) {
                androidx.compose.ui.text.o0 o0Var = jVar.f14895j;
                Intrinsics.m(o0Var);
                jVar.f14897l = androidx.compose.ui.unit.d.f(j10, (((long) q6.a(Math.min(o0Var.e(), o0Var.getWidth()))) << 32) | (((long) q6.a(o0Var.getHeight())) & 4294967295L));
                int i10 = jVar.f14889d;
                androidx.compose.ui.text.style.z.f37097b.getClass();
                if (i10 == androidx.compose.ui.text.style.z.f37100e || (((int) (r7 >> 32)) >= o0Var.getWidth() && ((int) (4294967295L & r7)) >= o0Var.getHeight())) {
                    z10 = false;
                }
                jVar.f14896k = z10;
                jVar.f14901p = j10;
            }
            return false;
        }
        androidx.compose.ui.text.o0 o0VarI = i(j10, xVar2);
        jVar.f14901p = j10;
        androidx.compose.ui.text.c cVar = (androidx.compose.ui.text.c) o0VarI;
        jVar.f14897l = androidx.compose.ui.unit.d.f(j10, (((long) q6.a(cVar.getHeight())) & 4294967295L) | (((long) q6.a(cVar.getWidth())) << 32));
        int i11 = jVar.f14889d;
        androidx.compose.ui.text.style.z.f37097b.getClass();
        if (i11 != androidx.compose.ui.text.style.z.f37100e && (((int) (r13 >> 32)) < cVar.getWidth() || ((int) (r13 & 4294967295L)) < cVar.getHeight())) {
            z11 = true;
        }
        jVar.f14896k = z11;
        jVar.f14895j = o0VarI;
        return true;
    }

    public final int l(@qd.l androidx.compose.ui.unit.x xVar) {
        return q6.a(s(xVar).e());
    }

    public final int m(@qd.l androidx.compose.ui.unit.x xVar) {
        return q6.a(s(xVar).b());
    }

    public final void p(@qd.m androidx.compose.ui.unit.e eVar) {
        long jA;
        androidx.compose.ui.unit.e eVar2 = this.f14894i;
        if (eVar != null) {
            jA = a.e(eVar);
        } else {
            a.f14810b.getClass();
            jA = a.a();
        }
        if (eVar2 == null) {
            this.f14894i = eVar;
            this.f14893h = jA;
        } else if (eVar == null || !a.g(this.f14893h, jA)) {
            this.f14894i = eVar;
            this.f14893h = jA;
            b.f14814b.getClass();
            o(b.b());
            k();
        }
    }

    public final void q(boolean z10) {
        this.f14896k = z10;
    }

    public final void r(long j10) {
        this.f14904s = j10;
    }

    public final void t(long j10) {
        this.f14897l = j10;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb2.append(this.f14895j != null ? "<paragraph>" : "null");
        sb2.append(", lastDensity=");
        sb2.append((Object) a.k(this.f14893h));
        sb2.append(", history=");
        return android.support.v4.media.session.b.a(sb2, this.f14904s, ", constraints=$)");
    }

    public final void u(@qd.m androidx.compose.ui.text.o0 o0Var) {
        this.f14895j = o0Var;
    }

    @qd.m
    public final m4 v(@qd.l v4 v4Var) {
        androidx.compose.ui.unit.e eVar;
        androidx.compose.ui.unit.x xVar = this.f14900o;
        if (xVar == null || (eVar = this.f14894i) == null) {
            return null;
        }
        androidx.compose.ui.text.f fVar = new androidx.compose.ui.text.f(this.f14886a, null, 2, null);
        if (this.f14895j == null || this.f14899n == null) {
            return null;
        }
        long j10 = this.f14901p & androidx.compose.ui.unit.d.f37226o;
        EmptyList emptyList = EmptyList.f107855a;
        int i10 = this.f14891f;
        boolean z10 = this.f14890e;
        int i11 = this.f14889d;
        y.b bVar = this.f14888c;
        return new m4(new l4(fVar, v4Var, emptyList, i10, z10, i11, eVar, xVar, bVar, j10, (DefaultConstructorMarker) null), new androidx.compose.ui.text.g0(new androidx.compose.ui.text.j0(fVar, v4Var, emptyList, eVar, bVar), j10, this.f14891f, this.f14889d, (DefaultConstructorMarker) null), this.f14897l, null);
    }

    public final void w(@qd.l String str, @qd.l v4 v4Var, @qd.l y.b bVar, int i10, boolean z10, int i11, int i12) {
        this.f14886a = str;
        this.f14887b = v4Var;
        this.f14888c = bVar;
        this.f14889d = i10;
        this.f14890e = z10;
        this.f14891f = i11;
        this.f14892g = i12;
        b.f14814b.getClass();
        o(b.c());
        k();
    }

    private j(String str, v4 v4Var, y.b bVar, int i10, boolean z10, int i11, int i12) {
        this.f14886a = str;
        this.f14887b = v4Var;
        this.f14888c = bVar;
        this.f14889d = i10;
        this.f14890e = z10;
        this.f14891f = i11;
        this.f14892g = i12;
        a.f14810b.getClass();
        this.f14893h = a.a();
        long j10 = 0;
        this.f14897l = (j10 & 4294967295L) | (j10 << 32);
        this.f14901p = androidx.compose.ui.unit.c.f37204b.c(0, 0);
        this.f14902q = -1;
        this.f14903r = -1;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public j(java.lang.String r9, androidx.compose.ui.text.v4 r10, androidx.compose.ui.text.font.y.b r11, int r12, boolean r13, int r14, int r15, int r16, kotlin.jvm.internal.DefaultConstructorMarker r17) {
        /*
            r8 = this;
            r0 = r16 & 8
            if (r0 == 0) goto Ld
            androidx.compose.ui.text.style.z$a r12 = androidx.compose.ui.text.style.z.f37097b
            r12.getClass()
            int r12 = androidx.compose.ui.text.style.z.a()
        Ld:
            r4 = r12
            r12 = r16 & 16
            r0 = 1
            if (r12 == 0) goto L15
            r5 = r0
            goto L16
        L15:
            r5 = r13
        L16:
            r12 = r16 & 32
            if (r12 == 0) goto L1d
            r14 = 2147483647(0x7fffffff, float:NaN)
        L1d:
            r6 = r14
            r12 = r16 & 64
            if (r12 == 0) goto L28
            r7 = r0
            r1 = r9
            r2 = r10
            r3 = r11
            r0 = r8
            goto L2d
        L28:
            r7 = r15
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
        L2d:
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.j.<init>(java.lang.String, androidx.compose.ui.text.v4, androidx.compose.ui.text.font.y$b, int, boolean, int, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}