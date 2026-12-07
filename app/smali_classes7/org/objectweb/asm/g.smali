.class public Lorg/objectweb/asm/g;
.super Lorg/objectweb/asm/f;
.source "ClassWriter.java"


# static fields
.field public static final J:I = 0x1

.field public static final K:I = 0x2


# instance fields
.field private A:I

.field private B:I

.field private C:Lorg/objectweb/asm/d;

.field private D:I

.field private E:Lorg/objectweb/asm/d;

.field private F:Lorg/objectweb/asm/y;

.field private G:Lorg/objectweb/asm/y;

.field private H:Lorg/objectweb/asm/c;

.field private I:I

.field private final c:I

.field private d:I

.field private final e:Lorg/objectweb/asm/a0;

.field private f:I

.field private g:I

.field private h:I

.field private i:I

.field private j:[I

.field private k:Lorg/objectweb/asm/n;

.field private l:Lorg/objectweb/asm/n;

.field private m:Lorg/objectweb/asm/t;

.field private n:Lorg/objectweb/asm/t;

.field private o:I

.field private p:Lorg/objectweb/asm/d;

.field private q:I

.field private r:I

.field private s:I

.field private t:I

.field private u:Lorg/objectweb/asm/d;

.field private v:Lorg/objectweb/asm/b;

.field private w:Lorg/objectweb/asm/b;

.field private x:Lorg/objectweb/asm/b;

.field private y:Lorg/objectweb/asm/b;

.field private z:Lorg/objectweb/asm/v;


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, v0, p1}, Lorg/objectweb/asm/g;-><init>(Lorg/objectweb/asm/e;I)V

    return-void
.end method

.method public constructor <init>(Lorg/objectweb/asm/e;I)V
    .locals 2

    .prologue
    const/4 v0, 0x0

    const/high16 v1, 0x90000

    .line 1
    invoke-direct {p0, v1, v0}, Lorg/objectweb/asm/f;-><init>(ILorg/objectweb/asm/f;)V

    .line 2
    iput p2, p0, Lorg/objectweb/asm/g;->c:I

    if-nez p1, :cond_0

    .line 3
    new-instance p1, Lorg/objectweb/asm/a0;

    invoke-direct {p1, p0}, Lorg/objectweb/asm/a0;-><init>(Lorg/objectweb/asm/g;)V

    goto :goto_0

    :cond_0
    new-instance v0, Lorg/objectweb/asm/a0;

    invoke-direct {v0, p0, p1}, Lorg/objectweb/asm/a0;-><init>(Lorg/objectweb/asm/g;Lorg/objectweb/asm/e;)V

    move-object p1, v0

    :goto_0
    iput-object p1, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    and-int/lit8 p1, p2, 0x2

    if-eqz p1, :cond_1

    const/4 p1, 0x4

    .line 4
    iput p1, p0, Lorg/objectweb/asm/g;->I:I

    return-void

    :cond_1
    const/4 p1, 0x1

    and-int/2addr p2, p1

    if-eqz p2, :cond_2

    .line 5
    iput p1, p0, Lorg/objectweb/asm/g;->I:I

    return-void

    :cond_2
    const/4 p1, 0x0

    .line 6
    iput p1, p0, Lorg/objectweb/asm/g;->I:I

    return-void
.end method

