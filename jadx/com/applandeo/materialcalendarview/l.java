package com.applandeo.materialcalendarview;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.b;
import androidx.appcompat.widget.AppCompatButton;
import com.applandeo.materialcalendarview.exceptions.OutOfDateRangeException;
import com.applandeo.materialcalendarview.n;
import java.util.Calendar;

/* JADX INFO: compiled from: DatePicker.java */
/* JADX INFO: loaded from: classes3.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f73565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private z4.f f73566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AppCompatButton f73567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AppCompatButton f73568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AppCompatButton f73569e;

    public l(Context context, z4.f fVar) {
        this.f73565a = context;
        this.f73566b = fVar;
    }

    public static /* synthetic */ void e(CalendarView calendarView, Calendar calendar) {
        try {
            calendarView.w(calendar);
        } catch (OutOfDateRangeException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(androidx.appcompat.app.b bVar, CalendarView calendarView, View view) {
        if (this.f73566b.k()) {
            bVar.cancel();
        }
        this.f73566b.J().a(calendarView.k());
    }

    private void g() {
        if (this.f73566b.E() != 0) {
            this.f73568d.setBackgroundResource(this.f73566b.E());
        }
        if (this.f73566b.M() != 0) {
            this.f73567c.setBackgroundResource(this.f73566b.M());
        }
    }

    private void h() {
        if (this.f73566b.n() != 0) {
            this.f73569e.setTextColor(androidx.core.content.e.getColor(this.f73565a, this.f73566b.n()));
        }
        if (this.f73566b.N() != 0) {
            this.f73567c.setTextColor(androidx.core.content.e.getColor(this.f73565a, this.f73566b.N()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(boolean z10) {
        this.f73568d.setEnabled(true);
        if (this.f73566b.F() != 0) {
            this.f73568d.setTextColor(androidx.core.content.e.getColor(this.f73565a, this.f73566b.F()));
        }
    }

    private void j() {
        if (z4.i.h(this.f73566b.A(), z4.i.c()) || z4.i.i(this.f73566b.C(), z4.i.c())) {
            this.f73569e.setVisibility(8);
        }
    }

    public l k() {
        View viewInflate = LayoutInflater.from(this.f73565a).inflate(n.k.G, (ViewGroup) null);
        if (this.f73566b.L() != 0) {
            viewInflate.setBackgroundColor(this.f73566b.L());
        }
        this.f73567c = (AppCompatButton) viewInflate.findViewById(n.i.f73996q0);
        this.f73568d = (AppCompatButton) viewInflate.findViewById(n.i.B0);
        this.f73569e = (AppCompatButton) viewInflate.findViewById(n.i.f74024z1);
        j();
        h();
        g();
        i(this.f73566b.j() == 1);
        this.f73566b.I0(new y4.m() { // from class: com.applandeo.materialcalendarview.g
            @Override // y4.m
            public final void a(boolean z10) {
                this.f73558a.i(z10);
            }
        });
        final CalendarView calendarView = new CalendarView(this.f73565a, this.f73566b);
        ((FrameLayout) viewInflate.findViewById(n.i.A)).addView(calendarView);
        com.annimon.stream.j.s(this.f73566b.i()).i(new com.annimon.stream.function.h() { // from class: com.applandeo.materialcalendarview.h
            @Override // com.annimon.stream.function.h
            public final void accept(Object obj) {
                l.e(calendarView, (Calendar) obj);
            }
        });
        final androidx.appcompat.app.b bVarCreate = new b.a(this.f73565a).create();
        bVarCreate.F(viewInflate);
        this.f73567c.setOnClickListener(new View.OnClickListener() { // from class: com.applandeo.materialcalendarview.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bVarCreate.cancel();
            }
        });
        this.f73568d.setOnClickListener(new View.OnClickListener() { // from class: com.applandeo.materialcalendarview.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f73561a.f(bVarCreate, calendarView, view);
            }
        });
        this.f73569e.setOnClickListener(new View.OnClickListener() { // from class: com.applandeo.materialcalendarview.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                calendarView.P();
            }
        });
        bVarCreate.show();
        Window window = bVarCreate.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(n.g.O0);
            int dimension = (int) this.f73565a.getResources().getDimension(n.f.f73850i1);
            DisplayMetrics displayMetrics = this.f73565a.getResources().getDisplayMetrics();
            window.setLayout(Math.min(displayMetrics.widthPixels - ((int) (displayMetrics.density * 40.0f)), dimension), -2);
        }
        return this;
    }
}