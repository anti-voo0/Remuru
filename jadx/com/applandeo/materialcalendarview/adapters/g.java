package com.applandeo.materialcalendarview.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import com.applandeo.materialcalendarview.extensions.CalendarGridView;
import com.applandeo.materialcalendarview.n;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import y4.i;
import z4.p;

/* JADX INFO: compiled from: CalendarPageAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public class g extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f73551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CalendarGridView f73552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private z4.f f73553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f73554h;

    public g(Context context, z4.f fVar) {
        this.f73551e = context;
        this.f73553g = fVar;
        y();
    }

    private void y() {
        if (this.f73553g.K() != null) {
            this.f73553g.K().a(this.f73553g.R().size() > 0);
        }
    }

    private void z(int i10) {
        ArrayList arrayList = new ArrayList();
        Calendar calendar = (Calendar) this.f73553g.s().clone();
        calendar.add(2, i10);
        calendar.set(5, 1);
        int i11 = calendar.get(7);
        int firstDayOfWeek = calendar.getFirstDayOfWeek();
        calendar.add(5, -(((i11 >= firstDayOfWeek ? 0 : 7) + i11) - firstDayOfWeek));
        while (arrayList.size() < 42) {
            arrayList.add(calendar.getTime());
            calendar.add(5, 1);
        }
        this.f73554h = calendar.get(2) - 1;
        this.f73552f.setAdapter((ListAdapter) new f(this, this.f73551e, this.f73553g, arrayList, this.f73554h));
    }

    public void A(p pVar) {
        this.f73553g.Q0(pVar);
        y();
    }

    @Override // androidx.viewpager.widget.a
    public void b(ViewGroup viewGroup, int i10, Object obj) {
        viewGroup.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.a
    public int e() {
        return z4.f.W;
    }

    @Override // androidx.viewpager.widget.a
    public int f(Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.a
    public Object j(ViewGroup viewGroup, int i10) {
        this.f73552f = (CalendarGridView) ((LayoutInflater) this.f73551e.getSystemService("layout_inflater")).inflate(n.k.E, (ViewGroup) null);
        z(i10);
        this.f73552f.setOnItemClickListener(new i(this, this.f73553g, this.f73554h));
        viewGroup.addView(this.f73552f);
        return this.f73552f;
    }

    @Override // androidx.viewpager.widget.a
    public boolean k(View view, Object obj) {
        return view == obj;
    }

    public void v(p pVar) {
        if (this.f73553g.R().contains(pVar)) {
            this.f73553g.R().remove(pVar);
            y();
        } else {
            this.f73553g.R().add(pVar);
            y();
        }
    }

    public p w() {
        return this.f73553g.R().get(0);
    }

    public List<p> x() {
        return this.f73553g.R();
    }
}