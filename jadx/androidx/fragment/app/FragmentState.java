package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.d0;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"BanParcelableUsage"})
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f46128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f46129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f46130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f46131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f46132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f46133f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final String f46134g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f46135h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final boolean f46136i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final boolean f46137j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f46138k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final int f46139l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final String f46140m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final int f46141n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final boolean f46142o;

    class a implements Parcelable.Creator<FragmentState> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentState createFromParcel(Parcel parcel) {
            return new FragmentState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentState[] newArray(int i10) {
            return new FragmentState[i10];
        }
    }

    FragmentState(Fragment fragment) {
        this.f46128a = fragment.getClass().getName();
        this.f46129b = fragment.mWho;
        this.f46130c = fragment.mFromLayout;
        this.f46131d = fragment.mInDynamicContainer;
        this.f46132e = fragment.mFragmentId;
        this.f46133f = fragment.mContainerId;
        this.f46134g = fragment.mTag;
        this.f46135h = fragment.mRetainInstance;
        this.f46136i = fragment.mRemoving;
        this.f46137j = fragment.mDetached;
        this.f46138k = fragment.mHidden;
        this.f46139l = fragment.mMaxState.ordinal();
        this.f46140m = fragment.mTargetWho;
        this.f46141n = fragment.mTargetRequestCode;
        this.f46142o = fragment.mUserVisibleHint;
    }

    @androidx.annotation.o0
    Fragment a(@androidx.annotation.o0 y yVar, @androidx.annotation.o0 ClassLoader classLoader) {
        Fragment fragmentInstantiate = yVar.instantiate(classLoader, this.f46128a);
        fragmentInstantiate.mWho = this.f46129b;
        fragmentInstantiate.mFromLayout = this.f46130c;
        fragmentInstantiate.mInDynamicContainer = this.f46131d;
        fragmentInstantiate.mRestored = true;
        fragmentInstantiate.mFragmentId = this.f46132e;
        fragmentInstantiate.mContainerId = this.f46133f;
        fragmentInstantiate.mTag = this.f46134g;
        fragmentInstantiate.mRetainInstance = this.f46135h;
        fragmentInstantiate.mRemoving = this.f46136i;
        fragmentInstantiate.mDetached = this.f46137j;
        fragmentInstantiate.mHidden = this.f46138k;
        fragmentInstantiate.mMaxState = d0.b.values()[this.f46139l];
        fragmentInstantiate.mTargetWho = this.f46140m;
        fragmentInstantiate.mTargetRequestCode = this.f46141n;
        fragmentInstantiate.mUserVisibleHint = this.f46142o;
        return fragmentInstantiate;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @androidx.annotation.o0
    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(128, "FragmentState{");
        sbA.append(this.f46128a);
        sbA.append(" (");
        sbA.append(this.f46129b);
        sbA.append(")}:");
        if (this.f46130c) {
            sbA.append(" fromLayout");
        }
        if (this.f46131d) {
            sbA.append(" dynamicContainer");
        }
        if (this.f46133f != 0) {
            sbA.append(" id=0x");
            sbA.append(Integer.toHexString(this.f46133f));
        }
        String str = this.f46134g;
        if (str != null && !str.isEmpty()) {
            sbA.append(" tag=");
            sbA.append(this.f46134g);
        }
        if (this.f46135h) {
            sbA.append(" retainInstance");
        }
        if (this.f46136i) {
            sbA.append(" removing");
        }
        if (this.f46137j) {
            sbA.append(" detached");
        }
        if (this.f46138k) {
            sbA.append(" hidden");
        }
        if (this.f46140m != null) {
            sbA.append(" targetWho=");
            sbA.append(this.f46140m);
            sbA.append(" targetRequestCode=");
            sbA.append(this.f46141n);
        }
        if (this.f46142o) {
            sbA.append(" userVisibleHint");
        }
        return sbA.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f46128a);
        parcel.writeString(this.f46129b);
        parcel.writeInt(this.f46130c ? 1 : 0);
        parcel.writeInt(this.f46131d ? 1 : 0);
        parcel.writeInt(this.f46132e);
        parcel.writeInt(this.f46133f);
        parcel.writeString(this.f46134g);
        parcel.writeInt(this.f46135h ? 1 : 0);
        parcel.writeInt(this.f46136i ? 1 : 0);
        parcel.writeInt(this.f46137j ? 1 : 0);
        parcel.writeInt(this.f46138k ? 1 : 0);
        parcel.writeInt(this.f46139l);
        parcel.writeString(this.f46140m);
        parcel.writeInt(this.f46141n);
        parcel.writeInt(this.f46142o ? 1 : 0);
    }

    FragmentState(Parcel parcel) {
        this.f46128a = parcel.readString();
        this.f46129b = parcel.readString();
        this.f46130c = parcel.readInt() != 0;
        this.f46131d = parcel.readInt() != 0;
        this.f46132e = parcel.readInt();
        this.f46133f = parcel.readInt();
        this.f46134g = parcel.readString();
        this.f46135h = parcel.readInt() != 0;
        this.f46136i = parcel.readInt() != 0;
        this.f46137j = parcel.readInt() != 0;
        this.f46138k = parcel.readInt() != 0;
        this.f46139l = parcel.readInt();
        this.f46140m = parcel.readString();
        this.f46141n = parcel.readInt();
        this.f46142o = parcel.readInt() != 0;
    }
}