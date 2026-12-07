.class public final Landroidx/compose/foundation/gestures/v4;
.super Ljava/lang/Object;
.source "Scrollable.kt"

# interfaces
.implements Landroidx/compose/ui/input/nestedscroll/a;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\'\u0010\r\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010\u0016\u001a\u0004\u0008\u0012\u0010\u0017\"\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001a"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/v4;",
        "Landroidx/compose/ui/input/nestedscroll/a;",
        "Landroidx/compose/foundation/gestures/c4;",
        "scrollingLogic",
        "",
        "enabled",
        "<init>",
        "(Landroidx/compose/foundation/gestures/c4;Z)V",
        "Lo0/g;",
        "consumed",
        "available",
        "Landroidx/compose/ui/input/nestedscroll/g;",
        "source",
        "L2",
        "(JJI)J",
        "Landroidx/compose/ui/unit/d0;",
        "M0",
        "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "a",
        "Landroidx/compose/foundation/gestures/c4;",
        "b",
        "()Landroidx/compose/foundation/gestures/c4;",
        "Z",
        "()Z",
        "c",
        "(Z)V",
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


# static fields
.field public static final c:I = 0x8


# instance fields
.field private final a:Landroidx/compose/foundation/gestures/c4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/gestures/c4;Z)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/gestures/c4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/gestures/v4;->a:Landroidx/compose/foundation/gestures/c4;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/foundation/gestures/v4;->b:Z

    .line 8
    return-void
.end method


# virtual methods
.method public L2(JJI)J
    .locals 0

    .prologue
    .line 1
    iget-boolean p1, p0, Landroidx/compose/foundation/gestures/v4;->b:Z

    .line 3
    if-eqz p1, :cond_0

    .line 5
    iget-object p1, p0, Landroidx/compose/foundation/gestures/v4;->a:Landroidx/compose/foundation/gestures/c4;

    .line 7
    invoke-interface {p1, p3, p4}, Landroidx/compose/foundation/gestures/c4;->c(J)J

    .line 10
    move-result-wide p1

    .line 11
    return-wide p1

    .line 12
    :cond_0
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 14
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {}, Lo0/g;->c()J

    .line 20
    move-result-wide p1

    .line 21
    return-wide p1
.end method

.method public M0(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .param p5    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/unit/d0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of p1, p5, Landroidx/compose/foundation/gestures/v4$a;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    move-object p1, p5

    .line 6
    check-cast p1, Landroidx/compose/foundation/gestures/v4$a;

    .line 8
    iget p2, p1, Landroidx/compose/foundation/gestures/v4$a;->d:I

    .line 10
    const/high16 v0, -0x80000000

    .line 12
    and-int v1, p2, v0

    .line 14
    if-eqz v1, :cond_0

    .line 16
    sub-int/2addr p2, v0

    .line 17
    iput p2, p1, Landroidx/compose/foundation/gestures/v4$a;->d:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p1, Landroidx/compose/foundation/gestures/v4$a;

    .line 22
    invoke-direct {p1, p0, p5}, Landroidx/compose/foundation/gestures/v4$a;-><init>(Landroidx/compose/foundation/gestures/v4;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, p1, Landroidx/compose/foundation/gestures/v4$a;->b:Ljava/lang/Object;

    .line 27
    sget-object p5, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v0, p1, Landroidx/compose/foundation/gestures/v4$a;->d:I

    .line 31
    const/4 v1, 0x1

    .line 32
    if-eqz v0, :cond_2

    .line 34
    if-ne v0, v1, :cond_1

    .line 36
    iget-wide p3, p1, Landroidx/compose/foundation/gestures/v4$a;->a:J

    .line 38
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 44
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    throw p1

    .line 50
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 53
    iget-boolean p2, p0, Landroidx/compose/foundation/gestures/v4;->b:Z

    .line 55
    if-eqz p2, :cond_5

    .line 57
    iget-object p2, p0, Landroidx/compose/foundation/gestures/v4;->a:Landroidx/compose/foundation/gestures/c4;

    .line 59
    invoke-interface {p2}, Landroidx/compose/foundation/gestures/c4;->b()Z

    .line 62
    move-result p2

    .line 63
    if-eqz p2, :cond_3

    .line 65
    sget-object p1, Landroidx/compose/ui/unit/d0;->b:Landroidx/compose/ui/unit/d0$a;

    .line 67
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    invoke-static {}, Landroidx/compose/ui/unit/d0;->a()J

    .line 73
    move-result-wide p1

    .line 74
    goto :goto_2

    .line 75
    :cond_3
    iget-object p2, p0, Landroidx/compose/foundation/gestures/v4;->a:Landroidx/compose/foundation/gestures/c4;

    .line 77
    iput-wide p3, p1, Landroidx/compose/foundation/gestures/v4$a;->a:J

    .line 79
    iput v1, p1, Landroidx/compose/foundation/gestures/v4$a;->d:I

    .line 81
    invoke-interface {p2, p3, p4, p1}, Landroidx/compose/foundation/gestures/c4;->a(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 84
    move-result-object p2

    .line 85
    if-ne p2, p5, :cond_4

    .line 87
    return-object p5

    .line 88
    :cond_4
    :goto_1
    check-cast p2, Landroidx/compose/ui/unit/d0;

    .line 90
    invoke-virtual {p2}, Landroidx/compose/ui/unit/d0;->v()J

    .line 93
    move-result-wide p1

    .line 94
    :goto_2
    invoke-static {p3, p4, p1, p2}, Landroidx/compose/ui/unit/d0;->p(JJ)J

    .line 97
    move-result-wide p1

    .line 98
    goto :goto_3

    .line 99
    :cond_5
    sget-object p1, Landroidx/compose/ui/unit/d0;->b:Landroidx/compose/ui/unit/d0$a;

    .line 101
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    invoke-static {}, Landroidx/compose/ui/unit/d0;->a()J

    .line 107
    move-result-wide p1

    .line 108
    :goto_3
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->b(J)Landroidx/compose/ui/unit/d0;

    .line 111
    move-result-object p1

    .line 112
    return-object p1
.end method

.method public final a()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/gestures/v4;->b:Z

    .line 3
    return v0
.end method

.method public final b()Landroidx/compose/foundation/gestures/c4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/v4;->a:Landroidx/compose/foundation/gestures/c4;

    .line 3
    return-object v0
.end method

.method public final c(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/gestures/v4;->b:Z

    .line 3
    return-void
.end method
