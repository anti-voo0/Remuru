.class public final Landroidx/camera/lifecycle/j;
.super Ljava/lang/Object;
.source "ProcessCameraProvider.kt"

# interfaces
.implements Landroidx/camera/lifecycle/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/camera/lifecycle/j$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nProcessCameraProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProcessCameraProvider.kt\nandroidx/camera/lifecycle/ProcessCameraProvider\n+ 2 Trace.kt\nandroidx/tracing/TraceKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,995:1\n27#2,5:996\n27#2,3:1001\n31#2:1006\n27#2,3:1007\n31#2:1016\n27#2,3:1017\n31#2:1022\n27#2,5:1023\n27#2,5:1028\n27#2,5:1033\n27#2,5:1038\n27#2,5:1043\n27#2,5:1048\n27#2,5:1053\n37#3,2:1004\n37#3,2:1010\n37#3,2:1012\n37#3,2:1014\n1855#4,2:1020\n*S KotlinDebug\n*F\n+ 1 ProcessCameraProvider.kt\nandroidx/camera/lifecycle/ProcessCameraProvider\n*L\n204#1:996,5\n244#1:1001,3\n244#1:1006\n327#1:1007,3\n327#1:1016\n557#1:1017,3\n557#1:1022\n665#1:1023,5\n679#1:1028,5\n687#1:1033,5\n711#1:1038,5\n736#1:1043,5\n761#1:1048,5\n830#1:1053,5\n261#1:1004,2\n388#1:1010,2\n453#1:1012,2\n467#1:1014,2\n589#1:1020,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ca\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0011\u0018\u0000 r2\u00020\u0001:\u0001@B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\t\u0010\u0008J\u001d\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0015\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020!0\u000cH\u0007\u00a2\u0006\u0004\u0008\"\u0010#J7\u0010)\u001a\u00020(2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0016\u001a\u00020\u00152\u0016\u0010\'\u001a\u000c\u0012\u0008\u0008\u0001\u0012\u0004\u0018\u00010\u00040&\"\u0004\u0018\u00010\u0004H\u0007\u00a2\u0006\u0004\u0008)\u0010*J\'\u0010-\u001a\u00020(2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010,\u001a\u00020+H\u0007\u00a2\u0006\u0004\u0008-\u0010.J\u001f\u00103\u001a\u0002022\u000e\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000/H\u0007\u00a2\u0006\u0004\u00083\u00104Jk\u0010>\u001a\u00020(2\u0006\u0010%\u001a\u00020$2\u0006\u00105\u001a\u00020\u00152\u0008\u00106\u001a\u0004\u0018\u00010\u00152\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0008\u0010;\u001a\u0004\u0018\u00010:2\u000e\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<0/2\u0016\u0010\'\u001a\u000c\u0012\u0008\u0008\u0001\u0012\u0004\u0018\u00010\u00040&\"\u0004\u0018\u00010\u0004H\u0001\u00a2\u0006\u0004\u0008>\u0010?J\u0017\u0010@\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008@\u0010\u0008J\'\u0010A\u001a\u00020\u00122\u0016\u0010\'\u001a\u000c\u0012\u0008\u0008\u0001\u0012\u0004\u0018\u00010\u00040&\"\u0004\u0018\u00010\u0004H\u0017\u00a2\u0006\u0004\u0008A\u0010BJ\u000f\u0010C\u001a\u00020\u0012H\u0017\u00a2\u0006\u0004\u0008C\u0010\u0003J\u0017\u0010D\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008D\u0010EJ\u0015\u0010F\u001a\u0008\u0012\u0004\u0012\u00020\u00170/H\u0016\u00a2\u0006\u0004\u0008F\u0010GJ\u0017\u0010H\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0017\u00a2\u0006\u0004\u0008H\u0010IR\u0014\u0010L\u001a\u00020J8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008A\u0010NR\u001e\u0010Q\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c8\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008C\u0010PR$\u0010S\u001a\u0010\u0012\u000c\u0012\n R*\u0004\u0018\u00010!0!0\u000c8\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008D\u0010PR\u0014\u0010V\u001a\u00020T8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008H\u0010UR\u0018\u0010X\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008F\u0010WR\u0018\u0010[\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Y\u0010ZR \u0010a\u001a\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020^0\\8\u0002X\u0083\u0004\u00a2\u0006\u0006\n\u0004\u0008_\u0010`R$\u0010c\u001a\u00020b2\u0006\u0010c\u001a\u00020b8B@BX\u0082\u000e\u00a2\u0006\u000c\u001a\u0004\u0008d\u0010e\"\u0004\u0008f\u0010gR0\u0010l\u001a\u0008\u0012\u0004\u0012\u00020\u00170/2\u000c\u0010h\u001a\u0008\u0012\u0004\u0012\u00020\u00170/8B@BX\u0082\u000e\u00a2\u0006\u000c\u001a\u0004\u0008i\u0010G\"\u0004\u0008j\u0010kR\u001d\u0010n\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00170/0/8G\u00a2\u0006\u0006\u001a\u0004\u0008m\u0010GR\u0011\u0010q\u001a\u00020\u00068G\u00a2\u0006\u0006\u001a\u0004\u0008o\u0010p\u00a8\u0006s"
    }
    d2 = {
        "Landroidx/camera/lifecycle/j;",
        "Landroidx/camera/lifecycle/d;",
        "<init>",
        "()V",
        "Landroidx/camera/core/t3;",
        "useCase",
        "",
        "S",
        "(Landroidx/camera/core/t3;)Z",
        "R",
        "Landroid/content/Context;",
        "context",
        "Lcom/google/common/util/concurrent/t1;",
        "Landroidx/camera/core/e0;",
        "N",
        "(Landroid/content/Context;)Lcom/google/common/util/concurrent/t1;",
        "Landroidx/camera/core/f0;",
        "cameraXConfig",
        "",
        "H",
        "(Landroidx/camera/core/f0;)V",
        "Landroidx/camera/core/x;",
        "cameraSelector",
        "Landroidx/camera/core/v;",
        "cameraInfo",
        "Landroidx/camera/core/impl/x;",
        "K",
        "(Landroidx/camera/core/x;Landroidx/camera/core/v;)Landroidx/camera/core/impl/x;",
        "cameraX",
        "V",
        "(Landroidx/camera/core/e0;)V",
        "W",
        "(Landroid/content/Context;)V",
        "Ljava/lang/Void;",
        "X",
        "()Lcom/google/common/util/concurrent/t1;",
        "Landroidx/lifecycle/o0;",
        "lifecycleOwner",
        "",
        "useCases",
        "Landroidx/camera/core/p;",
        "D",
        "(Landroidx/lifecycle/o0;Landroidx/camera/core/x;[Landroidx/camera/core/t3;)Landroidx/camera/core/p;",
        "Landroidx/camera/core/u3;",
        "useCaseGroup",
        "C",
        "(Landroidx/lifecycle/o0;Landroidx/camera/core/x;Landroidx/camera/core/u3;)Landroidx/camera/core/p;",
        "",
        "Landroidx/camera/core/i0$a;",
        "singleCameraConfigs",
        "Landroidx/camera/core/i0;",
        "E",
        "(Ljava/util/List;)Landroidx/camera/core/i0;",
        "primaryCameraSelector",
        "secondaryCameraSelector",
        "Landroidx/camera/core/i2;",
        "primaryLayoutSettings",
        "secondaryLayoutSettings",
        "Landroidx/camera/core/v3;",
        "viewPort",
        "Landroidx/camera/core/r;",
        "effects",
        "F",
        "(Landroidx/lifecycle/o0;Landroidx/camera/core/x;Landroidx/camera/core/x;Landroidx/camera/core/i2;Landroidx/camera/core/i2;Landroidx/camera/core/v3;Ljava/util/List;[Landroidx/camera/core/t3;)Landroidx/camera/core/p;",
        "a",
        "b",
        "([Landroidx/camera/core/t3;)V",
        "c",
        "d",
        "(Landroidx/camera/core/x;)Z",
        "f",
        "()Ljava/util/List;",
        "e",
        "(Landroidx/camera/core/x;)Landroidx/camera/core/v;",
        "",
        "Ljava/lang/Object;",
        "mLock",
        "Landroidx/camera/core/f0$b;",
        "Landroidx/camera/core/f0$b;",
        "mCameraXConfigProvider",
        "Lcom/google/common/util/concurrent/t1;",
        "mCameraXInitializeFuture",
        "kotlin.jvm.PlatformType",
        "mCameraXShutdownFuture",
        "Landroidx/camera/lifecycle/e;",
        "Landroidx/camera/lifecycle/e;",
        "mLifecycleCameraRepository",
        "Landroidx/camera/core/e0;",
        "mCameraX",
        "g",
        "Landroid/content/Context;",
        "mContext",
        "",
        "Landroidx/camera/core/internal/CameraUseCaseAdapter$a;",
        "Landroidx/camera/core/impl/x2;",
        "h",
        "Ljava/util/Map;",
        "mCameraInfoMap",
        "",
        "cameraOperatingMode",
        "L",
        "()I",
        "U",
        "(I)V",
        "cameraInfos",
        "I",
        "T",
        "(Ljava/util/List;)V",
        "activeConcurrentCameraInfos",
        "J",
        "availableConcurrentCameraInfos",
        "Q",
        "()Z",
        "isConcurrentCameraModeOn",
        "i",
        "camera-lifecycle_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nProcessCameraProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProcessCameraProvider.kt\nandroidx/camera/lifecycle/ProcessCameraProvider\n+ 2 Trace.kt\nandroidx/tracing/TraceKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,995:1\n27#2,5:996\n27#2,3:1001\n31#2:1006\n27#2,3:1007\n31#2:1016\n27#2,3:1017\n31#2:1022\n27#2,5:1023\n27#2,5:1028\n27#2,5:1033\n27#2,5:1038\n27#2,5:1043\n27#2,5:1048\n27#2,5:1053\n37#3,2:1004\n37#3,2:1010\n37#3,2:1012\n37#3,2:1014\n1855#4,2:1020\n*S KotlinDebug\n*F\n+ 1 ProcessCameraProvider.kt\nandroidx/camera/lifecycle/ProcessCameraProvider\n*L\n204#1:996,5\n244#1:1001,3\n244#1:1006\n327#1:1007,3\n327#1:1016\n557#1:1017,3\n557#1:1022\n665#1:1023,5\n679#1:1028,5\n687#1:1033,5\n711#1:1038,5\n736#1:1043,5\n761#1:1048,5\n830#1:1053,5\n261#1:1004,2\n388#1:1010,2\n453#1:1012,2\n467#1:1014,2\n589#1:1020,2\n*E\n"
    }
