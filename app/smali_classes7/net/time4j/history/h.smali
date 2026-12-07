.class public final Lnet/time4j/history/h;
.super Ljava/lang/Object;
.source "HistoricDate.java"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lnet/time4j/history/h;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Lnet/time4j/history/j;

.field private final b:I

.field private final c:I

.field private final d:I


# direct methods
.method constructor <init>(Lnet/time4j/history/j;III)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lnet/time4j/history/h;->a:Lnet/time4j/history/j;

    .line 6
    iput p2, p0, Lnet/time4j/history/h;->b:I

    .line 8
    iput p3, p0, Lnet/time4j/history/h;->c:I

    .line 10
    iput p4, p0, Lnet/time4j/history/h;->d:I

    .line 12
    return-void
.end method

.method public static g(Lnet/time4j/history/j;III)Lnet/time4j/history/h;
    .locals 6

    .prologue
    .line 1
    sget-object v4, Lnet/time4j/history/p;->DUAL_DATING:Lnet/time4j/history/p;

    .line 3
    sget-object v5, Lnet/time4j/history/o;->d:Lnet/time4j/history/o;

    .line 5
    move-object v0, p0

    .line 6
    move v1, p1

    .line 7
    move v2, p2

    .line 8
    move v3, p3

    .line 9
    invoke-static/range {v0 .. v5}, Lnet/time4j/history/h;->h(Lnet/time4j/history/j;IIILnet/time4j/history/p;Lnet/time4j/history/o;)Lnet/time4j/history/h;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static h(Lnet/time4j/history/j;IIILnet/time4j/history/p;Lnet/time4j/history/o;)Lnet/time4j/history/h;
    .locals 9

    .prologue
    .line 1
    if-eqz p0, :cond_8

    .line 3
    const/4 v0, 0x1

    .line 4
    if-lt p3, v0, :cond_7

    .line 6
    const/16 v1, 0x1f

    .line 8
    if-gt p3, v1, :cond_7

    .line 10
    if-lt p2, v0, :cond_6

    .line 12
    const/16 v1, 0xc

    .line 14
    if-gt p2, v1, :cond_6

    .line 16
    sget-object v1, Lnet/time4j/history/j;->BYZANTINE:Lnet/time4j/history/j;

    .line 18
    if-ne p0, v1, :cond_1

    .line 20
    if-ltz p1, :cond_0

    .line 22
    if-nez p1, :cond_2

    .line 24
    const/16 v1, 0x9

    .line 26
    if-lt p2, v1, :cond_0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    new-instance p4, Ljava/lang/IllegalArgumentException;

    .line 31
    new-instance p5, Ljava/lang/StringBuilder;

    .line 33
    const-string v0, "Before creation of the world: "

    .line 35
    invoke-direct {p5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 38
    invoke-static {p0, p1, p2, p3}, Lnet/time4j/history/h;->i(Lnet/time4j/history/j;III)Ljava/lang/String;

    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p5, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    invoke-virtual {p5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    move-result-object p0

    .line 49
    invoke-direct {p4, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 52
    throw p4

    .line 53
    :cond_1
    if-lt p1, v0, :cond_5

    .line 55
    :cond_2
    :goto_0
    sget-object v1, Lnet/time4j/history/p;->DUAL_DATING:Lnet/time4j/history/p;

    .line 57
    invoke-virtual {p4, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 60
    move-result v1

    .line 61
    if-nez v1, :cond_4

    .line 63
    invoke-virtual {p5, p0, p1}, Lnet/time4j/history/o;->f(Lnet/time4j/history/j;I)Lnet/time4j/history/n;

    .line 66
    move-result-object v2

    .line 67
    sget-object v1, Lnet/time4j/history/p;->AFTER_NEW_YEAR:Lnet/time4j/history/p;

    .line 69
    if-ne p4, v1, :cond_3

    .line 71
    :goto_1
    move-object v5, p0

    .line 72
    move v6, p1

    .line 73
    move v7, p2

    .line 74
    move v8, p3

    .line 75
    move-object v4, p5

    .line 76
    move v3, v0

    .line 77
    goto :goto_2

    .line 78
    :cond_3
    const/4 v0, 0x0

    .line 79
    goto :goto_1

    .line 80
    :goto_2
    invoke-virtual/range {v2 .. v8}, Lnet/time4j/history/n;->c(ZLnet/time4j/history/o;Lnet/time4j/history/j;III)I

    .line 83
    move-result p1

    .line 84
    goto :goto_3

    .line 85
    :cond_4
    move-object v5, p0

    .line 86
    move v6, p1

    .line 87
    move v7, p2

    .line 88
    move v8, p3

    .line 89
    :goto_3
    new-instance p0, Lnet/time4j/history/h;

    .line 91
    invoke-direct {p0, v5, p1, v7, v8}, Lnet/time4j/history/h;-><init>(Lnet/time4j/history/j;III)V

    .line 94
    return-object p0

    .line 95
    :cond_5
    move-object v5, p0

    .line 96
    move v6, p1

    .line 97
    move v7, p2

    .line 98
    move v8, p3

    .line 99
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 101
    new-instance p1, Ljava/lang/StringBuilder;

    .line 103
    const-string p2, "Year of era must be positive: "

    .line 105
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 108
    invoke-static {v5, v6, v7, v8}, Lnet/time4j/history/h;->i(Lnet/time4j/history/j;III)Ljava/lang/String;

    .line 111
    move-result-object p2

    .line 112
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    move-result-object p1

    .line 119
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 122
    throw p0

    .line 123
    :cond_6
    move-object v5, p0

    .line 124
    move v6, p1

    .line 125
    move v7, p2

    .line 126
    move v8, p3

    .line 127
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 129
    new-instance p1, Ljava/lang/StringBuilder;

    .line 131
    const-string p2, "Month out of range: "

    .line 133
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 136
    invoke-static {v5, v6, v7, v8}, Lnet/time4j/history/h;->i(Lnet/time4j/history/j;III)Ljava/lang/String;

    .line 139
    move-result-object p2

    .line 140
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 146
    move-result-object p1

    .line 147
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 150
    throw p0

    .line 151
    :cond_7
    move-object v5, p0

    .line 152
    move v6, p1

    .line 153
    move v7, p2

    .line 154
    move v8, p3

    .line 155
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 157
    new-instance p1, Ljava/lang/StringBuilder;

    .line 159
    const-string p2, "Day of month out of range: "

    .line 161
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 164
    invoke-static {v5, v6, v7, v8}, Lnet/time4j/history/h;->i(Lnet/time4j/history/j;III)Ljava/lang/String;

    .line 167
    move-result-object p2

    .line 168
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 174
    move-result-object p1

    .line 175
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 178
    throw p0

    .line 179
    :cond_8
    new-instance p0, Ljava/lang/NullPointerException;

    .line 181
    const-string p1, "Missing historic era."

    .line 183
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 186
    throw p0
.end method

.method private static i(Lnet/time4j/history/j;III)Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    const/16 p0, 0x2d

    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 14
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 21
    move-result v1

    .line 22
    rsub-int/lit8 v1, v1, 0x4

    .line 24
    :goto_0
    const/16 v2, 0x30

    .line 26
    if-lez v1, :cond_0

    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 31
    add-int/lit8 v1, v1, -0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 40
    const/16 p1, 0xa

    .line 42
    if-ge p2, p1, :cond_1

    .line 44
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 47
    :cond_1
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 50
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 53
    if-ge p3, p1, :cond_2

    .line 55
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 58
    :cond_2
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    move-result-object p0

    .line 65
    return-object p0
.end method


# virtual methods
.method public a(Lnet/time4j/history/h;)I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/h;->a:Lnet/time4j/history/j;

    .line 3
    iget v1, p0, Lnet/time4j/history/h;->b:I

    .line 5
    invoke-virtual {v0, v1}, Lnet/time4j/history/j;->a(I)I

    .line 8
    move-result v0

    .line 9
    iget-object v1, p1, Lnet/time4j/history/h;->a:Lnet/time4j/history/j;

    .line 11
    iget v2, p1, Lnet/time4j/history/h;->b:I

    .line 13
    invoke-virtual {v1, v2}, Lnet/time4j/history/j;->a(I)I

    .line 16
    move-result v1

    .line 17
    const/4 v2, -0x1

    .line 18
    if-ge v0, v1, :cond_0

    .line 20
    return v2

    .line 21
    :cond_0
    const/4 v3, 0x1

    .line 22
    if-le v0, v1, :cond_1

    .line 24
    return v3

    .line 25
    :cond_1
    iget v0, p0, Lnet/time4j/history/h;->c:I

    .line 27
    iget v1, p1, Lnet/time4j/history/h;->c:I

    .line 29
    sub-int/2addr v0, v1

    .line 30
    if-nez v0, :cond_2

    .line 32
    iget v0, p0, Lnet/time4j/history/h;->d:I

    .line 34
    iget p1, p1, Lnet/time4j/history/h;->d:I

    .line 36
    sub-int/2addr v0, p1

    .line 37
    :cond_2
    if-gez v0, :cond_3

    .line 39
    return v2

    .line 40
    :cond_3
    if-lez v0, :cond_4

    .line 42
    return v3

    .line 43
    :cond_4
    const/4 p1, 0x0

    .line 44
    return p1
.end method

.method public b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/history/h;->d:I

    .line 3
    return v0
.end method

.method public c()Lnet/time4j/history/j;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/h;->a:Lnet/time4j/history/j;

    .line 3
    return-object v0
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/history/h;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/history/h;->a(Lnet/time4j/history/h;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/history/h;->c:I

    .line 3
    return v0
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/history/h;->b:I

    .line 3
    return v0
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
    instance-of v1, p1, Lnet/time4j/history/h;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 10
    check-cast p1, Lnet/time4j/history/h;

    .line 12
    iget-object v1, p0, Lnet/time4j/history/h;->a:Lnet/time4j/history/j;

    .line 14
    iget-object v3, p1, Lnet/time4j/history/h;->a:Lnet/time4j/history/j;

    .line 16
    if-ne v1, v3, :cond_1

    .line 18
    iget v1, p0, Lnet/time4j/history/h;->b:I

    .line 20
    iget v3, p1, Lnet/time4j/history/h;->b:I

    .line 22
    if-ne v1, v3, :cond_1

    .line 24
    iget v1, p0, Lnet/time4j/history/h;->c:I

    .line 26
    iget v3, p1, Lnet/time4j/history/h;->c:I

    .line 28
    if-ne v1, v3, :cond_1

    .line 30
    iget v1, p0, Lnet/time4j/history/h;->d:I

    .line 32
    iget p1, p1, Lnet/time4j/history/h;->d:I

    .line 34
    if-ne v1, p1, :cond_1

    .line 36
    return v0

    .line 37
    :cond_1
    return v2
.end method

.method public f(Lnet/time4j/history/o;)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1, p0}, Lnet/time4j/history/o;->c(Lnet/time4j/history/h;)I

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/history/h;->b:I

    .line 3
    mul-int/lit16 v0, v0, 0x3e8

    .line 5
    iget v1, p0, Lnet/time4j/history/h;->c:I

    .line 7
    mul-int/lit8 v1, v1, 0x20

    .line 9
    add-int/2addr v1, v0

    .line 10
    iget v0, p0, Lnet/time4j/history/h;->d:I

    .line 12
    add-int/2addr v1, v0

    .line 13
    iget-object v0, p0, Lnet/time4j/history/h;->a:Lnet/time4j/history/j;

    .line 15
    sget-object v2, Lnet/time4j/history/j;->AD:Lnet/time4j/history/j;

    .line 17
    if-ne v0, v2, :cond_0

    .line 19
    return v1

    .line 20
    :cond_0
    neg-int v0, v1

    .line 21
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/h;->a:Lnet/time4j/history/j;

    .line 3
    iget v1, p0, Lnet/time4j/history/h;->b:I

    .line 5
    iget v2, p0, Lnet/time4j/history/h;->c:I

    .line 7
    iget v3, p0, Lnet/time4j/history/h;->d:I

    .line 9
    invoke-static {v0, v1, v2, v3}, Lnet/time4j/history/h;->i(Lnet/time4j/history/j;III)Ljava/lang/String;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
