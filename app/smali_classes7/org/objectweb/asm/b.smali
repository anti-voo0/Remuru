.class final Lorg/objectweb/asm/b;
.super Lorg/objectweb/asm/a;
.source "AnnotationWriter.java"


# instance fields
.field private final c:Lorg/objectweb/asm/a0;

.field private final d:Z

.field private final e:Lorg/objectweb/asm/d;

.field private final f:I

.field private g:I

.field private final h:Lorg/objectweb/asm/b;

.field private i:Lorg/objectweb/asm/b;


# direct methods
.method constructor <init>(Lorg/objectweb/asm/a0;ZLorg/objectweb/asm/d;Lorg/objectweb/asm/b;)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/high16 v1, 0x90000

    .line 4
    invoke-direct {p0, v1, v0}, Lorg/objectweb/asm/a;-><init>(ILorg/objectweb/asm/a;)V

    .line 7
    iput-object p1, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 9
    iput-boolean p2, p0, Lorg/objectweb/asm/b;->d:Z

    .line 11
    iput-object p3, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 13
    iget p1, p3, Lorg/objectweb/asm/d;->b:I

    .line 15
    if-nez p1, :cond_0

    .line 17
    const/4 p1, -0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    add-int/lit8 p1, p1, -0x2

    .line 21
    :goto_0
    iput p1, p0, Lorg/objectweb/asm/b;->f:I

    .line 23
    iput-object p4, p0, Lorg/objectweb/asm/b;->h:Lorg/objectweb/asm/b;

    .line 25
    if-eqz p4, :cond_1

    .line 27
    iput-object p0, p4, Lorg/objectweb/asm/b;->i:Lorg/objectweb/asm/b;

    .line 29
    :cond_1
    return-void
.end method

.method static g(Lorg/objectweb/asm/b;Lorg/objectweb/asm/b;Lorg/objectweb/asm/b;Lorg/objectweb/asm/b;)I
    .locals 1

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    const-string v0, "RuntimeVisibleAnnotations"

    .line 5
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/b;->f(Ljava/lang/String;)I

    .line 8
    move-result p0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    :goto_0
    if-eqz p1, :cond_1

    .line 13
    const-string v0, "RuntimeInvisibleAnnotations"

    .line 15
    invoke-virtual {p1, v0}, Lorg/objectweb/asm/b;->f(Ljava/lang/String;)I

    .line 18
    move-result p1

    .line 19
    add-int/2addr p0, p1

    .line 20
    :cond_1
    if-eqz p2, :cond_2

    .line 22
    const-string p1, "RuntimeVisibleTypeAnnotations"

    .line 24
    invoke-virtual {p2, p1}, Lorg/objectweb/asm/b;->f(Ljava/lang/String;)I

    .line 27
    move-result p1

    .line 28
    add-int/2addr p0, p1

    .line 29
    :cond_2
    if-eqz p3, :cond_3

    .line 31
    const-string p1, "RuntimeInvisibleTypeAnnotations"

    .line 33
    invoke-virtual {p3, p1}, Lorg/objectweb/asm/b;->f(Ljava/lang/String;)I

    .line 36
    move-result p1

    .line 37
    add-int/2addr p0, p1

    .line 38
    :cond_3
    return p0
.end method

