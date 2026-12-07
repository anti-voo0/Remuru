.class final Landroidx/collection/o$a;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "ScatterMap.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/collection/o;->iterator()Ljava/util/Iterator;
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
        "Ljava/util/Map$Entry<",
        "+TK;+TV;>;>;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/Entries$iterator$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1787:1\n329#2,6:1788\n339#2,3:1795\n342#2,9:1799\n1399#3:1794\n1270#3:1798\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/Entries$iterator$1\n*L\n1412#1:1788,6\n1412#1:1795,3\n1412#1:1799,9\n1412#1:1794\n1412#1:1798\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010&\u0010\u0000\u001a\u00020\u0001\"\u0004\u0008\u0000\u0010\u0002\"\u0004\u0008\u0001\u0010\u0003*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00050\u0004H\u008a@"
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
    c = "androidx.collection.Entries$iterator$1"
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
        0x586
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
        "L$2",
        "I$0",
        "I$1",
        "J$0",
        "I$2",
        "I$3"
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/Entries$iterator$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1787:1\n329#2,6:1788\n339#2,3:1795\n342#2,9:1799\n1399#3:1794\n1270#3:1798\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/Entries$iterator$1\n*L\n1412#1:1788,6\n1412#1:1795,3\n1412#1:1799,9\n1412#1:1794\n1412#1:1798\n*E\n"
    }
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:I

.field e:I

.field f:I

.field g:I

.field h:J

.field i:I

.field private synthetic j:Ljava/lang/Object;

