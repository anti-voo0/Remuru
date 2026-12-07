.class Lnet/time4j/calendar/j$d;
.super Ljava/lang/Object;
.source "EastAsianCalendar.java"

# interfaces
.implements Lnet/time4j/engine/e0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lnet/time4j/calendar/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<D:",
        "Lnet/time4j/calendar/j<",
        "*TD;>;>",
        "Ljava/lang/Object;",
        "Lnet/time4j/engine/e0<",
        "TD;>;"
    }
.end annotation


# instance fields
.field private final a:Lnet/time4j/engine/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/q<",
            "*>;"
        }
    .end annotation
.end field

.field private final b:I


# direct methods
.method private constructor <init>(ILnet/time4j/engine/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lnet/time4j/engine/q<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Lnet/time4j/calendar/j$d;->b:I

    .line 4
    iput-object p2, p0, Lnet/time4j/calendar/j$d;->a:Lnet/time4j/engine/q;

    return-void
.end method

.method synthetic constructor <init>(ILnet/time4j/engine/q;Lnet/time4j/calendar/j$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lnet/time4j/calendar/j$d;-><init>(ILnet/time4j/engine/q;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)Lnet/time4j/engine/q;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/j;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/j$d;->c(Lnet/time4j/calendar/j;)Lnet/time4j/engine/q;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public b(Lnet/time4j/calendar/j;)Lnet/time4j/engine/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TD;)",
            "Lnet/time4j/engine/q<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lnet/time4j/calendar/j$d;->a:Lnet/time4j/engine/q;

    .line 3
    return-object p1
.end method

.method public c(Lnet/time4j/calendar/j;)Lnet/time4j/engine/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TD;)",
            "Lnet/time4j/engine/q<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lnet/time4j/calendar/j$d;->a:Lnet/time4j/engine/q;

    .line 3
    return-object p1
.end method

.method public bridge synthetic d(Ljava/lang/Object;IZ)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/j;

    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/calendar/j$d;->n(Lnet/time4j/calendar/j;IZ)Lnet/time4j/calendar/j;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public e(Lnet/time4j/calendar/j;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TD;)I"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/calendar/j$d;->b:I

    .line 3
    if-eqz v0, :cond_6

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_5

    .line 8
    const/4 v2, 0x2

    .line 9
    if-eq v0, v2, :cond_1

    .line 11
    const/4 v1, 0x3

    .line 12
    if-ne v0, v1, :cond_0

    .line 14
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->t0()I

    .line 17
    move-result p1

    .line 18
    return p1

    .line 19
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 21
    new-instance v0, Ljava/lang/StringBuilder;

    .line 23
    const-string v1, "Unknown element index: "

    .line 25
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 28
    iget v1, p0, Lnet/time4j/calendar/j$d;->b:I

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    move-result-object v0

    .line 37
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 40
    throw p1

    .line 41
    :cond_1
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->B0()Lnet/time4j/calendar/l;

    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Lnet/time4j/calendar/l;->getNumber()I

    .line 48
    move-result v0

    .line 49
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->A0()I

    .line 52
    move-result v2

    .line 53
    if-lez v2, :cond_2

    .line 55
    if-lt v2, v0, :cond_3

    .line 57
    :cond_2
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->B0()Lnet/time4j/calendar/l;

    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Lnet/time4j/calendar/l;->e()Z

    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_4

    .line 67
    :cond_3
    add-int/2addr v0, v1

    .line 68
    :cond_4
    return v0

    .line 69
    :cond_5
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->y0()I

    .line 72
    move-result p1

    .line 73
    return p1

    .line 74
    :cond_6
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->w()I

    .line 77
    move-result p1

    .line 78
    return p1
.end method

.method public f(Lnet/time4j/calendar/j;)Ljava/lang/Integer;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TD;)",
            "Ljava/lang/Integer;"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/calendar/j$d;->b:I

    .line 3
    if-eqz v0, :cond_4

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_3

    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_1

    .line 11
    const/4 v1, 0x3

    .line 12
    if-ne v0, v1, :cond_0

    .line 14
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->s0()Lnet/time4j/calendar/h;

    .line 17
    move-result-object p1

    .line 18
    invoke-interface {p1}, Lnet/time4j/engine/l;->e()J

    .line 21
    move-result-wide v0

    .line 22
    invoke-interface {p1, v0, v1}, Lnet/time4j/engine/l;->f(J)Ljava/lang/Object;

    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Lnet/time4j/calendar/j;

    .line 28
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->t0()I

    .line 31
    move-result p1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 35
    new-instance v0, Ljava/lang/StringBuilder;

    .line 37
    const-string v1, "Unknown element index: "

    .line 39
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    iget v1, p0, Lnet/time4j/calendar/j$d;->b:I

    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    move-result-object v0

    .line 51
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 54
    throw p1

    .line 55
    :cond_1
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->L0()Z

    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_2

    .line 61
    const/16 p1, 0xd

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    const/16 p1, 0xc

    .line 66
    goto :goto_0

    .line 67
    :cond_3
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->P0()I

    .line 70
    move-result p1

    .line 71
    goto :goto_0

    .line 72
    :cond_4
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->O0()I

    .line 75
    move-result p1

    .line 76
    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 79
    move-result-object p1

    .line 80
    return-object p1
