.class final Landroidx/compose/material/em$c;
.super Ljava/lang/Object;
.source "Swipeable.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/em;->m(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lkotlinx/coroutines/flow/j;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableState$animateTo$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,881:1\n1#2:882\n490#3,7:883\n*S KotlinDebug\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableState$animateTo$2\n*L\n334#1:883,7\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableState$animateTo$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,881:1\n1#2:882\n490#3,7:883\n*S KotlinDebug\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableState$animateTo$2\n*L\n334#1:883,7\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/compose/material/em;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/material/em<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic c:Landroidx/compose/animation/core/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Ljava/lang/Object;Landroidx/compose/material/em;Landroidx/compose/animation/core/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Landroidx/compose/material/em<",
            "TT;>;",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material/em$c;->a:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, Landroidx/compose/material/em$c;->b:Landroidx/compose/material/em;

    .line 5
    iput-object p3, p0, Landroidx/compose/material/em$c;->c:Landroidx/compose/animation/core/n;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Float;",
            "+TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/compose/material/em$c$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/compose/material/em$c$a;

    .line 8
    iget v1, v0, Landroidx/compose/material/em$c$a;->d:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/material/em$c$a;->d:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/material/em$c$a;

    .line 22
    invoke-direct {v0, p0, p2}, Landroidx/compose/material/em$c$a;-><init>(Landroidx/compose/material/em$c;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/compose/material/em$c$a;->b:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/material/em$c$a;->d:I

    .line 31
    const/high16 v3, 0x3f000000    # 0.5f

    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 36
    if-ne v2, v4, :cond_1

    .line 38
    iget-object p1, v0, Landroidx/compose/material/em$c$a;->a:Ljava/lang/Object;

    .line 40
    check-cast p1, Ljava/util/Map;

    .line 42
    :try_start_0
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    goto :goto_1

    .line 46
    :catchall_0
    move-exception p2

    .line 47
    goto/16 :goto_3

    .line 49
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 51
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    throw p1

    .line 57
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 60
    :try_start_1
    iget-object p2, p0, Landroidx/compose/material/em$c;->a:Ljava/lang/Object;

    .line 62
    invoke-static {p1, p2}, Landroidx/compose/material/xl;->i(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;

    .line 65
    move-result-object p2

    .line 66
    if-eqz p2, :cond_7

    .line 68
    iget-object v2, p0, Landroidx/compose/material/em$c;->b:Landroidx/compose/material/em;

    .line 70
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 73
    move-result p2

    .line 74
    iget-object v5, p0, Landroidx/compose/material/em$c;->c:Landroidx/compose/animation/core/n;

    .line 76
    iput-object p1, v0, Landroidx/compose/material/em$c$a;->a:Ljava/lang/Object;

    .line 78
    iput v4, v0, Landroidx/compose/material/em$c$a;->d:I

    .line 80
    invoke-static {v2, p2, v5, v0}, Landroidx/compose/material/em;->f(Landroidx/compose/material/em;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 83
    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 84
    if-ne p2, v1, :cond_3

    .line 86
    return-object v1

    .line 87
    :cond_3
    :goto_1
    iget-object p2, p0, Landroidx/compose/material/em$c;->b:Landroidx/compose/material/em;

    .line 89
    invoke-static {p2}, Landroidx/compose/material/em;->g(Landroidx/compose/material/em;)Landroidx/compose/runtime/b5;

    .line 92
    move-result-object p2

    .line 93
    invoke-interface {p2}, Landroidx/compose/runtime/b5;->d()F

    .line 96
    move-result p2

    .line 97
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 99
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 102
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 105
    move-result-object p1

    .line 106
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 109
    move-result-object p1

    .line 110
    :cond_4
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 113
    move-result v1

    .line 114
    if-eqz v1, :cond_5

    .line 116
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 119
    move-result-object v1

    .line 120
    check-cast v1, Ljava/util/Map$Entry;

    .line 122
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 125
    move-result-object v2

    .line 126
    check-cast v2, Ljava/lang/Number;

    .line 128
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 131
    move-result v2

    .line 132
    sub-float/2addr v2, p2

    .line 133
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 136
    move-result v2

    .line 137
    cmpg-float v2, v2, v3

    .line 139
    if-gez v2, :cond_4

    .line 141
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 144
    move-result-object v2

    .line 145
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {v0, v2, v1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    goto :goto_2

    .line 153
    :cond_5
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 156
    move-result-object p1

    .line 157
    check-cast p1, Ljava/lang/Iterable;

    .line 159
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->J2(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 162
    move-result-object p1

    .line 163
    if-nez p1, :cond_6

    .line 165
    iget-object p1, p0, Landroidx/compose/material/em$c;->b:Landroidx/compose/material/em;

    .line 167
    invoke-virtual {p1}, Landroidx/compose/material/em;->t()Ljava/lang/Object;

    .line 170
    move-result-object p1

    .line 171
    :cond_6
    iget-object p2, p0, Landroidx/compose/material/em$c;->b:Landroidx/compose/material/em;

    .line 173
    invoke-static {p2, p1}, Landroidx/compose/material/em;->j(Landroidx/compose/material/em;Ljava/lang/Object;)V

    .line 176
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 178
    return-object p1

    .line 179
    :cond_7
    :try_start_2
    const-string p2, "The target value must have an associated anchor."

    .line 181
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 183
    invoke-direct {v0, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 186
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 187
    :goto_3
    iget-object v0, p0, Landroidx/compose/material/em$c;->b:Landroidx/compose/material/em;

    .line 189
    invoke-static {v0}, Landroidx/compose/material/em;->g(Landroidx/compose/material/em;)Landroidx/compose/runtime/b5;

    .line 192
    move-result-object v0

    .line 193
    invoke-interface {v0}, Landroidx/compose/runtime/b5;->d()F

    .line 196
    move-result v0

    .line 197
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 199
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 202
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 205
    move-result-object p1

    .line 206
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 209
    move-result-object p1

    .line 210
    :cond_8
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 213
    move-result v2

    .line 214
    if-eqz v2, :cond_9

    .line 216
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 219
    move-result-object v2

    .line 220
    check-cast v2, Ljava/util/Map$Entry;

    .line 222
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 225
    move-result-object v4

    .line 226
    check-cast v4, Ljava/lang/Number;

    .line 228
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 231
    move-result v4

    .line 232
    sub-float/2addr v4, v0

    .line 233
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 236
    move-result v4

    .line 237
    cmpg-float v4, v4, v3

    .line 239
    if-gez v4, :cond_8

    .line 241
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 244
    move-result-object v4

    .line 245
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 248
    move-result-object v2

    .line 249
    invoke-virtual {v1, v4, v2}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 252
    goto :goto_4

    .line 253
    :cond_9
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 256
    move-result-object p1

    .line 257
    check-cast p1, Ljava/lang/Iterable;

    .line 259
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->J2(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 262
    move-result-object p1

    .line 263
    if-nez p1, :cond_a

    .line 265
    iget-object p1, p0, Landroidx/compose/material/em$c;->b:Landroidx/compose/material/em;

    .line 267
    invoke-virtual {p1}, Landroidx/compose/material/em;->t()Ljava/lang/Object;

    .line 270
    move-result-object p1

    .line 271
    :cond_a
    iget-object v0, p0, Landroidx/compose/material/em$c;->b:Landroidx/compose/material/em;

    .line 273
    invoke-static {v0, p1}, Landroidx/compose/material/em;->j(Landroidx/compose/material/em;Ljava/lang/Object;)V

    .line 276
    throw p2
.end method

.method public bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Ljava/util/Map;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material/em$c;->a(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
