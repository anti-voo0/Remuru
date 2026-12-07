.class public final synthetic Landroidx/window/area/o;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Landroidx/window/area/n$b;

.field public final synthetic d:Landroidx/window/area/n;


# direct methods
.method public synthetic constructor <init>(IILandroidx/window/area/n$b;Landroidx/window/area/n;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/window/area/o;->a:I

    .line 6
    iput p2, p0, Landroidx/window/area/o;->b:I

    .line 8
    iput-object p3, p0, Landroidx/window/area/o;->c:Landroidx/window/area/n$b;

    .line 10
    iput-object p4, p0, Landroidx/window/area/o;->d:Landroidx/window/area/n;

    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/window/area/o;->a:I

    .line 3
    iget v1, p0, Landroidx/window/area/o;->b:I

    .line 5
    iget-object v2, p0, Landroidx/window/area/o;->c:Landroidx/window/area/n$b;

    .line 7
    iget-object v3, p0, Landroidx/window/area/o;->d:Landroidx/window/area/n;

    .line 9
    invoke-static {v0, v1, v2, v3}, Landroidx/window/area/n$b;->a(IILandroidx/window/area/n$b;Landroidx/window/area/n;)V

    .line 12
    return-void
.end method
