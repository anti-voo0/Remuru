.class final Landroidx/compose/foundation/f$b$a;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "AndroidOverscroll.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/f$b;->invoke(Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    value = "SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1078:1\n231#2,2:1079\n35#2,5:1081\n233#2:1086\n118#2:1087\n35#2,5:1088\n119#2:1093\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1\n*L\n792#1:1079,2\n792#1:1081,5\n792#1:1086\n796#1:1087\n796#1:1088,5\n796#1:1093\n*E\n"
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
    c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1"
    f = "AndroidOverscroll.android.kt"
    i = {
        0x0,
        0x1
    }
    l = {
        0x314,
        0x318
    }
    m = "invokeSuspend"
    n = {
        "$this$awaitEachGesture",
        "$this$awaitEachGesture"
    }
    s = {
        "L$0",
        "L$0"
    }
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1078:1\n231#2,2:1079\n35#2,5:1081\n233#2:1086\n118#2:1087\n35#2,5:1088\n119#2:1093\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1\n*L\n792#1:1079,2\n792#1:1081,5\n792#1:1086\n796#1:1087\n796#1:1088,5\n796#1:1093\n*E\n"
    }
.end annotation


# instance fields
.field b:I

.field private synthetic c:Ljava/lang/Object;

.field final synthetic d:Landroidx/compose/foundation/f;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/f;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/f;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/f$b$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/f$b$a;->d:Landroidx/compose/foundation/f;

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
    new-instance v0, Landroidx/compose/foundation/f$b$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/f$b$a;->d:Landroidx/compose/foundation/f;

    .line 5
    invoke-direct {v0, v1, p2}, Landroidx/compose/foundation/f$b$a;-><init>(Landroidx/compose/foundation/f;Lkotlin/coroutines/Continuation;)V

    .line 8
    iput-object p1, v0, Landroidx/compose/foundation/f$b$a;->c:Ljava/lang/Object;

    .line 10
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/f$b$a;->j(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/f$b$a;->b:I

    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v1, :cond_2

    .line 10
    if-eq v1, v4, :cond_1

    .line 12
    if-ne v1, v2, :cond_0

    .line 14
    iget-object v1, p0, Landroidx/compose/foundation/f$b$a;->c:Ljava/lang/Object;

    .line 16
    check-cast v1, Landroidx/compose/ui/input/pointer/c;

    .line 18
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 21
    move-object v8, p0

    .line 22
    goto :goto_2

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
    iget-object v1, p0, Landroidx/compose/foundation/f$b$a;->c:Ljava/lang/Object;

    .line 33
    check-cast v1, Landroidx/compose/ui/input/pointer/c;

    .line 35
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 38
    move-object v8, p0

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 43
    iget-object p1, p0, Landroidx/compose/foundation/f$b$a;->c:Ljava/lang/Object;

    .line 45
    move-object v5, p1

    .line 46
    check-cast v5, Landroidx/compose/ui/input/pointer/c;

    .line 48
    iput-object v5, p0, Landroidx/compose/foundation/f$b$a;->c:Ljava/lang/Object;

    .line 50
    iput v4, p0, Landroidx/compose/foundation/f$b$a;->b:I

    .line 52
    const/4 v6, 0x0

    .line 53
    const/4 v7, 0x0

    .line 54
    const/4 v9, 0x2

    .line 55
    const/4 v10, 0x0

    .line 56
    move-object v8, p0

    .line 57
    invoke-static/range {v5 .. v10}, Landroidx/compose/foundation/gestures/j5;->f(Landroidx/compose/ui/input/pointer/c;ZLandroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 60
    move-result-object p1

    .line 61
    if-ne p1, v0, :cond_3

    .line 63
    goto :goto_1

    .line 64
    :cond_3
    move-object v1, v5

    .line 65
    :goto_0
    check-cast p1, Landroidx/compose/ui/input/pointer/f0;

    .line 67
    iget-object v5, v8, Landroidx/compose/foundation/f$b$a;->d:Landroidx/compose/foundation/f;

    .line 69
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 72
    move-result-wide v6

    .line 73
    invoke-static {v5, v6, v7}, Landroidx/compose/foundation/f;->b(Landroidx/compose/foundation/f;J)V

    .line 76
    iget-object v5, v8, Landroidx/compose/foundation/f$b$a;->d:Landroidx/compose/foundation/f;

    .line 78
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 81
    move-result-wide v6

    .line 82
    invoke-static {v5, v6, v7}, Landroidx/compose/foundation/f;->c(Landroidx/compose/foundation/f;J)V

    .line 85
    :cond_4
    iput-object v1, v8, Landroidx/compose/foundation/f$b$a;->c:Ljava/lang/Object;

    .line 87
    iput v2, v8, Landroidx/compose/foundation/f$b$a;->b:I

    .line 89
    invoke-static {v1, v3, p0, v4, v3}, Landroidx/compose/ui/input/pointer/c;->x1(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 92
    move-result-object p1

    .line 93
    if-ne p1, v0, :cond_5

    .line 95
    :goto_1
    return-object v0

    .line 96
    :cond_5
    :goto_2
    check-cast p1, Landroidx/compose/ui/input/pointer/s;

    .line 98
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 101
    move-result-object p1

    .line 102
    new-instance v5, Ljava/util/ArrayList;

    .line 104
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 107
    move-result v6

    .line 108
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 111
    move-object v6, p1

    .line 112
    check-cast v6, Ljava/util/Collection;

    .line 114
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 117
    move-result v6

    .line 118
    const/4 v7, 0x0

    .line 119
    move v9, v7

    .line 120
    :goto_3
    if-ge v9, v6, :cond_7

    .line 122
    invoke-interface {p1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 125
    move-result-object v10

    .line 126
    move-object v11, v10

    .line 127
    check-cast v11, Landroidx/compose/ui/input/pointer/f0;

    .line 129
    invoke-virtual {v11}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 132
    move-result v11

    .line 133
    if-eqz v11, :cond_6

    .line 135
    invoke-interface {v5, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 138
    :cond_6
    add-int/lit8 v9, v9, 0x1

    .line 140
    goto :goto_3

    .line 141
    :cond_7
    iget-object p1, v8, Landroidx/compose/foundation/f$b$a;->d:Landroidx/compose/foundation/f;

    .line 143
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 146
    move-result v6

    .line 147
    :goto_4
    if-ge v7, v6, :cond_9

    .line 149
    invoke-interface {v5, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 152
    move-result-object v9

    .line 153
    move-object v10, v9

    .line 154
    check-cast v10, Landroidx/compose/ui/input/pointer/f0;

    .line 156
    invoke-virtual {v10}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 159
    move-result-wide v10

    .line 160
    invoke-static {p1}, Landroidx/compose/foundation/f;->a(Landroidx/compose/foundation/f;)J

    .line 163
    move-result-wide v12

    .line 164
    invoke-static {v10, v11, v12, v13}, Landroidx/compose/ui/input/pointer/e0;->d(JJ)Z

    .line 167
    move-result v10

    .line 168
    if-eqz v10, :cond_8

    .line 170
    goto :goto_5

    .line 171
    :cond_8
    add-int/lit8 v7, v7, 0x1

    .line 173
    goto :goto_4

    .line 174
    :cond_9
    move-object v9, v3

    .line 175
    :goto_5
    check-cast v9, Landroidx/compose/ui/input/pointer/f0;

    .line 177
    if-nez v9, :cond_a

    .line 179
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 182
    move-result-object p1

    .line 183
    move-object v9, p1

    .line 184
    check-cast v9, Landroidx/compose/ui/input/pointer/f0;

    .line 186
    :cond_a
    if-eqz v9, :cond_b

    .line 188
    iget-object p1, v8, Landroidx/compose/foundation/f$b$a;->d:Landroidx/compose/foundation/f;

    .line 190
    invoke-virtual {v9}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 193
    move-result-wide v6

    .line 194
    invoke-static {p1, v6, v7}, Landroidx/compose/foundation/f;->b(Landroidx/compose/foundation/f;J)V

    .line 197
    iget-object p1, v8, Landroidx/compose/foundation/f$b$a;->d:Landroidx/compose/foundation/f;

    .line 199
    invoke-virtual {v9}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 202
    move-result-wide v6

    .line 203
    invoke-static {p1, v6, v7}, Landroidx/compose/foundation/f;->c(Landroidx/compose/foundation/f;J)V

    .line 206
    :cond_b
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 209
    move-result p1

    .line 210
    if-eqz p1, :cond_4

    .line 212
    iget-object p1, v8, Landroidx/compose/foundation/f$b$a;->d:Landroidx/compose/foundation/f;

    .line 214
    const-wide/16 v0, -0x1

    .line 216
    invoke-static {p1, v0, v1}, Landroidx/compose/foundation/f;->b(Landroidx/compose/foundation/f;J)V

    .line 219
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 221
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/f$b$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/f$b$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/f$b$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
