.class final Landroidx/collection/t2$a$a;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "ScatterSet.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/collection/t2$a;-><init>(Landroidx/collection/t2;)V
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
        "-TE;>;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nScatterSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterSet.kt\nandroidx/collection/MutableSetWrapper$iterator$1$iterator$1\n+ 2 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1210:1\n200#2,7:1211\n211#2,3:1219\n214#2,9:1223\n1399#3:1218\n1270#3:1222\n*S KotlinDebug\n*F\n+ 1 ScatterSet.kt\nandroidx/collection/MutableSetWrapper$iterator$1$iterator$1\n*L\n1186#1:1211,7\n1186#1:1219,3\n1186#1:1223,9\n1186#1:1218\n1186#1:1222\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\u0008\u0000\u0010\u0002*\u0008\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"
    }
    d2 = {
        "<anonymous>",
        "",
        "E",
        "Lkotlin/sequences/SequenceScope;"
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
    c = "androidx.collection.MutableSetWrapper$iterator$1$iterator$1"
    f = "ScatterSet.kt"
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
        0x4a4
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
        "SMAP\nScatterSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterSet.kt\nandroidx/collection/MutableSetWrapper$iterator$1$iterator$1\n+ 2 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1210:1\n200#2,7:1211\n211#2,3:1219\n214#2,9:1223\n1399#3:1218\n1270#3:1222\n*S KotlinDebug\n*F\n+ 1 ScatterSet.kt\nandroidx/collection/MutableSetWrapper$iterator$1$iterator$1\n*L\n1186#1:1211,7\n1186#1:1219,3\n1186#1:1223,9\n1186#1:1218\n1186#1:1222\n*E\n"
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

.field final synthetic l:Landroidx/collection/t2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/t2<",
            "TE;>;"
        }
    .end annotation
.end field

.field final synthetic m:Landroidx/collection/t2$a;


