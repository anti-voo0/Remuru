.class final Landroidx/compose/foundation/layout/a6;
.super Landroidx/compose/ui/g0$d;
.source "Grid.kt"

# interfaces
.implements Landroidx/compose/ui/node/c2;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0019\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u0000*\u00020\u000c2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014\"\u0004\u0008\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0017\u0010\u0012\u001a\u0004\u0008\u0018\u0010\u0014\"\u0004\u0008\u0019\u0010\u0016R\"\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001a\u0010\u0012\u001a\u0004\u0008\u001b\u0010\u0014\"\u0004\u0008\u001c\u0010\u0016R\"\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001d\u0010\u0012\u001a\u0004\u0008\u001e\u0010\u0014\"\u0004\u0008\u001f\u0010\u0016R\"\u0010\t\u001a\u00020\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008 \u0010!\u001a\u0004\u0008\"\u0010#\"\u0004\u0008$\u0010%\u00a8\u0006&"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/a6;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/node/c2;",
        "",
        "row",
        "column",
        "rowSpan",
        "columnSpan",
        "Landroidx/compose/ui/e;",
        "alignment",
        "<init>",
        "(IIIILandroidx/compose/ui/e;)V",
        "Landroidx/compose/ui/unit/e;",
        "",
        "parentData",
        "lc",
        "(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Landroidx/compose/foundation/layout/a6;",
        "p",
        "I",
        "jc",
        "()I",
        "pc",
        "(I)V",
        "q",
        "hc",
        "nc",
        "r",
        "kc",
        "qc",
        "s",
        "ic",
        "oc",
        "t",
        "Landroidx/compose/ui/e;",
        "gc",
        "()Landroidx/compose/ui/e;",
        "mc",
        "(Landroidx/compose/ui/e;)V",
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
.field private p:I

.field private q:I

.field private r:I

.field private s:I

.field private t:Landroidx/compose/ui/e;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(IIIILandroidx/compose/ui/e;)V
    .locals 0
    .param p5    # Landroidx/compose/ui/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/foundation/layout/a6;->p:I

    .line 6
    iput p2, p0, Landroidx/compose/foundation/layout/a6;->q:I

    .line 8
    iput p3, p0, Landroidx/compose/foundation/layout/a6;->r:I

    .line 10
    iput p4, p0, Landroidx/compose/foundation/layout/a6;->s:I

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/layout/a6;->t:Landroidx/compose/ui/e;

    .line 14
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
    iget-object v0, p0, Landroidx/compose/foundation/layout/a6;->t:Landroidx/compose/ui/e;

    .line 3
    return-object v0
.end method

.method public final hc()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/a6;->q:I

    .line 3
    return v0
.end method

.method public final ic()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/a6;->s:I

    .line 3
    return v0
.end method

.method public final jc()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/a6;->p:I

    .line 3
    return v0
.end method

.method public final kc()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/a6;->r:I

    .line 3
    return v0
.end method

.method public lc(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Landroidx/compose/foundation/layout/a6;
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

.method public final mc(Landroidx/compose/ui/e;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/layout/a6;->t:Landroidx/compose/ui/e;

    .line 3
    return-void
.end method

.method public final nc(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/a6;->q:I

    .line 3
    return-void
.end method

.method public final oc(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/a6;->s:I

    .line 3
    return-void
.end method

.method public final pc(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/a6;->p:I

    .line 3
    return-void
.end method

.method public final qc(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/a6;->r:I

    .line 3
    return-void
.end method
