.class final Lkotlin/io/path/PathTreeWalk$b;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "PathTreeWalk.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlin/io/path/PathTreeWalk;->h()Ljava/util/Iterator;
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
        "Ljava/nio/file/Path;",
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
    value = "SMAP\nPathTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$dfsIterator$1\n+ 2 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk\n*L\n1#1,180:1\n44#2,19:181\n44#2,19:200\n*S KotlinDebug\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$dfsIterator$1\n*L\n70#1:181,19\n81#1:200,19\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\n"
    }
    d2 = {
        "<anonymous>",
        "",
        "Lkotlin/sequences/SequenceScope;",
        "Ljava/nio/file/Path;"
    }
    k = 0x3
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "kotlin.io.path.PathTreeWalk$dfsIterator$1"
    f = "PathTreeWalk.kt"
    i = {
        0x0,
        0x0,
        0x0,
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
        0x1,
        0x1,
        0x1,
        0x1,
        0x2,
        0x2,
        0x2,
        0x2,
        0x2,
        0x2,
        0x2,
        0x2,
        0x2,
        0x2,
        0x2,
        0x2,
        0x2,
        0x3,
        0x3,
        0x3,
        0x3,
        0x3,
        0x3,
        0x3,
        0x3,
        0x3,
        0x3,
        0x3,
        0x3,
        0x3
    }
    l = {
        0xbf,
        0xc5,
        0xd2,
        0xd8
    }
    m = "invokeSuspend"
    n = {
        "$this$iterator",
        "stack",
        "entriesReader",
        "startNode",
        "this_$iv",
        "$this$yieldIfNeeded$iv",
        "node$iv",
        "entriesReader$iv",
        "path$iv",
        "$i$f$yieldIfNeeded",
        "$this$iterator",
        "stack",
        "entriesReader",
        "startNode",
        "this_$iv",
        "$this$yieldIfNeeded$iv",
        "node$iv",
        "entriesReader$iv",
        "path$iv",
        "$i$f$yieldIfNeeded",
        "$this$iterator",
        "stack",
        "entriesReader",
        "startNode",
        "topNode",
        "topIterator",
        "pathNode",
        "this_$iv",
        "$this$yieldIfNeeded$iv",
        "node$iv",
        "entriesReader$iv",
        "path$iv",
        "$i$f$yieldIfNeeded",
        "$this$iterator",
        "stack",
        "entriesReader",
        "startNode",
        "topNode",
        "topIterator",
        "pathNode",
        "this_$iv",
        "$this$yieldIfNeeded$iv",
        "node$iv",
        "entriesReader$iv",
        "path$iv",
        "$i$f$yieldIfNeeded"
    }
    nl = {
        0xc1,
        0xc7,
        0xd4,
        0xda
    }
    s = {
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$4",
        "L$5",
        "L$6",
        "L$7",
        "L$8",
        "I$0",
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$4",
        "L$5",
        "L$6",
        "L$7",
        "L$8",
        "I$0",
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$4",
        "L$5",
        "L$6",
        "L$7",
        "L$8",
        "L$9",
        "L$10",
        "L$11",
        "I$0",
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$4",
        "L$5",
        "L$6",
        "L$7",
        "L$8",
        "L$9",
        "L$10",
        "L$11",
        "I$0"
    }
    v = 0x2
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPathTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$dfsIterator$1\n+ 2 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk\n*L\n1#1,180:1\n44#2,19:181\n44#2,19:200\n*S KotlinDebug\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$dfsIterator$1\n*L\n70#1:181,19\n81#1:200,19\n*E\n"
    }
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:Ljava/lang/Object;

.field e:Ljava/lang/Object;

.field f:Ljava/lang/Object;

.field g:Ljava/lang/Object;

.field h:Ljava/lang/Object;

.field i:Ljava/lang/Object;

.field j:Ljava/lang/Object;

.field k:Ljava/lang/Object;

.field l:Ljava/lang/Object;

.field m:I

.field n:I

.field private synthetic o:Ljava/lang/Object;

.field final synthetic p:Lkotlin/io/path/PathTreeWalk;