# direct methods
.method constructor <init>(Landroidx/collection/t2;Landroidx/collection/t2$a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/t2<",
            "TE;>;",
            "Landroidx/collection/t2$a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/collection/t2$a$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/collection/t2$a$a;->l:Landroidx/collection/t2;

    .line 3
    iput-object p2, p0, Landroidx/collection/t2$a$a;->m:Landroidx/collection/t2$a;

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
    new-instance v0, Landroidx/collection/t2$a$a;

    .line 3
    iget-object v1, p0, Landroidx/collection/t2$a$a;->l:Landroidx/collection/t2;

    .line 5
    iget-object v2, p0, Landroidx/collection/t2$a$a;->m:Landroidx/collection/t2$a;

    .line 7
    invoke-direct {v0, v1, v2, p2}, Landroidx/collection/t2$a$a;-><init>(Landroidx/collection/t2;Landroidx/collection/t2$a;Lkotlin/coroutines/Continuation;)V

    .line 10
    iput-object p1, v0, Landroidx/collection/t2$a$a;->k:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Landroidx/collection/t2$a$a;->j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v2, v0, Landroidx/collection/t2$a$a;->j:I

    .line 7
    const/4 v3, 0x1

    .line 8
    const/16 v5, 0x8

    .line 10
    if-eqz v2, :cond_1

    .line 12
    if-ne v2, v3, :cond_0

    .line 14
    iget v2, v0, Landroidx/collection/t2$a$a;->h:I

    .line 16
    iget v6, v0, Landroidx/collection/t2$a$a;->g:I

    .line 18
    iget-wide v7, v0, Landroidx/collection/t2$a$a;->i:J

    .line 20
    iget v9, v0, Landroidx/collection/t2$a$a;->f:I

    .line 22
    iget v10, v0, Landroidx/collection/t2$a$a;->e:I

    .line 24
    iget-object v11, v0, Landroidx/collection/t2$a$a;->d:Ljava/lang/Object;

    .line 26
    check-cast v11, [J

    .line 28
    iget-object v12, v0, Landroidx/collection/t2$a$a;->c:Ljava/lang/Object;

    .line 30
    check-cast v12, Landroidx/collection/t2;

    .line 32
    iget-object v13, v0, Landroidx/collection/t2$a$a;->b:Ljava/lang/Object;

    .line 34
    check-cast v13, Landroidx/collection/t2$a;

    .line 36
    iget-object v14, v0, Landroidx/collection/t2$a$a;->k:Ljava/lang/Object;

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
    iget-object v2, v0, Landroidx/collection/t2$a$a;->k:Ljava/lang/Object;

    .line 58
    check-cast v2, Lkotlin/sequences/SequenceScope;

    .line 60
    iget-object v6, v0, Landroidx/collection/t2$a$a;->l:Landroidx/collection/t2;

    .line 62
    invoke-static {v6}, Landroidx/collection/t2;->e(Landroidx/collection/t2;)Landroidx/collection/s2;

    .line 65
    move-result-object v6

    .line 66
    iget-object v7, v0, Landroidx/collection/t2$a$a;->m:Landroidx/collection/t2$a;

    .line 68
    iget-object v8, v0, Landroidx/collection/t2$a$a;->l:Landroidx/collection/t2;

    .line 70
    iget-object v6, v6, Landroidx/collection/j3;->a:[J

    .line 72
    array-length v9, v6

    .line 73
    add-int/lit8 v9, v9, -0x2

    .line 75
    if-ltz v9, :cond_5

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
    if-eqz v13, :cond_4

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
    if-ge v2, v6, :cond_3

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
    invoke-virtual {v13, v15}, Landroidx/collection/t2$a;->c(I)V

    .line 131
    invoke-static {v12}, Landroidx/collection/t2;->e(Landroidx/collection/t2;)Landroidx/collection/s2;

    .line 134
    move-result-object v4

    .line 135
    iget-object v4, v4, Landroidx/collection/j3;->b:[Ljava/lang/Object;

    .line 137
    aget-object v4, v4, v15

    .line 139
    iput-object v14, v0, Landroidx/collection/t2$a$a;->k:Ljava/lang/Object;

    .line 141
    iput-object v13, v0, Landroidx/collection/t2$a$a;->b:Ljava/lang/Object;

    .line 143
    iput-object v12, v0, Landroidx/collection/t2$a$a;->c:Ljava/lang/Object;

    .line 145
    iput-object v11, v0, Landroidx/collection/t2$a$a;->d:Ljava/lang/Object;

    .line 147
    iput v10, v0, Landroidx/collection/t2$a$a;->e:I

    .line 149
    iput v9, v0, Landroidx/collection/t2$a$a;->f:I

    .line 151
    iput-wide v7, v0, Landroidx/collection/t2$a$a;->i:J

    .line 153
    iput v6, v0, Landroidx/collection/t2$a$a;->g:I

    .line 155
    iput v2, v0, Landroidx/collection/t2$a$a;->h:I

    .line 157
    iput v3, v0, Landroidx/collection/t2$a$a;->j:I

    .line 159
    invoke-virtual {v14, v4, v0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 162
    move-result-object v4

    .line 163
    if-ne v4, v1, :cond_2

    .line 165
    return-object v1

    .line 166
    :cond_2
    :goto_2
    shr-long/2addr v7, v5

    .line 167
    add-int/2addr v2, v3

    .line 168
    goto :goto_1

    .line 169
    :cond_3
    if-ne v6, v5, :cond_5

    .line 171
    move v2, v10

    .line 172
    move v10, v9

    .line 173
    move v9, v2

    .line 174
    move-object v6, v11

    .line 175
    move-object v8, v12

    .line 176
    move-object v7, v13

    .line 177
    move-object v2, v14

    .line 178
    :cond_4
    if-eq v10, v9, :cond_5

    .line 180
    add-int/lit8 v10, v10, 0x1

    .line 182
    goto :goto_0

    .line 183
    :cond_5
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 185
    return-object v1
.end method

.method public final j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/sequences/SequenceScope<",
            "-TE;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/collection/t2$a$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/collection/t2$a$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/collection/t2$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