.method static h(Ljava/lang/String;[Lorg/objectweb/asm/b;I)I
    .locals 4

    .prologue
    .line 1
    mul-int/lit8 v0, p2, 0x2

    .line 3
    add-int/lit8 v0, v0, 0x7

    .line 5
    const/4 v1, 0x0

    .line 6
    move v2, v1

    .line 7
    :goto_0
    if-ge v2, p2, :cond_1

    .line 9
    aget-object v3, p1, v2

    .line 11
    if-nez v3, :cond_0

    .line 13
    move v3, v1

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-virtual {v3, p0}, Lorg/objectweb/asm/b;->f(Ljava/lang/String;)I

    .line 18
    move-result v3

    .line 19
    add-int/lit8 v3, v3, -0x8

    .line 21
    :goto_1
    add-int/2addr v0, v3

    .line 22
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return v0
.end method

.method static i(Lorg/objectweb/asm/a0;ILorg/objectweb/asm/c0;Ljava/lang/String;Lorg/objectweb/asm/b;)Lorg/objectweb/asm/b;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lorg/objectweb/asm/d;

    .line 3
    invoke-direct {v0}, Lorg/objectweb/asm/d;-><init>()V

    .line 6
    invoke-static {p1, v0}, Lorg/objectweb/asm/d0;->r(ILorg/objectweb/asm/d;)V

    .line 9
    invoke-static {p2, v0}, Lorg/objectweb/asm/c0;->e(Lorg/objectweb/asm/c0;Lorg/objectweb/asm/d;)V

    .line 12
    invoke-virtual {p0, p3}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 15
    move-result p1

    .line 16
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 23
    new-instance p1, Lorg/objectweb/asm/b;

    .line 25
    const/4 p2, 0x1

    .line 26
    invoke-direct {p1, p0, p2, v0, p4}, Lorg/objectweb/asm/b;-><init>(Lorg/objectweb/asm/a0;ZLorg/objectweb/asm/d;Lorg/objectweb/asm/b;)V

    .line 29
    return-object p1
.end method

.method static j(Lorg/objectweb/asm/a0;Ljava/lang/String;Lorg/objectweb/asm/b;)Lorg/objectweb/asm/b;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lorg/objectweb/asm/d;

    .line 3
    invoke-direct {v0}, Lorg/objectweb/asm/d;-><init>()V

    .line 6
    invoke-virtual {p0, p1}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 9
    move-result p1

    .line 10
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 17
    new-instance p1, Lorg/objectweb/asm/b;

    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-direct {p1, p0, v1, v0, p2}, Lorg/objectweb/asm/b;-><init>(Lorg/objectweb/asm/a0;ZLorg/objectweb/asm/d;Lorg/objectweb/asm/b;)V

    .line 23
    return-object p1
.end method

.method static l(Lorg/objectweb/asm/a0;Lorg/objectweb/asm/b;Lorg/objectweb/asm/b;Lorg/objectweb/asm/b;Lorg/objectweb/asm/b;Lorg/objectweb/asm/d;)V
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    const-string v0, "RuntimeVisibleAnnotations"

    .line 5
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p1, v0, p5}, Lorg/objectweb/asm/b;->k(ILorg/objectweb/asm/d;)V

    .line 12
    :cond_0
    if-eqz p2, :cond_1

    .line 14
    const-string p1, "RuntimeInvisibleAnnotations"

    .line 16
    invoke-virtual {p0, p1}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 19
    move-result p1

    .line 20
    invoke-virtual {p2, p1, p5}, Lorg/objectweb/asm/b;->k(ILorg/objectweb/asm/d;)V

    .line 23
    :cond_1
    if-eqz p3, :cond_2

    .line 25
    const-string p1, "RuntimeVisibleTypeAnnotations"

    .line 27
    invoke-virtual {p0, p1}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 30
    move-result p1

    .line 31
    invoke-virtual {p3, p1, p5}, Lorg/objectweb/asm/b;->k(ILorg/objectweb/asm/d;)V

    .line 34
    :cond_2
    if-eqz p4, :cond_3

    .line 36
    const-string p1, "RuntimeInvisibleTypeAnnotations"

    .line 38
    invoke-virtual {p0, p1}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 41
    move-result p0

    .line 42
    invoke-virtual {p4, p0, p5}, Lorg/objectweb/asm/b;->k(ILorg/objectweb/asm/d;)V

    .line 45
    :cond_3
    return-void
.end method

