.class public final Lcom/lyft/kronos/internal/ntp/h$a;
.super Ljava/lang/Object;
.source "SntpService.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/lyft/kronos/internal/ntp/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static a(Lcom/lyft/kronos/internal/ntp/h;)J
    .locals 2
    .param p0    # Lcom/lyft/kronos/internal/ntp/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/lyft/kronos/internal/ntp/h;->e(Lcom/lyft/kronos/internal/ntp/h;)J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method
