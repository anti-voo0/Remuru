package com.applandeo.materialcalendarview;

import android.graphics.drawable.Drawable;
import androidx.annotation.c1;
import androidx.annotation.v;
import java.util.Calendar;

/* JADX INFO: compiled from: EventDay.java */
/* JADX INFO: loaded from: classes3.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Calendar f73570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f73571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f73572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f73573d;

    public m(Calendar calendar) {
        this.f73570a = calendar;
    }

    public Calendar a() {
        return this.f73570a;
    }

    @c1({c1.a.LIBRARY})
    public Object b() {
        return this.f73571b;
    }

    @c1({c1.a.LIBRARY})
    public int c() {
        return this.f73572c;
    }

    public boolean d() {
        return !this.f73573d;
    }

    @c1({c1.a.LIBRARY})
    public void e(boolean z10) {
        this.f73573d = z10;
    }

    public m(Calendar calendar, @v int i10) {
        z4.i.k(calendar);
        this.f73570a = calendar;
        this.f73571b = Integer.valueOf(i10);
    }

    public m(Calendar calendar, Drawable drawable) {
        z4.i.k(calendar);
        this.f73570a = calendar;
        this.f73571b = drawable;
    }

    public m(Calendar calendar, @v int i10, int i11) {
        z4.i.k(calendar);
        this.f73570a = calendar;
        this.f73571b = Integer.valueOf(i10);
        this.f73572c = i11;
    }

    public m(Calendar calendar, Drawable drawable, int i10) {
        z4.i.k(calendar);
        this.f73570a = calendar;
        this.f73571b = drawable;
        this.f73572c = i10;
    }
}