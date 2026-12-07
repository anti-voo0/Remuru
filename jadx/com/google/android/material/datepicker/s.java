package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import k5.a;

/* JADX INFO: compiled from: MonthAdapter.java */
/* JADX INFO: loaded from: classes4.dex */
class s extends BaseAdapter {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f79198g = z.x().getMaximum(4);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f79199h = (z.y(null).getMaximum(7) + z.y(null).getMaximum(5)) - 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f79200i = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Month f79201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final DateSelector<?> f79202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Collection<Long> f79203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    b f79204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final CalendarConstraints f79205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    final DayViewDecorator f79206f;

    s(Month month, DateSelector<?> dateSelector, CalendarConstraints calendarConstraints, @q0 DayViewDecorator dayViewDecorator) {
        this.f79201a = month;
        this.f79202b = dateSelector;
        this.f79205e = calendarConstraints;
        this.f79206f = dayViewDecorator;
        this.f79203c = dateSelector.N1();
    }

    private String h(Context context, long j10) {
        return h.e(context, j10, r(j10), q(j10), m(j10));
    }

    private void k(Context context) {
        if (this.f79204d == null) {
            this.f79204d = new b(context);
        }
    }

    private boolean p(long j10) {
        ArrayList arrayList = (ArrayList) this.f79202b.N1();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            if (z.a(j10) == z.a(((Long) obj).longValue())) {
                return true;
            }
        }
        return false;
    }

    private boolean r(long j10) {
        return z.v().getTimeInMillis() == j10;
    }

    private void u(@q0 TextView textView, long j10, int i10) {
        boolean zP;
        a aVar;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        String strH = h(context, j10);
        textView.setContentDescription(strH);
        boolean zV0 = this.f79205e.g().v0(j10);
        if (zV0) {
            textView.setEnabled(true);
            zP = p(j10);
            textView.setSelected(zP);
            aVar = zP ? this.f79204d.f79059b : r(j10) ? this.f79204d.f79060c : this.f79204d.f79058a;
        } else {
            zP = false;
            textView.setEnabled(false);
            aVar = this.f79204d.f79064g;
        }
        boolean z10 = zP;
        DayViewDecorator dayViewDecorator = this.f79206f;
        if (dayViewDecorator == null || i10 == -1) {
            aVar.h(textView, null, null);
            return;
        }
        Month month = this.f79201a;
        int i11 = month.f79021c;
        int i12 = month.f79020b;
        dayViewDecorator.getClass();
        aVar.h(textView, null, null);
        this.f79206f.getClass();
        this.f79206f.getClass();
        this.f79206f.getClass();
        this.f79206f.getClass();
        textView.setCompoundDrawables(null, null, null, null);
        textView.setContentDescription(this.f79206f.f(context, i11, i12, i10, zV0, z10, strH));
    }

    private void v(MaterialCalendarGridView materialCalendarGridView, long j10) {
        if (Month.c(j10).equals(this.f79201a)) {
            int iG = this.f79201a.g(j10);
            u((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.d().a(iG) - materialCalendarGridView.getFirstVisiblePosition()), j10, iG);
        }
    }

    int a(int i10) {
        return g() + (i10 - 1);
    }

    int b() {
        return e(g() - 1);
    }

    int c() {
        return f(s() + 1);
    }

    int d(int i10) {
        if (l(i10)) {
            return i10;
        }
        long itemId = getItemId(i10);
        for (int i11 = 1; i11 < this.f79201a.f79022d; i11++) {
            int i12 = i10 + i11;
            if (i12 < getCount() && getItemId(i12) == itemId && l(i12)) {
                return i12;
            }
            int i13 = i10 - i11;
            if (i13 >= 0 && getItemId(i13) == itemId && l(i13)) {
                return i13;
            }
        }
        return -1;
    }

    int e(int i10) {
        do {
            i10++;
            if (i10 > s()) {
                return -1;
            }
        } while (!l(i10));
        return i10;
    }

    int f(int i10) {
        do {
            i10--;
            if (i10 < g()) {
                return -1;
            }
        } while (!l(i10));
        return i10;
    }

    int g() {
        return this.f79201a.e(this.f79205e.j());
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return f79199h;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10 / this.f79201a.f79022d;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    @Override // android.widget.Adapter
    @q0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i10) {
        if (i10 < g() || i10 > s()) {
            return null;
        }
        return Long.valueOf(this.f79201a.f(t(i10)));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0054  */
    @Override // android.widget.Adapter
    @o0
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TextView getView(int i10, @q0 View view, @o0 ViewGroup viewGroup) {
        int i11;
        k(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(a.k.V, viewGroup, false);
        }
        int iG = i10 - g();
        if (iG >= 0) {
            Month month = this.f79201a;
            if (iG >= month.f79023e) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i11 = -1;
            } else {
                i11 = iG + 1;
                textView.setTag(month);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i11)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        }
        Long item = getItem(i10);
        if (item == null) {
            return textView;
        }
        u(textView, item.longValue(), i11);
        return textView;
    }

    boolean l(int i10) {
        Long item = getItem(i10);
        return item != null && this.f79205e.g().v0(item.longValue());
    }

    @m1
    boolean m(long j10) {
        ArrayList arrayList = (ArrayList) this.f79202b.A3();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            Object obj2 = ((androidx.core.util.p) obj).f43662b;
            if (obj2 != null && ((Long) obj2).longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    boolean n(int i10) {
        return i10 % this.f79201a.f79022d == 0;
    }

    boolean o(int i10) {
        return (i10 + 1) % this.f79201a.f79022d == 0;
    }

    @m1
    boolean q(long j10) {
        ArrayList arrayList = (ArrayList) this.f79202b.A3();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            Object obj2 = ((androidx.core.util.p) obj).f43661a;
            if (obj2 != null && ((Long) obj2).longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    int s() {
        return (g() + this.f79201a.f79023e) - 1;
    }

    int t(int i10) {
        return (i10 - g()) + 1;
    }

    public void w(MaterialCalendarGridView materialCalendarGridView) {
        Iterator<Long> it = this.f79203c.iterator();
        while (it.hasNext()) {
            v(materialCalendarGridView, it.next().longValue());
        }
        DateSelector<?> dateSelector = this.f79202b;
        if (dateSelector != null) {
            ArrayList arrayList = (ArrayList) dateSelector.N1();
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                v(materialCalendarGridView, ((Long) obj).longValue());
            }
            this.f79203c = this.f79202b.N1();
        }
    }

    boolean x(int i10) {
        return i10 >= g() && i10 <= s();
    }
}