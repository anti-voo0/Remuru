package net.time4j.calendar.astro;

import androidx.appcompat.app.x;
import androidx.compose.runtime.tooling.f0;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import net.time4j.d0;
import net.time4j.engine.o;

/* JADX INFO: compiled from: Zodiac.java */
/* JADX INFO: loaded from: classes7.dex */
public enum n {
    ARIES(9800, 26.766d, 11.048d),
    TAURUS(9801, 51.113d, 18.648d),
    GEMINI(9802, 90.218d, 23.439d),
    CANCER(9803, 120.198d, 20.542d),
    LEO(9804, 140.637d, 15.375d),
    VIRGO(9805, 174.4d, 2.423d),
    LIBRA(9806, 215.634d, -14.176d),
    SCORPIUS(9807, 238.861d, -20.359d),
    OPHIUCHUS(9934, 245.915d, -21.594d),
    SAGITTARIUS(9808, 265.968d, -23.388d),
    CAPRICORNUS(9809, 301.869d, -20.214d),
    AQUARIUS(9810, 329.79d, -12.306d),
    PISCES(9811, 352.284d, -3.331d);

    private static final Map<String, String[]> LANG_TO_NAMES;
    private static final double MEAN_SYNODIC_MONTH = 29.530588861d;
    private static final double MEAN_TROPICAL_YEAR = 365.242189d;
    private final transient c entry;
    private final transient char symbol;

    /* JADX INFO: compiled from: Zodiac.java */
    public static class a implements o<d0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f113096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n f113097b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f113098c;

