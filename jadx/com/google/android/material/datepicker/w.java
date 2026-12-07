package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: PickerFragment.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class w<S> extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final LinkedHashSet<v<S>> f79223a = new LinkedHashSet<>();

    w() {
    }

    boolean e(v<S> vVar) {
        return this.f79223a.add(vVar);
    }

    void f() {
        this.f79223a.clear();
    }

    abstract DateSelector<S> g();

    boolean h(v<S> vVar) {
        return this.f79223a.remove(vVar);
    }
}