package com.applandeo.materialcalendarview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: CalendarUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    private b() {
    }

    private static ArrayList<Calendar> a(Date date, Date date2) {
        ArrayList<Calendar> arrayList = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date2);
        long days = TimeUnit.MILLISECONDS.toDays(calendar2.getTimeInMillis() - calendar.getTimeInMillis());
        for (int i10 = 1; i10 < days; i10++) {
            Calendar calendar3 = (Calendar) calendar.clone();
            arrayList.add(calendar3);
            calendar3.add(5, i10);
        }
        return arrayList;
    }

    public static ArrayList<Calendar> b(Calendar calendar, Calendar calendar2) {
        return calendar2.before(calendar) ? a(calendar2.getTime(), calendar.getTime()) : a(calendar.getTime(), calendar2.getTime());
    }

    public static Drawable c(Context context, String str, Typeface typeface, int i10, int i11) {
        Resources resources = context.getResources();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(48, 48, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        if (typeface == null) {
            typeface = Typeface.create(Typeface.DEFAULT, 1);
        }
        paint.setTypeface(typeface);
        paint.setColor(androidx.core.content.e.getColor(context, i10));
        paint.setTextSize((int) (i11 * resources.getDisplayMetrics().density));
        paint.getTextBounds(str, 0, str.length(), new Rect());
        canvas.drawText(str, (bitmapCreateBitmap.getWidth() - r7.width()) / 2, (r7.height() + bitmapCreateBitmap.getHeight()) / 2, paint);
        return new BitmapDrawable(context.getResources(), bitmapCreateBitmap);
    }
}