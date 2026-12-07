.class final Lkotlin/io/path/PathTreeWalk$a;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "PathTreeWalk.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlin/io/path/PathTreeWalk;->g()Ljava/util/Iterator;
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
    value = "SMAP\nPathTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$bfsIterator$1\n+ 2 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk\n*L\n1#1,180:1\n44#2,19:181\n*S KotlinDebug\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$bfsIterator$1\n*L\n101#1:181,19\n*E\n"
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
    c = "kotlin.io.path.PathTreeWalk$bfsIterator$1"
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
        0x1
    }
    l = {
        0xbf,
        0xc5
    }
    m = "invokeSuspend"
    n = {
        "$this$iterator",
        "queue",
        "entriesReader",
        "pathNode",
        "this_$iv",
        "$this$yieldIfNeeded$iv",
        "node$iv",
        "entriesReader$iv",
        "path$iv",
        "$i$f$yieldIfNeeded",
        "$this$iterator",
        "queue",
        "entriesReader",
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
        0xc7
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
        "I$0"
    }
    v = 0x2
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPathTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$bfsIterator$1\n+ 2 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk\n*L\n1#1,180:1\n44#2,19:181\n*S KotlinDebug\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$bfsIterator$1\n*L\n101#1:181,19\n*E\n"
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

.field j:I

.field k:I

.field private synthetic l:Ljava/lang/Object;

.field final synthetic m:Lkotlin/io/path/PathTreeWalk;


