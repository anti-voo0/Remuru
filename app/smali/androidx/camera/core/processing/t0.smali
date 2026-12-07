.class public final synthetic Landroidx/camera/core/processing/t0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/core/util/e;


# instance fields
.field public final synthetic a:Ljava/util/Map;


# direct methods
.method public synthetic constructor <init>(Ljava/util/Map;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/core/processing/t0;->a:Ljava/util/Map;

    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/t0;->a:Ljava/util/Map;

    .line 3
    check-cast p1, Landroidx/camera/core/r3$h;

    .line 5
    invoke-static {v0, p1}, Landroidx/camera/core/processing/v0;->c(Ljava/util/Map;Landroidx/camera/core/r3$h;)V

    .line 8
    return-void
.end method
