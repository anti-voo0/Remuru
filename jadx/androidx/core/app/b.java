package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.SharedElementCallback;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.Display;
import android.view.DragEvent;
import android.view.View;
import androidx.annotation.c1;
import androidx.annotation.x0;
import androidx.core.app.b;
import androidx.core.app.p0;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ActivityCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends androidx.core.content.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static j f42113a;

    /* JADX INFO: compiled from: ActivityCompat.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String[] f42114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f42115b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f42116c;

        a(String[] strArr, Activity activity, int i10) {
            this.f42114a = strArr;
            this.f42115b = activity;
            this.f42116c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] iArr = new int[this.f42114a.length];
            PackageManager packageManager = this.f42115b.getPackageManager();
            String packageName = this.f42115b.getPackageName();
            int length = this.f42114a.length;
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = packageManager.checkPermission(this.f42114a[i10], packageName);
            }
            ((i) this.f42115b).onRequestPermissionsResult(this.f42116c, this.f42114a, iArr);
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActivityCompat.java */
    @x0(21)
    static class C0327b {
        private C0327b() {
        }

        static void a(Activity activity) {
            activity.finishAfterTransition();
        }

        static void b(Activity activity) {
            activity.postponeEnterTransition();
        }

        static void c(Activity activity, SharedElementCallback sharedElementCallback) {
            activity.setEnterSharedElementCallback(sharedElementCallback);
        }

        static void d(Activity activity, SharedElementCallback sharedElementCallback) {
            activity.setExitSharedElementCallback(sharedElementCallback);
        }

        static void e(Activity activity) {
            activity.startPostponedEnterTransition();
        }
    }

    /* JADX INFO: compiled from: ActivityCompat.java */
    @x0(22)
    static class c {
        private c() {
        }

        static Uri a(Activity activity) {
            return activity.getReferrer();
        }
    }

    /* JADX INFO: compiled from: ActivityCompat.java */
    @x0(23)
    static class d {
        private d() {
        }

        static void a(Object obj) {
            ((SharedElementCallback.OnSharedElementsReadyListener) obj).onSharedElementsReady();
        }

        static void b(Activity activity, String[] strArr, int i10) {
            activity.requestPermissions(strArr, i10);
        }

        static boolean c(Activity activity, String str) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    /* JADX INFO: compiled from: ActivityCompat.java */
    @x0(28)
    static class e {
        private e() {
        }

        static <T> T a(Activity activity, int i10) {
            return (T) activity.requireViewById(i10);
        }
    }

    /* JADX INFO: compiled from: ActivityCompat.java */
    @x0(30)
    static class f {
        private f() {
        }

        static Display a(ContextWrapper contextWrapper) {
            return contextWrapper.getDisplay();
        }

        static void b(Activity activity, androidx.core.content.b0 b0Var, Bundle bundle) {
            activity.setLocusContext(b0Var == null ? null : b0Var.c(), bundle);
        }
    }

    /* JADX INFO: compiled from: ActivityCompat.java */
    @x0(31)
    static class g {
        private g() {
        }

        static boolean a(Activity activity) {
            return activity.isLaunchedFromBubble();
        }

        @SuppressLint({"BanUncheckedReflection"})
        static boolean b(Activity activity, String str) {
            try {
                return ((Boolean) PackageManager.class.getMethod("shouldShowRequestPermissionRationale", String.class).invoke(activity.getApplication().getPackageManager(), str)).booleanValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return activity.shouldShowRequestPermissionRationale(str);
            }
        }
    }

    /* JADX INFO: compiled from: ActivityCompat.java */
    @x0(32)
    static class h {
        private h() {
        }

        static boolean a(Activity activity, String str) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    /* JADX INFO: compiled from: ActivityCompat.java */
    public interface i {
        void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr);
    }

    /* JADX INFO: compiled from: ActivityCompat.java */
    public interface j {
        boolean a(Activity activity, @androidx.annotation.g0(from = 0) int i10, int i11, Intent intent);

        boolean b(Activity activity, String[] strArr, @androidx.annotation.g0(from = 0) int i10);
    }

    /* JADX INFO: compiled from: ActivityCompat.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public interface k {
        void validateRequestPermissionsRequestCode(int i10);
    }

    /* JADX INFO: compiled from: ActivityCompat.java */
    @x0(21)
    static class l extends SharedElementCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p0 f42117a;

        l(p0 p0Var) {
            this.f42117a = p0Var;
        }

        public static void a(SharedElementCallback.OnSharedElementsReadyListener onSharedElementsReadyListener) {
            onSharedElementsReadyListener.onSharedElementsReady();
        }

        @Override // android.app.SharedElementCallback
        public Parcelable onCaptureSharedElementSnapshot(View view, Matrix matrix, RectF rectF) {
            return this.f42117a.b(view, matrix, rectF);
        }

        @Override // android.app.SharedElementCallback
        public View onCreateSnapshotView(Context context, Parcelable parcelable) {
            return this.f42117a.c(context, parcelable);
        }

        @Override // android.app.SharedElementCallback
        public void onMapSharedElements(List<String> list, Map<String, View> map) {
            this.f42117a.getClass();
        }

        @Override // android.app.SharedElementCallback
        public void onRejectSharedElements(List<View> list) {
            this.f42117a.getClass();
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementEnd(List<String> list, List<View> list2, List<View> list3) {
            this.f42117a.getClass();
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementStart(List<String> list, List<View> list2, List<View> list3) {
            this.f42117a.getClass();
        }

        @Override // android.app.SharedElementCallback
        @x0(23)
        public void onSharedElementsArrived(List<String> list, List<View> list2, final SharedElementCallback.OnSharedElementsReadyListener onSharedElementsReadyListener) {
            this.f42117a.h(list, list2, new p0.a() { // from class: androidx.core.app.c
                @Override // androidx.core.app.p0.a
                public final void a() {
                    b.l.a(onSharedElementsReadyListener);
                }
            });
        }
    }

    protected b() {
    }

    public static /* synthetic */ void a(Activity activity) {
        if (activity.isFinishing() || androidx.core.app.h.i(activity)) {
            return;
        }
        activity.recreate();
    }

    public static void b(Activity activity) {
        activity.finishAffinity();
    }

    public static void c(Activity activity) {
        activity.finishAfterTransition();
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static j d() {
        return f42113a;
    }

    public static Uri e(Activity activity) {
        return activity.getReferrer();
    }

    @Deprecated
    public static boolean f(Activity activity) {
        activity.invalidateOptionsMenu();
        return true;
    }

    public static boolean g(Activity activity) {
        int i10 = Build.VERSION.SDK_INT;
        return i10 >= 31 ? g.a(activity) : i10 == 30 ? (f.a(activity) == null || f.a(activity).getDisplayId() == 0) ? false : true : (i10 != 29 || activity.getWindowManager().getDefaultDisplay() == null || activity.getWindowManager().getDefaultDisplay().getDisplayId() == 0) ? false : true;
    }

    public static void h(Activity activity) {
        activity.postponeEnterTransition();
    }

    public static void i(final Activity activity) {
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
        } else {
            new Handler(activity.getMainLooper()).post(new Runnable() { // from class: androidx.core.app.a
                @Override // java.lang.Runnable
                public final void run() {
                    b.a(activity);
                }
            });
        }
    }

    public static androidx.core.view.a0 j(Activity activity, DragEvent dragEvent) {
        return androidx.core.view.a0.b(activity, dragEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void k(Activity activity, String[] strArr, @androidx.annotation.g0(from = 0) int i10) {
        j jVar = f42113a;
        if (jVar == null || !jVar.b(activity, strArr, i10)) {
            HashSet hashSet = new HashSet();
            for (int i11 = 0; i11 < strArr.length; i11++) {
                if (TextUtils.isEmpty(strArr[i11])) {
                    throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("Permission request for permissions "), Arrays.toString(strArr), " must not contain null or empty values"));
                }
                if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i11], "android.permission.POST_NOTIFICATIONS")) {
                    hashSet.add(Integer.valueOf(i11));
                }
            }
            int size = hashSet.size();
            String[] strArr2 = size > 0 ? new String[strArr.length - size] : strArr;
            if (size > 0) {
                if (size == strArr.length) {
                    return;
                }
                int i12 = 0;
                for (int i13 = 0; i13 < strArr.length; i13++) {
                    if (!hashSet.contains(Integer.valueOf(i13))) {
                        strArr2[i12] = strArr[i13];
                        i12++;
                    }
                }
            }
            if (activity instanceof k) {
                ((k) activity).validateRequestPermissionsRequestCode(i10);
            }
            activity.requestPermissions(strArr, i10);
        }
    }

    public static <T extends View> T l(Activity activity, @androidx.annotation.d0 int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (T) e.a(activity, i10);
        }
        T t10 = (T) activity.findViewById(i10);
        if (t10 != null) {
            return t10;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this Activity");
    }

    public static void m(Activity activity, p0 p0Var) {
        activity.setEnterSharedElementCallback(p0Var != null ? new l(p0Var) : null);
    }

    public static void n(Activity activity, p0 p0Var) {
        activity.setExitSharedElementCallback(p0Var != null ? new l(p0Var) : null);
    }

    public static void o(Activity activity, androidx.core.content.b0 b0Var, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 30) {
            f.b(activity, b0Var, bundle);
        }
    }

    public static void p(j jVar) {
        f42113a = jVar;
    }

    public static boolean q(Activity activity, String str) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return i10 >= 32 ? activity.shouldShowRequestPermissionRationale(str) : i10 == 31 ? g.b(activity, str) : activity.shouldShowRequestPermissionRationale(str);
        }
        return false;
    }

    public static void r(Activity activity, Intent intent, int i10, Bundle bundle) {
        activity.startActivityForResult(intent, i10, bundle);
    }

    public static void s(Activity activity, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        activity.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
    }

    public static void t(Activity activity) {
        activity.startPostponedEnterTransition();
    }
}