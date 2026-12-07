package e;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import androidx.annotation.n;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.v;
import androidx.appcompat.widget.j1;
import androidx.core.content.e;

/* JADX INFO: compiled from: AppCompatResources.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private a() {
    }

    public static ColorStateList a(@o0 Context context, @n int i10) {
        return e.getColorStateList(context, i10);
    }

    @q0
    public static Drawable b(@o0 Context context, @v int i10) {
        return j1.h().j(context, i10);
    }
}