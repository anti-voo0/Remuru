package androidx.camera.core.impl;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.IBinder;
import androidx.camera.core.impl.r2;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class QuirkSettingsLoader implements i.a<Context, r2> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4439a = "QuirkSettingsLoader";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f4440b = "androidx.camera.core.quirks.DEFAULT_QUIRK_ENABLED";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f4441c = "androidx.camera.core.quirks.FORCE_ENABLED";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f4442d = "androidx.camera.core.quirks.FORCE_DISABLED";

    public static class MetadataHolderService extends Service {
        private MetadataHolderService() {
        }

        @Override // android.app.Service
        @androidx.annotation.q0
        public IBinder onBind(Intent intent) {
            throw new UnsupportedOperationException();
        }
    }

    @androidx.annotation.o0
    private static r2 b(@androidx.annotation.o0 Context context, @androidx.annotation.o0 Bundle bundle) {
        boolean z10 = bundle.getBoolean("androidx.camera.core.quirks.DEFAULT_QUIRK_ENABLED", true);
        String[] strArrC = c(context, bundle, "androidx.camera.core.quirks.FORCE_ENABLED");
        String[] strArrC2 = c(context, bundle, "androidx.camera.core.quirks.FORCE_DISABLED");
        androidx.camera.core.j2.a("QuirkSettingsLoader", "Loaded quirk settings from metadata:");
        androidx.camera.core.j2.a("QuirkSettingsLoader", "  KEY_DEFAULT_QUIRK_ENABLED = " + z10);
        androidx.camera.core.j2.a("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_ENABLED = " + Arrays.toString(strArrC));
        androidx.camera.core.j2.a("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_DISABLED = " + Arrays.toString(strArrC2));
        r2.b bVar = new r2.b();
        bVar.d(z10);
        bVar.c(e(strArrC));
        bVar.b(e(strArrC2));
        return bVar.a();
    }

    @androidx.annotation.o0
    private static String[] c(@androidx.annotation.o0 Context context, @androidx.annotation.o0 Bundle bundle, @androidx.annotation.o0 String str) {
        if (!bundle.containsKey(str)) {
            return new String[0];
        }
        int i10 = bundle.getInt(str, -1);
        if (i10 == -1) {
            androidx.camera.core.j2.q("QuirkSettingsLoader", "Resource ID not found for key: " + str);
            return new String[0];
        }
        try {
            return context.getResources().getStringArray(i10);
        } catch (Resources.NotFoundException e10) {
            androidx.camera.core.j2.r("QuirkSettingsLoader", "Quirk class names resource not found: " + i10, e10);
            return new String[0];
        }
    }

    @androidx.annotation.q0
    private static Class<? extends q2> d(@androidx.annotation.o0 String str) {
        try {
            Class cls = Class.forName(str);
            if (q2.class.isAssignableFrom(cls)) {
                return cls;
            }
            androidx.camera.core.j2.q("QuirkSettingsLoader", str + " does not implement the Quirk interface.");
            return null;
        } catch (ClassNotFoundException e10) {
            androidx.camera.core.j2.r("QuirkSettingsLoader", "Class not found: " + str, e10);
            return null;
        }
    }

    @androidx.annotation.o0
    private static Set<Class<? extends q2>> e(@androidx.annotation.o0 String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            Class<? extends q2> clsD = d(str);
            if (clsD != null) {
                hashSet.add(clsD);
            }
        }
        return hashSet;
    }

    @Override // i.a
    @androidx.annotation.q0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public r2 apply(@androidx.annotation.o0 Context context) {
        try {
            Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) MetadataHolderService.class), 640).metaData;
            if (bundle != null) {
                return b(context, bundle);
            }
            androidx.camera.core.j2.q("QuirkSettingsLoader", "No metadata in MetadataHolderService.");
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            androidx.camera.core.j2.a("QuirkSettingsLoader", "QuirkSettings$MetadataHolderService is not found.");
            return null;
        }
    }
}