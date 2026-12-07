.class public final Landroidx/core/os/j;
.super Ljava/lang/Object;
.source "ExecutorCompat.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/os/j$a;
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(Landroid/os/Handler;)Ljava/util/concurrent/Executor;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/core/os/j$a;

    .line 3
    invoke-direct {v0, p0}, Landroidx/core/os/j$a;-><init>(Landroid/os/Handler;)V

    .line 6
    return-object v0
.end method
