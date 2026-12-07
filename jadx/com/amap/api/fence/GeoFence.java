package com.amap.api.fence;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.DPoint;
import com.loc.gd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class GeoFence implements Parcelable {
    public static final int ADDGEOFENCE_SUCCESS = 0;
    public static final int ERROR_CODE_EXISTS = 17;
    public static final int ERROR_CODE_FAILURE_AUTH = 7;
    public static final int ERROR_CODE_FAILURE_CONNECTION = 4;
    public static final int ERROR_CODE_FAILURE_PARSER = 5;
    public static final int ERROR_CODE_INVALID_PARAMETER = 1;
    public static final int ERROR_CODE_UNKNOWN = 8;
    public static final int ERROR_NO_VALIDFENCE = 16;
    public static final int STATUS_IN = 1;
    public static final int STATUS_LOCFAIL = 4;
    public static final int STATUS_OUT = 2;
    public static final int STATUS_STAYED = 3;
    public static final int STATUS_UNKNOWN = 0;
    public static final int TYPE_AMAPPOI = 2;
    public static final int TYPE_DISTRICT = 3;
    public static final int TYPE_POLYGON = 1;
    public static final int TYPE_ROUND = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f71651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f71652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f71653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PendingIntent f71654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f71655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PoiItem f71656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<DistrictItem> f71657g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<List<DPoint>> f71658h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f71659i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f71660j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f71661k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f71662l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f71663m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private DPoint f71664n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f71665o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f71666p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f71667q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private AMapLocation f71668r;
    public static final String BUNDLE_KEY_FENCESTATUS = "event";
    public static final String BUNDLE_KEY_CUSTOMID = "customId";
    public static final String BUNDLE_KEY_FENCEID = "fenceid";
    public static final String BUNDLE_KEY_FENCE = "fence";
    public static final String BUNDLE_KEY_LOCERRORCODE = "location_errorcode";
    public static final Parcelable.Creator<GeoFence> CREATOR = new Parcelable.Creator<GeoFence>() { // from class: com.amap.api.fence.GeoFence.1
        private static GeoFence a(Parcel parcel) {
            return new GeoFence(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ GeoFence createFromParcel(Parcel parcel) {
            return a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ GeoFence[] newArray(int i10) {
            return a(i10);
        }

        private static GeoFence[] a(int i10) {
            return new GeoFence[i10];
        }
    };

    public GeoFence() {
        this.f71654d = null;
        this.f71655e = 0;
        this.f71656f = null;
        this.f71657g = null;
        this.f71659i = 0.0f;
        this.f71660j = -1L;
        this.f71661k = 1;
        this.f71662l = 0.0f;
        this.f71663m = 0.0f;
        this.f71664n = null;
        this.f71665o = 0;
        this.f71666p = -1L;
        this.f71667q = true;
        this.f71668r = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GeoFence)) {
            return false;
        }
        GeoFence geoFence = (GeoFence) obj;
        if (TextUtils.isEmpty(this.f71652b)) {
            if (!TextUtils.isEmpty(geoFence.f71652b)) {
                return false;
            }
        } else if (!this.f71652b.equals(geoFence.f71652b)) {
            return false;
        }
        DPoint dPoint = this.f71664n;
        if (dPoint == null) {
            if (geoFence.f71664n != null) {
                return false;
            }
        } else if (!dPoint.equals(geoFence.f71664n)) {
            return false;
        }
        if (this.f71659i != geoFence.f71659i) {
            return false;
        }
        List<List<DPoint>> list = this.f71658h;
        List<List<DPoint>> list2 = geoFence.f71658h;
        return list == null ? list2 == null : list.equals(list2);
    }

    public int getActivatesAction() {
        return this.f71661k;
    }

    public DPoint getCenter() {
        return this.f71664n;
    }

    public AMapLocation getCurrentLocation() {
        return this.f71668r;
    }

    public String getCustomId() {
        return this.f71652b;
    }

    public List<DistrictItem> getDistrictItemList() {
        return this.f71657g;
    }

    public long getEnterTime() {
        return this.f71666p;
    }

    public long getExpiration() {
        return this.f71660j;
    }

    public String getFenceId() {
        return this.f71651a;
    }

    public float getMaxDis2Center() {
        return this.f71663m;
    }

    public float getMinDis2Center() {
        return this.f71662l;
    }

    public PendingIntent getPendingIntent() {
        return this.f71654d;
    }

    public String getPendingIntentAction() {
        return this.f71653c;
    }

    public PoiItem getPoiItem() {
        return this.f71656f;
    }

    public List<List<DPoint>> getPointList() {
        return this.f71658h;
    }

    public float getRadius() {
        return this.f71659i;
    }

    public int getStatus() {
        return this.f71665o;
    }

    public int getType() {
        return this.f71655e;
    }

    public int hashCode() {
        return this.f71664n.hashCode() + this.f71658h.hashCode() + this.f71652b.hashCode() + ((int) (this.f71659i * 100.0f));
    }

    public boolean isAble() {
        return this.f71667q;
    }

    public void setAble(boolean z10) {
        this.f71667q = z10;
    }

    public void setActivatesAction(int i10) {
        this.f71661k = i10;
    }

    public void setCenter(DPoint dPoint) {
        this.f71664n = dPoint;
    }

    public void setCurrentLocation(AMapLocation aMapLocation) {
        this.f71668r = aMapLocation.m1clone();
    }

    public void setCustomId(String str) {
        this.f71652b = str;
    }

    public void setDistrictItemList(List<DistrictItem> list) {
        this.f71657g = list;
    }

    public void setEnterTime(long j10) {
        this.f71666p = j10;
    }

    public void setExpiration(long j10) {
        if (j10 < 0) {
            this.f71660j = -1L;
        } else {
            this.f71660j = gd.b() + j10;
        }
    }

    public void setFenceId(String str) {
        this.f71651a = str;
    }

    public void setMaxDis2Center(float f10) {
        this.f71663m = f10;
    }

    public void setMinDis2Center(float f10) {
        this.f71662l = f10;
    }

    public void setPendingIntent(PendingIntent pendingIntent) {
        this.f71654d = pendingIntent;
    }

    public void setPendingIntentAction(String str) {
        this.f71653c = str;
    }

    public void setPoiItem(PoiItem poiItem) {
        this.f71656f = poiItem;
    }

    public void setPointList(List<List<DPoint>> list) {
        this.f71658h = list;
    }

    public void setRadius(float f10) {
        this.f71659i = f10;
    }

    public void setStatus(int i10) {
        this.f71665o = i10;
    }

    public void setType(int i10) {
        this.f71655e = i10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f71651a);
        parcel.writeString(this.f71652b);
        parcel.writeString(this.f71653c);
        parcel.writeParcelable(this.f71654d, i10);
        parcel.writeInt(this.f71655e);
        parcel.writeParcelable(this.f71656f, i10);
        parcel.writeTypedList(this.f71657g);
        parcel.writeFloat(this.f71659i);
        parcel.writeLong(this.f71660j);
        parcel.writeInt(this.f71661k);
        parcel.writeFloat(this.f71662l);
        parcel.writeFloat(this.f71663m);
        parcel.writeParcelable(this.f71664n, i10);
        parcel.writeInt(this.f71665o);
        parcel.writeLong(this.f71666p);
        List<List<DPoint>> list = this.f71658h;
        if (list != null && !list.isEmpty()) {
            parcel.writeInt(this.f71658h.size());
            Iterator<List<DPoint>> it = this.f71658h.iterator();
            while (it.hasNext()) {
                parcel.writeTypedList(it.next());
            }
        }
        parcel.writeByte(this.f71667q ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f71668r, i10);
    }

    protected GeoFence(Parcel parcel) {
        this.f71654d = null;
        this.f71655e = 0;
        this.f71656f = null;
        this.f71657g = null;
        this.f71659i = 0.0f;
        this.f71660j = -1L;
        this.f71661k = 1;
        this.f71662l = 0.0f;
        this.f71663m = 0.0f;
        this.f71664n = null;
        this.f71665o = 0;
        this.f71666p = -1L;
        this.f71667q = true;
        this.f71668r = null;
        this.f71651a = parcel.readString();
        this.f71652b = parcel.readString();
        this.f71653c = parcel.readString();
        this.f71654d = (PendingIntent) parcel.readParcelable(PendingIntent.class.getClassLoader());
        this.f71655e = parcel.readInt();
        this.f71656f = (PoiItem) parcel.readParcelable(PoiItem.class.getClassLoader());
        this.f71657g = parcel.createTypedArrayList(DistrictItem.CREATOR);
        this.f71659i = parcel.readFloat();
        this.f71660j = parcel.readLong();
        this.f71661k = parcel.readInt();
        this.f71662l = parcel.readFloat();
        this.f71663m = parcel.readFloat();
        this.f71664n = (DPoint) parcel.readParcelable(DPoint.class.getClassLoader());
        this.f71665o = parcel.readInt();
        this.f71666p = parcel.readLong();
        int i10 = parcel.readInt();
        if (i10 != 0) {
            this.f71658h = new ArrayList();
            for (int i11 = 0; i11 < i10; i11++) {
                this.f71658h.add(parcel.createTypedArrayList(DPoint.CREATOR));
            }
        }
        this.f71667q = parcel.readByte() != 0;
        this.f71668r = (AMapLocation) parcel.readParcelable(AMapLocation.class.getClassLoader());
    }
}