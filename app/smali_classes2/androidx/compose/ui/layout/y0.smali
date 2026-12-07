.class final Landroidx/compose/ui/layout/y0;
.super Landroidx/compose/ui/layout/t2$a;
.source "Placeable.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u0007*\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u0010\u001a\u00020\r8TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001c\u0010\u001a\u00a8\u0006\u001e"
    }
    d2 = {
        "Landroidx/compose/ui/layout/y0;",
        "Landroidx/compose/ui/layout/t2$a;",
        "Landroidx/compose/ui/node/u0;",
        "within",
        "<init>",
        "(Landroidx/compose/ui/node/u0;)V",
        "Landroidx/compose/ui/layout/d3;",
        "",
        "defaultValue",
        "z",
        "(Landroidx/compose/ui/layout/d3;F)F",
        "c",
        "Landroidx/compose/ui/node/u0;",
        "",
        "L",
        "()I",
        "parentWidth",
        "Landroidx/compose/ui/unit/x;",
        "G",
        "()Landroidx/compose/ui/unit/x;",
        "parentLayoutDirection",
        "Landroidx/compose/ui/layout/j0;",
        "X",
        "()Landroidx/compose/ui/layout/j0;",
        "coordinates",
        "a",
        "()F",
        "density",
        "s0",
        "fontScale",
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
.field private final c:Landroidx/compose/ui/node/u0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/ui/node/u0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/node/u0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/layout/t2$a;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/layout/y0;->c:Landroidx/compose/ui/node/u0;

    .line 6
    return-void
.end method


# virtual methods
.method protected G()Landroidx/compose/ui/unit/x;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/y0;->c:Landroidx/compose/ui/node/u0;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method protected L()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/y0;->c:Landroidx/compose/ui/node/u0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/layout/t2;->Z()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public X()Landroidx/compose/ui/layout/j0;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/y0;->c:Landroidx/compose/ui/node/u0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/u0;->n3()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 v0, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/layout/y0;->c:Landroidx/compose/ui/node/u0;

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/node/u0;->X()Landroidx/compose/ui/layout/j0;

    .line 16
    move-result-object v0

    .line 17
    :goto_0
    if-nez v0, :cond_1

    .line 19
    iget-object v1, p0, Landroidx/compose/ui/layout/y0;->c:Landroidx/compose/ui/node/u0;

    .line 21
    invoke-virtual {v1}, Landroidx/compose/ui/node/u0;->C5()Landroidx/compose/ui/node/l0;

    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Landroidx/compose/ui/node/q0;->H()V

    .line 32
    :cond_1
    return-object v0
.end method

.method public a()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/y0;->c:Landroidx/compose/ui/node/u0;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/unit/e;->a()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public s0()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/y0;->c:Landroidx/compose/ui/node/u0;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/unit/o;->s0()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public z(Landroidx/compose/ui/layout/d3;F)F
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/d3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/layout/d3;->b()Lkotlin/jvm/functions/Function2;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/layout/d3;->b()Lkotlin/jvm/functions/Function2;

    .line 10
    move-result-object p1

    .line 11
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 14
    move-result-object p2

    .line 15
    invoke-interface {p1, p0, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Ljava/lang/Number;

    .line 21
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 24
    move-result p1

    .line 25
    return p1

    .line 26
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/layout/y0;->c:Landroidx/compose/ui/node/u0;

    .line 28
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/node/u0;->k2(Landroidx/compose/ui/layout/d3;F)F

    .line 31
    move-result p1

    .line 32
    return p1
.end method