# direct methods
.method constructor <init>(Lkotlin/io/path/PathTreeWalk;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/io/path/PathTreeWalk;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/io/path/PathTreeWalk$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lkotlin/io/path/PathTreeWalk$b;->p:Lkotlin/io/path/PathTreeWalk;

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
    new-instance v0, Lkotlin/io/path/PathTreeWalk$b;

    .line 3
    iget-object v1, p0, Lkotlin/io/path/PathTreeWalk$b;->p:Lkotlin/io/path/PathTreeWalk;

    .line 5
    invoke-direct {v0, v1, p2}, Lkotlin/io/path/PathTreeWalk$b;-><init>(Lkotlin/io/path/PathTreeWalk;Lkotlin/coroutines/Continuation;)V

    .line 8
    iput-object p1, v0, Lkotlin/io/path/PathTreeWalk$b;->o:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lkotlin/io/path/PathTreeWalk$b;->j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Lkotlin/io/path/PathTreeWalk$b;->o:Ljava/lang/Object;

    .line 3
    check-cast v0, Lkotlin/sequences/SequenceScope;

    .line 5
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 7
    iget v2, p0, Lkotlin/io/path/PathTreeWalk$b;->n:I

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x4

    .line 11
    const/4 v5, 0x3

    .line 12
    const/4 v6, 0x2

    .line 13
    const/4 v7, 0x1

    .line 14
    const/4 v8, 0x0

    .line 15
    if-eqz v2, :cond_4

    .line 17
    if-eq v2, v7, :cond_3

    .line 19
    if-eq v2, v6, :cond_2

    .line 21
    if-eq v2, v5, :cond_1

    .line 23
    if-ne v2, v4, :cond_0

    .line 25
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->l:Ljava/lang/Object;

    .line 27
    check-cast v2, Ljava/nio/file/Path;

    .line 29
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->k:Ljava/lang/Object;

    .line 31
    check-cast v2, Lkotlin/io/path/b;

    .line 33
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->j:Ljava/lang/Object;

    .line 35
    check-cast v2, Lkotlin/io/path/e;

    .line 37
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->i:Ljava/lang/Object;

    .line 39
    check-cast v2, Lkotlin/sequences/SequenceScope;

    .line 41
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->h:Ljava/lang/Object;

    .line 43
    check-cast v2, Lkotlin/io/path/PathTreeWalk;

    .line 45
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->g:Ljava/lang/Object;

    .line 47
    check-cast v2, Lkotlin/io/path/e;

    .line 49
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->f:Ljava/lang/Object;

    .line 51
    check-cast v2, Ljava/util/Iterator;

    .line 53
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->e:Ljava/lang/Object;

    .line 55
    check-cast v2, Lkotlin/io/path/e;

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 60
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 62
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    throw p1

    .line 66
    :cond_1
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->l:Ljava/lang/Object;

    .line 68
    check-cast v2, Ljava/nio/file/Path;

    .line 70
    iget-object v6, p0, Lkotlin/io/path/PathTreeWalk$b;->k:Ljava/lang/Object;

    .line 72
    check-cast v6, Lkotlin/io/path/b;

    .line 74
    iget-object v9, p0, Lkotlin/io/path/PathTreeWalk$b;->j:Ljava/lang/Object;

    .line 76
    check-cast v9, Lkotlin/io/path/e;

    .line 78
    iget-object v10, p0, Lkotlin/io/path/PathTreeWalk$b;->i:Ljava/lang/Object;

    .line 80
    check-cast v10, Lkotlin/sequences/SequenceScope;

    .line 82
    iget-object v10, p0, Lkotlin/io/path/PathTreeWalk$b;->h:Ljava/lang/Object;

    .line 84
    check-cast v10, Lkotlin/io/path/PathTreeWalk;

    .line 86
    iget-object v11, p0, Lkotlin/io/path/PathTreeWalk$b;->g:Ljava/lang/Object;

    .line 88
    check-cast v11, Lkotlin/io/path/e;

    .line 90
    iget-object v12, p0, Lkotlin/io/path/PathTreeWalk$b;->f:Ljava/lang/Object;

    .line 92
    check-cast v12, Ljava/util/Iterator;

    .line 94
    iget-object v12, p0, Lkotlin/io/path/PathTreeWalk$b;->e:Ljava/lang/Object;

    .line 96
    check-cast v12, Lkotlin/io/path/e;

    .line 98
    iget-object v12, p0, Lkotlin/io/path/PathTreeWalk$b;->d:Ljava/lang/Object;

    .line 100
    check-cast v12, Lkotlin/io/path/e;

    .line 102
    iget-object v12, p0, Lkotlin/io/path/PathTreeWalk$b;->c:Ljava/lang/Object;

    .line 104
    check-cast v12, Lkotlin/io/path/b;

    .line 106
    iget-object v13, p0, Lkotlin/io/path/PathTreeWalk$b;->b:Ljava/lang/Object;

    .line 108
    check-cast v13, Lkotlin/collections/ArrayDeque;

    .line 110
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 113
    goto/16 :goto_5

    .line 115
    :cond_2
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->i:Ljava/lang/Object;

    .line 117
    check-cast v2, Ljava/nio/file/Path;

    .line 119
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->h:Ljava/lang/Object;

    .line 121
    check-cast v2, Lkotlin/io/path/b;

    .line 123
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->g:Ljava/lang/Object;

    .line 125
    check-cast v2, Lkotlin/io/path/e;

    .line 127
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->f:Ljava/lang/Object;

    .line 129
    check-cast v2, Lkotlin/sequences/SequenceScope;

    .line 131
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->e:Ljava/lang/Object;

    .line 133
    check-cast v2, Lkotlin/io/path/PathTreeWalk;

    .line 135
    :goto_0
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->d:Ljava/lang/Object;

    .line 137
    check-cast v2, Lkotlin/io/path/e;

    .line 139
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->c:Ljava/lang/Object;

    .line 141
    check-cast v2, Lkotlin/io/path/b;

    .line 143
    iget-object v6, p0, Lkotlin/io/path/PathTreeWalk$b;->b:Ljava/lang/Object;

    .line 145
    check-cast v6, Lkotlin/collections/ArrayDeque;

    .line 147
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 150
    goto/16 :goto_4

    .line 152
    :cond_3
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->i:Ljava/lang/Object;

    .line 154
    check-cast v2, Ljava/nio/file/Path;

    .line 156
    iget-object v6, p0, Lkotlin/io/path/PathTreeWalk$b;->h:Ljava/lang/Object;

    .line 158
    check-cast v6, Lkotlin/io/path/b;

    .line 160
    iget-object v9, p0, Lkotlin/io/path/PathTreeWalk$b;->g:Ljava/lang/Object;

    .line 162
    check-cast v9, Lkotlin/io/path/e;

    .line 164
    iget-object v10, p0, Lkotlin/io/path/PathTreeWalk$b;->f:Ljava/lang/Object;

    .line 166
    check-cast v10, Lkotlin/sequences/SequenceScope;

    .line 168
    iget-object v10, p0, Lkotlin/io/path/PathTreeWalk$b;->e:Ljava/lang/Object;

    .line 170
    check-cast v10, Lkotlin/io/path/PathTreeWalk;

    .line 172
    iget-object v11, p0, Lkotlin/io/path/PathTreeWalk$b;->d:Ljava/lang/Object;

    .line 174
    check-cast v11, Lkotlin/io/path/e;

    .line 176
    iget-object v12, p0, Lkotlin/io/path/PathTreeWalk$b;->c:Ljava/lang/Object;

    .line 178
    check-cast v12, Lkotlin/io/path/b;

    .line 180
    iget-object v13, p0, Lkotlin/io/path/PathTreeWalk$b;->b:Ljava/lang/Object;

    .line 182
    check-cast v13, Lkotlin/collections/ArrayDeque;

    .line 184
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 187
    goto/16 :goto_1

    .line 189
    :cond_4
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 192
    new-instance p1, Lkotlin/collections/ArrayDeque;

    .line 194
    invoke-direct {p1}, Lkotlin/collections/ArrayDeque;-><init>()V

    .line 197
    new-instance v2, Lkotlin/io/path/b;

    .line 199
    iget-object v9, p0, Lkotlin/io/path/PathTreeWalk$b;->p:Lkotlin/io/path/PathTreeWalk;

    .line 201
    invoke-static {v9}, Lkotlin/io/path/PathTreeWalk;->c(Lkotlin/io/path/PathTreeWalk;)Z

    .line 204
    move-result v9

    .line 205
    invoke-direct {v2, v9}, Lkotlin/io/path/b;-><init>(Z)V

    .line 208
    new-instance v9, Lkotlin/io/path/e;

    .line 210
    iget-object v10, p0, Lkotlin/io/path/PathTreeWalk$b;->p:Lkotlin/io/path/PathTreeWalk;

    .line 212
    invoke-static {v10}, Lkotlin/io/path/PathTreeWalk;->f(Lkotlin/io/path/PathTreeWalk;)Ljava/nio/file/Path;

    .line 215
    move-result-object v10

    .line 216
    iget-object v11, p0, Lkotlin/io/path/PathTreeWalk$b;->p:Lkotlin/io/path/PathTreeWalk;

    .line 218
    invoke-static {v11}, Lkotlin/io/path/PathTreeWalk;->f(Lkotlin/io/path/PathTreeWalk;)Ljava/nio/file/Path;

    .line 221
    move-result-object v11

    .line 222
    iget-object v12, p0, Lkotlin/io/path/PathTreeWalk$b;->p:Lkotlin/io/path/PathTreeWalk;

    .line 224
    invoke-static {v12}, Lkotlin/io/path/PathTreeWalk;->e(Lkotlin/io/path/PathTreeWalk;)[Ljava/nio/file/LinkOption;

    .line 227
    move-result-object v12

    .line 228
    invoke-static {v11, v12}, Lkotlin/io/path/PathTreeWalkKt;->b(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Ljava/lang/Object;

    .line 231
    move-result-object v11

    .line 232
    invoke-direct {v9, v10, v11, v8}, Lkotlin/io/path/e;-><init>(Ljava/nio/file/Path;Ljava/lang/Object;Lkotlin/io/path/e;)V

    .line 235
    iget-object v10, p0, Lkotlin/io/path/PathTreeWalk$b;->p:Lkotlin/io/path/PathTreeWalk;

    .line 237
    invoke-virtual {v9}, Lkotlin/io/path/e;->d()Ljava/nio/file/Path;

    .line 240
    move-result-object v11

    .line 241
    invoke-virtual {v9}, Lkotlin/io/path/e;->c()Lkotlin/io/path/e;

    .line 244
    move-result-object v12

    .line 245
    if-eqz v12, :cond_5

    .line 247
    invoke-static {v11}, Lkotlin/io/path/PathsKt__PathRecursiveFunctionsKt;->O(Ljava/nio/file/Path;)V

    .line 250
    :cond_5
    invoke-static {v10}, Lkotlin/io/path/PathTreeWalk;->e(Lkotlin/io/path/PathTreeWalk;)[Ljava/nio/file/LinkOption;

    .line 253
    move-result-object v12

    .line 254
    array-length v13, v12

    .line 255
    invoke-static {v12, v13}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 258
    move-result-object v12

    .line 259
    check-cast v12, [Ljava/nio/file/LinkOption;

    .line 261
    array-length v13, v12

    .line 262
    invoke-static {v12, v13}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 265
    move-result-object v12

    .line 266
    check-cast v12, [Ljava/nio/file/LinkOption;

    .line 268
    invoke-static {v11, v12}, Ljava/nio/file/Files;->isDirectory(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 271
    move-result v12

    .line 272
    if-eqz v12, :cond_b

    .line 274
    invoke-static {v9}, Lkotlin/io/path/PathTreeWalkKt;->a(Lkotlin/io/path/e;)Z

    .line 277
    move-result v6

    .line 278
    if-nez v6, :cond_a

    .line 280
    invoke-static {v10}, Lkotlin/io/path/PathTreeWalk;->d(Lkotlin/io/path/PathTreeWalk;)Z

    .line 283
    move-result v6

    .line 284
    if-eqz v6, :cond_7

    .line 286
    iput-object v0, p0, Lkotlin/io/path/PathTreeWalk$b;->o:Ljava/lang/Object;

    .line 288
    iput-object p1, p0, Lkotlin/io/path/PathTreeWalk$b;->b:Ljava/lang/Object;

    .line 290
    iput-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->c:Ljava/lang/Object;

    .line 292
    iput-object v9, p0, Lkotlin/io/path/PathTreeWalk$b;->d:Ljava/lang/Object;

    .line 294
    iput-object v10, p0, Lkotlin/io/path/PathTreeWalk$b;->e:Ljava/lang/Object;

    .line 296
    iput-object v8, p0, Lkotlin/io/path/PathTreeWalk$b;->f:Ljava/lang/Object;

    .line 298
    iput-object v9, p0, Lkotlin/io/path/PathTreeWalk$b;->g:Ljava/lang/Object;

    .line 300
    iput-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->h:Ljava/lang/Object;

    .line 302
    iput-object v11, p0, Lkotlin/io/path/PathTreeWalk$b;->i:Ljava/lang/Object;

    .line 304
    iput v3, p0, Lkotlin/io/path/PathTreeWalk$b;->m:I

    .line 306
    iput v7, p0, Lkotlin/io/path/PathTreeWalk$b;->n:I

    .line 308
    invoke-virtual {v0, v11, p0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 311
    move-result-object v6

    .line 312
    if-ne v6, v1, :cond_6

    .line 314
    goto/16 :goto_7

    .line 316
    :cond_6
    move-object v13, p1

    .line 317
    move-object v6, v2

    .line 318
    move-object v12, v6

    .line 319
    move-object v2, v11

    .line 320
    move-object v11, v9

    .line 321
    :goto_1
    move-object p1, v6

    .line 322
    move-object v6, v2

    .line 323
    move-object v2, p1

    .line 324
    move-object p1, v13

    .line 325
    goto :goto_2

    .line 326
    :cond_7
    move-object v12, v2

    .line 327
    move-object v6, v11

    .line 328
    move-object v11, v9

    .line 329
    :goto_2
    invoke-static {v10}, Lkotlin/io/path/PathTreeWalk;->e(Lkotlin/io/path/PathTreeWalk;)[Ljava/nio/file/LinkOption;

    .line 332
    move-result-object v10

    .line 333
    array-length v13, v10

    .line 334
    invoke-static {v10, v13}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 337
    move-result-object v10

    .line 338
    check-cast v10, [Ljava/nio/file/LinkOption;

    .line 340
    array-length v13, v10

    .line 341
    invoke-static {v10, v13}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 344
    move-result-object v10

    .line 345
    check-cast v10, [Ljava/nio/file/LinkOption;

    .line 347
    invoke-static {v6, v10}, Ljava/nio/file/Files;->isDirectory(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 350
    move-result v6

    .line 351
    if-eqz v6, :cond_8

    .line 353
    invoke-virtual {v2, v9}, Lkotlin/io/path/b;->c(Lkotlin/io/path/e;)Ljava/util/List;

    .line 356
    move-result-object v2

    .line 357
    check-cast v2, Ljava/util/AbstractList;

    .line 359
    invoke-virtual {v2}, Ljava/util/AbstractList;->iterator()Ljava/util/Iterator;

    .line 362
    move-result-object v2

    .line 363
    invoke-virtual {v11, v2}, Lkotlin/io/path/e;->e(Ljava/util/Iterator;)V

    .line 366
    invoke-virtual {p1, v11}, Lkotlin/collections/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 369
    :cond_8
    move-object v6, p1

    .line 370
    :cond_9
    :goto_3
    move-object v2, v12

    .line 371
    goto :goto_4

    .line 372
    :cond_a
    new-instance p1, Ljava/nio/file/FileSystemLoopException;

    .line 374
    invoke-virtual {v11}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 377
    move-result-object v0

    .line 378
    invoke-direct {p1, v0}, Ljava/nio/file/FileSystemLoopException;-><init>(Ljava/lang/String;)V

    .line 381
    throw p1

    .line 382
    :cond_b
    sget-object v9, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 384
    filled-new-array {v9}, [Ljava/nio/file/LinkOption;

    .line 387
    move-result-object v9

    .line 388
    invoke-static {v9, v7}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 391
    move-result-object v9

    .line 392
    check-cast v9, [Ljava/nio/file/LinkOption;

    .line 394
    invoke-static {v11, v9}, Ljava/nio/file/Files;->exists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 397
    move-result v9

    .line 398
    if-eqz v9, :cond_c

    .line 400
    iput-object v0, p0, Lkotlin/io/path/PathTreeWalk$b;->o:Ljava/lang/Object;

    .line 402
    iput-object p1, p0, Lkotlin/io/path/PathTreeWalk$b;->b:Ljava/lang/Object;

    .line 404
    iput-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->c:Ljava/lang/Object;

    .line 406
    iput-object v8, p0, Lkotlin/io/path/PathTreeWalk$b;->d:Ljava/lang/Object;

    .line 408
    iput-object v8, p0, Lkotlin/io/path/PathTreeWalk$b;->e:Ljava/lang/Object;

    .line 410
    iput-object v8, p0, Lkotlin/io/path/PathTreeWalk$b;->f:Ljava/lang/Object;

    .line 412
    iput-object v8, p0, Lkotlin/io/path/PathTreeWalk$b;->g:Ljava/lang/Object;

    .line 414
    iput-object v8, p0, Lkotlin/io/path/PathTreeWalk$b;->h:Ljava/lang/Object;

    .line 416
    iput-object v8, p0, Lkotlin/io/path/PathTreeWalk$b;->i:Ljava/lang/Object;

    .line 418
    iput v3, p0, Lkotlin/io/path/PathTreeWalk$b;->m:I

    .line 420
    iput v6, p0, Lkotlin/io/path/PathTreeWalk$b;->n:I

    .line 422
    invoke-virtual {v0, v11, p0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 425
    move-result-object v6

    .line 426
    if-ne v6, v1, :cond_c

    .line 428
    goto/16 :goto_7

    .line 430
    :cond_c
    move-object v6, p1

    .line 431
    :cond_d
    :goto_4
    invoke-virtual {v6}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 434
    move-result p1

    .line 435
    if-nez p1, :cond_14

    .line 437
    invoke-virtual {v6}, Lkotlin/collections/ArrayDeque;->last()Ljava/lang/Object;

    .line 440
    move-result-object p1

    .line 441
    check-cast p1, Lkotlin/io/path/e;

    .line 443
    invoke-virtual {p1}, Lkotlin/io/path/e;->a()Ljava/util/Iterator;

    .line 446
    move-result-object p1

    .line 447
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 450
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 453
    move-result v9

    .line 454
    if-eqz v9, :cond_13

    .line 456
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 459
    move-result-object p1

    .line 460
    move-object v9, p1

    .line 461
    check-cast v9, Lkotlin/io/path/e;

    .line 463
    iget-object v10, p0, Lkotlin/io/path/PathTreeWalk$b;->p:Lkotlin/io/path/PathTreeWalk;

    .line 465
    invoke-virtual {v9}, Lkotlin/io/path/e;->d()Ljava/nio/file/Path;

    .line 468
    move-result-object p1

    .line 469
    invoke-virtual {v9}, Lkotlin/io/path/e;->c()Lkotlin/io/path/e;

    .line 472
    move-result-object v11

    .line 473
    if-eqz v11, :cond_e

    .line 475
    invoke-static {p1}, Lkotlin/io/path/PathsKt__PathRecursiveFunctionsKt;->O(Ljava/nio/file/Path;)V

    .line 478
    :cond_e
    invoke-static {v10}, Lkotlin/io/path/PathTreeWalk;->e(Lkotlin/io/path/PathTreeWalk;)[Ljava/nio/file/LinkOption;

    .line 481
    move-result-object v11

    .line 482
    array-length v12, v11

    .line 483
    invoke-static {v11, v12}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 486
    move-result-object v11

    .line 487
    check-cast v11, [Ljava/nio/file/LinkOption;

    .line 489
    array-length v12, v11

    .line 490
    invoke-static {v11, v12}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 493
    move-result-object v11

    .line 494
    check-cast v11, [Ljava/nio/file/LinkOption;

    .line 496
    invoke-static {p1, v11}, Ljava/nio/file/Files;->isDirectory(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 499
    move-result v11

    .line 500
    if-eqz v11, :cond_12

    .line 502
    invoke-static {v9}, Lkotlin/io/path/PathTreeWalkKt;->a(Lkotlin/io/path/e;)Z

    .line 505
    move-result v11

    .line 506
    if-nez v11, :cond_11

    .line 508
    invoke-static {v10}, Lkotlin/io/path/PathTreeWalk;->d(Lkotlin/io/path/PathTreeWalk;)Z

    .line 511
    move-result v11

    .line 512
    if-eqz v11, :cond_10

    .line 514
    iput-object v0, p0, Lkotlin/io/path/PathTreeWalk$b;->o:Ljava/lang/Object;

    .line 516
    iput-object v6, p0, Lkotlin/io/path/PathTreeWalk$b;->b:Ljava/lang/Object;

    .line 518
    iput-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->c:Ljava/lang/Object;

    .line 520
    iput-object v8, p0, Lkotlin/io/path/PathTreeWalk$b;->d:Ljava/lang/Object;

    .line 522
    iput-object v8, p0, Lkotlin/io/path/PathTreeWalk$b;->e:Ljava/lang/Object;

    .line 524
    iput-object v8, p0, Lkotlin/io/path/PathTreeWalk$b;->f:Ljava/lang/Object;

    .line 526
    iput-object v9, p0, Lkotlin/io/path/PathTreeWalk$b;->g:Ljava/lang/Object;

    .line 528
    iput-object v10, p0, Lkotlin/io/path/PathTreeWalk$b;->h:Ljava/lang/Object;

    .line 530
    iput-object v8, p0, Lkotlin/io/path/PathTreeWalk$b;->i:Ljava/lang/Object;

    .line 532
    iput-object v9, p0, Lkotlin/io/path/PathTreeWalk$b;->j:Ljava/lang/Object;

    .line 534
    iput-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->k:Ljava/lang/Object;

    .line 536
    iput-object p1, p0, Lkotlin/io/path/PathTreeWalk$b;->l:Ljava/lang/Object;

    .line 538
    iput v3, p0, Lkotlin/io/path/PathTreeWalk$b;->m:I

    .line 540
    iput v5, p0, Lkotlin/io/path/PathTreeWalk$b;->n:I

    .line 542
    invoke-virtual {v0, p1, p0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 545
    move-result-object v11

    .line 546
    if-ne v11, v1, :cond_f

    .line 548
    goto/16 :goto_7

    .line 550
    :cond_f
    move-object v12, v2

    .line 551
    move-object v13, v6

    .line 552
    move-object v11, v9

    .line 553
    move-object v2, p1

    .line 554
    move-object v6, v12

    .line 555
    :goto_5
    move-object p1, v2

    .line 556
    move-object v2, v6

    .line 557
    move-object v6, v13

    .line 558
    goto :goto_6

    .line 559
    :cond_10
    move-object v12, v2

    .line 560
    move-object v11, v9

    .line 561
    :goto_6
    invoke-static {v10}, Lkotlin/io/path/PathTreeWalk;->e(Lkotlin/io/path/PathTreeWalk;)[Ljava/nio/file/LinkOption;

    .line 564
    move-result-object v10

    .line 565
    array-length v13, v10

    .line 566
    invoke-static {v10, v13}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 569
    move-result-object v10

    .line 570
    check-cast v10, [Ljava/nio/file/LinkOption;

    .line 572
    array-length v13, v10

    .line 573
    invoke-static {v10, v13}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 576
    move-result-object v10

    .line 577
    check-cast v10, [Ljava/nio/file/LinkOption;

    .line 579
    invoke-static {p1, v10}, Ljava/nio/file/Files;->isDirectory(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 582
    move-result p1

    .line 583
    if-eqz p1, :cond_9

    .line 585
    invoke-virtual {v2, v9}, Lkotlin/io/path/b;->c(Lkotlin/io/path/e;)Ljava/util/List;

    .line 588
    move-result-object p1

    .line 589
    check-cast p1, Ljava/util/AbstractList;

    .line 591
    invoke-virtual {p1}, Ljava/util/AbstractList;->iterator()Ljava/util/Iterator;

    .line 594
    move-result-object p1

    .line 595
    invoke-virtual {v11, p1}, Lkotlin/io/path/e;->e(Ljava/util/Iterator;)V

    .line 598
    invoke-virtual {v6, v11}, Lkotlin/collections/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 601
    goto/16 :goto_3

    .line 603
    :cond_11
    new-instance v0, Ljava/nio/file/FileSystemLoopException;

    .line 605
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 608
    move-result-object p1

    .line 609
    invoke-direct {v0, p1}, Ljava/nio/file/FileSystemLoopException;-><init>(Ljava/lang/String;)V

    .line 612
    throw v0

    .line 613
    :cond_12
    sget-object v9, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 615
    filled-new-array {v9}, [Ljava/nio/file/LinkOption;

    .line 618
    move-result-object v9

    .line 619
    invoke-static {v9, v7}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 622
    move-result-object v9

    .line 623
    check-cast v9, [Ljava/nio/file/LinkOption;

    .line 625
    invoke-static {p1, v9}, Ljava/nio/file/Files;->exists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 628
    move-result v9

    .line 629
    if-eqz v9, :cond_d

    .line 631
    iput-object v0, p0, Lkotlin/io/path/PathTreeWalk$b;->o:Ljava/lang/Object;

    .line 633
    iput-object v6, p0, Lkotlin/io/path/PathTreeWalk$b;->b:Ljava/lang/Object;

    .line 635
    iput-object v2, p0, Lkotlin/io/path/PathTreeWalk$b;->c:Ljava/lang/Object;

    .line 637
    iput-object v8, p0, Lkotlin/io/path/PathTreeWalk$b;->d:Ljava/lang/Object;

    .line 639
    iput-object v8, p0, Lkotlin/io/path/PathTreeWalk$b;->e:Ljava/lang/Object;

    .line 641
    iput-object v8, p0, Lkotlin/io/path/PathTreeWalk$b;->f:Ljava/lang/Object;

    .line 643
    iput-object v8, p0, Lkotlin/io/path/PathTreeWalk$b;->g:Ljava/lang/Object;

    .line 645
    iput-object v8, p0, Lkotlin/io/path/PathTreeWalk$b;->h:Ljava/lang/Object;

    .line 647
    iput-object v8, p0, Lkotlin/io/path/PathTreeWalk$b;->i:Ljava/lang/Object;

    .line 649
    iput-object v8, p0, Lkotlin/io/path/PathTreeWalk$b;->j:Ljava/lang/Object;

    .line 651
    iput-object v8, p0, Lkotlin/io/path/PathTreeWalk$b;->k:Ljava/lang/Object;

    .line 653
    iput-object v8, p0, Lkotlin/io/path/PathTreeWalk$b;->l:Ljava/lang/Object;

    .line 655
    iput v3, p0, Lkotlin/io/path/PathTreeWalk$b;->m:I

    .line 657
    iput v4, p0, Lkotlin/io/path/PathTreeWalk$b;->n:I

    .line 659
    invoke-virtual {v0, p1, p0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 662
    move-result-object p1

    .line 663
    if-ne p1, v1, :cond_d

    .line 665
    :goto_7
    return-object v1

    .line 666
    :cond_13
    invoke-virtual {v6}, Lkotlin/collections/ArrayDeque;->removeLast()Ljava/lang/Object;

    .line 669
    goto/16 :goto_4

    .line 671
    :cond_14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 673
    return-object p1
.end method

.method public final j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/sequences/SequenceScope<",
            "-",
            "Ljava/nio/file/Path;",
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
    invoke-virtual {p0, p1, p2}, Lkotlin/io/path/PathTreeWalk$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lkotlin/io/path/PathTreeWalk$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Lkotlin/io/path/PathTreeWalk$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
