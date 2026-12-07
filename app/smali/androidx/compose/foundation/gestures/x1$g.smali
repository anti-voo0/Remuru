.class final Landroidx/compose/foundation/gestures/x1$g;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "DragGestureDetector.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/x1;->B(Landroidx/compose/ui/input/pointer/c;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    value = "SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$awaitLongPressOrCancellation$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1156:1\n88#2:1157\n35#2,5:1158\n89#2:1163\n103#2:1164\n35#2,5:1165\n104#2:1170\n103#2:1171\n35#2,5:1172\n104#2:1177\n118#2:1178\n35#2,5:1179\n119#2:1184\n118#2:1185\n35#2,5:1186\n119#2:1191\n*S KotlinDebug\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$awaitLongPressOrCancellation$2\n*L\n1080#1:1157\n1080#1:1158,5\n1080#1:1163\n1086#1:1164\n1086#1:1165,5\n1086#1:1170\n1102#1:1171\n1102#1:1172,5\n1102#1:1177\n1106#1:1178\n1106#1:1179,5\n1106#1:1184\n1116#1:1185\n1116#1:1186,5\n1116#1:1191\n*E\n"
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
    c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2"
    f = "DragGestureDetector.kt"
    i = {
        0x0,
        0x0,
        0x1,
        0x1,
        0x1
    }
    l = {
        0x437,
        0x44d
    }
    m = "invokeSuspend"
    n = {
        "$this$withTimeout",
        "finished",
        "$this$withTimeout",
        "event",
        "finished"
    }
    s = {
        "L$0",
        "I$0",
        "L$0",
        "L$1",
        "I$0"
    }
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$awaitLongPressOrCancellation$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1156:1\n88#2:1157\n35#2,5:1158\n89#2:1163\n103#2:1164\n35#2,5:1165\n104#2:1170\n103#2:1171\n35#2,5:1172\n104#2:1177\n118#2:1178\n35#2,5:1179\n119#2:1184\n118#2:1185\n35#2,5:1186\n119#2:1191\n*S KotlinDebug\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$awaitLongPressOrCancellation$2\n*L\n1080#1:1157\n1080#1:1158,5\n1080#1:1163\n1086#1:1164\n1086#1:1165,5\n1086#1:1170\n1102#1:1171\n1102#1:1172,5\n1102#1:1177\n1106#1:1178\n1106#1:1179,5\n1106#1:1184\n1116#1:1185\n1116#1:1186,5\n1116#1:1191\n*E\n"
    }
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:I

.field d:I

.field private synthetic e:Ljava/lang/Object;

.field final synthetic f:Lkotlin/jvm/internal/Ref$BooleanRef;

