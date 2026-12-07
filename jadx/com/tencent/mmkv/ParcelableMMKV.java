package com.tencent.mmkv;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public final class ParcelableMMKV implements Parcelable {
    public static final Parcelable.Creator<ParcelableMMKV> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f95351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f95352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f95353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f95354d;

    class a implements Parcelable.Creator<ParcelableMMKV> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        @q0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableMMKV createFromParcel(@o0 Parcel source) {
            String string = source.readString();
            Parcelable.Creator creator = ParcelFileDescriptor.CREATOR;
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) creator.createFromParcel(source);
            ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) creator.createFromParcel(source);
            String string2 = source.readString();
            if (parcelFileDescriptor == null || parcelFileDescriptor2 == null) {
                return null;
            }
            return new ParcelableMMKV(string, parcelFileDescriptor.detachFd(), parcelFileDescriptor2.detachFd(), string2, null);
        }

        @Override // android.os.Parcelable.Creator
        @qd.e(pure = true, value = "_ -> new")
        @o0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableMMKV[] newArray(int size) {
            return new ParcelableMMKV[size];
        }
    }

    /* synthetic */ ParcelableMMKV(String str, int i10, int i11, String str2, a aVar) {
        this(str, i10, i11, str2);
    }

    @q0
    public MMKV a() {
        int i10;
        int i11 = this.f95352b;
        if (i11 < 0 || (i10 = this.f95353c) < 0) {
            return null;
        }
        return MMKV.x0(this.f95351a, i11, i10, this.f95354d);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@o0 Parcel dest, int flags) {
        try {
            dest.writeString(this.f95351a);
            ParcelFileDescriptor parcelFileDescriptorFromFd = ParcelFileDescriptor.fromFd(this.f95352b);
            ParcelFileDescriptor parcelFileDescriptorFromFd2 = ParcelFileDescriptor.fromFd(this.f95353c);
            int i10 = flags | 1;
            parcelFileDescriptorFromFd.writeToParcel(dest, i10);
            parcelFileDescriptorFromFd2.writeToParcel(dest, i10);
            String str = this.f95354d;
            if (str != null) {
                dest.writeString(str);
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    public ParcelableMMKV(@o0 MMKV mmkv) {
        this.f95352b = -1;
        this.f95353c = -1;
        this.f95354d = null;
        this.f95351a = mmkv.mmapID();
        this.f95352b = mmkv.ashmemFD();
        this.f95353c = mmkv.ashmemMetaFD();
        this.f95354d = mmkv.cryptKey();
    }

    private ParcelableMMKV(String id2, int fd2, int metaFD, String key) {
        this.f95351a = id2;
        this.f95352b = fd2;
        this.f95353c = metaFD;
        this.f95354d = key;
    }
}