package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import androidx.annotation.c1;

/* JADX INFO: compiled from: TintableImageSourceView.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public interface w {
    ColorStateList c();

    PorterDuff.Mode g();

    void h(ColorStateList colorStateList);

    void k(PorterDuff.Mode mode);
}