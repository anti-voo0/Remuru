.class public final Lia/d;
.super Ljava/lang/Object;
.source "KidLocationFilterCoordinator.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u00002\u00020\u0001B)\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\u000cH\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J7\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u000c\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ/\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001f2\u0008\u0010!\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\"\u001a\u00020\u0018\u00a2\u0006\u0004\u0008$\u0010%J\u0015\u0010\'\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020\u001b\u00a2\u0006\u0004\u0008\'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010+R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010,\u00a8\u0006-"
    }
    d2 = {
        "Lia/d;",
        "",
        "Lcom/sand/airdroidkid/common/components/location/filter/c;",
        "locationFilterPipeline",
        "Lcom/sand/airdroidkid/common/components/location/filter/j;",
        "locationHistoryCache",
        "Lcom/sand/airdroidkid/common/components/location/filter/wifi/c;",
        "wifiBssidProvider",
        "Lcom/sand/airdroidkid/common/components/location/filter/wifi/d;",
        "wifiLocationHistory",
        "<init>",
        "(Lcom/sand/airdroidkid/common/components/location/filter/c;Lcom/sand/airdroidkid/common/components/location/filter/j;Lcom/sand/airdroidkid/common/components/location/filter/wifi/c;Lcom/sand/airdroidkid/common/components/location/filter/wifi/d;)V",
        "",
        "c",
        "()Ljava/lang/String;",
        "Lcom/sand/airdroidkid/common/components/location/filter/g;",
        "d",
        "()Lcom/sand/airdroidkid/common/components/location/filter/g;",
        "Landroid/location/Location;",
        "location",
        "Lcom/sand/airdroidkid/common/base/t$b;",
        "coordType",
        "Lcom/sand/airdroidkid/common/components/location/accuracy/l;",
        "providerType",
        "",
        "locationTimestampMillis",
        "bssid",
        "Lcom/sand/airdroidkid/common/components/location/filter/e;",
        "a",
        "(Landroid/location/Location;Lcom/sand/airdroidkid/common/base/t$b;Lcom/sand/airdroidkid/common/components/location/accuracy/l;JLjava/lang/String;)Lcom/sand/airdroidkid/common/components/location/filter/e;",
        "point",
        "Lcom/sand/airdroidkid/common/components/location/filter/i;",
        "scenario",
        "reference",
        "lastUploadedLocationTimeMillis",
        "Lcom/sand/airdroidkid/common/components/location/filter/h;",
        "b",
        "(Lcom/sand/airdroidkid/common/components/location/filter/e;Lcom/sand/airdroidkid/common/components/location/filter/i;Lcom/sand/airdroidkid/common/components/location/filter/g;J)Lcom/sand/airdroidkid/common/components/location/filter/h;",
        "",
        "e",
        "(Lcom/sand/airdroidkid/common/components/location/filter/e;)V",
        "Lcom/sand/airdroidkid/common/components/location/filter/c;",
        "Lcom/sand/airdroidkid/common/components/location/filter/j;",
        "Lcom/sand/airdroidkid/common/components/location/filter/wifi/c;",
        "Lcom/sand/airdroidkid/common/components/location/filter/wifi/d;",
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
.field public static final e:I = 0x8


# instance fields
.field private final a:Lcom/sand/airdroidkid/common/components/location/filter/c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lcom/sand/airdroidkid/common/components/location/filter/j;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Lcom/sand/airdroidkid/common/components/location/filter/wifi/c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Lcom/sand/airdroidkid/common/components/location/filter/wifi/d;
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

.method public constructor <init>(Lcom/sand/airdroidkid/common/components/location/filter/c;Lcom/sand/airdroidkid/common/components/location/filter/j;Lcom/sand/airdroidkid/common/components/location/filter/wifi/c;Lcom/sand/airdroidkid/common/components/location/filter/wifi/d;)V
    .locals 1
    .param p1    # Lcom/sand/airdroidkid/common/components/location/filter/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcom/sand/airdroidkid/common/components/location/filter/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lcom/sand/airdroidkid/common/components/location/filter/wifi/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lcom/sand/airdroidkid/common/components/location/filter/wifi/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lwb/a;
    .end annotation

    .prologue
    .line 1
    const-string v0, "locationFilterPipeline"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "locationHistoryCache"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "wifiBssidProvider"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "wifiLocationHistory"

    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    iput-object p1, p0, Lia/d;->a:Lcom/sand/airdroidkid/common/components/location/filter/c;

    .line 26
    iput-object p2, p0, Lia/d;->b:Lcom/sand/airdroidkid/common/components/location/filter/j;

    .line 28
    iput-object p3, p0, Lia/d;->c:Lcom/sand/airdroidkid/common/components/location/filter/wifi/c;

    .line 30
    iput-object p4, p0, Lia/d;->d:Lcom/sand/airdroidkid/common/components/location/filter/wifi/d;

    .line 32
    return-void
.end method


# virtual methods
.method public final a(Landroid/location/Location;Lcom/sand/airdroidkid/common/base/t$b;Lcom/sand/airdroidkid/common/components/location/accuracy/l;JLjava/lang/String;)Lcom/sand/airdroidkid/common/components/location/filter/e;
    .locals 14
    .param p1    # Landroid/location/Location;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcom/sand/airdroidkid/common/base/t$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lcom/sand/airdroidkid/common/components/location/accuracy/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "location"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "coordType"

    .line 8
    move-object/from16 v11, p2

    .line 10
    invoke-static {v11, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    const-string v0, "providerType"

    .line 15
    move-object/from16 v12, p3

    .line 17
    invoke-static {v12, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    new-instance v1, Lcom/sand/airdroidkid/common/components/location/filter/e;

    .line 22
    invoke-virtual {p1}, Landroid/location/Location;->getLatitude()D

    .line 25
    move-result-wide v2

    .line 26
    invoke-virtual {p1}, Landroid/location/Location;->getLongitude()D

    .line 29
    move-result-wide v4

    .line 30
    invoke-virtual {p1}, Landroid/location/Location;->getAccuracy()F

    .line 33
    move-result v6

    .line 34
    invoke-virtual {p1}, Landroid/location/Location;->getSpeed()F

    .line 37
    move-result v7

    .line 38
    invoke-virtual {p1}, Landroid/location/Location;->hasSpeed()Z

    .line 41
    move-result v10

    .line 42
    move-wide/from16 v8, p4

    .line 44
    move-object/from16 v13, p6

    .line 46
    invoke-direct/range {v1 .. v13}, Lcom/sand/airdroidkid/common/components/location/filter/e;-><init>(DDFFJZLcom/sand/airdroidkid/common/base/t$b;Lcom/sand/airdroidkid/common/components/location/accuracy/l;Ljava/lang/String;)V

    .line 49
    return-object v1
.end method

.method public final b(Lcom/sand/airdroidkid/common/components/location/filter/e;Lcom/sand/airdroidkid/common/components/location/filter/i;Lcom/sand/airdroidkid/common/components/location/filter/g;J)Lcom/sand/airdroidkid/common/components/location/filter/h;
    .locals 7
    .param p1    # Lcom/sand/airdroidkid/common/components/location/filter/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcom/sand/airdroidkid/common/components/location/filter/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lcom/sand/airdroidkid/common/components/location/filter/g;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "point"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "scenario"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v1, p0, Lia/d;->a:Lcom/sand/airdroidkid/common/components/location/filter/c;

    .line 13
    move-object v2, p1

    .line 14
    move-object v3, p2

    .line 15
    move-object v4, p3

    .line 16
    move-wide v5, p4

    .line 17
    invoke-virtual/range {v1 .. v6}, Lcom/sand/airdroidkid/common/components/location/filter/c;->a(Lcom/sand/airdroidkid/common/components/location/filter/e;Lcom/sand/airdroidkid/common/components/location/filter/i;Lcom/sand/airdroidkid/common/components/location/filter/g;J)Lcom/sand/airdroidkid/common/components/location/filter/h;

    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public final c()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/n1;
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lia/d;->c:Lcom/sand/airdroidkid/common/components/location/filter/wifi/c;

    .line 3
    invoke-interface {v0}, Lcom/sand/airdroidkid/common/components/location/filter/wifi/c;->a()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final d()Lcom/sand/airdroidkid/common/components/location/filter/g;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lia/d;->b:Lcom/sand/airdroidkid/common/components/location/filter/j;

    .line 3
    invoke-virtual {v0}, Lcom/sand/airdroidkid/common/components/location/filter/j;->d()Lcom/sand/airdroidkid/common/components/location/filter/g;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final e(Lcom/sand/airdroidkid/common/components/location/filter/e;)V
    .locals 9
    .param p1    # Lcom/sand/airdroidkid/common/components/location/filter/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "point"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lia/d;->b:Lcom/sand/airdroidkid/common/components/location/filter/j;

    .line 8
    invoke-virtual {v0, p1}, Lcom/sand/airdroidkid/common/components/location/filter/j;->a(Lcom/sand/airdroidkid/common/components/location/filter/e;)V

    .line 11
    invoke-virtual {p1}, Lcom/sand/airdroidkid/common/components/location/filter/e;->l()Ljava/lang/String;

    .line 14
    move-result-object v2

    .line 15
    if-eqz v2, :cond_0

    .line 17
    sget-object v3, Lt8/b;->a:Lt8/b;

    .line 19
    invoke-virtual {p1}, Lcom/sand/airdroidkid/common/components/location/filter/e;->o()D

    .line 22
    move-result-wide v4

    .line 23
    invoke-virtual {p1}, Lcom/sand/airdroidkid/common/components/location/filter/e;->q()D

    .line 26
    move-result-wide v6

    .line 27
    invoke-virtual {p1}, Lcom/sand/airdroidkid/common/components/location/filter/e;->m()Lcom/sand/airdroidkid/common/base/t$b;

    .line 30
    move-result-object v8

    .line 31
    invoke-virtual/range {v3 .. v8}, Lt8/b;->a(DDLcom/sand/airdroidkid/common/base/t$b;)Lkotlin/Pair;

    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Ljava/lang/Number;

    .line 41
    invoke-virtual {v0}, Ljava/lang/Number;->doubleValue()D

    .line 44
    move-result-wide v3

    .line 45
    invoke-virtual {p1}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Ljava/lang/Number;

    .line 51
    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    .line 54
    move-result-wide v5

    .line 55
    iget-object v1, p0, Lia/d;->d:Lcom/sand/airdroidkid/common/components/location/filter/wifi/d;

    .line 57
    invoke-virtual/range {v1 .. v6}, Lcom/sand/airdroidkid/common/components/location/filter/wifi/d;->f(Ljava/lang/String;DD)V

    .line 60
    :cond_0
    return-void
.end method
