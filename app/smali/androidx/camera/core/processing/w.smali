.class public final synthetic Landroidx/camera/core/processing/w;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/concurrent/futures/d$c;


# instance fields
.field public final synthetic a:Landroidx/camera/core/processing/x;

.field public final synthetic b:Landroidx/camera/core/b2$b;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/core/processing/x;Landroidx/camera/core/b2$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/core/processing/w;->a:Landroidx/camera/core/processing/x;

    .line 6
    iput-object p2, p0, Landroidx/camera/core/processing/w;->b:Landroidx/camera/core/b2$b;

    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/w;->a:Landroidx/camera/core/processing/x;

    .line 3
    iget-object v1, p0, Landroidx/camera/core/processing/w;->b:Landroidx/camera/core/b2$b;

    .line 5
    invoke-static {v0, v1, p1}, Landroidx/camera/core/processing/x;->a(Landroidx/camera/core/processing/x;Landroidx/camera/core/b2$b;Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
