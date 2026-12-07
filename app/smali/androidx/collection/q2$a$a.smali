.class final Landroidx/collection/q2$a$a;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "OrderedScatterSet.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/collection/q2$a;-><init>(Landroidx/collection/q2;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlin/sequences/SequenceScope<",
        "-TE;>;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nOrderedScatterSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderedScatterSet.kt\nandroidx/collection/MutableOrderedSetWrapper$iterator$1$iterator$1\n+ 2 OrderedScatterSet.kt\nandroidx/collection/OrderedScatterSet\n+ 3 SieveCache.kt\nandroidx/collection/SieveCacheKt\n*L\n1#1,1511:1\n255#2,6:1512\n261#2,4:1519\n1123#3:1518\n*S KotlinDebug\n*F\n+ 1 OrderedScatterSet.kt\nandroidx/collection/MutableOrderedSetWrapper$iterator$1$iterator$1\n*L\n1487#1:1512,6\n1487#1:1519,4\n1487#1:1518\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\u0008\u0000\u0010\u0002*\u0008\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"
    }
    d2 = {
        "<anonymous>",
        "",
        "E",
        "Lkotlin/sequences/SequenceScope;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.collection.MutableOrderedSetWrapper$iterator$1$iterator$1"
    f = "OrderedScatterSet.kt"
    i = {
        0x0,
        0x0,
        0x0
    }
    l = {
        0x5d1
    }
    m = "invokeSuspend"
    n = {
        "$this$iterator",
        "nodes$iv",
        "previousNode$iv"
    }
    s = {
        "L$0",
        "L$3",
        "I$0"
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nOrderedScatterSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderedScatterSet.kt\nandroidx/collection/MutableOrderedSetWrapper$iterator$1$iterator$1\n+ 2 OrderedScatterSet.kt\nandroidx/collection/OrderedScatterSet\n+ 3 SieveCache.kt\nandroidx/collection/SieveCacheKt\n*L\n1#1,1511:1\n255#2,6:1512\n261#2,4:1519\n1123#3:1518\n*S KotlinDebug\n*F\n+ 1 OrderedScatterSet.kt\nandroidx/collection/MutableOrderedSetWrapper$iterator$1$iterator$1\n*L\n1487#1:1512,6\n1487#1:1519,4\n1487#1:1518\n*E\n"
    }
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:Ljava/lang/Object;

.field e:I

.field f:I

.field private synthetic g:Ljava/lang/Object;

.field final synthetic h:Landroidx/collection/q2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/q2<",
            "TE;>;"
        }
    .end annotation
.end field

.field final synthetic i:Landroidx/collection/q2$a;


