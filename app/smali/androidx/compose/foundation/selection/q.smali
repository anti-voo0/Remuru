.class final Landroidx/compose/foundation/selection/q;
.super Landroidx/compose/foundation/b2;
.source "Toggleable.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0002\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\n\u001a\u00020\u0008\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u0012\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\u0004\u0008\u0010\u0010\u0011JQ\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u00082\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u000e*\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Landroidx/compose/foundation/selection/q;",
        "Landroidx/compose/foundation/b2;",
        "Lx0/a;",
        "state",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "Landroidx/compose/foundation/e4;",
        "indicationNodeFactory",
        "",
        "useLocalIndication",
        "enabled",
        "Landroidx/compose/ui/semantics/n;",
        "role",
        "Lkotlin/Function0;",
        "",
        "onClick",
        "<init>",
        "(Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "td",
        "(Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)V",
        "Landroidx/compose/ui/semantics/k0;",
        "Dc",
        "(Landroidx/compose/ui/semantics/k0;)V",
        "x2",
        "Lx0/a;",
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
.field private x2:Lx0/a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx0/a;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/foundation/e4;",
            "ZZ",
            "Landroidx/compose/ui/semantics/n;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    const/4 v8, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p2

    move-object v2, p3

    move v3, p4

    move v4, p5

    move-object v6, p6

    move-object/from16 v7, p7

    .line 2
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/d;-><init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/selection/q;->x2:Lx0/a;

    return-void
.end method

.method public synthetic constructor <init>(Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p7}, Landroidx/compose/foundation/selection/q;-><init>(Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)V

    return-void
.end method

.method public static synthetic rd(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/autofill/b0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/selection/q;->sd(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/autofill/b0;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final sd(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/autofill/b0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/autofill/b0;->b()Ljava/lang/Boolean;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    move-result p1

    .line 11
    invoke-static {p1}, Lx0/b;->a(Z)Lx0/a;

    .line 14
    move-result-object p1

    .line 15
    invoke-static {p0, p1}, Landroidx/compose/ui/semantics/h0;->l2(Landroidx/compose/ui/semantics/k0;Lx0/a;)V

    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0
.end method


# virtual methods
.method public Dc(Landroidx/compose/ui/semantics/k0;)V
    .locals 4
    .param p1    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/selection/q;->x2:Lx0/a;

    .line 3
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->l2(Landroidx/compose/ui/semantics/k0;Lx0/a;)V

    .line 6
    sget-object v0, Landroidx/compose/ui/autofill/x;->a:Landroidx/compose/ui/autofill/x$a;

    .line 8
    invoke-virtual {v0}, Landroidx/compose/ui/autofill/x$a;->e()Landroidx/compose/ui/autofill/x;

    .line 11
    move-result-object v0

    .line 12
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->C1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/autofill/x;)V

    .line 15
    sget-object v0, Landroidx/compose/ui/autofill/b0;->a:Landroidx/compose/ui/autofill/b0$a;

    .line 17
    iget-object v1, p0, Landroidx/compose/foundation/selection/q;->x2:Lx0/a;

    .line 19
    sget-object v2, Lx0/a;->Indeterminate:Lx0/a;

    .line 21
    const/4 v3, 0x1

    .line 22
    if-eq v1, v2, :cond_0

    .line 24
    move v1, v3

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v1, 0x0

    .line 27
    :goto_0
    invoke-static {v0, v1}, Landroidx/compose/ui/autofill/c0;->b(Landroidx/compose/ui/autofill/b0$a;Z)Landroidx/compose/ui/autofill/b0;

    .line 30
    move-result-object v0

    .line 31
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->I1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/autofill/b0;)V

    .line 34
    new-instance v0, Landroidx/compose/foundation/selection/p;

    .line 36
    invoke-direct {v0, p1}, Landroidx/compose/foundation/selection/p;-><init>(Landroidx/compose/ui/semantics/k0;)V

    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-static {p1, v1, v0, v3, v1}, Landroidx/compose/ui/semantics/h0;->Y0(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 43
    return-void
.end method

.method public final td(Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)V
    .locals 8
    .param p1    # Lx0/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/e4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/semantics/n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx0/a;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/foundation/e4;",
            "ZZ",
            "Landroidx/compose/ui/semantics/n;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/selection/q;->x2:Lx0/a;

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-object p1, p0, Landroidx/compose/foundation/selection/q;->x2:Lx0/a;

    .line 7
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->i1()V

    .line 14
    :cond_0
    const/4 v5, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move-object v1, p2

    .line 17
    move-object v2, p3

    .line 18
    move v3, p4

    .line 19
    move v4, p5

    .line 20
    move-object v6, p6

    .line 21
    move-object v7, p7

    .line 22
    invoke-virtual/range {v0 .. v7}, Landroidx/compose/foundation/b2;->qd(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)V

    .line 25
    return-void
.end method
