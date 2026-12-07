package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import androidx.annotation.c1;
import androidx.annotation.g1;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.material.internal.g0;
import java.text.SimpleDateFormat;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public interface DateSelector<S> extends Parcelable {
    static /* synthetic */ void E2(EditText[] editTextArr, View view, boolean z10) {
        for (EditText editText : editTextArr) {
            if (editText.hasFocus()) {
                return;
            }
        }
        g0.r(view, false);
    }

    static void G3(@o0 final EditText... editTextArr) {
        if (editTextArr.length == 0) {
            return;
        }
        View.OnFocusChangeListener onFocusChangeListener = new View.OnFocusChangeListener() { // from class: com.google.android.material.datepicker.f
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                DateSelector.E2(editTextArr, view, z10);
            }
        };
        for (EditText editText : editTextArr) {
            editText.setOnFocusChangeListener(onFocusChangeListener);
        }
        final EditText editText2 = editTextArr[0];
        editText2.postDelayed(new Runnable() { // from class: com.google.android.material.datepicker.g
            @Override // java.lang.Runnable
            public final void run() {
                g0.y(editText2, false);
            }
        }, 100L);
    }

    static boolean S0(@o0 Context context) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    @o0
    Collection<androidx.core.util.p<Long, Long>> A3();

    void B1(@q0 SimpleDateFormat simpleDateFormat);

    @o0
    String G2(@o0 Context context);

    boolean I1();

    @o0
    String I2(Context context);

    @o0
    Collection<Long> N1();

    @g1
    int Q();

    @q0
    S R1();

    @h1
    int c0(Context context);

    @q0
    String getError();

    void m1(@o0 S s10);

    @o0
    View u1(@o0 LayoutInflater layoutInflater, @q0 ViewGroup viewGroup, @q0 Bundle bundle, @o0 CalendarConstraints calendarConstraints, @o0 v<S> vVar);

    void w2(long j10);
}