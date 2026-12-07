package androidx.core.content.pm;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.annotation.x0;
import androidx.core.content.pm.j;
import androidx.core.content.pm.m;
import androidx.core.graphics.drawable.IconCompat;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: ShortcutManagerCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f42782a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f42783b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f42784c = 4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f42785d = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f42788g = 96;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f42789h = 48;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile m<?> f42791j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile List<e> f42792k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @m1
    static final String f42786e = "com.android.launcher.action.INSTALL_SHORTCUT";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @m1
    static final String f42787f = "com.android.launcher.permission.INSTALL_SHORTCUT";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f42790i = "android.intent.extra.shortcut.ID";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f42793l = "androidx.core.content.pm.SHORTCUT_LISTENER";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f42794m = "androidx.core.content.pm.shortcut_listener_impl";

    /* JADX INFO: compiled from: ShortcutManagerCompat.java */
    class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IntentSender f42795a;

        a(IntentSender intentSender) {
            this.f42795a = intentSender;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                this.f42795a.sendIntent(context, 0, null, null, null);
            } catch (IntentSender.SendIntentException unused) {
            }
        }
    }

    /* JADX INFO: compiled from: ShortcutManagerCompat.java */
    @x0(25)
    private static class b {
        private b() {
        }

        static String a(List<ShortcutInfo> list) {
            int rank = -1;
            String id2 = null;
            for (ShortcutInfo shortcutInfo : list) {
                if (shortcutInfo.getRank() > rank) {
                    id2 = shortcutInfo.getId();
                    rank = shortcutInfo.getRank();
                }
            }
            return id2;
        }
    }

    /* JADX INFO: compiled from: ShortcutManagerCompat.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    private q() {
    }

    @m1
    static void A(List<e> list) {
        f42792k = list;
    }

    @m1
    static void B(m<Void> mVar) {
        f42791j = mVar;
    }

    public static boolean C(Context context, List<j> list) {
        List<j> listW = w(list, 1);
        if (Build.VERSION.SDK_INT <= 29) {
            c(context, listW);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<j> it = listW.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().H());
        }
        if (!((ShortcutManager) context.getSystemService(ShortcutManager.class)).updateShortcuts(arrayList)) {
            return false;
        }
        o(context).a(listW);
        Iterator<e> it2 = n(context).iterator();
        while (it2.hasNext()) {
            it2.next().getClass();
        }
        return true;
    }

    public static boolean a(Context context, List<j> list) {
        List<j> listW = w(list, 1);
        if (Build.VERSION.SDK_INT <= 29) {
            c(context, listW);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<j> it = listW.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().H());
        }
        if (!((ShortcutManager) context.getSystemService(ShortcutManager.class)).addDynamicShortcuts(arrayList)) {
            return false;
        }
        o(context).a(listW);
        Iterator<e> it2 = n(context).iterator();
        while (it2.hasNext()) {
            it2.next().getClass();
        }
        return true;
    }

    @m1
    static boolean b(Context context, j jVar) {
        Bitmap bitmapDecodeStream;
        IconCompat iconCompat = jVar.f42759i;
        if (iconCompat == null) {
            return false;
        }
        int i10 = iconCompat.f42933a;
        if (i10 != 6 && i10 != 4) {
            return true;
        }
        InputStream inputStreamD = iconCompat.D(context);
        if (inputStreamD == null || (bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamD)) == null) {
            return false;
        }
        jVar.f42759i = i10 == 6 ? IconCompat.o(bitmapDecodeStream) : IconCompat.r(bitmapDecodeStream);
        return true;
    }

    @m1
    static void c(Context context, List<j> list) {
        ArrayList arrayList = new ArrayList(list);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            j jVar = (j) obj;
            if (!b(context, jVar)) {
                list.remove(jVar);
            }
        }
    }

    public static Intent d(Context context, j jVar) {
        Intent intentCreateShortcutResultIntent = ((ShortcutManager) context.getSystemService(ShortcutManager.class)).createShortcutResultIntent(jVar.H());
        if (intentCreateShortcutResultIntent == null) {
            intentCreateShortcutResultIntent = new Intent();
        }
        return jVar.a(intentCreateShortcutResultIntent);
    }

    public static void e(Context context, List<String> list, CharSequence charSequence) {
        ((ShortcutManager) context.getSystemService(ShortcutManager.class)).disableShortcuts(list, charSequence);
        o(context).d(list);
        Iterator<e> it = n(context).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    public static void f(Context context, List<j> list) {
        List<j> listW = w(list, 1);
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<j> it = listW.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().f42752b);
        }
        ((ShortcutManager) context.getSystemService(ShortcutManager.class)).enableShortcuts(arrayList);
        o(context).a(listW);
        Iterator<e> it2 = n(context).iterator();
        while (it2.hasNext()) {
            it2.next().getClass();
        }
    }

    public static List<j> g(Context context) {
        List<ShortcutInfo> dynamicShortcuts = ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getDynamicShortcuts();
        ArrayList arrayList = new ArrayList(dynamicShortcuts.size());
        Iterator<ShortcutInfo> it = dynamicShortcuts.iterator();
        while (it.hasNext()) {
            arrayList.add(new j.b(context, it.next()).c());
        }
        return arrayList;
    }

    private static int h(Context context, boolean z10) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        int iMax = Math.max(1, activityManager == null || activityManager.isLowRamDevice() ? 48 : 96);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return (int) (iMax * ((z10 ? displayMetrics.xdpi : displayMetrics.ydpi) / 160.0f));
    }

    public static int i(Context context) {
        context.getClass();
        return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getIconMaxHeight();
    }

    public static int j(Context context) {
        context.getClass();
        return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getIconMaxWidth();
    }

    public static int k(Context context) {
        context.getClass();
        return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getMaxShortcutCountPerActivity();
    }

    @m1
    static List<e> l() {
        return f42792k;
    }

    private static String m(List<j> list) {
        int iV = -1;
        String strK = null;
        for (j jVar : list) {
            if (jVar.v() > iV) {
                strK = jVar.k();
                iV = jVar.v();
            }
        }
        return strK;
    }

    private static List<e> n(Context context) {
        Bundle bundle;
        String string;
        if (f42792k == null) {
            ArrayList arrayList = new ArrayList();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("androidx.core.content.pm.SHORTCUT_LISTENER");
            intent.setPackage(context.getPackageName());
            Iterator<ResolveInfo> it = packageManager.queryIntentActivities(intent, 128).iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (activityInfo != null && (bundle = activityInfo.metaData) != null && (string = bundle.getString("androidx.core.content.pm.shortcut_listener_impl")) != null) {
                    try {
                        arrayList.add((e) Class.forName(string, false, q.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context));
                    } catch (Exception unused) {
                    }
                }
            }
            if (f42792k == null) {
                f42792k = arrayList;
            }
        }
        return f42792k;
    }

    private static m<?> o(Context context) {
        if (f42791j == null) {
            try {
                f42791j = (m) Class.forName("androidx.sharetarget.ShortcutInfoCompatSaverImpl", false, q.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context);
            } catch (Exception unused) {
            }
            if (f42791j == null) {
                f42791j = new m.a();
            }
        }
        return f42791j;
    }

    public static List<j> p(Context context, int i10) {
        if (Build.VERSION.SDK_INT >= 30) {
            return j.c(context, p.a((ShortcutManager) context.getSystemService(ShortcutManager.class), i10));
        }
        ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
        ArrayList arrayList = new ArrayList();
        if ((i10 & 1) != 0) {
            arrayList.addAll(shortcutManager.getManifestShortcuts());
        }
        if ((i10 & 2) != 0) {
            arrayList.addAll(shortcutManager.getDynamicShortcuts());
        }
        if ((i10 & 4) != 0) {
            arrayList.addAll(shortcutManager.getPinnedShortcuts());
        }
        return j.c(context, arrayList);
    }

    public static boolean q(Context context) {
        context.getClass();
        return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).isRateLimitingActive();
    }

    public static boolean r(Context context) {
        return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).isRequestPinShortcutSupported();
    }

    public static boolean s(Context context, j jVar) {
        context.getClass();
        jVar.getClass();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 <= 32 && jVar.E(1)) {
            for (e eVar : n(context)) {
                Collections.singletonList(jVar);
                eVar.getClass();
            }
            return true;
        }
        int iK = k(context);
        if (iK == 0) {
            return false;
        }
        if (i10 <= 29) {
            b(context, jVar);
        }
        if (i10 >= 30) {
            o.a((ShortcutManager) context.getSystemService(ShortcutManager.class), jVar.H());
        } else {
            ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
            if (shortcutManager.isRateLimitingActive()) {
                return false;
            }
            List<ShortcutInfo> dynamicShortcuts = shortcutManager.getDynamicShortcuts();
            if (dynamicShortcuts.size() >= iK) {
                shortcutManager.removeDynamicShortcuts(Arrays.asList(b.a(dynamicShortcuts)));
            }
            shortcutManager.addDynamicShortcuts(Arrays.asList(jVar.H()));
        }
        m<?> mVarO = o(context);
        try {
            List listB = mVarO.b();
            if (((ArrayList) listB).size() >= iK) {
                mVarO.d(Arrays.asList(m(listB)));
            }
            mVarO.a(Arrays.asList(jVar));
            for (e eVar2 : n(context)) {
                Collections.singletonList(jVar);
                eVar2.getClass();
            }
            x(context, jVar.k());
            return true;
        } catch (Exception unused) {
            for (e eVar3 : n(context)) {
                Collections.singletonList(jVar);
                eVar3.getClass();
            }
            x(context, jVar.k());
            return false;
        } catch (Throwable th) {
            for (e eVar4 : n(context)) {
                Collections.singletonList(jVar);
                eVar4.getClass();
            }
            x(context, jVar.k());
            throw th;
        }
    }

    public static void t(Context context) {
        ((ShortcutManager) context.getSystemService(ShortcutManager.class)).removeAllDynamicShortcuts();
        o(context).c();
        Iterator<e> it = n(context).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    public static void u(Context context, List<String> list) {
        ((ShortcutManager) context.getSystemService(ShortcutManager.class)).removeDynamicShortcuts(list);
        o(context).d(list);
        Iterator<e> it = n(context).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    public static void v(Context context, List<String> list) {
        if (Build.VERSION.SDK_INT < 30) {
            u(context, list);
            return;
        }
        n.a((ShortcutManager) context.getSystemService(ShortcutManager.class), list);
        o(context).d(list);
        Iterator<e> it = n(context).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    private static List<j> w(List<j> list, int i10) {
        Objects.requireNonNull(list);
        if (Build.VERSION.SDK_INT > 32) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list);
        for (j jVar : list) {
            if (jVar.E(i10)) {
                arrayList.remove(jVar);
            }
        }
        return arrayList;
    }

    public static void x(Context context, String str) {
        context.getClass();
        str.getClass();
        ((ShortcutManager) context.getSystemService(ShortcutManager.class)).reportShortcutUsed(str);
        for (e eVar : n(context)) {
            Collections.singletonList(str);
            eVar.getClass();
        }
    }

    public static boolean y(Context context, j jVar, IntentSender intentSender) {
        if (Build.VERSION.SDK_INT > 32 || !jVar.E(1)) {
            return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).requestPinShortcut(jVar.H(), intentSender);
        }
        return false;
    }

    public static boolean z(Context context, List<j> list) {
        context.getClass();
        list.getClass();
        List<j> listW = w(list, 1);
        ArrayList arrayList = new ArrayList(listW.size());
        Iterator<j> it = listW.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().H());
        }
        if (!((ShortcutManager) context.getSystemService(ShortcutManager.class)).setDynamicShortcuts(arrayList)) {
            return false;
        }
        o(context).c();
        o(context).a(listW);
        Iterator<e> it2 = n(context).iterator();
        while (it2.hasNext()) {
            it2.next().getClass();
        }
        return true;
    }
}