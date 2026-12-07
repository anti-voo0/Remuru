.class final Landroidx/work/k0;
.super Ljava/lang/Object;
.source "Operation.kt"

# interfaces
.implements Landroidx/work/j0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0002\u0018\u00002\u00020\u0001B#\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0015\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0015\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u001a\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/work/k0;",
        "Landroidx/work/j0;",
        "Landroidx/lifecycle/v0;",
        "Landroidx/work/j0$b;",
        "state",
        "Lcom/google/common/util/concurrent/t1;",
        "Landroidx/work/j0$b$c;",
        "future",
        "<init>",
        "(Landroidx/lifecycle/v0;Lcom/google/common/util/concurrent/t1;)V",
        "getState",
        "()Landroidx/lifecycle/v0;",
        "a",
        "()Lcom/google/common/util/concurrent/t1;",
        "c",
        "Landroidx/lifecycle/v0;",
        "d",
        "Lcom/google/common/util/concurrent/t1;",
        "work-runtime_release"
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
.field private final c:Landroidx/lifecycle/v0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/v0<",
            "Landroidx/work/j0$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Lcom/google/common/util/concurrent/t1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/util/concurrent/t1<",
            "Landroidx/work/j0$b$c;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/lifecycle/v0;Lcom/google/common/util/concurrent/t1;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcom/google/common/util/concurrent/t1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/v0<",
            "Landroidx/work/j0$b;",
            ">;",
            "Lcom/google/common/util/concurrent/t1<",
            "Landroidx/work/j0$b$c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "state"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "future"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object p1, p0, Landroidx/work/k0;->c:Landroidx/lifecycle/v0;

    .line 16
    iput-object p2, p0, Landroidx/work/k0;->d:Lcom/google/common/util/concurrent/t1;

    .line 18
    return-void
.end method


# virtual methods
.method public a()Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/t1<",
            "Landroidx/work/j0$b$c;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/k0;->d:Lcom/google/common/util/concurrent/t1;

    .line 3
    return-object v0
.end method

.method public getState()Landroidx/lifecycle/v0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/v0<",
            "Landroidx/work/j0$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/k0;->c:Landroidx/lifecycle/v0;

    .line 3
    return-object v0
.end method
