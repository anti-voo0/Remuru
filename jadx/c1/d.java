package c1;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.drawscope.i;
import androidx.compose.ui.graphics.drawscope.n;
import androidx.compose.ui.graphics.e4;
import androidx.compose.ui.graphics.x0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: DrawStyleSpan.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Lc1/d;", "Landroid/text/style/CharacterStyle;", "Landroid/text/style/UpdateAppearance;", "Landroidx/compose/ui/graphics/drawscope/i;", "drawStyle", "<init>", "(Landroidx/compose/ui/graphics/drawscope/i;)V", "Landroid/text/TextPaint;", "textPaint", "", "updateDrawState", "(Landroid/text/TextPaint;)V", "a", "Landroidx/compose/ui/graphics/drawscope/i;", "()Landroidx/compose/ui/graphics/drawscope/i;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class d extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f68543b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final i f68544a;

    public d(@l i iVar) {
        this.f68544a = iVar;
    }

    @l
    public final i a() {
        return this.f68544a;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@m TextPaint textPaint) {
        if (textPaint != null) {
            i iVar = this.f68544a;
            if (Intrinsics.g(iVar, androidx.compose.ui.graphics.drawscope.m.f32414b)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (!(iVar instanceof n)) {
                throw new NoWhenBranchMatchedException();
            }
            textPaint.setStyle(Paint.Style.STROKE);
            textPaint.setStrokeWidth(((n) this.f68544a).g());
            textPaint.setStrokeMiter(((n) this.f68544a).e());
            textPaint.setStrokeJoin(e.b(((n) this.f68544a).d()));
            textPaint.setStrokeCap(e.a(((n) this.f68544a).c()));
            e4 e4VarF = ((n) this.f68544a).f();
            textPaint.setPathEffect(e4VarF != null ? x0.e(e4VarF) : null);
        }
    }
}