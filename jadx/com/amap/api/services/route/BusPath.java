package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BusPath extends Path implements Parcelable {
    public static final Parcelable.Creator<BusPath> CREATOR = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f72153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f72154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f72155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f72156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<BusStep> f72157h;

    static class a implements Parcelable.Creator<BusPath> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BusPath createFromParcel(Parcel parcel) {
            return new BusPath(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ BusPath[] newArray(int i10) {
            return null;
        }
    }

    public BusPath(Parcel parcel) {
        super(parcel);
        this.f72157h = new ArrayList();
        this.f72153d = parcel.readFloat();
        boolean[] zArr = new boolean[1];
        parcel.readBooleanArray(zArr);
        this.f72154e = zArr[0];
        this.f72155f = parcel.readFloat();
        this.f72156g = parcel.readFloat();
        this.f72157h = parcel.createTypedArrayList(BusStep.CREATOR);
    }

    @Override // com.amap.api.services.route.Path, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float g() {
        return this.f72156g;
    }

    public float h() {
        return this.f72153d;
    }

    public List<BusStep> i() {
        return this.f72157h;
    }

    public float j() {
        return this.f72155f;
    }

    public boolean k() {
        return this.f72154e;
    }

    public void l(float f10) {
        this.f72156g = f10;
    }

    public void m(float f10) {
        this.f72153d = f10;
    }

    public void n(boolean z10) {
        this.f72154e = z10;
    }

    public void o(List<BusStep> list) {
        this.f72157h = list;
    }

    public void p(float f10) {
        this.f72155f = f10;
    }

    @Override // com.amap.api.services.route.Path, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeFloat(this.f72153d);
        parcel.writeBooleanArray(new boolean[]{this.f72154e});
        parcel.writeFloat(this.f72155f);
        parcel.writeFloat(this.f72156g);
        parcel.writeTypedList(this.f72157h);
    }

    public BusPath() {
        this.f72157h = new ArrayList();
    }
}