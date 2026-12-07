package sa;

import android.content.Context;
import androidx.compose.runtime.internal.y0;
import androidx.work.WorkerParameters;
import androidx.work.c0;
import androidx.work.e1;
import com.sand.airdroidkid.common.configs.log.e;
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
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.log4j.Logger;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: WorkerManagerFactory.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001Bi\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lsa/a;", "Landroidx/work/e1;", "Lcom/sand/airdroidkids/workmanager/KidSelfRoutineWorker$a;", "kidSelfRoutineWorker", "Lcom/sand/airdroidkids/workmanager/KidUpdateDeviceInfoRoutineWorker$a;", "kidUpdateDeviceInfoRoutineWorker", "Lcom/sand/airdroidkids/workmanager/KidDailyRoutineWorker$a;", "kidDailyRoutineWorker", "Lcom/sand/airdroidkids/workmanager/KidImageDetectModelDownloadWorker$b;", "kidImageDetectModelDownloadWorker", "Lcom/sand/airdroidkids/workmanager/AirDroidStartAllServicesWorker$b;", "airDroidStartAllServicesWorker", "Lcom/sand/airdroidkids/workmanager/CheckForwardServiceWorker$b;", "checkForwardServiceWorker", "Lcom/sand/airdroidkids/workmanager/ResignPushForwardUrlWorker$a;", "resignPushForwardUrlWorker", "Lcom/sand/airdroidkids/workmanager/PushConfigUpdateWorker$a;", "pushConfigUpdateWorker", "Lcom/sand/airdroidkids/workmanager/GetLoginTokenWorker$a;", "getLoginTokenWorker", "Lcom/sand/airdroidkids/workmanager/KidSosHighPolicyWorker$a;", "kidSosHighPolicyWorker", "Lcom/sand/airdroidkid/common/workmanager/UploadLogAttachmentsWorker$b;", "uploadLogAttachmentsWorker", "Lcom/sand/airdroidkids/workmanager/DrivingTripUploadWorker$b;", "drivingTripUploadWorker", "<init>", "(Lcom/sand/airdroidkids/workmanager/KidSelfRoutineWorker$a;Lcom/sand/airdroidkids/workmanager/KidUpdateDeviceInfoRoutineWorker$a;Lcom/sand/airdroidkids/workmanager/KidDailyRoutineWorker$a;Lcom/sand/airdroidkids/workmanager/KidImageDetectModelDownloadWorker$b;Lcom/sand/airdroidkids/workmanager/AirDroidStartAllServicesWorker$b;Lcom/sand/airdroidkids/workmanager/CheckForwardServiceWorker$b;Lcom/sand/airdroidkids/workmanager/ResignPushForwardUrlWorker$a;Lcom/sand/airdroidkids/workmanager/PushConfigUpdateWorker$a;Lcom/sand/airdroidkids/workmanager/GetLoginTokenWorker$a;Lcom/sand/airdroidkids/workmanager/KidSosHighPolicyWorker$a;Lcom/sand/airdroidkid/common/workmanager/UploadLogAttachmentsWorker$b;Lcom/sand/airdroidkids/workmanager/DrivingTripUploadWorker$b;)V", "Landroid/content/Context;", "appContext", "", "workerClassName", "Landroidx/work/WorkerParameters;", "workerParameters", "Landroidx/work/c0;", "a", "(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)Landroidx/work/c0;", "Lcom/sand/airdroidkids/workmanager/KidSelfRoutineWorker$a;", "b", "Lcom/sand/airdroidkids/workmanager/KidUpdateDeviceInfoRoutineWorker$a;", "c", "Lcom/sand/airdroidkids/workmanager/KidDailyRoutineWorker$a;", "d", "Lcom/sand/airdroidkids/workmanager/KidImageDetectModelDownloadWorker$b;", "e", "Lcom/sand/airdroidkids/workmanager/AirDroidStartAllServicesWorker$b;", "f", "Lcom/sand/airdroidkids/workmanager/CheckForwardServiceWorker$b;", "g", "Lcom/sand/airdroidkids/workmanager/ResignPushForwardUrlWorker$a;", "h", "Lcom/sand/airdroidkids/workmanager/PushConfigUpdateWorker$a;", "i", "Lcom/sand/airdroidkids/workmanager/GetLoginTokenWorker$a;", "j", "Lcom/sand/airdroidkids/workmanager/KidSosHighPolicyWorker$a;", "k", "Lcom/sand/airdroidkid/common/workmanager/UploadLogAttachmentsWorker$b;", "l", "Lcom/sand/airdroidkids/workmanager/DrivingTripUploadWorker$b;", "Lorg/apache/log4j/Logger;", "m", "Lorg/apache/log4j/Logger;", "logger", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
public final class a extends e1 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f118552n = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final KidSelfRoutineWorker.a f118553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final KidUpdateDeviceInfoRoutineWorker.a f118554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final KidDailyRoutineWorker.a f118555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final KidImageDetectModelDownloadWorker.b f118556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final AirDroidStartAllServicesWorker.b f118557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private final CheckForwardServiceWorker.b f118558f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private final ResignPushForwardUrlWorker.a f118559g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    private final PushConfigUpdateWorker.a f118560h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @l
    private final GetLoginTokenWorker.a f118561i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @l
    private final KidSosHighPolicyWorker.a f118562j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @l
    private final UploadLogAttachmentsWorker.b f118563k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @l
    private final DrivingTripUploadWorker.b f118564l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @l
    private final Logger f118565m;

    @wb.a
    public a(@l KidSelfRoutineWorker.a kidSelfRoutineWorker, @l KidUpdateDeviceInfoRoutineWorker.a kidUpdateDeviceInfoRoutineWorker, @l KidDailyRoutineWorker.a kidDailyRoutineWorker, @l KidImageDetectModelDownloadWorker.b kidImageDetectModelDownloadWorker, @l AirDroidStartAllServicesWorker.b airDroidStartAllServicesWorker, @l CheckForwardServiceWorker.b checkForwardServiceWorker, @l ResignPushForwardUrlWorker.a resignPushForwardUrlWorker, @l PushConfigUpdateWorker.a pushConfigUpdateWorker, @l GetLoginTokenWorker.a getLoginTokenWorker, @l KidSosHighPolicyWorker.a kidSosHighPolicyWorker, @l UploadLogAttachmentsWorker.b uploadLogAttachmentsWorker, @l DrivingTripUploadWorker.b drivingTripUploadWorker) {
        Intrinsics.p(kidSelfRoutineWorker, "kidSelfRoutineWorker");
        Intrinsics.p(kidUpdateDeviceInfoRoutineWorker, "kidUpdateDeviceInfoRoutineWorker");
        Intrinsics.p(kidDailyRoutineWorker, "kidDailyRoutineWorker");
        Intrinsics.p(kidImageDetectModelDownloadWorker, "kidImageDetectModelDownloadWorker");
        Intrinsics.p(airDroidStartAllServicesWorker, "airDroidStartAllServicesWorker");
        Intrinsics.p(checkForwardServiceWorker, "checkForwardServiceWorker");
        Intrinsics.p(resignPushForwardUrlWorker, "resignPushForwardUrlWorker");
        Intrinsics.p(pushConfigUpdateWorker, "pushConfigUpdateWorker");
        Intrinsics.p(getLoginTokenWorker, "getLoginTokenWorker");
        Intrinsics.p(kidSosHighPolicyWorker, "kidSosHighPolicyWorker");
        Intrinsics.p(uploadLogAttachmentsWorker, "uploadLogAttachmentsWorker");
        Intrinsics.p(drivingTripUploadWorker, "drivingTripUploadWorker");
        this.f118553a = kidSelfRoutineWorker;
        this.f118554b = kidUpdateDeviceInfoRoutineWorker;
        this.f118555c = kidDailyRoutineWorker;
        this.f118556d = kidImageDetectModelDownloadWorker;
        this.f118557e = airDroidStartAllServicesWorker;
        this.f118558f = checkForwardServiceWorker;
        this.f118559g = resignPushForwardUrlWorker;
        this.f118560h = pushConfigUpdateWorker;
        this.f118561i = getLoginTokenWorker;
        this.f118562j = kidSosHighPolicyWorker;
        this.f118563k = uploadLogAttachmentsWorker;
        this.f118564l = drivingTripUploadWorker;
        this.f118565m = e.c.f("WorkerManagerFactory");
    }

    @Override // androidx.work.e1
    @m
    public c0 a(@l Context appContext, @l String workerClassName, @l WorkerParameters workerParameters) {
        Intrinsics.p(appContext, "appContext");
        Intrinsics.p(workerClassName, "workerClassName");
        Intrinsics.p(workerParameters, "workerParameters");
        if (workerClassName.equals(KidSelfRoutineWorker.class.getName())) {
            return this.f118553a.a(appContext, workerParameters);
        }
        if (workerClassName.equals(KidUpdateDeviceInfoRoutineWorker.class.getName())) {
            return this.f118554b.a(appContext, workerParameters);
        }
        if (workerClassName.equals(KidDailyRoutineWorker.class.getName())) {
            return this.f118555c.a(appContext, workerParameters);
        }
        if (workerClassName.equals(KidImageDetectModelDownloadWorker.class.getName())) {
            return this.f118556d.a(appContext, workerParameters);
        }
        if (workerClassName.equals(AirDroidStartAllServicesWorker.class.getName())) {
            return this.f118557e.a(appContext, workerParameters);
        }
        if (workerClassName.equals(CheckForwardServiceWorker.class.getName())) {
            return this.f118558f.a(appContext, workerParameters);
        }
        if (workerClassName.equals(ResignPushForwardUrlWorker.class.getName())) {
            return this.f118559g.a(appContext, workerParameters);
        }
        if (workerClassName.equals(PushConfigUpdateWorker.class.getName())) {
            return this.f118560h.a(appContext, workerParameters);
        }
        if (workerClassName.equals(GetLoginTokenWorker.class.getName())) {
            return this.f118561i.a(appContext, workerParameters);
        }
        if (workerClassName.equals(KidSosHighPolicyWorker.class.getName())) {
            return this.f118562j.a(appContext, workerParameters);
        }
        if (workerClassName.equals(UploadLogAttachmentsWorker.class.getName())) {
            return this.f118563k.a(appContext, workerParameters);
        }
        if (workerClassName.equals(DrivingTripUploadWorker.class.getName())) {
            return this.f118564l.a(appContext, workerParameters);
        }
        this.f118565m.warn("createWorker(), Not found worker class: ".concat(workerClassName));
        return null;
    }
}