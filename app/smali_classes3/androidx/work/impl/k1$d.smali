.class final Landroidx/work/impl/k1$d;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "WorkerWrapper.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/k1;->v(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.work.impl.WorkerWrapper"
    f = "WorkerWrapper.kt"
    i = {
        0x0,
        0x0
    }
    l = {
        0x12b
    }
    m = "runWorker"
    n = {
        "this",
        "params"
    }
    s = {
        "L$0",
        "L$1"
    }
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field synthetic c:Ljava/lang/Object;

.field final synthetic d:Landroidx/work/impl/k1;

.field e:I


# direct methods
.method constructor <init>(Landroidx/work/impl/k1;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/impl/k1;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/work/impl/k1$d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/work/impl/k1$d;->d:Landroidx/work/impl/k1;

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
    iput-object p1, p0, Landroidx/work/impl/k1$d;->c:Ljava/lang/Object;

    .line 3
    iget p1, p0, Landroidx/work/impl/k1$d;->e:I

    .line 5
    const/high16 v0, -0x80000000

    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Landroidx/work/impl/k1$d;->e:I

    .line 10
    iget-object p1, p0, Landroidx/work/impl/k1$d;->d:Landroidx/work/impl/k1;

    .line 12
    invoke-static {p1, p0}, Landroidx/work/impl/k1;->j(Landroidx/work/impl/k1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
