package androidx.media3.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.media3.common.text.a;
import androidx.media3.ui.SubtitleView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class CanvasSubtitleOutput extends View implements SubtitleView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<y0> f57845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<androidx.media3.common.text.a> f57846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f57847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f57848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f57849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f57850f;

    public CanvasSubtitleOutput(Context context) {
        this(context, null);
    }

    private static androidx.media3.common.text.a b(androidx.media3.common.text.a aVar) {
        a.c cVarA = aVar.a();
        cVarA.x(-3.4028235E38f);
        cVarA.y(Integer.MIN_VALUE);
        cVarA.C(null);
        if (aVar.f48702f == 0) {
            cVarA.u(1.0f - aVar.f48701e, 0);
        } else {
            cVarA.u((-aVar.f48701e) - 1.0f, 1);
        }
        int i10 = aVar.f48703g;
        if (i10 == 0) {
            cVarA.v(2);
        } else if (i10 == 2) {
            cVarA.v(0);
        }
        return cVarA.a();
    }

    @Override // androidx.media3.ui.SubtitleView.a
    public void a(List<androidx.media3.common.text.a> list, c cVar, float f10, int i10, float f11) {
        this.f57846b = list;
        this.f57849e = cVar;
        this.f57848d = f10;
        this.f57847c = i10;
        this.f57850f = f11;
        while (this.f57845a.size() < list.size()) {
            this.f57845a.add(new y0(getContext()));
        }
        invalidate();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List<androidx.media3.common.text.a> list = this.f57846b;
        if (list.isEmpty()) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int paddingBottom = height - getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i10 = paddingBottom - paddingTop;
        float f10 = b1.f(this.f57847c, this.f57848d, height, i10);
        if (f10 <= 0.0f) {
            return;
        }
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            androidx.media3.common.text.a aVarB = list.get(i11);
            if (aVarB.f48712p != Integer.MIN_VALUE) {
                aVarB = b(aVarB);
            }
            this.f57845a.get(i11).b(aVarB, this.f57849e, f10, b1.f(aVarB.f48710n, aVarB.f48711o, height, i10), this.f57850f, canvas, paddingLeft, paddingTop, width, paddingBottom);
        }
    }

    public CanvasSubtitleOutput(Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f57845a = new ArrayList();
        this.f57846b = Collections.EMPTY_LIST;
        this.f57847c = 0;
        this.f57848d = 0.0533f;
        this.f57849e = c.f58088m;
        this.f57850f = 0.08f;
    }
}