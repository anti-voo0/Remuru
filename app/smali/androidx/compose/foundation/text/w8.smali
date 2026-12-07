.class public final synthetic Landroidx/compose/foundation/text/w8;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/compose/foundation/text/o9;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/g9;

.field public final synthetic b:Landroidx/compose/ui/text/f$e;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/g9;Landroidx/compose/ui/text/f$e;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/w8;->a:Landroidx/compose/foundation/text/g9;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/w8;->b:Landroidx/compose/ui/text/f$e;

    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/foundation/text/m9;)Landroidx/compose/foundation/text/l9;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/w8;->a:Landroidx/compose/foundation/text/g9;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/w8;->b:Landroidx/compose/ui/text/f$e;

    .line 5
    invoke-static {v0, v1, p1}, Landroidx/compose/foundation/text/g9;->k(Landroidx/compose/foundation/text/g9;Landroidx/compose/ui/text/f$e;Landroidx/compose/foundation/text/m9;)Landroidx/compose/foundation/text/l9;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
