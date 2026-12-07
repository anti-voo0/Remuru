package com.google.zxing.client.result;

import androidx.compose.material3.internal.j1;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: CalendarParsedResult.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends q {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Pattern f90530m = Pattern.compile("P(?:(\\d+)W)?(?:(\\d+)D)?(?:T(?:(\\d+)H)?(?:(\\d+)M)?(?:(\\d+)S)?)?");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long[] f90531n = {604800000, j1.f23309b, 3600000, 60000, 1000};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Pattern f90532o = Pattern.compile("[0-9]{8}(T[0-9]{6}Z?)?");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f90533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f90534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f90535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f90536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f90537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f90538g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f90539h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String[] f90540i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f90541j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final double f90542k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final double f90543l;

    public g(String str, String str2, String str3, String str4, String str5, String str6, String[] strArr, String str7, double d10, double d11) {
        super(r.CALENDAR);
        this.f90533b = str;
        try {
            long jS = s(str2);
            this.f90534c = jS;
            if (str3 == null) {
                long jU = u(str4);
                this.f90536e = jU < 0 ? -1L : jS + jU;
            } else {
                try {
                    this.f90536e = s(str3);
                } catch (ParseException e10) {
                    throw new IllegalArgumentException(e10.toString());
                }
            }
            int length = str2.length();
            boolean z10 = false;
            this.f90535d = length == 8;
            if (str3 != null && str3.length() == 8) {
                z10 = true;
            }
            this.f90537f = z10;
            this.f90538g = str5;
            this.f90539h = str6;
            this.f90540i = strArr;
            this.f90541j = str7;
            this.f90542k = d10;
            this.f90543l = d11;
        } catch (ParseException e11) {
            throw new IllegalArgumentException(e11.toString());
        }
    }

    private static String e(boolean z10, long j10) {
        if (j10 < 0) {
            return null;
        }
        return (z10 ? DateFormat.getDateInstance(2) : DateFormat.getDateTimeInstance(2, 2)).format(Long.valueOf(j10));
    }

    private static long s(String str) throws ParseException {
        if (!f90532o.matcher(str).matches()) {
            throw new ParseException(str, 0);
        }
        if (str.length() == 8) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            return simpleDateFormat.parse(str).getTime();
        }
        if (str.length() != 16 || str.charAt(15) != 'Z') {
            return t(str);
        }
        long jT = t(str.substring(0, 15));
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        long j10 = jT + ((long) gregorianCalendar.get(15));
        gregorianCalendar.setTime(new Date(j10));
        return j10 + ((long) gregorianCalendar.get(16));
    }

    private static long t(String str) throws ParseException {
        return new SimpleDateFormat("yyyyMMdd'T'HHmmss", Locale.ENGLISH).parse(str).getTime();
    }

    private static long u(CharSequence charSequence) {
        if (charSequence == null) {
            return -1L;
        }
        Matcher matcher = f90530m.matcher(charSequence);
        if (!matcher.matches()) {
            return -1L;
        }
        long j10 = 0;
        int i10 = 0;
        while (true) {
            long[] jArr = f90531n;
            if (i10 >= jArr.length) {
                return j10;
            }
            int i11 = i10 + 1;
            String strGroup = matcher.group(i11);
            if (strGroup != null) {
                j10 = (jArr[i10] * ((long) Integer.parseInt(strGroup))) + j10;
            }
            i10 = i11;
        }
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb2 = new StringBuilder(100);
        q.c(this.f90533b, sb2);
        q.c(e(this.f90535d, this.f90534c), sb2);
        q.c(e(this.f90537f, this.f90536e), sb2);
        q.c(this.f90538g, sb2);
        q.c(this.f90539h, sb2);
        q.d(this.f90540i, sb2);
        q.c(this.f90541j, sb2);
        return sb2.toString();
    }

    public String[] f() {
        return this.f90540i;
    }

    public String g() {
        return this.f90541j;
    }

    @Deprecated
    public Date h() {
        if (this.f90536e < 0) {
            return null;
        }
        return new Date(this.f90536e);
    }

    public long i() {
        return this.f90536e;
    }

    public double j() {
        return this.f90542k;
    }

    public String k() {
        return this.f90538g;
    }

    public double l() {
        return this.f90543l;
    }

    public String m() {
        return this.f90539h;
    }

    @Deprecated
    public Date n() {
        return new Date(this.f90534c);
    }

    public long o() {
        return this.f90534c;
    }

    public String p() {
        return this.f90533b;
    }

    public boolean q() {
        return this.f90537f;
    }

    public boolean r() {
        return this.f90535d;
    }
}