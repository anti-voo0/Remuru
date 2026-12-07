.class final Landroidx/compose/animation/core/l2$c$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "Transition.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/core/l2$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/r0;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState$animateTo$2$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,2188:1\n116#2,11:2189\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState$animateTo$2$1\n*L\n618#1:2189,11\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Lkotlinx/coroutines/r0;",
        "",
        "<anonymous>",
        "(Lkotlinx/coroutines/r0;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.animation.core.SeekableTransitionState$animateTo$2$1"
    f = "Transition.kt"
    i = {
        0x0
    }
    l = {
        0x892,
        0x26c,
        0x26e,
        0x2a4,
        0x2a6
    }
    m = "invokeSuspend"
    n = {
        "$this$withLock_u24default$iv"
    }
    s = {
        "L$0"
    }
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState$animateTo$2$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,2188:1\n116#2,11:2189\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState$animateTo$2$1\n*L\n618#1:2189,11\n*E\n"
    }
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:I

.field final synthetic d:Landroidx/compose/animation/core/l2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/l2<",
            "TS;>;"
        }
    .end annotation
.end field

.field final synthetic e:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TS;"
        }
    .end annotation
.end field

.field final synthetic f:Landroidx/compose/animation/core/n3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n3<",
            "TS;>;"
        }
    .end annotation
.end field

