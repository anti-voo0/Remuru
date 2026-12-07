.class public final Landroidx/compose/foundation/text/selection/y1;
.super Ljava/lang/Object;
.source "SelectionGestures.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSelectionGestures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,362:1\n35#2,5:363\n35#2,5:368\n35#2,5:373\n35#2,5:378\n88#2:383\n35#2,5:384\n89#2:389\n*S KotlinDebug\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt\n*L\n151#1:363,5\n239#1:368,5\n274#1:373,5\n302#1:378,5\n341#1:383\n341#1:384,5\n341#1:389\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u001a\'\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a$\u0010\u000c\u001a\u00020\u0003*\u00020\u00072\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0080@\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a$\u0010\u0012\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0080@\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u001a,\u0010\u0016\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001a,\u0010\u001b\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00082\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0010H\u0080@\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001a\u0014\u0010\u001d\u001a\u00020\u0010*\u00020\u000eH\u0082@\u00a2\u0006\u0004\u0008\u001d\u0010\u001e\u001a\'\u0010$\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008$\u0010%\"\u0014\u0010(\u001a\u00020\u00148\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008&\u0010\'\u00a8\u0006)"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "Lkotlin/Function1;",
        "",
        "",
        "updateTouchMode",
        "r",
        "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/input/pointer/n0;",
        "Landroidx/compose/foundation/text/selection/v;",
        "mouseSelectionObserver",
        "Landroidx/compose/foundation/text/r6;",
        "textDragObserver",
        "i",
        "(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/selection/v;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/ui/input/pointer/c;",
        "observer",
        "Landroidx/compose/ui/input/pointer/s;",
        "downEvent",
        "n",
        "(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/foundation/text/r6;Landroidx/compose/ui/input/pointer/s;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "clicks",
        "p",
        "(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/foundation/text/r6;Landroidx/compose/ui/input/pointer/s;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/foundation/text/selection/o;",
        "clicksCounter",
        "down",
        "k",
        "(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/foundation/text/selection/v;Landroidx/compose/foundation/text/selection/o;Landroidx/compose/ui/input/pointer/s;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "h",
        "(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/ui/platform/l5;",
        "viewConfiguration",
        "Landroidx/compose/ui/input/pointer/f0;",
        "change1",
        "change2",
        "j",
        "(Landroidx/compose/ui/platform/l5;Landroidx/compose/ui/input/pointer/f0;Landroidx/compose/ui/input/pointer/f0;)Z",
        "a",
        "I",
        "STATIC_KEY",
        "foundation"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSelectionGestures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,362:1\n35#2,5:363\n35#2,5:368\n35#2,5:373\n35#2,5:378\n88#2:383\n35#2,5:384\n89#2:389\n*S KotlinDebug\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt\n*L\n151#1:363,5\n239#1:368,5\n274#1:373,5\n302#1:378,5\n341#1:383\n341#1:384,5\n341#1:389\n*E\n"
    }
.end annotation


# static fields
.field private static final a:I = 0x845fed


