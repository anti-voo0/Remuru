.class final Landroidx/compose/foundation/gestures/t5$a;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "TransformGestureDetector.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/t5;->m(Landroidx/compose/ui/input/pointer/n0;ZLkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    value = "SMAP\nTransformGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformGestureDetector.kt\nandroidx/compose/foundation/gestures/TransformGestureDetectorKt$detectTransformGestures$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,269:1\n103#2:270\n35#2,5:271\n104#2:276\n35#2,5:277\n103#2:282\n35#2,5:283\n104#2:288\n*S KotlinDebug\n*F\n+ 1 TransformGestureDetector.kt\nandroidx/compose/foundation/gestures/TransformGestureDetectorKt$detectTransformGestures$2\n*L\n63#1:270\n63#1:271,5\n63#1:276\n95#1:277,5\n102#1:282\n102#1:283,5\n102#1:288\n*E\n"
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
    c = "androidx.compose.foundation.gestures.TransformGestureDetectorKt$detectTransformGestures$2"
    f = "TransformGestureDetector.kt"
    i = {
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x1,
        0x1,
        0x1,
        0x1,
        0x1,
        0x1,
        0x1
    }
    l = {
        0x3c,
        0x3e
    }
    m = "invokeSuspend"
    n = {
        "$this$awaitEachGesture",
        "rotation",
        "zoom",
        "pan",
        "pastTouchSlop",
        "touchSlop",
        "lockedToPanZoom",
        "$this$awaitEachGesture",
        "rotation",
        "zoom",
        "pan",
        "pastTouchSlop",
        "touchSlop",
        "lockedToPanZoom"
    }
    s = {
        "L$0",
        "F$0",
        "F$1",
        "J$0",
        "I$0",
        "F$2",
        "I$1",
        "L$0",
        "F$0",
        "F$1",
        "J$0",
        "I$0",
        "F$2",
        "I$1"
    }
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTransformGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformGestureDetector.kt\nandroidx/compose/foundation/gestures/TransformGestureDetectorKt$detectTransformGestures$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,269:1\n103#2:270\n35#2,5:271\n104#2:276\n35#2,5:277\n103#2:282\n35#2,5:283\n104#2:288\n*S KotlinDebug\n*F\n+ 1 TransformGestureDetector.kt\nandroidx/compose/foundation/gestures/TransformGestureDetectorKt$detectTransformGestures$2\n*L\n63#1:270\n63#1:271,5\n63#1:276\n95#1:277,5\n102#1:282\n102#1:283,5\n102#1:288\n*E\n"
    }
.end annotation


# instance fields
.field b:F

.field c:F

.field d:F

.field e:J

.field f:I

.field g:I

.field h:I

.field private synthetic i:Ljava/lang/Object;

.field final synthetic j:Z

