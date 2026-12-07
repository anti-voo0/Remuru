.class Lnet/time4j/calendar/PersianCalendar$e;
.super Ljava/lang/Object;
.source "PersianCalendar.java"

# interfaces
.implements Lnet/time4j/engine/a0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lnet/time4j/calendar/PersianCalendar;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lnet/time4j/engine/a0<",
        "Lnet/time4j/calendar/PersianCalendar;",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:I


# direct methods
.method constructor <init>(I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lnet/time4j/calendar/PersianCalendar$e;->a:I

    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)Lnet/time4j/engine/q;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/PersianCalendar;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/PersianCalendar$e;->c(Lnet/time4j/calendar/PersianCalendar;)Lnet/time4j/engine/q;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public b(Lnet/time4j/calendar/PersianCalendar;)Lnet/time4j/engine/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/calendar/PersianCalendar;",
            ")",
            "Lnet/time4j/engine/q<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget p1, p0, Lnet/time4j/calendar/PersianCalendar$e;->a:I

    .line 3
    if-nez p1, :cond_0

    .line 5
    sget-object p1, Lnet/time4j/calendar/PersianCalendar;->i:Lnet/time4j/calendar/o0;

    .line 7
    return-object p1

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    return-object p1
.end method

.method public c(Lnet/time4j/calendar/PersianCalendar;)Lnet/time4j/engine/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/calendar/PersianCalendar;",
            ")",
            "Lnet/time4j/engine/q<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget p1, p0, Lnet/time4j/calendar/PersianCalendar$e;->a:I

    .line 3
    if-nez p1, :cond_0

    .line 5
    sget-object p1, Lnet/time4j/calendar/PersianCalendar;->i:Lnet/time4j/calendar/o0;

    .line 7
    return-object p1

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    return-object p1
.end method

.method public e(Lnet/time4j/calendar/PersianCalendar;)Ljava/lang/Integer;
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/calendar/PersianCalendar$e;->a:I

    .line 3
    if-eqz v0, :cond_2

    .line 5
    const/4 v1, 0x2

    .line 6
    if-eq v0, v1, :cond_1

    .line 8
    const/4 v1, 0x3

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    invoke-static {}, Lnet/time4j/calendar/PersianCalendar;->k0()Lnet/time4j/calendar/o;

    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Lnet/time4j/calendar/i0;->ANNO_PERSICO:Lnet/time4j/calendar/i0;

    .line 17
    invoke-static {p1}, Lnet/time4j/calendar/PersianCalendar;->u0(Lnet/time4j/calendar/PersianCalendar;)I

    .line 20
    move-result p1

    .line 21
    invoke-interface {v0, v1, p1}, Lnet/time4j/calendar/o;->h(Lnet/time4j/engine/j;I)I

    .line 24
    move-result p1

    .line 25
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    move-result-object p1

    .line 29
    return-object p1

    .line 30
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 32
    new-instance v0, Ljava/lang/StringBuilder;

    .line 34
    const-string v1, "Unknown element index: "

    .line 36
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    iget v1, p0, Lnet/time4j/calendar/PersianCalendar$e;->a:I

    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    move-result-object v0

    .line 48
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 51
    throw p1

    .line 52
    :cond_1
    invoke-static {}, Lnet/time4j/calendar/PersianCalendar;->k0()Lnet/time4j/calendar/o;

    .line 55
    move-result-object v0

    .line 56
    sget-object v1, Lnet/time4j/calendar/i0;->ANNO_PERSICO:Lnet/time4j/calendar/i0;

    .line 58
    invoke-static {p1}, Lnet/time4j/calendar/PersianCalendar;->u0(Lnet/time4j/calendar/PersianCalendar;)I

    .line 61
    move-result v2

    .line 62
    invoke-static {p1}, Lnet/time4j/calendar/PersianCalendar;->s0(Lnet/time4j/calendar/PersianCalendar;)I

    .line 65
    move-result p1

    .line 66
    invoke-interface {v0, v1, v2, p1}, Lnet/time4j/calendar/o;->c(Lnet/time4j/engine/j;II)I

    .line 69
    move-result p1

    .line 70
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    move-result-object p1

    .line 74
    return-object p1

    .line 75
    :cond_2
    const/16 p1, 0xbb8

    .line 77
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    move-result-object p1

    .line 81
    return-object p1
.end method

.method public f(Lnet/time4j/calendar/PersianCalendar;)Ljava/lang/Integer;
    .locals 2

    .prologue
    .line 1
    iget p1, p0, Lnet/time4j/calendar/PersianCalendar$e;->a:I

    .line 3
    if-eqz p1, :cond_1

    .line 5
    const/4 v0, 0x2

    .line 6
    if-eq p1, v0, :cond_1

    .line 8
    const/4 v0, 0x3

    .line 9
    if-ne p1, v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 14
    new-instance v0, Ljava/lang/StringBuilder;

    .line 16
    const-string v1, "Unknown element index: "

    .line 18
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    iget v1, p0, Lnet/time4j/calendar/PersianCalendar$e;->a:I

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    move-result-object v0

    .line 30
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 33
    throw p1

    .line 34
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 35
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    move-result-object p1

    .line 39
    return-object p1
