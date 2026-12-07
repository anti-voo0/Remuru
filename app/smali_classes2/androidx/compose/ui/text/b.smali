.class public final synthetic Landroidx/compose/ui/text/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/text/j4;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/text/j4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/text/b;->a:Landroidx/compose/ui/text/j4;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/b;->a:Landroidx/compose/ui/text/j4;

    .line 3
    check-cast p1, Landroid/graphics/RectF;

    .line 5
    check-cast p2, Landroid/graphics/RectF;

    .line 7
    invoke-static {v0, p1, p2}, Landroidx/compose/ui/text/c;->K(Landroidx/compose/ui/text/j4;Landroid/graphics/RectF;Landroid/graphics/RectF;)Z

    .line 10
    move-result p1

    .line 11
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
