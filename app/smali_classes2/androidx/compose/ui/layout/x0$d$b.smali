.class public final Landroidx/compose/ui/layout/x0$d$b;
.super Ljava/lang/Object;
.source "SubcomposeLayout.kt"

# interfaces
.implements Landroidx/compose/ui/layout/g1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/layout/x0$d;->a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasureResult$1\n+ 2 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasurePolicy$1\n*L\n1#1,1577:1\n958#2,9:1578\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004R\u0014\u0010\u0008\u001a\u00020\u00058\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u00050\u000b8\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008\r\u0010\u000eR\'\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\u00128VX\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0016\u00b8\u0006\u0000"
    }
    d2 = {
        "androidx/compose/ui/layout/x0$e",
        "Landroidx/compose/ui/layout/g1;",
        "",
        "y",
        "()V",
        "",
        "getWidth",
        "()I",
        "width",
        "getHeight",
        "height",
        "",
        "Landroidx/compose/ui/layout/a;",
        "w",
        "()Ljava/util/Map;",
        "alignmentLines",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/layout/f3;",
        "Lkotlin/ExtensionFunctionType;",
        "x",
        "()Lkotlin/jvm/functions/Function1;",
        "rulers",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasureResult$1\n+ 2 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasurePolicy$1\n*L\n1#1,1577:1\n958#2,9:1578\n*E\n"
    }
.end annotation


# instance fields
.field private final synthetic a:Landroidx/compose/ui/layout/g1;

.field final synthetic b:Landroidx/compose/ui/layout/x0;

.field final synthetic c:I

.field final synthetic d:Landroidx/compose/ui/layout/g1;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/layout/g1;Landroidx/compose/ui/layout/x0;ILandroidx/compose/ui/layout/g1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p2, p0, Landroidx/compose/ui/layout/x0$d$b;->b:Landroidx/compose/ui/layout/x0;

    .line 3
    iput p3, p0, Landroidx/compose/ui/layout/x0$d$b;->c:I

    .line 5
    iput-object p4, p0, Landroidx/compose/ui/layout/x0$d$b;->d:Landroidx/compose/ui/layout/g1;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object p1, p0, Landroidx/compose/ui/layout/x0$d$b;->a:Landroidx/compose/ui/layout/g1;

    .line 12
    return-void
.end method


# virtual methods
.method public getHeight()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/x0$d$b;->a:Landroidx/compose/ui/layout/g1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->getHeight()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getWidth()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/x0$d$b;->a:Landroidx/compose/ui/layout/g1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->getWidth()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public w()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Landroidx/compose/ui/layout/a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/x0$d$b;->a:Landroidx/compose/ui/layout/g1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->w()Ljava/util/Map;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public x()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/layout/f3;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/x0$d$b;->a:Landroidx/compose/ui/layout/g1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->x()Lkotlin/jvm/functions/Function1;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public y()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/x0$d$b;->b:Landroidx/compose/ui/layout/x0;

    .line 3
    iget v1, p0, Landroidx/compose/ui/layout/x0$d$b;->c:I

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/ui/layout/x0;->s(Landroidx/compose/ui/layout/x0;I)V

    .line 8
    iget-object v0, p0, Landroidx/compose/ui/layout/x0$d$b;->d:Landroidx/compose/ui/layout/g1;

    .line 10
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->y()V

    .line 13
    iget-object v0, p0, Landroidx/compose/ui/layout/x0$d$b;->b:Landroidx/compose/ui/layout/x0;

    .line 15
    invoke-static {v0}, Landroidx/compose/ui/layout/x0;->n(Landroidx/compose/ui/layout/x0;)Landroidx/compose/ui/node/l0;

    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->t0()Landroidx/compose/ui/node/l0;

    .line 22
    move-result-object v0

    .line 23
    if-nez v0, :cond_0

    .line 25
    iget-object v0, p0, Landroidx/compose/ui/layout/x0$d$b;->b:Landroidx/compose/ui/layout/x0;

    .line 27
    invoke-static {v0}, Landroidx/compose/ui/layout/x0;->k(Landroidx/compose/ui/layout/x0;)I

    .line 30
    move-result v1

    .line 31
    invoke-virtual {v0, v1}, Landroidx/compose/ui/layout/x0;->D(I)V

    .line 34
    :cond_0
    return-void
.end method
