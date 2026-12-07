.class final Landroidx/compose/foundation/r3;
.super Landroidx/compose/ui/g0$d;
.source "Hoverable.kt"

# interfaces
.implements Landroidx/compose/ui/node/f2;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0010\u0010\u0008\u001a\u00020\u0007H\u0082@\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0010\u0010\n\u001a\u00020\u0007H\u0082@\u00a2\u0006\u0004\u0008\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\r\u0010\u0006J\'\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u000cJ\u000f\u0010\u0017\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u000cR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001e"
    }
    d2 = {
        "Landroidx/compose/foundation/r3;",
        "Landroidx/compose/ui/node/f2;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "<init>",
        "(Landroidx/compose/foundation/interaction/j;)V",
        "",
        "ic",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "jc",
        "kc",
        "()V",
        "lc",
        "Landroidx/compose/ui/input/pointer/s;",
        "pointerEvent",
        "Landroidx/compose/ui/input/pointer/u;",
        "pass",
        "Landroidx/compose/ui/unit/v;",
        "bounds",
        "f7",
        "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V",
        "s4",
        "Qb",
        "p",
        "Landroidx/compose/foundation/interaction/j;",
        "Landroidx/compose/foundation/interaction/e$a;",
        "q",
        "Landroidx/compose/foundation/interaction/e$a;",
        "hoverInteraction",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private p:Landroidx/compose/foundation/interaction/j;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private q:Landroidx/compose/foundation/interaction/e$a;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/interaction/j;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/r3;->p:Landroidx/compose/foundation/interaction/j;

    .line 6
    return-void
.end method

.method public static final synthetic gc(Landroidx/compose/foundation/r3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/r3;->ic(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic hc(Landroidx/compose/foundation/r3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/r3;->jc(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final ic(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/foundation/r3$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/compose/foundation/r3$a;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/r3$a;->d:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/r3$a;->d:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/r3$a;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/r3$a;-><init>(Landroidx/compose/foundation/r3;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/compose/foundation/r3$a;->b:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/r3$a;->d:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget-object v0, v0, Landroidx/compose/foundation/r3$a;->a:Ljava/lang/Object;

    .line 38
    check-cast v0, Landroidx/compose/foundation/interaction/e$a;

    .line 40
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 46
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    throw p1

    .line 52
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 55
    iget-object p1, p0, Landroidx/compose/foundation/r3;->q:Landroidx/compose/foundation/interaction/e$a;

    .line 57
    if-nez p1, :cond_4

    .line 59
    new-instance p1, Landroidx/compose/foundation/interaction/e$a;

    .line 61
    invoke-direct {p1}, Landroidx/compose/foundation/interaction/e$a;-><init>()V

    .line 64
    iget-object v2, p0, Landroidx/compose/foundation/r3;->p:Landroidx/compose/foundation/interaction/j;

    .line 66
    iput-object p1, v0, Landroidx/compose/foundation/r3$a;->a:Ljava/lang/Object;

    .line 68
    iput v3, v0, Landroidx/compose/foundation/r3$a;->d:I

    .line 70
    invoke-interface {v2, p1, v0}, Landroidx/compose/foundation/interaction/j;->b(Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 73
    move-result-object v0

    .line 74
    if-ne v0, v1, :cond_3

    .line 76
    return-object v1

    .line 77
    :cond_3
    move-object v0, p1

    .line 78
    :goto_1
    iput-object v0, p0, Landroidx/compose/foundation/r3;->q:Landroidx/compose/foundation/interaction/e$a;

    .line 80
    :cond_4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    return-object p1
.end method

.method private final jc(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/foundation/r3$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/compose/foundation/r3$b;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/r3$b;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/r3$b;->c:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/r3$b;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/r3$b;-><init>(Landroidx/compose/foundation/r3;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/compose/foundation/r3$b;->a:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/r3$b;->c:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 42
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    throw p1

    .line 48
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 51
    iget-object p1, p0, Landroidx/compose/foundation/r3;->q:Landroidx/compose/foundation/interaction/e$a;

    .line 53
    if-eqz p1, :cond_4

    .line 55
    new-instance v2, Landroidx/compose/foundation/interaction/e$b;

    .line 57
    invoke-direct {v2, p1}, Landroidx/compose/foundation/interaction/e$b;-><init>(Landroidx/compose/foundation/interaction/e$a;)V

    .line 60
    iget-object p1, p0, Landroidx/compose/foundation/r3;->p:Landroidx/compose/foundation/interaction/j;

    .line 62
    iput v3, v0, Landroidx/compose/foundation/r3$b;->c:I

    .line 64
    invoke-interface {p1, v2, v0}, Landroidx/compose/foundation/interaction/j;->b(Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 67
    move-result-object p1

    .line 68
    if-ne p1, v1, :cond_3

    .line 70
    return-object v1

    .line 71
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 72
    iput-object p1, p0, Landroidx/compose/foundation/r3;->q:Landroidx/compose/foundation/interaction/e$a;

    .line 74
    :cond_4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    return-object p1
.end method

.method private final kc()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/r3;->q:Landroidx/compose/foundation/interaction/e$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Landroidx/compose/foundation/interaction/e$b;

    .line 7
    invoke-direct {v1, v0}, Landroidx/compose/foundation/interaction/e$b;-><init>(Landroidx/compose/foundation/interaction/e$a;)V

    .line 10
    iget-object v0, p0, Landroidx/compose/foundation/r3;->p:Landroidx/compose/foundation/interaction/j;

    .line 12
    invoke-interface {v0, v1}, Landroidx/compose/foundation/interaction/j;->a(Landroidx/compose/foundation/interaction/g;)Z

    .line 15
    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, Landroidx/compose/foundation/r3;->q:Landroidx/compose/foundation/interaction/e$a;

    .line 18
    :cond_0
    return-void
.end method


# virtual methods
.method public Qb()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/r3;->kc()V

    .line 4
    return-void
.end method

.method public f7(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V
    .locals 6
    .param p1    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/input/pointer/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object p3, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 3
    if-ne p2, p3, :cond_1

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 8
    move-result p1

    .line 9
    sget-object p2, Landroidx/compose/ui/input/pointer/w;->b:Landroidx/compose/ui/input/pointer/w$a;

    .line 11
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->a()I

    .line 17
    move-result p3

    .line 18
    const/4 p4, 0x0

    .line 19
    if-ne p1, p3, :cond_0

    .line 21
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 24
    move-result-object v0

    .line 25
    new-instance v3, Landroidx/compose/foundation/r3$c;

    .line 27
    invoke-direct {v3, p0, p4}, Landroidx/compose/foundation/r3$c;-><init>(Landroidx/compose/foundation/r3;Lkotlin/coroutines/Continuation;)V

    .line 30
    const/4 v4, 0x3

    .line 31
    const/4 v5, 0x0

    .line 32
    const/4 v1, 0x0

    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 37
    return-void

    .line 38
    :cond_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->b()I

    .line 44
    move-result p2

    .line 45
    if-ne p1, p2, :cond_1

    .line 47
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 50
    move-result-object v0

    .line 51
    new-instance v3, Landroidx/compose/foundation/r3$d;

    .line 53
    invoke-direct {v3, p0, p4}, Landroidx/compose/foundation/r3$d;-><init>(Landroidx/compose/foundation/r3;Lkotlin/coroutines/Continuation;)V

    .line 56
    const/4 v4, 0x3

    .line 57
    const/4 v5, 0x0

    .line 58
    const/4 v1, 0x0

    .line 59
    const/4 v2, 0x0

    .line 60
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 63
    :cond_1
    return-void
.end method

.method public final lc(Landroidx/compose/foundation/interaction/j;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/r3;->p:Landroidx/compose/foundation/interaction/j;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-direct {p0}, Landroidx/compose/foundation/r3;->kc()V

    .line 12
    iput-object p1, p0, Landroidx/compose/foundation/r3;->p:Landroidx/compose/foundation/interaction/j;

    .line 14
    :cond_0
    return-void
.end method

.method public s4()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/r3;->kc()V

    .line 4
    return-void
.end method
