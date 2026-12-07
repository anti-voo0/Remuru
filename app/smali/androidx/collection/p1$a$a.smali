.class final Landroidx/collection/p1$a$a;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "ScatterMap.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/collection/p1$a;-><init>(Landroidx/collection/p1;)V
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
        "TK;TV;>;>;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableEntries$iterator$1$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1787:1\n329#2,6:1788\n339#2,3:1795\n342#2,9:1799\n1399#3:1794\n1270#3:1798\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableEntries$iterator$1$1\n*L\n1536#1:1788,6\n1536#1:1795,3\n1536#1:1799,9\n1536#1:1794\n1536#1:1798\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\'\u0010\u0000\u001a\u00020\u0001\"\u0004\u0008\u0000\u0010\u0002\"\u0004\u0008\u0001\u0010\u0003*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00050\u0004H\u008a@"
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
    c = "androidx.collection.MutableEntries$iterator$1$1"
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
        0x602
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
        "L$3",
        "I$0",
        "I$1",
        "J$0",
        "I$2",
        "I$3"
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableEntries$iterator$1$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1787:1\n329#2,6:1788\n339#2,3:1795\n342#2,9:1799\n1399#3:1794\n1270#3:1798\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableEntries$iterator$1$1\n*L\n1536#1:1788,6\n1536#1:1795,3\n1536#1:1799,9\n1536#1:1794\n1536#1:1798\n*E\n"
    }
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:Ljava/lang/Object;

.field e:I

.field f:I

.field g:I

.field h:I

.field i:J

.field j:I

.field private synthetic k:Ljava/lang/Object;

.field final synthetic l:Landroidx/collection/p1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/p1<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field final synthetic m:Landroidx/collection/p1$a;


