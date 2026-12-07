.class final Landroidx/compose/animation/f2;
.super Landroidx/compose/ui/g0$d;
.source "SharedTransitionScope.kt"

# interfaces
.implements Landroidx/compose/ui/node/g0;
.implements Landroidx/compose/ui/node/s1;
.implements Landroidx/compose/ui/node/t;
.implements Landroidx/compose/ui/node/h;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000cJ#\u0010\u0014\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u000cJ\u0013\u0010\u0018\u001a\u00020\n*\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R*\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00068\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001e\"\u0004\u0008\u001f\u0010\t\u00a8\u0006 "
    }
    d2 = {
        "Landroidx/compose/animation/f2;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/node/g0;",
        "Landroidx/compose/ui/node/s1;",
        "Landroidx/compose/ui/node/t;",
        "Landroidx/compose/ui/node/h;",
        "Landroidx/compose/animation/c2;",
        "sharedScope",
        "<init>",
        "(Landroidx/compose/animation/c2;)V",
        "",
        "Pb",
        "()V",
        "Qb",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "X7",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "S",
        "(Landroidx/compose/ui/graphics/drawscope/c;)V",
        "newScope",
        "p",
        "Landroidx/compose/animation/c2;",
        "gc",
        "()Landroidx/compose/animation/c2;",
        "hc",
        "animation"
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
.field private p:Landroidx/compose/animation/c2;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/animation/c2;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/c2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/f2;->p:Landroidx/compose/animation/c2;

    .line 6
    return-void
.end method


# virtual methods
.method public Pb()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/f2;->p:Landroidx/compose/animation/c2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/c2;->m()Lkotlin/jvm/functions/Function0;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {p0, v0}, Landroidx/compose/ui/node/t1;->a(Landroidx/compose/ui/g0$d;Lkotlin/jvm/functions/Function0;)V

    .line 10
    iget-object v0, p0, Landroidx/compose/animation/f2;->p:Landroidx/compose/animation/c2;

    .line 12
    new-instance v1, Landroidx/compose/animation/f2$b;

    .line 14
    invoke-direct {v1, p0}, Landroidx/compose/animation/f2$b;-><init>(Landroidx/compose/animation/f2;)V

    .line 17
    invoke-virtual {v0, v1}, Landroidx/compose/animation/c2;->y(Lkotlin/jvm/functions/Function0;)V

    .line 20
    return-void
.end method

.method public Qb()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/f2;->p:Landroidx/compose/animation/c2;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroidx/compose/animation/c2;->y(Lkotlin/jvm/functions/Function0;)V

    .line 7
    return-void
.end method

.method public S(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 4
    iget-object v0, p0, Landroidx/compose/animation/f2;->p:Landroidx/compose/animation/c2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/compose/animation/c2;->f(Landroidx/compose/ui/graphics/drawscope/c;)V

    .line 9
    return-void
.end method

.method public X7()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/f2;->p:Landroidx/compose/animation/c2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/c2;->N()V

    .line 6
    iget-object v0, p0, Landroidx/compose/animation/f2;->p:Landroidx/compose/animation/c2;

    .line 8
    invoke-virtual {v0}, Landroidx/compose/animation/c2;->m()Lkotlin/jvm/functions/Function0;

    .line 11
    move-result-object v0

    .line 12
    invoke-static {p0, v0}, Landroidx/compose/ui/node/t1;->a(Landroidx/compose/ui/g0$d;Lkotlin/jvm/functions/Function0;)V

    .line 15
    return-void
.end method

.method public final gc()Landroidx/compose/animation/c2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/f2;->p:Landroidx/compose/animation/c2;

    .line 3
    return-object v0
.end method

.method public final hc(Landroidx/compose/animation/c2;)V
    .locals 1
    .param p1    # Landroidx/compose/animation/c2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/f2;->p:Landroidx/compose/animation/c2;

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-virtual {p1}, Landroidx/compose/animation/c2;->m()Lkotlin/jvm/functions/Function0;

    .line 12
    move-result-object v0

    .line 13
    invoke-static {p0, v0}, Landroidx/compose/ui/node/t1;->a(Landroidx/compose/ui/g0$d;Lkotlin/jvm/functions/Function0;)V

    .line 16
    :cond_0
    iput-object p1, p0, Landroidx/compose/animation/f2;->p:Landroidx/compose/animation/c2;

    .line 18
    return-void
.end method

.method public i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 7
    .param p1    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p2, p3, p4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 12
    move-result v2

    .line 13
    new-instance v4, Landroidx/compose/animation/f2$a;

    .line 15
    invoke-direct {v4, p1, p0, p2}, Landroidx/compose/animation/f2$a;-><init>(Landroidx/compose/ui/layout/h1;Landroidx/compose/animation/f2;Landroidx/compose/ui/layout/t2;)V

    .line 18
    const/4 v6, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v5, 0x4

    .line 21
    move-object v0, p1

    .line 22
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
