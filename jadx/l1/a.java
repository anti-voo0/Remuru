package l1;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.pm.PackageManager;
import androidx.annotation.w0;
import androidx.compose.material3.ob;

/* JADX INFO: compiled from: AccessibilityServiceInfoCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f111165a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f111166b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f111167c = 4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f111168d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f111169e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f111170f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f111171g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f111172h = 4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f111173i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f111174j = 16;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f111175k = 32;

    private a() {
    }

    public static String a(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 4 ? i10 != 8 ? "UNKNOWN" : "CAPABILITY_CAN_FILTER_KEY_EVENTS" : "CAPABILITY_CAN_REQUEST_ENHANCED_WEB_ACCESSIBILITY" : "CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION" : "CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT";
    }

    public static String b(int i10) {
        StringBuilder sbA = ob.a("[");
        while (i10 > 0) {
            int iNumberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(i10);
            i10 &= ~iNumberOfTrailingZeros;
            if (sbA.length() > 1) {
                sbA.append(", ");
            }
            if (iNumberOfTrailingZeros == 1) {
                sbA.append("FEEDBACK_SPOKEN");
            } else if (iNumberOfTrailingZeros == 2) {
                sbA.append("FEEDBACK_HAPTIC");
            } else if (iNumberOfTrailingZeros == 4) {
                sbA.append("FEEDBACK_AUDIBLE");
            } else if (iNumberOfTrailingZeros == 8) {
                sbA.append("FEEDBACK_VISUAL");
            } else if (iNumberOfTrailingZeros == 16) {
                sbA.append("FEEDBACK_GENERIC");
            }
        }
        sbA.append("]");
        return sbA.toString();
    }

    public static String c(int i10) {
        if (i10 == 1) {
            return "DEFAULT";
        }
        if (i10 == 2) {
            return "FLAG_INCLUDE_NOT_IMPORTANT_VIEWS";
        }
        if (i10 == 4) {
            return "FLAG_REQUEST_TOUCH_EXPLORATION_MODE";
        }
        if (i10 == 8) {
            return "FLAG_REQUEST_ENHANCED_WEB_ACCESSIBILITY";
        }
        if (i10 == 16) {
            return "FLAG_REPORT_VIEW_IDS";
        }
        if (i10 != 32) {
            return null;
        }
        return "FLAG_REQUEST_FILTER_KEY_EVENTS";
    }

    @w0(expression = "info.getCapabilities()")
    @Deprecated
    public static int d(AccessibilityServiceInfo accessibilityServiceInfo) {
        return accessibilityServiceInfo.getCapabilities();
    }

    @w0(expression = "info.loadDescription(packageManager)")
    @Deprecated
    public static String e(AccessibilityServiceInfo accessibilityServiceInfo, PackageManager packageManager) {
        return accessibilityServiceInfo.loadDescription(packageManager);
    }
}