.method private G([BZ)[B
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Lorg/objectweb/asm/g;->p()[Lorg/objectweb/asm/c;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    iput-object v1, p0, Lorg/objectweb/asm/g;->k:Lorg/objectweb/asm/n;

    .line 8
    iput-object v1, p0, Lorg/objectweb/asm/g;->l:Lorg/objectweb/asm/n;

    .line 10
    iput-object v1, p0, Lorg/objectweb/asm/g;->m:Lorg/objectweb/asm/t;

    .line 12
    iput-object v1, p0, Lorg/objectweb/asm/g;->n:Lorg/objectweb/asm/t;

    .line 14
    iput-object v1, p0, Lorg/objectweb/asm/g;->v:Lorg/objectweb/asm/b;

    .line 16
    iput-object v1, p0, Lorg/objectweb/asm/g;->w:Lorg/objectweb/asm/b;

    .line 18
    iput-object v1, p0, Lorg/objectweb/asm/g;->x:Lorg/objectweb/asm/b;

    .line 20
    iput-object v1, p0, Lorg/objectweb/asm/g;->y:Lorg/objectweb/asm/b;

    .line 22
    iput-object v1, p0, Lorg/objectweb/asm/g;->z:Lorg/objectweb/asm/v;

    .line 24
    const/4 v2, 0x0

    .line 25
    iput v2, p0, Lorg/objectweb/asm/g;->A:I

    .line 27
    iput v2, p0, Lorg/objectweb/asm/g;->B:I

    .line 29
    iput-object v1, p0, Lorg/objectweb/asm/g;->C:Lorg/objectweb/asm/d;

    .line 31
    iput v2, p0, Lorg/objectweb/asm/g;->D:I

    .line 33
    iput-object v1, p0, Lorg/objectweb/asm/g;->E:Lorg/objectweb/asm/d;

    .line 35
    iput-object v1, p0, Lorg/objectweb/asm/g;->F:Lorg/objectweb/asm/y;

    .line 37
    iput-object v1, p0, Lorg/objectweb/asm/g;->G:Lorg/objectweb/asm/y;

    .line 39
    iput-object v1, p0, Lorg/objectweb/asm/g;->H:Lorg/objectweb/asm/c;

    .line 41
    if-eqz p2, :cond_0

    .line 43
    const/4 v1, 0x3

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    move v1, v2

    .line 46
    :goto_0
    iput v1, p0, Lorg/objectweb/asm/g;->I:I

    .line 48
    new-instance v1, Lorg/objectweb/asm/e;

    .line 50
    invoke-direct {v1, p1, v2, v2}, Lorg/objectweb/asm/e;-><init>([BIZ)V

    .line 53
    if-eqz p2, :cond_1

    .line 55
    const/16 v2, 0x8

    .line 57
    :cond_1
    or-int/lit16 p1, v2, 0x100

    .line 59
    invoke-virtual {v1, p0, v0, p1}, Lorg/objectweb/asm/e;->b(Lorg/objectweb/asm/f;[Lorg/objectweb/asm/c;I)V

    .line 62
    invoke-virtual {p0}, Lorg/objectweb/asm/g;->H()[B

    .line 65
    move-result-object p1

    .line 66
    return-object p1
.end method

.method private p()[Lorg/objectweb/asm/c;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lorg/objectweb/asm/c$a;

    .line 3
    invoke-direct {v0}, Lorg/objectweb/asm/c$a;-><init>()V

    .line 6
    iget-object v1, p0, Lorg/objectweb/asm/g;->H:Lorg/objectweb/asm/c;

    .line 8
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/c$a;->b(Lorg/objectweb/asm/c;)V

    .line 11
    iget-object v1, p0, Lorg/objectweb/asm/g;->k:Lorg/objectweb/asm/n;

    .line 13
    :goto_0
    if-eqz v1, :cond_0

    .line 15
    invoke-virtual {v1, v0}, Lorg/objectweb/asm/n;->e(Lorg/objectweb/asm/c$a;)V

    .line 18
    iget-object v1, v1, Lorg/objectweb/asm/m;->b:Lorg/objectweb/asm/m;

    .line 20
    check-cast v1, Lorg/objectweb/asm/n;

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v1, p0, Lorg/objectweb/asm/g;->m:Lorg/objectweb/asm/t;

    .line 25
    :goto_1
    if-eqz v1, :cond_1

    .line 27
    invoke-virtual {v1, v0}, Lorg/objectweb/asm/t;->I(Lorg/objectweb/asm/c$a;)V

    .line 30
    iget-object v1, v1, Lorg/objectweb/asm/s;->b:Lorg/objectweb/asm/s;

    .line 32
    check-cast v1, Lorg/objectweb/asm/t;

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    iget-object v1, p0, Lorg/objectweb/asm/g;->F:Lorg/objectweb/asm/y;

    .line 37
    :goto_2
    if-eqz v1, :cond_2

    .line 39
    invoke-virtual {v1, v0}, Lorg/objectweb/asm/y;->f(Lorg/objectweb/asm/c$a;)V

    .line 42
    iget-object v1, v1, Lorg/objectweb/asm/x;->b:Lorg/objectweb/asm/x;

    .line 44
    check-cast v1, Lorg/objectweb/asm/y;

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    invoke-virtual {v0}, Lorg/objectweb/asm/c$a;->d()[Lorg/objectweb/asm/c;

    .line 50
    move-result-object v0

    .line 51
    return-object v0
.end method


# virtual methods
.method public A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lorg/objectweb/asm/a0;->x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lorg/objectweb/asm/z;

    .line 6
    move-result-object p1

    .line 7
    iget p1, p1, Lorg/objectweb/asm/z;->a:I

    .line 9
    return p1
.end method

.method public B(Ljava/lang/String;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 3
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/a0;->w(Ljava/lang/String;)Lorg/objectweb/asm/z;

    .line 6
    move-result-object p1

    .line 7
    iget p1, p1, Lorg/objectweb/asm/z;->a:I

    .line 9
    return p1
.end method

.method public C(Ljava/lang/String;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 3
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/a0;->y(Ljava/lang/String;)Lorg/objectweb/asm/z;

    .line 6
    move-result-object p1

    .line 7
    iget p1, p1, Lorg/objectweb/asm/z;->a:I

    .line 9
    return p1
.end method

.method public D(Ljava/lang/String;Ljava/lang/String;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 3
    invoke-virtual {v0, p1, p2}, Lorg/objectweb/asm/a0;->z(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public E(Ljava/lang/String;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 3
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/a0;->B(Ljava/lang/String;)Lorg/objectweb/asm/z;

    .line 6
    move-result-object p1

    .line 7
    iget p1, p1, Lorg/objectweb/asm/z;->a:I

    .line 9
    return p1
.end method

.method public F(Ljava/lang/String;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 3
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public H()[B
    .locals 30

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget v1, v0, Lorg/objectweb/asm/g;->i:I

    .line 5
    const/4 v2, 0x2

    .line 6
    mul-int/2addr v1, v2

    .line 7
    add-int/lit8 v1, v1, 0x18

    .line 9
    iget-object v3, v0, Lorg/objectweb/asm/g;->k:Lorg/objectweb/asm/n;

    .line 11
    const/4 v5, 0x0

    .line 12
    :goto_0
    if-eqz v3, :cond_0

    .line 14
    add-int/lit8 v5, v5, 0x1

    .line 16
    invoke-virtual {v3}, Lorg/objectweb/asm/n;->f()I

    .line 19
    move-result v6

    .line 20
    add-int/2addr v1, v6

    .line 21
    iget-object v3, v3, Lorg/objectweb/asm/m;->b:Lorg/objectweb/asm/m;

    .line 23
    check-cast v3, Lorg/objectweb/asm/n;

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v3, v0, Lorg/objectweb/asm/g;->m:Lorg/objectweb/asm/t;

    .line 28
    const/4 v6, 0x0

    .line 29
    :goto_1
    if-eqz v3, :cond_1

    .line 31
    add-int/lit8 v6, v6, 0x1

    .line 33
    invoke-virtual {v3}, Lorg/objectweb/asm/t;->L()I

    .line 36
    move-result v7

    .line 37
    add-int/2addr v1, v7

    .line 38
    iget-object v3, v3, Lorg/objectweb/asm/s;->b:Lorg/objectweb/asm/s;

    .line 40
    check-cast v3, Lorg/objectweb/asm/t;

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    iget-object v3, v0, Lorg/objectweb/asm/g;->p:Lorg/objectweb/asm/d;

    .line 45
    const-string v7, "InnerClasses"

    .line 47
    if-eqz v3, :cond_2

    .line 49
    iget v3, v3, Lorg/objectweb/asm/d;->b:I

    .line 51
    add-int/lit8 v3, v3, 0x8

    .line 53
    add-int/2addr v1, v3

    .line 54
    iget-object v3, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 56
    invoke-virtual {v3, v7}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 59
    const/4 v3, 0x1

    .line 60
    goto :goto_2

    .line 61
    :cond_2
    const/4 v3, 0x0

    .line 62
    :goto_2
    iget v8, v0, Lorg/objectweb/asm/g;->q:I

    .line 64
    const-string v9, "EnclosingMethod"

    .line 66
    if-eqz v8, :cond_3

    .line 68
    add-int/lit8 v3, v3, 0x1

    .line 70
    add-int/lit8 v1, v1, 0xa

    .line 72
    iget-object v8, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 74
    invoke-virtual {v8, v9}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 77
    :cond_3
    iget v8, v0, Lorg/objectweb/asm/g;->f:I

    .line 79
    const/16 v10, 0x1000

    .line 81
    and-int/2addr v8, v10

    .line 82
    const-string v11, "Synthetic"

    .line 84
    const/16 v12, 0x31

    .line 86
    const v13, 0xffff

    .line 89
    if-eqz v8, :cond_4

    .line 91
    iget v8, v0, Lorg/objectweb/asm/g;->d:I

    .line 93
    and-int/2addr v8, v13

    .line 94
    if-ge v8, v12, :cond_4

    .line 96
    add-int/lit8 v3, v3, 0x1

    .line 98
    add-int/lit8 v1, v1, 0x6

    .line 100
    iget-object v8, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 102
    invoke-virtual {v8, v11}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 105
    :cond_4
    iget v8, v0, Lorg/objectweb/asm/g;->s:I

    .line 107
    const-string v14, "Signature"

    .line 109
    if-eqz v8, :cond_5

    .line 111
    add-int/lit8 v3, v3, 0x1

    .line 113
    add-int/lit8 v1, v1, 0x8

    .line 115
    iget-object v8, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 117
    invoke-virtual {v8, v14}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 120
    :cond_5
    iget v8, v0, Lorg/objectweb/asm/g;->t:I

    .line 122
    const-string v15, "SourceFile"

    .line 124
    if-eqz v8, :cond_6

    .line 126
    add-int/lit8 v3, v3, 0x1

    .line 128
    add-int/lit8 v1, v1, 0x8

    .line 130
    iget-object v8, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 132
    invoke-virtual {v8, v15}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 135
    :cond_6
    iget-object v8, v0, Lorg/objectweb/asm/g;->u:Lorg/objectweb/asm/d;

    .line 137
    move/from16 v16, v2

    .line 139
    const-string v2, "SourceDebugExtension"

    .line 141
    if-eqz v8, :cond_7

    .line 143
    add-int/lit8 v3, v3, 0x1

    .line 145
    iget v8, v8, Lorg/objectweb/asm/d;->b:I

    .line 147
    add-int/lit8 v8, v8, 0x6

    .line 149
    add-int/2addr v1, v8

    .line 150
    iget-object v8, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 152
    invoke-virtual {v8, v2}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 155
    :cond_7
    iget v8, v0, Lorg/objectweb/asm/g;->f:I

    .line 157
    const/high16 v17, 0x20000

    .line 159
    and-int v8, v8, v17

    .line 161
    const-string v10, "Deprecated"

    .line 163
    if-eqz v8, :cond_8

    .line 165
    add-int/lit8 v3, v3, 0x1

    .line 167
    add-int/lit8 v1, v1, 0x6

    .line 169
    iget-object v8, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 171
    invoke-virtual {v8, v10}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 174
    :cond_8
    iget-object v8, v0, Lorg/objectweb/asm/g;->v:Lorg/objectweb/asm/b;

    .line 176
    if-eqz v8, :cond_9

    .line 178
    add-int/lit8 v3, v3, 0x1

    .line 180
    const-string v4, "RuntimeVisibleAnnotations"

    .line 182
    invoke-virtual {v8, v4}, Lorg/objectweb/asm/b;->f(Ljava/lang/String;)I

    .line 185
    move-result v4

    .line 186
    add-int/2addr v1, v4

    .line 187
    :cond_9
    iget-object v4, v0, Lorg/objectweb/asm/g;->w:Lorg/objectweb/asm/b;

    .line 189
    if-eqz v4, :cond_a

    .line 191
    add-int/lit8 v3, v3, 0x1

    .line 193
    const-string v8, "RuntimeInvisibleAnnotations"

    .line 195
    invoke-virtual {v4, v8}, Lorg/objectweb/asm/b;->f(Ljava/lang/String;)I

    .line 198
    move-result v4

    .line 199
    add-int/2addr v1, v4

    .line 200
    :cond_a
    iget-object v4, v0, Lorg/objectweb/asm/g;->x:Lorg/objectweb/asm/b;

    .line 202
    if-eqz v4, :cond_b

    .line 204
    add-int/lit8 v3, v3, 0x1

    .line 206
    const-string v8, "RuntimeVisibleTypeAnnotations"

    .line 208
    invoke-virtual {v4, v8}, Lorg/objectweb/asm/b;->f(Ljava/lang/String;)I

    .line 211
    move-result v4

    .line 212
    add-int/2addr v1, v4

    .line 213
    :cond_b
    iget-object v4, v0, Lorg/objectweb/asm/g;->y:Lorg/objectweb/asm/b;

    .line 215
    if-eqz v4, :cond_c

    .line 217
    add-int/lit8 v3, v3, 0x1

    .line 219
    const-string v8, "RuntimeInvisibleTypeAnnotations"

    .line 221
    invoke-virtual {v4, v8}, Lorg/objectweb/asm/b;->f(Ljava/lang/String;)I

    .line 224
    move-result v4

    .line 225
    add-int/2addr v1, v4

    .line 226
    :cond_c
    iget-object v4, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 228
    invoke-virtual {v4}, Lorg/objectweb/asm/a0;->L()I

    .line 231
    move-result v4

    .line 232
    if-lez v4, :cond_d

    .line 234
    add-int/lit8 v3, v3, 0x1

    .line 236
    iget-object v4, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 238
    invoke-virtual {v4}, Lorg/objectweb/asm/a0;->L()I

    .line 241
    move-result v4

    .line 242
    add-int/2addr v1, v4

    .line 243
    :cond_d
    iget-object v4, v0, Lorg/objectweb/asm/g;->z:Lorg/objectweb/asm/v;

    .line 245
    if-eqz v4, :cond_e

    .line 247
    invoke-virtual {v4}, Lorg/objectweb/asm/v;->j()I

    .line 250
    move-result v4

    .line 251
    add-int/2addr v3, v4

    .line 252
    iget-object v4, v0, Lorg/objectweb/asm/g;->z:Lorg/objectweb/asm/v;

    .line 254
    invoke-virtual {v4}, Lorg/objectweb/asm/v;->i()I

    .line 257
    move-result v4

    .line 258
    add-int/2addr v1, v4

    .line 259
    :cond_e
    iget v4, v0, Lorg/objectweb/asm/g;->A:I

    .line 261
    const-string v8, "NestHost"

    .line 263
    if-eqz v4, :cond_f

    .line 265
    add-int/lit8 v3, v3, 0x1

    .line 267
    add-int/lit8 v1, v1, 0x8

    .line 269
    iget-object v4, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 271
    invoke-virtual {v4, v8}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 274
    :cond_f
    iget-object v4, v0, Lorg/objectweb/asm/g;->C:Lorg/objectweb/asm/d;

    .line 276
    const-string v12, "NestMembers"

    .line 278
    if-eqz v4, :cond_10

    .line 280
    add-int/lit8 v3, v3, 0x1

    .line 282
    iget v4, v4, Lorg/objectweb/asm/d;->b:I

    .line 284
    add-int/lit8 v4, v4, 0x8

    .line 286
    add-int/2addr v1, v4

    .line 287
    iget-object v4, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 289
    invoke-virtual {v4, v12}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 292
    :cond_10
    iget-object v4, v0, Lorg/objectweb/asm/g;->E:Lorg/objectweb/asm/d;

    .line 294
    const-string v13, "PermittedSubclasses"

    .line 296
    if-eqz v4, :cond_11

    .line 298
    add-int/lit8 v3, v3, 0x1

    .line 300
    iget v4, v4, Lorg/objectweb/asm/d;->b:I

    .line 302
    add-int/lit8 v4, v4, 0x8

    .line 304
    add-int/2addr v1, v4

    .line 305
    iget-object v4, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 307
    invoke-virtual {v4, v13}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 310
    :cond_11
    iget v4, v0, Lorg/objectweb/asm/g;->f:I

    .line 312
    const/high16 v19, 0x10000

    .line 314
    and-int v4, v4, v19

    .line 316
    move/from16 v20, v1

    .line 318
    const-string v1, "Record"

    .line 320
    if-nez v4, :cond_13

    .line 322
    iget-object v4, v0, Lorg/objectweb/asm/g;->F:Lorg/objectweb/asm/y;

    .line 324
    if-eqz v4, :cond_12

    .line 326
    goto :goto_3

    .line 327
    :cond_12
    move/from16 v22, v20

    .line 329
    const/16 v21, 0x0

    .line 331
    move/from16 v20, v3

    .line 333
    const/4 v3, 0x0

    .line 334
    goto :goto_5

    .line 335
    :cond_13
    :goto_3
    iget-object v4, v0, Lorg/objectweb/asm/g;->F:Lorg/objectweb/asm/y;

    .line 337
    const/16 v21, 0x0

    .line 339
    const/16 v22, 0x0

    .line 341
    :goto_4
    if-eqz v4, :cond_14

    .line 343
    add-int/lit8 v22, v22, 0x1

    .line 345
    invoke-virtual {v4}, Lorg/objectweb/asm/y;->g()I

    .line 348
    move-result v23

    .line 349
    add-int v21, v21, v23

    .line 351
    iget-object v4, v4, Lorg/objectweb/asm/x;->b:Lorg/objectweb/asm/x;

    .line 353
    check-cast v4, Lorg/objectweb/asm/y;

    .line 355
    goto :goto_4

    .line 356
    :cond_14
    add-int/lit8 v3, v3, 0x1

    .line 358
    add-int/lit8 v4, v21, 0x8

    .line 360
    add-int v4, v4, v20

    .line 362
    move/from16 v20, v3

    .line 364
    iget-object v3, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 366
    invoke-virtual {v3, v1}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 369
    move/from16 v3, v22

    .line 371
    move/from16 v22, v4

    .line 373
    :goto_5
    iget-object v4, v0, Lorg/objectweb/asm/g;->H:Lorg/objectweb/asm/c;

    .line 375
    if-eqz v4, :cond_15

    .line 377
    invoke-virtual {v4}, Lorg/objectweb/asm/c;->d()I

    .line 380
    move-result v4

    .line 381
    add-int v4, v20, v4

    .line 383
    move/from16 v20, v4

    .line 385
    iget-object v4, v0, Lorg/objectweb/asm/g;->H:Lorg/objectweb/asm/c;

    .line 387
    move/from16 v23, v3

    .line 389
    iget-object v3, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 391
    invoke-virtual {v4, v3}, Lorg/objectweb/asm/c;->a(Lorg/objectweb/asm/a0;)I

    .line 394
    move-result v3

    .line 395
    add-int v4, v22, v3

    .line 397
    move/from16 v3, v20

    .line 399
    move/from16 v20, v4

    .line 401
    goto :goto_6

    .line 402
    :cond_15
    move/from16 v23, v3

    .line 404
    move/from16 v3, v20

    .line 406
    move/from16 v20, v22

    .line 408
    :goto_6
    iget-object v4, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 410
    invoke-virtual {v4}, Lorg/objectweb/asm/a0;->Q()I

    .line 413
    move-result v4

    .line 414
    add-int v4, v20, v4

    .line 416
    move-object/from16 v20, v1

    .line 418
    iget-object v1, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 420
    invoke-virtual {v1}, Lorg/objectweb/asm/a0;->P()I

    .line 423
    move-result v1

    .line 424
    move-object/from16 v22, v13

    .line 426
    const v13, 0xffff

    .line 429
    if-gt v1, v13, :cond_29

    .line 431
    new-instance v1, Lorg/objectweb/asm/d;

    .line 433
    invoke-direct {v1, v4}, Lorg/objectweb/asm/d;-><init>(I)V

    .line 436
    const v4, -0x35014542    # -8346975.0f

    .line 439
    invoke-virtual {v1, v4}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 442
    iget v4, v0, Lorg/objectweb/asm/g;->d:I

    .line 444
    invoke-virtual {v1, v4}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 447
    iget-object v4, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 449
    invoke-virtual {v4, v1}, Lorg/objectweb/asm/a0;->e0(Lorg/objectweb/asm/d;)V

    .line 452
    iget v4, v0, Lorg/objectweb/asm/g;->d:I

    .line 454
    and-int/2addr v4, v13

    .line 455
    const/16 v13, 0x31

    .line 457
    if-ge v4, v13, :cond_16

    .line 459
    const/16 v4, 0x1000

    .line 461
    goto :goto_7

    .line 462
    :cond_16
    const/4 v4, 0x0

    .line 463
    :goto_7
    iget v13, v0, Lorg/objectweb/asm/g;->f:I

    .line 465
    not-int v4, v4

    .line 466
    and-int/2addr v4, v13

    .line 467
    invoke-virtual {v1, v4}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 470
    iget v4, v0, Lorg/objectweb/asm/g;->g:I

    .line 472
    invoke-virtual {v1, v4}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 475
    iget v4, v0, Lorg/objectweb/asm/g;->h:I

    .line 477
    invoke-virtual {v1, v4}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 480
    iget v4, v0, Lorg/objectweb/asm/g;->i:I

    .line 482
    invoke-virtual {v1, v4}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 485
    const/4 v4, 0x0

    .line 486
    :goto_8
    iget v13, v0, Lorg/objectweb/asm/g;->i:I

    .line 488
    if-ge v4, v13, :cond_17

    .line 490
    iget-object v13, v0, Lorg/objectweb/asm/g;->j:[I

    .line 492
    aget v13, v13, v4

    .line 494
    invoke-virtual {v1, v13}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 497
    add-int/lit8 v4, v4, 0x1

    .line 499
    goto :goto_8

    .line 500
    :cond_17
    invoke-virtual {v1, v5}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 503
    iget-object v4, v0, Lorg/objectweb/asm/g;->k:Lorg/objectweb/asm/n;

    .line 505
    :goto_9
    if-eqz v4, :cond_18

    .line 507
    invoke-virtual {v4, v1}, Lorg/objectweb/asm/n;->g(Lorg/objectweb/asm/d;)V

    .line 510
    iget-object v4, v4, Lorg/objectweb/asm/m;->b:Lorg/objectweb/asm/m;

    .line 512
    check-cast v4, Lorg/objectweb/asm/n;

    .line 514
    goto :goto_9

    .line 515
    :cond_18
    invoke-virtual {v1, v6}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 518
    iget-object v4, v0, Lorg/objectweb/asm/g;->m:Lorg/objectweb/asm/t;

    .line 520
    const/4 v5, 0x0

    .line 521
    const/4 v6, 0x0

    .line 522
    :goto_a
    if-eqz v4, :cond_19

    .line 524
    invoke-virtual {v4}, Lorg/objectweb/asm/t;->O()Z

    .line 527
    move-result v13

    .line 528
    or-int/2addr v5, v13

    .line 529
    invoke-virtual {v4}, Lorg/objectweb/asm/t;->N()Z

    .line 532
    move-result v13

    .line 533
    or-int/2addr v6, v13

    .line 534
    invoke-virtual {v4, v1}, Lorg/objectweb/asm/t;->S(Lorg/objectweb/asm/d;)V

    .line 537
    iget-object v4, v4, Lorg/objectweb/asm/s;->b:Lorg/objectweb/asm/s;

    .line 539
    check-cast v4, Lorg/objectweb/asm/t;

    .line 541
    goto :goto_a

    .line 542
    :cond_19
    invoke-virtual {v1, v3}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 545
    iget-object v3, v0, Lorg/objectweb/asm/g;->p:Lorg/objectweb/asm/d;

    .line 547
    if-eqz v3, :cond_1a

    .line 549
    iget-object v3, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 551
    invoke-virtual {v3, v7}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 554
    move-result v3

    .line 555
    invoke-virtual {v1, v3}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 558
    iget-object v3, v0, Lorg/objectweb/asm/g;->p:Lorg/objectweb/asm/d;

    .line 560
    iget v3, v3, Lorg/objectweb/asm/d;->b:I

    .line 562
    add-int/lit8 v3, v3, 0x2

    .line 564
    invoke-virtual {v1, v3}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 567
    iget v3, v0, Lorg/objectweb/asm/g;->o:I

    .line 569
    invoke-virtual {v1, v3}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 572
    iget-object v3, v0, Lorg/objectweb/asm/g;->p:Lorg/objectweb/asm/d;

    .line 574
    iget-object v4, v3, Lorg/objectweb/asm/d;->a:[B

    .line 576
    iget v3, v3, Lorg/objectweb/asm/d;->b:I

    .line 578
    const/4 v7, 0x0

    .line 579
    invoke-virtual {v1, v4, v7, v3}, Lorg/objectweb/asm/d;->h([BII)Lorg/objectweb/asm/d;

    .line 582
    :cond_1a
    iget v3, v0, Lorg/objectweb/asm/g;->q:I

    .line 584
    if-eqz v3, :cond_1b

    .line 586
    iget-object v3, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 588
    invoke-virtual {v3, v9}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 591
    move-result v3

    .line 592
    invoke-virtual {v1, v3}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 595
    const/4 v3, 0x4

    .line 596
    invoke-virtual {v1, v3}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 599
    iget v3, v0, Lorg/objectweb/asm/g;->q:I

    .line 601
    invoke-virtual {v1, v3}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 604
    iget v3, v0, Lorg/objectweb/asm/g;->r:I

    .line 606
    invoke-virtual {v1, v3}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 609
    :cond_1b
    iget v3, v0, Lorg/objectweb/asm/g;->f:I

    .line 611
    const/16 v4, 0x1000

    .line 613
    and-int/2addr v3, v4

    .line 614
    if-eqz v3, :cond_1c

    .line 616
    iget v3, v0, Lorg/objectweb/asm/g;->d:I

    .line 618
    const v18, 0xffff

    .line 621
    and-int v3, v3, v18

    .line 623
    const/16 v13, 0x31

    .line 625
    if-ge v3, v13, :cond_1c

    .line 627
    iget-object v3, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 629
    invoke-virtual {v3, v11}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 632
    move-result v3

    .line 633
    invoke-virtual {v1, v3}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 636
    const/4 v7, 0x0

    .line 637
    invoke-virtual {v1, v7}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 640
    :cond_1c
    iget v3, v0, Lorg/objectweb/asm/g;->s:I

    .line 642
    if-eqz v3, :cond_1d

    .line 644
    iget-object v3, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 646
    invoke-virtual {v3, v14}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 649
    move-result v3

    .line 650
    invoke-virtual {v1, v3}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 653
    move/from16 v3, v16

    .line 655
    invoke-virtual {v1, v3}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 658
    iget v4, v0, Lorg/objectweb/asm/g;->s:I

    .line 660
    invoke-virtual {v1, v4}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 663
    goto :goto_b

    .line 664
    :cond_1d
    move/from16 v3, v16

    .line 666
    :goto_b
    iget v4, v0, Lorg/objectweb/asm/g;->t:I

    .line 668
    if-eqz v4, :cond_1e

    .line 670
    iget-object v4, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 672
    invoke-virtual {v4, v15}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 675
    move-result v4

    .line 676
    invoke-virtual {v1, v4}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 679
    invoke-virtual {v1, v3}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 682
    iget v3, v0, Lorg/objectweb/asm/g;->t:I

    .line 684
    invoke-virtual {v1, v3}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 687
    :cond_1e
    iget-object v3, v0, Lorg/objectweb/asm/g;->u:Lorg/objectweb/asm/d;

    .line 689
    if-eqz v3, :cond_1f

    .line 691
    iget v3, v3, Lorg/objectweb/asm/d;->b:I

    .line 693
    iget-object v4, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 695
    invoke-virtual {v4, v2}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 698
    move-result v2

    .line 699
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 702
    invoke-virtual {v1, v3}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 705
    iget-object v2, v0, Lorg/objectweb/asm/g;->u:Lorg/objectweb/asm/d;

    .line 707
    iget-object v2, v2, Lorg/objectweb/asm/d;->a:[B

    .line 709
    const/4 v7, 0x0

    .line 710
    invoke-virtual {v1, v2, v7, v3}, Lorg/objectweb/asm/d;->h([BII)Lorg/objectweb/asm/d;

    .line 713
    goto :goto_c

    .line 714
    :cond_1f
    const/4 v7, 0x0

    .line 715
    :goto_c
    iget v2, v0, Lorg/objectweb/asm/g;->f:I

    .line 717
    and-int v2, v2, v17

    .line 719
    if-eqz v2, :cond_20

    .line 721
    iget-object v2, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 723
    invoke-virtual {v2, v10}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 726
    move-result v2

    .line 727
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 730
    invoke-virtual {v1, v7}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 733
    :cond_20
    iget-object v2, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 735
    iget-object v3, v0, Lorg/objectweb/asm/g;->v:Lorg/objectweb/asm/b;

    .line 737
    iget-object v4, v0, Lorg/objectweb/asm/g;->w:Lorg/objectweb/asm/b;

    .line 739
    iget-object v7, v0, Lorg/objectweb/asm/g;->x:Lorg/objectweb/asm/b;

    .line 741
    iget-object v9, v0, Lorg/objectweb/asm/g;->y:Lorg/objectweb/asm/b;

    .line 743
    move-object/from16 v29, v1

    .line 745
    move-object/from16 v24, v2

    .line 747
    move-object/from16 v25, v3

    .line 749
    move-object/from16 v26, v4

    .line 751
    move-object/from16 v27, v7

    .line 753
    move-object/from16 v28, v9

    .line 755
    invoke-static/range {v24 .. v29}, Lorg/objectweb/asm/b;->l(Lorg/objectweb/asm/a0;Lorg/objectweb/asm/b;Lorg/objectweb/asm/b;Lorg/objectweb/asm/b;Lorg/objectweb/asm/b;Lorg/objectweb/asm/d;)V

    .line 758
    iget-object v2, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 760
    invoke-virtual {v2, v1}, Lorg/objectweb/asm/a0;->d0(Lorg/objectweb/asm/d;)V

    .line 763
    iget-object v2, v0, Lorg/objectweb/asm/g;->z:Lorg/objectweb/asm/v;

    .line 765
    if-eqz v2, :cond_21

    .line 767
    invoke-virtual {v2, v1}, Lorg/objectweb/asm/v;->k(Lorg/objectweb/asm/d;)V

    .line 770
    :cond_21
    iget v2, v0, Lorg/objectweb/asm/g;->A:I

    .line 772
    if-eqz v2, :cond_22

    .line 774
    iget-object v2, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 776
    invoke-virtual {v2, v8}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 779
    move-result v2

    .line 780
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 783
    const/4 v3, 0x2

    .line 784
    invoke-virtual {v1, v3}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 787
    iget v2, v0, Lorg/objectweb/asm/g;->A:I

    .line 789
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 792
    :cond_22
    iget-object v2, v0, Lorg/objectweb/asm/g;->C:Lorg/objectweb/asm/d;

    .line 794
    if-eqz v2, :cond_23

    .line 796
    iget-object v2, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 798
    invoke-virtual {v2, v12}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 801
    move-result v2

    .line 802
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 805
    iget-object v2, v0, Lorg/objectweb/asm/g;->C:Lorg/objectweb/asm/d;

    .line 807
    iget v2, v2, Lorg/objectweb/asm/d;->b:I

    .line 809
    const/16 v16, 0x2

    .line 811
    add-int/lit8 v2, v2, 0x2

    .line 813
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 816
    iget v2, v0, Lorg/objectweb/asm/g;->B:I

    .line 818
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 821
    iget-object v2, v0, Lorg/objectweb/asm/g;->C:Lorg/objectweb/asm/d;

    .line 823
    iget-object v3, v2, Lorg/objectweb/asm/d;->a:[B

    .line 825
    iget v2, v2, Lorg/objectweb/asm/d;->b:I

    .line 827
    const/4 v7, 0x0

    .line 828
    invoke-virtual {v1, v3, v7, v2}, Lorg/objectweb/asm/d;->h([BII)Lorg/objectweb/asm/d;

    .line 831
    :cond_23
    iget-object v2, v0, Lorg/objectweb/asm/g;->E:Lorg/objectweb/asm/d;

    .line 833
    if-eqz v2, :cond_24

    .line 835
    iget-object v2, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 837
    move-object/from16 v3, v22

    .line 839
    invoke-virtual {v2, v3}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 842
    move-result v2

    .line 843
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 846
    iget-object v2, v0, Lorg/objectweb/asm/g;->E:Lorg/objectweb/asm/d;

    .line 848
    iget v2, v2, Lorg/objectweb/asm/d;->b:I

    .line 850
    const/16 v16, 0x2

    .line 852
    add-int/lit8 v2, v2, 0x2

    .line 854
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 857
    iget v2, v0, Lorg/objectweb/asm/g;->D:I

    .line 859
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 862
    iget-object v2, v0, Lorg/objectweb/asm/g;->E:Lorg/objectweb/asm/d;

    .line 864
    iget-object v3, v2, Lorg/objectweb/asm/d;->a:[B

    .line 866
    iget v2, v2, Lorg/objectweb/asm/d;->b:I

    .line 868
    const/4 v7, 0x0

    .line 869
    invoke-virtual {v1, v3, v7, v2}, Lorg/objectweb/asm/d;->h([BII)Lorg/objectweb/asm/d;

    .line 872
    :cond_24
    iget v2, v0, Lorg/objectweb/asm/g;->f:I

    .line 874
    and-int v2, v2, v19

    .line 876
    if-nez v2, :cond_25

    .line 878
    iget-object v2, v0, Lorg/objectweb/asm/g;->F:Lorg/objectweb/asm/y;

    .line 880
    if-eqz v2, :cond_26

    .line 882
    :cond_25
    iget-object v2, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 884
    move-object/from16 v3, v20

    .line 886
    invoke-virtual {v2, v3}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 889
    move-result v2

    .line 890
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 893
    const/16 v16, 0x2

    .line 895
    add-int/lit8 v2, v21, 0x2

    .line 897
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->i(I)Lorg/objectweb/asm/d;

    .line 900
    move/from16 v2, v23

    .line 902
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 905
    iget-object v2, v0, Lorg/objectweb/asm/g;->F:Lorg/objectweb/asm/y;

    .line 907
    :goto_d
    if-eqz v2, :cond_26

    .line 909
    invoke-virtual {v2, v1}, Lorg/objectweb/asm/y;->h(Lorg/objectweb/asm/d;)V

    .line 912
    iget-object v2, v2, Lorg/objectweb/asm/x;->b:Lorg/objectweb/asm/x;

    .line 914
    check-cast v2, Lorg/objectweb/asm/y;

    .line 916
    goto :goto_d

    .line 917
    :cond_26
    iget-object v2, v0, Lorg/objectweb/asm/g;->H:Lorg/objectweb/asm/c;

    .line 919
    if-eqz v2, :cond_27

    .line 921
    iget-object v3, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 923
    invoke-virtual {v2, v3, v1}, Lorg/objectweb/asm/c;->i(Lorg/objectweb/asm/a0;Lorg/objectweb/asm/d;)V

    .line 926
    :cond_27
    if-eqz v6, :cond_28

    .line 928
    iget-object v1, v1, Lorg/objectweb/asm/d;->a:[B

    .line 930
    invoke-direct {v0, v1, v5}, Lorg/objectweb/asm/g;->G([BZ)[B

    .line 933
    move-result-object v1

    .line 934
    return-object v1

    .line 935
    :cond_28
    iget-object v1, v1, Lorg/objectweb/asm/d;->a:[B

    .line 937
    return-object v1

    .line 938
    :cond_29
    new-instance v2, Lorg/objectweb/asm/ClassTooLargeException;

    .line 940
    iget-object v3, v0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 942
    invoke-virtual {v3}, Lorg/objectweb/asm/a0;->O()Ljava/lang/String;

    .line 945
    move-result-object v3

    .line 946
    invoke-direct {v2, v3, v1}, Lorg/objectweb/asm/ClassTooLargeException;-><init>(Ljava/lang/String;I)V

    .line 949
    throw v2
.end method

.method public final a(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Lorg/objectweb/asm/g;->d:I

    .line 3
    iput p2, p0, Lorg/objectweb/asm/g;->f:I

    .line 5
    iget-object p2, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 7
    const v0, 0xffff

    .line 10
    and-int/2addr p1, v0

    .line 11
    invoke-virtual {p2, p1, p3}, Lorg/objectweb/asm/a0;->f0(ILjava/lang/String;)I

    .line 14
    move-result p2

    .line 15
    iput p2, p0, Lorg/objectweb/asm/g;->g:I

    .line 17
    if-eqz p4, :cond_0

    .line 19
    iget-object p2, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 21
    invoke-virtual {p2, p4}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 24
    move-result p2

    .line 25
    iput p2, p0, Lorg/objectweb/asm/g;->s:I

    .line 27
    :cond_0
    const/4 p2, 0x0

    .line 28
    if-nez p5, :cond_1

    .line 30
    move p3, p2

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget-object p3, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 34
    invoke-virtual {p3, p5}, Lorg/objectweb/asm/a0;->e(Ljava/lang/String;)Lorg/objectweb/asm/z;

    .line 37
    move-result-object p3

    .line 38
    iget p3, p3, Lorg/objectweb/asm/z;->a:I

    .line 40
    :goto_0
    iput p3, p0, Lorg/objectweb/asm/g;->h:I

    .line 42
    if-eqz p6, :cond_2

    .line 44
    array-length p3, p6

    .line 45
    if-lez p3, :cond_2

    .line 47
    array-length p3, p6

    .line 48
    iput p3, p0, Lorg/objectweb/asm/g;->i:I

    .line 50
    new-array p3, p3, [I

    .line 52
    iput-object p3, p0, Lorg/objectweb/asm/g;->j:[I

    .line 54
    :goto_1
    iget p3, p0, Lorg/objectweb/asm/g;->i:I

    .line 56
    if-ge p2, p3, :cond_2

    .line 58
    iget-object p3, p0, Lorg/objectweb/asm/g;->j:[I

    .line 60
    iget-object p4, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 62
    aget-object p5, p6, p2

    .line 64
    invoke-virtual {p4, p5}, Lorg/objectweb/asm/a0;->e(Ljava/lang/String;)Lorg/objectweb/asm/z;

    .line 67
    move-result-object p4

    .line 68
    iget p4, p4, Lorg/objectweb/asm/z;->a:I

    .line 70
    aput p4, p3, p2

    .line 72
    add-int/lit8 p2, p2, 0x1

    .line 74
    goto :goto_1

    .line 75
    :cond_2
    iget p2, p0, Lorg/objectweb/asm/g;->I:I

    .line 77
    const/4 p3, 0x1

    .line 78
    if-ne p2, p3, :cond_3

    .line 80
    const/16 p2, 0x33

    .line 82
    if-lt p1, p2, :cond_3

    .line 84
    const/4 p1, 0x2

    .line 85
    iput p1, p0, Lorg/objectweb/asm/g;->I:I

    .line 87
    :cond_3
    return-void
.end method

.method public final b(Ljava/lang/String;Z)Lorg/objectweb/asm/a;
    .locals 1

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    iget-object p2, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 5
    iget-object v0, p0, Lorg/objectweb/asm/g;->v:Lorg/objectweb/asm/b;

    .line 7
    invoke-static {p2, p1, v0}, Lorg/objectweb/asm/b;->j(Lorg/objectweb/asm/a0;Ljava/lang/String;Lorg/objectweb/asm/b;)Lorg/objectweb/asm/b;

    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lorg/objectweb/asm/g;->v:Lorg/objectweb/asm/b;

    .line 13
    return-object p1

    .line 14
    :cond_0
    iget-object p2, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 16
    iget-object v0, p0, Lorg/objectweb/asm/g;->w:Lorg/objectweb/asm/b;

    .line 18
    invoke-static {p2, p1, v0}, Lorg/objectweb/asm/b;->j(Lorg/objectweb/asm/a0;Ljava/lang/String;Lorg/objectweb/asm/b;)Lorg/objectweb/asm/b;

    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lorg/objectweb/asm/g;->w:Lorg/objectweb/asm/b;

    .line 24
    return-object p1
.end method

.method public final c(Lorg/objectweb/asm/c;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/g;->H:Lorg/objectweb/asm/c;

    .line 3
    iput-object v0, p1, Lorg/objectweb/asm/c;->c:Lorg/objectweb/asm/c;

    .line 5
    iput-object p1, p0, Lorg/objectweb/asm/g;->H:Lorg/objectweb/asm/c;

    .line 7
    return-void
.end method

.method public final d()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public final e(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lorg/objectweb/asm/m;
    .locals 7

    .prologue
    .line 1
    new-instance v0, Lorg/objectweb/asm/n;

    .line 3
    iget-object v1, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 5
    move v2, p1

    .line 6
    move-object v3, p2

    .line 7
    move-object v4, p3

    .line 8
    move-object v5, p4

    .line 9
    move-object v6, p5

    .line 10
    invoke-direct/range {v0 .. v6}, Lorg/objectweb/asm/n;-><init>(Lorg/objectweb/asm/a0;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 13
    iget-object p1, p0, Lorg/objectweb/asm/g;->k:Lorg/objectweb/asm/n;

    .line 15
    if-nez p1, :cond_0

    .line 17
    iput-object v0, p0, Lorg/objectweb/asm/g;->k:Lorg/objectweb/asm/n;

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p1, p0, Lorg/objectweb/asm/g;->l:Lorg/objectweb/asm/n;

    .line 22
    iput-object v0, p1, Lorg/objectweb/asm/m;->b:Lorg/objectweb/asm/m;

    .line 24
    :goto_0
    iput-object v0, p0, Lorg/objectweb/asm/g;->l:Lorg/objectweb/asm/n;

    .line 26
    return-object v0
.end method

.method public final f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/g;->p:Lorg/objectweb/asm/d;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Lorg/objectweb/asm/d;

    .line 7
    invoke-direct {v0}, Lorg/objectweb/asm/d;-><init>()V

    .line 10
    iput-object v0, p0, Lorg/objectweb/asm/g;->p:Lorg/objectweb/asm/d;

    .line 12
    :cond_0
    iget-object v0, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 14
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/a0;->e(Ljava/lang/String;)Lorg/objectweb/asm/z;

    .line 17
    move-result-object p1

    .line 18
    iget v0, p1, Lorg/objectweb/asm/z;->g:I

    .line 20
    if-nez v0, :cond_3

    .line 22
    iget v0, p0, Lorg/objectweb/asm/g;->o:I

    .line 24
    add-int/lit8 v0, v0, 0x1

    .line 26
    iput v0, p0, Lorg/objectweb/asm/g;->o:I

    .line 28
    iget-object v0, p0, Lorg/objectweb/asm/g;->p:Lorg/objectweb/asm/d;

    .line 30
    iget v1, p1, Lorg/objectweb/asm/z;->a:I

    .line 32
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 35
    iget-object v0, p0, Lorg/objectweb/asm/g;->p:Lorg/objectweb/asm/d;

    .line 37
    const/4 v1, 0x0

    .line 38
    if-nez p2, :cond_1

    .line 40
    move p2, v1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iget-object v2, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 44
    invoke-virtual {v2, p2}, Lorg/objectweb/asm/a0;->e(Ljava/lang/String;)Lorg/objectweb/asm/z;

    .line 47
    move-result-object p2

    .line 48
    iget p2, p2, Lorg/objectweb/asm/z;->a:I

    .line 50
    :goto_0
    invoke-virtual {v0, p2}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 53
    iget-object p2, p0, Lorg/objectweb/asm/g;->p:Lorg/objectweb/asm/d;

    .line 55
    if-nez p3, :cond_2

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    iget-object v0, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 60
    invoke-virtual {v0, p3}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 63
    move-result v1

    .line 64
    :goto_1
    invoke-virtual {p2, v1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 67
    iget-object p2, p0, Lorg/objectweb/asm/g;->p:Lorg/objectweb/asm/d;

    .line 69
    invoke-virtual {p2, p4}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 72
    iget p2, p0, Lorg/objectweb/asm/g;->o:I

    .line 74
    iput p2, p1, Lorg/objectweb/asm/z;->g:I

    .line 76
    :cond_3
    return-void
.end method

.method public final g(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lorg/objectweb/asm/s;
    .locals 8

    .prologue
    .line 1
    new-instance v0, Lorg/objectweb/asm/t;

    .line 3
    iget-object v1, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 5
    iget v7, p0, Lorg/objectweb/asm/g;->I:I

    .line 7
    move v2, p1

    .line 8
    move-object v3, p2

    .line 9
    move-object v4, p3

    .line 10
    move-object v5, p4

    .line 11
    move-object v6, p5

    .line 12
    invoke-direct/range {v0 .. v7}, Lorg/objectweb/asm/t;-><init>(Lorg/objectweb/asm/a0;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;I)V

    .line 15
    iget-object p1, p0, Lorg/objectweb/asm/g;->m:Lorg/objectweb/asm/t;

    .line 17
    if-nez p1, :cond_0

    .line 19
    iput-object v0, p0, Lorg/objectweb/asm/g;->m:Lorg/objectweb/asm/t;

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p0, Lorg/objectweb/asm/g;->n:Lorg/objectweb/asm/t;

    .line 24
    iput-object v0, p1, Lorg/objectweb/asm/s;->b:Lorg/objectweb/asm/s;

    .line 26
    :goto_0
    iput-object v0, p0, Lorg/objectweb/asm/g;->n:Lorg/objectweb/asm/t;

    .line 28
    return-object v0
.end method

.method public final h(Ljava/lang/String;ILjava/lang/String;)Lorg/objectweb/asm/u;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lorg/objectweb/asm/v;

    .line 3
    iget-object v1, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 5
    invoke-virtual {v1, p1}, Lorg/objectweb/asm/a0;->y(Ljava/lang/String;)Lorg/objectweb/asm/z;

    .line 8
    move-result-object p1

    .line 9
    iget p1, p1, Lorg/objectweb/asm/z;->a:I

    .line 11
    if-nez p3, :cond_0

    .line 13
    const/4 p3, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v2, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 17
    invoke-virtual {v2, p3}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 20
    move-result p3

    .line 21
    :goto_0
    invoke-direct {v0, v1, p1, p2, p3}, Lorg/objectweb/asm/v;-><init>(Lorg/objectweb/asm/a0;III)V

    .line 24
    iput-object v0, p0, Lorg/objectweb/asm/g;->z:Lorg/objectweb/asm/v;

    .line 26
    return-object v0
.end method

.method public final i(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 3
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/a0;->e(Ljava/lang/String;)Lorg/objectweb/asm/z;

    .line 6
    move-result-object p1

    .line 7
    iget p1, p1, Lorg/objectweb/asm/z;->a:I

    .line 9
    iput p1, p0, Lorg/objectweb/asm/g;->A:I

    .line 11
    return-void
.end method

.method public final j(Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/g;->C:Lorg/objectweb/asm/d;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Lorg/objectweb/asm/d;

    .line 7
    invoke-direct {v0}, Lorg/objectweb/asm/d;-><init>()V

    .line 10
    iput-object v0, p0, Lorg/objectweb/asm/g;->C:Lorg/objectweb/asm/d;

    .line 12
    :cond_0
    iget v0, p0, Lorg/objectweb/asm/g;->B:I

    .line 14
    add-int/lit8 v0, v0, 0x1

    .line 16
    iput v0, p0, Lorg/objectweb/asm/g;->B:I

    .line 18
    iget-object v0, p0, Lorg/objectweb/asm/g;->C:Lorg/objectweb/asm/d;

    .line 20
    iget-object v1, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 22
    invoke-virtual {v1, p1}, Lorg/objectweb/asm/a0;->e(Ljava/lang/String;)Lorg/objectweb/asm/z;

    .line 25
    move-result-object p1

    .line 26
    iget p1, p1, Lorg/objectweb/asm/z;->a:I

    .line 28
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 31
    return-void
.end method

.method public final k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 3
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/a0;->e(Ljava/lang/String;)Lorg/objectweb/asm/z;

    .line 6
    move-result-object p1

    .line 7
    iget p1, p1, Lorg/objectweb/asm/z;->a:I

    .line 9
    iput p1, p0, Lorg/objectweb/asm/g;->q:I

    .line 11
    if-eqz p2, :cond_0

    .line 13
    if-eqz p3, :cond_0

    .line 15
    iget-object p1, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 17
    invoke-virtual {p1, p2, p3}, Lorg/objectweb/asm/a0;->z(Ljava/lang/String;Ljava/lang/String;)I

    .line 20
    move-result p1

    .line 21
    iput p1, p0, Lorg/objectweb/asm/g;->r:I

    .line 23
    :cond_0
    return-void
.end method

.method public final l(Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/g;->E:Lorg/objectweb/asm/d;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Lorg/objectweb/asm/d;

    .line 7
    invoke-direct {v0}, Lorg/objectweb/asm/d;-><init>()V

    .line 10
    iput-object v0, p0, Lorg/objectweb/asm/g;->E:Lorg/objectweb/asm/d;

    .line 12
    :cond_0
    iget v0, p0, Lorg/objectweb/asm/g;->D:I

    .line 14
    add-int/lit8 v0, v0, 0x1

    .line 16
    iput v0, p0, Lorg/objectweb/asm/g;->D:I

    .line 18
    iget-object v0, p0, Lorg/objectweb/asm/g;->E:Lorg/objectweb/asm/d;

    .line 20
    iget-object v1, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 22
    invoke-virtual {v1, p1}, Lorg/objectweb/asm/a0;->e(Ljava/lang/String;)Lorg/objectweb/asm/z;

    .line 25
    move-result-object p1

    .line 26
    iget p1, p1, Lorg/objectweb/asm/z;->a:I

    .line 28
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/d;->k(I)Lorg/objectweb/asm/d;

    .line 31
    return-void
.end method

.method public final m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lorg/objectweb/asm/x;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lorg/objectweb/asm/y;

    .line 3
    iget-object v1, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 5
    invoke-direct {v0, v1, p1, p2, p3}, Lorg/objectweb/asm/y;-><init>(Lorg/objectweb/asm/a0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    iget-object p1, p0, Lorg/objectweb/asm/g;->F:Lorg/objectweb/asm/y;

    .line 10
    if-nez p1, :cond_0

    .line 12
    iput-object v0, p0, Lorg/objectweb/asm/g;->F:Lorg/objectweb/asm/y;

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object p1, p0, Lorg/objectweb/asm/g;->G:Lorg/objectweb/asm/y;

    .line 17
    iput-object v0, p1, Lorg/objectweb/asm/x;->b:Lorg/objectweb/asm/x;

    .line 19
    :goto_0
    iput-object v0, p0, Lorg/objectweb/asm/g;->G:Lorg/objectweb/asm/y;

    .line 21
    return-object v0
.end method

.method public final n(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object v0, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 5
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/a0;->D(Ljava/lang/String;)I

    .line 8
    move-result p1

    .line 9
    iput p1, p0, Lorg/objectweb/asm/g;->t:I

    .line 11
    :cond_0
    if-eqz p2, :cond_1

    .line 13
    new-instance p1, Lorg/objectweb/asm/d;

    .line 15
    invoke-direct {p1}, Lorg/objectweb/asm/d;-><init>()V

    .line 18
    const/4 v0, 0x0

    .line 19
    const v1, 0x7fffffff

    .line 22
    invoke-virtual {p1, p2, v0, v1}, Lorg/objectweb/asm/d;->a(Ljava/lang/String;II)Lorg/objectweb/asm/d;

    .line 25
    iput-object p1, p0, Lorg/objectweb/asm/g;->u:Lorg/objectweb/asm/d;

    .line 27
    :cond_1
    return-void
.end method

.method public final o(ILorg/objectweb/asm/c0;Ljava/lang/String;Z)Lorg/objectweb/asm/a;
    .locals 1

    .prologue
    .line 1
    if-eqz p4, :cond_0

    .line 3
    iget-object p4, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 5
    iget-object v0, p0, Lorg/objectweb/asm/g;->x:Lorg/objectweb/asm/b;

    .line 7
    invoke-static {p4, p1, p2, p3, v0}, Lorg/objectweb/asm/b;->i(Lorg/objectweb/asm/a0;ILorg/objectweb/asm/c0;Ljava/lang/String;Lorg/objectweb/asm/b;)Lorg/objectweb/asm/b;

    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lorg/objectweb/asm/g;->x:Lorg/objectweb/asm/b;

    .line 13
    return-object p1

    .line 14
    :cond_0
    iget-object p4, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 16
    iget-object v0, p0, Lorg/objectweb/asm/g;->y:Lorg/objectweb/asm/b;

    .line 18
    invoke-static {p4, p1, p2, p3, v0}, Lorg/objectweb/asm/b;->i(Lorg/objectweb/asm/a0;ILorg/objectweb/asm/c0;Ljava/lang/String;Lorg/objectweb/asm/b;)Lorg/objectweb/asm/b;

    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lorg/objectweb/asm/g;->y:Lorg/objectweb/asm/b;

    .line 24
    return-object p1
.end method

.method protected q()Ljava/lang/ClassLoader;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method protected r(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/objectweb/asm/g;->q()Ljava/lang/ClassLoader;

    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0x2e

    .line 7
    const/16 v2, 0x2f

    .line 9
    :try_start_0
    invoke-virtual {p1, v2, v1}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 12
    move-result-object v3

    .line 13
    const/4 v4, 0x0

    .line 14
    invoke-static {v3, v4, v0}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    .line 17
    move-result-object v3
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_1

    .line 18
    :try_start_1
    invoke-virtual {p2, v2, v1}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 21
    move-result-object v5

    .line 22
    invoke-static {v5, v4, v0}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    .line 25
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    .line 26
    invoke-virtual {v3, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_0

    .line 32
    return-object p1

    .line 33
    :cond_0
    invoke-virtual {v0, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_1

    .line 39
    return-object p2

    .line 40
    :cond_1
    invoke-virtual {v3}, Ljava/lang/Class;->isInterface()Z

    .line 43
    move-result p1

    .line 44
    if-nez p1, :cond_3

    .line 46
    invoke-virtual {v0}, Ljava/lang/Class;->isInterface()Z

    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_2

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    invoke-virtual {v3}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v3, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_2

    .line 63
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1, v1, v2}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 70
    move-result-object p1

    .line 71
    return-object p1

    .line 72
    :cond_3
    :goto_0
    const-string p1, "java/lang/Object"

    .line 74
    return-object p1

    .line 75
    :catch_0
    move-exception p1

    .line 76
    new-instance v0, Ljava/lang/TypeNotPresentException;

    .line 78
    invoke-direct {v0, p2, p1}, Ljava/lang/TypeNotPresentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 81
    throw v0

    .line 82
    :catch_1
    move-exception p2

    .line 83
    new-instance v0, Ljava/lang/TypeNotPresentException;

    .line 85
    invoke-direct {v0, p1, p2}, Ljava/lang/TypeNotPresentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 88
    throw v0
.end method

.method public s(I)Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lorg/objectweb/asm/g;->c:I

    .line 3
    and-int/2addr v0, p1

    .line 4
    if-ne v0, p1, :cond_0

    .line 6
    const/4 p1, 0x1

    .line 7
    return p1

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    return p1
.end method

.method public t(Ljava/lang/String;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 3
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/a0;->e(Ljava/lang/String;)Lorg/objectweb/asm/z;

    .line 6
    move-result-object p1

    .line 7
    iget p1, p1, Lorg/objectweb/asm/z;->a:I

    .line 9
    return p1
.end method

.method public u(Ljava/lang/Object;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 3
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/a0;->d(Ljava/lang/Object;)Lorg/objectweb/asm/z;

    .line 6
    move-result-object p1

    .line 7
    iget p1, p1, Lorg/objectweb/asm/z;->a:I

    .line 9
    return p1
.end method

.method public varargs v(Ljava/lang/String;Ljava/lang/String;Lorg/objectweb/asm/p;[Ljava/lang/Object;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lorg/objectweb/asm/a0;->g(Ljava/lang/String;Ljava/lang/String;Lorg/objectweb/asm/p;[Ljava/lang/Object;)Lorg/objectweb/asm/z;

    .line 6
    move-result-object p1

    .line 7
    iget p1, p1, Lorg/objectweb/asm/z;->a:I

    .line 9
    return p1
.end method

.method public w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lorg/objectweb/asm/a0;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lorg/objectweb/asm/z;

    .line 6
    move-result-object p1

    .line 7
    iget p1, p1, Lorg/objectweb/asm/z;->a:I

    .line 9
    return p1
.end method

.method public x(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)I
    .locals 7
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x9

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    :goto_0
    move-object v1, p0

    .line 7
    move v2, p1

    .line 8
    move-object v3, p2

    .line 9
    move-object v4, p3

    .line 10
    move-object v5, p4

    .line 11
    move v6, v0

    .line 12
    goto :goto_1

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    goto :goto_0

    .line 15
    :goto_1
    invoke-virtual/range {v1 .. v6}, Lorg/objectweb/asm/g;->y(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)I

    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public y(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)I
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 3
    move v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move v5, p5

    .line 8
    invoke-virtual/range {v0 .. v5}, Lorg/objectweb/asm/a0;->u(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lorg/objectweb/asm/z;

    .line 11
    move-result-object p1

    .line 12
    iget p1, p1, Lorg/objectweb/asm/z;->a:I

    .line 14
    return p1
.end method

.method public varargs z(Ljava/lang/String;Ljava/lang/String;Lorg/objectweb/asm/p;[Ljava/lang/Object;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/g;->e:Lorg/objectweb/asm/a0;

    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lorg/objectweb/asm/a0;->o(Ljava/lang/String;Ljava/lang/String;Lorg/objectweb/asm/p;[Ljava/lang/Object;)Lorg/objectweb/asm/z;

    .line 6
    move-result-object p1

    .line 7
    iget p1, p1, Lorg/objectweb/asm/z;->a:I

    .line 9
    return p1
.end method
