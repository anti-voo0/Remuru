.class public final Lsa/b;
.super Ljava/lang/Object;
.source "WorkerManagerFactory_Factory.java"

# interfaces
.implements Ldagger/internal/h;


# annotations
.annotation build Ldagger/internal/e;
.end annotation

.annotation build Ldagger/internal/w;
.end annotation

.annotation build Ldagger/internal/x;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ldagger/internal/h<",
        "Lsa/a;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/KidSelfRoutineWorker$a;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/KidUpdateDeviceInfoRoutineWorker$a;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/KidDailyRoutineWorker$a;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/KidImageDetectModelDownloadWorker$b;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/AirDroidStartAllServicesWorker$b;",
            ">;"
        }
    .end annotation
.end field

.field private final f:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/CheckForwardServiceWorker$b;",
            ">;"
        }
    .end annotation
.end field

.field private final g:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/ResignPushForwardUrlWorker$a;",
            ">;"
        }
    .end annotation
.end field

.field private final h:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/PushConfigUpdateWorker$a;",
            ">;"
        }
    .end annotation
.end field

.field private final i:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/GetLoginTokenWorker$a;",
            ">;"
        }
    .end annotation
.end field

.field private final j:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/KidSosHighPolicyWorker$a;",
            ">;"
        }
    .end annotation
.end field

.field private final k:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/workmanager/UploadLogAttachmentsWorker$b;",
            ">;"
        }
    .end annotation
.end field

.field private final l:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/DrivingTripUploadWorker$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "kidSelfRoutineWorkerProvider",
            "kidUpdateDeviceInfoRoutineWorkerProvider",
            "kidDailyRoutineWorkerProvider",
            "kidImageDetectModelDownloadWorkerProvider",
            "airDroidStartAllServicesWorkerProvider",
            "checkForwardServiceWorkerProvider",
            "resignPushForwardUrlWorkerProvider",
            "pushConfigUpdateWorkerProvider",
            "getLoginTokenWorkerProvider",
            "kidSosHighPolicyWorkerProvider",
            "uploadLogAttachmentsWorkerProvider",
            "drivingTripUploadWorkerProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/KidSelfRoutineWorker$a;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/KidUpdateDeviceInfoRoutineWorker$a;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/KidDailyRoutineWorker$a;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/KidImageDetectModelDownloadWorker$b;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/AirDroidStartAllServicesWorker$b;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/CheckForwardServiceWorker$b;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/ResignPushForwardUrlWorker$a;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/PushConfigUpdateWorker$a;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/GetLoginTokenWorker$a;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/KidSosHighPolicyWorker$a;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/workmanager/UploadLogAttachmentsWorker$b;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/DrivingTripUploadWorker$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lsa/b;->a:Ldagger/internal/t;

    .line 6
    iput-object p2, p0, Lsa/b;->b:Ldagger/internal/t;

    .line 8
    iput-object p3, p0, Lsa/b;->c:Ldagger/internal/t;

    .line 10
    iput-object p4, p0, Lsa/b;->d:Ldagger/internal/t;

    .line 12
    iput-object p5, p0, Lsa/b;->e:Ldagger/internal/t;

    .line 14
    iput-object p6, p0, Lsa/b;->f:Ldagger/internal/t;

    .line 16
    iput-object p7, p0, Lsa/b;->g:Ldagger/internal/t;

    .line 18
    iput-object p8, p0, Lsa/b;->h:Ldagger/internal/t;

    .line 20
    iput-object p9, p0, Lsa/b;->i:Ldagger/internal/t;

    .line 22
    iput-object p10, p0, Lsa/b;->j:Ldagger/internal/t;

    .line 24
    iput-object p11, p0, Lsa/b;->k:Ldagger/internal/t;

    .line 26
    iput-object p12, p0, Lsa/b;->l:Ldagger/internal/t;

    .line 28
    return-void
.end method

