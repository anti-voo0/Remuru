package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.c1;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.util.Iterator;

/* JADX INFO: compiled from: MaterialTextInputPicker.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public final class r<S> extends w<S> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f79191e = "THEME_RES_ID_KEY";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f79192f = "DATE_SELECTOR_KEY";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f79193g = "CALENDAR_CONSTRAINTS_KEY";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @h1
    private int f79194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private DateSelector<S> f79195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private CalendarConstraints f79196d;

    /* JADX INFO: compiled from: MaterialTextInputPicker.java */
    class a extends v<S> {
        a() {
        }

        @Override // com.google.android.material.datepicker.v
        public void a() {
            Iterator<v<S>> it = r.this.f79223a.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }

        @Override // com.google.android.material.datepicker.v
        public void b(S s10) {
            Iterator<v<S>> it = r.this.f79223a.iterator();
            while (it.hasNext()) {
                it.next().b(s10);
            }
        }
    }

    @o0
    static <T> r<T> i(DateSelector<T> dateSelector, @h1 int i10, @o0 CalendarConstraints calendarConstraints) {
        r<T> rVar = new r<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("DATE_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        rVar.setArguments(bundle);
        return rVar;
    }

    @Override // com.google.android.material.datepicker.w
    @o0
    public DateSelector<S> g() {
        DateSelector<S> dateSelector = this.f79195c;
        if (dateSelector != null) {
            return dateSelector;
        }
        throw new IllegalStateException("dateSelector should not be null. Use MaterialTextInputPicker#newInstance() to create this fragment with a DateSelector, and call this method after the fragment has been created.");
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@q0 Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f79194b = bundle.getInt("THEME_RES_ID_KEY");
        this.f79195c = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f79196d = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    @o0
    public View onCreateView(@o0 LayoutInflater layoutInflater, @q0 ViewGroup viewGroup, @q0 Bundle bundle) {
        return this.f79195c.u1(layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f79194b)), viewGroup, bundle, this.f79196d, new a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@o0 Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f79194b);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f79195c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f79196d);
    }
}