.class public final synthetic Landroidx/navigation/compose/g;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/navigation/p0;

.field public final synthetic b:Z

.field public final synthetic c:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Landroidx/navigation/p0;ZLjava/util/List;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigation/compose/g;->a:Landroidx/navigation/p0;

    .line 6
    iput-boolean p2, p0, Landroidx/navigation/compose/g;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/navigation/compose/g;->c:Ljava/util/List;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/compose/g;->a:Landroidx/navigation/p0;

    .line 3
    iget-boolean v1, p0, Landroidx/navigation/compose/g;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/navigation/compose/g;->c:Ljava/util/List;

    .line 7
    check-cast p1, Landroidx/compose/runtime/s1;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/navigation/compose/m;->a(Landroidx/navigation/p0;ZLjava/util/List;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
