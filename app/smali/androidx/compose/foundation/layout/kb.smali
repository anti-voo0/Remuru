.class final Landroidx/compose/foundation/layout/kb;
.super Ljava/lang/Object;
.source "WindowInsetsConnection.android.kt"

# interfaces
.implements Landroidx/compose/ui/input/nestedscroll/a;
.implements Landroid/view/WindowInsetsAnimationControlListener;


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1e
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nWindowInsetsConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/WindowInsetsNestedScrollConnection\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,708:1\n351#2,11:709\n65#3:720\n69#3:723\n65#3:725\n69#3:728\n60#4:721\n70#4:724\n60#4:726\n70#4:729\n23#5:722\n23#5:727\n27#5:730\n27#5:731\n27#5:732\n*S KotlinDebug\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/WindowInsetsNestedScrollConnection\n*L\n202#1:709,11\n209#1:720\n209#1:723\n216#1:725\n216#1:728\n209#1:721\n209#1:724\n216#1:726\n216#1:729\n209#1:722\n216#1:727\n256#1:730\n257#1:731\n370#1:732\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010\u0008\n\u0002\u0008\u001d\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0082@\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J(\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001bH\u0082@\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010\"\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\"\u0010\u000fJ\u001f\u0010%\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010$\u001a\u00020#H\u0016\u00a2\u0006\u0004\u0008%\u0010&J\'\u0010(\u001a\u00020\u00132\u0006\u0010\'\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010$\u001a\u00020#H\u0016\u00a2\u0006\u0004\u0008(\u0010)J\u0018\u0010*\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0019H\u0096@\u00a2\u0006\u0004\u0008*\u0010+J \u0010,\u001a\u00020\u00192\u0006\u0010\'\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0019H\u0096@\u00a2\u0006\u0004\u0008,\u0010-J\u001f\u00101\u001a\u00020\r2\u0006\u0010.\u001a\u00020\u00102\u0006\u00100\u001a\u00020/H\u0016\u00a2\u0006\u0004\u00081\u00102J\r\u00103\u001a\u00020\r\u00a2\u0006\u0004\u00083\u0010\u000fJ\u0017\u00104\u001a\u00020\r2\u0006\u0010.\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u00084\u00105J\u0019\u00106\u001a\u00020\r2\u0008\u0010.\u001a\u0004\u0018\u00010\u0010H\u0016\u00a2\u0006\u0004\u00086\u00105R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u00087\u00108\u001a\u0004\u00089\u0010:R\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008;\u0010<\u001a\u0004\u0008=\u0010>R\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008?\u0010@\u001a\u0004\u0008A\u0010BR\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008C\u0010D\u001a\u0004\u0008E\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008G\u0010HR\u0016\u0010L\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008J\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008N\u0010OR\u0016\u0010S\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Q\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008U\u0010VR \u0010Z\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010X8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008 \u0010Y\u00a8\u0006["
    }
    d2 = {
        "Landroidx/compose/foundation/layout/kb;",
        "Landroidx/compose/ui/input/nestedscroll/a;",
        "Landroid/view/WindowInsetsAnimationControlListener;",
        "Landroidx/compose/foundation/layout/k;",
        "windowInsets",
        "Landroid/view/View;",
        "view",
        "Landroidx/compose/foundation/layout/s9;",
        "sideCalculator",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "<init>",
        "(Landroidx/compose/foundation/layout/k;Landroid/view/View;Landroidx/compose/foundation/layout/s9;Landroidx/compose/ui/unit/e;)V",
        "",
        "t",
        "()V",
        "Landroid/view/WindowInsetsAnimationController;",
        "n",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lo0/g;",
        "available",
        "",
        "scrollAmount",
        "u",
        "(JF)J",
        "Landroidx/compose/ui/unit/d0;",
        "flingAmount",
        "",
        "towardShown",
        "m",
        "(JFZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "inset",
        "j",
        "(F)V",
        "k",
        "Landroidx/compose/ui/input/nestedscroll/g;",
        "source",
        "ja",
        "(JI)J",
        "consumed",
        "L2",
        "(JJI)J",
        "k5",
        "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "M0",
        "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "controller",
        "",
        "types",
        "onReady",
        "(Landroid/view/WindowInsetsAnimationController;I)V",
        "l",
        "onFinished",
        "(Landroid/view/WindowInsetsAnimationController;)V",
        "onCancelled",
        "a",
        "Landroidx/compose/foundation/layout/k;",
        "r",
        "()Landroidx/compose/foundation/layout/k;",
        "b",
        "Landroid/view/View;",
        "q",
        "()Landroid/view/View;",
        "c",
        "Landroidx/compose/foundation/layout/s9;",
        "p",
        "()Landroidx/compose/foundation/layout/s9;",
        "d",
        "Landroidx/compose/ui/unit/e;",
        "o",
        "()Landroidx/compose/ui/unit/e;",
        "e",
        "Landroid/view/WindowInsetsAnimationController;",
        "animationController",
        "f",
        "Z",
        "isControllerRequested",
        "Landroid/os/CancellationSignal;",
        "g",
        "Landroid/os/CancellationSignal;",
        "cancellationSignal",
        "h",
        "F",
        "partialConsumption",
        "Lkotlinx/coroutines/m2;",
        "i",
        "Lkotlinx/coroutines/m2;",
        "animationJob",
        "Lkotlinx/coroutines/n;",
        "Lkotlinx/coroutines/n;",
        "continuation",
        "foundation-layout"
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
        "SMAP\nWindowInsetsConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/WindowInsetsNestedScrollConnection\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,708:1\n351#2,11:709\n65#3:720\n69#3:723\n65#3:725\n69#3:728\n60#4:721\n70#4:724\n60#4:726\n70#4:729\n23#5:722\n23#5:727\n27#5:730\n27#5:731\n27#5:732\n*S KotlinDebug\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/WindowInsetsNestedScrollConnection\n*L\n202#1:709,11\n209#1:720\n209#1:723\n216#1:725\n216#1:728\n209#1:721\n209#1:724\n216#1:726\n216#1:729\n209#1:722\n216#1:727\n256#1:730\n257#1:731\n370#1:732\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/compose/foundation/layout/k;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroid/view/View;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/foundation/layout/s9;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Landroid/view/WindowInsetsAnimationController;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:Z

.field private final g:Landroid/os/CancellationSignal;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:F

.field private i:Lkotlinx/coroutines/m2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private j:Lkotlinx/coroutines/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/n<",
            "-",
            "Landroid/view/WindowInsetsAnimationController;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/layout/k;Landroid/view/View;Landroidx/compose/foundation/layout/s9;Landroidx/compose/ui/unit/e;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/layout/k;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/layout/s9;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/kb;->a:Landroidx/compose/foundation/layout/k;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/layout/kb;->b:Landroid/view/View;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/layout/kb;->c:Landroidx/compose/foundation/layout/s9;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/layout/kb;->d:Landroidx/compose/ui/unit/e;

    .line 12
    new-instance p1, Landroid/os/CancellationSignal;

    .line 14
    invoke-direct {p1}, Landroid/os/CancellationSignal;-><init>()V

    .line 17
    iput-object p1, p0, Landroidx/compose/foundation/layout/kb;->g:Landroid/os/CancellationSignal;

    .line 19
    return-void
.end method

.method public static a(Ljava/lang/Throwable;Landroid/view/WindowInsetsAnimationController;Lkotlin/coroutines/CoroutineContext;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static final synthetic b(Landroidx/compose/foundation/layout/kb;F)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/layout/kb;->j(F)V

    .line 4
    return-void
.end method

.method public static final synthetic c(Landroidx/compose/foundation/layout/kb;JFZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Landroidx/compose/foundation/layout/kb;->m(JFZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic d(Landroidx/compose/foundation/layout/kb;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/layout/kb;->n(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(Landroidx/compose/foundation/layout/kb;)Lkotlinx/coroutines/m2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/layout/kb;->i:Lkotlinx/coroutines/m2;

    .line 3
    return-object p0
.end method

.method public static final synthetic f(Landroidx/compose/foundation/layout/kb;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/layout/kb;->t()V

    .line 4
    return-void
.end method

.method public static final synthetic g(Landroidx/compose/foundation/layout/kb;Landroid/view/WindowInsetsAnimationController;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/layout/kb;->e:Landroid/view/WindowInsetsAnimationController;

    .line 3
    return-void
.end method

.method public static final synthetic h(Landroidx/compose/foundation/layout/kb;Lkotlinx/coroutines/m2;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/layout/kb;->i:Lkotlinx/coroutines/m2;

    .line 3
    return-void
.end method

.method public static final synthetic i(Landroidx/compose/foundation/layout/kb;Lkotlinx/coroutines/n;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/layout/kb;->j:Lkotlinx/coroutines/n;

    .line 3
    return-void
.end method

.method private final j(F)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/kb;->e:Landroid/view/WindowInsetsAnimationController;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/compose/foundation/layout/za;->a(Landroid/view/WindowInsetsAnimationController;)Landroid/graphics/Insets;

    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Landroidx/compose/foundation/layout/kb;->c:Landroidx/compose/foundation/layout/s9;

    .line 11
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 14
    move-result p1

    .line 15
    invoke-interface {v2, v1, p1}, Landroidx/compose/foundation/layout/s9;->e(Landroid/graphics/Insets;I)Landroid/graphics/Insets;

    .line 18
    move-result-object p1

    .line 19
    const/high16 v1, 0x3f800000    # 1.0f

    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-static {v0, p1, v1, v2}, Landroidx/compose/foundation/layout/ab;->a(Landroid/view/WindowInsetsAnimationController;Landroid/graphics/Insets;FF)V

    .line 25
    :cond_0
    return-void
.end method

.method private final k()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/kb;->e:Landroid/view/WindowInsetsAnimationController;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/compose/foundation/layout/ib;->a(Landroid/view/WindowInsetsAnimationController;)Z

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    iget-object v0, p0, Landroidx/compose/foundation/layout/kb;->e:Landroid/view/WindowInsetsAnimationController;

    .line 14
    if-eqz v0, :cond_0

    .line 16
    iget-object v1, p0, Landroidx/compose/foundation/layout/kb;->a:Landroidx/compose/foundation/layout/k;

    .line 18
    invoke-virtual {v1}, Landroidx/compose/foundation/layout/k;->g()Z

    .line 21
    move-result v1

    .line 22
    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/hb;->a(Landroid/view/WindowInsetsAnimationController;Z)V

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    iput-object v0, p0, Landroidx/compose/foundation/layout/kb;->e:Landroid/view/WindowInsetsAnimationController;

    .line 28
    iget-object v1, p0, Landroidx/compose/foundation/layout/kb;->j:Lkotlinx/coroutines/n;

    .line 30
    if-eqz v1, :cond_1

    .line 32
    sget-object v2, Landroidx/compose/foundation/layout/kb$a;->a:Landroidx/compose/foundation/layout/kb$a;

    .line 34
    invoke-interface {v1, v0, v2}, Lkotlinx/coroutines/n;->M(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V

    .line 37
    :cond_1
    iput-object v0, p0, Landroidx/compose/foundation/layout/kb;->j:Lkotlinx/coroutines/n;

    .line 39
    iget-object v1, p0, Landroidx/compose/foundation/layout/kb;->i:Lkotlinx/coroutines/m2;

    .line 41
    if-eqz v1, :cond_2

    .line 43
    new-instance v2, Landroidx/compose/foundation/layout/ra;

    .line 45
    invoke-direct {v2}, Landroidx/compose/foundation/layout/ra;-><init>()V

    .line 48
    invoke-interface {v1, v2}, Lkotlinx/coroutines/m2;->d(Ljava/util/concurrent/CancellationException;)V

    .line 51
    :cond_2
    iput-object v0, p0, Landroidx/compose/foundation/layout/kb;->i:Lkotlinx/coroutines/m2;

    .line 53
    const/4 v0, 0x0

    .line 54
    iput v0, p0, Landroidx/compose/foundation/layout/kb;->h:F

    .line 56
    const/4 v0, 0x0

    .line 57
    iput-boolean v0, p0, Landroidx/compose/foundation/layout/kb;->f:Z

    .line 59
    return-void
.end method

.method private final m(JFZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JFZ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/unit/d0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move/from16 v0, p3

    .line 5
    move/from16 v2, p4

    .line 7
    move-object/from16 v3, p5

    .line 9
    instance-of v4, v3, Landroidx/compose/foundation/layout/kb$c;

    .line 11
    if-eqz v4, :cond_0

    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Landroidx/compose/foundation/layout/kb$c;

    .line 16
    iget v5, v4, Landroidx/compose/foundation/layout/kb$c;->f:I

    .line 18
    const/high16 v6, -0x80000000

    .line 20
    and-int v7, v5, v6

    .line 22
    if-eqz v7, :cond_0

    .line 24
    sub-int/2addr v5, v6

    .line 25
    iput v5, v4, Landroidx/compose/foundation/layout/kb$c;->f:I

    .line 27
    :goto_0
    move-object v11, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Landroidx/compose/foundation/layout/kb$c;

    .line 31
    invoke-direct {v4, v1, v3}, Landroidx/compose/foundation/layout/kb$c;-><init>(Landroidx/compose/foundation/layout/kb;Lkotlin/coroutines/Continuation;)V

    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v11, Landroidx/compose/foundation/layout/kb$c;->d:Ljava/lang/Object;

    .line 37
    sget-object v12, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 39
    iget v4, v11, Landroidx/compose/foundation/layout/kb$c;->f:I

    .line 41
    const/4 v5, 0x0

    .line 42
    const/4 v8, 0x3

    .line 43
    const/4 v13, 0x2

    .line 44
    const/4 v6, 0x1

    .line 45
    const/4 v9, 0x0

    .line 46
    if-eqz v4, :cond_4

    .line 48
    if-eq v4, v6, :cond_3

    .line 50
    if-eq v4, v13, :cond_2

    .line 52
    if-ne v4, v8, :cond_1

    .line 54
    iget-wide v4, v11, Landroidx/compose/foundation/layout/kb$c;->a:J

    .line 56
    invoke-static {v3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 59
    goto/16 :goto_6

    .line 61
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 63
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 65
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 68
    throw v0

    .line 69
    :cond_2
    iget-wide v4, v11, Landroidx/compose/foundation/layout/kb$c;->a:J

    .line 71
    iget-object v0, v11, Landroidx/compose/foundation/layout/kb$c;->c:Ljava/lang/Object;

    .line 73
    check-cast v0, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 75
    invoke-static {v3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 78
    goto/16 :goto_9

    .line 80
    :cond_3
    iget v0, v11, Landroidx/compose/foundation/layout/kb$c;->b:F

    .line 82
    iget-wide v14, v11, Landroidx/compose/foundation/layout/kb$c;->a:J

    .line 84
    invoke-static {v3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 87
    move-object v4, v3

    .line 88
    :goto_2
    move v3, v0

    .line 89
    goto :goto_3

    .line 90
    :cond_4
    invoke-static {v3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 93
    iget-object v3, v1, Landroidx/compose/foundation/layout/kb;->i:Lkotlinx/coroutines/m2;

    .line 95
    if-eqz v3, :cond_5

    .line 97
    new-instance v4, Landroidx/compose/foundation/layout/ra;

    .line 99
    invoke-direct {v4}, Landroidx/compose/foundation/layout/ra;-><init>()V

    .line 102
    invoke-interface {v3, v4}, Lkotlinx/coroutines/m2;->d(Ljava/util/concurrent/CancellationException;)V

    .line 105
    :cond_5
    iput-object v5, v1, Landroidx/compose/foundation/layout/kb;->i:Lkotlinx/coroutines/m2;

    .line 107
    iput v9, v1, Landroidx/compose/foundation/layout/kb;->h:F

    .line 109
    cmpg-float v3, v0, v9

    .line 111
    if-nez v3, :cond_6

    .line 113
    if-eqz v2, :cond_7

    .line 115
    :cond_6
    iget-object v3, v1, Landroidx/compose/foundation/layout/kb;->e:Landroid/view/WindowInsetsAnimationController;

    .line 117
    if-nez v3, :cond_8

    .line 119
    iget-object v3, v1, Landroidx/compose/foundation/layout/kb;->a:Landroidx/compose/foundation/layout/k;

    .line 121
    invoke-virtual {v3}, Landroidx/compose/foundation/layout/k;->g()Z

    .line 124
    move-result v3

    .line 125
    if-ne v3, v2, :cond_8

    .line 127
    :cond_7
    sget-object v0, Landroidx/compose/ui/unit/d0;->b:Landroidx/compose/ui/unit/d0$a;

    .line 129
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    invoke-static {}, Landroidx/compose/ui/unit/d0;->a()J

    .line 135
    move-result-wide v2

    .line 136
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/d0;->b(J)Landroidx/compose/ui/unit/d0;

    .line 139
    move-result-object v0

    .line 140
    return-object v0

    .line 141
    :cond_8
    move-wide/from16 v2, p1

    .line 143
    iput-wide v2, v11, Landroidx/compose/foundation/layout/kb$c;->a:J

    .line 145
    iput v0, v11, Landroidx/compose/foundation/layout/kb$c;->b:F

    .line 147
    iput v6, v11, Landroidx/compose/foundation/layout/kb$c;->f:I

    .line 149
    invoke-direct {v1, v11}, Landroidx/compose/foundation/layout/kb;->n(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 152
    move-result-object v4

    .line 153
    if-ne v4, v12, :cond_9

    .line 155
    goto/16 :goto_8

    .line 157
    :cond_9
    move-wide v14, v2

    .line 158
    goto :goto_2

    .line 159
    :goto_3
    invoke-static {v4}, Landroidx/compose/foundation/layout/eb;->a(Ljava/lang/Object;)Landroid/view/WindowInsetsAnimationController;

    .line 162
    move-result-object v0

    .line 163
    if-nez v0, :cond_a

    .line 165
    sget-object v0, Landroidx/compose/ui/unit/d0;->b:Landroidx/compose/ui/unit/d0$a;

    .line 167
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 170
    invoke-static {}, Landroidx/compose/ui/unit/d0;->a()J

    .line 173
    move-result-wide v2

    .line 174
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/d0;->b(J)Landroidx/compose/ui/unit/d0;

    .line 177
    move-result-object v0

    .line 178
    return-object v0

    .line 179
    :cond_a
    iget-object v2, v1, Landroidx/compose/foundation/layout/kb;->c:Landroidx/compose/foundation/layout/s9;

    .line 181
    invoke-static {v0}, Landroidx/compose/foundation/layout/fb;->a(Landroid/view/WindowInsetsAnimationController;)Landroid/graphics/Insets;

    .line 184
    move-result-object v4

    .line 185
    invoke-interface {v2, v4}, Landroidx/compose/foundation/layout/s9;->f(Landroid/graphics/Insets;)I

    .line 188
    move-result v2

    .line 189
    iget-object v4, v1, Landroidx/compose/foundation/layout/kb;->c:Landroidx/compose/foundation/layout/s9;

    .line 191
    invoke-static {v0}, Landroidx/compose/foundation/layout/gb;->a(Landroid/view/WindowInsetsAnimationController;)Landroid/graphics/Insets;

    .line 194
    move-result-object v7

    .line 195
    invoke-interface {v4, v7}, Landroidx/compose/foundation/layout/s9;->f(Landroid/graphics/Insets;)I

    .line 198
    move-result v4

    .line 199
    invoke-static {v0}, Landroidx/compose/foundation/layout/za;->a(Landroid/view/WindowInsetsAnimationController;)Landroid/graphics/Insets;

    .line 202
    move-result-object v7

    .line 203
    iget-object v10, v1, Landroidx/compose/foundation/layout/kb;->c:Landroidx/compose/foundation/layout/s9;

    .line 205
    invoke-interface {v10, v7}, Landroidx/compose/foundation/layout/s9;->f(Landroid/graphics/Insets;)I

    .line 208
    move-result v7

    .line 209
    cmpg-float v10, v3, v9

    .line 211
    const/16 v16, 0x0

    .line 213
    if-gtz v10, :cond_b

    .line 215
    if-eq v7, v2, :cond_c

    .line 217
    :cond_b
    cmpl-float v10, v3, v9

    .line 219
    if-ltz v10, :cond_e

    .line 221
    if-ne v7, v4, :cond_e

    .line 223
    :cond_c
    if-ne v7, v4, :cond_d

    .line 225
    goto :goto_4

    .line 226
    :cond_d
    move/from16 v6, v16

    .line 228
    :goto_4
    invoke-static {v0, v6}, Landroidx/compose/foundation/layout/hb;->a(Landroid/view/WindowInsetsAnimationController;Z)V

    .line 231
    iput-object v5, v1, Landroidx/compose/foundation/layout/kb;->e:Landroid/view/WindowInsetsAnimationController;

    .line 233
    sget-object v0, Landroidx/compose/ui/unit/d0;->b:Landroidx/compose/ui/unit/d0$a;

    .line 235
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 238
    invoke-static {}, Landroidx/compose/ui/unit/d0;->a()J

    .line 241
    move-result-wide v2

    .line 242
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/d0;->b(J)Landroidx/compose/ui/unit/d0;

    .line 245
    move-result-object v0

    .line 246
    return-object v0

    .line 247
    :cond_e
    new-instance v5, Landroidx/compose/foundation/layout/aa;

    .line 249
    iget-object v10, v1, Landroidx/compose/foundation/layout/kb;->d:Landroidx/compose/ui/unit/e;

    .line 251
    invoke-direct {v5, v10}, Landroidx/compose/foundation/layout/aa;-><init>(Landroidx/compose/ui/unit/e;)V

    .line 254
    int-to-float v10, v7

    .line 255
    invoke-virtual {v5, v3}, Landroidx/compose/foundation/layout/aa;->f(F)F

    .line 258
    move-result v17

    .line 259
    add-float v10, v10, v17

    .line 261
    int-to-float v6, v2

    .line 262
    sub-float v17, v10, v6

    .line 264
    sub-int v13, v4, v2

    .line 266
    int-to-float v13, v13

    .line 267
    div-float v17, v17, v13

    .line 269
    const/high16 v13, 0x3f000000    # 0.5f

    .line 271
    cmpl-float v13, v17, v13

    .line 273
    if-lez v13, :cond_f

    .line 275
    const/16 v16, 0x1

    .line 277
    :cond_f
    move v13, v3

    .line 278
    if-eqz v16, :cond_10

    .line 280
    move v3, v4

    .line 281
    goto :goto_5

    .line 282
    :cond_10
    move v3, v2

    .line 283
    :goto_5
    int-to-float v9, v4

    .line 284
    cmpl-float v9, v10, v9

    .line 286
    if-gtz v9, :cond_11

    .line 288
    cmpg-float v6, v10, v6

    .line 290
    if-gez v6, :cond_12

    .line 292
    :cond_11
    move v6, v4

    .line 293
    move-object v4, v5

    .line 294
    move/from16 v9, v16

    .line 296
    move-object v5, v0

    .line 297
    move v0, v2

    .line 298
    move v2, v7

    .line 299
    goto :goto_7

    .line 300
    :cond_12
    move-object v5, v0

    .line 301
    new-instance v0, Landroidx/compose/foundation/layout/kb$e;

    .line 303
    move v2, v7

    .line 304
    const/4 v7, 0x0

    .line 305
    move v4, v13

    .line 306
    move/from16 v6, v16

    .line 308
    invoke-direct/range {v0 .. v7}, Landroidx/compose/foundation/layout/kb$e;-><init>(Landroidx/compose/foundation/layout/kb;IIFLandroid/view/WindowInsetsAnimationController;ZLkotlin/coroutines/Continuation;)V

    .line 311
    iput-wide v14, v11, Landroidx/compose/foundation/layout/kb$c;->a:J

    .line 313
    iput v8, v11, Landroidx/compose/foundation/layout/kb$c;->f:I

    .line 315
    invoke-static {v0, v11}, Lkotlinx/coroutines/s0;->g(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 318
    move-result-object v0

    .line 319
    if-ne v0, v12, :cond_13

    .line 321
    goto :goto_8

    .line 322
    :cond_13
    move-wide v4, v14

    .line 323
    :goto_6
    iget-object v0, v1, Landroidx/compose/foundation/layout/kb;->c:Landroidx/compose/foundation/layout/s9;

    .line 325
    const/4 v2, 0x0

    .line 326
    invoke-interface {v0, v4, v5, v2}, Landroidx/compose/foundation/layout/s9;->g(JF)J

    .line 329
    move-result-wide v2

    .line 330
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/d0;->b(J)Landroidx/compose/ui/unit/d0;

    .line 333
    move-result-object v0

    .line 334
    return-object v0

    .line 335
    :goto_7
    new-instance v7, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 337
    invoke-direct {v7}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 340
    move-object v8, v5

    .line 341
    move v5, v0

    .line 342
    new-instance v0, Landroidx/compose/foundation/layout/kb$d;

    .line 344
    const/4 v10, 0x0

    .line 345
    move v3, v13

    .line 346
    invoke-direct/range {v0 .. v10}, Landroidx/compose/foundation/layout/kb$d;-><init>(Landroidx/compose/foundation/layout/kb;IFLandroidx/compose/foundation/layout/aa;IILkotlin/jvm/internal/Ref$FloatRef;Landroid/view/WindowInsetsAnimationController;ZLkotlin/coroutines/Continuation;)V

    .line 349
    iput-object v7, v11, Landroidx/compose/foundation/layout/kb$c;->c:Ljava/lang/Object;

    .line 351
    iput-wide v14, v11, Landroidx/compose/foundation/layout/kb$c;->a:J

    .line 353
    const/4 v2, 0x2

    .line 354
    iput v2, v11, Landroidx/compose/foundation/layout/kb$c;->f:I

    .line 356
    invoke-static {v0, v11}, Lkotlinx/coroutines/s0;->g(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 359
    move-result-object v0

    .line 360
    if-ne v0, v12, :cond_14

    .line 362
    :goto_8
    return-object v12

    .line 363
    :cond_14
    move-object v0, v7

    .line 364
    move-wide v4, v14

    .line 365
    :goto_9
    iget-object v2, v1, Landroidx/compose/foundation/layout/kb;->c:Landroidx/compose/foundation/layout/s9;

    .line 367
    iget v0, v0, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 369
    invoke-interface {v2, v4, v5, v0}, Landroidx/compose/foundation/layout/s9;->g(JF)J

    .line 372
    move-result-wide v2

    .line 373
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/d0;->b(J)Landroidx/compose/ui/unit/d0;

    .line 376
    move-result-object v0

    .line 377
    return-object v0
.end method

.method private final n(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroid/view/WindowInsetsAnimationController;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/kb;->e:Landroid/view/WindowInsetsAnimationController;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Lkotlinx/coroutines/p;

    .line 7
    invoke-static {p1}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->e(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 10
    move-result-object p1

    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, p1, v1}, Lkotlinx/coroutines/p;-><init>(Lkotlin/coroutines/Continuation;I)V

    .line 15
    invoke-virtual {v0}, Lkotlinx/coroutines/p;->j0()V

    .line 18
    iput-object v0, p0, Landroidx/compose/foundation/layout/kb;->j:Lkotlinx/coroutines/n;

    .line 20
    invoke-direct {p0}, Landroidx/compose/foundation/layout/kb;->t()V

    .line 23
    invoke-virtual {v0}, Lkotlinx/coroutines/p;->x()Ljava/lang/Object;

    .line 26
    move-result-object p1

    .line 27
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    return-object p1

    .line 30
    :cond_0
    return-object v0
.end method

.method private static final s(Ljava/lang/Throwable;Landroid/view/WindowInsetsAnimationController;Lkotlin/coroutines/CoroutineContext;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private final t()V
    .locals 8

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/kb;->f:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Landroidx/compose/foundation/layout/kb;->f:Z

    .line 8
    iget-object v0, p0, Landroidx/compose/foundation/layout/kb;->b:Landroid/view/View;

    .line 10
    invoke-static {v0}, Landroidx/compose/foundation/layout/bb;->a(Landroid/view/View;)Landroid/view/WindowInsetsController;

    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_0

    .line 16
    iget-object v0, p0, Landroidx/compose/foundation/layout/kb;->a:Landroidx/compose/foundation/layout/k;

    .line 18
    invoke-virtual {v0}, Landroidx/compose/foundation/layout/k;->f()I

    .line 21
    move-result v2

    .line 22
    iget-object v6, p0, Landroidx/compose/foundation/layout/kb;->g:Landroid/os/CancellationSignal;

    .line 24
    invoke-static {p0}, Landroidx/compose/foundation/layout/cb;->a(Ljava/lang/Object;)Landroid/view/WindowInsetsAnimationControlListener;

    .line 27
    move-result-object v7

    .line 28
    const-wide/16 v3, -0x1

    .line 30
    const/4 v5, 0x0

    .line 31
    invoke-static/range {v1 .. v7}, Landroidx/compose/foundation/layout/db;->a(Landroid/view/WindowInsetsController;IJLandroid/view/animation/Interpolator;Landroid/os/CancellationSignal;Landroid/view/WindowInsetsAnimationControlListener;)V

    .line 34
    :cond_0
    return-void
.end method

.method private final u(JF)J
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/kb;->i:Lkotlinx/coroutines/m2;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Landroidx/compose/foundation/layout/ra;

    .line 7
    invoke-direct {v1}, Landroidx/compose/foundation/layout/ra;-><init>()V

    .line 10
    invoke-interface {v0, v1}, Lkotlinx/coroutines/m2;->d(Ljava/util/concurrent/CancellationException;)V

    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Landroidx/compose/foundation/layout/kb;->i:Lkotlinx/coroutines/m2;

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/layout/kb;->e:Landroid/view/WindowInsetsAnimationController;

    .line 18
    const/4 v1, 0x0

    .line 19
    cmpg-float v2, p3, v1

    .line 21
    if-nez v2, :cond_1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    iget-object v2, p0, Landroidx/compose/foundation/layout/kb;->a:Landroidx/compose/foundation/layout/k;

    .line 26
    invoke-virtual {v2}, Landroidx/compose/foundation/layout/k;->g()Z

    .line 29
    move-result v2

    .line 30
    cmpl-float v3, p3, v1

    .line 32
    if-lez v3, :cond_2

    .line 34
    const/4 v4, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const/4 v4, 0x0

    .line 37
    :goto_0
    if-ne v2, v4, :cond_3

    .line 39
    if-nez v0, :cond_3

    .line 41
    :goto_1
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 43
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {}, Lo0/g;->c()J

    .line 49
    move-result-wide p1

    .line 50
    return-wide p1

    .line 51
    :cond_3
    if-nez v0, :cond_4

    .line 53
    iput v1, p0, Landroidx/compose/foundation/layout/kb;->h:F

    .line 55
    invoke-direct {p0}, Landroidx/compose/foundation/layout/kb;->t()V

    .line 58
    iget-object p3, p0, Landroidx/compose/foundation/layout/kb;->c:Landroidx/compose/foundation/layout/s9;

    .line 60
    invoke-interface {p3, p1, p2}, Landroidx/compose/foundation/layout/s9;->c(J)J

    .line 63
    move-result-wide p1

    .line 64
    return-wide p1

    .line 65
    :cond_4
    iget-object v2, p0, Landroidx/compose/foundation/layout/kb;->c:Landroidx/compose/foundation/layout/s9;

    .line 67
    invoke-static {v0}, Landroidx/compose/foundation/layout/fb;->a(Landroid/view/WindowInsetsAnimationController;)Landroid/graphics/Insets;

    .line 70
    move-result-object v4

    .line 71
    invoke-interface {v2, v4}, Landroidx/compose/foundation/layout/s9;->f(Landroid/graphics/Insets;)I

    .line 74
    move-result v2

    .line 75
    iget-object v4, p0, Landroidx/compose/foundation/layout/kb;->c:Landroidx/compose/foundation/layout/s9;

    .line 77
    invoke-static {v0}, Landroidx/compose/foundation/layout/gb;->a(Landroid/view/WindowInsetsAnimationController;)Landroid/graphics/Insets;

    .line 80
    move-result-object v5

    .line 81
    invoke-interface {v4, v5}, Landroidx/compose/foundation/layout/s9;->f(Landroid/graphics/Insets;)I

    .line 84
    move-result v4

    .line 85
    invoke-static {v0}, Landroidx/compose/foundation/layout/za;->a(Landroid/view/WindowInsetsAnimationController;)Landroid/graphics/Insets;

    .line 88
    move-result-object v5

    .line 89
    iget-object v6, p0, Landroidx/compose/foundation/layout/kb;->c:Landroidx/compose/foundation/layout/s9;

    .line 91
    invoke-interface {v6, v5}, Landroidx/compose/foundation/layout/s9;->f(Landroid/graphics/Insets;)I

    .line 94
    move-result v6

    .line 95
    if-lez v3, :cond_5

    .line 97
    move v3, v4

    .line 98
    goto :goto_2

    .line 99
    :cond_5
    move v3, v2

    .line 100
    :goto_2
    if-ne v6, v3, :cond_6

    .line 102
    iput v1, p0, Landroidx/compose/foundation/layout/kb;->h:F

    .line 104
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 106
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    invoke-static {}, Lo0/g;->c()J

    .line 112
    move-result-wide p1

    .line 113
    return-wide p1

    .line 114
    :cond_6
    int-to-float v3, v6

    .line 115
    add-float/2addr v3, p3

    .line 116
    iget p3, p0, Landroidx/compose/foundation/layout/kb;->h:F

    .line 118
    add-float/2addr v3, p3

    .line 119
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 122
    move-result p3

    .line 123
    invoke-static {p3, v2, v4}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 126
    move-result p3

    .line 127
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 130
    move-result v2

    .line 131
    int-to-float v2, v2

    .line 132
    sub-float/2addr v3, v2

    .line 133
    iput v3, p0, Landroidx/compose/foundation/layout/kb;->h:F

    .line 135
    if-eq p3, v6, :cond_7

    .line 137
    iget-object v2, p0, Landroidx/compose/foundation/layout/kb;->c:Landroidx/compose/foundation/layout/s9;

    .line 139
    invoke-interface {v2, v5, p3}, Landroidx/compose/foundation/layout/s9;->e(Landroid/graphics/Insets;I)Landroid/graphics/Insets;

    .line 142
    move-result-object p3

    .line 143
    const/high16 v2, 0x3f800000    # 1.0f

    .line 145
    invoke-static {v0, p3, v2, v1}, Landroidx/compose/foundation/layout/ab;->a(Landroid/view/WindowInsetsAnimationController;Landroid/graphics/Insets;FF)V

    .line 148
    :cond_7
    iget-object p3, p0, Landroidx/compose/foundation/layout/kb;->c:Landroidx/compose/foundation/layout/s9;

    .line 150
    invoke-interface {p3, p1, p2}, Landroidx/compose/foundation/layout/s9;->c(J)J

    .line 153
    move-result-wide p1

    .line 154
    return-wide p1
.end method


# virtual methods
.method public L2(JJI)J
    .locals 2

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/foundation/layout/kb;->c:Landroidx/compose/foundation/layout/s9;

    .line 3
    const/16 p2, 0x20

    .line 5
    shr-long v0, p3, p2

    .line 7
    long-to-int p2, v0

    .line 8
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 11
    move-result p2

    .line 12
    const-wide v0, 0xffffffffL

    .line 17
    and-long/2addr v0, p3

    .line 18
    long-to-int p5, v0

    .line 19
    invoke-static {p5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 22
    move-result p5

    .line 23
    invoke-interface {p1, p2, p5}, Landroidx/compose/foundation/layout/s9;->a(FF)F

    .line 26
    move-result p1

    .line 27
    invoke-direct {p0, p3, p4, p1}, Landroidx/compose/foundation/layout/kb;->u(JF)J

    .line 30
    move-result-wide p1

    .line 31
    return-wide p1
.end method

.method public M0(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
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
    iget-object p1, p0, Landroidx/compose/foundation/layout/kb;->c:Landroidx/compose/foundation/layout/s9;

    .line 3
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/d0;->l(J)F

    .line 6
    move-result p2

    .line 7
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/d0;->n(J)F

    .line 10
    move-result v0

    .line 11
    invoke-interface {p1, p2, v0}, Landroidx/compose/foundation/layout/s9;->a(FF)F

    .line 14
    move-result v4

    .line 15
    const/4 v5, 0x1

    .line 16
    move-object v1, p0

    .line 17
    move-wide v2, p3

    .line 18
    move-object v6, p5

    .line 19
    invoke-direct/range {v1 .. v6}, Landroidx/compose/foundation/layout/kb;->m(JFZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public ja(JI)J
    .locals 3

    .prologue
    .line 1
    iget-object p3, p0, Landroidx/compose/foundation/layout/kb;->c:Landroidx/compose/foundation/layout/s9;

    .line 3
    const/16 v0, 0x20

    .line 5
    shr-long v0, p1, v0

    .line 7
    long-to-int v0, v0

    .line 8
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 11
    move-result v0

    .line 12
    const-wide v1, 0xffffffffL

    .line 17
    and-long/2addr v1, p1

    .line 18
    long-to-int v1, v1

    .line 19
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 22
    move-result v1

    .line 23
    invoke-interface {p3, v0, v1}, Landroidx/compose/foundation/layout/s9;->b(FF)F

    .line 26
    move-result p3

    .line 27
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/layout/kb;->u(JF)J

    .line 30
    move-result-wide p1

    .line 31
    return-wide p1
.end method

.method public k5(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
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
    iget-object v0, p0, Landroidx/compose/foundation/layout/kb;->c:Landroidx/compose/foundation/layout/s9;

    .line 3
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->l(J)F

    .line 6
    move-result v1

    .line 7
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->n(J)F

    .line 10
    move-result v2

    .line 11
    invoke-interface {v0, v1, v2}, Landroidx/compose/foundation/layout/s9;->b(FF)F

    .line 14
    move-result v6

    .line 15
    const/4 v7, 0x0

    .line 16
    move-object v3, p0

    .line 17
    move-wide v4, p1

    .line 18
    move-object v8, p3

    .line 19
    invoke-direct/range {v3 .. v8}, Landroidx/compose/foundation/layout/kb;->m(JFZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public final l()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/kb;->j:Lkotlinx/coroutines/n;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    sget-object v2, Landroidx/compose/foundation/layout/kb$b;->a:Landroidx/compose/foundation/layout/kb$b;

    .line 8
    invoke-interface {v0, v1, v2}, Lkotlinx/coroutines/n;->M(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/layout/kb;->i:Lkotlinx/coroutines/m2;

    .line 13
    const/4 v2, 0x1

    .line 14
    if-eqz v0, :cond_1

    .line 16
    invoke-static {v0, v1, v2, v1}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 19
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/layout/kb;->e:Landroid/view/WindowInsetsAnimationController;

    .line 21
    if-eqz v0, :cond_2

    .line 23
    invoke-static {v0}, Landroidx/compose/foundation/layout/za;->a(Landroid/view/WindowInsetsAnimationController;)Landroid/graphics/Insets;

    .line 26
    move-result-object v1

    .line 27
    invoke-static {v0}, Landroidx/compose/foundation/layout/fb;->a(Landroid/view/WindowInsetsAnimationController;)Landroid/graphics/Insets;

    .line 30
    move-result-object v3

    .line 31
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    move-result v1

    .line 35
    xor-int/2addr v1, v2

    .line 36
    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/hb;->a(Landroid/view/WindowInsetsAnimationController;Z)V

    .line 39
    :cond_2
    return-void
.end method

.method public final o()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/kb;->d:Landroidx/compose/ui/unit/e;

    .line 3
    return-object v0
.end method

.method public onCancelled(Landroid/view/WindowInsetsAnimationController;)V
    .locals 0
    .param p1    # Landroid/view/WindowInsetsAnimationController;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/layout/kb;->k()V

    .line 4
    return-void
.end method

.method public onFinished(Landroid/view/WindowInsetsAnimationController;)V
    .locals 0
    .param p1    # Landroid/view/WindowInsetsAnimationController;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/layout/kb;->k()V

    .line 4
    return-void
.end method

.method public onReady(Landroid/view/WindowInsetsAnimationController;I)V
    .locals 1
    .param p1    # Landroid/view/WindowInsetsAnimationController;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/layout/kb;->e:Landroid/view/WindowInsetsAnimationController;

    .line 3
    const/4 p2, 0x0

    .line 4
    iput-boolean p2, p0, Landroidx/compose/foundation/layout/kb;->f:Z

    .line 6
    iget-object p2, p0, Landroidx/compose/foundation/layout/kb;->j:Lkotlinx/coroutines/n;

    .line 8
    if-eqz p2, :cond_0

    .line 10
    new-instance v0, Landroidx/compose/foundation/layout/jb;

    .line 12
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 15
    invoke-interface {p2, p1, v0}, Lkotlinx/coroutines/n;->M(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    iput-object p1, p0, Landroidx/compose/foundation/layout/kb;->j:Lkotlinx/coroutines/n;

    .line 21
    return-void
.end method

.method public final p()Landroidx/compose/foundation/layout/s9;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/kb;->c:Landroidx/compose/foundation/layout/s9;

    .line 3
    return-object v0
.end method

.method public final q()Landroid/view/View;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/kb;->b:Landroid/view/View;

    .line 3
    return-object v0
.end method

.method public final r()Landroidx/compose/foundation/layout/k;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/kb;->a:Landroidx/compose/foundation/layout/k;

    .line 3
    return-object v0
.end method
