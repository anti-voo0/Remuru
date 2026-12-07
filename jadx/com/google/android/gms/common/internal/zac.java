package com.google.android.gms.common.internal;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.collection.o3;
import androidx.core.os.g;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zac {

    @z5.a("cache")
    private static final o3 zaa = new o3();

    @q0
    @z5.a("cache")
    private static Locale zab;

    public static String zaa(Context context) {
        String packageName = context.getPackageName();
        try {
            return Wrappers.packageManager(context).getApplicationLabel(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    @o0
    public static String zab(Context context, int i10) {
        Resources resources = context.getResources();
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? resources.getString(R.string.ok) : resources.getString(com.google.android.gms.base.R.string.common_google_play_services_enable_button) : resources.getString(com.google.android.gms.base.R.string.common_google_play_services_update_button) : resources.getString(com.google.android.gms.base.R.string.common_google_play_services_install_button);
    }

    @o0
    public static String zac(Context context, int i10) {
        Resources resources = context.getResources();
        String strZaa = zaa(context);
        if (i10 == 1) {
            return resources.getString(com.google.android.gms.base.R.string.common_google_play_services_install_text, strZaa);
        }
        if (i10 == 2) {
            return DeviceProperties.isWearableWithoutPlayStore(context) ? resources.getString(com.google.android.gms.base.R.string.common_google_play_services_wear_update_text) : resources.getString(com.google.android.gms.base.R.string.common_google_play_services_update_text, strZaa);
        }
        if (i10 == 3) {
            return resources.getString(com.google.android.gms.base.R.string.common_google_play_services_enable_text, strZaa);
        }
        if (i10 == 5) {
            return zag(context, "common_google_play_services_invalid_account_text", strZaa);
        }
        if (i10 == 7) {
            return zag(context, "common_google_play_services_network_error_text", strZaa);
        }
        if (i10 == 9) {
            return resources.getString(com.google.android.gms.base.R.string.common_google_play_services_unsupported_text, strZaa);
        }
        if (i10 == 20) {
            return zag(context, "common_google_play_services_restricted_profile_text", strZaa);
        }
        switch (i10) {
            case 16:
                return zag(context, "common_google_play_services_api_unavailable_text", strZaa);
            case 17:
                return zag(context, "common_google_play_services_sign_in_failed_text", strZaa);
            case 18:
                return resources.getString(com.google.android.gms.base.R.string.common_google_play_services_updating_text, strZaa);
            default:
                return resources.getString(com.google.android.gms.common.R.string.common_google_play_services_unknown_issue, strZaa);
        }
    }

    @o0
    public static String zad(Context context, int i10) {
        return (i10 == 6 || i10 == 19) ? zag(context, "common_google_play_services_resolution_required_text", zaa(context)) : zac(context, i10);
    }

    @o0
    public static String zae(Context context, int i10) {
        String strZah = i10 == 6 ? zah(context, "common_google_play_services_resolution_required_title") : zaf(context, i10);
        return strZah == null ? context.getResources().getString(com.google.android.gms.base.R.string.common_google_play_services_notification_ticker) : strZah;
    }

    @q0
    public static String zaf(Context context, int i10) {
        Resources resources = context.getResources();
        if (i10 == 1) {
            return resources.getString(com.google.android.gms.base.R.string.common_google_play_services_install_title);
        }
        if (i10 == 2) {
            return resources.getString(com.google.android.gms.base.R.string.common_google_play_services_update_title);
        }
        if (i10 == 3) {
            return resources.getString(com.google.android.gms.base.R.string.common_google_play_services_enable_title);
        }
        if (i10 == 5) {
            return zah(context, "common_google_play_services_invalid_account_title");
        }
        if (i10 == 7) {
            return zah(context, "common_google_play_services_network_error_title");
        }
        if (i10 == 17) {
            return zah(context, "common_google_play_services_sign_in_failed_title");
        }
        if (i10 != 20) {
            return null;
        }
        return zah(context, "common_google_play_services_restricted_profile_title");
    }

    private static String zag(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String strZah = zah(context, str);
        if (strZah == null) {
            strZah = resources.getString(com.google.android.gms.common.R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, strZah, str2);
    }

    @q0
    private static String zah(Context context, String str) {
        o3 o3Var = zaa;
        synchronized (o3Var) {
            try {
                Locale localeD = g.a(context.getResources().getConfiguration()).d(0);
                if (!localeD.equals(zab)) {
                    o3Var.clear();
                    zab = localeD;
                }
                String str2 = (String) o3Var.get(str);
                if (str2 != null) {
                    return str2;
                }
                Resources remoteResource = GooglePlayServicesUtil.getRemoteResource(context);
                if (remoteResource == null) {
                    return null;
                }
                int identifier = remoteResource.getIdentifier(str, "string", "com.google.android.gms");
                if (identifier == 0) {
                    return null;
                }
                String string = remoteResource.getString(identifier);
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                o3Var.put(str, string);
                return string;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}