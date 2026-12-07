.class public final synthetic Landroidx/window/embedding/g1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/window/reflection/Consumer2;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Landroidx/window/embedding/h1;

.field public final synthetic c:Landroidx/core/util/e;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Landroidx/window/embedding/h1;Landroidx/core/util/e;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/window/embedding/g1;->a:Ljava/lang/String;

    .line 6
    iput-object p2, p0, Landroidx/window/embedding/g1;->b:Landroidx/window/embedding/h1;

    .line 8
    iput-object p3, p0, Landroidx/window/embedding/g1;->c:Landroidx/core/util/e;

    .line 10
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/g1;->a:Ljava/lang/String;

    .line 3
    iget-object v1, p0, Landroidx/window/embedding/g1;->b:Landroidx/window/embedding/h1;

    .line 5
    iget-object v2, p0, Landroidx/window/embedding/g1;->c:Landroidx/core/util/e;

    .line 7
    check-cast p1, Ljava/util/List;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/window/embedding/h1;->a(Ljava/lang/String;Landroidx/window/embedding/h1;Landroidx/core/util/e;Ljava/util/List;)V

    .line 12
    return-void
.end method
