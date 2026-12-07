.class public final Lda/a;
.super Ljava/lang/Object;
.source "KidLocationEventPolicyResolver.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u00002\u00020\u0001B\u0019\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lda/a;",
        "",
        "Lcom/sand/airdroidkids/repository/m1;",
        "kidSosRepo",
        "Lcom/sand/airdroidkids/components/driving/u;",
        "tripDetector",
        "<init>",
        "(Lcom/sand/airdroidkids/repository/m1;Lcom/sand/airdroidkids/components/driving/u;)V",
        "Lcom/sand/airdroidkid/common/components/location/KidLocation;",
        "location",
        "a",
        "(Lcom/sand/airdroidkid/common/components/location/KidLocation;)Lcom/sand/airdroidkid/common/components/location/KidLocation;",
        "Lcom/sand/airdroidkids/repository/m1;",
        "b",
        "Lcom/sand/airdroidkids/components/driving/u;",
        "AirDroid_Kids_1.8.7.0_intlRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lwb/f;
.end annotation


# static fields
.field public static final c:I = 0x8


# instance fields
.field private final a:Lcom/sand/airdroidkids/repository/m1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lcom/sand/airdroidkids/components/driving/u;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Lcom/sand/airdroidkids/repository/m1;Lcom/sand/airdroidkids/components/driving/u;)V
    .locals 1
    .param p1    # Lcom/sand/airdroidkids/repository/m1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcom/sand/airdroidkids/components/driving/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lwb/a;
    .end annotation

    .prologue
    .line 1
    const-string v0, "kidSosRepo"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "tripDetector"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object p1, p0, Lda/a;->a:Lcom/sand/airdroidkids/repository/m1;

    .line 16
    iput-object p2, p0, Lda/a;->b:Lcom/sand/airdroidkids/components/driving/u;

    .line 18
    return-void
.end method


# virtual methods
.method public final a(Lcom/sand/airdroidkid/common/components/location/KidLocation;)Lcom/sand/airdroidkid/common/components/location/KidLocation;
    .locals 22
    .param p1    # Lcom/sand/airdroidkid/common/components/location/KidLocation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    const-string v2, "location"

    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    iget-object v2, v0, Lda/a;->b:Lcom/sand/airdroidkids/components/driving/u;

    .line 12
    invoke-virtual {v2}, Lcom/sand/airdroidkids/components/driving/u;->j()Z

    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 18
    const v20, 0x3bfff

    .line 21
    const/16 v21, 0x0

    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x0

    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v7, 0x0

    .line 29
    const/4 v8, 0x0

    .line 30
    const/4 v9, 0x0

    .line 31
    const/4 v10, 0x0

    .line 32
    const/4 v11, 0x0

    .line 33
    const/4 v12, 0x0

    .line 34
    const/4 v13, 0x0

    .line 35
    const/4 v14, 0x0

    .line 36
    const/4 v15, 0x0

    .line 37
    const/16 v16, 0x4

    .line 39
    const/16 v17, 0x0

    .line 41
    const/16 v18, 0x0

    .line 43
    const/16 v19, 0x0

    .line 45
    invoke-static/range {v1 .. v21}, Lcom/sand/airdroidkid/common/components/location/KidLocation;->copy$default(Lcom/sand/airdroidkid/common/components/location/KidLocation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sand/airdroidkid/common/components/location/KidGeoFence;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;ILjava/lang/Object;)Lcom/sand/airdroidkid/common/components/location/KidLocation;

    .line 48
    move-result-object v1

    .line 49
    return-object v1

    .line 50
    :cond_0
    iget-object v1, v0, Lda/a;->a:Lcom/sand/airdroidkids/repository/m1;

    .line 52
    invoke-virtual {v1}, Lcom/sand/airdroidkids/repository/m1;->E()Lcom/sand/airdroidkids/requests/response/SosTriggerHttpData$LocationPolicy;

    .line 55
    move-result-object v1

    .line 56
    if-eqz v1, :cond_1

    .line 58
    invoke-virtual {v1}, Lcom/sand/airdroidkids/requests/response/SosTriggerHttpData$LocationPolicy;->getFrequency()I

    .line 61
    move-result v2

    .line 62
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 65
    move-result-object v12

    .line 66
    invoke-virtual {v1}, Lcom/sand/airdroidkids/requests/response/SosTriggerHttpData$LocationPolicy;->getEventKey()I

    .line 69
    move-result v16

    .line 70
    const v20, 0x3bbff

    .line 73
    const/16 v21, 0x0

    .line 75
    const/4 v2, 0x0

    .line 76
    const/4 v3, 0x0

    .line 77
    const/4 v4, 0x0

    .line 78
    const/4 v5, 0x0

    .line 79
    const/4 v6, 0x0

    .line 80
    const/4 v7, 0x0

    .line 81
    const/4 v8, 0x0

    .line 82
    const/4 v9, 0x0

    .line 83
    const/4 v10, 0x0

    .line 84
    const/4 v11, 0x0

    .line 85
    const/4 v13, 0x0

    .line 86
    const/4 v14, 0x0

    .line 87
    const/4 v15, 0x0

    .line 88
    const/16 v17, 0x0

    .line 90
    const/16 v18, 0x0

    .line 92
    const/16 v19, 0x0

    .line 94
    move-object/from16 v1, p1

    .line 96
    invoke-static/range {v1 .. v21}, Lcom/sand/airdroidkid/common/components/location/KidLocation;->copy$default(Lcom/sand/airdroidkid/common/components/location/KidLocation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sand/airdroidkid/common/components/location/KidGeoFence;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;ILjava/lang/Object;)Lcom/sand/airdroidkid/common/components/location/KidLocation;

    .line 99
    move-result-object v1

    .line 100
    return-object v1

    .line 101
    :cond_1
    return-object p1
.end method
