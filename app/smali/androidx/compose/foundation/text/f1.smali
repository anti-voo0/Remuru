.class public final synthetic Landroidx/compose/foundation/text/f1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/g9;

.field public final synthetic b:Landroidx/compose/ui/text/f;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/g9;Landroidx/compose/ui/text/f;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/f1;->a:Landroidx/compose/foundation/text/g9;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/f1;->b:Landroidx/compose/ui/text/f;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/f1;->a:Landroidx/compose/foundation/text/g9;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/f1;->b:Landroidx/compose/ui/text/f;

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/y1;->s(Landroidx/compose/foundation/text/g9;Landroidx/compose/ui/text/f;)Landroidx/compose/ui/text/f;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
