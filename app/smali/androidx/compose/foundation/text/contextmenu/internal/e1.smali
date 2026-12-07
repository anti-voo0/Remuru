.class public final synthetic Landroidx/compose/foundation/text/contextmenu/internal/e1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroid/view/textclassifier/TextClassification;


# direct methods
.method public synthetic constructor <init>(Landroid/view/textclassifier/TextClassification;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/e1;->a:Landroid/view/textclassifier/TextClassification;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/e1;->a:Landroid/view/textclassifier/TextClassification;

    .line 3
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p2, Ljava/lang/Integer;

    .line 7
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 10
    move-result p2

    .line 11
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/text/contextmenu/internal/k1;->b(Landroid/view/textclassifier/TextClassification;Landroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
