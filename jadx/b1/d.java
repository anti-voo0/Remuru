package b1;

import android.graphics.Typeface;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ScaleXSpan;
import androidx.compose.ui.graphics.drawscope.i;
import androidx.compose.ui.graphics.f5;
import androidx.compose.ui.graphics.h5;
import androidx.compose.ui.graphics.j2;
import androidx.compose.ui.graphics.l5;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.q0;
import androidx.compose.ui.text.font.r0;
import androidx.compose.ui.text.font.v0;
import androidx.compose.ui.text.font.y;
import androidx.compose.ui.text.p;
import androidx.compose.ui.text.style.j;
import androidx.compose.ui.text.style.n;
import androidx.compose.ui.text.style.u;
import androidx.compose.ui.text.style.w;
import androidx.compose.ui.text.v4;
import androidx.compose.ui.text.z0;
import androidx.compose.ui.text.z3;
import androidx.compose.ui.unit.a0;
import androidx.compose.ui.unit.b0;
import androidx.compose.ui.unit.c0;
import c1.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import qd.l;
import qd.m;
import y0.h;
import y0.o;

/* JADX INFO: compiled from: SpannableExtensions.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u001a+\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\u000f\u001a\u00020\u0006*\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001aC\u0010\u0015\u001a\u00020\u0006*\u00020\u00002\u0014\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u00120\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a3\u0010\u001e\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a+\u0010 \u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b \u0010!\u001a'\u0010\"\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010\u001a\u001a\u0017\u0010$\u001a\u00020#2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010%\u001aa\u0010/\u001a\u00020\u0006*\u00020\u00002\u0006\u0010'\u001a\u00020&2\u0014\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u00120\u00112\u0006\u0010\u000e\u001a\u00020\r2&\u0010.\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010)\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0(H\u0000¢\u0006\u0004\b/\u00100\u001a3\u00103\u001a\u00020\u0006*\u00020\u00002\u0006\u00102\u001a\u0002012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b3\u00104\u001aY\u00105\u001a\u00020\u0006*\u00020\u00002\u0006\u0010'\u001a\u00020&2\u0014\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u00120\u00112&\u0010.\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010)\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0(H\u0002¢\u0006\u0004\b5\u00106\u001aM\u0010;\u001a\u00020\u00062\b\u00107\u001a\u0004\u0018\u0001012\u0012\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\u00120\u00112\u001e\u0010:\u001a\u001a\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000609H\u0000¢\u0006\u0004\b;\u0010<\u001a!\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010=\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b?\u0010@\u001a-\u0010C\u001a\u00020\u0006*\u00020\u00002\b\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bC\u0010D\u001a-\u0010G\u001a\u00020\u0006*\u00020\u00002\b\u0010F\u001a\u0004\u0018\u00010E2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bG\u0010H\u001a+\u0010K\u001a\u00020\u0006*\u00020\u00002\u0006\u0010J\u001a\u00020I2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\bK\u0010L\u001a-\u0010O\u001a\u00020\u0006*\u00020\u00002\b\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\bO\u0010P\u001a-\u0010S\u001a\u00020\u0006*\u00020\u00002\b\u0010R\u001a\u0004\u0018\u00010Q2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bS\u0010T\u001a-\u0010W\u001a\u00020\u0006*\u00020\u00002\b\u0010V\u001a\u0004\u0018\u00010U2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bW\u0010X\u001a3\u0010Z\u001a\u00020\u0006*\u00020\u00002\u0006\u0010Y\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\bZ\u0010[\u001a-\u0010^\u001a\u00020\u0006*\u00020\u00002\b\u0010]\u001a\u0004\u0018\u00010\\2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b^\u0010_\u001a+\u0010`\u001a\u00020\u0006*\u00020\u00002\u0006\u0010J\u001a\u00020I2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b`\u0010L\u001a-\u0010c\u001a\u00020\u0006*\u00020\u00002\b\u0010b\u001a\u0004\u0018\u00010a2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bc\u0010d\u001a5\u0010h\u001a\u00020\u0006*\u00020\u00002\b\u0010f\u001a\u0004\u0018\u00010e2\u0006\u0010g\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bh\u0010i\u001a\u0013\u0010j\u001a\u00020#*\u00020&H\u0002¢\u0006\u0004\bj\u0010k\u001a\u001d\u0010m\u001a\u000201*\u0004\u0018\u0001012\u0006\u0010l\u001a\u000201H\u0002¢\u0006\u0004\bm\u0010n\"\u0018\u0010q\u001a\u00020#*\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bo\u0010p¨\u0006r"}, d2 = {"Landroid/text/Spannable;", "", "span", "", "start", "end", "", "y", "(Landroid/text/Spannable;Ljava/lang/Object;II)V", "Landroidx/compose/ui/text/style/w;", "textIndent", "", "contextFontSize", "Landroidx/compose/ui/unit/e;", "density", "C", "(Landroid/text/Spannable;Landroidx/compose/ui/text/style/w;FLandroidx/compose/ui/unit/e;)V", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/f$a;", "annotations", "m", "(Landroid/text/Spannable;Ljava/util/List;FLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/style/w;)V", "Landroidx/compose/ui/unit/a0;", "size", "h", "(JFLandroidx/compose/ui/unit/e;)F", "lineHeight", "Landroidx/compose/ui/text/style/j;", "lineHeightStyle", "u", "(Landroid/text/Spannable;JFLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/style/j;)V", "v", "(Landroid/text/Spannable;JFLandroidx/compose/ui/unit/e;)V", "i", "", "f", "(Landroidx/compose/ui/unit/e;)Z", "Landroidx/compose/ui/text/v4;", "contextTextStyle", "Lkotlin/Function4;", "Landroidx/compose/ui/text/font/y;", "Landroidx/compose/ui/text/font/v0;", "Landroidx/compose/ui/text/font/q0;", "Landroidx/compose/ui/text/font/r0;", "Landroid/graphics/Typeface;", "resolveTypeface", "A", "(Landroid/text/Spannable;Landroidx/compose/ui/text/v4;Ljava/util/List;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function4;)V", "Landroidx/compose/ui/text/z3;", "style", "z", "(Landroid/text/Spannable;Landroidx/compose/ui/text/z3;IILandroidx/compose/ui/unit/e;)V", "p", "(Landroid/text/Spannable;Landroidx/compose/ui/text/v4;Ljava/util/List;Lkotlin/jvm/functions/Function4;)V", "contextFontSpanStyle", "spanStyles", "Lkotlin/Function3;", "block", "c", "(Landroidx/compose/ui/text/z3;Ljava/util/List;Lkotlin/jvm/functions/Function3;)V", "letterSpacing", "Landroid/text/style/MetricAffectingSpan;", "b", "(JLandroidx/compose/ui/unit/e;)Landroid/text/style/MetricAffectingSpan;", "Landroidx/compose/ui/graphics/h5;", "shadow", "x", "(Landroid/text/Spannable;Landroidx/compose/ui/graphics/h5;II)V", "Landroidx/compose/ui/graphics/drawscope/i;", "drawStyle", "o", "(Landroid/text/Spannable;Landroidx/compose/ui/graphics/drawscope/i;II)V", "Landroidx/compose/ui/graphics/h2;", "color", "j", "(Landroid/text/Spannable;JII)V", "La1/e;", "localeList", "w", "(Landroid/text/Spannable;La1/e;II)V", "Landroidx/compose/ui/text/style/u;", "textGeometricTransform", "t", "(Landroid/text/Spannable;Landroidx/compose/ui/text/style/u;II)V", "", "fontFeatureSettings", "r", "(Landroid/text/Spannable;Ljava/lang/String;II)V", "fontSize", "s", "(Landroid/text/Spannable;JLandroidx/compose/ui/unit/e;II)V", "Landroidx/compose/ui/text/style/n;", "textDecoration", "B", "(Landroid/text/Spannable;Landroidx/compose/ui/text/style/n;II)V", "n", "Landroidx/compose/ui/text/style/a;", "baselineShift", "k", "(Landroid/text/Spannable;Landroidx/compose/ui/text/style/a;II)V", "Landroidx/compose/ui/graphics/x1;", "brush", "alpha", "l", "(Landroid/text/Spannable;Landroidx/compose/ui/graphics/x1;FII)V", "e", "(Landroidx/compose/ui/text/v4;)Z", "spanStyle", "g", "(Landroidx/compose/ui/text/z3;Landroidx/compose/ui/text/z3;)Landroidx/compose/ui/text/z3;", "d", "(Landroidx/compose/ui/text/z3;)Z", "needsLetterSpacingSpan", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpannableExtensions.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpannableExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/SpannableExtensions_androidKt\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,604:1\n252#2:605\n35#3,5:606\n251#3,2:612\n35#3,5:614\n253#3:619\n71#3,5:620\n35#3,5:625\n1#4:611\n65#5:630\n69#5:633\n60#6:631\n70#6:634\n23#7:632\n23#7:635\n635#8:636\n635#8:637\n*S KotlinDebug\n*F\n+ 1 SpannableExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/SpannableExtensions_androidKt\n*L\n92#1:605\n139#1:606,5\n347#1:612,2\n347#1:614,5\n347#1:619\n416#1:620,5\n436#1:625,5\n483#1:630\n484#1:633\n483#1:631\n484#1:634\n483#1:632\n484#1:635\n499#1:636\n567#1:637\n*E\n"})
public final class d {
    public static final void A(@l Spannable spannable, @l v4 v4Var, @l List<? extends f.e<? extends f.a>> list, @l androidx.compose.ui.unit.e eVar, @l Function4<? super y, ? super v0, ? super q0, ? super r0, ? extends Typeface> function4) {
        MetricAffectingSpan metricAffectingSpanB;
        p(spannable, v4Var, list, function4);
        List<? extends f.e<? extends f.a>> list2 = list;
        int size = list2.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            f.e<? extends f.a> eVar2 = list.get(i10);
            if (eVar2.h() instanceof z3) {
                int i11 = eVar2.i();
                int iG = eVar2.g();
                if (i11 >= 0 && i11 < spannable.length() && iG > i11 && iG <= spannable.length()) {
                    z(spannable, (z3) eVar2.h(), i11, iG, eVar);
                    if (d((z3) eVar2.h())) {
                        z10 = true;
                    }
                }
            }
        }
        if (z10) {
            int size2 = list2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                f.e<? extends f.a> eVar3 = list.get(i12);
                f.a aVar = (f.a) eVar3.h();
                if (aVar instanceof z3) {
                    int i13 = eVar3.i();
                    int iG2 = eVar3.g();
                    if (i13 >= 0 && i13 < spannable.length() && iG2 > i13 && iG2 <= spannable.length() && (metricAffectingSpanB = b(((z3) aVar).u(), eVar)) != null) {
                        spannable.setSpan(metricAffectingSpanB, i13, iG2, 33);
                    }
                }
            }
        }
    }

    public static final void B(@l Spannable spannable, @m n nVar, int i10, int i11) {
        if (nVar != null) {
            n.a aVar = n.f37056b;
            aVar.getClass();
            boolean zD = nVar.d(n.f37059e);
            aVar.getClass();
            y(spannable, new y0.n(zD, nVar.d(n.f37060f)), i10, i11);
        }
    }

    public static final void C(@l Spannable spannable, @m w wVar, float f10, @l androidx.compose.ui.unit.e eVar) {
        float fN;
        if (wVar != null) {
            if ((a0.j(wVar.d(), b0.m(0)) && a0.j(wVar.e(), b0.m(0))) || (wVar.d() & 1095216660480L) == 0 || (wVar.e() & 1095216660480L) == 0) {
                return;
            }
            long jM = a0.m(wVar.d());
            c0.a aVar = c0.f37207b;
            float fN2 = 0.0f;
            if (androidx.compose.foundation.internal.d.a(aVar, jM)) {
                fN = eVar.s8(wVar.d());
            } else {
                aVar.getClass();
                fN = c0.g(jM, c0.f37210e) ? a0.n(wVar.d()) * f10 : 0.0f;
            }
            long jM2 = a0.m(wVar.e());
            aVar.getClass();
            if (c0.g(jM2, c0.f37209d)) {
                fN2 = eVar.s8(wVar.e());
            } else {
                aVar.getClass();
                if (c0.g(jM2, c0.f37210e)) {
                    fN2 = a0.n(wVar.e()) * f10;
                }
            }
            spannable.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fN), (int) Math.ceil(fN2)), 0, spannable.length(), 33);
        }
    }

    private static final MetricAffectingSpan b(long j10, androidx.compose.ui.unit.e eVar) {
        long jM = a0.m(j10);
        c0.a aVar = c0.f37207b;
        if (androidx.compose.foundation.internal.d.a(aVar, jM)) {
            return new y0.f(eVar.s8(j10));
        }
        aVar.getClass();
        if (c0.g(jM, c0.f37210e)) {
            return new y0.e(a0.n(j10));
        }
        return null;
    }

    public static final void c(@m z3 z3Var, @l List<f.e<z3>> list, @l Function3<? super z3, ? super Integer, ? super Integer, Unit> function3) {
        if (list.size() <= 1) {
            if (list.isEmpty()) {
                return;
            }
            z3 z3VarE = (z3) list.get(0).h();
            if (z3Var != null) {
                z3VarE = z3Var.E(z3VarE);
            }
            function3.r(z3VarE, Integer.valueOf(list.get(0).i()), Integer.valueOf(list.get(0).g()));
            return;
        }
        int size = list.size();
        int i10 = size * 2;
        int[] iArr = new int[i10];
        List<f.e<z3>> list2 = list;
        int size2 = list2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            f.e<z3> eVar = list.get(i11);
            iArr[i11] = eVar.i();
            iArr[i11 + size] = eVar.g();
        }
        ArraysKt.O3(iArr);
        int iFc = ArraysKt.fc(iArr);
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = iArr[i12];
            if (i13 != iFc) {
                int size3 = list2.size();
                z3 z3VarE2 = z3Var;
                for (int i14 = 0; i14 < size3; i14++) {
                    f.e<z3> eVar2 = list.get(i14);
                    if (eVar2.i() != eVar2.g() && androidx.compose.ui.text.l.z(iFc, i13, eVar2.i(), eVar2.g())) {
                        z3 z3Var2 = (z3) eVar2.h();
                        z3VarE2 = z3VarE2 == null ? z3Var2 : z3VarE2.E(z3Var2);
                    }
                }
                if (z3VarE2 != null) {
                    function3.r(z3VarE2, Integer.valueOf(iFc), Integer.valueOf(i13));
                }
                iFc = i13;
            }
        }
    }

    private static final boolean d(z3 z3Var) {
        long jM = a0.m(z3Var.u());
        c0.a aVar = c0.f37207b;
        if (androidx.compose.foundation.internal.d.a(aVar, jM)) {
            return true;
        }
        long jM2 = a0.m(z3Var.u());
        aVar.getClass();
        return c0.g(jM2, c0.f37210e);
    }

    private static final boolean e(v4 v4Var) {
        return e.e(v4Var.o0()) || v4Var.z() != null;
    }

    private static final boolean f(androidx.compose.ui.unit.e eVar) {
        return ((double) eVar.s0()) > 1.05d;
    }

    private static final z3 g(z3 z3Var, z3 z3Var2) {
        return z3Var == null ? z3Var2 : z3Var.E(z3Var2);
    }

    private static final float h(long j10, float f10, androidx.compose.ui.unit.e eVar) {
        a0.f37194b.getClass();
        if (a0.j(j10, a0.f37196d)) {
            return f10;
        }
        long jM = a0.m(j10);
        c0.a aVar = c0.f37207b;
        if (androidx.compose.foundation.internal.d.a(aVar, jM)) {
            return eVar.s8(j10);
        }
        aVar.getClass();
        if (c0.g(jM, c0.f37210e)) {
            return a0.n(j10) * f10;
        }
        return Float.NaN;
    }

    private static final float i(long j10, float f10, androidx.compose.ui.unit.e eVar) {
        float fN;
        long jM = a0.m(j10);
        c0.a aVar = c0.f37207b;
        if (!androidx.compose.foundation.internal.d.a(aVar, jM)) {
            aVar.getClass();
            if (!c0.g(jM, c0.f37210e)) {
                return Float.NaN;
            }
            fN = a0.n(j10);
        } else {
            if (!f(eVar)) {
                return eVar.s8(j10);
            }
            fN = a0.n(j10) / a0.n(eVar.I1(f10));
        }
        return fN * f10;
    }

    public static final void j(@l Spannable spannable, long j10, int i10, int i11) {
        if (j10 != 16) {
            y(spannable, new BackgroundColorSpan(j2.t(j10)), i10, i11);
        }
    }

    private static final void k(Spannable spannable, androidx.compose.ui.text.style.a aVar, int i10, int i11) {
        if (aVar != null) {
            y(spannable, new y0.a(aVar.l()), i10, i11);
        }
    }

    private static final void l(Spannable spannable, x1 x1Var, float f10, int i10, int i11) {
        if (x1Var != null) {
            if (x1Var instanceof l5) {
                n(spannable, ((l5) x1Var).d(), i10, i11);
            } else {
                if (!(x1Var instanceof f5)) {
                    throw new NoWhenBranchMatchedException();
                }
                y(spannable, new g((f5) x1Var, f10), i10, i11);
            }
        }
    }

    public static final void m(@l Spannable spannable, @l List<? extends f.e<? extends f.a>> list, float f10, @l androidx.compose.ui.unit.e eVar, @m w wVar) {
        androidx.compose.ui.unit.e eVar2 = eVar;
        float fN = 0.0f;
        if (wVar != null) {
            long jM = a0.m(wVar.d());
            c0.a aVar = c0.f37207b;
            if (androidx.compose.foundation.internal.d.a(aVar, jM)) {
                fN = eVar2.s8(wVar.d());
            } else {
                aVar.getClass();
                if (c0.g(jM, c0.f37210e)) {
                    fN = a0.n(wVar.d()) * f10;
                }
            }
        }
        float f11 = fN;
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            f.e<? extends f.a> eVar3 = list.get(i10);
            Object objH = eVar3.h();
            p pVar = objH instanceof p ? (p) objH : null;
            if (pVar != null) {
                float fH = h(pVar.m(), f10, eVar2);
                float fH2 = h(pVar.j(), f10, eVar2);
                float fH3 = h(pVar.k(), f10, eVar2);
                if (!Float.isNaN(fH) && !Float.isNaN(fH2) && !Float.isNaN(fH3)) {
                    y(spannable, new c1.c(pVar.l(), fH, fH2, fH3, pVar.h(), pVar.g(), pVar.i(), eVar2, f11), eVar3.i(), eVar3.g());
                }
            }
            i10++;
            eVar2 = eVar;
        }
    }

    public static final void n(@l Spannable spannable, long j10, int i10, int i11) {
        if (j10 != 16) {
            y(spannable, new ForegroundColorSpan(j2.t(j10)), i10, i11);
        }
    }

    private static final void o(Spannable spannable, i iVar, int i10, int i11) {
        if (iVar != null) {
            y(spannable, new c1.d(iVar), i10, i11);
        }
    }

    private static final void p(final Spannable spannable, v4 v4Var, List<? extends f.e<? extends f.a>> list, final Function4<? super y, ? super v0, ? super q0, ? super r0, ? extends Typeface> function4) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            f.e<? extends f.a> eVar = list.get(i10);
            if ((eVar.h() instanceof z3) && (e.e((z3) eVar.h()) || ((z3) eVar.h()).s() != null)) {
                Intrinsics.n(eVar, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>");
                arrayList.add(eVar);
            }
        }
        c(e(v4Var) ? new z3(0L, 0L, v4Var.A(), v4Var.y(), v4Var.z(), v4Var.v(), (String) null, 0L, (androidx.compose.ui.text.style.a) null, (u) null, (a1.e) null, 0L, (n) null, (h5) null, (z0) null, (i) null, 65475, (DefaultConstructorMarker) null) : null, arrayList, new Function3() { // from class: b1.c
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return d.q(spannable, function4, (z3) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Spannable spannable, Function4 function4, z3 z3Var, int i10, int i11) {
        int iB;
        int iA;
        y yVarO = z3Var.o();
        v0 v0VarT = z3Var.t();
        if (v0VarT == null) {
            v0.f36556b.getClass();
            v0VarT = v0.g();
        }
        q0 q0VarR = z3Var.r();
        if (q0VarR != null) {
            iB = q0VarR.j();
        } else {
            q0.f36507b.getClass();
            iB = q0.b();
        }
        q0 q0VarC = q0.c(iB);
        r0 r0VarS = z3Var.s();
        if (r0VarS != null) {
            iA = r0VarS.n();
        } else {
            r0.f36516b.getClass();
            iA = r0.a();
        }
        spannable.setSpan(new o((Typeface) function4.H(yVarO, v0VarT, q0VarC, r0.e(iA))), i10, i11, 33);
        return Unit.f107790a;
    }

    private static final void r(Spannable spannable, String str, int i10, int i11) {
        if (str != null) {
            y(spannable, new y0.b(str), i10, i11);
        }
    }

    public static final void s(@l Spannable spannable, long j10, @l androidx.compose.ui.unit.e eVar, int i10, int i11) {
        long jM = a0.m(j10);
        c0.a aVar = c0.f37207b;
        if (androidx.compose.foundation.internal.d.a(aVar, jM)) {
            y(spannable, new AbsoluteSizeSpan(MathKt.L0(eVar.s8(j10)), false), i10, i11);
            return;
        }
        aVar.getClass();
        if (c0.g(jM, c0.f37210e)) {
            y(spannable, new RelativeSizeSpan(a0.n(j10)), i10, i11);
        }
    }

    private static final void t(Spannable spannable, u uVar, int i10, int i11) {
        if (uVar != null) {
            y(spannable, new ScaleXSpan(uVar.d()), i10, i11);
            spannable.setSpan(new y0.m(uVar.e()), i10, i11, 33);
        }
    }

    public static final void u(@l Spannable spannable, long j10, float f10, @l androidx.compose.ui.unit.e eVar, @l j jVar) {
        float fI = i(j10, f10, eVar);
        if (Float.isNaN(fI)) {
            return;
        }
        spannable.setSpan(new h(fI, 0, (spannable.length() == 0 || StringsKt.W7(spannable) == '\n') ? spannable.length() + 1 : spannable.length(), j.d.j(jVar.f()), j.d.k(jVar.f()), jVar.d(), jVar.e(), null), 0, spannable.length(), 33);
    }

    public static final void v(@l Spannable spannable, long j10, float f10, @l androidx.compose.ui.unit.e eVar) {
        float fI = i(j10, f10, eVar);
        if (Float.isNaN(fI)) {
            return;
        }
        spannable.setSpan(new y0.g(fI), 0, spannable.length(), 33);
    }

    public static final void w(@l Spannable spannable, @m a1.e eVar, int i10, int i11) {
        if (eVar != null) {
            y(spannable, a.f66081a.a(eVar), i10, i11);
        }
    }

    private static final void x(Spannable spannable, h5 h5Var, int i10, int i11) {
        if (h5Var != null) {
            y(spannable, new y0.l(j2.t(h5Var.f()), Float.intBitsToFloat((int) (h5Var.h() >> 32)), Float.intBitsToFloat((int) (h5Var.h() & 4294967295L)), e.c(h5Var.d())), i10, i11);
        }
    }

    public static final void y(@l Spannable spannable, @l Object obj, int i10, int i11) {
        spannable.setSpan(obj, i10, i11, 33);
    }

    private static final void z(Spannable spannable, z3 z3Var, int i10, int i11, androidx.compose.ui.unit.e eVar) {
        k(spannable, z3Var.k(), i10, i11);
        n(spannable, z3Var.m(), i10, i11);
        l(spannable, z3Var.l(), z3Var.i(), i10, i11);
        B(spannable, z3Var.y(), i10, i11);
        s(spannable, z3Var.q(), eVar, i10, i11);
        r(spannable, z3Var.p(), i10, i11);
        t(spannable, z3Var.A(), i10, i11);
        w(spannable, z3Var.v(), i10, i11);
        j(spannable, z3Var.j(), i10, i11);
        x(spannable, z3Var.x(), i10, i11);
        o(spannable, z3Var.n(), i10, i11);
    }
}