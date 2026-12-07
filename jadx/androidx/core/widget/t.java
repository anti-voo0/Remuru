package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import androidx.annotation.c1;

/* JADX INFO: compiled from: TintableCheckedTextView.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public interface t {
    PorterDuff.Mode a();

    ColorStateList b();

    void d(PorterDuff.Mode mode);

    void e(ColorStateList colorStateList);
}