package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.c1;
import androidx.appcompat.widget.w0;

/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
public class FitWindowsFrameLayout extends FrameLayout implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private w0.a f2423a;

    public FitWindowsFrameLayout(@androidx.annotation.o0 Context context) {
        super(context);
    }

    @Override // androidx.appcompat.widget.w0
    public void a(w0.a aVar) {
        this.f2423a = aVar;
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        w0.a aVar = this.f2423a;
        if (aVar != null) {
            aVar.a(rect);
        }
        return super.fitSystemWindows(rect);
    }

    public FitWindowsFrameLayout(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}