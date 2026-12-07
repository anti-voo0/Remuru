.class public final Landroidx/lifecycle/w1$a;
.super Ljava/lang/Object;
.source "ServiceLifecycleDispatcher.kt"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/lifecycle/w1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000b\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "Landroidx/lifecycle/w1$a;",
        "Ljava/lang/Runnable;",
        "Landroidx/lifecycle/q0;",
        "registry",
        "Landroidx/lifecycle/d0$a;",
        "event",
        "<init>",
        "(Landroidx/lifecycle/q0;Landroidx/lifecycle/d0$a;)V",
        "",
        "run",
        "()V",
        "a",
        "Landroidx/lifecycle/q0;",
        "b",
        "Landroidx/lifecycle/d0$a;",
        "()Landroidx/lifecycle/d0$a;",
        "",
        "c",
        "Z",
        "wasExecuted",
        "lifecycle-service_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:Landroidx/lifecycle/q0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/lifecycle/d0$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Z


# direct methods
.method public constructor <init>(Landroidx/lifecycle/q0;Landroidx/lifecycle/d0$a;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/q0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/d0$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "registry"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "event"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object p1, p0, Landroidx/lifecycle/w1$a;->a:Landroidx/lifecycle/q0;

    .line 16
    iput-object p2, p0, Landroidx/lifecycle/w1$a;->b:Landroidx/lifecycle/d0$a;

    .line 18
    return-void
.end method


# virtual methods
.method public final a()Landroidx/lifecycle/d0$a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/w1$a;->b:Landroidx/lifecycle/d0$a;

    .line 3
    return-object v0
.end method

.method public run()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/lifecycle/w1$a;->c:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/lifecycle/w1$a;->a:Landroidx/lifecycle/q0;

    .line 7
    iget-object v1, p0, Landroidx/lifecycle/w1$a;->b:Landroidx/lifecycle/d0$a;

    .line 9
    invoke-virtual {v0, v1}, Landroidx/lifecycle/q0;->o(Landroidx/lifecycle/d0$a;)V

    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Landroidx/lifecycle/w1$a;->c:Z

    .line 15
    :cond_0
    return-void
.end method
