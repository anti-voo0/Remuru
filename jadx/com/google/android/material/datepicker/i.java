package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.util.Calendar;
import java.util.Locale;
import k5.a;

/* JADX INFO: compiled from: DaysOfWeekAdapter.java */
/* JADX INFO: loaded from: classes4.dex */
class i extends BaseAdapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f79080d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f79081e = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final Calendar f79082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f79083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f79084c;

    public i() {
        Calendar calendarX = z.x();
        this.f79082a = calendarX;
        this.f79083b = calendarX.getMaximum(7);
        this.f79084c = calendarX.getFirstDayOfWeek();
    }

    private int b(int i10) {
        int i11 = i10 + this.f79084c;
        int i12 = this.f79083b;
        return i11 > i12 ? i11 - i12 : i11;
    }

    @Override // android.widget.Adapter
    @q0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i10) {
        if (i10 >= this.f79083b) {
            return null;
        }
        return Integer.valueOf(b(i10));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f79083b;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @q0
    @SuppressLint({"WrongConstant"})
    public View getView(int i10, @q0 View view, @o0 ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(a.k.W, viewGroup, false);
        }
        this.f79082a.set(7, b(i10));
        textView.setText(this.f79082a.getDisplayName(7, f79081e, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(a.m.V0), this.f79082a.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public i(int i10) {
        Calendar calendarX = z.x();
        this.f79082a = calendarX;
        this.f79083b = calendarX.getMaximum(7);
        this.f79084c = i10;
    }
}