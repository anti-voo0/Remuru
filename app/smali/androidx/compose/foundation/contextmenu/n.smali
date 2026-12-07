.class public final synthetic Landroidx/compose/foundation/contextmenu/n;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:J


# direct methods
.method public synthetic constructor <init>(J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/foundation/contextmenu/n;->a:J

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/contextmenu/n;->a:J

    .line 3
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
