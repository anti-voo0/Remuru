.class public final Landroidx/compose/foundation/gestures/w3;
.super Ljava/lang/Object;
.source "TapGestureDetector.kt"

# interfaces
.implements Landroidx/compose/foundation/gestures/v3;
.implements Landroidx/compose/ui/unit/e;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\t\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\u0008J\u0010\u0010\n\u001a\u00020\u0006H\u0086@\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0010\u0010\u000c\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0004\u0008\u000c\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\rH\u0096@\u00a2\u0006\u0004\u0008\u000e\u0010\u000bJ\u0014\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0097\u0001\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0014\u0010\u0014\u001a\u00020\u0010*\u00020\u0013H\u0097\u0001\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0014\u0010\u0017\u001a\u00020\u0016*\u00020\u000fH\u0097\u0001\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\u0016*\u00020\u0013H\u0097\u0001\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u000f*\u00020\u0016H\u0097\u0001\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\u000f*\u00020\u0010H\u0097\u0001\u00a2\u0006\u0004\u0008\u001d\u0010\u0012J\u0014\u0010\u001e\u001a\u00020\u000f*\u00020\u0013H\u0097\u0001\u00a2\u0006\u0004\u0008\u001e\u0010\u0015J\u0014\u0010\u001f\u001a\u00020\u0013*\u00020\u0016H\u0097\u0001\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0014\u0010!\u001a\u00020\u0013*\u00020\u0010H\u0097\u0001\u00a2\u0006\u0004\u0008!\u0010\"J\u0014\u0010#\u001a\u00020\u0013*\u00020\u000fH\u0097\u0001\u00a2\u0006\u0004\u0008#\u0010\"J\u0014\u0010&\u001a\u00020%*\u00020$H\u0097\u0001\u00a2\u0006\u0004\u0008&\u0010\'J\u0014\u0010*\u001a\u00020)*\u00020(H\u0097\u0001\u00a2\u0006\u0004\u0008*\u0010+J\u0014\u0010,\u001a\u00020(*\u00020)H\u0097\u0001\u00a2\u0006\u0004\u0008,\u0010+R\u0016\u0010/\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R\u0016\u00101\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u0010.R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u00104R\u0014\u0010\u0003\u001a\u00020\u00108\u0016X\u0097\u0005\u00a2\u0006\u0006\u001a\u0004\u00086\u00107R\u0014\u00109\u001a\u00020\u00108\u0016X\u0097\u0005\u00a2\u0006\u0006\u001a\u0004\u00088\u00107\u00a8\u0006:"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/w3;",
        "Landroidx/compose/foundation/gestures/v3;",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "<init>",
        "(Landroidx/compose/ui/unit/e;)V",
        "",
        "i",
        "()V",
        "o",
        "w",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "z9",
        "",
        "l8",
        "Landroidx/compose/ui/unit/i;",
        "",
        "va",
        "(F)F",
        "Landroidx/compose/ui/unit/a0;",
        "s8",
        "(J)F",
        "",
        "f8",
        "(F)I",
        "Ha",
        "(J)I",
        "I4",
        "(I)F",
        "K4",
        "H",
        "F1",
        "(I)J",
        "I1",
        "(F)J",
        "i0",
        "Landroidx/compose/ui/unit/l;",
        "Lo0/j;",
        "U4",
        "(Landroidx/compose/ui/unit/l;)Lo0/j;",
        "Landroidx/compose/ui/unit/m;",
        "Lo0/n;",
        "E5",
        "(J)J",
        "O0",
        "b",
        "Z",
        "isReleased",
        "c",
        "isCanceled",
        "Lkotlinx/coroutines/sync/a;",
        "d",
        "Lkotlinx/coroutines/sync/a;",
        "mutex",
        "a",
        "()F",
        "s0",
        "fontScale",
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
.field public static final e:I


# instance fields
.field private final synthetic a:Landroidx/compose/ui/unit/e;

.field private b:Z

.field private c:Z

.field private final d:Lkotlinx/coroutines/sync/a;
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

.method public constructor <init>(Landroidx/compose/ui/unit/e;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/gestures/w3;->a:Landroidx/compose/ui/unit/e;

    .line 6
    new-instance p1, Lkotlinx/coroutines/sync/f;

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p1, v0}, Lkotlinx/coroutines/sync/f;-><init>(Z)V

    .line 12
    iput-object p1, p0, Landroidx/compose/foundation/gestures/w3;->d:Lkotlinx/coroutines/sync/a;

    .line 14
    return-void
.end method


# virtual methods
.method public E5(J)J
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/w3;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/e;->E5(J)J

    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public F1(I)J
    .locals 2
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/w3;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->F1(I)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public H(J)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/w3;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/o;->H(J)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public Ha(J)I
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/w3;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/e;->Ha(J)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public I1(F)J
    .locals 2
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/w3;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->I1(F)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public I4(I)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/w3;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public K4(F)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/w3;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->K4(F)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public O0(J)J
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/w3;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/e;->O0(J)J

    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public U4(Landroidx/compose/ui/unit/l;)Lo0/j;
    .locals 1
    .param p1    # Landroidx/compose/ui/unit/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/w3;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->U4(Landroidx/compose/ui/unit/l;)Lo0/j;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public a()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/w3;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/unit/e;->a()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public f8(F)I
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/w3;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final i()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/foundation/gestures/w3;->c:Z

    .line 4
    iget-object v1, p0, Landroidx/compose/foundation/gestures/w3;->d:Lkotlinx/coroutines/sync/a;

    .line 6
    invoke-interface {v1}, Lkotlinx/coroutines/sync/a;->c()Z

    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 12
    iget-object v1, p0, Landroidx/compose/foundation/gestures/w3;->d:Lkotlinx/coroutines/sync/a;

    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-static {v1, v2, v0, v2}, Lkotlinx/coroutines/sync/a$a;->d(Lkotlinx/coroutines/sync/a;Ljava/lang/Object;ILjava/lang/Object;)V

    .line 18
    :cond_0
    return-void
