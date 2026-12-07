.class final Landroidx/compose/foundation/layout/v7;
.super Landroidx/compose/ui/g0$d;
.source "Offset.kt"

# interfaces
.implements Landroidx/compose/ui/node/g0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0012\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002B(\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0008\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ.\u0010\r\u001a\u00020\u000c2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0008\u00062\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\r\u0010\u000bJ#\u0010\u0014\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R3\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0008\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019\"\u0004\u0008\u001a\u0010\u001bR\"\u0010\t\u001a\u00020\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001c\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u001f\"\u0004\u0008 \u0010!R\u001a\u0010$\u001a\u00020\u00088\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008\"\u0010\u001d\u001a\u0004\u0008#\u0010\u001f\u00a8\u0006%"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/v7;",
        "Landroidx/compose/ui/node/g0;",
        "Landroidx/compose/ui/g0$d;",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/unit/e;",
        "Landroidx/compose/ui/unit/r;",
        "Lkotlin/ExtensionFunctionType;",
        "offset",
        "",
        "rtlAware",
        "<init>",
        "(Lkotlin/jvm/functions/Function1;Z)V",
        "",
        "mc",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "p",
        "Lkotlin/jvm/functions/Function1;",
        "hc",
        "()Lkotlin/jvm/functions/Function1;",
        "kc",
        "(Lkotlin/jvm/functions/Function1;)V",
        "q",
        "Z",
        "ic",
        "()Z",
        "lc",
        "(Z)V",
        "r",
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
.field private p:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/unit/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private q:Z

.field private final r:Z


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;Z)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/unit/r;",
            ">;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/v7;->p:Lkotlin/jvm/functions/Function1;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/foundation/layout/v7;->q:Z

    .line 8
    return-void
.end method

.method public static synthetic gc(Landroidx/compose/foundation/layout/v7;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/layout/v7;->jc(Landroidx/compose/foundation/layout/v7;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final jc(Landroidx/compose/foundation/layout/v7;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 10

    .prologue
    .line 1
    iget-object v1, p0, Landroidx/compose/foundation/layout/v7;->p:Lkotlin/jvm/functions/Function1;

    .line 3
    invoke-interface {v1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Landroidx/compose/ui/unit/r;

    .line 9
    invoke-virtual {v1}, Landroidx/compose/ui/unit/r;->x()J

    .line 12
    move-result-wide v3

    .line 13
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/v7;->q:Z

    .line 15
    const-wide v5, 0xffffffffL

    .line 20
    const/16 v1, 0x20

    .line 22
    if-eqz v0, :cond_0

    .line 24
    shr-long v0, v3, v1

    .line 26
    long-to-int v0, v0

    .line 27
    and-long/2addr v3, v5

    .line 28
    long-to-int v5, v3

    .line 29
    const/16 v8, 0xc

    .line 31
    const/4 v9, 0x0

    .line 32
    const/4 v6, 0x0

    .line 33
    const/4 v7, 0x0

    .line 34
    move-object v3, p1

    .line 35
    move-object v2, p2

    .line 36
    move v4, v0

    .line 37
    invoke-static/range {v2 .. v9}, Landroidx/compose/ui/layout/t2$a;->r0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    shr-long v0, v3, v1

    .line 43
    long-to-int v0, v0

    .line 44
    and-long v1, v3, v5

    .line 46
    long-to-int v5, v1

    .line 47
    const/16 v8, 0xc

    .line 49
    const/4 v9, 0x0

    .line 50
    const/4 v6, 0x0

    .line 51
    const/4 v7, 0x0

    .line 52
    move-object v3, p1

    .line 53
    move-object v2, p2

    .line 54
    move v4, v0

    .line 55
    invoke-static/range {v2 .. v9}, Landroidx/compose/ui/layout/t2$a;->F0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 58
    :goto_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 60
    return-object v0
.end method


# virtual methods
.method public Ib()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/v7;->r:Z

    .line 3
    return v0
.end method

.method public final hc()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/unit/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/v7;->p:Lkotlin/jvm/functions/Function1;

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
    new-instance v4, Landroidx/compose/foundation/layout/u7;

    .line 15
    invoke-direct {v4, p0, p2}, Landroidx/compose/foundation/layout/u7;-><init>(Landroidx/compose/foundation/layout/v7;Landroidx/compose/ui/layout/t2;)V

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
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/v7;->q:Z

    .line 3
    return v0
.end method

.method public final kc(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/unit/r;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/layout/v7;->p:Lkotlin/jvm/functions/Function1;

    .line 3
    return-void
.end method

.method public final lc(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/layout/v7;->q:Z

    .line 3
    return-void
.end method

.method public final mc(Lkotlin/jvm/functions/Function1;Z)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/unit/r;",
            ">;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/v7;->p:Lkotlin/jvm/functions/Function1;

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/v7;->q:Z

    .line 7
    if-eq v0, p2, :cond_1

    .line 9
    :cond_0
    invoke-static {p0}, Landroidx/compose/ui/node/j0;->c(Landroidx/compose/ui/node/g0;)V

    .line 12
    :cond_1
    iput-object p1, p0, Landroidx/compose/foundation/layout/v7;->p:Lkotlin/jvm/functions/Function1;

    .line 14
    iput-boolean p2, p0, Landroidx/compose/foundation/layout/v7;->q:Z

    .line 16
    return-void
.end method
