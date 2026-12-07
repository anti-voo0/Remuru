.class final Landroidx/compose/foundation/gestures/y5$a;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "Transformable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/y5;->j(Landroidx/compose/ui/input/pointer/n0;Lkotlinx/coroutines/channels/p;Landroidx/compose/foundation/gestures/y3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    value = "SMAP\nTransformable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transformable.kt\nandroidx/compose/foundation/gestures/TransformableKt$detectNonTouchGestures$2\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,539:1\n69#2:540\n70#3:541\n23#4:542\n*S KotlinDebug\n*F\n+ 1 Transformable.kt\nandroidx/compose/foundation/gestures/TransformableKt$detectNonTouchGestures$2\n*L\n306#1:540\n306#1:541\n306#1:542\n*E\n"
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
    c = "androidx.compose.foundation.gestures.TransformableKt$detectNonTouchGestures$2"
    f = "Transformable.kt"
    i = {
        0x0,
        0x1,
        0x2,
        0x3
    }
    l = {
        0x120,
        0x13b,
        0x14b,
        0x15d
    }
    m = "invokeSuspend"
    n = {
        "$this$awaitPointerEventScope",
        "$this$awaitPointerEventScope",
        "$this$awaitPointerEventScope",
        "$this$awaitPointerEventScope"
    }
    s = {
        "L$0",
        "L$0",
        "L$0",
        "L$0"
    }
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTransformable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transformable.kt\nandroidx/compose/foundation/gestures/TransformableKt$detectNonTouchGestures$2\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,539:1\n69#2:540\n70#3:541\n23#4:542\n*S KotlinDebug\n*F\n+ 1 Transformable.kt\nandroidx/compose/foundation/gestures/TransformableKt$detectNonTouchGestures$2\n*L\n306#1:540\n306#1:541\n306#1:542\n*E\n"
    }
.end annotation


# instance fields
.field b:I

.field private synthetic c:Ljava/lang/Object;

.field final synthetic d:Lkotlin/coroutines/CoroutineContext;

.field final synthetic e:Landroidx/compose/foundation/gestures/y3;

.field final synthetic f:Lkotlinx/coroutines/channels/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/compose/foundation/gestures/r5;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lkotlin/coroutines/CoroutineContext;Landroidx/compose/foundation/gestures/y3;Lkotlinx/coroutines/channels/p;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/CoroutineContext;",
            "Landroidx/compose/foundation/gestures/y3;",
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/compose/foundation/gestures/r5;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/y5$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/y5$a;->d:Lkotlin/coroutines/CoroutineContext;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/y5$a;->e:Landroidx/compose/foundation/gestures/y3;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/gestures/y5$a;->f:Lkotlinx/coroutines/channels/p;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
.end method

