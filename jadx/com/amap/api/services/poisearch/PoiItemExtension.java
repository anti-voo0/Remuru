package com.amap.api.services.poisearch;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class PoiItemExtension implements Parcelable {
    public static final Parcelable.Creator<PoiItemExtension> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72097b;

    static class a implements Parcelable.Creator<PoiItemExtension> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PoiItemExtension createFromParcel(Parcel parcel) {
            return new PoiItemExtension(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ PoiItemExtension[] newArray(int i10) {
            return new PoiItemExtension[i10];
        }
    }

    public PoiItemExtension(String str, String str2) {
        this.f72096a = str;
        this.f72097b = str2;
    }

    public String a() {
        return this.f72096a;
    }

    public String b() {
        return this.f72097b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72096a);
        parcel.writeString(this.f72097b);
    }

    protected PoiItemExtension(Parcel parcel) {
        this.f72096a = parcel.readString();
        this.f72097b = parcel.readString();
    }
}