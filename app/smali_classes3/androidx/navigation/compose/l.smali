.class public final synthetic Landroidx/navigation/compose/l;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/snapshots/SnapshotStateList;

.field public final synthetic b:Landroidx/navigation/p0;

.field public final synthetic c:Landroidx/navigation/compose/n;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/snapshots/SnapshotStateList;Landroidx/navigation/p0;Landroidx/navigation/compose/n;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigation/compose/l;->a:Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 6
    iput-object p2, p0, Landroidx/navigation/compose/l;->b:Landroidx/navigation/p0;

    .line 8
    iput-object p3, p0, Landroidx/navigation/compose/l;->c:Landroidx/navigation/compose/n;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/compose/l;->a:Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 3
    iget-object v1, p0, Landroidx/navigation/compose/l;->b:Landroidx/navigation/p0;

    .line 5
    iget-object v2, p0, Landroidx/navigation/compose/l;->c:Landroidx/navigation/compose/n;

    .line 7
    check-cast p1, Landroidx/compose/runtime/s1;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/navigation/compose/m$a;->d(Landroidx/compose/runtime/snapshots/SnapshotStateList;Landroidx/navigation/p0;Landroidx/navigation/compose/n;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
