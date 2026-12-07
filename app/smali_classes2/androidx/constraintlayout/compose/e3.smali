.class public final Landroidx/constraintlayout/compose/e3;
.super Ljava/lang/Object;
.source "TransitionHandler.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation build Landroidx/constraintlayout/compose/s0;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\u0008\u00a1\u001e0\u0001\u00a8\u0006!"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/e3;",
        "",
        "Landroidx/constraintlayout/compose/g2;",
        "motionMeasurer",
        "Landroidx/compose/runtime/b5;",
        "motionProgress",
        "<init>",
        "(Landroidx/constraintlayout/compose/g2;Landroidx/compose/runtime/b5;)V",
        "Lo0/g;",
        "offset",
        "",
        "d",
        "(J)Z",
        "dragAmount",
        "",
        "g",
        "(J)V",
        "Landroidx/compose/ui/unit/d0;",
        "velocity",
        "e",
        "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "h",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "f",
        "()Z",
        "a",
        "Landroidx/constraintlayout/compose/g2;",
        "b",
        "Landroidx/compose/runtime/b5;",
        "Landroidx/constraintlayout/core/state/t;",
        "c",
        "()Landroidx/constraintlayout/core/state/t;",
        "transition",
        "constraintlayout-compose_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final c:I = 0x8


# instance fields
.field private final a:Landroidx/constraintlayout/compose/g2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/constraintlayout/compose/g2;Landroidx/compose/runtime/b5;)V
    .locals 0
    .param p1    # Landroidx/constraintlayout/compose/g2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/b5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/constraintlayout/compose/e3;->a:Landroidx/constraintlayout/compose/g2;

    .line 6
    iput-object p2, p0, Landroidx/constraintlayout/compose/e3;->b:Landroidx/compose/runtime/b5;

    .line 8
    return-void
.end method

.method public static final synthetic a(Landroidx/constraintlayout/compose/e3;)Landroidx/compose/runtime/b5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/constraintlayout/compose/e3;->b:Landroidx/compose/runtime/b5;

    .line 3
    return-object p0
.end method

.method public static final b(Landroidx/constraintlayout/compose/e3;)Landroidx/constraintlayout/core/state/t;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/constraintlayout/compose/e3;->a:Landroidx/constraintlayout/compose/g2;

    .line 3
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/g2;->I()Landroidx/constraintlayout/core/state/t;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private final c()Landroidx/constraintlayout/core/state/t;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/e3;->a:Landroidx/constraintlayout/compose/g2;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/g2;->I()Landroidx/constraintlayout/core/state/t;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method


