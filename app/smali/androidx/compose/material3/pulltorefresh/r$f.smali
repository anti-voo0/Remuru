.class final Landroidx/compose/material3/pulltorefresh/r$f;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "PullToRefresh.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/pulltorefresh/r;->Kc(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode"
    f = "PullToRefresh.kt"
    i = {
        0x0
    }
    l = {
        0x159
    }
    m = "onRelease"
    n = {
        "consumed"
    }
    s = {
        "F$0"
    }
.end annotation


# instance fields
.field a:F

.field synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/compose/material3/pulltorefresh/r;

.field d:I


# direct methods
.method constructor <init>(Landroidx/compose/material3/pulltorefresh/r;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/pulltorefresh/r;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material3/pulltorefresh/r$f;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/pulltorefresh/r$f;->c:Landroidx/compose/material3/pulltorefresh/r;

    .line 3
    invoke-direct {p0, p2}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/pulltorefresh/r$f;->b:Ljava/lang/Object;

    .line 3
    iget p1, p0, Landroidx/compose/material3/pulltorefresh/r$f;->d:I

    .line 5
    const/high16 v0, -0x80000000

    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Landroidx/compose/material3/pulltorefresh/r$f;->d:I

    .line 10
    iget-object p1, p0, Landroidx/compose/material3/pulltorefresh/r$f;->c:Landroidx/compose/material3/pulltorefresh/r;

    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, p0}, Landroidx/compose/material3/pulltorefresh/r;->vc(Landroidx/compose/material3/pulltorefresh/r;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