# direct methods
.method constructor <init>(Landroidx/collection/q2;Landroidx/collection/q2$a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/q2<",
            "TE;>;",
            "Landroidx/collection/q2$a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/collection/q2$a$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/collection/q2$a$a;->h:Landroidx/collection/q2;

    .line 3
    iput-object p2, p0, Landroidx/collection/q2$a$a;->i:Landroidx/collection/q2$a;

    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/collection/q2$a$a;

    .line 3
    iget-object v1, p0, Landroidx/collection/q2$a$a;->h:Landroidx/collection/q2;

    .line 5
    iget-object v2, p0, Landroidx/collection/q2$a$a;->i:Landroidx/collection/q2$a;

    .line 7
    invoke-direct {v0, v1, v2, p2}, Landroidx/collection/q2$a$a;-><init>(Landroidx/collection/q2;Landroidx/collection/q2$a;Lkotlin/coroutines/Continuation;)V

    .line 10
    iput-object p1, v0, Landroidx/collection/q2$a$a;->g:Ljava/lang/Object;

    .line 12
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlin/sequences/SequenceScope;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/collection/q2$a$a;->j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/collection/q2$a$a;->f:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    iget v1, p0, Landroidx/collection/q2$a$a;->e:I

    .line 12
    iget-object v3, p0, Landroidx/collection/q2$a$a;->d:Ljava/lang/Object;

    .line 14
    check-cast v3, [J

    .line 16
    iget-object v4, p0, Landroidx/collection/q2$a$a;->c:Ljava/lang/Object;

    .line 18
    check-cast v4, Landroidx/collection/q2;

    .line 20
    iget-object v5, p0, Landroidx/collection/q2$a$a;->b:Ljava/lang/Object;

    .line 22
    check-cast v5, Landroidx/collection/q2$a;

    .line 24
    iget-object v6, p0, Landroidx/collection/q2$a$a;->g:Ljava/lang/Object;

    .line 26
    check-cast v6, Lkotlin/sequences/SequenceScope;

    .line 28
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 34
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 36
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 39
    throw p1

    .line 40
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 43
    iget-object p1, p0, Landroidx/collection/q2$a$a;->g:Ljava/lang/Object;

    .line 45
    check-cast p1, Lkotlin/sequences/SequenceScope;

    .line 47
    iget-object v1, p0, Landroidx/collection/q2$a$a;->h:Landroidx/collection/q2;

    .line 49
    invoke-static {v1}, Landroidx/collection/q2;->e(Landroidx/collection/q2;)Landroidx/collection/p2;

    .line 52
    move-result-object v1

    .line 53
    iget-object v3, p0, Landroidx/collection/q2$a$a;->i:Landroidx/collection/q2$a;

    .line 55
    iget-object v4, p0, Landroidx/collection/q2$a$a;->h:Landroidx/collection/q2;

    .line 57
    iget-object v5, v1, Landroidx/collection/d3;->c:[J

    .line 59
    iget v1, v1, Landroidx/collection/d3;->e:I

    .line 61
    move-object v6, v5

    .line 62
    move-object v5, v3

    .line 63
    move-object v3, v6

    .line 64
    move-object v6, p1

    .line 65
    :goto_0
    const p1, 0x7fffffff

    .line 68
    if-eq v1, p1, :cond_3

    .line 70
    aget-wide v7, v3, v1

    .line 72
    const/16 p1, 0x1f

    .line 74
    shr-long/2addr v7, p1

    .line 75
    const-wide/32 v9, 0x7fffffff

    .line 78
    and-long/2addr v7, v9

    .line 79
    long-to-int p1, v7

    .line 80
    invoke-virtual {v5, v1}, Landroidx/collection/q2$a;->c(I)V

    .line 83
    invoke-static {v4}, Landroidx/collection/q2;->e(Landroidx/collection/q2;)Landroidx/collection/p2;

    .line 86
    move-result-object v7

    .line 87
    iget-object v7, v7, Landroidx/collection/d3;->b:[Ljava/lang/Object;

    .line 89
    aget-object v1, v7, v1

    .line 91
    iput-object v6, p0, Landroidx/collection/q2$a$a;->g:Ljava/lang/Object;

    .line 93
    iput-object v5, p0, Landroidx/collection/q2$a$a;->b:Ljava/lang/Object;

    .line 95
    iput-object v4, p0, Landroidx/collection/q2$a$a;->c:Ljava/lang/Object;

    .line 97
    iput-object v3, p0, Landroidx/collection/q2$a$a;->d:Ljava/lang/Object;

    .line 99
    iput p1, p0, Landroidx/collection/q2$a$a;->e:I

    .line 101
    iput v2, p0, Landroidx/collection/q2$a$a;->f:I

    .line 103
    invoke-virtual {v6, v1, p0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 106
    move-result-object v1

    .line 107
    if-ne v1, v0, :cond_2

    .line 109
    return-object v0

    .line 110
    :cond_2
    move v1, p1

    .line 111
    goto :goto_0

    .line 112
    :cond_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 114
    return-object p1
.end method

.method public final j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/sequences/SequenceScope<",
            "-TE;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/collection/q2$a$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/collection/q2$a$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/collection/q2$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
