package com.google.android.libraries.places.internal;

import android.content.Context;
import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzol {
    public static final void zza(@l final View view, @l final View widget, @l final Context context, int i10, final int i11) {
        Intrinsics.p(view, "<this>");
        Intrinsics.p(widget, "widget");
        Intrinsics.p(context, "context");
        final int i12 = 48;
        widget.post(new Runnable(context, view, i12, i11, widget) { // from class: com.google.android.libraries.places.internal.zzoj
            private final /* synthetic */ Context zza;
            private final /* synthetic */ View zzb;
            private final /* synthetic */ int zzc;
            private final /* synthetic */ View zzd;

            {
                this.zzc = i11;
                this.zzd = widget;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                float f10 = this.zza.getResources().getDisplayMetrics().density;
                Rect rect = new Rect();
                View view2 = this.zzb;
                view2.getHitRect(rect);
                float fHeight = rect.height() / f10;
                float fWidth = rect.width() / f10;
                int i13 = fWidth < 48.0f ? (int) (((48.0f - fWidth) * f10) / 2.0f) : 0;
                float f11 = this.zzc;
                int i14 = fHeight < f11 ? (int) (((f11 - fHeight) * f10) / 2.0f) : 0;
                View view3 = this.zzd;
                rect.set(rect.left - i13, rect.top - i14, rect.right + i13, rect.bottom + i14);
                view3.setTouchDelegate(new TouchDelegate(rect, view2));
            }
        });
    }

    public static final void zzb(@l View view) {
        Intrinsics.p(view, "<this>");
        view.setAccessibilityDelegate(new zzok());
    }
}