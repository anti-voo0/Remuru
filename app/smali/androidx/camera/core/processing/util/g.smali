.class public abstract Landroidx/camera/core/processing/util/g;
.super Ljava/lang/Object;
.source "GraphicDeviceInfo.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/camera/core/processing/util/g$a;
    }
.end annotation

.annotation build Lr5/c;
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a()Landroidx/camera/core/processing/util/g$a;
    .locals 2
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/core/processing/util/a$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "0.0"

    .line 8
    invoke-virtual {v0, v1}, Landroidx/camera/core/processing/util/a$b;->e(Ljava/lang/String;)Landroidx/camera/core/processing/util/g$a;

    .line 11
    invoke-virtual {v0, v1}, Landroidx/camera/core/processing/util/a$b;->c(Ljava/lang/String;)Landroidx/camera/core/processing/util/g$a;

    .line 14
    const-string v1, ""

    .line 16
    invoke-virtual {v0, v1}, Landroidx/camera/core/processing/util/a$b;->d(Ljava/lang/String;)Landroidx/camera/core/processing/util/g$a;

    .line 19
    invoke-virtual {v0, v1}, Landroidx/camera/core/processing/util/a$b;->b(Ljava/lang/String;)Landroidx/camera/core/processing/util/g$a;

    .line 22
    return-object v0
.end method


# virtual methods
.method public abstract b()Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end method

.method public abstract c()Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end method

.method public abstract d()Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end method

.method public abstract e()Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end method