.method public static a(Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;)Lsa/b;
    .locals 13
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "kidSelfRoutineWorkerProvider",
            "kidUpdateDeviceInfoRoutineWorkerProvider",
            "kidDailyRoutineWorkerProvider",
            "kidImageDetectModelDownloadWorkerProvider",
            "airDroidStartAllServicesWorkerProvider",
            "checkForwardServiceWorkerProvider",
            "resignPushForwardUrlWorkerProvider",
            "pushConfigUpdateWorkerProvider",
            "getLoginTokenWorkerProvider",
            "kidSosHighPolicyWorkerProvider",
            "uploadLogAttachmentsWorkerProvider",
            "drivingTripUploadWorkerProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/KidSelfRoutineWorker$a;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/KidUpdateDeviceInfoRoutineWorker$a;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/KidDailyRoutineWorker$a;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/KidImageDetectModelDownloadWorker$b;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/AirDroidStartAllServicesWorker$b;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/CheckForwardServiceWorker$b;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/ResignPushForwardUrlWorker$a;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/PushConfigUpdateWorker$a;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/GetLoginTokenWorker$a;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/KidSosHighPolicyWorker$a;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/workmanager/UploadLogAttachmentsWorker$b;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/workmanager/DrivingTripUploadWorker$b;",
            ">;)",
            "Lsa/b;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lsa/b;

    .line 3
    move-object v1, p0

    .line 4
    move-object v2, p1

    .line 5
    move-object v3, p2

    .line 6
    move-object/from16 v4, p3

    .line 8
    move-object/from16 v5, p4

    .line 10
    move-object/from16 v6, p5

    .line 12
    move-object/from16 v7, p6

    .line 14
    move-object/from16 v8, p7

    .line 16
    move-object/from16 v9, p8

    .line 18
    move-object/from16 v10, p9

    .line 20
    move-object/from16 v11, p10

    .line 22
    move-object/from16 v12, p11

    .line 24
    invoke-direct/range {v0 .. v12}, Lsa/b;-><init>(Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;)V

    .line 27
    return-object v0
.end method

.method public static c(Lcom/sand/airdroidkids/workmanager/KidSelfRoutineWorker$a;Lcom/sand/airdroidkids/workmanager/KidUpdateDeviceInfoRoutineWorker$a;Lcom/sand/airdroidkids/workmanager/KidDailyRoutineWorker$a;Lcom/sand/airdroidkids/workmanager/KidImageDetectModelDownloadWorker$b;Lcom/sand/airdroidkids/workmanager/AirDroidStartAllServicesWorker$b;Lcom/sand/airdroidkids/workmanager/CheckForwardServiceWorker$b;Lcom/sand/airdroidkids/workmanager/ResignPushForwardUrlWorker$a;Lcom/sand/airdroidkids/workmanager/PushConfigUpdateWorker$a;Lcom/sand/airdroidkids/workmanager/GetLoginTokenWorker$a;Lcom/sand/airdroidkids/workmanager/KidSosHighPolicyWorker$a;Lcom/sand/airdroidkid/common/workmanager/UploadLogAttachmentsWorker$b;Lcom/sand/airdroidkids/workmanager/DrivingTripUploadWorker$b;)Lsa/a;
    .locals 13
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "kidSelfRoutineWorker",
            "kidUpdateDeviceInfoRoutineWorker",
            "kidDailyRoutineWorker",
            "kidImageDetectModelDownloadWorker",
            "airDroidStartAllServicesWorker",
            "checkForwardServiceWorker",
            "resignPushForwardUrlWorker",
            "pushConfigUpdateWorker",
            "getLoginTokenWorker",
            "kidSosHighPolicyWorker",
            "uploadLogAttachmentsWorker",
            "drivingTripUploadWorker"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lsa/a;

    .line 3
    move-object v1, p0

    .line 4
    move-object v2, p1

    .line 5
    move-object v3, p2

    .line 6
    move-object/from16 v4, p3

    .line 8
    move-object/from16 v5, p4

    .line 10
    move-object/from16 v6, p5

    .line 12
    move-object/from16 v7, p6

    .line 14
    move-object/from16 v8, p7

    .line 16
    move-object/from16 v9, p8

    .line 18
    move-object/from16 v10, p9

    .line 20
    move-object/from16 v11, p10

    .line 22
    move-object/from16 v12, p11

    .line 24
    invoke-direct/range {v0 .. v12}, Lsa/a;-><init>(Lcom/sand/airdroidkids/workmanager/KidSelfRoutineWorker$a;Lcom/sand/airdroidkids/workmanager/KidUpdateDeviceInfoRoutineWorker$a;Lcom/sand/airdroidkids/workmanager/KidDailyRoutineWorker$a;Lcom/sand/airdroidkids/workmanager/KidImageDetectModelDownloadWorker$b;Lcom/sand/airdroidkids/workmanager/AirDroidStartAllServicesWorker$b;Lcom/sand/airdroidkids/workmanager/CheckForwardServiceWorker$b;Lcom/sand/airdroidkids/workmanager/ResignPushForwardUrlWorker$a;Lcom/sand/airdroidkids/workmanager/PushConfigUpdateWorker$a;Lcom/sand/airdroidkids/workmanager/GetLoginTokenWorker$a;Lcom/sand/airdroidkids/workmanager/KidSosHighPolicyWorker$a;Lcom/sand/airdroidkid/common/workmanager/UploadLogAttachmentsWorker$b;Lcom/sand/airdroidkids/workmanager/DrivingTripUploadWorker$b;)V

    .line 27
    return-object v0
.end method


