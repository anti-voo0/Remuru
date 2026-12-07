.class public final synthetic Landroidx/window/area/e;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Landroidx/window/area/f;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Landroidx/window/area/f;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/window/area/e;->a:Ljava/lang/Object;

    .line 6
    iput-object p2, p0, Landroidx/window/area/e;->b:Landroidx/window/area/f;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/area/e;->a:Ljava/lang/Object;

    .line 3
    iget-object v1, p0, Landroidx/window/area/e;->b:Landroidx/window/area/f;

    .line 5
    invoke-static {v0, v1}, Landroidx/window/area/f;->a(Ljava/lang/Object;Landroidx/window/area/f;)Z

    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
