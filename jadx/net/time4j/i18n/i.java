package net.time4j.i18n;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.time4j.format.a0;
import net.time4j.g1;

/* JADX INFO: compiled from: WeekdataProviderSPI.java */
/* JADX INFO: loaded from: classes7.dex */
public class i implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f114033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<String> f114034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, g1> f114035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, g1> f114036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, g1> f114037e;

    public i() {
        String strSubstring;
        g1 g1Var;
        HashMap map;
        URI uriF = net.time4j.base.d.c().f("i18n", i.class, "data/week.data");
        InputStream inputStreamE = net.time4j.base.d.c().e(uriF, true);
        if (inputStreamE == null) {
            try {
                inputStreamE = net.time4j.base.d.c().d(i.class, "data/week.data", true);
            } catch (IOException unused) {
            }
        }
        if (inputStreamE == null) {
            this.f114033a = "@STATIC";
            this.f114034b = Collections.EMPTY_SET;
            Map<String, g1> map2 = Collections.EMPTY_MAP;
            this.f114035c = map2;
            this.f114036d = map2;
            this.f114037e = map2;
            System.err.println("Warning: File \"data/week.data\" not found.");
            return;
        }
        this.f114033a = "@" + uriF;
        HashSet hashSet = new HashSet();
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap();
        try {
            try {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamE, "US-ASCII"));
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            this.f114034b = Collections.unmodifiableSet(hashSet);
                            this.f114035c = Collections.unmodifiableMap(map3);
                            this.f114036d = Collections.unmodifiableMap(map4);
                            this.f114037e = Collections.unmodifiableMap(map5);
                            try {
                                inputStreamE.close();
                                return;
                            } catch (IOException e10) {
                                e10.printStackTrace(System.err);
                                return;
                            }
                        }
                        if (!line.startsWith("#")) {
                            int iIndexOf = line.indexOf(61);
                            int i10 = 0;
                            String strTrim = line.substring(0, iIndexOf).trim();
                            String[] strArrSplit = line.substring(iIndexOf + 1).split(" ");
                            if (strTrim.equals("minDays-4")) {
                                int length = strArrSplit.length;
                                while (i10 < length) {
                                    String upperCase = strArrSplit[i10].trim().toUpperCase(Locale.US);
                                    if (!upperCase.isEmpty()) {
                                        hashSet.add(upperCase);
                                    }
                                    i10++;
                                }
                            } else {
                                if (strTrim.startsWith("start-")) {
                                    strSubstring = strTrim.substring(6);
                                    g1Var = g1.SATURDAY;
                                    map = map4;
                                } else if (strTrim.startsWith("end-")) {
                                    strSubstring = strTrim.substring(4);
                                    g1Var = g1.SUNDAY;
                                    map = map5;
                                } else {
                                    if (!strTrim.startsWith("first-")) {
                                        throw new IllegalStateException("Unexpected format: " + this.f114033a);
                                    }
                                    strSubstring = strTrim.substring(6);
                                    g1Var = g1.MONDAY;
                                    map = map3;
                                }
                                if (strSubstring.equals("sun")) {
                                    g1Var = g1.SUNDAY;
                                } else if (strSubstring.equals("sat")) {
                                    g1Var = g1.SATURDAY;
                                } else if (strSubstring.equals("fri")) {
                                    g1Var = g1.FRIDAY;
                                } else if (strSubstring.equals("thu")) {
                                    g1Var = g1.THURSDAY;
                                } else if (strSubstring.equals("wed")) {
                                    g1Var = g1.WEDNESDAY;
                                } else if (strSubstring.equals("tue")) {
                                    g1Var = g1.TUESDAY;
                                } else if (strSubstring.equals("mon")) {
                                    g1Var = g1.MONDAY;
                                }
                                int length2 = strArrSplit.length;
                                while (i10 < length2) {
                                    String upperCase2 = strArrSplit[i10].trim().toUpperCase(Locale.US);
                                    if (!upperCase2.isEmpty()) {
                                        map.put(upperCase2, g1Var);
                                    }
                                    i10++;
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    try {
                        inputStreamE.close();
                    } catch (IOException e11) {
                        e11.printStackTrace(System.err);
                    }
                    throw th;
                }
            } catch (Exception e12) {
                throw new IllegalStateException("Unexpected format: " + this.f114033a, e12);
            }
        } catch (UnsupportedEncodingException e13) {
            throw new AssertionError(e13);
        }
    }

    @Override // net.time4j.format.a0
    public int a(Locale locale) {
        String country = locale.getCountry();
        g1 g1Var = g1.SUNDAY;
        if (this.f114037e.containsKey(country)) {
            g1Var = this.f114037e.get(country);
        }
        return g1Var.d();
    }

    @Override // net.time4j.format.a0
    public int b(Locale locale) {
        String country = locale.getCountry();
        g1 g1Var = g1.SATURDAY;
        if (this.f114036d.containsKey(country)) {
            g1Var = this.f114036d.get(country);
        }
        return g1Var.d();
    }

    @Override // net.time4j.format.a0
    public int c(Locale locale) {
        if (this.f114034b.isEmpty()) {
            return new GregorianCalendar(locale).getMinimalDaysInFirstWeek();
        }
        String country = locale.getCountry();
        return ((country.isEmpty() && locale.getLanguage().isEmpty()) || this.f114034b.contains(country)) ? 4 : 1;
    }

    @Override // net.time4j.format.a0
    public int d(Locale locale) {
        if (this.f114035c.isEmpty()) {
            int firstDayOfWeek = new GregorianCalendar(locale).getFirstDayOfWeek();
            if (firstDayOfWeek == 1) {
                return 7;
            }
            return firstDayOfWeek - 1;
        }
        String country = locale.getCountry();
        g1 g1Var = g1.MONDAY;
        if (this.f114035c.containsKey(country)) {
            g1Var = this.f114035c.get(country);
        }
        return g1Var.d();
    }

    public String toString() {
        return getClass().getName() + this.f114033a;
    }
}