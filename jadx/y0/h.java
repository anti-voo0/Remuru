package y0;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import androidx.annotation.x;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.text.style.j;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LineHeightStyleSpan.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b!\b\u0001\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J?\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010 R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b'\u0010%R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010 \u001a\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010 R\u0016\u0010+\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010 R\u0016\u0010-\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010 R\u0016\u0010/\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010 R$\u00102\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b1\u0010 \u001a\u0004\b\"\u0010)R$\u00104\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b3\u0010 \u001a\u0004\b&\u0010)¨\u00065"}, d2 = {"Ly0/h;", "Landroid/text/style/LineHeightSpan;", "", "lineHeight", "", "startIndex", "endIndex", "", "trimFirstLineTop", "trimLastLineBottom", "topRatio", "Landroidx/compose/ui/text/style/j$c;", "mode", "<init>", "(FIIZZFILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroid/graphics/Paint$FontMetricsInt;", "fontMetricsInt", "", "a", "(Landroid/graphics/Paint$FontMetricsInt;)V", "", "text", "start", "end", "spanStartVertical", "chooseHeight", "(Ljava/lang/CharSequence;IIIILandroid/graphics/Paint$FontMetricsInt;)V", "b", "(IIZ)Ly0/h;", "F", "f", "()F", "I", "c", "d", "Z", "h", "()Z", "e", "i", "g", "()I", "firstAscent", "ascent", "j", "descent", "k", "lastDescent", "value", "l", "firstAscentDiff", "m", "lastDescentDiff", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLineHeightStyleSpan.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LineHeightStyleSpan.android.kt\nandroidx/compose/ui/text/android/style/LineHeightStyleSpan\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,193:1\n81#2,4:194\n*S KotlinDebug\n*F\n+ 1 LineHeightStyleSpan.android.kt\nandroidx/compose/ui/text/android/style/LineHeightStyleSpan\n*L\n72#1:194,4\n*E\n"})
public final class h implements LineHeightSpan {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f119760n = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f119761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f119762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f119763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f119764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f119765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f119766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f119767g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f119768h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f119769i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f119770j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f119771k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f119772l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f119773m;

    public /* synthetic */ h(float f10, int i10, int i11, boolean z10, boolean z11, @x(from = -1.0d, to = 1.0d) float f11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, i10, i11, z10, z11, f11, i12);
    }

    private final void a(Paint.FontMetricsInt fontMetricsInt) {
        int iCeil = (int) Math.ceil(this.f119761a);
        int iA = iCeil - i.a(fontMetricsInt);
        int i10 = this.f119767g;
        j.c.a aVar = j.c.f37034b;
        aVar.getClass();
        if (i10 == j.c.f37036d && iA <= 0) {
            int i11 = fontMetricsInt.ascent;
            this.f119769i = i11;
            int i12 = fontMetricsInt.descent;
            this.f119770j = i12;
            this.f119768h = i11;
            this.f119771k = i12;
            this.f119772l = 0;
            this.f119773m = 0;
            return;
        }
        float fAbs = this.f119766f;
        if (fAbs == -1.0f) {
            fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
        }
        int iCeil2 = fontMetricsInt.descent + ((int) (iA <= 0 ? Math.ceil(iA * fAbs) : Math.ceil((1.0f - fAbs) * iA)));
        this.f119770j = iCeil2;
        this.f119769i = iCeil2 - iCeil;
        int i13 = this.f119767g;
        aVar.getClass();
        if (i13 == j.c.f37035c || iA >= 0) {
            int i14 = this.f119764d ? fontMetricsInt.ascent : this.f119769i;
            this.f119768h = i14;
            int i15 = this.f119765e ? fontMetricsInt.descent : this.f119770j;
            this.f119771k = i15;
            this.f119772l = fontMetricsInt.ascent - i14;
            this.f119773m = i15 - fontMetricsInt.descent;
            return;
        }
        int i16 = this.f119767g;
        aVar.getClass();
        if (i16 == j.c.f37037e) {
            this.f119768h = this.f119764d ? Math.max(fontMetricsInt.ascent, this.f119769i) : Math.min(fontMetricsInt.ascent, this.f119769i);
            this.f119771k = this.f119765e ? Math.min(fontMetricsInt.descent, this.f119770j) : Math.max(fontMetricsInt.descent, this.f119770j);
            this.f119772l = 0;
            this.f119773m = 0;
        }
    }

    public static /* synthetic */ h c(h hVar, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            z10 = hVar.f119764d;
        }
        return hVar.b(i10, i11, z10);
    }

    @qd.l
    public final h b(int i10, int i11, boolean z10) {
        return new h(this.f119761a, i10, i11, z10, this.f119765e, this.f119766f, this.f119767g);
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(@qd.l CharSequence charSequence, int i10, int i11, int i12, int i13, @qd.l Paint.FontMetricsInt fontMetricsInt) {
        if (i.a(fontMetricsInt) <= 0) {
            return;
        }
        boolean z10 = i10 == this.f119762b;
        boolean z11 = i11 == this.f119763c;
        if (z10 && z11 && this.f119764d && this.f119765e) {
            int i14 = this.f119767g;
            j.c.f37034b.getClass();
            if (i14 != j.c.f37037e) {
                return;
            }
        }
        if (this.f119768h == Integer.MIN_VALUE) {
            a(fontMetricsInt);
        }
        fontMetricsInt.ascent = z10 ? this.f119768h : this.f119769i;
        fontMetricsInt.descent = z11 ? this.f119771k : this.f119770j;
    }

    public final int d() {
        return this.f119772l;
    }

    public final int e() {
        return this.f119773m;
    }

    public final float f() {
        return this.f119761a;
    }

    public final int g() {
        return this.f119767g;
    }

    public final boolean h() {
        return this.f119764d;
    }

    public final boolean i() {
        return this.f119765e;
    }

    private h(float f10, int i10, int i11, boolean z10, boolean z11, float f11, int i12) {
        this.f119761a = f10;
        this.f119762b = i10;
        this.f119763c = i11;
        this.f119764d = z10;
        this.f119765e = z11;
        this.f119766f = f11;
        this.f119767g = i12;
        this.f119768h = Integer.MIN_VALUE;
        this.f119769i = Integer.MIN_VALUE;
        this.f119770j = Integer.MIN_VALUE;
        this.f119771k = Integer.MIN_VALUE;
        if ((0.0f <= f11 && f11 <= 1.0f) || f11 == -1.0f) {
            return;
        }
        z0.a.g("topRatio should be in [0..1] range or -1");
    }
}