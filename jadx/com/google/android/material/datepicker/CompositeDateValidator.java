package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.o0;
import com.google.android.material.datepicker.CalendarConstraints;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class CompositeDateValidator implements CalendarConstraints.DateValidator {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f79007c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f79008d = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final d f79011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final List<CalendarConstraints.DateValidator> f79012b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final d f79009e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final d f79010f = new b();
    public static final Parcelable.Creator<CompositeDateValidator> CREATOR = new c();

    class a implements d {
        a() {
        }

        @Override // com.google.android.material.datepicker.CompositeDateValidator.d
        public boolean a(@o0 List<CalendarConstraints.DateValidator> list, long j10) {
            for (CalendarConstraints.DateValidator dateValidator : list) {
                if (dateValidator != null && dateValidator.v0(j10)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.android.material.datepicker.CompositeDateValidator.d
        public int getId() {
            return 1;
        }
    }

    class b implements d {
        b() {
        }

        @Override // com.google.android.material.datepicker.CompositeDateValidator.d
        public boolean a(@o0 List<CalendarConstraints.DateValidator> list, long j10) {
            for (CalendarConstraints.DateValidator dateValidator : list) {
                if (dateValidator != null && !dateValidator.v0(j10)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.android.material.datepicker.CompositeDateValidator.d
        public int getId() {
            return 2;
        }
    }

    class c implements Parcelable.Creator<CompositeDateValidator> {
        c() {
        }

        @Override // android.os.Parcelable.Creator
        @o0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CompositeDateValidator createFromParcel(@o0 Parcel parcel) {
            ArrayList arrayList = parcel.readArrayList(CalendarConstraints.DateValidator.class.getClassLoader());
            int i10 = parcel.readInt();
            d dVar = (i10 != 2 && i10 == 1) ? CompositeDateValidator.f79009e : CompositeDateValidator.f79010f;
            arrayList.getClass();
            return new CompositeDateValidator(arrayList, dVar, null);
        }

        @Override // android.os.Parcelable.Creator
        @o0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CompositeDateValidator[] newArray(int i10) {
            return new CompositeDateValidator[i10];
        }
    }

    private interface d {
        boolean a(@o0 List<CalendarConstraints.DateValidator> list, long j10);

        int getId();
    }

    /* synthetic */ CompositeDateValidator(List list, d dVar, a aVar) {
        this(list, dVar);
    }

    @o0
    public static CalendarConstraints.DateValidator c(@o0 List<CalendarConstraints.DateValidator> list) {
        return new CompositeDateValidator(list, f79010f);
    }

    @o0
    public static CalendarConstraints.DateValidator d(@o0 List<CalendarConstraints.DateValidator> list) {
        return new CompositeDateValidator(list, f79009e);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompositeDateValidator)) {
            return false;
        }
        CompositeDateValidator compositeDateValidator = (CompositeDateValidator) obj;
        return this.f79012b.equals(compositeDateValidator.f79012b) && this.f79011a.getId() == compositeDateValidator.f79011a.getId();
    }

    public int hashCode() {
        return this.f79012b.hashCode();
    }

    @Override // com.google.android.material.datepicker.CalendarConstraints.DateValidator
    public boolean v0(long j10) {
        return this.f79011a.a(this.f79012b, j10);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@o0 Parcel parcel, int i10) {
        parcel.writeList(this.f79012b);
        parcel.writeInt(this.f79011a.getId());
    }

    private CompositeDateValidator(@o0 List<CalendarConstraints.DateValidator> list, d dVar) {
        this.f79012b = list;
        this.f79011a = dVar;
    }
}