.end method

.method public i0(F)J
    .locals 2
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/w3;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/o;->i0(F)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public l8(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/foundation/gestures/w3$c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/compose/foundation/gestures/w3$c;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/gestures/w3$c;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/gestures/w3$c;->c:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/gestures/w3$c;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/gestures/w3$c;-><init>(Landroidx/compose/foundation/gestures/w3;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/compose/foundation/gestures/w3$c;->a:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/gestures/w3$c;->c:I

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 35
    if-ne v2, v4, :cond_1

    .line 37
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 43
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    throw p1

    .line 49
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 52
    iget-boolean p1, p0, Landroidx/compose/foundation/gestures/w3;->b:Z

    .line 54
    if-nez p1, :cond_4

    .line 56
    iget-boolean p1, p0, Landroidx/compose/foundation/gestures/w3;->c:Z

    .line 58
    if-nez p1, :cond_4

    .line 60
    iget-object p1, p0, Landroidx/compose/foundation/gestures/w3;->d:Lkotlinx/coroutines/sync/a;

    .line 62
    iput v4, v0, Landroidx/compose/foundation/gestures/w3$c;->c:I

    .line 64
    invoke-static {p1, v3, v0, v4, v3}, Lkotlinx/coroutines/sync/a$a;->b(Lkotlinx/coroutines/sync/a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 67
    move-result-object p1

    .line 68
    if-ne p1, v1, :cond_3

    .line 70
    return-object v1

    .line 71
    :cond_3
    :goto_1
    iget-object p1, p0, Landroidx/compose/foundation/gestures/w3;->d:Lkotlinx/coroutines/sync/a;

    .line 73
    invoke-static {p1, v3, v4, v3}, Lkotlinx/coroutines/sync/a$a;->d(Lkotlinx/coroutines/sync/a;Ljava/lang/Object;ILjava/lang/Object;)V

    .line 76
    :cond_4
    iget-boolean p1, p0, Landroidx/compose/foundation/gestures/w3;->b:Z

    .line 78
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 81
    move-result-object p1

    .line 82
    return-object p1
.end method

.method public final o()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/foundation/gestures/w3;->b:Z

    .line 4
    iget-object v1, p0, Landroidx/compose/foundation/gestures/w3;->d:Lkotlinx/coroutines/sync/a;

    .line 6
    invoke-interface {v1}, Lkotlinx/coroutines/sync/a;->c()Z

    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 12
    iget-object v1, p0, Landroidx/compose/foundation/gestures/w3;->d:Lkotlinx/coroutines/sync/a;

    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-static {v1, v2, v0, v2}, Lkotlinx/coroutines/sync/a$a;->d(Lkotlinx/coroutines/sync/a;Ljava/lang/Object;ILjava/lang/Object;)V

    .line 18
    :cond_0
    return-void
.end method

.method public s0()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/w3;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/unit/o;->s0()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public s8(J)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/w3;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/e;->s8(J)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public va(F)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/w3;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final w(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    instance-of v0, p1, Landroidx/compose/foundation/gestures/w3$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/compose/foundation/gestures/w3$b;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/gestures/w3$b;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/gestures/w3$b;->c:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/gestures/w3$b;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/gestures/w3$b;-><init>(Landroidx/compose/foundation/gestures/w3;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/compose/foundation/gestures/w3$b;->a:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/gestures/w3$b;->c:I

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
    iget-object p1, p0, Landroidx/compose/foundation/gestures/w3;->d:Lkotlinx/coroutines/sync/a;

    .line 53
    iput v3, v0, Landroidx/compose/foundation/gestures/w3$b;->c:I

    .line 55
    const/4 v2, 0x0

    .line 56
    invoke-static {p1, v2, v0, v3, v2}, Lkotlinx/coroutines/sync/a$a;->b(Lkotlinx/coroutines/sync/a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 59
    move-result-object p1

    .line 60
    if-ne p1, v1, :cond_3

    .line 62
    return-object v1

    .line 63
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 64
    iput-boolean p1, p0, Landroidx/compose/foundation/gestures/w3;->b:Z

    .line 66
    iput-boolean p1, p0, Landroidx/compose/foundation/gestures/w3;->c:Z

    .line 68
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    return-object p1
.end method

.method public z9(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    instance-of v0, p1, Landroidx/compose/foundation/gestures/w3$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/compose/foundation/gestures/w3$a;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/gestures/w3$a;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/gestures/w3$a;->c:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/gestures/w3$a;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/gestures/w3$a;-><init>(Landroidx/compose/foundation/gestures/w3;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/compose/foundation/gestures/w3$a;->a:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/gestures/w3$a;->c:I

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
    iput v3, v0, Landroidx/compose/foundation/gestures/w3$a;->c:I

    .line 53
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/gestures/w3;->l8(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 56
    move-result-object p1

    .line 57
    if-ne p1, v1, :cond_3

    .line 59
    return-object v1

    .line 60
    :cond_3
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    .line 62
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 65
    move-result p1

    .line 66
    if-eqz p1, :cond_4

    .line 68
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    return-object p1

    .line 71
    :cond_4
    new-instance p1, Landroidx/compose/foundation/gestures/GestureCancellationException;

    .line 73
    const-string v0, "The press gesture was canceled."

    .line 75
    invoke-direct {p1, v0}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 78
    throw p1
.end method
