.class final Landroidx/compose/ui/layout/m2$b;
.super Lkotlin/jvm/internal/Lambda;
.source "OnVisibilityChangedModifier.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/layout/m2;-><init>(JFLandroidx/compose/ui/layout/g0;Lkotlin/jvm/functions/Function1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/spatial/l;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroidx/compose/ui/spatial/l;",
        "bounds",
        "",
        "d",
        "(Landroidx/compose/ui/spatial/l;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/layout/m2;


# direct methods
.method constructor <init>(Landroidx/compose/ui/layout/m2;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/layout/m2$b;->b:Landroidx/compose/ui/layout/m2;

    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/spatial/l;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/m2$b;->b:Landroidx/compose/ui/layout/m2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/layout/m2;->tc()Landroidx/compose/ui/layout/g0;

    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-virtual {v1}, Landroidx/compose/ui/layout/g0;->a()Landroidx/compose/ui/spatial/l;

    .line 12
    move-result-object v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    invoke-virtual {v0, v1}, Landroidx/compose/ui/layout/m2;->Ac(Landroidx/compose/ui/spatial/l;)V

    .line 18
    iget-object v0, p0, Landroidx/compose/ui/layout/m2$b;->b:Landroidx/compose/ui/layout/m2;

    .line 20
    invoke-virtual {v0}, Landroidx/compose/ui/layout/m2;->rc()F

    .line 23
    move-result v1

    .line 24
    iget-object v2, p0, Landroidx/compose/ui/layout/m2$b;->b:Landroidx/compose/ui/layout/m2;

    .line 26
    invoke-virtual {v2}, Landroidx/compose/ui/layout/m2;->pc()Landroidx/compose/ui/spatial/l;

    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v0, v1, p1, v2}, Landroidx/compose/ui/layout/m2;->gc(FLandroidx/compose/ui/spatial/l;Landroidx/compose/ui/spatial/l;)V

    .line 33
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/spatial/l;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/layout/m2$b;->d(Landroidx/compose/ui/spatial/l;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
