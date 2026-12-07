.class final Landroidx/compose/foundation/gestures/j5$u;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "TapGestureDetector.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/j5;->u(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    value = "SMAP\nTapGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt$waitForLongPress$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,521:1\n88#2:522\n35#2,5:523\n89#2:528\n103#2:529\n35#2,5:530\n104#2:535\n103#2:536\n35#2,5:537\n104#2:542\n*S KotlinDebug\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt$waitForLongPress$2\n*L\n413#1:522\n413#1:523,5\n413#1:528\n425#1:529\n425#1:530,5\n425#1:535\n436#1:536\n436#1:537,5\n436#1:542\n*E\n"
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
    c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForLongPress$2"
    f = "TapGestureDetector.kt"
    i = {
        0x0,
        0x1
    }
    l = {
        0x19c,
        0x1b3
    }
    m = "invokeSuspend"
    n = {
        "$this$withTimeout",
        "$this$withTimeout"
    }
    s = {
        "L$0",
        "L$0"
    }
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTapGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt$waitForLongPress$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,521:1\n88#2:522\n35#2,5:523\n89#2:528\n103#2:529\n35#2,5:530\n104#2:535\n103#2:536\n35#2,5:537\n104#2:542\n*S KotlinDebug\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt$waitForLongPress$2\n*L\n413#1:522\n413#1:523,5\n413#1:528\n425#1:529\n425#1:530,5\n425#1:535\n436#1:536\n436#1:537,5\n436#1:542\n*E\n"
    }
.end annotation


# instance fields
.field b:I

.field private synthetic c:Ljava/lang/Object;

.field final synthetic d:Landroidx/compose/ui/input/pointer/u;

