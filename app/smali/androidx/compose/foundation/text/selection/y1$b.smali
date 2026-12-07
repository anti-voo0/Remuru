.class final Landroidx/compose/foundation/text/selection/y1$b;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "SelectionGestures.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/selection/y1;->i(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/selection/v;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/ui/input/pointer/c;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSelectionGestures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt$awaitSelectionGestures$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,362:1\n88#2:363\n35#2,5:364\n89#2:369\n*S KotlinDebug\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt$awaitSelectionGestures$2\n*L\n117#1:363\n117#1:364,5\n117#1:369\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/input/pointer/c;",
        "",
        "<anonymous>",
        "(Landroidx/compose/ui/input/pointer/c;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitSelectionGestures$2"
    f = "SelectionGestures.kt"
    i = {
        0x0
    }
    l = {
        0x6f,
        0x77,
        0x7a,
        0x7c
    }
    m = "invokeSuspend"
    n = {
        "$this$awaitEachGesture"
    }
    s = {
        "L$0"
    }
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSelectionGestures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt$awaitSelectionGestures$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,362:1\n88#2:363\n35#2,5:364\n89#2:369\n*S KotlinDebug\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt$awaitSelectionGestures$2\n*L\n117#1:363\n117#1:364,5\n117#1:369\n*E\n"
    }
.end annotation


# instance fields
.field b:I

.field private synthetic c:Ljava/lang/Object;

.field final synthetic d:Landroidx/compose/foundation/text/selection/o;

.field final synthetic e:Landroidx/compose/foundation/text/selection/v;

