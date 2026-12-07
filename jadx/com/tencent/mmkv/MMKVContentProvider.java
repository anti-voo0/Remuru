package com.tencent.mmkv;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: loaded from: classes7.dex */
public class MMKVContentProvider extends ContentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final String f95345a = "KEY";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final String f95346b = "KEY_SIZE";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final String f95347c = "KEY_MODE";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final String f95348d = "KEY_CRYPT";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final String f95349e = "mmkvFromAshmemID";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Uri f95350f;

    @q0
    protected static Uri a(Context context) {
        String strD;
        Uri uri = f95350f;
        if (uri != null) {
            return uri;
        }
        if (context == null || (strD = d(context)) == null) {
            return null;
        }
        Uri uri2 = Uri.parse("content://".concat(strD));
        f95350f = uri2;
        return uri2;
    }

    protected static String b(@o0 Context context, int pid) {
        if (pid == Process.myPid()) {
            return e.a(context);
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return "";
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == pid) {
                return runningAppProcessInfo.processName;
            }
        }
        return "";
    }

    @o0
    private Bundle c(String ashmemID, int size, int mode, String cryptKey) throws RuntimeException {
        MMKV mmkvY0 = MMKV.y0(getContext(), ashmemID, size, mode, cryptKey);
        ParcelableMMKV parcelableMMKV = new ParcelableMMKV(mmkvY0);
        mmkvY0.ashmemFD();
        mmkvY0.ashmemMetaFD();
        Bundle bundle = new Bundle();
        bundle.putParcelable("KEY", parcelableMMKV);
        return bundle;
    }

    @q0
    private static String d(Context context) {
        ProviderInfo providerInfo;
        try {
            ComponentName componentName = new ComponentName(context, MMKVContentProvider.class.getName());
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (providerInfo = packageManager.getProviderInfo(componentName, 0)) == null) {
                return null;
            }
            return providerInfo.authority;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @Override // android.content.ContentProvider
    @q0
    public Bundle call(@o0 String method, @q0 String mmapID, @q0 Bundle extras) {
        if (method.equals("mmkvFromAshmemID") && extras != null) {
            try {
                return c(mmapID, extras.getInt("KEY_SIZE"), extras.getInt("KEY_MODE"), extras.getString("KEY_CRYPT"));
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(@o0 Uri uri, @q0 String selection, @q0 String[] selectionArgs) {
        throw new UnsupportedOperationException("Not implement in MMKV");
    }

    @Override // android.content.ContentProvider
    @q0
    public String getType(@o0 Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @q0
    public Uri insert(@o0 Uri uri, @q0 ContentValues values) {
        throw new UnsupportedOperationException("Not implement in MMKV");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return getContext() != null;
    }

    @Override // android.content.ContentProvider
    @q0
    public Cursor query(@o0 Uri uri, @q0 String[] projection, @q0 String selection, @q0 String[] selectionArgs, @q0 String sortOrder) {
        throw new UnsupportedOperationException("Not implement in MMKV");
    }

    @Override // android.content.ContentProvider
    public int update(@o0 Uri uri, @q0 ContentValues values, @q0 String selection, @q0 String[] selectionArgs) {
        throw new UnsupportedOperationException("Not implement in MMKV");
    }
}