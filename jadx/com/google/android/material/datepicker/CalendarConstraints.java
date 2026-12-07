package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final Month f78992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final Month f78993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private final DateValidator f78994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private Month f78995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f78996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f78997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f78998g;

    public interface DateValidator extends Parcelable {
        boolean v0(long j10);
    }

    class a implements Parcelable.Creator<CalendarConstraints> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        @o0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints createFromParcel(@o0 Parcel parcel) {
            return new CalendarConstraints((Month) parcel.readParcelable(Month.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), (DateValidator) parcel.readParcelable(DateValidator.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), parcel.readInt(), null);
        }

        @Override // android.os.Parcelable.Creator
        @o0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints[] newArray(int i10) {
            return new CalendarConstraints[i10];
        }
    }

    /* synthetic */ CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, int i10, a aVar) {
        this(month, month2, dateValidator, month3, i10);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarConstraints)) {
            return false;
        }
        CalendarConstraints calendarConstraints = (CalendarConstraints) obj;
        return this.f78992a.equals(calendarConstraints.f78992a) && this.f78993b.equals(calendarConstraints.f78993b) && Objects.equals(this.f78995d, calendarConstraints.f78995d) && this.f78996e == calendarConstraints.f78996e && this.f78994c.equals(calendarConstraints.f78994c);
    }

    Month f(Month month) {
        return month.compareTo(this.f78992a) < 0 ? this.f78992a : month.compareTo(this.f78993b) > 0 ? this.f78993b : month;
    }

    public DateValidator g() {
        return this.f78994c;
    }

    @o0
    Month h() {
        return this.f78993b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f78992a, this.f78993b, this.f78995d, Integer.valueOf(this.f78996e), this.f78994c});
    }

    public long i() {
        return this.f78993b.f79024f;
    }

    int j() {
        return this.f78996e;
    }

    int k() {
        return this.f78998g;
    }

    @q0
    Month l() {
        return this.f78995d;
    }

    @q0
    public Long m() {
        Month month = this.f78995d;
        if (month == null) {
            return null;
        }
        return Long.valueOf(month.f79024f);
    }

    @o0
    Month n() {
        return this.f78992a;
    }

    public long o() {
        return this.f78992a.f79024f;
    }

    int p() {
        return this.f78997f;
    }

    boolean q(long j10) {
        if (this.f78992a.f(1) > j10) {
            return false;
        }
        Month month = this.f78993b;
        return j10 <= month.f(month.f79023e);
    }

    void r(@q0 Month month) {
        this.f78995d = month;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f78992a, 0);
        parcel.writeParcelable(this.f78993b, 0);
        parcel.writeParcelable(this.f78995d, 0);
        parcel.writeParcelable(this.f78994c, 0);
        parcel.writeInt(this.f78996e);
    }

    private CalendarConstraints(@o0 Month month, @o0 Month month2, @o0 DateValidator dateValidator, @q0 Month month3, int i10) {
        Objects.requireNonNull(month, "start cannot be null");
        Objects.requireNonNull(month2, "end cannot be null");
        Objects.requireNonNull(dateValidator, "validator cannot be null");
        this.f78992a = month;
        this.f78993b = month2;
        this.f78995d = month3;
        this.f78996e = i10;
        this.f78994c = dateValidator;
        if (month3 != null && month.compareTo(month3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (month3 != null && month3.compareTo(month2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i10 < 0 || i10 > z.x().getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f78998g = month.k(month2) + 1;
        this.f78997f = (month2.f79021c - month.f79021c) + 1;
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f79002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f79003b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f79004c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f79005d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private DateValidator f79006e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f79001h = "DEEP_COPY_VALIDATOR_KEY";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final long f78999f = z.a(Month.b(1900, 0).f79024f);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final long f79000g = z.a(Month.b(2100, 11).f79024f);

        public b() {
            this.f79002a = f78999f;
            this.f79003b = f79000g;
            this.f79006e = DateValidatorPointForward.a(Long.MIN_VALUE);
        }

        @o0
        public CalendarConstraints a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f79006e);
            Month monthC = Month.c(this.f79002a);
            Month monthC2 = Month.c(this.f79003b);
            DateValidator dateValidator = (DateValidator) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l10 = this.f79004c;
            return new CalendarConstraints(monthC, monthC2, dateValidator, l10 == null ? null : Month.c(l10.longValue()), this.f79005d, null);
        }

        @o0
        @y5.a
        public b b(long j10) {
            this.f79003b = j10;
            return this;
        }

        @o0
        @y5.a
        public b c(int i10) {
            this.f79005d = i10;
            return this;
        }

        @o0
        @y5.a
        public b d(long j10) {
            this.f79004c = Long.valueOf(j10);
            return this;
        }

        @o0
        @y5.a
        public b e(long j10) {
            this.f79002a = j10;
            return this;
        }

        @o0
        @y5.a
        public b f(@o0 DateValidator dateValidator) {
            Objects.requireNonNull(dateValidator, "validator cannot be null");
            this.f79006e = dateValidator;
            return this;
        }

        b(@o0 CalendarConstraints calendarConstraints) {
            this.f79002a = f78999f;
            this.f79003b = f79000g;
            this.f79006e = DateValidatorPointForward.a(Long.MIN_VALUE);
            this.f79002a = calendarConstraints.f78992a.f79024f;
            this.f79003b = calendarConstraints.f78993b.f79024f;
            this.f79004c = Long.valueOf(calendarConstraints.f78995d.f79024f);
            this.f79005d = calendarConstraints.f78996e;
            this.f79006e = calendarConstraints.f78994c;
        }
    }
}