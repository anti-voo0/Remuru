package androidx.compose.foundation.style;

import androidx.compose.foundation.text.modifiers.u;
import androidx.compose.ui.graphics.c1;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.m4;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: StyleModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\u001a'\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a1\u0010\t\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0007\"\u00020\u0003H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001c\u0010\u000f\u001a\u00020\r*\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0082\b¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001c\u0010\u0013\u001a\u00020\u0011*\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0082\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a \u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0082\b¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001c\u0010\u001a\u001a\u00020\u0019*\u00020\u00192\u0006\u0010\u0016\u001a\u00020\rH\u0082\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0013\u0010\u001d\u001a\u00020\u0011*\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a/\u0010&\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\r2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010)\u001a\u00020!2\u0006\u0010(\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b)\u0010*\u001a\u001b\u0010+\u001a\u00020\u0019*\u00020\u00192\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b+\u0010\u001b\"\u0014\u0010/\u001a\u00020,8\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010.\"\u0014\u00100\u001a\u00020,8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000f\u0010.\"\u0019\u00103\u001a\u00020$*\u00020\r8Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102\"\u0019\u00105\u001a\u00020$*\u00020\r8Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00102¨\u00066"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/style/c0;", "styleState", "Landroidx/compose/foundation/style/k;", "style", "k", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/style/c0;Landroidx/compose/foundation/style/k;)Landroidx/compose/ui/g0;", "", "styles", "l", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/style/c0;[Landroidx/compose/foundation/style/k;)Landroidx/compose/ui/g0;", "j", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/style/c0;)Landroidx/compose/ui/g0;", "", "abs", "b", "(FF)F", "", "fallback", "n", "(FI)I", "max", "value", "c", "(II)I", "Lo0/a;", "h", "(JF)J", "Landroidx/compose/foundation/text/modifiers/u;", "o", "(I)I", "Landroidx/compose/ui/graphics/d4;", "targetPath", "Lo0/l;", "roundedRect", "strokeWidth", "", "fillArea", "e", "(Landroidx/compose/ui/graphics/d4;Lo0/l;FZ)Landroidx/compose/ui/graphics/d4;", "widthPx", "d", "(FLo0/l;)Lo0/l;", "i", "", "a", "Ljava/lang/String;", "StyleableWithNoStyles", "OuterNodeKey", "f", "(F)Z", "isSpecified", "g", "isUnspecified", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStyleModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleModifier.kt\nandroidx/compose/foundation/style/StyleModifierKt\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 4 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,994:1\n27#2:995\n23#2:999\n23#2:1009\n105#3:996\n48#4:997\n53#4:1000\n48#4:1007\n53#4:1010\n60#5:998\n70#5:1001\n53#5,3:1003\n60#5:1008\n70#5:1011\n53#5,3:1013\n33#6:1002\n33#6:1012\n1#7:1006\n*S KotlinDebug\n*F\n+ 1 StyleModifier.kt\nandroidx/compose/foundation/style/StyleModifierKt\n*L\n937#1:995\n948#1:999\n993#1:1009\n943#1:996\n948#1:997\n948#1:1000\n993#1:1007\n993#1:1010\n948#1:998\n948#1:1001\n948#1:1003,3\n993#1:1008\n993#1:1011\n993#1:1013,3\n948#1:1002\n993#1:1012\n*E\n"})
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f13010a = "The styleable() modifier must provide one or more 'style' parameter values. Calling it with no style parameter values has no effect.";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final String f13011b = "StyleOuterNode";

    private static final float b(float f10, float f11) {
        return Float.isNaN(f11) ? f10 : f10 + f11;
    }

    private static final int c(int i10, int i11) {
        if (i10 == Integer.MAX_VALUE) {
            return i10;
        }
        int i12 = i10 + i11;
        if (i12 < 0) {
            return 0;
        }
        return i12;
    }

    private static final o0.l d(float f10, o0.l lVar) {
        return new o0.l(f10, f10, lVar.v() - f10, lVar.p() - f10, i(lVar.t(), f10), i(lVar.u(), f10), i(lVar.o(), f10), i(lVar.n(), f10), null);
    }

    private static final d4 e(d4 d4Var, o0.l lVar, float f10, boolean z10) {
        d4Var.reset();
        d4.A(d4Var, lVar, null, 2, null);
        if (!z10) {
            d4 d4VarA = c1.a();
            d4.A(d4VarA, d(f10, lVar), null, 2, null);
            m4.f32758b.getClass();
            d4Var.V(d4Var, d4VarA, m4.f32759c);
        }
        return d4Var;
    }

    private static final boolean f(float f10) {
        return !Float.isNaN(f10);
    }

    private static final boolean g(float f10) {
        return Float.isNaN(f10);
    }

    private static final long h(long j10, float f10) {
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (j10 >> 32)) - f10);
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (j10 & 4294967295L)) - f10);
        return (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax2)) & 4294967295L);
    }

    private static final long i(long j10, float f10) {
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (j10 >> 32)) - f10);
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (j10 & 4294967295L)) - f10);
        return (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax2)) & 4294967295L);
    }

    @c
    @Deprecated(level = DeprecationLevel.ERROR, message = "The styleable() modifier must provide one or more 'style' parameter values. Calling it with no style parameter values has no effect.")
    @qd.l
    public static final androidx.compose.ui.g0 j(@qd.l androidx.compose.ui.g0 g0Var, @qd.m c0 c0Var) {
        throw new IllegalStateException("The styleable() modifier must provide one or more 'style' parameter values. Calling it with no style parameter values has no effect.");
    }

    @c
    @qd.l
    public static final androidx.compose.ui.g0 k(@qd.l androidx.compose.ui.g0 g0Var, @qd.m c0 c0Var, @qd.l k kVar) {
        return kVar == k.f12958a ? g0Var : g0Var.w3(new n(c0Var, kVar)).w3(o.f13003c);
    }

    @c
    @qd.l
    public static final androidx.compose.ui.g0 l(@qd.l androidx.compose.ui.g0 g0Var, @qd.m c0 c0Var, @qd.l k... kVarArr) {
        return k(g0Var, c0Var, r.c((k[]) Arrays.copyOf(kVarArr, kVarArr.length)));
    }

    public static /* synthetic */ androidx.compose.ui.g0 m(androidx.compose.ui.g0 g0Var, c0 c0Var, k kVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c0Var = null;
        }
        return k(g0Var, c0Var, kVar);
    }

    private static final int n(float f10, int i10) {
        return Float.isNaN(f10) ? i10 : Math.round(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(int i10) {
        u.a aVar = androidx.compose.foundation.text.modifiers.u.f14971b;
        aVar.getClass();
        if (i10 == androidx.compose.foundation.text.modifiers.u.f14972c) {
            return 32;
        }
        aVar.getClass();
        return i10 == androidx.compose.foundation.text.modifiers.u.f14973d ? 64 : 96;
    }
}