.class final Landroidx/compose/ui/semantics/q;
.super Ljava/lang/Object;
.source "SemanticsRegion.android.kt"

# interfaces
.implements Landroidx/compose/ui/semantics/l0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0001H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0017\u0010\t\u001a\u00020\u000f8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\n8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "Landroidx/compose/ui/semantics/q;",
        "Landroidx/compose/ui/semantics/l0;",
        "<init>",
        "()V",
        "Landroidx/compose/ui/unit/t;",
        "rect",
        "",
        "c",
        "(Landroidx/compose/ui/unit/t;)V",
        "region",
        "",
        "a",
        "(Landroidx/compose/ui/semantics/l0;)Z",
        "b",
        "(Landroidx/compose/ui/unit/t;)Z",
        "Landroid/graphics/Region;",
        "Landroid/graphics/Region;",
        "d",
        "()Landroid/graphics/Region;",
        "getBounds",
        "()Landroidx/compose/ui/unit/t;",
        "bounds",
        "isEmpty",
        "()Z",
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
.field private final a:Landroid/graphics/Region;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroid/graphics/Region;

    .line 6
    invoke-direct {v0}, Landroid/graphics/Region;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/compose/ui/semantics/q;->a:Landroid/graphics/Region;

    .line 11
    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/ui/semantics/l0;)Z
    .locals 2
    .param p1    # Landroidx/compose/ui/semantics/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/q;->a:Landroid/graphics/Region;

    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticRegionImpl"

    .line 5
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    check-cast p1, Landroidx/compose/ui/semantics/q;

    .line 10
    iget-object p1, p1, Landroidx/compose/ui/semantics/q;->a:Landroid/graphics/Region;

    .line 12
    sget-object v1, Landroid/graphics/Region$Op;->INTERSECT:Landroid/graphics/Region$Op;

    .line 14
    invoke-virtual {v0, p1, v1}, Landroid/graphics/Region;->op(Landroid/graphics/Region;Landroid/graphics/Region$Op;)Z

    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public b(Landroidx/compose/ui/unit/t;)Z
    .locals 6
    .param p1    # Landroidx/compose/ui/unit/t;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/q;->a:Landroid/graphics/Region;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->t()I

    .line 6
    move-result v1

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->B()I

    .line 10
    move-result v2

    .line 11
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->x()I

    .line 14
    move-result v3

    .line 15
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->j()I

    .line 18
    move-result v4

    .line 19
    sget-object v5, Landroid/graphics/Region$Op;->DIFFERENCE:Landroid/graphics/Region$Op;

    .line 21
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Region;->op(IIIILandroid/graphics/Region$Op;)Z

    .line 24
    move-result p1

    .line 25
    return p1
.end method

.method public c(Landroidx/compose/ui/unit/t;)V
    .locals 4
    .param p1    # Landroidx/compose/ui/unit/t;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/q;->a:Landroid/graphics/Region;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->t()I

    .line 6
    move-result v1

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->B()I

    .line 10
    move-result v2

    .line 11
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->x()I

    .line 14
    move-result v3

    .line 15
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->j()I

    .line 18
    move-result p1

    .line 19
    invoke-virtual {v0, v1, v2, v3, p1}, Landroid/graphics/Region;->set(IIII)Z

    .line 22
    return-void
.end method

.method public final d()Landroid/graphics/Region;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/q;->a:Landroid/graphics/Region;

    .line 3
    return-object v0
.end method

.method public getBounds()Landroidx/compose/ui/unit/t;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/q;->a:Landroid/graphics/Region;

    .line 3
    invoke-virtual {v0}, Landroid/graphics/Region;->getBounds()Landroid/graphics/Rect;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroidx/compose/ui/graphics/v4;->d(Landroid/graphics/Rect;)Landroidx/compose/ui/unit/t;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public isEmpty()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/q;->a:Landroid/graphics/Region;

    .line 3
    invoke-virtual {v0}, Landroid/graphics/Region;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method