# virtual methods
.method public final d(J)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/e3;->a:Landroidx/constraintlayout/compose/g2;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/g2;->I()Landroidx/constraintlayout/core/state/t;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {p1, p2}, Lo0/g;->q(J)F

    .line 10
    move-result v1

    .line 11
    invoke-static {p1, p2}, Lo0/g;->s(J)F

    .line 14
    move-result p1

    .line 15
    invoke-virtual {v0, v1, p1}, Landroidx/constraintlayout/core/state/t;->Z(FF)Z

    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public final e(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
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
    new-instance v0, Landroidx/constraintlayout/compose/e3$a;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/constraintlayout/compose/e3$a;-><init>(Landroidx/constraintlayout/compose/e3;J)V

    .line 6
    invoke-static {v0, p3}, Landroidx/compose/runtime/b4;->f(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 12
    if-ne p1, p2, :cond_0

    .line 14
    return-object p1

    .line 15
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p1
.end method

.method public final f()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/e3;->a:Landroidx/constraintlayout/compose/g2;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/g2;->I()Landroidx/constraintlayout/core/state/t;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/constraintlayout/compose/e3;->b:Landroidx/compose/runtime/b5;

    .line 9
    invoke-interface {v1}, Landroidx/compose/runtime/b5;->d()F

    .line 12
    move-result v1

    .line 13
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/state/t;->a0(F)Z

    .line 16
    move-result v0

    .line 17
    return v0
.end method

.method public final g(J)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/e3;->a:Landroidx/constraintlayout/compose/g2;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/g2;->I()Landroidx/constraintlayout/core/state/t;

    .line 6
    move-result-object v1

    .line 7
    iget-object v0, p0, Landroidx/constraintlayout/compose/e3;->b:Landroidx/compose/runtime/b5;

    .line 9
    invoke-interface {v0}, Landroidx/compose/runtime/b5;->d()F

    .line 12
    move-result v2

    .line 13
    iget-object v0, p0, Landroidx/constraintlayout/compose/e3;->a:Landroidx/constraintlayout/compose/g2;

    .line 15
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/s1;->k()I

    .line 18
    move-result v3

    .line 19
    iget-object v0, p0, Landroidx/constraintlayout/compose/e3;->a:Landroidx/constraintlayout/compose/g2;

    .line 21
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/s1;->j()I

    .line 24
    move-result v4

    .line 25
    invoke-static {p1, p2}, Lo0/g;->q(J)F

    .line 28
    move-result v5

    .line 29
    invoke-static {p1, p2}, Lo0/g;->s(J)F

    .line 32
    move-result v6

    .line 33
    invoke-virtual/range {v1 .. v6}, Landroidx/constraintlayout/core/state/t;->z(FIIFF)F

    .line 36
    move-result p1

    .line 37
    iget-object p2, p0, Landroidx/constraintlayout/compose/e3;->b:Landroidx/compose/runtime/b5;

    .line 39
    invoke-interface {p2}, Landroidx/compose/runtime/b5;->d()F

    .line 42
    move-result p2

    .line 43
    add-float/2addr p2, p1

    .line 44
    const/4 p1, 0x0

    .line 45
    const/high16 v0, 0x3f800000    # 1.0f

    .line 47
    invoke-static {p2, p1, v0}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 50
    move-result p1

    .line 51
    iget-object p2, p0, Landroidx/constraintlayout/compose/e3;->b:Landroidx/compose/runtime/b5;

    .line 53
    invoke-interface {p2, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 56
    return-void
.end method

.method public final h(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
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

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/constraintlayout/compose/e3$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/constraintlayout/compose/e3$b;

    .line 8
    iget v1, v0, Landroidx/constraintlayout/compose/e3$b;->d:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/constraintlayout/compose/e3$b;->d:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/constraintlayout/compose/e3$b;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/constraintlayout/compose/e3$b;-><init>(Landroidx/constraintlayout/compose/e3;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/constraintlayout/compose/e3$b;->b:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/constraintlayout/compose/e3$b;->d:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget-object v0, v0, Landroidx/constraintlayout/compose/e3$b;->a:Ljava/lang/Object;

    .line 38
    check-cast v0, Landroidx/constraintlayout/compose/e3;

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
    new-instance p1, Landroidx/constraintlayout/compose/e3$c;

    .line 57
    invoke-direct {p1, p0}, Landroidx/constraintlayout/compose/e3$c;-><init>(Landroidx/constraintlayout/compose/e3;)V

    .line 60
    iput-object p0, v0, Landroidx/constraintlayout/compose/e3$b;->a:Ljava/lang/Object;

    .line 62
    iput v3, v0, Landroidx/constraintlayout/compose/e3$b;->d:I

    .line 64
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 67
    move-result-object v2

    .line 68
    invoke-static {v2}, Landroidx/compose/runtime/b4;->a(Lkotlin/coroutines/CoroutineContext;)Landroidx/compose/runtime/a4;

    .line 71
    move-result-object v2

    .line 72
    invoke-interface {v2, p1, v0}, Landroidx/compose/runtime/a4;->z(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 75
    move-result-object p1

    .line 76
    if-ne p1, v1, :cond_3

    .line 78
    return-object v1

    .line 79
    :cond_3
    move-object v0, p0

    .line 80
    :goto_1
    check-cast p1, Ljava/lang/Number;

    .line 82
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 85
    move-result p1

    .line 86
    iget-object v0, v0, Landroidx/constraintlayout/compose/e3;->b:Landroidx/compose/runtime/b5;

    .line 88
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 91
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 93
    return-object p1
.end method
