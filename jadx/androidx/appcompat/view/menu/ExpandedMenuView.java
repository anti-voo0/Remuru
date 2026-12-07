package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.annotation.c1;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.widget.w1;

/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public final class ExpandedMenuView extends ListView implements h.b, p, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f2010c = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f2011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2012b;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    @Override // androidx.appcompat.view.menu.p
    public void c(h hVar) {
        this.f2011a = hVar;
    }

    @Override // androidx.appcompat.view.menu.p
    public int d() {
        return this.f2012b;
    }

    @Override // androidx.appcompat.view.menu.h.b
    public boolean i(k kVar) {
        return this.f2011a.P(kVar, 0);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        i((k) getAdapter().getItem(i10));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        w1 w1VarG = w1.G(context, attributeSet, f2010c, i10, 0);
        if (w1VarG.C(0)) {
            setBackgroundDrawable(w1VarG.h(0));
        }
        if (w1VarG.C(1)) {
            setDivider(w1VarG.h(1));
        }
        w1VarG.I();
    }
}