# direct methods
.method constructor <init>(Landroidx/collection/p1;Landroidx/collection/p1$a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/p1<",
            "TK;TV;>;",
            "Landroidx/collection/p1$a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/collection/p1$a$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/collection/p1$a$a;->l:Landroidx/collection/p1;

    .line 3
    iput-object p2, p0, Landroidx/collection/p1$a$a;->m:Landroidx/collection/p1$a;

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
    new-instance v0, Landroidx/collection/p1$a$a;

    .line 3
    iget-object v1, p0, Landroidx/collection/p1$a$a;->l:Landroidx/collection/p1;

    .line 5
    iget-object v2, p0, Landroidx/collection/p1$a$a;->m:Landroidx/collection/p1$a;

    .line 7
    invoke-direct {v0, v1, v2, p2}, Landroidx/collection/p1$a$a;-><init>(Landroidx/collection/p1;Landroidx/collection/p1$a;Lkotlin/coroutines/Continuation;)V

    .line 10
    iput-object p1, v0, Landroidx/collection/p1$a$a;->k:Ljava/lang/Object;

    .line 12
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
    invoke-virtual {p0, p1, p2}, Landroidx/collection/p1$a$a;->j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 5
    iget v2, v0, Landroidx/collection/p1$a$a;->j:I

    .line 7
    const/4 v3, 0x1

    .line 8
    const/16 v5, 0x8

    .line 10
    if-eqz v2, :cond_1

    .line 12
    if-ne v2, v3, :cond_0

    .line 14
    iget v2, v0, Landroidx/collection/p1$a$a;->h:I

    .line 16
    iget v6, v0, Landroidx/collection/p1$a$a;->g:I

    .line 18
    iget-wide v7, v0, Landroidx/collection/p1$a$a;->i:J

    .line 20
    iget v9, v0, Landroidx/collection/p1$a$a;->f:I

    .line 22
    iget v10, v0, Landroidx/collection/p1$a$a;->e:I

    .line 24
    iget-object v11, v0, Landroidx/collection/p1$a$a;->d:Ljava/lang/Object;

    .line 26
    check-cast v11, [J

    .line 28
    iget-object v12, v0, Landroidx/collection/p1$a$a;->c:Ljava/lang/Object;

    .line 30
    check-cast v12, Landroidx/collection/p1;

    .line 32
    iget-object v13, v0, Landroidx/collection/p1$a$a;->b:Ljava/lang/Object;

    .line 34
    check-cast v13, Landroidx/collection/p1$a;

    .line 36
    iget-object v14, v0, Landroidx/collection/p1$a$a;->k:Ljava/lang/Object;

    .line 38
    check-cast v14, Lkotlin/sequences/SequenceScope;

    .line 40
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 43
    goto/16 :goto_2

    .line 45
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 47
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    throw v1

    .line 53
    :cond_1
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 56
    iget-object v2, v0, Landroidx/collection/p1$a$a;->k:Ljava/lang/Object;

    .line 58
    check-cast v2, Lkotlin/sequences/SequenceScope;

    .line 60
    iget-object v6, v0, Landroidx/collection/p1$a$a;->l:Landroidx/collection/p1;

    .line 62
    invoke-static {v6}, Landroidx/collection/p1;->b(Landroidx/collection/p1;)Landroidx/collection/r2;

    .line 65
    move-result-object v6

    .line 66
    iget-object v7, v0, Landroidx/collection/p1$a$a;->m:Landroidx/collection/p1$a;

    .line 68
    iget-object v8, v0, Landroidx/collection/p1$a$a;->l:Landroidx/collection/p1;

    .line 70
    iget-object v6, v6, Landroidx/collection/h3;->a:[J

    .line 72
    array-length v9, v6

    .line 73
    add-int/lit8 v9, v9, -0x2

    .line 75
    if-ltz v9, :cond_6

    .line 77
    const/4 v10, 0x0

    .line 78
    :goto_0
    aget-wide v11, v6, v10

    .line 80
    not-long v13, v11

    .line 81
    const/4 v15, 0x7

    .line 82
    shl-long/2addr v13, v15

    .line 83
    and-long/2addr v13, v11

    .line 84
    const-wide v15, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 89
    and-long/2addr v13, v15

    .line 90
    cmp-long v13, v13, v15

    .line 92
    if-eqz v13, :cond_5

    .line 94
    sub-int v13, v10, v9

    .line 96
    not-int v13, v13

    .line 97
    ushr-int/lit8 v13, v13, 0x1f

    .line 99
    rsub-int/lit8 v13, v13, 0x8

    .line 101
    move v14, v10

    .line 102
    move v10, v9

    .line 103
    move v9, v14

    .line 104
    move-object v14, v2

    .line 105
    const/4 v2, 0x0

    .line 106
    move-wide/from16 v19, v11

    .line 108
    move-object v11, v6

    .line 109
    move-object v12, v8

    .line 110
    move v6, v13

    .line 111
    move-object v13, v7

    .line 112
    move-wide/from16 v7, v19

    .line 114
    :goto_1
    if-ge v2, v6, :cond_4

    .line 116
    const-wide/16 v15, 0xff

    .line 118
    and-long/2addr v15, v7

    .line 119
    const-wide/16 v17, 0x80

    .line 121
    cmp-long v15, v15, v17

    .line 123
    if-gez v15, :cond_2

    .line 125
    shl-int/lit8 v15, v9, 0x3

    .line 127
    add-int/2addr v15, v2

    .line 128
    invoke-virtual {v13, v15}, Landroidx/collection/p1$a;->d(I)V

    .line 131
    new-instance v15, Landroidx/collection/j2;

    .line 133
    invoke-static {v12}, Landroidx/collection/p1;->b(Landroidx/collection/p1;)Landroidx/collection/r2;

    .line 136
    move-result-object v4

    .line 137
    iget-object v4, v4, Landroidx/collection/h3;->b:[Ljava/lang/Object;

    .line 139
    move/from16 v17, v5

    .line 141
    invoke-static {v12}, Landroidx/collection/p1;->b(Landroidx/collection/p1;)Landroidx/collection/r2;

    .line 144
    move-result-object v5

    .line 145
    iget-object v5, v5, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 147
    invoke-virtual {v13}, Landroidx/collection/p1$a;->a()I

    .line 150
    move-result v3

    .line 151
    invoke-direct {v15, v4, v5, v3}, Landroidx/collection/j2;-><init>([Ljava/lang/Object;[Ljava/lang/Object;I)V

    .line 154
    iput-object v14, v0, Landroidx/collection/p1$a$a;->k:Ljava/lang/Object;

    .line 156
    iput-object v13, v0, Landroidx/collection/p1$a$a;->b:Ljava/lang/Object;

    .line 158
    iput-object v12, v0, Landroidx/collection/p1$a$a;->c:Ljava/lang/Object;

    .line 160
    iput-object v11, v0, Landroidx/collection/p1$a$a;->d:Ljava/lang/Object;

    .line 162
    iput v10, v0, Landroidx/collection/p1$a$a;->e:I

    .line 164
    iput v9, v0, Landroidx/collection/p1$a$a;->f:I

    .line 166
    iput-wide v7, v0, Landroidx/collection/p1$a$a;->i:J

    .line 168
    iput v6, v0, Landroidx/collection/p1$a$a;->g:I

    .line 170
    iput v2, v0, Landroidx/collection/p1$a$a;->h:I

    .line 172
    const/4 v3, 0x1

    .line 173
    iput v3, v0, Landroidx/collection/p1$a$a;->j:I

    .line 175
    invoke-virtual {v14, v15, v0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 178
    move-result-object v4

    .line 179
    if-ne v4, v1, :cond_3

    .line 181
    return-object v1

    .line 182
    :cond_2
    :goto_2
    move/from16 v17, v5

    .line 184
    :cond_3
    shr-long v7, v7, v17

    .line 186
    add-int/2addr v2, v3

    .line 187
    move/from16 v5, v17

    .line 189
    goto :goto_1

    .line 190
    :cond_4
    move v4, v5

    .line 191
    if-ne v6, v4, :cond_6

    .line 193
    move v2, v10

    .line 194
    move v10, v9

    .line 195
    move v9, v2

    .line 196
    move-object v6, v11

    .line 197
    move-object v8, v12

    .line 198
    move-object v7, v13

    .line 199
    move-object v2, v14

    .line 200
    goto :goto_3

    .line 201
    :cond_5
    move v4, v5

    .line 202
    :goto_3
    if-eq v10, v9, :cond_6

    .line 204
    add-int/lit8 v10, v10, 0x1

    .line 206
    move v5, v4

    .line 207
    goto/16 :goto_0

    .line 209
    :cond_6
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 211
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
            "TK;TV;>;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/collection/p1$a$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/collection/p1$a$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/collection/p1$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
