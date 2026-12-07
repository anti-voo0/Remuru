package androidx.compose.ui.text;

import androidx.compose.runtime.a9;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.y;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TextMeasurer.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001#B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0087\u0001\u0010 \u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\b2\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u0012H\u0007¢\u0006\u0004\b \u0010!Jq\u0010#\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\"2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u0012H\u0007¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u0004\u0018\u00010+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u00060"}, d2 = {"Landroidx/compose/ui/text/o4;", "", "Landroidx/compose/ui/text/font/y$b;", "defaultFontFamilyResolver", "Landroidx/compose/ui/unit/e;", "defaultDensity", "Landroidx/compose/ui/unit/x;", "defaultLayoutDirection", "", "cacheSize", "<init>", "(Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;I)V", "Landroidx/compose/ui/text/f;", "text", "Landroidx/compose/ui/text/v4;", "style", "Landroidx/compose/ui/text/style/z;", "overflow", "", "softWrap", "maxLines", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/w0;", "placeholders", "Landroidx/compose/ui/unit/c;", "constraints", "layoutDirection", "density", "fontFamilyResolver", "skipCache", "Landroidx/compose/ui/text/m4;", "c", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;IZILjava/util/List;JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Z)Landroidx/compose/ui/text/m4;", "", "a", "(Ljava/lang/String;Landroidx/compose/ui/text/v4;IZIJLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Z)Landroidx/compose/ui/text/m4;", "Landroidx/compose/ui/text/font/y$b;", "b", "Landroidx/compose/ui/unit/e;", "Landroidx/compose/ui/unit/x;", "d", "I", "Landroidx/compose/ui/text/k4;", "e", "Landroidx/compose/ui/text/k4;", "textLayoutCache", "f", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextMeasurer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextMeasurer.kt\nandroidx/compose/ui/text/TextMeasurer\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,455:1\n30#2:456\n80#3:457\n*S KotlinDebug\n*F\n+ 1 TextMeasurer.kt\nandroidx/compose/ui/text/TextMeasurer\n*L\n178#1:456\n178#1:457\n*E\n"})
public final class o4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final a f36877f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f36878g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final y.b f36879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.e f36880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.x f36881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f36882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final k4 f36883e;

    /* JADX INFO: compiled from: TextMeasurer.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/text/o4$a;", "", "<init>", "()V", "Landroidx/compose/ui/text/l4;", "textLayoutInput", "Landroidx/compose/ui/text/m4;", "b", "(Landroidx/compose/ui/text/l4;)Landroidx/compose/ui/text/m4;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextMeasurer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextMeasurer.kt\nandroidx/compose/ui/text/TextMeasurer$Companion\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,455:1\n30#2:456\n80#3:457\n*S KotlinDebug\n*F\n+ 1 TextMeasurer.kt\nandroidx/compose/ui/text/TextMeasurer$Companion\n*L\n343#1:456\n343#1:457\n*E\n"})
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final m4 b(l4 l4Var) {
            j0 j0Var = new j0(l4Var.n(), w4.d(l4Var.m(), l4Var.f()), l4Var.i(), l4Var.d(), l4Var.e());
            int iR = androidx.compose.ui.unit.c.r(l4Var.c());
            int iP = ((l4Var.l() || q4.b(l4Var.h())) && androidx.compose.ui.unit.c.j(l4Var.c())) ? androidx.compose.ui.unit.c.p(l4Var.c()) : Integer.MAX_VALUE;
            int iG = (l4Var.l() || !q4.b(l4Var.h())) ? l4Var.g() : 1;
            if (iR != iP) {
                iP = RangesKt.I(t0.o(j0Var.e()), iR, iP);
            }
            return new m4(l4Var, new g0(j0Var, androidx.compose.ui.unit.c.f37204b.b(0, iP, 0, androidx.compose.ui.unit.c.o(l4Var.c())), iG, l4Var.h(), (DefaultConstructorMarker) null), androidx.compose.ui.unit.d.f(l4Var.c(), (((long) ((int) Math.ceil(r5.L()))) << 32) | (((long) ((int) Math.ceil(r5.k()))) & 4294967295L)), null);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public o4(@qd.l y.b bVar, @qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar, int i10) {
        this.f36879a = bVar;
        this.f36880b = eVar;
        this.f36881c = xVar;
        this.f36882d = i10;
        this.f36883e = i10 > 0 ? new k4(i10) : null;
    }

    public static m4 b(o4 o4Var, String str, v4 v4Var, int i10, boolean z10, int i11, long j10, androidx.compose.ui.unit.x xVar, androidx.compose.ui.unit.e eVar, y.b bVar, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            v4.f37127d.getClass();
            v4Var = v4.f37129f;
        }
        v4 v4Var2 = v4Var;
        if ((i12 & 4) != 0) {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i10 = androidx.compose.ui.text.style.z.f37098c;
        }
        return o4Var.a(str, v4Var2, i10, (i12 & 8) != 0 ? true : z10, (i12 & 16) != 0 ? Integer.MAX_VALUE : i11, (i12 & 32) != 0 ? androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null) : j10, (i12 & 64) != 0 ? o4Var.f36881c : xVar, (i12 & 128) != 0 ? o4Var.f36880b : eVar, (i12 & 256) != 0 ? o4Var.f36879a : bVar, (i12 & 512) != 0 ? false : z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static m4 d(o4 o4Var, f fVar, v4 v4Var, int i10, boolean z10, int i11, List list, long j10, androidx.compose.ui.unit.x xVar, androidx.compose.ui.unit.e eVar, y.b bVar, boolean z11, int i12, Object obj) {
        int i13;
        if ((i12 & 2) != 0) {
            v4.f37127d.getClass();
            v4Var = v4.f37129f;
        }
        v4 v4Var2 = v4Var;
        if ((i12 & 4) != 0) {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i13 = androidx.compose.ui.text.style.z.f37098c;
        } else {
            i13 = i10;
        }
        return o4Var.c(fVar, v4Var2, i13, (i12 & 8) != 0 ? true : z10, (i12 & 16) != 0 ? Integer.MAX_VALUE : i11, (i12 & 32) != 0 ? EmptyList.f107855a : list, (i12 & 64) != 0 ? androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null) : j10, (i12 & 128) != 0 ? o4Var.f36881c : xVar, (i12 & 256) != 0 ? o4Var.f36880b : eVar, (i12 & 512) != 0 ? o4Var.f36879a : bVar, (i12 & 1024) != 0 ? false : z11);
    }

    @a9
    @qd.l
    public final m4 a(@qd.l String str, @qd.l v4 v4Var, int i10, boolean z10, int i11, long j10, @qd.l androidx.compose.ui.unit.x xVar, @qd.l androidx.compose.ui.unit.e eVar, @qd.l y.b bVar, boolean z11) {
        return d(this, new f(str, null, 2, null), v4Var, i10, z10, i11, null, j10, xVar, eVar, bVar, z11, 32, null);
    }

    @a9
    @qd.l
    public final m4 c(@qd.l f fVar, @qd.l v4 v4Var, int i10, boolean z10, int i11, @qd.l List<f.e<w0>> list, long j10, @qd.l androidx.compose.ui.unit.x xVar, @qd.l androidx.compose.ui.unit.e eVar, @qd.l y.b bVar, boolean z11) {
        k4 k4Var;
        l4 l4Var = new l4(fVar, v4Var, list, i11, z10, i10, eVar, xVar, bVar, j10, (DefaultConstructorMarker) null);
        m4 m4VarA = (z11 || (k4Var = this.f36883e) == null) ? null : k4Var.a(l4Var);
        if (m4VarA != null) {
            return m4VarA.a(l4Var, androidx.compose.ui.unit.d.f(j10, (((long) t0.o(m4VarA.x().L())) << 32) | (((long) t0.o(m4VarA.x().k())) & 4294967295L)));
        }
        m4 m4VarB = f36877f.b(l4Var);
        k4 k4Var2 = this.f36883e;
        if (k4Var2 != null) {
            k4Var2.b(l4Var, m4VarB);
        }
        return m4VarB;
    }

    public /* synthetic */ o4(y.b bVar, androidx.compose.ui.unit.e eVar, androidx.compose.ui.unit.x xVar, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, eVar, xVar, (i11 & 8) != 0 ? 8 : i10);
    }
}