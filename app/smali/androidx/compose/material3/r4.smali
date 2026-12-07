.class final Landroidx/compose/material3/r4;
.super Ljava/lang/Object;
.source "Checkbox.kt"


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0003\u0018\u00002\u00020\u0001B%\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\n\u001a\u0004\u0008\t\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000c\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\n\u001a\u0004\u0008\u000f\u0010\u000b\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/compose/material3/r4;",
        "",
        "Landroidx/compose/ui/graphics/d4;",
        "checkPath",
        "Landroidx/compose/ui/graphics/l4;",
        "pathMeasure",
        "pathToDraw",
        "<init>",
        "(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/l4;Landroidx/compose/ui/graphics/d4;)V",
        "a",
        "Landroidx/compose/ui/graphics/d4;",
        "()Landroidx/compose/ui/graphics/d4;",
        "b",
        "Landroidx/compose/ui/graphics/l4;",
        "()Landroidx/compose/ui/graphics/l4;",
        "c",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:Landroidx/compose/ui/graphics/d4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/ui/graphics/l4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/ui/graphics/d4;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 6

    .prologue
    .line 1
    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/r4;-><init>(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/l4;Landroidx/compose/ui/graphics/d4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/l4;Landroidx/compose/ui/graphics/d4;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/l4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/material3/r4;->a:Landroidx/compose/ui/graphics/d4;

    .line 4
    iput-object p2, p0, Landroidx/compose/material3/r4;->b:Landroidx/compose/ui/graphics/l4;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/r4;->c:Landroidx/compose/ui/graphics/d4;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/l4;Landroidx/compose/ui/graphics/d4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    .line 6
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    move-result-object p1

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    .line 7
    invoke-static {}, Landroidx/compose/ui/graphics/b1;->a()Landroidx/compose/ui/graphics/l4;

    move-result-object p2

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    .line 8
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    move-result-object p3

    .line 9
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/material3/r4;-><init>(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/l4;Landroidx/compose/ui/graphics/d4;)V

    return-void
.end method


# virtual methods
.method public final a()Landroidx/compose/ui/graphics/d4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/r4;->a:Landroidx/compose/ui/graphics/d4;

    .line 3
    return-object v0
.end method

.method public final b()Landroidx/compose/ui/graphics/l4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/r4;->b:Landroidx/compose/ui/graphics/l4;

    .line 3
    return-object v0
.end method

.method public final c()Landroidx/compose/ui/graphics/d4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/r4;->c:Landroidx/compose/ui/graphics/d4;

    .line 3
    return-object v0
.end method
