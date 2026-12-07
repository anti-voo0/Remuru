package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.g0;
import androidx.annotation.g1;
import androidx.annotation.q0;
import java.util.Arrays;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
class TimeModel implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f81334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f81335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f81336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f81337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f81338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f81332f = "%02d";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f81333g = "%d";
    public static final Parcelable.Creator<TimeModel> CREATOR = new a();

    class a implements Parcelable.Creator<TimeModel> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TimeModel createFromParcel(Parcel parcel) {
            return new TimeModel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TimeModel[] newArray(int i10) {
            return new TimeModel[i10];
        }
    }

    public TimeModel() {
        this(0);
    }

    @q0
    public static String a(Resources resources, CharSequence charSequence) {
        return b(resources, charSequence, "%02d");
    }

    @q0
    public static String b(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private static int e(int i10) {
        return i10 >= 12 ? 1 : 0;
    }

    @g1
    public int c() {
        return this.f81334a == 1 ? a.m.T : a.m.V;
    }

    public int d() {
        if (this.f81334a == 1) {
            return this.f81335b % 24;
        }
        int i10 = this.f81335b;
        if (i10 % 12 == 0) {
            return 12;
        }
        return this.f81338e == 1 ? i10 - 12 : i10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeModel)) {
            return false;
        }
        TimeModel timeModel = (TimeModel) obj;
        return this.f81335b == timeModel.f81335b && this.f81336c == timeModel.f81336c && this.f81334a == timeModel.f81334a && this.f81337d == timeModel.f81337d;
    }

    public void f(int i10) {
        if (this.f81334a == 1) {
            this.f81335b = i10;
        } else {
            this.f81335b = (i10 % 12) + (this.f81338e != 1 ? 0 : 12);
        }
    }

    public void g(int i10) {
        this.f81338e = e(i10);
        this.f81335b = i10;
    }

    public void h(@g0(from = 0, to = 59) int i10) {
        this.f81336c = i10 % 60;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f81334a), Integer.valueOf(this.f81335b), Integer.valueOf(this.f81336c), Integer.valueOf(this.f81337d)});
    }

    public void i(int i10) {
        if (i10 != this.f81338e) {
            this.f81338e = i10;
            int i11 = this.f81335b;
            if (i11 < 12 && i10 == 1) {
                this.f81335b = i11 + 12;
            } else {
                if (i11 < 12 || i10 != 0) {
                    return;
                }
                this.f81335b = i11 - 12;
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f81335b);
        parcel.writeInt(this.f81336c);
        parcel.writeInt(this.f81337d);
        parcel.writeInt(this.f81334a);
    }

    public TimeModel(int i10) {
        this(0, 0, 10, i10);
    }

    public TimeModel(int i10, int i11, int i12, int i13) {
        this.f81335b = i10;
        this.f81336c = i11;
        this.f81337d = i12;
        this.f81334a = i13;
        this.f81338e = e(i10);
    }

    protected TimeModel(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}