.field final synthetic k:Lkotlin/jvm/functions/Function4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function4<",
            "Lo0/g;",
            "Lo0/g;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(ZLkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Lo0/g;",
            "-",
            "Lo0/g;",
            "-",
            "Ljava/lang/Float;",
            "-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/t5$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/gestures/t5$a;->j:Z

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/t5$a;->k:Lkotlin/jvm/functions/Function4;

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
    new-instance v0, Landroidx/compose/foundation/gestures/t5$a;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/foundation/gestures/t5$a;->j:Z

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/gestures/t5$a;->k:Lkotlin/jvm/functions/Function4;

    .line 7
    invoke-direct {v0, v1, v2, p2}, Landroidx/compose/foundation/gestures/t5$a;-><init>(ZLkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)V

    .line 10
    iput-object p1, v0, Landroidx/compose/foundation/gestures/t5$a;->i:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/t5$a;->j(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .prologue
    .line 1
    move-object/from16 v3, p0

    .line 3
    sget-object v6, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 5
    iget v0, v3, Landroidx/compose/foundation/gestures/t5$a;->h:I

    .line 7
    const/high16 v7, 0x3f800000    # 1.0f

    .line 9
    const/4 v8, 0x2

    .line 10
    const/4 v9, 0x0

    .line 11
    const/4 v10, 0x0

    .line 12
    const/4 v11, 0x1

    .line 13
    if-eqz v0, :cond_2

    .line 15
    if-eq v0, v11, :cond_1

    .line 17
    if-ne v0, v8, :cond_0

    .line 19
    iget v0, v3, Landroidx/compose/foundation/gestures/t5$a;->g:I

    .line 21
    iget v1, v3, Landroidx/compose/foundation/gestures/t5$a;->d:F

    .line 23
    iget v2, v3, Landroidx/compose/foundation/gestures/t5$a;->f:I

    .line 25
    iget-wide v4, v3, Landroidx/compose/foundation/gestures/t5$a;->e:J

    .line 27
    iget v12, v3, Landroidx/compose/foundation/gestures/t5$a;->c:F

    .line 29
    iget v13, v3, Landroidx/compose/foundation/gestures/t5$a;->b:F

    .line 31
    iget-object v14, v3, Landroidx/compose/foundation/gestures/t5$a;->i:Ljava/lang/Object;

    .line 33
    check-cast v14, Landroidx/compose/ui/input/pointer/c;

    .line 35
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 38
    move-object/from16 v15, p1

    .line 40
    goto/16 :goto_2

    .line 42
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 44
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    throw v0

    .line 50
    :cond_1
    iget v0, v3, Landroidx/compose/foundation/gestures/t5$a;->g:I

    .line 52
    iget v1, v3, Landroidx/compose/foundation/gestures/t5$a;->d:F

    .line 54
    iget v2, v3, Landroidx/compose/foundation/gestures/t5$a;->f:I

    .line 56
    iget-wide v4, v3, Landroidx/compose/foundation/gestures/t5$a;->e:J

    .line 58
    iget v12, v3, Landroidx/compose/foundation/gestures/t5$a;->c:F

    .line 60
    iget v13, v3, Landroidx/compose/foundation/gestures/t5$a;->b:F

    .line 62
    iget-object v14, v3, Landroidx/compose/foundation/gestures/t5$a;->i:Ljava/lang/Object;

    .line 64
    check-cast v14, Landroidx/compose/ui/input/pointer/c;

    .line 66
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 69
    goto :goto_0

    .line 70
    :cond_2
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 73
    iget-object v0, v3, Landroidx/compose/foundation/gestures/t5$a;->i:Ljava/lang/Object;

    .line 75
    check-cast v0, Landroidx/compose/ui/input/pointer/c;

    .line 77
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    .line 79
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    invoke-static {}, Lo0/g;->c()J

    .line 85
    move-result-wide v12

    .line 86
    invoke-interface {v0}, Landroidx/compose/ui/input/pointer/c;->c()Landroidx/compose/ui/platform/l5;

    .line 89
    move-result-object v1

    .line 90
    invoke-interface {v1}, Landroidx/compose/ui/platform/l5;->g()F

    .line 93
    move-result v14

    .line 94
    iput-object v0, v3, Landroidx/compose/foundation/gestures/t5$a;->i:Ljava/lang/Object;

    .line 96
    iput v9, v3, Landroidx/compose/foundation/gestures/t5$a;->b:F

    .line 98
    iput v7, v3, Landroidx/compose/foundation/gestures/t5$a;->c:F

    .line 100
    iput-wide v12, v3, Landroidx/compose/foundation/gestures/t5$a;->e:J

    .line 102
    iput v10, v3, Landroidx/compose/foundation/gestures/t5$a;->f:I

    .line 104
    iput v14, v3, Landroidx/compose/foundation/gestures/t5$a;->d:F

    .line 106
    iput v10, v3, Landroidx/compose/foundation/gestures/t5$a;->g:I

    .line 108
    iput v11, v3, Landroidx/compose/foundation/gestures/t5$a;->h:I

    .line 110
    const/4 v1, 0x0

    .line 111
    const/4 v2, 0x0

    .line 112
    const/4 v4, 0x2

    .line 113
    const/4 v5, 0x0

    .line 114
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/gestures/j5;->f(Landroidx/compose/ui/input/pointer/c;ZLandroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 117
    move-result-object v1

    .line 118
    if-ne v1, v6, :cond_3

    .line 120
    goto :goto_1

    .line 121
    :cond_3
    move v2, v10

    .line 122
    move-wide v4, v12

    .line 123
    move v1, v14

    .line 124
    move-object v14, v0

    .line 125
    move v12, v7

    .line 126
    move v13, v9

    .line 127
    move v0, v2

    .line 128
    :goto_0
    iput-object v14, v3, Landroidx/compose/foundation/gestures/t5$a;->i:Ljava/lang/Object;

    .line 130
    iput v13, v3, Landroidx/compose/foundation/gestures/t5$a;->b:F

    .line 132
    iput v12, v3, Landroidx/compose/foundation/gestures/t5$a;->c:F

    .line 134
    iput-wide v4, v3, Landroidx/compose/foundation/gestures/t5$a;->e:J

    .line 136
    iput v2, v3, Landroidx/compose/foundation/gestures/t5$a;->f:I

    .line 138
    iput v1, v3, Landroidx/compose/foundation/gestures/t5$a;->d:F

    .line 140
    iput v0, v3, Landroidx/compose/foundation/gestures/t5$a;->g:I

    .line 142
    iput v8, v3, Landroidx/compose/foundation/gestures/t5$a;->h:I

    .line 144
    const/4 v15, 0x0

    .line 145
    invoke-static {v14, v15, v3, v11, v15}, Landroidx/compose/ui/input/pointer/c;->x1(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 148
    move-result-object v15

    .line 149
    if-ne v15, v6, :cond_4

    .line 151
    :goto_1
    return-object v6

    .line 152
    :cond_4
    :goto_2
    check-cast v15, Landroidx/compose/ui/input/pointer/s;

    .line 154
    move/from16 v16, v7

    .line 156
    invoke-virtual {v15}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 159
    move-result-object v7

    .line 160
    move-object/from16 v17, v7

    .line 162
    check-cast v17, Ljava/util/Collection;

    .line 164
    invoke-interface/range {v17 .. v17}, Ljava/util/Collection;->size()I

    .line 167
    move-result v8

    .line 168
    move/from16 v17, v9

    .line 170
    move v9, v10

    .line 171
    :goto_3
    if-ge v9, v8, :cond_6

    .line 173
    invoke-interface {v7, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 176
    move-result-object v18

    .line 177
    check-cast v18, Landroidx/compose/ui/input/pointer/f0;

    .line 179
    invoke-virtual/range {v18 .. v18}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 182
    move-result v18

    .line 183
    if-eqz v18, :cond_5

    .line 185
    move v7, v11

    .line 186
    goto :goto_4

    .line 187
    :cond_5
    add-int/lit8 v9, v9, 0x1

    .line 189
    goto :goto_3

    .line 190
    :cond_6
    move v7, v10

    .line 191
    :goto_4
    if-nez v7, :cond_11

    .line 193
    invoke-static {v15}, Landroidx/compose/foundation/gestures/t5;->l(Landroidx/compose/ui/input/pointer/s;)F

    .line 196
    move-result v8

    .line 197
    invoke-static {v15}, Landroidx/compose/foundation/gestures/t5;->k(Landroidx/compose/ui/input/pointer/s;)F

    .line 200
    move-result v9

    .line 201
    move/from16 p1, v12

    .line 203
    invoke-static {v15}, Landroidx/compose/foundation/gestures/t5;->j(Landroidx/compose/ui/input/pointer/s;)J

    .line 206
    move-result-wide v11

    .line 207
    if-nez v2, :cond_a

    .line 209
    mul-float v19, p1, v8

    .line 211
    add-float/2addr v13, v9

    .line 212
    invoke-static {v4, v5, v11, v12}, Lo0/g;->w(JJ)J

    .line 215
    move-result-wide v4

    .line 216
    invoke-static {v15, v10}, Landroidx/compose/foundation/gestures/t5;->h(Landroidx/compose/ui/input/pointer/s;Z)F

    .line 219
    move-result v20

    .line 220
    move/from16 v18, v0

    .line 222
    const/4 v10, 0x1

    .line 223
    int-to-float v0, v10

    .line 224
    sub-float v0, v0, v19

    .line 226
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 229
    move-result v0

    .line 230
    mul-float v0, v0, v20

    .line 232
    const v22, 0x40490fdb    # (float)Math.PI

    .line 235
    mul-float v22, v22, v13

    .line 237
    mul-float v22, v22, v20

    .line 239
    const/high16 v20, 0x43340000    # 180.0f

    .line 241
    div-float v22, v22, v20

    .line 243
    invoke-static/range {v22 .. v22}, Ljava/lang/Math;->abs(F)F

    .line 246
    move-result v20

    .line 247
    invoke-static {v4, v5}, Lo0/g;->m(J)F

    .line 250
    move-result v22

    .line 251
    cmpl-float v0, v0, v1

    .line 253
    if-gtz v0, :cond_8

    .line 255
    cmpl-float v0, v20, v1

    .line 257
    if-gtz v0, :cond_8

    .line 259
    cmpl-float v0, v22, v1

    .line 261
    if-lez v0, :cond_7

    .line 263
    goto :goto_5

    .line 264
    :cond_7
    move/from16 v0, v18

    .line 266
    goto :goto_7

    .line 267
    :cond_8
    :goto_5
    iget-boolean v0, v3, Landroidx/compose/foundation/gestures/t5$a;->j:Z

    .line 269
    if-eqz v0, :cond_9

    .line 271
    cmpg-float v0, v20, v1

    .line 273
    if-gez v0, :cond_9

    .line 275
    move v0, v10

    .line 276
    goto :goto_6

    .line 277
    :cond_9
    const/4 v0, 0x0

    .line 278
    :goto_6
    move v2, v10

    .line 279
    goto :goto_7

    .line 280
    :cond_a
    move/from16 v18, v0

    .line 282
    const/4 v10, 0x1

    .line 283
    move/from16 v19, p1

    .line 285
    :goto_7
    if-eqz v2, :cond_f

    .line 287
    const/4 v10, 0x0

    .line 288
    invoke-static {v15, v10}, Landroidx/compose/foundation/gestures/t5;->c(Landroidx/compose/ui/input/pointer/s;Z)J

    .line 291
    move-result-wide v21

    .line 292
    if-eqz v0, :cond_b

    .line 294
    move/from16 v9, v17

    .line 296
    :cond_b
    cmpg-float v18, v9, v17

    .line 298
    if-nez v18, :cond_c

    .line 300
    cmpg-float v18, v8, v16

    .line 302
    if-nez v18, :cond_c

    .line 304
    sget-object v18, Lo0/g;->b:Lo0/g$a;

    .line 306
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 309
    move/from16 p1, v0

    .line 311
    move/from16 v23, v1

    .line 313
    invoke-static {}, Lo0/g;->c()J

    .line 316
    move-result-wide v0

    .line 317
    invoke-static {v11, v12, v0, v1}, Lo0/g;->l(JJ)Z

    .line 320
    move-result v0

    .line 321
    if-nez v0, :cond_d

    .line 323
    goto :goto_8

    .line 324
    :cond_c
    move/from16 p1, v0

    .line 326
    move/from16 v23, v1

    .line 328
    :goto_8
    iget-object v0, v3, Landroidx/compose/foundation/gestures/t5$a;->k:Lkotlin/jvm/functions/Function4;

    .line 330
    invoke-static/range {v21 .. v22}, Lo0/g;->d(J)Lo0/g;

    .line 333
    move-result-object v1

    .line 334
    invoke-static {v11, v12}, Lo0/g;->d(J)Lo0/g;

    .line 337
    move-result-object v11

    .line 338
    new-instance v12, Ljava/lang/Float;

    .line 340
    invoke-direct {v12, v8}, Ljava/lang/Float;-><init>(F)V

    .line 343
    new-instance v8, Ljava/lang/Float;

    .line 345
    invoke-direct {v8, v9}, Ljava/lang/Float;-><init>(F)V

    .line 348
    invoke-interface {v0, v1, v11, v12, v8}, Lkotlin/jvm/functions/Function4;->H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 351
    :cond_d
    invoke-virtual {v15}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 354
    move-result-object v0

    .line 355
    move-object v1, v0

    .line 356
    check-cast v1, Ljava/util/Collection;

    .line 358
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 361
    move-result v1

    .line 362
    move v8, v10

    .line 363
    :goto_9
    if-ge v8, v1, :cond_10

    .line 365
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 368
    move-result-object v9

    .line 369
    check-cast v9, Landroidx/compose/ui/input/pointer/f0;

    .line 371
    invoke-static {v9}, Landroidx/compose/ui/input/pointer/t;->p(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 374
    move-result v11

    .line 375
    if-eqz v11, :cond_e

    .line 377
    invoke-virtual {v9}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 380
    :cond_e
    add-int/lit8 v8, v8, 0x1

    .line 382
    goto :goto_9

    .line 383
    :cond_f
    move/from16 p1, v0

    .line 385
    move/from16 v23, v1

    .line 387
    const/4 v10, 0x0

    .line 388
    :cond_10
    move/from16 v0, p1

    .line 390
    move/from16 v12, v19

    .line 392
    goto :goto_a

    .line 393
    :cond_11
    move/from16 v18, v0

    .line 395
    move/from16 v23, v1

    .line 397
    move/from16 p1, v12

    .line 399
    :goto_a
    if-nez v7, :cond_13

    .line 401
    invoke-virtual {v15}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 404
    move-result-object v1

    .line 405
    move-object v7, v1

    .line 406
    check-cast v7, Ljava/util/Collection;

    .line 408
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 411
    move-result v7

    .line 412
    move v8, v10

    .line 413
    :goto_b
    if-ge v8, v7, :cond_13

    .line 415
    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 418
    move-result-object v9

    .line 419
    check-cast v9, Landroidx/compose/ui/input/pointer/f0;

    .line 421
    invoke-virtual {v9}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 424
    move-result v9

    .line 425
    if-eqz v9, :cond_12

    .line 427
    move/from16 v7, v16

    .line 429
    move/from16 v9, v17

    .line 431
    move/from16 v1, v23

    .line 433
    const/4 v8, 0x2

    .line 434
    const/4 v11, 0x1

    .line 435
    goto/16 :goto_0

    .line 437
    :cond_12
    add-int/lit8 v8, v8, 0x1

    .line 439
    goto :goto_b

    .line 440
    :cond_13
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 442
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/t5$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/t5$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/t5$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
