package z4;

import android.view.View;
import java.util.Calendar;

/* JADX INFO: compiled from: SelectedDay.java */
/* JADX INFO: loaded from: classes3.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f119898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Calendar f119899b;

    public p(Calendar calendar) {
        this.f119899b = calendar;
    }

    public Calendar a() {
        return this.f119899b;
    }

    public View b() {
        return this.f119898a;
    }

    public void c(View view) {
        this.f119898a = view;
    }

    public boolean equals(Object obj) {
        return obj instanceof p ? a().equals(((p) obj).a()) : obj instanceof Calendar ? a().equals(obj) : super.equals(obj);
    }

    public p(View view, Calendar calendar) {
        this.f119898a = view;
        this.f119899b = calendar;
    }
}