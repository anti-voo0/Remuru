.class public final synthetic Landroidx/compose/foundation/text/contextmenu/internal/f1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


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
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/f1;->a:Landroid/content/Context;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/contextmenu/internal/f1;->b:Landroid/view/textclassifier/TextClassification;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/f1;->a:Landroid/content/Context;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/internal/f1;->b:Landroid/view/textclassifier/TextClassification;

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/contextmenu/internal/k1;->f(Landroid/content/Context;Landroid/view/textclassifier/TextClassification;)Lkotlin/Unit;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
