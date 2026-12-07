.class final Landroidx/compose/foundation/text/y6$a$a;
.super Ljava/lang/Object;
.source "TextFieldDelegate.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/y6$a;->p(Landroidx/compose/ui/text/input/g1;Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/r8;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/graphics/v3;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/ui/layout/j0;


# direct methods
.method constructor <init>(Landroidx/compose/ui/layout/j0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/y6$a$a;->a:Landroidx/compose/ui/layout/j0;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final d([F)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/y6$a$a;->a:Landroidx/compose/ui/layout/j0;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/text/y6$a$a;->a:Landroidx/compose/ui/layout/j0;

    .line 11
    invoke-static {v0}, Landroidx/compose/ui/layout/k0;->f(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/layout/j0;

    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Landroidx/compose/foundation/text/y6$a$a;->a:Landroidx/compose/ui/layout/j0;

    .line 17
    invoke-interface {v0, v1, p1}, Landroidx/compose/ui/layout/j0;->E0(Landroidx/compose/ui/layout/j0;[F)V

    .line 20
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/graphics/v3;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/v3;->A()[F

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/y6$a$a;->d([F)V

    .line 10
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p1
.end method
