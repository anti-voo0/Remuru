.class final Landroidx/compose/runtime/composer/linkbuffer/r$e;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "SlotTable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/runtime/composer/linkbuffer/r;->a1()Ljava/lang/Object;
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
        "Landroidx/compose/runtime/composer/linkbuffer/r$b;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$toDebugTree$1\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n+ 3 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 4 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n*L\n1#1,1271:1\n314#2:1272\n494#3,5:1273\n500#3:1279\n949#4:1278\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$toDebugTree$1\n*L\n585#1:1272\n585#1:1273,5\n585#1:1279\n585#1:1278\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u0003*\u000c\u0012\u0008\u0012\u00060\u0001R\u00020\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Lkotlin/sequences/SequenceScope;",
        "Landroidx/compose/runtime/composer/linkbuffer/r$b;",
        "Landroidx/compose/runtime/composer/linkbuffer/r;",
        "",
        "<anonymous>",
        "(Lkotlin/sequences/SequenceScope;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.runtime.composer.linkbuffer.SlotTable$toDebugTree$1"
    f = "SlotTable.kt"
    i = {
        0x0,
        0x0,
        0x0
    }
    l = {
        0x249
    }
    m = "invokeSuspend"
    n = {
        "$this$sequence",
        "groups$iv$iv",
        "current$iv$iv"
    }
    s = {
        "L$0",
        "L$2",
        "I$0"
    }
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$toDebugTree$1\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n+ 3 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 4 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n*L\n1#1,1271:1\n314#2:1272\n494#3,5:1273\n500#3:1279\n949#4:1278\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$toDebugTree$1\n*L\n585#1:1272\n585#1:1273,5\n585#1:1279\n585#1:1278\n*E\n"
    }
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:I

.field e:I

.field private synthetic f:Ljava/lang/Object;

.field final synthetic g:Landroidx/compose/runtime/composer/linkbuffer/r;


# direct methods
.method constructor <init>(Landroidx/compose/runtime/composer/linkbuffer/r;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/composer/linkbuffer/r;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/runtime/composer/linkbuffer/r$e;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$e;->g:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/r$e;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$e;->g:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 5
    invoke-direct {v0, v1, p2}, Landroidx/compose/runtime/composer/linkbuffer/r$e;-><init>(Landroidx/compose/runtime/composer/linkbuffer/r;Lkotlin/coroutines/Continuation;)V

    .line 8
    iput-object p1, v0, Landroidx/compose/runtime/composer/linkbuffer/r$e;->f:Ljava/lang/Object;

    .line 10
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/r$e;->j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$e;->e:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$e;->d:I

    .line 12
    iget-object v3, p0, Landroidx/compose/runtime/composer/linkbuffer/r$e;->c:Ljava/lang/Object;

    .line 14
    check-cast v3, [I

    .line 16
    iget-object v4, p0, Landroidx/compose/runtime/composer/linkbuffer/r$e;->b:Ljava/lang/Object;

    .line 18
    check-cast v4, Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 20
    iget-object v5, p0, Landroidx/compose/runtime/composer/linkbuffer/r$e;->f:Ljava/lang/Object;

    .line 22
    check-cast v5, Lkotlin/sequences/SequenceScope;

    .line 24
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 30
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 32
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    throw p1

    .line 36
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 39
    iget-object p1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$e;->f:Ljava/lang/Object;

    .line 41
    check-cast p1, Lkotlin/sequences/SequenceScope;

    .line 43
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$e;->g:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 45
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/r;->x0()I

    .line 48
    move-result v3

    .line 49
    iget-object v4, p0, Landroidx/compose/runtime/composer/linkbuffer/r$e;->g:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 51
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 58
    move-result-object v1

    .line 59
    move v5, v3

    .line 60
    move-object v3, v1

    .line 61
    move v1, v5

    .line 62
    move-object v5, p1

    .line 63
    :goto_0
    if-ltz v1, :cond_3

    .line 65
    new-instance p1, Landroidx/compose/runtime/composer/linkbuffer/r$b;

    .line 67
    invoke-direct {p1, v4, v1}, Landroidx/compose/runtime/composer/linkbuffer/r$b;-><init>(Landroidx/compose/runtime/composer/linkbuffer/r;I)V

    .line 70
    iput-object v5, p0, Landroidx/compose/runtime/composer/linkbuffer/r$e;->f:Ljava/lang/Object;

    .line 72
    iput-object v4, p0, Landroidx/compose/runtime/composer/linkbuffer/r$e;->b:Ljava/lang/Object;

    .line 74
    iput-object v3, p0, Landroidx/compose/runtime/composer/linkbuffer/r$e;->c:Ljava/lang/Object;

    .line 76
    iput v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$e;->d:I

    .line 78
    iput v2, p0, Landroidx/compose/runtime/composer/linkbuffer/r$e;->e:I

    .line 80
    invoke-virtual {v5, p1, p0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 83
    move-result-object p1

    .line 84
    if-ne p1, v0, :cond_2

    .line 86
    return-object v0

    .line 87
    :cond_2
    :goto_1
    add-int/2addr v1, v2

    .line 88
    aget v1, v3, v1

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
            "-",
            "Landroidx/compose/runtime/composer/linkbuffer/r$b;",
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/r$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/runtime/composer/linkbuffer/r$e;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/r$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
