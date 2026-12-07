package androidx.media3.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import androidx.media3.common.text.a;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class SubtitleView extends FrameLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float f58034k = 0.0533f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float f58035l = 0.08f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f58036m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f58037n = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<androidx.media3.common.text.a> f58038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f58039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f58040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f58041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f58042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f58043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f58044g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f58045h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f58046i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private View f58047j;

    interface a {
        void a(List<androidx.media3.common.text.a> list, c cVar, float f10, int i10, float f11);
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public SubtitleView(Context context) {
        this(context, null);
    }

    private List<androidx.media3.common.text.a> a() {
        if (this.f58043f && this.f58044g) {
            return this.f58038a;
        }
        ArrayList arrayList = new ArrayList(this.f58038a.size());
        for (int i10 = 0; i10 < this.f58038a.size(); i10++) {
            arrayList.add(d(this.f58038a.get(i10)));
        }
        return arrayList;
    }

    private float b() {
        CaptioningManager captioningManager;
        if (isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private c c() {
        if (isInEditMode()) {
            return c.f58088m;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return (captioningManager == null || !captioningManager.isEnabled()) ? c.f58088m : c.a(captioningManager.getUserStyle());
    }

    private androidx.media3.common.text.a d(androidx.media3.common.text.a aVar) {
        a.c cVarA = aVar.a();
        if (!this.f58043f) {
            b1.c(cVarA);
        } else if (!this.f58044g) {
            b1.d(cVarA);
        }
        return cVarA.a();
    }

    private void m(int i10, float f10) {
        this.f58040c = i10;
        this.f58041d = f10;
        r();
    }

    private <T extends View & a> void p(T t10) {
        removeView(this.f58047j);
        View view = this.f58047j;
        if (view instanceof WebViewSubtitleOutput) {
            ((WebViewSubtitleOutput) view).g();
        }
        this.f58047j = t10;
        this.f58046i = t10;
        addView(t10);
    }

    private void r() {
        this.f58046i.a(a(), this.f58039b, this.f58041d, this.f58040c, this.f58042e);
    }

    public void e(boolean z10) {
        this.f58044g = z10;
        r();
    }

    public void f(boolean z10) {
        this.f58043f = z10;
        r();
    }

    public void g(float f10) {
        this.f58042e = f10;
        r();
    }

    public void h(@androidx.annotation.q0 List<androidx.media3.common.text.a> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        this.f58038a = list;
        r();
    }

    public void i(@androidx.annotation.r int i10, float f10) {
        Context context = getContext();
        m(2, TypedValue.applyDimension(i10, f10, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }

    public void j(float f10) {
        m(0, f10);
    }

    public void k(float f10, boolean z10) {
        m(z10 ? 1 : 0, f10);
    }

    public void l(c cVar) {
        this.f58039b = cVar;
        r();
    }

    public void n() {
        l(c());
    }

    public void o() {
        m(0, b() * 0.0533f);
    }

    public void q(int i10) {
        if (this.f58045h == i10) {
            return;
        }
        if (i10 == 1) {
            p(new CanvasSubtitleOutput(getContext(), null));
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException();
            }
            p(new WebViewSubtitleOutput(getContext(), null));
        }
        this.f58045h = i10;
    }

    public SubtitleView(Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f58038a = Collections.EMPTY_LIST;
        this.f58039b = c.f58088m;
        this.f58040c = 0;
        this.f58041d = 0.0533f;
        this.f58042e = 0.08f;
        this.f58043f = true;
        this.f58044g = true;
        CanvasSubtitleOutput canvasSubtitleOutput = new CanvasSubtitleOutput(context, null);
        this.f58046i = canvasSubtitleOutput;
        this.f58047j = canvasSubtitleOutput;
        addView(canvasSubtitleOutput);
        this.f58045h = 1;
    }
}