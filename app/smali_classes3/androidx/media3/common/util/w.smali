.class public final Landroidx/media3/common/util/w;
.super Ljava/lang/Object;
.source "GlRect.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:I


# direct methods
.method public constructor <init>(II)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0, v0, p1, p2}, Landroidx/media3/common/util/w;-><init>(IIII)V

    return-void
.end method

.method public constructor <init>(IIII)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-gt p1, p3, :cond_0

    if-gt p2, p4, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 3
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 4
    iput p1, p0, Landroidx/media3/common/util/w;->a:I

    .line 5
    iput p2, p0, Landroidx/media3/common/util/w;->b:I

    .line 6
    iput p3, p0, Landroidx/media3/common/util/w;->c:I

    .line 7
    iput p4, p0, Landroidx/media3/common/util/w;->d:I

    return-void
.end method
