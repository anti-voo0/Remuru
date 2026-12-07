.class public final Landroidx/compose/material3/internal/y1;
.super Ljava/lang/Object;
.source "DragGestureDetectorCopy.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDragGestureDetectorCopy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetectorCopy.kt\nandroidx/compose/material3/internal/DragGestureDetectorCopyKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,136:1\n74#1,10:137\n84#1,4:156\n88#1,11:167\n99#1,18:181\n117#2,2:147\n34#2,6:149\n119#2:155\n34#2,6:160\n119#2:166\n117#2,2:199\n34#2,6:201\n119#2:207\n117#2,2:208\n34#2,6:210\n119#2:216\n117#2,2:217\n34#2,6:219\n119#2:225\n65#3:178\n60#4:179\n22#5:180\n118#6:226\n113#6:227\n63#7:228\n*S KotlinDebug\n*F\n+ 1 DragGestureDetectorCopy.kt\nandroidx/compose/material3/internal/DragGestureDetectorCopyKt\n*L\n42#1:137,10\n42#1:156,4\n42#1:167,11\n42#1:181,18\n42#1:147,2\n42#1:149,6\n42#1:155\n42#1:160,6\n42#1:166\n83#1:199,2\n83#1:201,6\n83#1:207\n87#1:208,2\n87#1:210,6\n87#1:216\n124#1:217,2\n124#1:219,6\n124#1:225\n46#1:178\n46#1:179\n46#1:180\n126#1:226\n127#1:227\n128#1:228\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a^\u0010\u000e\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u000326\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\u000c\u0008\u0007\u0012\u0008\u0008\u0008\u0012\u0004\u0008\u0008(\t\u0012\u0013\u0012\u00110\n\u00a2\u0006\u000c\u0008\u0007\u0012\u0008\u0008\u0008\u0012\u0004\u0008\u0008(\u000b\u0012\u0004\u0012\u00020\u000c0\u0005H\u0080@\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u001aT\u0010\u0013\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000c0\u00052\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\u0010H\u0082H\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001a\u001b\u0010\u0017\u001a\u00020\u0016*\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001a\u001b\u0010\u001a\u001a\u00020\n*\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u001d\"\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u001d\"\u0014\u0010 \u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u001d\u00a8\u0006!"
    }
    d2 = {
        "Landroidx/compose/ui/input/pointer/c;",
        "Landroidx/compose/ui/input/pointer/e0;",
        "pointerId",
        "Landroidx/compose/ui/input/pointer/t0;",
        "pointerType",
        "Lkotlin/Function2;",
        "Landroidx/compose/ui/input/pointer/f0;",
        "Lkotlin/ParameterName;",
        "name",
        "change",
        "",
        "overSlop",
        "",
        "onPointerSlopReached",
        "a",
        "(Landroidx/compose/ui/input/pointer/c;JILkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lkotlin/Function1;",
        "Lo0/g;",
        "getDragDirectionValue",
        "b",
        "(Landroidx/compose/ui/input/pointer/c;JILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/ui/input/pointer/s;",
        "",
        "c",
        "(Landroidx/compose/ui/input/pointer/s;J)Z",
        "Landroidx/compose/ui/platform/l5;",
        "d",
        "(Landroidx/compose/ui/platform/l5;I)F",
        "Landroidx/compose/ui/unit/i;",
        "F",
        "mouseSlop",
        "defaultTouchSlop",
        "mouseToTouchSlopRatio",
        "material3"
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
        "SMAP\nDragGestureDetectorCopy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetectorCopy.kt\nandroidx/compose/material3/internal/DragGestureDetectorCopyKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,136:1\n74#1,10:137\n84#1,4:156\n88#1,11:167\n99#1,18:181\n117#2,2:147\n34#2,6:149\n119#2:155\n34#2,6:160\n119#2:166\n117#2,2:199\n34#2,6:201\n119#2:207\n117#2,2:208\n34#2,6:210\n119#2:216\n117#2,2:217\n34#2,6:219\n119#2:225\n65#3:178\n60#4:179\n22#5:180\n118#6:226\n113#6:227\n63#7:228\n*S KotlinDebug\n*F\n+ 1 DragGestureDetectorCopy.kt\nandroidx/compose/material3/internal/DragGestureDetectorCopyKt\n*L\n42#1:137,10\n42#1:156,4\n42#1:167,11\n42#1:181,18\n42#1:147,2\n42#1:149,6\n42#1:155\n42#1:160,6\n42#1:166\n83#1:199,2\n83#1:201,6\n83#1:207\n87#1:208,2\n87#1:210,6\n87#1:216\n124#1:217,2\n124#1:219,6\n124#1:225\n46#1:178\n46#1:179\n46#1:180\n126#1:226\n127#1:227\n128#1:228\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F

.field private static final b:F

.field private static final c:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const-wide/high16 v0, 0x3fc0000000000000L    # 0.125

    .line 3
    double-to-float v0, v0

    .line 4
    sput v0, Landroidx/compose/material3/internal/y1;->a:F

    .line 6
    const/16 v1, 0x12

    .line 8
    int-to-float v1, v1

    .line 9
    sput v1, Landroidx/compose/material3/internal/y1;->b:F

    .line 11
    div-float/2addr v0, v1

    .line 12
    sput v0, Landroidx/compose/material3/internal/y1;->c:F

    .line 14
    return-void
.end method

.method public static final a(Landroidx/compose/ui/input/pointer/c;JILkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 19
    .param p0    # Landroidx/compose/ui/input/pointer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/c;",
            "JI",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/input/pointer/f0;",
            "-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/input/pointer/f0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    move-wide/from16 v0, p1

    .line 3
    move-object/from16 v2, p5

    .line 5
    instance-of v3, v2, Landroidx/compose/material3/internal/y1$a;

    .line 7
    if-eqz v3, :cond_0

    .line 9
    move-object v3, v2

    .line 10
    check-cast v3, Landroidx/compose/material3/internal/y1$a;

    .line 12
    iget v4, v3, Landroidx/compose/material3/internal/y1$a;->h:I

    .line 14
    const/high16 v5, -0x80000000

    .line 16
    and-int v6, v4, v5

    .line 18
    if-eqz v6, :cond_0

    .line 20
    sub-int/2addr v4, v5

    .line 21
    iput v4, v3, Landroidx/compose/material3/internal/y1$a;->h:I

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v3, Landroidx/compose/material3/internal/y1$a;

    .line 26
    invoke-direct {v3, v2}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 29
    :goto_0
    iget-object v2, v3, Landroidx/compose/material3/internal/y1$a;->g:Ljava/lang/Object;

    .line 31
    sget-object v4, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 33
    iget v5, v3, Landroidx/compose/material3/internal/y1$a;->h:I

    .line 35
    const/4 v6, 0x1

    .line 36
    const/4 v8, 0x2

    .line 37
    const/4 v9, 0x0

    .line 38
    if-eqz v5, :cond_3

    .line 40
    if-eq v5, v6, :cond_2

    .line 42
    if-ne v5, v8, :cond_1

    .line 44
    iget v0, v3, Landroidx/compose/material3/internal/y1$a;->f:F

    .line 46
    iget v1, v3, Landroidx/compose/material3/internal/y1$a;->e:F

    .line 48
    iget-object v5, v3, Landroidx/compose/material3/internal/y1$a;->d:Ljava/lang/Object;

    .line 50
    check-cast v5, Landroidx/compose/ui/input/pointer/f0;

    .line 52
    iget-object v10, v3, Landroidx/compose/material3/internal/y1$a;->c:Ljava/lang/Object;

    .line 54
    check-cast v10, Lkotlin/jvm/internal/Ref$LongRef;

    .line 56
    iget-object v11, v3, Landroidx/compose/material3/internal/y1$a;->b:Ljava/lang/Object;

    .line 58
    check-cast v11, Landroidx/compose/ui/input/pointer/c;

    .line 60
    iget-object v12, v3, Landroidx/compose/material3/internal/y1$a;->a:Ljava/lang/Object;

    .line 62
    check-cast v12, Lkotlin/jvm/functions/Function2;

    .line 64
    invoke-static {v2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 67
    move v2, v0

    .line 68
    move-object v0, v11

    .line 69
    move-object v11, v10

    .line 70
    move-object v10, v3

    .line 71
    move v3, v1

    .line 72
    move-object v1, v12

    .line 73
    goto/16 :goto_9

    .line 75
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 77
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 79
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 82
    throw v0

    .line 83
    :cond_2
    iget v0, v3, Landroidx/compose/material3/internal/y1$a;->f:F

    .line 85
    iget v1, v3, Landroidx/compose/material3/internal/y1$a;->e:F

    .line 87
    iget-object v5, v3, Landroidx/compose/material3/internal/y1$a;->c:Ljava/lang/Object;

    .line 89
    check-cast v5, Lkotlin/jvm/internal/Ref$LongRef;

    .line 91
    iget-object v10, v3, Landroidx/compose/material3/internal/y1$a;->b:Ljava/lang/Object;

    .line 93
    check-cast v10, Landroidx/compose/ui/input/pointer/c;

    .line 95
    iget-object v11, v3, Landroidx/compose/material3/internal/y1$a;->a:Ljava/lang/Object;

    .line 97
    check-cast v11, Lkotlin/jvm/functions/Function2;

    .line 99
    invoke-static {v2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 102
    move-object/from16 v18, v3

    .line 104
    move v3, v0

    .line 105
    move-object v0, v10

    .line 106
    move-object/from16 v10, v18

    .line 108
    move-object/from16 v18, v5

    .line 110
    move v5, v1

    .line 111
    move-object v1, v11

    .line 112
    move-object/from16 v11, v18

    .line 114
    goto :goto_2

    .line 115
    :cond_3
    invoke-static {v2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 118
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/input/pointer/c;->Z8()Landroidx/compose/ui/input/pointer/s;

    .line 121
    move-result-object v2

    .line 122
    invoke-static {v2, v0, v1}, Landroidx/compose/material3/internal/y1;->c(Landroidx/compose/ui/input/pointer/s;J)Z

    .line 125
    move-result v2

    .line 126
    if-eqz v2, :cond_4

    .line 128
    goto/16 :goto_a

    .line 130
    :cond_4
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/input/pointer/c;->c()Landroidx/compose/ui/platform/l5;

    .line 133
    move-result-object v2

    .line 134
    move/from16 v5, p3

    .line 136
    invoke-static {v2, v5}, Landroidx/compose/material3/internal/y1;->d(Landroidx/compose/ui/platform/l5;I)F

    .line 139
    move-result v2

    .line 140
    new-instance v5, Lkotlin/jvm/internal/Ref$LongRef;

    .line 142
    invoke-direct {v5}, Lkotlin/jvm/internal/Ref$LongRef;-><init>()V

    .line 145
    iput-wide v0, v5, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 147
    move-object/from16 v0, p0

    .line 149
    move-object/from16 v1, p4

    .line 151
    move-object v10, v5

    .line 152
    move-object v5, v3

    .line 153
    move v3, v2

    .line 154
    const/4 v2, 0x0

    .line 155
    :goto_1
    iput-object v1, v5, Landroidx/compose/material3/internal/y1$a;->a:Ljava/lang/Object;

    .line 157
    iput-object v0, v5, Landroidx/compose/material3/internal/y1$a;->b:Ljava/lang/Object;

    .line 159
    iput-object v10, v5, Landroidx/compose/material3/internal/y1$a;->c:Ljava/lang/Object;

    .line 161
    iput-object v9, v5, Landroidx/compose/material3/internal/y1$a;->d:Ljava/lang/Object;

    .line 163
    iput v3, v5, Landroidx/compose/material3/internal/y1$a;->e:F

    .line 165
    iput v2, v5, Landroidx/compose/material3/internal/y1$a;->f:F

    .line 167
    iput v6, v5, Landroidx/compose/material3/internal/y1$a;->h:I

    .line 169
    invoke-static {v0, v9, v5, v6, v9}, Landroidx/compose/ui/input/pointer/c;->x1(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 172
    move-result-object v11

    .line 173
    if-ne v11, v4, :cond_5

    .line 175
    goto/16 :goto_8

    .line 177
    :cond_5
    move/from16 v18, v3

    .line 179
    move v3, v2

    .line 180
    move-object v2, v11

    .line 181
    move-object v11, v10

    .line 182
    move-object v10, v5

    .line 183
    move/from16 v5, v18

    .line 185
    :goto_2
    check-cast v2, Landroidx/compose/ui/input/pointer/s;

    .line 187
    invoke-virtual {v2}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 190
    move-result-object v12

    .line 191
    move-object v13, v12

    .line 192
    check-cast v13, Ljava/util/Collection;

    .line 194
    invoke-interface {v13}, Ljava/util/Collection;->size()I

    .line 197
    move-result v13

    .line 198
    const/4 v15, 0x0

    .line 199
    :goto_3
    if-ge v15, v13, :cond_7

    .line 201
    invoke-interface {v12, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 204
    move-result-object v16

    .line 205
    move-object/from16 v17, v16

    .line 207
    check-cast v17, Landroidx/compose/ui/input/pointer/f0;

    .line 209
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 212
    move-result-wide v6

    .line 213
    move/from16 v17, v15

    .line 215
    iget-wide v14, v11, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 217
    invoke-static {v6, v7, v14, v15}, Landroidx/compose/ui/input/pointer/e0;->d(JJ)Z

    .line 220
    move-result v6

    .line 221
    if-eqz v6, :cond_6

    .line 223
    goto :goto_4

    .line 224
    :cond_6
    add-int/lit8 v15, v17, 0x1

    .line 226
    const/4 v6, 0x1

    .line 227
    goto :goto_3

    .line 228
    :cond_7
    move-object/from16 v16, v9

    .line 230
    :goto_4
    invoke-static/range {v16 .. v16}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 233
    move-object/from16 v6, v16

    .line 235
    check-cast v6, Landroidx/compose/ui/input/pointer/f0;

    .line 237
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 240
    move-result v7

    .line 241
    if-eqz v7, :cond_8

    .line 243
    goto/16 :goto_a

    .line 245
    :cond_8
    invoke-static {v6}, Landroidx/compose/ui/input/pointer/t;->e(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 248
    move-result v7

    .line 249
    if-eqz v7, :cond_d

    .line 251
    invoke-virtual {v2}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 254
    move-result-object v2

    .line 255
    move-object v6, v2

    .line 256
    check-cast v6, Ljava/util/Collection;

    .line 258
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 261
    move-result v6

    .line 262
    const/4 v14, 0x0

    .line 263
    :goto_5
    if-ge v14, v6, :cond_a

    .line 265
    invoke-interface {v2, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 268
    move-result-object v7

    .line 269
    move-object v12, v7

    .line 270
    check-cast v12, Landroidx/compose/ui/input/pointer/f0;

    .line 272
    invoke-virtual {v12}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 275
    move-result v12

    .line 276
    if-eqz v12, :cond_9

    .line 278
    goto :goto_6

    .line 279
    :cond_9
    add-int/lit8 v14, v14, 0x1

    .line 281
    goto :goto_5

    .line 282
    :cond_a
    move-object v7, v9

    .line 283
    :goto_6
    check-cast v7, Landroidx/compose/ui/input/pointer/f0;

    .line 285
    if-nez v7, :cond_b

    .line 287
    goto :goto_a

    .line 288
    :cond_b
    invoke-virtual {v7}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 291
    move-result-wide v6

    .line 292
    iput-wide v6, v11, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 294
    move v2, v3

    .line 295
    move v3, v5

    .line 296
    :cond_c
    move-object v5, v10

    .line 297
    move-object v10, v11

    .line 298
    :goto_7
    const/4 v6, 0x1

    .line 299
    goto/16 :goto_1

    .line 301
    :cond_d
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 304
    move-result-wide v12

    .line 305
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/f0;->B()J

    .line 308
    move-result-wide v14

    .line 309
    const/16 v2, 0x20

    .line 311
    shr-long/2addr v12, v2

    .line 312
    long-to-int v7, v12

    .line 313
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 316
    move-result v7

    .line 317
    shr-long v12, v14, v2

    .line 319
    long-to-int v2, v12

    .line 320
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 323
    move-result v2

    .line 324
    sub-float/2addr v7, v2

    .line 325
    add-float v2, v7, v3

    .line 327
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 330
    move-result v3

    .line 331
    cmpg-float v3, v3, v5

    .line 333
    if-gez v3, :cond_f

    .line 335
    sget-object v3, Landroidx/compose/ui/input/pointer/u;->Final:Landroidx/compose/ui/input/pointer/u;

    .line 337
    iput-object v1, v10, Landroidx/compose/material3/internal/y1$a;->a:Ljava/lang/Object;

    .line 339
    iput-object v0, v10, Landroidx/compose/material3/internal/y1$a;->b:Ljava/lang/Object;

    .line 341
    iput-object v11, v10, Landroidx/compose/material3/internal/y1$a;->c:Ljava/lang/Object;

    .line 343
    iput-object v6, v10, Landroidx/compose/material3/internal/y1$a;->d:Ljava/lang/Object;

    .line 345
    iput v5, v10, Landroidx/compose/material3/internal/y1$a;->e:F

    .line 347
    iput v2, v10, Landroidx/compose/material3/internal/y1$a;->f:F

    .line 349
    iput v8, v10, Landroidx/compose/material3/internal/y1$a;->h:I

    .line 351
    invoke-interface {v0, v3, v10}, Landroidx/compose/ui/input/pointer/c;->W8(Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 354
    move-result-object v3

    .line 355
    if-ne v3, v4, :cond_e

    .line 357
    :goto_8
    return-object v4

    .line 358
    :cond_e
    move v3, v5

    .line 359
    move-object v5, v6

    .line 360
    :goto_9
    invoke-virtual {v5}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 363
    move-result v5

    .line 364
    if-eqz v5, :cond_c

    .line 366
    :goto_a
    return-object v9

    .line 367
    :cond_f
    invoke-static {v2}, Ljava/lang/Math;->signum(F)F

    .line 370
    move-result v3

    .line 371
    mul-float/2addr v3, v5

    .line 372
    sub-float/2addr v2, v3

    .line 373
    new-instance v3, Ljava/lang/Float;

    .line 375
    invoke-direct {v3, v2}, Ljava/lang/Float;-><init>(F)V

    .line 378
    invoke-interface {v1, v6, v3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 381
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 384
    move-result v2

    .line 385
    if-eqz v2, :cond_10

    .line 387
    return-object v6

    .line 388
    :cond_10
    move v3, v5

    .line 389
    move-object v5, v10

    .line 390
    move-object v10, v11

    .line 391
    const/4 v2, 0x0

    .line 392
    goto :goto_7
.end method

.method private static final b(Landroidx/compose/ui/input/pointer/c;JILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/c;",
            "JI",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/input/pointer/f0;",
            "-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lo0/g;",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/input/pointer/f0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-wide/from16 v1, p1

    .line 5
    move-object/from16 v3, p5

    .line 7
    move-object/from16 v4, p6

    .line 9
    invoke-interface {v0}, Landroidx/compose/ui/input/pointer/c;->Z8()Landroidx/compose/ui/input/pointer/s;

    .line 12
    move-result-object v5

    .line 13
    invoke-static {v5, v1, v2}, Landroidx/compose/material3/internal/y1;->c(Landroidx/compose/ui/input/pointer/s;J)Z

    .line 16
    move-result v5

    .line 17
    const/4 v6, 0x0

    .line 18
    if-eqz v5, :cond_0

    .line 20
    goto/16 :goto_6

    .line 22
    :cond_0
    invoke-interface {v0}, Landroidx/compose/ui/input/pointer/c;->c()Landroidx/compose/ui/platform/l5;

    .line 25
    move-result-object v5

    .line 26
    move/from16 v7, p3

    .line 28
    invoke-static {v5, v7}, Landroidx/compose/material3/internal/y1;->d(Landroidx/compose/ui/platform/l5;I)F

    .line 31
    move-result v5

    .line 32
    new-instance v7, Lkotlin/jvm/internal/Ref$LongRef;

    .line 34
    invoke-direct {v7}, Lkotlin/jvm/internal/Ref$LongRef;-><init>()V

    .line 37
    iput-wide v1, v7, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 39
    const/4 v2, 0x0

    .line 40
    :goto_0
    const/4 v8, 0x1

    .line 41
    invoke-static {v0, v6, v4, v8, v6}, Landroidx/compose/ui/input/pointer/c;->x1(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 44
    move-result-object v8

    .line 45
    check-cast v8, Landroidx/compose/ui/input/pointer/s;

    .line 47
    invoke-virtual {v8}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 50
    move-result-object v9

    .line 51
    move-object v10, v9

    .line 52
    check-cast v10, Ljava/util/Collection;

    .line 54
    invoke-interface {v10}, Ljava/util/Collection;->size()I

    .line 57
    move-result v10

    .line 58
    const/4 v11, 0x0

    .line 59
    move v12, v11

    .line 60
    :goto_1
    if-ge v12, v10, :cond_2

    .line 62
    invoke-interface {v9, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    move-result-object v13

    .line 66
    move-object v14, v13

    .line 67
    check-cast v14, Landroidx/compose/ui/input/pointer/f0;

    .line 69
    invoke-virtual {v14}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 72
    move-result-wide v14

    .line 73
    move/from16 p2, v2

    .line 75
    iget-wide v1, v7, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 77
    invoke-static {v14, v15, v1, v2}, Landroidx/compose/ui/input/pointer/e0;->d(JJ)Z

    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_1

    .line 83
    goto :goto_2

    .line 84
    :cond_1
    add-int/lit8 v12, v12, 0x1

    .line 86
    move/from16 v2, p2

    .line 88
    goto :goto_1

    .line 89
    :cond_2
    move/from16 p2, v2

    .line 91
    move-object v13, v6

    .line 92
    :goto_2
    invoke-static {v13}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 95
    check-cast v13, Landroidx/compose/ui/input/pointer/f0;

    .line 97
    invoke-virtual {v13}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 100
    move-result v1

    .line 101
    if-eqz v1, :cond_3

    .line 103
    goto/16 :goto_6

    .line 105
    :cond_3
    invoke-static {v13}, Landroidx/compose/ui/input/pointer/t;->e(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 108
    move-result v1

    .line 109
    if-eqz v1, :cond_7

    .line 111
    invoke-virtual {v8}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 114
    move-result-object v1

    .line 115
    move-object v2, v1

    .line 116
    check-cast v2, Ljava/util/Collection;

    .line 118
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 121
    move-result v2

    .line 122
    :goto_3
    if-ge v11, v2, :cond_5

    .line 124
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 127
    move-result-object v8

    .line 128
    move-object v9, v8

    .line 129
    check-cast v9, Landroidx/compose/ui/input/pointer/f0;

    .line 131
    invoke-virtual {v9}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 134
    move-result v9

    .line 135
    if-eqz v9, :cond_4

    .line 137
    goto :goto_4

    .line 138
    :cond_4
    add-int/lit8 v11, v11, 0x1

    .line 140
    goto :goto_3

    .line 141
    :cond_5
    move-object v8, v6

    .line 142
    :goto_4
    check-cast v8, Landroidx/compose/ui/input/pointer/f0;

    .line 144
    if-nez v8, :cond_6

    .line 146
    goto :goto_6

    .line 147
    :cond_6
    invoke-virtual {v8}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 150
    move-result-wide v1

    .line 151
    iput-wide v1, v7, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 153
    move/from16 v1, p2

    .line 155
    :goto_5
    move-object/from16 v2, p4

    .line 157
    goto :goto_7

    .line 158
    :cond_7
    invoke-virtual {v13}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 161
    move-result-wide v1

    .line 162
    invoke-virtual {v13}, Landroidx/compose/ui/input/pointer/f0;->B()J

    .line 165
    move-result-wide v8

    .line 166
    invoke-static {v1, v2}, Lo0/g;->d(J)Lo0/g;

    .line 169
    move-result-object v1

    .line 170
    invoke-interface {v3, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    move-result-object v1

    .line 174
    check-cast v1, Ljava/lang/Number;

    .line 176
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 179
    move-result v1

    .line 180
    invoke-static {v8, v9}, Lo0/g;->d(J)Lo0/g;

    .line 183
    move-result-object v2

    .line 184
    invoke-interface {v3, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    move-result-object v2

    .line 188
    check-cast v2, Ljava/lang/Number;

    .line 190
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 193
    move-result v2

    .line 194
    sub-float/2addr v1, v2

    .line 195
    add-float v2, v1, p2

    .line 197
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 200
    move-result v1

    .line 201
    cmpg-float v1, v1, v5

    .line 203
    if-gez v1, :cond_9

    .line 205
    sget-object v1, Landroidx/compose/ui/input/pointer/u;->Final:Landroidx/compose/ui/input/pointer/u;

    .line 207
    invoke-interface {v0, v1, v4}, Landroidx/compose/ui/input/pointer/c;->W8(Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 210
    invoke-virtual {v13}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 213
    move-result v1

    .line 214
    if-eqz v1, :cond_8

    .line 216
    :goto_6
    return-object v6

    .line 217
    :cond_8
    move v1, v2

    .line 218
    goto :goto_5

    .line 219
    :cond_9
    invoke-static {v2}, Ljava/lang/Math;->signum(F)F

    .line 222
    move-result v1

    .line 223
    mul-float/2addr v1, v5

    .line 224
    sub-float/2addr v2, v1

    .line 225
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 228
    move-result-object v1

    .line 229
    move-object/from16 v2, p4

    .line 231
    invoke-interface {v2, v13, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 234
    invoke-virtual {v13}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 237
    move-result v1

    .line 238
    if-eqz v1, :cond_a

    .line 240
    return-object v13

    .line 241
    :cond_a
    const/4 v1, 0x0

    .line 242
    :goto_7
    move v2, v1

    .line 243
    goto/16 :goto_0
.end method

.method private static final c(Landroidx/compose/ui/input/pointer/s;J)Z
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Ljava/util/Collection;

    .line 8
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    move v2, v1

    .line 14
    :goto_0
    if-ge v2, v0, :cond_1

    .line 16
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v3

    .line 20
    move-object v4, v3

    .line 21
    check-cast v4, Landroidx/compose/ui/input/pointer/f0;

    .line 23
    invoke-virtual {v4}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 26
    move-result-wide v4

    .line 27
    invoke-static {v4, v5, p1, p2}, Landroidx/compose/ui/input/pointer/e0;->d(JJ)Z

    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_0

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v3, 0x0

    .line 38
    :goto_1
    check-cast v3, Landroidx/compose/ui/input/pointer/f0;

    .line 40
    const/4 p0, 0x1

    .line 41
    if-eqz v3, :cond_2

    .line 43
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 46
    move-result p1

    .line 47
    if-ne p1, p0, :cond_2

    .line 49
    move v1, p0

    .line 50
    :cond_2
    xor-int/2addr p0, v1

    .line 51
    return p0
.end method

.method public static final d(Landroidx/compose/ui/platform/l5;I)F
    .locals 1
    .param p0    # Landroidx/compose/ui/platform/l5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->b()I

    .line 9
    move-result v0

    .line 10
    if-ne p1, v0, :cond_0

    .line 12
    invoke-interface {p0}, Landroidx/compose/ui/platform/l5;->g()F

    .line 15
    move-result p0

    .line 16
    sget p1, Landroidx/compose/material3/internal/y1;->c:F

    .line 18
    mul-float/2addr p0, p1

    .line 19
    return p0

    .line 20
    :cond_0
    invoke-interface {p0}, Landroidx/compose/ui/platform/l5;->g()F

    .line 23
    move-result p0

    .line 24
    return p0
.end method
