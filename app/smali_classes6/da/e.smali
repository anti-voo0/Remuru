.class public final Lda/e;
.super Ljava/lang/Object;
.source "UpdateCurrentLocationUseCase.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001B!\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0018\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0086\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0018"
    }
    d2 = {
        "Lda/e;",
        "",
        "Landroid/content/Context;",
        "context",
        "Lcom/sand/airdroidkids/base/v0;",
        "locationHelper",
        "Lcom/sand/airdroidkid/common/freetrial/h;",
        "userRoleUseCase",
        "<init>",
        "(Landroid/content/Context;Lcom/sand/airdroidkids/base/v0;Lcom/sand/airdroidkid/common/freetrial/h;)V",
        "",
        "tag",
        "",
        "a",
        "(Ljava/lang/String;)V",
        "Landroid/content/Context;",
        "b",
        "Lcom/sand/airdroidkids/base/v0;",
        "c",
        "Lcom/sand/airdroidkid/common/freetrial/h;",
        "Lorg/apache/log4j/Logger;",
        "d",
        "Lorg/apache/log4j/Logger;",
        "logger",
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


# static fields
.field public static final e:I = 0x8


# instance fields
.field private final a:Landroid/content/Context;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lcom/sand/airdroidkids/base/v0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Lcom/sand/airdroidkid/common/freetrial/h;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Lorg/apache/log4j/Logger;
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

.method public constructor <init>(Landroid/content/Context;Lcom/sand/airdroidkids/base/v0;Lcom/sand/airdroidkid/common/freetrial/h;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcom/sand/airdroidkids/base/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lcom/sand/airdroidkid/common/freetrial/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lwb/a;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "locationHelper"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "userRoleUseCase"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    iput-object p1, p0, Lda/e;->a:Landroid/content/Context;

    .line 21
    iput-object p2, p0, Lda/e;->b:Lcom/sand/airdroidkids/base/v0;

    .line 23
    iput-object p3, p0, Lda/e;->c:Lcom/sand/airdroidkid/common/freetrial/h;

    .line 25
    sget-object p1, Lcom/sand/airdroidkid/common/configs/log/e;->c:Lcom/sand/airdroidkid/common/configs/log/e$a;

    .line 27
    const-string p2, "UpdateCurrentLocationUseCase"

    .line 29
    invoke-virtual {p1, p2}, Lcom/sand/airdroidkid/common/configs/log/e$a;->f(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Lda/e;->d:Lorg/apache/log4j/Logger;

    .line 35
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 8
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "tag"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lda/e;->b:Lcom/sand/airdroidkids/base/v0;

    .line 8
    invoke-virtual {v0}, Lcom/sand/airdroidkids/base/v0;->l()Z

    .line 11
    move-result v0

    .line 12
    sget-object v1, Lcom/sand/airdroidkids/components/permission/l;->a:Lcom/sand/airdroidkids/components/permission/l$a;

    .line 14
    iget-object v2, p0, Lda/e;->a:Landroid/content/Context;

    .line 16
    invoke-virtual {v1, v2}, Lcom/sand/airdroidkids/components/permission/l$a;->f(Landroid/content/Context;)Z

    .line 19
    move-result v1

    .line 20
    iget-object v2, p0, Lda/e;->c:Lcom/sand/airdroidkid/common/freetrial/h;

    .line 22
    sget-object v3, Lcom/sand/airdroidkid/common/freetrial/c;->GEOFENCE_AND_LOCATION_TRACK:Lcom/sand/airdroidkid/common/freetrial/c;

    .line 24
    const/4 v4, 0x0

    .line 25
    const/4 v5, 0x2

    .line 26
    invoke-static {v2, v3, v4, v5, v4}, Lcom/sand/airdroidkid/common/freetrial/g;->c(Lcom/sand/airdroidkid/common/freetrial/g;Lcom/sand/airdroidkid/common/freetrial/c;Ljava/lang/String;ILjava/lang/Object;)Lcom/sand/airdroidkid/common/freetrial/a;

    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v2}, Lcom/sand/airdroidkid/common/freetrial/a;->f()Z

    .line 33
    move-result v2

    .line 34
    iget-object v3, p0, Lda/e;->d:Lorg/apache/log4j/Logger;

    .line 36
    new-instance v6, Ljava/lang/StringBuilder;

    .line 38
    const-string v7, "invoke(), tag: "

    .line 40
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    const-string v7, ", isGpsOpen: "

    .line 48
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 54
    const-string v7, ", isHasLocationPermission: "

    .line 56
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 62
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    move-result-object v6

    .line 66
    invoke-virtual {v3, v6}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 69
    if-eqz v0, :cond_0

    .line 71
    if-eqz v1, :cond_0

    .line 73
    if-eqz v2, :cond_0

    .line 75
    sget-object v0, Lcom/sand/airdroidkid/common/base/w4;->a:Lcom/sand/airdroidkid/common/base/w4$a;

    .line 77
    iget-object v1, p0, Lda/e;->a:Landroid/content/Context;

    .line 79
    sget-object v2, Lcom/sand/airdroidkids/services/CurrentLocationService;->o:Lcom/sand/airdroidkids/services/CurrentLocationService$a;

    .line 81
    const/4 v3, 0x0

    .line 82
    invoke-static {v2, v1, v3, v5, v4}, Lcom/sand/airdroidkids/services/CurrentLocationService$a;->b(Lcom/sand/airdroidkids/services/CurrentLocationService$a;Landroid/content/Context;ZILjava/lang/Object;)Landroid/content/Intent;

    .line 85
    move-result-object v2

    .line 86
    const/4 v3, 0x1

    .line 87
    invoke-virtual {v0, v1, p1, v2, v3}, Lcom/sand/airdroidkid/common/base/w4$a;->c(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Z)V

    .line 90
    :cond_0
    return-void
.end method
