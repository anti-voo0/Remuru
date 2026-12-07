.class final Landroidx/compose/foundation/pager/u1;
.super Ljava/lang/Object;
.source "LazyLayoutPager.kt"

# interfaces
.implements Landroidx/compose/foundation/gestures/y2;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyLayoutPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/PagerWrapperFlingBehavior\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,513:1\n1#2:514\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u000b\u0008\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001c\u0010\u000b\u001a\u00020\t*\u00020\u00082\u0006\u0010\n\u001a\u00020\tH\u0096@\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\r\u001a\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Landroidx/compose/foundation/pager/u1;",
        "Landroidx/compose/foundation/gestures/y2;",
        "Landroidx/compose/foundation/gestures/l5;",
        "originalFlingBehavior",
        "Landroidx/compose/foundation/pager/o1;",
        "pagerState",
        "<init>",
        "(Landroidx/compose/foundation/gestures/l5;Landroidx/compose/foundation/pager/o1;)V",
        "Landroidx/compose/foundation/gestures/d4;",
        "",
        "initialVelocity",
        "a",
        "(Landroidx/compose/foundation/gestures/d4;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/foundation/gestures/l5;",
        "f",
        "()Landroidx/compose/foundation/gestures/l5;",
        "b",
        "Landroidx/compose/foundation/pager/o1;",
        "g",
        "()Landroidx/compose/foundation/pager/o1;",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nLazyLayoutPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/PagerWrapperFlingBehavior\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,513:1\n1#2:514\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/compose/foundation/gestures/l5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/foundation/pager/o1;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/gestures/l5;Landroidx/compose/foundation/pager/o1;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/gestures/l5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/pager/o1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/pager/u1;->a:Landroidx/compose/foundation/gestures/l5;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/pager/u1;->b:Landroidx/compose/foundation/pager/o1;

    .line 8
    return-void
.end method

.method public static synthetic e(Landroidx/compose/foundation/pager/u1;Landroidx/compose/foundation/gestures/d4;F)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/pager/u1;->h(Landroidx/compose/foundation/pager/u1;Landroidx/compose/foundation/gestures/d4;F)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final h(Landroidx/compose/foundation/pager/u1;Landroidx/compose/foundation/gestures/d4;F)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/u1;->b:Landroidx/compose/foundation/pager/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->f0()I

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/pager/u1;->b:Landroidx/compose/foundation/pager/o1;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->f0()I

    .line 14
    move-result v0

    .line 15
    int-to-float v0, v0

    .line 16
    div-float/2addr p2, v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p2, 0x0

    .line 19
    :goto_0
    invoke-static {p2}, Lkotlin/math/MathKt;->L0(F)I

    .line 22
    move-result p2

    .line 23
    iget-object v0, p0, Landroidx/compose/foundation/pager/u1;->b:Landroidx/compose/foundation/pager/o1;

    .line 25
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->L()I

    .line 28
    move-result v0

    .line 29
    add-int/2addr v0, p2

    .line 30
    iget-object p0, p0, Landroidx/compose/foundation/pager/u1;->b:Landroidx/compose/foundation/pager/o1;

    .line 32
    invoke-virtual {p0, p1, v0}, Landroidx/compose/foundation/pager/o1;->Z0(Landroidx/compose/foundation/gestures/d4;I)V

    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    return-object p0
.end method


