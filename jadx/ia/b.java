package ia;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import androidx.annotation.n1;
import androidx.compose.runtime.internal.y0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: AndroidWifiBssidProvider.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\r\u0010\u0012¨\u0006\u0014"}, d2 = {"Lia/b;", "Lcom/sand/airdroidkid/common/components/location/filter/wifi/c;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "a", "()Ljava/lang/String;", "Landroid/content/Context;", "b", "Ljava/lang/String;", "unknownSsid", "c", "restrictedBssid", "Landroid/net/wifi/WifiManager;", "d", "Lkotlin/Lazy;", "()Landroid/net/wifi/WifiManager;", "wifiManager", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidWifiBssidProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidWifiBssidProvider.kt\ncom/sand/airdroidkids/location/AndroidWifiBssidProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n1#2:45\n*E\n"})
@wb.f
public final class b implements com.sand.airdroidkid.common.components.location.filter.wifi.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f98565e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Context f98566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final String f98567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final String f98568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final Lazy f98569d;

    @wb.a
    public b(@l Context context) {
        Intrinsics.p(context, "context");
        this.f98566a = context;
        this.f98567b = "<unknown ssid>";
        this.f98568c = "02:00:00:00:00:00";
        this.f98569d = LazyKt.c(new Function0() { // from class: ia.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return b.d(this.f98564a);
            }
        });
    }

    private final WifiManager c() {
        return (WifiManager) this.f98569d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WifiManager d(b bVar) {
        Object systemService = bVar.f98566a.getApplicationContext().getSystemService("wifi");
        if (systemService instanceof WifiManager) {
            return (WifiManager) systemService;
        }
        return null;
    }

    @n1
    @m
    public String a() {
        Object objA;
        String bssid;
        String ssid;
        try {
            Result.Companion companion = Result.f107742b;
            WifiManager wifiManagerC = c();
            objA = wifiManagerC != null ? wifiManagerC.getConnectionInfo() : null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.f107742b;
            objA = ResultKt.a(th);
        }
        if (Result.i(objA)) {
            objA = null;
        }
        WifiInfo wifiInfo = (WifiInfo) objA;
        if (wifiInfo == null || (bssid = wifiInfo.getBSSID()) == null) {
            return null;
        }
        if (StringsKt.O3(bssid) || bssid.equals(this.f98568c)) {
            bssid = null;
        }
        if (bssid == null || (ssid = wifiInfo.getSSID()) == null || ssid.equals(this.f98567b)) {
            return null;
        }
        return android.support.v4.media.d.a("wifi_", ssid, bssid);
    }
}