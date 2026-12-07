package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.annotation.l1;

/* JADX INFO: loaded from: classes2.dex */
public class ContentLoadingProgressBar extends ProgressBar {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f44364g = 500;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f44365h = 500;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f44366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f44367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f44368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f44369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Runnable f44370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Runnable f44371f;

    public ContentLoadingProgressBar(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void c(ContentLoadingProgressBar contentLoadingProgressBar) {
        contentLoadingProgressBar.f44368c = false;
        if (contentLoadingProgressBar.f44369d) {
            return;
        }
        contentLoadingProgressBar.f44366a = System.currentTimeMillis();
        contentLoadingProgressBar.setVisibility(0);
    }

    public static /* synthetic */ void d(ContentLoadingProgressBar contentLoadingProgressBar) {
        contentLoadingProgressBar.f44367b = false;
        contentLoadingProgressBar.f44366a = -1L;
        contentLoadingProgressBar.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @l1
    public void f() {
        this.f44369d = true;
        removeCallbacks(this.f44371f);
        this.f44368c = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = this.f44366a;
        long j11 = jCurrentTimeMillis - j10;
        if (j11 >= 500 || j10 == -1) {
            setVisibility(8);
        } else {
            if (this.f44367b) {
                return;
            }
            postDelayed(this.f44370e, 500 - j11);
            this.f44367b = true;
        }
    }

    private void g() {
        removeCallbacks(this.f44370e);
        removeCallbacks(this.f44371f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @l1
    public void i() {
        this.f44366a = -1L;
        this.f44369d = false;
        removeCallbacks(this.f44370e);
        this.f44367b = false;
        if (this.f44368c) {
            return;
        }
        postDelayed(this.f44371f, 500L);
        this.f44368c = true;
    }

    public void e() {
        post(new Runnable() { // from class: androidx.core.widget.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f44447a.f();
            }
        });
    }

    public void h() {
        post(new Runnable() { // from class: androidx.core.widget.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f44446a.i();
            }
        });
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        g();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g();
    }

    public ContentLoadingProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f44366a = -1L;
        this.f44367b = false;
        this.f44368c = false;
        this.f44369d = false;
        this.f44370e = new Runnable() { // from class: androidx.core.widget.e
            @Override // java.lang.Runnable
            public final void run() {
                ContentLoadingProgressBar.d(this.f44444a);
            }
        };
        this.f44371f = new Runnable() { // from class: androidx.core.widget.f
            @Override // java.lang.Runnable
            public final void run() {
                ContentLoadingProgressBar.c(this.f44445a);
            }
        };
    }
}