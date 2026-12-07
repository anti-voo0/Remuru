.class public final Lda/c;
.super Ljava/lang/Object;
.source "StartLocationFusedProviderUseCase.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001B\u0019\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\u0008H\u0086\u0002\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "Lda/c;",
        "",
        "Landroid/content/Context;",
        "context",
        "Lcom/sand/airdroidkids/base/v0;",
        "locationHelper",
        "<init>",
        "(Landroid/content/Context;Lcom/sand/airdroidkids/base/v0;)V",
        "",
        "a",
        "()V",
        "Landroid/content/Context;",
        "b",
        "Lcom/sand/airdroidkids/base/v0;",
        "Lorg/apache/log4j/Logger;",
        "c",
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
.field public static final d:I = 0x8


# instance fields
.field private final a:Landroid/content/Context;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lcom/sand/airdroidkids/base/v0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Lorg/apache/log4j/Logger;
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

.method public constructor <init>(Landroid/content/Context;Lcom/sand/airdroidkids/base/v0;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcom/sand/airdroidkids/base/v0;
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
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object p1, p0, Lda/c;->a:Landroid/content/Context;

    .line 16
    iput-object p2, p0, Lda/c;->b:Lcom/sand/airdroidkids/base/v0;

    .line 18
    sget-object p1, Lcom/sand/airdroidkid/common/configs/log/e;->c:Lcom/sand/airdroidkid/common/configs/log/e$a;

    .line 20
    const-string p2, "StartLocationFusedProviderUseCase"

    .line 22
    invoke-virtual {p1, p2}, Lcom/sand/airdroidkid/common/configs/log/e$a;->f(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Lda/c;->c:Lorg/apache/log4j/Logger;

    .line 28
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 8

    .prologue
    .line 1
    sget-object v0, Lcom/sand/airdroidkid/common/ui/base/a;->d:Lcom/sand/airdroidkid/common/ui/base/a$a;

    .line 3
    iget-object v1, p0, Lda/c;->a:Landroid/content/Context;

    .line 5
    const-class v2, Lcom/sand/airdroidkids/services/KidFusedProviderLocationService;

    .line 7
    invoke-virtual {v0, v1, v2}, Lcom/sand/airdroidkid/common/ui/base/a$a;->f(Landroid/content/Context;Ljava/lang/Class;)Z

    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Lda/c;->b:Lcom/sand/airdroidkids/base/v0;

    .line 13
    invoke-virtual {v1}, Lcom/sand/airdroidkids/base/v0;->l()Z

    .line 16
    move-result v1

    .line 17
    sget-object v3, Lcom/sand/airdroidkids/components/permission/l;->a:Lcom/sand/airdroidkids/components/permission/l$a;

    .line 19
    iget-object v4, p0, Lda/c;->a:Landroid/content/Context;

    .line 21
    invoke-virtual {v3, v4}, Lcom/sand/airdroidkids/components/permission/l$a;->f(Landroid/content/Context;)Z

    .line 24
    move-result v3

    .line 25
    iget-object v4, p0, Lda/c;->c:Lorg/apache/log4j/Logger;

    .line 27
    const-string v5, "invoke(), isFusedProviderServiceRunning: "

    .line 29
    const-string v6, ", isGpsOpen: "

    .line 31
    const-string v7, ", isHasLocationPermission: "

    .line 33
    invoke-static {v5, v0, v6, v1, v7}, Lcom/sand/airdroid/a2;->a(Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    move-result-object v5

    .line 37
    invoke-static {v5, v3, v4}, Lcom/sand/airdroid/audio/c;->a(Ljava/lang/StringBuilder;ZLorg/apache/log4j/Logger;)V

    .line 40
    if-nez v0, :cond_0

    .line 42
    if-eqz v1, :cond_0

    .line 44
    if-eqz v3, :cond_0

    .line 46
    new-instance v0, Landroid/content/Intent;

    .line 48
    iget-object v1, p0, Lda/c;->a:Landroid/content/Context;

    .line 50
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 53
    sget-object v1, Lcom/sand/airdroidkid/common/base/w4;->a:Lcom/sand/airdroidkid/common/base/w4$a;

    .line 55
    iget-object v2, p0, Lda/c;->a:Landroid/content/Context;

    .line 57
    const-string v3, "StartLocationFusedProviderUseCase"

    .line 59
    const/4 v4, 0x1

    .line 60
    invoke-virtual {v1, v2, v3, v0, v4}, Lcom/sand/airdroidkid/common/base/w4$a;->c(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Z)V

    .line 63
    :cond_0
    return-void
.end method
