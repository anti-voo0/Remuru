package androidx.compose.ui.platform;

import android.content.ClipData;
import android.content.ClipDescription;
import android.text.Annotation;
import android.text.SpannableString;
import android.text.Spanned;
import androidx.compose.ui.text.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidClipboardManager.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\f\u001a\u00020\b*\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000f\"\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0002\u0010\u0012\"\u0014\u0010\u0015\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012\"\u0014\u0010\u0017\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012\"\u0014\u0010\u0019\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0012\"\u0014\u0010\u001b\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0012\"\u0014\u0010\u001d\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0012\"\u0014\u0010\u001f\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0012\"\u0014\u0010!\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u0012\"\u0014\u0010#\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u0012\"\u0014\u0010%\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u0012\"\u0014\u0010'\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u0012\"\u0014\u0010)\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010\u0012\"\u0014\u0010+\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010\u0012\"\u0014\u0010-\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010\u0012\"\u0014\u0010/\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010\u0012\"\u0014\u00101\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010\u0012\"\u0014\u00103\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u0010\u0012\"\u0014\u00105\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u0010\u0012\"\u0014\u00107\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u0010\u0012\"\u0014\u00109\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u0010\u0012\"\u0014\u0010=\u001a\u00020:8\u0002X\u0082T¢\u0006\u0006\n\u0004\b;\u0010<\"\u0014\u0010?\u001a\u00020:8\u0002X\u0082T¢\u0006\u0006\n\u0004\b>\u0010<\"\u0014\u0010A\u001a\u00020:8\u0002X\u0082T¢\u0006\u0006\n\u0004\b@\u0010<\"\u0014\u0010C\u001a\u00020:8\u0002X\u0082T¢\u0006\u0006\n\u0004\bB\u0010<\"\u0014\u0010E\u001a\u00020:8\u0002X\u0082T¢\u0006\u0006\n\u0004\bD\u0010<\"\u0014\u0010F\u001a\u00020:8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010<\"\u0014\u0010H\u001a\u00020:8\u0002X\u0082T¢\u0006\u0006\n\u0004\bG\u0010<\"\u0014\u0010J\u001a\u00020:8\u0002X\u0082T¢\u0006\u0006\n\u0004\bI\u0010<\"\u0014\u0010L\u001a\u00020:8\u0002X\u0082T¢\u0006\u0006\n\u0004\bK\u0010<\"\u0014\u0010N\u001a\u00020:8\u0002X\u0082T¢\u0006\u0006\n\u0004\bM\u0010<\"\u0014\u0010P\u001a\u00020:8\u0002X\u0082T¢\u0006\u0006\n\u0004\bO\u0010<\"\u0014\u0010R\u001a\u00020:8\u0002X\u0082T¢\u0006\u0006\n\u0004\bQ\u0010<\"\u0014\u0010S\u001a\u00020:8\u0002X\u0082T¢\u0006\u0006\n\u0004\b<\u0010<*\n\u0010U\"\u00020T2\u00020T¨\u0006V"}, d2 = {"Landroid/content/ClipData;", "Landroidx/compose/ui/platform/f1;", "c", "(Landroid/content/ClipData;)Landroidx/compose/ui/platform/f1;", "Landroid/content/ClipDescription;", "Landroidx/compose/ui/platform/g1;", "d", "(Landroid/content/ClipDescription;)Landroidx/compose/ui/platform/g1;", "", "Landroidx/compose/ui/text/f;", "a", "(Ljava/lang/CharSequence;)Landroidx/compose/ui/text/f;", "b", "(Landroidx/compose/ui/text/f;)Ljava/lang/CharSequence;", "", "Ljava/lang/String;", "PLAIN_TEXT_LABEL", "", "B", "UNIT_TYPE_UNSPECIFIED", "UNIT_TYPE_SP", "UNIT_TYPE_EM", "e", "FONT_STYLE_NORMAL", "f", "FONT_STYLE_ITALIC", "g", "FONT_SYNTHESIS_NONE", "h", "FONT_SYNTHESIS_ALL", "i", "FONT_SYNTHESIS_WEIGHT", "j", "FONT_SYNTHESIS_STYLE", "k", "COLOR_ID", "l", "FONT_SIZE_ID", "m", "FONT_WEIGHT_ID", "n", "FONT_STYLE_ID", "o", "FONT_SYNTHESIS_ID", "p", "FONT_FEATURE_SETTINGS_ID", "q", "LETTER_SPACING_ID", "r", "BASELINE_SHIFT_ID", "s", "TEXT_GEOMETRIC_TRANSFORM_ID", "t", "BACKGROUND_ID", "u", "TEXT_DECORATION_ID", "v", "SHADOW_ID", "", "w", "I", "BYTE_SIZE", "x", "INT_SIZE", "y", "FLOAT_SIZE", "z", "LONG_SIZE", "A", "COLOR_SIZE", "TEXT_UNIT_SIZE", "C", "FONT_WEIGHT_SIZE", "D", "FONT_STYLE_SIZE", "E", "FONT_SYNTHESIS_SIZE", "F", "BASELINE_SHIFT_SIZE", "G", "TEXT_GEOMETRIC_TRANSFORM_SIZE", "H", "TEXT_DECORATION_SIZE", "SHADOW_SIZE", "Landroid/content/ClipboardManager;", "NativeClipboard", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidClipboardManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidClipboardManager.android.kt\nandroidx/compose/ui/platform/AndroidClipboardManager_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,595:1\n35#2,5:596\n*S KotlinDebug\n*F\n+ 1 AndroidClipboardManager.android.kt\nandroidx/compose/ui/platform/AndroidClipboardManager_androidKt\n*L\n168#1:596,5\n*E\n"})
public final class g {
    private static final int A = 8;
    private static final int B = 5;
    private static final int C = 4;
    private static final int D = 1;
    private static final int E = 1;
    private static final int F = 4;
    private static final int G = 8;
    private static final int H = 4;
    private static final int I = 20;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f35277a = "plain text";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte f35278b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte f35279c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte f35280d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte f35281e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte f35282f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte f35283g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte f35284h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte f35285i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte f35286j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final byte f35287k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final byte f35288l = 2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final byte f35289m = 3;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final byte f35290n = 4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte f35291o = 5;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte f35292p = 6;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final byte f35293q = 7;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final byte f35294r = 8;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte f35295s = 9;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final byte f35296t = 10;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final byte f35297u = 11;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final byte f35298v = 12;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f35299w = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f35300x = 4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f35301y = 4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f35302z = 8;

    @qd.m
    public static final androidx.compose.ui.text.f a(@qd.m CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        if (!(charSequence instanceof Spanned)) {
            return new androidx.compose.ui.text.f(charSequence.toString(), null, 2, null);
        }
        Spanned spanned = (Spanned) charSequence;
        int i10 = 0;
        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, spanned.length(), Annotation.class);
        ArrayList arrayList = new ArrayList();
        int iOe = ArraysKt.Oe(annotationArr);
        if (iOe >= 0) {
            while (true) {
                Annotation annotation = annotationArr[i10];
                if (Intrinsics.g(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                    arrayList.add(new f.e(new q1(annotation.getValue()).k(), spanned.getSpanStart(annotation), spanned.getSpanEnd(annotation)));
                }
                if (i10 == iOe) {
                    break;
                }
                i10++;
            }
        }
        return new androidx.compose.ui.text.f(charSequence.toString(), arrayList, null, 4, null);
    }

    @qd.l
    public static final CharSequence b(@qd.l androidx.compose.ui.text.f fVar) {
        if (fVar.i().isEmpty()) {
            return fVar.m();
        }
        SpannableString spannableString = new SpannableString(fVar.m());
        z1 z1Var = new z1();
        List<f.e<androidx.compose.ui.text.z3>> listI = fVar.i();
        int size = listI.size();
        for (int i10 = 0; i10 < size; i10++) {
            f.e<androidx.compose.ui.text.z3> eVar = listI.get(i10);
            androidx.compose.ui.text.z3 z3VarA = eVar.a();
            int iB = eVar.b();
            int iC = eVar.c();
            z1Var.q();
            z1Var.e(z3VarA);
            spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", z1Var.p()), iB, iC, 33);
        }
        return spannableString;
    }

    @qd.l
    public static final f1 c(@qd.l ClipData clipData) {
        return new f1(clipData);
    }

    @qd.l
    public static final g1 d(@qd.l ClipDescription clipDescription) {
        return new g1(clipDescription);
    }
}