.class public final Landroidx/compose/foundation/layout/a2$b;
.super Ljava/lang/Object;
.source "RowColumnImpl.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/layout/a2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0000\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/a2$b;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/layout/a;",
        "alignmentLine",
        "Landroidx/compose/foundation/layout/a2;",
        "a",
        "(Landroidx/compose/ui/layout/a;)Landroidx/compose/foundation/layout/a2;",
        "Landroidx/compose/foundation/layout/h;",
        "alignmentLineProvider",
        "b",
        "(Landroidx/compose/foundation/layout/h;)Landroidx/compose/foundation/layout/a2;",
        "Landroidx/compose/ui/e$c;",
        "vertical",
        "d",
        "(Landroidx/compose/ui/e$c;)Landroidx/compose/foundation/layout/a2;",
        "Landroidx/compose/ui/e$b;",
        "horizontal",
        "c",
        "(Landroidx/compose/ui/e$b;)Landroidx/compose/foundation/layout/a2;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/a;)Landroidx/compose/foundation/layout/a2;
    .locals 2
    .param p1    # Landroidx/compose/ui/layout/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/layout/a2$a;

    .line 3
    new-instance v1, Landroidx/compose/foundation/layout/h$b;

    .line 5
    invoke-direct {v1, p1}, Landroidx/compose/foundation/layout/h$b;-><init>(Landroidx/compose/ui/layout/a;)V

    .line 8
    invoke-direct {v0, v1}, Landroidx/compose/foundation/layout/a2$a;-><init>(Landroidx/compose/foundation/layout/h;)V

    .line 11
    return-object v0
.end method

.method public final b(Landroidx/compose/foundation/layout/h;)Landroidx/compose/foundation/layout/a2;
    .locals 1
    .param p1    # Landroidx/compose/foundation/layout/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/layout/a2$a;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/foundation/layout/a2$a;-><init>(Landroidx/compose/foundation/layout/h;)V

    .line 6
    return-object v0
.end method

.method public final c(Landroidx/compose/ui/e$b;)Landroidx/compose/foundation/layout/a2;
    .locals 1
    .param p1    # Landroidx/compose/ui/e$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/layout/a2$c;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/foundation/layout/a2$c;-><init>(Landroidx/compose/ui/e$b;)V

    .line 6
    return-object v0
.end method

.method public final d(Landroidx/compose/ui/e$c;)Landroidx/compose/foundation/layout/a2;
    .locals 1
    .param p1    # Landroidx/compose/ui/e$c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/layout/a2$d;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/foundation/layout/a2$d;-><init>(Landroidx/compose/ui/e$c;)V

    .line 6
    return-object v0
.end method