.end method

.method public bridge synthetic g(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/j;

    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 5
    invoke-virtual {p0, p1, p2}, Lnet/time4j/calendar/j$d;->m(Lnet/time4j/calendar/j;Ljava/lang/Integer;)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public bridge synthetic getInt(Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/j;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/j$d;->e(Lnet/time4j/calendar/j;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic h(Ljava/lang/Object;Ljava/lang/Object;Z)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/j;

    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/calendar/j$d;->o(Lnet/time4j/calendar/j;Ljava/lang/Integer;Z)Lnet/time4j/calendar/j;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public i(Lnet/time4j/calendar/j;)Ljava/lang/Integer;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TD;)",
            "Ljava/lang/Integer;"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/calendar/j$d;->b:I

    .line 3
    const/4 v1, 0x3

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->s0()Lnet/time4j/calendar/h;

    .line 9
    move-result-object p1

    .line 10
    invoke-interface {p1}, Lnet/time4j/engine/l;->g()J

    .line 13
    move-result-wide v0

    .line 14
    invoke-interface {p1, v0, v1}, Lnet/time4j/engine/l;->f(J)Ljava/lang/Object;

    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lnet/time4j/calendar/j;

    .line 20
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->t0()I

    .line 23
    move-result p1

    .line 24
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :cond_0
    const/4 p1, 0x1

    .line 30
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method public j(Lnet/time4j/calendar/j;)Ljava/lang/Integer;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TD;)",
            "Ljava/lang/Integer;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/j$d;->e(Lnet/time4j/calendar/j;)I

    .line 4
    move-result p1

    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public bridge synthetic k(Ljava/lang/Object;I)Z
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/j;

    .line 3
    invoke-virtual {p0, p1, p2}, Lnet/time4j/calendar/j$d;->l(Lnet/time4j/calendar/j;I)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public l(Lnet/time4j/calendar/j;I)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TD;I)Z"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ge p2, v0, :cond_0

    .line 4
    goto :goto_1

    .line 5
    :cond_0
    iget v1, p0, Lnet/time4j/calendar/j$d;->b:I

    .line 7
    if-nez v1, :cond_2

    .line 9
    const/16 v1, 0x1e

    .line 11
    if-le p2, v1, :cond_1

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    if-ne p2, v1, :cond_5

    .line 16
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->O0()I

    .line 19
    move-result p1

    .line 20
    if-ne p1, v1, :cond_6

    .line 22
    goto :goto_0

    .line 23
    :cond_2
    if-ne v1, v0, :cond_3

    .line 25
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->P0()I

    .line 28
    move-result p1

    .line 29
    if-gt p2, p1, :cond_6

    .line 31
    goto :goto_0

    .line 32
    :cond_3
    const/4 v2, 0x2

    .line 33
    if-ne v1, v2, :cond_4

    .line 35
    const/16 v1, 0xc

    .line 37
    if-le p2, v1, :cond_5

    .line 39
    const/16 v1, 0xd

    .line 41
    if-ne p2, v1, :cond_6

    .line 43
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->A0()I

    .line 46
    move-result p1

    .line 47
    if-lez p1, :cond_6

    .line 49
    goto :goto_0

    .line 50
    :cond_4
    const/4 v2, 0x3

    .line 51
    if-ne v1, v2, :cond_7

    .line 53
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->s0()Lnet/time4j/calendar/h;

    .line 56
    move-result-object p1

    .line 57
    invoke-interface {p1}, Lnet/time4j/engine/l;->g()J

    .line 60
    move-result-wide v1

    .line 61
    invoke-interface {p1, v1, v2}, Lnet/time4j/engine/l;->f(J)Ljava/lang/Object;

    .line 64
    move-result-object v1

    .line 65
    check-cast v1, Lnet/time4j/calendar/j;

    .line 67
    invoke-virtual {v1}, Lnet/time4j/calendar/j;->t0()I

    .line 70
    move-result v1

    .line 71
    invoke-interface {p1}, Lnet/time4j/engine/l;->e()J

    .line 74
    move-result-wide v2

    .line 75
    invoke-interface {p1, v2, v3}, Lnet/time4j/engine/l;->f(J)Ljava/lang/Object;

    .line 78
    move-result-object p1

    .line 79
    check-cast p1, Lnet/time4j/calendar/j;

    .line 81
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->t0()I

    .line 84
    move-result p1

    .line 85
    if-lt p2, v1, :cond_6

    .line 87
    if-gt p2, p1, :cond_6

    .line 89
    :cond_5
    :goto_0
    return v0

    .line 90
    :cond_6
    :goto_1
    const/4 p1, 0x0

    .line 91
    return p1

    .line 92
    :cond_7
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 94
    new-instance p2, Ljava/lang/StringBuilder;

    .line 96
    const-string v0, "Unknown element index: "

    .line 98
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 101
    iget v0, p0, Lnet/time4j/calendar/j$d;->b:I

    .line 103
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 106
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    move-result-object p2

    .line 110
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 113
    throw p1