.method static m(I[Lorg/objectweb/asm/b;ILorg/objectweb/asm/d;)V
    .locals 6

    .prologue
    .line 1
    mul-int/lit8 v0, p2, 0x2

    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 5
    const/4 v1, 0x0

    .line 6
    move v2, v1

    .line 7
    :goto_0
    const/4 v3, 0x0

    .line 8
    if-ge v2, p2, :cond_1

    .line 10
    aget-object v4, p1, v2

    .line 12
    if-nez v4, :cond_0

    .line 14
    move v3, v1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    invoke-virtual {v4, v3}, Lorg/objectweb/asm/b;->f(Ljava/lang/String;)I

    .line 19
    move-result v3

    .line 20
    add-int/lit8 v3, v3, -0x8

    .line 22
    :goto_1
    add-int/2addr v0, v3

    .line 23
    add-int/lit8 v2, v2, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-virtual {p3, p0}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 29
    invoke-virtual {p3, v0}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 32
    invoke-virtual {p3, p2}, Lorg/objectweb/asm/d;->g(I)Lorg/objectweb/asm/d;

    .line 35
    move p0, v1

    .line 36
    :goto_2
    if-ge p0, p2, :cond_4

    .line 38
    aget-object v0, p1, p0

    .line 40
    move v2, v1

    .line 41
    move-object v4, v3

    .line 42
    :goto_3
    if-eqz v0, :cond_2

    .line 44
    invoke-virtual {v0}, Lorg/objectweb/asm/b;->d()V

    .line 47
    add-int/lit8 v2, v2, 0x1

    .line 49
    iget-object v4, v0, Lorg/objectweb/asm/b;->h:Lorg/objectweb/asm/b;

    .line 51
    move-object v5, v4

    .line 52
    move-object v4, v0

    .line 53
    move-object v0, v5

    .line 54
    goto :goto_3

    .line 55
    :cond_2
    invoke-virtual {p3, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 58
    :goto_4
    if-eqz v4, :cond_3

    .line 60
    iget-object v0, v4, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 62
    iget-object v2, v0, Lorg/objectweb/asm/d;->a:[B

    .line 64
    iget v0, v0, Lorg/objectweb/asm/d;->b:I

    .line 66
    invoke-virtual {p3, v2, v1, v0}, Lorg/objectweb/asm/d;->h([BII)Lorg/objectweb/asm/d;

    .line 69
    iget-object v4, v4, Lorg/objectweb/asm/b;->i:Lorg/objectweb/asm/b;

    .line 71
    goto :goto_4

    .line 72
    :cond_3
    add-int/lit8 p0, p0, 0x1

    .line 74
    goto :goto_2

    .line 75
    :cond_4
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lorg/objectweb/asm/b;->g:I

    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 5
    iput v0, p0, Lorg/objectweb/asm/b;->g:I

    .line 7
    iget-boolean v0, p0, Lorg/objectweb/asm/b;->d:Z

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 13
    iget-object v1, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 15
    invoke-virtual {v1, p1}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 18
    move-result p1

    .line 19
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 22
    :cond_0
    instance-of p1, p2, Ljava/lang/String;

    .line 24
    if-eqz p1, :cond_1

    .line 26
    iget-object p1, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 28
    iget-object v0, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 30
    check-cast p2, Ljava/lang/String;

    .line 32
    invoke-virtual {v0, p2}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 35
    move-result p2

    .line 36
    const/16 v0, 0x73

    .line 38
    invoke-virtual {p1, v0, p2}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 41
    return-void

    .line 42
    :cond_1
    instance-of p1, p2, Ljava/lang/Byte;

    .line 44
    const/16 v0, 0x42

    .line 46
    if-eqz p1, :cond_2

    .line 48
    iget-object p1, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 50
    iget-object v1, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 52
    check-cast p2, Ljava/lang/Byte;

    .line 54
    invoke-virtual {p2}, Ljava/lang/Byte;->byteValue()B

    .line 57
    move-result p2

    .line 58
    invoke-virtual {v1, p2}, Lorg/objectweb/asm/a0;->l(I)Lorg/objectweb/asm/z;

    .line 61
    move-result-object p2

    .line 62
    iget p2, p2, Lorg/objectweb/asm/z;->a:I

    .line 64
    invoke-virtual {p1, v0, p2}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 67
    return-void

    .line 68
    :cond_2
    instance-of p1, p2, Ljava/lang/Boolean;

    .line 70
    const/16 v1, 0x5a

    .line 72
    if-eqz p1, :cond_3

    .line 74
    check-cast p2, Ljava/lang/Boolean;

    .line 76
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 79
    move-result p1

    .line 80
    iget-object p2, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 82
    iget-object v0, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 84
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/a0;->l(I)Lorg/objectweb/asm/z;

    .line 87
    move-result-object p1

    .line 88
    iget p1, p1, Lorg/objectweb/asm/z;->a:I

    .line 90
    invoke-virtual {p2, v1, p1}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 93
    return-void

    .line 94
    :cond_3
    instance-of p1, p2, Ljava/lang/Character;

    .line 96
    const/16 v2, 0x43

    .line 98
    if-eqz p1, :cond_4

    .line 100
    iget-object p1, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 102
    iget-object v0, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 104
    check-cast p2, Ljava/lang/Character;

    .line 106
    invoke-virtual {p2}, Ljava/lang/Character;->charValue()C

    .line 109
    move-result p2

    .line 110
    invoke-virtual {v0, p2}, Lorg/objectweb/asm/a0;->l(I)Lorg/objectweb/asm/z;

    .line 113
    move-result-object p2

    .line 114
    iget p2, p2, Lorg/objectweb/asm/z;->a:I

    .line 116
    invoke-virtual {p1, v2, p2}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 119
    return-void

    .line 120
    :cond_4
    instance-of p1, p2, Ljava/lang/Short;

    .line 122
    const/16 v3, 0x53

    .line 124
    if-eqz p1, :cond_5

    .line 126
    iget-object p1, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 128
    iget-object v0, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 130
    check-cast p2, Ljava/lang/Short;

    .line 132
    invoke-virtual {p2}, Ljava/lang/Short;->shortValue()S

    .line 135
    move-result p2

    .line 136
    invoke-virtual {v0, p2}, Lorg/objectweb/asm/a0;->l(I)Lorg/objectweb/asm/z;

    .line 139
    move-result-object p2

    .line 140
    iget p2, p2, Lorg/objectweb/asm/z;->a:I

    .line 142
    invoke-virtual {p1, v3, p2}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 145
    return-void

    .line 146
    :cond_5
    instance-of p1, p2, Lorg/objectweb/asm/b0;

    .line 148
    if-eqz p1, :cond_6

    .line 150
    iget-object p1, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 152
    iget-object v0, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 154
    check-cast p2, Lorg/objectweb/asm/b0;

    .line 156
    invoke-virtual {p2}, Lorg/objectweb/asm/b0;->j()Ljava/lang/String;

    .line 159
    move-result-object p2

    .line 160
    invoke-virtual {v0, p2}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 163
    move-result p2

    .line 164
    const/16 v0, 0x63

    .line 166
    invoke-virtual {p1, v0, p2}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 169
    return-void

    .line 170
    :cond_6
    instance-of p1, p2, [B

    .line 172
    const/4 v4, 0x0

    .line 173
    const/16 v5, 0x5b

    .line 175
    if-eqz p1, :cond_7

    .line 177
    check-cast p2, [B

    .line 179
    iget-object p1, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 181
    array-length v1, p2

    .line 182
    invoke-virtual {p1, v5, v1}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 185
    array-length p1, p2

    .line 186
    :goto_0
    if-ge v4, p1, :cond_e

    .line 188
    aget-byte v1, p2, v4

    .line 190
    iget-object v2, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 192
    iget-object v3, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 194
    invoke-virtual {v3, v1}, Lorg/objectweb/asm/a0;->l(I)Lorg/objectweb/asm/z;

    .line 197
    move-result-object v1

    .line 198
    iget v1, v1, Lorg/objectweb/asm/z;->a:I

    .line 200
    invoke-virtual {v2, v0, v1}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 203
    add-int/lit8 v4, v4, 0x1

    .line 205
    goto :goto_0

    .line 206
    :cond_7
    instance-of p1, p2, [Z

    .line 208
    if-eqz p1, :cond_8

    .line 210
    check-cast p2, [Z

    .line 212
    iget-object p1, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 214
    array-length v0, p2

    .line 215
    invoke-virtual {p1, v5, v0}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 218
    array-length p1, p2

    .line 219
    :goto_1
    if-ge v4, p1, :cond_e

    .line 221
    aget-boolean v0, p2, v4

    .line 223
    iget-object v2, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 225
    iget-object v3, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 227
    invoke-virtual {v3, v0}, Lorg/objectweb/asm/a0;->l(I)Lorg/objectweb/asm/z;

    .line 230
    move-result-object v0

    .line 231
    iget v0, v0, Lorg/objectweb/asm/z;->a:I

    .line 233
    invoke-virtual {v2, v1, v0}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 236
    add-int/lit8 v4, v4, 0x1

    .line 238
    goto :goto_1

    .line 239
    :cond_8
    instance-of p1, p2, [S

    .line 241
    if-eqz p1, :cond_9

    .line 243
    check-cast p2, [S

    .line 245
    iget-object p1, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 247
    array-length v0, p2

    .line 248
    invoke-virtual {p1, v5, v0}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 251
    array-length p1, p2

    .line 252
    :goto_2
    if-ge v4, p1, :cond_e

    .line 254
    aget-short v0, p2, v4

    .line 256
    iget-object v1, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 258
    iget-object v2, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 260
    invoke-virtual {v2, v0}, Lorg/objectweb/asm/a0;->l(I)Lorg/objectweb/asm/z;

    .line 263
    move-result-object v0

    .line 264
    iget v0, v0, Lorg/objectweb/asm/z;->a:I

    .line 266
    invoke-virtual {v1, v3, v0}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 269
    add-int/lit8 v4, v4, 0x1

    .line 271
    goto :goto_2

    .line 272
    :cond_9
    instance-of p1, p2, [C

    .line 274
    if-eqz p1, :cond_a

    .line 276
    check-cast p2, [C

    .line 278
    iget-object p1, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 280
    array-length v0, p2

    .line 281
    invoke-virtual {p1, v5, v0}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 284
    array-length p1, p2

    .line 285
    :goto_3
    if-ge v4, p1, :cond_e

    .line 287
    aget-char v0, p2, v4

    .line 289
    iget-object v1, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 291
    iget-object v3, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 293
    invoke-virtual {v3, v0}, Lorg/objectweb/asm/a0;->l(I)Lorg/objectweb/asm/z;

    .line 296
    move-result-object v0

    .line 297
    iget v0, v0, Lorg/objectweb/asm/z;->a:I

    .line 299
    invoke-virtual {v1, v2, v0}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 302
    add-int/lit8 v4, v4, 0x1

    .line 304
    goto :goto_3

    .line 305
    :cond_a
    instance-of p1, p2, [I

    .line 307
    if-eqz p1, :cond_b

    .line 309
    check-cast p2, [I

    .line 311
    iget-object p1, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 313
    array-length v0, p2

    .line 314
    invoke-virtual {p1, v5, v0}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 317
    array-length p1, p2

    .line 318
    :goto_4
    if-ge v4, p1, :cond_e

    .line 320
    aget v0, p2, v4

    .line 322
    iget-object v1, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 324
    iget-object v2, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 326
    invoke-virtual {v2, v0}, Lorg/objectweb/asm/a0;->l(I)Lorg/objectweb/asm/z;

    .line 329
    move-result-object v0

    .line 330
    iget v0, v0, Lorg/objectweb/asm/z;->a:I

    .line 332
    const/16 v2, 0x49

    .line 334
    invoke-virtual {v1, v2, v0}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 337
    add-int/lit8 v4, v4, 0x1

    .line 339
    goto :goto_4

    .line 340
    :cond_b
    instance-of p1, p2, [J

    .line 342
    if-eqz p1, :cond_c

    .line 344
    check-cast p2, [J

    .line 346
    iget-object p1, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 348
    array-length v0, p2

    .line 349
    invoke-virtual {p1, v5, v0}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 352
    array-length p1, p2

    .line 353
    :goto_5
    if-ge v4, p1, :cond_e

    .line 355
    aget-wide v0, p2, v4

    .line 357
    iget-object v2, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 359
    iget-object v3, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 361
    invoke-virtual {v3, v0, v1}, Lorg/objectweb/asm/a0;->p(J)Lorg/objectweb/asm/z;

    .line 364
    move-result-object v0

    .line 365
    iget v0, v0, Lorg/objectweb/asm/z;->a:I

    .line 367
    const/16 v1, 0x4a

    .line 369
    invoke-virtual {v2, v1, v0}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 372
    add-int/lit8 v4, v4, 0x1

    .line 374
    goto :goto_5

    .line 375
    :cond_c
    instance-of p1, p2, [F

    .line 377
    if-eqz p1, :cond_d

    .line 379
    check-cast p2, [F

    .line 381
    iget-object p1, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 383
    array-length v0, p2

    .line 384
    invoke-virtual {p1, v5, v0}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 387
    array-length p1, p2

    .line 388
    :goto_6
    if-ge v4, p1, :cond_e

    .line 390
    aget v0, p2, v4

    .line 392
    iget-object v1, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 394
    iget-object v2, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 396
    invoke-virtual {v2, v0}, Lorg/objectweb/asm/a0;->k(F)Lorg/objectweb/asm/z;

    .line 399
    move-result-object v0

    .line 400
    iget v0, v0, Lorg/objectweb/asm/z;->a:I

    .line 402
    const/16 v2, 0x46

    .line 404
    invoke-virtual {v1, v2, v0}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 407
    add-int/lit8 v4, v4, 0x1

    .line 409
    goto :goto_6

    .line 410
    :cond_d
    instance-of p1, p2, [D

    .line 412
    if-eqz p1, :cond_f

    .line 414
    check-cast p2, [D

    .line 416
    iget-object p1, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 418
    array-length v0, p2

    .line 419
    invoke-virtual {p1, v5, v0}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 422
    array-length p1, p2

    .line 423
    :goto_7
    if-ge v4, p1, :cond_e

    .line 425
    aget-wide v0, p2, v4

    .line 427
    iget-object v2, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 429
    iget-object v3, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 431
    invoke-virtual {v3, v0, v1}, Lorg/objectweb/asm/a0;->f(D)Lorg/objectweb/asm/z;

    .line 434
    move-result-object v0

    .line 435
    iget v0, v0, Lorg/objectweb/asm/z;->a:I

    .line 437
    const/16 v1, 0x44

    .line 439
    invoke-virtual {v2, v1, v0}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 442
    add-int/lit8 v4, v4, 0x1

    .line 444
    goto :goto_7

    .line 445
    :cond_e
    return-void

    .line 446
    :cond_f
    iget-object p1, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 448
    invoke-virtual {p1, p2}, Lorg/objectweb/asm/a0;->d(Ljava/lang/Object;)Lorg/objectweb/asm/z;

    .line 451
    move-result-object p1

    .line 452
    iget-object p2, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 454
    const-string v0, ".s.IFJDCS"

    .line 456
    iget v1, p1, Lorg/objectweb/asm/z;->b:I

    .line 458
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 461
    move-result v0

    .line 462
    iget p1, p1, Lorg/objectweb/asm/z;->a:I

    .line 464
    invoke-virtual {p2, v0, p1}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 467
    return-void
.end method

.method public b(Ljava/lang/String;Ljava/lang/String;)Lorg/objectweb/asm/a;
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Lorg/objectweb/asm/b;->g:I

    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iput v0, p0, Lorg/objectweb/asm/b;->g:I

    .line 7
    iget-boolean v0, p0, Lorg/objectweb/asm/b;->d:Z

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 13
    iget-object v2, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 15
    invoke-virtual {v2, p1}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 18
    move-result p1

    .line 19
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 22
    :cond_0
    iget-object p1, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 24
    iget-object v0, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 26
    invoke-virtual {v0, p2}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 29
    move-result p2

    .line 30
    const/16 v0, 0x40

    .line 32
    invoke-virtual {p1, v0, p2}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 35
    const/4 p2, 0x0

    .line 36
    invoke-virtual {p1, p2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 39
    new-instance p1, Lorg/objectweb/asm/b;

    .line 41
    iget-object p2, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 43
    iget-object v0, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 45
    const/4 v2, 0x0

    .line 46
    invoke-direct {p1, p2, v1, v0, v2}, Lorg/objectweb/asm/b;-><init>(Lorg/objectweb/asm/a0;ZLorg/objectweb/asm/d;Lorg/objectweb/asm/b;)V

    .line 49
    return-object p1
.end method

.method public c(Ljava/lang/String;)Lorg/objectweb/asm/a;
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Lorg/objectweb/asm/b;->g:I

    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 5
    iput v0, p0, Lorg/objectweb/asm/b;->g:I

    .line 7
    iget-boolean v0, p0, Lorg/objectweb/asm/b;->d:Z

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 13
    iget-object v1, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 15
    invoke-virtual {v1, p1}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 18
    move-result p1

    .line 19
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 22
    :cond_0
    iget-object p1, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 24
    const/16 v0, 0x5b

    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {p1, v0, v1}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 30
    new-instance p1, Lorg/objectweb/asm/b;

    .line 32
    iget-object v0, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 34
    iget-object v2, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 36
    const/4 v3, 0x0

    .line 37
    invoke-direct {p1, v0, v1, v2, v3}, Lorg/objectweb/asm/b;-><init>(Lorg/objectweb/asm/a0;ZLorg/objectweb/asm/d;Lorg/objectweb/asm/b;)V

    .line 40
    return-object p1
.end method

.method public d()V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Lorg/objectweb/asm/b;->f:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    iget-object v1, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 8
    iget-object v1, v1, Lorg/objectweb/asm/d;->a:[B

    .line 10
    iget v2, p0, Lorg/objectweb/asm/b;->g:I

    .line 12
    ushr-int/lit8 v3, v2, 0x8

    .line 14
    int-to-byte v3, v3

    .line 15
    aput-byte v3, v1, v0

    .line 17
    add-int/lit8 v0, v0, 0x1

    .line 19
    int-to-byte v2, v2

    .line 20
    aput-byte v2, v1, v0

    .line 22
    :cond_0
    return-void
.end method

.method public e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lorg/objectweb/asm/b;->g:I

    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 5
    iput v0, p0, Lorg/objectweb/asm/b;->g:I

    .line 7
    iget-boolean v0, p0, Lorg/objectweb/asm/b;->d:Z

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 13
    iget-object v1, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 15
    invoke-virtual {v1, p1}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 18
    move-result p1

    .line 19
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 22
    :cond_0
    iget-object p1, p0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 24
    iget-object v0, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 26
    invoke-virtual {v0, p2}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 29
    move-result p2

    .line 30
    const/16 v0, 0x65

    .line 32
    invoke-virtual {p1, v0, p2}, Lorg/objectweb/asm/d;->e(II)Lorg/objectweb/asm/d;

    .line 35
    iget-object p2, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 37
    invoke-virtual {p2, p3}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 40
    move-result p2

    .line 41
    invoke-virtual {p1, p2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 44
    return-void
.end method

.method f(Ljava/lang/String;)I
    .locals 2

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object v0, p0, Lorg/objectweb/asm/b;->c:Lorg/objectweb/asm/a0;

    .line 5
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 8
    :cond_0
    const/16 p1, 0x8

    .line 10
    move-object v0, p0

    .line 11
    :goto_0
    if-eqz v0, :cond_1

    .line 13
    iget-object v1, v0, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 15
    iget v1, v1, Lorg/objectweb/asm/d;->b:I

    .line 17
    add-int/2addr p1, v1

    .line 18
    iget-object v0, v0, Lorg/objectweb/asm/b;->h:Lorg/objectweb/asm/b;

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    return p1
.end method

.method k(ILorg/objectweb/asm/d;)V
    .locals 6

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    move v4, v1

    .line 5
    move-object v3, v2

    .line 6
    move-object v2, p0

    .line 7
    :goto_0
    if-eqz v2, :cond_0

    .line 9
    invoke-virtual {v2}, Lorg/objectweb/asm/b;->d()V

    .line 12
    iget-object v3, v2, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 14
    iget v3, v3, Lorg/objectweb/asm/d;->b:I

    .line 16
    add-int/2addr v0, v3

    .line 17
    add-int/lit8 v4, v4, 0x1

    .line 19
    iget-object v3, v2, Lorg/objectweb/asm/b;->h:Lorg/objectweb/asm/b;

    .line 21
    move-object v5, v3

    .line 22
    move-object v3, v2

    .line 23
    move-object v2, v5

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p2, p1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 28
    invoke-virtual {p2, v0}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 31
    invoke-virtual {p2, v4}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 34
    :goto_1
    if-eqz v3, :cond_1

    .line 36
    iget-object p1, v3, Lorg/objectweb/asm/b;->e:Lorg/objectweb/asm/d;

    .line 38
    iget-object v0, p1, Lorg/objectweb/asm/d;->a:[B

    .line 40
    iget p1, p1, Lorg/objectweb/asm/d;->b:I

    .line 42
    invoke-virtual {p2, v0, v1, p1}, Lorg/objectweb/asm/d;->h([BII)Lorg/objectweb/asm/d;

    .line 45
    iget-object v3, v3, Lorg/objectweb/asm/b;->i:Lorg/objectweb/asm/b;

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    return-void
.end method
