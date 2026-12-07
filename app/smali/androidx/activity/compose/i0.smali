.class public final Landroidx/activity/compose/i0;
.super Ljava/lang/Object;
.source "PredictiveBackHandler.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPredictiveBackHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PredictiveBackHandler.kt\nandroidx/activity/compose/PredictiveBackHandlerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleStartStopEffectScope\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,281:1\n1282#2,6:282\n1282#2,3:295\n1285#2,3:299\n1282#2,6:302\n1282#2,6:308\n1282#2,6:314\n1282#2,6:320\n1282#2,6:326\n1282#2,6:332\n607#3:288\n604#3,6:289\n605#4:298\n390#5,5:338\n390#5,5:348\n66#6,5:343\n*S KotlinDebug\n*F\n+ 1 PredictiveBackHandler.kt\nandroidx/activity/compose/PredictiveBackHandlerKt\n*L\n131#1:282,6\n140#1:295,3\n140#1:299,3\n143#1:302,6\n152#1:308,6\n156#1:314,6\n161#1:320,6\n167#1:326,6\n174#1:332,6\n140#1:288\n140#1:289,6\n140#1:298\n158#1:338,5\n176#1:348,5\n163#1:343,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0004\u001a\\\u0010\r\u001a\u00020\n2\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002A\u0010\u000c\u001a=\u0008\u0001\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0008\u0005\u00a2\u0006\u000c\u0008\u0006\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\u0008\u0012\u000f\u0012\r\u0012\t\u0012\u00070\n\u00a2\u0006\u0002\u0008\u00050\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002H\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "",
        "enabled",
        "Lkotlin/Function2;",
        "Lkotlinx/coroutines/flow/i;",
        "Landroidx/activity/m;",
        "Lkotlin/jvm/JvmSuppressWildcards;",
        "Lkotlin/ParameterName;",
        "name",
        "progress",
        "Lkotlin/coroutines/Continuation;",
        "",
        "",
        "onBack",
        "g",
        "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "activity-compose"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPredictiveBackHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PredictiveBackHandler.kt\nandroidx/activity/compose/PredictiveBackHandlerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleStartStopEffectScope\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,281:1\n1282#2,6:282\n1282#2,3:295\n1285#2,3:299\n1282#2,6:302\n1282#2,6:308\n1282#2,6:314\n1282#2,6:320\n1282#2,6:326\n1282#2,6:332\n607#3:288\n604#3,6:289\n605#4:298\n390#5,5:338\n390#5,5:348\n66#6,5:343\n*S KotlinDebug\n*F\n+ 1 PredictiveBackHandler.kt\nandroidx/activity/compose/PredictiveBackHandlerKt\n*L\n131#1:282,6\n140#1:295,3\n140#1:299,3\n143#1:302,6\n152#1:308,6\n156#1:314,6\n161#1:320,6\n167#1:326,6\n174#1:332,6\n140#1:288\n140#1:289,6\n140#1:298\n158#1:338,5\n176#1:348,5\n163#1:343,5\n*E\n"
    }
.end annotation