.end method

.method public bridge synthetic g(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/PersianCalendar;

    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 5
    invoke-virtual {p0, p1, p2}, Lnet/time4j/calendar/PersianCalendar$e;->j(Lnet/time4j/calendar/PersianCalendar;Ljava/lang/Integer;)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public bridge synthetic h(Ljava/lang/Object;Ljava/lang/Object;Z)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/PersianCalendar;

    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/calendar/PersianCalendar$e;->l(Lnet/time4j/calendar/PersianCalendar;Ljava/lang/Integer;Z)Lnet/time4j/calendar/PersianCalendar;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public i(Lnet/time4j/calendar/PersianCalendar;)Ljava/lang/Integer;
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/calendar/PersianCalendar$e;->a:I

    .line 3
    if-eqz v0, :cond_3

    .line 5
    const/4 v1, 0x2

    .line 6
    if-eq v0, v1, :cond_2

    .line 8
    const/4 v1, 0x3

    .line 9
    if-ne v0, v1, :cond_1

    .line 11
    const/4 v0, 0x1

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    invoke-static {p1}, Lnet/time4j/calendar/PersianCalendar;->s0(Lnet/time4j/calendar/PersianCalendar;)I

    .line 16
    move-result v2

    .line 17
    if-ge v0, v2, :cond_0

    .line 19
    invoke-static {}, Lnet/time4j/calendar/PersianCalendar;->k0()Lnet/time4j/calendar/o;

    .line 22
    move-result-object v2

    .line 23
    sget-object v3, Lnet/time4j/calendar/i0;->ANNO_PERSICO:Lnet/time4j/calendar/i0;

    .line 25
    invoke-static {p1}, Lnet/time4j/calendar/PersianCalendar;->u0(Lnet/time4j/calendar/PersianCalendar;)I

    .line 28
    move-result v4

    .line 29
    invoke-interface {v2, v3, v4, v0}, Lnet/time4j/calendar/o;->c(Lnet/time4j/engine/j;II)I

    .line 32
    move-result v2

    .line 33
    add-int/2addr v1, v2

    .line 34
    add-int/lit8 v0, v0, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-static {p1}, Lnet/time4j/calendar/PersianCalendar;->t0(Lnet/time4j/calendar/PersianCalendar;)I

    .line 40
    move-result p1

    .line 41
    add-int/2addr v1, p1

    .line 42
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    move-result-object p1

    .line 46
    return-object p1

    .line 47
    :cond_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 49
    new-instance v0, Ljava/lang/StringBuilder;

    .line 51
    const-string v1, "Unknown element index: "

    .line 53
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 56
    iget v1, p0, Lnet/time4j/calendar/PersianCalendar$e;->a:I

    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    move-result-object v0

    .line 65
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 68
    throw p1

    .line 69
    :cond_2
    invoke-static {p1}, Lnet/time4j/calendar/PersianCalendar;->t0(Lnet/time4j/calendar/PersianCalendar;)I

    .line 72
    move-result p1

    .line 73
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    move-result-object p1

    .line 77
    return-object p1

    .line 78
    :cond_3
    invoke-static {p1}, Lnet/time4j/calendar/PersianCalendar;->u0(Lnet/time4j/calendar/PersianCalendar;)I

    .line 81
    move-result p1

    .line 82
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    move-result-object p1

    .line 86
    return-object p1
.end method

.method public j(Lnet/time4j/calendar/PersianCalendar;Ljava/lang/Integer;)Z
    .locals 2

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/PersianCalendar$e;->f(Lnet/time4j/calendar/PersianCalendar;)Ljava/lang/Integer;

    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/PersianCalendar$e;->e(Lnet/time4j/calendar/PersianCalendar;)Ljava/lang/Integer;

    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {v1, p2}, Ljava/lang/Integer;->compareTo(Ljava/lang/Integer;)I

    .line 19
    move-result v1

    .line 20
    if-gtz v1, :cond_1

    .line 22
    invoke-virtual {p1, p2}, Ljava/lang/Integer;->compareTo(Ljava/lang/Integer;)I

    .line 25
    move-result p1

    .line 26
    if-ltz p1, :cond_1

    .line 28
    return v0

    .line 29
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 30
    return p1
.end method

.method public l(Lnet/time4j/calendar/PersianCalendar;Ljava/lang/Integer;Z)Lnet/time4j/calendar/PersianCalendar;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lnet/time4j/calendar/PersianCalendar$e;->j(Lnet/time4j/calendar/PersianCalendar;Ljava/lang/Integer;)Z

    .line 4
    move-result p3

    .line 5
    if-eqz p3, :cond_3

    .line 7
    iget p3, p0, Lnet/time4j/calendar/PersianCalendar$e;->a:I

    .line 9
    if-eqz p3, :cond_2

    .line 11
    const/4 v0, 0x2

    .line 12
    if-eq p3, v0, :cond_1

    .line 14
    const/4 v0, 0x3

    .line 15
    if-ne p3, v0, :cond_0

    .line 17
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 20
    move-result p2

    .line 21
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/PersianCalendar$e;->i(Lnet/time4j/calendar/PersianCalendar;)Ljava/lang/Integer;

    .line 24
    move-result-object p3

    .line 25
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 28
    move-result p3

    .line 29
    sub-int/2addr p2, p3

    .line 30
    int-to-long p2, p2

    .line 31
    invoke-static {p2, p3}, Lnet/time4j/engine/i;->i(J)Lnet/time4j/engine/i;

    .line 34
    move-result-object p2

    .line 35
    invoke-virtual {p1, p2}, Lnet/time4j/engine/n;->f0(Lnet/time4j/engine/i;)Lnet/time4j/engine/n;

    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lnet/time4j/calendar/PersianCalendar;

    .line 41
    return-object p1

    .line 42
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 44
    new-instance p2, Ljava/lang/StringBuilder;

    .line 46
    const-string p3, "Unknown element index: "

    .line 48
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 51
    iget p3, p0, Lnet/time4j/calendar/PersianCalendar$e;->a:I

    .line 53
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 56
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    move-result-object p2

    .line 60
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 63
    throw p1

    .line 64
    :cond_1
    new-instance p3, Lnet/time4j/calendar/PersianCalendar;

    .line 66
    invoke-static {p1}, Lnet/time4j/calendar/PersianCalendar;->u0(Lnet/time4j/calendar/PersianCalendar;)I

    .line 69
    move-result v0

    .line 70
    invoke-static {p1}, Lnet/time4j/calendar/PersianCalendar;->s0(Lnet/time4j/calendar/PersianCalendar;)I

    .line 73
    move-result p1

    .line 74
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 77
    move-result p2

    .line 78
    invoke-direct {p3, v0, p1, p2}, Lnet/time4j/calendar/PersianCalendar;-><init>(III)V

    .line 81
    return-object p3

    .line 82
    :cond_2
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 85
    move-result p2

    .line 86
    invoke-static {}, Lnet/time4j/calendar/PersianCalendar;->k0()Lnet/time4j/calendar/o;

    .line 89
    move-result-object p3

    .line 90
    sget-object v0, Lnet/time4j/calendar/i0;->ANNO_PERSICO:Lnet/time4j/calendar/i0;

    .line 92
    invoke-static {p1}, Lnet/time4j/calendar/PersianCalendar;->s0(Lnet/time4j/calendar/PersianCalendar;)I

    .line 95
    move-result v1

    .line 96
    invoke-interface {p3, v0, p2, v1}, Lnet/time4j/calendar/o;->c(Lnet/time4j/engine/j;II)I

    .line 99
    move-result p3

    .line 100
    invoke-static {p1}, Lnet/time4j/calendar/PersianCalendar;->t0(Lnet/time4j/calendar/PersianCalendar;)I

    .line 103
    move-result v0

    .line 104
    invoke-static {v0, p3}, Ljava/lang/Math;->min(II)I

    .line 107
    move-result p3

    .line 108
    invoke-static {p1}, Lnet/time4j/calendar/PersianCalendar;->s0(Lnet/time4j/calendar/PersianCalendar;)I

    .line 111
    move-result p1

    .line 112
    invoke-static {p2, p1, p3}, Lnet/time4j/calendar/PersianCalendar;->O0(III)Lnet/time4j/calendar/PersianCalendar;

    .line 115
    move-result-object p1

    .line 116
    return-object p1

    .line 117
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 119
    new-instance p3, Ljava/lang/StringBuilder;

    .line 121
    const-string v0, "Out of range: "

    .line 123
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 126
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 129
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    move-result-object p2

    .line 133
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 136
    throw p1
.end method

.method public bridge synthetic p(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/PersianCalendar;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/PersianCalendar$e;->i(Lnet/time4j/calendar/PersianCalendar;)Ljava/lang/Integer;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;)Lnet/time4j/engine/q;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/PersianCalendar;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/PersianCalendar$e;->b(Lnet/time4j/calendar/PersianCalendar;)Lnet/time4j/engine/q;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic u(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/PersianCalendar;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/PersianCalendar$e;->e(Lnet/time4j/calendar/PersianCalendar;)Ljava/lang/Integer;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic v(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/PersianCalendar;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/PersianCalendar$e;->f(Lnet/time4j/calendar/PersianCalendar;)Ljava/lang/Integer;

    .line 6
    const/4 p1, 0x1

    .line 7
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
