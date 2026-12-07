.class public abstract Landroidx/camera/core/h2;
.super Ljava/lang/Object;
.source "ImmutableImageInfo.java"

# interfaces
.implements Landroidx/camera/core/y1;


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation build Lr5/c;
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static f(Landroidx/camera/core/impl/j3;JILandroid/graphics/Matrix;)Landroidx/camera/core/y1;
    .locals 6
    .param p0    # Landroidx/camera/core/impl/j3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Landroid/graphics/Matrix;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/core/i;

    .line 3
    move-object v1, p0

    .line 4
    move-wide v2, p1

    .line 5
    move v4, p3

    .line 6
    move-object v5, p4

    .line 7
    invoke-direct/range {v0 .. v5}, Landroidx/camera/core/i;-><init>(Landroidx/camera/core/impl/j3;JILandroid/graphics/Matrix;)V

    .line 10
    return-object v0
.end method


# virtual methods
.method public abstract a()Landroidx/camera/core/impl/j3;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end method

.method public b(Landroidx/camera/core/impl/utils/l$b;)V
    .locals 1
    .param p1    # Landroidx/camera/core/impl/utils/l$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/camera/core/h2;->c()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1, v0}, Landroidx/camera/core/impl/utils/l$b;->n(I)Landroidx/camera/core/impl/utils/l$b;

    .line 8
    return-void
.end method

.method public abstract c()I
.end method

.method public abstract d()J
.end method

.method public abstract e()Landroid/graphics/Matrix;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end method
