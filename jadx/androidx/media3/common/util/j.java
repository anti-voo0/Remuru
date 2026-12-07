package androidx.media3.common.util;

import androidx.annotation.c1;

/* JADX INFO: compiled from: CircularIntArray.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f48916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f48917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f48918d = 7;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f48915a = new int[8];

    private void c() {
        int[] iArr = this.f48915a;
        int length = iArr.length;
        int i10 = this.f48916b;
        int i11 = length - i10;
        int i12 = length << 1;
        int[] iArr2 = new int[i12];
        System.arraycopy(iArr, i10, iArr2, 0, i11);
        System.arraycopy(this.f48915a, 0, iArr2, i11, this.f48916b);
        this.f48915a = iArr2;
        this.f48916b = 0;
        this.f48917c = length;
        this.f48918d = i12 - 1;
    }

    public void a(int i10) {
        int[] iArr = this.f48915a;
        int i11 = this.f48917c;
        iArr[i11] = i10;
        int i12 = this.f48918d & (i11 + 1);
        this.f48917c = i12;
        if (i12 == this.f48916b) {
            c();
        }
    }

    public void b() {
        this.f48917c = this.f48916b;
    }

    public boolean d() {
        return this.f48916b == this.f48917c;
    }

    public int e() {
        int i10 = this.f48916b;
        if (i10 == this.f48917c) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i11 = this.f48915a[i10];
        this.f48916b = (i10 + 1) & this.f48918d;
        return i11;
    }
}