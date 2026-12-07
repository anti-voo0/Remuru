package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class WalkPath extends Path implements Parcelable {
    public static final Parcelable.Creator<WalkPath> CREATOR = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<WalkStep> f72416d;

    static class a implements Parcelable.Creator<WalkPath> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ WalkPath createFromParcel(Parcel parcel) {
            return new WalkPath(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ WalkPath[] newArray(int i10) {
            return null;
        }
    }

    public WalkPath(Parcel parcel) {
        super(parcel);
        this.f72416d = new ArrayList();
        this.f72416d = parcel.createTypedArrayList(WalkStep.CREATOR);
    }

    @Override // com.amap.api.services.route.Path, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<WalkStep> g() {
        return this.f72416d;
    }

    public void h(List<WalkStep> list) {
        this.f72416d = list;
    }

    @Override // com.amap.api.services.route.Path, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeTypedList(this.f72416d);
    }

    public WalkPath() {
        this.f72416d = new ArrayList();
    }
}