        private a(char c10, n nVar, boolean z10) {
            if (c10 != 'S' && c10 != 'L') {
                throw new IllegalArgumentException(f0.a("Unsupported celestial body: ", c10));
            }
            if (nVar == null) {
                throw new IllegalArgumentException("Celestial coordinates must be finite.");
            }
            if (z10 && nVar == n.OPHIUCHUS) {
                throw new IllegalArgumentException("Ophiuchus is not an astrological zodiac sign.");
            }
            this.f113096a = c10;
            this.f113097b = nVar;
            this.f113098c = z10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private d0 c(d0 d0Var, boolean z10, boolean z11) {
            double dP;
            double dB;
            double d10;
            if (!this.f113098c) {
                n nVarE = e(z10);
                dP = n.p(d0Var, nVarE.entry.a(), nVarE.entry.b());
            } else {
                if (!z11) {
                    return d0Var;
                }
                dP = d(z10);
            }
            double dE = e.k(d0Var).e();
            if (this.f113096a == 'S') {
                dB = dP - n.i(dE);
                if (z11) {
                    dB = f(dB);
                }
                d10 = n.MEAN_TROPICAL_YEAR;
            } else {
                dB = dP - n.b(dE);
                if (z11) {
                    dB = f(dB);
                }
                d10 = n.MEAN_SYNODIC_MONTH;
            }
            double d11 = ((dB * d10) / 360.0d) + dE;
            double dMax = Math.max(dE, d11 - 5.0d);
            double d12 = d11 + 5.0d;
            while (true) {
                double d13 = (dMax + d12) / 2.0d;
                if (d12 - dMax < 1.0E-4d) {
                    return (d0) e.j(d13).s().J(d0.f113425v, TimeUnit.SECONDS);
                }
                if (f((this.f113096a == 'S' ? n.i(d13) : n.b(d13)) - dP) < 180.0d) {
                    d12 = d13;
                } else {
                    dMax = d13;
                }
            }
        }

        private int d(boolean z10) {
            n nVarE = e(z10);
            return (nVarE.ordinal() + (nVarE.compareTo(n.OPHIUCHUS) < 0 ? 0 : -1)) * 30;
        }

        private n e(boolean z10) {
            n nVarK = this.f113097b;
            if (z10) {
                nVarK = nVarK.k();
            }
            return (this.f113098c && nVarK == n.OPHIUCHUS) ? n.SAGITTARIUS : nVarK;
        }

        private static double f(double d10) {
            return d10 - (Math.floor(d10 / 360.0d) * 360.0d);
        }

        static a g(char c10, n nVar) {
            return new a(c10, nVar, false);
        }

        static a h(char c10, n nVar) {
            return new a(c10, nVar, true);
        }

        public d0 a(d0 d0Var) {
            return c(c(d0Var, false, true), false, false);
        }

        public d0 b(d0 d0Var) {
            return c(c(d0Var, true, true), true, false);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.o
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public boolean test(d0 d0Var) {
            double d10;
            double d11;
            d0 d0Var2 = (d0) d0Var.J(d0.f113425v, TimeUnit.MINUTES);
            double dE = e.k(d0Var2).e();
            double dI = this.f113096a == 'S' ? n.i(dE) : n.b(dE);
            if (this.f113098c) {
                d10 = d(false);
                d11 = d(true);
            } else {
                n nVar = this.f113097b;
                n nVarK = nVar.k();
                double dP = n.p(d0Var2, nVar.entry.a(), nVar.entry.b());
                double dP2 = n.p(d0Var2, nVarK.entry.a(), nVarK.entry.b());
                d10 = dP;
                d11 = dP2;
            }
            if (d11 < d10) {
                d11 += 360.0d;
                if (dI < 180.0d) {
                    dI += 360.0d;
                }
            }
            return dI >= d10 && dI < d11;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("", new String[]{"Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo", "Libra", "Scorpius", "Ophiuchus", "Sagittarius", "Capricornus", "Aquarius", "Pisces"});
        map.put("da", new String[]{"Vædderen", "Tyren", "Tvillingerne", "Krebsen", "Løven", "Jomfruen", "Vægten", "Skorpionen", "Slangebæreren", "Skytten", "Stenbukken", "Vandmanden", "Fiskene"});
        map.put("de", new String[]{"Widder", "Stier", "Zwillinge", "Krebs", "Löwe", "Jungfrau", "Waage", "Skorpion", "Schlangenträger", "Schütze", "Steinbock", "Wassermann", "Fische"});
        map.put("en", new String[]{"Ram", "Bull", "Twins", "Crab", "Lion", "Maiden", "Scales", "Scorpion", "Serpent-bearer", "Archer", "Capricorn", "Water-bearer", "Fish"});
        map.put("es", new String[]{"Aries", "Tauro", "Géminis", "Cáncer", "Leo", "Virgo", "Libra", "Escorpio", "Ofiuco", "Sagitario", "Capricornio", "Acuario", "Piscis"});
        map.put("fr", new String[]{"Bélier", "Taureau", "Gémeaux", "Cancer", "Lion", "Vierge", "Balance", "Scorpion", "Serpentaire", "Sagittaire", "Capricorne", "Verseau", "Poissons"});
        map.put("it", new String[]{"Ariete", "Toro", "Gemelli", "Cancro", "Leone", "Vergine", "Bilancia", "Scorpione", "Ofiuco", "Sagittario", "Capricorno", "Acquario", "Pesci"});
        map.put("nl", new String[]{"Ram", "Stier", "Tweelingen", "Kreeft", "Leeuw", "Maagd", "Weegschaal", "Schorpioen", "Slangendrager", "Schutter", "Steenbok", "Waterman", "Vissen"});
        map.put("ru", new String[]{"Овен", "Телец", "Близнецы", "Рак", "Лев", "Дева", "Весы", "Скорпион", "Змееносец", "Стрелец", "Козерог", "Водолей", "Рыбы"});
        map.put("tr", new String[]{"Koç", "Boğa", "İkizler", "Yengeç", "Aslan", "Başak", "Terazi", "Akrep", "Ophiuchus", "Yay", "Oğlak", "Kova", "Balık"});
        LANG_TO_NAMES = Collections.unmodifiableMap(map);
    }

    n(char c10, double d10, double d11) {
        this.symbol = c10;
        this.entry = new i(d10, d11);
    }

    static double b(double d10) {
        return h.t(d10);
    }

    public static n e(d0 d0Var) {
        return l('L', d0Var, false);
    }

    public static n f(d0 d0Var) {
        return l('S', d0Var, false);
    }

    private static double h(double d10) {
        return h.t(d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double i(double d10) {
        return k.TIME4J.f(d10, "solar-longitude");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static n l(char c10, d0 d0Var, boolean z10) {
        double dP;
        double dP2;
        d0 d0Var2 = (d0) d0Var.J(d0.f113425v, TimeUnit.MINUTES);
        double dE = e.k(d0Var2).e();
        double dI = c10 == 'S' ? i(dE) : h.t(dE);
        for (n nVar : values()) {
            n nVarK = nVar.k();
            if (z10) {
                n nVar2 = OPHIUCHUS;
                if (nVar != nVar2) {
                    if (nVarK == nVar2) {
                        nVarK = SAGITTARIUS;
                    }
                    int i10 = nVar.compareTo(nVar2) < 0 ? 0 : -1;
                    int i11 = nVarK.compareTo(nVar2) < 0 ? 0 : -1;
                    dP = (nVar.ordinal() + i10) * 30;
                    dP2 = (nVarK.ordinal() + i11) * 30;
                } else {
                    continue;
                }
            } else {
                dP = p(d0Var2, nVar.entry.a(), nVar.entry.b());
                dP2 = p(d0Var2, nVarK.entry.a(), nVarK.entry.b());
            }
            if (dP2 < dP) {
                dP2 += 360.0d;
                if (dI < 180.0d) {
                    dI += 360.0d;
                }
            }
            if (dI >= dP && dI < dP2) {
                return nVar;
            }
        }
        throw new NoSuchElementException("Unable to determine zodiac.");
    }

    public static n n(d0 d0Var) {
        return l('L', d0Var, true);
    }

    public static n o(d0 d0Var) {
        return l('S', d0Var, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double p(d0 d0Var, double d10, double d11) {
        double dB = e.p(d0Var).b();
        double radians = Math.toRadians(k.l(dB));
        double d12 = (((((0.018203d * dB) + 1.09468d) * dB) + 2306.2181d) * dB) / 3600.0d;
        double d13 = ((2004.3109d - (((0.041833d * dB) + 0.42665d) * dB)) * dB) / 3600.0d;
        double radians2 = Math.toRadians(d10 + ((((((0.017998d * dB) + 0.30188d) * dB) + 2306.2181d) * dB) / 3600.0d));
        double dCos = Math.cos(radians2);
        double dCos2 = Math.cos(Math.toRadians(d13));
        double dSin = Math.sin(Math.toRadians(d13));
        double dCos3 = Math.cos(Math.toRadians(d11));
        double dSin2 = Math.sin(Math.toRadians(d11));
        double radians3 = Math.toRadians(Math.toDegrees(Math.atan2(Math.sin(radians2) * dCos3, ((dCos2 * dCos3) * dCos) - (dSin * dSin2))) + d12);
        double degrees = Math.toDegrees(Math.atan2(x.a(radians, Math.tan(Math.asin((dCos2 * dSin2) + (dSin * dCos3 * dCos))), Math.cos(radians) * Math.sin(radians3)), Math.cos(radians3)));
        return degrees < 0.0d ? degrees + 360.0d : degrees;
    }

    public String g(Locale locale) {
        Map<String, String[]> map = LANG_TO_NAMES;
        String[] strArr = map.get(locale.getLanguage());
        if (strArr == null) {
            strArr = map.get("");
        }
        return strArr[ordinal()];
    }

    public char j() {
        return this.symbol;
    }

    public n k() {
        return values()[(ordinal() + 1) % 13];
    }

    public n m() {
        return values()[(ordinal() + 12) % 13];
    }
}