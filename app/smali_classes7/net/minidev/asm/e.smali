.class public Lnet/minidev/asm/e;
.super Ljava/lang/Object;
.source "BeansAccessBuilder.java"


# static fields
.field private static j:Ljava/lang/String;


# instance fields
.field final a:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field final b:[Lnet/minidev/asm/b;

.field final c:Lnet/minidev/asm/i;

.field final d:Ljava/lang/String;

.field final e:Ljava/lang/String;

.field final f:Ljava/lang/String;

.field final g:Ljava/lang/String;

.field final h:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/reflect/Method;",
            ">;"
        }
    .end annotation
.end field

.field i:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "+",
            "Ljava/lang/Exception;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-class v0, Lnet/minidev/asm/d;

    .line 3
    invoke-static {v0}, Lorg/objectweb/asm/b0;->o(Ljava/lang/Class;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lnet/minidev/asm/e;->j:Ljava/lang/String;

    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;[Lnet/minidev/asm/b;Lnet/minidev/asm/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;[",
            "Lnet/minidev/asm/b;",
            "Lnet/minidev/asm/i;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 9
    iput-object v0, p0, Lnet/minidev/asm/e;->h:Ljava/util/HashMap;

    .line 11
    const-class v0, Ljava/lang/NoSuchFieldException;

    .line 13
    iput-object v0, p0, Lnet/minidev/asm/e;->i:Ljava/lang/Class;

    .line 15
    iput-object p1, p0, Lnet/minidev/asm/e;->a:Ljava/lang/Class;

    .line 17
    iput-object p2, p0, Lnet/minidev/asm/e;->b:[Lnet/minidev/asm/b;

    .line 19
    iput-object p3, p0, Lnet/minidev/asm/e;->c:Lnet/minidev/asm/i;

    .line 21
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lnet/minidev/asm/e;->d:Ljava/lang/String;

    .line 27
    const-string p2, "java."

    .line 29
    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 32
    move-result p2

    .line 33
    const-string p3, "AccAccess"

    .line 35
    if-eqz p2, :cond_0

    .line 37
    const-string p2, "net.minidev.asm."

    .line 39
    invoke-static {p2, p1, p3}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 42
    move-result-object p2

    .line 43
    iput-object p2, p0, Lnet/minidev/asm/e;->e:Ljava/lang/String;

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-virtual {p1, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    move-result-object p2

    .line 50
    iput-object p2, p0, Lnet/minidev/asm/e;->e:Ljava/lang/String;

    .line 52
    :goto_0
    iget-object p2, p0, Lnet/minidev/asm/e;->e:Ljava/lang/String;

    .line 54
    const/16 p3, 0x2e

    .line 56
    const/16 v0, 0x2f

    .line 58
    invoke-virtual {p2, p3, v0}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 61
    move-result-object p2

    .line 62
    iput-object p2, p0, Lnet/minidev/asm/e;->f:Ljava/lang/String;

    .line 64
    invoke-virtual {p1, p3, v0}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 67
    move-result-object p1

    .line 68
    iput-object p1, p0, Lnet/minidev/asm/e;->g:Ljava/lang/String;

    .line 70
    return-void
.end method

.method private d([BLjava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private e(Lorg/objectweb/asm/s;IILorg/objectweb/asm/r;)V
    .locals 4

    .prologue
    .line 1
    const/16 v0, 0x15

    .line 3
    invoke-virtual {p1, v0, p2}, Lorg/objectweb/asm/s;->F(II)V

    .line 6
    if-nez p3, :cond_0

    .line 8
    const/16 p2, 0x9a

    .line 10
    invoke-virtual {p1, p2, p4}, Lorg/objectweb/asm/s;->n(ILorg/objectweb/asm/r;)V

    .line 13
    return-void

    .line 14
    :cond_0
    const/4 p2, 0x1

    .line 15
    const/4 v0, 0x4

    .line 16
    const/16 v1, 0xa0

    .line 18
    if-ne p3, p2, :cond_1

    .line 20
    invoke-virtual {p1, v0}, Lorg/objectweb/asm/s;->j(I)V

    .line 23
    invoke-virtual {p1, v1, p4}, Lorg/objectweb/asm/s;->n(ILorg/objectweb/asm/r;)V

    .line 26
    return-void

    .line 27
    :cond_1
    const/4 p2, 0x2

    .line 28
    const/4 v2, 0x5

    .line 29
    if-ne p3, p2, :cond_2

    .line 31
    invoke-virtual {p1, v2}, Lorg/objectweb/asm/s;->j(I)V

    .line 34
    invoke-virtual {p1, v1, p4}, Lorg/objectweb/asm/s;->n(ILorg/objectweb/asm/r;)V

    .line 37
    return-void

    .line 38
    :cond_2
    const/4 p2, 0x3

    .line 39
    const/4 v3, 0x6

    .line 40
    if-ne p3, p2, :cond_3

    .line 42
    invoke-virtual {p1, v3}, Lorg/objectweb/asm/s;->j(I)V

    .line 45
    invoke-virtual {p1, v1, p4}, Lorg/objectweb/asm/s;->n(ILorg/objectweb/asm/r;)V

    .line 48
    return-void

    .line 49
    :cond_3
    if-ne p3, v0, :cond_4

    .line 51
    const/4 p2, 0x7

    .line 52
    invoke-virtual {p1, p2}, Lorg/objectweb/asm/s;->j(I)V

    .line 55
    invoke-virtual {p1, v1, p4}, Lorg/objectweb/asm/s;->n(ILorg/objectweb/asm/r;)V

    .line 58
    return-void

    .line 59
    :cond_4
    if-ne p3, v2, :cond_5

    .line 61
    const/16 p2, 0x8

    .line 63
    invoke-virtual {p1, p2}, Lorg/objectweb/asm/s;->j(I)V

    .line 66
    invoke-virtual {p1, v1, p4}, Lorg/objectweb/asm/s;->n(ILorg/objectweb/asm/r;)V

    .line 69
    return-void

    .line 70
    :cond_5
    if-lt p3, v3, :cond_6

    .line 72
    const/16 p2, 0x10

    .line 74
    invoke-virtual {p1, p2, p3}, Lorg/objectweb/asm/s;->l(II)V

    .line 77
    invoke-virtual {p1, v1, p4}, Lorg/objectweb/asm/s;->n(ILorg/objectweb/asm/r;)V

    .line 80
    return-void

    .line 81
    :cond_6
    new-instance p1, Ljava/lang/RuntimeException;

    .line 83
    const-string p2, "non supported negative values"

    .line 85
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 88
    throw p1
.end method

.method private f(Lorg/objectweb/asm/s;Lnet/minidev/asm/b;)V
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v7, p2

    .line 7
    const/16 v8, 0x19

    .line 9
    const/4 v9, 0x1

    .line 10
    invoke-virtual {v1, v8, v9}, Lorg/objectweb/asm/s;->F(II)V

    .line 13
    iget-object v2, v0, Lnet/minidev/asm/e;->g:Ljava/lang/String;

    .line 15
    const/16 v10, 0xc0

    .line 17
    invoke-virtual {v1, v10, v2}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 20
    const/4 v11, 0x3

    .line 21
    invoke-virtual {v1, v8, v11}, Lorg/objectweb/asm/s;->F(II)V

    .line 24
    invoke-virtual {v7}, Lnet/minidev/asm/b;->d()Ljava/lang/Class;

    .line 27
    move-result-object v2

    .line 28
    invoke-static {v2}, Lorg/objectweb/asm/b0;->B(Ljava/lang/Class;)Lorg/objectweb/asm/b0;

    .line 31
    move-result-object v12

    .line 32
    invoke-virtual {v7}, Lnet/minidev/asm/b;->d()Ljava/lang/Class;

    .line 35
    move-result-object v2

    .line 36
    invoke-static {v2}, Lorg/objectweb/asm/b0;->o(Ljava/lang/Class;)Ljava/lang/String;

    .line 39
    move-result-object v13

    .line 40
    iget-object v3, v0, Lnet/minidev/asm/e;->h:Ljava/util/HashMap;

    .line 42
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    move-result-object v3

    .line 46
    check-cast v3, Ljava/lang/reflect/Method;

    .line 48
    if-eqz v3, :cond_0

    .line 50
    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getDeclaringClass()Ljava/lang/Class;

    .line 53
    move-result-object v2

    .line 54
    invoke-static {v2}, Lorg/objectweb/asm/b0;->o(Ljava/lang/Class;)Ljava/lang/String;

    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 61
    move-result-object v4

    .line 62
    invoke-static {v3}, Lorg/objectweb/asm/b0;->p(Ljava/lang/reflect/Method;)Ljava/lang/String;

    .line 65
    move-result-object v5

    .line 66
    move-object v3, v2

    .line 67
    const/16 v2, 0xb8

    .line 69
    const/4 v6, 0x0

    .line 70
    invoke-virtual/range {v1 .. v6}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 73
    goto/16 :goto_0

    .line 75
    :cond_0
    invoke-virtual {v7}, Lnet/minidev/asm/b;->e()Z

    .line 78
    move-result v3

    .line 79
    const/16 v14, 0x3a

    .line 81
    const/16 v4, 0xc6

    .line 83
    if-eqz v3, :cond_1

    .line 85
    new-instance v15, Lorg/objectweb/asm/r;

    .line 87
    invoke-direct {v15}, Lorg/objectweb/asm/r;-><init>()V

    .line 90
    invoke-virtual {v1, v4, v15}, Lorg/objectweb/asm/s;->n(ILorg/objectweb/asm/r;)V

    .line 93
    invoke-virtual {v1, v8, v11}, Lorg/objectweb/asm/s;->F(II)V

    .line 96
    const-string v3, "java/lang/Object"

    .line 98
    const-string v4, "toString"

    .line 100
    const/16 v2, 0xb6

    .line 102
    const-string v5, "()Ljava/lang/String;"

    .line 104
    const/4 v6, 0x0

    .line 105
    invoke-virtual/range {v1 .. v6}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 108
    const-string v1, "(Ljava/lang/String;)L"

    .line 110
    const-string v2, ";"

    .line 112
    invoke-static {v1, v13, v2}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 115
    move-result-object v5

    .line 116
    const/16 v2, 0xb8

    .line 118
    const-string v4, "valueOf"

    .line 120
    move-object/from16 v1, p1

    .line 122
    move-object v3, v13

    .line 123
    invoke-virtual/range {v1 .. v6}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 126
    invoke-virtual {v1, v14, v11}, Lorg/objectweb/asm/s;->F(II)V

    .line 129
    invoke-virtual {v1, v15}, Lorg/objectweb/asm/s;->o(Lorg/objectweb/asm/r;)V

    .line 132
    const/4 v3, 0x0

    .line 133
    const/4 v4, 0x0

    .line 134
    const/4 v2, 0x3

    .line 135
    const/4 v5, 0x0

    .line 136
    const/4 v6, 0x0

    .line 137
    invoke-virtual/range {v1 .. v6}, Lorg/objectweb/asm/s;->h(II[Ljava/lang/Object;I[Ljava/lang/Object;)V

    .line 140
    invoke-virtual {v1, v8, v9}, Lorg/objectweb/asm/s;->F(II)V

    .line 143
    iget-object v2, v0, Lnet/minidev/asm/e;->g:Ljava/lang/String;

    .line 145
    invoke-virtual {v1, v10, v2}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 148
    invoke-virtual {v1, v8, v11}, Lorg/objectweb/asm/s;->F(II)V

    .line 151
    invoke-virtual {v1, v10, v13}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 154
    goto :goto_0

    .line 155
    :cond_1
    const-class v3, Ljava/lang/String;

    .line 157
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 160
    move-result v2

    .line 161
    if-eqz v2, :cond_2

    .line 163
    new-instance v15, Lorg/objectweb/asm/r;

    .line 165
    invoke-direct {v15}, Lorg/objectweb/asm/r;-><init>()V

    .line 168
    invoke-virtual {v1, v4, v15}, Lorg/objectweb/asm/s;->n(ILorg/objectweb/asm/r;)V

    .line 171
    invoke-virtual {v1, v8, v11}, Lorg/objectweb/asm/s;->F(II)V

    .line 174
    const-string v3, "java/lang/Object"

    .line 176
    const-string v4, "toString"

    .line 178
    const/16 v2, 0xb6

    .line 180
    const-string v5, "()Ljava/lang/String;"

    .line 182
    const/4 v6, 0x0

    .line 183
    invoke-virtual/range {v1 .. v6}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 186
    invoke-virtual {v1, v14, v11}, Lorg/objectweb/asm/s;->F(II)V

    .line 189
    invoke-virtual {v1, v15}, Lorg/objectweb/asm/s;->o(Lorg/objectweb/asm/r;)V

    .line 192
    const/4 v3, 0x0

    .line 193
    const/4 v4, 0x0

    .line 194
    const/4 v2, 0x3

    .line 195
    const/4 v5, 0x0

    .line 196
    const/4 v6, 0x0

    .line 197
    invoke-virtual/range {v1 .. v6}, Lorg/objectweb/asm/s;->h(II[Ljava/lang/Object;I[Ljava/lang/Object;)V

    .line 200
    invoke-virtual {v1, v8, v9}, Lorg/objectweb/asm/s;->F(II)V

    .line 203
    iget-object v2, v0, Lnet/minidev/asm/e;->g:Ljava/lang/String;

    .line 205
    invoke-virtual {v1, v10, v2}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 208
    invoke-virtual {v1, v8, v11}, Lorg/objectweb/asm/s;->F(II)V

    .line 211
    invoke-virtual {v1, v10, v13}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 214
    goto :goto_0

    .line 215
    :cond_2
    invoke-virtual {v1, v10, v13}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 218
    :goto_0
    invoke-virtual {v7}, Lnet/minidev/asm/b;->f()Z

    .line 221
    move-result v2

    .line 222
    if-nez v2, :cond_4

    .line 224
    iget-object v2, v7, Lnet/minidev/asm/b;->b:Ljava/lang/reflect/Method;

    .line 226
    if-nez v2, :cond_3

    .line 228
    goto :goto_1

    .line 229
    :cond_3
    invoke-static {v2}, Lorg/objectweb/asm/b0;->p(Ljava/lang/reflect/Method;)Ljava/lang/String;

    .line 232
    move-result-object v5

    .line 233
    iget-object v3, v0, Lnet/minidev/asm/e;->g:Ljava/lang/String;

    .line 235
    iget-object v2, v7, Lnet/minidev/asm/b;->b:Ljava/lang/reflect/Method;

    .line 237
    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 240
    move-result-object v4

    .line 241
    const/4 v6, 0x0

    .line 242
    const/16 v2, 0xb6

    .line 244
    invoke-virtual/range {v1 .. v6}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 247
    goto :goto_2

    .line 248
    :cond_4
    :goto_1
    iget-object v2, v0, Lnet/minidev/asm/e;->g:Ljava/lang/String;

    .line 250
    invoke-virtual {v7}, Lnet/minidev/asm/b;->c()Ljava/lang/String;

    .line 253
    move-result-object v3

    .line 254
    invoke-virtual {v12}, Lorg/objectweb/asm/b0;->j()Ljava/lang/String;

    .line 257
    move-result-object v4

    .line 258
    const/16 v5, 0xb5

    .line 260
    invoke-virtual {v1, v5, v2, v3, v4}, Lorg/objectweb/asm/s;->g(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 263
    :goto_2
    const/16 v2, 0xb1

    .line 265
    invoke-virtual {v1, v2}, Lorg/objectweb/asm/s;->j(I)V

    .line 268
    return-void
.end method

.method private g(Lorg/objectweb/asm/s;Ljava/lang/Class;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/objectweb/asm/s;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p2}, Lorg/objectweb/asm/b0;->o(Ljava/lang/Class;)Ljava/lang/String;

    .line 4
    move-result-object v6

    .line 5
    const/16 v1, 0xbb

    .line 7
    invoke-virtual {p1, v1, v6}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 10
    const/16 v1, 0x59

    .line 12
    invoke-virtual {p1, v1}, Lorg/objectweb/asm/s;->j(I)V

    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    const-string v2, "mapping "

    .line 19
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    iget-object v2, p0, Lnet/minidev/asm/e;->d:Ljava/lang/String;

    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    const-string v2, " failed to map field:"

    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {p1, v1}, Lorg/objectweb/asm/s;->p(Ljava/lang/Object;)V

    .line 39
    const/16 v1, 0x15

    .line 41
    const/4 v2, 0x2

    .line 42
    invoke-virtual {p1, v1, v2}, Lorg/objectweb/asm/s;->F(II)V

    .line 45
    const-string v4, "(I)Ljava/lang/String;"

    .line 47
    const/4 v5, 0x0

    .line 48
    const/16 v1, 0xb8

    .line 50
    const-string v2, "java/lang/Integer"

    .line 52
    const-string v3, "toString"

    .line 54
    move-object v0, p1

    .line 55
    invoke-virtual/range {v0 .. v5}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 58
    const-string v4, "(Ljava/lang/String;)Ljava/lang/String;"

    .line 60
    const/16 v1, 0xb6

    .line 62
    const-string v2, "java/lang/String"

    .line 64
    const-string v3, "concat"

    .line 66
    invoke-virtual/range {v0 .. v5}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 69
    const-string v4, "(Ljava/lang/String;)V"

    .line 71
    const/16 v1, 0xb7

    .line 73
    const-string v3, "<init>"

    .line 75
    move-object v2, v6

    .line 76
    invoke-virtual/range {v0 .. v5}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 79
    const/16 v1, 0xbf

    .line 81
    invoke-virtual {p1, v1}, Lorg/objectweb/asm/s;->j(I)V

    .line 84
    return-void
.end method

.method private h(Lorg/objectweb/asm/s;Ljava/lang/Class;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/objectweb/asm/s;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p2}, Lorg/objectweb/asm/b0;->o(Ljava/lang/Class;)Ljava/lang/String;

    .line 4
    move-result-object v2

    .line 5
    const/16 p2, 0xbb

    .line 7
    invoke-virtual {p1, p2, v2}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 10
    const/16 p2, 0x59

    .line 12
    invoke-virtual {p1, p2}, Lorg/objectweb/asm/s;->j(I)V

    .line 15
    new-instance p2, Ljava/lang/StringBuilder;

    .line 17
    const-string v0, "mapping "

    .line 19
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    iget-object v0, p0, Lnet/minidev/asm/e;->d:Ljava/lang/String;

    .line 24
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    const-string v0, " failed to map field:"

    .line 29
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    move-result-object p2

    .line 36
    invoke-virtual {p1, p2}, Lorg/objectweb/asm/s;->p(Ljava/lang/Object;)V

    .line 39
    const/16 p2, 0x19

    .line 41
    const/4 v0, 0x2

    .line 42
    invoke-virtual {p1, p2, v0}, Lorg/objectweb/asm/s;->F(II)V

    .line 45
    const-string v7, "(Ljava/lang/String;)Ljava/lang/String;"

    .line 47
    const/4 v8, 0x0

    .line 48
    const/16 v4, 0xb6

    .line 50
    const-string v5, "java/lang/String"

    .line 52
    const-string v6, "concat"

    .line 54
    move-object v3, p1

    .line 55
    invoke-virtual/range {v3 .. v8}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 58
    move-object v0, v3

    .line 59
    const-string v4, "(Ljava/lang/String;)V"

    .line 61
    const/4 v5, 0x0

    .line 62
    const/16 v1, 0xb7

    .line 64
    const-string v3, "<init>"

    .line 66
    invoke-virtual/range {v0 .. v5}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 69
    const/16 p1, 0xbf

    .line 71
    invoke-virtual {v0, p1}, Lorg/objectweb/asm/s;->j(I)V

    .line 74
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Class;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    goto :goto_2

    .line 4
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Class;->getMethods()[Ljava/lang/reflect/Method;

    .line 7
    move-result-object p1

    .line 8
    array-length v0, p1

    .line 9
    const/4 v1, 0x0

    .line 10
    move v2, v1

    .line 11
    :goto_0
    if-ge v2, v0, :cond_5

    .line 13
    aget-object v3, p1, v2

    .line 15
    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 18
    move-result v4

    .line 19
    and-int/lit8 v4, v4, 0x8

    .line 21
    if-nez v4, :cond_1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    .line 27
    move-result-object v4

    .line 28
    array-length v5, v4

    .line 29
    const/4 v6, 0x1

    .line 30
    if-eq v5, v6, :cond_2

    .line 32
    goto :goto_1

    .line 33
    :cond_2
    aget-object v4, v4, v1

    .line 35
    const-class v5, Ljava/lang/Object;

    .line 37
    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 40
    move-result v4

    .line 41
    if-nez v4, :cond_3

    .line 43
    goto :goto_1

    .line 44
    :cond_3
    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    .line 47
    move-result-object v4

    .line 48
    sget-object v5, Ljava/lang/Void;->TYPE:Ljava/lang/Class;

    .line 50
    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 53
    move-result v5

    .line 54
    if-eqz v5, :cond_4

    .line 56
    goto :goto_1

    .line 57
    :cond_4
    iget-object v5, p0, Lnet/minidev/asm/e;->h:Ljava/util/HashMap;

    .line 59
    invoke-virtual {v5, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 64
    goto :goto_0

    .line 65
    :cond_5
    :goto_2
    return-void
.end method

.method public b(Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Ljava/lang/Class<",
            "*>;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    goto :goto_1

    .line 4
    :cond_0
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 7
    move-result-object p1

    .line 8
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 14
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/Class;

    .line 20
    invoke-virtual {p0, v0}, Lnet/minidev/asm/e;->a(Ljava/lang/Class;)V

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    :goto_1
    return-void
.end method

.method public c()Ljava/lang/Class;
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Lorg/objectweb/asm/g;

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v8, 0x1

    .line 7
    invoke-direct {v1, v2, v8}, Lorg/objectweb/asm/g;-><init>(Lorg/objectweb/asm/e;I)V

    .line 10
    iget-object v2, v0, Lnet/minidev/asm/e;->b:[Lnet/minidev/asm/b;

    .line 12
    array-length v2, v2

    .line 13
    const/16 v3, 0xa

    .line 15
    const/4 v9, 0x0

    .line 16
    if-le v2, v3, :cond_0

    .line 18
    move v10, v8

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v10, v9

    .line 21
    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 23
    const-string v3, "Lnet/minidev/asm/BeansAccess<L"

    .line 25
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 28
    iget-object v3, v0, Lnet/minidev/asm/e;->g:Ljava/lang/String;

    .line 30
    const-string v4, ";>;"

    .line 32
    invoke-static {v2, v3, v4}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    move-result-object v5

    .line 36
    iget-object v4, v0, Lnet/minidev/asm/e;->f:Ljava/lang/String;

    .line 38
    sget-object v6, Lnet/minidev/asm/e;->j:Ljava/lang/String;

    .line 40
    const/16 v2, 0x32

    .line 42
    const/16 v3, 0x21

    .line 44
    const/4 v7, 0x0

    .line 45
    invoke-virtual/range {v1 .. v7}, Lorg/objectweb/asm/g;->a(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 48
    const-string v3, "<init>"

    .line 50
    const-string v4, "()V"

    .line 52
    const/4 v2, 0x1

    .line 53
    const/4 v5, 0x0

    .line 54
    const/4 v6, 0x0

    .line 55
    invoke-virtual/range {v1 .. v6}, Lorg/objectweb/asm/g;->g(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lorg/objectweb/asm/s;

    .line 58
    move-result-object v11

    .line 59
    const/16 v7, 0x19

    .line 61
    invoke-virtual {v11, v7, v9}, Lorg/objectweb/asm/s;->F(II)V

    .line 64
    sget-object v13, Lnet/minidev/asm/e;->j:Ljava/lang/String;

    .line 66
    const/16 v12, 0xb7

    .line 68
    const-string v14, "<init>"

    .line 70
    const-string v15, "()V"

    .line 72
    const/16 v16, 0x0

    .line 74
    invoke-virtual/range {v11 .. v16}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 77
    const/16 v12, 0xb1

    .line 79
    invoke-virtual {v11, v12}, Lorg/objectweb/asm/s;->j(I)V

    .line 82
    invoke-virtual {v11, v8, v8}, Lorg/objectweb/asm/s;->u(II)V

    .line 85
    const-string v3, "set"

    .line 87
    const-string v4, "(Ljava/lang/Object;ILjava/lang/Object;)V"

    .line 89
    invoke-virtual/range {v1 .. v6}, Lorg/objectweb/asm/g;->g(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lorg/objectweb/asm/s;

    .line 92
    move-result-object v13

    .line 93
    iget-object v2, v0, Lnet/minidev/asm/e;->b:[Lnet/minidev/asm/b;

    .line 95
    array-length v3, v2

    .line 96
    const/16 v11, 0x15

    .line 98
    const/4 v4, 0x2

    .line 99
    const/16 v5, 0xe

    .line 101
    if-nez v3, :cond_1

    .line 103
    goto/16 :goto_4

    .line 105
    :cond_1
    array-length v3, v2

    .line 106
    if-le v3, v5, :cond_4

    .line 108
    invoke-virtual {v13, v11, v4}, Lorg/objectweb/asm/s;->F(II)V

    .line 111
    iget-object v2, v0, Lnet/minidev/asm/e;->b:[Lnet/minidev/asm/b;

    .line 113
    array-length v2, v2

    .line 114
    invoke-static {v2}, Lnet/minidev/asm/a;->i(I)[Lorg/objectweb/asm/r;

    .line 117
    move-result-object v2

    .line 118
    new-instance v3, Lorg/objectweb/asm/r;

    .line 120
    invoke-direct {v3}, Lorg/objectweb/asm/r;-><init>()V

    .line 123
    array-length v6, v2

    .line 124
    sub-int/2addr v6, v8

    .line 125
    invoke-virtual {v13, v9, v6, v3, v2}, Lorg/objectweb/asm/s;->A(IILorg/objectweb/asm/r;[Lorg/objectweb/asm/r;)V

    .line 128
    iget-object v6, v0, Lnet/minidev/asm/e;->b:[Lnet/minidev/asm/b;

    .line 130
    array-length v14, v6

    .line 131
    move v15, v9

    .line 132
    move/from16 v16, v15

    .line 134
    :goto_1
    if-ge v15, v14, :cond_3

    .line 136
    aget-object v5, v6, v15

    .line 138
    add-int/lit8 v17, v16, 0x1

    .line 140
    aget-object v7, v2, v16

    .line 142
    invoke-virtual {v13, v7}, Lorg/objectweb/asm/s;->o(Lorg/objectweb/asm/r;)V

    .line 145
    invoke-virtual {v5}, Lnet/minidev/asm/b;->i()Z

    .line 148
    move-result v7

    .line 149
    if-nez v7, :cond_2

    .line 151
    invoke-virtual {v13, v12}, Lorg/objectweb/asm/s;->j(I)V

    .line 154
    goto :goto_2

    .line 155
    :cond_2
    invoke-direct {v0, v13, v5}, Lnet/minidev/asm/e;->f(Lorg/objectweb/asm/s;Lnet/minidev/asm/b;)V

    .line 158
    :goto_2
    add-int/lit8 v15, v15, 0x1

    .line 160
    move/from16 v16, v17

    .line 162
    const/16 v5, 0xe

    .line 164
    const/16 v7, 0x19

    .line 166
    goto :goto_1

    .line 167
    :cond_3
    invoke-virtual {v13, v3}, Lorg/objectweb/asm/s;->o(Lorg/objectweb/asm/r;)V

    .line 170
    goto :goto_4

    .line 171
    :cond_4
    array-length v2, v2

    .line 172
    invoke-static {v2}, Lnet/minidev/asm/a;->i(I)[Lorg/objectweb/asm/r;

    .line 175
    move-result-object v2

    .line 176
    iget-object v3, v0, Lnet/minidev/asm/e;->b:[Lnet/minidev/asm/b;

    .line 178
    array-length v5, v3

    .line 179
    move v6, v9

    .line 180
    move v7, v6

    .line 181
    :goto_3
    if-ge v6, v5, :cond_5

    .line 183
    aget-object v14, v3, v6

    .line 185
    aget-object v15, v2, v7

    .line 187
    invoke-direct {v0, v13, v4, v7, v15}, Lnet/minidev/asm/e;->e(Lorg/objectweb/asm/s;IILorg/objectweb/asm/r;)V

    .line 190
    invoke-direct {v0, v13, v14}, Lnet/minidev/asm/e;->f(Lorg/objectweb/asm/s;Lnet/minidev/asm/b;)V

    .line 193
    aget-object v14, v2, v7

    .line 195
    invoke-virtual {v13, v14}, Lorg/objectweb/asm/s;->o(Lorg/objectweb/asm/r;)V

    .line 198
    const/4 v15, 0x0

    .line 199
    const/16 v16, 0x0

    .line 201
    const/4 v14, 0x3

    .line 202
    const/16 v17, 0x0

    .line 204
    const/16 v18, 0x0

    .line 206
    invoke-virtual/range {v13 .. v18}, Lorg/objectweb/asm/s;->h(II[Ljava/lang/Object;I[Ljava/lang/Object;)V

    .line 209
    add-int/2addr v7, v8

    .line 210
    add-int/lit8 v6, v6, 0x1

    .line 212
    goto :goto_3

    .line 213
    :cond_5
    :goto_4
    iget-object v2, v0, Lnet/minidev/asm/e;->i:Ljava/lang/Class;

    .line 215
    if-eqz v2, :cond_6

    .line 217
    invoke-direct {v0, v13, v2}, Lnet/minidev/asm/e;->g(Lorg/objectweb/asm/s;Ljava/lang/Class;)V

    .line 220
    goto :goto_5

    .line 221
    :cond_6
    invoke-virtual {v13, v12}, Lorg/objectweb/asm/s;->j(I)V

    .line 224
    :goto_5
    invoke-virtual {v13, v9, v9}, Lorg/objectweb/asm/s;->u(II)V

    .line 227
    const-string v3, "get"

    .line 229
    move v2, v4

    .line 230
    const-string v4, "(Ljava/lang/Object;I)Ljava/lang/Object;"

    .line 232
    move v5, v2

    .line 233
    const/4 v2, 0x1

    .line 234
    move v6, v5

    .line 235
    const/4 v5, 0x0

    .line 236
    move v7, v6

    .line 237
    const/4 v6, 0x0

    .line 238
    const/16 v13, 0xe

    .line 240
    invoke-virtual/range {v1 .. v6}, Lorg/objectweb/asm/g;->g(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lorg/objectweb/asm/s;

    .line 243
    move-result-object v14

    .line 244
    iget-object v2, v0, Lnet/minidev/asm/e;->b:[Lnet/minidev/asm/b;

    .line 246
    array-length v3, v2

    .line 247
    const/16 v4, 0xb4

    .line 249
    const/16 v5, 0xc0

    .line 251
    const/16 v6, 0xb0

    .line 253
    if-nez v3, :cond_7

    .line 255
    const/16 v16, 0x0

    .line 257
    const/16 v17, 0x0

    .line 259
    const/4 v15, 0x3

    .line 260
    const/16 v18, 0x0

    .line 262
    const/16 v19, 0x0

    .line 264
    invoke-virtual/range {v14 .. v19}, Lorg/objectweb/asm/s;->h(II[Ljava/lang/Object;I[Ljava/lang/Object;)V

    .line 267
    goto/16 :goto_d

    .line 269
    :cond_7
    array-length v3, v2

    .line 270
    if-le v3, v13, :cond_c

    .line 272
    invoke-virtual {v14, v11, v7}, Lorg/objectweb/asm/s;->F(II)V

    .line 275
    iget-object v2, v0, Lnet/minidev/asm/e;->b:[Lnet/minidev/asm/b;

    .line 277
    array-length v2, v2

    .line 278
    invoke-static {v2}, Lnet/minidev/asm/a;->i(I)[Lorg/objectweb/asm/r;

    .line 281
    move-result-object v2

    .line 282
    new-instance v3, Lorg/objectweb/asm/r;

    .line 284
    invoke-direct {v3}, Lorg/objectweb/asm/r;-><init>()V

    .line 287
    array-length v11, v2

    .line 288
    sub-int/2addr v11, v8

    .line 289
    invoke-virtual {v14, v9, v11, v3, v2}, Lorg/objectweb/asm/s;->A(IILorg/objectweb/asm/r;[Lorg/objectweb/asm/r;)V

    .line 292
    iget-object v11, v0, Lnet/minidev/asm/e;->b:[Lnet/minidev/asm/b;

    .line 294
    array-length v13, v11

    .line 295
    move v15, v9

    .line 296
    move/from16 v16, v15

    .line 298
    :goto_6
    if-ge v15, v13, :cond_b

    .line 300
    aget-object v12, v11, v15

    .line 302
    add-int/lit8 v20, v16, 0x1

    .line 304
    aget-object v9, v2, v16

    .line 306
    invoke-virtual {v14, v9}, Lorg/objectweb/asm/s;->o(Lorg/objectweb/asm/r;)V

    .line 309
    const/16 v16, 0x0

    .line 311
    const/16 v17, 0x0

    .line 313
    move v9, v15

    .line 314
    const/4 v15, 0x3

    .line 315
    const/16 v18, 0x0

    .line 317
    const/16 v19, 0x0

    .line 319
    invoke-virtual/range {v14 .. v19}, Lorg/objectweb/asm/s;->h(II[Ljava/lang/Object;I[Ljava/lang/Object;)V

    .line 322
    invoke-virtual {v12}, Lnet/minidev/asm/b;->g()Z

    .line 325
    move-result v15

    .line 326
    if-nez v15, :cond_8

    .line 328
    invoke-virtual {v14, v8}, Lorg/objectweb/asm/s;->j(I)V

    .line 331
    invoke-virtual {v14, v6}, Lorg/objectweb/asm/s;->j(I)V

    .line 334
    goto :goto_9

    .line 335
    :cond_8
    const/16 v15, 0x19

    .line 337
    invoke-virtual {v14, v15, v8}, Lorg/objectweb/asm/s;->F(II)V

    .line 340
    iget-object v15, v0, Lnet/minidev/asm/e;->g:Ljava/lang/String;

    .line 342
    invoke-virtual {v14, v5, v15}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 345
    invoke-virtual {v12}, Lnet/minidev/asm/b;->d()Ljava/lang/Class;

    .line 348
    move-result-object v15

    .line 349
    invoke-static {v15}, Lorg/objectweb/asm/b0;->B(Ljava/lang/Class;)Lorg/objectweb/asm/b0;

    .line 352
    move-result-object v15

    .line 353
    invoke-virtual {v12}, Lnet/minidev/asm/b;->f()Z

    .line 356
    move-result v16

    .line 357
    if-nez v16, :cond_9

    .line 359
    iget-object v5, v12, Lnet/minidev/asm/b;->c:Ljava/lang/reflect/Method;

    .line 361
    if-nez v5, :cond_a

    .line 363
    :cond_9
    move-object v5, v15

    .line 364
    goto :goto_7

    .line 365
    :cond_a
    invoke-static {v5}, Lorg/objectweb/asm/b0;->p(Ljava/lang/reflect/Method;)Ljava/lang/String;

    .line 368
    move-result-object v18

    .line 369
    iget-object v5, v0, Lnet/minidev/asm/e;->g:Ljava/lang/String;

    .line 371
    iget-object v12, v12, Lnet/minidev/asm/b;->c:Ljava/lang/reflect/Method;

    .line 373
    invoke-virtual {v12}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 376
    move-result-object v17

    .line 377
    const/16 v19, 0x0

    .line 379
    move-object v12, v15

    .line 380
    const/16 v15, 0xb6

    .line 382
    move-object/from16 v16, v5

    .line 384
    move-object v5, v12

    .line 385
    invoke-virtual/range {v14 .. v19}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 388
    goto :goto_8

    .line 389
    :goto_7
    iget-object v15, v0, Lnet/minidev/asm/e;->g:Ljava/lang/String;

    .line 391
    invoke-virtual {v12}, Lnet/minidev/asm/b;->c()Ljava/lang/String;

    .line 394
    move-result-object v12

    .line 395
    invoke-virtual {v5}, Lorg/objectweb/asm/b0;->j()Ljava/lang/String;

    .line 398
    move-result-object v8

    .line 399
    invoke-virtual {v14, v4, v15, v12, v8}, Lorg/objectweb/asm/s;->g(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 402
    :goto_8
    invoke-static {v14, v5}, Lnet/minidev/asm/a;->b(Lorg/objectweb/asm/s;Lorg/objectweb/asm/b0;)V

    .line 405
    invoke-virtual {v14, v6}, Lorg/objectweb/asm/s;->j(I)V

    .line 408
    :goto_9
    add-int/lit8 v15, v9, 0x1

    .line 410
    move/from16 v16, v20

    .line 412
    const/16 v5, 0xc0

    .line 414
    const/4 v8, 0x1

    .line 415
    const/4 v9, 0x0

    .line 416
    const/16 v12, 0xb1

    .line 418
    goto :goto_6

    .line 419
    :cond_b
    invoke-virtual {v14, v3}, Lorg/objectweb/asm/s;->o(Lorg/objectweb/asm/r;)V

    .line 422
    const/16 v16, 0x0

    .line 424
    const/16 v17, 0x0

    .line 426
    const/4 v15, 0x3

    .line 427
    const/16 v18, 0x0

    .line 429
    const/16 v19, 0x0

    .line 431
    invoke-virtual/range {v14 .. v19}, Lorg/objectweb/asm/s;->h(II[Ljava/lang/Object;I[Ljava/lang/Object;)V

    .line 434
    goto :goto_d

    .line 435
    :cond_c
    array-length v2, v2

    .line 436
    invoke-static {v2}, Lnet/minidev/asm/a;->i(I)[Lorg/objectweb/asm/r;

    .line 439
    move-result-object v2

    .line 440
    iget-object v3, v0, Lnet/minidev/asm/e;->b:[Lnet/minidev/asm/b;

    .line 442
    array-length v5, v3

    .line 443
    const/4 v8, 0x0

    .line 444
    const/4 v9, 0x0

    .line 445
    :goto_a
    if-ge v8, v5, :cond_f

    .line 447
    aget-object v11, v3, v8

    .line 449
    aget-object v12, v2, v9

    .line 451
    invoke-direct {v0, v14, v7, v9, v12}, Lnet/minidev/asm/e;->e(Lorg/objectweb/asm/s;IILorg/objectweb/asm/r;)V

    .line 454
    const/4 v12, 0x1

    .line 455
    const/16 v15, 0x19

    .line 457
    invoke-virtual {v14, v15, v12}, Lorg/objectweb/asm/s;->F(II)V

    .line 460
    iget-object v12, v0, Lnet/minidev/asm/e;->g:Ljava/lang/String;

    .line 462
    const/16 v13, 0xc0

    .line 464
    invoke-virtual {v14, v13, v12}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 467
    invoke-virtual {v11}, Lnet/minidev/asm/b;->d()Ljava/lang/Class;

    .line 470
    move-result-object v12

    .line 471
    invoke-static {v12}, Lorg/objectweb/asm/b0;->B(Ljava/lang/Class;)Lorg/objectweb/asm/b0;

    .line 474
    move-result-object v12

    .line 475
    invoke-virtual {v11}, Lnet/minidev/asm/b;->f()Z

    .line 478
    move-result v15

    .line 479
    if-nez v15, :cond_e

    .line 481
    iget-object v15, v11, Lnet/minidev/asm/b;->c:Ljava/lang/reflect/Method;

    .line 483
    if-nez v15, :cond_d

    .line 485
    goto :goto_b

    .line 486
    :cond_d
    invoke-static {v15}, Lorg/objectweb/asm/b0;->p(Ljava/lang/reflect/Method;)Ljava/lang/String;

    .line 489
    move-result-object v18

    .line 490
    iget-object v15, v0, Lnet/minidev/asm/e;->g:Ljava/lang/String;

    .line 492
    iget-object v11, v11, Lnet/minidev/asm/b;->c:Ljava/lang/reflect/Method;

    .line 494
    invoke-virtual {v11}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 497
    move-result-object v17

    .line 498
    const/16 v19, 0x0

    .line 500
    move-object/from16 v16, v15

    .line 502
    const/16 v15, 0xb6

    .line 504
    invoke-virtual/range {v14 .. v19}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 507
    goto :goto_c

    .line 508
    :cond_e
    :goto_b
    iget-object v15, v0, Lnet/minidev/asm/e;->g:Ljava/lang/String;

    .line 510
    invoke-virtual {v11}, Lnet/minidev/asm/b;->c()Ljava/lang/String;

    .line 513
    move-result-object v11

    .line 514
    invoke-virtual {v12}, Lorg/objectweb/asm/b0;->j()Ljava/lang/String;

    .line 517
    move-result-object v13

    .line 518
    invoke-virtual {v14, v4, v15, v11, v13}, Lorg/objectweb/asm/s;->g(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 521
    :goto_c
    invoke-static {v14, v12}, Lnet/minidev/asm/a;->b(Lorg/objectweb/asm/s;Lorg/objectweb/asm/b0;)V

    .line 524
    invoke-virtual {v14, v6}, Lorg/objectweb/asm/s;->j(I)V

    .line 527
    aget-object v11, v2, v9

    .line 529
    invoke-virtual {v14, v11}, Lorg/objectweb/asm/s;->o(Lorg/objectweb/asm/r;)V

    .line 532
    const/16 v16, 0x0

    .line 534
    const/16 v17, 0x0

    .line 536
    const/4 v15, 0x3

    .line 537
    const/16 v18, 0x0

    .line 539
    const/16 v19, 0x0

    .line 541
    invoke-virtual/range {v14 .. v19}, Lorg/objectweb/asm/s;->h(II[Ljava/lang/Object;I[Ljava/lang/Object;)V

    .line 544
    add-int/lit8 v9, v9, 0x1

    .line 546
    add-int/lit8 v8, v8, 0x1

    .line 548
    goto :goto_a

    .line 549
    :cond_f
    :goto_d
    iget-object v2, v0, Lnet/minidev/asm/e;->i:Ljava/lang/Class;

    .line 551
    if-eqz v2, :cond_10

    .line 553
    invoke-direct {v0, v14, v2}, Lnet/minidev/asm/e;->g(Lorg/objectweb/asm/s;Ljava/lang/Class;)V

    .line 556
    :goto_e
    const/4 v2, 0x0

    .line 557
    goto :goto_f

    .line 558
    :cond_10
    const/4 v12, 0x1

    .line 559
    invoke-virtual {v14, v12}, Lorg/objectweb/asm/s;->j(I)V

    .line 562
    invoke-virtual {v14, v6}, Lorg/objectweb/asm/s;->j(I)V

    .line 565
    goto :goto_e

    .line 566
    :goto_f
    invoke-virtual {v14, v2, v2}, Lorg/objectweb/asm/s;->u(II)V

    .line 569
    const/16 v8, 0x99

    .line 571
    if-nez v10, :cond_13

    .line 573
    const-string v3, "set"

    .line 575
    move v2, v4

    .line 576
    const-string v4, "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)V"

    .line 578
    move v5, v2

    .line 579
    const/4 v2, 0x1

    .line 580
    move v9, v5

    .line 581
    const/4 v5, 0x0

    .line 582
    move v11, v6

    .line 583
    const/4 v6, 0x0

    .line 584
    const/16 v13, 0xc0

    .line 586
    invoke-virtual/range {v1 .. v6}, Lorg/objectweb/asm/g;->g(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lorg/objectweb/asm/s;

    .line 589
    move-result-object v14

    .line 590
    iget-object v2, v0, Lnet/minidev/asm/e;->b:[Lnet/minidev/asm/b;

    .line 592
    array-length v2, v2

    .line 593
    invoke-static {v2}, Lnet/minidev/asm/a;->i(I)[Lorg/objectweb/asm/r;

    .line 596
    move-result-object v2

    .line 597
    iget-object v3, v0, Lnet/minidev/asm/e;->b:[Lnet/minidev/asm/b;

    .line 599
    array-length v4, v3

    .line 600
    const/4 v5, 0x0

    .line 601
    const/4 v6, 0x0

    .line 602
    :goto_10
    if-ge v5, v4, :cond_11

    .line 604
    aget-object v12, v3, v5

    .line 606
    const/16 v15, 0x19

    .line 608
    invoke-virtual {v14, v15, v7}, Lorg/objectweb/asm/s;->F(II)V

    .line 611
    iget-object v15, v12, Lnet/minidev/asm/b;->g:Ljava/lang/String;

    .line 613
    invoke-virtual {v14, v15}, Lorg/objectweb/asm/s;->p(Ljava/lang/Object;)V

    .line 616
    const-string v16, "java/lang/String"

    .line 618
    const-string v17, "equals"

    .line 620
    const/16 v15, 0xb6

    .line 622
    const-string v18, "(Ljava/lang/Object;)Z"

    .line 624
    const/16 v19, 0x0

    .line 626
    invoke-virtual/range {v14 .. v19}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 629
    aget-object v15, v2, v6

    .line 631
    invoke-virtual {v14, v8, v15}, Lorg/objectweb/asm/s;->n(ILorg/objectweb/asm/r;)V

    .line 634
    invoke-direct {v0, v14, v12}, Lnet/minidev/asm/e;->f(Lorg/objectweb/asm/s;Lnet/minidev/asm/b;)V

    .line 637
    aget-object v12, v2, v6

    .line 639
    invoke-virtual {v14, v12}, Lorg/objectweb/asm/s;->o(Lorg/objectweb/asm/r;)V

    .line 642
    const/16 v16, 0x0

    .line 644
    const/16 v17, 0x0

    .line 646
    const/4 v15, 0x3

    .line 647
    const/16 v18, 0x0

    .line 649
    const/16 v19, 0x0

    .line 651
    invoke-virtual/range {v14 .. v19}, Lorg/objectweb/asm/s;->h(II[Ljava/lang/Object;I[Ljava/lang/Object;)V

    .line 654
    const/16 v21, 0x1

    .line 656
    add-int/lit8 v6, v6, 0x1

    .line 658
    add-int/lit8 v5, v5, 0x1

    .line 660
    goto :goto_10

    .line 661
    :cond_11
    iget-object v2, v0, Lnet/minidev/asm/e;->i:Ljava/lang/Class;

    .line 663
    if-eqz v2, :cond_12

    .line 665
    invoke-direct {v0, v14, v2}, Lnet/minidev/asm/e;->h(Lorg/objectweb/asm/s;Ljava/lang/Class;)V

    .line 668
    :goto_11
    const/4 v2, 0x0

    .line 669
    goto :goto_12

    .line 670
    :cond_12
    const/16 v2, 0xb1

    .line 672
    invoke-virtual {v14, v2}, Lorg/objectweb/asm/s;->j(I)V

    .line 675
    goto :goto_11

    .line 676
    :goto_12
    invoke-virtual {v14, v2, v2}, Lorg/objectweb/asm/s;->u(II)V

    .line 679
    goto :goto_13

    .line 680
    :cond_13
    move v9, v4

    .line 681
    move v11, v6

    .line 682
    const/16 v13, 0xc0

    .line 684
    :goto_13
    if-nez v10, :cond_18

    .line 686
    const-string v3, "get"

    .line 688
    const-string v4, "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;"

    .line 690
    const/4 v2, 0x1

    .line 691
    const/4 v5, 0x0

    .line 692
    const/4 v6, 0x0

    .line 693
    invoke-virtual/range {v1 .. v6}, Lorg/objectweb/asm/g;->g(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lorg/objectweb/asm/s;

    .line 696
    move-result-object v14

    .line 697
    iget-object v2, v0, Lnet/minidev/asm/e;->b:[Lnet/minidev/asm/b;

    .line 699
    array-length v2, v2

    .line 700
    invoke-static {v2}, Lnet/minidev/asm/a;->i(I)[Lorg/objectweb/asm/r;

    .line 703
    move-result-object v2

    .line 704
    iget-object v3, v0, Lnet/minidev/asm/e;->b:[Lnet/minidev/asm/b;

    .line 706
    array-length v4, v3

    .line 707
    const/4 v5, 0x0

    .line 708
    const/4 v6, 0x0

    .line 709
    :goto_14
    if-ge v5, v4, :cond_16

    .line 711
    aget-object v10, v3, v5

    .line 713
    const/16 v12, 0x19

    .line 715
    invoke-virtual {v14, v12, v7}, Lorg/objectweb/asm/s;->F(II)V

    .line 718
    iget-object v15, v10, Lnet/minidev/asm/b;->g:Ljava/lang/String;

    .line 720
    invoke-virtual {v14, v15}, Lorg/objectweb/asm/s;->p(Ljava/lang/Object;)V

    .line 723
    const-string v16, "java/lang/String"

    .line 725
    const-string v17, "equals"

    .line 727
    const/16 v15, 0xb6

    .line 729
    const-string v18, "(Ljava/lang/Object;)Z"

    .line 731
    const/16 v19, 0x0

    .line 733
    invoke-virtual/range {v14 .. v19}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 736
    aget-object v15, v2, v6

    .line 738
    invoke-virtual {v14, v8, v15}, Lorg/objectweb/asm/s;->n(ILorg/objectweb/asm/r;)V

    .line 741
    const/4 v15, 0x1

    .line 742
    invoke-virtual {v14, v12, v15}, Lorg/objectweb/asm/s;->F(II)V

    .line 745
    iget-object v15, v0, Lnet/minidev/asm/e;->g:Ljava/lang/String;

    .line 747
    invoke-virtual {v14, v13, v15}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 750
    invoke-virtual {v10}, Lnet/minidev/asm/b;->d()Ljava/lang/Class;

    .line 753
    move-result-object v15

    .line 754
    invoke-static {v15}, Lorg/objectweb/asm/b0;->B(Ljava/lang/Class;)Lorg/objectweb/asm/b0;

    .line 757
    move-result-object v15

    .line 758
    invoke-virtual {v10}, Lnet/minidev/asm/b;->f()Z

    .line 761
    move-result v16

    .line 762
    if-nez v16, :cond_14

    .line 764
    iget-object v8, v10, Lnet/minidev/asm/b;->c:Ljava/lang/reflect/Method;

    .line 766
    if-nez v8, :cond_15

    .line 768
    :cond_14
    move-object v8, v15

    .line 769
    goto :goto_15

    .line 770
    :cond_15
    invoke-static {v8}, Lorg/objectweb/asm/b0;->p(Ljava/lang/reflect/Method;)Ljava/lang/String;

    .line 773
    move-result-object v18

    .line 774
    iget-object v8, v0, Lnet/minidev/asm/e;->g:Ljava/lang/String;

    .line 776
    iget-object v10, v10, Lnet/minidev/asm/b;->c:Ljava/lang/reflect/Method;

    .line 778
    invoke-virtual {v10}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 781
    move-result-object v17

    .line 782
    const/16 v19, 0x0

    .line 784
    move-object v10, v15

    .line 785
    const/16 v15, 0xb6

    .line 787
    move-object/from16 v16, v8

    .line 789
    move-object v8, v10

    .line 790
    invoke-virtual/range {v14 .. v19}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 793
    goto :goto_16

    .line 794
    :goto_15
    iget-object v15, v0, Lnet/minidev/asm/e;->g:Ljava/lang/String;

    .line 796
    invoke-virtual {v10}, Lnet/minidev/asm/b;->c()Ljava/lang/String;

    .line 799
    move-result-object v10

    .line 800
    invoke-virtual {v8}, Lorg/objectweb/asm/b0;->j()Ljava/lang/String;

    .line 803
    move-result-object v12

    .line 804
    invoke-virtual {v14, v9, v15, v10, v12}, Lorg/objectweb/asm/s;->g(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 807
    :goto_16
    invoke-static {v14, v8}, Lnet/minidev/asm/a;->b(Lorg/objectweb/asm/s;Lorg/objectweb/asm/b0;)V

    .line 810
    invoke-virtual {v14, v11}, Lorg/objectweb/asm/s;->j(I)V

    .line 813
    aget-object v8, v2, v6

    .line 815
    invoke-virtual {v14, v8}, Lorg/objectweb/asm/s;->o(Lorg/objectweb/asm/r;)V

    .line 818
    const/16 v16, 0x0

    .line 820
    const/16 v17, 0x0

    .line 822
    const/4 v15, 0x3

    .line 823
    const/16 v18, 0x0

    .line 825
    const/16 v19, 0x0

    .line 827
    invoke-virtual/range {v14 .. v19}, Lorg/objectweb/asm/s;->h(II[Ljava/lang/Object;I[Ljava/lang/Object;)V

    .line 830
    add-int/lit8 v6, v6, 0x1

    .line 832
    add-int/lit8 v5, v5, 0x1

    .line 834
    const/16 v8, 0x99

    .line 836
    goto :goto_14

    .line 837
    :cond_16
    iget-object v2, v0, Lnet/minidev/asm/e;->i:Ljava/lang/Class;

    .line 839
    if-eqz v2, :cond_17

    .line 841
    invoke-direct {v0, v14, v2}, Lnet/minidev/asm/e;->h(Lorg/objectweb/asm/s;Ljava/lang/Class;)V

    .line 844
    :goto_17
    const/4 v2, 0x0

    .line 845
    goto :goto_18

    .line 846
    :cond_17
    const/4 v12, 0x1

    .line 847
    invoke-virtual {v14, v12}, Lorg/objectweb/asm/s;->j(I)V

    .line 850
    invoke-virtual {v14, v11}, Lorg/objectweb/asm/s;->j(I)V

    .line 853
    goto :goto_17

    .line 854
    :goto_18
    invoke-virtual {v14, v2, v2}, Lorg/objectweb/asm/s;->u(II)V

    .line 857
    :cond_18
    const-string v3, "newInstance"

    .line 859
    const-string v4, "()Ljava/lang/Object;"

    .line 861
    const/4 v2, 0x1

    .line 862
    const/4 v5, 0x0

    .line 863
    const/4 v6, 0x0

    .line 864
    invoke-virtual/range {v1 .. v6}, Lorg/objectweb/asm/g;->g(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lorg/objectweb/asm/s;

    .line 867
    move-result-object v12

    .line 868
    const/16 v2, 0xbb

    .line 870
    iget-object v3, v0, Lnet/minidev/asm/e;->g:Ljava/lang/String;

    .line 872
    invoke-virtual {v12, v2, v3}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 875
    const/16 v2, 0x59

    .line 877
    invoke-virtual {v12, v2}, Lorg/objectweb/asm/s;->j(I)V

    .line 880
    iget-object v14, v0, Lnet/minidev/asm/e;->g:Ljava/lang/String;

    .line 882
    const/16 v13, 0xb7

    .line 884
    const-string v15, "<init>"

    .line 886
    const-string v16, "()V"

    .line 888
    const/16 v17, 0x0

    .line 890
    invoke-virtual/range {v12 .. v17}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 893
    invoke-virtual {v12, v11}, Lorg/objectweb/asm/s;->j(I)V

    .line 896
    const/4 v15, 0x1

    .line 897
    invoke-virtual {v12, v7, v15}, Lorg/objectweb/asm/s;->u(II)V

    .line 900
    invoke-virtual {v1}, Lorg/objectweb/asm/g;->H()[B

    .line 903
    move-result-object v1

    .line 904
    iget-object v2, v0, Lnet/minidev/asm/e;->c:Lnet/minidev/asm/i;

    .line 906
    iget-object v3, v0, Lnet/minidev/asm/e;->e:Ljava/lang/String;

    .line 908
    invoke-virtual {v2, v3, v1}, Lnet/minidev/asm/i;->a(Ljava/lang/String;[B)Ljava/lang/Class;

    .line 911
    move-result-object v1

    .line 912
    return-object v1
.end method
