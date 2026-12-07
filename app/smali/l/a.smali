.class public final synthetic Ll/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/camera/core/impl/c0$a;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Landroidx/camera/core/impl/s0;Landroidx/camera/core/x;J)Landroidx/camera/core/impl/c0;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/camera2/internal/a0;

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-wide v4, p4

    .line 7
    invoke-direct/range {v0 .. v5}, Landroidx/camera/camera2/internal/a0;-><init>(Landroid/content/Context;Landroidx/camera/core/impl/s0;Landroidx/camera/core/x;J)V

    .line 10
    return-object v0
.end method