# virtual methods
.method public b()Lsa/a;
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Lsa/b;->a:Ldagger/internal/t;

    .line 3
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    move-object v2, v0

    .line 8
    check-cast v2, Lcom/sand/airdroidkids/workmanager/KidSelfRoutineWorker$a;

    .line 10
    iget-object v0, p0, Lsa/b;->b:Ldagger/internal/t;

    .line 12
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    move-object v3, v0

    .line 17
    check-cast v3, Lcom/sand/airdroidkids/workmanager/KidUpdateDeviceInfoRoutineWorker$a;

    .line 19
    iget-object v0, p0, Lsa/b;->c:Ldagger/internal/t;

    .line 21
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    move-object v4, v0

    .line 26
    check-cast v4, Lcom/sand/airdroidkids/workmanager/KidDailyRoutineWorker$a;

    .line 28
    iget-object v0, p0, Lsa/b;->d:Ldagger/internal/t;

    .line 30
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 33
    move-result-object v0

    .line 34
    move-object v5, v0

    .line 35
    check-cast v5, Lcom/sand/airdroidkids/workmanager/KidImageDetectModelDownloadWorker$b;

    .line 37
    iget-object v0, p0, Lsa/b;->e:Ldagger/internal/t;

    .line 39
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 42
    move-result-object v0

    .line 43
    move-object v6, v0

    .line 44
    check-cast v6, Lcom/sand/airdroidkids/workmanager/AirDroidStartAllServicesWorker$b;

    .line 46
    iget-object v0, p0, Lsa/b;->f:Ldagger/internal/t;

    .line 48
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 51
    move-result-object v0

    .line 52
    move-object v7, v0

    .line 53
    check-cast v7, Lcom/sand/airdroidkids/workmanager/CheckForwardServiceWorker$b;

    .line 55
    iget-object v0, p0, Lsa/b;->g:Ldagger/internal/t;

    .line 57
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 60
    move-result-object v0

    .line 61
    move-object v8, v0

    .line 62
    check-cast v8, Lcom/sand/airdroidkids/workmanager/ResignPushForwardUrlWorker$a;

    .line 64
    iget-object v0, p0, Lsa/b;->h:Ldagger/internal/t;

    .line 66
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 69
    move-result-object v0

    .line 70
    move-object v9, v0

    .line 71
    check-cast v9, Lcom/sand/airdroidkids/workmanager/PushConfigUpdateWorker$a;

    .line 73
    iget-object v0, p0, Lsa/b;->i:Ldagger/internal/t;

    .line 75
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 78
    move-result-object v0

    .line 79
    move-object v10, v0

    .line 80
    check-cast v10, Lcom/sand/airdroidkids/workmanager/GetLoginTokenWorker$a;

    .line 82
    iget-object v0, p0, Lsa/b;->j:Ldagger/internal/t;

    .line 84
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 87
    move-result-object v0

    .line 88
    move-object v11, v0

    .line 89
    check-cast v11, Lcom/sand/airdroidkids/workmanager/KidSosHighPolicyWorker$a;

    .line 91
    iget-object v0, p0, Lsa/b;->k:Ldagger/internal/t;

    .line 93
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 96
    move-result-object v0

    .line 97
    move-object v12, v0

    .line 98
    check-cast v12, Lcom/sand/airdroidkid/common/workmanager/UploadLogAttachmentsWorker$b;

    .line 100
    iget-object v0, p0, Lsa/b;->l:Ldagger/internal/t;

    .line 102
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 105
    move-result-object v0

    .line 106
    move-object v13, v0

    .line 107
    check-cast v13, Lcom/sand/airdroidkids/workmanager/DrivingTripUploadWorker$b;

    .line 109
    new-instance v1, Lsa/a;

    .line 111
    invoke-direct/range {v1 .. v13}, Lsa/a;-><init>(Lcom/sand/airdroidkids/workmanager/KidSelfRoutineWorker$a;Lcom/sand/airdroidkids/workmanager/KidUpdateDeviceInfoRoutineWorker$a;Lcom/sand/airdroidkids/workmanager/KidDailyRoutineWorker$a;Lcom/sand/airdroidkids/workmanager/KidImageDetectModelDownloadWorker$b;Lcom/sand/airdroidkids/workmanager/AirDroidStartAllServicesWorker$b;Lcom/sand/airdroidkids/workmanager/CheckForwardServiceWorker$b;Lcom/sand/airdroidkids/workmanager/ResignPushForwardUrlWorker$a;Lcom/sand/airdroidkids/workmanager/PushConfigUpdateWorker$a;Lcom/sand/airdroidkids/workmanager/GetLoginTokenWorker$a;Lcom/sand/airdroidkids/workmanager/KidSosHighPolicyWorker$a;Lcom/sand/airdroidkid/common/workmanager/UploadLogAttachmentsWorker$b;Lcom/sand/airdroidkids/workmanager/DrivingTripUploadWorker$b;)V

    .line 114
    return-object v1
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lsa/b;->b()Lsa/a;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
