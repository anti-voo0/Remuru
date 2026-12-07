package androidx.media3.common.util;

import android.os.Looper;
import android.text.TextUtils;

/* JADX INFO: compiled from: Assertions.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a {
    private a() {
    }

    @y5.l(imports = {"com.google.common.base.Preconditions"}, replacement = "Preconditions.checkArgument(expression)")
    @md.d
    @Deprecated
    public static void a(boolean z10) {
        com.google.common.base.j0.d(z10);
    }

    @y5.l(imports = {"com.google.common.base.Preconditions"}, replacement = "Preconditions.checkArgument(expression, errorMessage)")
    @md.d
    @Deprecated
    public static void b(boolean z10, Object obj) {
        com.google.common.base.j0.e(z10, obj);
    }

    @md.d
    @Deprecated
    public static int c(int i10, int i11, int i12) {
        if (i10 < i11 || i10 >= i12) {
            throw new IndexOutOfBoundsException();
        }
        return i10;
    }

    @y5.l(imports = {"com.google.common.base.Preconditions", "android.os.Looper"}, replacement = "Preconditions.checkState(Looper.myLooper() == Looper.getMainLooper(), \"Not in application's main thread\")")
    @md.d
    @Deprecated
    public static void d() {
        com.google.common.base.j0.h0(Looper.myLooper() == Looper.getMainLooper(), "Not in application's main thread");
    }

    @md.d
    @xc.d({"#1"})
    @Deprecated
    public static String e(@androidx.annotation.q0 String str) {
        com.google.common.base.j0.d(!TextUtils.isEmpty(str));
        return str;
    }

    @md.d
    @xc.d({"#1"})
    @Deprecated
    public static String f(@androidx.annotation.q0 String str, Object obj) {
        com.google.common.base.j0.e(!TextUtils.isEmpty(str), obj);
        return str;
    }

    @Deprecated
    @y5.l(imports = {"com.google.common.base.Preconditions"}, replacement = "Preconditions.checkNotNull(reference)")
    @md.d
    @xc.d({"#1"})
    public static <T> T g(@androidx.annotation.q0 T t10) {
        t10.getClass();
        return t10;
    }

    @Deprecated
    @y5.l(imports = {"com.google.common.base.Preconditions"}, replacement = "Preconditions.checkNotNull(reference, errorMessage)")
    @md.d
    @xc.d({"#1"})
    public static <T> T h(@androidx.annotation.q0 T t10, Object obj) {
        com.google.common.base.j0.F(t10, obj);
        return t10;
    }

    @y5.l(imports = {"com.google.common.base.Preconditions"}, replacement = "Preconditions.checkState(expression)")
    @md.d
    @Deprecated
    public static void i(boolean z10) {
        com.google.common.base.j0.g0(z10);
    }

    @y5.l(imports = {"com.google.common.base.Preconditions"}, replacement = "Preconditions.checkState(expression, errorMessage)")
    @md.d
    @Deprecated
    public static void j(boolean z10, Object obj) {
        com.google.common.base.j0.h0(z10, obj);
    }

    @Deprecated
    @y5.l(imports = {"com.google.common.base.Preconditions"}, replacement = "Preconditions.checkNotNull(reference)")
    @md.d
    @xc.d({"#1"})
    public static <T> T k(@androidx.annotation.q0 T t10) {
        t10.getClass();
        return t10;
    }

    @Deprecated
    @y5.l(imports = {"com.google.common.base.Preconditions"}, replacement = "Preconditions.checkNotNull(reference, errorMessage)")
    @md.d
    @xc.d({"#1"})
    public static <T> T l(@androidx.annotation.q0 T t10, Object obj) {
        com.google.common.base.j0.F(t10, obj);
        return t10;
    }
}