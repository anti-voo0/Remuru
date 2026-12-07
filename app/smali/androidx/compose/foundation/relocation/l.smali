.class public final Landroidx/compose/foundation/relocation/l;
.super Landroidx/compose/ui/g0$d;
.source "BringIntoViewResponder.kt"

# interfaces
.implements Landroidx/compose/ui/relocation/a;
.implements Landroidx/compose/ui/node/f0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBringIntoViewResponder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewResponder.kt\nandroidx/compose/foundation/relocation/BringIntoViewResponderNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,204:1\n1#2:205\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000b\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ(\u0010\u0011\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00082\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000eH\u0096@\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016\"\u0004\u0008\u0017\u0010\u0007R\u001a\u0010\u001d\u001a\u00020\u00188\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001a\u00a8\u0006 "
    }
    d2 = {
        "Landroidx/compose/foundation/relocation/l;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/relocation/a;",
        "Landroidx/compose/ui/node/f0;",
        "Landroidx/compose/foundation/relocation/i;",
        "responder",
        "<init>",
        "(Landroidx/compose/foundation/relocation/i;)V",
        "Landroidx/compose/ui/layout/j0;",
        "coordinates",
        "",
        "G",
        "(Landroidx/compose/ui/layout/j0;)V",
        "childCoordinates",
        "Lkotlin/Function0;",
        "Lo0/j;",
        "boundsProvider",
        "n8",
        "(Landroidx/compose/ui/layout/j0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "p",
        "Landroidx/compose/foundation/relocation/i;",
        "kc",
        "()Landroidx/compose/foundation/relocation/i;",
        "lc",
        "",
        "q",
        "Z",
        "Ib",
        "()Z",
        "shouldAutoInvalidate",
        "r",
        "hasBeenPlaced",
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
        "SMAP\nBringIntoViewResponder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewResponder.kt\nandroidx/compose/foundation/relocation/BringIntoViewResponderNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,204:1\n1#2:205\n*E\n"
    }
.end annotation


# static fields
.field public static final s:I = 0x8


# instance fields
.field private p:Landroidx/compose/foundation/relocation/i;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final q:Z

.field private r:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/relocation/i;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/relocation/i;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/relocation/l;->p:Landroidx/compose/foundation/relocation/i;

    .line 6
    return-void
.end method

.method public static synthetic gc(Landroidx/compose/foundation/relocation/l;Landroidx/compose/ui/layout/j0;Lkotlin/jvm/functions/Function0;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/relocation/l;->ic(Landroidx/compose/foundation/relocation/l;Landroidx/compose/ui/layout/j0;Lkotlin/jvm/functions/Function0;)Lo0/j;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic hc(Landroidx/compose/foundation/relocation/l;Landroidx/compose/ui/layout/j0;Lkotlin/jvm/functions/Function0;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/relocation/l;->jc(Landroidx/compose/foundation/relocation/l;Landroidx/compose/ui/layout/j0;Lkotlin/jvm/functions/Function0;)Lo0/j;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final ic(Landroidx/compose/foundation/relocation/l;Landroidx/compose/ui/layout/j0;Lkotlin/jvm/functions/Function0;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/relocation/l;->jc(Landroidx/compose/foundation/relocation/l;Landroidx/compose/ui/layout/j0;Lkotlin/jvm/functions/Function0;)Lo0/j;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    iget-object p0, p0, Landroidx/compose/foundation/relocation/l;->p:Landroidx/compose/foundation/relocation/i;

    .line 9
    invoke-interface {p0, p1}, Landroidx/compose/foundation/relocation/i;->B8(Lo0/j;)Lo0/j;

    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method private static final jc(Landroidx/compose/foundation/relocation/l;Landroidx/compose/ui/layout/j0;Lkotlin/jvm/functions/Function0;)Lo0/j;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/relocation/l;",
            "Landroidx/compose/ui/layout/j0;",
            "Lkotlin/jvm/functions/Function0<",
            "Lo0/j;",
            ">;)",
            "Lo0/j;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    iget-boolean v0, p0, Landroidx/compose/foundation/relocation/l;->r:Z

    .line 11
    if-nez v0, :cond_1

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->x(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/layout/j0;

    .line 17
    move-result-object p0

    .line 18
    invoke-interface {p1}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_2

    .line 24
    goto :goto_0

    .line 25
    :cond_2
    move-object p1, v1

    .line 26
    :goto_0
    if-nez p1, :cond_3

    .line 28
    goto :goto_1

    .line 29
    :cond_3
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 32
    move-result-object p2

    .line 33
    check-cast p2, Lo0/j;

    .line 35
    if-nez p2, :cond_4

    .line 37
    :goto_1
    return-object v1

    .line 38
    :cond_4
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/relocation/g;->a(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;Lo0/j;)Lo0/j;

    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method


# virtual methods
.method public G(Landroidx/compose/ui/layout/j0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Landroidx/compose/foundation/relocation/l;->r:Z

    .line 4
    return-void
.end method

.method public Ib()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/relocation/l;->q:Z

    .line 3
    return v0
.end method

.method public final kc()Landroidx/compose/foundation/relocation/i;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/relocation/l;->p:Landroidx/compose/foundation/relocation/i;

    .line 3
    return-object v0
.end method

.method public final lc(Landroidx/compose/foundation/relocation/i;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/relocation/i;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/relocation/l;->p:Landroidx/compose/foundation/relocation/i;

    .line 3
    return-void
.end method

.method public n8(Landroidx/compose/ui/layout/j0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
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
            "Landroidx/compose/ui/layout/j0;",
            "Lkotlin/jvm/functions/Function0<",
            "Lo0/j;",
            ">;",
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
    new-instance v4, Landroidx/compose/foundation/relocation/k;

    .line 3
    invoke-direct {v4, p0, p1, p2}, Landroidx/compose/foundation/relocation/k;-><init>(Landroidx/compose/foundation/relocation/l;Landroidx/compose/ui/layout/j0;Lkotlin/jvm/functions/Function0;)V

    .line 6
    new-instance v0, Landroidx/compose/foundation/relocation/l$a;

    .line 8
    const/4 v5, 0x0

    .line 9
    move-object v1, p0

    .line 10
    move-object v2, p1

    .line 11
    move-object v3, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/relocation/l$a;-><init>(Landroidx/compose/foundation/relocation/l;Landroidx/compose/ui/layout/j0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)V

    .line 15
    invoke-static {v0, p3}, Lkotlinx/coroutines/s0;->g(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 18
    move-result-object p1

    .line 19
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 21
    if-ne p1, p2, :cond_0

    .line 23
    return-object p1

    .line 24
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    return-object p1
.end method
