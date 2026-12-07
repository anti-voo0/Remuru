.class public Landroidx/constraintlayout/core/dsl/c$a;
.super Ljava/lang/Object;
.source "Constraint.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/core/dsl/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field final a:Landroidx/constraintlayout/core/dsl/c$f;

.field b:Landroidx/constraintlayout/core/dsl/c$a;

.field c:I

.field d:I

.field final synthetic e:Landroidx/constraintlayout/core/dsl/c;


# direct methods
.method constructor <init>(Landroidx/constraintlayout/core/dsl/c;Landroidx/constraintlayout/core/dsl/c$f;)V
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
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/c$a;->e:Landroidx/constraintlayout/core/dsl/c;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/c$a;->b:Landroidx/constraintlayout/core/dsl/c$a;

    .line 9
    const/high16 p1, -0x80000000

    .line 11
    iput p1, p0, Landroidx/constraintlayout/core/dsl/c$a;->d:I

    .line 13
    iput-object p2, p0, Landroidx/constraintlayout/core/dsl/c$a;->a:Landroidx/constraintlayout/core/dsl/c$f;

    .line 15
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/StringBuilder;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c$a;->b:Landroidx/constraintlayout/core/dsl/c$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c$a;->a:Landroidx/constraintlayout/core/dsl/c$f;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    const-string v0, ":"

    .line 20
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    const-string v0, ",\n"

    .line 28
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    :cond_0
    return-void
.end method

.method public b()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c$a;->e:Landroidx/constraintlayout/core/dsl/c;

    .line 3
    invoke-static {v0}, Landroidx/constraintlayout/core/dsl/c;->a(Landroidx/constraintlayout/core/dsl/c;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method c()Landroidx/constraintlayout/core/dsl/c;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c$a;->e:Landroidx/constraintlayout/core/dsl/c;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "["

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/c$a;->b:Landroidx/constraintlayout/core/dsl/c$a;

    .line 10
    if-eqz v1, :cond_0

    .line 12
    const-string v1, "\'"

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    iget-object v2, p0, Landroidx/constraintlayout/core/dsl/c$a;->b:Landroidx/constraintlayout/core/dsl/c$a;

    .line 19
    invoke-virtual {v2}, Landroidx/constraintlayout/core/dsl/c$a;->b()Ljava/lang/String;

    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    const-string v2, "\',\'"

    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    iget-object v2, p0, Landroidx/constraintlayout/core/dsl/c$a;->b:Landroidx/constraintlayout/core/dsl/c$a;

    .line 33
    iget-object v2, v2, Landroidx/constraintlayout/core/dsl/c$a;->a:Landroidx/constraintlayout/core/dsl/c$f;

    .line 35
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    :cond_0
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c$a;->c:I

    .line 51
    const-string v2, ","

    .line 53
    if-eqz v1, :cond_1

    .line 55
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c$a;->c:I

    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 63
    :cond_1
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c$a;->d:I

    .line 65
    const/high16 v3, -0x80000000

    .line 67
    if-eq v1, v3, :cond_3

    .line 69
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c$a;->c:I

    .line 71
    if-nez v1, :cond_2

    .line 73
    const-string v1, ",0,"

    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c$a;->d:I

    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 83
    goto :goto_0

    .line 84
    :cond_2
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c$a;->d:I

    .line 89
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 92
    :cond_3
    :goto_0
    const-string v1, "]"

    .line 94
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    move-result-object v0

    .line 101
    return-object v0
.end method
