package com.applandeo.materialcalendarview.adapters;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.compose.runtime.l2;
import com.annimon.stream.function.h;
import com.annimon.stream.function.z0;
import com.applandeo.materialcalendarview.m;
import com.applandeo.materialcalendarview.n;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import z4.i;
import z4.k;
import z4.n;
import z4.o;
import z4.p;

/* JADX INFO: compiled from: CalendarDayAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
class f extends ArrayAdapter<Date> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f73546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LayoutInflater f73547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f73548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Calendar f73549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private z4.f f73550e;

    f(g gVar, Context context, z4.f fVar, ArrayList<Date> arrayList, int i10) {
        super(context, fVar.z(), arrayList);
        this.f73549d = i.c();
        this.f73546a = gVar;
        this.f73550e = fVar;
        this.f73548c = i10 < 0 ? 11 : i10;
        this.f73547b = LayoutInflater.from(context);
    }

    private boolean f(Calendar calendar) {
        return !i.b(this.f73550e.o(), calendar);
    }

    private boolean g(Calendar calendar) {
        return calendar.get(2) == this.f73548c;
    }

    private boolean h(Calendar calendar) {
        return n.d(calendar, this.f73550e);
    }

    private boolean i(Calendar calendar) {
        return this.f73550e.j() != 0 && calendar.get(2) == this.f73548c && this.f73546a.x().contains(new p(calendar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(ImageView imageView, Calendar calendar, m mVar) {
        o.a(imageView, mVar.b());
        if (g(calendar) && f(calendar)) {
            return;
        }
        imageView.setAlpha(0.12f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean k(p pVar) {
        return m(pVar.a());
    }

    private void l(final ImageView imageView, final Calendar calendar) {
        if (this.f73550e.q() == null || !this.f73550e.r()) {
            imageView.setVisibility(8);
        } else {
            com.annimon.stream.p.K0(this.f73550e.q()).x(new z0() { // from class: com.applandeo.materialcalendarview.adapters.d
                @Override // com.annimon.stream.function.z0
                public final boolean test(Object obj) {
                    return ((m) obj).a().equals(calendar);
                }
            }).C().d(new h() { // from class: com.applandeo.materialcalendarview.adapters.e
                @Override // com.annimon.stream.function.h
                public final void accept(Object obj) {
                    this.f73543a.j(imageView, calendar, (m) obj);
                }
            });
        }
    }

    private boolean m(Calendar calendar) {
        if (this.f73550e.C() == null || !calendar.before(this.f73550e.C())) {
            return this.f73550e.A() == null || !calendar.after(this.f73550e.A());
        }
        return false;
    }

    private void n(View view, View view2, final TextView textView, final Calendar calendar) {
        if (!g(calendar)) {
            k.d(textView, this.f73550e.h(), 0, n.g.f73936v0);
            return;
        }
        if (!m(calendar)) {
            k.d(textView, this.f73550e.l(), 0, n.g.f73936v0);
            return;
        }
        if (!i(calendar)) {
            boolean zEquals = i.c().equals(calendar);
            if (!f(calendar) && !zEquals) {
                k.d(textView, this.f73550e.p(), 0, n.g.f73936v0);
                return;
            } else if (h(calendar)) {
                k.b(calendar, this.f73549d, textView, this.f73550e);
                return;
            } else {
                k.b(calendar, this.f73549d, textView, this.f73550e);
                return;
            }
        }
        com.annimon.stream.p.K0(this.f73546a.x()).x(new z0() { // from class: com.applandeo.materialcalendarview.adapters.a
            @Override // com.annimon.stream.function.z0
            public final boolean test(Object obj) {
                return ((p) obj).a().equals(calendar);
            }
        }).C().i(new h() { // from class: com.applandeo.materialcalendarview.adapters.b
            @Override // com.annimon.stream.function.h
            public final void accept(Object obj) {
                ((p) obj).c(textView);
            }
        });
        Typeface typefaceJ = androidx.core.content.res.i.j(this.f73547b.getContext(), n.h.f73946b);
        int iJ = this.f73550e.j();
        if (iJ != 3 && iJ != 4) {
            k.j(textView, this.f73550e, typefaceJ);
            return;
        }
        ArrayList arrayList = (ArrayList) com.annimon.stream.p.K0(this.f73546a.x()).x(new z0() { // from class: com.applandeo.materialcalendarview.adapters.c
            @Override // com.annimon.stream.function.z0
            public final boolean test(Object obj) {
                return this.f73541a.k((p) obj);
            }
        }).u2(com.annimon.stream.c.h(new com.applandeo.materialcalendarview.e())).Z2();
        if (arrayList.size() <= 1) {
            k.j(textView, this.f73550e, typefaceJ);
            return;
        }
        if (((p) arrayList.get(0)).a().equals(calendar)) {
            view2.setBackgroundColor(this.f73550e.V());
            k.j(textView, this.f73550e, typefaceJ);
        } else if (((p) l2.a(arrayList, 1)).a().equals(calendar)) {
            view.setBackgroundColor(this.f73550e.V());
            k.j(textView, this.f73550e, typefaceJ);
        } else {
            view.setBackgroundColor(this.f73550e.V());
            view2.setBackgroundColor(this.f73550e.V());
            k.k(textView, this.f73550e, typefaceJ);
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    @o0
    public View getView(int i10, View view, @o0 ViewGroup viewGroup) {
        if (view == null) {
            view = this.f73547b.inflate(this.f73550e.z(), viewGroup, false);
        }
        View viewFindViewById = view.findViewById(n.i.G1);
        View viewFindViewById2 = view.findViewById(n.i.F1);
        TextView textView = (TextView) view.findViewById(n.i.N);
        ImageView imageView = (ImageView) view.findViewById(n.i.M);
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime((Date) getItem(i10));
        if (imageView != null) {
            l(imageView, gregorianCalendar);
        }
        n(viewFindViewById, viewFindViewById2, textView, gregorianCalendar);
        textView.setText(String.valueOf(gregorianCalendar.get(5)));
        return view;
    }
}