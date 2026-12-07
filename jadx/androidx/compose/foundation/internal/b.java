package androidx.compose.foundation.internal;

import android.text.Annotation;
import android.text.SpannableString;
import android.text.Spanned;
import androidx.compose.ui.platform.f1;
import androidx.compose.ui.platform.h1;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.z3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.m;

/* JADX INFO: compiled from: ClipboardUtils.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u001a\u001a\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0080@¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000H\u0080@¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\t\u001a\u00020\b*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u00020\b*\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000e\u001a\u00020\b*\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\r\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u0004H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0015\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017\"\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0017\"\u0014\u0010\u001a\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0017\"\u0014\u0010\u001b\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017\"\u0014\u0010\u001c\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017\"\u0014\u0010\u001d\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0002\u0010\u0017\"\u0014\u0010\u001e\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017\"\u0014\u0010 \u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017\"\u0014\u0010\"\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u0017\"\u0014\u0010$\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u0017\"\u0014\u0010&\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u0017\"\u0014\u0010(\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010\u0017\"\u0014\u0010*\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010\u0017\"\u0014\u0010,\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010\u0017\"\u0014\u0010.\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010\u0017\"\u0014\u00100\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010\u0017\"\u0014\u00102\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u0010\u0017\"\u0014\u00104\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u0010\u0017\"\u0014\u00106\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u0010\u0017\"\u0014\u00108\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u0010\u0017\"\u0014\u0010:\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b9\u0010\u0017\"\u0014\u0010>\u001a\u00020;8\u0002X\u0082T¢\u0006\u0006\n\u0004\b<\u0010=\"\u0014\u0010@\u001a\u00020;8\u0002X\u0082T¢\u0006\u0006\n\u0004\b?\u0010=\"\u0014\u0010B\u001a\u00020;8\u0002X\u0082T¢\u0006\u0006\n\u0004\bA\u0010=\"\u0014\u0010D\u001a\u00020;8\u0002X\u0082T¢\u0006\u0006\n\u0004\bC\u0010=\"\u0014\u0010F\u001a\u00020;8\u0002X\u0082T¢\u0006\u0006\n\u0004\bE\u0010=\"\u0014\u0010G\u001a\u00020;8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010=\"\u0014\u0010I\u001a\u00020;8\u0002X\u0082T¢\u0006\u0006\n\u0004\bH\u0010=\"\u0014\u0010K\u001a\u00020;8\u0002X\u0082T¢\u0006\u0006\n\u0004\bJ\u0010=\"\u0014\u0010M\u001a\u00020;8\u0002X\u0082T¢\u0006\u0006\n\u0004\bL\u0010=\"\u0014\u0010O\u001a\u00020;8\u0002X\u0082T¢\u0006\u0006\n\u0004\bN\u0010=\"\u0014\u0010Q\u001a\u00020;8\u0002X\u0082T¢\u0006\u0006\n\u0004\bP\u0010=\"\u0014\u0010S\u001a\u00020;8\u0002X\u0082T¢\u0006\u0006\n\u0004\bR\u0010=\"\u0014\u0010T\u001a\u00020;8\u0002X\u0082T¢\u0006\u0006\n\u0004\b=\u0010=¨\u0006U"}, d2 = {"Landroidx/compose/ui/platform/f1;", "", "g", "(Landroidx/compose/ui/platform/f1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/text/f;", "f", "h", "(Landroidx/compose/ui/text/f;)Landroidx/compose/ui/platform/f1;", "", "c", "(Landroidx/compose/ui/platform/f1;)Z", "Landroidx/compose/ui/platform/h1;", "d", "(Landroidx/compose/ui/platform/h1;)Z", "e", "", "b", "(Landroidx/compose/ui/text/f;)Ljava/lang/CharSequence;", "a", "(Ljava/lang/CharSequence;)Landroidx/compose/ui/text/f;", "Ljava/lang/String;", "PLAIN_TEXT_LABEL", "", "B", "UNIT_TYPE_UNSPECIFIED", "UNIT_TYPE_SP", "UNIT_TYPE_EM", "FONT_STYLE_NORMAL", "FONT_STYLE_ITALIC", "FONT_SYNTHESIS_NONE", "FONT_SYNTHESIS_ALL", "i", "FONT_SYNTHESIS_WEIGHT", "j", "FONT_SYNTHESIS_STYLE", "k", "COLOR_ID", "l", "FONT_SIZE_ID", "m", "FONT_WEIGHT_ID", "n", "FONT_STYLE_ID", "o", "FONT_SYNTHESIS_ID", "p", "FONT_FEATURE_SETTINGS_ID", "q", "LETTER_SPACING_ID", "r", "BASELINE_SHIFT_ID", "s", "TEXT_GEOMETRIC_TRANSFORM_ID", "t", "BACKGROUND_ID", "u", "TEXT_DECORATION_ID", "v", "SHADOW_ID", "", "w", "I", "BYTE_SIZE", "x", "INT_SIZE", "y", "FLOAT_SIZE", "z", "LONG_SIZE", "A", "COLOR_SIZE", "TEXT_UNIT_SIZE", "C", "FONT_WEIGHT_SIZE", "D", "FONT_STYLE_SIZE", "E", "FONT_SYNTHESIS_SIZE", "F", "BASELINE_SHIFT_SIZE", "G", "TEXT_GEOMETRIC_TRANSFORM_SIZE", "H", "TEXT_DECORATION_SIZE", "SHADOW_SIZE", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClipboardUtils.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClipboardUtils.android.kt\nandroidx/compose/foundation/internal/ClipboardUtils_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,571:1\n35#2,5:572\n*S KotlinDebug\n*F\n+ 1 ClipboardUtils.android.kt\nandroidx/compose/foundation/internal/ClipboardUtils_androidKt\n*L\n109#1:572,5\n*E\n"})
public final class b {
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
    private static final String f9625a = "plain text";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte f9626b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte f9627c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte f9628d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte f9629e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte f9630f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte f9631g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte f9632h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte f9633i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte f9634j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final byte f9635k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final byte f9636l = 2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final byte f9637m = 3;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final byte f9638n = 4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte f9639o = 5;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte f9640p = 6;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final byte f9641q = 7;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final byte f9642r = 8;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte f9643s = 9;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final byte f9644t = 10;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final byte f9645u = 11;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final byte f9646v = 12;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f9647w = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f9648x = 4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f9649y = 4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f9650z = 8;

    @m
    public static final androidx.compose.ui.text.f a(@m CharSequence charSequence) {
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
                    arrayList.add(new f.e(new c(annotation.getValue()).k(), spanned.getSpanStart(annotation), spanned.getSpanEnd(annotation)));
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
        e eVar = new e();
        List<f.e<z3>> listI = fVar.i();
        int size = listI.size();
        for (int i10 = 0; i10 < size; i10++) {
            f.e<z3> eVar2 = listI.get(i10);
            z3 z3VarA = eVar2.a();
            int iB = eVar2.b();
            int iC = eVar2.c();
            eVar.q();
            eVar.e(z3VarA);
            spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", eVar.p()), iB, iC, 33);
        }
        return spannableString;
    }

    public static final boolean c(@m f1 f1Var) {
        return a.a(f1Var);
    }

    public static final boolean d(@qd.l h1 h1Var) {
        return true;
    }

    public static final boolean e(@qd.l h1 h1Var) {
        return true;
    }

    @m
    public static final Object f(@qd.l f1 f1Var, @qd.l Continuation<? super androidx.compose.ui.text.f> continuation) {
        return a.c(f1Var);
    }

    @m
    public static final Object g(@qd.l f1 f1Var, @qd.l Continuation<? super String> continuation) {
        return a.d(f1Var);
    }

    @m
    public static final f1 h(@m androidx.compose.ui.text.f fVar) {
        return a.e(fVar);
    }
}