package z4;

import android.content.Context;
import com.annimon.stream.function.z0;
import com.applandeo.materialcalendarview.n;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DateUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class i {
    public static boolean b(List<Calendar> list, final Calendar calendar) {
        if (list == null || list.isEmpty() || calendar == null) {
            return false;
        }
        return com.annimon.stream.p.K0(list).b(new z0() { // from class: z4.g
            @Override // com.annimon.stream.function.z0
            public final boolean test(Object obj) {
                return i.j((Calendar) obj, calendar);
            }
        });
    }

    public static Calendar c() {
        Calendar calendar = Calendar.getInstance();
        k(calendar);
        return calendar;
    }

    private static long d(Calendar calendar, Calendar calendar2) {
        return TimeUnit.MILLISECONDS.toDays(calendar2.getTimeInMillis() - calendar.getTimeInMillis());
    }

    public static String e(Context context, Calendar calendar) {
        return String.format("%s  %s", context.getResources().getStringArray(n.b.f73587b)[calendar.get(2)], Integer.valueOf(calendar.get(1)));
    }

    public static int f(Calendar calendar, Calendar calendar2) {
        return (calendar2.get(2) + ((calendar2.get(1) - calendar.get(1)) * 12)) - calendar.get(2);
    }

    public static boolean g(List<Calendar> list) {
        int size = list.size();
        if (!list.isEmpty() && size != 1) {
            long j10 = size;
            ArrayList arrayList = (ArrayList) com.annimon.stream.p.K0(list).u2(com.annimon.stream.c.h(new h())).Z2();
            if (j10 != d((Calendar) arrayList.get(0), (Calendar) arrayList.get(size - 1)) + 1) {
                return false;
            }
        }
        return true;
    }

    public static boolean h(Calendar calendar, Calendar calendar2) {
        if (calendar == null) {
            return false;
        }
        Calendar calendar3 = (Calendar) calendar.clone();
        k(calendar3);
        calendar3.set(5, 1);
        Calendar calendar4 = (Calendar) calendar2.clone();
        k(calendar4);
        calendar4.set(5, 1);
        return calendar4.after(calendar3);
    }

    public static boolean i(Calendar calendar, Calendar calendar2) {
        if (calendar == null) {
            return false;
        }
        Calendar calendar3 = (Calendar) calendar.clone();
        k(calendar3);
        calendar3.set(5, 1);
        Calendar calendar4 = (Calendar) calendar2.clone();
        k(calendar4);
        calendar4.set(5, 1);
        return calendar4.before(calendar3);
    }

    public static boolean j(Calendar calendar, Calendar calendar2) {
        return calendar != null && calendar2 != null && calendar.get(0) == calendar2.get(0) && calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
    }

    public static void k(Calendar calendar) {
        if (calendar != null) {
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
        }
    }
}