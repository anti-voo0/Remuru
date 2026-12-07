.class public Landroidx/constraintlayout/core/dsl/v$a;
.super Landroidx/constraintlayout/core/dsl/b$a;
.source "VChain.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/core/dsl/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field final synthetic f:Landroidx/constraintlayout/core/dsl/v;


# direct methods
.method constructor <init>(Landroidx/constraintlayout/core/dsl/v;Landroidx/constraintlayout/core/dsl/c$h;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/v$a;->f:Landroidx/constraintlayout/core/dsl/v;

    .line 3
    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 6
    move-result-object p2

    .line 7
    invoke-static {p2}, Landroidx/constraintlayout/core/dsl/c$f;->valueOf(Ljava/lang/String;)Landroidx/constraintlayout/core/dsl/c$f;

    .line 10
    move-result-object p2

    .line 11
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/core/dsl/b$a;-><init>(Landroidx/constraintlayout/core/dsl/b;Landroidx/constraintlayout/core/dsl/c$f;)V

    .line 14
    return-void
.end method
