.class final Landroidx/paging/c2$g$b;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "PageFetcher.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/c2$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/paging/c2$a<",
        "TKey;TValue;>;",
        "Landroidx/paging/c2$b;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Landroidx/paging/c2$a<",
        "TKey;TValue;>;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPageFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1$2\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,397:1\n33#2,10:398\n33#2,10:411\n33#2,10:421\n295#3,2:408\n1#4:410\n*S KotlinDebug\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1$2\n*L\n149#1:398,10\n163#1:411,10\n170#1:421,10\n156#1:408,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000\"\u0008\u0008\u0001\u0010\u0002*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\n\u00a2\u0006\u0004\u0008\u0007\u0010\u0008"
    }
    d2 = {
        "",
        "Key",
        "Value",
        "Landroidx/paging/c2$a;",
        "currentGeneration",
        "Landroidx/paging/c2$b;",
        "loadRequest",
        "<anonymous>",
        "(Landroidx/paging/c2$a;Landroidx/paging/c2$b;)Landroidx/paging/c2$a;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.paging.PageFetcher$flow$1$2"
    f = "PageFetcher.kt"
    i = {
        0x1,
        0x1,
        0x2,
        0x2,
        0x2,
        0x2,
        0x3,
        0x3,
        0x3,
        0x3,
        0x4,
        0x4,
        0x4,
        0x5
    }
    l = {
        0x5a,
        0x6c,
        0x70,
        0xa2,
        0xa8,
        0xd3
    }
    m = "invokeSuspend"
    n = {
        "currentGeneration",
        "loadRequest",
        "currentGeneration",
        "loadRequest",
        "newPagingSource",
        "currentPagingState",
        "currentGeneration",
        "newPagingSource",
        "currentPagingState",
        "item",
        "currentGeneration",
        "newPagingSource",
        "currentPagingState",
        "currentGeneration"
    }
    s = {
        "L$0",
        "L$1",
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$0",
        "L$1",
        "L$2",
        "L$0"
    }
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPageFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1$2\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,397:1\n33#2,10:398\n33#2,10:411\n33#2,10:421\n295#3,2:408\n1#4:410\n*S KotlinDebug\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1$2\n*L\n149#1:398,10\n163#1:411,10\n170#1:421,10\n156#1:408,2\n*E\n"
    }
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:I

.field synthetic e:Ljava/lang/Object;

.field synthetic f:Ljava/lang/Object;

.field final synthetic g:Landroidx/paging/u4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/u4<",
            "TKey;TValue;>;"
        }
    .end annotation
.end field

