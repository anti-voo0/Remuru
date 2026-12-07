package net.time4j.calendar;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectStreamException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.time4j.calendar.d;
import net.time4j.calendar.r0;
import net.time4j.engine.ChronoException;
import net.time4j.engine.k;
import net.time4j.g1;
import net.time4j.i1;
import net.time4j.w0;

/* JADX INFO: loaded from: classes7.dex */
@net.time4j.format.c("historic")
public final class HistoricCalendar extends net.time4j.engine.m<HistoricCalendar> implements net.time4j.format.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f112793b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f112794c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f112795d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f112796e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f112797f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @net.time4j.engine.d0(format = "G")
    public static final net.time4j.engine.q<net.time4j.history.j> f112798g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final net.time4j.engine.q<Integer> f112799h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @net.time4j.engine.d0(format = "y")
    public static final net.time4j.format.v<Integer> f112800i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @net.time4j.engine.d0(alt = "L", format = "M")
    public static final o0<net.time4j.e0, HistoricCalendar> f112801j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @net.time4j.engine.d0(format = "d")
    public static final o0<Integer, HistoricCalendar> f112802k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @net.time4j.engine.d0(format = "D")
    public static final o0<Integer, HistoricCalendar> f112803l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @net.time4j.engine.d0(format = "E")
    public static final o0<g1, HistoricCalendar> f112804m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final net.time4j.engine.q<Integer> f112805n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final r0<HistoricCalendar> f112806o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @net.time4j.engine.d0(format = "F")
    public static final g0<HistoricCalendar> f112807p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Map<String, net.time4j.engine.l<HistoricCalendar>> f112808q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final net.time4j.engine.k<HistoricCalendar> f112809r;
    private static final long serialVersionUID = 7723641381724201009L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient net.time4j.history.h f112810a;
    private final net.time4j.l0 gregorian;
    private final net.time4j.history.d history;

    private static class SPX implements Externalizable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f112811b = 11;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Object f112812a;

        public SPX() {
        }

        private HistoricCalendar a(ObjectInput objectInput) throws IOException {
            return (HistoricCalendar) net.time4j.l0.C1(objectInput.readLong(), net.time4j.engine.b0.UTC).h0(HistoricCalendar.class, objectInput.readUTF());
        }

        private void b(ObjectOutput objectOutput) throws IOException {
            HistoricCalendar historicCalendar = (HistoricCalendar) this.f112812a;
            objectOutput.writeUTF(historicCalendar.v0().t());
            objectOutput.writeLong(((net.time4j.l0) historicCalendar.v(net.time4j.l0.f114066p)).d());
        }

        private Object readResolve() throws ObjectStreamException {
            return this.f112812a;
        }

        @Override // java.io.Externalizable
        public void readExternal(ObjectInput objectInput) throws IOException {
            if (objectInput.readByte() != 11) {
                throw new InvalidObjectException("Unknown calendar type.");
            }
            this.f112812a = a(objectInput);
        }

        @Override // java.io.Externalizable
        public void writeExternal(ObjectOutput objectOutput) throws IOException {
            objectOutput.writeByte(11);
            b(objectOutput);
        }

        SPX(Object obj) {
            this.f112812a = obj;
        }
    }

    static class a extends net.time4j.calendar.service.i<net.time4j.e0, HistoricCalendar> {
        a(String str, Class cls, Class cls2, char c10, net.time4j.engine.v vVar, net.time4j.engine.v vVar2) {
            super(str, cls, cls2, c10, vVar, vVar2);
        }

        @Override // net.time4j.calendar.service.i
        protected String Q(net.time4j.engine.d dVar) {
            return "iso8601";
        }
    }

    static class b implements net.time4j.engine.t<HistoricCalendar, net.time4j.engine.l<HistoricCalendar>> {
        b() {
        }

        @Override // net.time4j.engine.t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.l<HistoricCalendar> apply(HistoricCalendar historicCalendar) {
            return historicCalendar.z().A(historicCalendar.t());
        }
    }

    private static class c extends net.time4j.format.d<net.time4j.history.j> implements net.time4j.format.v<net.time4j.history.j> {
        private static final long serialVersionUID = -4614710504356171166L;

        c() {
            super("ERA");
        }

        private Object readResolve() throws ObjectStreamException {
            return HistoricCalendar.f112798g;
        }

        @Override // net.time4j.format.v
        public void J0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException, ChronoException {
            if (pVar instanceof HistoricCalendar) {
                HistoricCalendar historicCalendar = (HistoricCalendar) HistoricCalendar.class.cast(pVar);
                ((net.time4j.format.v) net.time4j.format.v.class.cast(historicCalendar.history.i())).J0(historicCalendar, appendable, dVar);
            } else {
                throw new ChronoException("Cannot cast to historic calendar: " + pVar);
            }
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public net.time4j.history.j y0() {
            return net.time4j.history.j.AD;
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public net.time4j.history.j Y0() {
            return net.time4j.history.j.BC;
        }

        @Override // net.time4j.format.v
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public net.time4j.history.j z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
            net.time4j.history.d dVarX0 = HistoricCalendar.x0(dVar);
            if (dVarX0 == null) {
                return null;
            }
            return (net.time4j.history.j) net.time4j.history.j.class.cast(((net.time4j.format.v) net.time4j.format.v.class.cast(dVarX0.i())).z(charSequence, parsePosition, dVar));
        }

        @Override // net.time4j.engine.q
        public boolean Z0() {
            return false;
        }

        @Override // net.time4j.engine.q
        public Class<net.time4j.history.j> getType() {
            return net.time4j.history.j.class;
        }

        @Override // net.time4j.engine.e, net.time4j.engine.q
        public char l() {
            return 'G';
        }

        @Override // net.time4j.engine.q
        public boolean s0() {
            return true;
        }
    }

    private static class d implements net.time4j.engine.a0<HistoricCalendar, net.time4j.history.j> {
        private d() {
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q a(HistoricCalendar historicCalendar) {
            c(historicCalendar);
            throw null;
        }

        public net.time4j.engine.q<?> b(HistoricCalendar historicCalendar) {
            throw new UnsupportedOperationException("Never called.");
        }

        public net.time4j.engine.q<?> c(HistoricCalendar historicCalendar) {
            throw new UnsupportedOperationException("Never called.");
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.history.j u(HistoricCalendar historicCalendar) {
            net.time4j.history.j jVarU0 = historicCalendar.u0();
            return jVarU0 == net.time4j.history.j.BC ? net.time4j.history.j.AD : jVarU0;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public net.time4j.history.j v(HistoricCalendar historicCalendar) {
            net.time4j.history.j jVarU0 = historicCalendar.u0();
            return jVarU0 == net.time4j.history.j.AD ? net.time4j.history.j.BC : jVarU0;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public net.time4j.history.j p(HistoricCalendar historicCalendar) {
            return historicCalendar.u0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(HistoricCalendar historicCalendar, net.time4j.history.j jVar) {
            return jVar != null && historicCalendar.f112810a.c() == jVar;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public HistoricCalendar o(HistoricCalendar historicCalendar, net.time4j.history.j jVar, boolean z10) {
            if (jVar == null || historicCalendar.f112810a.c() != jVar) {
                throw new IllegalArgumentException(jVar.name());
            }
            return historicCalendar;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q r(HistoricCalendar historicCalendar) {
            b(historicCalendar);
            throw null;
        }

        d(a aVar) {
        }
    }

    private static class e implements net.time4j.engine.a0<HistoricCalendar, net.time4j.l0> {
        private e() {
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q a(HistoricCalendar historicCalendar) {
            c(historicCalendar);
            throw null;
        }

        public net.time4j.engine.q<?> b(HistoricCalendar historicCalendar) {
            throw new UnsupportedOperationException("Never called.");
        }

        public net.time4j.engine.q<?> c(HistoricCalendar historicCalendar) {
            throw new UnsupportedOperationException("Never called.");
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.l0 u(HistoricCalendar historicCalendar) {
            return historicCalendar.history.d((net.time4j.history.h) historicCalendar.gregorian.p(historicCalendar.history.f()));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public net.time4j.l0 v(HistoricCalendar historicCalendar) {
            return historicCalendar.history.d((net.time4j.history.h) historicCalendar.gregorian.i(historicCalendar.history.f()));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public net.time4j.l0 p(HistoricCalendar historicCalendar) {
            return historicCalendar.gregorian;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(HistoricCalendar historicCalendar, net.time4j.l0 l0Var) {
            if (l0Var == null) {
                return false;
            }
            try {
                historicCalendar.history.e(l0Var);
                return true;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public HistoricCalendar o(HistoricCalendar historicCalendar, net.time4j.l0 l0Var, boolean z10) {
            return new HistoricCalendar(historicCalendar.history, l0Var, (a) null);
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q r(HistoricCalendar historicCalendar) {
            b(historicCalendar);
            throw null;
        }

        e(a aVar) {
        }
    }

    private static class f implements net.time4j.engine.e0<HistoricCalendar> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f112813a;

        f(int i10) {
            this.f112813a = i10;
        }

        private net.time4j.engine.q<Integer> e(HistoricCalendar historicCalendar) {
            int i10 = this.f112813a;
            if (i10 == 0) {
                return historicCalendar.history.M();
            }
            if (i10 == 2) {
                return historicCalendar.history.g();
            }
            if (i10 == 3) {
                return historicCalendar.history.h();
            }
            if (i10 == 4) {
                return historicCalendar.history.b();
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112813a);
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q a(Object obj) {
            c((HistoricCalendar) obj);
            return null;
        }

        public net.time4j.engine.q<?> b(HistoricCalendar historicCalendar) {
            int i10 = this.f112813a;
            if (i10 == 2 || i10 == 3) {
                return null;
            }
            throw new UnsupportedOperationException("Never called.");
        }

        public net.time4j.engine.q<?> c(HistoricCalendar historicCalendar) {
            int i10 = this.f112813a;
            if (i10 == 2 || i10 == 3) {
                return null;
            }
            throw new UnsupportedOperationException("Never called.");
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public int getInt(HistoricCalendar historicCalendar) {
            int i10 = this.f112813a;
            if (i10 == 0) {
                return historicCalendar.f112810a.e();
            }
            if (i10 == 2) {
                return historicCalendar.f112810a.b();
            }
            if (i10 != 5) {
                return historicCalendar.s(e(historicCalendar));
            }
            int iB = historicCalendar.f112810a.b();
            net.time4j.history.j jVarC = historicCalendar.f112810a.c();
            int iE = historicCalendar.f112810a.e();
            int iD = historicCalendar.f112810a.d();
            int i11 = 0;
            for (int i12 = 1; i12 < iB; i12++) {
                if (!historicCalendar.history.B(net.time4j.history.h.g(jVarC, iE, iD, i12))) {
                    i11++;
                }
            }
            return iB - i11;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer u(HistoricCalendar historicCalendar) {
            if (this.f112813a != 5) {
                return (Integer) historicCalendar.p(e(historicCalendar));
            }
            int iIntValue = ((Integer) historicCalendar.p(historicCalendar.history.g())).intValue();
            net.time4j.history.j jVarC = historicCalendar.f112810a.c();
            int iE = historicCalendar.f112810a.e();
            int iD = historicCalendar.f112810a.d();
            int i10 = 0;
            for (int i11 = 1; i11 <= iIntValue; i11++) {
                if (!historicCalendar.history.B(net.time4j.history.h.g(jVarC, iE, iD, i11))) {
                    i10++;
                }
            }
            return Integer.valueOf(iIntValue - i10);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Integer v(HistoricCalendar historicCalendar) {
            if (this.f112813a == 5) {
                int iB = historicCalendar.f112810a.b();
                net.time4j.history.j jVarC = historicCalendar.f112810a.c();
                int iE = historicCalendar.f112810a.e();
                int iD = historicCalendar.f112810a.d();
                for (int i10 = 1; i10 <= iB; i10++) {
                    if (historicCalendar.history.B(net.time4j.history.h.g(jVarC, iE, iD, i10))) {
                        return Integer.valueOf(i10);
                    }
                }
            }
            return (Integer) historicCalendar.i(e(historicCalendar));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Integer p(HistoricCalendar historicCalendar) {
            return Integer.valueOf(getInt(historicCalendar));
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public boolean k(HistoricCalendar historicCalendar, int i10) {
            if (this.f112813a == 5) {
                return false;
            }
            return historicCalendar.D(e(historicCalendar), i10);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public boolean l(HistoricCalendar historicCalendar, Integer num) {
            if (num == null || this.f112813a == 5) {
                return false;
            }
            return historicCalendar.F(e(historicCalendar), num);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public HistoricCalendar d(HistoricCalendar historicCalendar, int i10, boolean z10) {
            return (HistoricCalendar) historicCalendar.H(e(historicCalendar), i10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public HistoricCalendar o(HistoricCalendar historicCalendar, Integer num, boolean z10) {
            return (HistoricCalendar) historicCalendar.J(e(historicCalendar), num);
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q r(Object obj) {
            b((HistoricCalendar) obj);
            return null;
        }
    }

    private static class g implements net.time4j.engine.u<HistoricCalendar> {
        private g() {
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.x<?> a() {
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public HistoricCalendar k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
            net.time4j.tz.k kVarG;
            String str = (String) dVar.b(net.time4j.format.a.f113538t, "");
            if (str.isEmpty()) {
                return null;
            }
            net.time4j.engine.c<net.time4j.tz.k> cVar = net.time4j.format.a.f113522d;
            if (dVar.c(cVar)) {
                kVarG = (net.time4j.tz.k) dVar.a(cVar);
            } else {
                if (!((net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART)).a()) {
                    return null;
                }
                kVarG = net.time4j.tz.l.e0().G();
            }
            return (HistoricCalendar) net.time4j.d0.B0(eVar.a()).h1(HistoricCalendar.f112809r, str, kVarG, (net.time4j.engine.g0) dVar.b(net.time4j.format.a.f113539u, p())).k();
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public HistoricCalendar d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            net.time4j.history.d dVarX0 = HistoricCalendar.x0(dVar);
            a aVar = null;
            if (dVarX0 == null) {
                rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Cannot find any calendar history.");
                return null;
            }
            net.time4j.engine.q<?> qVar = HistoricCalendar.f112798g;
            if (rVar.o(qVar)) {
                net.time4j.history.j jVar = (net.time4j.history.j) rVar.v(qVar);
                rVar.J(qVar, null);
                rVar.J(dVarX0.i(), jVar);
            }
            net.time4j.format.v<Integer> vVar = HistoricCalendar.f112800i;
            if (rVar.o(vVar)) {
                int iS = rVar.s(vVar);
                rVar.J(vVar, null);
                rVar.H(dVarX0.M(), iS);
            }
            o0<Integer, HistoricCalendar> o0Var = HistoricCalendar.f112803l;
            if (rVar.o(o0Var)) {
                int iS2 = rVar.s(o0Var);
                rVar.J(o0Var, null);
                rVar.H(dVarX0.h(), iS2);
            } else {
                o0<net.time4j.e0, HistoricCalendar> o0Var2 = HistoricCalendar.f112801j;
                if (rVar.o(o0Var2)) {
                    net.time4j.e0 e0Var = (net.time4j.e0) rVar.v(o0Var2);
                    rVar.J(o0Var2, null);
                    rVar.H(dVarX0.C(), e0Var.h());
                }
                o0<Integer, HistoricCalendar> o0Var3 = HistoricCalendar.f112802k;
                if (rVar.o(o0Var3)) {
                    int iS3 = rVar.s(o0Var3);
                    rVar.J(o0Var3, null);
                    rVar.H(dVarX0.g(), iS3);
                }
            }
            net.time4j.engine.r<?> rVarF = new net.time4j.i18n.b().f(rVar, dVarX0, dVar);
            net.time4j.f fVar = net.time4j.l0.f114066p;
            if (rVarF.o(fVar)) {
                return new HistoricCalendar(dVarX0, (net.time4j.l0) rVarF.v(fVar), aVar);
            }
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.p h(HistoricCalendar historicCalendar, net.time4j.engine.d dVar) {
            return historicCalendar;
        }

        @Override // net.time4j.engine.u
        public int g() {
            return net.time4j.l0.Y0().g();
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.g0 p() {
            return net.time4j.engine.g0.f113460a;
        }

        @Override // net.time4j.engine.u
        public String r(net.time4j.engine.z zVar, Locale locale) {
            return net.time4j.calendar.service.c.a("generic", zVar, locale);
        }

        g(a aVar) {
        }
    }

    private static class h implements net.time4j.engine.v<HistoricCalendar> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f112814a;

        h(boolean z10) {
            this.f112814a = z10;
        }

        @Override // net.time4j.engine.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public HistoricCalendar apply(HistoricCalendar historicCalendar) {
            net.time4j.history.j jVarC = historicCalendar.f112810a.c();
            int iE = historicCalendar.f112810a.e();
            int iD = historicCalendar.f112810a.d() + (this.f112814a ? -1 : 1);
            int iB = historicCalendar.f112810a.b();
            if (iD > 12) {
                if (jVarC == net.time4j.history.j.BC) {
                    iE--;
                    if (iE == 0) {
                        jVarC = net.time4j.history.j.AD;
                        iE = 1;
                        iD = 1;
                    }
                } else {
                    iE++;
                }
                iD = 1;
            } else if (iD < 1) {
                net.time4j.history.j jVar = net.time4j.history.j.BC;
                if (jVarC == jVar) {
                    iE++;
                } else {
                    iE--;
                    if (iE == 0 && jVarC == net.time4j.history.j.AD) {
                        jVarC = jVar;
                        iE = 1;
                    }
                }
                iD = 12;
            }
            net.time4j.history.h hVarG = net.time4j.history.h.g(jVarC, iE, iD, iB);
            int i10 = iB;
            while (i10 > 1 && !historicCalendar.history.B(hVarG)) {
                i10--;
                hVarG = net.time4j.history.h.g(jVarC, iE, iD, i10);
            }
            if (i10 == 1) {
                while (iB <= 31 && !historicCalendar.history.B(hVarG)) {
                    iB++;
                    hVarG = net.time4j.history.h.g(jVarC, iE, iD, iB);
                }
            }
            return new HistoricCalendar(historicCalendar.history, hVarG, (a) null);
        }
    }

    private static class i implements net.time4j.engine.a0<HistoricCalendar, net.time4j.e0> {
        private i() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(HistoricCalendar historicCalendar) {
            return HistoricCalendar.f112802k;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(HistoricCalendar historicCalendar) {
            return HistoricCalendar.f112802k;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.e0 u(HistoricCalendar historicCalendar) {
            return net.time4j.e0.n(((Integer) historicCalendar.p(historicCalendar.history.C())).intValue());
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public net.time4j.e0 v(HistoricCalendar historicCalendar) {
            return net.time4j.e0.n(((Integer) historicCalendar.i(historicCalendar.history.C())).intValue());
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public net.time4j.e0 p(HistoricCalendar historicCalendar) {
            return historicCalendar.y0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(HistoricCalendar historicCalendar, net.time4j.e0 e0Var) {
            if (e0Var == null) {
                return false;
            }
            return historicCalendar.D(historicCalendar.history.C(), e0Var.h());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public HistoricCalendar o(HistoricCalendar historicCalendar, net.time4j.e0 e0Var, boolean z10) {
            return (HistoricCalendar) historicCalendar.H(historicCalendar.history.C(), e0Var.h());
        }

        i(a aVar) {
        }
    }

    private static class k implements net.time4j.engine.l<HistoricCalendar> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.history.d f112817a;

        k(net.time4j.history.d dVar) {
            this.f112817a = dVar;
        }

        @Override // net.time4j.engine.l
        public List<net.time4j.engine.j> b() {
            ArrayList arrayList = new ArrayList();
            for (net.time4j.history.j jVar : net.time4j.history.j.values()) {
                arrayList.add(jVar);
            }
            return Collections.unmodifiableList(arrayList);
        }

        @Override // net.time4j.engine.l
        public long e() {
            return this.f112817a.d((net.time4j.history.h) net.time4j.l0.x1(2000, 1, 1).p(this.f112817a.f())).d();
        }

        @Override // net.time4j.engine.l
        public long g() {
            return this.f112817a.d((net.time4j.history.h) net.time4j.l0.x1(2000, 1, 1).i(this.f112817a.f())).d();
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public long a(HistoricCalendar historicCalendar) {
            return historicCalendar.gregorian.d();
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public HistoricCalendar f(long j10) {
            return new HistoricCalendar(this.f112817a, net.time4j.l0.C1(j10, net.time4j.engine.b0.UTC), (a) null);
        }
    }

    private static class l extends ConcurrentHashMap<String, net.time4j.engine.l<HistoricCalendar>> {
        private l() {
        }

        @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.l<HistoricCalendar> get(Object obj) {
            net.time4j.engine.l<HistoricCalendar> lVar = (net.time4j.engine.l) super.get(obj);
            if (lVar != null) {
                return lVar;
            }
            String string = obj.toString();
            try {
                k kVar = new k(net.time4j.history.d.j(string));
                net.time4j.engine.l<HistoricCalendar> lVarPutIfAbsent = putIfAbsent(string, kVar);
                return lVarPutIfAbsent != null ? lVarPutIfAbsent : kVar;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        l(a aVar) {
        }
    }

    private static class m extends j implements ec.a {
        private static final long serialVersionUID = 6400379438892131807L;

        /* synthetic */ m(a aVar) {
            this();
        }

        private Object readResolve() throws ObjectStreamException {
            return HistoricCalendar.f112800i;
        }

        @Override // ec.a
        public void D0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, net.time4j.format.j jVar, char c10, int i10, int i11) throws IOException, ChronoException {
            if (pVar instanceof HistoricCalendar) {
                ((ec.a) ec.a.class.cast(((HistoricCalendar) HistoricCalendar.class.cast(pVar)).history.M())).D0(pVar, appendable, dVar, jVar, c10, i10, i11);
            } else {
                throw new ChronoException("Cannot cast to historic calendar: " + pVar);
            }
        }

        @Override // ec.a
        public Integer F(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar, net.time4j.engine.r<?> rVar) {
            net.time4j.history.d dVarX0 = HistoricCalendar.x0(dVar);
            if (dVarX0 == null) {
                return null;
            }
            return ((ec.a) ec.a.class.cast(dVarX0.M())).F(charSequence, parsePosition, dVar, rVar);
        }

        @Override // net.time4j.format.v
        public void J0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException, ChronoException {
            if (pVar instanceof HistoricCalendar) {
                HistoricCalendar historicCalendar = (HistoricCalendar) HistoricCalendar.class.cast(pVar);
                historicCalendar.history.M().J0(historicCalendar, appendable, dVar);
            } else {
                throw new ChronoException("Cannot cast to historic calendar: " + pVar);
            }
        }

        @Override // net.time4j.format.v
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public Integer z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
            net.time4j.history.d dVarX0 = HistoricCalendar.x0(dVar);
            if (dVarX0 == null) {
                return null;
            }
            return dVarX0.M().z(charSequence, parsePosition, dVar);
        }

        @Override // net.time4j.engine.e, net.time4j.engine.q
        public char l() {
            return 'y';
        }

        private m() {
            super("YEAR_OF_ERA", 1, 999999999, null);
        }
    }

    static {
        c cVar = new c();
        f112798g = cVar;
        a aVar = null;
        j jVar = new j("CENTURY_OF_ERA", net.time4j.history.d.E().b().Y0().intValue(), net.time4j.history.d.E().b().y0().intValue(), aVar);
        f112799h = jVar;
        m mVar = new m(aVar);
        f112800i = mVar;
        a aVar2 = new a("MONTH_OF_YEAR", HistoricCalendar.class, net.time4j.e0.class, 'M', new h(true), new h(false));
        f112801j = aVar2;
        net.time4j.calendar.service.j jVar2 = new net.time4j.calendar.service.j("DAY_OF_MONTH", HistoricCalendar.class, 1, 31, 'd');
        f112802k = jVar2;
        net.time4j.calendar.service.j jVar3 = new net.time4j.calendar.service.j("DAY_OF_YEAR", HistoricCalendar.class, 1, 365, 'D');
        f112803l = jVar3;
        net.time4j.calendar.service.k kVar = new net.time4j.calendar.service.k(HistoricCalendar.class, t0());
        f112804m = kVar;
        j jVar4 = new j("HC_CONTINUOUS_DOM", 1, 31, aVar);
        f112805n = jVar4;
        r0<HistoricCalendar> r0Var = new r0<>(HistoricCalendar.class, jVar4, kVar);
        f112806o = r0Var;
        f112807p = r0Var;
        l lVar = new l();
        net.time4j.history.d dVarE = net.time4j.history.d.E();
        lVar.put(dVarE.t(), new k(dVarE));
        f112808q = lVar;
        k.b bVarI = k.b.i(HistoricCalendar.class, new g(), lVar);
        bVarI.f(net.time4j.l0.f114066p, new e());
        bVarI.f(cVar, new d());
        bVarI.f(jVar, new f(4));
        bVarI.f(mVar, new f(0));
        bVarI.f(aVar2, new i());
        bVarI.f(net.time4j.calendar.d.f113148a, new l0(lVar, jVar3));
        bVarI.f(jVar4, new f(5));
        bVarI.f(jVar2, new f(2));
        bVarI.f(jVar3, new f(3));
        bVarI.f(kVar, new s0(t0(), new b()));
        bVarI.f(r0Var, new r0.a(r0Var));
        bVarI.g(new d.h(HistoricCalendar.class, jVar2, jVar3, t0()));
        f112809r = bVarI.c();
    }

    /* synthetic */ HistoricCalendar(net.time4j.history.d dVar, net.time4j.l0 l0Var, a aVar) {
        this(dVar, l0Var);
    }

    public static HistoricCalendar C0(net.time4j.history.d dVar) {
        return (HistoricCalendar) w0.g().d(f112809r, dVar, net.time4j.engine.g0.f113460a).k();
    }

    private static HistoricCalendar D0(net.time4j.history.d dVar, net.time4j.history.h hVar) {
        if (dVar.B(hVar)) {
            return new HistoricCalendar(dVar, hVar);
        }
        throw new IllegalArgumentException("Historic date \"" + hVar + "\" invalid in history: " + dVar);
    }

    public static HistoricCalendar E0(net.time4j.history.d dVar, net.time4j.history.j jVar, int i10, int i11, int i12) {
        return F0(dVar, jVar, i10, net.time4j.history.p.DUAL_DATING, i11, i12);
    }

    public static HistoricCalendar F0(net.time4j.history.d dVar, net.time4j.history.j jVar, int i10, net.time4j.history.p pVar, int i11, int i12) {
        return D0(dVar, net.time4j.history.h.h(jVar, i10, i11, i12, pVar, dVar.w()));
    }

    public static net.time4j.engine.k<HistoricCalendar> j0() {
        return f112809r;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    public static i1 t0() {
        return i1.l(g1.SUNDAY, 1);
    }

    private Object writeReplace() {
        return new SPX(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static net.time4j.history.d x0(net.time4j.engine.d dVar) {
        net.time4j.engine.c<net.time4j.history.d> cVar = net.time4j.history.internal.a.f113943a;
        if (dVar.c(cVar)) {
            return (net.time4j.history.d) dVar.a(cVar);
        }
        if (((String) dVar.b(net.time4j.format.a.f113520b, "iso8601")).equals("historic")) {
            net.time4j.engine.c<String> cVar2 = net.time4j.format.a.f113538t;
            if (dVar.c(cVar2)) {
                return net.time4j.history.d.j((String) dVar.a(cVar2));
            }
        }
        if (((net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART)).c()) {
            return null;
        }
        return net.time4j.history.d.D((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT));
    }

    @Override // net.time4j.engine.r
    protected net.time4j.engine.r A() {
        return this;
    }

    public int A0() {
        return this.history.v(this.f112810a.c(), l());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HistoricCalendar B0() {
        return (HistoricCalendar) K(f112802k.m());
    }

    public HistoricCalendar G0() {
        return D0(this.history, this.history.m(this.f112810a.c(), l()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.time4j.engine.m
    /* JADX INFO: renamed from: N */
    public net.time4j.engine.k<HistoricCalendar> z() {
        return f112809r;
    }

    @Override // net.time4j.engine.m
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HistoricCalendar) {
            HistoricCalendar historicCalendar = (HistoricCalendar) obj;
            if (this.gregorian.equals(historicCalendar.gregorian) && this.history.equals(historicCalendar.history) && this.f112810a.equals(historicCalendar.f112810a)) {
                return true;
            }
        }
        return false;
    }

    public net.time4j.u<HistoricCalendar> h0(net.time4j.m0 m0Var) {
        return net.time4j.u.e(this, m0Var);
    }

    @Override // net.time4j.engine.m
    public int hashCode() {
        return (this.history.hashCode() * 31) + (this.gregorian.hashCode() * 17);
    }

    public net.time4j.u<HistoricCalendar> i0(int i10, int i11) {
        return net.time4j.u.e(this, net.time4j.m0.g1(i10, i11));
    }

    public int k0() {
        return s(this.history.b());
    }

    public int l() {
        return this.f112810a.f(this.history.w());
    }

    protected HistoricCalendar q0() {
        return this;
    }

    public g1 r0() {
        return g1.k(net.time4j.base.c.d(this.gregorian.d() + 5, 7) + 1);
    }

    public int s0() {
        return ((Integer) v(f112803l)).intValue();
    }

    @Override // net.time4j.engine.q0
    public String t() {
        return this.history.t();
    }

    @Override // net.time4j.engine.m
    public String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.f112810a);
        sb2.append('[');
        sb2.append(this.history);
        sb2.append(']');
        return sb2.toString();
    }

    public net.time4j.history.j u0() {
        return this.f112810a.c();
    }

    public net.time4j.history.d v0() {
        return this.history;
    }

    public int w() {
        return this.f112810a.b();
    }

    public net.time4j.e0 y0() {
        return net.time4j.e0.n(this.f112810a.d());
    }

    @Override // net.time4j.engine.m, net.time4j.engine.r
    protected net.time4j.engine.x z() {
        return f112809r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int z0() {
        try {
            o0<Integer, HistoricCalendar> o0Var = f112802k;
            return ((int) net.time4j.engine.i.b(((HistoricCalendar) H(o0Var, ((Integer) i(o0Var)).intValue())).gregorian, ((HistoricCalendar) H(o0Var, ((Integer) p(o0Var)).intValue())).gregorian).d()) + 1;
        } catch (RuntimeException unused) {
            return -1;
        }
    }

    /* synthetic */ HistoricCalendar(net.time4j.history.d dVar, net.time4j.history.h hVar, a aVar) {
        this(dVar, hVar);
    }

    private static class j extends net.time4j.format.d<Integer> {
        private static final long serialVersionUID = 3808762239145701486L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final transient Integer f112815b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final transient Integer f112816c;

        private j(String str, int i10, int i11) {
            super(str);
            this.f112815b = Integer.valueOf(i10);
            this.f112816c = Integer.valueOf(i11);
        }

        private Object readResolve() throws ObjectStreamException {
            String strName = name();
            if (strName.equals("HC_CONTINUOUS_DOM")) {
                return HistoricCalendar.f112805n;
            }
            if (strName.equals("CENTURY_OF_ERA")) {
                return HistoricCalendar.f112799h;
            }
            throw new InvalidObjectException("Unknown element: ".concat(strName));
        }

        @Override // net.time4j.engine.e
        protected boolean A(net.time4j.engine.e<?> eVar) {
            j jVar = (j) eVar;
            return this.f112815b.equals(jVar.f112815b) && this.f112816c.equals(jVar.f112816c);
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Integer y0() {
            return this.f112816c;
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public Integer Y0() {
            return this.f112815b;
        }

        @Override // net.time4j.engine.q
        public boolean Z0() {
            return false;
        }

        @Override // net.time4j.engine.q
        public Class<Integer> getType() {
            return Integer.class;
        }

        @Override // net.time4j.engine.q
        public boolean s0() {
            return true;
        }

        /* synthetic */ j(String str, int i10, int i11, a aVar) {
            this(str, i10, i11);
        }
    }

    private HistoricCalendar(net.time4j.history.d dVar, net.time4j.history.h hVar) {
        this.gregorian = dVar.d(hVar);
        this.f112810a = hVar;
        this.history = dVar;
    }

    private HistoricCalendar(net.time4j.history.d dVar, net.time4j.l0 l0Var) {
        this.f112810a = dVar.e(l0Var);
        this.gregorian = l0Var;
        this.history = dVar;
    }
}