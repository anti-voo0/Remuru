.class final Landroidx/compose/foundation/a3;
.super Landroidx/compose/ui/node/g1;
.source "Focusable.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/compose/ui/node/g1<",
        "Landroidx/compose/foundation/e3;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001a\u0010\u0010\u001a\u00020\u000f2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\n*\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Landroidx/compose/foundation/a3;",
        "Landroidx/compose/ui/node/g1;",
        "Landroidx/compose/foundation/e3;",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "<init>",
        "(Landroidx/compose/foundation/interaction/j;)V",
        "e",
        "()Landroidx/compose/foundation/e3;",
        "node",
        "",
        "f",
        "(Landroidx/compose/foundation/e3;)V",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "Landroidx/compose/ui/platform/n2;",
        "c",
        "(Landroidx/compose/ui/platform/n2;)V",
        "Landroidx/compose/foundation/interaction/j;",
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
.field private final c:Landroidx/compose/foundation/interaction/j;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/interaction/j;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/g1;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/a3;->c:Landroidx/compose/foundation/interaction/j;

    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a()Landroidx/compose/ui/g0$d;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/a3;->e()Landroidx/compose/foundation/e3;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c(Landroidx/compose/ui/platform/n2;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/platform/n2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "focusable"

    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/ui/platform/n2;->d(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 12
    const-string v2, "enabled"

    .line 14
    invoke-virtual {v0, v2, v1}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 20
    move-result-object p1

    .line 21
    const-string v0, "interactionSource"

    .line 23
    iget-object v1, p0, Landroidx/compose/foundation/a3;->c:Landroidx/compose/foundation/interaction/j;

    .line 25
    invoke-virtual {p1, v0, v1}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 28
    return-void
.end method

.method public bridge synthetic d(Landroidx/compose/ui/g0$d;)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/e3;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/a3;->f(Landroidx/compose/foundation/e3;)V

    .line 6
    return-void
.end method

.method public e()Landroidx/compose/foundation/e3;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/e3;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/a3;->c:Landroidx/compose/foundation/interaction/j;

    .line 5
    const/4 v4, 0x6

    .line 6
    const/4 v5, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/e3;-><init>(Landroidx/compose/foundation/interaction/j;ILkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/compose/foundation/a3;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    iget-object v1, p0, Landroidx/compose/foundation/a3;->c:Landroidx/compose/foundation/interaction/j;

    .line 13
    check-cast p1, Landroidx/compose/foundation/a3;

    .line 15
    iget-object p1, p1, Landroidx/compose/foundation/a3;->c:Landroidx/compose/foundation/interaction/j;

    .line 17
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    return v0
.end method

.method public f(Landroidx/compose/foundation/e3;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/e3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/a3;->c:Landroidx/compose/foundation/interaction/j;

    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/e3;->Dc(Landroidx/compose/foundation/interaction/j;)V

    .line 6
    return-void
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/a3;->c:Landroidx/compose/foundation/interaction/j;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method
