.class public final synthetic Landroidx/compose/foundation/text/v9;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/w9;

.field public final synthetic b:Landroidx/compose/ui/layout/t2;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/w9;Landroidx/compose/ui/layout/t2;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/v9;->a:Landroidx/compose/foundation/text/w9;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/v9;->b:Landroidx/compose/ui/layout/t2;

    .line 8
    iput p3, p0, Landroidx/compose/foundation/text/v9;->c:I

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/v9;->a:Landroidx/compose/foundation/text/w9;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/v9;->b:Landroidx/compose/ui/layout/t2;

    .line 5
    iget v2, p0, Landroidx/compose/foundation/text/v9;->c:I

    .line 7
    check-cast p1, Landroidx/compose/ui/layout/t2$a;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/foundation/text/w9;->a(Landroidx/compose/foundation/text/w9;Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
