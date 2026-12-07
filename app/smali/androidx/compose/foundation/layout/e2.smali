.class final Landroidx/compose/foundation/layout/e2;
.super Landroidx/compose/foundation/layout/n6;
.source "WindowInsetsSize.kt"

# interfaces
.implements Landroidx/compose/ui/node/g0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\u000c2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u000f\u0010\u0008J#\u0010\u0016\u001a\u00020\u0015*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u0019\u00a8\u0006\u001e"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/e2;",
        "Landroidx/compose/foundation/layout/n6;",
        "Landroidx/compose/ui/node/g0;",
        "Landroidx/compose/foundation/layout/qa;",
        "insets",
        "Landroidx/compose/foundation/layout/va;",
        "heightCalc",
        "<init>",
        "(Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/va;)V",
        "ancestorConsumedInsets",
        "ic",
        "(Landroidx/compose/foundation/layout/qa;)Landroidx/compose/foundation/layout/qa;",
        "",
        "lc",
        "()V",
        "uc",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "s",
        "Landroidx/compose/foundation/layout/qa;",
        "t",
        "Landroidx/compose/foundation/layout/va;",
        "u",
        "heightInsets",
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
.field private s:Landroidx/compose/foundation/layout/qa;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private t:Landroidx/compose/foundation/layout/va;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private u:Landroidx/compose/foundation/layout/qa;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/va;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/layout/qa;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/layout/va;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/layout/n6;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/e2;->s:Landroidx/compose/foundation/layout/qa;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/layout/e2;->t:Landroidx/compose/foundation/layout/va;

    .line 8
    invoke-static {}, Landroidx/compose/foundation/layout/ya;->a()Landroidx/compose/foundation/layout/qa;

    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Landroidx/compose/foundation/layout/e2;->u:Landroidx/compose/foundation/layout/qa;

    .line 14
    return-void
.end method

.method public static qc(Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static synthetic rc(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/layout/e2;->tc(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final sc(Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final tc(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    const/4 v5, 0x4

    .line 2
    const/4 v6, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, 0x0

    .line 6
    move-object v1, p0

    .line 7
    move-object v0, p1

    .line 8
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p0
.end method


# virtual methods
.method public i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 10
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
    iget-object v0, p0, Landroidx/compose/foundation/layout/e2;->t:Landroidx/compose/foundation/layout/va;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/layout/e2;->u:Landroidx/compose/foundation/layout/qa;

    .line 5
    invoke-interface {v0, v1, p1}, Landroidx/compose/foundation/layout/va;->a(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/unit/e;)I

    .line 8
    move-result v4

    .line 9
    if-nez v4, :cond_0

    .line 11
    new-instance v6, Landroidx/compose/foundation/layout/c2;

    .line 13
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 16
    const/4 v4, 0x0

    .line 17
    const/4 v5, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    const/4 v7, 0x4

    .line 20
    const/4 v8, 0x0

    .line 21
    move-object v2, p1

    .line 22
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 25
    move-result-object v0

    .line 26
    return-object v0

    .line 27
    :cond_0
    move v6, v4

    .line 28
    const/4 v4, 0x0

    .line 29
    const/4 v5, 0x0

    .line 30
    const/4 v8, 0x3

    .line 31
    const/4 v9, 0x0

    .line 32
    move v7, v6

    .line 33
    move-wide v2, p3

    .line 34
    invoke-static/range {v2 .. v9}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 37
    move-result-wide v0

    .line 38
    invoke-interface {p2, v0, v1}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 45
    move-result v3

    .line 46
    move v4, v6

    .line 47
    new-instance v6, Landroidx/compose/foundation/layout/d2;

    .line 49
    invoke-direct {v6, v0}, Landroidx/compose/foundation/layout/d2;-><init>(Landroidx/compose/ui/layout/t2;)V

    .line 52
    const/4 v8, 0x0

    .line 53
    const/4 v5, 0x0

    .line 54
    const/4 v7, 0x4

    .line 55
    move-object v2, p1

    .line 56
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 59
    move-result-object v0

    .line 60
    return-object v0
.end method

.method public ic(Landroidx/compose/foundation/layout/qa;)Landroidx/compose/foundation/layout/qa;
    .locals 0
    .param p1    # Landroidx/compose/foundation/layout/qa;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    return-object p1
.end method

.method public lc()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/e2;->s:Landroidx/compose/foundation/layout/qa;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/n6;->jc()Landroidx/compose/foundation/layout/qa;

    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Landroidx/compose/foundation/layout/l2;

    .line 9
    invoke-direct {v2, v0, v1}, Landroidx/compose/foundation/layout/l2;-><init>(Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/qa;)V

    .line 12
    iput-object v2, p0, Landroidx/compose/foundation/layout/e2;->u:Landroidx/compose/foundation/layout/qa;

    .line 14
    invoke-super {p0}, Landroidx/compose/foundation/layout/n6;->lc()V

    .line 17
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->f1()V

    .line 24
    return-void
.end method

.method public final uc(Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/va;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/layout/qa;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/layout/va;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/e2;->s:Landroidx/compose/foundation/layout/qa;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/layout/e2;->t:Landroidx/compose/foundation/layout/va;

    .line 11
    if-eq p2, v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    :goto_0
    iput-object p1, p0, Landroidx/compose/foundation/layout/e2;->s:Landroidx/compose/foundation/layout/qa;

    .line 17
    iput-object p2, p0, Landroidx/compose/foundation/layout/e2;->t:Landroidx/compose/foundation/layout/va;

    .line 19
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/n6;->jc()Landroidx/compose/foundation/layout/qa;

    .line 22
    move-result-object p2

    .line 23
    new-instance v0, Landroidx/compose/foundation/layout/l2;

    .line 25
    invoke-direct {v0, p1, p2}, Landroidx/compose/foundation/layout/l2;-><init>(Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/qa;)V

    .line 28
    iput-object v0, p0, Landroidx/compose/foundation/layout/e2;->u:Landroidx/compose/foundation/layout/qa;

    .line 30
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->f1()V

    .line 37
    return-void
.end method
