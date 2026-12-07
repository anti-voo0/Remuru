package androidx.media3.ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import java.util.Objects;

/* JADX INFO: compiled from: SubtitlePainter.java */
/* JADX INFO: loaded from: classes3.dex */
final class y0 {
    private static final String K = "SubtitlePainter";
    private static final float L = 0.125f;
    private int A;
    private int B;
    private int C;
    private int D;
    private StaticLayout E;
    private StaticLayout F;
    private int G;
    private int H;
    private int I;
    private Rect J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f58566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f58567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f58568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f58569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f58570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TextPaint f58571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f58572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f58573h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private CharSequence f58574i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    private Layout.Alignment f58575j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    private Bitmap f58576k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f58577l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f58578m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f58579n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f58580o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f58581p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f58582q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f58583r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f58584s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f58585t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f58586u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f58587v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f58588w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f58589x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f58590y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f58591z;

    public y0(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f58570e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f58569d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f58566a = fRound;
        this.f58567b = fRound;
        this.f58568c = fRound;
        TextPaint textPaint = new TextPaint();
        this.f58571f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f58572g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f58573h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    private static boolean a(@androidx.annotation.q0 CharSequence charSequence, @androidx.annotation.q0 CharSequence charSequence2) {
        if (charSequence != charSequence2) {
            return charSequence != null && charSequence.equals(charSequence2);
        }
        return true;
    }

    @xc.m({"cueBitmap", "bitmapRect"})
    private void c(Canvas canvas) {
        canvas.drawBitmap(this.f58576k, (Rect) null, this.J, this.f58573h);
    }

    private void d(Canvas canvas, boolean z10) {
        if (z10) {
            e(canvas);
            return;
        }
        this.J.getClass();
        this.f58576k.getClass();
        c(canvas);
    }

    private void e(Canvas canvas) {
        Canvas canvas2;
        StaticLayout staticLayout = this.E;
        StaticLayout staticLayout2 = this.F;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.G, this.H);
        if (Color.alpha(this.f58586u) > 0) {
            this.f58572g.setColor(this.f58586u);
            canvas2 = canvas;
            canvas2.drawRect(-this.I, 0.0f, staticLayout.getWidth() + this.I, staticLayout.getHeight(), this.f58572g);
        } else {
            canvas2 = canvas;
        }
        int i10 = this.f58588w;
        if (i10 == 1) {
            this.f58571f.setStrokeJoin(Paint.Join.ROUND);
            this.f58571f.setStrokeWidth(this.f58566a);
            this.f58571f.setColor(this.f58587v);
            this.f58571f.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas2);
        } else if (i10 == 2) {
            TextPaint textPaint = this.f58571f;
            float f10 = this.f58567b;
            float f11 = this.f58568c;
            textPaint.setShadowLayer(f10, f11, f11, this.f58587v);
        } else if (i10 == 3 || i10 == 4) {
            boolean z10 = i10 == 3;
            int i11 = z10 ? -1 : this.f58587v;
            int i12 = z10 ? this.f58587v : -1;
            float f12 = this.f58567b / 2.0f;
            this.f58571f.setColor(this.f58584s);
            this.f58571f.setStyle(Paint.Style.FILL);
            float f13 = -f12;
            this.f58571f.setShadowLayer(this.f58567b, f13, f13, i11);
            staticLayout2.draw(canvas2);
            this.f58571f.setShadowLayer(this.f58567b, f12, f12, i12);
        }
        this.f58571f.setColor(this.f58584s);
        this.f58571f.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas2);
        this.f58571f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas2.restoreToCount(iSave);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    @xc.m({"cueBitmap"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void f() {
        int iRound;
        float f10;
        int i10;
        float f11;
        Bitmap bitmap = this.f58576k;
        int i11 = this.C;
        int i12 = this.A;
        int i13 = this.D;
        int i14 = this.B;
        float f12 = i11 - i12;
        float f13 = (this.f58580o * f12) + i12;
        float f14 = i13 - i14;
        float f15 = (this.f58577l * f14) + i14;
        int iRound2 = Math.round(f12 * this.f58582q);
        float f16 = this.f58583r;
        if (f16 != -3.4028235E38f) {
            iRound = Math.round(f14 * f16);
        } else {
            iRound = Math.round((bitmap.getHeight() / bitmap.getWidth()) * iRound2);
        }
        int i15 = this.f58581p;
        if (i15 != 2) {
            if (i15 == 1) {
                f10 = iRound2 / 2;
            }
            int iRound3 = Math.round(f13);
            i10 = this.f58579n;
            if (i10 == 2) {
                if (i10 == 1) {
                    f11 = iRound / 2;
                }
                int iRound4 = Math.round(f15);
                this.J = new Rect(iRound3, iRound4, iRound2 + iRound3, iRound + iRound4);
            }
            f11 = iRound;
            f15 -= f11;
            int iRound42 = Math.round(f15);
            this.J = new Rect(iRound3, iRound42, iRound2 + iRound3, iRound + iRound42);
        }
        f10 = iRound2;
        f13 -= f10;
        int iRound32 = Math.round(f13);
        i10 = this.f58579n;
        if (i10 == 2) {
        }
        f15 -= f11;
        int iRound422 = Math.round(f15);
        this.J = new Rect(iRound32, iRound422, iRound2 + iRound32, iRound + iRound422);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019d  */
    @xc.m({"cueText"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void g() {
        int iMax;
        int iMin;
        int iRound;
        int i10;
        int i11;
        CharSequence charSequence = this.f58574i;
        SpannableStringBuilder spannableStringBuilder = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(this.f58574i);
        int i12 = this.C - this.A;
        int i13 = this.D - this.B;
        this.f58571f.setTextSize(this.f58589x);
        int i14 = (int) ((this.f58589x * L) + 0.5f);
        int i15 = i14 * 2;
        int i16 = i12 - i15;
        float f10 = this.f58582q;
        float f11 = -3.4028235E38f;
        if (f10 != -3.4028235E38f) {
            i16 = (int) (i16 * f10);
        }
        int i17 = i16;
        String str = "SubtitlePainter";
        if (i17 <= 0) {
            androidx.media3.common.util.c0.n("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        if (this.f58590y > 0.0f) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) this.f58590y), 0, spannableStringBuilder.length(), 16711680);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        if (this.f58588w == 1) {
            ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ForegroundColorSpan.class);
            int length = foregroundColorSpanArr.length;
            int i18 = 0;
            while (i18 < length) {
                spannableStringBuilder2.removeSpan(foregroundColorSpanArr[i18]);
                i18++;
                f11 = f11;
            }
        }
        float f12 = f11;
        if (Color.alpha(this.f58585t) > 0) {
            int i19 = this.f58588w;
            if (i19 == 0 || i19 == 2) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f58585t), 0, spannableStringBuilder.length(), 16711680);
            } else {
                spannableStringBuilder2.setSpan(new BackgroundColorSpan(this.f58585t), 0, spannableStringBuilder2.length(), 16711680);
            }
        }
        Layout.Alignment alignment = this.f58575j;
        if (alignment == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        Layout.Alignment alignment2 = alignment;
        StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, this.f58571f, i17, alignment2, this.f58569d, this.f58570e, true);
        this.E = staticLayout;
        int height = staticLayout.getHeight();
        int lineCount = this.E.getLineCount();
        int iMax2 = 0;
        int i20 = 0;
        while (i20 < lineCount) {
            iMax2 = Math.max((int) Math.ceil(this.E.getLineWidth(i20)), iMax2);
            i20++;
            str = str;
        }
        String str2 = str;
        if (this.f58582q == f12 || iMax2 >= i17) {
            i17 = iMax2;
        }
        int i21 = i17 + i15;
        float f13 = this.f58580o;
        if (f13 != f12) {
            int iRound2 = Math.round(i12 * f13);
            int i22 = this.A;
            int i23 = iRound2 + i22;
            int i24 = this.f58581p;
            if (i24 == 1) {
                i23 = ((i23 * 2) - i21) / 2;
            } else if (i24 == 2) {
                i23 -= i21;
            }
            iMax = Math.max(i23, i22);
            iMin = Math.min(i21 + iMax, this.C);
        } else {
            iMax = ((i12 - i21) / 2) + this.A;
            iMin = iMax + i21;
        }
        int i25 = iMin - iMax;
        if (i25 <= 0) {
            androidx.media3.common.util.c0.n(str2, "Skipped drawing subtitle cue (invalid horizontal positioning)");
            return;
        }
        float f14 = this.f58577l;
        if (f14 == f12) {
            iRound = (this.D - height) - ((int) (i13 * this.f58591z));
        } else if (this.f58578m == 0) {
            iRound = Math.round(i13 * f14) + this.B;
            int i26 = this.f58579n;
            if (i26 == 2) {
                iRound -= height;
            } else if (i26 == 1) {
                iRound = ((iRound * 2) - height) / 2;
            }
            i10 = iRound + height;
            i11 = this.D;
            if (i10 > i11) {
                iRound = i11 - height;
            } else {
                int i27 = this.B;
                if (iRound < i27) {
                    iRound = i27;
                }
            }
        } else {
            int lineBottom = this.E.getLineBottom(0) - this.E.getLineTop(0);
            float f15 = this.f58577l;
            if (f15 >= 0.0f) {
                iRound = Math.round(f15 * lineBottom) + this.B;
                i10 = iRound + height;
                i11 = this.D;
                if (i10 > i11) {
                }
            } else {
                iRound = Math.round((f15 + 1.0f) * lineBottom) + this.D;
                iRound -= height;
                i10 = iRound + height;
                i11 = this.D;
                if (i10 > i11) {
                }
            }
        }
        this.E = new StaticLayout(spannableStringBuilder, this.f58571f, i25, alignment2, this.f58569d, this.f58570e, true);
        this.F = new StaticLayout(spannableStringBuilder2, this.f58571f, i25, alignment2, this.f58569d, this.f58570e, true);
        this.G = iMax;
        this.H = iRound;
        this.I = i14;
    }

    public void b(androidx.media3.common.text.a aVar, c cVar, float f10, float f11, float f12, Canvas canvas, int i10, int i11, int i12, int i13) {
        int i14;
        boolean z10 = aVar.f48700d == null;
        if (!z10) {
            i14 = -16777216;
        } else if (TextUtils.isEmpty(aVar.f48697a)) {
            return;
        } else {
            i14 = aVar.f48708l ? aVar.f48709m : cVar.f58091c;
        }
        if (a(this.f58574i, aVar.f48697a) && Objects.equals(this.f58575j, aVar.f48698b) && this.f58576k == aVar.f48700d && this.f58577l == aVar.f48701e && this.f58578m == aVar.f48702f && Integer.valueOf(this.f58579n).equals(Integer.valueOf(aVar.f48703g)) && this.f58580o == aVar.f48704h && Integer.valueOf(this.f58581p).equals(Integer.valueOf(aVar.f48705i)) && this.f58582q == aVar.f48706j && this.f58583r == aVar.f48707k && this.f58584s == cVar.f58089a && this.f58585t == cVar.f58090b && this.f58586u == i14 && this.f58588w == cVar.f58092d && this.f58587v == cVar.f58093e && Objects.equals(this.f58571f.getTypeface(), cVar.f58094f) && this.f58589x == f10 && this.f58590y == f11 && this.f58591z == f12 && this.A == i10 && this.B == i11 && this.C == i12 && this.D == i13) {
            d(canvas, z10);
            return;
        }
        this.f58574i = b.a(aVar.f48697a) ? b.b(aVar.f48697a) : aVar.f48697a;
        this.f58575j = aVar.f48698b;
        this.f58576k = aVar.f48700d;
        this.f58577l = aVar.f48701e;
        this.f58578m = aVar.f48702f;
        this.f58579n = aVar.f48703g;
        this.f58580o = aVar.f48704h;
        this.f58581p = aVar.f48705i;
        this.f58582q = aVar.f48706j;
        this.f58583r = aVar.f48707k;
        this.f58584s = cVar.f58089a;
        this.f58585t = cVar.f58090b;
        this.f58586u = i14;
        this.f58588w = cVar.f58092d;
        this.f58587v = cVar.f58093e;
        this.f58571f.setTypeface(cVar.f58094f);
        this.f58589x = f10;
        this.f58590y = f11;
        this.f58591z = f12;
        this.A = i10;
        this.B = i11;
        this.C = i12;
        this.D = i13;
        if (z10) {
            this.f58574i.getClass();
            g();
        } else {
            this.f58576k.getClass();
            f();
        }
        d(canvas, z10);
    }
}