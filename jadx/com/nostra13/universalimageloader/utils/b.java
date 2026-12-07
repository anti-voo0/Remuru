package com.nostra13.universalimageloader.utils;

import android.opengl.GLES10;
import com.nostra13.universalimageloader.core.assist.h;

/* JADX INFO: compiled from: ImageSizeUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f93370a = 2048;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static com.nostra13.universalimageloader.core.assist.e f93371b;

    /* JADX INFO: compiled from: ImageSizeUtils.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f93372a;

        static {
            int[] iArr = new int[h.values().length];
            f93372a = iArr;
            try {
                iArr[h.FIT_INSIDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93372a[h.CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        int[] iArr = new int[1];
        GLES10.glGetIntegerv(3379, iArr, 0);
        int iMax = Math.max(iArr[0], 2048);
        f93371b = new com.nostra13.universalimageloader.core.assist.e(iMax, iMax);
    }

    private b() {
    }

    public static int a(com.nostra13.universalimageloader.core.assist.e eVar, com.nostra13.universalimageloader.core.assist.e eVar2, h hVar, boolean z10) {
        int iMax;
        int iB = eVar.b();
        int iA = eVar.a();
        int iB2 = eVar2.b();
        int iA2 = eVar2.a();
        int i10 = a.f93372a[hVar.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                iMax = 1;
            } else if (z10) {
                int i11 = iB / 2;
                int i12 = iA / 2;
                iMax = 1;
                while (i11 / iMax > iB2 && i12 / iMax > iA2) {
                    iMax *= 2;
                }
            } else {
                iMax = Math.min(iB / iB2, iA / iA2);
            }
        } else if (z10) {
            int i13 = iB / 2;
            int i14 = iA / 2;
            iMax = 1;
            while (true) {
                if (i13 / iMax <= iB2 && i14 / iMax <= iA2) {
                    break;
                }
                iMax *= 2;
            }
        } else {
            iMax = Math.max(iB / iB2, iA / iA2);
        }
        return d(iB, iA, iMax >= 1 ? iMax : 1, z10);
    }

    public static float b(com.nostra13.universalimageloader.core.assist.e eVar, com.nostra13.universalimageloader.core.assist.e eVar2, h hVar, boolean z10) {
        int iB = eVar.b();
        int iA = eVar.a();
        int iB2 = eVar2.b();
        int iA2 = eVar2.a();
        float f10 = iB;
        float f11 = f10 / iB2;
        float f12 = iA;
        float f13 = f12 / iA2;
        if ((hVar != h.FIT_INSIDE || f11 < f13) && (hVar != h.CROP || f11 >= f13)) {
            iB2 = (int) (f10 / f13);
        } else {
            iA2 = (int) (f12 / f11);
        }
        if ((z10 || iB2 >= iB || iA2 >= iA) && (!z10 || iB2 == iB || iA2 == iA)) {
            return 1.0f;
        }
        return iB2 / f10;
    }

    public static int c(com.nostra13.universalimageloader.core.assist.e eVar) {
        int iB = eVar.b();
        int iA = eVar.a();
        return Math.max((int) Math.ceil(iB / f93371b.b()), (int) Math.ceil(iA / f93371b.a()));
    }

    private static int d(int i10, int i11, int i12, boolean z10) {
        int iB = f93371b.b();
        int iA = f93371b.a();
        while (true) {
            if (i10 / i12 <= iB && i11 / i12 <= iA) {
                return i12;
            }
            i12 = z10 ? i12 * 2 : i12 + 1;
        }
    }

    public static com.nostra13.universalimageloader.core.assist.e e(com.nostra13.universalimageloader.core.imageaware.a aVar, com.nostra13.universalimageloader.core.assist.e eVar) {
        int width = aVar.getWidth();
        if (width <= 0) {
            width = eVar.b();
        }
        int height = aVar.getHeight();
        if (height <= 0) {
            height = eVar.a();
        }
        return new com.nostra13.universalimageloader.core.assist.e(width, height);
    }
}