.class public abstract Landroidx/work/impl/constraints/controllers/a;
.super Ljava/lang/Object;
.source "ContraintControllers.kt"

# interfaces
.implements Landroidx/work/impl/constraints/controllers/d;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/work/impl/constraints/controllers/d;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0006\u0008&\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00028\u0000H\u0014\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001d\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00082\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u00168$X\u00a4\u0004\u00a2\u0006\u000c\u0012\u0004\u0008\u0019\u0010\u001a\u001a\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u001c"
    }
    d2 = {
        "Landroidx/work/impl/constraints/controllers/a;",
        "T",
        "Landroidx/work/impl/constraints/controllers/d;",
        "Landroidx/work/impl/constraints/trackers/g;",
        "tracker",
        "<init>",
        "(Landroidx/work/impl/constraints/trackers/g;)V",
        "value",
        "",
        "g",
        "(Ljava/lang/Object;)Z",
        "Landroidx/work/e;",
        "constraints",
        "Lkotlinx/coroutines/flow/i;",
        "Landroidx/work/impl/constraints/b;",
        "a",
        "(Landroidx/work/e;)Lkotlinx/coroutines/flow/i;",
        "Landroidx/work/impl/model/x;",
        "workSpec",
        "b",
        "(Landroidx/work/impl/model/x;)Z",
        "Landroidx/work/impl/constraints/trackers/g;",
        "",
        "e",
        "()I",
        "f",
        "()V",
        "reason",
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
.field private final a:Landroidx/work/impl/constraints/trackers/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/work/impl/constraints/trackers/g<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/work/impl/constraints/trackers/g;)V
    .locals 1
    .param p1    # Landroidx/work/impl/constraints/trackers/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/impl/constraints/trackers/g<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "tracker"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Landroidx/work/impl/constraints/controllers/a;->a:Landroidx/work/impl/constraints/trackers/g;

    .line 11
    return-void
.end method

.method public static final synthetic d(Landroidx/work/impl/constraints/controllers/a;)Landroidx/work/impl/constraints/trackers/g;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/work/impl/constraints/controllers/a;->a:Landroidx/work/impl/constraints/trackers/g;

    .line 3
    return-object p0
.end method

.method protected static synthetic f()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public a(Landroidx/work/e;)Lkotlinx/coroutines/flow/i;
    .locals 1
    .param p1    # Landroidx/work/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/e;",
            ")",
            "Lkotlinx/coroutines/flow/i<",
            "Landroidx/work/impl/constraints/b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "constraints"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance p1, Landroidx/work/impl/constraints/controllers/a$a;

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p1, p0, v0}, Landroidx/work/impl/constraints/controllers/a$a;-><init>(Landroidx/work/impl/constraints/controllers/a;Lkotlin/coroutines/Continuation;)V

    .line 12
    invoke-static {p1}, Lkotlinx/coroutines/flow/k;->r(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/i;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public b(Landroidx/work/impl/model/x;)Z
    .locals 1
    .param p1    # Landroidx/work/impl/model/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "workSpec"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-interface {p0, p1}, Landroidx/work/impl/constraints/controllers/d;->c(Landroidx/work/impl/model/x;)Z

    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 12
    iget-object p1, p0, Landroidx/work/impl/constraints/controllers/a;->a:Landroidx/work/impl/constraints/trackers/g;

    .line 14
    invoke-virtual {p1}, Landroidx/work/impl/constraints/trackers/g;->f()Ljava/lang/Object;

    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0, p1}, Landroidx/work/impl/constraints/controllers/a;->g(Ljava/lang/Object;)Z

    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 24
    const/4 p1, 0x1

    .line 25
    return p1

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    return p1
.end method

.method protected abstract e()I
.end method

.method protected g(Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method
