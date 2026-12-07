.class public final synthetic Landroidx/compose/foundation/layout/b5;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/layout/d5;

.field public final synthetic b:Landroidx/compose/ui/layout/n3;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/layout/d5;Landroidx/compose/ui/layout/n3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/b5;->a:Landroidx/compose/foundation/layout/d5;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/layout/b5;->b:Landroidx/compose/ui/layout/n3;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/b5;->a:Landroidx/compose/foundation/layout/d5;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/layout/b5;->b:Landroidx/compose/ui/layout/n3;

    .line 5
    check-cast p1, Ljava/lang/Boolean;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    move-result p1

    .line 11
    check-cast p2, Ljava/lang/Integer;

    .line 13
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 16
    move-result p2

    .line 17
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/foundation/layout/d5;->c(Landroidx/compose/foundation/layout/d5;Landroidx/compose/ui/layout/n3;ZI)Landroidx/compose/ui/layout/e1;

    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method
