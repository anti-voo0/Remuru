.class final Landroidx/room/d3$k;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "InvalidationTracker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/room/d3;->J(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/room/v2;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nInvalidationTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker$syncTriggers$2$1\n+ 2 InvalidationTracker.kt\nandroidx/room/ObservedTableStates\n+ 3 ReentrantLock.kt\nandroidx/room/concurrent/ReentrantLockKt\n*L\n1#1,640:1\n526#2:641\n527#2,21:645\n549#2,8:667\n28#3,3:642\n32#3:666\n*S KotlinDebug\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker$syncTriggers$2$1\n*L\n313#1:641\n313#1:645,21\n313#1:667,8\n313#1:642,3\n313#1:666\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroidx/room/v2;",
        "connection",
        "",
        "<anonymous>",
        "(Landroidx/room/v2;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1"
    f = "InvalidationTracker.kt"
    i = {
        0x0,
        0x1,
        0x1
    }
    l = {
        0x133,
        0x13a
    }
    m = "invokeSuspend"
    n = {
        "connection",
        "this_$iv",
        "$this$withLock$iv$iv"
    }
    s = {
        "L$0",
        "L$0",
        "L$1"
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nInvalidationTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker$syncTriggers$2$1\n+ 2 InvalidationTracker.kt\nandroidx/room/ObservedTableStates\n+ 3 ReentrantLock.kt\nandroidx/room/concurrent/ReentrantLockKt\n*L\n1#1,640:1\n526#2:641\n527#2,21:645\n549#2,8:667\n28#3,3:642\n32#3:666\n*S KotlinDebug\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker$syncTriggers$2$1\n*L\n313#1:641\n313#1:645,21\n313#1:667,8\n313#1:642,3\n313#1:666\n*E\n"
    }
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field synthetic c:Ljava/lang/Object;

.field final synthetic d:Landroidx/room/d3;


