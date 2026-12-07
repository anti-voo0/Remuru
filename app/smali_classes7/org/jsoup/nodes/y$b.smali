.class Lorg/jsoup/nodes/y$b;
.super Lorg/jsoup/nodes/y;
.source "Printer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/jsoup/nodes/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "b"
.end annotation


# static fields
.field private static final e:I = 0x5


# instance fields
.field d:Z


# direct methods
.method constructor <init>(Lorg/jsoup/nodes/v;Lorg/jsoup/internal/h;Lorg/jsoup/nodes/f$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lorg/jsoup/nodes/y;-><init>(Lorg/jsoup/nodes/v;Lorg/jsoup/internal/h;Lorg/jsoup/nodes/f$a;)V

    .line 4
    const/4 p2, 0x0

    .line 5
    iput-boolean p2, p0, Lorg/jsoup/nodes/y$b;->d:Z

    .line 7
    :goto_0
    if-eqz p1, :cond_1

    .line 9
    sget p2, Lorg/jsoup/parser/t;->k:I

    .line 11
    invoke-static {p2, p1}, Lorg/jsoup/nodes/y$b;->q(ILorg/jsoup/nodes/v;)Z

    .line 14
    move-result p2

    .line 15
    if-eqz p2, :cond_0

    .line 17
    const/4 p1, 0x1

    .line 18
    iput-boolean p1, p0, Lorg/jsoup/nodes/y$b;->d:Z

    .line 20
    return-void

    .line 21
    :cond_0
    iget-object p1, p1, Lorg/jsoup/nodes/v;->a:Lorg/jsoup/nodes/o;

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    return-void
.end method

.method static j(Lorg/jsoup/nodes/o;)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/jsoup/nodes/o;->i2()Lorg/jsoup/nodes/o;

    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    move v1, v0

    .line 7
    :goto_0
    const/4 v2, 0x5

    .line 8
    if-ge v1, v2, :cond_2

    .line 10
    if-eqz p0, :cond_2

    .line 12
    invoke-virtual {p0}, Lorg/jsoup/nodes/o;->a3()Z

    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_1

    .line 18
    iget-object v2, p0, Lorg/jsoup/nodes/o;->f:Lorg/jsoup/parser/t;

    .line 20
    invoke-virtual {v2}, Lorg/jsoup/parser/t;->j()Z

    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    invoke-virtual {p0}, Lorg/jsoup/nodes/v;->p0()Lorg/jsoup/nodes/o;

    .line 30
    move-result-object p0

    .line 31
    add-int/lit8 v1, v1, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    :goto_1
    const/4 p0, 0x1

    .line 35
    return p0

    .line 36
    :cond_2
    return v0
.end method

.method static k(Lorg/jsoup/nodes/o;)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/jsoup/nodes/v;->X()Lorg/jsoup/nodes/v;

    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    move v1, v0

    .line 7
    :goto_0
    const/4 v2, 0x5

    .line 8
    if-ge v1, v2, :cond_1

    .line 10
    if-eqz p0, :cond_1

    .line 12
    instance-of v2, p0, Lorg/jsoup/nodes/b0;

    .line 14
    if-nez v2, :cond_0

    .line 16
    const/4 p0, 0x1

    .line 17
    return p0

    .line 18
    :cond_0
    invoke-virtual {p0}, Lorg/jsoup/nodes/v;->q0()Lorg/jsoup/nodes/v;

    .line 21
    move-result-object p0

    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return v0
.end method

.method static l(Lorg/jsoup/nodes/v;)Z
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lorg/jsoup/nodes/b0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lorg/jsoup/nodes/b0;

    .line 7
    invoke-virtual {p0}, Lorg/jsoup/nodes/b0;->o1()Z

    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method static n(Lorg/jsoup/nodes/v;)Lorg/jsoup/nodes/v;
    .locals 1

    .prologue
    .line 1
    :goto_0
    invoke-static {p0}, Lorg/jsoup/nodes/y$b;->l(Lorg/jsoup/nodes/v;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Lorg/jsoup/nodes/v;->q0()Lorg/jsoup/nodes/v;

    .line 10
    move-result-object p0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-object p0
.end method

.method static o(Lorg/jsoup/nodes/v;)Lorg/jsoup/nodes/v;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/jsoup/nodes/v;->K0()Lorg/jsoup/nodes/v;

    .line 4
    move-result-object p0

    .line 5
    :goto_0
    invoke-static {p0}, Lorg/jsoup/nodes/y$b;->l(Lorg/jsoup/nodes/v;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {p0}, Lorg/jsoup/nodes/v;->K0()Lorg/jsoup/nodes/v;

    .line 14
    move-result-object p0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-object p0
.end method

.method static q(ILorg/jsoup/nodes/v;)Z
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Lorg/jsoup/nodes/o;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Lorg/jsoup/nodes/o;

    .line 7
    iget-object p1, p1, Lorg/jsoup/nodes/o;->f:Lorg/jsoup/parser/t;

    .line 9
    invoke-virtual {p1, p0}, Lorg/jsoup/parser/t;->e(I)Z

    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method


# virtual methods
.method d(Lorg/jsoup/nodes/o;I)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lorg/jsoup/nodes/y$b;->p(Lorg/jsoup/nodes/v;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0, p2}, Lorg/jsoup/nodes/y;->h(I)V

    .line 10
    :cond_0
    invoke-super {p0, p1, p2}, Lorg/jsoup/nodes/y;->d(Lorg/jsoup/nodes/o;I)V

    .line 13
    sget p2, Lorg/jsoup/parser/t;->k:I

    .line 15
    invoke-static {p2, p1}, Lorg/jsoup/nodes/y$b;->q(ILorg/jsoup/nodes/v;)Z

    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_1

    .line 21
    const/4 p1, 0x1

    .line 22
    iput-boolean p1, p0, Lorg/jsoup/nodes/y$b;->d:Z

    .line 24
    :cond_1
    return-void
.end method

.method e(Lorg/jsoup/nodes/u;I)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lorg/jsoup/nodes/y$b;->p(Lorg/jsoup/nodes/v;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0, p2}, Lorg/jsoup/nodes/y;->h(I)V

    .line 10
    :cond_0
    invoke-super {p0, p1, p2}, Lorg/jsoup/nodes/y;->e(Lorg/jsoup/nodes/u;I)V

    .line 13
    return-void
.end method

.method f(Lorg/jsoup/nodes/o;I)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Lorg/jsoup/nodes/v;->X()Lorg/jsoup/nodes/v;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lorg/jsoup/nodes/y$b;->n(Lorg/jsoup/nodes/v;)Lorg/jsoup/nodes/v;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Lorg/jsoup/nodes/y$b;->p(Lorg/jsoup/nodes/v;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-virtual {p0, p2}, Lorg/jsoup/nodes/y;->h(I)V

    .line 18
    :cond_0
    iget-object p2, p0, Lorg/jsoup/nodes/y;->b:Lorg/jsoup/internal/h;

    .line 20
    iget-object v0, p0, Lorg/jsoup/nodes/y;->c:Lorg/jsoup/nodes/f$a;

    .line 22
    invoke-virtual {p1, p2, v0}, Lorg/jsoup/nodes/o;->B0(Lorg/jsoup/internal/h;Lorg/jsoup/nodes/f$a;)V

    .line 25
    iget-boolean p2, p0, Lorg/jsoup/nodes/y$b;->d:Z

    .line 27
    if-eqz p2, :cond_3

    .line 29
    iget-object p2, p1, Lorg/jsoup/nodes/o;->f:Lorg/jsoup/parser/t;

    .line 31
    sget v0, Lorg/jsoup/parser/t;->k:I

    .line 33
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/t;->e(I)Z

    .line 36
    move-result p2

    .line 37
    if-eqz p2, :cond_3

    .line 39
    :cond_1
    iget-object p1, p1, Lorg/jsoup/nodes/v;->a:Lorg/jsoup/nodes/o;

    .line 41
    if-eqz p1, :cond_2

    .line 43
    invoke-virtual {p1}, Lorg/jsoup/nodes/o;->W3()Lorg/jsoup/parser/t;

    .line 46
    move-result-object p2

    .line 47
    invoke-virtual {p2}, Lorg/jsoup/parser/t;->t()Z

    .line 50
    move-result p2

    .line 51
    if-eqz p2, :cond_1

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    const/4 p1, 0x0

    .line 55
    iput-boolean p1, p0, Lorg/jsoup/nodes/y$b;->d:Z

    .line 57
    :cond_3
    :goto_0
    return-void
.end method

.method g(Lorg/jsoup/nodes/b0;II)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lorg/jsoup/nodes/y$b;->d:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    or-int/lit8 p2, p2, 0x4

    .line 7
    invoke-virtual {p0, p1, p2}, Lorg/jsoup/nodes/y$b;->r(Lorg/jsoup/nodes/b0;I)I

    .line 10
    move-result p2

    .line 11
    invoke-virtual {p1}, Lorg/jsoup/nodes/b0;->o1()Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    iget-object v0, p1, Lorg/jsoup/nodes/v;->a:Lorg/jsoup/nodes/o;

    .line 19
    invoke-virtual {p0, v0}, Lorg/jsoup/nodes/y$b;->m(Lorg/jsoup/nodes/v;)Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    invoke-virtual {p0, p1}, Lorg/jsoup/nodes/y$b;->p(Lorg/jsoup/nodes/v;)Z

    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 31
    invoke-virtual {p0, p3}, Lorg/jsoup/nodes/y;->h(I)V

    .line 34
    :cond_0
    invoke-super {p0, p1, p2, p3}, Lorg/jsoup/nodes/y;->g(Lorg/jsoup/nodes/b0;II)V

    .line 37
    return-void
.end method

.method m(Lorg/jsoup/nodes/v;)Z
    .locals 1

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, p1, Lorg/jsoup/nodes/o;

    .line 6
    if-eqz v0, :cond_2

    .line 8
    check-cast p1, Lorg/jsoup/nodes/o;

    .line 10
    invoke-virtual {p1}, Lorg/jsoup/nodes/o;->a3()Z

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 16
    iget-object v0, p1, Lorg/jsoup/nodes/o;->f:Lorg/jsoup/parser/t;

    .line 18
    invoke-virtual {v0}, Lorg/jsoup/parser/t;->j()Z

    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_2

    .line 24
    iget-object v0, p1, Lorg/jsoup/nodes/v;->a:Lorg/jsoup/nodes/o;

    .line 26
    instance-of v0, v0, Lorg/jsoup/nodes/f;

    .line 28
    if-nez v0, :cond_1

    .line 30
    invoke-static {p1}, Lorg/jsoup/nodes/y$b;->j(Lorg/jsoup/nodes/o;)Z

    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_2

    .line 36
    :cond_1
    const/4 p1, 0x1

    .line 37
    return p1

    .line 38
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 39
    return p1
.end method

.method p(Lorg/jsoup/nodes/v;)Z
    .locals 3

    .prologue
    .line 1
    if-eqz p1, :cond_5

    .line 3
    iget-object v0, p0, Lorg/jsoup/nodes/y;->a:Lorg/jsoup/nodes/v;

    .line 5
    if-eq p1, v0, :cond_5

    .line 7
    iget-boolean v0, p0, Lorg/jsoup/nodes/y$b;->d:Z

    .line 9
    if-nez v0, :cond_5

    .line 11
    invoke-static {p1}, Lorg/jsoup/nodes/y$b;->l(Lorg/jsoup/nodes/v;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    invoke-virtual {p0, p1}, Lorg/jsoup/nodes/y$b;->m(Lorg/jsoup/nodes/v;)Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-static {p1}, Lorg/jsoup/nodes/y$b;->o(Lorg/jsoup/nodes/v;)Lorg/jsoup/nodes/v;

    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p0, v0}, Lorg/jsoup/nodes/y$b;->m(Lorg/jsoup/nodes/v;)Z

    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_2

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    iget-object p1, p1, Lorg/jsoup/nodes/v;->a:Lorg/jsoup/nodes/o;

    .line 38
    invoke-virtual {p0, p1}, Lorg/jsoup/nodes/y$b;->m(Lorg/jsoup/nodes/v;)Z

    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_5

    .line 44
    invoke-virtual {p1}, Lorg/jsoup/nodes/o;->W3()Lorg/jsoup/parser/t;

    .line 47
    move-result-object v1

    .line 48
    sget v2, Lorg/jsoup/parser/t;->h:I

    .line 50
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/t;->e(I)Z

    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_5

    .line 56
    invoke-static {p1}, Lorg/jsoup/nodes/y$b;->k(Lorg/jsoup/nodes/o;)Z

    .line 59
    move-result p1

    .line 60
    if-nez p1, :cond_3

    .line 62
    goto :goto_1

    .line 63
    :cond_3
    if-eqz v0, :cond_4

    .line 65
    instance-of p1, v0, Lorg/jsoup/nodes/b0;

    .line 67
    if-nez p1, :cond_5

    .line 69
    invoke-virtual {p0, v0}, Lorg/jsoup/nodes/y$b;->m(Lorg/jsoup/nodes/v;)Z

    .line 72
    move-result p1

    .line 73
    if-nez p1, :cond_4

    .line 75
    instance-of p1, v0, Lorg/jsoup/nodes/o;

    .line 77
    if-nez p1, :cond_5

    .line 79
    :cond_4
    :goto_0
    const/4 p1, 0x1

    .line 80
    return p1

    .line 81
    :cond_5
    :goto_1
    const/4 p1, 0x0

    .line 82
    return p1
.end method

.method r(Lorg/jsoup/nodes/b0;I)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p1, Lorg/jsoup/nodes/v;->a:Lorg/jsoup/nodes/o;

    .line 3
    invoke-virtual {p0, v0}, Lorg/jsoup/nodes/y$b;->m(Lorg/jsoup/nodes/v;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    return p2

    .line 10
    :cond_0
    invoke-virtual {p1}, Lorg/jsoup/nodes/v;->K0()Lorg/jsoup/nodes/v;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1}, Lorg/jsoup/nodes/v;->q0()Lorg/jsoup/nodes/v;

    .line 17
    move-result-object p1

    .line 18
    instance-of v1, v0, Lorg/jsoup/nodes/o;

    .line 20
    if-eqz v1, :cond_1

    .line 22
    invoke-virtual {p0, v0}, Lorg/jsoup/nodes/y$b;->m(Lorg/jsoup/nodes/v;)Z

    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_3

    .line 28
    :cond_1
    if-eqz v0, :cond_2

    .line 30
    instance-of v1, v0, Lorg/jsoup/nodes/b0;

    .line 32
    if-nez v1, :cond_3

    .line 34
    invoke-virtual {p0, v0}, Lorg/jsoup/nodes/y$b;->p(Lorg/jsoup/nodes/v;)Z

    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_3

    .line 40
    :cond_2
    or-int/lit8 p2, p2, 0x8

    .line 42
    :cond_3
    if-eqz p1, :cond_5

    .line 44
    instance-of v0, p1, Lorg/jsoup/nodes/b0;

    .line 46
    if-nez v0, :cond_4

    .line 48
    invoke-virtual {p0, p1}, Lorg/jsoup/nodes/y$b;->p(Lorg/jsoup/nodes/v;)Z

    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_4

    .line 54
    goto :goto_0

    .line 55
    :cond_4
    return p2

    .line 56
    :cond_5
    :goto_0
    or-int/lit8 p1, p2, 0x10

    .line 58
    return p1
.end method
