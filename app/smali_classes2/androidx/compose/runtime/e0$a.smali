.class final Landroidx/compose/runtime/e0$a;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "PausableComposition.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/runtime/e0;->f()Lkotlin/sequences/Sequence;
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
        "Ljava/lang/String;",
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
    value = "SMAP\nPausableComposition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/ComposePausableCompositionException$operationsSequence$1\n+ 2 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,592:1\n65#2:593\n*S KotlinDebug\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/ComposePausableCompositionException$operationsSequence$1\n*L\n520#1:593\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\n"
    }
    d2 = {
        "<anonymous>",
        "",
        "Lkotlin/sequences/SequenceScope;",
        ""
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
    c = "androidx.compose.runtime.ComposePausableCompositionException$operationsSequence$1"
    f = "PausableComposition.kt"
    i = {
        0x0,
        0x0,
        0x0,
        0x0
    }
    l = {
        0x243
    }
    m = "invokeSuspend"
    n = {
        "$this$sequence",
        "currentOperation",
        "currentInstance",
        "currentReused"
    }
    s = {
        "L$0",
        "I$0",
        "I$1",
        "I$2"
    }
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPausableComposition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/ComposePausableCompositionException$operationsSequence$1\n+ 2 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,592:1\n65#2:593\n*S KotlinDebug\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/ComposePausableCompositionException$operationsSequence$1\n*L\n520#1:593\n*E\n"
    }
.end annotation


# instance fields
.field b:I

.field c:I

.field d:I

.field e:I

.field private synthetic f:Ljava/lang/Object;

.field final synthetic g:Landroidx/compose/runtime/e0;


