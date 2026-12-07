.class final Lnet/time4j/format/expert/j;
.super Ljava/lang/Object;
.source "FormatStep.java"


# instance fields
.field private final a:Lnet/time4j/format/expert/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/format/expert/i<",
            "*>;"
        }
    .end annotation
.end field

.field private final b:I

.field private final c:I

.field private final d:Lnet/time4j/format/expert/b;

.field private final e:Lnet/time4j/engine/d;

.field private final f:I

.field private final g:I

.field private final h:I

.field private final i:Z

.field private final j:I


# direct methods
.method constructor <init>(Lnet/time4j/format/expert/i;IILnet/time4j/format/expert/b;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/i<",
            "*>;II",
            "Lnet/time4j/format/expert/b;",
            ")V"
        }
    .end annotation

    .prologue
    const/4 v9, 0x0

    const/4 v10, -0x1

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v3, p3

    move-object v4, p4

    .line 1
    invoke-direct/range {v0 .. v10}, Lnet/time4j/format/expert/j;-><init>(Lnet/time4j/format/expert/i;IILnet/time4j/format/expert/b;Lnet/time4j/engine/d;IIIZI)V

    return-void
.end method

.method private constructor <init>(Lnet/time4j/format/expert/i;IILnet/time4j/format/expert/b;Lnet/time4j/engine/d;IIIZI)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/i<",
            "*>;II",
            "Lnet/time4j/format/expert/b;",
            "Lnet/time4j/engine/d;",
            "IIIZI)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_5

    if-ltz p2, :cond_4

    if-ltz p3, :cond_3

    if-ltz p6, :cond_2

    .line 3
    const-string v0, "Invalid pad-width: "

    if-ltz p7, :cond_1

    if-ltz p8, :cond_0

    .line 4
    iput-object p1, p0, Lnet/time4j/format/expert/j;->a:Lnet/time4j/format/expert/i;

    .line 5
    iput p2, p0, Lnet/time4j/format/expert/j;->b:I

    .line 6
    iput p3, p0, Lnet/time4j/format/expert/j;->c:I

    .line 7
    iput-object p4, p0, Lnet/time4j/format/expert/j;->d:Lnet/time4j/format/expert/b;

    .line 8
    iput-object p5, p0, Lnet/time4j/format/expert/j;->e:Lnet/time4j/engine/d;

    .line 9
    iput p6, p0, Lnet/time4j/format/expert/j;->f:I

    .line 10
    iput p7, p0, Lnet/time4j/format/expert/j;->g:I

    .line 11
    iput p8, p0, Lnet/time4j/format/expert/j;->h:I

    .line 12
    iput-boolean p9, p0, Lnet/time4j/format/expert/j;->i:Z

    .line 13
    iput p10, p0, Lnet/time4j/format/expert/j;->j:I

    return-void

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 15
    invoke-static {v0, p8}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 16
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 17
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 18
    invoke-static {v0, p7}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 19
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 20
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Reserved chars must not be negative: "

    .line 21
    invoke-static {p2, p6}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 22
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 23
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Invalid section: "

    .line 24
    invoke-static {p2, p3}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 25
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 26
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p3, "Invalid level: "

    .line 27
    invoke-static {p3, p2}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 28
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 29
    :cond_5
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "Missing format processor."

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private a(Ljava/lang/CharSequence;Lnet/time4j/format/expert/w;Lnet/time4j/engine/d;Lnet/time4j/format/expert/x;Z)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "Lnet/time4j/format/expert/w;",
            "Lnet/time4j/engine/d;",
            "Lnet/time4j/format/expert/x<",
            "*>;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Lnet/time4j/format/expert/w;->f()I

    .line 4
    move-result v1

    .line 5
    :try_start_0
    iget-object v2, p0, Lnet/time4j/format/expert/j;->a:Lnet/time4j/format/expert/i;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1

    .line 7
    move-object v3, p1

    .line 8
    move-object v4, p2

    .line 9
    move-object v5, p3

    .line 10
    move-object v6, p4

    .line 11
    move v7, p5

    .line 12
    :try_start_1
    invoke-interface/range {v2 .. v7}, Lnet/time4j/format/expert/i;->d(Ljava/lang/CharSequence;Lnet/time4j/format/expert/w;Lnet/time4j/engine/d;Lnet/time4j/format/expert/x;Z)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    .line 15
    return-void

    .line 16
    :catch_0
    move-exception v0

    .line 17
    :goto_0
    move-object p1, v0

    .line 18
    goto :goto_1

    .line 19
    :catch_1
    move-exception v0

    .line 20
    move-object v4, p2

    .line 21
    goto :goto_0

    .line 22
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {v4, v1, p1}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 29
    return-void
.end method

.method private c(Lnet/time4j/engine/d;)C
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/a;->p:Lnet/time4j/engine/c;

    .line 3
    const/16 v1, 0x20

    .line 5
    invoke-static {v1}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 8
    move-result-object v1

    .line 9
    invoke-interface {p1, v0, v1}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Ljava/lang/Character;

    .line 15
    invoke-virtual {p1}, Ljava/lang/Character;->charValue()C

    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method private e(Lnet/time4j/engine/d;)Lnet/time4j/engine/d;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/format/expert/j;->d:Lnet/time4j/format/expert/b;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-object p1

    .line 6
    :cond_0
    new-instance v1, Lnet/time4j/format/expert/r;

    .line 8
    invoke-direct {v1, v0, p1}, Lnet/time4j/format/expert/r;-><init>(Lnet/time4j/engine/d;Lnet/time4j/engine/d;)V

    .line 11
    return-object v1
