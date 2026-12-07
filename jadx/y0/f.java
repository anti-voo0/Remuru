package y0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.u0;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: LetterSpacingSpanPx.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0010"}, d2 = {"Ly0/f;", "Landroid/text/style/MetricAffectingSpan;", "", "letterSpacing", "<init>", "(F)V", "Landroid/text/TextPaint;", "", "b", "(Landroid/text/TextPaint;)V", "textPaint", "updateDrawState", "updateMeasureState", "a", "F", "()F", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class f extends MetricAffectingSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f119756b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f119757a;

    public f(@u0 float f10) {
        this.f119757a = f10;
    }

    private final void b(TextPaint textPaint) {
        float textScaleX = textPaint.getTextScaleX() * textPaint.getTextSize();
        if (textScaleX == 0.0f) {
            return;
        }
        textPaint.setLetterSpacing(this.f119757a / textScaleX);
    }

    public final float a() {
        return this.f119757a;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@qd.l TextPaint textPaint) {
        b(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(@qd.l TextPaint textPaint) {
        b(textPaint);
    }
}