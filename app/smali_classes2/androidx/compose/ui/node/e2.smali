.class final Landroidx/compose/ui/node/e2;
.super Ljava/lang/Object;
.source "LookaheadDelegate.kt"

# interfaces
.implements Landroidx/compose/ui/node/a2;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\n\u0010\u000b\"\u0004\u0008\u000c\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000e\u001a\u0004\u0008\u0008\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "Landroidx/compose/ui/node/e2;",
        "Landroidx/compose/ui/node/a2;",
        "Landroidx/compose/ui/layout/g1;",
        "result",
        "Landroidx/compose/ui/node/u0;",
        "placeable",
        "<init>",
        "(Landroidx/compose/ui/layout/g1;Landroidx/compose/ui/node/u0;)V",
        "a",
        "Landroidx/compose/ui/layout/g1;",
        "b",
        "()Landroidx/compose/ui/layout/g1;",
        "c",
        "(Landroidx/compose/ui/layout/g1;)V",
        "Landroidx/compose/ui/node/u0;",
        "()Landroidx/compose/ui/node/u0;",
        "",
        "E3",
        "()Z",
        "isValidOwnerScope",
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


# instance fields
.field private a:Landroidx/compose/ui/layout/g1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/ui/node/u0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/ui/layout/g1;Landroidx/compose/ui/node/u0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/g1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/node/u0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/node/e2;->a:Landroidx/compose/ui/layout/g1;

    .line 6
    iput-object p2, p0, Landroidx/compose/ui/node/e2;->b:Landroidx/compose/ui/node/u0;

    .line 8
    return-void
.end method


# virtual methods
.method public E3()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/e2;->b:Landroidx/compose/ui/node/u0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/u0;->X()Landroidx/compose/ui/layout/j0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public final a()Landroidx/compose/ui/node/u0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/e2;->b:Landroidx/compose/ui/node/u0;

    .line 3
    return-object v0
.end method

.method public final b()Landroidx/compose/ui/layout/g1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/e2;->a:Landroidx/compose/ui/layout/g1;

    .line 3
    return-object v0
.end method

.method public final c(Landroidx/compose/ui/layout/g1;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/g1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/e2;->a:Landroidx/compose/ui/layout/g1;

    .line 3
    return-void
.end method
