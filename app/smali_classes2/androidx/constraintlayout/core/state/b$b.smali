.class Landroidx/constraintlayout/core/state/b$b;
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
    name = "b"
.end annotation


# instance fields
.field a:F

.field b:F

.field c:F

.field d:Z

.field e:Ljava/lang/String;

.field f:Ljava/lang/String;

.field g:F

.field h:F

.field i:F


# direct methods
.method constructor <init>(FFFLjava/lang/String;Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Landroidx/constraintlayout/core/state/b$b;->d:Z

    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Landroidx/constraintlayout/core/state/b$b;->g:F

    .line 10
    iput p1, p0, Landroidx/constraintlayout/core/state/b$b;->a:F

    .line 12
    iput p2, p0, Landroidx/constraintlayout/core/state/b$b;->b:F

    .line 14
    iput p3, p0, Landroidx/constraintlayout/core/state/b$b;->c:F

    .line 16
    const-string p3, ""

    .line 18
    if-nez p4, :cond_0

    .line 20
    move-object p4, p3

    .line 21
    :cond_0
    iput-object p4, p0, Landroidx/constraintlayout/core/state/b$b;->e:Ljava/lang/String;

    .line 23
    if-nez p5, :cond_1

    .line 25
    move-object p5, p3

    .line 26
    :cond_1
    iput-object p5, p0, Landroidx/constraintlayout/core/state/b$b;->f:Ljava/lang/String;

    .line 28
    iput p2, p0, Landroidx/constraintlayout/core/state/b$b;->i:F

    .line 30
    iput p1, p0, Landroidx/constraintlayout/core/state/b$b;->h:F

    .line 32
    return-void
.end method


# virtual methods
.method public a()Ljava/util/ArrayList;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    iget v1, p0, Landroidx/constraintlayout/core/state/b$b;->h:F

    .line 8
    float-to-int v1, v1

    .line 9
    iget v2, p0, Landroidx/constraintlayout/core/state/b$b;->i:F

    .line 11
    float-to-int v2, v2

    .line 12
    move v3, v1

    .line 13
    :goto_0
    if-gt v1, v2, :cond_0

    .line 15
    new-instance v4, Ljava/lang/StringBuilder;

    .line 17
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    iget-object v5, p0, Landroidx/constraintlayout/core/state/b$b;->e:Ljava/lang/String;

    .line 22
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    iget-object v5, p0, Landroidx/constraintlayout/core/state/b$b;->f:Ljava/lang/String;

    .line 30
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    iget v4, p0, Landroidx/constraintlayout/core/state/b$b;->c:F

    .line 42
    float-to-int v4, v4

    .line 43
    add-int/2addr v3, v4

    .line 44
    add-int/lit8 v1, v1, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    return-object v0
.end method

.method public value()F
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/b$b;->g:F

    .line 3
    iget v1, p0, Landroidx/constraintlayout/core/state/b$b;->i:F

    .line 5
    cmpl-float v1, v0, v1

    .line 7
    if-ltz v1, :cond_0

    .line 9
    const/4 v1, 0x1

    .line 10
    iput-boolean v1, p0, Landroidx/constraintlayout/core/state/b$b;->d:Z

    .line 12
    :cond_0
    iget-boolean v1, p0, Landroidx/constraintlayout/core/state/b$b;->d:Z

    .line 14
    if-nez v1, :cond_1

    .line 16
    iget v1, p0, Landroidx/constraintlayout/core/state/b$b;->c:F

    .line 18
    add-float/2addr v0, v1

    .line 19
    iput v0, p0, Landroidx/constraintlayout/core/state/b$b;->g:F

    .line 21
    :cond_1
    iget v0, p0, Landroidx/constraintlayout/core/state/b$b;->g:F

    .line 23
    return v0
.end method