.end method

.method private static h(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    if-nez p0, :cond_1

    .line 3
    if-nez p1, :cond_0

    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_1
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method private k(Lnet/time4j/engine/p;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/format/expert/j;->d:Lnet/time4j/format/expert/b;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {v0}, Lnet/time4j/format/expert/b;->f()Lnet/time4j/engine/o;

    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_2

    .line 12
    invoke-interface {v0, p1}, Lnet/time4j/engine/o;->test(Ljava/lang/Object;)Z

    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 p1, 0x0

    .line 20
    return p1

    .line 21
    :cond_2
    :goto_0
    const/4 p1, 0x1

    .line 22
    return p1
.end method

.method private l(Lnet/time4j/engine/d;)Z
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/a;->f:Lnet/time4j/engine/c;

    .line 3
    sget-object v1, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    .line 5
    invoke-interface {p1, v0, v1}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lnet/time4j/format/g;

    .line 11
    invoke-virtual {p1}, Lnet/time4j/format/g;->c()Z

    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method private o()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "Pad width exceeded: "

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Lnet/time4j/format/expert/j;->a:Lnet/time4j/format/expert/i;

    .line 10
    invoke-interface {v1}, Lnet/time4j/format/expert/i;->a()Lnet/time4j/engine/q;

    .line 13
    move-result-object v1

    .line 14
    invoke-static {v1, v0}, Lnet/time4j/g0;->a(Lnet/time4j/engine/q;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method private p()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "Pad width mismatched: "

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Lnet/time4j/format/expert/j;->a:Lnet/time4j/format/expert/i;

    .line 10
    invoke-interface {v1}, Lnet/time4j/format/expert/i;->a()Lnet/time4j/engine/q;

    .line 13
    move-result-object v1

    .line 14
    invoke-static {v1, v0}, Lnet/time4j/g0;->a(Lnet/time4j/engine/q;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method private static w(Lnet/time4j/format/expert/i;Lnet/time4j/engine/q;)Lnet/time4j/format/expert/i;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Lnet/time4j/format/expert/i<",
            "TV;>;",
            "Lnet/time4j/engine/q<",
            "*>;)",
            "Lnet/time4j/format/expert/i<",
            "TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Lnet/time4j/format/expert/i;->a()Lnet/time4j/engine/q;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-interface {p0}, Lnet/time4j/format/expert/i;->a()Lnet/time4j/engine/q;

    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Lnet/time4j/engine/q;->getType()Ljava/lang/Class;

    .line 15
    move-result-object v0

    .line 16
    invoke-interface {p1}, Lnet/time4j/engine/q;->getType()Ljava/lang/Class;

    .line 19
    move-result-object v1

    .line 20
    if-eq v0, v1, :cond_2

    .line 22
    instance-of v0, p1, Lec/a;

    .line 24
    if-eqz v0, :cond_1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 29
    new-instance v0, Ljava/lang/StringBuilder;

    .line 31
    const-string v1, "Cannot change element value type: "

    .line 33
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 36
    invoke-static {p1, v0}, Lnet/time4j/g0;->a(Lnet/time4j/engine/q;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 39
    move-result-object p1

    .line 40
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 43
    throw p0

    .line 44
    :cond_2
    :goto_0
    invoke-interface {p0, p1}, Lnet/time4j/format/expert/i;->b(Lnet/time4j/engine/q;)Lnet/time4j/format/expert/i;

    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method


# virtual methods
.method b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/format/expert/j;->b:I

    .line 3
    return v0
.end method

.method d()Lnet/time4j/format/expert/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/format/expert/i<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/format/expert/j;->a:Lnet/time4j/format/expert/i;

    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lnet/time4j/format/expert/j;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 10
    check-cast p1, Lnet/time4j/format/expert/j;

    .line 12
    iget-object v1, p0, Lnet/time4j/format/expert/j;->a:Lnet/time4j/format/expert/i;

    .line 14
    iget-object v3, p1, Lnet/time4j/format/expert/j;->a:Lnet/time4j/format/expert/i;

    .line 16
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 22
    iget v1, p0, Lnet/time4j/format/expert/j;->b:I

    .line 24
    iget v3, p1, Lnet/time4j/format/expert/j;->b:I

    .line 26
    if-ne v1, v3, :cond_1

    .line 28
    iget v1, p0, Lnet/time4j/format/expert/j;->c:I

    .line 30
    iget v3, p1, Lnet/time4j/format/expert/j;->c:I

    .line 32
    if-ne v1, v3, :cond_1

    .line 34
    iget-object v1, p0, Lnet/time4j/format/expert/j;->d:Lnet/time4j/format/expert/b;

    .line 36
    iget-object v3, p1, Lnet/time4j/format/expert/j;->d:Lnet/time4j/format/expert/b;

    .line 38
    invoke-static {v1, v3}, Lnet/time4j/format/expert/j;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_1

    .line 44
    iget-object v1, p0, Lnet/time4j/format/expert/j;->e:Lnet/time4j/engine/d;

    .line 46
    iget-object v3, p1, Lnet/time4j/format/expert/j;->e:Lnet/time4j/engine/d;

    .line 48
    invoke-static {v1, v3}, Lnet/time4j/format/expert/j;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_1

    .line 54
    iget v1, p0, Lnet/time4j/format/expert/j;->f:I

    .line 56
    iget v3, p1, Lnet/time4j/format/expert/j;->f:I

    .line 58
    if-ne v1, v3, :cond_1

    .line 60
    iget v1, p0, Lnet/time4j/format/expert/j;->g:I

    .line 62
    iget v3, p1, Lnet/time4j/format/expert/j;->g:I

    .line 64
    if-ne v1, v3, :cond_1

    .line 66
    iget v1, p0, Lnet/time4j/format/expert/j;->h:I

    .line 68
    iget v3, p1, Lnet/time4j/format/expert/j;->h:I

    .line 70
    if-ne v1, v3, :cond_1

    .line 72
    iget-boolean v1, p0, Lnet/time4j/format/expert/j;->i:Z

    .line 74
    iget-boolean v3, p1, Lnet/time4j/format/expert/j;->i:Z

    .line 76
    if-ne v1, v3, :cond_1

    .line 78
    iget v1, p0, Lnet/time4j/format/expert/j;->j:I

    .line 80
    iget p1, p1, Lnet/time4j/format/expert/j;->j:I

    .line 82
    if-ne v1, p1, :cond_1

    .line 84
    return v0

    .line 85
    :cond_1
    return v2
.end method

.method f()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/format/expert/j;->c:I

    .line 3
    return v0
.end method

.method g()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/format/expert/j;->a:Lnet/time4j/format/expert/i;

    .line 3
    instance-of v1, v0, Lnet/time4j/format/expert/k;

    .line 5
    if-nez v1, :cond_1

    .line 7
    instance-of v0, v0, Lnet/time4j/format/expert/g;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    return v0
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/format/expert/j;->a:Lnet/time4j/format/expert/i;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x7

    .line 9
    iget-object v1, p0, Lnet/time4j/format/expert/j;->d:Lnet/time4j/format/expert/b;

    .line 11
    if-nez v1, :cond_0

    .line 13
    const/4 v1, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {v1}, Lnet/time4j/format/expert/b;->hashCode()I

    .line 18
    move-result v1

    .line 19
    :goto_0
    mul-int/lit8 v1, v1, 0x1f

    .line 21
    add-int/2addr v1, v0

    .line 22
    return v1
.end method

.method i()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lnet/time4j/format/expert/j;->i:Z

    .line 3
    return v0
.end method

.method j()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/format/expert/j;->a:Lnet/time4j/format/expert/i;

    .line 3
    invoke-interface {v0}, Lnet/time4j/format/expert/i;->e()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method m(I)Lnet/time4j/format/expert/j;
    .locals 12

    .prologue
    .line 1
    iget-boolean v0, p0, Lnet/time4j/format/expert/j;->i:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Lnet/time4j/format/expert/j;

    .line 7
    iget-object v2, p0, Lnet/time4j/format/expert/j;->a:Lnet/time4j/format/expert/i;

    .line 9
    iget v3, p0, Lnet/time4j/format/expert/j;->b:I

    .line 11
    iget v4, p0, Lnet/time4j/format/expert/j;->c:I

    .line 13
    iget-object v5, p0, Lnet/time4j/format/expert/j;->d:Lnet/time4j/format/expert/b;

    .line 15
    iget-object v6, p0, Lnet/time4j/format/expert/j;->e:Lnet/time4j/engine/d;

    .line 17
    iget v7, p0, Lnet/time4j/format/expert/j;->f:I

    .line 19
    iget v8, p0, Lnet/time4j/format/expert/j;->g:I

    .line 21
    iget v9, p0, Lnet/time4j/format/expert/j;->h:I

    .line 23
    const/4 v10, 0x1

    .line 24
    move v11, p1

    .line 25
    invoke-direct/range {v1 .. v11}, Lnet/time4j/format/expert/j;-><init>(Lnet/time4j/format/expert/i;IILnet/time4j/format/expert/b;Lnet/time4j/engine/d;IIIZI)V

    .line 28
    return-object v1

    .line 29
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 31
    const-string v0, "This step is not starting an or-block."

    .line 33
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 36
    throw p1
.end method

.method n(II)Lnet/time4j/format/expert/j;
    .locals 11

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/format/expert/j;

    .line 3
    iget-object v1, p0, Lnet/time4j/format/expert/j;->a:Lnet/time4j/format/expert/i;

    .line 5
    iget v2, p0, Lnet/time4j/format/expert/j;->b:I

    .line 7
    iget v3, p0, Lnet/time4j/format/expert/j;->c:I

    .line 9
    iget-object v4, p0, Lnet/time4j/format/expert/j;->d:Lnet/time4j/format/expert/b;

    .line 11
    iget v6, p0, Lnet/time4j/format/expert/j;->f:I

    .line 13
    iget v5, p0, Lnet/time4j/format/expert/j;->g:I

    .line 15
    add-int v7, v5, p1

    .line 17
    iget p1, p0, Lnet/time4j/format/expert/j;->h:I

    .line 19
    add-int v8, p1, p2

    .line 21
    iget-boolean v9, p0, Lnet/time4j/format/expert/j;->i:Z

    .line 23
    iget v10, p0, Lnet/time4j/format/expert/j;->j:I

    .line 25
    const/4 v5, 0x0

    .line 26
    invoke-direct/range {v0 .. v10}, Lnet/time4j/format/expert/j;-><init>(Lnet/time4j/format/expert/i;IILnet/time4j/format/expert/b;Lnet/time4j/engine/d;IIIZI)V

    .line 29
    return-object v0
.end method

.method q(Ljava/lang/CharSequence;Lnet/time4j/format/expert/w;Lnet/time4j/engine/d;Lnet/time4j/format/expert/x;Z)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "Lnet/time4j/format/expert/w;",
            "Lnet/time4j/engine/d;",
            "Lnet/time4j/format/expert/x<",
            "*>;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p5, :cond_0

    .line 3
    iget-object p3, p0, Lnet/time4j/format/expert/j;->e:Lnet/time4j/engine/d;

    .line 5
    :goto_0
    move-object v3, p3

    .line 6
    goto :goto_1

    .line 7
    :cond_0
    invoke-direct {p0, p3}, Lnet/time4j/format/expert/j;->e(Lnet/time4j/engine/d;)Lnet/time4j/engine/d;

    .line 10
    move-result-object p3

    .line 11
    goto :goto_0

    .line 12
    :goto_1
    iget p3, p0, Lnet/time4j/format/expert/j;->g:I

    .line 14
    if-nez p3, :cond_1

    .line 16
    iget p3, p0, Lnet/time4j/format/expert/j;->h:I

    .line 18
    if-nez p3, :cond_1

    .line 20
    move-object v0, p0

    .line 21
    move-object v1, p1

    .line 22
    move-object v2, p2

    .line 23
    move-object v4, p4

    .line 24
    move v5, p5

    .line 25
    invoke-direct/range {v0 .. v5}, Lnet/time4j/format/expert/j;->a(Ljava/lang/CharSequence;Lnet/time4j/format/expert/w;Lnet/time4j/engine/d;Lnet/time4j/format/expert/x;Z)V

    .line 28
    return-void

    .line 29
    :cond_1
    move-object v0, p0

    .line 30
    move-object v1, p1

    .line 31
    move-object v2, p2

    .line 32
    move-object v4, p4

    .line 33
    move v5, p5

    .line 34
    invoke-direct {p0, v3}, Lnet/time4j/format/expert/j;->l(Lnet/time4j/engine/d;)Z

    .line 37
    move-result p1

    .line 38
    invoke-direct {p0, v3}, Lnet/time4j/format/expert/j;->c(Lnet/time4j/engine/d;)C

    .line 41
    move-result p2

    .line 42
    invoke-virtual {v2}, Lnet/time4j/format/expert/w;->f()I

    .line 45
    move-result p3

    .line 46
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 49
    move-result p4

    .line 50
    move p5, p3

    .line 51
    :goto_2
    if-ge p5, p4, :cond_2

    .line 53
    invoke-interface {v1, p5}, Ljava/lang/CharSequence;->charAt(I)C

    .line 56
    move-result v6

    .line 57
    if-ne v6, p2, :cond_2

    .line 59
    add-int/lit8 p5, p5, 0x1

    .line 61
    goto :goto_2

    .line 62
    :cond_2
    sub-int v6, p5, p3

    .line 64
    if-eqz p1, :cond_3

    .line 66
    iget v7, v0, Lnet/time4j/format/expert/j;->g:I

    .line 68
    if-le v6, v7, :cond_3

    .line 70
    invoke-direct {p0}, Lnet/time4j/format/expert/j;->o()Ljava/lang/String;

    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {v2, p3, p1}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 77
    return-void

    .line 78
    :cond_3
    invoke-virtual {v2, p5}, Lnet/time4j/format/expert/w;->m(I)V

    .line 81
    invoke-direct/range {v0 .. v5}, Lnet/time4j/format/expert/j;->a(Ljava/lang/CharSequence;Lnet/time4j/format/expert/w;Lnet/time4j/engine/d;Lnet/time4j/format/expert/x;Z)V

    .line 84
    invoke-virtual {v2}, Lnet/time4j/format/expert/w;->i()Z

    .line 87
    move-result p5

    .line 88
    if-eqz p5, :cond_4

    .line 90
    return-void

    .line 91
    :cond_4
    invoke-virtual {v2}, Lnet/time4j/format/expert/w;->f()I

    .line 94
    move-result p5

    .line 95
    sub-int v3, p5, p3

    .line 97
    sub-int/2addr v3, v6

    .line 98
    if-eqz p1, :cond_5

    .line 100
    iget v4, v0, Lnet/time4j/format/expert/j;->g:I

    .line 102
    if-lez v4, :cond_5

    .line 104
    add-int/2addr v6, v3

    .line 105
    if-eq v6, v4, :cond_5

    .line 107
    invoke-direct {p0}, Lnet/time4j/format/expert/j;->p()Ljava/lang/String;

    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {v2, p3, p1}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 114
    return-void

    .line 115
    :cond_5
    const/4 p3, 0x0

    .line 116
    :goto_3
    if-ge p5, p4, :cond_7

    .line 118
    if-eqz p1, :cond_6

    .line 120
    add-int v4, v3, p3

    .line 122
    iget v5, v0, Lnet/time4j/format/expert/j;->h:I

    .line 124
    if-ge v4, v5, :cond_7

    .line 126
    :cond_6
    invoke-interface {v1, p5}, Ljava/lang/CharSequence;->charAt(I)C

    .line 129
    move-result v4

    .line 130
    if-ne v4, p2, :cond_7

    .line 132
    add-int/lit8 p5, p5, 0x1

    .line 134
    add-int/lit8 p3, p3, 0x1

    .line 136
    goto :goto_3

    .line 137
    :cond_7
    if-eqz p1, :cond_8

    .line 139
    iget p1, v0, Lnet/time4j/format/expert/j;->h:I

    .line 141
    if-lez p1, :cond_8

    .line 143
    add-int/2addr v3, p3

    .line 144
    if-eq v3, p1, :cond_8

    .line 146
    sub-int/2addr p5, p3

    .line 147
    invoke-direct {p0}, Lnet/time4j/format/expert/j;->p()Ljava/lang/String;

    .line 150
    move-result-object p1

    .line 151
    invoke-virtual {v2, p5, p1}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 154
    return-void

    .line 155
    :cond_8
    invoke-virtual {v2, p5}, Lnet/time4j/format/expert/w;->m(I)V

    .line 158
    return-void
.end method

.method r(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;Ljava/util/Set;Z)I
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/p;",
            "Ljava/lang/Appendable;",
            "Lnet/time4j/engine/d;",
            "Ljava/util/Set<",
            "Lnet/time4j/format/expert/h;",
            ">;Z)I"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lnet/time4j/format/expert/j;->k(Lnet/time4j/engine/p;)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    if-eqz p5, :cond_1

    .line 11
    iget-object p3, p0, Lnet/time4j/format/expert/j;->e:Lnet/time4j/engine/d;

    .line 13
    :goto_0
    move-object v5, p3

    .line 14
    goto :goto_1

    .line 15
    :cond_1
    invoke-direct {p0, p3}, Lnet/time4j/format/expert/j;->e(Lnet/time4j/engine/d;)Lnet/time4j/engine/d;

    .line 18
    move-result-object p3

    .line 19
    goto :goto_0

    .line 20
    :goto_1
    iget p3, p0, Lnet/time4j/format/expert/j;->g:I

    .line 22
    if-nez p3, :cond_2

    .line 24
    iget p3, p0, Lnet/time4j/format/expert/j;->h:I

    .line 26
    if-nez p3, :cond_2

    .line 28
    iget-object v2, p0, Lnet/time4j/format/expert/j;->a:Lnet/time4j/format/expert/i;

    .line 30
    move-object v3, p1

    .line 31
    move-object v4, p2

    .line 32
    move-object v6, p4

    .line 33
    move v7, p5

    .line 34
    invoke-interface/range {v2 .. v7}, Lnet/time4j/format/expert/i;->f(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;Ljava/util/Set;Z)I

    .line 37
    move-result p1

    .line 38
    return p1

    .line 39
    :cond_2
    move-object v3, p1

    .line 40
    move-object p1, p2

    .line 41
    move-object p2, p4

    .line 42
    move v7, p5

    .line 43
    instance-of p3, p1, Ljava/lang/StringBuilder;

    .line 45
    const/4 p4, -0x1

    .line 46
    if-eqz p3, :cond_3

    .line 48
    move-object p3, p1

    .line 49
    check-cast p3, Ljava/lang/StringBuilder;

    .line 51
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->length()I

    .line 54
    move-result p5

    .line 55
    :goto_2
    move-object v4, p3

    .line 56
    goto :goto_3

    .line 57
    :cond_3
    new-instance p3, Ljava/lang/StringBuilder;

    .line 59
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 62
    move p5, p4

    .line 63
    goto :goto_2

    .line 64
    :goto_3
    instance-of p3, p1, Ljava/lang/CharSequence;

    .line 66
    if-eqz p3, :cond_6

    .line 68
    if-eqz p2, :cond_6

    .line 70
    if-ne v4, p1, :cond_5

    .line 72
    iget-object p3, p0, Lnet/time4j/format/expert/j;->a:Lnet/time4j/format/expert/i;

    .line 74
    instance-of v0, p3, Lnet/time4j/format/expert/f;

    .line 76
    if-nez v0, :cond_4

    .line 78
    instance-of p3, p3, Lnet/time4j/format/expert/d0;

    .line 80
    if-eqz p3, :cond_5

    .line 82
    :cond_4
    move p3, v1

    .line 83
    goto :goto_4

    .line 84
    :cond_5
    move-object p3, p1

    .line 85
    check-cast p3, Ljava/lang/CharSequence;

    .line 87
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 90
    move-result p3

    .line 91
    :goto_4
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 93
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 96
    :goto_5
    move-object v6, v0

    .line 97
    goto :goto_6

    .line 98
    :cond_6
    const/4 v0, 0x0

    .line 99
    move p3, p4

    .line 100
    goto :goto_5

    .line 101
    :goto_6
    invoke-direct {p0, v5}, Lnet/time4j/format/expert/j;->l(Lnet/time4j/engine/d;)Z

    .line 104
    move-result v0

    .line 105
    invoke-direct {p0, v5}, Lnet/time4j/format/expert/j;->c(Lnet/time4j/engine/d;)C

    .line 108
    move-result v8

    .line 109
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    .line 112
    move-result v9

    .line 113
    iget-object v2, p0, Lnet/time4j/format/expert/j;->a:Lnet/time4j/format/expert/i;

    .line 115
    invoke-interface/range {v2 .. v7}, Lnet/time4j/format/expert/i;->f(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;Ljava/util/Set;Z)I

    .line 118
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    .line 121
    move-result v2

    .line 122
    sub-int/2addr v2, v9

    .line 123
    iget v3, p0, Lnet/time4j/format/expert/j;->g:I

    .line 125
    if-lez v3, :cond_10

    .line 127
    if-eqz v0, :cond_8

    .line 129
    if-gt v2, v3, :cond_7

    .line 131
    goto :goto_7

    .line 132
    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 134
    invoke-direct {p0}, Lnet/time4j/format/expert/j;->o()Ljava/lang/String;

    .line 137
    move-result-object p2

    .line 138
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 141
    throw p1

    .line 142
    :cond_8
    :goto_7
    move v3, v2

    .line 143
    :goto_8
    iget v5, p0, Lnet/time4j/format/expert/j;->g:I

    .line 145
    if-ge v3, v5, :cond_a

    .line 147
    if-ne p5, p4, :cond_9

    .line 149
    invoke-interface {p1, v8}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 152
    goto :goto_9

    .line 153
    :cond_9
    invoke-virtual {v4, p5, v8}, Ljava/lang/StringBuilder;->insert(IC)Ljava/lang/StringBuilder;

    .line 156
    :goto_9
    add-int/lit8 v3, v3, 0x1

    .line 158
    add-int/lit8 v1, v1, 0x1

    .line 160
    goto :goto_8

    .line 161
    :cond_a
    if-ne p5, p4, :cond_b

    .line 163
    invoke-interface {p1, v4}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 166
    :cond_b
    if-eq p3, p4, :cond_c

    .line 168
    add-int/2addr p3, v1

    .line 169
    invoke-interface {v6}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 172
    move-result-object p4

    .line 173
    :goto_a
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    .line 176
    move-result p5

    .line 177
    if-eqz p5, :cond_c

    .line 179
    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 182
    move-result-object p5

    .line 183
    check-cast p5, Lnet/time4j/format/expert/h;

    .line 185
    new-instance v1, Lnet/time4j/format/expert/h;

    .line 187
    invoke-virtual {p5}, Lnet/time4j/format/expert/h;->a()Lnet/time4j/engine/q;

    .line 190
    move-result-object v4

    .line 191
    invoke-virtual {p5}, Lnet/time4j/format/expert/h;->c()I

    .line 194
    move-result v5

    .line 195
    add-int/2addr v5, p3

    .line 196
    invoke-virtual {p5}, Lnet/time4j/format/expert/h;->b()I

    .line 199
    move-result p5

    .line 200
    add-int/2addr p5, p3

    .line 201
    invoke-direct {v1, v4, v5, p5}, Lnet/time4j/format/expert/h;-><init>(Lnet/time4j/engine/q;II)V

    .line 204
    invoke-interface {p2, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 207
    goto :goto_a

    .line 208
    :cond_c
    iget p2, p0, Lnet/time4j/format/expert/j;->h:I

    .line 210
    if-lez p2, :cond_f

    .line 212
    if-eqz v0, :cond_e

    .line 214
    if-gt v2, p2, :cond_d

    .line 216
    goto :goto_b

    .line 217
    :cond_d
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 219
    invoke-direct {p0}, Lnet/time4j/format/expert/j;->o()Ljava/lang/String;

    .line 222
    move-result-object p2

    .line 223
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 226
    throw p1

    .line 227
    :cond_e
    :goto_b
    iget p2, p0, Lnet/time4j/format/expert/j;->h:I

    .line 229
    if-ge v2, p2, :cond_f

    .line 231
    invoke-interface {p1, v8}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 234
    add-int/lit8 v2, v2, 0x1

    .line 236
    add-int/lit8 v3, v3, 0x1

    .line 238
    goto :goto_b

    .line 239
    :cond_f
    return v3

    .line 240
    :cond_10
    if-eqz v0, :cond_12

    .line 242
    iget v0, p0, Lnet/time4j/format/expert/j;->h:I

    .line 244
    if-gt v2, v0, :cond_11

    .line 246
    goto :goto_c

    .line 247
    :cond_11
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 249
    invoke-direct {p0}, Lnet/time4j/format/expert/j;->o()Ljava/lang/String;

    .line 252
    move-result-object p2

    .line 253
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 256
    throw p1

    .line 257
    :cond_12
    :goto_c
    if-ne p5, p4, :cond_13

    .line 259
    invoke-interface {p1, v4}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 262
    :cond_13
    :goto_d
    iget p5, p0, Lnet/time4j/format/expert/j;->h:I

    .line 264
    if-ge v2, p5, :cond_14

    .line 266
    invoke-interface {p1, v8}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 269
    add-int/lit8 v2, v2, 0x1

    .line 271
    goto :goto_d

    .line 272
    :cond_14
    if-eq p3, p4, :cond_15

    .line 274
    invoke-interface {v6}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 277
    move-result-object p1

    .line 278
    :goto_e
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 281
    move-result p4

    .line 282
    if-eqz p4, :cond_15

    .line 284
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 287
    move-result-object p4

    .line 288
    check-cast p4, Lnet/time4j/format/expert/h;

    .line 290
    new-instance p5, Lnet/time4j/format/expert/h;

    .line 292
    invoke-virtual {p4}, Lnet/time4j/format/expert/h;->a()Lnet/time4j/engine/q;

    .line 295
    move-result-object v0

    .line 296
    invoke-virtual {p4}, Lnet/time4j/format/expert/h;->c()I

    .line 299
    move-result v1

    .line 300
    add-int/2addr v1, p3

    .line 301
    invoke-virtual {p4}, Lnet/time4j/format/expert/h;->b()I

    .line 304
    move-result p4

    .line 305
    add-int/2addr p4, p3

    .line 306
    invoke-direct {p5, v0, v1, p4}, Lnet/time4j/format/expert/h;-><init>(Lnet/time4j/engine/q;II)V

    .line 309
    invoke-interface {p2, p5}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 312
    goto :goto_e

    .line 313
    :cond_15
    return v2
.end method

.method s(Lnet/time4j/format/expert/c;)Lnet/time4j/format/expert/j;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/c<",
            "*>;)",
            "Lnet/time4j/format/expert/j;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lnet/time4j/format/expert/c;->x()Lnet/time4j/format/expert/b;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lnet/time4j/format/expert/j;->d:Lnet/time4j/format/expert/b;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    new-instance v1, Lnet/time4j/format/a$b;

    .line 11
    invoke-direct {v1}, Lnet/time4j/format/a$b;-><init>()V

    .line 14
    invoke-virtual {v0}, Lnet/time4j/format/expert/b;->e()Lnet/time4j/format/a;

    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v1, v2}, Lnet/time4j/format/a$b;->g(Lnet/time4j/format/a;)Lnet/time4j/format/a$b;

    .line 21
    iget-object v2, p0, Lnet/time4j/format/expert/j;->d:Lnet/time4j/format/expert/b;

    .line 23
    invoke-virtual {v2}, Lnet/time4j/format/expert/b;->e()Lnet/time4j/format/a;

    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v1, v2}, Lnet/time4j/format/a$b;->g(Lnet/time4j/format/a;)Lnet/time4j/format/a$b;

    .line 30
    invoke-virtual {v1}, Lnet/time4j/format/a$b;->a()Lnet/time4j/format/a;

    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Lnet/time4j/format/expert/b;->l(Lnet/time4j/format/a;)Lnet/time4j/format/expert/b;

    .line 37
    move-result-object v0

    .line 38
    :cond_0
    move-object v6, v0

    .line 39
    new-instance v1, Lnet/time4j/format/expert/j;

    .line 41
    iget-object v0, p0, Lnet/time4j/format/expert/j;->a:Lnet/time4j/format/expert/i;

    .line 43
    iget v2, p0, Lnet/time4j/format/expert/j;->f:I

    .line 45
    invoke-interface {v0, p1, v6, v2}, Lnet/time4j/format/expert/i;->c(Lnet/time4j/format/expert/c;Lnet/time4j/engine/d;I)Lnet/time4j/format/expert/i;

    .line 48
    move-result-object v2

    .line 49
    iget v3, p0, Lnet/time4j/format/expert/j;->b:I

    .line 51
    iget v4, p0, Lnet/time4j/format/expert/j;->c:I

    .line 53
    iget-object v5, p0, Lnet/time4j/format/expert/j;->d:Lnet/time4j/format/expert/b;

    .line 55
    iget v7, p0, Lnet/time4j/format/expert/j;->f:I

    .line 57
    iget v8, p0, Lnet/time4j/format/expert/j;->g:I

    .line 59
    iget v9, p0, Lnet/time4j/format/expert/j;->h:I

    .line 61
    iget-boolean v10, p0, Lnet/time4j/format/expert/j;->i:Z

    .line 63
    iget v11, p0, Lnet/time4j/format/expert/j;->j:I

    .line 65
    invoke-direct/range {v1 .. v11}, Lnet/time4j/format/expert/j;-><init>(Lnet/time4j/format/expert/i;IILnet/time4j/format/expert/b;Lnet/time4j/engine/d;IIIZI)V

    .line 68
    return-object v1
.end method

.method t(I)Lnet/time4j/format/expert/j;
    .locals 11

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/format/expert/j;

    .line 3
    iget-object v1, p0, Lnet/time4j/format/expert/j;->a:Lnet/time4j/format/expert/i;

    .line 5
    iget v2, p0, Lnet/time4j/format/expert/j;->b:I

    .line 7
    iget v3, p0, Lnet/time4j/format/expert/j;->c:I

    .line 9
    iget-object v4, p0, Lnet/time4j/format/expert/j;->d:Lnet/time4j/format/expert/b;

    .line 11
    iget v5, p0, Lnet/time4j/format/expert/j;->f:I

    .line 13
    add-int v6, v5, p1

    .line 15
    iget v7, p0, Lnet/time4j/format/expert/j;->g:I

    .line 17
    iget v8, p0, Lnet/time4j/format/expert/j;->h:I

    .line 19
    iget-boolean v9, p0, Lnet/time4j/format/expert/j;->i:Z

    .line 21
    iget v10, p0, Lnet/time4j/format/expert/j;->j:I

    .line 23
    const/4 v5, 0x0

    .line 24
    invoke-direct/range {v0 .. v10}, Lnet/time4j/format/expert/j;-><init>(Lnet/time4j/format/expert/i;IILnet/time4j/format/expert/b;Lnet/time4j/engine/d;IIIZI)V

    .line 27
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "[processor="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Lnet/time4j/format/expert/j;->a:Lnet/time4j/format/expert/i;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", level="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget v1, p0, Lnet/time4j/format/expert/j;->b:I

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", section="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget v1, p0, Lnet/time4j/format/expert/j;->c:I

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    iget-object v1, p0, Lnet/time4j/format/expert/j;->d:Lnet/time4j/format/expert/b;

    .line 35
    if-eqz v1, :cond_0

    .line 37
    const-string v1, ", attributes="

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    iget-object v1, p0, Lnet/time4j/format/expert/j;->d:Lnet/time4j/format/expert/b;

    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 47
    :cond_0
    const-string v1, ", reserved="

    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    iget v1, p0, Lnet/time4j/format/expert/j;->f:I

    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 57
    const-string v1, ", pad-left="

    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    iget v1, p0, Lnet/time4j/format/expert/j;->g:I

    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 67
    const-string v1, ", pad-right="

    .line 69
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    iget v1, p0, Lnet/time4j/format/expert/j;->h:I

    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 77
    iget-boolean v1, p0, Lnet/time4j/format/expert/j;->i:Z

    .line 79
    if-eqz v1, :cond_1

    .line 81
    const-string v1, ", or-block-started"

    .line 83
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    :cond_1
    const/16 v1, 0x5d

    .line 88
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 91
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    move-result-object v0

    .line 95
    return-object v0
.end method

.method u()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/format/expert/j;->j:I

    .line 3
    return v0
.end method

.method v()Lnet/time4j/format/expert/j;
    .locals 12

    .prologue
    .line 1
    iget-boolean v0, p0, Lnet/time4j/format/expert/j;->i:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v1, Lnet/time4j/format/expert/j;

    .line 7
    iget-object v2, p0, Lnet/time4j/format/expert/j;->a:Lnet/time4j/format/expert/i;

    .line 9
    iget v3, p0, Lnet/time4j/format/expert/j;->b:I

    .line 11
    iget v4, p0, Lnet/time4j/format/expert/j;->c:I

    .line 13
    iget-object v5, p0, Lnet/time4j/format/expert/j;->d:Lnet/time4j/format/expert/b;

    .line 15
    iget v7, p0, Lnet/time4j/format/expert/j;->f:I

    .line 17
    iget v8, p0, Lnet/time4j/format/expert/j;->g:I

    .line 19
    iget v9, p0, Lnet/time4j/format/expert/j;->h:I

    .line 21
    const/4 v10, 0x1

    .line 22
    const/4 v11, -0x1

    .line 23
    const/4 v6, 0x0

    .line 24
    invoke-direct/range {v1 .. v11}, Lnet/time4j/format/expert/j;-><init>(Lnet/time4j/format/expert/i;IILnet/time4j/format/expert/b;Lnet/time4j/engine/d;IIIZI)V

    .line 27
    return-object v1

    .line 28
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 30
    const-string v1, "Cannot start or-block twice."

    .line 32
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    throw v0
.end method

.method x(Lnet/time4j/engine/q;)Lnet/time4j/format/expert/j;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/q<",
            "*>;)",
            "Lnet/time4j/format/expert/j;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/format/expert/j;->a:Lnet/time4j/format/expert/i;

    .line 3
    invoke-static {v0, p1}, Lnet/time4j/format/expert/j;->w(Lnet/time4j/format/expert/i;Lnet/time4j/engine/q;)Lnet/time4j/format/expert/i;

    .line 6
    move-result-object v2

    .line 7
    iget-object p1, p0, Lnet/time4j/format/expert/j;->a:Lnet/time4j/format/expert/i;

    .line 9
    if-ne p1, v2, :cond_0

    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance v1, Lnet/time4j/format/expert/j;

    .line 14
    iget v3, p0, Lnet/time4j/format/expert/j;->b:I

    .line 16
    iget v4, p0, Lnet/time4j/format/expert/j;->c:I

    .line 18
    iget-object v5, p0, Lnet/time4j/format/expert/j;->d:Lnet/time4j/format/expert/b;

    .line 20
    iget-object v6, p0, Lnet/time4j/format/expert/j;->e:Lnet/time4j/engine/d;

    .line 22
    iget v7, p0, Lnet/time4j/format/expert/j;->f:I

    .line 24
    iget v8, p0, Lnet/time4j/format/expert/j;->g:I

    .line 26
    iget v9, p0, Lnet/time4j/format/expert/j;->h:I

    .line 28
    iget-boolean v10, p0, Lnet/time4j/format/expert/j;->i:Z

    .line 30
    iget v11, p0, Lnet/time4j/format/expert/j;->j:I

    .line 32
    invoke-direct/range {v1 .. v11}, Lnet/time4j/format/expert/j;-><init>(Lnet/time4j/format/expert/i;IILnet/time4j/format/expert/b;Lnet/time4j/engine/d;IIIZI)V

    .line 35
    return-object v1
.end method
