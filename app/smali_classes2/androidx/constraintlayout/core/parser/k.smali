.class public Landroidx/constraintlayout/core/parser/k;
.super Landroidx/constraintlayout/core/parser/e;
.source "CLToken.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/parser/k$a;
    }
.end annotation


# instance fields
.field h:I

.field i:Landroidx/constraintlayout/core/parser/k$a;

.field j:[C

.field k:[C

.field l:[C


# direct methods
.method public constructor <init>([C)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/core/parser/e;-><init>([C)V

    .line 4
    const/4 p1, 0x0

    .line 5
    iput p1, p0, Landroidx/constraintlayout/core/parser/k;->h:I

    .line 7
    sget-object p1, Landroidx/constraintlayout/core/parser/k$a;->UNKNOWN:Landroidx/constraintlayout/core/parser/k$a;

    .line 9
    iput-object p1, p0, Landroidx/constraintlayout/core/parser/k;->i:Landroidx/constraintlayout/core/parser/k$a;

    .line 11
    const-string p1, "true"

    .line 13
    invoke-virtual {p1}, Ljava/lang/String;->toCharArray()[C

    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Landroidx/constraintlayout/core/parser/k;->j:[C

    .line 19
    const-string p1, "false"

    .line 21
    invoke-virtual {p1}, Ljava/lang/String;->toCharArray()[C

    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Landroidx/constraintlayout/core/parser/k;->k:[C

    .line 27
    const-string p1, "null"

    .line 29
    invoke-virtual {p1}, Ljava/lang/String;->toCharArray()[C

    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Landroidx/constraintlayout/core/parser/k;->l:[C

    .line 35
    return-void
.end method

.method public static Q([C)Landroidx/constraintlayout/core/parser/e;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/parser/k;

    .line 3
    invoke-direct {v0, p0}, Landroidx/constraintlayout/core/parser/k;-><init>([C)V

    .line 6
    return-object v0
.end method


# virtual methods
.method protected M(II)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    new-instance p2, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    invoke-virtual {p0, p2, p1}, Landroidx/constraintlayout/core/parser/e;->b(Ljava/lang/StringBuilder;I)V

    .line 9
    invoke-virtual {p0}, Landroidx/constraintlayout/core/parser/e;->e()Ljava/lang/String;

    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method protected O()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    sget-boolean v0, Landroidx/constraintlayout/core/parser/i;->d:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    const-string v1, "<"

    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    invoke-virtual {p0}, Landroidx/constraintlayout/core/parser/e;->e()Ljava/lang/String;

    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    const-string v1, ">"

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    move-result-object v0

    .line 28
    return-object v0

    .line 29
    :cond_0
    invoke-virtual {p0}, Landroidx/constraintlayout/core/parser/e;->e()Ljava/lang/String;

    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method

.method public S()Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/constraintlayout/core/parser/CLParsingException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/parser/k;->i:Landroidx/constraintlayout/core/parser/k$a;

    .line 3
    sget-object v1, Landroidx/constraintlayout/core/parser/k$a;->TRUE:Landroidx/constraintlayout/core/parser/k$a;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    sget-object v1, Landroidx/constraintlayout/core/parser/k$a;->FALSE:Landroidx/constraintlayout/core/parser/k$a;

    .line 11
    if-ne v0, v1, :cond_1

    .line 13
    const/4 v0, 0x0

    .line 14
    return v0

    .line 15
    :cond_1
    new-instance v0, Landroidx/constraintlayout/core/parser/CLParsingException;

    .line 17
    new-instance v1, Ljava/lang/StringBuilder;

    .line 19
    const-string v2, "this token is not a boolean: <"

    .line 21
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    invoke-virtual {p0}, Landroidx/constraintlayout/core/parser/e;->e()Ljava/lang/String;

    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    const-string v2, ">"

    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    move-result-object v1

    .line 40
    invoke-direct {v0, v1, p0}, Landroidx/constraintlayout/core/parser/CLParsingException;-><init>(Ljava/lang/String;Landroidx/constraintlayout/core/parser/e;)V

    .line 43
    throw v0
.end method

.method public T()Landroidx/constraintlayout/core/parser/k$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/parser/k;->i:Landroidx/constraintlayout/core/parser/k$a;

    .line 3
    return-object v0
.end method

.method public U()Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/constraintlayout/core/parser/CLParsingException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/parser/k;->i:Landroidx/constraintlayout/core/parser/k$a;

    .line 3
    sget-object v1, Landroidx/constraintlayout/core/parser/k$a;->NULL:Landroidx/constraintlayout/core/parser/k$a;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    new-instance v0, Landroidx/constraintlayout/core/parser/CLParsingException;

    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    const-string v2, "this token is not a null: <"

    .line 15
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    invoke-virtual {p0}, Landroidx/constraintlayout/core/parser/e;->e()Ljava/lang/String;

    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    const-string v2, ">"

    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    move-result-object v1

    .line 34
    invoke-direct {v0, v1, p0}, Landroidx/constraintlayout/core/parser/CLParsingException;-><init>(Ljava/lang/String;Landroidx/constraintlayout/core/parser/e;)V

    .line 37
    throw v0
.end method

.method public X(CJ)Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/parser/k;->i:Landroidx/constraintlayout/core/parser/k$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v0, :cond_6

    .line 11
    if-eq v0, v1, :cond_4

    .line 13
    const/4 v3, 0x2

    .line 14
    if-eq v0, v3, :cond_2

    .line 16
    const/4 v3, 0x3

    .line 17
    if-eq v0, v3, :cond_0

    .line 19
    goto/16 :goto_1

    .line 21
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/core/parser/k;->l:[C

    .line 23
    iget v3, p0, Landroidx/constraintlayout/core/parser/k;->h:I

    .line 25
    aget-char v4, v0, v3

    .line 27
    if-ne v4, p1, :cond_1

    .line 29
    move v2, v1

    .line 30
    :cond_1
    if-eqz v2, :cond_9

    .line 32
    add-int/2addr v3, v1

    .line 33
    array-length p1, v0

    .line 34
    if-ne v3, p1, :cond_9

    .line 36
    invoke-virtual {p0, p2, p3}, Landroidx/constraintlayout/core/parser/e;->E(J)V

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    iget-object v0, p0, Landroidx/constraintlayout/core/parser/k;->k:[C

    .line 42
    iget v3, p0, Landroidx/constraintlayout/core/parser/k;->h:I

    .line 44
    aget-char v4, v0, v3

    .line 46
    if-ne v4, p1, :cond_3

    .line 48
    move v2, v1

    .line 49
    :cond_3
    if-eqz v2, :cond_9

    .line 51
    add-int/2addr v3, v1

    .line 52
    array-length p1, v0

    .line 53
    if-ne v3, p1, :cond_9

    .line 55
    invoke-virtual {p0, p2, p3}, Landroidx/constraintlayout/core/parser/e;->E(J)V

    .line 58
    goto :goto_1

    .line 59
    :cond_4
    iget-object v0, p0, Landroidx/constraintlayout/core/parser/k;->j:[C

    .line 61
    iget v3, p0, Landroidx/constraintlayout/core/parser/k;->h:I

    .line 63
    aget-char v4, v0, v3

    .line 65
    if-ne v4, p1, :cond_5

    .line 67
    move v2, v1

    .line 68
    :cond_5
    if-eqz v2, :cond_9

    .line 70
    add-int/2addr v3, v1

    .line 71
    array-length p1, v0

    .line 72
    if-ne v3, p1, :cond_9

    .line 74
    invoke-virtual {p0, p2, p3}, Landroidx/constraintlayout/core/parser/e;->E(J)V

    .line 77
    goto :goto_1

    .line 78
    :cond_6
    iget-object p2, p0, Landroidx/constraintlayout/core/parser/k;->j:[C

    .line 80
    iget p3, p0, Landroidx/constraintlayout/core/parser/k;->h:I

    .line 82
    aget-char p2, p2, p3

    .line 84
    if-ne p2, p1, :cond_7

    .line 86
    sget-object p1, Landroidx/constraintlayout/core/parser/k$a;->TRUE:Landroidx/constraintlayout/core/parser/k$a;

    .line 88
    iput-object p1, p0, Landroidx/constraintlayout/core/parser/k;->i:Landroidx/constraintlayout/core/parser/k$a;

    .line 90
    :goto_0
    move v2, v1

    .line 91
    goto :goto_1

    .line 92
    :cond_7
    iget-object p2, p0, Landroidx/constraintlayout/core/parser/k;->k:[C

    .line 94
    aget-char p2, p2, p3

    .line 96
    if-ne p2, p1, :cond_8

    .line 98
    sget-object p1, Landroidx/constraintlayout/core/parser/k$a;->FALSE:Landroidx/constraintlayout/core/parser/k$a;

    .line 100
    iput-object p1, p0, Landroidx/constraintlayout/core/parser/k;->i:Landroidx/constraintlayout/core/parser/k$a;

    .line 102
    goto :goto_0

    .line 103
    :cond_8
    iget-object p2, p0, Landroidx/constraintlayout/core/parser/k;->l:[C

    .line 105
    aget-char p2, p2, p3

    .line 107
    if-ne p2, p1, :cond_9

    .line 109
    sget-object p1, Landroidx/constraintlayout/core/parser/k$a;->NULL:Landroidx/constraintlayout/core/parser/k$a;

    .line 111
    iput-object p1, p0, Landroidx/constraintlayout/core/parser/k;->i:Landroidx/constraintlayout/core/parser/k$a;

    .line 113
    goto :goto_0

    .line 114
    :cond_9
    :goto_1
    iget p1, p0, Landroidx/constraintlayout/core/parser/k;->h:I

    .line 116
    add-int/2addr p1, v1

    .line 117
    iput p1, p0, Landroidx/constraintlayout/core/parser/k;->h:I

    .line 119
    return v2
.end method
