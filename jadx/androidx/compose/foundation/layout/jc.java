package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.qa;
import androidx.compose.ui.i0;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.ComposeView;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import org.apache.log4j.helpers.UtilLoggingLevel;

/* JADX INFO: compiled from: WindowInsets.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b3\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\".\u0010\u0013\u001a\u00020\u000b*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\u0012\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\".\u0010\u0013\u001a\u00020\u000b*\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b8F@FX\u0087\u000e¢\u0006\u0012\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018\"\u0015\u0010\u001f\u001a\u00020\u001c*\u00020\u001b8G¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e\"\u0015\u0010!\u001a\u00020\u001c*\u00020\u001b8G¢\u0006\u0006\u001a\u0004\b \u0010\u001e\"\u0015\u0010#\u001a\u00020\u001c*\u00020\u001b8G¢\u0006\u0006\u001a\u0004\b\"\u0010\u001e\"\u0015\u0010%\u001a\u00020\u001c*\u00020\u001b8G¢\u0006\u0006\u001a\u0004\b$\u0010\u001e\"\u0015\u0010'\u001a\u00020\u001c*\u00020\u001b8G¢\u0006\u0006\u001a\u0004\b&\u0010\u001e\"\u0015\u0010)\u001a\u00020\u001c*\u00020\u001b8G¢\u0006\u0006\u001a\u0004\b(\u0010\u001e\"\u0015\u0010+\u001a\u00020\u001c*\u00020\u001b8G¢\u0006\u0006\u001a\u0004\b*\u0010\u001e\"\u0015\u0010-\u001a\u00020\u001c*\u00020\u001b8G¢\u0006\u0006\u001a\u0004\b,\u0010\u001e\"\u0015\u0010/\u001a\u00020\u001c*\u00020\u001b8G¢\u0006\u0006\u001a\u0004\b.\u0010\u001e\"\u0015\u00101\u001a\u00020\u001c*\u00020\u001b8G¢\u0006\u0006\u001a\u0004\b0\u0010\u001e\"\u0017\u00105\u001a\u0004\u0018\u000102*\u00020\u001b8G¢\u0006\u0006\u001a\u0004\b3\u00104\"\u0015\u00107\u001a\u00020\u001c*\u00020\u001b8G¢\u0006\u0006\u001a\u0004\b6\u0010\u001e\"\u0015\u00109\u001a\u00020\u001c*\u00020\u001b8G¢\u0006\u0006\u001a\u0004\b8\u0010\u001e\"\u0015\u0010;\u001a\u00020\u001c*\u00020\u001b8G¢\u0006\u0006\u001a\u0004\b:\u0010\u001e\"\u001e\u0010?\u001a\u00020\u001c*\u00020\u001b8GX\u0087\u0004¢\u0006\f\u0012\u0004\b=\u0010>\u001a\u0004\b<\u0010\u001e\"\u001e\u0010B\u001a\u00020\u001c*\u00020\u001b8GX\u0087\u0004¢\u0006\f\u0012\u0004\bA\u0010>\u001a\u0004\b@\u0010\u001e\"\u001e\u0010E\u001a\u00020\u001c*\u00020\u001b8GX\u0087\u0004¢\u0006\f\u0012\u0004\bD\u0010>\u001a\u0004\bC\u0010\u001e\"\u001e\u0010H\u001a\u00020\u001c*\u00020\u001b8GX\u0087\u0004¢\u0006\f\u0012\u0004\bG\u0010>\u001a\u0004\bF\u0010\u001e\"\u001e\u0010K\u001a\u00020\u001c*\u00020\u001b8GX\u0087\u0004¢\u0006\f\u0012\u0004\bJ\u0010>\u001a\u0004\bI\u0010\u001e\"\u001e\u0010O\u001a\u00020\u000b*\u00020\u001b8GX\u0087\u0004¢\u0006\f\u0012\u0004\bN\u0010>\u001a\u0004\bL\u0010M\"\u001e\u0010R\u001a\u00020\u000b*\u00020\u001b8GX\u0087\u0004¢\u0006\f\u0012\u0004\bQ\u0010>\u001a\u0004\bP\u0010M\"\u001e\u0010U\u001a\u00020\u000b*\u00020\u001b8GX\u0087\u0004¢\u0006\f\u0012\u0004\bT\u0010>\u001a\u0004\bS\u0010M\"\u001e\u0010X\u001a\u00020\u000b*\u00020\u001b8GX\u0087\u0004¢\u0006\f\u0012\u0004\bW\u0010>\u001a\u0004\bV\u0010M\"\u001e\u0010[\u001a\u00020\u000b*\u00020\u001b8GX\u0087\u0004¢\u0006\f\u0012\u0004\bZ\u0010>\u001a\u0004\bY\u0010M\"\u001e\u0010^\u001a\u00020\u000b*\u00020\u001b8GX\u0087\u0004¢\u0006\f\u0012\u0004\b]\u0010>\u001a\u0004\b\\\u0010M\"\u001e\u0010a\u001a\u00020\u001c*\u00020\u001b8GX\u0087\u0004¢\u0006\f\u0012\u0004\b`\u0010>\u001a\u0004\b_\u0010\u001e\"\u001e\u0010d\u001a\u00020\u001c*\u00020\u001b8GX\u0087\u0004¢\u0006\f\u0012\u0004\bc\u0010>\u001a\u0004\bb\u0010\u001e¨\u0006e"}, d2 = {"Landroidx/core/graphics/m;", "Landroidx/compose/foundation/layout/u6;", "V", "(Landroidx/core/graphics/m;)Landroidx/compose/foundation/layout/u6;", "insets", "", "name", "Landroidx/compose/foundation/layout/ja;", "a", "(Landroidx/core/graphics/m;Ljava/lang/String;)Landroidx/compose/foundation/layout/ja;", "Landroidx/compose/ui/platform/AbstractComposeView;", "", "value", "k", "(Landroidx/compose/ui/platform/AbstractComposeView;)Z", "T", "(Landroidx/compose/ui/platform/AbstractComposeView;Z)V", "m", "(Landroidx/compose/ui/platform/AbstractComposeView;)V", "consumeWindowInsets", "Landroidx/compose/ui/platform/ComposeView;", "l", "(Landroidx/compose/ui/platform/ComposeView;)Z", "U", "(Landroidx/compose/ui/platform/ComposeView;Z)V", "n", "(Landroidx/compose/ui/platform/ComposeView;)V", "Landroidx/compose/foundation/layout/qa$a;", "Landroidx/compose/foundation/layout/qa;", "h", "(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;", "captionBar", "p", "displayCutout", "q", "ime", "v", "mandatorySystemGestures", "w", "navigationBars", "C", "statusBars", "F", "systemBars", "I", "systemGestures", "J", "tappableElement", "M", "waterfall", "Landroidx/compose/ui/graphics/d4;", "o", "(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/d4;", "cutoutPath", "A", "safeDrawing", "B", "safeGestures", "z", "safeContent", "i", "j", "(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)V", "captionBarIgnoringVisibility", "x", "y", "navigationBarsIgnoringVisibility", "D", "E", "statusBarsIgnoringVisibility", "G", "H", "systemBarsIgnoringVisibility", "K", "L", "tappableElementIgnoringVisibility", "N", "(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Z", "O", "isCaptionBarVisible", "P", "Q", "isImeVisible", "d", "e", "areStatusBarsVisible", "b", "c", "areNavigationBarsVisible", "f", "g", "areSystemBarsVisible", "R", "S", "isTappableElementVisible", "r", "s", "imeAnimationSource", "t", "u", "imeAnimationTarget", "foundation-layout"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class jc {
    @androidx.compose.runtime.internal.k0(endOffset = 8512, key = -49441252, startOffset = 8426)
    @qd.l
    @JvmName(name = "getSafeDrawing")
    @androidx.compose.runtime.q
    public static final qa A(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-49441252, i10, -1, "androidx.compose.foundation.layout.<get-safeDrawing> (WindowInsets.android.kt:211)");
        }
        qa qaVarQ = xa.f10671y.d(h0Var, 6).q();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return qaVarQ;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 8936, key = -1594247780, startOffset = 8849)
    @qd.l
    @JvmName(name = "getSafeGestures")
    @androidx.compose.runtime.q
    public static final qa B(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1594247780, i10, -1, "androidx.compose.foundation.layout.<get-safeGestures> (WindowInsets.android.kt:219)");
        }
        qa qaVarR = xa.f10671y.d(h0Var, 6).r();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return qaVarR;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 7080, key = -675090670, startOffset = 6995)
    @qd.l
    @JvmName(name = "getStatusBars")
    @androidx.compose.runtime.q
    public static final qa C(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-675090670, i10, -1, "androidx.compose.foundation.layout.<get-statusBars> (WindowInsets.android.kt:180)");
        }
        k kVarS = xa.f10671y.d(h0Var, 6).s();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return kVarS;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 10451, key = 594020756, startOffset = 10340)
    @qd.l
    @JvmName(name = "getStatusBarsIgnoringVisibility")
    @androidx.compose.runtime.q
    public static final qa D(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(594020756, i10, -1, "androidx.compose.foundation.layout.<get-statusBarsIgnoringVisibility> (WindowInsets.android.kt:257)");
        }
        ja jaVarT = xa.f10671y.d(h0Var, 6).t();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jaVarT;
    }

    @o2
    public static /* synthetic */ void E(qa.a aVar, androidx.compose.runtime.h0 h0Var, int i10) {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 7283, key = -282936756, startOffset = 7198)
    @qd.l
    @JvmName(name = "getSystemBars")
    @androidx.compose.runtime.q
    public static final qa F(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-282936756, i10, -1, "androidx.compose.foundation.layout.<get-systemBars> (WindowInsets.android.kt:184)");
        }
        k kVarU = xa.f10671y.d(h0Var, 6).u();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return kVarU;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 10814, key = 1564566798, startOffset = 10703)
    @qd.l
    @JvmName(name = "getSystemBarsIgnoringVisibility")
    @androidx.compose.runtime.q
    public static final qa G(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1564566798, i10, -1, "androidx.compose.foundation.layout.<get-systemBarsIgnoringVisibility> (WindowInsets.android.kt:268)");
        }
        ja jaVarV = xa.f10671y.d(h0Var, 6).v();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jaVarV;
    }

    @o2
    public static /* synthetic */ void H(qa.a aVar, androidx.compose.runtime.h0 h0Var, int i10) {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 7498, key = 989216224, startOffset = 7409)
    @qd.l
    @JvmName(name = "getSystemGestures")
    @androidx.compose.runtime.q
    public static final qa I(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(989216224, i10, -1, "androidx.compose.foundation.layout.<get-systemGestures> (WindowInsets.android.kt:188)");
        }
        k kVarW = xa.f10671y.d(h0Var, 6).w();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return kVarW;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 7716, key = -1994205284, startOffset = 7626)
    @qd.l
    @JvmName(name = "getTappableElement")
    @androidx.compose.runtime.q
    public static final qa J(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1994205284, i10, -1, "androidx.compose.foundation.layout.<get-tappableElement> (WindowInsets.android.kt:192)");
        }
        k kVarX = xa.f10671y.d(h0Var, 6).x();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return kVarX;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 11190, key = -1488788292, startOffset = 11074)
    @qd.l
    @JvmName(name = "getTappableElementIgnoringVisibility")
    @androidx.compose.runtime.q
    public static final qa K(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1488788292, i10, -1, "androidx.compose.foundation.layout.<get-tappableElementIgnoringVisibility> (WindowInsets.android.kt:279)");
        }
        ja jaVarY = xa.f10671y.d(h0Var, 6).y();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jaVarY;
    }

    @o2
    public static /* synthetic */ void L(qa.a aVar, androidx.compose.runtime.h0 h0Var, int i10) {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 7927, key = 1943241020, startOffset = 7843)
    @qd.l
    @JvmName(name = "getWaterfall")
    @androidx.compose.runtime.q
    public static final qa M(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1943241020, i10, -1, "androidx.compose.foundation.layout.<get-waterfall> (WindowInsets.android.kt:196)");
        }
        ja jaVarZ = xa.f10671y.d(h0Var, 6).z();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jaVarZ;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 11501, key = -501076620, startOffset = 11406)
    @androidx.compose.runtime.q
    @JvmName(name = "isCaptionBarVisible")
    public static final boolean N(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-501076620, i10, -1, "androidx.compose.foundation.layout.<get-isCaptionBarVisible> (WindowInsets.android.kt:287)");
        }
        boolean zG = xa.f10671y.d(h0Var, 6).d().g();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return zG;
    }

    @o2
    public static /* synthetic */ void O(qa.a aVar, androidx.compose.runtime.h0 h0Var, int i10) {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 11793, key = -1873571424, startOffset = 11705)
    @androidx.compose.runtime.q
    @JvmName(name = "isImeVisible")
    public static final boolean P(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1873571424, i10, -1, "androidx.compose.foundation.layout.<get-isImeVisible> (WindowInsets.android.kt:295)");
        }
        boolean zG = xa.f10671y.d(h0Var, 6).j().g();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return zG;
    }

    @o2
    public static /* synthetic */ void Q(qa.a aVar, androidx.compose.runtime.h0 h0Var, int i10) {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 13041, key = -1737201120, startOffset = 12933)
    @androidx.compose.runtime.q
    @JvmName(name = "isTappableElementVisible")
    public static final boolean R(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1737201120, i10, -1, "androidx.compose.foundation.layout.<get-isTappableElementVisible> (WindowInsets.android.kt:330)");
        }
        boolean zG = xa.f10671y.d(h0Var, 6).x().g();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return zG;
    }

    @o2
    public static /* synthetic */ void S(qa.a aVar, androidx.compose.runtime.h0 h0Var, int i10) {
    }

    public static final void T(@qd.l AbstractComposeView abstractComposeView, boolean z10) {
        abstractComposeView.setTag(i0.b.K, Boolean.valueOf(z10));
    }

    @qd.l
    public static final u6 V(@qd.l androidx.core.graphics.m mVar) {
        return new u6(mVar.f43020a, mVar.f43021b, mVar.f43022c, mVar.f43023d);
    }

    @qd.l
    public static final ja a(@qd.l androidx.core.graphics.m mVar, @qd.l String str) {
        return new ja(V(mVar), str);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 12417, key = 710310464, startOffset = 12310)
    @androidx.compose.runtime.q
    @JvmName(name = "getAreNavigationBarsVisible")
    public static final boolean b(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(710310464, i10, -1, "androidx.compose.foundation.layout.<get-areNavigationBarsVisible> (WindowInsets.android.kt:313)");
        }
        boolean zG = xa.f10671y.d(h0Var, 6).n().g();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return zG;
    }

    @o2
    public static /* synthetic */ void c(qa.a aVar, androidx.compose.runtime.h0 h0Var, int i10) {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 12095, key = 1613283456, startOffset = UtilLoggingLevel.FINER_INT)
    @androidx.compose.runtime.q
    @JvmName(name = "getAreStatusBarsVisible")
    public static final boolean d(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1613283456, i10, -1, "androidx.compose.foundation.layout.<get-areStatusBarsVisible> (WindowInsets.android.kt:303)");
        }
        boolean zG = xa.f10671y.d(h0Var, 6).s().g();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return zG;
    }

    @o2
    public static /* synthetic */ void e(qa.a aVar, androidx.compose.runtime.h0 h0Var, int i10) {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 12719, key = 1985490720, startOffset = 12624)
    @androidx.compose.runtime.q
    @JvmName(name = "getAreSystemBarsVisible")
    public static final boolean f(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1985490720, i10, -1, "androidx.compose.foundation.layout.<get-areSystemBarsVisible> (WindowInsets.android.kt:321)");
        }
        boolean zG = xa.f10671y.d(h0Var, 6).u().g();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return zG;
    }

    @o2
    public static /* synthetic */ void g(qa.a aVar, androidx.compose.runtime.h0 h0Var, int i10) {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 5225, key = -1832025528, startOffset = 5140)
    @qd.l
    @JvmName(name = "getCaptionBar")
    @androidx.compose.runtime.q
    public static final qa h(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1832025528, i10, -1, "androidx.compose.foundation.layout.<get-captionBar> (WindowInsets.android.kt:141)");
        }
        k kVarD = xa.f10671y.d(h0Var, 6).d();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return kVarD;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 9595, key = -1731251574, startOffset = 9484)
    @qd.l
    @JvmName(name = "getCaptionBarIgnoringVisibility")
    @androidx.compose.runtime.q
    public static final qa i(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1731251574, i10, -1, "androidx.compose.foundation.layout.<get-captionBarIgnoringVisibility> (WindowInsets.android.kt:236)");
        }
        ja jaVarE = xa.f10671y.d(h0Var, 6).e();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jaVarE;
    }

    @o2
    public static /* synthetic */ void j(qa.a aVar, androidx.compose.runtime.h0 h0Var, int i10) {
    }

    public static final boolean k(@qd.l AbstractComposeView abstractComposeView) {
        Object tag = abstractComposeView.getTag(i0.b.K);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final /* synthetic */ boolean l(ComposeView composeView) {
        Object tag = composeView.getTag(i0.b.K);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static /* synthetic */ void m(AbstractComposeView abstractComposeView) {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Please use AbstractComposeView.consumeWindowInsets")
    public static /* synthetic */ void n(ComposeView composeView) {
    }

    @qd.m
    @androidx.compose.runtime.internal.k0(endOffset = 8159, key = -454263855, startOffset = 8074)
    @JvmName(name = "getCutoutPath")
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.graphics.d4 o(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-454263855, i10, -1, "androidx.compose.foundation.layout.<get-cutoutPath> (WindowInsets.android.kt:204)");
        }
        androidx.compose.ui.graphics.d4 d4VarH = xa.f10671y.d(h0Var, 6).h();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d4VarH;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 5568, key = 1324817724, startOffset = 5480)
    @qd.l
    @JvmName(name = "getDisplayCutout")
    @androidx.compose.runtime.q
    public static final qa p(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1324817724, i10, -1, "androidx.compose.foundation.layout.<get-displayCutout> (WindowInsets.android.kt:148)");
        }
        k kVarI = xa.f10671y.d(h0Var, 6).i();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return kVarI;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 6184, key = -1466917860, startOffset = 6106)
    @qd.l
    @JvmName(name = "getIme")
    @androidx.compose.runtime.q
    public static final qa q(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1466917860, i10, -1, "androidx.compose.foundation.layout.<get-ime> (WindowInsets.android.kt:160)");
        }
        k kVarJ = xa.f10671y.d(h0Var, 6).j();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return kVarJ;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 13461, key = -1126064918, startOffset = 13368)
    @qd.l
    @JvmName(name = "getImeAnimationSource")
    @androidx.compose.runtime.q
    public static final qa r(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1126064918, i10, -1, "androidx.compose.foundation.layout.<get-imeAnimationSource> (WindowInsets.android.kt:340)");
        }
        ja jaVarK = xa.f10671y.d(h0Var, 6).k();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jaVarK;
    }

    @o2
    public static /* synthetic */ void s(qa.a aVar, androidx.compose.runtime.h0 h0Var, int i10) {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 13917, key = -466319786, startOffset = 13824)
    @qd.l
    @JvmName(name = "getImeAnimationTarget")
    @androidx.compose.runtime.q
    public static final qa t(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-466319786, i10, -1, "androidx.compose.foundation.layout.<get-imeAnimationTarget> (WindowInsets.android.kt:350)");
        }
        ja jaVarL = xa.f10671y.d(h0Var, 6).l();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jaVarL;
    }

    @o2
    public static /* synthetic */ void u(qa.a aVar, androidx.compose.runtime.h0 h0Var, int i10) {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 6538, key = 1369492988, startOffset = 6432)
    @qd.l
    @JvmName(name = "getMandatorySystemGestures")
    @androidx.compose.runtime.q
    public static final qa v(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1369492988, i10, -1, "androidx.compose.foundation.layout.<get-mandatorySystemGestures> (WindowInsets.android.kt:169)");
        }
        k kVarM = xa.f10671y.d(h0Var, 6).m();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return kVarM;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 6877, key = 1596175702, startOffset = 6788)
    @qd.l
    @JvmName(name = "getNavigationBars")
    @androidx.compose.runtime.q
    public static final qa w(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1596175702, i10, -1, "androidx.compose.foundation.layout.<get-navigationBars> (WindowInsets.android.kt:176)");
        }
        k kVarN = xa.f10671y.d(h0Var, 6).n();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return kVarN;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 10088, key = -1990981160, startOffset = 9973)
    @qd.l
    @JvmName(name = "getNavigationBarsIgnoringVisibility")
    @androidx.compose.runtime.q
    public static final qa x(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1990981160, i10, -1, "androidx.compose.foundation.layout.<get-navigationBarsIgnoringVisibility> (WindowInsets.android.kt:247)");
        }
        ja jaVarO = xa.f10671y.d(h0Var, 6).o();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jaVarO;
    }

    @o2
    public static /* synthetic */ void y(qa.a aVar, androidx.compose.runtime.h0 h0Var, int i10) {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 9244, key = -2026663876, startOffset = 9158)
    @qd.l
    @JvmName(name = "getSafeContent")
    @androidx.compose.runtime.q
    public static final qa z(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2026663876, i10, -1, "androidx.compose.foundation.layout.<get-safeContent> (WindowInsets.android.kt:226)");
        }
        qa qaVarP = xa.f10671y.d(h0Var, 6).p();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return qaVarP;
    }
}