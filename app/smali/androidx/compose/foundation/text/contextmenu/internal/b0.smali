.class public final synthetic Landroidx/compose/foundation/text/contextmenu/internal/b0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:La0/d;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:La0/h;


# direct methods
.method public synthetic constructor <init>(La0/d;Landroid/content/Context;La0/h;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/b0;->a:La0/d;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/contextmenu/internal/b0;->b:Landroid/content/Context;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/contextmenu/internal/b0;->c:La0/h;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/b0;->a:La0/d;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/internal/b0;->b:Landroid/content/Context;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/contextmenu/internal/b0;->c:La0/h;

    .line 7
    check-cast p1, Landroidx/compose/foundation/contextmenu/s;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/foundation/text/contextmenu/internal/k0;->j(La0/d;Landroid/content/Context;La0/h;Landroidx/compose/foundation/contextmenu/s;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
