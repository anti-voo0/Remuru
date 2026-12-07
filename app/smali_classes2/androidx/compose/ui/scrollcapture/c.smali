.class public final Landroidx/compose/ui/scrollcapture/c;
.super Ljava/lang/Object;
.source "ComposeScrollCaptureCallback.android.kt"

# interfaces
.implements Landroid/view/ScrollCaptureCallback;


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1f
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/scrollcapture/c$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u0001:\u0001\'B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ \u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0004H\u0082@\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u0014*\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0016J%\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\u000c\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\'\u0010 \u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008 \u0010!J5\u0010#\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u001b2\u000c\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010%\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010*R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010,R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010/R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u00101R\u0016\u00105\u001a\u0002038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u00104\u00a8\u00066"
    }
    d2 = {
        "Landroidx/compose/ui/scrollcapture/c;",
        "Landroid/view/ScrollCaptureCallback;",
        "Landroidx/compose/ui/semantics/z;",
        "node",
        "Landroidx/compose/ui/unit/t;",
        "viewportBoundsInWindow",
        "Lkotlinx/coroutines/r0;",
        "coroutineScope",
        "Landroidx/compose/ui/scrollcapture/c$a;",
        "listener",
        "Landroid/view/View;",
        "composeView",
        "<init>",
        "(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/unit/t;Lkotlinx/coroutines/r0;Landroidx/compose/ui/scrollcapture/c$a;Landroid/view/View;)V",
        "Landroid/view/ScrollCaptureSession;",
        "session",
        "captureArea",
        "g",
        "(Landroid/view/ScrollCaptureSession;Landroidx/compose/ui/unit/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroid/graphics/Canvas;",
        "",
        "e",
        "(Landroid/graphics/Canvas;)V",
        "f",
        "Landroid/os/CancellationSignal;",
        "signal",
        "Ljava/util/function/Consumer;",
        "Landroid/graphics/Rect;",
        "onReady",
        "onScrollCaptureSearch",
        "(Landroid/os/CancellationSignal;Ljava/util/function/Consumer;)V",
        "Ljava/lang/Runnable;",
        "onScrollCaptureStart",
        "(Landroid/view/ScrollCaptureSession;Landroid/os/CancellationSignal;Ljava/lang/Runnable;)V",
        "onComplete",
        "onScrollCaptureImageRequest",
        "(Landroid/view/ScrollCaptureSession;Landroid/os/CancellationSignal;Landroid/graphics/Rect;Ljava/util/function/Consumer;)V",
        "onScrollCaptureEnd",
        "(Ljava/lang/Runnable;)V",
        "a",
        "Landroidx/compose/ui/semantics/z;",
        "b",
        "Landroidx/compose/ui/unit/t;",
        "c",
        "Landroidx/compose/ui/scrollcapture/c$a;",
        "d",
        "Landroid/view/View;",
        "Lkotlinx/coroutines/r0;",
        "Landroidx/compose/ui/scrollcapture/g;",
        "Landroidx/compose/ui/scrollcapture/g;",
        "scrollTracker",
        "",
        "I",
        "requestCount",
        "ui"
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
.field public static final h:I = 0x8


# instance fields
.field private final a:Landroidx/compose/ui/semantics/z;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/ui/unit/t;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/ui/scrollcapture/c$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroid/view/View;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Lkotlinx/coroutines/r0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/ui/scrollcapture/g;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private g:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/unit/t;Lkotlinx/coroutines/r0;Landroidx/compose/ui/scrollcapture/c$a;Landroid/view/View;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/semantics/z;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/unit/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/scrollcapture/c$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/scrollcapture/c;->a:Landroidx/compose/ui/semantics/z;

    .line 6
    iput-object p2, p0, Landroidx/compose/ui/scrollcapture/c;->b:Landroidx/compose/ui/unit/t;

    .line 8
    iput-object p4, p0, Landroidx/compose/ui/scrollcapture/c;->c:Landroidx/compose/ui/scrollcapture/c$a;

    .line 10
    iput-object p5, p0, Landroidx/compose/ui/scrollcapture/c;->d:Landroid/view/View;

    .line 12
    sget-object p1, Landroidx/compose/ui/scrollcapture/f;->a:Landroidx/compose/ui/scrollcapture/f;

    .line 14
    invoke-static {p3, p1}, Lkotlinx/coroutines/s0;->m(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/r0;

    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Landroidx/compose/ui/scrollcapture/c;->e:Lkotlinx/coroutines/r0;

    .line 20
    new-instance p1, Landroidx/compose/ui/scrollcapture/g;

    .line 22
    invoke-virtual {p2}, Landroidx/compose/ui/unit/t;->r()I

    .line 25
    move-result p2

    .line 26
    new-instance p3, Landroidx/compose/ui/scrollcapture/c$f;

    .line 28
    const/4 p4, 0x0

    .line 29
    invoke-direct {p3, p0, p4}, Landroidx/compose/ui/scrollcapture/c$f;-><init>(Landroidx/compose/ui/scrollcapture/c;Lkotlin/coroutines/Continuation;)V

    .line 32
    invoke-direct {p1, p2, p3}, Landroidx/compose/ui/scrollcapture/g;-><init>(ILkotlin/jvm/functions/Function2;)V

    .line 35
    iput-object p1, p0, Landroidx/compose/ui/scrollcapture/c;->f:Landroidx/compose/ui/scrollcapture/g;

    .line 37
    return-void
.end method

.method public static final synthetic a(Landroidx/compose/ui/scrollcapture/c;)Landroidx/compose/ui/scrollcapture/c$a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/scrollcapture/c;->c:Landroidx/compose/ui/scrollcapture/c$a;

    .line 3
    return-object p0
.end method

.method public static final synthetic b(Landroidx/compose/ui/scrollcapture/c;)Landroidx/compose/ui/semantics/z;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/scrollcapture/c;->a:Landroidx/compose/ui/semantics/z;

    .line 3
    return-object p0
.end method

.method public static final synthetic c(Landroidx/compose/ui/scrollcapture/c;)Landroidx/compose/ui/scrollcapture/g;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/scrollcapture/c;->f:Landroidx/compose/ui/scrollcapture/g;

    .line 3
    return-object p0
.end method

.method public static final synthetic d(Landroidx/compose/ui/scrollcapture/c;Landroid/view/ScrollCaptureSession;Landroidx/compose/ui/unit/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/ui/scrollcapture/c;->g(Landroid/view/ScrollCaptureSession;Landroidx/compose/ui/unit/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final e(Landroid/graphics/Canvas;)V
    .locals 8

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 3
    sget-object v1, Lkotlin/random/Random;->a:Lkotlin/random/Random$Default;

    .line 5
    invoke-virtual {v1}, Lkotlin/random/Random$Default;->k()F

    .line 8
    move-result v1

    .line 9
    const/high16 v2, 0x43b40000    # 360.0f

    .line 11
    mul-float/2addr v1, v2

    .line 12
    const/16 v6, 0x10

    .line 14
    const/4 v7, 0x0

    .line 15
    const/high16 v2, 0x3f400000    # 0.75f

    .line 17
    const/high16 v3, 0x3f000000    # 0.5f

    .line 19
    const/high16 v4, 0x3f800000    # 1.0f

    .line 21
    const/4 v5, 0x0

    .line 22
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/graphics/h2$a;->B(Landroidx/compose/ui/graphics/h2$a;FFFFLandroidx/compose/ui/graphics/colorspace/j0;ILjava/lang/Object;)J

    .line 25
    move-result-wide v0

    .line 26
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/j2;->t(J)I

    .line 29
    move-result v0

    .line 30
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 33
    return-void
.end method

.method private final f(Landroid/graphics/Canvas;)V
    .locals 5

    .prologue
    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 6
    const/high16 v1, -0x10000

    .line 8
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 11
    const/high16 v1, 0x42400000    # 48.0f

    .line 13
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 16
    const/4 v1, 0x0

    .line 17
    const/high16 v2, 0x41a00000    # 20.0f

    .line 19
    invoke-virtual {p1, v1, v1, v2, v0}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 22
    invoke-virtual {p1}, Landroid/graphics/Canvas;->getWidth()I

    .line 25
    move-result v3

    .line 26
    int-to-float v3, v3

    .line 27
    invoke-virtual {p1, v3, v1, v2, v0}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 30
    invoke-virtual {p1}, Landroid/graphics/Canvas;->getWidth()I

    .line 33
    move-result v3

    .line 34
    int-to-float v3, v3

    .line 35
    invoke-virtual {p1}, Landroid/graphics/Canvas;->getHeight()I

    .line 38
    move-result v4

    .line 39
    int-to-float v4, v4

    .line 40
    invoke-virtual {p1, v3, v4, v2, v0}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 43
    invoke-virtual {p1}, Landroid/graphics/Canvas;->getHeight()I

    .line 46
    move-result v3

    .line 47
    int-to-float v3, v3

    .line 48
    invoke-virtual {p1, v1, v3, v2, v0}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 51
    iget v1, p0, Landroidx/compose/ui/scrollcapture/c;->g:I

    .line 53
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {p1}, Landroid/graphics/Canvas;->getWidth()I

    .line 60
    move-result v2

    .line 61
    int-to-float v2, v2

    .line 62
    const/high16 v3, 0x40000000    # 2.0f

    .line 64
    div-float/2addr v2, v3

    .line 65
    invoke-virtual {p1}, Landroid/graphics/Canvas;->getHeight()I

    .line 68
    move-result v4

    .line 69
    int-to-float v4, v4

    .line 70
    div-float/2addr v4, v3

    .line 71
    invoke-virtual {p1, v1, v2, v4, v0}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 74
    iget p1, p0, Landroidx/compose/ui/scrollcapture/c;->g:I

    .line 76
    add-int/lit8 p1, p1, 0x1

    .line 78
    iput p1, p0, Landroidx/compose/ui/scrollcapture/c;->g:I

    .line 80
    return-void
.end method

.method private final g(Landroid/view/ScrollCaptureSession;Landroidx/compose/ui/unit/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/ScrollCaptureSession;",
            "Landroidx/compose/ui/unit/t;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/unit/t;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p3, Landroidx/compose/ui/scrollcapture/c$d;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/compose/ui/scrollcapture/c$d;

    .line 8
    iget v1, v0, Landroidx/compose/ui/scrollcapture/c$d;->g:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/ui/scrollcapture/c$d;->g:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/ui/scrollcapture/c$d;

    .line 22
    invoke-direct {v0, p0, p3}, Landroidx/compose/ui/scrollcapture/c$d;-><init>(Landroidx/compose/ui/scrollcapture/c;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/compose/ui/scrollcapture/c$d;->e:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/ui/scrollcapture/c$d;->g:I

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
    iget p1, v0, Landroidx/compose/ui/scrollcapture/c$d;->d:I

    .line 41
    iget p2, v0, Landroidx/compose/ui/scrollcapture/c$d;->c:I

    .line 43
    iget-object v1, v0, Landroidx/compose/ui/scrollcapture/c$d;->b:Ljava/lang/Object;

    .line 45
    check-cast v1, Landroidx/compose/ui/unit/t;

    .line 47
    iget-object v0, v0, Landroidx/compose/ui/scrollcapture/c$d;->a:Ljava/lang/Object;

    .line 49
    invoke-static {v0}, Landroidx/compose/ui/scrollcapture/a;->a(Ljava/lang/Object;)Landroid/view/ScrollCaptureSession;

    .line 52
    move-result-object v0

    .line 53
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 56
    move-object p3, v0

    .line 57
    move-object v0, v1

    .line 58
    goto :goto_3

    .line 59
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 61
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 63
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 66
    throw p1

    .line 67
    :cond_2
    iget p1, v0, Landroidx/compose/ui/scrollcapture/c$d;->d:I

    .line 69
    iget p2, v0, Landroidx/compose/ui/scrollcapture/c$d;->c:I

    .line 71
    iget-object v2, v0, Landroidx/compose/ui/scrollcapture/c$d;->b:Ljava/lang/Object;

    .line 73
    check-cast v2, Landroidx/compose/ui/unit/t;

    .line 75
    iget-object v4, v0, Landroidx/compose/ui/scrollcapture/c$d;->a:Ljava/lang/Object;

    .line 77
    invoke-static {v4}, Landroidx/compose/ui/scrollcapture/a;->a(Ljava/lang/Object;)Landroid/view/ScrollCaptureSession;

    .line 80
    move-result-object v4

    .line 81
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 84
    move p3, p2

    .line 85
    move-object p2, v2

    .line 86
    move v2, p1

    .line 87
    move-object p1, v4

    .line 88
    goto :goto_1

    .line 89
    :cond_3
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 92
    invoke-virtual {p2}, Landroidx/compose/ui/unit/t;->B()I

    .line 95
    move-result p3

    .line 96
    invoke-virtual {p2}, Landroidx/compose/ui/unit/t;->j()I

    .line 99
    move-result v2

    .line 100
    iget-object v5, p0, Landroidx/compose/ui/scrollcapture/c;->f:Landroidx/compose/ui/scrollcapture/g;

    .line 102
    iput-object p1, v0, Landroidx/compose/ui/scrollcapture/c$d;->a:Ljava/lang/Object;

    .line 104
    iput-object p2, v0, Landroidx/compose/ui/scrollcapture/c$d;->b:Ljava/lang/Object;

    .line 106
    iput p3, v0, Landroidx/compose/ui/scrollcapture/c$d;->c:I

    .line 108
    iput v2, v0, Landroidx/compose/ui/scrollcapture/c$d;->d:I

    .line 110
    iput v4, v0, Landroidx/compose/ui/scrollcapture/c$d;->g:I

    .line 112
    invoke-virtual {v5, p3, v2, v0}, Landroidx/compose/ui/scrollcapture/g;->f(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 115
    move-result-object v4

    .line 116
    if-ne v4, v1, :cond_4

    .line 118
    goto :goto_2

    .line 119
    :cond_4
    :goto_1
    sget-object v4, Landroidx/compose/ui/scrollcapture/c$e;->b:Landroidx/compose/ui/scrollcapture/c$e;

    .line 121
    iput-object p1, v0, Landroidx/compose/ui/scrollcapture/c$d;->a:Ljava/lang/Object;

    .line 123
    iput-object p2, v0, Landroidx/compose/ui/scrollcapture/c$d;->b:Ljava/lang/Object;

    .line 125
    iput p3, v0, Landroidx/compose/ui/scrollcapture/c$d;->c:I

    .line 127
    iput v2, v0, Landroidx/compose/ui/scrollcapture/c$d;->d:I

    .line 129
    iput v3, v0, Landroidx/compose/ui/scrollcapture/c$d;->g:I

    .line 131
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 134
    move-result-object v3

    .line 135
    invoke-static {v3}, Landroidx/compose/runtime/b4;->a(Lkotlin/coroutines/CoroutineContext;)Landroidx/compose/runtime/a4;

    .line 138
    move-result-object v3

    .line 139
    invoke-interface {v3, v4, v0}, Landroidx/compose/runtime/a4;->z(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 142
    move-result-object v0

    .line 143
    if-ne v0, v1, :cond_5

    .line 145
    :goto_2
    return-object v1

    .line 146
    :cond_5
    move-object v0, p2

    .line 147
    move p2, p3

    .line 148
    move-object p3, p1

    .line 149
    move p1, v2

    .line 150
    :goto_3
    iget-object v1, p0, Landroidx/compose/ui/scrollcapture/c;->f:Landroidx/compose/ui/scrollcapture/g;

    .line 152
    invoke-virtual {v1, p2}, Landroidx/compose/ui/scrollcapture/g;->c(I)I

    .line 155
    move-result v2

    .line 156
    iget-object p2, p0, Landroidx/compose/ui/scrollcapture/c;->f:Landroidx/compose/ui/scrollcapture/g;

    .line 158
    invoke-virtual {p2, p1}, Landroidx/compose/ui/scrollcapture/g;->c(I)I

    .line 161
    move-result v4

    .line 162
    const/4 v1, 0x0

    .line 163
    const/4 v3, 0x0

    .line 164
    const/4 v5, 0x5

    .line 165
    const/4 v6, 0x0

    .line 166
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/unit/t;->h(Landroidx/compose/ui/unit/t;IIIIILjava/lang/Object;)Landroidx/compose/ui/unit/t;

    .line 169
    move-result-object p1

    .line 170
    if-ne v2, v4, :cond_6

    .line 172
    sget-object p1, Landroidx/compose/ui/unit/t;->e:Landroidx/compose/ui/unit/t$a;

    .line 174
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 177
    invoke-static {}, Landroidx/compose/ui/unit/t;->a()Landroidx/compose/ui/unit/t;

    .line 180
    move-result-object p1

    .line 181
    return-object p1

    .line 182
    :cond_6
    invoke-static {p3}, Landroidx/compose/ui/scrollcapture/b;->a(Landroid/view/ScrollCaptureSession;)Landroid/view/Surface;

    .line 185
    move-result-object p2

    .line 186
    invoke-virtual {p2}, Landroid/view/Surface;->lockHardwareCanvas()Landroid/graphics/Canvas;

    .line 189
    move-result-object p2

    .line 190
    :try_start_0
    invoke-virtual {p2}, Landroid/graphics/Canvas;->save()I

    .line 193
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->t()I

    .line 196
    move-result v0

    .line 197
    int-to-float v0, v0

    .line 198
    neg-float v0, v0

    .line 199
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->B()I

    .line 202
    move-result v1

    .line 203
    int-to-float v1, v1

    .line 204
    neg-float v1, v1

    .line 205
    invoke-virtual {p2, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 208
    iget-object v0, p0, Landroidx/compose/ui/scrollcapture/c;->b:Landroidx/compose/ui/unit/t;

    .line 210
    invoke-virtual {v0}, Landroidx/compose/ui/unit/t;->t()I

    .line 213
    move-result v0

    .line 214
    int-to-float v0, v0

    .line 215
    neg-float v0, v0

    .line 216
    iget-object v1, p0, Landroidx/compose/ui/scrollcapture/c;->b:Landroidx/compose/ui/unit/t;

    .line 218
    invoke-virtual {v1}, Landroidx/compose/ui/unit/t;->B()I

    .line 221
    move-result v1

    .line 222
    int-to-float v1, v1

    .line 223
    neg-float v1, v1

    .line 224
    invoke-virtual {p2, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 227
    iget-object v0, p0, Landroidx/compose/ui/scrollcapture/c;->d:Landroid/view/View;

    .line 229
    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 232
    move-result-object v0

    .line 233
    invoke-virtual {v0, p2}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 236
    invoke-static {p3}, Landroidx/compose/ui/scrollcapture/b;->a(Landroid/view/ScrollCaptureSession;)Landroid/view/Surface;

    .line 239
    move-result-object p3

    .line 240
    invoke-virtual {p3, p2}, Landroid/view/Surface;->unlockCanvasAndPost(Landroid/graphics/Canvas;)V

    .line 243
    iget-object p2, p0, Landroidx/compose/ui/scrollcapture/c;->f:Landroidx/compose/ui/scrollcapture/g;

    .line 245
    invoke-virtual {p2}, Landroidx/compose/ui/scrollcapture/g;->b()F

    .line 248
    move-result p2

    .line 249
    invoke-static {p2}, Lkotlin/math/MathKt;->L0(F)I

    .line 252
    move-result p2

    .line 253
    const/4 p3, 0x0

    .line 254
    invoke-virtual {p1, p3, p2}, Landroidx/compose/ui/unit/t;->N(II)Landroidx/compose/ui/unit/t;

    .line 257
    move-result-object p1

    .line 258
    return-object p1

    .line 259
    :catchall_0
    move-exception v0

    .line 260
    move-object p1, v0

    .line 261
    invoke-static {p3}, Landroidx/compose/ui/scrollcapture/b;->a(Landroid/view/ScrollCaptureSession;)Landroid/view/Surface;

    .line 264
    move-result-object p3

    .line 265
    invoke-virtual {p3, p2}, Landroid/view/Surface;->unlockCanvasAndPost(Landroid/graphics/Canvas;)V

    .line 268
    throw p1
.end method


# virtual methods
.method public onScrollCaptureEnd(Ljava/lang/Runnable;)V
    .locals 6
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/scrollcapture/c;->e:Lkotlinx/coroutines/r0;

    .line 3
    sget-object v1, Lkotlinx/coroutines/y2;->b:Lkotlinx/coroutines/y2;

    .line 5
    new-instance v3, Landroidx/compose/ui/scrollcapture/c$b;

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v3, p0, p1, v2}, Landroidx/compose/ui/scrollcapture/c$b;-><init>(Landroidx/compose/ui/scrollcapture/c;Ljava/lang/Runnable;Lkotlin/coroutines/Continuation;)V

    .line 11
    const/4 v4, 0x2

    .line 12
    const/4 v5, 0x0

    .line 13
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 16
    return-void
.end method

.method public onScrollCaptureImageRequest(Landroid/view/ScrollCaptureSession;Landroid/os/CancellationSignal;Landroid/graphics/Rect;Ljava/util/function/Consumer;)V
    .locals 7
    .param p1    # Landroid/view/ScrollCaptureSession;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/os/CancellationSignal;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroid/graphics/Rect;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/util/function/Consumer;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/ScrollCaptureSession;",
            "Landroid/os/CancellationSignal;",
            "Landroid/graphics/Rect;",
            "Ljava/util/function/Consumer<",
            "Landroid/graphics/Rect;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/scrollcapture/c;->e:Lkotlinx/coroutines/r0;

    .line 3
    new-instance v1, Landroidx/compose/ui/scrollcapture/c$c;

    .line 5
    const/4 v6, 0x0

    .line 6
    move-object v2, p0

    .line 7
    move-object v3, p1

    .line 8
    move-object v4, p3

    .line 9
    move-object v5, p4

    .line 10
    invoke-direct/range {v1 .. v6}, Landroidx/compose/ui/scrollcapture/c$c;-><init>(Landroidx/compose/ui/scrollcapture/c;Landroid/view/ScrollCaptureSession;Landroid/graphics/Rect;Ljava/util/function/Consumer;Lkotlin/coroutines/Continuation;)V

    .line 13
    invoke-static {v0, p2, v1}, Landroidx/compose/ui/scrollcapture/e;->b(Lkotlinx/coroutines/r0;Landroid/os/CancellationSignal;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/m2;

    .line 16
    return-void
.end method

.method public onScrollCaptureSearch(Landroid/os/CancellationSignal;Ljava/util/function/Consumer;)V
    .locals 0
    .param p1    # Landroid/os/CancellationSignal;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/function/Consumer;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/CancellationSignal;",
            "Ljava/util/function/Consumer<",
            "Landroid/graphics/Rect;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/ui/scrollcapture/c;->b:Landroidx/compose/ui/unit/t;

    .line 3
    invoke-static {p1}, Landroidx/compose/ui/graphics/v4;->a(Landroidx/compose/ui/unit/t;)Landroid/graphics/Rect;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p2, p1}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public onScrollCaptureStart(Landroid/view/ScrollCaptureSession;Landroid/os/CancellationSignal;Ljava/lang/Runnable;)V
    .locals 0
    .param p1    # Landroid/view/ScrollCaptureSession;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/os/CancellationSignal;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/lang/Runnable;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/ui/scrollcapture/c;->f:Landroidx/compose/ui/scrollcapture/g;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/scrollcapture/g;->d()V

    .line 6
    const/4 p1, 0x0

    .line 7
    iput p1, p0, Landroidx/compose/ui/scrollcapture/c;->g:I

    .line 9
    iget-object p1, p0, Landroidx/compose/ui/scrollcapture/c;->c:Landroidx/compose/ui/scrollcapture/c$a;

    .line 11
    invoke-interface {p1}, Landroidx/compose/ui/scrollcapture/c$a;->b()V

    .line 14
    invoke-interface {p3}, Ljava/lang/Runnable;->run()V

    .line 17
    return-void
.end method
