.class final Landroidx/compose/foundation/layout/s7;
.super Landroidx/compose/ui/g0$d;
.source "Offset.kt"

# interfaces
.implements Landroidx/compose/ui/node/g0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0015\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ#\u0010\u0013\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018\"\u0004\u0008\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001b\u0010\u0016\u001a\u0004\u0008\u001c\u0010\u0018\"\u0004\u0008\u001d\u0010\u001aR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008 \u0010!\"\u0004\u0008\"\u0010#R\u001a\u0010&\u001a\u00020\u00068\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008$\u0010\u001f\u001a\u0004\u0008%\u0010!\u00a8\u0006\'"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/s7;",
        "Landroidx/compose/ui/node/g0;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/unit/i;",
        "x",
        "y",
        "",
        "rtlAware",
        "<init>",
        "(FFZLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "",
        "oc",
        "(FFZ)V",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "p",
        "F",
        "ic",
        "()F",
        "mc",
        "(F)V",
        "q",
        "jc",
        "nc",
        "r",
        "Z",
        "hc",
        "()Z",
        "lc",
        "(Z)V",
        "s",
        "Ib",
        "shouldAutoInvalidate",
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
.field private p:F

.field private q:F

.field private r:Z

.field private final s:Z


# direct methods
.method private constructor <init>(FFZ)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    iput p1, p0, Landroidx/compose/foundation/layout/s7;->p:F

    iput p2, p0, Landroidx/compose/foundation/layout/s7;->q:F

    iput-boolean p3, p0, Landroidx/compose/foundation/layout/s7;->r:Z

    return-void
.end method

.method public synthetic constructor <init>(FFZLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/layout/s7;-><init>(FFZ)V

    return-void
.end method

.method public static synthetic gc(Landroidx/compose/foundation/layout/s7;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/layout/s7;->kc(Landroidx/compose/foundation/layout/s7;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final kc(Landroidx/compose/foundation/layout/s7;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    iget-boolean v2, p0, Landroidx/compose/foundation/layout/s7;->r:Z

    .line 3
    if-eqz v2, :cond_0

    .line 5
    iget v2, p0, Landroidx/compose/foundation/layout/s7;->p:F

    .line 7
    invoke-interface {p2, v2}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 10
    move-result v2

    .line 11
    iget v0, p0, Landroidx/compose/foundation/layout/s7;->q:F

    .line 13
    invoke-interface {p2, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 16
    move-result v3

    .line 17
    const/4 v5, 0x4

    .line 18
    const/4 v6, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    move-object v1, p1

    .line 21
    move-object v0, p2

    .line 22
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget v2, p0, Landroidx/compose/foundation/layout/s7;->p:F

    .line 28
    invoke-interface {p2, v2}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 31
    move-result v2

    .line 32
    iget v0, p0, Landroidx/compose/foundation/layout/s7;->q:F

    .line 34
    invoke-interface {p2, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 37
    move-result v3

    .line 38
    const/4 v5, 0x4

    .line 39
    const/4 v6, 0x0

    .line 40
    const/4 v4, 0x0

    .line 41
    move-object v1, p1

    .line 42
    move-object v0, p2

    .line 43
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 46
    :goto_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    return-object v0
.end method


# virtual methods
.method public Ib()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/s7;->s:Z

    .line 3
    return v0
.end method

.method public final hc()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/s7;->r:Z

    .line 3
    return v0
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
    new-instance v4, Landroidx/compose/foundation/layout/r7;

    .line 15
    invoke-direct {v4, p0, p2}, Landroidx/compose/foundation/layout/r7;-><init>(Landroidx/compose/foundation/layout/s7;Landroidx/compose/ui/layout/t2;)V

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

.method public final ic()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/s7;->p:F

    .line 3
    return v0
.end method

.method public final jc()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/s7;->q:F

    .line 3
    return v0
.end method

.method public final lc(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/layout/s7;->r:Z

    .line 3
    return-void
.end method

.method public final mc(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/s7;->p:F

    .line 3
    return-void
.end method

.method public final nc(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/s7;->q:F

    .line 3
    return-void
.end method

.method public final oc(FFZ)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/s7;->p:F

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget v0, p0, Landroidx/compose/foundation/layout/s7;->q:F

    .line 11
    invoke-static {v0, p2}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/s7;->r:Z

    .line 19
    if-eq v0, p3, :cond_1

    .line 21
    :cond_0
    invoke-static {p0}, Landroidx/compose/ui/node/j0;->c(Landroidx/compose/ui/node/g0;)V

    .line 24
    :cond_1
    iput p1, p0, Landroidx/compose/foundation/layout/s7;->p:F

    .line 26
    iput p2, p0, Landroidx/compose/foundation/layout/s7;->q:F

    .line 28
    iput-boolean p3, p0, Landroidx/compose/foundation/layout/s7;->r:Z

    .line 30
    return-void
.end method
