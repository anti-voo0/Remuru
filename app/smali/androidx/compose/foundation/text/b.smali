.class public final synthetic Landroidx/compose/foundation/text/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:J


# direct methods
.method public synthetic constructor <init>(J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/foundation/text/b;->a:J

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/text/b;->a:J

    .line 3
    check-cast p1, Landroidx/compose/ui/draw/k;

    .line 5
    invoke-static {v0, v1, p1}, Landroidx/compose/foundation/text/g;->f(JLandroidx/compose/ui/draw/k;)Landroidx/compose/ui/draw/r;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
