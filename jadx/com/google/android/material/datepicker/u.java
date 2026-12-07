package com.google.android.material.datepicker;

import android.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.view.y1;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.j;
import k5.a;

/* JADX INFO: compiled from: MonthsPagerAdapter.java */
/* JADX INFO: loaded from: classes4.dex */
class u extends RecyclerView.h<b> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f79210i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final CalendarConstraints f79211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DateSelector<?> f79212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private final DayViewDecorator f79213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j.n f79214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private final j.o f79215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f79216f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private Month f79217g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f79218h = 0;

    /* JADX INFO: compiled from: MonthsPagerAdapter.java */
    class a implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaterialCalendarGridView f79219a;

        a(MaterialCalendarGridView materialCalendarGridView) {
            this.f79219a = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            if (this.f79219a.d().x(i10)) {
                u.this.f79214d.a(this.f79219a.d().getItem(i10).longValue());
            }
        }
    }

    /* JADX INFO: compiled from: MonthsPagerAdapter.java */
    public static class b extends RecyclerView.e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final TextView f79221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final MaterialCalendarGridView f79222b;

        b(@o0 LinearLayout linearLayout, boolean z10) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(a.h.f105652a1);
            this.f79221a = textView;
            y1.J1(textView, true);
            this.f79222b = (MaterialCalendarGridView) linearLayout.findViewById(a.h.V0);
            if (z10) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    u(@o0 Context context, DateSelector<?> dateSelector, @o0 CalendarConstraints calendarConstraints, @q0 DayViewDecorator dayViewDecorator, j.n nVar, @q0 j.o oVar) {
        Month monthN = calendarConstraints.n();
        Month monthH = calendarConstraints.h();
        Month monthL = calendarConstraints.l();
        if (monthN.compareTo(monthL) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (monthL.compareTo(monthH) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f79216f = (s.f79198g * j.z(context)) + (o.G(context, R.attr.windowFullscreen) ? context.getResources().getDimensionPixelSize(a.f.lf) : 0);
        this.f79211a = calendarConstraints;
        this.f79212b = dateSelector;
        this.f79213c = dayViewDecorator;
        this.f79214d = nVar;
        this.f79215e = oVar;
        this.f79217g = monthL;
        setHasStableIds(true);
    }

    public static /* synthetic */ void a(u uVar, MaterialCalendarGridView materialCalendarGridView, int i10) {
        uVar.getClass();
        if (!materialCalendarGridView.hasFocus() || i10 == 0) {
            return;
        }
        materialCalendarGridView.setSelection(uVar.c(materialCalendarGridView.d(), i10));
    }

    private int c(@o0 s sVar, int i10) {
        if (i10 == 1) {
            int iC = sVar.c();
            return iC == -1 ? sVar.s() : iC;
        }
        int iB = sVar.b();
        return iB == -1 ? sVar.g() : iB;
    }

    private void i(@o0 final MaterialCalendarGridView materialCalendarGridView) {
        final int i10 = this.f79218h;
        this.f79218h = 0;
        materialCalendarGridView.post(new Runnable() { // from class: com.google.android.material.datepicker.t
            @Override // java.lang.Runnable
            public final void run() {
                u.a(this.f79207a, materialCalendarGridView, i10);
            }
        });
    }

    @o0
    Month d(int i10) {
        return this.f79211a.n().j(i10);
    }

    @o0
    CharSequence e(int i10) {
        return d(i10).h();
    }

    int f(@o0 Month month) {
        return this.f79211a.n().k(month);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@o0 b bVar, int i10) {
        Month monthJ = this.f79211a.n().j(i10);
        bVar.f79221a.setText(monthJ.h());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f79222b.findViewById(a.h.V0);
        if (materialCalendarGridView.d() == null || !monthJ.equals(materialCalendarGridView.d().f79201a)) {
            s sVar = new s(monthJ, this.f79212b, this.f79211a, this.f79213c);
            materialCalendarGridView.setNumColumns(monthJ.f79022d);
            materialCalendarGridView.setAdapter((ListAdapter) sVar);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.d().w(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
        materialCalendarGridView.j(this.f79215e);
        boolean zG = o.G(bVar.itemView.getContext(), R.attr.windowFullscreen);
        if (zG || monthJ.equals(this.f79217g)) {
            materialCalendarGridView.setFocusable(true);
            materialCalendarGridView.setDescendantFocusability(131072);
        } else {
            materialCalendarGridView.setFocusable(false);
            materialCalendarGridView.setDescendantFocusability(org.objectweb.asm.w.f117647c);
        }
        if (zG || !monthJ.equals(this.f79217g)) {
            return;
        }
        i(materialCalendarGridView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        return this.f79211a.k();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public long getItemId(int i10) {
        return this.f79211a.n().j(i10).i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @o0
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@o0 ViewGroup viewGroup, int i10) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(a.k.f105819a0, viewGroup, false);
        if (!o.G(viewGroup.getContext(), R.attr.windowFullscreen)) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, this.f79216f));
        return new b(linearLayout, true);
    }

    void j(int i10) {
        this.f79218h = i10;
    }

    void k(@q0 Month month) {
        if (month == null || month.equals(this.f79217g)) {
            return;
        }
        int iF = f(this.f79217g);
        this.f79217g = month;
        int iF2 = f(month);
        notifyItemChanged(iF);
        notifyItemChanged(iF2);
    }
}