# direct methods
.method public static a(Landroidx/activity/compose/r;Lkotlin/jvm/functions/Function2;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/activity/compose/r;->n(Lkotlin/jvm/functions/Function2;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic b(ZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/activity/compose/i0;->m(ZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/activity/compose/r;ZLandroidx/lifecycle/compose/a0;)Landroidx/lifecycle/compose/b0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/activity/compose/i0;->i(Landroidx/activity/compose/r;ZLandroidx/lifecycle/compose/a0;)Landroidx/lifecycle/compose/b0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/activity/compose/internal/b;Landroidx/activity/compose/r;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/activity/compose/i0;->j(Landroidx/activity/compose/internal/b;Landroidx/activity/compose/r;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/activity/compose/r;ZLkotlin/jvm/functions/Function2;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/activity/compose/i0;->k(Landroidx/activity/compose/r;ZLkotlin/jvm/functions/Function2;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Landroidx/activity/compose/internal/b;Landroidx/activity/compose/r;Landroidx/lifecycle/compose/a0;)Landroidx/lifecycle/compose/b0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/activity/compose/i0;->l(Landroidx/activity/compose/internal/b;Landroidx/activity/compose/r;Landroidx/lifecycle/compose/a0;)Landroidx/lifecycle/compose/b0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final g(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 15
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "RememberReturnType"
        }
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function2<",
            "Lkotlinx/coroutines/flow/i<",
            "Landroidx/activity/m;",
            ">;-",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move/from16 v1, p3

    .line 5
    move/from16 v2, p4

    .line 7
    const v3, -0x264426c9

    .line 10
    move-object/from16 v4, p2

    .line 12
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v8

    .line 16
    and-int/lit8 v4, v2, 0x1

    .line 18
    const/4 v5, 0x4

    .line 19
    if-eqz v4, :cond_0

    .line 21
    or-int/lit8 v6, v1, 0x6

    .line 23
    move v7, v6

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    and-int/lit8 v6, v1, 0x6

    .line 27
    if-nez v6, :cond_2

    .line 29
    invoke-interface {v8, p0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 32
    move-result v7

    .line 33
    if-eqz v7, :cond_1

    .line 35
    move v7, v5

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v7, 0x2

    .line 38
    :goto_0
    or-int/2addr v7, v1

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v7, v1

    .line 41
    :goto_1
    and-int/lit8 v9, v1, 0x30

    .line 43
    if-nez v9, :cond_4

    .line 45
    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 48
    move-result v9

    .line 49
    if-eqz v9, :cond_3

    .line 51
    const/16 v9, 0x20

    .line 53
    goto :goto_2

    .line 54
    :cond_3
    const/16 v9, 0x10

    .line 56
    :goto_2
    or-int/2addr v7, v9

    .line 57
    :cond_4
    and-int/lit8 v9, v7, 0x13

    .line 59
    const/16 v11, 0x12

    .line 61
    const/4 v12, 0x0

    .line 62
    if-eq v9, v11, :cond_5

    .line 64
    const/4 v9, 0x1

    .line 65
    goto :goto_3

    .line 66
    :cond_5
    move v9, v12

    .line 67
    :goto_3
    and-int/lit8 v11, v7, 0x1

    .line 69
    invoke-interface {v8, v9, v11}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 72
    move-result v9

    .line 73
    if-eqz v9, :cond_20

    .line 75
    if-eqz v4, :cond_6

    .line 77
    const/4 v11, 0x1

    .line 78
    goto :goto_4

    .line 79
    :cond_6
    move v11, p0

    .line 80
    :goto_4
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 83
    move-result v4

    .line 84
    if-eqz v4, :cond_7

    .line 86
    const/4 v4, -0x1

    .line 87
    const-string v6, "androidx.activity.compose.PredictiveBackHandler (PredictiveBackHandler.kt:118)"

    .line 89
    invoke-static {v3, v7, v4, v6}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 92
    :cond_7
    sget-object v3, Landroidx/navigationevent/compose/i;->a:Landroidx/navigationevent/compose/i;

    .line 94
    sget v4, Landroidx/navigationevent/compose/i;->c:I

    .line 96
    invoke-virtual {v3, v8, v4}, Landroidx/navigationevent/compose/i;->c(Landroidx/compose/runtime/h0;I)Landroidx/navigationevent/d;

    .line 99
    move-result-object v3

    .line 100
    if-nez v3, :cond_8

    .line 102
    const v3, 0x5a2a96fe

    .line 105
    invoke-interface {v8, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 108
    sget-object v3, Landroidx/activity/compose/z;->a:Landroidx/activity/compose/z;

    .line 110
    const/4 v4, 0x6

    .line 111
    invoke-virtual {v3, v8, v4}, Landroidx/activity/compose/z;->c(Landroidx/compose/runtime/h0;I)Landroidx/activity/l1;

    .line 114
    move-result-object v3

    .line 115
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->J()V

    .line 118
    goto :goto_5

    .line 119
    :cond_8
    const v4, 0x5a2a8bbb

    .line 122
    invoke-interface {v8, v4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 125
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->J()V

    .line 128
    :goto_5
    if-eqz v3, :cond_1f

    .line 130
    invoke-interface {v8, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 133
    move-result v4

    .line 134
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 137
    move-result-object v6

    .line 138
    if-nez v4, :cond_9

    .line 140
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 142
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 145
    move-result-object v4

    .line 146
    if-ne v6, v4, :cond_e

    .line 148
    :cond_9
    new-instance v6, Landroidx/activity/compose/internal/b;

    .line 150
    instance-of v4, v3, Landroidx/navigationevent/d;

    .line 152
    const/4 v9, 0x0

    .line 153
    if-eqz v4, :cond_a

    .line 155
    move-object v4, v3

    .line 156
    check-cast v4, Landroidx/navigationevent/d;

    .line 158
    goto :goto_6

    .line 159
    :cond_a
    move-object v4, v9

    .line 160
    :goto_6
    if-eqz v4, :cond_b

    .line 162
    invoke-interface {v4}, Landroidx/navigationevent/d;->getNavigationEventDispatcher()Landroidx/navigationevent/c;

    .line 165
    move-result-object v4

    .line 166
    goto :goto_7

    .line 167
    :cond_b
    move-object v4, v9

    .line 168
    :goto_7
    instance-of v13, v3, Landroidx/activity/l1;

    .line 170
    if-eqz v13, :cond_c

    .line 172
    move-object v13, v3

    .line 173
    check-cast v13, Landroidx/activity/l1;

    .line 175
    goto :goto_8

    .line 176
    :cond_c
    move-object v13, v9

    .line 177
    :goto_8
    if-eqz v13, :cond_d

    .line 179
    invoke-interface {v13}, Landroidx/activity/l1;->getOnBackPressedDispatcher()Landroidx/activity/j1;

    .line 182
    move-result-object v9

    .line 183
    :cond_d
    invoke-direct {v6, v4, v9}, Landroidx/activity/compose/internal/b;-><init>(Landroidx/navigationevent/c;Landroidx/activity/j1;)V

    .line 186
    invoke-interface {v8, v6}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 189
    :cond_e
    move-object v13, v6

    .line 190
    check-cast v13, Landroidx/activity/compose/internal/b;

    .line 192
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 195
    move-result-object v4

    .line 196
    sget-object v14, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 198
    invoke-virtual {v14}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 201
    move-result-object v6

    .line 202
    if-ne v4, v6, :cond_f

    .line 204
    sget-object v4, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 206
    invoke-static {v4, v8}, Landroidx/compose/runtime/y1;->o(Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;)Lkotlinx/coroutines/r0;

    .line 209
    move-result-object v4

    .line 210
    invoke-interface {v8, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 213
    :cond_f
    check-cast v4, Lkotlinx/coroutines/r0;

    .line 215
    move p0, v11

    .line 216
    invoke-static {v8, v12}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 219
    move-result-wide v10

    .line 220
    invoke-interface {v8, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 223
    move-result v6

    .line 224
    invoke-interface {v8, v10, v11}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 227
    move-result v9

    .line 228
    or-int/2addr v6, v9

    .line 229
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 232
    move-result-object v9

    .line 233
    if-nez v6, :cond_10

    .line 235
    invoke-virtual {v14}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 238
    move-result-object v6

    .line 239
    if-ne v9, v6, :cond_11

    .line 241
    :cond_10
    new-instance v9, Landroidx/activity/compose/r;

    .line 243
    new-instance v6, Landroidx/activity/compose/b0;

    .line 245
    invoke-direct {v6, v3, v10, v11}, Landroidx/activity/compose/b0;-><init>(Ljava/lang/Object;J)V

    .line 248
    invoke-direct {v9, v4, v6}, Landroidx/activity/compose/r;-><init>(Lkotlinx/coroutines/r0;Landroidx/activity/compose/b0;)V

    .line 251
    invoke-interface {v8, v9}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 254
    :cond_11
    check-cast v9, Landroidx/activity/compose/r;

    .line 256
    sget-boolean v3, Landroidx/activity/a;->b:Z

    .line 258
    if-eqz v3, :cond_19

    .line 260
    const v3, -0x14c5e7d0

    .line 263
    invoke-interface {v8, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 266
    invoke-interface {v8, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 269
    move-result v3

    .line 270
    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 273
    move-result v4

    .line 274
    or-int/2addr v3, v4

    .line 275
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 278
    move-result-object v4

    .line 279
    if-nez v3, :cond_12

    .line 281
    invoke-virtual {v14}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 284
    move-result-object v3

    .line 285
    if-ne v4, v3, :cond_13

    .line 287
    :cond_12
    new-instance v4, Landroidx/activity/compose/c0;

    .line 289
    invoke-direct {v4, v9, v0}, Landroidx/activity/compose/c0;-><init>(Landroidx/activity/compose/r;Lkotlin/jvm/functions/Function2;)V

    .line 292
    invoke-interface {v8, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 295
    :cond_13
    check-cast v4, Lkotlin/jvm/functions/Function0;

    .line 297
    invoke-static {v4, v8, v12}, Landroidx/compose/runtime/y1;->m(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V

    .line 300
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 303
    move-result-object v4

    .line 304
    invoke-interface {v8, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 307
    move-result v3

    .line 308
    and-int/lit8 v6, v7, 0xe

    .line 310
    if-ne v6, v5, :cond_14

    .line 312
    const/4 v10, 0x1

    .line 313
    goto :goto_9

    .line 314
    :cond_14
    move v10, v12

    .line 315
    :goto_9
    or-int/2addr v3, v10

    .line 316
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 319
    move-result-object v5

    .line 320
    if-nez v3, :cond_16

    .line 322
    invoke-virtual {v14}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 325
    move-result-object v3

    .line 326
    if-ne v5, v3, :cond_15

    .line 328
    goto :goto_a

    .line 329
    :cond_15
    move v3, p0

    .line 330
    goto :goto_b

    .line 331
    :cond_16
    :goto_a
    new-instance v5, Landroidx/activity/compose/d0;

    .line 333
    move v3, p0

    .line 334
    invoke-direct {v5, v9, v3}, Landroidx/activity/compose/d0;-><init>(Landroidx/activity/compose/r;Z)V

    .line 337
    invoke-interface {v8, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 340
    :goto_b
    move-object v7, v5

    .line 341
    check-cast v7, Lkotlin/jvm/functions/Function1;

    .line 343
    const/4 v10, 0x4

    .line 344
    move-object v5, v9

    .line 345
    move v9, v6

    .line 346
    const/4 v6, 0x0

    .line 347
    invoke-static/range {v4 .. v10}, Landroidx/lifecycle/compose/w;->O(Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 350
    move-object v9, v5

    .line 351
    invoke-interface {v8, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 354
    move-result v4

    .line 355
    invoke-interface {v8, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 358
    move-result v5

    .line 359
    or-int/2addr v4, v5

    .line 360
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 363
    move-result-object v5

    .line 364
    if-nez v4, :cond_17

    .line 366
    invoke-virtual {v14}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 369
    move-result-object v4

    .line 370
    if-ne v5, v4, :cond_18

    .line 372
    :cond_17
    new-instance v5, Landroidx/activity/compose/e0;

    .line 374
    invoke-direct {v5, v13, v9}, Landroidx/activity/compose/e0;-><init>(Landroidx/activity/compose/internal/b;Landroidx/activity/compose/r;)V

    .line 377
    invoke-interface {v8, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 380
    :cond_18
    check-cast v5, Lkotlin/jvm/functions/Function1;

    .line 382
    invoke-static {v13, v9, v5, v8, v12}, Landroidx/compose/runtime/y1;->c(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 385
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->J()V

    .line 388
    goto :goto_d

    .line 389
    :cond_19
    move v3, p0

    .line 390
    const v4, -0x14bbc314

    .line 393
    invoke-interface {v8, v4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 396
    invoke-interface {v8, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 399
    move-result v4

    .line 400
    and-int/lit8 v6, v7, 0xe

    .line 402
    if-ne v6, v5, :cond_1a

    .line 404
    const/4 v10, 0x1

    .line 405
    goto :goto_c

    .line 406
    :cond_1a
    move v10, v12

    .line 407
    :goto_c
    or-int/2addr v4, v10

    .line 408
    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 411
    move-result v5

    .line 412
    or-int/2addr v4, v5

    .line 413
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 416
    move-result-object v5

    .line 417
    if-nez v4, :cond_1b

    .line 419
    invoke-virtual {v14}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 422
    move-result-object v4

    .line 423
    if-ne v5, v4, :cond_1c

    .line 425
    :cond_1b
    new-instance v5, Landroidx/activity/compose/f0;

    .line 427
    invoke-direct {v5, v9, v3, v0}, Landroidx/activity/compose/f0;-><init>(Landroidx/activity/compose/r;ZLkotlin/jvm/functions/Function2;)V

    .line 430
    invoke-interface {v8, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 433
    :cond_1c
    check-cast v5, Lkotlin/jvm/functions/Function0;

    .line 435
    invoke-static {v5, v8, v12}, Landroidx/compose/runtime/y1;->m(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V

    .line 438
    invoke-interface {v8, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 441
    move-result v4

    .line 442
    invoke-interface {v8, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 445
    move-result v5

    .line 446
    or-int/2addr v4, v5

    .line 447
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 450
    move-result-object v5

    .line 451
    if-nez v4, :cond_1d

    .line 453
    invoke-virtual {v14}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 456
    move-result-object v4

    .line 457
    if-ne v5, v4, :cond_1e

    .line 459
    :cond_1d
    new-instance v5, Landroidx/activity/compose/g0;

    .line 461
    invoke-direct {v5, v13, v9}, Landroidx/activity/compose/g0;-><init>(Landroidx/activity/compose/internal/b;Landroidx/activity/compose/r;)V

    .line 464
    invoke-interface {v8, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 467
    :cond_1e
    move-object v7, v5

    .line 468
    check-cast v7, Lkotlin/jvm/functions/Function1;

    .line 470
    const/4 v10, 0x4

    .line 471
    const/4 v6, 0x0

    .line 472
    move-object v5, v9

    .line 473
    const/4 v9, 0x0

    .line 474
    move-object v4, v13

    .line 475
    invoke-static/range {v4 .. v10}, Landroidx/lifecycle/compose/w;->O(Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 478
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->J()V

    .line 481
    :goto_d
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 484
    move-result v4

    .line 485
    if-eqz v4, :cond_21

    .line 487
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 490
    goto :goto_e

    .line 491
    :cond_1f
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 493
    const-string v1, "No NavigationEventDispatcherOwner was provided via LocalNavigationEventDispatcherOwner and no OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner. Please provide one of the two."

    .line 495
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 498
    throw v0

    .line 499
    :cond_20
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->E()V

    .line 502
    move v3, p0

    .line 503
    :cond_21
    :goto_e
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 506
    move-result-object v4

    .line 507
    if-eqz v4, :cond_22

    .line 509
    new-instance v5, Landroidx/activity/compose/h0;

    .line 511
    invoke-direct {v5, v3, v0, v1, v2}, Landroidx/activity/compose/h0;-><init>(ZLkotlin/jvm/functions/Function2;II)V

    .line 514
    check-cast v4, Landroidx/compose/runtime/m6;

    .line 516
    invoke-virtual {v4, v5}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 519
    :cond_22
    return-void
.end method

.method private static final h(Landroidx/activity/compose/r;Lkotlin/jvm/functions/Function2;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/activity/compose/r;->n(Lkotlin/jvm/functions/Function2;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final i(Landroidx/activity/compose/r;ZLandroidx/lifecycle/compose/a0;)Landroidx/lifecycle/compose/b0;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/activity/compose/r;->i(Z)V

    .line 4
    new-instance p1, Landroidx/activity/compose/i0$a;

    .line 6
    invoke-direct {p1, p2, p0}, Landroidx/activity/compose/i0$a;-><init>(Landroidx/lifecycle/compose/a0;Landroidx/activity/compose/r;)V

    .line 9
    return-object p1
.end method

.method private static final j(Landroidx/activity/compose/internal/b;Landroidx/activity/compose/r;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/activity/compose/internal/b;->a(Landroidx/activity/compose/internal/a;)V

    .line 4
    new-instance p2, Landroidx/activity/compose/i0$b;

    .line 6
    invoke-direct {p2, p0, p1}, Landroidx/activity/compose/i0$b;-><init>(Landroidx/activity/compose/internal/b;Landroidx/activity/compose/r;)V

    .line 9
    return-object p2
.end method

.method private static final k(Landroidx/activity/compose/r;ZLkotlin/jvm/functions/Function2;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/activity/compose/r;->i(Z)V

    .line 4
    invoke-virtual {p0, p2}, Landroidx/activity/compose/r;->n(Lkotlin/jvm/functions/Function2;)V

    .line 7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    return-object p0
.end method

.method private static final l(Landroidx/activity/compose/internal/b;Landroidx/activity/compose/r;Landroidx/lifecycle/compose/a0;)Landroidx/lifecycle/compose/b0;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/activity/compose/internal/b;->a(Landroidx/activity/compose/internal/a;)V

    .line 4
    new-instance v0, Landroidx/activity/compose/i0$c;

    .line 6
    invoke-direct {v0, p2, p0, p1}, Landroidx/activity/compose/i0$c;-><init>(Landroidx/lifecycle/compose/a0;Landroidx/activity/compose/internal/b;Landroidx/activity/compose/r;)V

    .line 9
    return-object v0
.end method

.method private static final m(ZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 3
    invoke-static {p2}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p2

    .line 7
    invoke-static {p0, p1, p4, p2, p3}, Landroidx/activity/compose/i0;->g(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method
