.class public final synthetic Landroidx/compose/foundation/text/contextmenu/internal/l;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/contextmenu/internal/k;

.field public final synthetic b:Landroidx/compose/foundation/text/contextmenu/internal/v0;

.field public final synthetic c:Landroidx/compose/foundation/text/contextmenu/internal/k$b;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroidx/compose/foundation/text/contextmenu/internal/v0;Landroidx/compose/foundation/text/contextmenu/internal/k$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/l;->a:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/contextmenu/internal/l;->b:Landroidx/compose/foundation/text/contextmenu/internal/v0;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/contextmenu/internal/l;->c:Landroidx/compose/foundation/text/contextmenu/internal/k$b;

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/l;->a:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/internal/l;->b:Landroidx/compose/foundation/text/contextmenu/internal/v0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/contextmenu/internal/l;->c:Landroidx/compose/foundation/text/contextmenu/internal/k$b;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->j(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroidx/compose/foundation/text/contextmenu/internal/v0;Landroidx/compose/foundation/text/contextmenu/internal/k$b;)V

    .line 10
    return-void
.end method