# direct methods
.method constructor <init>(Landroidx/compose/runtime/e0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/runtime/e0$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/e0$a;->g:Landroidx/compose/runtime/e0;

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
    new-instance v0, Landroidx/compose/runtime/e0$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/e0$a;->g:Landroidx/compose/runtime/e0;

    .line 5
    invoke-direct {v0, v1, p2}, Landroidx/compose/runtime/e0$a;-><init>(Landroidx/compose/runtime/e0;Lkotlin/coroutines/Continuation;)V

    .line 8
    iput-object p1, v0, Landroidx/compose/runtime/e0$a;->f:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/runtime/e0$a;->j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/runtime/e0$a;->e:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    iget v1, p0, Landroidx/compose/runtime/e0$a;->d:I

    .line 12
    iget v3, p0, Landroidx/compose/runtime/e0$a;->c:I

    .line 14
    iget v4, p0, Landroidx/compose/runtime/e0$a;->b:I

    .line 16
    iget-object v5, p0, Landroidx/compose/runtime/e0$a;->f:Ljava/lang/Object;

    .line 18
    check-cast v5, Lkotlin/sequences/SequenceScope;

    .line 20
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 23
    move p1, v3

    .line 24
    move v3, v1

    .line 25
    move v1, v4

    .line 26
    goto :goto_0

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
    iget-object p1, p0, Landroidx/compose/runtime/e0$a;->f:Ljava/lang/Object;

    .line 40
    check-cast p1, Lkotlin/sequences/SequenceScope;

    .line 42
    const/4 v1, 0x0

    .line 43
    move-object v5, p1

    .line 44
    move p1, v1

    .line 45
    move v3, p1

    .line 46
    :goto_0
    iget-object v4, p0, Landroidx/compose/runtime/e0$a;->g:Landroidx/compose/runtime/e0;

    .line 48
    invoke-static {v4}, Landroidx/compose/runtime/e0;->b(Landroidx/compose/runtime/e0;)I

    .line 51
    move-result v4

    .line 52
    add-int/lit8 v4, v4, 0xa

    .line 54
    iget-object v6, p0, Landroidx/compose/runtime/e0$a;->g:Landroidx/compose/runtime/e0;

    .line 56
    invoke-static {v6}, Landroidx/compose/runtime/e0;->c(Landroidx/compose/runtime/e0;)Landroidx/collection/m0;

    .line 59
    move-result-object v6

    .line 60
    iget v6, v6, Landroidx/collection/m0;->b:I

    .line 62
    invoke-static {v4, v6}, Ljava/lang/Math;->min(II)I

    .line 65
    move-result v4

    .line 66
    if-ge v1, v4, :cond_3

    .line 68
    iget-object v4, p0, Landroidx/compose/runtime/e0$a;->g:Landroidx/compose/runtime/e0;

    .line 70
    invoke-static {v4}, Landroidx/compose/runtime/e0;->c(Landroidx/compose/runtime/e0;)Landroidx/collection/m0;

    .line 73
    move-result-object v4

    .line 74
    add-int/lit8 v6, v1, 0x1

    .line 76
    invoke-virtual {v4, v1}, Landroidx/collection/m0;->w(I)I

    .line 79
    move-result v4

    .line 80
    const/16 v7, 0x20

    .line 82
    packed-switch v4, :pswitch_data_0

    .line 85
    const-string v7, "unknown op: "

    .line 87
    invoke-static {v7, v4}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 90
    move-result-object v4

    .line 91
    goto/16 :goto_2

    .line 93
    :pswitch_0
    const-string v4, "recompose pending"

    .line 95
    goto/16 :goto_2

    .line 97
    :pswitch_1
    new-instance v4, Ljava/lang/StringBuilder;

    .line 99
    const-string v7, "reuse "

    .line 101
    invoke-direct {v4, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 104
    iget-object v7, p0, Landroidx/compose/runtime/e0$a;->g:Landroidx/compose/runtime/e0;

    .line 106
    invoke-static {v7}, Landroidx/compose/runtime/e0;->d(Landroidx/compose/runtime/e0;)Landroidx/collection/z2;

    .line 109
    move-result-object v7

    .line 110
    add-int/lit8 v8, v3, 0x1

    .line 112
    invoke-virtual {v7, v3}, Landroidx/collection/z2;->y(I)Ljava/lang/Object;

    .line 115
    move-result-object v3

    .line 116
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 119
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    move-result-object v4

    .line 123
    move v3, v8

    .line 124
    goto/16 :goto_2

    .line 126
    :pswitch_2
    iget-object v4, p0, Landroidx/compose/runtime/e0$a;->g:Landroidx/compose/runtime/e0;

    .line 128
    invoke-static {v4}, Landroidx/compose/runtime/e0;->a(Landroidx/compose/runtime/e0;)Landroidx/collection/z2;

    .line 131
    move-result-object v4

    .line 132
    invoke-virtual {v4, p1}, Landroidx/collection/z2;->y(I)Ljava/lang/Object;

    .line 135
    move-result-object v4

    .line 136
    const-string v7, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>"

    .line 138
    invoke-static {v4, v7}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 141
    const/4 v7, 0x2

    .line 142
    invoke-static {v4, v7}, Lkotlin/jvm/internal/TypeIntrinsics;->q(Ljava/lang/Object;I)Ljava/lang/Object;

    .line 145
    check-cast v4, Lkotlin/jvm/functions/Function2;

    .line 147
    add-int/lit8 p1, p1, 0x2

    .line 149
    new-instance v7, Ljava/lang/StringBuilder;

    .line 151
    const-string v8, "apply "

    .line 153
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 156
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 159
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 162
    move-result-object v4

    .line 163
    goto/16 :goto_2

    .line 165
    :pswitch_3
    iget-object v4, p0, Landroidx/compose/runtime/e0$a;->g:Landroidx/compose/runtime/e0;

    .line 167
    invoke-static {v4}, Landroidx/compose/runtime/e0;->c(Landroidx/compose/runtime/e0;)Landroidx/collection/m0;

    .line 170
    move-result-object v4

    .line 171
    add-int/lit8 v8, v1, 0x2

    .line 173
    invoke-virtual {v4, v6}, Landroidx/collection/m0;->w(I)I

    .line 176
    move-result v4

    .line 177
    iget-object v6, p0, Landroidx/compose/runtime/e0$a;->g:Landroidx/compose/runtime/e0;

    .line 179
    invoke-static {v6}, Landroidx/compose/runtime/e0;->a(Landroidx/compose/runtime/e0;)Landroidx/collection/z2;

    .line 182
    move-result-object v6

    .line 183
    add-int/lit8 v9, p1, 0x1

    .line 185
    invoke-virtual {v6, p1}, Landroidx/collection/z2;->y(I)Ljava/lang/Object;

    .line 188
    move-result-object p1

    .line 189
    new-instance v6, Ljava/lang/StringBuilder;

    .line 191
    const-string v10, "insertTopDown "

    .line 193
    invoke-direct {v6, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 196
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 199
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 202
    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 205
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 208
    move-result-object v4

    .line 209
    :goto_1
    move v6, v8

    .line 210
    move p1, v9

    .line 211
    goto/16 :goto_2

    .line 213
    :pswitch_4
    iget-object v4, p0, Landroidx/compose/runtime/e0$a;->g:Landroidx/compose/runtime/e0;

    .line 215
    invoke-static {v4}, Landroidx/compose/runtime/e0;->c(Landroidx/compose/runtime/e0;)Landroidx/collection/m0;

    .line 218
    move-result-object v4

    .line 219
    add-int/lit8 v8, v1, 0x2

    .line 221
    invoke-virtual {v4, v6}, Landroidx/collection/m0;->w(I)I

    .line 224
    move-result v4

    .line 225
    iget-object v6, p0, Landroidx/compose/runtime/e0$a;->g:Landroidx/compose/runtime/e0;

    .line 227
    invoke-static {v6}, Landroidx/compose/runtime/e0;->a(Landroidx/compose/runtime/e0;)Landroidx/collection/z2;

    .line 230
    move-result-object v6

    .line 231
    add-int/lit8 v9, p1, 0x1

    .line 233
    invoke-virtual {v6, p1}, Landroidx/collection/z2;->y(I)Ljava/lang/Object;

    .line 236
    move-result-object p1

    .line 237
    new-instance v6, Ljava/lang/StringBuilder;

    .line 239
    const-string v10, "insertBottomUp "

    .line 241
    invoke-direct {v6, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 244
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 247
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 250
    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 253
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 256
    move-result-object v4

    .line 257
    goto :goto_1

    .line 258
    :pswitch_5
    const-string v4, "clear"

    .line 260
    goto/16 :goto_2

    .line 262
    :pswitch_6
    iget-object v4, p0, Landroidx/compose/runtime/e0$a;->g:Landroidx/compose/runtime/e0;

    .line 264
    invoke-static {v4}, Landroidx/compose/runtime/e0;->c(Landroidx/compose/runtime/e0;)Landroidx/collection/m0;

    .line 267
    move-result-object v4

    .line 268
    add-int/lit8 v8, v1, 0x2

    .line 270
    invoke-virtual {v4, v6}, Landroidx/collection/m0;->w(I)I

    .line 273
    move-result v4

    .line 274
    iget-object v6, p0, Landroidx/compose/runtime/e0$a;->g:Landroidx/compose/runtime/e0;

    .line 276
    invoke-static {v6}, Landroidx/compose/runtime/e0;->c(Landroidx/compose/runtime/e0;)Landroidx/collection/m0;

    .line 279
    move-result-object v6

    .line 280
    add-int/lit8 v9, v1, 0x3

    .line 282
    invoke-virtual {v6, v8}, Landroidx/collection/m0;->w(I)I

    .line 285
    move-result v6

    .line 286
    iget-object v8, p0, Landroidx/compose/runtime/e0$a;->g:Landroidx/compose/runtime/e0;

    .line 288
    invoke-static {v8}, Landroidx/compose/runtime/e0;->c(Landroidx/compose/runtime/e0;)Landroidx/collection/m0;

    .line 291
    move-result-object v8

    .line 292
    add-int/lit8 v10, v1, 0x4

    .line 294
    invoke-virtual {v8, v9}, Landroidx/collection/m0;->w(I)I

    .line 297
    move-result v8

    .line 298
    new-instance v9, Ljava/lang/StringBuilder;

    .line 300
    const-string v11, "move "

    .line 302
    invoke-direct {v9, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 305
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 308
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 311
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 314
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 317
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 320
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 323
    move-result-object v4

    .line 324
    move v6, v10

    .line 325
    goto :goto_2

    .line 326
    :pswitch_7
    iget-object v4, p0, Landroidx/compose/runtime/e0$a;->g:Landroidx/compose/runtime/e0;

    .line 328
    invoke-static {v4}, Landroidx/compose/runtime/e0;->c(Landroidx/compose/runtime/e0;)Landroidx/collection/m0;

    .line 331
    move-result-object v4

    .line 332
    add-int/lit8 v8, v1, 0x2

    .line 334
    invoke-virtual {v4, v6}, Landroidx/collection/m0;->w(I)I

    .line 337
    move-result v4

    .line 338
    iget-object v6, p0, Landroidx/compose/runtime/e0$a;->g:Landroidx/compose/runtime/e0;

    .line 340
    invoke-static {v6}, Landroidx/compose/runtime/e0;->c(Landroidx/compose/runtime/e0;)Landroidx/collection/m0;

    .line 343
    move-result-object v6

    .line 344
    add-int/lit8 v9, v1, 0x3

    .line 346
    invoke-virtual {v6, v8}, Landroidx/collection/m0;->w(I)I

    .line 349
    move-result v6

    .line 350
    new-instance v8, Ljava/lang/StringBuilder;

    .line 352
    const-string v10, "remove "

    .line 354
    invoke-direct {v8, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 357
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 360
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 363
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 366
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 369
    move-result-object v4

    .line 370
    move v6, v9

    .line 371
    goto :goto_2

    .line 372
    :pswitch_8
    iget-object v4, p0, Landroidx/compose/runtime/e0$a;->g:Landroidx/compose/runtime/e0;

    .line 374
    invoke-static {v4}, Landroidx/compose/runtime/e0;->a(Landroidx/compose/runtime/e0;)Landroidx/collection/z2;

    .line 377
    move-result-object v4

    .line 378
    add-int/lit8 v7, p1, 0x1

    .line 380
    invoke-virtual {v4, p1}, Landroidx/collection/z2;->y(I)Ljava/lang/Object;

    .line 383
    move-result-object p1

    .line 384
    const-string v4, "down "

    .line 386
    invoke-static {v4, p1}, Landroidx/compose/runtime/d0;->a(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    .line 389
    move-result-object v4

    .line 390
    move p1, v7

    .line 391
    goto :goto_2

    .line 392
    :pswitch_9
    const-string v4, "up"

    .line 394
    :goto_2
    new-instance v7, Ljava/lang/StringBuilder;

    .line 396
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 399
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 402
    const-string v1, ": "

    .line 404
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 407
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 410
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 413
    move-result-object v1

    .line 414
    iput-object v5, p0, Landroidx/compose/runtime/e0$a;->f:Ljava/lang/Object;

    .line 416
    iput v6, p0, Landroidx/compose/runtime/e0$a;->b:I

    .line 418
    iput p1, p0, Landroidx/compose/runtime/e0$a;->c:I

    .line 420
    iput v3, p0, Landroidx/compose/runtime/e0$a;->d:I

    .line 422
    iput v2, p0, Landroidx/compose/runtime/e0$a;->e:I

    .line 424
    invoke-virtual {v5, v1, p0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 427
    move-result-object v1

    .line 428
    if-ne v1, v0, :cond_2

    .line 430
    return-object v0

    .line 431
    :cond_2
    move v1, v6

    .line 432
    goto/16 :goto_0

    .line 434
    :cond_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 436
    return-object p1

    .line 82
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/sequences/SequenceScope<",
            "-",
            "Ljava/lang/String;",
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/runtime/e0$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/runtime/e0$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/runtime/e0$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
