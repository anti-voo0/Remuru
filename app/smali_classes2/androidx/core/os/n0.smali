.class public abstract Landroidx/core/os/n0;
.super Ljava/lang/Object;
.source "Profiling.kt"


# annotations
.annotation build Landroidx/annotation/x0;
    api = 0x23
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Landroidx/core/os/n0<",
        "TT;>;>",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\'\u0018\u0000*\u000e\u0008\u0000\u0010\u0001*\u0008\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002B\t\u0008\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\u000b\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\r\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H%\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00028\u0000H%\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H%\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u001a\u00a8\u0006\u001c"
    }
    d2 = {
        "Landroidx/core/os/n0;",
        "T",
        "",
        "<init>",
        "()V",
        "",
        "tag",
        "f",
        "(Ljava/lang/String;)Landroidx/core/os/n0;",
        "Landroid/os/CancellationSignal;",
        "cancellationSignal",
        "e",
        "(Landroid/os/CancellationSignal;)Landroidx/core/os/n0;",
        "Landroidx/core/os/m0;",
        "a",
        "()Landroidx/core/os/m0;",
        "",
        "c",
        "()I",
        "d",
        "()Landroidx/core/os/n0;",
        "Landroid/os/Bundle;",
        "b",
        "()Landroid/os/Bundle;",
        "Ljava/lang/String;",
        "mTag",
        "Landroid/os/CancellationSignal;",
        "mCancellationSignal",
        "core_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private a:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private b:Landroid/os/CancellationSignal;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final a()Landroidx/core/os/m0;
    .locals 5
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/core/os/m0;

    .line 3
    invoke-virtual {p0}, Landroidx/core/os/n0;->c()I

    .line 6
    move-result v1

    .line 7
    invoke-virtual {p0}, Landroidx/core/os/n0;->b()Landroid/os/Bundle;

    .line 10
    move-result-object v2

    .line 11
    iget-object v3, p0, Landroidx/core/os/n0;->a:Ljava/lang/String;

    .line 13
    iget-object v4, p0, Landroidx/core/os/n0;->b:Landroid/os/CancellationSignal;

    .line 15
    invoke-direct {v0, v1, v2, v3, v4}, Landroidx/core/os/m0;-><init>(ILandroid/os/Bundle;Ljava/lang/String;Landroid/os/CancellationSignal;)V

    .line 18
    return-object v0
.end method

.method protected abstract b()Landroid/os/Bundle;
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->SUBCLASSES:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method protected abstract c()I
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->SUBCLASSES:Landroidx/annotation/c1$a;
        }
    .end annotation
.end method

.method protected abstract d()Landroidx/core/os/n0;
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->SUBCLASSES:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public final e(Landroid/os/CancellationSignal;)Landroidx/core/os/n0;
    .locals 1
    .param p1    # Landroid/os/CancellationSignal;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/CancellationSignal;",
            ")TT;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "cancellationSignal"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/core/os/n0;->b:Landroid/os/CancellationSignal;

    .line 8
    invoke-virtual {p0}, Landroidx/core/os/n0;->d()Landroidx/core/os/n0;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final f(Ljava/lang/String;)Landroidx/core/os/n0;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "tag"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/core/os/n0;->a:Ljava/lang/String;

    .line 8
    invoke-virtual {p0}, Landroidx/core/os/n0;->d()Landroidx/core/os/n0;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method
