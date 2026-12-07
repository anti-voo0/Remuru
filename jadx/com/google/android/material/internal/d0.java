package com.google.android.material.internal;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: ToolbarUtils.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY})
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Comparator<View> f79604a = new a();

    /* JADX INFO: compiled from: ToolbarUtils.java */
    class a implements Comparator<View> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            return view.getTop() - view2.getTop();
        }
    }

    private d0() {
    }

    @q0
    public static ActionMenuItemView a(@o0 Toolbar toolbar, @androidx.annotation.d0 int i10) {
        ActionMenuView actionMenuViewB = b(toolbar);
        if (actionMenuViewB == null) {
            return null;
        }
        for (int i11 = 0; i11 < actionMenuViewB.getChildCount(); i11++) {
            View childAt = actionMenuViewB.getChildAt(i11);
            if (childAt instanceof ActionMenuItemView) {
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) childAt;
                if (actionMenuItemView.r().getItemId() == i10) {
                    return actionMenuItemView;
                }
            }
        }
        return null;
    }

    @q0
    public static ActionMenuView b(@o0 Toolbar toolbar) {
        for (int i10 = 0; i10 < toolbar.getChildCount(); i10++) {
            View childAt = toolbar.getChildAt(i10);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    @q0
    private static ImageView c(@o0 Toolbar toolbar, @q0 Drawable drawable) {
        ImageView imageView;
        Drawable drawable2;
        if (drawable == null) {
            return null;
        }
        for (int i10 = 0; i10 < toolbar.getChildCount(); i10++) {
            View childAt = toolbar.getChildAt(i10);
            if ((childAt instanceof ImageView) && (drawable2 = (imageView = (ImageView) childAt).getDrawable()) != null && drawable2.getConstantState() != null && drawable2.getConstantState().equals(drawable.getConstantState())) {
                return imageView;
            }
        }
        return null;
    }

    @q0
    public static ImageView d(@o0 Toolbar toolbar) {
        return c(toolbar, toolbar.H());
    }

    @q0
    public static ImageButton e(@o0 Toolbar toolbar) {
        Drawable drawableN = toolbar.N();
        if (drawableN == null) {
            return null;
        }
        for (int i10 = 0; i10 < toolbar.getChildCount(); i10++) {
            View childAt = toolbar.getChildAt(i10);
            if (childAt instanceof ImageButton) {
                ImageButton imageButton = (ImageButton) childAt;
                if (imageButton.getDrawable() == drawableN) {
                    return imageButton;
                }
            }
        }
        return null;
    }

    @q0
    public static View f(@o0 Toolbar toolbar) {
        ActionMenuView actionMenuViewB = b(toolbar);
        if (actionMenuViewB == null || actionMenuViewB.getChildCount() <= 1) {
            return null;
        }
        return actionMenuViewB.getChildAt(0);
    }

    @q0
    public static TextView g(@o0 Toolbar toolbar) {
        List<TextView> listH = h(toolbar, toolbar.S());
        if (((ArrayList) listH).isEmpty()) {
            return null;
        }
        return (TextView) Collections.max(listH, f79604a);
    }

    private static List<TextView> h(@o0 Toolbar toolbar, CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < toolbar.getChildCount(); i10++) {
            View childAt = toolbar.getChildAt(i10);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    arrayList.add(textView);
                }
            }
        }
        return arrayList;
    }

    @q0
    public static TextView i(@o0 Toolbar toolbar) {
        List<TextView> listH = h(toolbar, toolbar.U());
        if (((ArrayList) listH).isEmpty()) {
            return null;
        }
        return (TextView) Collections.min(listH, f79604a);
    }
}