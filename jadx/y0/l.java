package y0;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: ShadowSpan.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Ly0/l;", "Landroid/text/style/CharacterStyle;", "", "color", "", "offsetX", "offsetY", "radius", "<init>", "(IFFF)V", "Landroid/text/TextPaint;", "tp", "", "updateDrawState", "(Landroid/text/TextPaint;)V", "a", "I", "()I", "b", "F", "()F", "c", "d", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class l extends CharacterStyle {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f119797e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f119798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f119799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f119800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f119801d;

    public l(int i10, float f10, float f11, float f12) {
        this.f119798a = i10;
        this.f119799b = f10;
        this.f119800c = f11;
        this.f119801d = f12;
    }

    public final int a() {
        return this.f119798a;
    }

    public final float b() {
        return this.f119799b;
    }

    public final float c() {
        return this.f119800c;
    }

    public final float d() {
        return this.f119801d;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@qd.l TextPaint textPaint) {
        textPaint.setShadowLayer(this.f119801d, this.f119799b, this.f119800c, this.f119798a);
    }
}