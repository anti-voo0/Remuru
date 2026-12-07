package androidx.compose.ui.text.android;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.compose.ui.text.style.j;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextLayout.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001BÅ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u000e\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\b\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b#\u0010!J\u0015\u0010$\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b$\u0010!J\u0015\u0010%\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b%\u0010!J\u0015\u0010&\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b&\u0010!J\u0015\u0010'\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b'\u0010!J\u0015\u0010(\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b(\u0010!J\u0015\u0010)\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b)\u0010!J\u0015\u0010*\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b*\u0010!J\u0015\u0010+\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b+\u0010!J\u0015\u0010,\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b.\u0010-J\u0015\u0010/\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b/\u0010-J\u0015\u00100\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b2\u0010-J\u0015\u00103\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b3\u0010-J\u0015\u00105\u001a\u00020\b2\u0006\u00104\u001a\u00020\b¢\u0006\u0004\b5\u0010-J\u001d\u00107\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u00106\u001a\u00020\u0004¢\u0006\u0004\b7\u00108J\u001f\u0010;\u001a\u00020\u00042\u0006\u00109\u001a\u00020\b2\b\b\u0002\u0010:\u001a\u00020\u000f¢\u0006\u0004\b;\u0010<J\u001f\u0010=\u001a\u00020\u00042\u0006\u00109\u001a\u00020\b2\b\b\u0002\u0010:\u001a\u00020\u000f¢\u0006\u0004\b=\u0010<J\u0015\u0010>\u001a\u00020\b2\u0006\u00109\u001a\u00020\b¢\u0006\u0004\b>\u0010-J\u0015\u0010?\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\b¢\u0006\u0004\b?\u00101J\u0015\u0010@\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b@\u0010-J%\u0010F\u001a\u00020E2\u0006\u0010A\u001a\u00020\b2\u0006\u0010B\u001a\u00020\b2\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bF\u0010GJ9\u0010M\u001a\u0004\u0018\u00010\u00182\u0006\u0010I\u001a\u00020H2\u0006\u0010J\u001a\u00020\b2\u0018\u0010L\u001a\u0014\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020\u000f0K¢\u0006\u0004\bM\u0010NJ\u001f\u0010Q\u001a\u00020E2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010P\u001a\u00020OH\u0000¢\u0006\u0004\bQ\u0010RJ-\u0010V\u001a\u00020E2\u0006\u0010S\u001a\u00020\b2\u0006\u0010T\u001a\u00020\b2\u0006\u0010P\u001a\u00020O2\u0006\u0010U\u001a\u00020\b¢\u0006\u0004\bV\u0010WJ\u0015\u0010X\u001a\u00020H2\u0006\u00109\u001a\u00020\b¢\u0006\u0004\bX\u0010YJ\u0015\u0010\\\u001a\u00020E2\u0006\u0010[\u001a\u00020Z¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\u000fH\u0000¢\u0006\u0004\b^\u0010_R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bV\u0010`\u001a\u0004\ba\u0010bR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010cR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010_R\u0017\u0010\u0011\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bg\u0010e\u001a\u0004\bh\u0010_R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bX\u0010i\u001a\u0004\bj\u0010kR\u0017\u0010m\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bl\u0010e\u001a\u0004\bl\u0010_R\u0018\u0010p\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010oR \u0010x\u001a\u00020q8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\br\u0010s\u0012\u0004\bv\u0010w\u001a\u0004\bt\u0010uR\u0017\u0010{\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010@\u001a\u0004\by\u0010zR \u0010~\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bf\u0010@\u0012\u0004\b}\u0010w\u001a\u0004\b|\u0010zR \u0010\u007f\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bt\u0010@\u0012\u0004\bg\u0010w\u001a\u0004\bd\u0010zR\u0016\u0010\u0081\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bv\u0010\u0080\u0001R\u0017\u0010\u0083\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0080\u0001R\u0015\u0010\u0084\u0001\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010eR\u0019\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010\u0086\u0001R\u0015\u0010\u0088\u0001\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010@R \u0010\u008c\u0001\u001a\f\u0012\u0005\u0012\u00030\u008a\u0001\u0018\u00010\u0089\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b&\u0010\u008b\u0001R\u0016\u0010I\u001a\u00030\u008d\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\by\u0010\u008e\u0001R\u001b\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b)\u0010\u0090\u0001R\u0018\u0010\u0093\u0001\u001a\u00030\u008f\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0082\u0001\u0010\u0092\u0001R\u0014\u0010\u0095\u0001\u001a\u00020\u00048F¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0094\u0001R\u0014\u0010\u0097\u0001\u001a\u00020\u00048F¢\u0006\b\u001a\u0006\b\u0096\u0001\u0010\u0094\u0001R\u0014\u0010\u009a\u0001\u001a\u00020n8F¢\u0006\b\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0014\u0010\u009d\u0001\u001a\u00020\u00028F¢\u0006\b\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0012\u0010\u009e\u0001\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\br\u0010z¨\u0006\u009f\u0001"}, d2 = {"Landroidx/compose/ui/text/android/n1;", "", "", "charSequence", "", "width", "Landroid/text/TextPaint;", "textPaint", "", "alignment", "Landroid/text/TextUtils$TruncateAt;", "ellipsize", "textDirectionHeuristic", "lineSpacingMultiplier", "lineSpacingExtra", "", "includePadding", "fallbackLineSpacing", "maxLines", "breakStrategy", "lineBreakStyle", "lineBreakWordStyle", "hyphenationFrequency", "justificationMode", "", "leftIndents", "rightIndents", "Landroidx/compose/ui/text/android/l0;", "layoutIntrinsics", "<init>", "(Ljava/lang/CharSequence;FLandroid/text/TextPaint;ILandroid/text/TextUtils$TruncateAt;IFFZZIIIIII[I[ILandroidx/compose/ui/text/android/l0;)V", "line", "i", "(I)F", "lineIndex", "z", "A", "C", "q", "o", "p", "s", "y", "E", "B", "(I)I", "v", "D", "V", "(I)Z", "u", "t", "vertical", "x", "horizontal", "H", "(IF)I", "offset", "upstream", "J", "(IZ)F", "M", "w", "W", "I", "start", "end", "Landroid/graphics/Path;", "dest", "", "O", "(IILandroid/graphics/Path;)V", "Landroid/graphics/RectF;", "rect", "granularity", "Lkotlin/Function2;", "inclusionStrategy", "L", "(Landroid/graphics/RectF;ILkotlin/jvm/functions/Function2;)[I", "", "array", "b", "(I[F)V", "startOffset", "endOffset", "arrayStart", "a", "(II[FI)V", "e", "(I)Landroid/graphics/RectF;", "Landroid/graphics/Canvas;", "canvas", "X", "(Landroid/graphics/Canvas;)V", "U", "()Z", "Landroid/text/TextPaint;", "Q", "()Landroid/text/TextPaint;", "Landroid/text/TextUtils$TruncateAt;", "c", "Z", "j", "d", "g", "Landroidx/compose/ui/text/android/l0;", "n", "()Landroidx/compose/ui/text/android/l0;", "f", "didExceedMaxLines", "Landroidx/compose/ui/text/android/selection/i;", "Landroidx/compose/ui/text/android/selection/i;", "backingWordIterator", "Landroid/text/Layout;", "h", "Landroid/text/Layout;", "k", "()Landroid/text/Layout;", "l", "()V", "layout", "r", "()I", "lineCount", "R", "S", "topPadding", "bottomPadding", "F", "leftPadding", "m", "rightPadding", "isBoringLayout", "Landroid/graphics/Paint$FontMetricsInt;", "Landroid/graphics/Paint$FontMetricsInt;", "lastLineFontMetrics", "lastLineExtra", "", "Ly0/h;", "[Ly0/h;", "lineHeightSpans", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "Landroidx/compose/ui/text/android/j0;", "Landroidx/compose/ui/text/android/j0;", "backingLayoutHelper", "()Landroidx/compose/ui/text/android/j0;", "layoutHelper", "()F", "maxIntrinsicWidth", "G", "minIntrinsicWidth", "T", "()Landroidx/compose/ui/text/android/selection/i;", "wordIterator", "P", "()Ljava/lang/CharSequence;", "text", "height", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextLayout.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayout.android.kt\nandroidx/compose/ui/text/android/TextLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n+ 4 TextAndroidCanvas.android.kt\nandroidx/compose/ui/text/android/TextAndroidCanvas\n*L\n1#1,1158:1\n1#2:1159\n118#3,4:1160\n118#3,4:1164\n118#3,4:1168\n118#3,4:1172\n118#3,4:1176\n118#3,4:1180\n55#4,7:1184\n*S KotlinDebug\n*F\n+ 1 TextLayout.android.kt\nandroidx/compose/ui/text/android/TextLayout\n*L\n630#1:1160,4\n697#1:1164,4\n698#1:1168,4\n701#1:1172,4\n704#1:1176,4\n711#1:1180,4\n819#1:1184,7\n*E\n"})
public final class n1 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f36250t = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final TextPaint f36251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final TextUtils.TruncateAt f36252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f36253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f36254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final l0 f36255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f36256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.text.android.selection.i f36257g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Layout f36258h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f36259i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f36260j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f36261k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f36262l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f36263m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f36264n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.m
    private final Paint.FontMetricsInt f36265o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f36266p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private final y0.h[] f36267q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final Rect f36268r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private j0 f36269s;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012c  */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v5, types: [int] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [int] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v5, types: [int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n1(@qd.l CharSequence charSequence, float f10, @qd.l TextPaint textPaint, int i10, @qd.m TextUtils.TruncateAt truncateAt, int i11, float f11, @androidx.annotation.u0 float f12, boolean z10, boolean z11, int i12, int i13, int i14, int i15, int i16, int i17, @qd.m int[] iArr, @qd.m int[] iArr2, @qd.l l0 l0Var) {
        boolean z12;
        int i18;
        boolean z13;
        TextDirectionHeuristic textDirectionHeuristic;
        TextPaint textPaint2;
        Layout layoutA;
        boolean z14;
        boolean z15;
        long jA;
        y0.h hVar;
        y0.h hVar2;
        this.f36251a = textPaint;
        this.f36252b = truncateAt;
        this.f36253c = z10;
        this.f36254d = z11;
        this.f36255e = l0Var;
        this.f36268r = new Rect();
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicL = p1.l(i11);
        Layout.Alignment alignmentA = l1.f36240a.a(i10);
        boolean z16 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, y0.a.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsC = l0Var.c();
            double d10 = f10;
            int iCeil = (int) Math.ceil(d10);
            if (metricsC == null || l0Var.g() > f10 || z16) {
                z12 = true;
                this.f36264n = false;
                i18 = i12;
                z13 = false;
                textDirectionHeuristic = textDirectionHeuristicL;
                textPaint2 = textPaint;
                layoutA = g1.f36161a.a(charSequence, textPaint2, iCeil, 0, charSequence.length(), textDirectionHeuristic, alignmentA, i18, truncateAt, (int) Math.ceil(d10), f11, f12, i17, z10, z11, i13, i14, i15, i16, iArr, iArr2);
            } else {
                z12 = true;
                this.f36264n = true;
                layoutA = k.f36206a.a(charSequence, textPaint, iCeil, metricsC, alignmentA, z10, z11, truncateAt, iCeil);
                textPaint2 = textPaint;
                i18 = i12;
                textDirectionHeuristic = textDirectionHeuristicL;
                z13 = false;
            }
            this.f36258h = layoutA;
            Trace.endSection();
            int iMin = Math.min(layoutA.getLineCount(), i18);
            this.f36259i = iMin;
            int i19 = iMin - 1;
            this.f36256f = (iMin >= i18 && (layoutA.getEllipsisCount(i19) > 0 || layoutA.getLineEnd(i19) != charSequence.length())) ? z12 : z13;
            y0.h[] hVarArrI = p1.i(this);
            this.f36267q = hVarArrI;
            if (hVarArrI == null || (hVar2 = (y0.h) ArraysKt.Fc(hVarArrI)) == null) {
                z14 = z13;
            } else if (hVar2.h()) {
                int iG = hVar2.g();
                j.c.f37034b.getClass();
                boolean z17 = iG == j.c.f37037e ? z12 : z13;
                z14 = z17;
            }
            if (hVarArrI == null || (hVar = (y0.h) ArraysKt.Fc(hVarArrI)) == null || !hVar.i()) {
                z15 = z13;
            } else {
                int iG2 = hVar.g();
                j.c.f37034b.getClass();
                if (iG2 == j.c.f37037e) {
                    z15 = z12;
                }
            }
            if (z14 && z15) {
                jA = p1.f36271b;
            } else {
                long jM = p1.m(this);
                jA = p1.a(z14 ? z13 : (int) (jM >> 32), z15 ? z13 : (int) (jM & 4294967295L));
            }
            long jH = hVarArrI != null ? p1.h(hVarArrI) : p1.f36271b;
            this.f36260j = Math.max((int) (jA >> 32), (int) (jH >> 32));
            this.f36261k = Math.max((int) (jA & 4294967295L), (int) (4294967295L & jH));
            Paint.FontMetricsInt fontMetricsIntG = p1.g(this, textPaint2, textDirectionHeuristic, hVarArrI);
            this.f36266p = fontMetricsIntG != null ? fontMetricsIntG.bottom - ((int) y(i19)) : z13;
            this.f36265o = fontMetricsIntG;
            this.f36262l = y0.d.b(layoutA, i19, null, 2, null);
            this.f36263m = y0.d.d(layoutA, i19, null, 2, null);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public static /* synthetic */ float K(n1 n1Var, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return n1Var.J(i10, z10);
    }

    public static /* synthetic */ float N(n1 n1Var, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return n1Var.M(i10, z10);
    }

    @androidx.annotation.m1
    public static /* synthetic */ void S() {
    }

    @androidx.annotation.m1
    public static /* synthetic */ void d() {
    }

    private final float i(int i10) {
        if (i10 == this.f36259i - 1) {
            return this.f36262l + this.f36263m;
        }
        return 0.0f;
    }

    @androidx.annotation.m1
    public static /* synthetic */ void l() {
    }

    private final j0 m() {
        j0 j0Var = this.f36269s;
        if (j0Var != null) {
            Intrinsics.m(j0Var);
            return j0Var;
        }
        j0 j0Var2 = new j0(this.f36258h);
        this.f36269s = j0Var2;
        return j0Var2;
    }

    public final float A(int i10) {
        return this.f36258h.getLineRight(i10) + (i10 == this.f36259i + (-1) ? this.f36263m : 0.0f);
    }

    public final int B(int i10) {
        return this.f36258h.getLineStart(i10);
    }

    public final float C(int i10) {
        return this.f36258h.getLineTop(i10) + (i10 == 0 ? 0 : this.f36260j);
    }

    public final int D(int i10) {
        if (!p1.n(this.f36258h, i10) || this.f36252b != TextUtils.TruncateAt.END) {
            return m().f(i10);
        }
        return this.f36258h.getEllipsisStart(i10) + this.f36258h.getLineStart(i10);
    }

    public final float E(int i10) {
        return this.f36258h.getLineWidth(i10);
    }

    public final float F() {
        return this.f36255e.g();
    }

    public final float G() {
        return this.f36255e.h();
    }

    public final int H(int i10, float f10) {
        return this.f36258h.getOffsetForHorizontal(i10, ((-1) * i(i10)) + f10);
    }

    public final int I(int i10) {
        return this.f36258h.getParagraphDirection(i10);
    }

    public final float J(int i10, boolean z10) {
        return m().c(i10, true, z10) + i(this.f36258h.getLineForOffset(i10));
    }

    @qd.m
    public final int[] L(@qd.l RectF rectF, int i10, @qd.l Function2<? super RectF, ? super RectF, Boolean> function2) {
        return Build.VERSION.SDK_INT >= 34 ? f.f36158a.c(this, rectF, i10, function2) : o1.d(this, this.f36258h, m(), rectF, i10, function2);
    }

    public final float M(int i10, boolean z10) {
        return m().c(i10, false, z10) + i(this.f36258h.getLineForOffset(i10));
    }

    public final void O(int i10, int i11, @qd.l Path path) {
        this.f36258h.getSelectionPath(i10, i11, path);
        if (this.f36260j == 0 || path.isEmpty()) {
            return;
        }
        path.offset(0.0f, this.f36260j);
    }

    @qd.l
    public final CharSequence P() {
        return this.f36258h.getText();
    }

    @qd.l
    public final TextPaint Q() {
        return this.f36251a;
    }

    public final int R() {
        return this.f36260j;
    }

    @qd.l
    public final androidx.compose.ui.text.android.selection.i T() {
        androidx.compose.ui.text.android.selection.i iVar = this.f36257g;
        if (iVar != null) {
            return iVar;
        }
        androidx.compose.ui.text.android.selection.i iVar2 = new androidx.compose.ui.text.android.selection.i(this.f36258h.getText(), 0, this.f36258h.getText().length(), this.f36251a.getTextLocale());
        this.f36257g = iVar2;
        return iVar2;
    }

    public final boolean U() {
        if (this.f36264n) {
            k kVar = k.f36206a;
            Layout layout = this.f36258h;
            Intrinsics.n(layout, "null cannot be cast to non-null type android.text.BoringLayout");
            return kVar.c((BoringLayout) layout);
        }
        g1 g1Var = g1.f36161a;
        Layout layout2 = this.f36258h;
        Intrinsics.n(layout2, "null cannot be cast to non-null type android.text.StaticLayout");
        return g1Var.c((StaticLayout) layout2, this.f36254d);
    }

    public final boolean V(int i10) {
        return p1.n(this.f36258h, i10);
    }

    public final boolean W(int i10) {
        return this.f36258h.isRtlCharAt(i10);
    }

    public final void X(@qd.l Canvas canvas) {
        if (canvas.getClipBounds(this.f36268r)) {
            int i10 = this.f36260j;
            if (i10 != 0) {
                canvas.translate(0.0f, i10);
            }
            ThreadLocal<m1> threadLocalJ = p1.j();
            m1 m1Var = threadLocalJ.get();
            if (m1Var == null) {
                m1Var = new m1();
                threadLocalJ.set(m1Var);
            }
            m1 m1Var2 = m1Var;
            m1Var2.d(canvas);
            try {
                this.f36258h.draw(m1Var2);
                m1Var2.d(null);
                int i11 = this.f36260j;
                if (i11 != 0) {
                    canvas.translate(0.0f, (-1) * i11);
                }
            } catch (Throwable th) {
                m1Var2.d(null);
                throw th;
            }
        }
    }

    public final void a(int i10, int i11, @qd.l float[] fArr, int i12) {
        float fE;
        float f10;
        int length = this.f36258h.getText().length();
        if (!(i10 >= 0)) {
            z0.a.e("startOffset must be > 0");
        }
        if (!(i10 < length)) {
            z0.a.e("startOffset must be less than text length");
        }
        if (!(i11 > i10)) {
            z0.a.e("endOffset must be greater than startOffset");
        }
        if (!(i11 <= length)) {
            z0.a.e("endOffset must be smaller or equal to text length");
        }
        if (!(fArr.length - i12 >= (i11 - i10) * 4)) {
            z0.a.e("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
        }
        int lineForOffset = this.f36258h.getLineForOffset(i10);
        int lineForOffset2 = this.f36258h.getLineForOffset(i11 - 1);
        e0 e0Var = new e0(this);
        if (lineForOffset > lineForOffset2) {
            return;
        }
        int i13 = lineForOffset;
        int i14 = i12;
        while (true) {
            int lineStart = this.f36258h.getLineStart(i13);
            int iV = v(i13);
            int iMin = Math.min(i11, iV);
            float fC = C(i13);
            float fQ = q(i13);
            boolean z10 = this.f36258h.getParagraphDirection(i13) == 1;
            for (int iMax = Math.max(i10, lineStart); iMax < iMin; iMax++) {
                boolean zIsRtlCharAt = this.f36258h.isRtlCharAt(iMax);
                if (z10 && !zIsRtlCharAt) {
                    fE = e0Var.c(iMax);
                    f10 = e0Var.d(iMax + 1);
                } else if (z10 && zIsRtlCharAt) {
                    f10 = e0Var.e(iMax);
                    fE = e0Var.f(iMax + 1);
                } else if (z10 || !zIsRtlCharAt) {
                    fE = e0Var.e(iMax);
                    f10 = e0Var.f(iMax + 1);
                } else {
                    f10 = e0Var.c(iMax);
                    fE = e0Var.d(iMax + 1);
                }
                fArr[i14] = fE;
                fArr[i14 + 1] = fC;
                fArr[i14 + 2] = f10;
                fArr[i14 + 3] = fQ;
                i14 += 4;
            }
            if (i13 == lineForOffset2) {
                return;
            } else {
                i13++;
            }
        }
    }

    public final void b(int i10, @qd.l float[] fArr) {
        float fE;
        float f10;
        int lineStart = this.f36258h.getLineStart(i10);
        int iV = v(i10);
        int i11 = 0;
        if (!(fArr.length >= (iV - lineStart) * 2)) {
            z0.a.e("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        e0 e0Var = new e0(this);
        boolean z10 = this.f36258h.getParagraphDirection(i10) == 1;
        while (lineStart < iV) {
            boolean zIsRtlCharAt = this.f36258h.isRtlCharAt(lineStart);
            if (z10 && !zIsRtlCharAt) {
                fE = e0Var.c(lineStart);
                f10 = e0Var.d(lineStart + 1);
            } else if (z10 && zIsRtlCharAt) {
                f10 = e0Var.e(lineStart);
                fE = e0Var.f(lineStart + 1);
            } else if (zIsRtlCharAt) {
                f10 = e0Var.c(lineStart);
                fE = e0Var.d(lineStart + 1);
            } else {
                fE = e0Var.e(lineStart);
                f10 = e0Var.f(lineStart + 1);
            }
            fArr[i11] = fE;
            fArr[i11 + 1] = f10;
            i11 += 2;
            lineStart++;
        }
    }

    public final int c() {
        return this.f36261k;
    }

    @qd.l
    public final RectF e(int i10) {
        float fM;
        float fM2;
        float fJ;
        float fJ2;
        int lineForOffset = this.f36258h.getLineForOffset(i10);
        float fC = C(lineForOffset);
        float fQ = q(lineForOffset);
        boolean z10 = this.f36258h.getParagraphDirection(lineForOffset) == 1;
        boolean zIsRtlCharAt = this.f36258h.isRtlCharAt(i10);
        if (!z10 || zIsRtlCharAt) {
            if (z10 && zIsRtlCharAt) {
                fJ = M(i10, false);
                fJ2 = M(i10 + 1, true);
            } else if (zIsRtlCharAt) {
                fJ = J(i10, false);
                fJ2 = J(i10 + 1, true);
            } else {
                fM = M(i10, false);
                fM2 = M(i10 + 1, true);
            }
            float f10 = fJ;
            fM = fJ2;
            fM2 = f10;
        } else {
            fM = J(i10, false);
            fM2 = J(i10 + 1, true);
        }
        return new RectF(fM, fC, fM2, fQ);
    }

    public final boolean f() {
        return this.f36256f;
    }

    public final boolean g() {
        return this.f36254d;
    }

    public final int h() {
        return (this.f36256f ? this.f36258h.getLineBottom(this.f36259i - 1) : this.f36258h.getHeight()) + this.f36260j + this.f36261k + this.f36266p;
    }

    public final boolean j() {
        return this.f36253c;
    }

    @qd.l
    public final Layout k() {
        return this.f36258h;
    }

    @qd.l
    public final l0 n() {
        return this.f36255e;
    }

    public final float o(int i10) {
        Paint.FontMetricsInt fontMetricsInt;
        return (i10 != this.f36259i + (-1) || (fontMetricsInt = this.f36265o) == null) ? this.f36258h.getLineAscent(i10) : fontMetricsInt.ascent;
    }

    public final float p(int i10) {
        return this.f36260j + ((i10 != this.f36259i + (-1) || this.f36265o == null) ? this.f36258h.getLineBaseline(i10) : C(i10) - this.f36265o.ascent);
    }

    public final float q(int i10) {
        if (i10 != this.f36259i - 1 || this.f36265o == null) {
            return this.f36260j + this.f36258h.getLineBottom(i10) + (i10 == this.f36259i + (-1) ? this.f36261k : 0);
        }
        return this.f36258h.getLineBottom(i10 - 1) + this.f36265o.bottom;
    }

    public final int r() {
        return this.f36259i;
    }

    public final float s(int i10) {
        Paint.FontMetricsInt fontMetricsInt;
        return (i10 != this.f36259i + (-1) || (fontMetricsInt = this.f36265o) == null) ? this.f36258h.getLineDescent(i10) : fontMetricsInt.descent;
    }

    public final int t(int i10) {
        return this.f36258h.getEllipsisCount(i10);
    }

    public final int u(int i10) {
        return this.f36258h.getEllipsisStart(i10);
    }

    public final int v(int i10) {
        return (p1.n(this.f36258h, i10) && this.f36252b == TextUtils.TruncateAt.END) ? this.f36258h.getText().length() : this.f36258h.getLineEnd(i10);
    }

    public final int w(int i10) {
        return this.f36258h.getLineForOffset(i10);
    }

    public final int x(int i10) {
        return this.f36258h.getLineForVertical(i10 - this.f36260j);
    }

    public final float y(int i10) {
        return q(i10) - C(i10);
    }

    public final float z(int i10) {
        return this.f36258h.getLineLeft(i10) + (i10 == this.f36259i + (-1) ? this.f36262l : 0.0f);
    }

    public /* synthetic */ n1(CharSequence charSequence, float f10, TextPaint textPaint, int i10, TextUtils.TruncateAt truncateAt, int i11, float f11, float f12, boolean z10, boolean z11, int i12, int i13, int i14, int i15, int i16, int i17, int[] iArr, int[] iArr2, l0 l0Var, int i18, DefaultConstructorMarker defaultConstructorMarker) {
        CharSequence charSequence2;
        TextPaint textPaint2;
        l0 l0Var2;
        int i19 = (i18 & 8) != 0 ? 0 : i10;
        TextUtils.TruncateAt truncateAt2 = (i18 & 16) != 0 ? null : truncateAt;
        int i20 = (i18 & 32) != 0 ? 2 : i11;
        float f13 = (i18 & 64) != 0 ? 1.0f : f11;
        float f14 = (i18 & 128) != 0 ? 0.0f : f12;
        boolean z12 = (i18 & 256) != 0 ? false : z10;
        boolean z13 = (i18 & 512) != 0 ? true : z11;
        int i21 = (i18 & 1024) != 0 ? Integer.MAX_VALUE : i12;
        int i22 = (i18 & 2048) != 0 ? 0 : i13;
        int i23 = (i18 & 4096) != 0 ? 0 : i14;
        int i24 = (i18 & 8192) != 0 ? 0 : i15;
        int i25 = (i18 & 16384) != 0 ? 0 : i16;
        int i26 = (32768 & i18) != 0 ? 0 : i17;
        int[] iArr3 = (65536 & i18) != 0 ? null : iArr;
        int[] iArr4 = (131072 & i18) != 0 ? null : iArr2;
        if ((i18 & 262144) != 0) {
            charSequence2 = charSequence;
            textPaint2 = textPaint;
            l0Var2 = new l0(charSequence2, textPaint2, i20);
        } else {
            charSequence2 = charSequence;
            textPaint2 = textPaint;
            l0Var2 = l0Var;
        }
        this(charSequence2, f10, textPaint2, i19, truncateAt2, i20, f13, f14, z12, z13, i21, i22, i23, i24, i25, i26, iArr3, iArr4, l0Var2);
    }
}