.field final synthetic g:Lkotlin/jvm/internal/Ref$ObjectRef;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Landroidx/compose/ui/input/pointer/f0;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic h:Lkotlin/jvm/internal/Ref$ObjectRef;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Landroidx/compose/ui/input/pointer/f0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/Ref$BooleanRef;",
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Landroidx/compose/ui/input/pointer/f0;",
            ">;",
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Landroidx/compose/ui/input/pointer/f0;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/x1$g;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/x1$g;->f:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/x1$g;->g:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/gestures/x1$g;->h:Lkotlin/jvm/internal/Ref$ObjectRef;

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
    new-instance v0, Landroidx/compose/foundation/gestures/x1$g;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/x1$g;->f:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/gestures/x1$g;->g:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/gestures/x1$g;->h:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Landroidx/compose/foundation/gestures/x1$g;-><init>(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;)V

    .line 12
    iput-object p1, v0, Landroidx/compose/foundation/gestures/x1$g;->e:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/x1$g;->j(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 5
    iget v2, v0, Landroidx/compose/foundation/gestures/x1$g;->d:I

    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x2

    .line 10
    if-eqz v2, :cond_2

    .line 12
    if-eq v2, v3, :cond_1

    .line 14
    if-ne v2, v5, :cond_0

    .line 16
    iget v2, v0, Landroidx/compose/foundation/gestures/x1$g;->c:I

    .line 18
    iget-object v7, v0, Landroidx/compose/foundation/gestures/x1$g;->b:Ljava/lang/Object;

    .line 20
    check-cast v7, Landroidx/compose/ui/input/pointer/s;

    .line 22
    iget-object v8, v0, Landroidx/compose/foundation/gestures/x1$g;->e:Ljava/lang/Object;

    .line 24
    check-cast v8, Landroidx/compose/ui/input/pointer/c;

    .line 26
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 29
    move-object/from16 v6, p1

    .line 31
    goto/16 :goto_8

    .line 33
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 35
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 37
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 40
    throw v1

    .line 41
    :cond_1
    iget v2, v0, Landroidx/compose/foundation/gestures/x1$g;->c:I

    .line 43
    iget-object v7, v0, Landroidx/compose/foundation/gestures/x1$g;->e:Ljava/lang/Object;

    .line 45
    check-cast v7, Landroidx/compose/ui/input/pointer/c;

    .line 47
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 50
    move-object/from16 v8, p1

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 56
    iget-object v2, v0, Landroidx/compose/foundation/gestures/x1$g;->e:Ljava/lang/Object;

    .line 58
    check-cast v2, Landroidx/compose/ui/input/pointer/c;

    .line 60
    move-object v7, v2

    .line 61
    const/4 v2, 0x0

    .line 62
    :goto_0
    if-nez v2, :cond_13

    .line 64
    sget-object v8, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 66
    iput-object v7, v0, Landroidx/compose/foundation/gestures/x1$g;->e:Ljava/lang/Object;

    .line 68
    iput-object v4, v0, Landroidx/compose/foundation/gestures/x1$g;->b:Ljava/lang/Object;

    .line 70
    iput v2, v0, Landroidx/compose/foundation/gestures/x1$g;->c:I

    .line 72
    iput v3, v0, Landroidx/compose/foundation/gestures/x1$g;->d:I

    .line 74
    invoke-interface {v7, v8, v0}, Landroidx/compose/ui/input/pointer/c;->W8(Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 77
    move-result-object v8

    .line 78
    if-ne v8, v1, :cond_3

    .line 80
    goto/16 :goto_7

    .line 82
    :cond_3
    :goto_1
    check-cast v8, Landroidx/compose/ui/input/pointer/s;

    .line 84
    invoke-virtual {v8}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 87
    move-result-object v9

    .line 88
    move-object v10, v9

    .line 89
    check-cast v10, Ljava/util/Collection;

    .line 91
    invoke-interface {v10}, Ljava/util/Collection;->size()I

    .line 94
    move-result v10

    .line 95
    const/4 v11, 0x0

    .line 96
    :goto_2
    if-ge v11, v10, :cond_5

    .line 98
    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 101
    move-result-object v12

    .line 102
    check-cast v12, Landroidx/compose/ui/input/pointer/f0;

    .line 104
    invoke-static {v12}, Landroidx/compose/ui/input/pointer/t;->e(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 107
    move-result v12

    .line 108
    if-nez v12, :cond_4

    .line 110
    goto :goto_3

    .line 111
    :cond_4
    add-int/lit8 v11, v11, 0x1

    .line 113
    goto :goto_2

    .line 114
    :cond_5
    move v2, v3

    .line 115
    :goto_3
    invoke-virtual {v8}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 118
    move-result-object v9

    .line 119
    move-object v10, v9

    .line 120
    check-cast v10, Ljava/util/Collection;

    .line 122
    invoke-interface {v10}, Ljava/util/Collection;->size()I

    .line 125
    move-result v10

    .line 126
    const/4 v11, 0x0

    .line 127
    :goto_4
    if-ge v11, v10, :cond_8

    .line 129
    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 132
    move-result-object v12

    .line 133
    check-cast v12, Landroidx/compose/ui/input/pointer/f0;

    .line 135
    invoke-virtual {v12}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 138
    move-result v13

    .line 139
    if-nez v13, :cond_7

    .line 141
    invoke-interface {v7}, Landroidx/compose/ui/input/pointer/c;->b()J

    .line 144
    move-result-wide v13

    .line 145
    move-object/from16 p1, v7

    .line 147
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/input/pointer/c;->n0()J

    .line 150
    move-result-wide v6

    .line 151
    invoke-static {v12, v13, v14, v6, v7}, Landroidx/compose/ui/input/pointer/t;->j(Landroidx/compose/ui/input/pointer/f0;JJ)Z

    .line 154
    move-result v6

    .line 155
    if-eqz v6, :cond_6

    .line 157
    goto :goto_5

    .line 158
    :cond_6
    add-int/lit8 v11, v11, 0x1

    .line 160
    move-object/from16 v7, p1

    .line 162
    goto :goto_4

    .line 163
    :cond_7
    move-object/from16 p1, v7

    .line 165
    :goto_5
    move v2, v3

    .line 166
    goto :goto_6

    .line 167
    :cond_8
    move-object/from16 p1, v7

    .line 169
    :goto_6
    invoke-virtual {v8}, Landroidx/compose/ui/input/pointer/s;->f()I

    .line 172
    move-result v6

    .line 173
    if-ne v6, v5, :cond_9

    .line 175
    iget-object v2, v0, Landroidx/compose/foundation/gestures/x1$g;->f:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 177
    iput-boolean v3, v2, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 179
    move v2, v3

    .line 180
    :cond_9
    sget-object v6, Landroidx/compose/ui/input/pointer/u;->Final:Landroidx/compose/ui/input/pointer/u;

    .line 182
    move-object/from16 v7, p1

    .line 184
    iput-object v7, v0, Landroidx/compose/foundation/gestures/x1$g;->e:Ljava/lang/Object;

    .line 186
    iput-object v8, v0, Landroidx/compose/foundation/gestures/x1$g;->b:Ljava/lang/Object;

    .line 188
    iput v2, v0, Landroidx/compose/foundation/gestures/x1$g;->c:I

    .line 190
    iput v5, v0, Landroidx/compose/foundation/gestures/x1$g;->d:I

    .line 192
    invoke-interface {v7, v6, v0}, Landroidx/compose/ui/input/pointer/c;->W8(Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 195
    move-result-object v6

    .line 196
    if-ne v6, v1, :cond_a

    .line 198
    :goto_7
    return-object v1

    .line 199
    :cond_a
    move-object v15, v8

    .line 200
    move-object v8, v7

    .line 201
    move-object v7, v15

    .line 202
    :goto_8
    check-cast v6, Landroidx/compose/ui/input/pointer/s;

    .line 204
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 207
    move-result-object v6

    .line 208
    move-object v9, v6

    .line 209
    check-cast v9, Ljava/util/Collection;

    .line 211
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 214
    move-result v9

    .line 215
    const/4 v10, 0x0

    .line 216
    :goto_9
    if-ge v10, v9, :cond_c

    .line 218
    invoke-interface {v6, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 221
    move-result-object v11

    .line 222
    check-cast v11, Landroidx/compose/ui/input/pointer/f0;

    .line 224
    invoke-virtual {v11}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 227
    move-result v11

    .line 228
    if-eqz v11, :cond_b

    .line 230
    move v2, v3

    .line 231
    goto :goto_a

    .line 232
    :cond_b
    add-int/lit8 v10, v10, 0x1

    .line 234
    goto :goto_9

    .line 235
    :cond_c
    :goto_a
    iget-object v6, v0, Landroidx/compose/foundation/gestures/x1$g;->g:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 237
    iget-object v6, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 239
    check-cast v6, Landroidx/compose/ui/input/pointer/f0;

    .line 241
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 244
    move-result-wide v9

    .line 245
    invoke-static {v7, v9, v10}, Landroidx/compose/foundation/gestures/x1;->t(Landroidx/compose/ui/input/pointer/s;J)Z

    .line 248
    move-result v6

    .line 249
    if-eqz v6, :cond_10

    .line 251
    invoke-virtual {v7}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 254
    move-result-object v6

    .line 255
    move-object v7, v6

    .line 256
    check-cast v7, Ljava/util/Collection;

    .line 258
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 261
    move-result v7

    .line 262
    const/4 v9, 0x0

    .line 263
    :goto_b
    if-ge v9, v7, :cond_e

    .line 265
    invoke-interface {v6, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 268
    move-result-object v10

    .line 269
    move-object v11, v10

    .line 270
    check-cast v11, Landroidx/compose/ui/input/pointer/f0;

    .line 272
    invoke-virtual {v11}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 275
    move-result v11

    .line 276
    if-eqz v11, :cond_d

    .line 278
    goto :goto_c

    .line 279
    :cond_d
    add-int/lit8 v9, v9, 0x1

    .line 281
    goto :goto_b

    .line 282
    :cond_e
    move-object v10, v4

    .line 283
    :goto_c
    check-cast v10, Landroidx/compose/ui/input/pointer/f0;

    .line 285
    if-eqz v10, :cond_f

    .line 287
    iget-object v6, v0, Landroidx/compose/foundation/gestures/x1$g;->g:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 289
    iput-object v10, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 291
    iget-object v6, v0, Landroidx/compose/foundation/gestures/x1$g;->h:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 293
    iput-object v10, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 295
    goto :goto_f

    .line 296
    :cond_f
    move v2, v3

    .line 297
    move-object v7, v8

    .line 298
    goto/16 :goto_0

    .line 300
    :cond_10
    iget-object v6, v0, Landroidx/compose/foundation/gestures/x1$g;->h:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 302
    invoke-virtual {v7}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 305
    move-result-object v7

    .line 306
    iget-object v9, v0, Landroidx/compose/foundation/gestures/x1$g;->g:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 308
    move-object v10, v7

    .line 309
    check-cast v10, Ljava/util/Collection;

    .line 311
    invoke-interface {v10}, Ljava/util/Collection;->size()I

    .line 314
    move-result v10

    .line 315
    const/4 v11, 0x0

    .line 316
    :goto_d
    if-ge v11, v10, :cond_12

    .line 318
    invoke-interface {v7, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 321
    move-result-object v12

    .line 322
    move-object v13, v12

    .line 323
    check-cast v13, Landroidx/compose/ui/input/pointer/f0;

    .line 325
    invoke-virtual {v13}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 328
    move-result-wide v13

    .line 329
    iget-object v3, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 331
    check-cast v3, Landroidx/compose/ui/input/pointer/f0;

    .line 333
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 336
    move-result-wide v4

    .line 337
    invoke-static {v13, v14, v4, v5}, Landroidx/compose/ui/input/pointer/e0;->d(JJ)Z

    .line 340
    move-result v3

    .line 341
    if-eqz v3, :cond_11

    .line 343
    goto :goto_e

    .line 344
    :cond_11
    add-int/lit8 v11, v11, 0x1

    .line 346
    const/4 v3, 0x1

    .line 347
    const/4 v4, 0x0

    .line 348
    const/4 v5, 0x2

    .line 349
    goto :goto_d

    .line 350
    :cond_12
    const/4 v12, 0x0

    .line 351
    :goto_e
    iput-object v12, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 353
    :goto_f
    move-object v7, v8

    .line 354
    const/4 v3, 0x1

    .line 355
    const/4 v4, 0x0

    .line 356
    const/4 v5, 0x2

    .line 357
    goto/16 :goto_0

    .line 359
    :cond_13
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 361
    return-object v1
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/x1$g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/x1$g;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/x1$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
