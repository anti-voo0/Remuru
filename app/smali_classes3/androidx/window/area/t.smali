.class public final synthetic Landroidx/window/area/t;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/window/area/n;

.field public final synthetic b:Landroidx/window/reflection/Consumer2;

.field public final synthetic c:Landroidx/window/reflection/Consumer2;


# direct methods
.method public synthetic constructor <init>(Landroidx/window/area/n;Landroidx/window/reflection/Consumer2;Landroidx/window/reflection/Consumer2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/window/area/t;->a:Landroidx/window/area/n;

    .line 6
    iput-object p2, p0, Landroidx/window/area/t;->b:Landroidx/window/reflection/Consumer2;

    .line 8
    iput-object p3, p0, Landroidx/window/area/t;->c:Landroidx/window/reflection/Consumer2;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/area/t;->a:Landroidx/window/area/n;

    .line 3
    iget-object v1, p0, Landroidx/window/area/t;->b:Landroidx/window/reflection/Consumer2;

    .line 5
    iget-object v2, p0, Landroidx/window/area/t;->c:Landroidx/window/reflection/Consumer2;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/window/area/n$d;->n(Landroidx/window/area/n;Landroidx/window/reflection/Consumer2;Landroidx/window/reflection/Consumer2;)Lkotlin/Unit;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
