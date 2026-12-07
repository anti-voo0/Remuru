.class final Landroidx/compose/foundation/layout/i8;
.super Landroidx/compose/foundation/layout/n6;
.source "WindowInsetsPadding.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/i8;",
        "Landroidx/compose/foundation/layout/n6;",
        "Landroidx/compose/foundation/layout/g8;",
        "paddingValues",
        "<init>",
        "(Landroidx/compose/foundation/layout/g8;)V",
        "",
        "qc",
        "Landroidx/compose/foundation/layout/qa;",
        "ancestorConsumedInsets",
        "ic",
        "(Landroidx/compose/foundation/layout/qa;)Landroidx/compose/foundation/layout/qa;",
        "s",
        "Landroidx/compose/foundation/layout/g8;",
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
.field private s:Landroidx/compose/foundation/layout/g8;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/layout/g8;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/layout/n6;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/i8;->s:Landroidx/compose/foundation/layout/g8;

    .line 6
    return-void
.end method


# virtual methods
.method public ic(Landroidx/compose/foundation/layout/qa;)Landroidx/compose/foundation/layout/qa;
    .locals 2
    .param p1    # Landroidx/compose/foundation/layout/qa;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/i8;->s:Landroidx/compose/foundation/layout/g8;

    .line 3
    new-instance v1, Landroidx/compose/foundation/layout/l8;

    .line 5
    invoke-direct {v1, v0}, Landroidx/compose/foundation/layout/l8;-><init>(Landroidx/compose/foundation/layout/g8;)V

    .line 8
    new-instance v0, Landroidx/compose/foundation/layout/a;

    .line 10
    invoke-direct {v0, p1, v1}, Landroidx/compose/foundation/layout/a;-><init>(Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/qa;)V

    .line 13
    return-object v0
.end method

.method public final qc(Landroidx/compose/foundation/layout/g8;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/i8;->s:Landroidx/compose/foundation/layout/g8;

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iput-object p1, p0, Landroidx/compose/foundation/layout/i8;->s:Landroidx/compose/foundation/layout/g8;

    .line 11
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/n6;->lc()V

    .line 14
    :cond_0
    return-void
.end method
