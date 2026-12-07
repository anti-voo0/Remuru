package com.qiniu.android.dns;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.qiniu.android.dns.e;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public final class NetworkReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Uri f93560a = Uri.parse("content://telephony/carriers/preferapn");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f93561b;

    public static e a(NetworkInfo networkInfo, Context context) {
        e.a aVar;
        String extraInfo;
        if (networkInfo == null) {
            return e.f93636k;
        }
        int i10 = 0;
        if (networkInfo.getType() == 1) {
            aVar = e.a.WIFI;
        } else {
            e.a aVar2 = e.a.MOBILE;
            Cursor cursorQuery = context.getContentResolver().query(f93560a, null, null, null, null);
            if (cursorQuery != null) {
                cursorQuery.moveToFirst();
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("user"));
                if (!TextUtils.isEmpty(string) && (string.startsWith("ctwap") || string.startsWith("ctnet"))) {
                    i10 = 1;
                }
            }
            cursorQuery.close();
            if (i10 != 1 && (extraInfo = networkInfo.getExtraInfo()) != null) {
                String lowerCase = extraInfo.toLowerCase(Locale.getDefault());
                if (lowerCase.equals("cmwap") || lowerCase.equals("cmnet")) {
                    i10 = 3;
                } else if (lowerCase.equals("3gnet") || lowerCase.equals("uninet") || lowerCase.equals("3gwap") || lowerCase.equals("uniwap")) {
                    i10 = 2;
                }
            }
            aVar = aVar2;
        }
        return new e(aVar, i10);
    }

    public static void b(a aVar) {
        f93561b = aVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (f93561b == null) {
            return;
        }
        f93561b.d(a(((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo(), context));
    }
}