.class final Landroidx/paging/o3$b$a$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "PagingDataPresenter.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/o3$b$a;->a(Landroidx/paging/b2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    value = "SMAP\nPagingDataPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter$collectFrom$2$1$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,554:1\n1740#2,3:555\n1869#2,2:558\n*S KotlinDebug\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter$collectFrom$2$1$2\n*L\n198#1:555,3\n252#1:558,2\n*E\n"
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
    c = "androidx.paging.PagingDataPresenter$collectFrom$2$1$2"
    f = "PagingDataPresenter.kt"
    i = {}
    l = {
        0x89,
        0x99,
        0xa5,
        0xa8,
        0xdf,
        0xe2
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPagingDataPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter$collectFrom$2$1$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,554:1\n1740#2,3:555\n1869#2,2:558\n*S KotlinDebug\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter$collectFrom$2$1$2\n*L\n198#1:555,3\n252#1:558,2\n*E\n"
    }
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/paging/b2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/b2<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic c:Landroidx/paging/o3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/o3<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/paging/d3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/d3<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/paging/b2;Landroidx/paging/o3;Landroidx/paging/d3;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/b2<",
            "TT;>;",
            "Landroidx/paging/o3<",
            "TT;>;",
            "Landroidx/paging/d3<",
            "TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/o3$b$a$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 3
    iput-object p2, p0, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 5
    iput-object p3, p0, Landroidx/paging/o3$b$a$a;->d:Landroidx/paging/d3;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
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
    new-instance p1, Landroidx/paging/o3$b$a$a;

    .line 3
    iget-object v0, p0, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 5
    iget-object v1, p0, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 7
    iget-object v2, p0, Landroidx/paging/o3$b$a$a;->d:Landroidx/paging/d3;

    .line 9
    invoke-direct {p1, v0, v1, v2, p2}, Landroidx/paging/o3$b$a$a;-><init>(Landroidx/paging/b2;Landroidx/paging/o3;Landroidx/paging/d3;Lkotlin/coroutines/Continuation;)V

    .line 12
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/paging/o3$b$a$a;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/paging/o3$b$a$a;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    packed-switch v1, :pswitch_data_0

    .line 10
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 12
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 14
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    throw p1

    .line 18
    :pswitch_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 21
    move-object v9, p0

    .line 22
    goto/16 :goto_b

    .line 24
    :pswitch_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 27
    move-object v9, p0

    .line 28
    goto/16 :goto_9

    .line 30
    :pswitch_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 33
    move-object v9, p0

    .line 34
    goto/16 :goto_3

    .line 36
    :pswitch_3
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 39
    move-object v9, p0

    .line 40
    goto/16 :goto_2

    .line 42
    :pswitch_4
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 45
    move-object v9, p0

    .line 46
    goto/16 :goto_c

    .line 48
    :pswitch_5
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 51
    iget-object p1, p0, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 53
    instance-of v1, p1, Landroidx/paging/b2$d;

    .line 55
    if-eqz v1, :cond_2

    .line 57
    iget-object v4, p0, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 59
    new-instance v1, Landroidx/paging/h5;

    .line 61
    check-cast p1, Landroidx/paging/b2$d;

    .line 63
    invoke-virtual {p1}, Landroidx/paging/b2$d;->n()Ljava/util/List;

    .line 66
    move-result-object p1

    .line 67
    invoke-direct {v1, v3, p1}, Landroidx/paging/h5;-><init>(ILjava/util/List;)V

    .line 70
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 73
    move-result-object v5

    .line 74
    iget-object p1, p0, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 76
    check-cast p1, Landroidx/paging/b2$d;

    .line 78
    invoke-virtual {p1}, Landroidx/paging/b2$d;->q()I

    .line 81
    move-result v6

    .line 82
    iget-object p1, p0, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 84
    check-cast p1, Landroidx/paging/b2$d;

    .line 86
    invoke-virtual {p1}, Landroidx/paging/b2$d;->p()I

    .line 89
    move-result v7

    .line 90
    iget-object p1, p0, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 92
    check-cast p1, Landroidx/paging/b2$d;

    .line 94
    invoke-virtual {p1}, Landroidx/paging/b2$d;->r()Landroidx/paging/q1;

    .line 97
    move-result-object p1

    .line 98
    if-nez p1, :cond_1

    .line 100
    iget-object p1, p0, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 102
    check-cast p1, Landroidx/paging/b2$d;

    .line 104
    invoke-virtual {p1}, Landroidx/paging/b2$d;->o()Landroidx/paging/q1;

    .line 107
    move-result-object p1

    .line 108
    if-eqz p1, :cond_0

    .line 110
    goto :goto_0

    .line 111
    :cond_0
    move v8, v3

    .line 112
    goto :goto_1

    .line 113
    :cond_1
    :goto_0
    move v8, v2

    .line 114
    :goto_1
    iget-object p1, p0, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 116
    check-cast p1, Landroidx/paging/b2$d;

    .line 118
    invoke-virtual {p1}, Landroidx/paging/b2$d;->r()Landroidx/paging/q1;

    .line 121
    move-result-object v9

    .line 122
    iget-object p1, p0, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 124
    check-cast p1, Landroidx/paging/b2$d;

    .line 126
    invoke-virtual {p1}, Landroidx/paging/b2$d;->o()Landroidx/paging/q1;

    .line 129
    move-result-object v10

    .line 130
    iget-object p1, p0, Landroidx/paging/o3$b$a$a;->d:Landroidx/paging/d3;

    .line 132
    invoke-virtual {p1}, Landroidx/paging/d3;->o()Landroidx/paging/t0;

    .line 135
    move-result-object v11

    .line 136
    iput v2, p0, Landroidx/paging/o3$b$a$a;->a:I

    .line 138
    move-object v12, p0

    .line 139
    invoke-static/range {v4 .. v12}, Landroidx/paging/o3;->k(Landroidx/paging/o3;Ljava/util/List;IIZLandroidx/paging/q1;Landroidx/paging/q1;Landroidx/paging/t0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 142
    move-result-object p1

    .line 143
    move-object v9, v12

    .line 144
    if-ne p1, v0, :cond_16

    .line 146
    goto/16 :goto_a

    .line 148
    :cond_2
    move-object v9, p0

    .line 149
    instance-of v1, p1, Landroidx/paging/b2$b;

    .line 151
    if-eqz v1, :cond_3

    .line 153
    check-cast p1, Landroidx/paging/b2$b;

    .line 155
    invoke-virtual {p1}, Landroidx/paging/b2$b;->o()Landroidx/paging/r1;

    .line 158
    move-result-object p1

    .line 159
    sget-object v1, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 161
    if-ne p1, v1, :cond_3

    .line 163
    iget-object v1, v9, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 165
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 167
    check-cast p1, Landroidx/paging/b2$b;

    .line 169
    invoke-virtual {p1}, Landroidx/paging/b2$b;->q()Ljava/util/List;

    .line 172
    move-result-object v2

    .line 173
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 175
    check-cast p1, Landroidx/paging/b2$b;

    .line 177
    invoke-virtual {p1}, Landroidx/paging/b2$b;->s()I

    .line 180
    move-result v3

    .line 181
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 183
    check-cast p1, Landroidx/paging/b2$b;

    .line 185
    invoke-virtual {p1}, Landroidx/paging/b2$b;->r()I

    .line 188
    move-result v4

    .line 189
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 191
    check-cast p1, Landroidx/paging/b2$b;

    .line 193
    invoke-virtual {p1}, Landroidx/paging/b2$b;->t()Landroidx/paging/q1;

    .line 196
    move-result-object v6

    .line 197
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 199
    check-cast p1, Landroidx/paging/b2$b;

    .line 201
    invoke-virtual {p1}, Landroidx/paging/b2$b;->p()Landroidx/paging/q1;

    .line 204
    move-result-object v7

    .line 205
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->d:Landroidx/paging/d3;

    .line 207
    invoke-virtual {p1}, Landroidx/paging/d3;->o()Landroidx/paging/t0;

    .line 210
    move-result-object v8

    .line 211
    const/4 p1, 0x2

    .line 212
    iput p1, v9, Landroidx/paging/o3$b$a$a;->a:I

    .line 214
    const/4 v5, 0x1

    .line 215
    invoke-static/range {v1 .. v9}, Landroidx/paging/o3;->k(Landroidx/paging/o3;Ljava/util/List;IIZLandroidx/paging/q1;Landroidx/paging/q1;Landroidx/paging/t0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 218
    move-result-object p1

    .line 219
    if-ne p1, v0, :cond_16

    .line 221
    goto/16 :goto_a

    .line 223
    :cond_3
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 225
    instance-of v1, p1, Landroidx/paging/b2$b;

    .line 227
    if-eqz v1, :cond_12

    .line 229
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 231
    invoke-static {p1}, Landroidx/paging/o3;->e(Landroidx/paging/o3;)Lkotlinx/coroutines/flow/i0;

    .line 234
    move-result-object p1

    .line 235
    invoke-interface {p1}, Lkotlinx/coroutines/flow/i0;->getValue()Ljava/lang/Object;

    .line 238
    move-result-object p1

    .line 239
    check-cast p1, Ljava/lang/Boolean;

    .line 241
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 244
    move-result p1

    .line 245
    if-eqz p1, :cond_4

    .line 247
    const/4 p1, 0x3

    .line 248
    iput p1, v9, Landroidx/paging/o3$b$a$a;->a:I

    .line 250
    invoke-static {p0}, Lkotlinx/coroutines/c4;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 253
    move-result-object p1

    .line 254
    if-ne p1, v0, :cond_4

    .line 256
    goto/16 :goto_a

    .line 258
    :cond_4
    :goto_2
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 260
    invoke-static {p1}, Landroidx/paging/o3;->j(Landroidx/paging/o3;)Landroidx/paging/m2;

    .line 263
    move-result-object v1

    .line 264
    iget-object v4, v9, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 266
    invoke-virtual {v1, v4}, Landroidx/paging/m2;->p(Landroidx/paging/b2;)Landroidx/paging/m3;

    .line 269
    move-result-object v1

    .line 270
    const/4 v4, 0x4

    .line 271
    iput v4, v9, Landroidx/paging/o3$b$a$a;->a:I

    .line 273
    invoke-virtual {p1, v1, p0}, Landroidx/paging/o3;->w(Landroidx/paging/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 276
    move-result-object p1

    .line 277
    if-ne p1, v0, :cond_5

    .line 279
    goto/16 :goto_a

    .line 281
    :cond_5
    :goto_3
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 283
    invoke-static {p1}, Landroidx/paging/o3;->c(Landroidx/paging/o3;)Landroidx/paging/x1;

    .line 286
    move-result-object p1

    .line 287
    iget-object v0, v9, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 289
    check-cast v0, Landroidx/paging/b2$b;

    .line 291
    invoke-virtual {v0}, Landroidx/paging/b2$b;->t()Landroidx/paging/q1;

    .line 294
    move-result-object v0

    .line 295
    iget-object v1, v9, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 297
    check-cast v1, Landroidx/paging/b2$b;

    .line 299
    invoke-virtual {v1}, Landroidx/paging/b2$b;->p()Landroidx/paging/q1;

    .line 302
    move-result-object v1

    .line 303
    invoke-virtual {p1, v0, v1}, Landroidx/paging/x1;->h(Landroidx/paging/q1;Landroidx/paging/q1;)V

    .line 306
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 308
    invoke-static {p1}, Landroidx/paging/o3;->c(Landroidx/paging/o3;)Landroidx/paging/x1;

    .line 311
    move-result-object p1

    .line 312
    invoke-virtual {p1}, Landroidx/paging/x1;->f()Lkotlinx/coroutines/flow/x0;

    .line 315
    move-result-object p1

    .line 316
    invoke-interface {p1}, Lkotlinx/coroutines/flow/x0;->getValue()Ljava/lang/Object;

    .line 319
    move-result-object p1

    .line 320
    check-cast p1, Landroidx/paging/t;

    .line 322
    if-eqz p1, :cond_6

    .line 324
    invoke-virtual {p1}, Landroidx/paging/t;->f()Landroidx/paging/q1;

    .line 327
    move-result-object p1

    .line 328
    goto :goto_4

    .line 329
    :cond_6
    const/4 p1, 0x0

    .line 330
    :goto_4
    if-eqz p1, :cond_11

    .line 332
    invoke-virtual {p1}, Landroidx/paging/q1;->j()Landroidx/paging/o1;

    .line 335
    move-result-object v0

    .line 336
    invoke-virtual {v0}, Landroidx/paging/o1;->a()Z

    .line 339
    move-result v0

    .line 340
    invoke-virtual {p1}, Landroidx/paging/q1;->i()Landroidx/paging/o1;

    .line 343
    move-result-object p1

    .line 344
    invoke-virtual {p1}, Landroidx/paging/o1;->a()Z

    .line 347
    move-result p1

    .line 348
    iget-object v1, v9, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 350
    check-cast v1, Landroidx/paging/b2$b;

    .line 352
    invoke-virtual {v1}, Landroidx/paging/b2$b;->o()Landroidx/paging/r1;

    .line 355
    move-result-object v1

    .line 356
    sget-object v4, Landroidx/paging/r1;->PREPEND:Landroidx/paging/r1;

    .line 358
    if-ne v1, v4, :cond_7

    .line 360
    if-nez v0, :cond_8

    .line 362
    :cond_7
    iget-object v0, v9, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 364
    check-cast v0, Landroidx/paging/b2$b;

    .line 366
    invoke-virtual {v0}, Landroidx/paging/b2$b;->o()Landroidx/paging/r1;

    .line 369
    move-result-object v0

    .line 370
    sget-object v1, Landroidx/paging/r1;->APPEND:Landroidx/paging/r1;

    .line 372
    if-ne v0, v1, :cond_9

    .line 374
    if-nez p1, :cond_8

    .line 376
    goto :goto_5

    .line 377
    :cond_8
    move p1, v3

    .line 378
    goto :goto_6

    .line 379
    :cond_9
    :goto_5
    move p1, v2

    .line 380
    :goto_6
    iget-object v0, v9, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 382
    check-cast v0, Landroidx/paging/b2$b;

    .line 384
    invoke-virtual {v0}, Landroidx/paging/b2$b;->q()Ljava/util/List;

    .line 387
    move-result-object v0

    .line 388
    check-cast v0, Ljava/lang/Iterable;

    .line 390
    instance-of v1, v0, Ljava/util/Collection;

    .line 392
    if-eqz v1, :cond_a

    .line 394
    move-object v1, v0

    .line 395
    check-cast v1, Ljava/util/Collection;

    .line 397
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 400
    move-result v1

    .line 401
    if-eqz v1, :cond_a

    .line 403
    goto :goto_7

    .line 404
    :cond_a
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 407
    move-result-object v0

    .line 408
    :cond_b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 411
    move-result v1

    .line 412
    if-eqz v1, :cond_c

    .line 414
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 417
    move-result-object v1

    .line 418
    check-cast v1, Landroidx/paging/h5;

    .line 420
    invoke-virtual {v1}, Landroidx/paging/h5;->g()Ljava/util/List;

    .line 423
    move-result-object v1

    .line 424
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 427
    move-result v1

    .line 428
    if-nez v1, :cond_b

    .line 430
    move v2, v3

    .line 431
    :cond_c
    :goto_7
    if-nez p1, :cond_d

    .line 433
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 435
    invoke-static {p1, v3}, Landroidx/paging/o3;->l(Landroidx/paging/o3;Z)V

    .line 438
    goto/16 :goto_c

    .line 440
    :cond_d
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 442
    invoke-static {p1}, Landroidx/paging/o3;->g(Landroidx/paging/o3;)Z

    .line 445
    move-result p1

    .line 446
    if-nez p1, :cond_e

    .line 448
    if-eqz v2, :cond_16

    .line 450
    :cond_e
    if-nez v2, :cond_10

    .line 452
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 454
    invoke-static {p1}, Landroidx/paging/o3;->f(Landroidx/paging/o3;)I

    .line 457
    move-result p1

    .line 458
    iget-object v0, v9, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 460
    invoke-static {v0}, Landroidx/paging/o3;->j(Landroidx/paging/o3;)Landroidx/paging/m2;

    .line 463
    move-result-object v0

    .line 464
    invoke-virtual {v0}, Landroidx/paging/m2;->c()I

    .line 467
    move-result v0

    .line 468
    if-lt p1, v0, :cond_10

    .line 470
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 472
    invoke-static {p1}, Landroidx/paging/o3;->f(Landroidx/paging/o3;)I

    .line 475
    move-result p1

    .line 476
    iget-object v0, v9, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 478
    invoke-static {v0}, Landroidx/paging/o3;->j(Landroidx/paging/o3;)Landroidx/paging/m2;

    .line 481
    move-result-object v0

    .line 482
    invoke-virtual {v0}, Landroidx/paging/m2;->c()I

    .line 485
    move-result v0

    .line 486
    iget-object v1, v9, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 488
    invoke-static {v1}, Landroidx/paging/o3;->j(Landroidx/paging/o3;)Landroidx/paging/m2;

    .line 491
    move-result-object v1

    .line 492
    invoke-virtual {v1}, Landroidx/paging/m2;->b()I

    .line 495
    move-result v1

    .line 496
    add-int/2addr v1, v0

    .line 497
    if-le p1, v1, :cond_f

    .line 499
    goto :goto_8

    .line 500
    :cond_f
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 502
    invoke-static {p1, v3}, Landroidx/paging/o3;->l(Landroidx/paging/o3;Z)V

    .line 505
    goto/16 :goto_c

    .line 507
    :cond_10
    :goto_8
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 509
    invoke-static {p1}, Landroidx/paging/o3;->d(Landroidx/paging/o3;)Landroidx/paging/t0;

    .line 512
    move-result-object p1

    .line 513
    if-eqz p1, :cond_16

    .line 515
    iget-object v0, v9, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 517
    invoke-static {v0}, Landroidx/paging/o3;->j(Landroidx/paging/o3;)Landroidx/paging/m2;

    .line 520
    move-result-object v0

    .line 521
    iget-object v1, v9, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 523
    invoke-static {v1}, Landroidx/paging/o3;->f(Landroidx/paging/o3;)I

    .line 526
    move-result v1

    .line 527
    invoke-virtual {v0, v1}, Landroidx/paging/m2;->f(I)Landroidx/paging/k5$a;

    .line 530
    move-result-object v0

    .line 531
    invoke-interface {p1, v0}, Landroidx/paging/t0;->a(Landroidx/paging/k5;)V

    .line 534
    goto/16 :goto_c

    .line 536
    :cond_11
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 538
    const-string v0, "PagingDataPresenter.combinedLoadStatesCollection.stateFlow should not hold null CombinedLoadStates after Insert event."

    .line 540
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 543
    throw p1

    .line 544
    :cond_12
    instance-of v1, p1, Landroidx/paging/b2$a;

    .line 546
    if-eqz v1, :cond_15

    .line 548
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 550
    invoke-static {p1}, Landroidx/paging/o3;->e(Landroidx/paging/o3;)Lkotlinx/coroutines/flow/i0;

    .line 553
    move-result-object p1

    .line 554
    invoke-interface {p1}, Lkotlinx/coroutines/flow/i0;->getValue()Ljava/lang/Object;

    .line 557
    move-result-object p1

    .line 558
    check-cast p1, Ljava/lang/Boolean;

    .line 560
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 563
    move-result p1

    .line 564
    if-eqz p1, :cond_13

    .line 566
    const/4 p1, 0x5

    .line 567
    iput p1, v9, Landroidx/paging/o3$b$a$a;->a:I

    .line 569
    invoke-static {p0}, Lkotlinx/coroutines/c4;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 572
    move-result-object p1

    .line 573
    if-ne p1, v0, :cond_13

    .line 575
    goto :goto_a

    .line 576
    :cond_13
    :goto_9
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 578
    invoke-static {p1}, Landroidx/paging/o3;->j(Landroidx/paging/o3;)Landroidx/paging/m2;

    .line 581
    move-result-object v1

    .line 582
    iget-object v2, v9, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 584
    invoke-virtual {v1, v2}, Landroidx/paging/m2;->p(Landroidx/paging/b2;)Landroidx/paging/m3;

    .line 587
    move-result-object v1

    .line 588
    const/4 v2, 0x6

    .line 589
    iput v2, v9, Landroidx/paging/o3$b$a$a;->a:I

    .line 591
    invoke-virtual {p1, v1, p0}, Landroidx/paging/o3;->w(Landroidx/paging/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 594
    move-result-object p1

    .line 595
    if-ne p1, v0, :cond_14

    .line 597
    :goto_a
    return-object v0

    .line 598
    :cond_14
    :goto_b
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 600
    invoke-static {p1}, Landroidx/paging/o3;->c(Landroidx/paging/o3;)Landroidx/paging/x1;

    .line 603
    move-result-object p1

    .line 604
    iget-object v0, v9, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 606
    check-cast v0, Landroidx/paging/b2$a;

    .line 608
    invoke-virtual {v0}, Landroidx/paging/b2$a;->m()Landroidx/paging/r1;

    .line 611
    move-result-object v0

    .line 612
    sget-object v1, Landroidx/paging/o1$c;->b:Landroidx/paging/o1$c$a;

    .line 614
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 617
    invoke-static {}, Landroidx/paging/o1$c;->c()Landroidx/paging/o1$c;

    .line 620
    move-result-object v1

    .line 621
    invoke-virtual {p1, v0, v3, v1}, Landroidx/paging/x1;->i(Landroidx/paging/r1;ZLandroidx/paging/o1;)V

    .line 624
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 626
    invoke-static {p1, v3}, Landroidx/paging/o3;->l(Landroidx/paging/o3;Z)V

    .line 629
    goto :goto_c

    .line 630
    :cond_15
    instance-of p1, p1, Landroidx/paging/b2$c;

    .line 632
    if-eqz p1, :cond_16

    .line 634
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 636
    invoke-static {p1}, Landroidx/paging/o3;->c(Landroidx/paging/o3;)Landroidx/paging/x1;

    .line 639
    move-result-object p1

    .line 640
    iget-object v0, v9, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 642
    check-cast v0, Landroidx/paging/b2$c;

    .line 644
    invoke-virtual {v0}, Landroidx/paging/b2$c;->l()Landroidx/paging/q1;

    .line 647
    move-result-object v0

    .line 648
    iget-object v1, v9, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 650
    check-cast v1, Landroidx/paging/b2$c;

    .line 652
    invoke-virtual {v1}, Landroidx/paging/b2$c;->k()Landroidx/paging/q1;

    .line 655
    move-result-object v1

    .line 656
    invoke-virtual {p1, v0, v1}, Landroidx/paging/x1;->h(Landroidx/paging/q1;Landroidx/paging/q1;)V

    .line 659
    :cond_16
    :goto_c
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->b:Landroidx/paging/b2;

    .line 661
    instance-of v0, p1, Landroidx/paging/b2$b;

    .line 663
    if-nez v0, :cond_17

    .line 665
    instance-of v0, p1, Landroidx/paging/b2$a;

    .line 667
    if-nez v0, :cond_17

    .line 669
    instance-of p1, p1, Landroidx/paging/b2$d;

    .line 671
    if-eqz p1, :cond_18

    .line 673
    :cond_17
    iget-object p1, v9, Landroidx/paging/o3$b$a$a;->c:Landroidx/paging/o3;

    .line 675
    invoke-static {p1}, Landroidx/paging/o3;->i(Landroidx/paging/o3;)Lh3/c;

    .line 678
    move-result-object p1

    .line 679
    invoke-virtual {p1}, Lh3/c;->iterator()Ljava/util/Iterator;

    .line 682
    move-result-object p1

    .line 683
    :goto_d
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 686
    move-result v0

    .line 687
    if-eqz v0, :cond_18

    .line 689
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 692
    move-result-object v0

    .line 693
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 695
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 698
    goto :goto_d

    .line 699
    :cond_18
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 701
    return-object p1

    .line 7
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1, p2}, Landroidx/paging/o3$b$a$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/paging/o3$b$a$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/paging/o3$b$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
