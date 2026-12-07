.class public final Landroidx/lifecycle/q0$b;
.super Ljava/lang/Object;
.source "LifecycleRegistry.jvm.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/lifecycle/q0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\u000c2\u0008\u0010\t\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\r\u0010\u000eR\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\r\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\"\u0004\u0008\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0016\u0010\u0018\"\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001c"
    }
    d2 = {
        "Landroidx/lifecycle/q0$b;",
        "",
        "Landroidx/lifecycle/n0;",
        "observer",
        "Landroidx/lifecycle/d0$b;",
        "initialState",
        "<init>",
        "(Landroidx/lifecycle/n0;Landroidx/lifecycle/d0$b;)V",
        "Landroidx/lifecycle/o0;",
        "owner",
        "Landroidx/lifecycle/d0$a;",
        "event",
        "",
        "a",
        "(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V",
        "Landroidx/lifecycle/d0$b;",
        "c",
        "()Landroidx/lifecycle/d0$b;",
        "e",
        "(Landroidx/lifecycle/d0$b;)V",
        "state",
        "Landroidx/lifecycle/j0;",
        "b",
        "Landroidx/lifecycle/j0;",
        "()Landroidx/lifecycle/j0;",
        "d",
        "(Landroidx/lifecycle/j0;)V",
        "lifecycleObserver",
        "lifecycle-runtime_release"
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
.field private a:Landroidx/lifecycle/d0$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/lifecycle/j0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/lifecycle/n0;Landroidx/lifecycle/d0$b;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/n0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/d0$b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "initialState"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 12
    invoke-static {p1}, Landroidx/lifecycle/u0;->f(Ljava/lang/Object;)Landroidx/lifecycle/j0;

    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Landroidx/lifecycle/q0$b;->b:Landroidx/lifecycle/j0;

    .line 18
    iput-object p2, p0, Landroidx/lifecycle/q0$b;->a:Landroidx/lifecycle/d0$b;

    .line 20
    return-void
.end method


# virtual methods
.method public final a(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 3
    .param p1    # Landroidx/lifecycle/o0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/d0$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "event"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p2}, Landroidx/lifecycle/d0$a;->e()Landroidx/lifecycle/d0$b;

    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Landroidx/lifecycle/q0;->k:Landroidx/lifecycle/q0$a;

    .line 12
    iget-object v2, p0, Landroidx/lifecycle/q0$b;->a:Landroidx/lifecycle/d0$b;

    .line 14
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/q0$a;->b(Landroidx/lifecycle/d0$b;Landroidx/lifecycle/d0$b;)Landroidx/lifecycle/d0$b;

    .line 17
    move-result-object v1

    .line 18
    iput-object v1, p0, Landroidx/lifecycle/q0$b;->a:Landroidx/lifecycle/d0$b;

    .line 20
    iget-object v1, p0, Landroidx/lifecycle/q0$b;->b:Landroidx/lifecycle/j0;

    .line 22
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 25
    invoke-interface {v1, p1, p2}, Landroidx/lifecycle/j0;->k(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V

    .line 28
    iput-object v0, p0, Landroidx/lifecycle/q0$b;->a:Landroidx/lifecycle/d0$b;

    .line 30
    return-void
.end method

.method public final b()Landroidx/lifecycle/j0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/q0$b;->b:Landroidx/lifecycle/j0;

    .line 3
    return-object v0
.end method

.method public final c()Landroidx/lifecycle/d0$b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/q0$b;->a:Landroidx/lifecycle/d0$b;

    .line 3
    return-object v0
.end method

.method public final d(Landroidx/lifecycle/j0;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/lifecycle/q0$b;->b:Landroidx/lifecycle/j0;

    .line 8
    return-void
.end method

.method public final e(Landroidx/lifecycle/d0$b;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/d0$b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/lifecycle/q0$b;->a:Landroidx/lifecycle/d0$b;

    .line 8
    return-void
.end method
