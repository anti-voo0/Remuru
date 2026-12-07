package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: ActionBarBackgroundDrawable.java */
/* JADX INFO: loaded from: classes.dex */
class c extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ActionBarContainer f2670a;

    /* JADX INFO: compiled from: ActionBarBackgroundDrawable.java */
    @androidx.annotation.x0(21)
    private static class a {
        private a() {
        }

        public static void a(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }
    }

    public c(ActionBarContainer actionBarContainer) {
        this.f2670a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@androidx.annotation.o0 Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f2670a;
        if (actionBarContainer.f2207h) {
            Drawable drawable = actionBarContainer.f2206g;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f2204e;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        ActionBarContainer actionBarContainer2 = this.f2670a;
        Drawable drawable3 = actionBarContainer2.f2205f;
        if (drawable3 == null || !actionBarContainer2.f2208i) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    @androidx.annotation.x0(21)
    public void getOutline(@androidx.annotation.o0 Outline outline) {
        ActionBarContainer actionBarContainer = this.f2670a;
        if (actionBarContainer.f2207h) {
            if (actionBarContainer.f2206g != null) {
                actionBarContainer.f2204e.getOutline(outline);
            }
        } else {
            Drawable drawable = actionBarContainer.f2204e;
            if (drawable != null) {
                drawable.getOutline(outline);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}