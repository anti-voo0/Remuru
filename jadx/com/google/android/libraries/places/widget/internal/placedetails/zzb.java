package com.google.android.libraries.places.widget.internal.placedetails;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.h1;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.R;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzb extends RecyclerView.o {

    @l
    private final Drawable zza;

    public zzb(@l Context context, @h1 int i10) {
        Intrinsics.p(context, "context");
        Drawable drawable = context.getResources().getDrawable(R.drawable.about_tab_horizontal_divider, new ContextThemeWrapper(context, i10).getTheme());
        Intrinsics.o(drawable, "getDrawable(...)");
        this.zza = drawable;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void getItemOffsets(@l Rect outRect, @l View view, @l RecyclerView parent, @l RecyclerView.a0 state) {
        Intrinsics.p(outRect, "outRect");
        Intrinsics.p(view, "view");
        Intrinsics.p(parent, "parent");
        Intrinsics.p(state, "state");
        int iW0 = parent.w0(view);
        RecyclerView.h hVarT0 = parent.t0();
        zzl zzlVar = hVarT0 instanceof zzl ? (zzl) hVarT0 : null;
        if (zzlVar == null || !zzlVar.zza(iW0)) {
            return;
        }
        outRect.bottom = this.zza.getIntrinsicHeight();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onDraw(@l Canvas c10, @l RecyclerView parent, @l RecyclerView.a0 state) {
        Intrinsics.p(c10, "c");
        Intrinsics.p(parent, "parent");
        Intrinsics.p(state, "state");
        if (parent.t0() == null) {
            return;
        }
        int paddingLeft = parent.getPaddingLeft();
        int width = parent.getWidth() - parent.getPaddingRight();
        int childCount = parent.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = parent.getChildAt(i10);
            int iW0 = parent.w0(childAt);
            if (iW0 != -1) {
                RecyclerView.h hVarT0 = parent.t0();
                zzl zzlVar = hVarT0 instanceof zzl ? (zzl) hVarT0 : null;
                if (zzlVar != null && zzlVar.zza(iW0)) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    Intrinsics.n(layoutParams, "null cannot be cast to non-null type android.support.v7.widget.RecyclerView.LayoutParams");
                    int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) layoutParams)).bottomMargin;
                    Drawable drawable = this.zza;
                    drawable.setBounds(paddingLeft, bottom, width, drawable.getIntrinsicHeight() + bottom);
                    drawable.draw(c10);
                }
            }
        }
    }
}