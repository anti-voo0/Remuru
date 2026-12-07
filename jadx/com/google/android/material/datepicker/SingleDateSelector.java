package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class SingleDateSelector implements DateSelector<Long> {
    public static final Parcelable.Creator<SingleDateSelector> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private CharSequence f79042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private Long f79043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private SimpleDateFormat f79044c;

    class a extends e {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ v f79045i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f79046j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, v vVar, TextInputLayout textInputLayout2) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f79045i = vVar;
            this.f79046j = textInputLayout2;
        }

        @Override // com.google.android.material.datepicker.e
        void d() {
            SingleDateSelector.this.f79042a = this.f79046j.n0();
            this.f79045i.a();
        }

        @Override // com.google.android.material.datepicker.e
        void e(@q0 Long l10) {
            if (l10 == null) {
                SingleDateSelector.a(SingleDateSelector.this);
            } else {
                SingleDateSelector.this.w2(l10.longValue());
            }
            SingleDateSelector.this.f79042a = null;
            this.f79045i.b(SingleDateSelector.this.R1());
        }
    }

    class b implements Parcelable.Creator<SingleDateSelector> {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        @o0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SingleDateSelector createFromParcel(@o0 Parcel parcel) {
            SingleDateSelector singleDateSelector = new SingleDateSelector();
            singleDateSelector.f79043b = (Long) parcel.readValue(Long.class.getClassLoader());
            return singleDateSelector;
        }

        @Override // android.os.Parcelable.Creator
        @o0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SingleDateSelector[] newArray(int i10) {
            return new SingleDateSelector[i10];
        }
    }

    static void a(SingleDateSelector singleDateSelector) {
        singleDateSelector.f79043b = null;
    }

    private void d() {
        this.f79043b = null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @o0
    public Collection<androidx.core.util.p<Long, Long>> A3() {
        return new ArrayList();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void B1(@q0 SimpleDateFormat simpleDateFormat) {
        if (simpleDateFormat != null) {
            simpleDateFormat = (SimpleDateFormat) z.q(simpleDateFormat);
        }
        this.f79044c = simpleDateFormat;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @o0
    public String G2(@o0 Context context) {
        Resources resources = context.getResources();
        Long l10 = this.f79043b;
        return resources.getString(a.m.O0, l10 == null ? resources.getString(a.m.P0) : h.m(l10.longValue()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public boolean I1() {
        return this.f79043b != null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @o0
    public String I2(@o0 Context context) {
        Resources resources = context.getResources();
        Long l10 = this.f79043b;
        if (l10 == null) {
            return resources.getString(a.m.U0);
        }
        return resources.getString(a.m.S0, h.m(l10.longValue()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @o0
    public Collection<Long> N1() {
        ArrayList arrayList = new ArrayList();
        Long l10 = this.f79043b;
        if (l10 != null) {
            arrayList.add(l10);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int Q() {
        return a.m.T0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int c0(Context context) {
        return com.google.android.material.resources.b.m(context, a.c.K8, o.class.getCanonicalName()).data;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @q0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Long R1() {
        return this.f79043b;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void m1(@q0 Long l10) {
        this.f79043b = l10 == null ? null : Long.valueOf(z.a(l10.longValue()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @q0
    public String getError() {
        if (TextUtils.isEmpty(this.f79042a)) {
            return null;
        }
        return this.f79042a.toString();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public View u1(@o0 LayoutInflater layoutInflater, @q0 ViewGroup viewGroup, @q0 Bundle bundle, CalendarConstraints calendarConstraints, @o0 v<Long> vVar) {
        View viewInflate = layoutInflater.inflate(a.k.f105851q0, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(a.h.f105747v1);
        EditText editTextF0 = textInputLayout.f0();
        Integer numF = com.google.android.material.color.u.f(viewInflate.getContext(), a.c.f104408a2);
        if (numF != null) {
            editTextF0.setHintTextColor(numF.intValue());
        }
        if (com.google.android.material.internal.l.b()) {
            editTextF0.setInputType(17);
        }
        SimpleDateFormat simpleDateFormatG = this.f79044c;
        boolean z10 = simpleDateFormatG != null;
        if (!z10) {
            simpleDateFormatG = z.g();
        }
        SimpleDateFormat simpleDateFormat = simpleDateFormatG;
        String pattern = z10 ? simpleDateFormat.toPattern() : z.h(viewInflate.getResources(), simpleDateFormat);
        textInputLayout.f3(z.z(pattern));
        Long l10 = this.f79043b;
        if (l10 != null) {
            editTextF0.setText(simpleDateFormat.format(l10));
            Editable text = editTextF0.getText();
            if (text != null) {
                editTextF0.setSelection(text.length());
            }
        }
        editTextF0.addTextChangedListener(new a(pattern, simpleDateFormat, textInputLayout, calendarConstraints, vVar, textInputLayout));
        if (!DateSelector.S0(viewInflate.getContext())) {
            DateSelector.G3(editTextF0);
        }
        return viewInflate;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void w2(long j10) {
        this.f79043b = Long.valueOf(j10);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@o0 Parcel parcel, int i10) {
        parcel.writeValue(this.f79043b);
    }
}