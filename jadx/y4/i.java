package y4;

import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.annimon.stream.function.z0;
import com.applandeo.materialcalendarview.n;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import z4.p;

/* JADX INFO: compiled from: DayRowClickListener.java */
/* JADX INFO: loaded from: classes3.dex */
public class i implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.applandeo.materialcalendarview.adapters.g f119828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private z4.f f119829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f119830c;

    public i(com.applandeo.materialcalendarview.adapters.g gVar, z4.f fVar, int i10) {
        this.f119828a = gVar;
        this.f119829b = fVar;
        this.f119830c = i10 < 0 ? 11 : i10;
    }

    private void A(AdapterView<?> adapterView, View view, Calendar calendar) {
        p pVarW = this.f119828a.w();
        TextView textView = (TextView) view.findViewById(n.i.N);
        if (m(pVarW, calendar)) {
            x(textView, calendar);
            w(pVarW);
            if (adapterView.getAdapter() instanceof BaseAdapter) {
                ((BaseAdapter) adapterView.getAdapter()).notifyDataSetChanged();
            }
        }
    }

    private void B(View view, Calendar calendar) {
        TextView textView = (TextView) view.findViewById(n.i.N);
        if (o(calendar) && l(calendar)) {
            List<p> listX = this.f119828a.x();
            if (listX.size() > 1) {
                j(textView, calendar);
            }
            if (listX.size() == 1) {
                z(textView, calendar);
            }
            if (listX.isEmpty()) {
                x(textView, calendar);
            }
        }
    }

    private void C(Calendar calendar) {
        if (o(calendar) && l(calendar)) {
            if (this.f119828a.x().size() > 1) {
                this.f119828a.x().clear();
            }
            int firstDayOfWeek = calendar.getFirstDayOfWeek();
            int iQ = this.f119829b.Q();
            if (iQ >= 1 && iQ <= 7) {
                calendar.setFirstDayOfWeek(this.f119829b.Q());
            }
            calendar.set(7, calendar.getActualMinimum(7));
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(calendar.getTimeInMillis());
            calendar.set(7, calendar.getActualMaximum(7));
            Calendar calendar3 = Calendar.getInstance();
            calendar3.setTimeInMillis(calendar.getTimeInMillis());
            calendar.setFirstDayOfWeek(firstDayOfWeek);
            this.f119828a.v(new p(calendar2));
            com.annimon.stream.p.K0(com.applandeo.materialcalendarview.b.b(calendar2, calendar3)).x(new z0() { // from class: y4.c
                @Override // com.annimon.stream.function.z0
                public final boolean test(Object obj) {
                    return this.f119821a.t((Calendar) obj);
                }
            }).T(new com.annimon.stream.function.h() { // from class: y4.d
                @Override // com.annimon.stream.function.h
                public final void accept(Object obj) {
                    this.f119822a.u((Calendar) obj);
                }
            });
            this.f119828a.v(new p(calendar3));
            this.f119828a.l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(com.applandeo.materialcalendarview.m mVar) {
        mVar.e(z4.i.b(this.f119829b.o(), mVar.a()) || !n(mVar.a()));
        this.f119829b.G().a(mVar);
    }

    private void j(TextView textView, Calendar calendar) {
        com.annimon.stream.p.K0(this.f119828a.x()).T(new com.annimon.stream.function.h() { // from class: y4.h
            @Override // com.annimon.stream.function.h
            public final void accept(Object obj) {
                this.f119827a.w((p) obj);
            }
        });
        x(textView, calendar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void q(Calendar calendar) {
        i(new com.applandeo.materialcalendarview.m(calendar));
    }

    private boolean l(Calendar calendar) {
        return !z4.i.b(this.f119829b.o(), calendar);
    }

    private boolean m(p pVar, Calendar calendar) {
        return pVar != null && !calendar.equals(pVar.a()) && o(calendar) && l(calendar);
    }

    private boolean n(Calendar calendar) {
        if (this.f119829b.C() == null || !calendar.before(this.f119829b.C())) {
            return this.f119829b.A() == null || !calendar.after(this.f119829b.A());
        }
        return false;
    }

    private boolean o(Calendar calendar) {
        return calendar.get(2) == this.f119830c && n(calendar);
    }

    private boolean p(Calendar calendar, Calendar calendar2) {
        int size = com.applandeo.materialcalendarview.b.b(calendar, calendar2).size() + 1;
        int iB = this.f119829b.B();
        return iB != 0 && size >= iB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean r(Calendar calendar) {
        return !z4.i.b(this.f119829b.o(), calendar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(Calendar calendar) {
        this.f119828a.v(new p(calendar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean t(Calendar calendar) {
        return !z4.i.b(this.f119829b.o(), calendar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(Calendar calendar) {
        this.f119828a.v(new p(calendar));
    }

    private void v(final Calendar calendar) {
        if (this.f119829b.q() == null) {
            q(calendar);
        } else {
            com.annimon.stream.p.K0(this.f119829b.q()).x(new z0() { // from class: y4.e
                @Override // com.annimon.stream.function.z0
                public final boolean test(Object obj) {
                    return ((com.applandeo.materialcalendarview.m) obj).a().equals(calendar);
                }
            }).C().j(new com.annimon.stream.function.h() { // from class: y4.f
                @Override // com.annimon.stream.function.h
                public final void accept(Object obj) {
                    this.f119824a.i((com.applandeo.materialcalendarview.m) obj);
                }
            }, new Runnable() { // from class: y4.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f119825a.q(calendar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(p pVar) {
        z4.k.b(pVar.a(), z4.i.c(), (TextView) pVar.b(), this.f119829b);
    }

    private void x(TextView textView, Calendar calendar) {
        z4.k.j(textView, this.f119829b, androidx.core.content.res.i.j(textView.getContext(), n.h.f73946b));
        this.f119828a.A(new p(textView, calendar));
    }

    private void y(View view, Calendar calendar) {
        TextView textView = (TextView) view.findViewById(n.i.N);
        if (o(calendar) && l(calendar)) {
            p pVar = new p(textView, calendar);
            if (this.f119828a.x().contains(pVar)) {
                w(pVar);
            } else {
                z4.k.i(textView, this.f119829b);
            }
            this.f119828a.v(pVar);
        }
    }

    private void z(TextView textView, Calendar calendar) {
        p pVarW = this.f119828a.w();
        com.annimon.stream.p.K0(com.applandeo.materialcalendarview.b.b(pVarW.a(), calendar)).x(new z0() { // from class: y4.a
            @Override // com.annimon.stream.function.z0
            public final boolean test(Object obj) {
                return this.f119819a.r((Calendar) obj);
            }
        }).T(new com.annimon.stream.function.h() { // from class: y4.b
            @Override // com.annimon.stream.function.h
            public final void accept(Object obj) {
                this.f119820a.s((Calendar) obj);
            }
        });
        if (p(pVarW.a(), calendar)) {
            return;
        }
        z4.k.i(textView, this.f119829b);
        this.f119828a.v(new p(textView, calendar));
        this.f119828a.l();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime((Date) adapterView.getItemAtPosition(i10));
        if (this.f119829b.G() != null) {
            v(gregorianCalendar);
        }
        int iJ = this.f119829b.j();
        if (iJ == 0) {
            this.f119828a.A(new p(view, gregorianCalendar));
            return;
        }
        if (iJ == 1) {
            A(adapterView, view, gregorianCalendar);
            return;
        }
        if (iJ == 2) {
            y(view, gregorianCalendar);
        } else if (iJ == 3) {
            B(view, gregorianCalendar);
        } else {
            if (iJ != 4) {
                return;
            }
            C(gregorianCalendar);
        }
    }
}