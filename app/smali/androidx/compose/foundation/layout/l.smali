.class public final synthetic Landroidx/compose/foundation/layout/l;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/compose/foundation/layout/t$k;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/e$b;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/e$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/l;->a:Landroidx/compose/ui/e$b;

    .line 6
    return-void
.end method


# virtual methods
.method public final a(ILandroidx/compose/ui/unit/x;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/l;->a:Landroidx/compose/ui/e$b;

    .line 3
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/layout/t;->b(Landroidx/compose/ui/e$b;ILandroidx/compose/ui/unit/x;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method
