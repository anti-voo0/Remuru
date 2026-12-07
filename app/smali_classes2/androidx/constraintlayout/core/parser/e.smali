.class public Landroidx/constraintlayout/core/parser/e;
.super Ljava/lang/Object;
.source "CLElement.java"

# interfaces
.implements Ljava/lang/Cloneable;


# static fields
.field protected static f:I = 0x50

.field protected static g:I = 0x2


# instance fields
.field private final a:[C

.field protected b:J

.field protected c:J

.field protected d:Landroidx/constraintlayout/core/parser/c;

.field private e:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>([C)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-wide/16 v0, -0x1

    .line 6
    iput-wide v0, p0, Landroidx/constraintlayout/core/parser/e;->b:J

    .line 8
    const-wide v0, 0x7fffffffffffffffL

    .line 13
    iput-wide v0, p0, Landroidx/constraintlayout/core/parser/e;->c:J

    .line 15
    iput-object p1, p0, Landroidx/constraintlayout/core/parser/e;->a:[C

    .line 17
    return-void
.end method


# virtual methods
.method public B(Landroidx/constraintlayout/core/parser/c;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/parser/e;->d:Landroidx/constraintlayout/core/parser/c;

    .line 3
    return-void
.end method

.method public E(J)V
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/constraintlayout/core/parser/e;->c:J

    .line 3
    const-wide v2, 0x7fffffffffffffffL

    .line 8
    cmp-long v0, v0, v2

    .line 10
    if-eqz v0, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iput-wide p1, p0, Landroidx/constraintlayout/core/parser/e;->c:J

    .line 15
    sget-boolean p1, Landroidx/constraintlayout/core/parser/i;->d:Z

    .line 17
    if-eqz p1, :cond_1

    .line 19
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 21
    new-instance p2, Ljava/lang/StringBuilder;

    .line 23
    const-string v0, "closing "

    .line 25
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 28
    invoke-virtual {p0}, Landroidx/constraintlayout/core/parser/e;->hashCode()I

    .line 31
    move-result v0

    .line 32
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    const-string v0, " -> "

    .line 37
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    move-result-object p2

    .line 47
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 50
    :cond_1
    iget-object p1, p0, Landroidx/constraintlayout/core/parser/e;->d:Landroidx/constraintlayout/core/parser/c;

    .line 52
    if-eqz p1, :cond_2

    .line 54
    invoke-virtual {p1, p0}, Landroidx/constraintlayout/core/parser/c;->Q(Landroidx/constraintlayout/core/parser/e;)V

    .line 57
    :cond_2
    :goto_0
    return-void
.end method

.method public G(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/parser/e;->e:I

    .line 3
    return-void
.end method

.method public J(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/constraintlayout/core/parser/e;->b:J

    .line 3
    return-void
.end method

.method protected M(II)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    const-string p1, ""

    .line 3
    return-object p1
.end method

.method protected O()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, ""

    .line 3
    return-object v0
.end method

.method protected b(Ljava/lang/StringBuilder;I)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    if-ge v0, p2, :cond_0

    .line 4
    const/16 v1, 0x20

    .line 6
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 9
    add-int/lit8 v0, v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-void
.end method

.method public c()Landroidx/constraintlayout/core/parser/e;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/constraintlayout/core/parser/e;
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-object v0

    .line 8
    :catch_0
    new-instance v0, Ljava/lang/AssertionError;

    .line 10
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 13
    throw v0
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
    invoke-virtual {p0}, Landroidx/constraintlayout/core/parser/e;->c()Landroidx/constraintlayout/core/parser/e;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public e()Ljava/lang/String;
    .locals 7

    .prologue
    .line 1
    new-instance v0, Ljava/lang/String;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/core/parser/e;->a:[C

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>([C)V

    .line 8
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x1

    .line 13
    if-ge v1, v2, :cond_0

    .line 15
    const-string v0, ""

    .line 17
    return-object v0

    .line 18
    :cond_0
    iget-wide v3, p0, Landroidx/constraintlayout/core/parser/e;->c:J

    .line 20
    const-wide v5, 0x7fffffffffffffffL

    .line 25
    cmp-long v1, v3, v5

    .line 27
    if-eqz v1, :cond_2

    .line 29
    iget-wide v5, p0, Landroidx/constraintlayout/core/parser/e;->b:J

    .line 31
    cmp-long v1, v3, v5

    .line 33
    if-gez v1, :cond_1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    long-to-int v1, v5

    .line 37
    long-to-int v3, v3

    .line 38
    add-int/2addr v3, v2

    .line 39
    invoke-virtual {v0, v1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 42
    move-result-object v0

    .line 43
    return-object v0

    .line 44
    :cond_2
    :goto_0
    iget-wide v3, p0, Landroidx/constraintlayout/core/parser/e;->b:J

    .line 46
    long-to-int v1, v3

    .line 47
    long-to-int v3, v3

    .line 48
    add-int/2addr v3, v2

    .line 49
    invoke-virtual {v0, v1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 52
    move-result-object v0

    .line 53
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 6

    .prologue
    .line 1
    if-ne p0, p1, :cond_0

    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    instance-of v0, p1, Landroidx/constraintlayout/core/parser/e;

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_1

    .line 10
    return v1

    .line 11
    :cond_1
    check-cast p1, Landroidx/constraintlayout/core/parser/e;

    .line 13
    iget-wide v2, p0, Landroidx/constraintlayout/core/parser/e;->b:J

    .line 15
    iget-wide v4, p1, Landroidx/constraintlayout/core/parser/e;->b:J

    .line 17
    cmp-long v0, v2, v4

    .line 19
    if-eqz v0, :cond_2

    .line 21
    return v1

    .line 22
    :cond_2
    iget-wide v2, p0, Landroidx/constraintlayout/core/parser/e;->c:J

    .line 24
    iget-wide v4, p1, Landroidx/constraintlayout/core/parser/e;->c:J

    .line 26
    cmp-long v0, v2, v4

    .line 28
    if-eqz v0, :cond_3

    .line 30
    return v1

    .line 31
    :cond_3
    iget v0, p0, Landroidx/constraintlayout/core/parser/e;->e:I

    .line 33
    iget v2, p1, Landroidx/constraintlayout/core/parser/e;->e:I

    .line 35
    if-eq v0, v2, :cond_4

    .line 37
    return v1

    .line 38
    :cond_4
    iget-object v0, p0, Landroidx/constraintlayout/core/parser/e;->a:[C

    .line 40
    iget-object v2, p1, Landroidx/constraintlayout/core/parser/e;->a:[C

    .line 42
    invoke-static {v0, v2}, Ljava/util/Arrays;->equals([C[C)Z

    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_5

    .line 48
    return v1

    .line 49
    :cond_5
    iget-object v0, p0, Landroidx/constraintlayout/core/parser/e;->d:Landroidx/constraintlayout/core/parser/c;

    .line 51
    iget-object p1, p1, Landroidx/constraintlayout/core/parser/e;->d:Landroidx/constraintlayout/core/parser/c;

    .line 53
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    move-result p1

    .line 57
    return p1
.end method

.method public f()Landroidx/constraintlayout/core/parser/e;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/parser/e;->d:Landroidx/constraintlayout/core/parser/c;

    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/parser/e;->a:[C

    .line 3
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([C)I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    iget-wide v1, p0, Landroidx/constraintlayout/core/parser/e;->b:J

    .line 11
    const/16 v3, 0x20

    .line 13
    ushr-long v4, v1, v3

    .line 15
    xor-long/2addr v1, v4

    .line 16
    long-to-int v1, v1

    .line 17
    add-int/2addr v0, v1

    .line 18
    mul-int/lit8 v0, v0, 0x1f

    .line 20
    iget-wide v1, p0, Landroidx/constraintlayout/core/parser/e;->c:J

    .line 22
    ushr-long v3, v1, v3

    .line 24
    xor-long/2addr v1, v3

    .line 25
    long-to-int v1, v1

    .line 26
    add-int/2addr v0, v1

    .line 27
    mul-int/lit8 v0, v0, 0x1f

    .line 29
    iget-object v1, p0, Landroidx/constraintlayout/core/parser/e;->d:Landroidx/constraintlayout/core/parser/c;

    .line 31
    if-eqz v1, :cond_0

    .line 33
    invoke-virtual {v1}, Landroidx/constraintlayout/core/parser/c;->hashCode()I

    .line 36
    move-result v1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v1, 0x0

    .line 39
    :goto_0
    add-int/2addr v0, v1

    .line 40
    mul-int/lit8 v0, v0, 0x1f

    .line 42
    iget v1, p0, Landroidx/constraintlayout/core/parser/e;->e:I

    .line 44
    add-int/2addr v0, v1

    .line 45
    return v0
.end method

.method protected i()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    sget-boolean v0, Landroidx/constraintlayout/core/parser/i;->d:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    invoke-virtual {p0}, Landroidx/constraintlayout/core/parser/e;->q()Ljava/lang/String;

    .line 13
    move-result-object v1

    .line 14
    const-string v2, " -> "

    .line 16
    invoke-static {v0, v1, v2}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    move-result-object v0

    .line 20
    return-object v0

    .line 21
    :cond_0
    const-string v0, ""

    .line 23
    return-object v0
.end method

.method public j()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/constraintlayout/core/parser/e;->c:J

    .line 3
    return-wide v0
.end method

.method public l()F
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Landroidx/constraintlayout/core/parser/g;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Landroidx/constraintlayout/core/parser/g;

    .line 8
    invoke-virtual {v0}, Landroidx/constraintlayout/core/parser/g;->l()F

    .line 11
    move-result v0

    .line 12
    return v0

    .line 13
    :cond_0
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 15
    return v0
.end method

.method public m()I
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Landroidx/constraintlayout/core/parser/g;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Landroidx/constraintlayout/core/parser/g;

    .line 8
    invoke-virtual {v0}, Landroidx/constraintlayout/core/parser/g;->m()I

    .line 11
    move-result v0

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public n()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/parser/e;->e:I

    .line 3
    return v0
.end method

.method public o()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/constraintlayout/core/parser/e;->b:J

    .line 3
    return-wide v0
.end method

.method protected q()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Class;->toString()Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    const/16 v1, 0x2e

    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/String;->lastIndexOf(I)I

    .line 14
    move-result v1

    .line 15
    add-int/lit8 v1, v1, 0x1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method public s()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/parser/e;->a:[C

    .line 3
    if-eqz v0, :cond_0

    .line 5
    array-length v0, v0

    .line 6
    const/4 v1, 0x1

    .line 7
    if-lt v0, v1, :cond_0

    .line 9
    return v1

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public t()Z
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/constraintlayout/core/parser/e;->c:J

    .line 3
    const-wide v2, 0x7fffffffffffffffL

    .line 8
    cmp-long v0, v0, v2

    .line 10
    if-eqz v0, :cond_0

    .line 12
    const/4 v0, 0x1

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/constraintlayout/core/parser/e;->b:J

    .line 3
    iget-wide v2, p0, Landroidx/constraintlayout/core/parser/e;->c:J

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-gtz v0, :cond_1

    .line 9
    const-wide v0, 0x7fffffffffffffffL

    .line 14
    cmp-long v0, v2, v0

    .line 16
    if-nez v0, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance v0, Ljava/lang/String;

    .line 21
    iget-object v1, p0, Landroidx/constraintlayout/core/parser/e;->a:[C

    .line 23
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>([C)V

    .line 26
    iget-wide v1, p0, Landroidx/constraintlayout/core/parser/e;->b:J

    .line 28
    long-to-int v1, v1

    .line 29
    iget-wide v2, p0, Landroidx/constraintlayout/core/parser/e;->c:J

    .line 31
    long-to-int v2, v2

    .line 32
    add-int/lit8 v2, v2, 0x1

    .line 34
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 37
    move-result-object v0

    .line 38
    new-instance v1, Ljava/lang/StringBuilder;

    .line 40
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    invoke-virtual {p0}, Landroidx/constraintlayout/core/parser/e;->q()Ljava/lang/String;

    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    const-string v2, " ("

    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    iget-wide v2, p0, Landroidx/constraintlayout/core/parser/e;->b:J

    .line 57
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 60
    const-string v2, " : "

    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    iget-wide v2, p0, Landroidx/constraintlayout/core/parser/e;->c:J

    .line 67
    const-string v4, ") <<"

    .line 69
    invoke-static {v1, v2, v3, v4, v0}, Landroidx/constraintlayout/core/parser/d;->a(Ljava/lang/StringBuilder;JLjava/lang/String;Ljava/lang/String;)V

    .line 72
    const-string v0, ">>"

    .line 74
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    move-result-object v0

    .line 81
    return-object v0

    .line 82
    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 84
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    move-result-object v1

    .line 91
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 94
    const-string v1, " (INVALID, "

    .line 96
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    iget-wide v1, p0, Landroidx/constraintlayout/core/parser/e;->b:J

    .line 101
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 104
    const-string v1, "-"

    .line 106
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    iget-wide v1, p0, Landroidx/constraintlayout/core/parser/e;->c:J

    .line 111
    const-string v3, ")"

    .line 113
    invoke-static {v0, v1, v2, v3}, Landroid/support/v4/media/session/b;->a(Ljava/lang/StringBuilder;JLjava/lang/String;)Ljava/lang/String;

    .line 116
    move-result-object v0

    .line 117
    return-object v0
.end method

.method public w()Z
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/constraintlayout/core/parser/e;->b:J

    .line 3
    const-wide/16 v2, -0x1

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-lez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public x()Z
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/constraintlayout/core/parser/e;->b:J

    .line 3
    const-wide/16 v2, -0x1

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method