.end annotation


# static fields
.field public static final i:Landroidx/camera/lifecycle/j$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final j:Landroidx/camera/lifecycle/j;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/camera/core/f0$b;
    .annotation build Landroidx/annotation/b0;
        value = "mLock"
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Lcom/google/common/util/concurrent/t1;
    .annotation build Landroidx/annotation/b0;
        value = "mLock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/util/concurrent/t1<",
            "Landroidx/camera/core/e0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:Lcom/google/common/util/concurrent/t1;
    .annotation build Landroidx/annotation/b0;
        value = "mLock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/util/concurrent/t1<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/camera/lifecycle/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:Landroidx/camera/core/e0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private g:Landroid/content/Context;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final h:Ljava/util/Map;
    .annotation build Landroidx/annotation/b0;
        value = "mLock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/camera/core/internal/CameraUseCaseAdapter$a;",
            "Landroidx/camera/core/impl/x2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/lifecycle/j$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/camera/lifecycle/j;->i:Landroidx/camera/lifecycle/j$a;

    .line 8
    new-instance v0, Landroidx/camera/lifecycle/j;

    .line 10
    invoke-direct {v0}, Landroidx/camera/lifecycle/j;-><init>()V

    .line 13
    sput-object v0, Landroidx/camera/lifecycle/j;->j:Landroidx/camera/lifecycle/j;

    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/camera/lifecycle/j;->a:Ljava/lang/Object;

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {v0}, Landroidx/camera/core/impl/utils/futures/n;->p(Ljava/lang/Object;)Lcom/google/common/util/concurrent/t1;

    .line 15
    move-result-object v0

    .line 16
    const-string v1, "immediateFuture<Void>(null)"

    .line 18
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    iput-object v0, p0, Landroidx/camera/lifecycle/j;->d:Lcom/google/common/util/concurrent/t1;

    .line 23
    new-instance v0, Landroidx/camera/lifecycle/e;

    .line 25
    invoke-direct {v0}, Landroidx/camera/lifecycle/e;-><init>()V

    .line 28
    iput-object v0, p0, Landroidx/camera/lifecycle/j;->e:Landroidx/camera/lifecycle/e;

    .line 30
    new-instance v0, Ljava/util/HashMap;

    .line 32
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 35
    iput-object v0, p0, Landroidx/camera/lifecycle/j;->h:Ljava/util/Map;

    .line 37
    return-void
.end method