.field final synthetic e:Lkotlin/jvm/internal/Ref$ObjectRef;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Landroidx/compose/foundation/gestures/f3;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/ui/input/pointer/u;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/u;",
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Landroidx/compose/foundation/gestures/f3;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/j5$u;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/j5$u;->d:Landroidx/compose/ui/input/pointer/u;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/j5$u;->e:Lkotlin/jvm/internal/Ref$ObjectRef;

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
    new-instance v0, Landroidx/compose/foundation/gestures/j5$u;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/j5$u;->d:Landroidx/compose/ui/input/pointer/u;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/gestures/j5$u;->e:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 7
    invoke-direct {v0, v1, v2, p2}, Landroidx/compose/foundation/gestures/j5$u;-><init>(Landroidx/compose/ui/input/pointer/u;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;)V

    .line 10
    iput-object p1, v0, Landroidx/compose/foundation/gestures/j5$u;->c:Ljava/lang/Object;

    .line 12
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/j5$u;->j(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/gestures/j5$u;->b:I

    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x0

    .line 8
    if-eqz v1, :cond_2

    .line 10
    if-eq v1, v2, :cond_1

    .line 12
    if-ne v1, v3, :cond_0

    .line 14
    iget-object v1, p0, Landroidx/compose/foundation/gestures/j5$u;->c:Ljava/lang/Object;

    .line 16
    check-cast v1, Landroidx/compose/ui/input/pointer/c;

    .line 18
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 21
    goto/16 :goto_6

    .line 23
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 25
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    throw p1

    .line 31
    :cond_1
    iget-object v1, p0, Landroidx/compose/foundation/gestures/j5$u;->c:Ljava/lang/Object;

    .line 33
    check-cast v1, Landroidx/compose/ui/input/pointer/c;

    .line 35
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 42
    iget-object p1, p0, Landroidx/compose/foundation/gestures/j5$u;->c:Ljava/lang/Object;

    .line 44
    check-cast p1, Landroidx/compose/ui/input/pointer/c;

    .line 46
    :goto_0
    iget-object v1, p0, Landroidx/compose/foundation/gestures/j5$u;->d:Landroidx/compose/ui/input/pointer/u;

    .line 48
    iput-object p1, p0, Landroidx/compose/foundation/gestures/j5$u;->c:Ljava/lang/Object;

    .line 50
    iput v2, p0, Landroidx/compose/foundation/gestures/j5$u;->b:I

    .line 52
    invoke-interface {p1, v1, p0}, Landroidx/compose/ui/input/pointer/c;->W8(Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 55
    move-result-object v1

    .line 56
    if-ne v1, v0, :cond_3

    .line 58
    goto/16 :goto_5

    .line 60
    :cond_3
    move-object v12, v1

    .line 61
    move-object v1, p1

    .line 62
    move-object p1, v12

    .line 63
    :goto_1
    check-cast p1, Landroidx/compose/ui/input/pointer/s;

    .line 65
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 68
    move-result-object v5

    .line 69
    move-object v6, v5

    .line 70
    check-cast v6, Ljava/util/Collection;

    .line 72
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 75
    move-result v6

    .line 76
    move v7, v4

    .line 77
    :goto_2
    if-ge v7, v6, :cond_c

    .line 79
    invoke-interface {v5, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 82
    move-result-object v8

    .line 83
    check-cast v8, Landroidx/compose/ui/input/pointer/f0;

    .line 85
    invoke-static {v8}, Landroidx/compose/ui/input/pointer/t;->d(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 88
    move-result v8

    .line 89
    if-nez v8, :cond_b

    .line 91
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->f()I

    .line 94
    move-result v5

    .line 95
    if-ne v5, v3, :cond_4

    .line 97
    iget-object p1, p0, Landroidx/compose/foundation/gestures/j5$u;->e:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 99
    sget-object v0, Landroidx/compose/foundation/gestures/f3$c;->b:Landroidx/compose/foundation/gestures/f3$c;

    .line 101
    iput-object v0, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 103
    goto/16 :goto_8

    .line 105
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 108
    move-result-object p1

    .line 109
    move-object v5, p1

    .line 110
    check-cast v5, Ljava/util/Collection;

    .line 112
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 115
    move-result v5

    .line 116
    move v6, v4

    .line 117
    :goto_3
    if-ge v6, v5, :cond_7

    .line 119
    invoke-interface {p1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 122
    move-result-object v7

    .line 123
    check-cast v7, Landroidx/compose/ui/input/pointer/f0;

    .line 125
    invoke-virtual {v7}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 128
    move-result v8

    .line 129
    if-nez v8, :cond_6

    .line 131
    invoke-interface {v1}, Landroidx/compose/ui/input/pointer/c;->b()J

    .line 134
    move-result-wide v8

    .line 135
    invoke-interface {v1}, Landroidx/compose/ui/input/pointer/c;->n0()J

    .line 138
    move-result-wide v10

    .line 139
    invoke-static {v7, v8, v9, v10, v11}, Landroidx/compose/ui/input/pointer/t;->j(Landroidx/compose/ui/input/pointer/f0;JJ)Z

    .line 142
    move-result v7

    .line 143
    if-eqz v7, :cond_5

    .line 145
    goto :goto_4

    .line 146
    :cond_5
    add-int/lit8 v6, v6, 0x1

    .line 148
    goto :goto_3

    .line 149
    :cond_6
    :goto_4
    iget-object p1, p0, Landroidx/compose/foundation/gestures/j5$u;->e:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 151
    sget-object v0, Landroidx/compose/foundation/gestures/f3$a;->b:Landroidx/compose/foundation/gestures/f3$a;

    .line 153
    iput-object v0, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 155
    goto :goto_8

    .line 156
    :cond_7
    sget-object p1, Landroidx/compose/ui/input/pointer/u;->Final:Landroidx/compose/ui/input/pointer/u;

    .line 158
    iput-object v1, p0, Landroidx/compose/foundation/gestures/j5$u;->c:Ljava/lang/Object;

    .line 160
    iput v3, p0, Landroidx/compose/foundation/gestures/j5$u;->b:I

    .line 162
    invoke-interface {v1, p1, p0}, Landroidx/compose/ui/input/pointer/c;->W8(Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 165
    move-result-object p1

    .line 166
    if-ne p1, v0, :cond_8

    .line 168
    :goto_5
    return-object v0

    .line 169
    :cond_8
    :goto_6
    check-cast p1, Landroidx/compose/ui/input/pointer/s;

    .line 171
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 174
    move-result-object p1

    .line 175
    move-object v5, p1

    .line 176
    check-cast v5, Ljava/util/Collection;

    .line 178
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 181
    move-result v5

    .line 182
    move v6, v4

    .line 183
    :goto_7
    if-ge v6, v5, :cond_a

    .line 185
    invoke-interface {p1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 188
    move-result-object v7

    .line 189
    check-cast v7, Landroidx/compose/ui/input/pointer/f0;

    .line 191
    invoke-virtual {v7}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 194
    move-result v7

    .line 195
    if-eqz v7, :cond_9

    .line 197
    iget-object p1, p0, Landroidx/compose/foundation/gestures/j5$u;->e:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 199
    sget-object v0, Landroidx/compose/foundation/gestures/f3$a;->b:Landroidx/compose/foundation/gestures/f3$a;

    .line 201
    iput-object v0, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 203
    goto :goto_8

    .line 204
    :cond_9
    add-int/lit8 v6, v6, 0x1

    .line 206
    goto :goto_7

    .line 207
    :cond_a
    move-object p1, v1

    .line 208
    goto/16 :goto_0

    .line 210
    :cond_b
    add-int/lit8 v7, v7, 0x1

    .line 212
    goto/16 :goto_2

    .line 214
    :cond_c
    iget-object v0, p0, Landroidx/compose/foundation/gestures/j5$u;->e:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 216
    new-instance v1, Landroidx/compose/foundation/gestures/f3$b;

    .line 218
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 221
    move-result-object p1

    .line 222
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 225
    move-result-object p1

    .line 226
    check-cast p1, Landroidx/compose/ui/input/pointer/f0;

    .line 228
    invoke-direct {v1, p1}, Landroidx/compose/foundation/gestures/f3$b;-><init>(Landroidx/compose/ui/input/pointer/f0;)V

    .line 231
    iput-object v1, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 233
    :goto_8
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 235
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/j5$u;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/j5$u;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/j5$u;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
