.class final Landroidx/paging/o3$b$a;
.super Ljava/lang/Object;
.source "PagingDataPresenter.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/o3$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lkotlinx/coroutines/flow/j;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPagingDataPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter$collectFrom$2$1\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n*L\n1#1,554:1\n33#2,10:555\n*S KotlinDebug\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter$collectFrom$2$1\n*L\n120#1:555,10\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPagingDataPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter$collectFrom$2$1\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n*L\n1#1,554:1\n33#2,10:555\n*S KotlinDebug\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter$collectFrom$2$1\n*L\n120#1:555,10\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/paging/o3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/o3<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/paging/d3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/d3<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/paging/o3;Landroidx/paging/d3;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/o3<",
            "TT;>;",
            "Landroidx/paging/d3<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/paging/o3$b$a;->a:Landroidx/paging/o3;

    .line 3
    iput-object p2, p0, Landroidx/paging/o3$b$a;->b:Landroidx/paging/d3;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroidx/paging/b2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/b2<",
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
    const/4 v0, 0x2

    .line 2
    sget-object v1, Landroidx/paging/t3;->a:Landroidx/paging/t3;

    .line 4
    invoke-virtual {v1, v0}, Landroidx/paging/t3;->a(I)Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    const-string v1, "Collected "

    .line 14
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    move-result-object v0

    .line 24
    const-string v1, "message"

    .line 26
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    :cond_0
    iget-object v0, p0, Landroidx/paging/o3$b$a;->a:Landroidx/paging/o3;

    .line 31
    invoke-static {v0}, Landroidx/paging/o3;->h(Landroidx/paging/o3;)Lkotlin/coroutines/CoroutineContext;

    .line 34
    move-result-object v0

    .line 35
    new-instance v1, Landroidx/paging/o3$b$a$a;

    .line 37
    iget-object v2, p0, Landroidx/paging/o3$b$a;->a:Landroidx/paging/o3;

    .line 39
    iget-object v3, p0, Landroidx/paging/o3$b$a;->b:Landroidx/paging/d3;

    .line 41
    const/4 v4, 0x0

    .line 42
    invoke-direct {v1, p1, v2, v3, v4}, Landroidx/paging/o3$b$a$a;-><init>(Landroidx/paging/b2;Landroidx/paging/o3;Landroidx/paging/d3;Lkotlin/coroutines/Continuation;)V

    .line 45
    invoke-static {v0, v1, p2}, Lkotlinx/coroutines/i;->h(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 48
    move-result-object p1

    .line 49
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 51
    if-ne p1, p2, :cond_1

    .line 53
    return-object p1

    .line 54
    :cond_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    return-object p1
.end method

.method public bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/paging/b2;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/paging/o3$b$a;->a(Landroidx/paging/b2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