.field final synthetic h:Landroidx/paging/c2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/c2<",
            "TKey;TValue;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/paging/u4;Landroidx/paging/c2;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/u4<",
            "TKey;TValue;>;",
            "Landroidx/paging/c2<",
            "TKey;TValue;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/c2$g$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/paging/c2$g$b;->g:Landroidx/paging/u4;

    .line 3
    iput-object p2, p0, Landroidx/paging/c2$g$b;->h:Landroidx/paging/c2;

    .line 5
    const/4 p1, 0x3

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .prologue
    move-object/from16 v0, p0

    .line 1
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 2
    iget v2, v0, Landroidx/paging/c2$g$b;->d:I

    const/4 v3, 0x0

    const-string v4, "message"

    const-string v5, "Refresh key "

    const/4 v6, 0x3

    const/4 v7, 0x1

    const/4 v8, 0x0

    packed-switch v2, :pswitch_data_0

    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :pswitch_0
    iget-object v1, v0, Landroidx/paging/c2$g$b;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/paging/c2$a;

    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    return-object v1

    :pswitch_1
    iget-object v1, v0, Landroidx/paging/c2$g$b;->a:Ljava/lang/Object;

    check-cast v1, Lkotlin/jvm/internal/Ref$ObjectRef;

    iget-object v2, v0, Landroidx/paging/c2$g$b;->f:Ljava/lang/Object;

    check-cast v2, Landroidx/paging/w3;

    iget-object v9, v0, Landroidx/paging/c2$g$b;->e:Ljava/lang/Object;

    check-cast v9, Landroidx/paging/c2$a;

    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    move-object v11, v9

    move-object/from16 v9, p1

    goto/16 :goto_8

    :pswitch_2
    iget-object v1, v0, Landroidx/paging/c2$g$b;->b:Ljava/lang/Object;

    iget-object v2, v0, Landroidx/paging/c2$g$b;->a:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/internal/Ref$ObjectRef;

    iget-object v3, v0, Landroidx/paging/c2$g$b;->f:Ljava/lang/Object;

    check-cast v3, Landroidx/paging/w3;

    iget-object v9, v0, Landroidx/paging/c2$g$b;->e:Ljava/lang/Object;

    check-cast v9, Landroidx/paging/c2$a;

    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    move-object v10, v3

    move-object/from16 v3, p1

    goto/16 :goto_6

    :pswitch_3
    iget-object v2, v0, Landroidx/paging/c2$g$b;->c:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/internal/Ref$ObjectRef;

    iget-object v9, v0, Landroidx/paging/c2$g$b;->b:Ljava/lang/Object;

    check-cast v9, Lkotlin/jvm/internal/Ref$ObjectRef;

    iget-object v10, v0, Landroidx/paging/c2$g$b;->a:Ljava/lang/Object;

    check-cast v10, Landroidx/paging/w3;

    iget-object v11, v0, Landroidx/paging/c2$g$b;->f:Ljava/lang/Object;

    check-cast v11, Landroidx/paging/c2$b;

    iget-object v12, v0, Landroidx/paging/c2$g$b;->e:Ljava/lang/Object;

    check-cast v12, Landroidx/paging/c2$a;

    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    move-object v13, v9

    move-object v9, v2

    move-object v2, v13

    move-object v13, v11

    move-object v11, v12

    move-object/from16 v12, p1

    goto/16 :goto_2

    :pswitch_4
    iget-object v2, v0, Landroidx/paging/c2$g$b;->f:Ljava/lang/Object;

    check-cast v2, Landroidx/paging/c2$b;

    iget-object v9, v0, Landroidx/paging/c2$g$b;->e:Ljava/lang/Object;

    check-cast v9, Landroidx/paging/c2$a;

    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    move-object/from16 v10, p1

    :cond_0
    move-object v11, v2

    goto/16 :goto_1

    :pswitch_5
    iget-object v1, v0, Landroidx/paging/c2$g$b;->e:Ljava/lang/Object;

    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    move-object/from16 v3, p1

    move-object v10, v1

    goto :goto_0

    :pswitch_6
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    iget-object v2, v0, Landroidx/paging/c2$g$b;->e:Ljava/lang/Object;

    move-object v9, v2

    check-cast v9, Landroidx/paging/c2$a;

    iget-object v2, v0, Landroidx/paging/c2$g$b;->f:Ljava/lang/Object;

    check-cast v2, Landroidx/paging/c2$b;

    .line 3
    instance-of v10, v2, Landroidx/paging/c2$b$c;

    if-eqz v10, :cond_16

    .line 4
    move-object v10, v2

    check-cast v10, Landroidx/paging/c2$b$c;

    invoke-virtual {v10}, Landroidx/paging/c2$b$c;->b()Z

    move-result v10

    if-eqz v10, :cond_1

    .line 5
    iget-object v10, v0, Landroidx/paging/c2$g$b;->g:Landroidx/paging/u4;

    if-eqz v10, :cond_1

    invoke-interface {v10}, Landroidx/paging/w4;->b()V

    :cond_1
    if-nez v9, :cond_3

    .line 6
    iget-object v2, v0, Landroidx/paging/c2$g$b;->h:Landroidx/paging/c2;

    invoke-static {v2}, Landroidx/paging/c2;->c(Landroidx/paging/c2;)Ljava/lang/Object;

    move-result-object v2

    .line 7
    iget-object v3, v0, Landroidx/paging/c2$g$b;->h:Landroidx/paging/c2;

    iput-object v2, v0, Landroidx/paging/c2$g$b;->e:Ljava/lang/Object;

    iput v7, v0, Landroidx/paging/c2$g$b;->d:I

    invoke-static {v3, v8, v0}, Landroidx/paging/c2;->a(Landroidx/paging/c2;Landroidx/paging/w3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v1, :cond_2

    goto/16 :goto_c

    :cond_2
    move-object v10, v2

    .line 8
    :goto_0
    move-object v11, v3

    check-cast v11, Landroidx/paging/w3;

    .line 9
    iget-object v1, v0, Landroidx/paging/c2$g$b;->h:Landroidx/paging/c2;

    invoke-static {v1}, Landroidx/paging/c2;->b(Landroidx/paging/c2;)Landroidx/paging/c3;

    move-result-object v12

    .line 10
    iget-object v1, v0, Landroidx/paging/c2$g$b;->h:Landroidx/paging/c2;

    invoke-static {v1}, Landroidx/paging/c2;->e(Landroidx/paging/c2;)Landroidx/paging/w;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/paging/w;->a()Lkotlinx/coroutines/flow/i;

    move-result-object v13

    .line 11
    new-instance v1, Landroidx/paging/c2$g$b$a;

    iget-object v2, v0, Landroidx/paging/c2$g$b;->h:Landroidx/paging/c2;

    invoke-direct {v1, v2}, Landroidx/paging/c2$g$b$a;-><init>(Ljava/lang/Object;)V

    .line 12
    new-instance v9, Landroidx/paging/e2;

    .line 13
    iget-object v15, v0, Landroidx/paging/c2$g$b;->g:Landroidx/paging/u4;

    const/4 v14, 0x0

    const/16 v16, 0x0

    const/16 v18, 0x10

    const/16 v19, 0x0

    move-object/from16 v17, v1

    .line 14
    invoke-direct/range {v9 .. v19}, Landroidx/paging/e2;-><init>(Ljava/lang/Object;Landroidx/paging/w3;Landroidx/paging/c3;Lkotlinx/coroutines/flow/i;ILandroidx/paging/w4;Landroidx/paging/y3;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 15
    invoke-static {v8, v7, v8}, Lkotlinx/coroutines/o2;->c(Lkotlinx/coroutines/m2;ILjava/lang/Object;)Lkotlinx/coroutines/a0;

    move-result-object v1

    .line 16
    new-instance v2, Landroidx/paging/c2$a;

    invoke-direct {v2, v9, v8, v1}, Landroidx/paging/c2$a;-><init>(Landroidx/paging/e2;Landroidx/paging/y3;Lkotlinx/coroutines/m2;)V

    return-object v2

    .line 17
    :cond_3
    iget-object v10, v0, Landroidx/paging/c2$g$b;->h:Landroidx/paging/c2;

    .line 18
    invoke-virtual {v9}, Landroidx/paging/c2$a;->c()Landroidx/paging/e2;

    move-result-object v11

    invoke-virtual {v11}, Landroidx/paging/e2;->A()Landroidx/paging/w3;

    move-result-object v11

    .line 19
    iput-object v9, v0, Landroidx/paging/c2$g$b;->e:Ljava/lang/Object;

    iput-object v2, v0, Landroidx/paging/c2$g$b;->f:Ljava/lang/Object;

    const/4 v12, 0x2

    iput v12, v0, Landroidx/paging/c2$g$b;->d:I

    invoke-static {v10, v11, v0}, Landroidx/paging/c2;->a(Landroidx/paging/c2;Landroidx/paging/w3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v10

    if-ne v10, v1, :cond_0

    goto/16 :goto_c

    .line 20
    :goto_1
    check-cast v10, Landroidx/paging/w3;

    .line 21
    new-instance v2, Lkotlin/jvm/internal/Ref$ObjectRef;

    invoke-direct {v2}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    invoke-virtual {v9}, Landroidx/paging/c2$a;->c()Landroidx/paging/e2;

    move-result-object v12

    iput-object v9, v0, Landroidx/paging/c2$g$b;->e:Ljava/lang/Object;

    iput-object v11, v0, Landroidx/paging/c2$g$b;->f:Ljava/lang/Object;

    iput-object v10, v0, Landroidx/paging/c2$g$b;->a:Ljava/lang/Object;

    iput-object v2, v0, Landroidx/paging/c2$g$b;->b:Ljava/lang/Object;

    iput-object v2, v0, Landroidx/paging/c2$g$b;->c:Ljava/lang/Object;

    iput v6, v0, Landroidx/paging/c2$g$b;->d:I

    invoke-virtual {v12, v0}, Landroidx/paging/e2;->t(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v1, :cond_4

    goto/16 :goto_c

    :cond_4
    move-object v13, v11

    move-object v11, v9

    move-object v9, v2

    .line 22
    :goto_2
    iput-object v12, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 23
    iget-object v9, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    check-cast v9, Landroidx/paging/y3;

    invoke-virtual {v9}, Landroidx/paging/y3;->i()Ljava/util/List;

    move-result-object v9

    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_5

    .line 24
    invoke-virtual {v11}, Landroidx/paging/c2$a;->a()Landroidx/paging/y3;

    move-result-object v9

    if-eqz v9, :cond_5

    invoke-virtual {v9}, Landroidx/paging/y3;->i()Ljava/util/List;

    move-result-object v9

    if-eqz v9, :cond_5

    check-cast v9, Ljava/util/Collection;

    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    move-result v9

    xor-int/2addr v9, v7

    if-ne v9, v7, :cond_5

    .line 25
    invoke-virtual {v11}, Landroidx/paging/c2$a;->a()Landroidx/paging/y3;

    move-result-object v9

    iput-object v9, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 26
    :cond_5
    iget-object v9, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    check-cast v9, Landroidx/paging/y3;

    invoke-virtual {v9}, Landroidx/paging/y3;->g()Ljava/lang/Integer;

    move-result-object v9

    if-nez v9, :cond_7

    .line 27
    invoke-virtual {v11}, Landroidx/paging/c2$a;->a()Landroidx/paging/y3;

    move-result-object v9

    if-eqz v9, :cond_6

    invoke-virtual {v9}, Landroidx/paging/y3;->g()Ljava/lang/Integer;

    move-result-object v9

    goto :goto_3

    :cond_6
    move-object v9, v8

    :goto_3
    if-eqz v9, :cond_7

    .line 28
    invoke-virtual {v11}, Landroidx/paging/c2$a;->a()Landroidx/paging/y3;

    move-result-object v9

    iput-object v9, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 29
    :cond_7
    check-cast v13, Landroidx/paging/c2$b$c;

    invoke-virtual {v13}, Landroidx/paging/c2$b$c;->c()Landroidx/paging/c2$e;

    move-result-object v9

    sget-object v12, Landroidx/paging/c2$e$b;->a:Landroidx/paging/c2$e$b;

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_14

    .line 30
    iget-object v9, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    check-cast v9, Landroidx/paging/y3;

    invoke-virtual {v9}, Landroidx/paging/y3;->i()Ljava/util/List;

    move-result-object v9

    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_8

    .line 31
    iget-object v9, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    check-cast v9, Landroidx/paging/y3;

    invoke-virtual {v9}, Landroidx/paging/y3;->g()Ljava/lang/Integer;

    move-result-object v9

    if-nez v9, :cond_8

    goto/16 :goto_a

    .line 32
    :cond_8
    invoke-virtual {v13}, Landroidx/paging/c2$b$c;->c()Landroidx/paging/c2$e;

    move-result-object v9

    instance-of v9, v9, Landroidx/paging/c2$e$d;

    if-eqz v9, :cond_f

    .line 33
    invoke-virtual {v13}, Landroidx/paging/c2$b$c;->c()Landroidx/paging/c2$e;

    move-result-object v9

    check-cast v9, Landroidx/paging/c2$e$d;

    invoke-virtual {v9}, Landroidx/paging/c2$e$d;->d()Ljava/lang/Object;

    move-result-object v9

    .line 34
    iget-object v12, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    check-cast v12, Landroidx/paging/y3;

    invoke-virtual {v12}, Landroidx/paging/y3;->i()Ljava/util/List;

    move-result-object v12

    check-cast v12, Ljava/lang/Iterable;

    .line 35
    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :cond_9
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_a

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    move-object v14, v13

    check-cast v14, Landroidx/paging/w3$b$c;

    .line 36
    invoke-virtual {v14}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    move-result-object v14

    check-cast v14, Ljava/lang/Iterable;

    invoke-static {v14, v9}, Lkotlin/collections/CollectionsKt;->a2(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_9

    goto :goto_4

    :cond_a
    move-object v13, v8

    .line 37
    :goto_4
    check-cast v13, Landroidx/paging/w3$b$c;

    if-nez v13, :cond_c

    .line 38
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v4, "Invalid Refresh item. Item "

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, " not found in "

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    check-cast v2, Landroidx/paging/y3;

    invoke-virtual {v2}, Landroidx/paging/y3;->i()Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_b

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/paging/w3$b$c;

    invoke-virtual {v4}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    add-int/2addr v3, v4

    goto :goto_5

    :cond_b
    const-string v2, " loaded items."

    .line 39
    invoke-static {v1, v3, v2}, Landroid/support/v4/media/b;->a(Ljava/lang/StringBuilder;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 40
    new-instance v2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v2

    .line 41
    :cond_c
    invoke-virtual {v11}, Landroidx/paging/c2$a;->c()Landroidx/paging/e2;

    move-result-object v3

    iput-object v11, v0, Landroidx/paging/c2$g$b;->e:Ljava/lang/Object;

    iput-object v10, v0, Landroidx/paging/c2$g$b;->f:Ljava/lang/Object;

    iput-object v2, v0, Landroidx/paging/c2$g$b;->a:Ljava/lang/Object;

    iput-object v9, v0, Landroidx/paging/c2$g$b;->b:Ljava/lang/Object;

    iput-object v8, v0, Landroidx/paging/c2$g$b;->c:Ljava/lang/Object;

    const/4 v12, 0x4

    iput v12, v0, Landroidx/paging/c2$g$b;->d:I

    invoke-virtual {v3, v13, v0}, Landroidx/paging/e2;->y(Landroidx/paging/w3$b$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v1, :cond_d

    goto/16 :goto_c

    :cond_d
    move-object v1, v9

    move-object v9, v11

    .line 42
    :goto_6
    sget-object v11, Landroidx/paging/t3;->a:Landroidx/paging/t3;

    .line 43
    invoke-virtual {v11, v6}, Landroidx/paging/t3;->a(I)Z

    move-result v6

    if-eqz v6, :cond_e

    .line 44
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, " based around item "

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 45
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    :cond_e
    iget-object v1, v0, Landroidx/paging/c2$g$b;->h:Landroidx/paging/c2;

    invoke-static {v1}, Landroidx/paging/c2;->b(Landroidx/paging/c2;)Landroidx/paging/c3;

    move-result-object v1

    iget v1, v1, Landroidx/paging/c3;->d:I

    .line 47
    new-instance v4, Ljava/lang/Integer;

    invoke-direct {v4, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 48
    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_7
    move-object v11, v10

    goto/16 :goto_b

    .line 49
    :cond_f
    invoke-virtual {v13}, Landroidx/paging/c2$b$c;->c()Landroidx/paging/c2$e;

    move-result-object v9

    sget-object v12, Landroidx/paging/c2$e$a;->a:Landroidx/paging/c2$e$a;

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_13

    .line 50
    invoke-virtual {v11}, Landroidx/paging/c2$a;->c()Landroidx/paging/e2;

    move-result-object v9

    .line 51
    iget-object v12, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    check-cast v12, Landroidx/paging/y3;

    invoke-virtual {v12}, Landroidx/paging/y3;->i()Ljava/util/List;

    move-result-object v12

    invoke-static {v12}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Landroidx/paging/w3$b$c;

    iput-object v11, v0, Landroidx/paging/c2$g$b;->e:Ljava/lang/Object;

    iput-object v10, v0, Landroidx/paging/c2$g$b;->f:Ljava/lang/Object;

    iput-object v2, v0, Landroidx/paging/c2$g$b;->a:Ljava/lang/Object;

    iput-object v8, v0, Landroidx/paging/c2$g$b;->b:Ljava/lang/Object;

    iput-object v8, v0, Landroidx/paging/c2$g$b;->c:Ljava/lang/Object;

    const/4 v13, 0x5

    iput v13, v0, Landroidx/paging/c2$g$b;->d:I

    invoke-virtual {v9, v12, v0}, Landroidx/paging/e2;->y(Landroidx/paging/w3$b$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v1, :cond_10

    goto/16 :goto_c

    :cond_10
    move-object v1, v2

    move-object v2, v10

    .line 52
    :goto_8
    sget-object v10, Landroidx/paging/t3;->a:Landroidx/paging/t3;

    .line 53
    invoke-virtual {v10, v6}, Landroidx/paging/t3;->a(I)Z

    move-result v6

    if-eqz v6, :cond_11

    .line 54
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, " from first item "

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    check-cast v5, Landroidx/paging/y3;

    invoke-virtual {v5}, Landroidx/paging/y3;->i()Ljava/util/List;

    move-result-object v5

    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->E2(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 55
    invoke-static {v5, v4}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    :cond_11
    iget-object v4, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    check-cast v4, Landroidx/paging/y3;

    invoke-virtual {v4}, Landroidx/paging/y3;->i()Ljava/util/List;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_9
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_12

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/paging/w3$b$c;

    invoke-virtual {v5}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    add-int/2addr v3, v5

    goto :goto_9

    .line 57
    :cond_12
    new-instance v4, Ljava/lang/Integer;

    invoke-direct {v4, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 58
    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v9, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v9, v11

    move-object v11, v2

    move-object v2, v1

    move-object v1, v3

    goto :goto_b

    .line 59
    :cond_13
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "should not get here"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 60
    :cond_14
    :goto_a
    iget-object v1, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    check-cast v1, Landroidx/paging/y3;

    invoke-virtual {v10, v1}, Landroidx/paging/w3;->g(Landroidx/paging/y3;)Ljava/lang/Object;

    move-result-object v1

    .line 61
    sget-object v3, Landroidx/paging/t3;->a:Landroidx/paging/t3;

    .line 62
    invoke-virtual {v3, v6}, Landroidx/paging/t3;->a(I)Z

    move-result v3

    if-eqz v3, :cond_15

    .line 63
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, " returned from PagingSource "

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 64
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    :cond_15
    iget-object v3, v0, Landroidx/paging/c2$g$b;->h:Landroidx/paging/c2;

    invoke-static {v3}, Landroidx/paging/c2;->b(Landroidx/paging/c2;)Landroidx/paging/c3;

    move-result-object v3

    iget v3, v3, Landroidx/paging/c3;->d:I

    .line 66
    new-instance v4, Ljava/lang/Integer;

    invoke-direct {v4, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 67
    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v1, v3

    move-object v9, v11

    goto/16 :goto_7

    .line 68
    :goto_b
    invoke-virtual {v1}, Lkotlin/Pair;->a()Ljava/lang/Object;

    move-result-object v10

    invoke-virtual {v1}, Lkotlin/Pair;->b()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v14

    .line 69
    invoke-virtual {v9}, Landroidx/paging/c2$a;->c()Landroidx/paging/e2;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/paging/e2;->r()V

    .line 70
    invoke-virtual {v9}, Landroidx/paging/c2$a;->b()Lkotlinx/coroutines/m2;

    move-result-object v1

    invoke-static {v1, v8, v7, v8}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 71
    new-instance v1, Landroidx/paging/c2$a;

    .line 72
    iget-object v3, v0, Landroidx/paging/c2$g$b;->h:Landroidx/paging/c2;

    invoke-static {v3}, Landroidx/paging/c2;->b(Landroidx/paging/c2;)Landroidx/paging/c3;

    move-result-object v12

    .line 73
    iget-object v3, v0, Landroidx/paging/c2$g$b;->h:Landroidx/paging/c2;

    invoke-static {v3}, Landroidx/paging/c2;->e(Landroidx/paging/c2;)Landroidx/paging/w;

    move-result-object v3

    invoke-virtual {v3}, Landroidx/paging/w;->a()Lkotlinx/coroutines/flow/i;

    move-result-object v13

    .line 74
    new-instance v3, Landroidx/paging/c2$g$b$b;

    iget-object v4, v0, Landroidx/paging/c2$g$b;->h:Landroidx/paging/c2;

    invoke-direct {v3, v4}, Landroidx/paging/c2$g$b$b;-><init>(Ljava/lang/Object;)V

    .line 75
    iget-object v4, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    move-object/from16 v16, v4

    check-cast v16, Landroidx/paging/y3;

    .line 76
    new-instance v9, Landroidx/paging/e2;

    .line 77
    iget-object v15, v0, Landroidx/paging/c2$g$b;->g:Landroidx/paging/u4;

    move-object/from16 v17, v3

    .line 78
    invoke-direct/range {v9 .. v17}, Landroidx/paging/e2;-><init>(Ljava/lang/Object;Landroidx/paging/w3;Landroidx/paging/c3;Lkotlinx/coroutines/flow/i;ILandroidx/paging/w4;Landroidx/paging/y3;Lkotlin/jvm/functions/Function0;)V

    .line 79
    iget-object v2, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    check-cast v2, Landroidx/paging/y3;

    .line 80
    invoke-static {v8, v7, v8}, Lkotlinx/coroutines/o2;->c(Lkotlinx/coroutines/m2;ILjava/lang/Object;)Lkotlinx/coroutines/a0;

    move-result-object v3

    .line 81
    invoke-direct {v1, v9, v2, v3}, Landroidx/paging/c2$a;-><init>(Landroidx/paging/e2;Landroidx/paging/y3;Lkotlinx/coroutines/m2;)V

    return-object v1

    :cond_16
    if-eqz v9, :cond_18

    .line 82
    invoke-virtual {v9}, Landroidx/paging/c2$a;->c()Landroidx/paging/e2;

    move-result-object v3

    invoke-virtual {v2}, Landroidx/paging/c2$b;->a()Landroidx/paging/r1;

    move-result-object v2

    iput-object v9, v0, Landroidx/paging/c2$g$b;->e:Ljava/lang/Object;

    const/4 v4, 0x6

    iput v4, v0, Landroidx/paging/c2$g$b;->d:I

    invoke-virtual {v3, v2, v0}, Landroidx/paging/e2;->w(Landroidx/paging/r1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_17

    :goto_c
    return-object v1

    :cond_17
    return-object v9

    .line 83
    :cond_18
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Append or Prepend request should be sent after a Refresh. This error indicates a bug in the Paging library. Please file a bug report in Buganizer."

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 2
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final j(Landroidx/paging/c2$a;Landroidx/paging/c2$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/c2$a<",
            "TKey;TValue;>;",
            "Landroidx/paging/c2$b;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/c2$a<",
            "TKey;TValue;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/paging/c2$g$b;

    .line 3
    iget-object v1, p0, Landroidx/paging/c2$g$b;->g:Landroidx/paging/u4;

    .line 5
    iget-object v2, p0, Landroidx/paging/c2$g$b;->h:Landroidx/paging/c2;

    .line 7
    invoke-direct {v0, v1, v2, p3}, Landroidx/paging/c2$g$b;-><init>(Landroidx/paging/u4;Landroidx/paging/c2;Lkotlin/coroutines/Continuation;)V

    .line 10
    iput-object p1, v0, Landroidx/paging/c2$g$b;->e:Ljava/lang/Object;

    .line 12
    iput-object p2, v0, Landroidx/paging/c2$g$b;->f:Ljava/lang/Object;

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    invoke-virtual {v0, p1}, Landroidx/paging/c2$g$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/paging/c2$a;

    .line 3
    check-cast p2, Landroidx/paging/c2$b;

    .line 5
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 7
    invoke-virtual {p0, p1, p2, p3}, Landroidx/paging/c2$g$b;->j(Landroidx/paging/c2$a;Landroidx/paging/c2$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
