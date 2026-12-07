package androidx.compose.ui.text.android;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: StaticLayoutFactory.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b,\b\u0002\u0018\u00002\u00020\u0001B·\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0004\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0004\u0012\u0006\u0010\u001a\u001a\u00020\u0004\u0012\u0006\u0010\u001b\u001a\u00020\u0004\u0012\u0006\u0010\u001c\u001a\u00020\u0004\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b0\u0010)R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b\"\u00107R\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b8\u0010'\u001a\u0004\b9\u0010)R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b*\u0010<R\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b=\u0010'\u001a\u0004\b,\u0010)R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\u0014\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bB\u0010?\u001a\u0004\bB\u0010AR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u0010'\u001a\u0004\b8\u0010)R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b9\u0010C\u001a\u0004\b5\u0010DR\u0017\u0010\u0018\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b.\u0010C\u001a\u0004\bE\u0010DR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bF\u0010'\u001a\u0004\b&\u0010)R\u0017\u0010\u001a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010'\u001a\u0004\b=\u0010)R\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010'\u001a\u0004\b>\u0010)R\u0017\u0010\u001c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u0010'\u001a\u0004\b1\u0010)R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bE\u0010G\u001a\u0004\b:\u0010HR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b0\u0010G\u001a\u0004\bF\u0010H¨\u0006I"}, d2 = {"Landroidx/compose/ui/text/android/k1;", "", "", "text", "", "start", "end", "Landroid/text/TextPaint;", "paint", "width", "Landroid/text/TextDirectionHeuristic;", "textDir", "Landroid/text/Layout$Alignment;", "alignment", "maxLines", "Landroid/text/TextUtils$TruncateAt;", "ellipsize", "ellipsizedWidth", "", "lineSpacingMultiplier", "lineSpacingExtra", "justificationMode", "", "includePadding", "useFallbackLineSpacing", "breakStrategy", "lineBreakStyle", "lineBreakWordStyle", "hyphenationFrequency", "", "leftIndents", "rightIndents", "<init>", "(Ljava/lang/CharSequence;IILandroid/text/TextPaint;ILandroid/text/TextDirectionHeuristic;Landroid/text/Layout$Alignment;ILandroid/text/TextUtils$TruncateAt;IFFIZZIIII[I[I)V", "a", "Ljava/lang/CharSequence;", "r", "()Ljava/lang/CharSequence;", "b", "I", "q", "()I", "c", "e", "d", "Landroid/text/TextPaint;", "o", "()Landroid/text/TextPaint;", "u", "f", "Landroid/text/TextDirectionHeuristic;", "s", "()Landroid/text/TextDirectionHeuristic;", "g", "Landroid/text/Layout$Alignment;", "()Landroid/text/Layout$Alignment;", "h", "n", "i", "Landroid/text/TextUtils$TruncateAt;", "()Landroid/text/TextUtils$TruncateAt;", "j", "k", "F", "m", "()F", "l", "Z", "()Z", "t", "p", "[I", "()[I", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStaticLayoutFactory.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StaticLayoutFactory.android.kt\nandroidx/compose/ui/text/android/StaticLayoutParams\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,358:1\n118#2,4:359\n118#2,4:363\n118#2,4:367\n118#2,4:371\n118#2,4:375\n118#2,4:379\n*S KotlinDebug\n*F\n+ 1 StaticLayoutFactory.android.kt\nandroidx/compose/ui/text/android/StaticLayoutParams\n*L\n143#1:359,4\n144#1:363,4\n145#1:367,4\n146#1:371,4\n147#1:375,4\n148#1:379,4\n*E\n"})
final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final CharSequence f36209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f36210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f36211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final TextPaint f36212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f36213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final TextDirectionHeuristic f36214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Layout.Alignment f36215g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f36216h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private final TextUtils.TruncateAt f36217i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f36218j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f36219k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f36220l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f36221m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f36222n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f36223o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f36224p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f36225q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f36226r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f36227s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.m
    private final int[] f36228t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.m
    private final int[] f36229u;

    public k1(@qd.l CharSequence charSequence, int i10, int i11, @qd.l TextPaint textPaint, int i12, @qd.l TextDirectionHeuristic textDirectionHeuristic, @qd.l Layout.Alignment alignment, int i13, @qd.m TextUtils.TruncateAt truncateAt, int i14, float f10, float f11, int i15, boolean z10, boolean z11, int i16, int i17, int i18, int i19, @qd.m int[] iArr, @qd.m int[] iArr2) {
        this.f36209a = charSequence;
        this.f36210b = i10;
        this.f36211c = i11;
        this.f36212d = textPaint;
        this.f36213e = i12;
        this.f36214f = textDirectionHeuristic;
        this.f36215g = alignment;
        this.f36216h = i13;
        this.f36217i = truncateAt;
        this.f36218j = i14;
        this.f36219k = f10;
        this.f36220l = f11;
        this.f36221m = i15;
        this.f36222n = z10;
        this.f36223o = z11;
        this.f36224p = i16;
        this.f36225q = i17;
        this.f36226r = i18;
        this.f36227s = i19;
        this.f36228t = iArr;
        this.f36229u = iArr2;
        if (!(i10 >= 0 && i10 <= i11)) {
            z0.a.e("invalid start value");
        }
        if (!(i11 >= 0 && i11 <= charSequence.length())) {
            z0.a.e("invalid end value");
        }
        if (!(i13 >= 0)) {
            z0.a.e("invalid maxLines value");
        }
        if (!(i12 >= 0)) {
            z0.a.e("invalid width value");
        }
        if (!(i14 >= 0)) {
            z0.a.e("invalid ellipsizedWidth value");
        }
        if (f10 >= 0.0f) {
            return;
        }
        z0.a.e("invalid lineSpacingMultiplier value");
    }

    @qd.l
    public final Layout.Alignment a() {
        return this.f36215g;
    }

    public final int b() {
        return this.f36224p;
    }

    @qd.m
    public final TextUtils.TruncateAt c() {
        return this.f36217i;
    }

    public final int d() {
        return this.f36218j;
    }

    public final int e() {
        return this.f36211c;
    }

    public final int f() {
        return this.f36227s;
    }

    public final boolean g() {
        return this.f36222n;
    }

    public final int h() {
        return this.f36221m;
    }

    @qd.m
    public final int[] i() {
        return this.f36228t;
    }

    public final int j() {
        return this.f36225q;
    }

    public final int k() {
        return this.f36226r;
    }

    public final float l() {
        return this.f36220l;
    }

    public final float m() {
        return this.f36219k;
    }

    public final int n() {
        return this.f36216h;
    }

    @qd.l
    public final TextPaint o() {
        return this.f36212d;
    }

    @qd.m
    public final int[] p() {
        return this.f36229u;
    }

    public final int q() {
        return this.f36210b;
    }

    @qd.l
    public final CharSequence r() {
        return this.f36209a;
    }

    @qd.l
    public final TextDirectionHeuristic s() {
        return this.f36214f;
    }

    public final boolean t() {
        return this.f36223o;
    }

    public final int u() {
        return this.f36213e;
    }

    public /* synthetic */ k1(CharSequence charSequence, int i10, int i11, TextPaint textPaint, int i12, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i13, TextUtils.TruncateAt truncateAt, int i14, float f10, float f11, int i15, boolean z10, boolean z11, int i16, int i17, int i18, int i19, int[] iArr, int[] iArr2, int i20, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, (i20 & 2) != 0 ? 0 : i10, i11, textPaint, i12, textDirectionHeuristic, alignment, i13, truncateAt, i14, f10, f11, i15, z10, z11, i16, i17, i18, i19, iArr, iArr2);
    }
}