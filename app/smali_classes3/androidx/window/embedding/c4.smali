.class public final Landroidx/window/embedding/c4;
.super Ljava/lang/Object;
.source "SplitController.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/window/embedding/c4$a;,
        Landroidx/window/embedding/c4$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001d#B\u0011\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J!\u0010\u000b\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\n0\t0\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\rH\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J#\u0010\u001b\u001a\u00020\u00142\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017H\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0014H\u0007\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u0019H\u0007\u00a2\u0006\u0004\u0008!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010$R\u0011\u0010(\u001a\u00020%8F\u00a2\u0006\u0006\u001a\u0004\u0008&\u0010\'\u00a8\u0006)"
    }
    d2 = {
        "Landroidx/window/embedding/c4;",
        "",
        "Landroidx/window/embedding/j0;",
        "embeddingBackend",
        "<init>",
        "(Landroidx/window/embedding/j0;)V",
        "Landroid/app/Activity;",
        "activity",
        "Lkotlinx/coroutines/flow/i;",
        "",
        "Landroidx/window/embedding/f4;",
        "g",
        "(Landroid/app/Activity;)Lkotlinx/coroutines/flow/i;",
        "",
        "taskId",
        "Landroidx/window/embedding/i4;",
        "splitPinRule",
        "",
        "e",
        "(ILandroidx/window/embedding/i4;)Z",
        "",
        "h",
        "(I)V",
        "Lkotlin/Function1;",
        "Landroidx/window/embedding/b4;",
        "Landroidx/window/embedding/z3;",
        "calculator",
        "f",
        "(Lkotlin/jvm/functions/Function1;)V",
        "b",
        "()V",
        "splitInfo",
        "splitAttributes",
        "i",
        "(Landroidx/window/embedding/f4;Landroidx/window/embedding/z3;)V",
        "a",
        "Landroidx/window/embedding/j0;",
        "Landroidx/window/embedding/c4$b;",
        "d",
        "()Landroidx/window/embedding/c4$b;",
        "splitSupportStatus",
        "window_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final b:Landroidx/window/embedding/c4$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final c:Z


# instance fields
.field private final a:Landroidx/window/embedding/j0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/c4$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/window/embedding/c4;->b:Landroidx/window/embedding/c4$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroidx/window/embedding/j0;)V
    .locals 1
    .param p1    # Landroidx/window/embedding/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "embeddingBackend"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Landroidx/window/embedding/c4;->a:Landroidx/window/embedding/j0;

    .line 11
    return-void
.end method

.method public static final synthetic a(Landroidx/window/embedding/c4;)Landroidx/window/embedding/j0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/window/embedding/c4;->a:Landroidx/window/embedding/j0;

    .line 3
    return-object p0
.end method

.method public static final c(Landroid/content/Context;)Landroidx/window/embedding/c4;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/window/embedding/c4;->b:Landroidx/window/embedding/c4$a;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/window/embedding/c4$a;->a(Landroid/content/Context;)Landroidx/window/embedding/c4;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public final b()V
    .locals 1
    .annotation build Landroidx/window/c;
        version = 0x2
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/c4;->a:Landroidx/window/embedding/j0;

    .line 3
    invoke-interface {v0}, Landroidx/window/embedding/j0;->p()V

    .line 6
    return-void
.end method

.method public final d()Landroidx/window/embedding/c4$b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/c4;->a:Landroidx/window/embedding/j0;

    .line 3
    invoke-interface {v0}, Landroidx/window/embedding/j0;->y()Landroidx/window/embedding/c4$b;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final e(ILandroidx/window/embedding/i4;)Z
    .locals 1
    .param p2    # Landroidx/window/embedding/i4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x5
    .end annotation

    .prologue
    .line 1
    const-string v0, "splitPinRule"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/window/embedding/c4;->a:Landroidx/window/embedding/j0;

    .line 8
    invoke-interface {v0, p1, p2}, Landroidx/window/embedding/j0;->q(ILandroidx/window/embedding/i4;)Z

    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public final f(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x2
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/window/embedding/b4;",
            "Landroidx/window/embedding/z3;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "calculator"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/window/embedding/c4;->a:Landroidx/window/embedding/j0;

    .line 8
    invoke-interface {v0, p1}, Landroidx/window/embedding/j0;->f(Lkotlin/jvm/functions/Function1;)V

    .line 11
    return-void
.end method

.method public final g(Landroid/app/Activity;)Lkotlinx/coroutines/flow/i;
    .locals 2
    .param p1    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            ")",
            "Lkotlinx/coroutines/flow/i<",
            "Ljava/util/List<",
            "Landroidx/window/embedding/f4;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "activity"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/window/embedding/c4$c;

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Landroidx/window/embedding/c4$c;-><init>(Landroidx/window/embedding/c4;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)V

    .line 12
    invoke-static {v0}, Lkotlinx/coroutines/flow/k;->r(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/i;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final h(I)V
    .locals 1
    .annotation build Landroidx/window/c;
        version = 0x5
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/c4;->a:Landroidx/window/embedding/j0;

    .line 3
    invoke-interface {v0, p1}, Landroidx/window/embedding/j0;->c(I)V

    .line 6
    return-void
.end method

.method public final i(Landroidx/window/embedding/f4;Landroidx/window/embedding/z3;)V
    .locals 1
    .param p1    # Landroidx/window/embedding/f4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/embedding/z3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x3
    .end annotation

    .prologue
    .line 1
    const-string v0, "splitInfo"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "splitAttributes"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Landroidx/window/embedding/c4;->a:Landroidx/window/embedding/j0;

    .line 13
    invoke-interface {v0, p1, p2}, Landroidx/window/embedding/j0;->i(Landroidx/window/embedding/f4;Landroidx/window/embedding/z3;)V

    .line 16
    return-void
.end method
