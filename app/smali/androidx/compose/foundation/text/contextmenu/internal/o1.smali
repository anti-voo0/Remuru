.class public final synthetic Landroidx/compose/foundation/text/contextmenu/internal/o1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/MenuItem$OnMenuItemClickListener;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Landroid/view/textclassifier/TextClassification;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Landroid/view/textclassifier/TextClassification;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/o1;->a:Landroid/content/Context;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/contextmenu/internal/o1;->b:Landroid/view/textclassifier/TextClassification;

    .line 8
    return-void
.end method


# virtual methods
.method public final onMenuItemClick(Landroid/view/MenuItem;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/o1;->a:Landroid/content/Context;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/internal/o1;->b:Landroid/view/textclassifier/TextClassification;

    .line 5
    invoke-static {v0, v1, p1}, Landroidx/compose/foundation/text/contextmenu/internal/q1;->b(Landroid/content/Context;Landroid/view/textclassifier/TextClassification;Landroid/view/MenuItem;)Z

    .line 8
    const/4 p1, 0x1

    .line 9
    return p1
.end method