# direct methods
.method constructor <init>(Lkotlin/io/path/PathTreeWalk;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/io/path/PathTreeWalk;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/io/path/PathTreeWalk$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lkotlin/io/path/PathTreeWalk$a;->m:Lkotlin/io/path/PathTreeWalk;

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
    new-instance v0, Lkotlin/io/path/PathTreeWalk$a;

    .line 3
    iget-object v1, p0, Lkotlin/io/path/PathTreeWalk$a;->m:Lkotlin/io/path/PathTreeWalk;

    .line 5
    invoke-direct {v0, v1, p2}, Lkotlin/io/path/PathTreeWalk$a;-><init>(Lkotlin/io/path/PathTreeWalk;Lkotlin/coroutines/Continuation;)V

    .line 8
    iput-object p1, v0, Lkotlin/io/path/PathTreeWalk$a;->l:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lkotlin/io/path/PathTreeWalk$a;->j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Lkotlin/io/path/PathTreeWalk$a;->l:Ljava/lang/Object;

    .line 3
    check-cast v0, Lkotlin/sequences/SequenceScope;

    .line 5
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 7
    iget v2, p0, Lkotlin/io/path/PathTreeWalk$a;->k:I

    .line 9
    const/4 v3, 0x2

    .line 10
    const/4 v4, 0x1

    .line 11
    const/4 v5, 0x0

    .line 12
    if-eqz v2, :cond_2

    .line 14
    if-eq v2, v4, :cond_1

    .line 16
    if-ne v2, v3, :cond_0

    .line 18
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$a;->i:Ljava/lang/Object;

    .line 20
    check-cast v2, Ljava/nio/file/Path;

    .line 22
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$a;->h:Ljava/lang/Object;

    .line 24
    check-cast v2, Lkotlin/io/path/b;

    .line 26
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$a;->g:Ljava/lang/Object;

    .line 28
    check-cast v2, Lkotlin/io/path/e;

    .line 30
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$a;->f:Ljava/lang/Object;

    .line 32
    check-cast v2, Lkotlin/sequences/SequenceScope;

    .line 34
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$a;->e:Ljava/lang/Object;

    .line 36
    check-cast v2, Lkotlin/io/path/PathTreeWalk;

    .line 38
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$a;->d:Ljava/lang/Object;

    .line 40
    check-cast v2, Lkotlin/io/path/e;

    .line 42
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$a;->c:Ljava/lang/Object;

    .line 44
    check-cast v2, Lkotlin/io/path/b;

    .line 46
    iget-object v6, p0, Lkotlin/io/path/PathTreeWalk$a;->b:Ljava/lang/Object;

    .line 48
    check-cast v6, Lkotlin/collections/ArrayDeque;

    .line 50
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 56
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 58
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    throw p1

    .line 62
    :cond_1
    iget-object v2, p0, Lkotlin/io/path/PathTreeWalk$a;->i:Ljava/lang/Object;

    .line 64
    check-cast v2, Ljava/nio/file/Path;

    .line 66
    iget-object v6, p0, Lkotlin/io/path/PathTreeWalk$a;->h:Ljava/lang/Object;

    .line 68
    check-cast v6, Lkotlin/io/path/b;

    .line 70
    iget-object v7, p0, Lkotlin/io/path/PathTreeWalk$a;->g:Ljava/lang/Object;

    .line 72
    check-cast v7, Lkotlin/io/path/e;

    .line 74
    iget-object v8, p0, Lkotlin/io/path/PathTreeWalk$a;->f:Ljava/lang/Object;

    .line 76
    check-cast v8, Lkotlin/sequences/SequenceScope;

    .line 78
    iget-object v8, p0, Lkotlin/io/path/PathTreeWalk$a;->e:Ljava/lang/Object;

    .line 80
    check-cast v8, Lkotlin/io/path/PathTreeWalk;

    .line 82
    iget-object v9, p0, Lkotlin/io/path/PathTreeWalk$a;->d:Ljava/lang/Object;

    .line 84
    check-cast v9, Lkotlin/io/path/e;

    .line 86
    iget-object v9, p0, Lkotlin/io/path/PathTreeWalk$a;->c:Ljava/lang/Object;

    .line 88
    check-cast v9, Lkotlin/io/path/b;

    .line 90
    iget-object v10, p0, Lkotlin/io/path/PathTreeWalk$a;->b:Ljava/lang/Object;

    .line 92
    check-cast v10, Lkotlin/collections/ArrayDeque;

    .line 94
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 97
    goto/16 :goto_1

    .line 99
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 102
    new-instance p1, Lkotlin/collections/ArrayDeque;

    .line 104
    invoke-direct {p1}, Lkotlin/collections/ArrayDeque;-><init>()V

    .line 107
    new-instance v2, Lkotlin/io/path/b;

    .line 109
    iget-object v6, p0, Lkotlin/io/path/PathTreeWalk$a;->m:Lkotlin/io/path/PathTreeWalk;

    .line 111
    invoke-static {v6}, Lkotlin/io/path/PathTreeWalk;->c(Lkotlin/io/path/PathTreeWalk;)Z

    .line 114
    move-result v6

    .line 115
    invoke-direct {v2, v6}, Lkotlin/io/path/b;-><init>(Z)V

    .line 118
    new-instance v6, Lkotlin/io/path/e;

    .line 120
    iget-object v7, p0, Lkotlin/io/path/PathTreeWalk$a;->m:Lkotlin/io/path/PathTreeWalk;

    .line 122
    invoke-static {v7}, Lkotlin/io/path/PathTreeWalk;->f(Lkotlin/io/path/PathTreeWalk;)Ljava/nio/file/Path;

    .line 125
    move-result-object v7

    .line 126
    iget-object v8, p0, Lkotlin/io/path/PathTreeWalk$a;->m:Lkotlin/io/path/PathTreeWalk;

    .line 128
    invoke-static {v8}, Lkotlin/io/path/PathTreeWalk;->f(Lkotlin/io/path/PathTreeWalk;)Ljava/nio/file/Path;

    .line 131
    move-result-object v8

    .line 132
    iget-object v9, p0, Lkotlin/io/path/PathTreeWalk$a;->m:Lkotlin/io/path/PathTreeWalk;

    .line 134
    invoke-static {v9}, Lkotlin/io/path/PathTreeWalk;->e(Lkotlin/io/path/PathTreeWalk;)[Ljava/nio/file/LinkOption;

    .line 137
    move-result-object v9

    .line 138
    invoke-static {v8, v9}, Lkotlin/io/path/PathTreeWalkKt;->b(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Ljava/lang/Object;

    .line 141
    move-result-object v8

    .line 142
    invoke-direct {v6, v7, v8, v5}, Lkotlin/io/path/e;-><init>(Ljava/nio/file/Path;Ljava/lang/Object;Lkotlin/io/path/e;)V

    .line 145
    invoke-virtual {p1, v6}, Lkotlin/collections/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 148
    move-object v6, p1

    .line 149
    :cond_3
    :goto_0
    invoke-virtual {v6}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 152
    move-result p1

    .line 153
    if-nez p1, :cond_a

    .line 155
    invoke-virtual {v6}, Lkotlin/collections/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 158
    move-result-object p1

    .line 159
    move-object v7, p1

    .line 160
    check-cast v7, Lkotlin/io/path/e;

    .line 162
    iget-object v8, p0, Lkotlin/io/path/PathTreeWalk$a;->m:Lkotlin/io/path/PathTreeWalk;

    .line 164
    invoke-virtual {v7}, Lkotlin/io/path/e;->d()Ljava/nio/file/Path;

    .line 167
    move-result-object p1

    .line 168
    invoke-virtual {v7}, Lkotlin/io/path/e;->c()Lkotlin/io/path/e;

    .line 171
    move-result-object v9

    .line 172
    if-eqz v9, :cond_4

    .line 174
    invoke-static {p1}, Lkotlin/io/path/PathsKt__PathRecursiveFunctionsKt;->O(Ljava/nio/file/Path;)V

    .line 177
    :cond_4
    invoke-static {v8}, Lkotlin/io/path/PathTreeWalk;->e(Lkotlin/io/path/PathTreeWalk;)[Ljava/nio/file/LinkOption;

    .line 180
    move-result-object v9

    .line 181
    array-length v10, v9

    .line 182
    invoke-static {v9, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 185
    move-result-object v9

    .line 186
    check-cast v9, [Ljava/nio/file/LinkOption;

    .line 188
    array-length v10, v9

    .line 189
    invoke-static {v9, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 192
    move-result-object v9

    .line 193
    check-cast v9, [Ljava/nio/file/LinkOption;

    .line 195
    invoke-static {p1, v9}, Ljava/nio/file/Files;->isDirectory(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 198
    move-result v9

    .line 199
    const/4 v10, 0x0

    .line 200
    if-eqz v9, :cond_9

    .line 202
    invoke-static {v7}, Lkotlin/io/path/PathTreeWalkKt;->a(Lkotlin/io/path/e;)Z

    .line 205
    move-result v9

    .line 206
    if-nez v9, :cond_8

    .line 208
    invoke-static {v8}, Lkotlin/io/path/PathTreeWalk;->d(Lkotlin/io/path/PathTreeWalk;)Z

    .line 211
    move-result v9

    .line 212
    if-eqz v9, :cond_6

    .line 214
    iput-object v0, p0, Lkotlin/io/path/PathTreeWalk$a;->l:Ljava/lang/Object;

    .line 216
    iput-object v6, p0, Lkotlin/io/path/PathTreeWalk$a;->b:Ljava/lang/Object;

    .line 218
    iput-object v2, p0, Lkotlin/io/path/PathTreeWalk$a;->c:Ljava/lang/Object;

    .line 220
    iput-object v5, p0, Lkotlin/io/path/PathTreeWalk$a;->d:Ljava/lang/Object;

    .line 222
    iput-object v8, p0, Lkotlin/io/path/PathTreeWalk$a;->e:Ljava/lang/Object;

    .line 224
    iput-object v5, p0, Lkotlin/io/path/PathTreeWalk$a;->f:Ljava/lang/Object;

    .line 226
    iput-object v7, p0, Lkotlin/io/path/PathTreeWalk$a;->g:Ljava/lang/Object;

    .line 228
    iput-object v2, p0, Lkotlin/io/path/PathTreeWalk$a;->h:Ljava/lang/Object;

    .line 230
    iput-object p1, p0, Lkotlin/io/path/PathTreeWalk$a;->i:Ljava/lang/Object;

    .line 232
    iput v10, p0, Lkotlin/io/path/PathTreeWalk$a;->j:I

    .line 234
    iput v4, p0, Lkotlin/io/path/PathTreeWalk$a;->k:I

    .line 236
    invoke-virtual {v0, p1, p0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 239
    move-result-object v9

    .line 240
    if-ne v9, v1, :cond_5

    .line 242
    goto :goto_3

    .line 243
    :cond_5
    move-object v9, v2

    .line 244
    move-object v10, v6

    .line 245
    move-object v2, p1

    .line 246
    move-object v6, v9

    .line 247
    :goto_1
    move-object p1, v2

    .line 248
    move-object v2, v6

    .line 249
    move-object v6, v10

    .line 250
    goto :goto_2

    .line 251
    :cond_6
    move-object v9, v2

    .line 252
    :goto_2
    invoke-static {v8}, Lkotlin/io/path/PathTreeWalk;->e(Lkotlin/io/path/PathTreeWalk;)[Ljava/nio/file/LinkOption;

    .line 255
    move-result-object v8

    .line 256
    array-length v10, v8

    .line 257
    invoke-static {v8, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 260
    move-result-object v8

    .line 261
    check-cast v8, [Ljava/nio/file/LinkOption;

    .line 263
    array-length v10, v8

    .line 264
    invoke-static {v8, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 267
    move-result-object v8

    .line 268
    check-cast v8, [Ljava/nio/file/LinkOption;

    .line 270
    invoke-static {p1, v8}, Ljava/nio/file/Files;->isDirectory(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 273
    move-result p1

    .line 274
    if-eqz p1, :cond_7

    .line 276
    invoke-virtual {v2, v7}, Lkotlin/io/path/b;->c(Lkotlin/io/path/e;)Ljava/util/List;

    .line 279
    move-result-object p1

    .line 280
    invoke-virtual {v6, p1}, Lkotlin/collections/ArrayDeque;->addAll(Ljava/util/Collection;)Z

    .line 283
    :cond_7
    move-object v2, v9

    .line 284
    goto/16 :goto_0

    .line 286
    :cond_8
    new-instance v0, Ljava/nio/file/FileSystemLoopException;

    .line 288
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 291
    move-result-object p1

    .line 292
    invoke-direct {v0, p1}, Ljava/nio/file/FileSystemLoopException;-><init>(Ljava/lang/String;)V

    .line 295
    throw v0

    .line 296
    :cond_9
    sget-object v7, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 298
    filled-new-array {v7}, [Ljava/nio/file/LinkOption;

    .line 301
    move-result-object v7

    .line 302
    invoke-static {v7, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 305
    move-result-object v7

    .line 306
    check-cast v7, [Ljava/nio/file/LinkOption;

    .line 308
    invoke-static {p1, v7}, Ljava/nio/file/Files;->exists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 311
    move-result v7

    .line 312
    if-eqz v7, :cond_3

    .line 314
    iput-object v0, p0, Lkotlin/io/path/PathTreeWalk$a;->l:Ljava/lang/Object;

    .line 316
    iput-object v6, p0, Lkotlin/io/path/PathTreeWalk$a;->b:Ljava/lang/Object;

    .line 318
    iput-object v2, p0, Lkotlin/io/path/PathTreeWalk$a;->c:Ljava/lang/Object;

    .line 320
    iput-object v5, p0, Lkotlin/io/path/PathTreeWalk$a;->d:Ljava/lang/Object;

    .line 322
    iput-object v5, p0, Lkotlin/io/path/PathTreeWalk$a;->e:Ljava/lang/Object;

    .line 324
    iput-object v5, p0, Lkotlin/io/path/PathTreeWalk$a;->f:Ljava/lang/Object;

    .line 326
    iput-object v5, p0, Lkotlin/io/path/PathTreeWalk$a;->g:Ljava/lang/Object;

    .line 328
    iput-object v5, p0, Lkotlin/io/path/PathTreeWalk$a;->h:Ljava/lang/Object;

    .line 330
    iput-object v5, p0, Lkotlin/io/path/PathTreeWalk$a;->i:Ljava/lang/Object;

    .line 332
    iput v10, p0, Lkotlin/io/path/PathTreeWalk$a;->j:I

    .line 334
    iput v3, p0, Lkotlin/io/path/PathTreeWalk$a;->k:I

    .line 336
    invoke-virtual {v0, p1, p0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 339
    move-result-object p1

    .line 340
    if-ne p1, v1, :cond_3

    .line 342
    :goto_3
    return-object v1

    .line 343
    :cond_a
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 345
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
    invoke-virtual {p0, p1, p2}, Lkotlin/io/path/PathTreeWalk$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lkotlin/io/path/PathTreeWalk$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Lkotlin/io/path/PathTreeWalk$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
