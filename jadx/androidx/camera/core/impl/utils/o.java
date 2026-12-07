package androidx.camera.core.impl.utils;

/* JADX INFO: compiled from: ExifTag.java */
/* JADX INFO: loaded from: classes.dex */
class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4914d;

    o(String str, int i10, int i11) {
        this.f4912b = str;
        this.f4911a = i10;
        this.f4913c = i11;
        this.f4914d = -1;
    }

    boolean a(int i10) {
        int i11;
        int i12 = this.f4913c;
        if (i12 == 7 || i10 == 7 || i12 == i10 || (i11 = this.f4914d) == i10) {
            return true;
        }
        if ((i12 == 4 || i11 == 4) && i10 == 3) {
            return true;
        }
        if ((i12 == 9 || i11 == 9) && i10 == 8) {
            return true;
        }
        return (i12 == 12 || i11 == 12) && i10 == 11;
    }

    o(String str, int i10, int i11, int i12) {
        this.f4912b = str;
        this.f4911a = i10;
        this.f4913c = i11;
        this.f4914d = i12;
    }
}