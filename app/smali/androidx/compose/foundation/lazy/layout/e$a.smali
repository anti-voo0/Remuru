.class public final Landroidx/compose/foundation/lazy/layout/e$a;
.super Landroidx/compose/ui/g0$d;
.source "AwaitFirstLayoutModifier.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/lazy/layout/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\u0006R\u0018\u0010\u000c\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000b\u00a8\u0006\r"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/layout/e$a;",
        "Landroidx/compose/ui/g0$d;",
        "<init>",
        "(Landroidx/compose/foundation/lazy/layout/e;)V",
        "",
        "Pb",
        "()V",
        "hc",
        "Qb",
        "Landroidx/compose/ui/node/j$a;",
        "p",
        "Landroidx/compose/ui/node/j$a;",
        "handle",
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
.field private p:Landroidx/compose/ui/node/j$a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field final synthetic q:Landroidx/compose/foundation/lazy/layout/e;


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/lazy/layout/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/e$a;->q:Landroidx/compose/foundation/lazy/layout/e;

    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 6
    return-void
.end method

.method public static synthetic gc(Landroidx/compose/foundation/lazy/layout/e$a;Landroidx/compose/foundation/lazy/layout/e;Landroidx/compose/ui/spatial/l;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/lazy/layout/e$a;->ic(Landroidx/compose/foundation/lazy/layout/e$a;Landroidx/compose/foundation/lazy/layout/e;Landroidx/compose/ui/spatial/l;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final ic(Landroidx/compose/foundation/lazy/layout/e$a;Landroidx/compose/foundation/lazy/layout/e;Landroidx/compose/ui/spatial/l;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    iget-object p2, p0, Landroidx/compose/foundation/lazy/layout/e$a;->p:Landroidx/compose/ui/node/j$a;

    .line 3
    if-eqz p2, :cond_0

    .line 5
    invoke-interface {p2}, Landroidx/compose/ui/node/j$a;->a()V

    .line 8
    :cond_0
    const/4 p2, 0x0

    .line 9
    iput-object p2, p0, Landroidx/compose/foundation/lazy/layout/e$a;->p:Landroidx/compose/ui/node/j$a;

    .line 11
    invoke-static {p1}, Landroidx/compose/foundation/lazy/layout/e;->f(Landroidx/compose/foundation/lazy/layout/e;)Lkotlinx/coroutines/x;

    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_1

    .line 17
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    invoke-interface {p0, v0}, Lkotlinx/coroutines/x;->h(Ljava/lang/Object;)Z

    .line 22
    :cond_1
    invoke-static {p1, p2}, Landroidx/compose/foundation/lazy/layout/e;->h(Landroidx/compose/foundation/lazy/layout/e;Lkotlinx/coroutines/x;)V

    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    return-object p0
.end method


# virtual methods
.method public Pb()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/e$a;->q:Landroidx/compose/foundation/lazy/layout/e;

    .line 3
    invoke-static {v0, p0}, Landroidx/compose/foundation/lazy/layout/e;->g(Landroidx/compose/foundation/lazy/layout/e;Landroidx/compose/foundation/lazy/layout/e$a;)V

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/e$a;->q:Landroidx/compose/foundation/lazy/layout/e;

    .line 8
    invoke-static {v0}, Landroidx/compose/foundation/lazy/layout/e;->f(Landroidx/compose/foundation/lazy/layout/e;)Lkotlinx/coroutines/x;

    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/layout/e$a;->hc()V

    .line 17
    :cond_0
    return-void
.end method

.method public Qb()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/e$a;->q:Landroidx/compose/foundation/lazy/layout/e;

    .line 3
    invoke-static {v0}, Landroidx/compose/foundation/lazy/layout/e;->e(Landroidx/compose/foundation/lazy/layout/e;)Landroidx/compose/foundation/lazy/layout/e$a;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-ne v0, p0, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/e$a;->q:Landroidx/compose/foundation/lazy/layout/e;

    .line 12
    invoke-static {v0, v1}, Landroidx/compose/foundation/lazy/layout/e;->g(Landroidx/compose/foundation/lazy/layout/e;Landroidx/compose/foundation/lazy/layout/e$a;)V

    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/e$a;->p:Landroidx/compose/ui/node/j$a;

    .line 17
    if-eqz v0, :cond_1

    .line 19
    invoke-interface {v0}, Landroidx/compose/ui/node/j$a;->a()V

    .line 22
    :cond_1
    iput-object v1, p0, Landroidx/compose/foundation/lazy/layout/e$a;->p:Landroidx/compose/ui/node/j$a;

    .line 24
    return-void
.end method

.method public final hc()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/e$a;->q:Landroidx/compose/foundation/lazy/layout/e;

    .line 3
    new-instance v6, Landroidx/compose/foundation/lazy/layout/d;

    .line 5
    invoke-direct {v6, p0, v0}, Landroidx/compose/foundation/lazy/layout/d;-><init>(Landroidx/compose/foundation/lazy/layout/e$a;Landroidx/compose/foundation/lazy/layout/e;)V

    .line 8
    const-wide/16 v2, 0x0

    .line 10
    const-wide/16 v4, 0x0

    .line 12
    move-object v1, p0

    .line 13
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/layout/a2;->c(Landroidx/compose/ui/node/j;JJLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/j$a;

    .line 16
    move-result-object v0

    .line 17
    iput-object v0, v1, Landroidx/compose/foundation/lazy/layout/e$a;->p:Landroidx/compose/ui/node/j$a;

    .line 19
    return-void
.end method
