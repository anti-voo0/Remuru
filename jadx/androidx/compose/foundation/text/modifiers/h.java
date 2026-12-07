package androidx.compose.foundation.text.modifiers;

import androidx.annotation.m1;
import androidx.compose.foundation.text.m6;
import androidx.compose.foundation.text.modifiers.d;
import androidx.compose.foundation.text.q6;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.y;
import androidx.compose.ui.text.l4;
import androidx.compose.ui.text.m4;
import androidx.compose.ui.text.v4;
import androidx.compose.ui.text.w0;
import androidx.compose.ui.text.w4;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MultiParagraphLayoutCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001:\u0001?Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010 \u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J'\u0010&\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b+\u0010,J%\u0010-\u001a\u00020\n*\u0004\u0018\u00010%2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0019H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0019H\u0002¢\u0006\u0004\b1\u00100J\u001d\u00102\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b2\u00103J\u001d\u00105\u001a\u00020\f2\u0006\u00104\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b5\u00106Je\u00107\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0014\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b9\u0010:J\u0015\u0010;\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b;\u0010:J\u000f\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b=\u0010>R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010DR\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010DR$\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR.\u0010\\\u001a\u0004\u0018\u00010U2\b\u0010V\u001a\u0004\u0018\u00010U8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bK\u0010Y\"\u0004\bZ\u0010[R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010V\u001a\u00020\u00048\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b]\u0010^\"\u0004\b_\u0010`R\u0018\u0010c\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010e\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010dR\u0018\u0010g\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010fR\u0016\u0010h\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010DR\u0016\u0010i\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010DR\u001c\u0010l\u001a\b\u0018\u00010jR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010kR(\u0010p\u001a\u00020m8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b9\u0010S\u0012\u0004\bW\u00100\u001a\u0004\bR\u0010n\"\u0004\bo\u0010\u001bR\u0018\u0010r\u001a\u00060jR\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010qR\u0011\u0010t\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\ba\u0010sR\u0013\u0010u\u001a\u0004\u0018\u00010%8F¢\u0006\u0006\u001a\u0004\b]\u0010s¨\u0006v"}, d2 = {"Landroidx/compose/foundation/text/modifiers/h;", "", "Landroidx/compose/ui/text/f;", "text", "Landroidx/compose/ui/text/v4;", "style", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Landroidx/compose/ui/text/style/z;", "overflow", "", "softWrap", "", "maxLines", "minLines", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/w0;", "placeholders", "Landroidx/compose/foundation/text/m6;", "autoSize", "<init>", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZIILjava/util/List;Landroidx/compose/foundation/text/m6;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/text/modifiers/b;", "op", "", "v", "(J)V", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/unit/x;", "layoutDirection", "C", "(JLandroidx/compose/ui/unit/x;)J", "finalConstraints", "Landroidx/compose/ui/text/g0;", "multiParagraph", "Landroidx/compose/ui/text/m4;", "A", "(Landroidx/compose/ui/unit/x;JLandroidx/compose/ui/text/g0;)Landroidx/compose/ui/text/m4;", "Landroidx/compose/ui/text/j0;", "y", "(Landroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/j0;", "o", "(JLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/g0;", "u", "(Landroidx/compose/ui/text/m4;JLandroidx/compose/ui/unit/x;)Z", "q", "()V", "r", "p", "(JLandroidx/compose/ui/unit/x;)Z", "width", "n", "(ILandroidx/compose/ui/unit/x;)I", "B", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZIILjava/util/List;Landroidx/compose/foundation/text/m6;)V", "s", "(Landroidx/compose/ui/unit/x;)I", "t", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/text/f;", "b", "Landroidx/compose/ui/text/font/y$b;", "c", "I", "d", "Z", "e", "f", "g", "Ljava/util/List;", "h", "Landroidx/compose/foundation/text/m6;", "Landroidx/compose/foundation/text/modifiers/d;", "i", "Landroidx/compose/foundation/text/modifiers/d;", "mMinLinesConstrainer", "Landroidx/compose/foundation/text/modifiers/a;", "j", "J", "lastDensity", "Landroidx/compose/ui/unit/e;", "value", "k", "Landroidx/compose/ui/unit/e;", "()Landroidx/compose/ui/unit/e;", "w", "(Landroidx/compose/ui/unit/e;)V", "density", "l", "Landroidx/compose/ui/text/v4;", "z", "(Landroidx/compose/ui/text/v4;)V", "m", "Landroidx/compose/ui/text/j0;", "paragraphIntrinsics", "Landroidx/compose/ui/unit/x;", "intrinsicsLayoutDirection", "Landroidx/compose/ui/text/m4;", "layoutCache", "cachedIntrinsicHeightInputWidth", "cachedIntrinsicHeight", "Landroidx/compose/foundation/text/modifiers/h$a;", "Landroidx/compose/foundation/text/modifiers/h$a;", "_textAutoSizeLayoutScope", "", "()J", "x", "historyFlag", "()Landroidx/compose/foundation/text/modifiers/h$a;", "fontSizeSearchScope", "()Landroidx/compose/ui/text/m4;", "textLayoutResult", "layoutOrNull", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nMultiParagraphLayoutCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraphLayoutCache.kt\nandroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,532:1\n1#2:533\n30#3:534\n80#4:535\n*S KotlinDebug\n*F\n+ 1 MultiParagraphLayoutCache.kt\nandroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache\n*L\n274#1:534\n274#1:535\n*E\n"})
public final class h {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f14860t = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.text.f f14861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private y.b f14862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f14864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private List<f.e<w0>> f14867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private m6 f14868h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private d f14869i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f14870j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.e f14871k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private v4 f14872l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.text.j0 f14873m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.x f14874n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.m
    private m4 f14875o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f14876p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f14877q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private a f14878r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f14879s;