.end method

.method public m(Lnet/time4j/calendar/j;Ljava/lang/Integer;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TD;",
            "Ljava/lang/Integer;",
            ")Z"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 6
    move-result p2

    .line 7
    invoke-virtual {p0, p1, p2}, Lnet/time4j/calendar/j$d;->l(Lnet/time4j/calendar/j;I)Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method public n(Lnet/time4j/calendar/j;IZ)Lnet/time4j/calendar/j;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TD;IZ)TD;"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/calendar/j$d;->b:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_a

    .line 6
    if-eq v0, v1, :cond_7

    .line 8
    const/4 p3, 0x2

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eq v0, p3, :cond_2

    .line 12
    const/4 p3, 0x3

    .line 13
    if-ne v0, p3, :cond_1

    .line 15
    invoke-virtual {p0, p1, p2}, Lnet/time4j/calendar/j$d;->l(Lnet/time4j/calendar/j;I)Z

    .line 18
    move-result p3

    .line 19
    if-eqz p3, :cond_0

    .line 21
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->t0()I

    .line 24
    move-result p3

    .line 25
    sub-int/2addr p2, p3

    .line 26
    new-instance p3, Lnet/time4j/calendar/j$c;

    .line 28
    invoke-direct {p3, v2}, Lnet/time4j/calendar/j$c;-><init>(I)V

    .line 31
    int-to-long v0, p2

    .line 32
    invoke-virtual {p3, p1, v0, v1}, Lnet/time4j/calendar/j$c;->c(Lnet/time4j/calendar/j;J)Lnet/time4j/calendar/j;

    .line 35
    move-result-object p1

    .line 36
    return-object p1

    .line 37
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 39
    const-string p3, "Sexagesimal cycle out of range: "

    .line 41
    invoke-static {p3, p2}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 44
    move-result-object p2

    .line 45
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 48
    throw p1

    .line 49
    :cond_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 51
    new-instance p2, Ljava/lang/StringBuilder;

    .line 53
    const-string p3, "Unknown element index: "

    .line 55
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 58
    iget p3, p0, Lnet/time4j/calendar/j$d;->b:I

    .line 60
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 63
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    move-result-object p2

    .line 67
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 70
    throw p1

    .line 71
    :cond_2
    invoke-virtual {p0, p1, p2}, Lnet/time4j/calendar/j$d;->l(Lnet/time4j/calendar/j;I)Z

    .line 74
    move-result p3

    .line 75
    if-eqz p3, :cond_6

    .line 77
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->A0()I

    .line 80
    move-result p3

    .line 81
    if-lez p3, :cond_4

    .line 83
    if-ge p3, p2, :cond_4

    .line 85
    add-int/2addr p3, v1

    .line 86
    if-ne p2, p3, :cond_3

    .line 88
    goto :goto_0

    .line 89
    :cond_3
    move v1, v2

    .line 90
    :goto_0
    add-int/lit8 p2, p2, -0x1

    .line 92
    move v2, v1

    .line 93
    :cond_4
    invoke-static {p2}, Lnet/time4j/calendar/l;->f(I)Lnet/time4j/calendar/l;

    .line 96
    move-result-object p2

    .line 97
    if-eqz v2, :cond_5

    .line 99
    invoke-virtual {p2}, Lnet/time4j/calendar/l;->g()Lnet/time4j/calendar/l;

    .line 102
    move-result-object p2

    .line 103
    :cond_5
    invoke-static {p1, p2}, Lnet/time4j/calendar/j$e;->l(Lnet/time4j/calendar/j;Lnet/time4j/calendar/l;)Lnet/time4j/calendar/j;

    .line 106
    move-result-object p1

    .line 107
    return-object p1

    .line 108
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 110
    const-string p3, "Ordinal month out of range: "

    .line 112
    invoke-static {p3, p2}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 115
    move-result-object p2

    .line 116
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 119
    throw p1

    .line 120
    :cond_7
    if-nez p3, :cond_9

    .line 122
    if-lt p2, v1, :cond_8

    .line 124
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->P0()I

    .line 127
    move-result p3

    .line 128
    if-gt p2, p3, :cond_8

    .line 130
    goto :goto_1

    .line 131
    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 133
    const-string p3, "Day of year out of range: "

    .line 135
    invoke-static {p3, p2}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 138
    move-result-object p2

    .line 139
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 142
    throw p1

    .line 143
    :cond_9
    :goto_1
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->d()J

    .line 146
    move-result-wide v0

    .line 147
    int-to-long p2, p2

    .line 148
    add-long/2addr v0, p2

    .line 149
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->y0()I

    .line 152
    move-result p2

    .line 153
    int-to-long p2, p2

    .line 154
    sub-long/2addr v0, p2

    .line 155
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->s0()Lnet/time4j/calendar/h;

    .line 158
    move-result-object p1

    .line 159
    invoke-virtual {p1, v0, v1}, Lnet/time4j/calendar/h;->A(J)Lnet/time4j/calendar/j;

    .line 162
    move-result-object p1

    .line 163
    return-object p1

    .line 164
    :cond_a
    if-eqz p3, :cond_b

    .line 166
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->d()J

    .line 169
    move-result-wide v0

    .line 170
    int-to-long p2, p2

    .line 171
    add-long/2addr v0, p2

    .line 172
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->w()I

    .line 175
    move-result p2

    .line 176
    int-to-long p2, p2

    .line 177
    sub-long/2addr v0, p2

    .line 178
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->s0()Lnet/time4j/calendar/h;

    .line 181
    move-result-object p1

    .line 182
    invoke-virtual {p1, v0, v1}, Lnet/time4j/calendar/h;->A(J)Lnet/time4j/calendar/j;

    .line 185
    move-result-object p1

    .line 186
    return-object p1

    .line 187
    :cond_b
    if-lt p2, v1, :cond_c

    .line 189
    const/16 p3, 0x1e

    .line 191
    if-gt p2, p3, :cond_c

    .line 193
    if-ne p2, p3, :cond_d

    .line 195
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->O0()I

    .line 198
    move-result v0

    .line 199
    if-lt v0, p3, :cond_c

    .line 201
    goto :goto_2

    .line 202
    :cond_c
    move v8, p2

    .line 203
    goto :goto_3

    .line 204
    :cond_d
    :goto_2
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->d()J

    .line 207
    move-result-wide v0

    .line 208
    int-to-long v2, p2

    .line 209
    add-long/2addr v0, v2

    .line 210
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->w()I

    .line 213
    move-result p3

    .line 214
    int-to-long v2, p3

    .line 215
    sub-long v9, v0, v2

    .line 217
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->s0()Lnet/time4j/calendar/h;

    .line 220
    move-result-object v4

    .line 221
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->t0()I

    .line 224
    move-result v5

    .line 225
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->J0()Lnet/time4j/calendar/g;

    .line 228
    move-result-object p3

    .line 229
    invoke-virtual {p3}, Lnet/time4j/calendar/m0;->getNumber()I

    .line 232
    move-result v6

    .line 233
    invoke-virtual {p1}, Lnet/time4j/calendar/j;->B0()Lnet/time4j/calendar/l;

    .line 236
    move-result-object v7

    .line 237
    move v8, p2

    .line 238
    invoke-virtual/range {v4 .. v10}, Lnet/time4j/calendar/h;->i(IILnet/time4j/calendar/l;IJ)Lnet/time4j/calendar/j;

    .line 241
    move-result-object p1

    .line 242
    return-object p1

    .line 243
    :goto_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 245
    const-string p2, "Day of month out of range: "

    .line 247
    invoke-static {p2, v8}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 250
    move-result-object p2

    .line 251
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 254
    throw p1
.end method

.method public o(Lnet/time4j/calendar/j;Ljava/lang/Integer;Z)Lnet/time4j/calendar/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TD;",
            "Ljava/lang/Integer;",
            "Z)TD;"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 6
    move-result p2

    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/calendar/j$d;->n(Lnet/time4j/calendar/j;IZ)Lnet/time4j/calendar/j;

    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 14
    const-string p2, "Missing element value."

    .line 16
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p1
.end method

.method public bridge synthetic p(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/j;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/j$d;->j(Lnet/time4j/calendar/j;)Ljava/lang/Integer;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;)Lnet/time4j/engine/q;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/j;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/j$d;->b(Lnet/time4j/calendar/j;)Lnet/time4j/engine/q;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic u(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/j;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/j$d;->f(Lnet/time4j/calendar/j;)Ljava/lang/Integer;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic v(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/j;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/j$d;->i(Lnet/time4j/calendar/j;)Ljava/lang/Integer;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