.field final synthetic f:Landroidx/compose/foundation/text/r6;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/selection/o;Landroidx/compose/foundation/text/selection/v;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/selection/o;",
            "Landroidx/compose/foundation/text/selection/v;",
            "Landroidx/compose/foundation/text/r6;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/selection/y1$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/y1$b;->d:Landroidx/compose/foundation/text/selection/o;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/selection/y1$b;->e:Landroidx/compose/foundation/text/selection/v;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/text/selection/y1$b;->f:Landroidx/compose/foundation/text/r6;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 4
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
    new-instance v0, Landroidx/compose/foundation/text/selection/y1$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/y1$b;->d:Landroidx/compose/foundation/text/selection/o;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/y1$b;->e:Landroidx/compose/foundation/text/selection/v;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/text/selection/y1$b;->f:Landroidx/compose/foundation/text/r6;

    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Landroidx/compose/foundation/text/selection/y1$b;-><init>(Landroidx/compose/foundation/text/selection/o;Landroidx/compose/foundation/text/selection/v;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)V

    .line 12
    iput-object p1, v0, Landroidx/compose/foundation/text/selection/y1$b;->c:Ljava/lang/Object;

    .line 14
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/input/pointer/c;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/selection/y1$b;->j(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/selection/y1$b;->b:I

    .line 5
    const/4 v2, 0x4

    .line 6
    const/4 v3, 0x3

    .line 7
    const/4 v4, 0x2

    .line 8
    const/4 v5, 0x1

    .line 9
    if-eqz v1, :cond_3

    .line 11
    if-eq v1, v5, :cond_2

    .line 13
    if-eq v1, v4, :cond_1

    .line 15
    if-eq v1, v3, :cond_1

    .line 17
    if-ne v1, v2, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 22
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    throw p1

    .line 28
    :cond_1
    :goto_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 31
    goto/16 :goto_5

    .line 33
    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/y1$b;->c:Ljava/lang/Object;

    .line 35
    check-cast v1, Landroidx/compose/ui/input/pointer/c;

    .line 37
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 40
    goto :goto_1

    .line 41
    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 44
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/y1$b;->c:Ljava/lang/Object;

    .line 46
    move-object v1, p1

    .line 47
    check-cast v1, Landroidx/compose/ui/input/pointer/c;

    .line 49
    iput-object v1, p0, Landroidx/compose/foundation/text/selection/y1$b;->c:Ljava/lang/Object;

    .line 51
    iput v5, p0, Landroidx/compose/foundation/text/selection/y1$b;->b:I

    .line 53
    invoke-static {v1, p0}, Landroidx/compose/foundation/text/selection/y1;->e(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 56
    move-result-object p1

    .line 57
    if-ne p1, v0, :cond_4

    .line 59
    goto/16 :goto_4

    .line 61
    :cond_4
    :goto_1
    check-cast p1, Landroidx/compose/ui/input/pointer/s;

    .line 63
    iget-object v6, p0, Landroidx/compose/foundation/text/selection/y1$b;->d:Landroidx/compose/foundation/text/selection/o;

    .line 65
    invoke-virtual {v6, p1}, Landroidx/compose/foundation/text/selection/o;->g(Landroidx/compose/ui/input/pointer/s;)V

    .line 68
    invoke-static {p1}, Landroidx/compose/foundation/text/selection/a2;->b(Landroidx/compose/ui/input/pointer/s;)Z

    .line 71
    move-result v6

    .line 72
    const/4 v7, 0x0

    .line 73
    if-eqz v6, :cond_7

    .line 75
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->d()I

    .line 78
    move-result v8

    .line 79
    invoke-static {v8}, Landroidx/compose/ui/input/pointer/x;->o(I)Z

    .line 82
    move-result v8

    .line 83
    if-eqz v8, :cond_7

    .line 85
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 88
    move-result-object v8

    .line 89
    move-object v9, v8

    .line 90
    check-cast v9, Ljava/util/Collection;

    .line 92
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 95
    move-result v9

    .line 96
    const/4 v10, 0x0

    .line 97
    :goto_2
    if-ge v10, v9, :cond_6

    .line 99
    invoke-interface {v8, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 102
    move-result-object v11

    .line 103
    check-cast v11, Landroidx/compose/ui/input/pointer/f0;

    .line 105
    invoke-virtual {v11}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 108
    move-result v11

    .line 109
    if-eqz v11, :cond_5

    .line 111
    goto :goto_3

    .line 112
    :cond_5
    add-int/lit8 v10, v10, 0x1

    .line 114
    goto :goto_2

    .line 115
    :cond_6
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/y1$b;->e:Landroidx/compose/foundation/text/selection/v;

    .line 117
    iget-object v3, p0, Landroidx/compose/foundation/text/selection/y1$b;->d:Landroidx/compose/foundation/text/selection/o;

    .line 119
    iput-object v7, p0, Landroidx/compose/foundation/text/selection/y1$b;->c:Ljava/lang/Object;

    .line 121
    iput v4, p0, Landroidx/compose/foundation/text/selection/y1$b;->b:I

    .line 123
    invoke-static {v1, v2, v3, p1, p0}, Landroidx/compose/foundation/text/selection/y1;->k(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/foundation/text/selection/v;Landroidx/compose/foundation/text/selection/o;Landroidx/compose/ui/input/pointer/s;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 126
    move-result-object p1

    .line 127
    if-ne p1, v0, :cond_9

    .line 129
    goto :goto_4

    .line 130
    :cond_7
    :goto_3
    if-nez v6, :cond_9

    .line 132
    iget-object v4, p0, Landroidx/compose/foundation/text/selection/y1$b;->d:Landroidx/compose/foundation/text/selection/o;

    .line 134
    invoke-virtual {v4}, Landroidx/compose/foundation/text/selection/o;->a()I

    .line 137
    move-result v4

    .line 138
    if-ne v4, v5, :cond_8

    .line 140
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/y1$b;->f:Landroidx/compose/foundation/text/r6;

    .line 142
    iput-object v7, p0, Landroidx/compose/foundation/text/selection/y1$b;->c:Ljava/lang/Object;

    .line 144
    iput v3, p0, Landroidx/compose/foundation/text/selection/y1$b;->b:I

    .line 146
    invoke-static {v1, v2, p1, p0}, Landroidx/compose/foundation/text/selection/y1;->n(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/foundation/text/r6;Landroidx/compose/ui/input/pointer/s;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 149
    move-result-object p1

    .line 150
    if-ne p1, v0, :cond_9

    .line 152
    goto :goto_4

    .line 153
    :cond_8
    iget-object v3, p0, Landroidx/compose/foundation/text/selection/y1$b;->f:Landroidx/compose/foundation/text/r6;

    .line 155
    iget-object v4, p0, Landroidx/compose/foundation/text/selection/y1$b;->d:Landroidx/compose/foundation/text/selection/o;

    .line 157
    invoke-virtual {v4}, Landroidx/compose/foundation/text/selection/o;->a()I

    .line 160
    move-result v4

    .line 161
    iput-object v7, p0, Landroidx/compose/foundation/text/selection/y1$b;->c:Ljava/lang/Object;

    .line 163
    iput v2, p0, Landroidx/compose/foundation/text/selection/y1$b;->b:I

    .line 165
    invoke-static {v1, v3, p1, v4, p0}, Landroidx/compose/foundation/text/selection/y1;->g(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/foundation/text/r6;Landroidx/compose/ui/input/pointer/s;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 168
    move-result-object p1

    .line 169
    if-ne p1, v0, :cond_9

    .line 171
    :goto_4
    return-object v0

    .line 172
    :cond_9
    :goto_5
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 174
    return-object p1
.end method

.method public final j(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/c;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/selection/y1$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/selection/y1$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/selection/y1$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
