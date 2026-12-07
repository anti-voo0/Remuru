package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class TimeInfo implements Parcelable {
    public static final Parcelable.Creator<TimeInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f72384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<TimeInfosElement> f72385b;

    static class a implements Parcelable.Creator<TimeInfo> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TimeInfo createFromParcel(Parcel parcel) {
            return new TimeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ TimeInfo[] newArray(int i10) {
            return null;
        }
    }

    public TimeInfo(Parcel parcel) {
        this.f72385b = new ArrayList();
        this.f72384a = parcel.readInt();
        this.f72385b = parcel.createTypedArrayList(TimeInfosElement.CREATOR);
    }

    public List<TimeInfosElement> a() {
        return this.f72385b;
    }

    public long b() {
        return this.f72384a;
    }

    public void c(List<TimeInfosElement> list) {
        this.f72385b = list;
    }

    public void d(long j10) {
        this.f72384a = j10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f72384a);
        parcel.writeTypedList(this.f72385b);
    }

    public TimeInfo() {
        this.f72385b = new ArrayList();
    }
}