package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.c1;
import androidx.annotation.g0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;

/* JADX INFO: compiled from: TypefaceEmojiSpan.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY_GROUP})
@x0(19)
public final class t extends l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private static Paint f45707g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private TextPaint f45708f;

    public t(@o0 s sVar) {
        super(sVar);
    }

    @q0
    private TextPaint f(@q0 CharSequence charSequence, int i10, int i11, Paint paint) {
        if (!(charSequence instanceof Spanned)) {
            if (paint instanceof TextPaint) {
                return (TextPaint) paint;
            }
            return null;
        }
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i10, i11, CharacterStyle.class);
        if (characterStyleArr.length != 0) {
            if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                TextPaint textPaint = this.f45708f;
                if (textPaint == null) {
                    textPaint = new TextPaint();
                    this.f45708f = textPaint;
                }
                textPaint.set(paint);
                for (CharacterStyle characterStyle : characterStyleArr) {
                    if (!(characterStyle instanceof MetricAffectingSpan)) {
                        characterStyle.updateDrawState(textPaint);
                    }
                }
                return textPaint;
            }
        }
        if (paint instanceof TextPaint) {
            return (TextPaint) paint;
        }
        return null;
    }

    @o0
    private static Paint h() {
        if (f45707g == null) {
            TextPaint textPaint = new TextPaint();
            f45707g = textPaint;
            textPaint.setColor(g.c().g());
            f45707g.setStyle(Paint.Style.FILL);
        }
        return f45707g;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@o0 Canvas canvas, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, @g0(from = 0) int i10, @g0(from = 0) int i11, float f10, int i12, int i13, int i14, @o0 Paint paint) {
        TextPaint textPaintF = f(charSequence, i10, i11, paint);
        if (textPaintF != null && textPaintF.bgColor != 0) {
            g(canvas, textPaintF, f10, f10 + e(), i12, i14);
        }
        Paint paint2 = textPaintF;
        if (g.c().r()) {
            canvas.drawRect(f10, i12, f10 + e(), i14, h());
        }
        s sVarD = d();
        float f11 = i13;
        if (paint2 == null) {
            paint2 = paint;
        }
        sVarD.a(canvas, f10, f11, paint2);
    }

    void g(Canvas canvas, TextPaint textPaint, float f10, float f11, float f12, float f13) {
        int color = textPaint.getColor();
        Paint.Style style = textPaint.getStyle();
        textPaint.setColor(textPaint.bgColor);
        textPaint.setStyle(Paint.Style.FILL);
        canvas.drawRect(f10, f12, f11, f13, textPaint);
        textPaint.setStyle(style);
        textPaint.setColor(color);
    }
}