.class Landroidx/constraintlayout/core/state/b$d;
.super Ljava/lang/Object;
.source "ConstraintSetParser.java"

# interfaces
.implements Landroidx/constraintlayout/core/state/b$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/core/state/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "d"
.end annotation


# instance fields
.field a:F

.field b:F

.field c:F

.field d:Z


# direct methods
.method constructor <init>(FF)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Landroidx/constraintlayout/core/state/b$d;->d:Z

    .line 7
    iput p1, p0, Landroidx/constraintlayout/core/state/b$d;->a:F

    .line 9
    iput p2, p0, Landroidx/constraintlayout/core/state/b$d;->b:F

    .line 11
    iput p1, p0, Landroidx/constraintlayout/core/state/b$d;->c:F

    .line 13
    return-void
.end method


# virtual methods
.method public value()F
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/constraintlayout/core/state/b$d;->d:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget v0, p0, Landroidx/constraintlayout/core/state/b$d;->c:F

    .line 7
    iget v1, p0, Landroidx/constraintlayout/core/state/b$d;->b:F

    .line 9
    add-float/2addr v0, v1

    .line 10
    iput v0, p0, Landroidx/constraintlayout/core/state/b$d;->c:F

    .line 12
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/core/state/b$d;->c:F

    .line 14
    return v0
.end method
