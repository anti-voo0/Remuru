.class public final Landroidx/paging/compose/d$c;
.super Landroidx/paging/o3;
.source "LazyPagingItems.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/compose/d;-><init>(Lkotlinx/coroutines/flow/i;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/paging/o3<",
        "TT;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "androidx/paging/compose/d$c",
        "Landroidx/paging/o3;",
        "Landroidx/paging/m3;",
        "event",
        "",
        "w",
        "(Landroidx/paging/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "paging-compose"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic m:Landroidx/paging/compose/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/compose/d<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/paging/compose/d;Lkotlin/coroutines/CoroutineContext;Landroidx/paging/d3;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/compose/d<",
            "TT;>;",
            "Lkotlin/coroutines/CoroutineContext;",
            "Landroidx/paging/d3<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/paging/compose/d$c;->m:Landroidx/paging/compose/d;

    .line 3
    invoke-direct {p0, p2, p3}, Landroidx/paging/o3;-><init>(Lkotlin/coroutines/CoroutineContext;Landroidx/paging/d3;)V

    .line 6
    return-void
.end method


# virtual methods
.method public w(Landroidx/paging/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/m3<",
            "TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/paging/compose/d$c;->m:Landroidx/paging/compose/d;

    .line 3
    invoke-static {p1}, Landroidx/paging/compose/d;->c(Landroidx/paging/compose/d;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