# direct methods
.method constructor <init>(Landroidx/room/d3;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/room/d3;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/room/d3$k;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/room/d3$k;->d:Landroidx/room/d3;

    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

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
    new-instance v0, Landroidx/room/d3$k;

    .line 3
    iget-object v1, p0, Landroidx/room/d3$k;->d:Landroidx/room/d3;

    .line 5
    invoke-direct {v0, v1, p2}, Landroidx/room/d3$k;-><init>(Landroidx/room/d3;Lkotlin/coroutines/Continuation;)V

    .line 8
    iput-object p1, v0, Landroidx/room/d3$k;->c:Ljava/lang/Object;

    .line 10
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/room/v2;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/room/d3$k;->j(Landroidx/room/v2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 5
    iget v2, v1, Landroidx/room/d3$k;->b:I

    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x0

    .line 10
    if-eqz v2, :cond_2

    .line 12
    if-eq v2, v3, :cond_1

    .line 14
    if-ne v2, v4, :cond_0

    .line 16
    iget-object v0, v1, Landroidx/room/d3$k;->a:Ljava/lang/Object;

    .line 18
    move-object v2, v0

    .line 19
    check-cast v2, Ljava/util/concurrent/locks/ReentrantLock;

    .line 21
    iget-object v0, v1, Landroidx/room/d3$k;->c:Ljava/lang/Object;

    .line 23
    move-object v3, v0

    .line 24
    check-cast v3, Landroidx/room/x0;

    .line 26
    :try_start_0
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    goto/16 :goto_7

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    goto/16 :goto_8

    .line 34
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 36
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 38
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    throw v0

    .line 42
    :cond_1
    iget-object v2, v1, Landroidx/room/d3$k;->c:Ljava/lang/Object;

    .line 44
    check-cast v2, Landroidx/room/v2;

    .line 46
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 49
    move-object/from16 v6, p1

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 55
    iget-object v2, v1, Landroidx/room/d3$k;->c:Ljava/lang/Object;

    .line 57
    check-cast v2, Landroidx/room/v2;

    .line 59
    iput-object v2, v1, Landroidx/room/d3$k;->c:Ljava/lang/Object;

    .line 61
    iput v3, v1, Landroidx/room/d3$k;->b:I

    .line 63
    invoke-interface {v2, v1}, Landroidx/room/v2;->e(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 66
    move-result-object v6

    .line 67
    if-ne v6, v0, :cond_3

    .line 69
    goto/16 :goto_6

    .line 71
    :cond_3
    :goto_0
    check-cast v6, Ljava/lang/Boolean;

    .line 73
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 76
    move-result v6

    .line 77
    if-eqz v6, :cond_4

    .line 79
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 81
    return-object v0

    .line 82
    :cond_4
    iget-object v6, v1, Landroidx/room/d3$k;->d:Landroidx/room/d3;

    .line 84
    invoke-static {v6}, Landroidx/room/d3;->i(Landroidx/room/d3;)Landroidx/room/x0;

    .line 87
    move-result-object v6

    .line 88
    iget-object v7, v1, Landroidx/room/d3$k;->d:Landroidx/room/d3;

    .line 90
    invoke-static {v6}, Landroidx/room/x0;->c(Landroidx/room/x0;)Ljava/util/concurrent/locks/ReentrantLock;

    .line 93
    move-result-object v8

    .line 94
    invoke-virtual {v8}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 97
    :try_start_1
    invoke-static {v6, v3}, Landroidx/room/x0;->f(Landroidx/room/x0;Z)V

    .line 100
    invoke-static {v6}, Landroidx/room/x0;->a(Landroidx/room/x0;)Ljava/util/concurrent/locks/ReentrantLock;

    .line 103
    move-result-object v9

    .line 104
    invoke-virtual {v9}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 107
    :try_start_2
    invoke-static {v6}, Landroidx/room/x0;->b(Landroidx/room/x0;)Z

    .line 110
    move-result v10

    .line 111
    const/4 v11, 0x0

    .line 112
    if-nez v10, :cond_6

    .line 114
    :cond_5
    move-object v12, v11

    .line 115
    goto :goto_5

    .line 116
    :cond_6
    invoke-static {v6, v5}, Landroidx/room/x0;->g(Landroidx/room/x0;Z)V

    .line 119
    invoke-static {v6}, Landroidx/room/x0;->e(Landroidx/room/x0;)[J

    .line 122
    move-result-object v10

    .line 123
    array-length v10, v10

    .line 124
    new-array v12, v10, [Landroidx/room/x0$a;

    .line 126
    move v13, v5

    .line 127
    move v14, v13

    .line 128
    :goto_1
    if-ge v13, v10, :cond_a

    .line 130
    invoke-static {v6}, Landroidx/room/x0;->e(Landroidx/room/x0;)[J

    .line 133
    move-result-object v15

    .line 134
    aget-wide v16, v15, v13

    .line 136
    const-wide/16 v18, 0x0

    .line 138
    cmp-long v15, v16, v18

    .line 140
    if-lez v15, :cond_7

    .line 142
    move v15, v3

    .line 143
    goto :goto_2

    .line 144
    :cond_7
    move v15, v5

    .line 145
    :goto_2
    invoke-static {v6}, Landroidx/room/x0;->d(Landroidx/room/x0;)[Z

    .line 148
    move-result-object v16

    .line 149
    aget-boolean v3, v16, v13

    .line 151
    if-eq v15, v3, :cond_9

    .line 153
    invoke-static {v6}, Landroidx/room/x0;->d(Landroidx/room/x0;)[Z

    .line 156
    move-result-object v3

    .line 157
    aput-boolean v15, v3, v13

    .line 159
    if-eqz v15, :cond_8

    .line 161
    sget-object v3, Landroidx/room/x0$a;->ADD:Landroidx/room/x0$a;

    .line 163
    :goto_3
    const/4 v14, 0x1

    .line 164
    goto :goto_4

    .line 165
    :catchall_1
    move-exception v0

    .line 166
    goto :goto_a

    .line 167
    :cond_8
    sget-object v3, Landroidx/room/x0$a;->REMOVE:Landroidx/room/x0$a;

    .line 169
    goto :goto_3

    .line 170
    :cond_9
    sget-object v3, Landroidx/room/x0$a;->NO_OP:Landroidx/room/x0$a;

    .line 172
    :goto_4
    aput-object v3, v12, v13
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 174
    add-int/lit8 v13, v13, 0x1

    .line 176
    const/4 v3, 0x1

    .line 177
    goto :goto_1

    .line 178
    :cond_a
    if-eqz v14, :cond_5

    .line 180
    :goto_5
    :try_start_3
    invoke-virtual {v9}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 183
    if-eqz v12, :cond_d

    .line 185
    :try_start_4
    array-length v3, v12

    .line 186
    if-nez v3, :cond_b

    .line 188
    goto :goto_9

    .line 189
    :cond_b
    sget-object v3, Landroidx/room/v2$a;->IMMEDIATE:Landroidx/room/v2$a;

    .line 191
    new-instance v9, Landroidx/room/d3$k$a;

    .line 193
    invoke-direct {v9, v12, v7, v2, v11}, Landroidx/room/d3$k$a;-><init>([Landroidx/room/x0$a;Landroidx/room/d3;Landroidx/room/v2;Lkotlin/coroutines/Continuation;)V

    .line 196
    iput-object v6, v1, Landroidx/room/d3$k;->c:Ljava/lang/Object;

    .line 198
    iput-object v8, v1, Landroidx/room/d3$k;->a:Ljava/lang/Object;

    .line 200
    iput v4, v1, Landroidx/room/d3$k;->b:I

    .line 202
    invoke-interface {v2, v3, v9, v1}, Landroidx/room/v2;->d(Landroidx/room/v2$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 205
    move-result-object v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 206
    if-ne v2, v0, :cond_c

    .line 208
    :goto_6
    return-object v0

    .line 209
    :cond_c
    move-object v3, v6

    .line 210
    move-object v2, v8

    .line 211
    :goto_7
    move-object v8, v2

    .line 212
    move-object v6, v3

    .line 213
    goto :goto_9

    .line 214
    :catchall_2
    move-exception v0

    .line 215
    move-object v3, v6

    .line 216
    move-object v2, v8

    .line 217
    :goto_8
    :try_start_5
    invoke-static {v3, v5}, Landroidx/room/x0;->f(Landroidx/room/x0;Z)V

    .line 220
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 221
    :catchall_3
    move-exception v0

    .line 222
    move-object v8, v2

    .line 223
    goto :goto_b

    .line 224
    :cond_d
    :goto_9
    :try_start_6
    invoke-static {v6, v5}, Landroidx/room/x0;->f(Landroidx/room/x0;Z)V

    .line 227
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 229
    invoke-virtual {v8}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 232
    return-object v0

    .line 233
    :catchall_4
    move-exception v0

    .line 234
    goto :goto_b

    .line 235
    :goto_a
    :try_start_7
    invoke-virtual {v9}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 238
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 239
    :goto_b
    invoke-virtual {v8}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 242
    throw v0
.end method

.method public final j(Landroidx/room/v2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/room/v2;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/room/d3$k;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/room/d3$k;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/room/d3$k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
