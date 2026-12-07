package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.route.RouteSearch;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DriveRouteResult extends RouteResult implements Parcelable {
    public static final Parcelable.Creator<DriveRouteResult> CREATOR = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f72210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<DrivePath> f72211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RouteSearch.DriveRouteQuery f72212e;

    static class a implements Parcelable.Creator<DriveRouteResult> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DriveRouteResult createFromParcel(Parcel parcel) {
            return new DriveRouteResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ DriveRouteResult[] newArray(int i10) {
            return new DriveRouteResult[i10];
        }
    }

    public DriveRouteResult() {
        this.f72211d = new ArrayList();
    }

    @Override // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RouteSearch.DriveRouteQuery e() {
        return this.f72212e;
    }

    public List<DrivePath> f() {
        return this.f72211d;
    }

    public float g() {
        return this.f72210c;
    }

    public void h(RouteSearch.DriveRouteQuery driveRouteQuery) {
        this.f72212e = driveRouteQuery;
    }

    public void i(List<DrivePath> list) {
        this.f72211d = list;
    }

    public void j(float f10) {
        this.f72210c = f10;
    }

    @Override // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeFloat(this.f72210c);
        parcel.writeTypedList(this.f72211d);
        parcel.writeParcelable(this.f72212e, i10);
    }

    public DriveRouteResult(Parcel parcel) {
        super(parcel);
        this.f72211d = new ArrayList();
        this.f72210c = parcel.readFloat();
        this.f72211d = parcel.createTypedArrayList(DrivePath.CREATOR);
        this.f72212e = (RouteSearch.DriveRouteQuery) parcel.readParcelable(RouteSearch.DriveRouteQuery.class.getClassLoader());
    }
}