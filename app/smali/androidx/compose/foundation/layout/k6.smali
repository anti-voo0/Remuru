.class public final Landroidx/compose/foundation/layout/k6;
.super Landroidx/compose/ui/g0$d;
.source "RowColumnImpl.kt"

# interfaces
.implements Landroidx/compose/ui/node/c2;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n*\u00020\u00072\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010\"\u0004\u0008\u0011\u0010\u0006\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/k6;",
        "Landroidx/compose/ui/node/c2;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/e$b;",
        "horizontal",
        "<init>",
        "(Landroidx/compose/ui/e$b;)V",
        "Landroidx/compose/ui/unit/e;",
        "",
        "parentData",
        "Landroidx/compose/foundation/layout/b9;",
        "hc",
        "(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Landroidx/compose/foundation/layout/b9;",
        "p",
        "Landroidx/compose/ui/e$b;",
        "gc",
        "()Landroidx/compose/ui/e$b;",
        "ic",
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


# static fields
.field public static final q:I = 0x8


# instance fields
.field private p:Landroidx/compose/ui/e$b;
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

.method public constructor <init>(Landroidx/compose/ui/e$b;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/e$b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/k6;->p:Landroidx/compose/ui/e$b;

    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic Z(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/k6;->hc(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Landroidx/compose/foundation/layout/b9;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final gc()Landroidx/compose/ui/e$b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/k6;->p:Landroidx/compose/ui/e$b;

    .line 3
    return-object v0
.end method

.method public hc(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Landroidx/compose/foundation/layout/b9;
    .locals 7
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    instance-of p1, p2, Landroidx/compose/foundation/layout/b9;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    check-cast p2, Landroidx/compose/foundation/layout/b9;

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p2, 0x0

    .line 9
    :goto_0
    if-nez p2, :cond_1

    .line 11
    new-instance v0, Landroidx/compose/foundation/layout/b9;

    .line 13
    const/16 v5, 0xf

    .line 15
    const/4 v6, 0x0

    .line 16
    const/4 v1, 0x0

    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/layout/b9;-><init>(FZLandroidx/compose/foundation/layout/a2;Landroidx/compose/foundation/layout/e4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 23
    move-object p2, v0

    .line 24
    :cond_1
    sget-object p1, Landroidx/compose/foundation/layout/a2;->a:Landroidx/compose/foundation/layout/a2$b;

    .line 26
    iget-object v0, p0, Landroidx/compose/foundation/layout/k6;->p:Landroidx/compose/ui/e$b;

    .line 28
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    new-instance p1, Landroidx/compose/foundation/layout/a2$c;

    .line 33
    invoke-direct {p1, v0}, Landroidx/compose/foundation/layout/a2$c;-><init>(Landroidx/compose/ui/e$b;)V

    .line 36
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/layout/b9;->k(Landroidx/compose/foundation/layout/a2;)V

    .line 39
    return-object p2
.end method

.method public final ic(Landroidx/compose/ui/e$b;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/e$b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/layout/k6;->p:Landroidx/compose/ui/e$b;

    .line 3
    return-void
.end method
