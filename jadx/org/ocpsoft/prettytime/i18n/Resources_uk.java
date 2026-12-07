package org.ocpsoft.prettytime.i18n;

import java.lang.reflect.Array;
import java.util.ListResourceBundle;
import org.ocpsoft.prettytime.Duration;
import org.ocpsoft.prettytime.TimeFormat;
import org.ocpsoft.prettytime.TimeUnit;
import org.ocpsoft.prettytime.impl.c;
import org.ocpsoft.prettytime.units.Century;
import org.ocpsoft.prettytime.units.Day;
import org.ocpsoft.prettytime.units.Decade;
import org.ocpsoft.prettytime.units.Hour;
import org.ocpsoft.prettytime.units.JustNow;
import org.ocpsoft.prettytime.units.Millennium;
import org.ocpsoft.prettytime.units.Millisecond;
import org.ocpsoft.prettytime.units.Minute;
import org.ocpsoft.prettytime.units.Month;
import org.ocpsoft.prettytime.units.Second;
import org.ocpsoft.prettytime.units.Week;
import org.ocpsoft.prettytime.units.Year;

/* JADX INFO: loaded from: classes7.dex */
public class Resources_uk extends ListResourceBundle implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object[][] f117923a = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f117924b = 50;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f117925c = 3;

    private static class TimeFormatAided implements TimeFormat {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String[] f117927a;

        public TimeFormatAided(String... strArr) {
            if (strArr.length != 3) {
                throw new IllegalArgumentException("Wrong plural forms number for slavic language!");
            }
            this.f117927a = strArr;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private String e(boolean z10, boolean z11, long j10, String str) {
            char c10;
            long j11 = j10 % 10;
            if (j11 == 1 && j10 % 100 != 11) {
                c10 = 0;
            } else if (j11 < 2 || j11 > 4) {
                c10 = 2;
            } else {
                long j12 = j10 % 100;
                if (j12 < 10 || j12 >= 20) {
                    c10 = 1;
                }
            }
            if (c10 > 3) {
                throw new IllegalStateException("Wrong plural index was calculated somehow for slavic language");
            }
            StringBuilder sb2 = new StringBuilder();
            if (z11) {
                sb2.append("через ");
            }
            sb2.append(str);
            sb2.append(' ');
            sb2.append(this.f117927a[c10]);
            if (z10) {
                sb2.append(" тому");
            }
            return sb2.toString();
        }

        @Override // org.ocpsoft.prettytime.TimeFormat
        public String a(Duration duration, String str) {
            return e(duration.e(), duration.b(), duration.d(50), str);
        }

        @Override // org.ocpsoft.prettytime.TimeFormat
        public String b(Duration duration) {
            long jD = duration.d(50);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(jD);
            return sb2.toString();
        }

        @Override // org.ocpsoft.prettytime.TimeFormat
        public String c(Duration duration, String str) {
            return e(duration.e(), duration.b(), duration.f(), str);
        }

        @Override // org.ocpsoft.prettytime.TimeFormat
        public String d(Duration duration) {
            long jF = duration.f();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(jF);
            return sb2.toString();
        }
    }

    @Override // org.ocpsoft.prettytime.impl.c
    public TimeFormat a(TimeUnit timeUnit) {
        if (timeUnit instanceof JustNow) {
            return new TimeFormat() { // from class: org.ocpsoft.prettytime.i18n.Resources_uk.1
                private String e(Duration duration) {
                    if (duration.b()) {
                        return "зараз";
                    }
                    if (duration.e()) {
                        return "щойно";
                    }
                    return null;
                }

                @Override // org.ocpsoft.prettytime.TimeFormat
                public String a(Duration duration, String str) {
                    return str;
                }

                @Override // org.ocpsoft.prettytime.TimeFormat
                public String b(Duration duration) {
                    return e(duration);
                }

                @Override // org.ocpsoft.prettytime.TimeFormat
                public String c(Duration duration, String str) {
                    return str;
                }

                @Override // org.ocpsoft.prettytime.TimeFormat
                public String d(Duration duration) {
                    return e(duration);
                }
            };
        }
        if (timeUnit instanceof Century) {
            return new TimeFormatAided("століття", "століття", "столітть");
        }
        if (timeUnit instanceof Day) {
            return new TimeFormatAided("день", "дні", "днів");
        }
        if (timeUnit instanceof Decade) {
            return new TimeFormatAided("десятиліття", "десятиліття", "десятиліть");
        }
        if (timeUnit instanceof Hour) {
            return new TimeFormatAided("годину", "години", "годин");
        }
        if (timeUnit instanceof Millennium) {
            return new TimeFormatAided("тисячоліття", "тисячоліття", "тисячоліть");
        }
        if (timeUnit instanceof Millisecond) {
            return new TimeFormatAided("мілісекунду", "мілісекунди", "мілісекунд");
        }
        if (timeUnit instanceof Minute) {
            return new TimeFormatAided("хвилину", "хвилини", "хвилин");
        }
        if (timeUnit instanceof Month) {
            return new TimeFormatAided("місяць", "місяці", "місяців");
        }
        if (timeUnit instanceof Second) {
            return new TimeFormatAided("секунду", "секунди", "секунд");
        }
        if (timeUnit instanceof Week) {
            return new TimeFormatAided("тиждень", "тижні", "тижнів");
        }
        if (timeUnit instanceof Year) {
            return new TimeFormatAided("рік", "роки", "років");
        }
        return null;
    }

    @Override // java.util.ListResourceBundle
    public Object[][] getContents() {
        return f117923a;
    }
}