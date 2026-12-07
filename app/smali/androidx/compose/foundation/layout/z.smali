.class final Landroidx/compose/foundation/layout/z;
.super Landroidx/compose/ui/g0$d;
.source "Box.kt"

# interfaces
.implements Landroidx/compose/ui/node/c2;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0010\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001d\u0010\u000c\u001a\u00020\u0000*\u00020\t2\u0008\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\"\u0004\u0008\u0012\u0010\u0013R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\"\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001a"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/z;",
        "Landroidx/compose/ui/node/c2;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/e;",
        "alignment",
        "",
        "matchParentSize",
        "<init>",
        "(Landroidx/compose/ui/e;Z)V",
        "Landroidx/compose/ui/unit/e;",
        "",
        "parentData",
        "ic",
        "(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Landroidx/compose/foundation/layout/z;",
        "p",
        "Landroidx/compose/ui/e;",
        "gc",
        "()Landroidx/compose/ui/e;",
        "jc",
        "(Landroidx/compose/ui/e;)V",
        "q",
        "Z",
        "hc",
        "()Z",
        "kc",
        "(Z)V",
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


# instance fields
.field private p:Landroidx/compose/ui/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private q:Z


# direct methods
.method public constructor <init>(Landroidx/compose/ui/e;Z)V
    .locals 0
    .param p1    # Landroidx/compose/ui/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/z;->p:Landroidx/compose/ui/e;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/foundation/layout/z;->q:Z

    .line 8
    return-void
.end method


# virtual methods
.method public Z(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public final gc()Landroidx/compose/ui/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/z;->p:Landroidx/compose/ui/e;

    .line 3
    return-object v0
.end method

.method public final hc()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/z;->q:Z

    .line 3
    return v0
.end method

.method public ic(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Landroidx/compose/foundation/layout/z;
    .locals 0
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
    return-object p0
.end method

.method public final jc(Landroidx/compose/ui/e;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/layout/z;->p:Landroidx/compose/ui/e;

    .line 3
    return-void
.end method

.method public final kc(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/layout/z;->q:Z

    .line 3
    return-void
.end method
