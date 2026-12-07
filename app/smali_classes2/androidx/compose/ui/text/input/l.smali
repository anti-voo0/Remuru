.class public final synthetic Landroidx/compose/ui/text/input/l;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/text/input/j;

.field public final synthetic b:Landroidx/compose/ui/text/input/m;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/text/input/j;Landroidx/compose/ui/text/input/m;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/text/input/l;->a:Landroidx/compose/ui/text/input/j;

    .line 6
    iput-object p2, p0, Landroidx/compose/ui/text/input/l;->b:Landroidx/compose/ui/text/input/m;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/input/l;->a:Landroidx/compose/ui/text/input/j;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/text/input/l;->b:Landroidx/compose/ui/text/input/m;

    .line 5
    check-cast p1, Landroidx/compose/ui/text/input/j;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/ui/text/input/m;->a(Landroidx/compose/ui/text/input/j;Landroidx/compose/ui/text/input/m;Landroidx/compose/ui/text/input/j;)Ljava/lang/CharSequence;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
