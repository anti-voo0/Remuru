package y0;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.unit.b0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PlaceholderSpan.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0001\u0018\u0000 :2\u00020\u0001:\u0001#BA\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fB9\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u000fJ;\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0017¢\u0006\u0004\b\u0018\u0010\u0019JY\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010$R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010&R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010$R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010$R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b'\u0010,R$\u00101\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u00168\u0006@BX\u0086.¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b#\u00100R$\u00103\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u00048F@BX\u0086\u000e¢\u0006\f\n\u0004\b2\u0010&\u001a\u0004\b(\u0010,R$\u00105\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u00048F@BX\u0086\u000e¢\u0006\f\n\u0004\b4\u0010&\u001a\u0004\b%\u0010,R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006;"}, d2 = {"Ly0/j;", "Landroid/text/style/ReplacementSpan;", "", "width", "", "widthUnit", "height", "heightUnit", "widthAsSpInPx", "heightAsSpInPx", "verticalAlign", "<init>", "(FIFIFFI)V", "Landroidx/compose/ui/unit/e;", "density", "(FIFILandroidx/compose/ui/unit/e;I)V", "Landroid/graphics/Paint;", "paint", "", "text", "start", "end", "Landroid/graphics/Paint$FontMetricsInt;", "fm", "getSize", "(Landroid/graphics/Paint;Ljava/lang/CharSequence;IILandroid/graphics/Paint$FontMetricsInt;)I", "Landroid/graphics/Canvas;", "canvas", "x", "top", "y", "bottom", "", "draw", "(Landroid/graphics/Canvas;Ljava/lang/CharSequence;IIFIIILandroid/graphics/Paint;)V", "a", "F", "b", "I", "c", "d", "e", "f", "g", "()I", "value", "h", "Landroid/graphics/Paint$FontMetricsInt;", "()Landroid/graphics/Paint$FontMetricsInt;", "fontMetrics", "i", "widthPx", "j", "heightPx", "", "k", "Z", "isLaidOut", "l", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nPlaceholderSpan.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaceholderSpan.android.kt\nandroidx/compose/ui/text/android/style/PlaceholderSpan\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,229:1\n1#2:230\n81#3,4:231\n81#3,4:235\n118#3,4:239\n*S KotlinDebug\n*F\n+ 1 PlaceholderSpan.android.kt\nandroidx/compose/ui/text/android/style/PlaceholderSpan\n*L\n130#1:231,4\n138#1:235,4\n156#1:239,4\n*E\n"})
public final class j extends ReplacementSpan {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    public static final a f119774l = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f119775m = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f119776n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f119777o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f119778p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f119779q = 3;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f119780r = 4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f119781s = 5;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f119782t = 6;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f119783u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f119784v = 1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f119785w = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f119786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f119787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f119788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f119789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f119790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f119791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f119792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Paint.FontMetricsInt f119793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f119794i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f119795j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f119796k;

    /* JADX INFO: compiled from: PlaceholderSpan.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0002\u0010\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006¨\u0006\u0012"}, d2 = {"Ly0/j$a;", "", "<init>", "()V", "", "ALIGN_ABOVE_BASELINE", "I", "ALIGN_TOP", "ALIGN_BOTTOM", "ALIGN_CENTER", "ALIGN_TEXT_TOP", "ALIGN_TEXT_BOTTOM", "ALIGN_TEXT_CENTER", "UNIT_SP", "UNIT_EM", "UNIT_UNSPECIFIED", "b", "a", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: y0.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PlaceholderSpan.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ly0/j$a$a;", "", "<init>", "()V", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Retention(RetentionPolicy.SOURCE)
        @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
        public @interface InterfaceC1340a {
        }

        /* JADX INFO: compiled from: PlaceholderSpan.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ly0/j$a$b;", "", "<init>", "()V", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Retention(RetentionPolicy.SOURCE)
        @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
        public @interface b {
        }

        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private j(float f10, int i10, float f11, int i11, float f12, float f13, int i12) {
        this.f119786a = f10;
        this.f119787b = i10;
        this.f119788c = f11;
        this.f119789d = i11;
        this.f119790e = f12;
        this.f119791f = f13;
        this.f119792g = i12;
    }

    @qd.l
    public final Paint.FontMetricsInt a() {
        Paint.FontMetricsInt fontMetricsInt = this.f119793h;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        Intrinsics.S("fontMetrics");
        throw null;
    }

    public final int b() {
        if (!this.f119796k) {
            z0.a.g("PlaceholderSpan is not laid out yet.");
        }
        return this.f119795j;
    }

    public final int c() {
        return this.f119792g;
    }

    public final int d() {
        if (!this.f119796k) {
            z0.a.g("PlaceholderSpan is not laid out yet.");
        }
        return this.f119794i;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@qd.l Canvas canvas, @qd.m CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, @qd.l Paint paint) {
    }

    @Override // android.text.style.ReplacementSpan
    @SuppressLint({"DocumentExceptions"})
    public int getSize(@qd.l Paint paint, @qd.m CharSequence charSequence, int i10, int i11, @qd.m Paint.FontMetricsInt fontMetricsInt) {
        float f10;
        float f11;
        this.f119796k = true;
        float textSize = paint.getTextSize();
        this.f119793h = paint.getFontMetricsInt();
        if (!(a().descent > a().ascent)) {
            z0.a.e("Invalid fontMetrics: line height can not be negative.");
        }
        int i12 = this.f119787b;
        if (i12 == 0) {
            f10 = this.f119790e;
        } else {
            if (i12 != 1) {
                z0.a.f("Unsupported unit.");
                throw new KotlinNothingValueException();
            }
            f10 = this.f119786a * textSize;
        }
        this.f119794i = k.a(f10);
        int i13 = this.f119789d;
        if (i13 == 0) {
            f11 = this.f119791f;
        } else {
            if (i13 != 1) {
                z0.a.f("Unsupported unit.");
                throw new KotlinNothingValueException();
            }
            f11 = this.f119788c * textSize;
        }
        this.f119795j = k.a(f11);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = a().ascent;
            fontMetricsInt.descent = a().descent;
            fontMetricsInt.leading = a().leading;
            switch (this.f119792g) {
                case 0:
                    if (fontMetricsInt.ascent > (-b())) {
                        fontMetricsInt.ascent = -b();
                    }
                    break;
                case 1:
                case 4:
                    if (b() + fontMetricsInt.ascent > fontMetricsInt.descent) {
                        fontMetricsInt.descent = b() + fontMetricsInt.ascent;
                    }
                    break;
                case 2:
                case 5:
                    if (fontMetricsInt.ascent > fontMetricsInt.descent - b()) {
                        fontMetricsInt.ascent = fontMetricsInt.descent - b();
                    }
                    break;
                case 3:
                case 6:
                    if (fontMetricsInt.descent - fontMetricsInt.ascent < b()) {
                        int iB = fontMetricsInt.ascent - ((b() - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
                        fontMetricsInt.ascent = iB;
                        fontMetricsInt.descent = b() + iB;
                    }
                    break;
                default:
                    z0.a.e("Unknown verticalAlign.");
                    break;
            }
            fontMetricsInt.top = Math.min(a().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(a().bottom, fontMetricsInt.descent);
        }
        return d();
    }

    public j(float f10, int i10, float f11, int i11, @qd.l androidx.compose.ui.unit.e eVar, int i12) {
        this(f10, i10, f11, i11, i10 == 0 ? eVar.s8(b0.v(4294967296L, f10)) : 0.0f, i11 == 0 ? eVar.s8(b0.v(4294967296L, f11)) : 0.0f, i12);
    }
}