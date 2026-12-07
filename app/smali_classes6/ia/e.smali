.class public final Lia/e;
.super Ljava/lang/Object;
.source "KidLocationFilterCoordinator_Factory.java"

# interfaces
.implements Ldagger/internal/h;


# annotations
.annotation build Ldagger/internal/e;
.end annotation

.annotation build Ldagger/internal/w;
.end annotation

.annotation build Ldagger/internal/x;
    value = "javax.inject.Singleton"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ldagger/internal/h<",
        "Lia/d;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/components/location/filter/c;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/components/location/filter/j;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/components/location/filter/wifi/c;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/components/location/filter/wifi/d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "locationFilterPipelineProvider",
            "locationHistoryCacheProvider",
            "wifiBssidProvider",
            "wifiLocationHistoryProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/components/location/filter/c;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/components/location/filter/j;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/components/location/filter/wifi/c;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/components/location/filter/wifi/d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lia/e;->a:Ldagger/internal/t;

    .line 6
    iput-object p2, p0, Lia/e;->b:Ldagger/internal/t;

    .line 8
    iput-object p3, p0, Lia/e;->c:Ldagger/internal/t;

    .line 10
    iput-object p4, p0, Lia/e;->d:Ldagger/internal/t;

    .line 12
    return-void
.end method

.method public static a(Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;)Lia/e;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "locationFilterPipelineProvider",
            "locationHistoryCacheProvider",
            "wifiBssidProvider",
            "wifiLocationHistoryProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/components/location/filter/c;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/components/location/filter/j;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/components/location/filter/wifi/c;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/components/location/filter/wifi/d;",
            ">;)",
            "Lia/e;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lia/e;

    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lia/e;-><init>(Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;)V

    .line 6
    return-object v0
.end method

.method public static c(Lcom/sand/airdroidkid/common/components/location/filter/c;Lcom/sand/airdroidkid/common/components/location/filter/j;Lcom/sand/airdroidkid/common/components/location/filter/wifi/c;Lcom/sand/airdroidkid/common/components/location/filter/wifi/d;)Lia/d;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "locationFilterPipeline",
            "locationHistoryCache",
            "wifiBssidProvider",
            "wifiLocationHistory"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lia/d;

    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lia/d;-><init>(Lcom/sand/airdroidkid/common/components/location/filter/c;Lcom/sand/airdroidkid/common/components/location/filter/j;Lcom/sand/airdroidkid/common/components/location/filter/wifi/c;Lcom/sand/airdroidkid/common/components/location/filter/wifi/d;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public b()Lia/d;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lia/e;->a:Ldagger/internal/t;

    .line 3
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/sand/airdroidkid/common/components/location/filter/c;

    .line 9
    iget-object v1, p0, Lia/e;->b:Ldagger/internal/t;

    .line 11
    invoke-interface {v1}, Lwb/c;->get()Ljava/lang/Object;

    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Lcom/sand/airdroidkid/common/components/location/filter/j;

    .line 17
    iget-object v2, p0, Lia/e;->c:Ldagger/internal/t;

    .line 19
    invoke-interface {v2}, Lwb/c;->get()Ljava/lang/Object;

    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Lcom/sand/airdroidkid/common/components/location/filter/wifi/c;

    .line 25
    iget-object v3, p0, Lia/e;->d:Ldagger/internal/t;

    .line 27
    invoke-interface {v3}, Lwb/c;->get()Ljava/lang/Object;

    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Lcom/sand/airdroidkid/common/components/location/filter/wifi/d;

    .line 33
    new-instance v4, Lia/d;

    .line 35
    invoke-direct {v4, v0, v1, v2, v3}, Lia/d;-><init>(Lcom/sand/airdroidkid/common/components/location/filter/c;Lcom/sand/airdroidkid/common/components/location/filter/j;Lcom/sand/airdroidkid/common/components/location/filter/wifi/c;Lcom/sand/airdroidkid/common/components/location/filter/wifi/d;)V

    .line 38
    return-object v4
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lia/e;->b()Lia/d;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
