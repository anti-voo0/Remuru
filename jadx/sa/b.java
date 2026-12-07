package sa;

import com.sand.airdroidkid.common.workmanager.UploadLogAttachmentsWorker;
import com.sand.airdroidkids.workmanager.AirDroidStartAllServicesWorker;
import com.sand.airdroidkids.workmanager.CheckForwardServiceWorker;
import com.sand.airdroidkids.workmanager.DrivingTripUploadWorker;
import com.sand.airdroidkids.workmanager.GetLoginTokenWorker;
import com.sand.airdroidkids.workmanager.KidDailyRoutineWorker;
import com.sand.airdroidkids.workmanager.KidImageDetectModelDownloadWorker;
import com.sand.airdroidkids.workmanager.KidSelfRoutineWorker;
import com.sand.airdroidkids.workmanager.KidSosHighPolicyWorker;
import com.sand.airdroidkids.workmanager.KidUpdateDeviceInfoRoutineWorker;
import com.sand.airdroidkids.workmanager.PushConfigUpdateWorker;
import com.sand.airdroidkids.workmanager.ResignPushForwardUrlWorker;
import dagger.internal.e;
import dagger.internal.h;
import dagger.internal.t;
import dagger.internal.w;
import dagger.internal.x;

/* JADX INFO: compiled from: WorkerManagerFactory_Factory.java */
/* JADX INFO: loaded from: classes4.dex */
@e
@x
@w
public final class b implements h<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<KidSelfRoutineWorker.a> f118566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t<KidUpdateDeviceInfoRoutineWorker.a> f118567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t<KidDailyRoutineWorker.a> f118568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t<KidImageDetectModelDownloadWorker.b> f118569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t<AirDroidStartAllServicesWorker.b> f118570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t<CheckForwardServiceWorker.b> f118571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final t<ResignPushForwardUrlWorker.a> f118572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final t<PushConfigUpdateWorker.a> f118573h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final t<GetLoginTokenWorker.a> f118574i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final t<KidSosHighPolicyWorker.a> f118575j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final t<UploadLogAttachmentsWorker.b> f118576k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final t<DrivingTripUploadWorker.b> f118577l;

    private b(t<KidSelfRoutineWorker.a> kidSelfRoutineWorkerProvider, t<KidUpdateDeviceInfoRoutineWorker.a> kidUpdateDeviceInfoRoutineWorkerProvider, t<KidDailyRoutineWorker.a> kidDailyRoutineWorkerProvider, t<KidImageDetectModelDownloadWorker.b> kidImageDetectModelDownloadWorkerProvider, t<AirDroidStartAllServicesWorker.b> airDroidStartAllServicesWorkerProvider, t<CheckForwardServiceWorker.b> checkForwardServiceWorkerProvider, t<ResignPushForwardUrlWorker.a> resignPushForwardUrlWorkerProvider, t<PushConfigUpdateWorker.a> pushConfigUpdateWorkerProvider, t<GetLoginTokenWorker.a> getLoginTokenWorkerProvider, t<KidSosHighPolicyWorker.a> kidSosHighPolicyWorkerProvider, t<UploadLogAttachmentsWorker.b> uploadLogAttachmentsWorkerProvider, t<DrivingTripUploadWorker.b> drivingTripUploadWorkerProvider) {
        this.f118566a = kidSelfRoutineWorkerProvider;
        this.f118567b = kidUpdateDeviceInfoRoutineWorkerProvider;
        this.f118568c = kidDailyRoutineWorkerProvider;
        this.f118569d = kidImageDetectModelDownloadWorkerProvider;
        this.f118570e = airDroidStartAllServicesWorkerProvider;
        this.f118571f = checkForwardServiceWorkerProvider;
        this.f118572g = resignPushForwardUrlWorkerProvider;
        this.f118573h = pushConfigUpdateWorkerProvider;
        this.f118574i = getLoginTokenWorkerProvider;
        this.f118575j = kidSosHighPolicyWorkerProvider;
        this.f118576k = uploadLogAttachmentsWorkerProvider;
        this.f118577l = drivingTripUploadWorkerProvider;
    }

    public static b a(t<KidSelfRoutineWorker.a> kidSelfRoutineWorkerProvider, t<KidUpdateDeviceInfoRoutineWorker.a> kidUpdateDeviceInfoRoutineWorkerProvider, t<KidDailyRoutineWorker.a> kidDailyRoutineWorkerProvider, t<KidImageDetectModelDownloadWorker.b> kidImageDetectModelDownloadWorkerProvider, t<AirDroidStartAllServicesWorker.b> airDroidStartAllServicesWorkerProvider, t<CheckForwardServiceWorker.b> checkForwardServiceWorkerProvider, t<ResignPushForwardUrlWorker.a> resignPushForwardUrlWorkerProvider, t<PushConfigUpdateWorker.a> pushConfigUpdateWorkerProvider, t<GetLoginTokenWorker.a> getLoginTokenWorkerProvider, t<KidSosHighPolicyWorker.a> kidSosHighPolicyWorkerProvider, t<UploadLogAttachmentsWorker.b> uploadLogAttachmentsWorkerProvider, t<DrivingTripUploadWorker.b> drivingTripUploadWorkerProvider) {
        return new b(kidSelfRoutineWorkerProvider, kidUpdateDeviceInfoRoutineWorkerProvider, kidDailyRoutineWorkerProvider, kidImageDetectModelDownloadWorkerProvider, airDroidStartAllServicesWorkerProvider, checkForwardServiceWorkerProvider, resignPushForwardUrlWorkerProvider, pushConfigUpdateWorkerProvider, getLoginTokenWorkerProvider, kidSosHighPolicyWorkerProvider, uploadLogAttachmentsWorkerProvider, drivingTripUploadWorkerProvider);
    }

    public static a c(KidSelfRoutineWorker.a kidSelfRoutineWorker, KidUpdateDeviceInfoRoutineWorker.a kidUpdateDeviceInfoRoutineWorker, KidDailyRoutineWorker.a kidDailyRoutineWorker, KidImageDetectModelDownloadWorker.b kidImageDetectModelDownloadWorker, AirDroidStartAllServicesWorker.b airDroidStartAllServicesWorker, CheckForwardServiceWorker.b checkForwardServiceWorker, ResignPushForwardUrlWorker.a resignPushForwardUrlWorker, PushConfigUpdateWorker.a pushConfigUpdateWorker, GetLoginTokenWorker.a getLoginTokenWorker, KidSosHighPolicyWorker.a kidSosHighPolicyWorker, UploadLogAttachmentsWorker.b uploadLogAttachmentsWorker, DrivingTripUploadWorker.b drivingTripUploadWorker) {
        return new a(kidSelfRoutineWorker, kidUpdateDeviceInfoRoutineWorker, kidDailyRoutineWorker, kidImageDetectModelDownloadWorker, airDroidStartAllServicesWorker, checkForwardServiceWorker, resignPushForwardUrlWorker, pushConfigUpdateWorker, getLoginTokenWorker, kidSosHighPolicyWorker, uploadLogAttachmentsWorker, drivingTripUploadWorker);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return new a(this.f118566a.get(), this.f118567b.get(), this.f118568c.get(), this.f118569d.get(), this.f118570e.get(), this.f118571f.get(), this.f118572g.get(), this.f118573h.get(), this.f118574i.get(), this.f118575j.get(), this.f118576k.get(), this.f118577l.get());
    }
}