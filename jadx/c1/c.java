package c1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.drawscope.i;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.unit.x;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: BulletSpan.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0001\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016Jw\u0010'\u001a\u00020&2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00142\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010,R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010,R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00106\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00108\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00105¨\u00069"}, d2 = {"Lc1/c;", "Landroid/text/style/LeadingMarginSpan;", "Landroidx/compose/ui/graphics/j5;", "shape", "", "bulletWidthPx", "bulletHeightPx", "gapWidthPx", "Landroidx/compose/ui/graphics/x1;", "brush", "alpha", "Landroidx/compose/ui/graphics/drawscope/i;", "drawStyle", "Landroidx/compose/ui/unit/e;", "density", "textIndentPx", "<init>", "(Landroidx/compose/ui/graphics/j5;FFFLandroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/unit/e;F)V", "", "first", "", "getLeadingMargin", "(Z)I", "Landroid/graphics/Canvas;", "c", "Landroid/graphics/Paint;", "p", "x", "dir", "top", "baseline", "bottom", "", "text", "start", "end", "Landroid/text/Layout;", "layout", "", "drawLeadingMargin", "(Landroid/graphics/Canvas;Landroid/graphics/Paint;IIIIILjava/lang/CharSequence;IIZLandroid/text/Layout;)V", "a", "Landroidx/compose/ui/graphics/j5;", "b", "F", "d", "Landroidx/compose/ui/graphics/x1;", "e", "f", "Landroidx/compose/ui/graphics/drawscope/i;", "g", "Landroidx/compose/ui/unit/e;", "h", "I", "minimumRequiredIndent", "i", "diff", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nBulletSpan.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BulletSpan.android.kt\nandroidx/compose/ui/text/platform/style/CustomBulletSpan\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,206:1\n33#2:207\n53#3,3:208\n*S KotlinDebug\n*F\n+ 1 BulletSpan.android.kt\nandroidx/compose/ui/text/platform/style/CustomBulletSpan\n*L\n90#1:207\n90#1:208,3\n*E\n"})
public final class c implements LeadingMarginSpan {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f68533j = i.f32411a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final j5 f68534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f68535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f68536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private final x1 f68537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f68538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private final i f68539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private final androidx.compose.ui.unit.e f68540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f68541h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f68542i;

    public c(@l j5 j5Var, float f10, float f11, float f12, @m x1 x1Var, float f13, @l i iVar, @l androidx.compose.ui.unit.e eVar, float f14) {
        this.f68534a = j5Var;
        this.f68535b = f10;
        this.f68536c = f11;
        this.f68537d = x1Var;
        this.f68538e = f13;
        this.f68539f = iVar;
        this.f68540g = eVar;
        int iL0 = MathKt.L0(f10 + f12);
        this.f68541h = iL0;
        this.f68542i = MathKt.L0(f14) - iL0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b(c cVar, long j10, int i10, Canvas canvas, Paint paint, int i11, float f10) {
        a.d(cVar.f68534a.a(j10, i10 > 0 ? x.Ltr : x.Rtl, cVar.f68540g), canvas, paint, i11, f10, i10);
        return Unit.f107790a;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(@m final Canvas canvas, @m final Paint paint, int i10, final int i11, int i12, int i13, int i14, @m CharSequence charSequence, int i15, int i16, boolean z10, @m Layout layout) {
        if (canvas == null) {
            return;
        }
        final float f10 = (i12 + i14) / 2.0f;
        int i17 = i10 - this.f68541h;
        if (i17 < 0) {
            i17 = 0;
        }
        final int i18 = i17;
        Intrinsics.n(charSequence, "null cannot be cast to non-null type android.text.Spanned");
        if (((Spanned) charSequence).getSpanStart(this) != i15 || paint == null) {
            return;
        }
        Paint.Style style = paint.getStyle();
        a.f(paint, this.f68539f);
        final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(this.f68535b)) << 32) | (((long) Float.floatToRawIntBits(this.f68536c)) & 4294967295L);
        a.e(paint, this.f68537d, this.f68538e, jFloatToRawIntBits, new Function0() { // from class: c1.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return c.b(this.f68526a, jFloatToRawIntBits, i11, canvas, paint, i18, f10);
            }
        });
        paint.setStyle(style);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z10) {
        int i10 = this.f68542i;
        if (i10 >= 0) {
            return 0;
        }
        return Math.abs(i10);
    }
}