.field final synthetic g:Landroidx/compose/animation/core/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/animation/core/l2;Ljava/lang/Object;Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/z0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/l2<",
            "TS;>;TS;",
            "Landroidx/compose/animation/core/n3<",
            "TS;>;",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/animation/core/l2$c$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 3
    iput-object p2, p0, Landroidx/compose/animation/core/l2$c$a;->e:Ljava/lang/Object;

    .line 5
    iput-object p3, p0, Landroidx/compose/animation/core/l2$c$a;->f:Landroidx/compose/animation/core/n3;

    .line 7
    iput-object p4, p0, Landroidx/compose/animation/core/l2$c$a;->g:Landroidx/compose/animation/core/z0;

    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Landroidx/compose/animation/core/l2$c$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 5
    iget-object v2, p0, Landroidx/compose/animation/core/l2$c$a;->e:Ljava/lang/Object;

    .line 7
    iget-object v3, p0, Landroidx/compose/animation/core/l2$c$a;->f:Landroidx/compose/animation/core/n3;

    .line 9
    iget-object v4, p0, Landroidx/compose/animation/core/l2$c$a;->g:Landroidx/compose/animation/core/z0;

    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/compose/animation/core/l2$c$a;-><init>(Landroidx/compose/animation/core/l2;Ljava/lang/Object;Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/z0;Lkotlin/coroutines/Continuation;)V

    .line 15
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/animation/core/l2$c$a;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 5
    iget v2, v1, Landroidx/compose/animation/core/l2$c$a;->c:I

    .line 7
    const/4 v3, 0x5

    .line 8
    const/4 v4, 0x4

    .line 9
    const/4 v5, 0x3

    .line 10
    const/4 v6, 0x2

    .line 11
    const/4 v7, 0x1

    .line 12
    const-wide/16 v8, 0x0

    .line 14
    const/4 v10, 0x0

    .line 15
    const/4 v11, 0x0

    .line 16
    if-eqz v2, :cond_5

    .line 18
    if-eq v2, v7, :cond_4

    .line 20
    if-eq v2, v6, :cond_3

    .line 22
    if-eq v2, v5, :cond_2

    .line 24
    if-eq v2, v4, :cond_1

    .line 26
    if-ne v2, v3, :cond_0

    .line 28
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 31
    goto/16 :goto_a

    .line 33
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 35
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 37
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 40
    throw v0

    .line 41
    :cond_1
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 44
    goto/16 :goto_8

    .line 46
    :cond_2
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 49
    goto/16 :goto_2

    .line 51
    :cond_3
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 54
    goto/16 :goto_1

    .line 56
    :cond_4
    iget-object v2, v1, Landroidx/compose/animation/core/l2$c$a;->b:Ljava/lang/Object;

    .line 58
    check-cast v2, Landroidx/compose/animation/core/l2;

    .line 60
    iget-object v7, v1, Landroidx/compose/animation/core/l2$c$a;->a:Ljava/lang/Object;

    .line 62
    check-cast v7, Lkotlinx/coroutines/sync/a;

    .line 64
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 67
    goto :goto_0

    .line 68
    :cond_5
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 71
    iget-object v2, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 73
    invoke-virtual {v2}, Landroidx/compose/animation/core/l2;->b()Ljava/lang/Object;

    .line 76
    move-result-object v2

    .line 77
    iget-object v12, v1, Landroidx/compose/animation/core/l2$c$a;->e:Ljava/lang/Object;

    .line 79
    invoke-static {v12, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 82
    move-result v12

    .line 83
    if-nez v12, :cond_6

    .line 85
    iget-object v12, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 87
    invoke-static {v12}, Landroidx/compose/animation/core/l2;->t(Landroidx/compose/animation/core/l2;)V

    .line 90
    iget-object v12, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 92
    invoke-static {v12, v10}, Landroidx/compose/animation/core/l2;->x(Landroidx/compose/animation/core/l2;F)V

    .line 95
    iget-object v12, v1, Landroidx/compose/animation/core/l2$c$a;->f:Landroidx/compose/animation/core/n3;

    .line 97
    iget-object v13, v1, Landroidx/compose/animation/core/l2$c$a;->e:Ljava/lang/Object;

    .line 99
    invoke-virtual {v12, v13}, Landroidx/compose/animation/core/n3;->c0(Ljava/lang/Object;)V

    .line 102
    iget-object v12, v1, Landroidx/compose/animation/core/l2$c$a;->f:Landroidx/compose/animation/core/n3;

    .line 104
    invoke-virtual {v12, v8, v9}, Landroidx/compose/animation/core/n3;->T(J)V

    .line 107
    iget-object v12, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 109
    invoke-virtual {v12, v2}, Landroidx/compose/animation/core/l2;->d(Ljava/lang/Object;)V

    .line 112
    iget-object v2, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 114
    iget-object v12, v1, Landroidx/compose/animation/core/l2$c$a;->e:Ljava/lang/Object;

    .line 116
    invoke-virtual {v2, v12}, Landroidx/compose/animation/core/l2;->f(Ljava/lang/Object;)V

    .line 119
    :cond_6
    iget-object v2, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 121
    invoke-virtual {v2}, Landroidx/compose/animation/core/l2;->K()Lkotlinx/coroutines/sync/a;

    .line 124
    move-result-object v2

    .line 125
    iget-object v12, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 127
    iput-object v2, v1, Landroidx/compose/animation/core/l2$c$a;->a:Ljava/lang/Object;

    .line 129
    iput-object v12, v1, Landroidx/compose/animation/core/l2$c$a;->b:Ljava/lang/Object;

    .line 131
    iput v7, v1, Landroidx/compose/animation/core/l2$c$a;->c:I

    .line 133
    invoke-interface {v2, v11, v1}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 136
    move-result-object v7

    .line 137
    if-ne v7, v0, :cond_7

    .line 139
    goto/16 :goto_9

    .line 141
    :cond_7
    move-object v7, v2

    .line 142
    move-object v2, v12

    .line 143
    :goto_0
    :try_start_0
    invoke-virtual {v2}, Landroidx/compose/animation/core/l2;->I()Ljava/lang/Object;

    .line 146
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 147
    invoke-interface {v7, v11}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 150
    iget-object v7, v1, Landroidx/compose/animation/core/l2$c$a;->e:Ljava/lang/Object;

    .line 152
    invoke-static {v7, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 155
    move-result v2

    .line 156
    if-nez v2, :cond_9

    .line 158
    iget-object v2, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 160
    iput-object v11, v1, Landroidx/compose/animation/core/l2$c$a;->a:Ljava/lang/Object;

    .line 162
    iput-object v11, v1, Landroidx/compose/animation/core/l2$c$a;->b:Ljava/lang/Object;

    .line 164
    iput v6, v1, Landroidx/compose/animation/core/l2$c$a;->c:I

    .line 166
    invoke-static {v2, v1}, Landroidx/compose/animation/core/l2;->m(Landroidx/compose/animation/core/l2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 169
    move-result-object v2

    .line 170
    if-ne v2, v0, :cond_8

    .line 172
    goto/16 :goto_9

    .line 174
    :cond_8
    :goto_1
    iget-object v2, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 176
    iput v5, v1, Landroidx/compose/animation/core/l2$c$a;->c:I

    .line 178
    invoke-static {v2, v1}, Landroidx/compose/animation/core/l2;->A(Landroidx/compose/animation/core/l2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 181
    move-result-object v2

    .line 182
    if-ne v2, v0, :cond_9

    .line 184
    goto/16 :goto_9

    .line 186
    :cond_9
    :goto_2
    iget-object v2, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 188
    invoke-virtual {v2}, Landroidx/compose/animation/core/l2;->a()Ljava/lang/Object;

    .line 191
    move-result-object v2

    .line 192
    iget-object v5, v1, Landroidx/compose/animation/core/l2$c$a;->e:Ljava/lang/Object;

    .line 194
    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 197
    move-result v2

    .line 198
    if-nez v2, :cond_18

    .line 200
    iget-object v2, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 202
    invoke-virtual {v2}, Landroidx/compose/animation/core/l2;->L()F

    .line 205
    move-result v2

    .line 206
    const/high16 v5, 0x3f800000    # 1.0f

    .line 208
    cmpg-float v2, v2, v5

    .line 210
    if-gez v2, :cond_15

    .line 212
    iget-object v2, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 214
    invoke-static {v2}, Landroidx/compose/animation/core/l2;->p(Landroidx/compose/animation/core/l2;)Landroidx/compose/animation/core/l2$b;

    .line 217
    move-result-object v2

    .line 218
    iget-object v6, v1, Landroidx/compose/animation/core/l2$c$a;->g:Landroidx/compose/animation/core/z0;

    .line 220
    if-eqz v6, :cond_a

    .line 222
    sget-object v7, Lkotlin/jvm/internal/FloatCompanionObject;->a:Lkotlin/jvm/internal/FloatCompanionObject;

    .line 224
    invoke-static {v7}, Landroidx/compose/animation/core/v4;->P(Lkotlin/jvm/internal/FloatCompanionObject;)Landroidx/compose/animation/core/b4;

    .line 227
    move-result-object v7

    .line 228
    invoke-interface {v6, v7}, Landroidx/compose/animation/core/z0;->a(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/a5;

    .line 231
    move-result-object v6

    .line 232
    goto :goto_3

    .line 233
    :cond_a
    move-object v6, v11

    .line 234
    :goto_3
    if-eqz v2, :cond_b

    .line 236
    invoke-virtual {v2}, Landroidx/compose/animation/core/l2$b;->a()Landroidx/compose/animation/core/w4;

    .line 239
    move-result-object v7

    .line 240
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 243
    move-result v7

    .line 244
    if-nez v7, :cond_15

    .line 246
    :cond_b
    if-eqz v2, :cond_c

    .line 248
    invoke-virtual {v2}, Landroidx/compose/animation/core/l2$b;->a()Landroidx/compose/animation/core/w4;

    .line 251
    move-result-object v7

    .line 252
    move-object v12, v7

    .line 253
    goto :goto_4

    .line 254
    :cond_c
    move-object v12, v11

    .line 255
    :goto_4
    if-eqz v12, :cond_e

    .line 257
    invoke-virtual {v2}, Landroidx/compose/animation/core/l2$b;->e()J

    .line 260
    move-result-wide v13

    .line 261
    invoke-virtual {v2}, Landroidx/compose/animation/core/l2$b;->f()Landroidx/compose/animation/core/r;

    .line 264
    move-result-object v15

    .line 265
    invoke-static {}, Landroidx/compose/animation/core/l2;->o()Landroidx/compose/animation/core/l2$a;

    .line 268
    move-result-object v5

    .line 269
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 272
    invoke-static {}, Landroidx/compose/animation/core/l2;->r()Landroidx/compose/animation/core/r;

    .line 275
    move-result-object v16

    .line 276
    invoke-virtual {v2}, Landroidx/compose/animation/core/l2$b;->d()Landroidx/compose/animation/core/r;

    .line 279
    move-result-object v5

    .line 280
    if-nez v5, :cond_d

    .line 282
    invoke-static {}, Landroidx/compose/animation/core/l2;->o()Landroidx/compose/animation/core/l2$a;

    .line 285
    move-result-object v5

    .line 286
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 289
    invoke-static {}, Landroidx/compose/animation/core/l2;->s()Landroidx/compose/animation/core/r;

    .line 292
    move-result-object v5

    .line 293
    :cond_d
    move-object/from16 v17, v5

    .line 295
    invoke-interface/range {v12 .. v17}, Landroidx/compose/animation/core/w4;->g(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;

    .line 298
    move-result-object v5

    .line 299
    check-cast v5, Landroidx/compose/animation/core/r;

    .line 301
    goto :goto_6

    .line 302
    :cond_e
    if-eqz v2, :cond_12

    .line 304
    invoke-virtual {v2}, Landroidx/compose/animation/core/l2$b;->e()J

    .line 307
    move-result-wide v12

    .line 308
    cmp-long v7, v12, v8

    .line 310
    if-nez v7, :cond_f

    .line 312
    goto :goto_5

    .line 313
    :cond_f
    invoke-virtual {v2}, Landroidx/compose/animation/core/l2$b;->c()J

    .line 316
    move-result-wide v12

    .line 317
    const-wide/high16 v14, -0x8000000000000000L

    .line 319
    cmp-long v7, v12, v14

    .line 321
    if-nez v7, :cond_10

    .line 323
    iget-object v7, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 325
    invoke-virtual {v7}, Landroidx/compose/animation/core/l2;->N()J

    .line 328
    move-result-wide v12

    .line 329
    :cond_10
    long-to-float v7, v12

    .line 330
    const v12, 0x4e6e6b28    # 1.0E9f

    .line 333
    div-float/2addr v7, v12

    .line 334
    cmpg-float v12, v7, v10

    .line 336
    if-gtz v12, :cond_11

    .line 338
    invoke-static {}, Landroidx/compose/animation/core/l2;->o()Landroidx/compose/animation/core/l2$a;

    .line 341
    move-result-object v5

    .line 342
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 345
    invoke-static {}, Landroidx/compose/animation/core/l2;->s()Landroidx/compose/animation/core/r;

    .line 348
    move-result-object v5

    .line 349
    goto :goto_6

    .line 350
    :cond_11
    new-instance v12, Landroidx/compose/animation/core/r;

    .line 352
    div-float/2addr v5, v7

    .line 353
    invoke-direct {v12, v5}, Landroidx/compose/animation/core/r;-><init>(F)V

    .line 356
    move-object v5, v12

    .line 357
    goto :goto_6

    .line 358
    :cond_12
    :goto_5
    invoke-static {}, Landroidx/compose/animation/core/l2;->o()Landroidx/compose/animation/core/l2$a;

    .line 361
    move-result-object v5

    .line 362
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 365
    invoke-static {}, Landroidx/compose/animation/core/l2;->s()Landroidx/compose/animation/core/r;

    .line 368
    move-result-object v5

    .line 369
    :goto_6
    if-nez v2, :cond_13

    .line 371
    new-instance v2, Landroidx/compose/animation/core/l2$b;

    .line 373
    invoke-direct {v2}, Landroidx/compose/animation/core/l2$b;-><init>()V

    .line 376
    :cond_13
    invoke-virtual {v2, v6}, Landroidx/compose/animation/core/l2$b;->i(Landroidx/compose/animation/core/w4;)V

    .line 379
    const/4 v7, 0x0

    .line 380
    invoke-virtual {v2, v7}, Landroidx/compose/animation/core/l2$b;->k(Z)V

    .line 383
    iget-object v12, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 385
    invoke-virtual {v12}, Landroidx/compose/animation/core/l2;->L()F

    .line 388
    move-result v12

    .line 389
    invoke-virtual {v2, v12}, Landroidx/compose/animation/core/l2$b;->p(F)V

    .line 392
    invoke-virtual {v2}, Landroidx/compose/animation/core/l2$b;->f()Landroidx/compose/animation/core/r;

    .line 395
    move-result-object v12

    .line 396
    iget-object v13, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 398
    invoke-virtual {v13}, Landroidx/compose/animation/core/l2;->L()F

    .line 401
    move-result v13

    .line 402
    invoke-virtual {v12, v7, v13}, Landroidx/compose/animation/core/r;->e(IF)V

    .line 405
    iget-object v7, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 407
    invoke-virtual {v7}, Landroidx/compose/animation/core/l2;->N()J

    .line 410
    move-result-wide v12

    .line 411
    invoke-virtual {v2, v12, v13}, Landroidx/compose/animation/core/l2$b;->l(J)V

    .line 414
    invoke-virtual {v2, v8, v9}, Landroidx/compose/animation/core/l2$b;->n(J)V

    .line 417
    invoke-virtual {v2, v5}, Landroidx/compose/animation/core/l2$b;->m(Landroidx/compose/animation/core/r;)V

    .line 420
    if-eqz v6, :cond_14

    .line 422
    invoke-virtual {v2}, Landroidx/compose/animation/core/l2$b;->f()Landroidx/compose/animation/core/r;

    .line 425
    move-result-object v7

    .line 426
    invoke-static {}, Landroidx/compose/animation/core/l2;->o()Landroidx/compose/animation/core/l2$a;

    .line 429
    move-result-object v8

    .line 430
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 433
    invoke-static {}, Landroidx/compose/animation/core/l2;->r()Landroidx/compose/animation/core/r;

    .line 436
    move-result-object v8

    .line 437
    invoke-interface {v6, v7, v8, v5}, Landroidx/compose/animation/core/w4;->c(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)J

    .line 440
    move-result-wide v5

    .line 441
    goto :goto_7

    .line 442
    :cond_14
    iget-object v5, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 444
    invoke-virtual {v5}, Landroidx/compose/animation/core/l2;->N()J

    .line 447
    move-result-wide v5

    .line 448
    long-to-double v5, v5

    .line 449
    iget-object v7, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 451
    invoke-virtual {v7}, Landroidx/compose/animation/core/l2;->L()F

    .line 454
    move-result v7

    .line 455
    float-to-double v7, v7

    .line 456
    const-wide/high16 v12, 0x3ff0000000000000L    # 1.0

    .line 458
    sub-double/2addr v12, v7

    .line 459
    mul-double/2addr v12, v5

    .line 460
    invoke-static {v12, v13}, Lkotlin/math/MathKt;->M0(D)J

    .line 463
    move-result-wide v5

    .line 464
    :goto_7
    invoke-virtual {v2, v5, v6}, Landroidx/compose/animation/core/l2$b;->j(J)V

    .line 467
    iget-object v5, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 469
    invoke-static {v5, v2}, Landroidx/compose/animation/core/l2;->w(Landroidx/compose/animation/core/l2;Landroidx/compose/animation/core/l2$b;)V

    .line 472
    :cond_15
    iget-object v2, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 474
    iput-object v11, v1, Landroidx/compose/animation/core/l2$c$a;->a:Ljava/lang/Object;

    .line 476
    iput-object v11, v1, Landroidx/compose/animation/core/l2$c$a;->b:Ljava/lang/Object;

    .line 478
    iput v4, v1, Landroidx/compose/animation/core/l2$c$a;->c:I

    .line 480
    invoke-static {v2, v1}, Landroidx/compose/animation/core/l2;->u(Landroidx/compose/animation/core/l2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 483
    move-result-object v2

    .line 484
    if-ne v2, v0, :cond_16

    .line 486
    goto :goto_9

    .line 487
    :cond_16
    :goto_8
    iget-object v2, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 489
    iget-object v4, v1, Landroidx/compose/animation/core/l2$c$a;->e:Ljava/lang/Object;

    .line 491
    invoke-virtual {v2, v4}, Landroidx/compose/animation/core/l2;->d(Ljava/lang/Object;)V

    .line 494
    iget-object v2, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 496
    iput v3, v1, Landroidx/compose/animation/core/l2$c$a;->c:I

    .line 498
    invoke-static {v2, v1}, Landroidx/compose/animation/core/l2;->z(Landroidx/compose/animation/core/l2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 501
    move-result-object v2

    .line 502
    if-ne v2, v0, :cond_17

    .line 504
    :goto_9
    return-object v0

    .line 505
    :cond_17
    :goto_a
    iget-object v0, v1, Landroidx/compose/animation/core/l2$c$a;->d:Landroidx/compose/animation/core/l2;

    .line 507
    invoke-static {v0, v10}, Landroidx/compose/animation/core/l2;->x(Landroidx/compose/animation/core/l2;F)V

    .line 510
    :cond_18
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 512
    return-object v0

    .line 513
    :catchall_0
    move-exception v0

    .line 514
    invoke-interface {v7, v11}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 517
    throw v0
.end method

.method public final j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/animation/core/l2$c$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/animation/core/l2$c$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/animation/core/l2$c$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
