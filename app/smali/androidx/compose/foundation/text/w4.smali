.class public final synthetic Landroidx/compose/foundation/text/w4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/x4;

.field public final synthetic b:Landroidx/compose/ui/layout/h1;

.field public final synthetic c:Landroidx/compose/ui/layout/t2;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/x4;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/w4;->a:Landroidx/compose/foundation/text/x4;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/w4;->b:Landroidx/compose/ui/layout/h1;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/w4;->c:Landroidx/compose/ui/layout/t2;

    .line 10
    iput p4, p0, Landroidx/compose/foundation/text/w4;->d:I

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/w4;->a:Landroidx/compose/foundation/text/x4;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/w4;->b:Landroidx/compose/ui/layout/h1;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/w4;->c:Landroidx/compose/ui/layout/t2;

    .line 7
    iget v3, p0, Landroidx/compose/foundation/text/w4;->d:I

    .line 9
    check-cast p1, Landroidx/compose/ui/layout/t2$a;

    .line 11
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/compose/foundation/text/x4;->a(Landroidx/compose/foundation/text/x4;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
