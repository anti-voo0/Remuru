.class public interface abstract Ls7/f;
.super Ljava/lang/Object;
.source "Clock.kt"

# interfaces
.implements Ls7/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls7/f$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\u0008f\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0002H&\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\rH&\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH&\u00a2\u0006\u0004\u0008\u0010\u0010\u000f\u00a8\u0006\u0011\u00c0\u0006\u0003"
    }
    d2 = {
        "Ls7/f;",
        "Ls7/c;",
        "",
        "a",
        "()J",
        "d",
        "()Ljava/lang/Long;",
        "Ls7/g;",
        "b",
        "()Ls7/g;",
        "",
        "sync",
        "()Z",
        "",
        "c",
        "()V",
        "shutdown",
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
.method public static synthetic e(Ls7/f;)J
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Ls7/f;->a()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method


# virtual methods
.method public a()J
    .locals 2

    .prologue
    .line 1
    invoke-interface {p0}, Ls7/f;->b()Ls7/g;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ls7/g;->e()J

    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public abstract b()Ls7/g;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract c()V
.end method

.method public abstract d()Ljava/lang/Long;
    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract shutdown()V
.end method

.method public abstract sync()Z
.end method
