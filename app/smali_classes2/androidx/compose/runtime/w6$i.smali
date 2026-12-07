.class final Landroidx/compose/runtime/w6$i;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "Recomposer.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/runtime/w6;->h1(Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    value = "SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$recompositionRunner$2\n+ 2 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 ScatterSetWrapper.kt\nandroidx/compose/runtime/collection/ScatterSetWrapperKt\n+ 5 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 StateObjectImpl.kt\nandroidx/compose/runtime/snapshots/ReaderKind$Companion\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1853:1\n35#2,5:1854\n33#3:1859\n33#3:1860\n41#4,3:1861\n46#4:1889\n48#4:1892\n231#5,3:1864\n200#5,7:1867\n211#5,3:1875\n214#5,2:1879\n217#5,6:1882\n234#5:1888\n1399#6:1874\n1270#6:1878\n54#7:1881\n1869#8,2:1890\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$recompositionRunner$2\n*L\n1079#1:1854,5\n1084#1:1859\n1054#1:1860\n1057#1:1861,3\n1057#1:1889\n1057#1:1892\n1057#1:1864,3\n1057#1:1867,7\n1057#1:1875,3\n1057#1:1879,2\n1057#1:1882,6\n1057#1:1888\n1057#1:1874\n1057#1:1878\n1060#1:1881\n1057#1:1890,2\n*E\n"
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
    c = "androidx.compose.runtime.Recomposer$recompositionRunner$2"
    f = "Recomposer.kt"
    i = {
        0x0,
        0x0
    }
    l = {
        0x439
    }
    m = "invokeSuspend"
    n = {
        "callingJob",
        "unregisterApplyObserver"
    }
    s = {
        "L$0",
        "L$1"
    }
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$recompositionRunner$2\n+ 2 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 ScatterSetWrapper.kt\nandroidx/compose/runtime/collection/ScatterSetWrapperKt\n+ 5 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 StateObjectImpl.kt\nandroidx/compose/runtime/snapshots/ReaderKind$Companion\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1853:1\n35#2,5:1854\n33#3:1859\n33#3:1860\n41#4,3:1861\n46#4:1889\n48#4:1892\n231#5,3:1864\n200#5,7:1867\n211#5,3:1875\n214#5,2:1879\n217#5,6:1882\n234#5:1888\n1399#6:1874\n1270#6:1878\n54#7:1881\n1869#8,2:1890\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$recompositionRunner$2\n*L\n1079#1:1854,5\n1084#1:1859\n1054#1:1860\n1057#1:1861,3\n1057#1:1889\n1057#1:1892\n1057#1:1864,3\n1057#1:1867,7\n1057#1:1875,3\n1057#1:1879,2\n1057#1:1882,6\n1057#1:1888\n1057#1:1874\n1057#1:1878\n1060#1:1881\n1057#1:1890,2\n*E\n"
    }
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field private synthetic c:Ljava/lang/Object;

.field final synthetic d:Landroidx/compose/runtime/w6;

.field final synthetic e:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Lkotlinx/coroutines/r0;",
            "Landroidx/compose/runtime/a4;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic f:Landroidx/compose/runtime/a4;


