.class public final synthetic Landroidx/compose/animation/core/m3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/animation/core/n3;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/animation/core/n3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/core/m3;->a:Landroidx/compose/animation/core/n3;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/m3;->a:Landroidx/compose/animation/core/n3;

    .line 3
    invoke-static {v0}, Landroidx/compose/animation/core/n3;->d(Landroidx/compose/animation/core/n3;)J

    .line 6
    move-result-wide v0

    .line 7
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
