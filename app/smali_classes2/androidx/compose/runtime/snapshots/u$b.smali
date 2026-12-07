.class final Landroidx/compose/runtime/snapshots/u$b;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "SnapshotIdSet.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/runtime/snapshots/u;->iterator()Ljava/util/Iterator;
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
        "Ljava/lang/Long;",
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
    value = "SMAP\nSnapshotIdSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotIdSet.kt\nandroidx/compose/runtime/snapshots/SnapshotIdSet$iterator$1\n+ 2 SnapshotId.jvmAndAndroid.kt\nandroidx/compose/runtime/snapshots/SnapshotId_jvmKt\n*L\n1#1,315:1\n84#2,4:316\n37#2:320\n37#2:321\n*S KotlinDebug\n*F\n+ 1 SnapshotIdSet.kt\nandroidx/compose/runtime/snapshots/SnapshotIdSet$iterator$1\n*L\n252#1:316,4\n256#1:320\n263#1:321\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000c\u0012\u0008\u0012\u00060\u0003j\u0002`\u00040\u0002H\n"
    }
    d2 = {
        "<anonymous>",
        "",
        "Lkotlin/sequences/SequenceScope;",
        "",
        "Landroidx/compose/runtime/snapshots/SnapshotId;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1"
    f = "SnapshotIdSet.kt"
    i = {
        0x0,
        0x0,
        0x1,
        0x1,
        0x2,
        0x2
    }
    l = {
        0xfc,
        0x100,
        0x107
    }
    m = "invokeSuspend"
    n = {
        "$this$sequence",
        "$this$forEach$iv",
        "$this$sequence",
        "index",
        "$this$sequence",
        "index"
    }
    s = {
        "L$0",
        "L$1",
        "L$0",
        "I$0",
        "L$0",
        "I$0"
    }
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSnapshotIdSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotIdSet.kt\nandroidx/compose/runtime/snapshots/SnapshotIdSet$iterator$1\n+ 2 SnapshotId.jvmAndAndroid.kt\nandroidx/compose/runtime/snapshots/SnapshotId_jvmKt\n*L\n1#1,315:1\n84#2,4:316\n37#2:320\n37#2:321\n*S KotlinDebug\n*F\n+ 1 SnapshotIdSet.kt\nandroidx/compose/runtime/snapshots/SnapshotIdSet$iterator$1\n*L\n252#1:316,4\n256#1:320\n263#1:321\n*E\n"
    }
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:I

.field d:I

.field e:I

.field private synthetic f:Ljava/lang/Object;

.field final synthetic g:Landroidx/compose/runtime/snapshots/u;


