package com.google.android.material.listitem;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.appcompat.widget.w1;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.internal.c0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class ListItemCardView extends MaterialCardView implements f {
    private static final int[] D = {a.c.f104599mc};
    private final int A;
    private boolean B;

    @o0
    private final LinkedHashSet<a> C;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f79707z;

    public static abstract class a {
        public abstract void a(@u0 int i10);

        public abstract <T extends View & e> void b(int i10, @o0 T t10, int i11);
    }

    public ListItemCardView(Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.listitem.f
    public void a(@u0 int i10) {
        Iterator<a> it = this.C.iterator();
        while (it.hasNext()) {
            it.next().a(i10);
        }
    }

    @Override // com.google.android.material.listitem.f
    public int d() {
        return this.A;
    }

    @Override // com.google.android.material.listitem.f
    public void g(boolean z10) {
        this.B = z10;
    }

    @Override // com.google.android.material.listitem.f
    public boolean m() {
        return this.B;
    }

    @Override // com.google.android.material.listitem.f
    public <T extends View & e> void o(int i10, T t10, int i11) {
        this.f79707z = i10 != 3;
        refreshDrawableState();
        Iterator<a> it = this.C.iterator();
        while (it.hasNext()) {
            it.next().b(i10, t10, i11);
        }
    }

    @Override // com.google.android.material.card.MaterialCardView, android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        if (this.f79707z) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, D);
        }
        return iArrOnCreateDrawableState;
    }

    public void y0(@o0 a aVar) {
        this.C.add(aVar);
    }

    public void z0(@o0 a aVar) {
        this.C.remove(aVar);
    }

    public ListItemCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.c.Q7);
    }

    public ListItemCardView(@o0 Context context, @q0 AttributeSet attributeSet, @androidx.annotation.f int i10) {
        this(context, attributeSet, i10, a.n.Jg);
    }

    public ListItemCardView(Context context, AttributeSet attributeSet, int i10, @h1 int i11) {
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        this.f79707z = false;
        this.C = new LinkedHashSet<>();
        Context context2 = getContext();
        this.A = getResources().getDimensionPixelSize(a.f.f105361la);
        w1 w1VarL = c0.l(context2, attributeSet, a.o.W4, i10, i11, new int[0]);
        this.B = w1VarL.a(a.o.X4, true);
        w1VarL.I();
    }
}