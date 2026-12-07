.class final Landroidx/compose/runtime/composer/linkbuffer/r$b$b;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "SlotTable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/runtime/composer/linkbuffer/r$b;->l()Ljava/util/List;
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
        "-",
        "Ljava/lang/Object;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"
    }
    d2 = {
        "<anonymous>",
        "",
        "Lkotlin/sequences/SequenceScope;",
        ""
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.runtime.composer.linkbuffer.SlotTable$DebugGroup$slots$1"
    f = "SlotTable.kt"
    i = {
        0x0,
        0x0
    }
    l = {
        0x258
    }
    m = "invokeSuspend"
    n = {
        "$this$sequence",
        "address"
    }
    s = {
        "L$0",
        "I$0"
    }
    v = 0x1
.end annotation


# instance fields
.field b:I

.field c:I

.field d:I

.field private synthetic e:Ljava/lang/Object;

.field final synthetic f:Landroidx/compose/runtime/composer/linkbuffer/r$b;

.field final synthetic g:Landroidx/compose/runtime/composer/linkbuffer/r;


# direct methods
.method constructor <init>(Landroidx/compose/runtime/composer/linkbuffer/r$b;Landroidx/compose/runtime/composer/linkbuffer/r;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/composer/linkbuffer/r$b;",
            "Landroidx/compose/runtime/composer/linkbuffer/r;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/runtime/composer/linkbuffer/r$b$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;->f:Landroidx/compose/runtime/composer/linkbuffer/r$b;

    .line 3
    iput-object p2, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;->g:Landroidx/compose/runtime/composer/linkbuffer/r;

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
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;->f:Landroidx/compose/runtime/composer/linkbuffer/r$b;

    .line 5
    iget-object v2, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;->g:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 7
    invoke-direct {v0, v1, v2, p2}, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;-><init>(Landroidx/compose/runtime/composer/linkbuffer/r$b;Landroidx/compose/runtime/composer/linkbuffer/r;Lkotlin/coroutines/Continuation;)V

    .line 10
    iput-object p1, v0, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;->e:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;->j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;->d:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;->c:I

    .line 12
    iget v3, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;->b:I

    .line 14
    iget-object v4, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;->e:Ljava/lang/Object;

    .line 16
    check-cast v4, Lkotlin/sequences/SequenceScope;

    .line 18
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 24
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    throw p1

    .line 30
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 33
    iget-object p1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;->e:Ljava/lang/Object;

    .line 35
    check-cast p1, Lkotlin/sequences/SequenceScope;

    .line 37
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;->f:Landroidx/compose/runtime/composer/linkbuffer/r$b;

    .line 39
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->k()Landroidx/compose/runtime/composer/linkbuffer/r$c;

    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/r$c;->a()I

    .line 46
    move-result v3

    .line 47
    iget-object v4, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;->f:Landroidx/compose/runtime/composer/linkbuffer/r$b;

    .line 49
    invoke-virtual {v4}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->d()I

    .line 52
    move-result v4

    .line 53
    invoke-static {v4}, Landroidx/compose/runtime/composer/linkbuffer/f;->i(I)I

    .line 56
    move-result v4

    .line 57
    add-int/2addr v4, v3

    .line 58
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/r$c;->b()I

    .line 61
    move-result v1

    .line 62
    move v3, v4

    .line 63
    move-object v4, p1

    .line 64
    :goto_0
    if-ge v3, v1, :cond_3

    .line 66
    iget-object p1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;->g:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 68
    invoke-static {p1}, Landroidx/compose/runtime/composer/linkbuffer/r;->Y(Landroidx/compose/runtime/composer/linkbuffer/r;)[Ljava/lang/Object;

    .line 71
    move-result-object p1

    .line 72
    aget-object p1, p1, v3

    .line 74
    iput-object v4, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;->e:Ljava/lang/Object;

    .line 76
    iput v3, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;->b:I

    .line 78
    iput v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;->c:I

    .line 80
    iput v2, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;->d:I

    .line 82
    invoke-virtual {v4, p1, p0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 85
    move-result-object p1

    .line 86
    if-ne p1, v0, :cond_2

    .line 88
    return-object v0

    .line 89
    :cond_2
    :goto_1
    add-int/2addr v3, v2

    .line 90
    goto :goto_0

    .line 91
    :cond_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 93
    return-object p1
.end method

.method public final j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/sequences/SequenceScope<",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
