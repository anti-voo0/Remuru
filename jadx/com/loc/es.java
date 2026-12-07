package com.loc;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: AMapLocationStaticsEntity.java */
/* JADX INFO: loaded from: classes5.dex */
public final class es implements Parcelable {
    public static final Parcelable.Creator<es> CREATOR = new Parcelable.Creator<es>() { // from class: com.loc.es.1
        private static es a(Parcel parcel) {
            es esVar = new es();
            esVar.c(parcel.readString());
            esVar.d(parcel.readString());
            esVar.e(parcel.readString());
            esVar.f(parcel.readString());
            esVar.b(parcel.readString());
            esVar.c(parcel.readLong());
            esVar.d(parcel.readLong());
            esVar.a(parcel.readLong());
            esVar.b(parcel.readLong());
            esVar.a(parcel.readString());
            return esVar;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ es createFromParcel(Parcel parcel) {
            return a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ es[] newArray(int i10) {
            return a(i10);
        }

        private static es[] a(int i10) {
            return new es[i10];
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f92132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f92133f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f92128a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f92129b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f92130c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f92131d = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f92134g = "first";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f92135h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f92136i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f92137j = null;

    public final long a() {
        long j10 = this.f92131d;
        long j11 = this.f92130c;
        if (j10 - j11 <= 0) {
            return 0L;
        }
        return j10 - j11;
    }

    public final String b() {
        return this.f92136i;
    }

    public final String c() {
        return this.f92137j;
    }

    public final String d() {
        return this.f92132e;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String e() {
        return this.f92133f;
    }

    public final String f() {
        return this.f92134g;
    }

    public final String g() {
        return this.f92135h;
    }

    public final long h() {
        long j10 = this.f92129b;
        long j11 = this.f92128a;
        if (j10 <= j11) {
            return 0L;
        }
        return j10 - j11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        try {
            parcel.writeString(this.f92132e);
            parcel.writeString(this.f92133f);
            parcel.writeString(this.f92134g);
            parcel.writeString(this.f92135h);
            parcel.writeString(this.f92137j);
            parcel.writeLong(this.f92128a);
            parcel.writeLong(this.f92129b);
            parcel.writeLong(this.f92130c);
            parcel.writeLong(this.f92131d);
            parcel.writeString(this.f92136i);
        } catch (Throwable unused) {
        }
    }

    public final void a(long j10) {
        this.f92130c = j10;
    }

    public final void b(long j10) {
        this.f92131d = j10;
    }

    public final void c(long j10) {
        this.f92128a = j10;
    }

    public final void d(long j10) {
        this.f92129b = j10;
    }

    public final void e(String str) {
        this.f92134g = str;
    }

    public final void f(String str) {
        this.f92135h = str;
    }

    public final void a(String str) {
        this.f92136i = str;
    }

    public final void b(String str) {
        this.f92137j = str;
    }

    public final void c(String str) {
        this.f92132e = str;
    }

    public final void d(String str) {
        this.f92133f = str;
    }
}