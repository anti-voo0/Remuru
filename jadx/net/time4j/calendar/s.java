package net.time4j.calendar;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: HebrewAnniversary.java */
/* JADX INFO: loaded from: classes7.dex */
public class s {
    private static final /* synthetic */ s[] $VALUES;
    public static final s BIRTHDAY;
    public static final s YAHRZEIT;

    /* JADX INFO: compiled from: HebrewAnniversary.java */
    enum a extends s {

        /* JADX INFO: renamed from: net.time4j.calendar.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HebrewAnniversary.java */
        class C1231a implements net.time4j.engine.t<net.time4j.engine.h, HebrewCalendar> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f113369a;

            C1231a(int i10) {
                this.f113369a = i10;
            }

            @Override // net.time4j.engine.t
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public HebrewCalendar apply(net.time4j.engine.h hVar) {
                HebrewCalendar hebrewCalendarB = s.b(hVar);
                int iW = hebrewCalendarB.w();
                u uVarI0 = hebrewCalendarB.I0();
                u uVar = u.ADAR_II;
                if (uVarI0 == uVar) {
                    int i10 = this.f113369a;
                    return HebrewCalendar.c1(i10, HebrewCalendar.Q0(i10) ? 13 : 12, iW);
                }
                u uVarI02 = hebrewCalendarB.I0();
                if (uVarI02 != u.ADAR_I || HebrewCalendar.Q0(this.f113369a)) {
                    uVar = uVarI02;
                }
                return iW <= 29 ? HebrewCalendar.b1(this.f113369a, uVar, iW) : HebrewCalendar.b1(this.f113369a, uVar, 1).f0(net.time4j.engine.i.i(iW - 1));
            }
        }

        a(String str, int i10) {
            super(str, i10);
        }

        @Override // net.time4j.calendar.s
        public net.time4j.engine.t<net.time4j.engine.h, HebrewCalendar> d(int i10) {
            return new C1231a(i10);
        }
    }

    /* JADX INFO: compiled from: HebrewAnniversary.java */
    enum b extends s {

        /* JADX INFO: compiled from: HebrewAnniversary.java */
        class a implements net.time4j.engine.t<net.time4j.engine.h, HebrewCalendar> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f113371a;

            a(int i10) {
                this.f113371a = i10;
            }

            @Override // net.time4j.engine.t
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public HebrewCalendar apply(net.time4j.engine.h hVar) {
                HebrewCalendar hebrewCalendarB = s.b(hVar);
                int iL = hebrewCalendarB.l();
                u uVarI0 = hebrewCalendarB.I0();
                int iW = hebrewCalendarB.w();
                u uVar = u.HESHVAN;
                if (uVarI0 == uVar && iW == 30 && HebrewCalendar.W0(iL + 1, uVar) == 29) {
                    return HebrewCalendar.b1(this.f113371a, u.KISLEV, 1).d0(net.time4j.engine.i.f113477b);
                }
                u uVar2 = u.KISLEV;
                if (uVarI0 == uVar2 && iW == 30 && HebrewCalendar.W0(iL + 1, uVar2) == 29) {
                    return HebrewCalendar.b1(this.f113371a, u.TEVET, 1).d0(net.time4j.engine.i.f113477b);
                }
                u uVar3 = u.ADAR_II;
                return (uVarI0 == uVar3 && HebrewCalendar.Q0(iL)) ? HebrewCalendar.b1(this.f113371a, uVar3, iW) : (uVarI0.a(false) == 12 && iW == 30 && !HebrewCalendar.Q0(this.f113371a)) ? HebrewCalendar.b1(this.f113371a, u.SHEVAT, 30) : HebrewCalendar.c1(this.f113371a, uVarI0.a(false), 1).f0(net.time4j.engine.i.i(iW - 1));
            }
        }

        b(String str, int i10) {
            super(str, i10);
        }

        @Override // net.time4j.calendar.s
        public net.time4j.engine.t<net.time4j.engine.h, HebrewCalendar> d(int i10) {
            return new a(i10);
        }
    }

    /* JADX INFO: compiled from: HebrewAnniversary.java */
    class c implements net.time4j.engine.t<net.time4j.engine.h, List<net.time4j.l0>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f113373a;

        c(int i10) {
            this.f113373a = i10;
        }

        @Override // net.time4j.engine.t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<net.time4j.l0> apply(net.time4j.engine.h hVar) {
            HebrewCalendar hebrewCalendarB = s.b(hVar);
            int iL = ((HebrewCalendar) net.time4j.l0.x1(this.f113373a, 1, 1).j0(HebrewCalendar.class)).l();
            net.time4j.l0 l0Var = (net.time4j.l0) s.this.d(iL).apply(hebrewCalendarB).j0(net.time4j.l0.class);
            net.time4j.l0 l0Var2 = (net.time4j.l0) s.this.d(iL + 1).apply(hebrewCalendarB).j0(net.time4j.l0.class);
            ArrayList arrayList = new ArrayList(2);
            if (l0Var.l() == this.f113373a) {
                arrayList.add(l0Var);
            }
            if (l0Var2.l() == this.f113373a) {
                arrayList.add(l0Var2);
            }
            return Collections.unmodifiableList(arrayList);
        }
    }

    static {
        a aVar = new a("BIRTHDAY", 0);
        BIRTHDAY = aVar;
        b bVar = new b("YAHRZEIT", 1);
        YAHRZEIT = bVar;
        $VALUES = new s[]{aVar, bVar};
    }

    private s(String str, int i10) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HebrewCalendar b(net.time4j.engine.h hVar) {
        return hVar instanceof HebrewCalendar ? (HebrewCalendar) hVar : (HebrewCalendar) HebrewCalendar.A0().y().f(hVar.d());
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) $VALUES.clone();
    }

    public net.time4j.engine.t<net.time4j.engine.h, List<net.time4j.l0>> c(int i10) {
        return new c(i10);
    }

    public net.time4j.engine.t<net.time4j.engine.h, HebrewCalendar> d(int i10) {
        throw new AbstractMethodError();
    }

    s(String str, int i10, a aVar) {
    }
}