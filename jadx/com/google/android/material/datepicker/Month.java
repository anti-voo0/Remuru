package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes4.dex */
final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final Calendar f79019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f79020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f79021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f79022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f79023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final long f79024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private String f79025g;

    class a implements Parcelable.Creator<Month> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        @o0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Month createFromParcel(@o0 Parcel parcel) {
            return Month.b(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        @o0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Month[] newArray(int i10) {
            return new Month[i10];
        }
    }

    private Month(@o0 Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarF = z.f(calendar);
        this.f79019a = calendarF;
        this.f79020b = calendarF.get(2);
        this.f79021c = calendarF.get(1);
        this.f79022d = calendarF.getMaximum(7);
        this.f79023e = calendarF.getActualMaximum(5);
        this.f79024f = calendarF.getTimeInMillis();
    }

    @o0
    static Month b(int i10, int i11) {
        Calendar calendarX = z.x();
        calendarX.set(1, i10);
        calendarX.set(2, i11);
        return new Month(calendarX);
    }

    @o0
    static Month c(long j10) {
        Calendar calendarX = z.x();
        calendarX.setTimeInMillis(j10);
        return new Month(calendarX);
    }

    @o0
    static Month d() {
        return new Month(z.v());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@o0 Month month) {
        return this.f79019a.compareTo(month.f79019a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    int e(int i10) {
        int i11 = this.f79019a.get(7);
        if (i10 <= 0) {
            i10 = this.f79019a.getFirstDayOfWeek();
        }
        int i12 = i11 - i10;
        return i12 < 0 ? i12 + this.f79022d : i12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.f79020b == month.f79020b && this.f79021c == month.f79021c;
    }

    long f(int i10) {
        Calendar calendarF = z.f(this.f79019a);
        calendarF.set(5, i10);
        return calendarF.getTimeInMillis();
    }

    int g(long j10) {
        Calendar calendarF = z.f(this.f79019a);
        calendarF.setTimeInMillis(j10);
        return calendarF.get(5);
    }

    @o0
    String h() {
        if (this.f79025g == null) {
            this.f79025g = h.l(this.f79019a.getTimeInMillis());
        }
        return this.f79025g;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f79020b), Integer.valueOf(this.f79021c)});
    }

    long i() {
        return this.f79019a.getTimeInMillis();
    }

    @o0
    Month j(int i10) {
        Calendar calendarF = z.f(this.f79019a);
        calendarF.add(2, i10);
        return new Month(calendarF);
    }

    int k(@o0 Month month) {
        if (!(this.f79019a instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (month.f79020b - this.f79020b) + ((month.f79021c - this.f79021c) * 12);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@o0 Parcel parcel, int i10) {
        parcel.writeInt(this.f79021c);
        parcel.writeInt(this.f79020b);
    }
}