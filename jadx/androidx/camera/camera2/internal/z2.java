package androidx.camera.camera2.internal;

/* JADX INFO: compiled from: CameraDeviceId.java */
/* JADX INFO: loaded from: classes.dex */
@r5.c
abstract class z2 {
    z2() {
    }

    @androidx.annotation.o0
    public static z2 a(@androidx.annotation.o0 String str, @androidx.annotation.o0 String str2, @androidx.annotation.o0 String str3, @androidx.annotation.o0 String str4) {
        return new f(str.toLowerCase(), str2.toLowerCase(), str3.toLowerCase(), str4.toLowerCase());
    }

    @androidx.annotation.o0
    public abstract String b();

    @androidx.annotation.o0
    public abstract String c();

    @androidx.annotation.o0
    public abstract String d();

    @androidx.annotation.o0
    public abstract String e();
}