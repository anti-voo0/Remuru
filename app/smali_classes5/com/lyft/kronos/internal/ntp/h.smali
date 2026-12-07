.class public interface abstract Lcom/lyft/kronos/internal/ntp/h;
.super Ljava/lang/Object;
.source "SntpService.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/lyft/kronos/internal/ntp/h$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H&\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008\u000b\u0010\u0007J\u0011\u0010\r\u001a\u0004\u0018\u00010\u000cH&\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f\u00c0\u0006\u0003"
    }
    d2 = {
        "Lcom/lyft/kronos/internal/ntp/h;",
        "",
        "",
        "d",
        "()J",
        "",
        "c",
        "()V",
        "",
        "sync",
        "()Z",
        "shutdown",
        "Ls7/g;",
        "a",
        "()Ls7/g;",
        "kronos-java"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static synthetic e(Lcom/lyft/kronos/internal/ntp/h;)J
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Lcom/lyft/kronos/internal/ntp/h;->d()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method


# virtual methods
.method public abstract a()Ls7/g;
    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract c()V
.end method

.method public d()J
    .locals 2

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/lyft/kronos/internal/ntp/h;->a()Ls7/g;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0}, Ls7/g;->e()J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0

    .line 12
    :cond_0
    const-wide/16 v0, 0x0

    .line 14
    return-wide v0
.end method

.method public abstract shutdown()V
.end method

.method public abstract sync()Z
.end method
