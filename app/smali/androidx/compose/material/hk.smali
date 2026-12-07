.class public final synthetic Landroidx/compose/material/hk;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Landroidx/compose/material/tj;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(JLandroidx/compose/material/tj;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/material/hk;->a:J

    .line 6
    iput-object p3, p0, Landroidx/compose/material/hk;->b:Landroidx/compose/material/tj;

    .line 8
    iput-object p4, p0, Landroidx/compose/material/hk;->c:Ljava/lang/String;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material/hk;->a:J

    .line 3
    iget-object v2, p0, Landroidx/compose/material/hk;->b:Landroidx/compose/material/tj;

    .line 5
    iget-object v3, p0, Landroidx/compose/material/hk;->c:Ljava/lang/String;

    .line 7
    move-object v4, p1

    .line 8
    check-cast v4, Landroidx/compose/runtime/h0;

    .line 10
    check-cast p2, Ljava/lang/Integer;

    .line 12
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 15
    move-result v5

    .line 16
    invoke-static/range {v0 .. v5}, Landroidx/compose/material/uk;->d(JLandroidx/compose/material/tj;Ljava/lang/String;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
