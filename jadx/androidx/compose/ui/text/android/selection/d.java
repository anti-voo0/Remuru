package androidx.compose.ui.text.android.selection;

import android.text.TextPaint;
import androidx.annotation.x0;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import qd.l;

/* JADX INFO: compiled from: SegmentFinder.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/text/android/selection/d;", "Landroidx/compose/ui/text/android/selection/b;", "", "text", "Landroid/text/TextPaint;", "textPaint", "<init>", "(Ljava/lang/CharSequence;Landroid/text/TextPaint;)V", "", "offset", "f", "(I)I", "e", "d", "Ljava/lang/CharSequence;", "Landroid/text/TextPaint;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@x0(29)
@y0(parameters = 0)
public final class d extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f36278f = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final CharSequence f36279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final TextPaint f36280e;

    public d(@l CharSequence charSequence, @l TextPaint textPaint) {
        this.f36279d = charSequence;
        this.f36280e = textPaint;
    }

    @Override // androidx.compose.ui.text.android.selection.b
    public int e(int i10) {
        TextPaint textPaint = this.f36280e;
        CharSequence charSequence = this.f36279d;
        return c.a(textPaint, charSequence, 0, charSequence.length(), false, i10, 0);
    }

    @Override // androidx.compose.ui.text.android.selection.b
    public int f(int i10) {
        TextPaint textPaint = this.f36280e;
        CharSequence charSequence = this.f36279d;
        return c.a(textPaint, charSequence, 0, charSequence.length(), false, i10, 2);
    }
}