package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.DisplayMetrics;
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
public class RangeDateSelector implements DateSelector<androidx.core.util.p<Long, Long>> {
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private CharSequence f79026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f79027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f79028c = " ";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private Long f79029d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private Long f79030e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private Long f79031f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private Long f79032g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private SimpleDateFormat f79033h;

    class a extends e {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f79034i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f79035j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ v f79036k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, v vVar) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f79034i = textInputLayout2;
            this.f79035j = textInputLayout3;
            this.f79036k = vVar;
        }

        @Override // com.google.android.material.datepicker.e
        void d() {
            RangeDateSelector.this.f79031f = null;
            RangeDateSelector.this.l(this.f79034i, this.f79035j, this.f79036k);
        }

        @Override // com.google.android.material.datepicker.e
        void e(@q0 Long l10) {
            RangeDateSelector.this.f79031f = l10;
            RangeDateSelector.this.l(this.f79034i, this.f79035j, this.f79036k);
        }
    }

    class b extends e {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f79038i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f79039j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ v f79040k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, v vVar) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f79038i = textInputLayout2;
            this.f79039j = textInputLayout3;
            this.f79040k = vVar;
        }

        @Override // com.google.android.material.datepicker.e
        void d() {
            RangeDateSelector.this.f79032g = null;
            RangeDateSelector.this.l(this.f79038i, this.f79039j, this.f79040k);
        }

        @Override // com.google.android.material.datepicker.e
        void e(@q0 Long l10) {
            RangeDateSelector.this.f79032g = l10;
            RangeDateSelector.this.l(this.f79038i, this.f79039j, this.f79040k);
        }
    }

    class c implements Parcelable.Creator<RangeDateSelector> {
        c() {
        }

        @Override // android.os.Parcelable.Creator
        @o0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector createFromParcel(@o0 Parcel parcel) {
            RangeDateSelector rangeDateSelector = new RangeDateSelector();
            rangeDateSelector.f79029d = (Long) parcel.readValue(Long.class.getClassLoader());
            rangeDateSelector.f79030e = (Long) parcel.readValue(Long.class.getClassLoader());
            return rangeDateSelector;
        }

        @Override // android.os.Parcelable.Creator
        @o0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector[] newArray(int i10) {
            return new RangeDateSelector[i10];
        }
    }

    private void f(@o0 TextInputLayout textInputLayout, @o0 TextInputLayout textInputLayout2) {
        if (textInputLayout.n0() != null && this.f79027b.contentEquals(textInputLayout.n0())) {
            textInputLayout.s2(null);
        }
        if (textInputLayout2.n0() == null || !" ".contentEquals(textInputLayout2.n0())) {
            return;
        }
        textInputLayout2.s2(null);
    }

    private boolean h(long j10, long j11) {
        return j10 <= j11;
    }

    private void i(@o0 TextInputLayout textInputLayout, @o0 TextInputLayout textInputLayout2) {
        textInputLayout.s2(this.f79027b);
        textInputLayout2.s2(" ");
    }

    private void k(@o0 TextInputLayout textInputLayout, @o0 TextInputLayout textInputLayout2) {
        if (!TextUtils.isEmpty(textInputLayout.n0())) {
            this.f79026a = textInputLayout.n0();
        } else if (TextUtils.isEmpty(textInputLayout2.n0())) {
            this.f79026a = null;
        } else {
            this.f79026a = textInputLayout2.n0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(@o0 TextInputLayout textInputLayout, @o0 TextInputLayout textInputLayout2, @o0 v<androidx.core.util.p<Long, Long>> vVar) {
        Long l10 = this.f79031f;
        if (l10 == null || this.f79032g == null) {
            f(textInputLayout, textInputLayout2);
            vVar.a();
        } else if (h(l10.longValue(), this.f79032g.longValue())) {
            this.f79029d = this.f79031f;
            this.f79030e = this.f79032g;
            vVar.b(R1());
        } else {
            i(textInputLayout, textInputLayout2);
            vVar.a();
        }
        k(textInputLayout, textInputLayout2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @o0
    public Collection<androidx.core.util.p<Long, Long>> A3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new androidx.core.util.p(this.f79029d, this.f79030e));
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void B1(@q0 SimpleDateFormat simpleDateFormat) {
        if (simpleDateFormat != null) {
            simpleDateFormat = (SimpleDateFormat) z.q(simpleDateFormat);
        }
        this.f79033h = simpleDateFormat;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @o0
    public String G2(@o0 Context context) {
        Resources resources = context.getResources();
        androidx.core.util.p<String, String> pVarB = h.b(this.f79029d, this.f79030e, null);
        Object obj = pVarB.f43661a;
        String string = obj == null ? resources.getString(a.m.P0) : (String) obj;
        Object obj2 = pVarB.f43662b;
        return resources.getString(a.m.N0, string, obj2 == null ? resources.getString(a.m.P0) : (String) obj2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public boolean I1() {
        Long l10 = this.f79029d;
        return (l10 == null || this.f79030e == null || !h(l10.longValue(), this.f79030e.longValue())) ? false : true;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @o0
    public String I2(@o0 Context context) {
        Resources resources = context.getResources();
        Long l10 = this.f79029d;
        if (l10 == null && this.f79030e == null) {
            return resources.getString(a.m.f105903m1);
        }
        Long l11 = this.f79030e;
        if (l11 == null) {
            return resources.getString(a.m.f105894j1, h.d(l10.longValue(), null));
        }
        if (l10 == null) {
            return resources.getString(a.m.f105891i1, h.d(l11.longValue(), null));
        }
        androidx.core.util.p<String, String> pVarB = h.b(l10, l11, null);
        return resources.getString(a.m.f105897k1, pVarB.f43661a, pVarB.f43662b);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @o0
    public Collection<Long> N1() {
        ArrayList arrayList = new ArrayList();
        Long l10 = this.f79029d;
        if (l10 != null) {
            arrayList.add(l10);
        }
        Long l11 = this.f79030e;
        if (l11 != null) {
            arrayList.add(l11);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int Q() {
        return a.m.f105900l1;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int c0(@o0 Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return com.google.android.material.resources.b.m(context, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(a.f.Cf) ? a.c.K8 : a.c.f104788z8, o.class.getCanonicalName()).data;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @o0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public androidx.core.util.p<Long, Long> R1() {
        return new androidx.core.util.p<>(this.f79029d, this.f79030e);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @q0
    public String getError() {
        if (TextUtils.isEmpty(this.f79026a)) {
            return null;
        }
        return this.f79026a.toString();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void m1(@o0 androidx.core.util.p<Long, Long> pVar) {
        Object obj = pVar.f43661a;
        if (obj != null && pVar.f43662b != null) {
            androidx.core.util.t.a(h(((Long) obj).longValue(), ((Long) pVar.f43662b).longValue()));
        }
        Object obj2 = pVar.f43661a;
        this.f79029d = obj2 == null ? null : Long.valueOf(z.a(((Long) obj2).longValue()));
        Object obj3 = pVar.f43662b;
        this.f79030e = obj3 != null ? Long.valueOf(z.a(((Long) obj3).longValue())) : null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public View u1(@o0 LayoutInflater layoutInflater, @q0 ViewGroup viewGroup, @q0 Bundle bundle, CalendarConstraints calendarConstraints, @o0 v<androidx.core.util.p<Long, Long>> vVar) {
        View viewInflate = layoutInflater.inflate(a.k.f105853r0, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(a.h.f105755x1);
        TextInputLayout textInputLayout2 = (TextInputLayout) viewInflate.findViewById(a.h.f105751w1);
        EditText editTextF0 = textInputLayout.f0();
        EditText editTextF02 = textInputLayout2.f0();
        Integer numF = com.google.android.material.color.u.f(viewInflate.getContext(), a.c.f104408a2);
        if (numF != null) {
            editTextF0.setHintTextColor(numF.intValue());
            editTextF02.setHintTextColor(numF.intValue());
        }
        if (com.google.android.material.internal.l.b()) {
            editTextF0.setInputType(17);
            editTextF02.setInputType(17);
        }
        this.f79027b = viewInflate.getResources().getString(a.m.f105867a1);
        SimpleDateFormat simpleDateFormatG = this.f79033h;
        boolean z10 = simpleDateFormatG != null;
        if (!z10) {
            simpleDateFormatG = z.g();
        }
        SimpleDateFormat simpleDateFormat = simpleDateFormatG;
        Long l10 = this.f79029d;
        if (l10 != null) {
            editTextF0.setText(simpleDateFormat.format(l10));
            this.f79031f = this.f79029d;
            Editable text = editTextF0.getText();
            if (text != null) {
                editTextF0.setSelection(text.length());
            }
        }
        Long l11 = this.f79030e;
        if (l11 != null) {
            editTextF02.setText(simpleDateFormat.format(l11));
            this.f79032g = this.f79030e;
        }
        String pattern = z10 ? simpleDateFormat.toPattern() : z.h(viewInflate.getResources(), simpleDateFormat);
        SpannableString spannableStringZ = z.z(pattern);
        textInputLayout.f3(spannableStringZ);
        textInputLayout2.f3(spannableStringZ);
        editTextF0.addTextChangedListener(new a(pattern, simpleDateFormat, textInputLayout, calendarConstraints, textInputLayout, textInputLayout2, vVar));
        editTextF02.addTextChangedListener(new b(pattern, simpleDateFormat, textInputLayout2, calendarConstraints, textInputLayout, textInputLayout2, vVar));
        if (!DateSelector.S0(viewInflate.getContext())) {
            DateSelector.G3(editTextF0, editTextF02);
        }
        return viewInflate;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void w2(long j10) {
        Long l10 = this.f79029d;
        if (l10 == null) {
            this.f79029d = Long.valueOf(j10);
        } else if (this.f79030e == null && h(l10.longValue(), j10)) {
            this.f79030e = Long.valueOf(j10);
        } else {
            this.f79030e = null;
            this.f79029d = Long.valueOf(j10);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@o0 Parcel parcel, int i10) {
        parcel.writeValue(this.f79029d);
        parcel.writeValue(this.f79030e);
    }
}