.field final synthetic k:Landroidx/collection/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/o<",
            "TK;TV;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/collection/o;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/o<",
            "TK;TV;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/collection/o$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/collection/o$a;->k:Landroidx/collection/o;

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
    new-instance v0, Landroidx/collection/o$a;

    .line 3
    iget-object v1, p0, Landroidx/collection/o$a;->k:Landroidx/collection/o;

    .line 5
    invoke-direct {v0, v1, p2}, Landroidx/collection/o$a;-><init>(Landroidx/collection/o;Lkotlin/coroutines/Continuation;)V

    .line 8
    iput-object p1, v0, Landroidx/collection/o$a;->j:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Landroidx/collection/o$a;->j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 5
    iget v2, v0, Landroidx/collection/o$a;->i:I

    .line 7
    const/4 v3, 0x1

    .line 8
    const/16 v5, 0x8

    .line 10
    if-eqz v2, :cond_1

    .line 12
    if-ne v2, v3, :cond_0

    .line 14
    iget v2, v0, Landroidx/collection/o$a;->g:I

    .line 16
    iget v6, v0, Landroidx/collection/o$a;->f:I

    .line 18
    iget-wide v7, v0, Landroidx/collection/o$a;->h:J

    .line 20
    iget v9, v0, Landroidx/collection/o$a;->e:I

    .line 22
    iget v10, v0, Landroidx/collection/o$a;->d:I

    .line 24
    iget-object v11, v0, Landroidx/collection/o$a;->c:Ljava/lang/Object;

    .line 26
    check-cast v11, [J

    .line 28
    iget-object v12, v0, Landroidx/collection/o$a;->b:Ljava/lang/Object;

    .line 30
    check-cast v12, Landroidx/collection/o;

    .line 32
    iget-object v13, v0, Landroidx/collection/o$a;->j:Ljava/lang/Object;

    .line 34
    check-cast v13, Lkotlin/sequences/SequenceScope;

    .line 36
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 39
    goto/16 :goto_2

    .line 41
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 43
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    throw v1

    .line 49
    :cond_1
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 52
    iget-object v2, v0, Landroidx/collection/o$a;->j:Ljava/lang/Object;

    .line 54
    check-cast v2, Lkotlin/sequences/SequenceScope;

    .line 56
    iget-object v6, v0, Landroidx/collection/o$a;->k:Landroidx/collection/o;

    .line 58
    invoke-static {v6}, Landroidx/collection/o;->b(Landroidx/collection/o;)Landroidx/collection/h3;

    .line 61
    move-result-object v6

    .line 62
    iget-object v7, v0, Landroidx/collection/o$a;->k:Landroidx/collection/o;

    .line 64
    iget-object v6, v6, Landroidx/collection/h3;->a:[J

    .line 66
    array-length v8, v6

    .line 67
    add-int/lit8 v8, v8, -0x2

    .line 69
    if-ltz v8, :cond_6

    .line 71
    const/4 v9, 0x0

    .line 72
    :goto_0
    aget-wide v10, v6, v9

    .line 74
    not-long v12, v10

    .line 75
    const/4 v14, 0x7

    .line 76
    shl-long/2addr v12, v14

    .line 77
    and-long/2addr v12, v10

    .line 78
    const-wide v14, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 83
    and-long/2addr v12, v14

    .line 84
    cmp-long v12, v12, v14

    .line 86
    if-eqz v12, :cond_5

    .line 88
    sub-int v12, v9, v8

    .line 90
    not-int v12, v12

    .line 91
    ushr-int/lit8 v12, v12, 0x1f

    .line 93
    rsub-int/lit8 v12, v12, 0x8

    .line 95
    move-object v13, v2

    .line 96
    const/4 v2, 0x0

    .line 97
    move-wide/from16 v18, v10

    .line 99
    move-object v11, v6

    .line 100
    move v10, v8

    .line 101
    move v6, v12

    .line 102
    move-object v12, v7

    .line 103
    move-wide/from16 v7, v18

    .line 105
    :goto_1
    if-ge v2, v6, :cond_4

    .line 107
    const-wide/16 v14, 0xff

    .line 109
    and-long/2addr v14, v7

    .line 110
    const-wide/16 v16, 0x80

    .line 112
    cmp-long v14, v14, v16

    .line 114
    if-gez v14, :cond_2

    .line 116
    shl-int/lit8 v14, v9, 0x3

    .line 118
    add-int/2addr v14, v2

    .line 119
    new-instance v15, Landroidx/collection/m1;

    .line 121
    invoke-static {v12}, Landroidx/collection/o;->b(Landroidx/collection/o;)Landroidx/collection/h3;

    .line 124
    move-result-object v4

    .line 125
    iget-object v4, v4, Landroidx/collection/h3;->b:[Ljava/lang/Object;

    .line 127
    aget-object v4, v4, v14

    .line 129
    move/from16 v17, v5

    .line 131
    invoke-static {v12}, Landroidx/collection/o;->b(Landroidx/collection/o;)Landroidx/collection/h3;

    .line 134
    move-result-object v5

    .line 135
    iget-object v5, v5, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 137
    aget-object v5, v5, v14

    .line 139
    invoke-direct {v15, v4, v5}, Landroidx/collection/m1;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 142
    iput-object v13, v0, Landroidx/collection/o$a;->j:Ljava/lang/Object;

    .line 144
    iput-object v12, v0, Landroidx/collection/o$a;->b:Ljava/lang/Object;

    .line 146
    iput-object v11, v0, Landroidx/collection/o$a;->c:Ljava/lang/Object;

    .line 148
    iput v10, v0, Landroidx/collection/o$a;->d:I

    .line 150
    iput v9, v0, Landroidx/collection/o$a;->e:I

    .line 152
    iput-wide v7, v0, Landroidx/collection/o$a;->h:J

    .line 154
    iput v6, v0, Landroidx/collection/o$a;->f:I

    .line 156
    iput v2, v0, Landroidx/collection/o$a;->g:I

    .line 158
    iput v3, v0, Landroidx/collection/o$a;->i:I

    .line 160
    invoke-virtual {v13, v15, v0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 163
    move-result-object v4

    .line 164
    if-ne v4, v1, :cond_3

    .line 166
    return-object v1

    .line 167
    :cond_2
    :goto_2
    move/from16 v17, v5

    .line 169
    :cond_3
    shr-long v7, v7, v17

    .line 171
    add-int/2addr v2, v3

    .line 172
    move/from16 v5, v17

    .line 174
    goto :goto_1

    .line 175
    :cond_4
    move v4, v5

    .line 176
    if-ne v6, v4, :cond_6

    .line 178
    move v8, v10

    .line 179
    move-object v6, v11

    .line 180
    move-object v7, v12

    .line 181
    move-object v2, v13

    .line 182
    goto :goto_3

    .line 183
    :cond_5
    move v4, v5

    .line 184
    :goto_3
    if-eq v9, v8, :cond_6

    .line 186
    add-int/lit8 v9, v9, 0x1

    .line 188
    move v5, v4

    .line 189
    goto :goto_0

    .line 190
    :cond_6
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 192
    return-object v1
.end method

.method public final j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/sequences/SequenceScope<",
            "-",
            "Ljava/util/Map$Entry<",
            "+TK;+TV;>;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/collection/o$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/collection/o$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/collection/o$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
