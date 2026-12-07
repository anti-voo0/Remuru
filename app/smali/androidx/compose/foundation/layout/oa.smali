.class final Landroidx/compose/foundation/layout/oa;
.super Landroidx/compose/ui/g0$d;
.source "Visible.kt"

# interfaces
.implements Landroidx/compose/ui/node/g0;
.implements Landroidx/compose/ui/node/k2;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J#\u0010\u000e\u001a\u00020\r*\u00020\u00082\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R*\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00048\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018\"\u0004\u0008\u0019\u0010\u0007R\u001d\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u001a8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001e\u00a8\u0006 "
    }
    d2 = {
        "Landroidx/compose/foundation/layout/oa;",
        "Landroidx/compose/ui/node/g0;",
        "Landroidx/compose/ui/node/k2;",
        "Landroidx/compose/ui/g0$d;",
        "",
        "visible",
        "<init>",
        "(Z)V",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/ui/semantics/k0;",
        "",
        "w0",
        "(Landroidx/compose/ui/semantics/k0;)V",
        "value",
        "p",
        "Z",
        "ic",
        "()Z",
        "kc",
        "Landroidx/compose/ui/semantics/j0;",
        "q",
        "Landroidx/compose/ui/semantics/j0;",
        "hc",
        "()Landroidx/compose/ui/semantics/j0;",
        "Visible",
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
.field private p:Z

.field private final q:Landroidx/compose/ui/semantics/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/ui/semantics/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Z)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/foundation/layout/oa;->p:Z

    .line 6
    new-instance p1, Landroidx/compose/ui/semantics/j0;

    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x2

    .line 10
    const-string v2, "Visible"

    .line 12
    invoke-direct {p1, v2, v0, v1, v0}, Landroidx/compose/ui/semantics/j0;-><init>(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 15
    iput-object p1, p0, Landroidx/compose/foundation/layout/oa;->q:Landroidx/compose/ui/semantics/j0;

    .line 17
    return-void
.end method

.method public static synthetic gc(Landroidx/compose/foundation/layout/oa;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/layout/oa;->jc(Landroidx/compose/foundation/layout/oa;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final jc(Landroidx/compose/foundation/layout/oa;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/compose/foundation/layout/oa;->p:Z

    .line 3
    if-eqz p0, :cond_0

    .line 5
    const/4 v5, 0x4

    .line 6
    const/4 v6, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    move-object v1, p1

    .line 11
    move-object v0, p2

    .line 12
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 15
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method


# virtual methods
.method public final hc()Landroidx/compose/ui/semantics/j0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/ui/semantics/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/oa;->q:Landroidx/compose/ui/semantics/j0;

    .line 3
    return-object v0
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
    new-instance v4, Landroidx/compose/foundation/layout/na;

    .line 15
    invoke-direct {v4, p0, p2}, Landroidx/compose/foundation/layout/na;-><init>(Landroidx/compose/foundation/layout/oa;Landroidx/compose/ui/layout/t2;)V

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

.method public final ic()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/oa;->p:Z

    .line 3
    return v0
.end method

.method public final kc(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/oa;->p:Z

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-boolean p1, p0, Landroidx/compose/foundation/layout/oa;->p:Z

    .line 7
    if-nez p1, :cond_0

    .line 9
    invoke-static {p0}, Landroidx/compose/ui/node/j0;->c(Landroidx/compose/ui/node/g0;)V

    .line 12
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->i1()V

    .line 19
    :cond_0
    return-void
.end method

.method public w0(Landroidx/compose/ui/semantics/k0;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/oa;->q:Landroidx/compose/ui/semantics/j0;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/foundation/layout/oa;->p:Z

    .line 5
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 8
    move-result-object v1

    .line 9
    invoke-interface {p1, v0, v1}, Landroidx/compose/ui/semantics/k0;->b(Landroidx/compose/ui/semantics/j0;Ljava/lang/Object;)V

    .line 12
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/oa;->p:Z

    .line 14
    if-nez v0, :cond_0

    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->J1(Landroidx/compose/ui/semantics/k0;Z)V

    .line 20
    :cond_0
    return-void
.end method
