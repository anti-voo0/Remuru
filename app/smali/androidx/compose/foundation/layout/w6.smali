.class final Landroidx/compose/foundation/layout/w6;
.super Landroidx/compose/foundation/layout/b7;
.source "Intrinsic.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0011\u0008\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J#\u0010\r\u001a\u00020\u000b*\u00020\u00082\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\u0011*\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J#\u0010\u0015\u001a\u00020\u0011*\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019\"\u0004\u0008\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001c\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u001f\"\u0004\u0008 \u0010!\u00a8\u0006\""
    }
    d2 = {
        "Landroidx/compose/foundation/layout/w6;",
        "Landroidx/compose/foundation/layout/b7;",
        "Landroidx/compose/foundation/layout/z6;",
        "height",
        "",
        "enforceIncoming",
        "<init>",
        "(Landroidx/compose/foundation/layout/z6;Z)V",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "hc",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)J",
        "Landroidx/compose/ui/layout/b0;",
        "Landroidx/compose/ui/layout/a0;",
        "",
        "width",
        "q0",
        "(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I",
        "j0",
        "p",
        "Landroidx/compose/foundation/layout/z6;",
        "kc",
        "()Landroidx/compose/foundation/layout/z6;",
        "mc",
        "(Landroidx/compose/foundation/layout/z6;)V",
        "q",
        "Z",
        "ic",
        "()Z",
        "lc",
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
.field private p:Landroidx/compose/foundation/layout/z6;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private q:Z


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/layout/z6;Z)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/layout/z6;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/w6;->p:Landroidx/compose/foundation/layout/z6;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/foundation/layout/w6;->q:Z

    .line 8
    return-void
.end method


# virtual methods
.method public hc(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)J
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/foundation/layout/w6;->p:Landroidx/compose/foundation/layout/z6;

    .line 3
    sget-object v0, Landroidx/compose/foundation/layout/z6;->Min:Landroidx/compose/foundation/layout/z6;

    .line 5
    if-ne p1, v0, :cond_0

    .line 7
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 10
    move-result p1

    .line 11
    invoke-interface {p2, p1}, Landroidx/compose/ui/layout/a0;->K0(I)I

    .line 14
    move-result p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 19
    move-result p1

    .line 20
    invoke-interface {p2, p1}, Landroidx/compose/ui/layout/a0;->r0(I)I

    .line 23
    move-result p1

    .line 24
    :goto_0
    if-gez p1, :cond_1

    .line 26
    const/4 p1, 0x0

    .line 27
    :cond_1
    sget-object p2, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 29
    invoke-virtual {p2, p1}, Landroidx/compose/ui/unit/c$a;->d(I)J

    .line 32
    move-result-wide p1

    .line 33
    return-wide p1
.end method

.method public ic()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/w6;->q:Z

    .line 3
    return v0
.end method

.method public j0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/foundation/layout/w6;->p:Landroidx/compose/foundation/layout/z6;

    .line 3
    sget-object v0, Landroidx/compose/foundation/layout/z6;->Min:Landroidx/compose/foundation/layout/z6;

    .line 5
    if-ne p1, v0, :cond_0

    .line 7
    invoke-interface {p2, p3}, Landroidx/compose/ui/layout/a0;->K0(I)I

    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-interface {p2, p3}, Landroidx/compose/ui/layout/a0;->r0(I)I

    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public final kc()Landroidx/compose/foundation/layout/z6;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w6;->p:Landroidx/compose/foundation/layout/z6;

    .line 3
    return-object v0
.end method

.method public lc(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/layout/w6;->q:Z

    .line 3
    return-void
.end method

.method public final mc(Landroidx/compose/foundation/layout/z6;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/layout/z6;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/layout/w6;->p:Landroidx/compose/foundation/layout/z6;

    .line 3
    return-void
.end method

.method public q0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/foundation/layout/w6;->p:Landroidx/compose/foundation/layout/z6;

    .line 3
    sget-object v0, Landroidx/compose/foundation/layout/z6;->Min:Landroidx/compose/foundation/layout/z6;

    .line 5
    if-ne p1, v0, :cond_0

    .line 7
    invoke-interface {p2, p3}, Landroidx/compose/ui/layout/a0;->K0(I)I

    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-interface {p2, p3}, Landroidx/compose/ui/layout/a0;->r0(I)I

    .line 15
    move-result p1

    .line 16
    return p1
.end method
