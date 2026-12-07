.class final Landroidx/compose/foundation/style/e$a;
.super Ljava/lang/Object;
.source "StyleState.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/style/e;->j(Landroidx/compose/foundation/interaction/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    value = "SMAP\nStyleState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleState.kt\nandroidx/compose/foundation/style/MutableStyleState$processInteractions$2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,685:1\n216#2,2:686\n*S KotlinDebug\n*F\n+ 1 StyleState.kt\nandroidx/compose/foundation/style/MutableStyleState$processInteractions$2\n*L\n625#1:686,2\n*E\n"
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
        "SMAP\nStyleState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleState.kt\nandroidx/compose/foundation/style/MutableStyleState$processInteractions$2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,685:1\n216#2,2:686\n*S KotlinDebug\n*F\n+ 1 StyleState.kt\nandroidx/compose/foundation/style/MutableStyleState$processInteractions$2\n*L\n625#1:686,2\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/foundation/style/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/style/d<",
            "Landroidx/compose/foundation/interaction/l$b;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/compose/foundation/style/e;

.field final synthetic c:Landroidx/compose/foundation/style/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/style/d<",
            "Landroidx/compose/foundation/interaction/e$a;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/compose/foundation/style/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/style/d<",
            "Landroidx/compose/foundation/interaction/c$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/foundation/style/d;Landroidx/compose/foundation/style/e;Landroidx/compose/foundation/style/d;Landroidx/compose/foundation/style/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/style/d<",
            "Landroidx/compose/foundation/interaction/l$b;",
            ">;",
            "Landroidx/compose/foundation/style/e;",
            "Landroidx/compose/foundation/style/d<",
            "Landroidx/compose/foundation/interaction/e$a;",
            ">;",
            "Landroidx/compose/foundation/style/d<",
            "Landroidx/compose/foundation/interaction/c$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/style/e$a;->a:Landroidx/compose/foundation/style/d;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/style/e$a;->b:Landroidx/compose/foundation/style/e;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/style/e$a;->c:Landroidx/compose/foundation/style/d;

    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/style/e$a;->d:Landroidx/compose/foundation/style/d;

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/interaction/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/compose/foundation/style/e$a$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/compose/foundation/style/e$a$a;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/style/e$a$a;->f:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/style/e$a$a;->f:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/style/e$a$a;

    .line 22
    invoke-direct {v0, p0, p2}, Landroidx/compose/foundation/style/e$a$a;-><init>(Landroidx/compose/foundation/style/e$a;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/compose/foundation/style/e$a$a;->d:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/style/e$a$a;->f:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget-object p1, v0, Landroidx/compose/foundation/style/e$a$a;->c:Ljava/lang/Object;

    .line 38
    check-cast p1, Ljava/util/Iterator;

    .line 40
    iget-object v2, v0, Landroidx/compose/foundation/style/e$a$a;->b:Ljava/lang/Object;

    .line 42
    check-cast v2, Landroidx/compose/foundation/style/e;

    .line 44
    iget-object v4, v0, Landroidx/compose/foundation/style/e$a$a;->a:Ljava/lang/Object;

    .line 46
    check-cast v4, Landroidx/compose/foundation/interaction/g;

    .line 48
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 51
    move-object p2, v4

    .line 52
    goto/16 :goto_1

    .line 54
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 56
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 58
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    throw p1

    .line 62
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 65
    instance-of p2, p1, Landroidx/compose/foundation/interaction/l$b;

    .line 67
    if-eqz p2, :cond_3

    .line 69
    iget-object p2, p0, Landroidx/compose/foundation/style/e$a;->a:Landroidx/compose/foundation/style/d;

    .line 71
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/style/d;->a(Landroidx/compose/foundation/interaction/g;)V

    .line 74
    iget-object p1, p0, Landroidx/compose/foundation/style/e$a;->b:Landroidx/compose/foundation/style/e;

    .line 76
    invoke-virtual {p1, v3}, Landroidx/compose/foundation/style/e;->w(Z)V

    .line 79
    goto/16 :goto_2

    .line 81
    :cond_3
    instance-of p2, p1, Landroidx/compose/foundation/interaction/l$c;

    .line 83
    if-eqz p2, :cond_4

    .line 85
    iget-object p2, p0, Landroidx/compose/foundation/style/e$a;->a:Landroidx/compose/foundation/style/d;

    .line 87
    check-cast p1, Landroidx/compose/foundation/interaction/l$c;

    .line 89
    invoke-virtual {p1}, Landroidx/compose/foundation/interaction/l$c;->a()Landroidx/compose/foundation/interaction/l$b;

    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/style/d;->c(Landroidx/compose/foundation/interaction/g;)V

    .line 96
    iget-object p1, p0, Landroidx/compose/foundation/style/e$a;->b:Landroidx/compose/foundation/style/e;

    .line 98
    iget-object p2, p0, Landroidx/compose/foundation/style/e$a;->a:Landroidx/compose/foundation/style/d;

    .line 100
    invoke-virtual {p2}, Landroidx/compose/foundation/style/d;->b()Z

    .line 103
    move-result p2

    .line 104
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/style/e;->w(Z)V

    .line 107
    goto/16 :goto_2

    .line 109
    :cond_4
    instance-of p2, p1, Landroidx/compose/foundation/interaction/l$a;

    .line 111
    if-eqz p2, :cond_5

    .line 113
    iget-object p2, p0, Landroidx/compose/foundation/style/e$a;->a:Landroidx/compose/foundation/style/d;

    .line 115
    check-cast p1, Landroidx/compose/foundation/interaction/l$a;

    .line 117
    invoke-virtual {p1}, Landroidx/compose/foundation/interaction/l$a;->a()Landroidx/compose/foundation/interaction/l$b;

    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/style/d;->c(Landroidx/compose/foundation/interaction/g;)V

    .line 124
    iget-object p1, p0, Landroidx/compose/foundation/style/e$a;->b:Landroidx/compose/foundation/style/e;

    .line 126
    iget-object p2, p0, Landroidx/compose/foundation/style/e$a;->a:Landroidx/compose/foundation/style/d;

    .line 128
    invoke-virtual {p2}, Landroidx/compose/foundation/style/d;->b()Z

    .line 131
    move-result p2

    .line 132
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/style/e;->w(Z)V

    .line 135
    goto/16 :goto_2

    .line 137
    :cond_5
    instance-of p2, p1, Landroidx/compose/foundation/interaction/e$a;

    .line 139
    if-eqz p2, :cond_6

    .line 141
    iget-object p2, p0, Landroidx/compose/foundation/style/e$a;->c:Landroidx/compose/foundation/style/d;

    .line 143
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/style/d;->a(Landroidx/compose/foundation/interaction/g;)V

    .line 146
    iget-object p1, p0, Landroidx/compose/foundation/style/e$a;->b:Landroidx/compose/foundation/style/e;

    .line 148
    invoke-virtual {p1, v3}, Landroidx/compose/foundation/style/e;->u(Z)V

    .line 151
    goto/16 :goto_2

    .line 153
    :cond_6
    instance-of p2, p1, Landroidx/compose/foundation/interaction/e$b;

    .line 155
    if-eqz p2, :cond_7

    .line 157
    iget-object p2, p0, Landroidx/compose/foundation/style/e$a;->c:Landroidx/compose/foundation/style/d;

    .line 159
    check-cast p1, Landroidx/compose/foundation/interaction/e$b;

    .line 161
    invoke-virtual {p1}, Landroidx/compose/foundation/interaction/e$b;->a()Landroidx/compose/foundation/interaction/e$a;

    .line 164
    move-result-object p1

    .line 165
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/style/d;->c(Landroidx/compose/foundation/interaction/g;)V

    .line 168
    iget-object p1, p0, Landroidx/compose/foundation/style/e$a;->b:Landroidx/compose/foundation/style/e;

    .line 170
    iget-object p2, p0, Landroidx/compose/foundation/style/e$a;->c:Landroidx/compose/foundation/style/d;

    .line 172
    invoke-virtual {p2}, Landroidx/compose/foundation/style/d;->b()Z

    .line 175
    move-result p2

    .line 176
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/style/e;->u(Z)V

    .line 179
    goto :goto_2

    .line 180
    :cond_7
    instance-of p2, p1, Landroidx/compose/foundation/interaction/c$a;

    .line 182
    if-eqz p2, :cond_8

    .line 184
    iget-object p2, p0, Landroidx/compose/foundation/style/e$a;->d:Landroidx/compose/foundation/style/d;

    .line 186
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/style/d;->a(Landroidx/compose/foundation/interaction/g;)V

    .line 189
    iget-object p1, p0, Landroidx/compose/foundation/style/e$a;->b:Landroidx/compose/foundation/style/e;

    .line 191
    invoke-virtual {p1, v3}, Landroidx/compose/foundation/style/e;->t(Z)V

    .line 194
    goto :goto_2

    .line 195
    :cond_8
    instance-of p2, p1, Landroidx/compose/foundation/interaction/c$b;

    .line 197
    if-eqz p2, :cond_9

    .line 199
    iget-object p2, p0, Landroidx/compose/foundation/style/e$a;->d:Landroidx/compose/foundation/style/d;

    .line 201
    check-cast p1, Landroidx/compose/foundation/interaction/c$b;

    .line 203
    invoke-virtual {p1}, Landroidx/compose/foundation/interaction/c$b;->a()Landroidx/compose/foundation/interaction/c$a;

    .line 206
    move-result-object p1

    .line 207
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/style/d;->c(Landroidx/compose/foundation/interaction/g;)V

    .line 210
    iget-object p1, p0, Landroidx/compose/foundation/style/e$a;->b:Landroidx/compose/foundation/style/e;

    .line 212
    iget-object p2, p0, Landroidx/compose/foundation/style/e$a;->d:Landroidx/compose/foundation/style/d;

    .line 214
    invoke-virtual {p2}, Landroidx/compose/foundation/style/d;->b()Z

    .line 217
    move-result p2

    .line 218
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/style/e;->t(Z)V

    .line 221
    goto :goto_2

    .line 222
    :cond_9
    iget-object p2, p0, Landroidx/compose/foundation/style/e$a;->b:Landroidx/compose/foundation/style/e;

    .line 224
    invoke-virtual {p2}, Landroidx/compose/foundation/style/e;->k()Landroidx/compose/runtime/snapshots/k0;

    .line 227
    move-result-object p2

    .line 228
    iget-object v2, p0, Landroidx/compose/foundation/style/e$a;->b:Landroidx/compose/foundation/style/e;

    .line 230
    invoke-virtual {p2}, Landroidx/compose/runtime/snapshots/k0;->entrySet()Ljava/util/Set;

    .line 233
    move-result-object p2

    .line 234
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 237
    move-result-object p2

    .line 238
    move-object v5, p2

    .line 239
    move-object p2, p1

    .line 240
    move-object p1, v5

    .line 241
    :cond_a
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 244
    move-result v4

    .line 245
    if-eqz v4, :cond_b

    .line 247
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 250
    move-result-object v4

    .line 251
    check-cast v4, Ljava/util/Map$Entry;

    .line 253
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 256
    move-result-object v4

    .line 257
    check-cast v4, Landroidx/compose/foundation/style/d0;

    .line 259
    iput-object p2, v0, Landroidx/compose/foundation/style/e$a$a;->a:Ljava/lang/Object;

    .line 261
    iput-object v2, v0, Landroidx/compose/foundation/style/e$a$a;->b:Ljava/lang/Object;

    .line 263
    iput-object p1, v0, Landroidx/compose/foundation/style/e$a$a;->c:Ljava/lang/Object;

    .line 265
    iput v3, v0, Landroidx/compose/foundation/style/e$a$a;->f:I

    .line 267
    invoke-virtual {v4, p2, v2, v0}, Landroidx/compose/foundation/style/d0;->j(Landroidx/compose/foundation/interaction/g;Landroidx/compose/foundation/style/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 270
    move-result-object v4

    .line 271
    if-ne v4, v1, :cond_a

    .line 273
    return-object v1

    .line 274
    :cond_b
    :goto_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 276
    return-object p1
.end method

.method public bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/interaction/g;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/style/e$a;->a(Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
