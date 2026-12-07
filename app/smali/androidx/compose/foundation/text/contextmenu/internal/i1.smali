.class public final synthetic Landroidx/compose/foundation/text/contextmenu/internal/i1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroid/graphics/drawable/Drawable;


# direct methods
.method public synthetic constructor <init>(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/i1;->a:Landroid/graphics/drawable/Drawable;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/i1;->a:Landroid/graphics/drawable/Drawable;

    .line 3
    check-cast p1, Landroidx/compose/ui/graphics/drawscope/f;

    .line 5
    invoke-static {v0, p1}, Landroidx/compose/foundation/text/contextmenu/internal/k1;->e(Landroid/graphics/drawable/Drawable;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
