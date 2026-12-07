.class public final synthetic Landroidx/compose/foundation/text/contextmenu/internal/j1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/contextmenu/internal/k1;

.field public final synthetic b:Landroid/graphics/drawable/Drawable;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/contextmenu/internal/k1;Landroid/graphics/drawable/Drawable;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/j1;->a:Landroidx/compose/foundation/text/contextmenu/internal/k1;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/contextmenu/internal/j1;->b:Landroid/graphics/drawable/Drawable;

    .line 8
    iput p3, p0, Landroidx/compose/foundation/text/contextmenu/internal/j1;->c:I

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/j1;->a:Landroidx/compose/foundation/text/contextmenu/internal/k1;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/internal/j1;->b:Landroid/graphics/drawable/Drawable;

    .line 5
    iget v2, p0, Landroidx/compose/foundation/text/contextmenu/internal/j1;->c:I

    .line 7
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 9
    check-cast p2, Ljava/lang/Integer;

    .line 11
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result p2

    .line 15
    invoke-static {v0, v1, v2, p1, p2}, Landroidx/compose/foundation/text/contextmenu/internal/k1;->a(Landroidx/compose/foundation/text/contextmenu/internal/k1;Landroid/graphics/drawable/Drawable;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method
