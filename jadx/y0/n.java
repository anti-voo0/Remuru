package y0;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextDecorationSpan.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\f\u0010\u000f¨\u0006\u0010"}, d2 = {"Ly0/n;", "Landroid/text/style/CharacterStyle;", "", "isUnderlineText", "isStrikethroughText", "<init>", "(ZZ)V", "Landroid/text/TextPaint;", "textPaint", "", "updateDrawState", "(Landroid/text/TextPaint;)V", "a", "Z", "b", "()Z", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class n extends CharacterStyle {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f119804c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f119805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f119806b;

    public n(boolean z10, boolean z11) {
        this.f119805a = z10;
        this.f119806b = z11;
    }

    public final boolean a() {
        return this.f119806b;
    }

    public final boolean b() {
        return this.f119805a;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@qd.l TextPaint textPaint) {
        textPaint.setUnderlineText(this.f119805a);
        textPaint.setStrikeThruText(this.f119806b);
    }
}