.method public static final A(Landroidx/camera/lifecycle/j;Landroid/content/Context;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/camera/lifecycle/j;->g:Landroid/content/Context;

    .line 3
    return-void
.end method

.method public static final synthetic B(Landroidx/camera/lifecycle/j;Landroidx/camera/core/f0$b;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/camera/lifecycle/j;->b:Landroidx/camera/core/f0$b;

    .line 3
    return-void
.end method

.method public static final G(Landroidx/camera/core/f0;)V
    .locals 1
    .param p0    # Landroidx/camera/core/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/camera/lifecycle/b;
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/camera/lifecycle/j;->i:Landroidx/camera/lifecycle/j$a;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/camera/lifecycle/j$a;->b(Landroidx/camera/core/f0;)V

    .line 6
    return-void
.end method

.method private final H(Landroidx/camera/core/f0;)V
    .locals 3

    .prologue
    .line 1
    const-string v0, "CX:configureInstanceInternal"

    .line 3
    invoke-static {v0}, Landroidx/tracing/b;->c(Ljava/lang/String;)V

    .line 6
    :try_start_0
    iget-object v0, p0, Landroidx/camera/lifecycle/j;->a:Ljava/lang/Object;

    .line 8
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    :try_start_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    iget-object v1, p0, Landroidx/camera/lifecycle/j;->b:Landroidx/camera/core/f0$b;

    .line 14
    if-nez v1, :cond_0

    .line 16
    const/4 v1, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    :goto_0
    const-string v2, "CameraX has already been configured. To use a different configuration, shutdown() must be called."

    .line 21
    invoke-static {v1, v2}, Landroidx/core/util/t;->o(ZLjava/lang/String;)V

    .line 24
    new-instance v1, Landroidx/camera/lifecycle/j$b;

    .line 26
    invoke-direct {v1, p1}, Landroidx/camera/lifecycle/j$b;-><init>(Landroidx/camera/core/f0;)V

    .line 29
    iput-object v1, p0, Landroidx/camera/lifecycle/j;->b:Landroidx/camera/core/f0$b;

    .line 31
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 33
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 34
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 37
    return-void

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    goto :goto_1

    .line 40
    :catchall_1
    move-exception p1

    .line 41
    :try_start_3
    monitor-exit v0

    .line 42
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 43
    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 46
    throw p1
.end method

.method private final I()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/camera/core/v;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/lifecycle/j;->f:Landroidx/camera/core/e0;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    return-object v0

    .line 11
    :cond_0
    invoke-virtual {v0}, Landroidx/camera/core/e0;->h()Landroidx/camera/core/impl/c0;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Landroidx/camera/core/impl/c0;->d()Lo/a;

    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Lo/a;->g()Ljava/util/List;

    .line 22
    move-result-object v0

    .line 23
    const-string v1, "mCameraX!!.cameraFactory\u2026tiveConcurrentCameraInfos"

    .line 25
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    return-object v0
.end method

.method private final K(Landroidx/camera/core/x;Landroidx/camera/core/v;)Landroidx/camera/core/impl/x;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/camera/core/x;->c()Ljava/util/LinkedHashSet;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 8
    move-result-object p1

    .line 9
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    move-result p2

    .line 13
    if-eqz p2, :cond_1

    .line 15
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    move-result-object p2

    .line 19
    const-string v0, "cameraSelector.cameraFilterSet"

    .line 21
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    check-cast p2, Landroidx/camera/core/u;

    .line 26
    invoke-interface {p2}, Landroidx/camera/core/u;->a()Landroidx/camera/core/impl/o1;

    .line 29
    move-result-object v0

    .line 30
    sget-object v1, Landroidx/camera/core/u;->a:Landroidx/camera/core/impl/o1;

    .line 32
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_0

    .line 38
    invoke-interface {p2}, Landroidx/camera/core/u;->a()Landroidx/camera/core/impl/o1;

    .line 41
    move-result-object p2

    .line 42
    invoke-static {p2}, Landroidx/camera/core/impl/l1;->c(Ljava/lang/Object;)Landroidx/camera/core/impl/z;

    .line 45
    move-result-object p2

    .line 46
    iget-object v0, p0, Landroidx/camera/lifecycle/j;->g:Landroid/content/Context;

    .line 48
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 51
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    invoke-static {}, Landroidx/camera/core/impl/a0;->a()Landroidx/camera/core/impl/x;

    .line 58
    move-result-object p1

    .line 59
    return-object p1
.end method

.method private final L()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/lifecycle/j;->f:Landroidx/camera/core/e0;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-virtual {v0}, Landroidx/camera/core/e0;->h()Landroidx/camera/core/impl/c0;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Landroidx/camera/core/impl/c0;->d()Lo/a;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lo/a;->e()I

    .line 18
    move-result v0

    .line 19
    return v0
.end method

.method public static final M(Landroid/content/Context;)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lcom/google/common/util/concurrent/t1<",
            "Landroidx/camera/lifecycle/j;",
            ">;"
        }
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/camera/lifecycle/j;->i:Landroidx/camera/lifecycle/j$a;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/camera/lifecycle/j$a;->c(Landroid/content/Context;)Lcom/google/common/util/concurrent/t1;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private final N(Landroid/content/Context;)Lcom/google/common/util/concurrent/t1;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lcom/google/common/util/concurrent/t1<",
            "Landroidx/camera/core/e0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/lifecycle/j;->a:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/camera/lifecycle/j;->c:Lcom/google/common/util/concurrent/t1;

    .line 6
    if-eqz v1, :cond_0

    .line 8
    const-string p1, "null cannot be cast to non-null type com.google.common.util.concurrent.ListenableFuture<androidx.camera.core.CameraX>"

    .line 10
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    monitor-exit v0

    .line 14
    return-object v1

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    :try_start_1
    new-instance v1, Landroidx/camera/core/e0;

    .line 19
    iget-object v2, p0, Landroidx/camera/lifecycle/j;->b:Landroidx/camera/core/f0$b;

    .line 21
    invoke-direct {v1, p1, v2}, Landroidx/camera/core/e0;-><init>(Landroid/content/Context;Landroidx/camera/core/f0$b;)V

    .line 24
    new-instance p1, Landroidx/camera/lifecycle/f;

    .line 26
    invoke-direct {p1, p0, v1}, Landroidx/camera/lifecycle/f;-><init>(Landroidx/camera/lifecycle/j;Landroidx/camera/core/e0;)V

    .line 29
    invoke-static {p1}, Landroidx/concurrent/futures/d;->a(Landroidx/concurrent/futures/d$c;)Lcom/google/common/util/concurrent/t1;

    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Landroidx/camera/lifecycle/j;->c:Lcom/google/common/util/concurrent/t1;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    monitor-exit v0

    .line 36
    return-object p1

    .line 37
    :goto_0
    monitor-exit v0

    .line 38
    throw p1
.end method

.method private static final O(Landroidx/camera/lifecycle/j;Landroidx/camera/core/e0;Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    const-string v0, "this$0"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "$cameraX"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "completer"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    iget-object v0, p0, Landroidx/camera/lifecycle/j;->a:Ljava/lang/Object;

    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget-object p0, p0, Landroidx/camera/lifecycle/j;->d:Lcom/google/common/util/concurrent/t1;

    .line 21
    invoke-static {p0}, Landroidx/camera/core/impl/utils/futures/d;->b(Lcom/google/common/util/concurrent/t1;)Landroidx/camera/core/impl/utils/futures/d;

    .line 24
    move-result-object p0

    .line 25
    new-instance v1, Landroidx/camera/lifecycle/j$d;

    .line 27
    invoke-direct {v1, p1}, Landroidx/camera/lifecycle/j$d;-><init>(Landroidx/camera/core/e0;)V

    .line 30
    new-instance v2, Landroidx/camera/lifecycle/h;

    .line 32
    invoke-direct {v2, v1}, Landroidx/camera/lifecycle/h;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 35
    invoke-static {}, Landroidx/camera/core/impl/utils/executor/c;->b()Ljava/util/concurrent/Executor;

    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    invoke-static {p0, v2, v1}, Landroidx/camera/core/impl/utils/futures/n;->y(Lcom/google/common/util/concurrent/t1;Landroidx/camera/core/impl/utils/futures/a;Ljava/util/concurrent/Executor;)Lcom/google/common/util/concurrent/t1;

    .line 45
    move-result-object p0

    .line 46
    check-cast p0, Landroidx/camera/core/impl/utils/futures/d;

    .line 48
    new-instance v1, Landroidx/camera/lifecycle/j$c;

    .line 50
    invoke-direct {v1, p2, p1}, Landroidx/camera/lifecycle/j$c;-><init>(Landroidx/concurrent/futures/d$a;Landroidx/camera/core/e0;)V

    .line 53
    invoke-static {}, Landroidx/camera/core/impl/utils/executor/c;->b()Ljava/util/concurrent/Executor;

    .line 56
    move-result-object p1

    .line 57
    invoke-static {p0, v1, p1}, Landroidx/camera/core/impl/utils/futures/n;->j(Lcom/google/common/util/concurrent/t1;Landroidx/camera/core/impl/utils/futures/c;Ljava/util/concurrent/Executor;)V

    .line 60
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    monitor-exit v0

    .line 63
    const-string p0, "ProcessCameraProvider-initializeCameraX"

    .line 65
    return-object p0

    .line 66
    :catchall_0
    move-exception p0

    .line 67
    monitor-exit v0

    .line 68
    throw p0
.end method

.method private static final P(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Lcom/google/common/util/concurrent/t1;
    .locals 1

    .prologue
    .line 1
    const-string v0, "$tmp0"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/google/common/util/concurrent/t1;

    .line 12
    return-object p0
.end method

.method private final R(Landroidx/camera/core/t3;)Z
    .locals 0

    .prologue
    .line 1
    instance-of p1, p1, Landroidx/camera/core/u2;

    .line 3
    return p1
.end method

.method private final S(Landroidx/camera/core/t3;)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/camera/core/t3;->j()Landroidx/camera/core/impl/s3;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/camera/core/impl/s3;->F:Landroidx/camera/core/impl/w0$a;

    .line 7
    invoke-interface {v0, v1}, Landroidx/camera/core/impl/u2;->g(Landroidx/camera/core/impl/w0$a;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {p1}, Landroidx/camera/core/t3;->j()Landroidx/camera/core/impl/s3;

    .line 16
    move-result-object p1

    .line 17
    invoke-interface {p1}, Landroidx/camera/core/impl/s3;->l0()Landroidx/camera/core/impl/t3$b;

    .line 20
    move-result-object p1

    .line 21
    sget-object v0, Landroidx/camera/core/impl/t3$b;->VIDEO_CAPTURE:Landroidx/camera/core/impl/t3$b;

    .line 23
    if-ne p1, v0, :cond_0

    .line 25
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    return p1
.end method

.method private final T(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/camera/core/v;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/lifecycle/j;->f:Landroidx/camera/core/e0;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0}, Landroidx/camera/core/e0;->h()Landroidx/camera/core/impl/c0;

    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Landroidx/camera/core/impl/c0;->d()Lo/a;

    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0, p1}, Lo/a;->b(Ljava/util/List;)V

    .line 17
    return-void
.end method

.method private final U(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/lifecycle/j;->f:Landroidx/camera/core/e0;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0}, Landroidx/camera/core/e0;->h()Landroidx/camera/core/impl/c0;

    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Landroidx/camera/core/impl/c0;->d()Lo/a;

    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0, p1}, Lo/a;->h(I)V

    .line 17
    return-void
.end method

.method private final V(Landroidx/camera/core/e0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/camera/lifecycle/j;->f:Landroidx/camera/core/e0;

    .line 3
    return-void
.end method

.method private final W(Landroid/content/Context;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/camera/lifecycle/j;->g:Landroid/content/Context;

    .line 3
    return-void
.end method

.method private static final Y(Landroidx/camera/lifecycle/j;)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "this$0"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Landroidx/camera/lifecycle/j;->c()V

    .line 9
    iget-object p0, p0, Landroidx/camera/lifecycle/j;->e:Landroidx/camera/lifecycle/e;

    .line 11
    invoke-virtual {p0}, Landroidx/camera/lifecycle/e;->b()V

    .line 14
    return-void
.end method

.method public static synthetic g(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Lcom/google/common/util/concurrent/t1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/camera/lifecycle/j;->P(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Lcom/google/common/util/concurrent/t1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Landroidx/camera/lifecycle/j;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/camera/lifecycle/j;->Y(Landroidx/camera/lifecycle/j;)V

    .line 4
    return-void
.end method

.method public static synthetic i(Landroidx/camera/lifecycle/j;Landroidx/camera/core/e0;Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/camera/lifecycle/j;->O(Landroidx/camera/lifecycle/j;Landroidx/camera/core/e0;Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;

    .line 4
    const-string p0, "ProcessCameraProvider-initializeCameraX"

    .line 6
    return-object p0
.end method

.method public static final synthetic j(Landroidx/camera/lifecycle/j;Landroidx/camera/core/f0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/camera/lifecycle/j;->H(Landroidx/camera/core/f0;)V

    .line 4
    return-void
.end method

.method public static final synthetic k(Landroidx/camera/lifecycle/j;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/camera/lifecycle/j;->I()Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic l(Landroidx/camera/lifecycle/j;Landroidx/camera/core/x;Landroidx/camera/core/v;)Landroidx/camera/core/impl/x;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/camera/lifecycle/j;->K(Landroidx/camera/core/x;Landroidx/camera/core/v;)Landroidx/camera/core/impl/x;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic m(Landroidx/camera/lifecycle/j;)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/camera/lifecycle/j;->L()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic n(Landroidx/camera/lifecycle/j;)Ljava/util/Map;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/camera/lifecycle/j;->h:Ljava/util/Map;

    .line 3
    return-object p0
.end method

.method public static final synthetic o(Landroidx/camera/lifecycle/j;)Landroidx/camera/core/e0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/camera/lifecycle/j;->f:Landroidx/camera/core/e0;

    .line 3
    return-object p0
.end method

.method public static final synthetic p(Landroidx/camera/lifecycle/j;)Landroidx/camera/core/f0$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/camera/lifecycle/j;->b:Landroidx/camera/core/f0$b;

    .line 3
    return-object p0
.end method

.method public static final synthetic q(Landroidx/camera/lifecycle/j;)Landroid/content/Context;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/camera/lifecycle/j;->g:Landroid/content/Context;

    .line 3
    return-object p0
.end method

.method public static final synthetic r(Landroidx/camera/lifecycle/j;)Landroidx/camera/lifecycle/e;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/camera/lifecycle/j;->e:Landroidx/camera/lifecycle/e;

    .line 3
    return-object p0
.end method

.method public static final synthetic s(Landroidx/camera/lifecycle/j;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/camera/lifecycle/j;->a:Ljava/lang/Object;

    .line 3
    return-object p0
.end method

.method public static final synthetic t(Landroidx/camera/lifecycle/j;Landroid/content/Context;)Lcom/google/common/util/concurrent/t1;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/camera/lifecycle/j;->N(Landroid/content/Context;)Lcom/google/common/util/concurrent/t1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic u()Landroidx/camera/lifecycle/j;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/camera/lifecycle/j;->j:Landroidx/camera/lifecycle/j;

    .line 3
    return-object v0
.end method

.method public static final v(Landroidx/camera/lifecycle/j;Landroidx/camera/core/t3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    instance-of p0, p1, Landroidx/camera/core/u2;

    .line 6
    return p0
.end method

.method public static final synthetic w(Landroidx/camera/lifecycle/j;Landroidx/camera/core/t3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/camera/lifecycle/j;->S(Landroidx/camera/core/t3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic x(Landroidx/camera/lifecycle/j;Ljava/util/List;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/camera/lifecycle/j;->T(Ljava/util/List;)V

    .line 4
    return-void
.end method

.method public static final synthetic y(Landroidx/camera/lifecycle/j;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/camera/lifecycle/j;->U(I)V

    .line 4
    return-void
.end method

.method public static final z(Landroidx/camera/lifecycle/j;Landroidx/camera/core/e0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/camera/lifecycle/j;->f:Landroidx/camera/core/e0;

    .line 3
    return-void
.end method


# virtual methods
.method public final C(Landroidx/lifecycle/o0;Landroidx/camera/core/x;Landroidx/camera/core/u3;)Landroidx/camera/core/p;
    .locals 11
    .param p1    # Landroidx/lifecycle/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/camera/core/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "DEFAULT"

    .line 3
    const-string v1, "lifecycleOwner"

    .line 5
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    const-string v1, "cameraSelector"

    .line 10
    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    const-string v1, "useCaseGroup"

    .line 15
    invoke-static {p3, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    const-string v1, "CX:bindToLifecycle-UseCaseGroup"

    .line 20
    invoke-static {v1}, Landroidx/tracing/b;->c(Ljava/lang/String;)V

    .line 23
    :try_start_0
    invoke-direct {p0}, Landroidx/camera/lifecycle/j;->L()I

    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x2

    .line 28
    if-eq v1, v2, :cond_0

    .line 30
    const/4 v1, 0x1

    .line 31
    invoke-direct {p0, v1}, Landroidx/camera/lifecycle/j;->U(I)V

    .line 34
    sget-object v6, Landroidx/camera/core/i2;->f:Landroidx/camera/core/i2;

    .line 36
    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    invoke-virtual {p3}, Landroidx/camera/core/u3;->c()Landroidx/camera/core/v3;

    .line 45
    move-result-object v8

    .line 46
    invoke-virtual {p3}, Landroidx/camera/core/u3;->a()Ljava/util/List;

    .line 49
    move-result-object v9

    .line 50
    const-string v0, "useCaseGroup.effects"

    .line 52
    invoke-static {v9, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    invoke-virtual {p3}, Landroidx/camera/core/u3;->b()Ljava/util/List;

    .line 58
    move-result-object p3

    .line 59
    const-string v0, "useCaseGroup.useCases"

    .line 61
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    check-cast p3, Ljava/util/Collection;

    .line 66
    const/4 v0, 0x0

    .line 67
    new-array v0, v0, [Landroidx/camera/core/t3;

    .line 69
    invoke-interface {p3, v0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 72
    move-result-object p3

    .line 73
    check-cast p3, [Landroidx/camera/core/t3;

    .line 75
    array-length v0, p3

    .line 76
    invoke-static {p3, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 79
    move-result-object p3

    .line 80
    move-object v10, p3

    .line 81
    check-cast v10, [Landroidx/camera/core/t3;

    .line 83
    const/4 v5, 0x0

    .line 84
    move-object v7, v6

    .line 85
    move-object v2, p0

    .line 86
    move-object v3, p1

    .line 87
    move-object v4, p2

    .line 88
    invoke-virtual/range {v2 .. v10}, Landroidx/camera/lifecycle/j;->F(Landroidx/lifecycle/o0;Landroidx/camera/core/x;Landroidx/camera/core/x;Landroidx/camera/core/i2;Landroidx/camera/core/i2;Landroidx/camera/core/v3;Ljava/util/List;[Landroidx/camera/core/t3;)Landroidx/camera/core/p;

    .line 91
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 92
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 95
    return-object p1

    .line 96
    :catchall_0
    move-exception v0

    .line 97
    move-object p1, v0

    .line 98
    goto :goto_0

    .line 99
    :cond_0
    :try_start_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 101
    const-string p2, "bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first."

    .line 103
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 106
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 107
    :goto_0
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 110
    throw p1
.end method

.method public final varargs D(Landroidx/lifecycle/o0;Landroidx/camera/core/x;[Landroidx/camera/core/t3;)Landroidx/camera/core/p;
    .locals 11
    .param p1    # Landroidx/lifecycle/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # [Landroidx/camera/core/t3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "DEFAULT"

    .line 3
    const-string v1, "lifecycleOwner"

    .line 5
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    const-string v1, "cameraSelector"

    .line 10
    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    const-string v1, "useCases"

    .line 15
    invoke-static {p3, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    const-string v1, "CX:bindToLifecycle"

    .line 20
    invoke-static {v1}, Landroidx/tracing/b;->c(Ljava/lang/String;)V

    .line 23
    :try_start_0
    invoke-direct {p0}, Landroidx/camera/lifecycle/j;->L()I

    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x2

    .line 28
    if-eq v1, v2, :cond_0

    .line 30
    const/4 v1, 0x1

    .line 31
    invoke-direct {p0, v1}, Landroidx/camera/lifecycle/j;->U(I)V

    .line 34
    sget-object v6, Landroidx/camera/core/i2;->f:Landroidx/camera/core/i2;

    .line 36
    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    sget-object v9, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 44
    array-length v0, p3

    .line 45
    invoke-static {p3, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 48
    move-result-object p3

    .line 49
    move-object v10, p3

    .line 50
    check-cast v10, [Landroidx/camera/core/t3;

    .line 52
    const/4 v5, 0x0

    .line 53
    const/4 v8, 0x0

    .line 54
    move-object v7, v6

    .line 55
    move-object v2, p0

    .line 56
    move-object v3, p1

    .line 57
    move-object v4, p2

    .line 58
    invoke-virtual/range {v2 .. v10}, Landroidx/camera/lifecycle/j;->F(Landroidx/lifecycle/o0;Landroidx/camera/core/x;Landroidx/camera/core/x;Landroidx/camera/core/i2;Landroidx/camera/core/i2;Landroidx/camera/core/v3;Ljava/util/List;[Landroidx/camera/core/t3;)Landroidx/camera/core/p;

    .line 61
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 65
    return-object p1

    .line 66
    :catchall_0
    move-exception v0

    .line 67
    move-object p1, v0

    .line 68
    goto :goto_0

    .line 69
    :cond_0
    :try_start_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 71
    const-string p2, "bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first"

    .line 73
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 76
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 77
    :goto_0
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 80
    throw p1
.end method

.method public final E(Ljava/util/List;)Landroidx/camera/core/i0;
    .locals 16
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation build Landroidx/annotation/s0;
        markerClass = {
            Landroidx/camera/core/n0;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/camera/core/i0$a;",
            ">;)",
            "Landroidx/camera/core/i0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p1

    .line 5
    const-string v2, "singleCameraConfigs"

    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    const-string v2, "CX:bindToLifecycle-Concurrent"

    .line 12
    invoke-static {v2}, Landroidx/tracing/b;->c(Ljava/lang/String;)V

    .line 15
    :try_start_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 18
    move-result v2

    .line 19
    const/4 v3, 0x2

    .line 20
    if-lt v2, v3, :cond_f

    .line 22
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 25
    move-result v2

    .line 26
    if-gt v2, v3, :cond_e

    .line 28
    const/4 v10, 0x0

    .line 29
    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    move-result-object v2

    .line 33
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 36
    check-cast v2, Landroidx/camera/core/i0$a;

    .line 38
    const/4 v4, 0x1

    .line 39
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 42
    move-result-object v5

    .line 43
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 46
    check-cast v5, Landroidx/camera/core/i0$a;

    .line 48
    new-instance v11, Ljava/util/ArrayList;

    .line 50
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 53
    invoke-virtual {v2}, Landroidx/camera/core/i0$a;->a()Landroidx/camera/core/x;

    .line 56
    move-result-object v6

    .line 57
    invoke-virtual {v6}, Landroidx/camera/core/x;->d()Ljava/lang/Integer;

    .line 60
    move-result-object v6

    .line 61
    invoke-virtual {v5}, Landroidx/camera/core/i0$a;->a()Landroidx/camera/core/x;

    .line 64
    move-result-object v7

    .line 65
    invoke-virtual {v7}, Landroidx/camera/core/x;->d()Ljava/lang/Integer;

    .line 68
    move-result-object v7

    .line 69
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    const-string v12, "config.useCaseGroup.useCases"

    .line 75
    const-string v7, "firstCameraConfig.useCaseGroup.effects"

    .line 77
    const-string v8, "firstCameraConfig.lifecycleOwner"

    .line 79
    const-string v9, "Camera is already running, call unbindAll() before binding more cameras."

    .line 81
    const-string v13, "firstCameraConfig.cameraSelector"

    .line 83
    const-string v14, "DEFAULT"

    .line 85
    if-eqz v6, :cond_5

    .line 87
    :try_start_1
    invoke-direct {v1}, Landroidx/camera/lifecycle/j;->L()I

    .line 90
    move-result v6

    .line 91
    if-eq v6, v3, :cond_4

    .line 93
    invoke-virtual {v2}, Landroidx/camera/core/i0$a;->c()Landroidx/lifecycle/o0;

    .line 96
    move-result-object v3

    .line 97
    invoke-virtual {v5}, Landroidx/camera/core/i0$a;->c()Landroidx/lifecycle/o0;

    .line 100
    move-result-object v6

    .line 101
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 104
    move-result v3

    .line 105
    if-eqz v3, :cond_3

    .line 107
    invoke-virtual {v2}, Landroidx/camera/core/i0$a;->d()Landroidx/camera/core/u3;

    .line 110
    move-result-object v3

    .line 111
    invoke-virtual {v3}, Landroidx/camera/core/u3;->c()Landroidx/camera/core/v3;

    .line 114
    move-result-object v3

    .line 115
    invoke-virtual {v5}, Landroidx/camera/core/i0$a;->d()Landroidx/camera/core/u3;

    .line 118
    move-result-object v6

    .line 119
    invoke-virtual {v6}, Landroidx/camera/core/u3;->c()Landroidx/camera/core/v3;

    .line 122
    move-result-object v6

    .line 123
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 126
    move-result v3

    .line 127
    if-eqz v3, :cond_3

    .line 129
    invoke-virtual {v2}, Landroidx/camera/core/i0$a;->d()Landroidx/camera/core/u3;

    .line 132
    move-result-object v3

    .line 133
    invoke-virtual {v3}, Landroidx/camera/core/u3;->a()Ljava/util/List;

    .line 136
    move-result-object v3

    .line 137
    invoke-virtual {v5}, Landroidx/camera/core/i0$a;->d()Landroidx/camera/core/u3;

    .line 140
    move-result-object v5

    .line 141
    invoke-virtual {v5}, Landroidx/camera/core/u3;->a()Ljava/util/List;

    .line 144
    move-result-object v5

    .line 145
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 148
    move-result v3

    .line 149
    if-eqz v3, :cond_3

    .line 151
    move-object v6, v2

    .line 152
    invoke-virtual {v6}, Landroidx/camera/core/i0$a;->c()Landroidx/lifecycle/o0;

    .line 155
    move-result-object v2

    .line 156
    invoke-static {v2, v8}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 159
    invoke-virtual {v6}, Landroidx/camera/core/i0$a;->a()Landroidx/camera/core/x;

    .line 162
    move-result-object v3

    .line 163
    invoke-static {v3, v13}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 166
    invoke-virtual {v6}, Landroidx/camera/core/i0$a;->d()Landroidx/camera/core/u3;

    .line 169
    move-result-object v5

    .line 170
    invoke-virtual {v5}, Landroidx/camera/core/u3;->c()Landroidx/camera/core/v3;

    .line 173
    move-result-object v5

    .line 174
    invoke-virtual {v6}, Landroidx/camera/core/i0$a;->d()Landroidx/camera/core/u3;

    .line 177
    move-result-object v6

    .line 178
    invoke-virtual {v6}, Landroidx/camera/core/u3;->a()Ljava/util/List;

    .line 181
    move-result-object v8

    .line 182
    invoke-static {v8, v7}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 185
    new-instance v6, Ljava/util/ArrayList;

    .line 187
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 190
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 193
    move-result-object v0

    .line 194
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 197
    move-result v7

    .line 198
    if-eqz v7, :cond_2

    .line 200
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 203
    move-result-object v7

    .line 204
    check-cast v7, Landroidx/camera/core/i0$a;

    .line 206
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 209
    invoke-virtual {v7}, Landroidx/camera/core/i0$a;->d()Landroidx/camera/core/u3;

    .line 212
    move-result-object v9

    .line 213
    invoke-virtual {v9}, Landroidx/camera/core/u3;->b()Ljava/util/List;

    .line 216
    move-result-object v9

    .line 217
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 220
    move-result-object v9

    .line 221
    :cond_0
    :goto_1
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 224
    move-result v13

    .line 225
    if-eqz v13, :cond_1

    .line 227
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 230
    move-result-object v13

    .line 231
    const-string v15, "config!!.useCaseGroup.useCases"

    .line 233
    invoke-static {v13, v15}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 236
    check-cast v13, Landroidx/camera/core/t3;

    .line 238
    invoke-virtual {v7}, Landroidx/camera/core/i0$a;->a()Landroidx/camera/core/x;

    .line 241
    move-result-object v15

    .line 242
    invoke-virtual {v15}, Landroidx/camera/core/x;->e()Ljava/lang/String;

    .line 245
    move-result-object v15

    .line 246
    if-eqz v15, :cond_0

    .line 248
    invoke-virtual {v13, v15}, Landroidx/camera/core/t3;->W(Ljava/lang/String;)V

    .line 251
    goto :goto_1

    .line 252
    :catchall_0
    move-exception v0

    .line 253
    goto/16 :goto_6

    .line 255
    :cond_1
    invoke-virtual {v7}, Landroidx/camera/core/i0$a;->d()Landroidx/camera/core/u3;

    .line 258
    move-result-object v7

    .line 259
    invoke-virtual {v7}, Landroidx/camera/core/u3;->b()Ljava/util/List;

    .line 262
    move-result-object v7

    .line 263
    invoke-static {v7, v12}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 266
    check-cast v7, Ljava/util/Collection;

    .line 268
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 271
    goto :goto_0

    .line 272
    :cond_2
    invoke-direct {v1, v4}, Landroidx/camera/lifecycle/j;->U(I)V

    .line 275
    move-object v7, v5

    .line 276
    sget-object v5, Landroidx/camera/core/i2;->f:Landroidx/camera/core/i2;

    .line 278
    invoke-static {v5, v14}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 281
    new-array v0, v10, [Landroidx/camera/core/t3;

    .line 283
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 286
    move-result-object v0

    .line 287
    check-cast v0, [Landroidx/camera/core/t3;

    .line 289
    array-length v4, v0

    .line 290
    invoke-static {v0, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 293
    move-result-object v0

    .line 294
    move-object v9, v0

    .line 295
    check-cast v9, [Landroidx/camera/core/t3;

    .line 297
    const/4 v4, 0x0

    .line 298
    move-object v6, v5

    .line 299
    invoke-virtual/range {v1 .. v9}, Landroidx/camera/lifecycle/j;->F(Landroidx/lifecycle/o0;Landroidx/camera/core/x;Landroidx/camera/core/x;Landroidx/camera/core/i2;Landroidx/camera/core/i2;Landroidx/camera/core/v3;Ljava/util/List;[Landroidx/camera/core/t3;)Landroidx/camera/core/p;

    .line 302
    move-result-object v0

    .line 303
    invoke-virtual {v11, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 306
    goto/16 :goto_5

    .line 308
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 310
    const-string v2, "Two camera configs need to have the same lifecycle owner, view port and effects."

    .line 312
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 315
    throw v0

    .line 316
    :cond_4
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 318
    invoke-direct {v0, v9}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 321
    throw v0

    .line 322
    :cond_5
    move-object v6, v2

    .line 323
    iget-object v2, v1, Landroidx/camera/lifecycle/j;->g:Landroid/content/Context;

    .line 325
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 328
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 331
    move-result-object v2

    .line 332
    const-string v15, "android.hardware.camera.concurrent"

    .line 334
    invoke-virtual {v2, v15}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 337
    move-result v2

    .line 338
    if-eqz v2, :cond_d

    .line 340
    invoke-direct {v1}, Landroidx/camera/lifecycle/j;->L()I

    .line 343
    move-result v2

    .line 344
    if-eq v2, v4, :cond_c

    .line 346
    new-instance v15, Ljava/util/ArrayList;

    .line 348
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 351
    :try_start_2
    invoke-virtual {v6}, Landroidx/camera/core/i0$a;->a()Landroidx/camera/core/x;

    .line 354
    move-result-object v2

    .line 355
    invoke-static {v2, v13}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 358
    invoke-virtual {v1, v2}, Landroidx/camera/lifecycle/j;->e(Landroidx/camera/core/x;)Landroidx/camera/core/v;

    .line 361
    move-result-object v2

    .line 362
    invoke-virtual {v5}, Landroidx/camera/core/i0$a;->a()Landroidx/camera/core/x;

    .line 365
    move-result-object v9

    .line 366
    const-string v4, "secondCameraConfig.cameraSelector"

    .line 368
    invoke-static {v9, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 371
    invoke-virtual {v1, v9}, Landroidx/camera/lifecycle/j;->e(Landroidx/camera/core/x;)Landroidx/camera/core/v;

    .line 374
    move-result-object v4
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 375
    :try_start_3
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 378
    invoke-virtual {v15, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 381
    invoke-direct {v1}, Landroidx/camera/lifecycle/j;->I()Ljava/util/List;

    .line 384
    move-result-object v2

    .line 385
    check-cast v2, Ljava/util/Collection;

    .line 387
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 390
    move-result v2

    .line 391
    if-nez v2, :cond_7

    .line 393
    invoke-direct {v1}, Landroidx/camera/lifecycle/j;->I()Ljava/util/List;

    .line 396
    move-result-object v2

    .line 397
    invoke-virtual {v15, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 400
    move-result v2

    .line 401
    if-eqz v2, :cond_6

    .line 403
    goto :goto_2

    .line 404
    :cond_6
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 406
    const-string v2, "Cameras are already running, call unbindAll() before binding more cameras."

    .line 408
    invoke-direct {v0, v2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 411
    throw v0

    .line 412
    :cond_7
    :goto_2
    invoke-direct {v1, v3}, Landroidx/camera/lifecycle/j;->U(I)V

    .line 415
    invoke-virtual {v6}, Landroidx/camera/core/i0$a;->d()Landroidx/camera/core/u3;

    .line 418
    move-result-object v2

    .line 419
    invoke-virtual {v2}, Landroidx/camera/core/u3;->b()Ljava/util/List;

    .line 422
    move-result-object v2

    .line 423
    invoke-virtual {v5}, Landroidx/camera/core/i0$a;->d()Landroidx/camera/core/u3;

    .line 426
    move-result-object v4

    .line 427
    invoke-virtual {v4}, Landroidx/camera/core/u3;->b()Ljava/util/List;

    .line 430
    move-result-object v4

    .line 431
    invoke-static {v2, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 434
    move-result v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 435
    if-eqz v2, :cond_b

    .line 437
    :try_start_4
    invoke-virtual {v6}, Landroidx/camera/core/i0$a;->d()Landroidx/camera/core/u3;

    .line 440
    move-result-object v2

    .line 441
    invoke-virtual {v2}, Landroidx/camera/core/u3;->b()Ljava/util/List;

    .line 444
    move-result-object v2

    .line 445
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 448
    move-result v2

    .line 449
    if-ne v2, v3, :cond_b

    .line 451
    invoke-virtual {v6}, Landroidx/camera/core/i0$a;->d()Landroidx/camera/core/u3;

    .line 454
    move-result-object v2

    .line 455
    invoke-virtual {v2}, Landroidx/camera/core/u3;->b()Ljava/util/List;

    .line 458
    move-result-object v2

    .line 459
    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 462
    move-result-object v2

    .line 463
    check-cast v2, Landroidx/camera/core/t3;

    .line 465
    invoke-virtual {v6}, Landroidx/camera/core/i0$a;->d()Landroidx/camera/core/u3;

    .line 468
    move-result-object v3

    .line 469
    invoke-virtual {v3}, Landroidx/camera/core/u3;->b()Ljava/util/List;

    .line 472
    move-result-object v3

    .line 473
    const/4 v4, 0x1

    .line 474
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 477
    move-result-object v3

    .line 478
    check-cast v3, Landroidx/camera/core/t3;

    .line 480
    const-string v4, "useCase0"

    .line 482
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 485
    invoke-direct {v1, v2}, Landroidx/camera/lifecycle/j;->S(Landroidx/camera/core/t3;)Z

    .line 488
    move-result v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 489
    const-string v9, "useCase1"

    .line 491
    if-eqz v4, :cond_8

    .line 493
    :try_start_5
    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 496
    instance-of v4, v3, Landroidx/camera/core/u2;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 498
    if-nez v4, :cond_9

    .line 500
    :cond_8
    :try_start_6
    instance-of v2, v2, Landroidx/camera/core/u2;

    .line 502
    if-eqz v2, :cond_b

    .line 504
    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 507
    invoke-direct {v1, v3}, Landroidx/camera/lifecycle/j;->S(Landroidx/camera/core/t3;)Z

    .line 510
    move-result v2

    .line 511
    if-eqz v2, :cond_b

    .line 513
    :cond_9
    invoke-virtual {v6}, Landroidx/camera/core/i0$a;->c()Landroidx/lifecycle/o0;

    .line 516
    move-result-object v2

    .line 517
    invoke-static {v2, v8}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 520
    invoke-virtual {v6}, Landroidx/camera/core/i0$a;->a()Landroidx/camera/core/x;

    .line 523
    move-result-object v3

    .line 524
    invoke-static {v3, v13}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 527
    invoke-virtual {v5}, Landroidx/camera/core/i0$a;->a()Landroidx/camera/core/x;

    .line 530
    move-result-object v4

    .line 531
    move-object v0, v5

    .line 532
    invoke-virtual {v6}, Landroidx/camera/core/i0$a;->b()Landroidx/camera/core/i2;

    .line 535
    move-result-object v5

    .line 536
    const-string v8, "firstCameraConfig.layoutSettings"

    .line 538
    invoke-static {v5, v8}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 541
    invoke-virtual {v0}, Landroidx/camera/core/i0$a;->b()Landroidx/camera/core/i2;

    .line 544
    move-result-object v0

    .line 545
    const-string v8, "secondCameraConfig.layoutSettings"

    .line 547
    invoke-static {v0, v8}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 550
    invoke-virtual {v6}, Landroidx/camera/core/i0$a;->d()Landroidx/camera/core/u3;

    .line 553
    move-result-object v8

    .line 554
    invoke-virtual {v8}, Landroidx/camera/core/u3;->c()Landroidx/camera/core/v3;

    .line 557
    move-result-object v8

    .line 558
    invoke-virtual {v6}, Landroidx/camera/core/i0$a;->d()Landroidx/camera/core/u3;

    .line 561
    move-result-object v9

    .line 562
    invoke-virtual {v9}, Landroidx/camera/core/u3;->a()Ljava/util/List;

    .line 565
    move-result-object v9

    .line 566
    invoke-static {v9, v7}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 569
    invoke-virtual {v6}, Landroidx/camera/core/i0$a;->d()Landroidx/camera/core/u3;

    .line 572
    move-result-object v6

    .line 573
    invoke-virtual {v6}, Landroidx/camera/core/u3;->b()Ljava/util/List;

    .line 576
    move-result-object v6

    .line 577
    const-string v7, "firstCameraConfig.useCaseGroup.useCases"

    .line 579
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 582
    check-cast v6, Ljava/util/Collection;

    .line 584
    new-array v7, v10, [Landroidx/camera/core/t3;

    .line 586
    invoke-interface {v6, v7}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 589
    move-result-object v6

    .line 590
    check-cast v6, [Landroidx/camera/core/t3;

    .line 592
    array-length v7, v6

    .line 593
    invoke-static {v6, v7}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 596
    move-result-object v6

    .line 597
    check-cast v6, [Landroidx/camera/core/t3;

    .line 599
    move-object v7, v8

    .line 600
    move-object v8, v9

    .line 601
    move-object v9, v6

    .line 602
    move-object v6, v0

    .line 603
    invoke-virtual/range {v1 .. v9}, Landroidx/camera/lifecycle/j;->F(Landroidx/lifecycle/o0;Landroidx/camera/core/x;Landroidx/camera/core/x;Landroidx/camera/core/i2;Landroidx/camera/core/i2;Landroidx/camera/core/v3;Ljava/util/List;[Landroidx/camera/core/t3;)Landroidx/camera/core/p;

    .line 606
    move-result-object v0

    .line 607
    invoke-virtual {v11, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 610
    :cond_a
    move-object/from16 v1, p0

    .line 612
    goto :goto_4

    .line 613
    :catchall_1
    move-exception v0

    .line 614
    move-object/from16 v1, p0

    .line 616
    goto/16 :goto_6

    .line 618
    :cond_b
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 621
    move-result-object v0

    .line 622
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 625
    move-result v1

    .line 626
    if-eqz v1, :cond_a

    .line 628
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 631
    move-result-object v1

    .line 632
    check-cast v1, Landroidx/camera/core/i0$a;

    .line 634
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 637
    invoke-virtual {v1}, Landroidx/camera/core/i0$a;->c()Landroidx/lifecycle/o0;

    .line 640
    move-result-object v2

    .line 641
    const-string v3, "config!!.lifecycleOwner"

    .line 643
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 646
    invoke-virtual {v1}, Landroidx/camera/core/i0$a;->a()Landroidx/camera/core/x;

    .line 649
    move-result-object v3

    .line 650
    const-string v4, "config.cameraSelector"

    .line 652
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 655
    sget-object v5, Landroidx/camera/core/i2;->f:Landroidx/camera/core/i2;

    .line 657
    invoke-static {v5, v14}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 660
    invoke-virtual {v1}, Landroidx/camera/core/i0$a;->d()Landroidx/camera/core/u3;

    .line 663
    move-result-object v4

    .line 664
    invoke-virtual {v4}, Landroidx/camera/core/u3;->c()Landroidx/camera/core/v3;

    .line 667
    move-result-object v7

    .line 668
    invoke-virtual {v1}, Landroidx/camera/core/i0$a;->d()Landroidx/camera/core/u3;

    .line 671
    move-result-object v4

    .line 672
    invoke-virtual {v4}, Landroidx/camera/core/u3;->a()Ljava/util/List;

    .line 675
    move-result-object v8

    .line 676
    const-string v4, "config.useCaseGroup.effects"

    .line 678
    invoke-static {v8, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 681
    invoke-virtual {v1}, Landroidx/camera/core/i0$a;->d()Landroidx/camera/core/u3;

    .line 684
    move-result-object v1

    .line 685
    invoke-virtual {v1}, Landroidx/camera/core/u3;->b()Ljava/util/List;

    .line 688
    move-result-object v1

    .line 689
    invoke-static {v1, v12}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 692
    check-cast v1, Ljava/util/Collection;

    .line 694
    new-array v4, v10, [Landroidx/camera/core/t3;

    .line 696
    invoke-interface {v1, v4}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 699
    move-result-object v1

    .line 700
    check-cast v1, [Landroidx/camera/core/t3;

    .line 702
    array-length v4, v1

    .line 703
    invoke-static {v1, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 706
    move-result-object v1

    .line 707
    move-object v9, v1

    .line 708
    check-cast v9, [Landroidx/camera/core/t3;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 710
    const/4 v4, 0x0

    .line 711
    move-object v6, v5

    .line 712
    move-object/from16 v1, p0

    .line 714
    :try_start_7
    invoke-virtual/range {v1 .. v9}, Landroidx/camera/lifecycle/j;->F(Landroidx/lifecycle/o0;Landroidx/camera/core/x;Landroidx/camera/core/x;Landroidx/camera/core/i2;Landroidx/camera/core/i2;Landroidx/camera/core/v3;Ljava/util/List;[Landroidx/camera/core/t3;)Landroidx/camera/core/p;

    .line 717
    move-result-object v2

    .line 718
    invoke-virtual {v11, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 721
    goto :goto_3

    .line 722
    :goto_4
    invoke-direct {v1, v15}, Landroidx/camera/lifecycle/j;->T(Ljava/util/List;)V

    .line 725
    :goto_5
    new-instance v0, Landroidx/camera/core/i0;

    .line 727
    invoke-direct {v0, v11}, Landroidx/camera/core/i0;-><init>(Ljava/util/List;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 730
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 733
    return-object v0

    .line 734
    :catch_0
    :try_start_8
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 736
    const-string v2, "Invalid camera selectors in camera configs."

    .line 738
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 741
    throw v0

    .line 742
    :cond_c
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 744
    invoke-direct {v0, v9}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 747
    throw v0

    .line 748
    :cond_d
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 750
    const-string v2, "Concurrent camera is not supported on the device."

    .line 752
    invoke-direct {v0, v2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 755
    throw v0

    .line 756
    :cond_e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 758
    const-string v2, "Concurrent camera is only supporting two cameras at maximum."

    .line 760
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 763
    throw v0

    .line 764
    :cond_f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 766
    const-string v2, "Concurrent camera needs two camera configs."

    .line 768
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 771
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 772
    :goto_6
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 775
    throw v0
.end method

.method public final varargs F(Landroidx/lifecycle/o0;Landroidx/camera/core/x;Landroidx/camera/core/x;Landroidx/camera/core/i2;Landroidx/camera/core/i2;Landroidx/camera/core/v3;Ljava/util/List;[Landroidx/camera/core/t3;)Landroidx/camera/core/p;
    .locals 17
    .param p1    # Landroidx/lifecycle/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/camera/core/x;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/camera/core/i2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/camera/core/i2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/camera/core/v3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # [Landroidx/camera/core/t3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/s0;
        markerClass = {
            Landroidx/camera/core/n0;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/o0;",
            "Landroidx/camera/core/x;",
            "Landroidx/camera/core/x;",
            "Landroidx/camera/core/i2;",
            "Landroidx/camera/core/i2;",
            "Landroidx/camera/core/v3;",
            "Ljava/util/List<",
            "+",
            "Landroidx/camera/core/r;",
            ">;[",
            "Landroidx/camera/core/t3;",
            ")",
            "Landroidx/camera/core/p;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 9
    move-object/from16 v4, p8

    .line 11
    const-string v5, "lifecycleOwner"

    .line 13
    invoke-static {v0, v5}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v5, "primaryCameraSelector"

    .line 18
    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    const-string v5, "primaryLayoutSettings"

    .line 23
    move-object/from16 v11, p4

    .line 25
    invoke-static {v11, v5}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    const-string v5, "secondaryLayoutSettings"

    .line 30
    move-object/from16 v12, p5

    .line 32
    invoke-static {v12, v5}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    const-string v5, "effects"

    .line 37
    move-object/from16 v6, p7

    .line 39
    invoke-static {v6, v5}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    const-string v5, "useCases"

    .line 44
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    const-string v5, "CX:bindToLifecycle-internal"

    .line 49
    invoke-static {v5}, Landroidx/tracing/b;->c(Ljava/lang/String;)V

    .line 52
    :try_start_0
    invoke-static {}, Landroidx/camera/core/impl/utils/x;->c()V

    .line 55
    iget-object v5, v1, Landroidx/camera/lifecycle/j;->f:Landroidx/camera/core/e0;

    .line 57
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 60
    invoke-virtual {v5}, Landroidx/camera/core/e0;->i()Landroidx/camera/core/impl/o0;

    .line 63
    move-result-object v5

    .line 64
    invoke-virtual {v5}, Landroidx/camera/core/impl/o0;->f()Ljava/util/LinkedHashSet;

    .line 67
    move-result-object v5

    .line 68
    invoke-virtual {v2, v5}, Landroidx/camera/core/x;->f(Ljava/util/LinkedHashSet;)Landroidx/camera/core/impl/i0;

    .line 71
    move-result-object v7

    .line 72
    const-string v5, "primaryCameraSelector.se\u2026cameraRepository.cameras)"

    .line 74
    invoke-static {v7, v5}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    const/4 v5, 0x1

    .line 78
    invoke-interface {v7, v5}, Landroidx/camera/core/impl/i0;->j(Z)V

    .line 81
    invoke-virtual {v1, v2}, Landroidx/camera/lifecycle/j;->e(Landroidx/camera/core/x;)Landroidx/camera/core/v;

    .line 84
    move-result-object v2

    .line 85
    move-object v9, v2

    .line 86
    check-cast v9, Landroidx/camera/core/impl/x2;

    .line 88
    if-eqz v3, :cond_0

    .line 90
    iget-object v2, v1, Landroidx/camera/lifecycle/j;->f:Landroidx/camera/core/e0;

    .line 92
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 95
    invoke-virtual {v2}, Landroidx/camera/core/e0;->i()Landroidx/camera/core/impl/o0;

    .line 98
    move-result-object v2

    .line 99
    invoke-virtual {v2}, Landroidx/camera/core/impl/o0;->f()Ljava/util/LinkedHashSet;

    .line 102
    move-result-object v2

    .line 103
    invoke-virtual {v3, v2}, Landroidx/camera/core/x;->f(Ljava/util/LinkedHashSet;)Landroidx/camera/core/impl/i0;

    .line 106
    move-result-object v2

    .line 107
    const/4 v8, 0x0

    .line 108
    invoke-interface {v2, v8}, Landroidx/camera/core/impl/i0;->j(Z)V

    .line 111
    invoke-virtual {v1, v3}, Landroidx/camera/lifecycle/j;->e(Landroidx/camera/core/x;)Landroidx/camera/core/v;

    .line 114
    move-result-object v3

    .line 115
    check-cast v3, Landroidx/camera/core/impl/x2;

    .line 117
    move-object v8, v2

    .line 118
    move-object v10, v3

    .line 119
    goto :goto_0

    .line 120
    :catchall_0
    move-exception v0

    .line 121
    goto/16 :goto_3

    .line 123
    :cond_0
    const/4 v2, 0x0

    .line 124
    move-object v8, v2

    .line 125
    move-object v10, v8

    .line 126
    :goto_0
    iget-object v2, v1, Landroidx/camera/lifecycle/j;->e:Landroidx/camera/lifecycle/e;

    .line 128
    invoke-static {v9, v10}, Landroidx/camera/core/internal/CameraUseCaseAdapter;->E(Landroidx/camera/core/impl/x2;Landroidx/camera/core/impl/x2;)Landroidx/camera/core/internal/CameraUseCaseAdapter$a;

    .line 131
    move-result-object v3

    .line 132
    invoke-virtual {v2, v0, v3}, Landroidx/camera/lifecycle/e;->d(Landroidx/lifecycle/o0;Landroidx/camera/core/internal/CameraUseCaseAdapter$a;)Landroidx/camera/lifecycle/c;

    .line 135
    move-result-object v2

    .line 136
    iget-object v3, v1, Landroidx/camera/lifecycle/j;->e:Landroidx/camera/lifecycle/e;

    .line 138
    invoke-virtual {v3}, Landroidx/camera/lifecycle/e;->f()Ljava/util/Collection;

    .line 141
    move-result-object v3

    .line 142
    invoke-static {v4}, Lkotlin/collections/ArraysKt;->lb([Ljava/lang/Object;)Ljava/util/List;

    .line 145
    move-result-object v13

    .line 146
    check-cast v13, Ljava/lang/Iterable;

    .line 148
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 151
    move-result-object v13

    .line 152
    :cond_1
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 155
    move-result v14

    .line 156
    if-eqz v14, :cond_4

    .line 158
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 161
    move-result-object v14

    .line 162
    check-cast v14, Landroidx/camera/core/t3;

    .line 164
    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 167
    move-result-object v15

    .line 168
    :goto_1
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    .line 171
    move-result v16

    .line 172
    if-eqz v16, :cond_1

    .line 174
    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 177
    move-result-object v5

    .line 178
    move-object/from16 p2, v3

    .line 180
    const-string v3, "lifecycleCameras"

    .line 182
    invoke-static {v5, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 185
    check-cast v5, Landroidx/camera/lifecycle/c;

    .line 187
    invoke-virtual {v5, v14}, Landroidx/camera/lifecycle/c;->x(Landroidx/camera/core/t3;)Z

    .line 190
    move-result v3

    .line 191
    if-eqz v3, :cond_2

    .line 193
    invoke-virtual {v5, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 196
    move-result v3

    .line 197
    if-eqz v3, :cond_3

    .line 199
    :cond_2
    move-object/from16 v3, p2

    .line 201
    const/4 v5, 0x1

    .line 202
    goto :goto_1

    .line 203
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 205
    sget-object v2, Lkotlin/jvm/internal/StringCompanionObject;->a:Lkotlin/jvm/internal/StringCompanionObject;

    .line 207
    const-string v2, "Use case %s already bound to a different lifecycle."

    .line 209
    filled-new-array {v14}, [Ljava/lang/Object;

    .line 212
    move-result-object v3

    .line 213
    const/4 v5, 0x1

    .line 214
    invoke-static {v3, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 217
    move-result-object v3

    .line 218
    invoke-static {v2, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 221
    move-result-object v2

    .line 222
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 225
    throw v0

    .line 226
    :cond_4
    if-nez v2, :cond_5

    .line 228
    iget-object v2, v1, Landroidx/camera/lifecycle/j;->e:Landroidx/camera/lifecycle/e;

    .line 230
    new-instance v6, Landroidx/camera/core/internal/CameraUseCaseAdapter;

    .line 232
    iget-object v3, v1, Landroidx/camera/lifecycle/j;->f:Landroidx/camera/core/e0;

    .line 234
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 237
    invoke-virtual {v3}, Landroidx/camera/core/e0;->h()Landroidx/camera/core/impl/c0;

    .line 240
    move-result-object v3

    .line 241
    invoke-interface {v3}, Landroidx/camera/core/impl/c0;->d()Lo/a;

    .line 244
    move-result-object v13

    .line 245
    iget-object v3, v1, Landroidx/camera/lifecycle/j;->f:Landroidx/camera/core/e0;

    .line 247
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 250
    invoke-virtual {v3}, Landroidx/camera/core/e0;->g()Landroidx/camera/core/impl/b0;

    .line 253
    move-result-object v14

    .line 254
    iget-object v3, v1, Landroidx/camera/lifecycle/j;->f:Landroidx/camera/core/e0;

    .line 256
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 259
    invoke-virtual {v3}, Landroidx/camera/core/e0;->k()Landroidx/camera/core/impl/t3;

    .line 262
    move-result-object v15

    .line 263
    invoke-direct/range {v6 .. v15}, Landroidx/camera/core/internal/CameraUseCaseAdapter;-><init>(Landroidx/camera/core/impl/i0;Landroidx/camera/core/impl/i0;Landroidx/camera/core/impl/x2;Landroidx/camera/core/impl/x2;Landroidx/camera/core/i2;Landroidx/camera/core/i2;Lo/a;Landroidx/camera/core/impl/b0;Landroidx/camera/core/impl/t3;)V

    .line 266
    invoke-virtual {v2, v0, v6}, Landroidx/camera/lifecycle/e;->c(Landroidx/lifecycle/o0;Landroidx/camera/core/internal/CameraUseCaseAdapter;)Landroidx/camera/lifecycle/c;

    .line 269
    move-result-object v2

    .line 270
    :cond_5
    move-object v7, v2

    .line 271
    array-length v0, v4

    .line 272
    if-nez v0, :cond_6

    .line 274
    goto :goto_2

    .line 275
    :cond_6
    iget-object v6, v1, Landroidx/camera/lifecycle/j;->e:Landroidx/camera/lifecycle/e;

    .line 277
    array-length v0, v4

    .line 278
    invoke-static {v4, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 281
    move-result-object v0

    .line 282
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 285
    move-result-object v0

    .line 286
    move-object v10, v0

    .line 287
    check-cast v10, Ljava/util/Collection;

    .line 289
    iget-object v0, v1, Landroidx/camera/lifecycle/j;->f:Landroidx/camera/core/e0;

    .line 291
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 294
    invoke-virtual {v0}, Landroidx/camera/core/e0;->h()Landroidx/camera/core/impl/c0;

    .line 297
    move-result-object v0

    .line 298
    invoke-interface {v0}, Landroidx/camera/core/impl/c0;->d()Lo/a;

    .line 301
    move-result-object v11

    .line 302
    move-object/from16 v8, p6

    .line 304
    move-object/from16 v9, p7

    .line 306
    invoke-virtual/range {v6 .. v11}, Landroidx/camera/lifecycle/e;->a(Landroidx/camera/lifecycle/c;Landroidx/camera/core/v3;Ljava/util/List;Ljava/util/Collection;Lo/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 309
    :goto_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 312
    return-object v7

    .line 313
    :goto_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 316
    throw v0
.end method

.method public final J()Ljava/util/List;
    .locals 8
    .annotation build Landroidx/annotation/s0;
        markerClass = {
            Landroidx/camera/core/n0;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Landroidx/camera/core/v;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "CX:getAvailableConcurrentCameraInfos"

    .line 3
    invoke-static {v0}, Landroidx/tracing/b;->c(Ljava/lang/String;)V

    .line 6
    :try_start_0
    iget-object v0, p0, Landroidx/camera/lifecycle/j;->f:Landroidx/camera/core/e0;

    .line 8
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    iget-object v0, p0, Landroidx/camera/lifecycle/j;->f:Landroidx/camera/core/e0;

    .line 13
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 16
    invoke-virtual {v0}, Landroidx/camera/core/e0;->h()Landroidx/camera/core/impl/c0;

    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Landroidx/camera/core/impl/c0;->d()Lo/a;

    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    iget-object v0, p0, Landroidx/camera/lifecycle/j;->f:Landroidx/camera/core/e0;

    .line 29
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 32
    invoke-virtual {v0}, Landroidx/camera/core/e0;->h()Landroidx/camera/core/impl/c0;

    .line 35
    move-result-object v0

    .line 36
    invoke-interface {v0}, Landroidx/camera/core/impl/c0;->d()Lo/a;

    .line 39
    move-result-object v0

    .line 40
    invoke-interface {v0}, Lo/a;->a()Ljava/util/List;

    .line 43
    move-result-object v0

    .line 44
    new-instance v1, Ljava/util/ArrayList;

    .line 46
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 49
    check-cast v0, Ljava/util/ArrayList;

    .line 51
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 54
    move-result v2

    .line 55
    const/4 v3, 0x0

    .line 56
    :goto_0
    if-ge v3, v2, :cond_1

    .line 58
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 61
    move-result-object v4

    .line 62
    add-int/lit8 v3, v3, 0x1

    .line 64
    check-cast v4, Ljava/util/List;

    .line 66
    new-instance v5, Ljava/util/ArrayList;

    .line 68
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 71
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 74
    move-result-object v4

    .line 75
    :catch_0
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    move-result v6

    .line 79
    if-eqz v6, :cond_0

    .line 81
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    move-result-object v6

    .line 85
    check-cast v6, Landroidx/camera/core/x;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    :try_start_1
    const-string v7, "cameraSelector"

    .line 89
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    invoke-virtual {p0, v6}, Landroidx/camera/lifecycle/j;->e(Landroidx/camera/core/x;)Landroidx/camera/core/v;

    .line 95
    move-result-object v6
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 96
    :try_start_2
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 99
    goto :goto_1

    .line 100
    :catchall_0
    move-exception v0

    .line 101
    goto :goto_2

    .line 102
    :cond_0
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 105
    goto :goto_0

    .line 106
    :cond_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 109
    return-object v1

    .line 110
    :goto_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 113
    throw v0
.end method

.method public final Q()Z
    .locals 2
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/camera/lifecycle/j;->L()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    const/4 v0, 0x1

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public final X()Lcom/google/common/util/concurrent/t1;
    .locals 4
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/t1<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/lifecycle/g;

    .line 3
    invoke-direct {v0, p0}, Landroidx/camera/lifecycle/g;-><init>(Landroidx/camera/lifecycle/j;)V

    .line 6
    invoke-static {v0}, Landroidx/camera/core/impl/utils/x;->h(Ljava/lang/Runnable;)V

    .line 9
    iget-object v0, p0, Landroidx/camera/lifecycle/j;->f:Landroidx/camera/core/e0;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {v0}, Landroidx/camera/core/e0;->h()Landroidx/camera/core/impl/c0;

    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Landroidx/camera/core/impl/c0;->d()Lo/a;

    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0}, Lo/a;->shutdown()V

    .line 24
    :cond_0
    iget-object v0, p0, Landroidx/camera/lifecycle/j;->f:Landroidx/camera/core/e0;

    .line 26
    const/4 v1, 0x0

    .line 27
    if-eqz v0, :cond_1

    .line 29
    invoke-virtual {v0}, Landroidx/camera/core/e0;->r()Lcom/google/common/util/concurrent/t1;

    .line 32
    move-result-object v0

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-static {v1}, Landroidx/camera/core/impl/utils/futures/n;->p(Ljava/lang/Object;)Lcom/google/common/util/concurrent/t1;

    .line 37
    move-result-object v0

    .line 38
    :goto_0
    const-string v2, "if (mCameraX != null) mC\u2026mediateFuture<Void>(null)"

    .line 40
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    iget-object v2, p0, Landroidx/camera/lifecycle/j;->a:Ljava/lang/Object;

    .line 45
    monitor-enter v2

    .line 46
    :try_start_0
    iput-object v1, p0, Landroidx/camera/lifecycle/j;->b:Landroidx/camera/core/f0$b;

    .line 48
    iput-object v1, p0, Landroidx/camera/lifecycle/j;->c:Lcom/google/common/util/concurrent/t1;

    .line 50
    iput-object v0, p0, Landroidx/camera/lifecycle/j;->d:Lcom/google/common/util/concurrent/t1;

    .line 52
    iget-object v3, p0, Landroidx/camera/lifecycle/j;->h:Ljava/util/Map;

    .line 54
    invoke-interface {v3}, Ljava/util/Map;->clear()V

    .line 57
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    monitor-exit v2

    .line 60
    iput-object v1, p0, Landroidx/camera/lifecycle/j;->f:Landroidx/camera/core/e0;

    .line 62
    iput-object v1, p0, Landroidx/camera/lifecycle/j;->g:Landroid/content/Context;

    .line 64
    return-object v0

    .line 65
    :catchall_0
    move-exception v0

    .line 66
    monitor-exit v2

    .line 67
    throw v0
.end method

.method public a(Landroidx/camera/core/t3;)Z
    .locals 3
    .param p1    # Landroidx/camera/core/t3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "useCase"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/camera/lifecycle/j;->e:Landroidx/camera/lifecycle/e;

    .line 8
    invoke-virtual {v0}, Landroidx/camera/lifecycle/e;->f()Ljava/util/Collection;

    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 15
    move-result-object v0

    .line 16
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    move-result-object v1

    .line 26
    const-string v2, "mLifecycleCameraRepository.lifecycleCameras"

    .line 28
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    check-cast v1, Landroidx/camera/lifecycle/c;

    .line 33
    invoke-virtual {v1, p1}, Landroidx/camera/lifecycle/c;->x(Landroidx/camera/core/t3;)Z

    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_0

    .line 39
    const/4 p1, 0x1

    .line 40
    return p1

    .line 41
    :cond_1
    const/4 p1, 0x0

    .line 42
    return p1
.end method

.method public varargs b([Landroidx/camera/core/t3;)V
    .locals 2
    .param p1    # [Landroidx/camera/core/t3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    const-string v0, "useCases"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "CX:unbind"

    .line 8
    invoke-static {v0}, Landroidx/tracing/b;->c(Ljava/lang/String;)V

    .line 11
    :try_start_0
    invoke-static {}, Landroidx/camera/core/impl/utils/x;->c()V

    .line 14
    invoke-direct {p0}, Landroidx/camera/lifecycle/j;->L()I

    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq v0, v1, :cond_0

    .line 21
    iget-object v0, p0, Landroidx/camera/lifecycle/j;->e:Landroidx/camera/lifecycle/e;

    .line 23
    array-length v1, p1

    .line 24
    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 27
    move-result-object p1

    .line 28
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Ljava/util/Collection;

    .line 34
    invoke-virtual {v0, p1}, Landroidx/camera/lifecycle/e;->l(Ljava/util/Collection;)V

    .line 37
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 42
    return-void

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    :try_start_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 47
    const-string v0, "Unbind usecase is not supported in concurrent camera mode, call unbindAll() first."

    .line 49
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 52
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    :goto_0
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 56
    throw p1
.end method

.method public c()V
    .locals 1
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    const-string v0, "CX:unbindAll"

    .line 3
    invoke-static {v0}, Landroidx/tracing/b;->c(Ljava/lang/String;)V

    .line 6
    :try_start_0
    invoke-static {}, Landroidx/camera/core/impl/utils/x;->c()V

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {p0, v0}, Landroidx/camera/lifecycle/j;->U(I)V

    .line 13
    iget-object v0, p0, Landroidx/camera/lifecycle/j;->e:Landroidx/camera/lifecycle/e;

    .line 15
    invoke-virtual {v0}, Landroidx/camera/lifecycle/e;->m()V

    .line 18
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 28
    throw v0
.end method

.method public d(Landroidx/camera/core/x;)Z
    .locals 1
    .param p1    # Landroidx/camera/core/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/camera/core/CameraInfoUnavailableException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "cameraSelector"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "CX:hasCamera"

    .line 8
    invoke-static {v0}, Landroidx/tracing/b;->c(Ljava/lang/String;)V

    .line 11
    :try_start_0
    iget-object v0, p0, Landroidx/camera/lifecycle/j;->f:Landroidx/camera/core/e0;

    .line 13
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 16
    invoke-virtual {v0}, Landroidx/camera/core/e0;->i()Landroidx/camera/core/impl/o0;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroidx/camera/core/impl/o0;->f()Ljava/util/LinkedHashSet;

    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1, v0}, Landroidx/camera/core/x;->f(Ljava/util/LinkedHashSet;)Landroidx/camera/core/impl/i0;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    const/4 p1, 0x1

    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 33
    throw p1

    .line 34
    :catch_0
    const/4 p1, 0x0

    .line 35
    :goto_0
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 38
    return p1
.end method

.method public e(Landroidx/camera/core/x;)Landroidx/camera/core/v;
    .locals 4
    .param p1    # Landroidx/camera/core/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/camera/core/n0;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "cameraSelector"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "CX:getCameraInfo"

    .line 8
    invoke-static {v0}, Landroidx/tracing/b;->c(Ljava/lang/String;)V

    .line 11
    :try_start_0
    iget-object v0, p0, Landroidx/camera/lifecycle/j;->f:Landroidx/camera/core/e0;

    .line 13
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 16
    invoke-virtual {v0}, Landroidx/camera/core/e0;->i()Landroidx/camera/core/impl/o0;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroidx/camera/core/impl/o0;->f()Ljava/util/LinkedHashSet;

    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1, v0}, Landroidx/camera/core/x;->f(Ljava/util/LinkedHashSet;)Landroidx/camera/core/impl/i0;

    .line 27
    move-result-object v0

    .line 28
    invoke-interface {v0}, Landroidx/camera/core/impl/i0;->f()Landroidx/camera/core/impl/h0;

    .line 31
    move-result-object v0

    .line 32
    const-string v1, "cameraSelector.select(mC\u2026meras).cameraInfoInternal"

    .line 34
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    invoke-direct {p0, p1, v0}, Landroidx/camera/lifecycle/j;->K(Landroidx/camera/core/x;Landroidx/camera/core/v;)Landroidx/camera/core/impl/x;

    .line 40
    move-result-object p1

    .line 41
    invoke-interface {v0}, Landroidx/camera/core/impl/h0;->h()Ljava/lang/String;

    .line 44
    move-result-object v1

    .line 45
    invoke-interface {p1}, Landroidx/camera/core/impl/x;->L()Landroidx/camera/core/impl/o1;

    .line 48
    move-result-object v2

    .line 49
    invoke-static {v1, v2}, Landroidx/camera/core/internal/CameraUseCaseAdapter$a;->a(Ljava/lang/String;Landroidx/camera/core/impl/o1;)Landroidx/camera/core/internal/CameraUseCaseAdapter$a;

    .line 52
    move-result-object v1

    .line 53
    iget-object v2, p0, Landroidx/camera/lifecycle/j;->a:Ljava/lang/Object;

    .line 55
    monitor-enter v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 56
    :try_start_1
    iget-object v3, p0, Landroidx/camera/lifecycle/j;->h:Ljava/util/Map;

    .line 58
    invoke-interface {v3, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    move-result-object v3

    .line 62
    if-nez v3, :cond_0

    .line 64
    new-instance v3, Landroidx/camera/core/impl/x2;

    .line 66
    invoke-direct {v3, v0, p1}, Landroidx/camera/core/impl/x2;-><init>(Landroidx/camera/core/impl/h0;Landroidx/camera/core/impl/x;)V

    .line 69
    iget-object p1, p0, Landroidx/camera/lifecycle/j;->h:Ljava/util/Map;

    .line 71
    invoke-interface {p1, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    goto :goto_0

    .line 75
    :catchall_0
    move-exception p1

    .line 76
    goto :goto_1

    .line 77
    :cond_0
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 79
    :try_start_2
    monitor-exit v2

    .line 80
    check-cast v3, Landroidx/camera/core/impl/x2;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 82
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 85
    return-object v3

    .line 86
    :catchall_1
    move-exception p1

    .line 87
    goto :goto_2

    .line 88
    :goto_1
    :try_start_3
    monitor-exit v2

    .line 89
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 90
    :goto_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 93
    throw p1
.end method

.method public f()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/camera/core/v;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "CX:getAvailableCameraInfos"

    .line 3
    invoke-static {v0}, Landroidx/tracing/b;->c(Ljava/lang/String;)V

    .line 6
    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    iget-object v1, p0, Landroidx/camera/lifecycle/j;->f:Landroidx/camera/core/e0;

    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 16
    invoke-virtual {v1}, Landroidx/camera/core/e0;->i()Landroidx/camera/core/impl/o0;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Landroidx/camera/core/impl/o0;->f()Ljava/util/LinkedHashSet;

    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 27
    move-result-object v1

    .line 28
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 34
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Landroidx/camera/core/impl/i0;

    .line 40
    invoke-interface {v2}, Landroidx/camera/core/impl/i0;->b()Landroidx/camera/core/v;

    .line 43
    move-result-object v2

    .line 44
    const-string v3, "camera.cameraInfo"

    .line 46
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    move-exception v0

    .line 54
    goto :goto_1

    .line 55
    :cond_0
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 58
    return-object v0

    .line 59
    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 62
    throw v0
.end method
