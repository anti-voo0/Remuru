.class public final synthetic Landroidx/navigationevent/compose/h0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/navigationevent/compose/d0;

.field public final synthetic b:Landroidx/navigationevent/g;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Landroidx/navigationevent/compose/d0;Landroidx/navigationevent/g;Ljava/util/List;Ljava/util/List;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigationevent/compose/h0;->a:Landroidx/navigationevent/compose/d0;

    .line 6
    iput-object p2, p0, Landroidx/navigationevent/compose/h0;->b:Landroidx/navigationevent/g;

    .line 8
    iput-object p3, p0, Landroidx/navigationevent/compose/h0;->c:Ljava/util/List;

    .line 10
    iput-object p4, p0, Landroidx/navigationevent/compose/h0;->d:Ljava/util/List;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/compose/h0;->a:Landroidx/navigationevent/compose/d0;

    .line 3
    iget-object v1, p0, Landroidx/navigationevent/compose/h0;->b:Landroidx/navigationevent/g;

    .line 5
    iget-object v2, p0, Landroidx/navigationevent/compose/h0;->c:Ljava/util/List;

    .line 7
    iget-object v3, p0, Landroidx/navigationevent/compose/h0;->d:Ljava/util/List;

    .line 9
    invoke-static {v0, v1, v2, v3}, Landroidx/navigationevent/compose/i0;->a(Landroidx/navigationevent/compose/d0;Landroidx/navigationevent/g;Ljava/util/List;Ljava/util/List;)Lkotlin/Unit;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
