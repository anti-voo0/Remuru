.class public final synthetic Landroidx/navigation/compose/j;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/navigation/compose/n;

.field public final synthetic b:Landroidx/navigation/p0;


# direct methods
.method public synthetic constructor <init>(Landroidx/navigation/compose/n;Landroidx/navigation/p0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigation/compose/j;->a:Landroidx/navigation/compose/n;

    .line 6
    iput-object p2, p0, Landroidx/navigation/compose/j;->b:Landroidx/navigation/p0;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/compose/j;->a:Landroidx/navigation/compose/n;

    .line 3
    iget-object v1, p0, Landroidx/navigation/compose/j;->b:Landroidx/navigation/p0;

    .line 5
    invoke-static {v0, v1}, Landroidx/navigation/compose/m;->d(Landroidx/navigation/compose/n;Landroidx/navigation/p0;)Lkotlin/Unit;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
