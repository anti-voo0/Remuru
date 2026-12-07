.class public final Landroidx/compose/ui/layout/i0;
.super Landroidx/compose/ui/g0$d;
.source "LayoutBoundsHolder.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\u0008J\u000f\u0010\n\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u0008R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000e\"\u0004\u0008\u000f\u0010\u0005R$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014\"\u0004\u0008\u0015\u0010\u0016R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0019\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u001c\"\u0004\u0008\u001d\u0010\u001eR#\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00060 8\u0006\u00a2\u0006\u000c\n\u0004\u0008!\u0010\"\u001a\u0004\u0008#\u0010$\u00a8\u0006&"
    }
    d2 = {
        "Landroidx/compose/ui/layout/i0;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/layout/g0;",
        "holder",
        "<init>",
        "(Landroidx/compose/ui/layout/g0;)V",
        "",
        "gc",
        "()V",
        "Pb",
        "Qb",
        "p",
        "Landroidx/compose/ui/layout/g0;",
        "ic",
        "()Landroidx/compose/ui/layout/g0;",
        "mc",
        "Landroidx/compose/ui/node/j$a;",
        "q",
        "Landroidx/compose/ui/node/j$a;",
        "hc",
        "()Landroidx/compose/ui/node/j$a;",
        "lc",
        "(Landroidx/compose/ui/node/j$a;)V",
        "handle",
        "Landroidx/compose/ui/spatial/l;",
        "r",
        "Landroidx/compose/ui/spatial/l;",
        "jc",
        "()Landroidx/compose/ui/spatial/l;",
        "nc",
        "(Landroidx/compose/ui/spatial/l;)V",
        "lastBounds",
        "Lkotlin/Function1;",
        "s",
        "Lkotlin/jvm/functions/Function1;",
        "kc",
        "()Lkotlin/jvm/functions/Function1;",
        "rectChanged",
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
.field public static final t:I = 0x8


# instance fields
.field private p:Landroidx/compose/ui/layout/g0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private q:Landroidx/compose/ui/node/j$a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private r:Landroidx/compose/ui/spatial/l;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final s:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/spatial/l;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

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

.method public constructor <init>(Landroidx/compose/ui/layout/g0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/layout/i0;->p:Landroidx/compose/ui/layout/g0;

    .line 6
    new-instance p1, Landroidx/compose/ui/layout/i0$a;

    .line 8
    invoke-direct {p1, p0}, Landroidx/compose/ui/layout/i0$a;-><init>(Landroidx/compose/ui/layout/i0;)V

    .line 11
    iput-object p1, p0, Landroidx/compose/ui/layout/i0;->s:Lkotlin/jvm/functions/Function1;

    .line 13
    return-void
.end method


# virtual methods
.method public Pb()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/i0;->q:Landroidx/compose/ui/node/j$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/node/j$a;->a()V

    .line 8
    :cond_0
    const-wide/16 v4, 0x0

    .line 10
    iget-object v6, p0, Landroidx/compose/ui/layout/i0;->s:Lkotlin/jvm/functions/Function1;

    .line 12
    const-wide/16 v2, 0x0

    .line 14
    move-object v1, p0

    .line 15
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/layout/a2;->c(Landroidx/compose/ui/node/j;JJLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/j$a;

    .line 18
    move-result-object v0

    .line 19
    iput-object v0, v1, Landroidx/compose/ui/layout/i0;->q:Landroidx/compose/ui/node/j$a;

    .line 21
    return-void
.end method

.method public Qb()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/i0;->q:Landroidx/compose/ui/node/j$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/node/j$a;->a()V

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/layout/i0;->p:Landroidx/compose/ui/layout/g0;

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Landroidx/compose/ui/layout/g0;->b(Landroidx/compose/ui/spatial/l;)V

    .line 14
    return-void
.end method

.method public final gc()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/i0;->p:Landroidx/compose/ui/layout/g0;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/layout/i0;->r:Landroidx/compose/ui/spatial/l;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/ui/layout/g0;->b(Landroidx/compose/ui/spatial/l;)V

    .line 8
    return-void
.end method

.method public final hc()Landroidx/compose/ui/node/j$a;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/i0;->q:Landroidx/compose/ui/node/j$a;

    .line 3
    return-object v0
.end method

.method public final ic()Landroidx/compose/ui/layout/g0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/i0;->p:Landroidx/compose/ui/layout/g0;

    .line 3
    return-object v0
.end method

.method public final jc()Landroidx/compose/ui/spatial/l;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/i0;->r:Landroidx/compose/ui/spatial/l;

    .line 3
    return-object v0
.end method

.method public final kc()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/spatial/l;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/i0;->s:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final lc(Landroidx/compose/ui/node/j$a;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/node/j$a;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/layout/i0;->q:Landroidx/compose/ui/node/j$a;

    .line 3
    return-void
.end method

.method public final mc(Landroidx/compose/ui/layout/g0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/layout/i0;->p:Landroidx/compose/ui/layout/g0;

    .line 3
    return-void
.end method

.method public final nc(Landroidx/compose/ui/spatial/l;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/spatial/l;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/layout/i0;->r:Landroidx/compose/ui/spatial/l;

    .line 3
    return-void
.end method
