.class Landroidx/constraintlayout/core/e$b;
.super Landroidx/constraintlayout/core/b;
.source "LinearSystem.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/core/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "b"
.end annotation


# direct methods
.method constructor <init>(Landroidx/constraintlayout/core/c;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/constraintlayout/core/b;-><init>()V

    .line 4
    new-instance v0, Landroidx/constraintlayout/core/j;

    .line 6
    invoke-direct {v0, p0, p1}, Landroidx/constraintlayout/core/j;-><init>(Landroidx/constraintlayout/core/b;Landroidx/constraintlayout/core/c;)V

    .line 9
    iput-object v0, p0, Landroidx/constraintlayout/core/b;->e:Landroidx/constraintlayout/core/b$a;

    .line 11
    return-void
.end method