    /* JADX INFO: compiled from: MultiParagraphLayoutCache.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\r\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR(\u0010\u0015\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/text/modifiers/h$a;", "Landroidx/compose/foundation/text/modifiers/d0;", "<init>", "(Landroidx/compose/foundation/text/modifiers/h;)V", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/text/f;", "text", "Landroidx/compose/ui/unit/a0;", "fontSize", "Landroidx/compose/ui/text/m4;", "R7", "(JLandroidx/compose/ui/text/f;J)Landroidx/compose/ui/text/m4;", "", "s8", "(J)F", "value", "a", "Landroidx/compose/ui/text/m4;", "i", "()Landroidx/compose/ui/text/m4;", "lastLayoutResult", "()F", "density", "s0", "fontScale", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class a implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private m4 f14880a;

        public a() {
        }

        @Override // androidx.compose.foundation.text.modifiers.d0
        @qd.l
        public m4 R7(long j10, @qd.l androidx.compose.ui.text.f fVar, long j11) {
            long jC;
            v4 v4Var = h.this.f14872l;
            long jB = androidx.compose.ui.unit.a0.p(j11) ? i.b(h.this.f14872l.x(), j11) : j11;
            if (!androidx.compose.ui.unit.a0.j(jB, h.this.f14872l.x())) {
                h hVar = h.this;
                hVar.z(v4.m(hVar.f14872l, 0L, jB, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777213, null));
            }
            if (h.this.f14866f > 1) {
                h hVar2 = h.this;
                androidx.compose.ui.unit.x xVar = hVar2.f14874n;
                Intrinsics.m(xVar);
                jC = hVar2.C(j10, xVar);
            } else {
                jC = j10;
            }
            h hVar3 = h.this;
            androidx.compose.ui.unit.x xVar2 = hVar3.f14874n;
            Intrinsics.m(xVar2);
            androidx.compose.ui.text.g0 g0VarO = hVar3.o(jC, xVar2);
            h hVar4 = h.this;
            androidx.compose.ui.unit.x xVar3 = hVar4.f14874n;
            Intrinsics.m(xVar3);
            m4 m4VarA = hVar4.A(xVar3, jC, g0VarO);
            this.f14880a = m4VarA;
            h.this.z(v4Var);
            return m4VarA;
        }

        @Override // androidx.compose.ui.unit.e
        public float a() {
            androidx.compose.ui.unit.e eVarH = h.this.h();
            Intrinsics.m(eVarH);
            return eVarH.a();
        }

        @qd.m
        public final m4 i() {
            return this.f14880a;
        }

        @Override // androidx.compose.ui.unit.o
        public float s0() {
            androidx.compose.ui.unit.e eVarH = h.this.h();
            Intrinsics.m(eVarH);
            return eVarH.s0();
        }

        @Override // androidx.compose.ui.unit.e
        public float s8(long j10) {
            if (!androidx.compose.ui.unit.a0.p(j10)) {
                return a() * H(j10);
            }
            if (androidx.compose.ui.unit.a0.p(h.this.f14872l.x())) {
                throw new IllegalStateException("InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is Em\nDeclare the composable's style.fontSize with Sp units instead.");
            }
            long jX = h.this.f14872l.x();
            androidx.compose.ui.unit.a0.f37194b.getClass();
            if (androidx.compose.ui.unit.a0.j(jX, androidx.compose.ui.unit.a0.f37196d)) {
                throw new IllegalStateException("InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is not set. Please specify a font size.");
            }
            return androidx.compose.ui.unit.a0.n(j10) * s8(h.this.f14872l.x());
        }
    }

    public /* synthetic */ h(androidx.compose.ui.text.f fVar, v4 v4Var, y.b bVar, int i10, boolean z10, int i11, int i12, List list, m6 m6Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, v4Var, bVar, i10, z10, i11, i12, list, m6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m4 A(androidx.compose.ui.unit.x xVar, long j10, androidx.compose.ui.text.g0 g0Var) {
        float fMin = Math.min(g0Var.m().e(), g0Var.L());
        androidx.compose.ui.text.f fVar = this.f14861a;
        v4 v4Var = this.f14872l;
        List list = this.f14867g;
        if (list == null) {
            list = EmptyList.f107855a;
        }
        int i10 = this.f14865e;
        boolean z10 = this.f14864d;
        int i11 = this.f14863c;
        androidx.compose.ui.unit.e eVar = this.f14871k;
        Intrinsics.m(eVar);
        return new m4(new l4(fVar, v4Var, list, i10, z10, i11, eVar, xVar, this.f14862b, j10, (DefaultConstructorMarker) null), g0Var, androidx.compose.ui.unit.d.f(j10, (((long) q6.a(fMin)) << 32) | (((long) q6.a(g0Var.k())) & 4294967295L)), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long C(long j10, androidx.compose.ui.unit.x xVar) {
        d.a aVar = d.f14836h;
        d dVar = this.f14869i;
        v4 v4Var = this.f14872l;
        androidx.compose.ui.unit.e eVar = this.f14871k;
        Intrinsics.m(eVar);
        d dVarA = aVar.a(dVar, xVar, v4Var, eVar, this.f14862b);
        this.f14869i = dVarA;
        return dVarA.c(j10, this.f14866f);
    }

    private final a i() {
        if (this.f14878r == null) {
            this.f14878r = new a();
        }
        a aVar = this.f14878r;
        Intrinsics.m(aVar);
        return aVar;
    }

    @m1
    public static /* synthetic */ void k() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.compose.ui.text.g0 o(long j10, androidx.compose.ui.unit.x xVar) {
        androidx.compose.ui.text.j0 j0VarY = y(xVar);
        return new androidx.compose.ui.text.g0(j0VarY, c.a(j10, this.f14864d, this.f14863c, j0VarY.e()), c.b(this.f14864d, this.f14863c, this.f14865e), this.f14863c, (DefaultConstructorMarker) null);
    }

    private final void q() {
        this.f14873m = null;
        this.f14875o = null;
        this.f14877q = -1;
        this.f14876p = -1;
        this.f14878r = null;
    }

    private final void r() {
        b.f14814b.getClass();
        v(b.d());
        this.f14873m = null;
        this.f14875o = null;
        this.f14877q = -1;
        this.f14876p = -1;
    }

    private final boolean u(m4 m4Var, long j10, androidx.compose.ui.unit.x xVar) {
        if (m4Var == null || m4Var.x().m().a() || xVar != m4Var.l().f()) {
            return true;
        }
        if (androidx.compose.ui.unit.c.g(j10, m4Var.l().c())) {
            return false;
        }
        return androidx.compose.ui.unit.c.p(j10) != androidx.compose.ui.unit.c.p(m4Var.l().c()) || androidx.compose.ui.unit.c.r(j10) != androidx.compose.ui.unit.c.r(m4Var.l().c()) || ((float) androidx.compose.ui.unit.c.o(j10)) < m4Var.x().k() || m4Var.x().i();
    }

    private final void v(long j10) {
        this.f14879s = j10 | (this.f14879s << 2);
    }

    private final androidx.compose.ui.text.j0 y(androidx.compose.ui.unit.x xVar) {
        androidx.compose.ui.text.j0 j0Var = this.f14873m;
        if (j0Var == null || xVar != this.f14874n || j0Var.a()) {
            this.f14874n = xVar;
            androidx.compose.ui.text.f fVar = this.f14861a;
            v4 v4VarD = w4.d(this.f14872l, xVar);
            androidx.compose.ui.unit.e eVar = this.f14871k;
            Intrinsics.m(eVar);
            y.b bVar = this.f14862b;
            List list = this.f14867g;
            if (list == null) {
                list = EmptyList.f107855a;
            }
            j0Var = new androidx.compose.ui.text.j0(fVar, v4VarD, (List<f.e<w0>>) list, eVar, bVar);
        }
        this.f14873m = j0Var;
        return j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(v4 v4Var) {
        boolean zA0 = v4Var.a0(this.f14872l);
        this.f14872l = v4Var;
        if (zA0) {
            return;
        }
        r();
    }

    public final void B(@qd.l androidx.compose.ui.text.f fVar, @qd.l v4 v4Var, @qd.l y.b bVar, int i10, boolean z10, int i11, int i12, @qd.m List<f.e<w0>> list, @qd.m m6 m6Var) {
        this.f14861a = fVar;
        z(v4Var);
        this.f14862b = bVar;
        this.f14863c = i10;
        this.f14864d = z10;
        this.f14865e = i11;
        this.f14866f = i12;
        this.f14867g = list;
        this.f14868h = m6Var;
        b.f14814b.getClass();
        v(b.c());
        q();
    }

    @qd.m
    public final androidx.compose.ui.unit.e h() {
        return this.f14871k;
    }

    public final long j() {
        return this.f14879s;
    }

    @qd.m
    public final m4 l() {
        return this.f14875o;
    }

    @qd.l
    public final m4 m() {
        m4 m4Var = this.f14875o;
        if (m4Var != null) {
            return m4Var;
        }
        throw new IllegalStateException("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: " + this);
    }

    public final int n(int i10, @qd.l androidx.compose.ui.unit.x xVar) {
        int i11 = this.f14876p;
        int i12 = this.f14877q;
        if (i10 == i11 && i11 != -1) {
            return i12;
        }
        long jA = androidx.compose.ui.unit.d.a(0, i10, 0, Integer.MAX_VALUE);
        if (this.f14866f > 1) {
            jA = C(jA, xVar);
        }
        int iA = q6.a(o(jA, xVar).k());
        int iQ = androidx.compose.ui.unit.c.q(jA);
        if (iA < iQ) {
            iA = iQ;
        }
        this.f14876p = i10;
        this.f14877q = iA;
        return iA;
    }

    public final boolean p(long j10, @qd.l androidx.compose.ui.unit.x xVar) {
        b.f14814b.getClass();
        v(b.a());
        long jC = this.f14866f > 1 ? C(j10, xVar) : j10;
        if (!u(this.f14875o, jC, xVar)) {
            m4 m4Var = this.f14875o;
            Intrinsics.m(m4Var);
            if (androidx.compose.ui.unit.c.g(jC, m4Var.l().c())) {
                return false;
            }
            m4 m4Var2 = this.f14875o;
            Intrinsics.m(m4Var2);
            this.f14875o = A(xVar, jC, m4Var2.x());
            return true;
        }
        if (this.f14868h != null) {
            this.f14874n = xVar;
            long jX = this.f14872l.x();
            m6 m6Var = this.f14868h;
            Intrinsics.m(m6Var);
            long jA = m6Var.a(i(), j10, this.f14861a);
            if (androidx.compose.ui.unit.a0.p(jA)) {
                jA = i.b(jX, jA);
            }
            long j11 = jA;
            m4 m4VarI = i().i();
            if (m4VarI != null && androidx.compose.ui.unit.a0.j(j11, m4VarI.l().m().x()) && m4VarI.l().h() == this.f14863c) {
                this.f14875o = m4VarI;
                return true;
            }
            z(v4.m(this.f14872l, 0L, j11, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777213, null));
        }
        this.f14875o = A(xVar, jC, o(jC, xVar));
        return true;
    }

    public final int s(@qd.l androidx.compose.ui.unit.x xVar) {
        return q6.a(y(xVar).e());
    }

    public final int t(@qd.l androidx.compose.ui.unit.x xVar) {
        return q6.a(y(xVar).b());
    }

    @qd.l
    public String toString() {
        l4 l4VarL;
        StringBuilder sb2 = new StringBuilder("MultiParagraphLayoutCache(textLayoutResult=");
        Object objA = "null";
        sb2.append(this.f14875o != null ? "<TextLayoutResult>" : "null");
        sb2.append(", lastDensity=");
        sb2.append((Object) androidx.compose.foundation.text.modifiers.a.k(this.f14870j));
        sb2.append(", history=");
        sb2.append(this.f14879s);
        sb2.append(", constraints=");
        m4 m4Var = this.f14875o;
        if (m4Var != null && (l4VarL = m4Var.l()) != null) {
            objA = androidx.compose.ui.unit.c.a(l4VarL.c());
        }
        return g.a(sb2, objA, ')');
    }

    public final void w(@qd.m androidx.compose.ui.unit.e eVar) {
        long jA;
        androidx.compose.ui.unit.e eVar2 = this.f14871k;
        if (eVar != null) {
            jA = androidx.compose.foundation.text.modifiers.a.e(eVar);
        } else {
            androidx.compose.foundation.text.modifiers.a.f14810b.getClass();
            jA = androidx.compose.foundation.text.modifiers.a.a();
        }
        if (eVar2 == null) {
            this.f14871k = eVar;
            this.f14870j = jA;
        } else if (eVar == null || !androidx.compose.foundation.text.modifiers.a.g(this.f14870j, jA)) {
            this.f14871k = eVar;
            this.f14870j = jA;
            b.f14814b.getClass();
            v(b.b());
            q();
        }
    }

    public final void x(long j10) {
        this.f14879s = j10;
    }

    private h(androidx.compose.ui.text.f fVar, v4 v4Var, y.b bVar, int i10, boolean z10, int i11, int i12, List<f.e<w0>> list, m6 m6Var) {
        this.f14861a = fVar;
        this.f14862b = bVar;
        this.f14863c = i10;
        this.f14864d = z10;
        this.f14865e = i11;
        this.f14866f = i12;
        this.f14867g = list;
        this.f14868h = m6Var;
        androidx.compose.foundation.text.modifiers.a.f14810b.getClass();
        this.f14870j = androidx.compose.foundation.text.modifiers.a.a();
        this.f14872l = v4Var;
        this.f14876p = -1;
        this.f14877q = -1;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public h(androidx.compose.ui.text.f r13, androidx.compose.ui.text.v4 r14, androidx.compose.ui.text.font.y.b r15, int r16, boolean r17, int r18, int r19, java.util.List r20, androidx.compose.foundation.text.m6 r21, int r22, kotlin.jvm.internal.DefaultConstructorMarker r23) {
        /*
            r12 = this;
            r0 = r22
            r1 = r0 & 8
            if (r1 == 0) goto L11
            androidx.compose.ui.text.style.z$a r1 = androidx.compose.ui.text.style.z.f37097b
            r1.getClass()
            int r1 = androidx.compose.ui.text.style.z.a()
            r6 = r1
            goto L13
        L11:
            r6 = r16
        L13:
            r1 = r0 & 16
            r2 = 1
            if (r1 == 0) goto L1a
            r7 = r2
            goto L1c
        L1a:
            r7 = r17
        L1c:
            r1 = r0 & 32
            if (r1 == 0) goto L25
            r1 = 2147483647(0x7fffffff, float:NaN)
            r8 = r1
            goto L27
        L25:
            r8 = r18
        L27:
            r1 = r0 & 64
            if (r1 == 0) goto L2d
            r9 = r2
            goto L2f
        L2d:
            r9 = r19
        L2f:
            r1 = r0 & 128(0x80, float:1.8E-43)
            r2 = 0
            if (r1 == 0) goto L36
            r10 = r2
            goto L38
        L36:
            r10 = r20
        L38:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L42
            r11 = r2
            r3 = r13
            r4 = r14
            r5 = r15
            r2 = r12
            goto L48
        L42:
            r11 = r21
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
        L48:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.h.<init>(androidx.compose.ui.text.f, androidx.compose.ui.text.v4, androidx.compose.ui.text.font.y$b, int, boolean, int, int, java.util.List, androidx.compose.foundation.text.m6, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}