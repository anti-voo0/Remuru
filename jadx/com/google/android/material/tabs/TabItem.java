package com.google.android.material.tabs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.w1;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class TabItem extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f80978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable f80979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f80980c;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        w1 w1VarF = w1.F(context, attributeSet, a.o.xd);
        this.f80978a = w1VarF.x(a.o.Ad);
        this.f80979b = w1VarF.h(a.o.yd);
        this.f80980c = w1VarF.u(a.o.zd, 0);
        w1VarF.I();
    }
}