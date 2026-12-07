.class final Landroidx/collection/u2$a$a;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "ScatterMap.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/collection/u2$a;-><init>(Landroidx/collection/u2;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlin/sequences/SequenceScope<",
        "-",
        "Ljava/lang/Integer;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableValues$iterator$1$iterator$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1787:1\n329#2,6:1788\n339#2,3:1795\n342#2,9:1799\n1399#3:1794\n1270#3:1798\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableValues$iterator$1$iterator$1\n*L\n1696#1:1788,6\n1696#1:1795,3\n1696#1:1799,9\n1696#1:1794\n1696#1:1798\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\u0010\u0000\u001a\u00020\u0001\"\u0004\u0008\u0000\u0010\u0002\"\u0004\u0008\u0001\u0010\u0003*\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u008a@"
    }
    d2 = {
        "<anonymous>",
        "",
        "K",
        "V",
        "Lkotlin/sequences/SequenceScope;",
        ""
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.collection.MutableValues$iterator$1$iterator$1"
    f = "ScatterMap.kt"
    i = {
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x0
    }
    l = {
        0x6a0
    }
    m = "invokeSuspend"
    n = {
        "$this$iterator",
        "m$iv",
        "lastIndex$iv",
        "i$iv",
        "slot$iv",
        "bitCount$iv",
        "j$iv"
    }
    s = {
        "L$0",
        "L$1",
        "I$0",
        "I$1",
        "J$0",
        "I$2",
        "I$3"
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableValues$iterator$1$iterator$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1787:1\n329#2,6:1788\n339#2,3:1795\n342#2,9:1799\n1399#3:1794\n1270#3:1798\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableValues$iterator$1$iterator$1\n*L\n1696#1:1788,6\n1696#1:1795,3\n1696#1:1799,9\n1696#1:1794\n1696#1:1798\n*E\n"
    }
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:I

.field d:I

.field e:I

.field f:I

.field g:J

.field h:I

.field private synthetic i:Ljava/lang/Object;

.field final synthetic j:Landroidx/collection/u2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/u2<",
            "TK;TV;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/collection/u2;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/u2<",
            "TK;TV;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/collection/u2$a$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/collection/u2$a$a;->j:Landroidx/collection/u2;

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
    new-instance v0, Landroidx/collection/u2$a$a;

    .line 3
    iget-object v1, p0, Landroidx/collection/u2$a$a;->j:Landroidx/collection/u2;

    .line 5
    invoke-direct {v0, v1, p2}, Landroidx/collection/u2$a$a;-><init>(Landroidx/collection/u2;Lkotlin/coroutines/Continuation;)V

    .line 8
    iput-object p1, v0, Landroidx/collection/u2$a$a;->i:Ljava/lang/Object;

    .line 10
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlin/sequences/SequenceScope;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/collection/u2$a$a;->j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 5
    iget v2, v0, Landroidx/collection/u2$a$a;->h:I

    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    const/16 v5, 0x8

    .line 11
    if-eqz v2, :cond_1

    .line 13
    if-ne v2, v3, :cond_0

    .line 15
    iget v2, v0, Landroidx/collection/u2$a$a;->f:I

    .line 17
    iget v6, v0, Landroidx/collection/u2$a$a;->e:I

    .line 19
    iget-wide v7, v0, Landroidx/collection/u2$a$a;->g:J

    .line 21
    iget v9, v0, Landroidx/collection/u2$a$a;->d:I

    .line 23
    iget v10, v0, Landroidx/collection/u2$a$a;->c:I

    .line 25
    iget-object v11, v0, Landroidx/collection/u2$a$a;->b:Ljava/lang/Object;

    .line 27
    check-cast v11, [J

    .line 29
    iget-object v12, v0, Landroidx/collection/u2$a$a;->i:Ljava/lang/Object;

    .line 31
    check-cast v12, Lkotlin/sequences/SequenceScope;

    .line 33
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 36
    goto/16 :goto_2

    .line 38
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 40
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 42
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    throw v1

    .line 46
    :cond_1
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 49
    iget-object v2, v0, Landroidx/collection/u2$a$a;->i:Ljava/lang/Object;

    .line 51
    check-cast v2, Lkotlin/sequences/SequenceScope;

    .line 53
    iget-object v6, v0, Landroidx/collection/u2$a$a;->j:Landroidx/collection/u2;

    .line 55
    invoke-static {v6}, Landroidx/collection/u2;->b(Landroidx/collection/u2;)Landroidx/collection/r2;

    .line 58
    move-result-object v6

    .line 59
    iget-object v6, v6, Landroidx/collection/h3;->a:[J

    .line 61
    array-length v7, v6

    .line 62
    add-int/lit8 v7, v7, -0x2

    .line 64
    if-ltz v7, :cond_5

    .line 66
    move v8, v4

    .line 67
    :goto_0
    aget-wide v9, v6, v8

    .line 69
    not-long v11, v9

    .line 70
    const/4 v13, 0x7

    .line 71
    shl-long/2addr v11, v13

    .line 72
    and-long/2addr v11, v9

    .line 73
    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 78
    and-long/2addr v11, v13

    .line 79
    cmp-long v11, v11, v13

    .line 81
    if-eqz v11, :cond_4

    .line 83
    sub-int v11, v8, v7

    .line 85
    not-int v11, v11

    .line 86
    ushr-int/lit8 v11, v11, 0x1f

    .line 88
    rsub-int/lit8 v11, v11, 0x8

    .line 90
    move v12, v11

    .line 91
    move-object v11, v6

    .line 92
    move v6, v12

    .line 93
    move-object v12, v2

    .line 94
    move v2, v4

    .line 95
    move-wide/from16 v17, v9

    .line 97
    move v10, v7

    .line 98
    move v9, v8

    .line 99
    move-wide/from16 v7, v17

    .line 101
    :goto_1
    if-ge v2, v6, :cond_3

    .line 103
    const-wide/16 v13, 0xff

    .line 105
    and-long/2addr v13, v7

    .line 106
    const-wide/16 v15, 0x80

    .line 108
    cmp-long v13, v13, v15

    .line 110
    if-gez v13, :cond_2

    .line 112
    shl-int/lit8 v13, v9, 0x3

    .line 114
    add-int/2addr v13, v2

    .line 115
    new-instance v14, Ljava/lang/Integer;

    .line 117
    invoke-direct {v14, v13}, Ljava/lang/Integer;-><init>(I)V

    .line 120
    iput-object v12, v0, Landroidx/collection/u2$a$a;->i:Ljava/lang/Object;

    .line 122
    iput-object v11, v0, Landroidx/collection/u2$a$a;->b:Ljava/lang/Object;

    .line 124
    iput v10, v0, Landroidx/collection/u2$a$a;->c:I

    .line 126
    iput v9, v0, Landroidx/collection/u2$a$a;->d:I

    .line 128
    iput-wide v7, v0, Landroidx/collection/u2$a$a;->g:J

    .line 130
    iput v6, v0, Landroidx/collection/u2$a$a;->e:I

    .line 132
    iput v2, v0, Landroidx/collection/u2$a$a;->f:I

    .line 134
    iput v3, v0, Landroidx/collection/u2$a$a;->h:I

    .line 136
    invoke-virtual {v12, v14, v0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 139
    move-result-object v13

    .line 140
    if-ne v13, v1, :cond_2

    .line 142
    return-object v1

    .line 143
    :cond_2
    :goto_2
    shr-long/2addr v7, v5

    .line 144
    add-int/2addr v2, v3

    .line 145
    goto :goto_1

    .line 146
    :cond_3
    if-ne v6, v5, :cond_5

    .line 148
    move v8, v9

    .line 149
    move v7, v10

    .line 150
    move-object v6, v11

    .line 151
    move-object v2, v12

    .line 152
    :cond_4
    if-eq v8, v7, :cond_5

    .line 154
    add-int/lit8 v8, v8, 0x1

    .line 156
    goto :goto_0

    .line 157
    :cond_5
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 159
    return-object v1
.end method

.method public final j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/sequences/SequenceScope<",
            "-",
            "Ljava/lang/Integer;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/collection/u2$a$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/collection/u2$a$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/collection/u2$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