# direct methods
.method constructor <init>(Landroidx/compose/runtime/snapshots/u;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/snapshots/u;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/runtime/snapshots/u$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/snapshots/u$b;->g:Landroidx/compose/runtime/snapshots/u;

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
    new-instance v0, Landroidx/compose/runtime/snapshots/u$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/snapshots/u$b;->g:Landroidx/compose/runtime/snapshots/u;

    .line 5
    invoke-direct {v0, v1, p2}, Landroidx/compose/runtime/snapshots/u$b;-><init>(Landroidx/compose/runtime/snapshots/u;Lkotlin/coroutines/Continuation;)V

    .line 8
    iput-object p1, v0, Landroidx/compose/runtime/snapshots/u$b;->f:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/runtime/snapshots/u$b;->j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 5
    iget v2, v0, Landroidx/compose/runtime/snapshots/u$b;->e:I

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v6, 0x3

    .line 9
    const/4 v7, 0x2

    .line 10
    const/16 v8, 0x40

    .line 12
    const-wide/16 v10, 0x0

    .line 14
    const/4 v12, 0x1

    .line 15
    if-eqz v2, :cond_3

    .line 17
    if-eq v2, v12, :cond_2

    .line 19
    if-eq v2, v7, :cond_1

    .line 21
    if-ne v2, v6, :cond_0

    .line 23
    iget v2, v0, Landroidx/compose/runtime/snapshots/u$b;->c:I

    .line 25
    iget-object v7, v0, Landroidx/compose/runtime/snapshots/u$b;->f:Ljava/lang/Object;

    .line 27
    check-cast v7, Lkotlin/sequences/SequenceScope;

    .line 29
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 32
    const-wide/16 v16, 0x1

    .line 34
    goto/16 :goto_6

    .line 36
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 38
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 40
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    throw v1

    .line 44
    :cond_1
    iget v2, v0, Landroidx/compose/runtime/snapshots/u$b;->c:I

    .line 46
    iget-object v13, v0, Landroidx/compose/runtime/snapshots/u$b;->f:Ljava/lang/Object;

    .line 48
    check-cast v13, Lkotlin/sequences/SequenceScope;

    .line 50
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 53
    const-wide/16 v16, 0x1

    .line 55
    goto/16 :goto_3

    .line 57
    :cond_2
    iget v2, v0, Landroidx/compose/runtime/snapshots/u$b;->d:I

    .line 59
    iget v13, v0, Landroidx/compose/runtime/snapshots/u$b;->c:I

    .line 61
    iget-object v14, v0, Landroidx/compose/runtime/snapshots/u$b;->b:Ljava/lang/Object;

    .line 63
    check-cast v14, [J

    .line 65
    iget-object v15, v0, Landroidx/compose/runtime/snapshots/u$b;->f:Ljava/lang/Object;

    .line 67
    check-cast v15, Lkotlin/sequences/SequenceScope;

    .line 69
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 72
    const-wide/16 v16, 0x1

    .line 74
    goto :goto_1

    .line 75
    :cond_3
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 78
    iget-object v2, v0, Landroidx/compose/runtime/snapshots/u$b;->f:Ljava/lang/Object;

    .line 80
    check-cast v2, Lkotlin/sequences/SequenceScope;

    .line 82
    iget-object v13, v0, Landroidx/compose/runtime/snapshots/u$b;->g:Landroidx/compose/runtime/snapshots/u;

    .line 84
    invoke-static {v13}, Landroidx/compose/runtime/snapshots/u;->b(Landroidx/compose/runtime/snapshots/u;)[J

    .line 87
    move-result-object v13

    .line 88
    if-eqz v13, :cond_6

    .line 90
    array-length v14, v13

    .line 91
    move-object v15, v2

    .line 92
    move v2, v14

    .line 93
    move-object v14, v13

    .line 94
    const/4 v13, 0x0

    .line 95
    :goto_0
    if-ge v13, v2, :cond_5

    .line 97
    const-wide/16 v16, 0x1

    .line 99
    aget-wide v4, v14, v13

    .line 101
    new-instance v9, Ljava/lang/Long;

    .line 103
    invoke-direct {v9, v4, v5}, Ljava/lang/Long;-><init>(J)V

    .line 106
    iput-object v15, v0, Landroidx/compose/runtime/snapshots/u$b;->f:Ljava/lang/Object;

    .line 108
    iput-object v14, v0, Landroidx/compose/runtime/snapshots/u$b;->b:Ljava/lang/Object;

    .line 110
    iput v13, v0, Landroidx/compose/runtime/snapshots/u$b;->c:I

    .line 112
    iput v2, v0, Landroidx/compose/runtime/snapshots/u$b;->d:I

    .line 114
    iput v12, v0, Landroidx/compose/runtime/snapshots/u$b;->e:I

    .line 116
    invoke-virtual {v15, v9, v0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 119
    move-result-object v4

    .line 120
    if-ne v4, v1, :cond_4

    .line 122
    goto/16 :goto_5

    .line 124
    :cond_4
    :goto_1
    add-int/2addr v13, v12

    .line 125
    goto :goto_0

    .line 126
    :cond_5
    move-object v2, v15

    .line 127
    :cond_6
    const-wide/16 v16, 0x1

    .line 129
    iget-object v4, v0, Landroidx/compose/runtime/snapshots/u$b;->g:Landroidx/compose/runtime/snapshots/u;

    .line 131
    invoke-static {v4}, Landroidx/compose/runtime/snapshots/u;->i(Landroidx/compose/runtime/snapshots/u;)J

    .line 134
    move-result-wide v4

    .line 135
    cmp-long v4, v4, v10

    .line 137
    if-eqz v4, :cond_9

    .line 139
    move-object v13, v2

    .line 140
    const/4 v2, 0x0

    .line 141
    :goto_2
    if-ge v2, v8, :cond_8

    .line 143
    iget-object v4, v0, Landroidx/compose/runtime/snapshots/u$b;->g:Landroidx/compose/runtime/snapshots/u;

    .line 145
    invoke-static {v4}, Landroidx/compose/runtime/snapshots/u;->i(Landroidx/compose/runtime/snapshots/u;)J

    .line 148
    move-result-wide v4

    .line 149
    shl-long v14, v16, v2

    .line 151
    and-long/2addr v4, v14

    .line 152
    cmp-long v4, v4, v10

    .line 154
    if-eqz v4, :cond_7

    .line 156
    iget-object v4, v0, Landroidx/compose/runtime/snapshots/u$b;->g:Landroidx/compose/runtime/snapshots/u;

    .line 158
    invoke-static {v4}, Landroidx/compose/runtime/snapshots/u;->e(Landroidx/compose/runtime/snapshots/u;)J

    .line 161
    move-result-wide v4

    .line 162
    int-to-long v14, v2

    .line 163
    add-long/2addr v4, v14

    .line 164
    new-instance v9, Ljava/lang/Long;

    .line 166
    invoke-direct {v9, v4, v5}, Ljava/lang/Long;-><init>(J)V

    .line 169
    iput-object v13, v0, Landroidx/compose/runtime/snapshots/u$b;->f:Ljava/lang/Object;

    .line 171
    iput-object v3, v0, Landroidx/compose/runtime/snapshots/u$b;->b:Ljava/lang/Object;

    .line 173
    iput v2, v0, Landroidx/compose/runtime/snapshots/u$b;->c:I

    .line 175
    iput v7, v0, Landroidx/compose/runtime/snapshots/u$b;->e:I

    .line 177
    invoke-virtual {v13, v9, v0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 180
    move-result-object v4

    .line 181
    if-ne v4, v1, :cond_7

    .line 183
    goto :goto_5

    .line 184
    :cond_7
    :goto_3
    add-int/2addr v2, v12

    .line 185
    goto :goto_2

    .line 186
    :cond_8
    move-object v2, v13

    .line 187
    :cond_9
    iget-object v4, v0, Landroidx/compose/runtime/snapshots/u$b;->g:Landroidx/compose/runtime/snapshots/u;

    .line 189
    invoke-static {v4}, Landroidx/compose/runtime/snapshots/u;->j(Landroidx/compose/runtime/snapshots/u;)J

    .line 192
    move-result-wide v4

    .line 193
    cmp-long v4, v4, v10

    .line 195
    if-eqz v4, :cond_c

    .line 197
    move-object v7, v2

    .line 198
    const/4 v9, 0x0

    .line 199
    :goto_4
    if-ge v9, v8, :cond_c

    .line 201
    iget-object v2, v0, Landroidx/compose/runtime/snapshots/u$b;->g:Landroidx/compose/runtime/snapshots/u;

    .line 203
    invoke-static {v2}, Landroidx/compose/runtime/snapshots/u;->j(Landroidx/compose/runtime/snapshots/u;)J

    .line 206
    move-result-wide v4

    .line 207
    shl-long v13, v16, v9

    .line 209
    and-long/2addr v4, v13

    .line 210
    cmp-long v2, v4, v10

    .line 212
    if-eqz v2, :cond_b

    .line 214
    iget-object v2, v0, Landroidx/compose/runtime/snapshots/u$b;->g:Landroidx/compose/runtime/snapshots/u;

    .line 216
    invoke-static {v2}, Landroidx/compose/runtime/snapshots/u;->e(Landroidx/compose/runtime/snapshots/u;)J

    .line 219
    move-result-wide v4

    .line 220
    int-to-long v13, v9

    .line 221
    add-long/2addr v4, v13

    .line 222
    int-to-long v13, v8

    .line 223
    add-long/2addr v4, v13

    .line 224
    new-instance v2, Ljava/lang/Long;

    .line 226
    invoke-direct {v2, v4, v5}, Ljava/lang/Long;-><init>(J)V

    .line 229
    iput-object v7, v0, Landroidx/compose/runtime/snapshots/u$b;->f:Ljava/lang/Object;

    .line 231
    iput-object v3, v0, Landroidx/compose/runtime/snapshots/u$b;->b:Ljava/lang/Object;

    .line 233
    iput v9, v0, Landroidx/compose/runtime/snapshots/u$b;->c:I

    .line 235
    iput v6, v0, Landroidx/compose/runtime/snapshots/u$b;->e:I

    .line 237
    invoke-virtual {v7, v2, v0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 240
    move-result-object v2

    .line 241
    if-ne v2, v1, :cond_a

    .line 243
    :goto_5
    return-object v1

    .line 244
    :cond_a
    move v2, v9

    .line 245
    :goto_6
    move v9, v2

    .line 246
    :cond_b
    add-int/2addr v9, v12

    .line 247
    goto :goto_4

    .line 248
    :cond_c
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 250
    return-object v1
.end method

.method public final j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/sequences/SequenceScope<",
            "-",
            "Ljava/lang/Long;",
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/runtime/snapshots/u$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/runtime/snapshots/u$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/runtime/snapshots/u$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