.method private static final A(Landroidx/compose/ui/input/pointer/f0;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method private static final B(Landroidx/compose/ui/input/pointer/f0;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static synthetic j(Landroidx/compose/ui/input/pointer/f0;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static synthetic l(Landroidx/compose/ui/input/pointer/f0;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static synthetic n(Landroidx/compose/ui/input/pointer/f0;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method private static final z(Landroidx/compose/ui/input/pointer/f0;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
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
    new-instance v0, Landroidx/compose/foundation/gestures/y5$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/y5$a;->d:Lkotlin/coroutines/CoroutineContext;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/gestures/y5$a;->e:Landroidx/compose/foundation/gestures/y3;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/gestures/y5$a;->f:Lkotlinx/coroutines/channels/p;

    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Landroidx/compose/foundation/gestures/y5$a;-><init>(Lkotlin/coroutines/CoroutineContext;Landroidx/compose/foundation/gestures/y3;Lkotlinx/coroutines/channels/p;Lkotlin/coroutines/Continuation;)V

    .line 12
    iput-object p1, v0, Landroidx/compose/foundation/gestures/y5$a;->c:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/y5$a;->q(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v2, v1, Landroidx/compose/foundation/gestures/y5$a;->b:I

    .line 7
    const/4 v3, 0x4

    .line 8
    const/4 v4, 0x3

    .line 9
    const/4 v5, 0x2

    .line 10
    const/4 v6, 0x0

    .line 11
    const/4 v7, 0x1

    .line 12
    const/4 v8, 0x0

    .line 13
    if-eqz v2, :cond_4

    .line 15
    if-eq v2, v7, :cond_3

    .line 17
    if-eq v2, v5, :cond_2

    .line 19
    if-eq v2, v4, :cond_1

    .line 21
    if-ne v2, v3, :cond_0

    .line 23
    iget-object v2, v1, Landroidx/compose/foundation/gestures/y5$a;->c:Ljava/lang/Object;

    .line 25
    check-cast v2, Landroidx/compose/ui/input/pointer/c;

    .line 27
    :try_start_0
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    move-object/from16 v9, p1

    .line 32
    goto/16 :goto_8

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    goto/16 :goto_9

    .line 37
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 39
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 41
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 44
    throw v0

    .line 45
    :cond_1
    iget-object v2, v1, Landroidx/compose/foundation/gestures/y5$a;->c:Ljava/lang/Object;

    .line 47
    check-cast v2, Landroidx/compose/ui/input/pointer/c;

    .line 49
    :try_start_1
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 52
    move-object/from16 v9, p1

    .line 54
    goto/16 :goto_5

    .line 56
    :cond_2
    iget-object v2, v1, Landroidx/compose/foundation/gestures/y5$a;->c:Ljava/lang/Object;

    .line 58
    check-cast v2, Landroidx/compose/ui/input/pointer/c;

    .line 60
    :try_start_2
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 63
    move-object/from16 v9, p1

    .line 65
    goto/16 :goto_3

    .line 67
    :cond_3
    iget-object v2, v1, Landroidx/compose/foundation/gestures/y5$a;->c:Ljava/lang/Object;

    .line 69
    check-cast v2, Landroidx/compose/ui/input/pointer/c;

    .line 71
    :try_start_3
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 74
    move-object/from16 v9, p1

    .line 76
    goto :goto_1

    .line 77
    :cond_4
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 80
    iget-object v2, v1, Landroidx/compose/foundation/gestures/y5$a;->c:Ljava/lang/Object;

    .line 82
    check-cast v2, Landroidx/compose/ui/input/pointer/c;

    .line 84
    :goto_0
    iget-object v9, v1, Landroidx/compose/foundation/gestures/y5$a;->d:Lkotlin/coroutines/CoroutineContext;

    .line 86
    invoke-static {v9}, Lkotlinx/coroutines/o2;->D(Lkotlin/coroutines/CoroutineContext;)Z

    .line 89
    move-result v9

    .line 90
    if-eqz v9, :cond_f

    .line 92
    :cond_5
    :try_start_4
    iput-object v2, v1, Landroidx/compose/foundation/gestures/y5$a;->c:Ljava/lang/Object;

    .line 94
    iput v7, v1, Landroidx/compose/foundation/gestures/y5$a;->b:I

    .line 96
    invoke-static {v2, v8, v1, v7, v8}, Landroidx/compose/ui/input/pointer/c;->x1(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 99
    move-result-object v9

    .line 100
    if-ne v9, v0, :cond_6

    .line 102
    goto/16 :goto_7

    .line 104
    :cond_6
    :goto_1
    check-cast v9, Landroidx/compose/ui/input/pointer/s;

    .line 106
    iget-object v10, v1, Landroidx/compose/foundation/gestures/y5$a;->e:Landroidx/compose/foundation/gestures/y3;

    .line 108
    invoke-static {v2, v9, v10}, Landroidx/compose/foundation/gestures/y5;->b(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/s;Landroidx/compose/foundation/gestures/y3;)Lo0/g;

    .line 111
    move-result-object v10

    .line 112
    invoke-static {v2, v9}, Landroidx/compose/foundation/gestures/y5;->c(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/s;)Lo0/g;

    .line 115
    move-result-object v11

    .line 116
    invoke-static {v2, v9}, Landroidx/compose/foundation/gestures/y5;->d(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/s;)Ljava/lang/Float;

    .line 119
    move-result-object v12

    .line 120
    if-nez v10, :cond_7

    .line 122
    if-nez v11, :cond_7

    .line 124
    if-eqz v12, :cond_5

    .line 126
    :cond_7
    if-eqz v10, :cond_9

    .line 128
    invoke-virtual {v10}, Lo0/g;->B()J

    .line 131
    move-result-wide v10

    .line 132
    iget-object v12, v1, Landroidx/compose/foundation/gestures/y5$a;->f:Lkotlinx/coroutines/channels/p;

    .line 134
    sget-object v13, Landroidx/compose/foundation/gestures/r5$b;->a:Landroidx/compose/foundation/gestures/r5$b;

    .line 136
    invoke-interface {v12, v13}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    :goto_2
    const-wide v12, 0xffffffffL

    .line 144
    and-long/2addr v10, v12

    .line 145
    long-to-int v10, v10

    .line 146
    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 149
    move-result v10

    .line 150
    const v11, 0x44084000    # 545.0f

    .line 153
    div-float/2addr v10, v11

    .line 154
    const/high16 v11, 0x40000000    # 2.0f

    .line 156
    float-to-double v11, v11

    .line 157
    float-to-double v13, v10

    .line 158
    invoke-static {v11, v12, v13, v14}, Ljava/lang/Math;->pow(DD)D

    .line 161
    move-result-wide v10

    .line 162
    double-to-float v15, v10

    .line 163
    iget-object v10, v1, Landroidx/compose/foundation/gestures/y5$a;->f:Lkotlinx/coroutines/channels/p;

    .line 165
    new-instance v12, Landroidx/compose/foundation/gestures/r5$a;

    .line 167
    new-instance v11, Landroidx/compose/foundation/gestures/x5;

    .line 169
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 172
    invoke-static {v9, v6, v11, v7, v8}, Landroidx/compose/foundation/gestures/t5;->f(Landroidx/compose/ui/input/pointer/s;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)J

    .line 175
    move-result-wide v13

    .line 176
    sget-object v9, Lo0/g;->b:Lo0/g$a;

    .line 178
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 181
    invoke-static {}, Lo0/g;->c()J

    .line 184
    move-result-wide v16

    .line 185
    const/16 v18, 0x0

    .line 187
    const/16 v19, 0x0

    .line 189
    invoke-direct/range {v12 .. v19}, Landroidx/compose/foundation/gestures/r5$a;-><init>(JFJFLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 192
    invoke-interface {v10, v12}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    iput-object v2, v1, Landroidx/compose/foundation/gestures/y5$a;->c:Ljava/lang/Object;

    .line 197
    iput v5, v1, Landroidx/compose/foundation/gestures/y5$a;->b:I

    .line 199
    invoke-static {v2, v8, v1, v7, v8}, Landroidx/compose/ui/input/pointer/c;->x1(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 202
    move-result-object v9

    .line 203
    if-ne v9, v0, :cond_8

    .line 205
    goto/16 :goto_7

    .line 207
    :cond_8
    :goto_3
    check-cast v9, Landroidx/compose/ui/input/pointer/s;

    .line 209
    iget-object v10, v1, Landroidx/compose/foundation/gestures/y5$a;->e:Landroidx/compose/foundation/gestures/y3;

    .line 211
    invoke-static {v2, v9, v10}, Landroidx/compose/foundation/gestures/y5;->b(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/s;Landroidx/compose/foundation/gestures/y3;)Lo0/g;

    .line 214
    move-result-object v10

    .line 215
    if-eqz v10, :cond_d

    .line 217
    invoke-virtual {v10}, Lo0/g;->B()J

    .line 220
    move-result-wide v10

    .line 221
    goto :goto_2

    .line 222
    :cond_9
    if-eqz v11, :cond_b

    .line 224
    invoke-virtual {v11}, Lo0/g;->B()J

    .line 227
    move-result-wide v10

    .line 228
    iget-object v12, v1, Landroidx/compose/foundation/gestures/y5$a;->f:Lkotlinx/coroutines/channels/p;

    .line 230
    sget-object v13, Landroidx/compose/foundation/gestures/r5$b;->a:Landroidx/compose/foundation/gestures/r5$b;

    .line 232
    invoke-interface {v12, v13}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 235
    move-wide v14, v10

    .line 236
    :goto_4
    iget-object v10, v1, Landroidx/compose/foundation/gestures/y5$a;->f:Lkotlinx/coroutines/channels/p;

    .line 238
    move-object v11, v10

    .line 239
    new-instance v10, Landroidx/compose/foundation/gestures/r5$a;

    .line 241
    new-instance v12, Landroidx/compose/foundation/gestures/x5;

    .line 243
    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    .line 246
    invoke-static {v9, v6, v12, v7, v8}, Landroidx/compose/foundation/gestures/t5;->f(Landroidx/compose/ui/input/pointer/s;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)J

    .line 249
    move-result-wide v12

    .line 250
    const/16 v16, 0x0

    .line 252
    const/16 v17, 0x0

    .line 254
    move-object v9, v11

    .line 255
    move-wide v11, v12

    .line 256
    const/high16 v13, 0x3f800000    # 1.0f

    .line 258
    invoke-direct/range {v10 .. v17}, Landroidx/compose/foundation/gestures/r5$a;-><init>(JFJFLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 261
    invoke-interface {v9, v10}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 264
    iput-object v2, v1, Landroidx/compose/foundation/gestures/y5$a;->c:Ljava/lang/Object;

    .line 266
    iput v4, v1, Landroidx/compose/foundation/gestures/y5$a;->b:I

    .line 268
    invoke-static {v2, v8, v1, v7, v8}, Landroidx/compose/ui/input/pointer/c;->x1(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 271
    move-result-object v9

    .line 272
    if-ne v9, v0, :cond_a

    .line 274
    goto :goto_7

    .line 275
    :cond_a
    :goto_5
    check-cast v9, Landroidx/compose/ui/input/pointer/s;

    .line 277
    invoke-static {v2, v9}, Landroidx/compose/foundation/gestures/y5;->c(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/s;)Lo0/g;

    .line 280
    move-result-object v10

    .line 281
    if-eqz v10, :cond_d

    .line 283
    invoke-virtual {v10}, Lo0/g;->B()J

    .line 286
    move-result-wide v14

    .line 287
    goto :goto_4

    .line 288
    :cond_b
    if-eqz v12, :cond_e

    .line 290
    invoke-virtual {v12}, Ljava/lang/Number;->floatValue()F

    .line 293
    move-result v10

    .line 294
    iget-object v11, v1, Landroidx/compose/foundation/gestures/y5$a;->f:Lkotlinx/coroutines/channels/p;

    .line 296
    sget-object v12, Landroidx/compose/foundation/gestures/r5$b;->a:Landroidx/compose/foundation/gestures/r5$b;

    .line 298
    invoke-interface {v11, v12}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 301
    move v13, v10

    .line 302
    :goto_6
    iget-object v10, v1, Landroidx/compose/foundation/gestures/y5$a;->f:Lkotlinx/coroutines/channels/p;

    .line 304
    move-object v11, v10

    .line 305
    new-instance v10, Landroidx/compose/foundation/gestures/r5$a;

    .line 307
    new-instance v12, Landroidx/compose/foundation/gestures/x5;

    .line 309
    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    .line 312
    invoke-static {v9, v6, v12, v7, v8}, Landroidx/compose/foundation/gestures/t5;->f(Landroidx/compose/ui/input/pointer/s;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)J

    .line 315
    move-result-wide v14

    .line 316
    sget-object v9, Lo0/g;->b:Lo0/g$a;

    .line 318
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 321
    move-object v9, v11

    .line 322
    move-wide v11, v14

    .line 323
    invoke-static {}, Lo0/g;->c()J

    .line 326
    move-result-wide v14

    .line 327
    const/16 v16, 0x0

    .line 329
    const/16 v17, 0x0

    .line 331
    invoke-direct/range {v10 .. v17}, Landroidx/compose/foundation/gestures/r5$a;-><init>(JFJFLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 334
    invoke-interface {v9, v10}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 337
    iput-object v2, v1, Landroidx/compose/foundation/gestures/y5$a;->c:Ljava/lang/Object;

    .line 339
    iput v3, v1, Landroidx/compose/foundation/gestures/y5$a;->b:I

    .line 341
    invoke-static {v2, v8, v1, v7, v8}, Landroidx/compose/ui/input/pointer/c;->x1(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 344
    move-result-object v9

    .line 345
    if-ne v9, v0, :cond_c

    .line 347
    :goto_7
    return-object v0

    .line 348
    :cond_c
    :goto_8
    check-cast v9, Landroidx/compose/ui/input/pointer/s;

    .line 350
    invoke-static {v2, v9}, Landroidx/compose/foundation/gestures/y5;->d(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/s;)Ljava/lang/Float;

    .line 353
    move-result-object v10

    .line 354
    if-eqz v10, :cond_d

    .line 356
    invoke-virtual {v10}, Ljava/lang/Float;->floatValue()F

    .line 359
    move-result v13
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 360
    goto :goto_6

    .line 361
    :cond_d
    iget-object v9, v1, Landroidx/compose/foundation/gestures/y5$a;->f:Lkotlinx/coroutines/channels/p;

    .line 363
    sget-object v10, Landroidx/compose/foundation/gestures/r5$c;->a:Landroidx/compose/foundation/gestures/r5$c;

    .line 365
    invoke-interface {v9, v10}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 368
    goto/16 :goto_0

    .line 370
    :cond_e
    :try_start_5
    const-string v0, "One of zoomOffset, panOffset and scaleDelta must be non-null"

    .line 372
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 374
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 377
    throw v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 378
    :goto_9
    iget-object v2, v1, Landroidx/compose/foundation/gestures/y5$a;->f:Lkotlinx/coroutines/channels/p;

    .line 380
    sget-object v3, Landroidx/compose/foundation/gestures/r5$c;->a:Landroidx/compose/foundation/gestures/r5$c;

    .line 382
    invoke-interface {v2, v3}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 385
    throw v0

    .line 386
    :cond_f
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 388
    return-object v0
.end method

.method public final q(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/y5$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/y5$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/y5$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
