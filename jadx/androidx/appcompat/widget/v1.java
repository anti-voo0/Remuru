package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: TintResources.java */
/* JADX INFO: loaded from: classes.dex */
class v1 extends k1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference<Context> f3075b;

    public v1(@androidx.annotation.o0 Context context, @androidx.annotation.o0 Resources resources) {
        super(resources);
        this.f3075b = new WeakReference<>(context);
    }

    @Override // androidx.appcompat.widget.k1, android.content.res.Resources
    public Drawable getDrawable(int i10) throws Resources.NotFoundException {
        Drawable drawableA = a(i10);
        Context context = this.f3075b.get();
        if (drawableA != null && context != null) {
            j1.h().x(context, i10, drawableA);
        }
        return drawableA;
    }
}