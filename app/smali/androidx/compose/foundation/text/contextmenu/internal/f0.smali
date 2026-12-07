.class public final synthetic Landroidx/compose/foundation/text/contextmenu/internal/f0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:La0/b;

.field public final synthetic b:La0/h;


# direct methods
.method public synthetic constructor <init>(La0/b;La0/h;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/f0;->a:La0/b;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/contextmenu/internal/f0;->b:La0/h;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/f0;->a:La0/b;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/internal/f0;->b:La0/h;

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/contextmenu/internal/k0;->k(La0/b;La0/h;)Lkotlin/Unit;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
