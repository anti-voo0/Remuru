package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.w0;
import androidx.lifecycle.d0;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"BanParcelableUsage"})
final class BackStackRecordState implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int[] f45998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<String> f45999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int[] f46000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int[] f46001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f46002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f46003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f46004g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final int f46005h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final CharSequence f46006i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f46007j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final CharSequence f46008k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final ArrayList<String> f46009l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final ArrayList<String> f46010m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final boolean f46011n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f45997o = "FragmentManager";
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new a();

    class a implements Parcelable.Creator<BackStackRecordState> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState createFromParcel(Parcel parcel) {
            return new BackStackRecordState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState[] newArray(int i10) {
            return new BackStackRecordState[i10];
        }
    }

    BackStackRecordState(b bVar) {
        int size = bVar.f46411c.size();
        this.f45998a = new int[size * 6];
        if (!bVar.f46417i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f45999b = new ArrayList<>(size);
        this.f46000c = new int[size];
        this.f46001d = new int[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            w0.a aVar = bVar.f46411c.get(i11);
            int i12 = i10 + 1;
            this.f45998a[i10] = aVar.f46428a;
            ArrayList<String> arrayList = this.f45999b;
            Fragment fragment = aVar.f46429b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f45998a;
            iArr[i12] = aVar.f46430c ? 1 : 0;
            iArr[i10 + 2] = aVar.f46431d;
            iArr[i10 + 3] = aVar.f46432e;
            int i13 = i10 + 5;
            iArr[i10 + 4] = aVar.f46433f;
            i10 += 6;
            iArr[i13] = aVar.f46434g;
            this.f46000c[i11] = aVar.f46435h.ordinal();
            this.f46001d[i11] = aVar.f46436i.ordinal();
        }
        this.f46002e = bVar.f46416h;
        this.f46003f = bVar.f46419k;
        this.f46004g = bVar.P;
        this.f46005h = bVar.f46420l;
        this.f46006i = bVar.f46421m;
        this.f46007j = bVar.f46422n;
        this.f46008k = bVar.f46423o;
        this.f46009l = bVar.f46424p;
        this.f46010m = bVar.f46425q;
        this.f46011n = bVar.f46426r;
    }

    private void a(@androidx.annotation.o0 b bVar) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 >= this.f45998a.length) {
                bVar.f46416h = this.f46002e;
                bVar.f46419k = this.f46003f;
                bVar.f46417i = true;
                bVar.f46420l = this.f46005h;
                bVar.f46421m = this.f46006i;
                bVar.f46422n = this.f46007j;
                bVar.f46423o = this.f46008k;
                bVar.f46424p = this.f46009l;
                bVar.f46425q = this.f46010m;
                bVar.f46426r = this.f46011n;
                return;
            }
            w0.a aVar = new w0.a();
            int i12 = i10 + 1;
            aVar.f46428a = this.f45998a[i10];
            if (FragmentManager.b1(2)) {
                Objects.toString(bVar);
                int i13 = this.f45998a[i12];
            }
            aVar.f46435h = d0.b.values()[this.f46000c[i11]];
            aVar.f46436i = d0.b.values()[this.f46001d[i11]];
            int[] iArr = this.f45998a;
            int i14 = i10 + 2;
            if (iArr[i12] == 0) {
                z10 = false;
            }
            aVar.f46430c = z10;
            int i15 = iArr[i14];
            aVar.f46431d = i15;
            int i16 = iArr[i10 + 3];
            aVar.f46432e = i16;
            int i17 = i10 + 5;
            int i18 = iArr[i10 + 4];
            aVar.f46433f = i18;
            i10 += 6;
            int i19 = iArr[i17];
            aVar.f46434g = i19;
            bVar.f46412d = i15;
            bVar.f46413e = i16;
            bVar.f46414f = i18;
            bVar.f46415g = i19;
            bVar.m(aVar);
            i11++;
        }
    }

    @androidx.annotation.o0
    public b b(@androidx.annotation.o0 FragmentManager fragmentManager) {
        b bVar = new b(fragmentManager);
        a(bVar);
        bVar.P = this.f46004g;
        for (int i10 = 0; i10 < this.f45999b.size(); i10++) {
            String str = this.f45999b.get(i10);
            if (str != null) {
                bVar.f46411c.get(i10).f46429b = fragmentManager.s0(str);
            }
        }
        bVar.V(1);
        return bVar;
    }

    @androidx.annotation.o0
    public b c(@androidx.annotation.o0 FragmentManager fragmentManager, @androidx.annotation.o0 Map<String, Fragment> map) {
        b bVar = new b(fragmentManager);
        a(bVar);
        for (int i10 = 0; i10 < this.f45999b.size(); i10++) {
            String str = this.f45999b.get(i10);
            if (str != null) {
                Fragment fragment = map.get(str);
                if (fragment == null) {
                    throw new IllegalStateException(c.a(new StringBuilder("Restoring FragmentTransaction "), this.f46003f, " failed due to missing saved state for Fragment (", str, ")"));
                }
                bVar.f46411c.get(i10).f46429b = fragment;
            }
        }
        return bVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f45998a);
        parcel.writeStringList(this.f45999b);
        parcel.writeIntArray(this.f46000c);
        parcel.writeIntArray(this.f46001d);
        parcel.writeInt(this.f46002e);
        parcel.writeString(this.f46003f);
        parcel.writeInt(this.f46004g);
        parcel.writeInt(this.f46005h);
        TextUtils.writeToParcel(this.f46006i, parcel, 0);
        parcel.writeInt(this.f46007j);
        TextUtils.writeToParcel(this.f46008k, parcel, 0);
        parcel.writeStringList(this.f46009l);
        parcel.writeStringList(this.f46010m);
        parcel.writeInt(this.f46011n ? 1 : 0);
    }

    BackStackRecordState(Parcel parcel) {
        this.f45998a = parcel.createIntArray();
        this.f45999b = parcel.createStringArrayList();
        this.f46000c = parcel.createIntArray();
        this.f46001d = parcel.createIntArray();
        this.f46002e = parcel.readInt();
        this.f46003f = parcel.readString();
        this.f46004g = parcel.readInt();
        this.f46005h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f46006i = (CharSequence) creator.createFromParcel(parcel);
        this.f46007j = parcel.readInt();
        this.f46008k = (CharSequence) creator.createFromParcel(parcel);
        this.f46009l = parcel.createStringArrayList();
        this.f46010m = parcel.createStringArrayList();
        this.f46011n = parcel.readInt() != 0;
    }
}