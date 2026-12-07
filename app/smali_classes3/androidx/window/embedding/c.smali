.class public final synthetic Landroidx/window/embedding/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/window/embedding/a;

.field public final synthetic b:Landroidx/core/util/e;


# direct methods
.method public synthetic constructor <init>(Landroidx/window/embedding/a;Landroidx/core/util/e;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/window/embedding/c;->a:Landroidx/window/embedding/a;

    .line 6
    iput-object p2, p0, Landroidx/window/embedding/c;->b:Landroidx/core/util/e;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/c;->a:Landroidx/window/embedding/a;

    .line 3
    iget-object v1, p0, Landroidx/window/embedding/c;->b:Landroidx/core/util/e;

    .line 5
    invoke-static {v0, v1}, Landroidx/window/embedding/a$b;->j(Landroidx/window/embedding/a;Landroidx/core/util/e;)Lkotlin/Unit;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
