package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"BanParcelableUsage"})
final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<String> f46120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ArrayList<String> f46121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    BackStackRecordState[] f46122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f46123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f46124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList<String> f46125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ArrayList<BackStackState> f46126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ArrayList<FragmentManager.LaunchedFragmentInfo> f46127h;

    class a implements Parcelable.Creator<FragmentManagerState> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState createFromParcel(Parcel parcel) {
            return new FragmentManagerState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState[] newArray(int i10) {
            return new FragmentManagerState[i10];
        }
    }

    public FragmentManagerState() {
        this.f46124e = null;
        this.f46125f = new ArrayList<>();
        this.f46126g = new ArrayList<>();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f46120a);
        parcel.writeStringList(this.f46121b);
        parcel.writeTypedArray(this.f46122c, i10);
        parcel.writeInt(this.f46123d);
        parcel.writeString(this.f46124e);
        parcel.writeStringList(this.f46125f);
        parcel.writeTypedList(this.f46126g);
        parcel.writeTypedList(this.f46127h);
    }

    public FragmentManagerState(Parcel parcel) {
        this.f46124e = null;
        this.f46125f = new ArrayList<>();
        this.f46126g = new ArrayList<>();
        this.f46120a = parcel.createStringArrayList();
        this.f46121b = parcel.createStringArrayList();
        this.f46122c = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
        this.f46123d = parcel.readInt();
        this.f46124e = parcel.readString();
        this.f46125f = parcel.createStringArrayList();
        this.f46126g = parcel.createTypedArrayList(BackStackState.CREATOR);
        this.f46127h = parcel.createTypedArrayList(FragmentManager.LaunchedFragmentInfo.CREATOR);
    }
}