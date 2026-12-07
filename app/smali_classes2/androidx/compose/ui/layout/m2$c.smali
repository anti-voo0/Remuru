.class final Landroidx/compose/ui/layout/m2$c;
.super Lkotlin/jvm/internal/Lambda;
.source "OnVisibilityChangedModifier.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/layout/m2;->Fc()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function0<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "",
        "d",
        "()V"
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
    iput-object p1, p0, Landroidx/compose/ui/layout/m2$c;->b:Landroidx/compose/ui/layout/m2;

    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/m2$c;->b:Landroidx/compose/ui/layout/m2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/layout/m2;->tc()Landroidx/compose/ui/layout/g0;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/layout/g0;->a()Landroidx/compose/ui/spatial/l;

    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    iget-object v1, p0, Landroidx/compose/ui/layout/m2$c;->b:Landroidx/compose/ui/layout/m2;

    .line 17
    invoke-virtual {v1}, Landroidx/compose/ui/layout/m2;->pc()Landroidx/compose/ui/spatial/l;

    .line 20
    move-result-object v1

    .line 21
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_1

    .line 27
    iget-object v1, p0, Landroidx/compose/ui/layout/m2$c;->b:Landroidx/compose/ui/layout/m2;

    .line 29
    invoke-virtual {v1, v0}, Landroidx/compose/ui/layout/m2;->Ac(Landroidx/compose/ui/spatial/l;)V

    .line 32
    iget-object v0, p0, Landroidx/compose/ui/layout/m2$c;->b:Landroidx/compose/ui/layout/m2;

    .line 34
    invoke-virtual {v0}, Landroidx/compose/ui/layout/m2;->ic()V

    .line 37
    :cond_1
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/m2$c;->d()V

    .line 4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object v0
.end method
