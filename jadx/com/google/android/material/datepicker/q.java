package com.google.android.material.datepicker;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.annotation.c1;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import k5.a;

/* JADX INFO: compiled from: MaterialStyledDatePickerDialog.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP, c1.a.TESTS})
public class q extends DatePickerDialog {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.f
    private static final int f79187c = 16843612;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @h1
    private static final int f79188d = a.n.Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final Drawable f79189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final Rect f79190b;

    public q(@o0 Context context) {
        this(context, 0);
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(this.f79189a);
        getWindow().getDecorView().setOnTouchListener(new m5.a(this, this.f79190b));
    }

    public q(@o0 Context context, int i10) {
        this(context, i10, null, -1, -1, -1);
    }

    public q(@o0 Context context, @q0 DatePickerDialog.OnDateSetListener onDateSetListener, int i10, int i11, int i12) {
        this(context, 0, onDateSetListener, i10, i11, i12);
    }

    public q(@o0 Context context, int i10, @q0 DatePickerDialog.OnDateSetListener onDateSetListener, int i11, int i12, int i13) {
        super(context, i10, onDateSetListener, i11, i12, i13);
        Context context2 = getContext();
        int i14 = com.google.android.material.resources.b.m(getContext(), a.c.f104679s2, getClass().getCanonicalName()).data;
        int i15 = f79188d;
        com.google.android.material.shape.k kVar = new com.google.android.material.shape.k(context2, null, 16843612, i15);
        kVar.D0(ColorStateList.valueOf(i14));
        Rect rectA = m5.c.a(context2, 16843612, i15);
        this.f79190b = rectA;
        this.f79189a = m5.c.b(kVar, rectA);
    }
}