# direct methods
.method public static synthetic a(Landroidx/compose/foundation/text/selection/v;Landroidx/compose/ui/input/pointer/f0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/selection/y1;->l(Landroidx/compose/foundation/text/selection/v;Landroidx/compose/ui/input/pointer/f0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/foundation/text/r6;Landroidx/compose/ui/input/pointer/f0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/selection/y1;->o(Landroidx/compose/foundation/text/r6;Landroidx/compose/ui/input/pointer/f0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/foundation/text/selection/v;Landroidx/compose/foundation/text/selection/c1;Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/compose/ui/input/pointer/f0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/text/selection/y1;->m(Landroidx/compose/foundation/text/selection/v;Landroidx/compose/foundation/text/selection/c1;Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/compose/ui/input/pointer/f0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/foundation/text/r6;Landroidx/compose/ui/input/pointer/f0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/selection/y1;->q(Landroidx/compose/foundation/text/r6;Landroidx/compose/ui/input/pointer/f0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/selection/y1;->h(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic f(Landroidx/compose/ui/platform/l5;Landroidx/compose/ui/input/pointer/f0;Landroidx/compose/ui/input/pointer/f0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/selection/y1;->j(Landroidx/compose/ui/platform/l5;Landroidx/compose/ui/input/pointer/f0;Landroidx/compose/ui/input/pointer/f0;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic g(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/foundation/text/r6;Landroidx/compose/ui/input/pointer/s;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/selection/y1;->p(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/foundation/text/r6;Landroidx/compose/ui/input/pointer/s;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final h(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/c;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/input/pointer/s;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/foundation/text/selection/y1$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/compose/foundation/text/selection/y1$a;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/text/selection/y1$a;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/text/selection/y1$a;->c:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/text/selection/y1$a;

    .line 22
    invoke-direct {v0, p1}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/compose/foundation/text/selection/y1$a;->b:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/text/selection/y1$a;->c:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget-object p0, v0, Landroidx/compose/foundation/text/selection/y1$a;->a:Ljava/lang/Object;

    .line 38
    check-cast p0, Landroidx/compose/ui/input/pointer/c;

    .line 40
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 43
    goto :goto_2

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 55
    :goto_1
    sget-object p1, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 57
    iput-object p0, v0, Landroidx/compose/foundation/text/selection/y1$a;->a:Ljava/lang/Object;

    .line 59
    iput v3, v0, Landroidx/compose/foundation/text/selection/y1$a;->c:I

    .line 61
    invoke-interface {p0, p1, v0}, Landroidx/compose/ui/input/pointer/c;->W8(Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 64
    move-result-object p1

    .line 65
    if-ne p1, v1, :cond_3

    .line 67
    return-object v1

    .line 68
    :cond_3
    :goto_2
    check-cast p1, Landroidx/compose/ui/input/pointer/s;

    .line 70
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 73
    move-result-object v2

    .line 74
    move-object v4, v2

    .line 75
    check-cast v4, Ljava/util/Collection;

    .line 77
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 80
    move-result v4

    .line 81
    const/4 v5, 0x0

    .line 82
    :goto_3
    if-ge v5, v4, :cond_5

    .line 84
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 87
    move-result-object v6

    .line 88
    check-cast v6, Landroidx/compose/ui/input/pointer/f0;

    .line 90
    invoke-static {v6}, Landroidx/compose/ui/input/pointer/t;->b(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 93
    move-result v6

    .line 94
    if-nez v6, :cond_4

    .line 96
    goto :goto_1

    .line 97
    :cond_4
    add-int/lit8 v5, v5, 0x1

    .line 99
    goto :goto_3

    .line 100
    :cond_5
    return-object p1
.end method

.method public static final i(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/selection/v;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .param p0    # Landroidx/compose/ui/input/pointer/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/text/selection/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/text/r6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/n0;",
            "Landroidx/compose/foundation/text/selection/v;",
            "Landroidx/compose/foundation/text/r6;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/selection/o;

    .line 3
    invoke-interface {p0}, Landroidx/compose/ui/input/pointer/n0;->c()Landroidx/compose/ui/platform/l5;

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroidx/compose/foundation/text/selection/o;-><init>(Landroidx/compose/ui/platform/l5;)V

    .line 10
    new-instance v1, Landroidx/compose/foundation/text/selection/y1$b;

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, v0, p1, p2, v2}, Landroidx/compose/foundation/text/selection/y1$b;-><init>(Landroidx/compose/foundation/text/selection/o;Landroidx/compose/foundation/text/selection/v;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)V

    .line 16
    invoke-static {p0, v1, p3}, Landroidx/compose/foundation/gestures/z2;->e(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 19
    move-result-object p0

    .line 20
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 22
    if-ne p0, p1, :cond_0

    .line 24
    return-object p0

    .line 25
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    return-object p0
.end method

.method private static final j(Landroidx/compose/ui/platform/l5;Landroidx/compose/ui/input/pointer/f0;Landroidx/compose/ui/input/pointer/f0;)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->G()I

    .line 4
    move-result v0

    .line 5
    invoke-static {p0, v0}, Landroidx/compose/foundation/gestures/x1;->r0(Landroidx/compose/ui/platform/l5;I)F

    .line 8
    move-result p0

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 12
    move-result-wide v0

    .line 13
    invoke-virtual {p2}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 16
    move-result-wide p1

    .line 17
    invoke-static {v0, v1, p1, p2}, Lo0/g;->v(JJ)J

    .line 20
    move-result-wide p1

    .line 21
    invoke-static {p1, p2}, Lo0/g;->m(J)F

    .line 24
    move-result p1

    .line 25
    cmpg-float p0, p1, p0

    .line 27
    if-gez p0, :cond_0

    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method public static final k(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/foundation/text/selection/v;Landroidx/compose/foundation/text/selection/o;Landroidx/compose/ui/input/pointer/s;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .param p0    # Landroidx/compose/ui/input/pointer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/text/selection/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/text/selection/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/c;",
            "Landroidx/compose/foundation/text/selection/v;",
            "Landroidx/compose/foundation/text/selection/o;",
            "Landroidx/compose/ui/input/pointer/s;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p4, Landroidx/compose/foundation/text/selection/y1$c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Landroidx/compose/foundation/text/selection/y1$c;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/text/selection/y1$c;->e:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/text/selection/y1$c;->e:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/text/selection/y1$c;

    .line 22
    invoke-direct {v0, p4}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p4, v0, Landroidx/compose/foundation/text/selection/y1$c;->d:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/text/selection/y1$c;->e:I

    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 36
    if-eq v2, v5, :cond_2

    .line 38
    if-ne v2, v3, :cond_1

    .line 40
    iget-object p0, v0, Landroidx/compose/foundation/text/selection/y1$c;->c:Ljava/lang/Object;

    .line 42
    check-cast p0, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 44
    iget-object p1, v0, Landroidx/compose/foundation/text/selection/y1$c;->b:Ljava/lang/Object;

    .line 46
    check-cast p1, Landroidx/compose/foundation/text/selection/v;

    .line 48
    iget-object p2, v0, Landroidx/compose/foundation/text/selection/y1$c;->a:Ljava/lang/Object;

    .line 50
    check-cast p2, Landroidx/compose/ui/input/pointer/c;

    .line 52
    :try_start_0
    invoke-static {p4}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    goto/16 :goto_6

    .line 57
    :catchall_0
    move-exception p0

    .line 58
    goto/16 :goto_8

    .line 60
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 62
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 64
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    throw p0

    .line 68
    :cond_2
    iget-object p0, v0, Landroidx/compose/foundation/text/selection/y1$c;->b:Ljava/lang/Object;

    .line 70
    move-object p1, p0

    .line 71
    check-cast p1, Landroidx/compose/foundation/text/selection/v;

    .line 73
    iget-object p0, v0, Landroidx/compose/foundation/text/selection/y1$c;->a:Ljava/lang/Object;

    .line 75
    check-cast p0, Landroidx/compose/ui/input/pointer/c;

    .line 77
    :try_start_1
    invoke-static {p4}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 80
    goto :goto_1

    .line 81
    :catchall_1
    move-exception p0

    .line 82
    goto :goto_3

    .line 83
    :cond_3
    invoke-static {p4}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 86
    invoke-virtual {p3}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 89
    move-result-object p4

    .line 90
    invoke-interface {p4, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 93
    move-result-object p4

    .line 94
    check-cast p4, Landroidx/compose/ui/input/pointer/f0;

    .line 96
    invoke-virtual {p3}, Landroidx/compose/ui/input/pointer/s;->h()I

    .line 99
    move-result p3

    .line 100
    invoke-static {p3}, Landroidx/compose/ui/input/pointer/x;->r(I)Z

    .line 103
    move-result p3

    .line 104
    if-eqz p3, :cond_7

    .line 106
    invoke-virtual {p4}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 109
    move-result-wide p2

    .line 110
    invoke-interface {p1, p2, p3}, Landroidx/compose/foundation/text/selection/v;->e(J)Z

    .line 113
    move-result p2

    .line 114
    if-eqz p2, :cond_d

    .line 116
    :try_start_2
    invoke-virtual {p4}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 119
    invoke-virtual {p4}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 122
    move-result-wide p2

    .line 123
    new-instance p4, Landroidx/compose/foundation/text/selection/u1;

    .line 125
    invoke-direct {p4, p1}, Landroidx/compose/foundation/text/selection/u1;-><init>(Landroidx/compose/foundation/text/selection/v;)V

    .line 128
    iput-object p0, v0, Landroidx/compose/foundation/text/selection/y1$c;->a:Ljava/lang/Object;

    .line 130
    iput-object p1, v0, Landroidx/compose/foundation/text/selection/y1$c;->b:Ljava/lang/Object;

    .line 132
    iput v5, v0, Landroidx/compose/foundation/text/selection/y1$c;->e:I

    .line 134
    invoke-static {p0, p2, p3, p4, v0}, Landroidx/compose/foundation/gestures/x1;->o0(Landroidx/compose/ui/input/pointer/c;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 137
    move-result-object p4

    .line 138
    if-ne p4, v1, :cond_4

    .line 140
    goto/16 :goto_5

    .line 142
    :cond_4
    :goto_1
    check-cast p4, Ljava/lang/Boolean;

    .line 144
    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 147
    move-result p2

    .line 148
    if-eqz p2, :cond_6

    .line 150
    invoke-interface {p0}, Landroidx/compose/ui/input/pointer/c;->Z8()Landroidx/compose/ui/input/pointer/s;

    .line 153
    move-result-object p0

    .line 154
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 157
    move-result-object p0

    .line 158
    move-object p2, p0

    .line 159
    check-cast p2, Ljava/util/Collection;

    .line 161
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 164
    move-result p2

    .line 165
    :goto_2
    if-ge v4, p2, :cond_6

    .line 167
    invoke-interface {p0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 170
    move-result-object p3

    .line 171
    check-cast p3, Landroidx/compose/ui/input/pointer/f0;

    .line 173
    invoke-static {p3}, Landroidx/compose/ui/input/pointer/t;->d(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 176
    move-result p4

    .line 177
    if-eqz p4, :cond_5

    .line 179
    invoke-virtual {p3}, Landroidx/compose/ui/input/pointer/f0;->a()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 182
    :cond_5
    add-int/lit8 v4, v4, 0x1

    .line 184
    goto :goto_2

    .line 185
    :cond_6
    invoke-interface {p1}, Landroidx/compose/foundation/text/selection/v;->c()V

    .line 188
    goto/16 :goto_9

    .line 190
    :goto_3
    invoke-interface {p1}, Landroidx/compose/foundation/text/selection/v;->c()V

    .line 193
    throw p0

    .line 194
    :cond_7
    invoke-virtual {p2}, Landroidx/compose/foundation/text/selection/o;->a()I

    .line 197
    move-result p3

    .line 198
    if-eq p3, v5, :cond_9

    .line 200
    if-eq p3, v3, :cond_8

    .line 202
    sget-object p3, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 204
    invoke-virtual {p3}, Landroidx/compose/foundation/text/selection/c1$a;->n()Landroidx/compose/foundation/text/selection/c1;

    .line 207
    move-result-object p3

    .line 208
    goto :goto_4

    .line 209
    :cond_8
    sget-object p3, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 211
    invoke-virtual {p3}, Landroidx/compose/foundation/text/selection/c1$a;->o()Landroidx/compose/foundation/text/selection/c1;

    .line 214
    move-result-object p3

    .line 215
    goto :goto_4

    .line 216
    :cond_9
    sget-object p3, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 218
    invoke-virtual {p3}, Landroidx/compose/foundation/text/selection/c1$a;->m()Landroidx/compose/foundation/text/selection/c1;

    .line 221
    move-result-object p3

    .line 222
    :goto_4
    invoke-virtual {p4}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 225
    move-result-wide v6

    .line 226
    invoke-virtual {p2}, Landroidx/compose/foundation/text/selection/o;->a()I

    .line 229
    move-result p2

    .line 230
    invoke-interface {p1, v6, v7, p3, p2}, Landroidx/compose/foundation/text/selection/v;->b(JLandroidx/compose/foundation/text/selection/c1;I)Z

    .line 233
    move-result p2

    .line 234
    if-eqz p2, :cond_d

    .line 236
    :try_start_3
    new-instance p2, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 238
    invoke-direct {p2}, Lkotlin/jvm/internal/Ref$BooleanRef;-><init>()V

    .line 241
    sget-object v2, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 243
    invoke-virtual {v2}, Landroidx/compose/foundation/text/selection/c1$a;->m()Landroidx/compose/foundation/text/selection/c1;

    .line 246
    move-result-object v2

    .line 247
    invoke-static {p3, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 250
    move-result v2

    .line 251
    xor-int/2addr v2, v5

    .line 252
    iput-boolean v2, p2, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 254
    invoke-virtual {p4}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 257
    move-result-wide v5

    .line 258
    new-instance p4, Landroidx/compose/foundation/text/selection/v1;

    .line 260
    invoke-direct {p4, p1, p3, p2}, Landroidx/compose/foundation/text/selection/v1;-><init>(Landroidx/compose/foundation/text/selection/v;Landroidx/compose/foundation/text/selection/c1;Lkotlin/jvm/internal/Ref$BooleanRef;)V

    .line 263
    iput-object p0, v0, Landroidx/compose/foundation/text/selection/y1$c;->a:Ljava/lang/Object;

    .line 265
    iput-object p1, v0, Landroidx/compose/foundation/text/selection/y1$c;->b:Ljava/lang/Object;

    .line 267
    iput-object p2, v0, Landroidx/compose/foundation/text/selection/y1$c;->c:Ljava/lang/Object;

    .line 269
    iput v3, v0, Landroidx/compose/foundation/text/selection/y1$c;->e:I

    .line 271
    invoke-static {p0, v5, v6, p4, v0}, Landroidx/compose/foundation/gestures/x1;->o0(Landroidx/compose/ui/input/pointer/c;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 274
    move-result-object p4

    .line 275
    if-ne p4, v1, :cond_a

    .line 277
    :goto_5
    return-object v1

    .line 278
    :cond_a
    move-object v8, p2

    .line 279
    move-object p2, p0

    .line 280
    move-object p0, v8

    .line 281
    :goto_6
    check-cast p4, Ljava/lang/Boolean;

    .line 283
    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 286
    move-result p3

    .line 287
    if-eqz p3, :cond_c

    .line 289
    iget-boolean p0, p0, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 291
    if-eqz p0, :cond_c

    .line 293
    invoke-interface {p2}, Landroidx/compose/ui/input/pointer/c;->Z8()Landroidx/compose/ui/input/pointer/s;

    .line 296
    move-result-object p0

    .line 297
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 300
    move-result-object p0

    .line 301
    move-object p2, p0

    .line 302
    check-cast p2, Ljava/util/Collection;

    .line 304
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 307
    move-result p2

    .line 308
    :goto_7
    if-ge v4, p2, :cond_c

    .line 310
    invoke-interface {p0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 313
    move-result-object p3

    .line 314
    check-cast p3, Landroidx/compose/ui/input/pointer/f0;

    .line 316
    invoke-static {p3}, Landroidx/compose/ui/input/pointer/t;->d(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 319
    move-result p4

    .line 320
    if-eqz p4, :cond_b

    .line 322
    invoke-virtual {p3}, Landroidx/compose/ui/input/pointer/f0;->a()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 325
    :cond_b
    add-int/lit8 v4, v4, 0x1

    .line 327
    goto :goto_7

    .line 328
    :cond_c
    invoke-interface {p1}, Landroidx/compose/foundation/text/selection/v;->c()V

    .line 331
    goto :goto_9

    .line 332
    :goto_8
    invoke-interface {p1}, Landroidx/compose/foundation/text/selection/v;->c()V

    .line 335
    throw p0

    .line 336
    :cond_d
    :goto_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 338
    return-object p0
.end method

.method private static final l(Landroidx/compose/foundation/text/selection/v;Landroidx/compose/ui/input/pointer/f0;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-interface {p0, v0, v1}, Landroidx/compose/foundation/text/selection/v;->d(J)Z

    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 11
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 14
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p0
.end method

.method private static final m(Landroidx/compose/foundation/text/selection/v;Landroidx/compose/foundation/text/selection/c1;Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/compose/ui/input/pointer/f0;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p3}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-interface {p0, v0, v1, p1}, Landroidx/compose/foundation/text/selection/v;->a(JLandroidx/compose/foundation/text/selection/c1;)Z

    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 11
    invoke-virtual {p3}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 14
    const/4 p0, 0x1

    .line 15
    iput-boolean p0, p2, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 17
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    return-object p0
.end method

.method public static final n(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/foundation/text/r6;Landroidx/compose/ui/input/pointer/s;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .param p0    # Landroidx/compose/ui/input/pointer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/text/r6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/c;",
            "Landroidx/compose/foundation/text/r6;",
            "Landroidx/compose/ui/input/pointer/s;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p3, Landroidx/compose/foundation/text/selection/y1$d;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/compose/foundation/text/selection/y1$d;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/text/selection/y1$d;->e:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/text/selection/y1$d;->e:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/text/selection/y1$d;

    .line 22
    invoke-direct {v0, p3}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/compose/foundation/text/selection/y1$d;->d:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/text/selection/y1$d;->e:I

    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 35
    if-eq v2, v4, :cond_2

    .line 37
    if-ne v2, v3, :cond_1

    .line 39
    iget-object p0, v0, Landroidx/compose/foundation/text/selection/y1$d;->b:Ljava/lang/Object;

    .line 41
    move-object p1, p0

    .line 42
    check-cast p1, Landroidx/compose/foundation/text/r6;

    .line 44
    iget-object p0, v0, Landroidx/compose/foundation/text/selection/y1$d;->a:Ljava/lang/Object;

    .line 46
    check-cast p0, Landroidx/compose/ui/input/pointer/c;

    .line 48
    :try_start_0
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    goto/16 :goto_3

    .line 53
    :catch_0
    move-exception p0

    .line 54
    goto/16 :goto_6

    .line 56
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 58
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    throw p0

    .line 64
    :cond_2
    iget-object p0, v0, Landroidx/compose/foundation/text/selection/y1$d;->c:Ljava/lang/Object;

    .line 66
    check-cast p0, Landroidx/compose/ui/input/pointer/f0;

    .line 68
    iget-object p1, v0, Landroidx/compose/foundation/text/selection/y1$d;->b:Ljava/lang/Object;

    .line 70
    check-cast p1, Landroidx/compose/foundation/text/r6;

    .line 72
    iget-object p2, v0, Landroidx/compose/foundation/text/selection/y1$d;->a:Ljava/lang/Object;

    .line 74
    check-cast p2, Landroidx/compose/ui/input/pointer/c;

    .line 76
    :try_start_1
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    .line 79
    move-object v7, p2

    .line 80
    move-object p2, p0

    .line 81
    move-object p0, v7

    .line 82
    goto :goto_1

    .line 83
    :cond_3
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 86
    :try_start_2
    invoke-virtual {p2}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 89
    move-result-object p2

    .line 90
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 93
    move-result-object p2

    .line 94
    check-cast p2, Landroidx/compose/ui/input/pointer/f0;

    .line 96
    invoke-virtual {p2}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 99
    move-result-wide v5

    .line 100
    iput-object p0, v0, Landroidx/compose/foundation/text/selection/y1$d;->a:Ljava/lang/Object;

    .line 102
    iput-object p1, v0, Landroidx/compose/foundation/text/selection/y1$d;->b:Ljava/lang/Object;

    .line 104
    iput-object p2, v0, Landroidx/compose/foundation/text/selection/y1$d;->c:Ljava/lang/Object;

    .line 106
    iput v4, v0, Landroidx/compose/foundation/text/selection/y1$d;->e:I

    .line 108
    invoke-static {p0, v5, v6, v0}, Landroidx/compose/foundation/gestures/x1;->B(Landroidx/compose/ui/input/pointer/c;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 111
    move-result-object p3

    .line 112
    if-ne p3, v1, :cond_4

    .line 114
    goto :goto_2

    .line 115
    :cond_4
    :goto_1
    check-cast p3, Landroidx/compose/ui/input/pointer/f0;

    .line 117
    if-eqz p3, :cond_9

    .line 119
    invoke-interface {p0}, Landroidx/compose/ui/input/pointer/c;->c()Landroidx/compose/ui/platform/l5;

    .line 122
    move-result-object v2

    .line 123
    invoke-static {v2, p2, p3}, Landroidx/compose/foundation/text/selection/y1;->j(Landroidx/compose/ui/platform/l5;Landroidx/compose/ui/input/pointer/f0;Landroidx/compose/ui/input/pointer/f0;)Z

    .line 126
    move-result p2

    .line 127
    if-eqz p2, :cond_9

    .line 129
    invoke-virtual {p3}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 132
    move-result-wide v4

    .line 133
    invoke-static {}, Landroidx/compose/foundation/text/selection/a2;->a()Landroidx/compose/foundation/text/selection/c1;

    .line 136
    move-result-object p2

    .line 137
    invoke-interface {p1, v4, v5, p2}, Landroidx/compose/foundation/text/r6;->c(JLandroidx/compose/foundation/text/selection/c1;)V

    .line 140
    invoke-virtual {p3}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 143
    move-result-wide p2

    .line 144
    new-instance v2, Landroidx/compose/foundation/text/selection/w1;

    .line 146
    invoke-direct {v2, p1}, Landroidx/compose/foundation/text/selection/w1;-><init>(Landroidx/compose/foundation/text/r6;)V

    .line 149
    iput-object p0, v0, Landroidx/compose/foundation/text/selection/y1$d;->a:Ljava/lang/Object;

    .line 151
    iput-object p1, v0, Landroidx/compose/foundation/text/selection/y1$d;->b:Ljava/lang/Object;

    .line 153
    const/4 v4, 0x0

    .line 154
    iput-object v4, v0, Landroidx/compose/foundation/text/selection/y1$d;->c:Ljava/lang/Object;

    .line 156
    iput v3, v0, Landroidx/compose/foundation/text/selection/y1$d;->e:I

    .line 158
    invoke-static {p0, p2, p3, v2, v0}, Landroidx/compose/foundation/gestures/x1;->o0(Landroidx/compose/ui/input/pointer/c;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 161
    move-result-object p3

    .line 162
    if-ne p3, v1, :cond_5

    .line 164
    :goto_2
    return-object v1

    .line 165
    :cond_5
    :goto_3
    check-cast p3, Ljava/lang/Boolean;

    .line 167
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 170
    move-result p2

    .line 171
    if-eqz p2, :cond_8

    .line 173
    invoke-interface {p0}, Landroidx/compose/ui/input/pointer/c;->Z8()Landroidx/compose/ui/input/pointer/s;

    .line 176
    move-result-object p0

    .line 177
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 180
    move-result-object p0

    .line 181
    move-object p2, p0

    .line 182
    check-cast p2, Ljava/util/Collection;

    .line 184
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 187
    move-result p2

    .line 188
    const/4 p3, 0x0

    .line 189
    :goto_4
    if-ge p3, p2, :cond_7

    .line 191
    invoke-interface {p0, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 194
    move-result-object v0

    .line 195
    check-cast v0, Landroidx/compose/ui/input/pointer/f0;

    .line 197
    invoke-static {v0}, Landroidx/compose/ui/input/pointer/t;->d(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 200
    move-result v1

    .line 201
    if-eqz v1, :cond_6

    .line 203
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 206
    :cond_6
    add-int/lit8 p3, p3, 0x1

    .line 208
    goto :goto_4

    .line 209
    :cond_7
    invoke-interface {p1}, Landroidx/compose/foundation/text/r6;->onStop()V

    .line 212
    goto :goto_5

    .line 213
    :cond_8
    invoke-interface {p1}, Landroidx/compose/foundation/text/r6;->onCancel()V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    .line 216
    :cond_9
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 218
    return-object p0

    .line 219
    :goto_6
    invoke-interface {p1}, Landroidx/compose/foundation/text/r6;->onCancel()V

    .line 222
    throw p0
.end method

.method private static final o(Landroidx/compose/foundation/text/r6;Landroidx/compose/ui/input/pointer/f0;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/input/pointer/t;->k(Landroidx/compose/ui/input/pointer/f0;)J

    .line 4
    move-result-wide v0

    .line 5
    invoke-interface {p0, v0, v1}, Landroidx/compose/foundation/text/r6;->b(J)V

    .line 8
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p0
.end method

.method private static final p(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/foundation/text/r6;Landroidx/compose/ui/input/pointer/s;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/c;",
            "Landroidx/compose/foundation/text/r6;",
            "Landroidx/compose/ui/input/pointer/s;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p4, Landroidx/compose/foundation/text/selection/y1$e;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Landroidx/compose/foundation/text/selection/y1$e;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/text/selection/y1$e;->f:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/text/selection/y1$e;->f:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/text/selection/y1$e;

    .line 22
    invoke-direct {v0, p4}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p4, v0, Landroidx/compose/foundation/text/selection/y1$e;->e:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/text/selection/y1$e;->f:I

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 36
    if-eq v2, v5, :cond_2

    .line 38
    if-ne v2, v4, :cond_1

    .line 40
    iget-object p0, v0, Landroidx/compose/foundation/text/selection/y1$e;->b:Ljava/lang/Object;

    .line 42
    move-object p1, p0

    .line 43
    check-cast p1, Landroidx/compose/foundation/text/r6;

    .line 45
    iget-object p0, v0, Landroidx/compose/foundation/text/selection/y1$e;->a:Ljava/lang/Object;

    .line 47
    check-cast p0, Landroidx/compose/ui/input/pointer/c;

    .line 49
    :try_start_0
    invoke-static {p4}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    goto/16 :goto_4

    .line 54
    :catch_0
    move-exception p0

    .line 55
    goto/16 :goto_7

    .line 57
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 59
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    throw p0

    .line 65
    :cond_2
    iget-wide p0, v0, Landroidx/compose/foundation/text/selection/y1$e;->d:J

    .line 67
    iget-object p2, v0, Landroidx/compose/foundation/text/selection/y1$e;->c:Ljava/lang/Object;

    .line 69
    check-cast p2, Lkotlin/jvm/internal/Ref$LongRef;

    .line 71
    iget-object p3, v0, Landroidx/compose/foundation/text/selection/y1$e;->b:Ljava/lang/Object;

    .line 73
    check-cast p3, Landroidx/compose/foundation/text/r6;

    .line 75
    iget-object v2, v0, Landroidx/compose/foundation/text/selection/y1$e;->a:Ljava/lang/Object;

    .line 77
    check-cast v2, Landroidx/compose/ui/input/pointer/c;

    .line 79
    :try_start_1
    invoke-static {p4}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1

    .line 82
    move-wide v6, p0

    .line 83
    move-object p1, p3

    .line 84
    move-object p0, v2

    .line 85
    goto :goto_2

    .line 86
    :catch_1
    move-exception p0

    .line 87
    move-object p1, p3

    .line 88
    goto/16 :goto_7

    .line 90
    :cond_3
    invoke-static {p4}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 93
    :try_start_2
    invoke-virtual {p2}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 96
    move-result-object p2

    .line 97
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 100
    move-result-object p2

    .line 101
    check-cast p2, Landroidx/compose/ui/input/pointer/f0;

    .line 103
    invoke-virtual {p2}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 106
    move-result-wide v6

    .line 107
    invoke-virtual {p2}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 110
    move-result-wide v8

    .line 111
    if-le p3, v4, :cond_4

    .line 113
    sget-object p2, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 115
    invoke-virtual {p2}, Landroidx/compose/foundation/text/selection/c1$a;->n()Landroidx/compose/foundation/text/selection/c1;

    .line 118
    move-result-object p2

    .line 119
    goto :goto_1

    .line 120
    :cond_4
    sget-object p2, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 122
    invoke-virtual {p2}, Landroidx/compose/foundation/text/selection/c1$a;->o()Landroidx/compose/foundation/text/selection/c1;

    .line 125
    move-result-object p2

    .line 126
    :goto_1
    invoke-interface {p1, v8, v9, p2}, Landroidx/compose/foundation/text/r6;->c(JLandroidx/compose/foundation/text/selection/c1;)V

    .line 129
    new-instance p2, Lkotlin/jvm/internal/Ref$LongRef;

    .line 131
    invoke-direct {p2}, Lkotlin/jvm/internal/Ref$LongRef;-><init>()V

    .line 134
    sget-object p3, Lo0/g;->b:Lo0/g$a;

    .line 136
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    invoke-static {}, Lo0/g;->b()J

    .line 142
    move-result-wide p3

    .line 143
    iput-wide p3, p2, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 145
    invoke-interface {p0}, Landroidx/compose/ui/input/pointer/c;->c()Landroidx/compose/ui/platform/l5;

    .line 148
    move-result-object p3

    .line 149
    invoke-interface {p3}, Landroidx/compose/ui/platform/l5;->j()J

    .line 152
    move-result-wide p3

    .line 153
    new-instance v2, Landroidx/compose/foundation/text/selection/y1$f;

    .line 155
    invoke-direct {v2, v6, v7, p2, v3}, Landroidx/compose/foundation/text/selection/y1$f;-><init>(JLkotlin/jvm/internal/Ref$LongRef;Lkotlin/coroutines/Continuation;)V

    .line 158
    iput-object p0, v0, Landroidx/compose/foundation/text/selection/y1$e;->a:Ljava/lang/Object;

    .line 160
    iput-object p1, v0, Landroidx/compose/foundation/text/selection/y1$e;->b:Ljava/lang/Object;

    .line 162
    iput-object p2, v0, Landroidx/compose/foundation/text/selection/y1$e;->c:Ljava/lang/Object;

    .line 164
    iput-wide v6, v0, Landroidx/compose/foundation/text/selection/y1$e;->d:J

    .line 166
    iput v5, v0, Landroidx/compose/foundation/text/selection/y1$e;->f:I

    .line 168
    invoke-interface {p0, p3, p4, v2, v0}, Landroidx/compose/ui/input/pointer/c;->g7(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 171
    move-result-object p4

    .line 172
    if-ne p4, v1, :cond_5

    .line 174
    goto :goto_3

    .line 175
    :cond_5
    :goto_2
    check-cast p4, Landroidx/compose/foundation/text/selection/s;

    .line 177
    if-nez p4, :cond_6

    .line 179
    sget-object p4, Landroidx/compose/foundation/text/selection/s;->Timeout:Landroidx/compose/foundation/text/selection/s;

    .line 181
    :cond_6
    sget-object p3, Landroidx/compose/foundation/text/selection/s;->Cancel:Landroidx/compose/foundation/text/selection/s;

    .line 183
    if-ne p4, p3, :cond_7

    .line 185
    invoke-interface {p1}, Landroidx/compose/foundation/text/r6;->onCancel()V

    .line 188
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 190
    return-object p0

    .line 191
    :cond_7
    sget-object p3, Landroidx/compose/foundation/text/selection/s;->Up:Landroidx/compose/foundation/text/selection/s;

    .line 193
    if-ne p4, p3, :cond_8

    .line 195
    invoke-interface {p1}, Landroidx/compose/foundation/text/r6;->onStop()V

    .line 198
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 200
    return-object p0

    .line 201
    :cond_8
    sget-object p3, Landroidx/compose/foundation/text/selection/s;->Drag:Landroidx/compose/foundation/text/selection/s;

    .line 203
    if-ne p4, p3, :cond_9

    .line 205
    iget-wide p2, p2, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 207
    invoke-interface {p1, p2, p3}, Landroidx/compose/foundation/text/r6;->b(J)V

    .line 210
    :cond_9
    new-instance p2, Landroidx/compose/foundation/text/selection/x1;

    .line 212
    invoke-direct {p2, p1}, Landroidx/compose/foundation/text/selection/x1;-><init>(Landroidx/compose/foundation/text/r6;)V

    .line 215
    iput-object p0, v0, Landroidx/compose/foundation/text/selection/y1$e;->a:Ljava/lang/Object;

    .line 217
    iput-object p1, v0, Landroidx/compose/foundation/text/selection/y1$e;->b:Ljava/lang/Object;

    .line 219
    iput-object v3, v0, Landroidx/compose/foundation/text/selection/y1$e;->c:Ljava/lang/Object;

    .line 221
    iput v4, v0, Landroidx/compose/foundation/text/selection/y1$e;->f:I

    .line 223
    invoke-static {p0, v6, v7, p2, v0}, Landroidx/compose/foundation/gestures/x1;->o0(Landroidx/compose/ui/input/pointer/c;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 226
    move-result-object p4

    .line 227
    if-ne p4, v1, :cond_a

    .line 229
    :goto_3
    return-object v1

    .line 230
    :cond_a
    :goto_4
    check-cast p4, Ljava/lang/Boolean;

    .line 232
    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 235
    move-result p2

    .line 236
    if-eqz p2, :cond_d

    .line 238
    invoke-interface {p0}, Landroidx/compose/ui/input/pointer/c;->Z8()Landroidx/compose/ui/input/pointer/s;

    .line 241
    move-result-object p0

    .line 242
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 245
    move-result-object p0

    .line 246
    move-object p2, p0

    .line 247
    check-cast p2, Ljava/util/Collection;

    .line 249
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 252
    move-result p2

    .line 253
    const/4 p3, 0x0

    .line 254
    :goto_5
    if-ge p3, p2, :cond_c

    .line 256
    invoke-interface {p0, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 259
    move-result-object p4

    .line 260
    check-cast p4, Landroidx/compose/ui/input/pointer/f0;

    .line 262
    invoke-static {p4}, Landroidx/compose/ui/input/pointer/t;->d(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 265
    move-result v0

    .line 266
    if-eqz v0, :cond_b

    .line 268
    invoke-virtual {p4}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 271
    :cond_b
    add-int/lit8 p3, p3, 0x1

    .line 273
    goto :goto_5

    .line 274
    :cond_c
    invoke-interface {p1}, Landroidx/compose/foundation/text/r6;->onStop()V

    .line 277
    goto :goto_6

    .line 278
    :cond_d
    invoke-interface {p1}, Landroidx/compose/foundation/text/r6;->onCancel()V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    .line 281
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 283
    return-object p0

    .line 284
    :goto_7
    invoke-interface {p1}, Landroidx/compose/foundation/text/r6;->onCancel()V

    .line 287
    throw p0
.end method

.method private static final q(Landroidx/compose/foundation/text/r6;Landroidx/compose/ui/input/pointer/f0;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/input/pointer/t;->k(Landroidx/compose/ui/input/pointer/f0;)J

    .line 4
    move-result-wide v0

    .line 5
    invoke-interface {p0, v0, v1}, Landroidx/compose/foundation/text/r6;->b(J)V

    .line 8
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p0
.end method

.method public static final r(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;
    .locals 2
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const v0, 0x845fed

    .line 4
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Landroidx/compose/foundation/text/selection/y1$g;

    .line 10
    invoke-direct {v1, p1}, Landroidx/compose/foundation/text/selection/y1$g;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 13
    invoke-static {p0, v0, v1}, Landroidx/compose/ui/input/pointer/a1;->e(Landroidx/compose/ui/g0;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/g0;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
