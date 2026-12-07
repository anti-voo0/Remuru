.class public final Landroidx/work/impl/utils/n0;
.super Ljava/lang/Object;
.source "StopWorkRunnable.kt"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u000b\u0008\u0007\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bB!\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\n\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "Landroidx/work/impl/utils/n0;",
        "Ljava/lang/Runnable;",
        "Landroidx/work/impl/t;",
        "processor",
        "Landroidx/work/impl/z;",
        "token",
        "",
        "stopInForeground",
        "",
        "reason",
        "<init>",
        "(Landroidx/work/impl/t;Landroidx/work/impl/z;ZI)V",
        "(Landroidx/work/impl/t;Landroidx/work/impl/z;Z)V",
        "",
        "run",
        "()V",
        "a",
        "Landroidx/work/impl/t;",
        "b",
        "Landroidx/work/impl/z;",
        "c",
        "Z",
        "d",
        "I",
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
.field private final a:Landroidx/work/impl/t;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/work/impl/z;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Z

.field private final d:I


# direct methods
.method public constructor <init>(Landroidx/work/impl/t;Landroidx/work/impl/z;Z)V
    .locals 1
    .param p1    # Landroidx/work/impl/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/work/impl/z;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const-string v0, "processor"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "token"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v0, -0x200

    .line 6
    invoke-direct {p0, p1, p2, p3, v0}, Landroidx/work/impl/utils/n0;-><init>(Landroidx/work/impl/t;Landroidx/work/impl/z;ZI)V

    return-void
.end method

.method public constructor <init>(Landroidx/work/impl/t;Landroidx/work/impl/z;ZI)V
    .locals 1
    .param p1    # Landroidx/work/impl/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/work/impl/z;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const-string v0, "processor"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "token"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/work/impl/utils/n0;->a:Landroidx/work/impl/t;

    .line 3
    iput-object p2, p0, Landroidx/work/impl/utils/n0;->b:Landroidx/work/impl/z;

    .line 4
    iput-boolean p3, p0, Landroidx/work/impl/utils/n0;->c:Z

    .line 5
    iput p4, p0, Landroidx/work/impl/utils/n0;->d:I

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/work/impl/utils/n0;->c:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/work/impl/utils/n0;->a:Landroidx/work/impl/t;

    .line 7
    iget-object v1, p0, Landroidx/work/impl/utils/n0;->b:Landroidx/work/impl/z;

    .line 9
    iget v2, p0, Landroidx/work/impl/utils/n0;->d:I

    .line 11
    invoke-virtual {v0, v1, v2}, Landroidx/work/impl/t;->t(Landroidx/work/impl/z;I)Z

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/work/impl/utils/n0;->a:Landroidx/work/impl/t;

    .line 17
    iget-object v1, p0, Landroidx/work/impl/utils/n0;->b:Landroidx/work/impl/z;

    .line 19
    iget v2, p0, Landroidx/work/impl/utils/n0;->d:I

    .line 21
    invoke-virtual {v0, v1, v2}, Landroidx/work/impl/t;->u(Landroidx/work/impl/z;I)Z

    .line 24
    :goto_0
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 27
    move-result-object v0

    .line 28
    const-string v1, "StopWorkRunnable"

    .line 30
    invoke-static {v1}, Landroidx/work/d0;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    iget-object v1, p0, Landroidx/work/impl/utils/n0;->b:Landroidx/work/impl/z;

    .line 35
    invoke-virtual {v1}, Landroidx/work/impl/z;->a()Landroidx/work/impl/model/p;

    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1}, Landroidx/work/impl/model/p;->f()Ljava/lang/String;

    .line 42
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    return-void
.end method
