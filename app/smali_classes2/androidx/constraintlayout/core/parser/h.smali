.class public Landroidx/constraintlayout/core/parser/h;
.super Landroidx/constraintlayout/core/parser/c;
.source "CLObject.java"

# interfaces
.implements Ljava/lang/Iterable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/parser/h$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/constraintlayout/core/parser/c;",
        "Ljava/lang/Iterable<",
        "Landroidx/constraintlayout/core/parser/f;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>([C)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/core/parser/c;-><init>([C)V

    .line 4
    return-void
.end method

.method public static B0([C)Landroidx/constraintlayout/core/parser/h;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/parser/h;

    .line 3
    invoke-direct {v0, p0}, Landroidx/constraintlayout/core/parser/c;-><init>([C)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public C0()Landroidx/constraintlayout/core/parser/h;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/constraintlayout/core/parser/c;->T()Landroidx/constraintlayout/core/parser/c;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/constraintlayout/core/parser/h;

    .line 7
    return-object v0
.end method

.method public D0()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, v0}, Landroidx/constraintlayout/core/parser/h;->M(II)Ljava/lang/String;

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public M(II)Ljava/lang/String;
    .locals 10

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-virtual {p0}, Landroidx/constraintlayout/core/parser/e;->i()Ljava/lang/String;

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    const-string v1, "{\n"

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    iget-object v1, p0, Landroidx/constraintlayout/core/parser/c;->h:Ljava/util/ArrayList;

    .line 17
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x1

    .line 22
    const/4 v4, 0x0

    .line 23
    move v5, v3

    .line 24
    move v6, v4

    .line 25
    :goto_0
    if-ge v6, v2, :cond_1

    .line 27
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    move-result-object v7

    .line 31
    add-int/lit8 v6, v6, 0x1

    .line 33
    check-cast v7, Landroidx/constraintlayout/core/parser/e;

    .line 35
    if-nez v5, :cond_0

    .line 37
    const-string v8, ",\n"

    .line 39
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    move v5, v4

    .line 44
    :goto_1
    sget v8, Landroidx/constraintlayout/core/parser/e;->g:I

    .line 46
    add-int/2addr v8, p1

    .line 47
    add-int/lit8 v9, p2, -0x1

    .line 49
    invoke-virtual {v7, v8, v9}, Landroidx/constraintlayout/core/parser/e;->M(II)Ljava/lang/String;

    .line 52
    move-result-object v7

    .line 53
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    const-string p2, "\n"

    .line 59
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    invoke-virtual {p0, v0, p1}, Landroidx/constraintlayout/core/parser/e;->b(Ljava/lang/StringBuilder;I)V

    .line 65
    const-string p1, "}"

    .line 67
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    move-result-object p1

    .line 74
    return-object p1
.end method

.method public O()Ljava/lang/String;
    .locals 8

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    invoke-virtual {p0}, Landroidx/constraintlayout/core/parser/e;->i()Ljava/lang/String;

    .line 11
    move-result-object v2

    .line 12
    const-string v3, "{ "

    .line 14
    invoke-static {v1, v2, v3}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    iget-object v1, p0, Landroidx/constraintlayout/core/parser/c;->h:Ljava/util/ArrayList;

    .line 23
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 26
    move-result v2

    .line 27
    const/4 v3, 0x1

    .line 28
    const/4 v4, 0x0

    .line 29
    move v5, v4

    .line 30
    :goto_0
    if-ge v5, v2, :cond_1

    .line 32
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 35
    move-result-object v6

    .line 36
    add-int/lit8 v5, v5, 0x1

    .line 38
    check-cast v6, Landroidx/constraintlayout/core/parser/e;

    .line 40
    if-nez v3, :cond_0

    .line 42
    const-string v7, ", "

    .line 44
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    move v3, v4

    .line 49
    :goto_1
    invoke-virtual {v6}, Landroidx/constraintlayout/core/parser/e;->O()Ljava/lang/String;

    .line 52
    move-result-object v6

    .line 53
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    const-string v1, " }"

    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    move-result-object v0

    .line 66
    return-object v0
.end method

.method public bridge synthetic T()Landroidx/constraintlayout/core/parser/c;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/core/parser/h;->C0()Landroidx/constraintlayout/core/parser/h;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic c()Landroidx/constraintlayout/core/parser/e;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/core/parser/h;->C0()Landroidx/constraintlayout/core/parser/h;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/core/parser/h;->C0()Landroidx/constraintlayout/core/parser/h;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Landroidx/constraintlayout/core/parser/f;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/parser/h$a;

    .line 3
    invoke-direct {v0, p0}, Landroidx/constraintlayout/core/parser/h$a;-><init>(Landroidx/constraintlayout/core/parser/h;)V

    .line 6
    return-object v0
.end method