# direct methods
.method constructor <init>(Landroidx/compose/runtime/w6;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a4;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/w6;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Lkotlinx/coroutines/r0;",
            "-",
            "Landroidx/compose/runtime/a4;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Landroidx/compose/runtime/a4;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/runtime/w6$i;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/w6$i;->d:Landroidx/compose/runtime/w6;

    .line 3
    iput-object p2, p0, Landroidx/compose/runtime/w6$i;->e:Lkotlin/jvm/functions/Function3;

    .line 5
    iput-object p3, p0, Landroidx/compose/runtime/w6$i;->f:Landroidx/compose/runtime/a4;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
.end method

.method public static synthetic j(Landroidx/compose/runtime/w6;Ljava/util/Set;Landroidx/compose/runtime/snapshots/m;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/runtime/w6$i;->n(Landroidx/compose/runtime/w6;Ljava/util/Set;Landroidx/compose/runtime/snapshots/m;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Landroidx/compose/runtime/w6;Ljava/util/Set;Landroidx/compose/runtime/snapshots/m;)Lkotlin/Unit;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    invoke-static/range {p0 .. p0}, Landroidx/compose/runtime/w6;->Y(Landroidx/compose/runtime/w6;)Ljava/lang/Object;

    .line 6
    move-result-object v1

    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    invoke-static/range {p0 .. p0}, Landroidx/compose/runtime/w6;->b0(Landroidx/compose/runtime/w6;)Lkotlinx/coroutines/flow/i0;

    .line 11
    move-result-object v2

    .line 12
    invoke-interface {v2}, Lkotlinx/coroutines/flow/i0;->getValue()Ljava/lang/Object;

    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Landroidx/compose/runtime/w6$e;

    .line 18
    sget-object v3, Landroidx/compose/runtime/w6$e;->Idle:Landroidx/compose/runtime/w6$e;

    .line 20
    invoke-virtual {v2, v3}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 23
    move-result v2

    .line 24
    if-ltz v2, :cond_7

    .line 26
    invoke-static/range {p0 .. p0}, Landroidx/compose/runtime/w6;->X(Landroidx/compose/runtime/w6;)Landroidx/collection/s2;

    .line 29
    move-result-object v2

    .line 30
    instance-of v3, v0, Landroidx/compose/runtime/collection/g;

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v3, :cond_4

    .line 35
    check-cast v0, Landroidx/compose/runtime/collection/g;

    .line 37
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/g;->b()Landroidx/collection/j3;

    .line 40
    move-result-object v0

    .line 41
    iget-object v3, v0, Landroidx/collection/j3;->b:[Ljava/lang/Object;

    .line 43
    iget-object v0, v0, Landroidx/collection/j3;->a:[J

    .line 45
    array-length v5, v0

    .line 46
    add-int/lit8 v5, v5, -0x2

    .line 48
    if-ltz v5, :cond_6

    .line 50
    const/4 v6, 0x0

    .line 51
    move v7, v6

    .line 52
    :goto_0
    aget-wide v8, v0, v7

    .line 54
    not-long v10, v8

    .line 55
    const/4 v12, 0x7

    .line 56
    shl-long/2addr v10, v12

    .line 57
    and-long/2addr v10, v8

    .line 58
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 63
    and-long/2addr v10, v12

    .line 64
    cmp-long v10, v10, v12

    .line 66
    if-eqz v10, :cond_3

    .line 68
    sub-int v10, v7, v5

    .line 70
    not-int v10, v10

    .line 71
    ushr-int/lit8 v10, v10, 0x1f

    .line 73
    const/16 v11, 0x8

    .line 75
    rsub-int/lit8 v10, v10, 0x8

    .line 77
    move v12, v6

    .line 78
    :goto_1
    if-ge v12, v10, :cond_2

    .line 80
    const-wide/16 v13, 0xff

    .line 82
    and-long/2addr v13, v8

    .line 83
    const-wide/16 v15, 0x80

    .line 85
    cmp-long v13, v13, v15

    .line 87
    if-gez v13, :cond_1

    .line 89
    shl-int/lit8 v13, v7, 0x3

    .line 91
    add-int/2addr v13, v12

    .line 92
    aget-object v13, v3, v13

    .line 94
    instance-of v14, v13, Landroidx/compose/runtime/snapshots/d1;

    .line 96
    if-eqz v14, :cond_0

    .line 98
    move-object v14, v13

    .line 99
    check-cast v14, Landroidx/compose/runtime/snapshots/d1;

    .line 101
    invoke-virtual {v14, v4}, Landroidx/compose/runtime/snapshots/d1;->X(I)Z

    .line 104
    move-result v14

    .line 105
    if-nez v14, :cond_0

    .line 107
    goto :goto_2

    .line 108
    :catchall_0
    move-exception v0

    .line 109
    goto :goto_5

    .line 110
    :cond_0
    invoke-virtual {v2, v13}, Landroidx/collection/s2;->C(Ljava/lang/Object;)Z

    .line 113
    :cond_1
    :goto_2
    shr-long/2addr v8, v11

    .line 114
    add-int/lit8 v12, v12, 0x1

    .line 116
    goto :goto_1

    .line 117
    :cond_2
    if-ne v10, v11, :cond_6

    .line 119
    :cond_3
    if-eq v7, v5, :cond_6

    .line 121
    add-int/lit8 v7, v7, 0x1

    .line 123
    goto :goto_0

    .line 124
    :cond_4
    check-cast v0, Ljava/lang/Iterable;

    .line 126
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 129
    move-result-object v0

    .line 130
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 133
    move-result v3

    .line 134
    if-eqz v3, :cond_6

    .line 136
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 139
    move-result-object v3

    .line 140
    instance-of v5, v3, Landroidx/compose/runtime/snapshots/d1;

    .line 142
    if-eqz v5, :cond_5

    .line 144
    move-object v5, v3

    .line 145
    check-cast v5, Landroidx/compose/runtime/snapshots/d1;

    .line 147
    invoke-virtual {v5, v4}, Landroidx/compose/runtime/snapshots/d1;->X(I)Z

    .line 150
    move-result v5

    .line 151
    if-nez v5, :cond_5

    .line 153
    goto :goto_3

    .line 154
    :cond_5
    invoke-virtual {v2, v3}, Landroidx/collection/s2;->C(Ljava/lang/Object;)Z

    .line 157
    goto :goto_3

    .line 158
    :cond_6
    invoke-static/range {p0 .. p0}, Landroidx/compose/runtime/w6;->K(Landroidx/compose/runtime/w6;)Lkotlinx/coroutines/n;

    .line 161
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 162
    goto :goto_4

    .line 163
    :cond_7
    const/4 v0, 0x0

    .line 164
    :goto_4
    monitor-exit v1

    .line 165
    if-eqz v0, :cond_8

    .line 167
    sget-object v1, Lkotlin/Result;->b:Lkotlin/Result$Companion;

    .line 169
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 171
    invoke-interface {v0, v1}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 174
    :cond_8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 176
    return-object v0

    .line 177
    :goto_5
    monitor-exit v1

    .line 178
    throw v0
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
    new-instance v0, Landroidx/compose/runtime/w6$i;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/w6$i;->d:Landroidx/compose/runtime/w6;

    .line 5
    iget-object v2, p0, Landroidx/compose/runtime/w6$i;->e:Lkotlin/jvm/functions/Function3;

    .line 7
    iget-object v3, p0, Landroidx/compose/runtime/w6$i;->f:Landroidx/compose/runtime/a4;

    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Landroidx/compose/runtime/w6$i;-><init>(Landroidx/compose/runtime/w6;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a4;Lkotlin/coroutines/Continuation;)V

    .line 12
    iput-object p1, v0, Landroidx/compose/runtime/w6$i;->c:Ljava/lang/Object;

    .line 14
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/runtime/w6$i;->l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/runtime/w6$i;->b:I

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_1

    .line 9
    if-ne v1, v3, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/compose/runtime/w6$i;->a:Ljava/lang/Object;

    .line 13
    check-cast v0, Landroidx/compose/runtime/snapshots/h;

    .line 15
    iget-object v1, p0, Landroidx/compose/runtime/w6$i;->c:Ljava/lang/Object;

    .line 17
    check-cast v1, Lkotlinx/coroutines/m2;

    .line 19
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    goto/16 :goto_1

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto/16 :goto_4

    .line 27
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 29
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 31
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    throw p1

    .line 35
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 38
    iget-object p1, p0, Landroidx/compose/runtime/w6$i;->c:Ljava/lang/Object;

    .line 40
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 42
    invoke-interface {p1}, Lkotlinx/coroutines/r0;->getCoroutineContext()Lkotlin/coroutines/CoroutineContext;

    .line 45
    move-result-object p1

    .line 46
    invoke-static {p1}, Lkotlinx/coroutines/o2;->A(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/m2;

    .line 49
    move-result-object v1

    .line 50
    iget-object p1, p0, Landroidx/compose/runtime/w6$i;->d:Landroidx/compose/runtime/w6;

    .line 52
    invoke-static {p1, v1}, Landroidx/compose/runtime/w6;->j0(Landroidx/compose/runtime/w6;Lkotlinx/coroutines/m2;)V

    .line 55
    sget-object p1, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 57
    iget-object v4, p0, Landroidx/compose/runtime/w6$i;->d:Landroidx/compose/runtime/w6;

    .line 59
    new-instance v5, Landroidx/compose/runtime/x6;

    .line 61
    invoke-direct {v5, v4}, Landroidx/compose/runtime/x6;-><init>(Landroidx/compose/runtime/w6;)V

    .line 64
    invoke-virtual {p1, v5}, Landroidx/compose/runtime/snapshots/m$a;->t(Lkotlin/jvm/functions/Function2;)Landroidx/compose/runtime/snapshots/h;

    .line 67
    move-result-object p1

    .line 68
    sget-object v4, Landroidx/compose/runtime/w6;->E:Landroidx/compose/runtime/w6$a;

    .line 70
    iget-object v5, p0, Landroidx/compose/runtime/w6$i;->d:Landroidx/compose/runtime/w6;

    .line 72
    invoke-static {v5}, Landroidx/compose/runtime/w6;->T(Landroidx/compose/runtime/w6;)Landroidx/compose/runtime/w6$d;

    .line 75
    move-result-object v5

    .line 76
    invoke-static {v4, v5}, Landroidx/compose/runtime/w6$a;->a(Landroidx/compose/runtime/w6$a;Landroidx/compose/runtime/w6$d;)V

    .line 79
    :try_start_1
    iget-object v4, p0, Landroidx/compose/runtime/w6$i;->d:Landroidx/compose/runtime/w6;

    .line 81
    invoke-static {v4}, Landroidx/compose/runtime/w6;->c0(Landroidx/compose/runtime/w6;)Ljava/util/List;

    .line 84
    move-result-object v4

    .line 85
    move-object v5, v4

    .line 86
    check-cast v5, Ljava/util/Collection;

    .line 88
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 91
    move-result v5

    .line 92
    const/4 v6, 0x0

    .line 93
    :goto_0
    if-ge v6, v5, :cond_2

    .line 95
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 98
    move-result-object v7

    .line 99
    check-cast v7, Landroidx/compose/runtime/j1;

    .line 101
    invoke-interface {v7}, Landroidx/compose/runtime/j1;->q0()V

    .line 104
    add-int/lit8 v6, v6, 0x1

    .line 106
    goto :goto_0

    .line 107
    :catchall_1
    move-exception v0

    .line 108
    move-object v8, v0

    .line 109
    move-object v0, p1

    .line 110
    move-object p1, v8

    .line 111
    goto :goto_4

    .line 112
    :cond_2
    new-instance v4, Landroidx/compose/runtime/w6$i$a;

    .line 114
    iget-object v5, p0, Landroidx/compose/runtime/w6$i;->e:Lkotlin/jvm/functions/Function3;

    .line 116
    iget-object v6, p0, Landroidx/compose/runtime/w6$i;->f:Landroidx/compose/runtime/a4;

    .line 118
    invoke-direct {v4, v5, v6, v2}, Landroidx/compose/runtime/w6$i$a;-><init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a4;Lkotlin/coroutines/Continuation;)V

    .line 121
    iput-object v1, p0, Landroidx/compose/runtime/w6$i;->c:Ljava/lang/Object;

    .line 123
    iput-object p1, p0, Landroidx/compose/runtime/w6$i;->a:Ljava/lang/Object;

    .line 125
    iput v3, p0, Landroidx/compose/runtime/w6$i;->b:I

    .line 127
    invoke-static {v4, p0}, Lkotlinx/coroutines/s0;->g(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 130
    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 131
    if-ne v3, v0, :cond_3

    .line 133
    return-object v0

    .line 134
    :cond_3
    move-object v0, p1

    .line 135
    :goto_1
    invoke-interface {v0}, Landroidx/compose/runtime/snapshots/h;->dispose()V

    .line 138
    iget-object p1, p0, Landroidx/compose/runtime/w6$i;->d:Landroidx/compose/runtime/w6;

    .line 140
    invoke-static {p1}, Landroidx/compose/runtime/w6;->Y(Landroidx/compose/runtime/w6;)Ljava/lang/Object;

    .line 143
    move-result-object p1

    .line 144
    iget-object v0, p0, Landroidx/compose/runtime/w6$i;->d:Landroidx/compose/runtime/w6;

    .line 146
    monitor-enter p1

    .line 147
    :try_start_2
    invoke-static {v0}, Landroidx/compose/runtime/w6;->V(Landroidx/compose/runtime/w6;)Lkotlinx/coroutines/m2;

    .line 150
    move-result-object v3

    .line 151
    if-ne v3, v1, :cond_4

    .line 153
    invoke-static {v0, v2}, Landroidx/compose/runtime/w6;->o0(Landroidx/compose/runtime/w6;Lkotlinx/coroutines/m2;)V

    .line 156
    goto :goto_2

    .line 157
    :catchall_2
    move-exception v0

    .line 158
    goto :goto_3

    .line 159
    :cond_4
    :goto_2
    invoke-static {v0}, Landroidx/compose/runtime/w6;->K(Landroidx/compose/runtime/w6;)Lkotlinx/coroutines/n;

    .line 162
    move-result-object v0

    .line 163
    if-eqz v0, :cond_5

    .line 165
    const-string v0, "called outside of runRecomposeAndApplyChanges"

    .line 167
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 170
    :cond_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 172
    monitor-exit p1

    .line 173
    sget-object p1, Landroidx/compose/runtime/w6;->E:Landroidx/compose/runtime/w6$a;

    .line 175
    iget-object v1, p0, Landroidx/compose/runtime/w6$i;->d:Landroidx/compose/runtime/w6;

    .line 177
    invoke-static {v1}, Landroidx/compose/runtime/w6;->T(Landroidx/compose/runtime/w6;)Landroidx/compose/runtime/w6$d;

    .line 180
    move-result-object v1

    .line 181
    invoke-static {p1, v1}, Landroidx/compose/runtime/w6$a;->b(Landroidx/compose/runtime/w6$a;Landroidx/compose/runtime/w6$d;)V

    .line 184
    return-object v0

    .line 185
    :goto_3
    monitor-exit p1

    .line 186
    throw v0

    .line 187
    :goto_4
    invoke-interface {v0}, Landroidx/compose/runtime/snapshots/h;->dispose()V

    .line 190
    iget-object v0, p0, Landroidx/compose/runtime/w6$i;->d:Landroidx/compose/runtime/w6;

    .line 192
    invoke-static {v0}, Landroidx/compose/runtime/w6;->Y(Landroidx/compose/runtime/w6;)Ljava/lang/Object;

    .line 195
    move-result-object v0

    .line 196
    iget-object v3, p0, Landroidx/compose/runtime/w6$i;->d:Landroidx/compose/runtime/w6;

    .line 198
    monitor-enter v0

    .line 199
    :try_start_3
    invoke-static {v3}, Landroidx/compose/runtime/w6;->V(Landroidx/compose/runtime/w6;)Lkotlinx/coroutines/m2;

    .line 202
    move-result-object v4

    .line 203
    if-ne v4, v1, :cond_6

    .line 205
    invoke-static {v3, v2}, Landroidx/compose/runtime/w6;->o0(Landroidx/compose/runtime/w6;Lkotlinx/coroutines/m2;)V

    .line 208
    goto :goto_5

    .line 209
    :catchall_3
    move-exception p1

    .line 210
    goto :goto_6

    .line 211
    :cond_6
    :goto_5
    invoke-static {v3}, Landroidx/compose/runtime/w6;->K(Landroidx/compose/runtime/w6;)Lkotlinx/coroutines/n;

    .line 214
    move-result-object v1

    .line 215
    if-eqz v1, :cond_7

    .line 217
    const-string v1, "called outside of runRecomposeAndApplyChanges"

    .line 219
    invoke-static {v1}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 222
    :cond_7
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 224
    monitor-exit v0

    .line 225
    sget-object v0, Landroidx/compose/runtime/w6;->E:Landroidx/compose/runtime/w6$a;

    .line 227
    iget-object v1, p0, Landroidx/compose/runtime/w6$i;->d:Landroidx/compose/runtime/w6;

    .line 229
    invoke-static {v1}, Landroidx/compose/runtime/w6;->T(Landroidx/compose/runtime/w6;)Landroidx/compose/runtime/w6$d;

    .line 232
    move-result-object v1

    .line 233
    invoke-static {v0, v1}, Landroidx/compose/runtime/w6$a;->b(Landroidx/compose/runtime/w6$a;Landroidx/compose/runtime/w6$d;)V

    .line 236
    throw p1

    .line 237
    :goto_6
    monitor-exit v0

    .line 238
    throw p1
.end method

.method public final l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/runtime/w6$i;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/runtime/w6$i;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/runtime/w6$i;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
