.class public final synthetic Landroidx/compose/foundation/text/contextmenu/internal/j;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/MenuItem$OnMenuItemClickListener;


# instance fields
.field public final synthetic a:La0/b;

.field public final synthetic b:Landroidx/compose/foundation/text/contextmenu/internal/k$a;


# direct methods
.method public synthetic constructor <init>(La0/b;Landroidx/compose/foundation/text/contextmenu/internal/k$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/j;->a:La0/b;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/contextmenu/internal/j;->b:Landroidx/compose/foundation/text/contextmenu/internal/k$a;

    .line 8
    return-void
.end method


# virtual methods
.method public final onMenuItemClick(Landroid/view/MenuItem;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/j;->a:La0/b;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/internal/j;->b:Landroidx/compose/foundation/text/contextmenu/internal/k$a;

    .line 5
    invoke-static {v0, v1, p1}, Landroidx/compose/foundation/text/contextmenu/internal/k$a;->b(La0/b;Landroidx/compose/foundation/text/contextmenu/internal/k$a;Landroid/view/MenuItem;)Z

    .line 8
    const/4 p1, 0x1

    .line 9
    return p1
.end method