# virtual methods
.method public a(Landroidx/compose/foundation/gestures/d4;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .param p1    # Landroidx/compose/foundation/gestures/d4;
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
            "Landroidx/compose/foundation/gestures/d4;",
            "F",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Float;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p3, Landroidx/compose/foundation/pager/u1$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/compose/foundation/pager/u1$a;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/pager/u1$a;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/pager/u1$a;->c:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/pager/u1$a;

    .line 22
    invoke-direct {v0, p0, p3}, Landroidx/compose/foundation/pager/u1$a;-><init>(Landroidx/compose/foundation/pager/u1;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/compose/foundation/pager/u1$a;->a:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/pager/u1$a;->c:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 42
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    throw p1

    .line 48
    :cond_2
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 51
    iget-object p3, p0, Landroidx/compose/foundation/pager/u1;->a:Landroidx/compose/foundation/gestures/l5;

    .line 53
    new-instance v2, Landroidx/compose/foundation/pager/t1;

    .line 55
    invoke-direct {v2, p0, p1}, Landroidx/compose/foundation/pager/t1;-><init>(Landroidx/compose/foundation/pager/u1;Landroidx/compose/foundation/gestures/d4;)V

    .line 58
    iput v3, v0, Landroidx/compose/foundation/pager/u1$a;->c:I

    .line 60
    invoke-interface {p3, p1, p2, v2, v0}, Landroidx/compose/foundation/gestures/l5;->b(Landroidx/compose/foundation/gestures/d4;FLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 63
    move-result-object p3

    .line 64
    if-ne p3, v1, :cond_3

    .line 66
    return-object v1

    .line 67
    :cond_3
    :goto_1
    check-cast p3, Ljava/lang/Number;

    .line 69
    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    .line 72
    move-result p1

    .line 73
    iget-object p2, p0, Landroidx/compose/foundation/pager/u1;->b:Landroidx/compose/foundation/pager/o1;

    .line 75
    invoke-virtual {p2}, Landroidx/compose/foundation/pager/o1;->M()F

    .line 78
    move-result p2

    .line 79
    const/4 p3, 0x0

    .line 80
    cmpg-float p2, p2, p3

    .line 82
    if-nez p2, :cond_4

    .line 84
    goto :goto_2

    .line 85
    :cond_4
    iget-object p2, p0, Landroidx/compose/foundation/pager/u1;->b:Landroidx/compose/foundation/pager/o1;

    .line 87
    invoke-virtual {p2}, Landroidx/compose/foundation/pager/o1;->M()F

    .line 90
    move-result p2

    .line 91
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 94
    move-result p2

    .line 95
    float-to-double v0, p2

    .line 96
    const-wide v2, 0x3f50624dd2f1a9fcL    # 0.001

    .line 101
    cmpg-double p2, v0, v2

    .line 103
    if-gez p2, :cond_5

    .line 105
    iget-object p2, p0, Landroidx/compose/foundation/pager/u1;->b:Landroidx/compose/foundation/pager/o1;

    .line 107
    invoke-virtual {p2}, Landroidx/compose/foundation/pager/o1;->L()I

    .line 110
    move-result v0

    .line 111
    const/4 v1, 0x2

    .line 112
    const/4 v2, 0x0

    .line 113
    invoke-static {p2, v0, p3, v1, v2}, Landroidx/compose/foundation/pager/o1;->C0(Landroidx/compose/foundation/pager/o1;IFILjava/lang/Object;)V

    .line 116
    goto :goto_3

    .line 117
    :cond_5
    :goto_2
    iget-object p2, p0, Landroidx/compose/foundation/pager/u1;->b:Landroidx/compose/foundation/pager/o1;

    .line 119
    invoke-virtual {p2}, Landroidx/compose/foundation/pager/o1;->M()F

    .line 122
    move-result p2

    .line 123
    invoke-static {p2}, Lkotlin/coroutines/jvm/internal/Boxing;->e(F)Ljava/lang/Float;

    .line 126
    :goto_3
    new-instance p2, Ljava/lang/Float;

    .line 128
    invoke-direct {p2, p1}, Ljava/lang/Float;-><init>(F)V

    .line 131
    return-object p2
.end method

.method public final f()Landroidx/compose/foundation/gestures/l5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/u1;->a:Landroidx/compose/foundation/gestures/l5;

    .line 3
    return-object v0
.end method

.method public final g()Landroidx/compose/foundation/pager/o1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/u1;->b:Landroidx/compose/foundation/pager/o1;

    .line 3
    return-object v0
.end method
