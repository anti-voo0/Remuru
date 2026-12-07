package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class RidePath extends Path implements Parcelable {
    public static final Parcelable.Creator<RidePath> CREATOR = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<RideStep> f72241d;

    static class a implements Parcelable.Creator<RidePath> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RidePath createFromParcel(Parcel parcel) {
            return new RidePath(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ RidePath[] newArray(int i10) {
            return null;
        }
    }

    public RidePath(Parcel parcel) {
        super(parcel);
        this.f72241d = new ArrayList();
        this.f72241d = parcel.createTypedArrayList(RideStep.CREATOR);
    }

    @Override // com.amap.api.services.route.Path, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<RideStep> g() {
        return this.f72241d;
    }

    public void h(List<RideStep> list) {
        this.f72241d = list;
    }

    @Override // com.amap.api.services.route.Path, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeTypedList(this.f72241d);
    }

    public RidePath() {
        this.f72241d = new ArrayList();
    }
}