package androidx.camera.core.impl;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: EncoderProfilesProxy.java */
/* JADX INFO: loaded from: classes.dex */
public interface k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f4558a = -1;

    /* JADX INFO: compiled from: EncoderProfilesProxy.java */
    @r5.c
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f4559a = "audio/none";

        /* JADX INFO: renamed from: androidx.camera.core.impl.k1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EncoderProfilesProxy.java */
        @Retention(RetentionPolicy.SOURCE)
        public @interface InterfaceC0017a {
        }

        @androidx.annotation.o0
        public static a a(int i10, @androidx.annotation.o0 String str, int i11, int i12, int i13, int i14) {
            return new g(i10, str, i11, i12, i13, i14);
        }

        public abstract int b();

        public abstract int c();

        public abstract int d();

        @androidx.annotation.o0
        public abstract String e();

        public abstract int f();

        public abstract int g();
    }

    /* JADX INFO: compiled from: EncoderProfilesProxy.java */
    @r5.c
    public static abstract class b implements k1 {
        @androidx.annotation.o0
        public static b h(int i10, int i11, @androidx.annotation.o0 List<a> list, @androidx.annotation.o0 List<c> list2) {
            return new h(i10, i11, Collections.unmodifiableList(new ArrayList(list)), Collections.unmodifiableList(new ArrayList(list2)));
        }
    }

    /* JADX INFO: compiled from: EncoderProfilesProxy.java */
    @r5.c
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f4560a = "video/none";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f4561b = 8;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f4562c = 10;

        /* JADX INFO: compiled from: EncoderProfilesProxy.java */
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        @androidx.annotation.o0
        public static c a(int i10, @androidx.annotation.o0 String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            return new i(i10, str, i11, i12, i13, i14, i15, i16, i17, i18);
        }

        public abstract int b();

        public abstract int c();

        public abstract int d();

        public abstract int e();

        public abstract int f();

        public abstract int g();

        public abstract int h();

        @androidx.annotation.o0
        public abstract String i();

        public abstract int j();

        public abstract int k();
    }

    static int a(int i10) {
        if (i10 == 3) {
            return 2;
        }
        if (i10 != 4) {
            return i10 != 5 ? -1 : 39;
        }
        return 5;
    }

    @androidx.annotation.o0
    static String f(int i10) {
        switch (i10) {
            case 1:
                return "video/3gpp";
            case 2:
                return "video/avc";
            case 3:
                return "video/mp4v-es";
            case 4:
                return "video/x-vnd.on2.vp8";
            case 5:
                return "video/hevc";
            case 6:
                return "video/x-vnd.on2.vp9";
            case 7:
                return "video/dolby-vision";
            case 8:
                return "video/av01";
            default:
                return "video/none";
        }
    }

    @androidx.annotation.o0
    static String g(int i10) {
        switch (i10) {
            case 1:
                return "audio/3gpp";
            case 2:
                return "audio/amr-wb";
            case 3:
            case 4:
            case 5:
                return "audio/mp4a-latm";
            case 6:
                return "audio/vorbis";
            case 7:
                return "audio/opus";
            default:
                return "audio/none";
        }
    }

    int b();

    @androidx.annotation.o0
    List<a> c();

    int d();

    @androidx.annotation.o0
    List<c> e();
}