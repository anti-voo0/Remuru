package com.google.android.material.datepicker;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.j;
import com.google.android.material.focus.FocusRingDrawable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import k5.a;

/* JADX INFO: compiled from: YearGridAdapter.java */
/* JADX INFO: loaded from: classes4.dex */
class a0 extends RecyclerView.h<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j<?> f79054a;

    /* JADX INFO: compiled from: YearGridAdapter.java */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f79055a;

        a(int i10) {
            this.f79055a = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a0.this.f79054a.H(a0.this.f79054a.w().f(Month.b(this.f79055a, a0.this.f79054a.y().f79020b)));
            a0.this.f79054a.I(j.m.DAY);
            a0.this.f79054a.G();
        }
    }

    /* JADX INFO: compiled from: YearGridAdapter.java */
    public static class b extends RecyclerView.e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final TextView f79057a;

        b(TextView textView) {
            super(textView);
            this.f79057a = textView;
        }
    }

    a0(j<?> jVar) {
        this.f79054a = jVar;
    }

    @o0
    private View.OnClickListener b(int i10) {
        return new a(i10);
    }

    private void c(TextView textView, com.google.android.material.datepicker.a aVar) {
        if (textView.getForeground() instanceof FocusRingDrawable) {
            return;
        }
        Drawable drawableI0 = FocusRingDrawable.i0(textView.getContext(), textView.getForeground());
        if (drawableI0 instanceof FocusRingDrawable) {
            FocusRingDrawable focusRingDrawable = (FocusRingDrawable) drawableI0;
            focusRingDrawable.X(aVar.c());
            focusRingDrawable.S(aVar.f());
            textView.setForeground(focusRingDrawable);
        }
    }

    int d(int i10) {
        return i10 - this.f79054a.w().n().f79021c;
    }

    int e(int i10) {
        return this.f79054a.w().n().f79021c + i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@o0 b bVar, int i10) {
        int iE = e(i10);
        bVar.f79057a.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iE)));
        TextView textView = bVar.f79057a;
        textView.setContentDescription(h.k(textView.getContext(), iE));
        com.google.android.material.datepicker.b bVarX = this.f79054a.x();
        Calendar calendarV = z.v();
        com.google.android.material.datepicker.a aVar = calendarV.get(1) == iE ? bVarX.f79063f : bVarX.f79061d;
        ArrayList arrayList = (ArrayList) this.f79054a.g().N1();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            calendarV.setTimeInMillis(((Long) obj).longValue());
            if (calendarV.get(1) == iE) {
                aVar = bVarX.f79062e;
            }
        }
        aVar.h(bVar.f79057a, null, null);
        c(bVar.f79057a, aVar);
        bVar.f79057a.setSelected(aVar == bVarX.f79062e);
        bVar.f79057a.setOnClickListener(new a(iE));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @o0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@o0 ViewGroup viewGroup, int i10) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(a.k.f105827e0, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        return this.f79054a.w().p();
    }
}