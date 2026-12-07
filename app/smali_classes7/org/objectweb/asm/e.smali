.class public Lorg/objectweb/asm/e;
.super Ljava/lang/Object;
.source "ClassReader.java"


# static fields
.field public static final i:I = 0x1

.field public static final j:I = 0x2

.field public static final k:I = 0x4

.field public static final l:I = 0x8

.field static final m:I = 0x100

.field private static final n:I = 0x100000

.field private static final o:I = 0x1000


# instance fields
.field public final a:[B
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public final b:I

.field final c:[B

.field private final d:[I

.field private final e:[Ljava/lang/String;

.field private final f:[Lorg/objectweb/asm/h;

.field private final g:[I

.field private final h:I


# direct methods
.method public constructor <init>(Ljava/io/InputStream;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 21
    invoke-static {p1, v0}, Lorg/objectweb/asm/e;->K(Ljava/io/InputStream;Z)[B

    move-result-object p1

    invoke-direct {p0, p1}, Lorg/objectweb/asm/e;-><init>([B)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 22
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const/16 v1, 0x2e

    const/16 v2, 0x2f

    .line 23
    invoke-virtual {p1, v1, v2}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ".class"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/ClassLoader;->getSystemResourceAsStream(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object p1

    const/4 v0, 0x1

    .line 24
    invoke-static {p1, v0}, Lorg/objectweb/asm/e;->K(Ljava/io/InputStream;Z)[B

    move-result-object p1

    .line 25
    invoke-direct {p0, p1}, Lorg/objectweb/asm/e;-><init>([B)V

    return-void
.end method

.method public constructor <init>([B)V
    .locals 2

    .prologue
    .line 1
    array-length v0, p1

    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 2
    invoke-direct {p0, p1, v1, v0}, Lorg/objectweb/asm/e;-><init>([BIZ)V

    return-void
.end method

.method public constructor <init>([BII)V
    .locals 0

    .prologue
    const/4 p3, 0x1

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lorg/objectweb/asm/e;-><init>([BIZ)V

    return-void
.end method

.method constructor <init>([BIZ)V
    .locals 10

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Lorg/objectweb/asm/e;->c:[B

    .line 6
    iput-object p1, p0, Lorg/objectweb/asm/e;->a:[B

    if-eqz p3, :cond_1

    add-int/lit8 p3, p2, 0x6

    .line 7
    invoke-virtual {p0, p3}, Lorg/objectweb/asm/e;->I(I)S

    move-result v0

    const/16 v1, 0x3f

    if-gt v0, v1, :cond_0

    goto :goto_0

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Unsupported class file major version "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 9
    invoke-virtual {p0, p3}, Lorg/objectweb/asm/e;->I(I)S

    move-result p3

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    add-int/lit8 p3, p2, 0x8

    .line 10
    invoke-virtual {p0, p3}, Lorg/objectweb/asm/e;->P(I)I

    move-result p3

    .line 11
    new-array v0, p3, [I

    iput-object v0, p0, Lorg/objectweb/asm/e;->d:[I

    .line 12
    new-array v0, p3, [Ljava/lang/String;

    iput-object v0, p0, Lorg/objectweb/asm/e;->e:[Ljava/lang/String;

    add-int/lit8 p2, p2, 0xa

    const/4 v0, 0x0

    const/4 v1, 0x1

    move v2, v0

    move v3, v2

    move v4, v1

    :goto_1
    if-ge v4, p3, :cond_3

    .line 13
    iget-object v5, p0, Lorg/objectweb/asm/e;->d:[I

    add-int/lit8 v6, v4, 0x1

    add-int/lit8 v7, p2, 0x1

    aput v7, v5, v4

    .line 14
    aget-byte v5, p1, p2

    const/4 v8, 0x3

    const/4 v9, 0x5

    packed-switch v5, :pswitch_data_0

    .line 15
    :pswitch_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1

    :pswitch_1
    move v3, v1

    :goto_2
    :pswitch_2
    move v4, v6

    move v8, v9

    goto :goto_3

    :pswitch_3
    move v2, v1

    move v3, v2

    goto :goto_2

    :pswitch_4
    const/4 v8, 0x4

    :cond_2
    :pswitch_5
    move v4, v6

    goto :goto_3

    :pswitch_6
    add-int/lit8 v4, v4, 0x2

    const/16 v8, 0x9

    goto :goto_3

    .line 16
    :pswitch_7
    invoke-virtual {p0, v7}, Lorg/objectweb/asm/e;->P(I)I

    move-result v4

    add-int/2addr v8, v4

    if-le v8, v0, :cond_2

    move v4, v6

    move v0, v8

    :goto_3
    add-int/2addr p2, v8

    goto :goto_1

    .line 17
    :cond_3
    iput v0, p0, Lorg/objectweb/asm/e;->h:I

    .line 18
    iput p2, p0, Lorg/objectweb/asm/e;->b:I

    const/4 p1, 0x0

    if-eqz v2, :cond_4

    .line 19
    new-array p2, p3, [Lorg/objectweb/asm/h;

    goto :goto_4

    :cond_4
    move-object p2, p1

    :goto_4
    iput-object p2, p0, Lorg/objectweb/asm/e;->f:[Lorg/objectweb/asm/h;

    if-eqz v3, :cond_5

    .line 20
    invoke-direct {p0, v0}, Lorg/objectweb/asm/e;->q(I)[I

    move-result-object p1

    :cond_5
    iput-object p1, p0, Lorg/objectweb/asm/e;->g:[I

    return-void

    .line 14
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_0
        :pswitch_2
        :pswitch_2
        :pswitch_6
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_0
        :pswitch_0
        :pswitch_4
        :pswitch_5
        :pswitch_3
        :pswitch_1
        :pswitch_5
        :pswitch_5
    .end packed-switch
.end method

.method private C(Lorg/objectweb/asm/f;Lorg/objectweb/asm/j;I)I
    .locals 31

    .prologue
    move-object/from16 v0, p0

    move-object/from16 v8, p2

    move/from16 v9, p3

    .line 1
    iget-object v5, v8, Lorg/objectweb/asm/j;->c:[C

    .line 2
    invoke-virtual {v0, v9}, Lorg/objectweb/asm/e;->P(I)I

    move-result v1

    iput v1, v8, Lorg/objectweb/asm/j;->d:I

    add-int/lit8 v1, v9, 0x2

    .line 3
    invoke-virtual {v0, v1, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v8, Lorg/objectweb/asm/j;->e:Ljava/lang/String;

    add-int/lit8 v10, v9, 0x4

    .line 4
    invoke-virtual {v0, v10, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v8, Lorg/objectweb/asm/j;->f:Ljava/lang/String;

    add-int/lit8 v1, v9, 0x6

    .line 5
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/e;->P(I)I

    move-result v1

    add-int/lit8 v2, v9, 0x8

    move v7, v2

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    :goto_0
    add-int/lit8 v16, v1, -0x1

    const/high16 v25, 0x20000

    if-lez v1, :cond_f

    move v1, v2

    .line 6
    invoke-virtual {v0, v7, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v2

    const/16 v26, 0x1

    add-int/lit8 v12, v7, 0x2

    .line 7
    invoke-virtual {v0, v12}, Lorg/objectweb/asm/e;->z(I)I

    move-result v12

    move/from16 v17, v3

    add-int/lit8 v3, v7, 0x6

    move/from16 v18, v1

    .line 8
    const-string v1, "Code"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 9
    iget v1, v8, Lorg/objectweb/asm/j;->b:I

    and-int/lit8 v1, v1, 0x1

    if-nez v1, :cond_0

    move/from16 v24, v3

    :cond_0
    :goto_1
    move/from16 v28, v4

    :goto_2
    move-object v2, v5

    move v4, v12

    goto/16 :goto_4

    .line 10
    :cond_1
    const-string v1, "Exceptions"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    .line 11
    invoke-virtual {v0, v3}, Lorg/objectweb/asm/e;->P(I)I

    move-result v1

    new-array v2, v1, [Ljava/lang/String;

    add-int/lit8 v7, v7, 0x8

    move-object/from16 v19, v2

    const/4 v2, 0x0

    :goto_3
    if-ge v2, v1, :cond_2

    .line 12
    invoke-virtual {v0, v7, v5}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    move-result-object v21

    aput-object v21, v19, v2

    add-int/lit8 v7, v7, 0x2

    add-int/lit8 v2, v2, 0x1

    goto :goto_3

    :cond_2
    move/from16 v21, v3

    goto :goto_1

    .line 13
    :cond_3
    const-string v1, "Signature"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 14
    invoke-virtual {v0, v3}, Lorg/objectweb/asm/e;->P(I)I

    move-result v13

    goto :goto_1

    .line 15
    :cond_4
    const-string v1, "Deprecated"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    .line 16
    iget v1, v8, Lorg/objectweb/asm/j;->d:I

    or-int v1, v1, v25

    iput v1, v8, Lorg/objectweb/asm/j;->d:I

    goto :goto_1

    .line 17
    :cond_5
    const-string v1, "RuntimeVisibleAnnotations"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    move/from16 v18, v3

    goto :goto_1

    .line 18
    :cond_6
    const-string v1, "RuntimeVisibleTypeAnnotations"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    move/from16 v28, v3

    goto :goto_2

    .line 19
    :cond_7
    const-string v1, "AnnotationDefault"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_8

    move v15, v3

    goto :goto_1

    .line 20
    :cond_8
    const-string v1, "Synthetic"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_9

    .line 21
    iget v1, v8, Lorg/objectweb/asm/j;->d:I

    or-int/lit16 v1, v1, 0x1000

    iput v1, v8, Lorg/objectweb/asm/j;->d:I

    move/from16 v28, v4

    move-object v2, v5

    move v4, v12

    move/from16 v20, v26

    goto :goto_4

    .line 22
    :cond_9
    const-string v1, "RuntimeInvisibleAnnotations"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a

    move/from16 v17, v3

    goto/16 :goto_1

    .line 23
    :cond_a
    const-string v1, "RuntimeInvisibleTypeAnnotations"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_b

    move v6, v3

    goto/16 :goto_1

    .line 24
    :cond_b
    const-string v1, "RuntimeVisibleParameterAnnotations"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_c

    move/from16 v22, v3

    goto/16 :goto_1

    .line 25
    :cond_c
    const-string v1, "RuntimeInvisibleParameterAnnotations"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_d

    move/from16 v23, v3

    goto/16 :goto_1

    .line 26
    :cond_d
    const-string v1, "MethodParameters"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_e

    move v14, v3

    goto/16 :goto_1

    .line 27
    :cond_e
    iget-object v1, v8, Lorg/objectweb/asm/j;->a:[Lorg/objectweb/asm/c;

    move v7, v6

    const/4 v6, -0x1

    move/from16 v25, v7

    const/4 v7, 0x0

    move/from16 v28, v4

    move v4, v12

    move/from16 v27, v17

    move/from16 v12, v18

    move/from16 v29, v25

    .line 28
    invoke-direct/range {v0 .. v7}, Lorg/objectweb/asm/e;->p([Lorg/objectweb/asm/c;Ljava/lang/String;II[CI[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/c;

    move-result-object v1

    move-object v2, v5

    .line 29
    iput-object v11, v1, Lorg/objectweb/asm/c;->c:Lorg/objectweb/asm/c;

    move-object v11, v1

    move/from16 v6, v29

    :goto_4
    add-int v7, v3, v4

    move-object v5, v2

    move/from16 v1, v16

    move/from16 v3, v17

    move/from16 v2, v18

    move/from16 v4, v28

    goto/16 :goto_0

    :cond_f
    move v12, v2

    move/from16 v27, v3

    move/from16 v28, v4

    move-object v2, v5

    move/from16 v29, v6

    move v1, v15

    const/16 v26, 0x1

    .line 30
    iget v15, v8, Lorg/objectweb/asm/j;->d:I

    iget-object v3, v8, Lorg/objectweb/asm/j;->e:Ljava/lang/String;

    iget-object v4, v8, Lorg/objectweb/asm/j;->f:Ljava/lang/String;

    if-nez v13, :cond_10

    const/16 v18, 0x0

    :goto_5
    move-object/from16 v16, v3

    move-object/from16 v17, v4

    move v3, v1

    move v1, v14

    move-object/from16 v14, p1

    goto :goto_6

    .line 31
    :cond_10
    invoke-virtual {v0, v13, v2}, Lorg/objectweb/asm/e;->R(I[C)Ljava/lang/String;

    move-result-object v5

    move-object/from16 v18, v5

    goto :goto_5

    .line 32
    :goto_6
    invoke-virtual/range {v14 .. v19}, Lorg/objectweb/asm/f;->g(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lorg/objectweb/asm/s;

    move-result-object v14

    if-nez v14, :cond_11

    return v7

    .line 33
    :cond_11
    instance-of v4, v14, Lorg/objectweb/asm/t;

    if-eqz v4, :cond_13

    .line 34
    move-object v4, v14

    check-cast v4, Lorg/objectweb/asm/t;

    .line 35
    iget v5, v8, Lorg/objectweb/asm/j;->d:I

    and-int v5, v5, v25

    move v15, v3

    if-eqz v5, :cond_12

    move/from16 v3, v26

    goto :goto_7

    :cond_12
    const/4 v3, 0x0

    .line 36
    :goto_7
    invoke-virtual {v0, v10}, Lorg/objectweb/asm/e;->P(I)I

    move-result v5

    move v6, v1

    move-object v1, v0

    move-object v0, v4

    move v4, v5

    move v5, v13

    move v13, v6

    move-object v10, v2

    move/from16 v2, v20

    move/from16 v6, v21

    .line 37
    invoke-virtual/range {v0 .. v6}, Lorg/objectweb/asm/t;->H(Lorg/objectweb/asm/e;ZZIII)Z

    move-result v2

    move-object/from16 v30, v1

    move-object v1, v0

    move-object/from16 v0, v30

    if-eqz v2, :cond_14

    sub-int v2, v7, v9

    .line 38
    invoke-virtual {v1, v9, v2}, Lorg/objectweb/asm/t;->T(II)V

    return v7

    :cond_13
    move v13, v1

    move-object v10, v2

    move v15, v3

    :cond_14
    if-eqz v13, :cond_15

    .line 39
    iget v1, v8, Lorg/objectweb/asm/j;->b:I

    and-int/lit8 v1, v1, 0x2

    if-nez v1, :cond_15

    .line 40
    invoke-virtual {v0, v13}, Lorg/objectweb/asm/e;->r(I)I

    move-result v1

    add-int/lit8 v2, v13, 0x1

    :goto_8
    add-int/lit8 v3, v1, -0x1

    if-lez v1, :cond_15

    .line 41
    invoke-virtual {v0, v2, v10}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v1

    add-int/lit8 v4, v2, 0x2

    .line 42
    invoke-virtual {v0, v4}, Lorg/objectweb/asm/e;->P(I)I

    move-result v4

    .line 43
    invoke-virtual {v14, v1, v4}, Lorg/objectweb/asm/s;->y(Ljava/lang/String;I)V

    add-int/lit8 v2, v2, 0x4

    move v1, v3

    goto :goto_8

    :cond_15
    if-eqz v15, :cond_16

    .line 44
    invoke-virtual {v14}, Lorg/objectweb/asm/s;->c()Lorg/objectweb/asm/a;

    move-result-object v1

    const/4 v2, 0x0

    .line 45
    invoke-direct {v0, v1, v15, v2, v10}, Lorg/objectweb/asm/e;->w(Lorg/objectweb/asm/a;ILjava/lang/String;[C)I

    if-eqz v1, :cond_16

    .line 46
    invoke-virtual {v1}, Lorg/objectweb/asm/a;->d()V

    :cond_16
    if-eqz v12, :cond_17

    .line 47
    invoke-virtual {v0, v12}, Lorg/objectweb/asm/e;->P(I)I

    move-result v1

    add-int/lit8 v2, v12, 0x2

    :goto_9
    add-int/lit8 v3, v1, -0x1

    if-lez v1, :cond_17

    .line 48
    invoke-virtual {v0, v2, v10}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v1

    add-int/lit8 v2, v2, 0x2

    move/from16 v4, v26

    .line 49
    invoke-virtual {v14, v1, v4}, Lorg/objectweb/asm/s;->b(Ljava/lang/String;Z)Lorg/objectweb/asm/a;

    move-result-object v1

    .line 50
    invoke-direct {v0, v1, v2, v4, v10}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    move-result v2

    move v1, v3

    goto :goto_9

    :cond_17
    move/from16 v1, v27

    if-eqz v1, :cond_18

    .line 51
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/e;->P(I)I

    move-result v2

    add-int/lit8 v3, v1, 0x2

    :goto_a
    add-int/lit8 v1, v2, -0x1

    if-lez v2, :cond_18

    .line 52
    invoke-virtual {v0, v3, v10}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v2

    add-int/lit8 v3, v3, 0x2

    const/4 v4, 0x0

    .line 53
    invoke-virtual {v14, v2, v4}, Lorg/objectweb/asm/s;->b(Ljava/lang/String;Z)Lorg/objectweb/asm/a;

    move-result-object v2

    const/4 v4, 0x1

    .line 54
    invoke-direct {v0, v2, v3, v4, v10}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    move-result v3

    move v2, v1

    goto :goto_a

    :cond_18
    move/from16 v1, v28

    if-eqz v1, :cond_19

    .line 55
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/e;->P(I)I

    move-result v2

    add-int/lit8 v4, v1, 0x2

    :goto_b
    add-int/lit8 v1, v2, -0x1

    if-lez v2, :cond_19

    .line 56
    invoke-direct {v0, v8, v4}, Lorg/objectweb/asm/e;->M(Lorg/objectweb/asm/j;I)I

    move-result v2

    .line 57
    invoke-virtual {v0, v2, v10}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v3

    add-int/lit8 v2, v2, 0x2

    .line 58
    iget v4, v8, Lorg/objectweb/asm/j;->h:I

    iget-object v5, v8, Lorg/objectweb/asm/j;->i:Lorg/objectweb/asm/c0;

    const/4 v6, 0x1

    .line 59
    invoke-virtual {v14, v4, v5, v3, v6}, Lorg/objectweb/asm/s;->D(ILorg/objectweb/asm/c0;Ljava/lang/String;Z)Lorg/objectweb/asm/a;

    move-result-object v3

    .line 60
    invoke-direct {v0, v3, v2, v6, v10}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    move-result v4

    move v2, v1

    goto :goto_b

    :cond_19
    move/from16 v6, v29

    if-eqz v6, :cond_1a

    .line 61
    invoke-virtual {v0, v6}, Lorg/objectweb/asm/e;->P(I)I

    move-result v1

    add-int/lit8 v6, v6, 0x2

    :goto_c
    add-int/lit8 v2, v1, -0x1

    if-lez v1, :cond_1a

    .line 62
    invoke-direct {v0, v8, v6}, Lorg/objectweb/asm/e;->M(Lorg/objectweb/asm/j;I)I

    move-result v1

    .line 63
    invoke-virtual {v0, v1, v10}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v3

    add-int/lit8 v1, v1, 0x2

    .line 64
    iget v4, v8, Lorg/objectweb/asm/j;->h:I

    iget-object v5, v8, Lorg/objectweb/asm/j;->i:Lorg/objectweb/asm/c0;

    const/4 v6, 0x0

    .line 65
    invoke-virtual {v14, v4, v5, v3, v6}, Lorg/objectweb/asm/s;->D(ILorg/objectweb/asm/c0;Ljava/lang/String;Z)Lorg/objectweb/asm/a;

    move-result-object v3

    const/4 v4, 0x1

    .line 66
    invoke-direct {v0, v3, v1, v4, v10}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    move-result v1

    move v6, v1

    move v1, v2

    goto :goto_c

    :cond_1a
    const/4 v4, 0x1

    const/4 v6, 0x0

    move/from16 v1, v22

    if-eqz v1, :cond_1b

    .line 67
    invoke-direct {v0, v14, v8, v1, v4}, Lorg/objectweb/asm/e;->G(Lorg/objectweb/asm/s;Lorg/objectweb/asm/j;IZ)V

    :cond_1b
    move/from16 v1, v23

    if-eqz v1, :cond_1c

    .line 68
    invoke-direct {v0, v14, v8, v1, v6}, Lorg/objectweb/asm/e;->G(Lorg/objectweb/asm/s;Lorg/objectweb/asm/j;IZ)V

    :cond_1c
    :goto_d
    if-eqz v11, :cond_1d

    .line 69
    iget-object v1, v11, Lorg/objectweb/asm/c;->c:Lorg/objectweb/asm/c;

    const/4 v2, 0x0

    .line 70
    iput-object v2, v11, Lorg/objectweb/asm/c;->c:Lorg/objectweb/asm/c;

    .line 71
    invoke-virtual {v14, v11}, Lorg/objectweb/asm/s;->d(Lorg/objectweb/asm/c;)V

    move-object v11, v1

    goto :goto_d

    :cond_1d
    move/from16 v11, v24

    if-eqz v11, :cond_1e

    .line 72
    invoke-virtual {v14}, Lorg/objectweb/asm/s;->e()V

    .line 73
    invoke-direct {v0, v14, v8, v11}, Lorg/objectweb/asm/e;->t(Lorg/objectweb/asm/s;Lorg/objectweb/asm/j;I)V

    .line 74
    :cond_1e
    invoke-virtual {v14}, Lorg/objectweb/asm/s;->f()V

    return v7
.end method

.method private E(Lorg/objectweb/asm/f;Lorg/objectweb/asm/j;IILjava/lang/String;)V
    .locals 7

    .prologue
    .line 1
    iget-object p2, p2, Lorg/objectweb/asm/j;->c:[C

    .line 3
    invoke-virtual {p0, p3, p2}, Lorg/objectweb/asm/e;->D(I[C)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    add-int/lit8 v1, p3, 0x2

    .line 9
    invoke-virtual {p0, v1}, Lorg/objectweb/asm/e;->P(I)I

    .line 12
    move-result v1

    .line 13
    add-int/lit8 v2, p3, 0x4

    .line 15
    invoke-virtual {p0, v2, p2}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 18
    move-result-object v2

    .line 19
    add-int/lit8 v3, p3, 0x6

    .line 21
    invoke-virtual {p1, v0, v1, v2}, Lorg/objectweb/asm/f;->h(Ljava/lang/String;ILjava/lang/String;)Lorg/objectweb/asm/u;

    .line 24
    move-result-object p1

    .line 25
    if-nez p1, :cond_0

    .line 27
    return-void

    .line 28
    :cond_0
    if-eqz p5, :cond_1

    .line 30
    invoke-virtual {p1, p5}, Lorg/objectweb/asm/u;->c(Ljava/lang/String;)V

    .line 33
    :cond_1
    if-eqz p4, :cond_2

    .line 35
    invoke-virtual {p0, p4}, Lorg/objectweb/asm/e;->P(I)I

    .line 38
    move-result p5

    .line 39
    add-int/lit8 p4, p4, 0x2

    .line 41
    :goto_0
    add-int/lit8 v0, p5, -0x1

    .line 43
    if-lez p5, :cond_2

    .line 45
    invoke-virtual {p0, p4, p2}, Lorg/objectweb/asm/e;->F(I[C)Ljava/lang/String;

    .line 48
    move-result-object p5

    .line 49
    invoke-virtual {p1, p5}, Lorg/objectweb/asm/u;->e(Ljava/lang/String;)V

    .line 52
    add-int/lit8 p4, p4, 0x2

    .line 54
    move p5, v0

    .line 55
    goto :goto_0

    .line 56
    :cond_2
    invoke-virtual {p0, v3}, Lorg/objectweb/asm/e;->P(I)I

    .line 59
    move-result p4

    .line 60
    add-int/lit8 p3, p3, 0x8

    .line 62
    :goto_1
    add-int/lit8 p5, p4, -0x1

    .line 64
    if-lez p4, :cond_3

    .line 66
    invoke-virtual {p0, p3, p2}, Lorg/objectweb/asm/e;->D(I[C)Ljava/lang/String;

    .line 69
    move-result-object p4

    .line 70
    add-int/lit8 v0, p3, 0x2

    .line 72
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/e;->P(I)I

    .line 75
    move-result v0

    .line 76
    add-int/lit8 v1, p3, 0x4

    .line 78
    invoke-virtual {p0, v1, p2}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 81
    move-result-object v1

    .line 82
    add-int/lit8 p3, p3, 0x6

    .line 84
    invoke-virtual {p1, p4, v0, v1}, Lorg/objectweb/asm/u;->g(Ljava/lang/String;ILjava/lang/String;)V

    .line 87
    move p4, p5

    .line 88
    goto :goto_1

    .line 89
    :cond_3
    invoke-virtual {p0, p3}, Lorg/objectweb/asm/e;->P(I)I

    .line 92
    move-result p4

    .line 93
    add-int/lit8 p3, p3, 0x2

    .line 95
    :goto_2
    add-int/lit8 p5, p4, -0x1

    .line 97
    const/4 v0, 0x0

    .line 98
    const/4 v1, 0x0

    .line 99
    if-lez p4, :cond_5

    .line 101
    invoke-virtual {p0, p3, p2}, Lorg/objectweb/asm/e;->F(I[C)Ljava/lang/String;

    .line 104
    move-result-object p4

    .line 105
    add-int/lit8 v2, p3, 0x2

    .line 107
    invoke-virtual {p0, v2}, Lorg/objectweb/asm/e;->P(I)I

    .line 110
    move-result v2

    .line 111
    add-int/lit8 v3, p3, 0x4

    .line 113
    invoke-virtual {p0, v3}, Lorg/objectweb/asm/e;->P(I)I

    .line 116
    move-result v3

    .line 117
    add-int/lit8 p3, p3, 0x6

    .line 119
    if-eqz v3, :cond_4

    .line 121
    new-array v0, v3, [Ljava/lang/String;

    .line 123
    :goto_3
    if-ge v1, v3, :cond_4

    .line 125
    invoke-virtual {p0, p3, p2}, Lorg/objectweb/asm/e;->D(I[C)Ljava/lang/String;

    .line 128
    move-result-object v4

    .line 129
    aput-object v4, v0, v1

    .line 131
    add-int/lit8 p3, p3, 0x2

    .line 133
    add-int/lit8 v1, v1, 0x1

    .line 135
    goto :goto_3

    .line 136
    :cond_4
    invoke-virtual {p1, p4, v2, v0}, Lorg/objectweb/asm/u;->b(Ljava/lang/String;I[Ljava/lang/String;)V

    .line 139
    move p4, p5

    .line 140
    goto :goto_2

    .line 141
    :cond_5
    invoke-virtual {p0, p3}, Lorg/objectweb/asm/e;->P(I)I

    .line 144
    move-result p4

    .line 145
    add-int/lit8 p3, p3, 0x2

    .line 147
    :goto_4
    add-int/lit8 p5, p4, -0x1

    .line 149
    if-lez p4, :cond_8

    .line 151
    invoke-virtual {p0, p3, p2}, Lorg/objectweb/asm/e;->F(I[C)Ljava/lang/String;

    .line 154
    move-result-object p4

    .line 155
    add-int/lit8 v2, p3, 0x2

    .line 157
    invoke-virtual {p0, v2}, Lorg/objectweb/asm/e;->P(I)I

    .line 160
    move-result v2

    .line 161
    add-int/lit8 v3, p3, 0x4

    .line 163
    invoke-virtual {p0, v3}, Lorg/objectweb/asm/e;->P(I)I

    .line 166
    move-result v3

    .line 167
    add-int/lit8 p3, p3, 0x6

    .line 169
    if-eqz v3, :cond_6

    .line 171
    new-array v4, v3, [Ljava/lang/String;

    .line 173
    move v5, v1

    .line 174
    :goto_5
    if-ge v5, v3, :cond_7

    .line 176
    invoke-virtual {p0, p3, p2}, Lorg/objectweb/asm/e;->D(I[C)Ljava/lang/String;

    .line 179
    move-result-object v6

    .line 180
    aput-object v6, v4, v5

    .line 182
    add-int/lit8 p3, p3, 0x2

    .line 184
    add-int/lit8 v5, v5, 0x1

    .line 186
    goto :goto_5

    .line 187
    :cond_6
    move-object v4, v0

    .line 188
    :cond_7
    invoke-virtual {p1, p4, v2, v4}, Lorg/objectweb/asm/u;->d(Ljava/lang/String;I[Ljava/lang/String;)V

    .line 191
    move p4, p5

    .line 192
    goto :goto_4

    .line 193
    :cond_8
    invoke-virtual {p0, p3}, Lorg/objectweb/asm/e;->P(I)I

    .line 196
    move-result p4

    .line 197
    add-int/lit8 p3, p3, 0x2

    .line 199
    :goto_6
    add-int/lit8 p5, p4, -0x1

    .line 201
    if-lez p4, :cond_9

    .line 203
    invoke-virtual {p0, p3, p2}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    .line 206
    move-result-object p4

    .line 207
    invoke-virtual {p1, p4}, Lorg/objectweb/asm/u;->h(Ljava/lang/String;)V

    .line 210
    add-int/lit8 p3, p3, 0x2

    .line 212
    move p4, p5

    .line 213
    goto :goto_6

    .line 214
    :cond_9
    invoke-virtual {p0, p3}, Lorg/objectweb/asm/e;->P(I)I

    .line 217
    move-result p4

    .line 218
    add-int/lit8 p3, p3, 0x2

    .line 220
    :goto_7
    add-int/lit8 p5, p4, -0x1

    .line 222
    if-lez p4, :cond_b

    .line 224
    invoke-virtual {p0, p3, p2}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    .line 227
    move-result-object p4

    .line 228
    add-int/lit8 v0, p3, 0x2

    .line 230
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/e;->P(I)I

    .line 233
    move-result v0

    .line 234
    add-int/lit8 p3, p3, 0x4

    .line 236
    new-array v2, v0, [Ljava/lang/String;

    .line 238
    move v3, v1

    .line 239
    :goto_8
    if-ge v3, v0, :cond_a

    .line 241
    invoke-virtual {p0, p3, p2}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    .line 244
    move-result-object v4

    .line 245
    aput-object v4, v2, v3

    .line 247
    add-int/lit8 p3, p3, 0x2

    .line 249
    add-int/lit8 v3, v3, 0x1

    .line 251
    goto :goto_8

    .line 252
    :cond_a
    invoke-virtual {p1, p4, v2}, Lorg/objectweb/asm/u;->f(Ljava/lang/String;[Ljava/lang/String;)V

    .line 255
    move p4, p5

    .line 256
    goto :goto_7

    .line 257
    :cond_b
    invoke-virtual {p1}, Lorg/objectweb/asm/u;->a()V

    .line 260
    return-void
.end method

.method private G(Lorg/objectweb/asm/s;Lorg/objectweb/asm/j;IZ)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/e;->c:[B

    .line 3
    add-int/lit8 v1, p3, 0x1

    .line 5
    aget-byte p3, v0, p3

    .line 7
    and-int/lit16 p3, p3, 0xff

    .line 9
    invoke-virtual {p1, p3, p4}, Lorg/objectweb/asm/s;->a(IZ)V

    .line 12
    iget-object p2, p2, Lorg/objectweb/asm/j;->c:[C

    .line 14
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-ge v0, p3, :cond_1

    .line 17
    invoke-virtual {p0, v1}, Lorg/objectweb/asm/e;->P(I)I

    .line 20
    move-result v2

    .line 21
    add-int/lit8 v1, v1, 0x2

    .line 23
    :goto_1
    add-int/lit8 v3, v2, -0x1

    .line 25
    if-lez v2, :cond_0

    .line 27
    invoke-virtual {p0, v1, p2}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 30
    move-result-object v2

    .line 31
    add-int/lit8 v1, v1, 0x2

    .line 33
    invoke-virtual {p1, v0, v2, p4}, Lorg/objectweb/asm/s;->z(ILjava/lang/String;Z)Lorg/objectweb/asm/a;

    .line 36
    move-result-object v2

    .line 37
    const/4 v4, 0x1

    .line 38
    invoke-direct {p0, v2, v1, v4, p2}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    .line 41
    move-result v1

    .line 42
    move v2, v3

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    return-void
.end method

.method private H(Lorg/objectweb/asm/f;Lorg/objectweb/asm/j;I)I
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v8, p2

    .line 5
    move/from16 v1, p3

    .line 7
    iget-object v5, v8, Lorg/objectweb/asm/j;->c:[C

    .line 9
    invoke-virtual {v0, v1, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 12
    move-result-object v9

    .line 13
    add-int/lit8 v2, v1, 0x2

    .line 15
    invoke-virtual {v0, v2, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 18
    move-result-object v10

    .line 19
    add-int/lit8 v2, v1, 0x4

    .line 21
    invoke-virtual {v0, v2}, Lorg/objectweb/asm/e;->P(I)I

    .line 24
    move-result v2

    .line 25
    add-int/lit8 v1, v1, 0x6

    .line 27
    const/4 v3, 0x0

    .line 28
    const/4 v4, 0x0

    .line 29
    const/4 v6, 0x0

    .line 30
    const/4 v13, 0x0

    .line 31
    const/4 v14, 0x0

    .line 32
    const/4 v15, 0x0

    .line 33
    :goto_0
    add-int/lit8 v16, v2, -0x1

    .line 35
    if-lez v2, :cond_5

    .line 37
    invoke-virtual {v0, v1, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 40
    move-result-object v2

    .line 41
    add-int/lit8 v7, v1, 0x2

    .line 43
    invoke-virtual {v0, v7}, Lorg/objectweb/asm/e;->z(I)I

    .line 46
    move-result v7

    .line 47
    add-int/lit8 v1, v1, 0x6

    .line 49
    const-string v11, "Signature"

    .line 51
    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    move-result v11

    .line 55
    if-eqz v11, :cond_0

    .line 57
    invoke-virtual {v0, v1, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 60
    move-result-object v13

    .line 61
    move v2, v3

    .line 62
    move v3, v1

    .line 63
    move v1, v2

    .line 64
    :goto_1
    move-object v2, v4

    .line 65
    move v4, v7

    .line 66
    goto/16 :goto_2

    .line 68
    :cond_0
    const-string v11, "RuntimeVisibleAnnotations"

    .line 70
    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    move-result v11

    .line 74
    if-eqz v11, :cond_1

    .line 76
    move v14, v1

    .line 77
    move-object v2, v4

    .line 78
    move v4, v7

    .line 79
    move v1, v3

    .line 80
    move v3, v14

    .line 81
    goto :goto_2

    .line 82
    :cond_1
    const-string v11, "RuntimeVisibleTypeAnnotations"

    .line 84
    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    move-result v11

    .line 88
    if-eqz v11, :cond_2

    .line 90
    move v3, v1

    .line 91
    goto :goto_1

    .line 92
    :cond_2
    const-string v11, "RuntimeInvisibleAnnotations"

    .line 94
    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    move-result v11

    .line 98
    if-eqz v11, :cond_3

    .line 100
    move v15, v1

    .line 101
    move-object v2, v4

    .line 102
    move v4, v7

    .line 103
    move v1, v3

    .line 104
    move v3, v15

    .line 105
    goto :goto_2

    .line 106
    :cond_3
    const-string v11, "RuntimeInvisibleTypeAnnotations"

    .line 108
    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    move-result v11

    .line 112
    if-eqz v11, :cond_4

    .line 114
    move v6, v1

    .line 115
    move-object v2, v4

    .line 116
    move v4, v7

    .line 117
    move v1, v3

    .line 118
    move v3, v6

    .line 119
    goto :goto_2

    .line 120
    :cond_4
    move v11, v3

    .line 121
    move v3, v1

    .line 122
    iget-object v1, v8, Lorg/objectweb/asm/j;->a:[Lorg/objectweb/asm/c;

    .line 124
    move/from16 v17, v6

    .line 126
    const/4 v6, -0x1

    .line 127
    move-object/from16 v18, v4

    .line 129
    move v4, v7

    .line 130
    const/4 v7, 0x0

    .line 131
    move/from16 v19, v17

    .line 133
    move-object/from16 v12, v18

    .line 135
    invoke-direct/range {v0 .. v7}, Lorg/objectweb/asm/e;->p([Lorg/objectweb/asm/c;Ljava/lang/String;II[CI[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/c;

    .line 138
    move-result-object v1

    .line 139
    iput-object v12, v1, Lorg/objectweb/asm/c;->c:Lorg/objectweb/asm/c;

    .line 141
    move-object v2, v1

    .line 142
    move v1, v11

    .line 143
    move/from16 v6, v19

    .line 145
    :goto_2
    add-int/2addr v3, v4

    .line 146
    move v4, v3

    .line 147
    move v3, v1

    .line 148
    move v1, v4

    .line 149
    move-object v4, v2

    .line 150
    move/from16 v2, v16

    .line 152
    goto :goto_0

    .line 153
    :cond_5
    move-object/from16 v2, p1

    .line 155
    move v11, v3

    .line 156
    move-object v12, v4

    .line 157
    move/from16 v19, v6

    .line 159
    invoke-virtual {v2, v9, v10, v13}, Lorg/objectweb/asm/f;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lorg/objectweb/asm/x;

    .line 162
    move-result-object v2

    .line 163
    if-nez v2, :cond_6

    .line 165
    return v1

    .line 166
    :cond_6
    const/4 v3, 0x1

    .line 167
    if-eqz v14, :cond_7

    .line 169
    invoke-virtual {v0, v14}, Lorg/objectweb/asm/e;->P(I)I

    .line 172
    move-result v4

    .line 173
    add-int/lit8 v14, v14, 0x2

    .line 175
    :goto_3
    add-int/lit8 v6, v4, -0x1

    .line 177
    if-lez v4, :cond_7

    .line 179
    invoke-virtual {v0, v14, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 182
    move-result-object v4

    .line 183
    add-int/lit8 v14, v14, 0x2

    .line 185
    invoke-virtual {v2, v4, v3}, Lorg/objectweb/asm/x;->b(Ljava/lang/String;Z)Lorg/objectweb/asm/a;

    .line 188
    move-result-object v4

    .line 189
    invoke-direct {v0, v4, v14, v3, v5}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    .line 192
    move-result v14

    .line 193
    move v4, v6

    .line 194
    goto :goto_3

    .line 195
    :cond_7
    if-eqz v15, :cond_8

    .line 197
    invoke-virtual {v0, v15}, Lorg/objectweb/asm/e;->P(I)I

    .line 200
    move-result v4

    .line 201
    add-int/lit8 v15, v15, 0x2

    .line 203
    :goto_4
    add-int/lit8 v6, v4, -0x1

    .line 205
    if-lez v4, :cond_8

    .line 207
    invoke-virtual {v0, v15, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 210
    move-result-object v4

    .line 211
    add-int/lit8 v15, v15, 0x2

    .line 213
    const/4 v7, 0x0

    .line 214
    invoke-virtual {v2, v4, v7}, Lorg/objectweb/asm/x;->b(Ljava/lang/String;Z)Lorg/objectweb/asm/a;

    .line 217
    move-result-object v4

    .line 218
    invoke-direct {v0, v4, v15, v3, v5}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    .line 221
    move-result v15

    .line 222
    move v4, v6

    .line 223
    goto :goto_4

    .line 224
    :cond_8
    if-eqz v11, :cond_9

    .line 226
    invoke-virtual {v0, v11}, Lorg/objectweb/asm/e;->P(I)I

    .line 229
    move-result v4

    .line 230
    add-int/lit8 v6, v11, 0x2

    .line 232
    :goto_5
    add-int/lit8 v7, v4, -0x1

    .line 234
    if-lez v4, :cond_9

    .line 236
    invoke-direct {v0, v8, v6}, Lorg/objectweb/asm/e;->M(Lorg/objectweb/asm/j;I)I

    .line 239
    move-result v4

    .line 240
    invoke-virtual {v0, v4, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 243
    move-result-object v6

    .line 244
    add-int/lit8 v4, v4, 0x2

    .line 246
    iget v9, v8, Lorg/objectweb/asm/j;->h:I

    .line 248
    iget-object v10, v8, Lorg/objectweb/asm/j;->i:Lorg/objectweb/asm/c0;

    .line 250
    invoke-virtual {v2, v9, v10, v6, v3}, Lorg/objectweb/asm/x;->e(ILorg/objectweb/asm/c0;Ljava/lang/String;Z)Lorg/objectweb/asm/a;

    .line 253
    move-result-object v6

    .line 254
    invoke-direct {v0, v6, v4, v3, v5}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    .line 257
    move-result v6

    .line 258
    move v4, v7

    .line 259
    goto :goto_5

    .line 260
    :cond_9
    move/from16 v6, v19

    .line 262
    if-eqz v6, :cond_a

    .line 264
    invoke-virtual {v0, v6}, Lorg/objectweb/asm/e;->P(I)I

    .line 267
    move-result v4

    .line 268
    add-int/lit8 v6, v6, 0x2

    .line 270
    :goto_6
    add-int/lit8 v7, v4, -0x1

    .line 272
    if-lez v4, :cond_a

    .line 274
    invoke-direct {v0, v8, v6}, Lorg/objectweb/asm/e;->M(Lorg/objectweb/asm/j;I)I

    .line 277
    move-result v4

    .line 278
    invoke-virtual {v0, v4, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 281
    move-result-object v6

    .line 282
    add-int/lit8 v4, v4, 0x2

    .line 284
    iget v9, v8, Lorg/objectweb/asm/j;->h:I

    .line 286
    iget-object v10, v8, Lorg/objectweb/asm/j;->i:Lorg/objectweb/asm/c0;

    .line 288
    const/4 v11, 0x0

    .line 289
    invoke-virtual {v2, v9, v10, v6, v11}, Lorg/objectweb/asm/x;->e(ILorg/objectweb/asm/c0;Ljava/lang/String;Z)Lorg/objectweb/asm/a;

    .line 292
    move-result-object v6

    .line 293
    invoke-direct {v0, v6, v4, v3, v5}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    .line 296
    move-result v6

    .line 297
    move v4, v7

    .line 298
    goto :goto_6

    .line 299
    :cond_a
    move-object v4, v12

    .line 300
    :goto_7
    if-eqz v4, :cond_b

    .line 302
    iget-object v3, v4, Lorg/objectweb/asm/c;->c:Lorg/objectweb/asm/c;

    .line 304
    const/4 v5, 0x0

    .line 305
    iput-object v5, v4, Lorg/objectweb/asm/c;->c:Lorg/objectweb/asm/c;

    .line 307
    invoke-virtual {v2, v4}, Lorg/objectweb/asm/x;->c(Lorg/objectweb/asm/c;)V

    .line 310
    move-object v4, v3

    .line 311
    goto :goto_7

    .line 312
    :cond_b
    invoke-virtual {v2}, Lorg/objectweb/asm/x;->d()V

    .line 315
    return v1
.end method

.method private J(IZZLorg/objectweb/asm/j;)I
    .locals 11

    .prologue
    .line 1
    iget-object v4, p4, Lorg/objectweb/asm/j;->c:[C

    .line 3
    iget-object v5, p4, Lorg/objectweb/asm/j;->g:[Lorg/objectweb/asm/r;

    .line 5
    const/16 v0, 0xff

    .line 7
    if-eqz p2, :cond_0

    .line 9
    iget-object p2, p0, Lorg/objectweb/asm/e;->c:[B

    .line 11
    add-int/lit8 v1, p1, 0x1

    .line 13
    aget-byte p1, p2, p1

    .line 15
    and-int/2addr p1, v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p2, -0x1

    .line 18
    iput p2, p4, Lorg/objectweb/asm/j;->m:I

    .line 20
    move v1, p1

    .line 21
    move p1, v0

    .line 22
    :goto_0
    const/4 p2, 0x0

    .line 23
    iput p2, p4, Lorg/objectweb/asm/j;->p:I

    .line 25
    const/4 v2, 0x3

    .line 26
    const/16 v3, 0x40

    .line 28
    const/4 v6, 0x1

    .line 29
    if-ge p1, v3, :cond_1

    .line 31
    iput v2, p4, Lorg/objectweb/asm/j;->n:I

    .line 33
    iput p2, p4, Lorg/objectweb/asm/j;->r:I

    .line 35
    move-object v0, p0

    .line 36
    goto/16 :goto_7

    .line 38
    :cond_1
    const/16 v3, 0x80

    .line 40
    const/4 v7, 0x4

    .line 41
    if-ge p1, v3, :cond_2

    .line 43
    add-int/lit8 p1, p1, -0x40

    .line 45
    iget-object v2, p4, Lorg/objectweb/asm/j;->s:[Ljava/lang/Object;

    .line 47
    const/4 v3, 0x0

    .line 48
    move-object v0, p0

    .line 49
    invoke-direct/range {v0 .. v5}, Lorg/objectweb/asm/e;->S(I[Ljava/lang/Object;I[C[Lorg/objectweb/asm/r;)I

    .line 52
    move-result v1

    .line 53
    move-object v3, v0

    .line 54
    iput v7, p4, Lorg/objectweb/asm/j;->n:I

    .line 56
    iput v6, p4, Lorg/objectweb/asm/j;->r:I

    .line 58
    goto/16 :goto_7

    .line 60
    :cond_2
    move-object v3, p0

    .line 61
    const/16 v8, 0xf7

    .line 63
    if-lt p1, v8, :cond_b

    .line 65
    invoke-virtual {p0, v1}, Lorg/objectweb/asm/e;->P(I)I

    .line 68
    move-result v9

    .line 69
    move v10, v1

    .line 70
    add-int/lit8 v1, v10, 0x2

    .line 72
    if-ne p1, v8, :cond_4

    .line 74
    iget-object v2, p4, Lorg/objectweb/asm/j;->s:[Ljava/lang/Object;

    .line 76
    const/4 v3, 0x0

    .line 77
    move-object v0, p0

    .line 78
    invoke-direct/range {v0 .. v5}, Lorg/objectweb/asm/e;->S(I[Ljava/lang/Object;I[C[Lorg/objectweb/asm/r;)I

    .line 81
    move-result v1

    .line 82
    iput v7, p4, Lorg/objectweb/asm/j;->n:I

    .line 84
    iput v6, p4, Lorg/objectweb/asm/j;->r:I

    .line 86
    :cond_3
    :goto_1
    move p1, v9

    .line 87
    goto/16 :goto_7

    .line 89
    :cond_4
    const/16 v3, 0xf8

    .line 91
    const/4 v7, 0x2

    .line 92
    const/16 v8, 0xfb

    .line 94
    if-lt p1, v3, :cond_5

    .line 96
    if-ge p1, v8, :cond_5

    .line 98
    iput v7, p4, Lorg/objectweb/asm/j;->n:I

    .line 100
    rsub-int p1, p1, 0xfb

    .line 102
    iput p1, p4, Lorg/objectweb/asm/j;->p:I

    .line 104
    iget p3, p4, Lorg/objectweb/asm/j;->o:I

    .line 106
    sub-int/2addr p3, p1

    .line 107
    iput p3, p4, Lorg/objectweb/asm/j;->o:I

    .line 109
    iput p2, p4, Lorg/objectweb/asm/j;->r:I

    .line 111
    goto :goto_2

    .line 112
    :cond_5
    if-ne p1, v8, :cond_6

    .line 114
    iput v2, p4, Lorg/objectweb/asm/j;->n:I

    .line 116
    iput p2, p4, Lorg/objectweb/asm/j;->r:I

    .line 118
    :goto_2
    move-object v0, p0

    .line 119
    goto :goto_1

    .line 120
    :cond_6
    if-ge p1, v0, :cond_9

    .line 122
    if-eqz p3, :cond_7

    .line 124
    iget p3, p4, Lorg/objectweb/asm/j;->o:I

    .line 126
    goto :goto_3

    .line 127
    :cond_7
    move p3, p2

    .line 128
    :goto_3
    add-int/lit16 p1, p1, -0xfb

    .line 130
    move v3, p3

    .line 131
    move p3, p1

    .line 132
    :goto_4
    if-lez p3, :cond_8

    .line 134
    iget-object v2, p4, Lorg/objectweb/asm/j;->q:[Ljava/lang/Object;

    .line 136
    add-int/lit8 v7, v3, 0x1

    .line 138
    move-object v0, p0

    .line 139
    invoke-direct/range {v0 .. v5}, Lorg/objectweb/asm/e;->S(I[Ljava/lang/Object;I[C[Lorg/objectweb/asm/r;)I

    .line 142
    move-result v1

    .line 143
    add-int/lit8 p3, p3, -0x1

    .line 145
    move v3, v7

    .line 146
    goto :goto_4

    .line 147
    :cond_8
    move-object v0, p0

    .line 148
    iput v6, p4, Lorg/objectweb/asm/j;->n:I

    .line 150
    iput p1, p4, Lorg/objectweb/asm/j;->p:I

    .line 152
    iget p3, p4, Lorg/objectweb/asm/j;->o:I

    .line 154
    add-int/2addr p3, p1

    .line 155
    iput p3, p4, Lorg/objectweb/asm/j;->o:I

    .line 157
    iput p2, p4, Lorg/objectweb/asm/j;->r:I

    .line 159
    goto :goto_1

    .line 160
    :cond_9
    move-object v0, p0

    .line 161
    invoke-virtual {p0, v1}, Lorg/objectweb/asm/e;->P(I)I

    .line 164
    move-result p1

    .line 165
    add-int/lit8 v1, v10, 0x4

    .line 167
    iput p2, p4, Lorg/objectweb/asm/j;->n:I

    .line 169
    iput p1, p4, Lorg/objectweb/asm/j;->p:I

    .line 171
    iput p1, p4, Lorg/objectweb/asm/j;->o:I

    .line 173
    move v3, p2

    .line 174
    :goto_5
    if-ge v3, p1, :cond_a

    .line 176
    iget-object v2, p4, Lorg/objectweb/asm/j;->q:[Ljava/lang/Object;

    .line 178
    invoke-direct/range {v0 .. v5}, Lorg/objectweb/asm/e;->S(I[Ljava/lang/Object;I[C[Lorg/objectweb/asm/r;)I

    .line 181
    move-result v1

    .line 182
    add-int/lit8 v3, v3, 0x1

    .line 184
    goto :goto_5

    .line 185
    :cond_a
    invoke-virtual {p0, v1}, Lorg/objectweb/asm/e;->P(I)I

    .line 188
    move-result p1

    .line 189
    add-int/2addr v1, v7

    .line 190
    iput p1, p4, Lorg/objectweb/asm/j;->r:I

    .line 192
    move v3, p2

    .line 193
    :goto_6
    if-ge v3, p1, :cond_3

    .line 195
    iget-object v2, p4, Lorg/objectweb/asm/j;->s:[Ljava/lang/Object;

    .line 197
    invoke-direct/range {v0 .. v5}, Lorg/objectweb/asm/e;->S(I[Ljava/lang/Object;I[C[Lorg/objectweb/asm/r;)I

    .line 200
    move-result v1

    .line 201
    add-int/lit8 v3, v3, 0x1

    .line 203
    goto :goto_6

    .line 204
    :goto_7
    iget p2, p4, Lorg/objectweb/asm/j;->m:I

    .line 206
    add-int/2addr p1, v6

    .line 207
    add-int/2addr p1, p2

    .line 208
    iput p1, p4, Lorg/objectweb/asm/j;->m:I

    .line 210
    invoke-direct {p0, p1, v5}, Lorg/objectweb/asm/e;->f(I[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/r;

    .line 213
    return v1

    .line 214
    :cond_b
    move-object v0, v3

    .line 215
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 217
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 220
    throw p1
.end method

.method private static K(Ljava/io/InputStream;Z)[B
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_5

    .line 3
    invoke-static {p0}, Lorg/objectweb/asm/e;->c(Ljava/io/InputStream;)I

    .line 6
    move-result v0

    .line 7
    :try_start_0
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    .line 9
    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 12
    :try_start_1
    new-array v2, v0, [B

    .line 14
    const/4 v3, 0x0

    .line 15
    move v4, v3

    .line 16
    :goto_0
    invoke-virtual {p0, v2, v3, v0}, Ljava/io/InputStream;->read([BII)I

    .line 19
    move-result v5

    .line 20
    const/4 v6, -0x1

    .line 21
    if-eq v5, v6, :cond_0

    .line 23
    invoke-virtual {v1, v2, v3, v5}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 26
    add-int/lit8 v4, v4, 0x1

    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    invoke-virtual {v1}, Ljava/io/OutputStream;->flush()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    const/4 v0, 0x1

    .line 35
    if-ne v4, v0, :cond_2

    .line 37
    :try_start_2
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 40
    if-eqz p1, :cond_1

    .line 42
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V

    .line 45
    :cond_1
    return-object v2

    .line 46
    :catchall_1
    move-exception v0

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    :try_start_3
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 51
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 52
    :try_start_4
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 55
    if-eqz p1, :cond_3

    .line 57
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V

    .line 60
    :cond_3
    return-object v0

    .line 61
    :goto_1
    :try_start_5
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 64
    :catchall_2
    :try_start_6
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 65
    :goto_2
    if-eqz p1, :cond_4

    .line 67
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V

    .line 70
    :cond_4
    throw v0

    .line 71
    :cond_5
    new-instance p0, Ljava/io/IOException;

    .line 73
    const-string p1, "Class not found"

    .line 75
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 78
    throw p0
.end method

.method private L(I[C)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/e;->d:[I

    .line 3
    invoke-virtual {p0, p1}, Lorg/objectweb/asm/e;->P(I)I

    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 9
    invoke-virtual {p0, p1, p2}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method private M(Lorg/objectweb/asm/j;I)I
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p0, p2}, Lorg/objectweb/asm/e;->z(I)I

    .line 4
    move-result v0

    .line 5
    ushr-int/lit8 v1, v0, 0x18

    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_0

    .line 10
    if-eq v1, v2, :cond_0

    .line 12
    const/high16 v3, -0x1000000

    .line 14
    packed-switch v1, :pswitch_data_0

    .line 17
    packed-switch v1, :pswitch_data_1

    .line 20
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 22
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 25
    throw p1

    .line 26
    :pswitch_0
    const v1, -0xffff01

    .line 29
    and-int/2addr v0, v1

    .line 30
    add-int/lit8 p2, p2, 0x4

    .line 32
    goto :goto_2

    .line 33
    :pswitch_1
    and-int/2addr v0, v3

    .line 34
    :goto_0
    add-int/lit8 p2, p2, 0x3

    .line 36
    goto :goto_2

    .line 37
    :pswitch_2
    and-int/2addr v0, v3

    .line 38
    add-int/lit8 v1, p2, 0x1

    .line 40
    invoke-virtual {p0, v1}, Lorg/objectweb/asm/e;->P(I)I

    .line 43
    move-result v1

    .line 44
    add-int/lit8 p2, p2, 0x3

    .line 46
    new-array v3, v1, [Lorg/objectweb/asm/r;

    .line 48
    iput-object v3, p1, Lorg/objectweb/asm/j;->j:[Lorg/objectweb/asm/r;

    .line 50
    new-array v3, v1, [Lorg/objectweb/asm/r;

    .line 52
    iput-object v3, p1, Lorg/objectweb/asm/j;->k:[Lorg/objectweb/asm/r;

    .line 54
    new-array v3, v1, [I

    .line 56
    iput-object v3, p1, Lorg/objectweb/asm/j;->l:[I

    .line 58
    const/4 v3, 0x0

    .line 59
    :goto_1
    if-ge v3, v1, :cond_1

    .line 61
    invoke-virtual {p0, p2}, Lorg/objectweb/asm/e;->P(I)I

    .line 64
    move-result v4

    .line 65
    add-int/lit8 v5, p2, 0x2

    .line 67
    invoke-virtual {p0, v5}, Lorg/objectweb/asm/e;->P(I)I

    .line 70
    move-result v5

    .line 71
    add-int/lit8 v6, p2, 0x4

    .line 73
    invoke-virtual {p0, v6}, Lorg/objectweb/asm/e;->P(I)I

    .line 76
    move-result v6

    .line 77
    add-int/lit8 p2, p2, 0x6

    .line 79
    iget-object v7, p1, Lorg/objectweb/asm/j;->j:[Lorg/objectweb/asm/r;

    .line 81
    iget-object v8, p1, Lorg/objectweb/asm/j;->g:[Lorg/objectweb/asm/r;

    .line 83
    invoke-direct {p0, v4, v8}, Lorg/objectweb/asm/e;->f(I[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/r;

    .line 86
    move-result-object v8

    .line 87
    aput-object v8, v7, v3

    .line 89
    iget-object v7, p1, Lorg/objectweb/asm/j;->k:[Lorg/objectweb/asm/r;

    .line 91
    add-int/2addr v4, v5

    .line 92
    iget-object v5, p1, Lorg/objectweb/asm/j;->g:[Lorg/objectweb/asm/r;

    .line 94
    invoke-direct {p0, v4, v5}, Lorg/objectweb/asm/e;->f(I[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/r;

    .line 97
    move-result-object v4

    .line 98
    aput-object v4, v7, v3

    .line 100
    iget-object v4, p1, Lorg/objectweb/asm/j;->l:[I

    .line 102
    aput v6, v4, v3

    .line 104
    add-int/lit8 v3, v3, 0x1

    .line 106
    goto :goto_1

    .line 107
    :pswitch_3
    and-int/2addr v0, v3

    .line 108
    add-int/2addr p2, v2

    .line 109
    goto :goto_2

    .line 110
    :pswitch_4
    and-int/lit16 v0, v0, -0x100

    .line 112
    goto :goto_0

    .line 113
    :cond_0
    :pswitch_5
    const/high16 v1, -0x10000

    .line 115
    and-int/2addr v0, v1

    .line 116
    add-int/lit8 p2, p2, 0x2

    .line 118
    :cond_1
    :goto_2
    iput v0, p1, Lorg/objectweb/asm/j;->h:I

    .line 120
    invoke-virtual {p0, p2}, Lorg/objectweb/asm/e;->r(I)I

    .line 123
    move-result v0

    .line 124
    if-nez v0, :cond_2

    .line 126
    const/4 v1, 0x0

    .line 127
    goto :goto_3

    .line 128
    :cond_2
    new-instance v1, Lorg/objectweb/asm/c0;

    .line 130
    iget-object v3, p0, Lorg/objectweb/asm/e;->c:[B

    .line 132
    invoke-direct {v1, v3, p2}, Lorg/objectweb/asm/c0;-><init>([BI)V

    .line 135
    :goto_3
    iput-object v1, p1, Lorg/objectweb/asm/j;->i:Lorg/objectweb/asm/c0;

    .line 137
    add-int/2addr p2, v2

    .line 138
    mul-int/lit8 v0, v0, 0x2

    .line 140
    add-int/2addr v0, p2

    .line 141
    return v0

    .line 14
    nop

    :pswitch_data_0
    .packed-switch 0x10
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_5
        :pswitch_4
    .end packed-switch

    .line 17
    :pswitch_data_1
    .packed-switch 0x40
        :pswitch_2
        :pswitch_2
        :pswitch_4
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method private N(Lorg/objectweb/asm/s;Lorg/objectweb/asm/j;IZ)[I
    .locals 10

    .prologue
    .line 1
    iget-object v0, p2, Lorg/objectweb/asm/j;->c:[C

    .line 3
    invoke-virtual {p0, p3}, Lorg/objectweb/asm/e;->P(I)I

    .line 6
    move-result v1

    .line 7
    new-array v2, v1, [I

    .line 9
    add-int/lit8 p3, p3, 0x2

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v3, v1, :cond_4

    .line 14
    aput p3, v2, v3

    .line 16
    invoke-virtual {p0, p3}, Lorg/objectweb/asm/e;->z(I)I

    .line 19
    move-result v4

    .line 20
    ushr-int/lit8 v5, v4, 0x18

    .line 22
    const/16 v6, 0x17

    .line 24
    if-eq v5, v6, :cond_0

    .line 26
    packed-switch v5, :pswitch_data_0

    .line 29
    packed-switch v5, :pswitch_data_1

    .line 32
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 34
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 37
    throw p1

    .line 38
    :pswitch_0
    add-int/lit8 p3, p3, 0x4

    .line 40
    goto :goto_2

    .line 41
    :pswitch_1
    add-int/lit8 v6, p3, 0x1

    .line 43
    invoke-virtual {p0, v6}, Lorg/objectweb/asm/e;->P(I)I

    .line 46
    move-result v6

    .line 47
    add-int/lit8 p3, p3, 0x3

    .line 49
    :goto_1
    add-int/lit8 v7, v6, -0x1

    .line 51
    if-lez v6, :cond_1

    .line 53
    invoke-virtual {p0, p3}, Lorg/objectweb/asm/e;->P(I)I

    .line 56
    move-result v6

    .line 57
    add-int/lit8 v8, p3, 0x2

    .line 59
    invoke-virtual {p0, v8}, Lorg/objectweb/asm/e;->P(I)I

    .line 62
    move-result v8

    .line 63
    add-int/lit8 p3, p3, 0x6

    .line 65
    iget-object v9, p2, Lorg/objectweb/asm/j;->g:[Lorg/objectweb/asm/r;

    .line 67
    invoke-direct {p0, v6, v9}, Lorg/objectweb/asm/e;->f(I[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/r;

    .line 70
    add-int/2addr v6, v8

    .line 71
    iget-object v8, p2, Lorg/objectweb/asm/j;->g:[Lorg/objectweb/asm/r;

    .line 73
    invoke-direct {p0, v6, v8}, Lorg/objectweb/asm/e;->f(I[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/r;

    .line 76
    move v6, v7

    .line 77
    goto :goto_1

    .line 78
    :cond_0
    :pswitch_2
    add-int/lit8 p3, p3, 0x3

    .line 80
    :cond_1
    :goto_2
    invoke-virtual {p0, p3}, Lorg/objectweb/asm/e;->r(I)I

    .line 83
    move-result v6

    .line 84
    const/16 v7, 0x42

    .line 86
    const/4 v8, 0x0

    .line 87
    const/4 v9, 0x1

    .line 88
    if-ne v5, v7, :cond_3

    .line 90
    if-nez v6, :cond_2

    .line 92
    goto :goto_3

    .line 93
    :cond_2
    new-instance v8, Lorg/objectweb/asm/c0;

    .line 95
    iget-object v5, p0, Lorg/objectweb/asm/e;->c:[B

    .line 97
    invoke-direct {v8, v5, p3}, Lorg/objectweb/asm/c0;-><init>([BI)V

    .line 100
    :goto_3
    const/4 v5, 0x2

    .line 101
    invoke-static {v6, v5, v9, p3}, Landroidx/compose/runtime/composer/gapbuffer/b;->a(IIII)I

    .line 104
    move-result p3

    .line 105
    invoke-virtual {p0, p3, v0}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 108
    move-result-object v5

    .line 109
    add-int/lit8 p3, p3, 0x2

    .line 111
    and-int/lit16 v4, v4, -0x100

    .line 113
    invoke-virtual {p1, v4, v8, v5, p4}, Lorg/objectweb/asm/s;->B(ILorg/objectweb/asm/c0;Ljava/lang/String;Z)Lorg/objectweb/asm/a;

    .line 116
    move-result-object v4

    .line 117
    invoke-direct {p0, v4, p3, v9, v0}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    .line 120
    move-result p3

    .line 121
    goto :goto_4

    .line 122
    :cond_3
    const/4 v4, 0x2

    .line 123
    const/4 v5, 0x3

    .line 124
    invoke-static {v6, v4, v5, p3}, Landroidx/compose/runtime/composer/gapbuffer/b;->a(IIII)I

    .line 127
    move-result p3

    .line 128
    invoke-direct {p0, v8, p3, v9, v0}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    .line 131
    move-result p3

    .line 132
    :goto_4
    add-int/lit8 v3, v3, 0x1

    .line 134
    goto :goto_0

    .line 135
    :cond_4
    return-object v2

    .line 26
    nop

    :pswitch_data_0
    .packed-switch 0x10
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch

    .line 29
    :pswitch_data_1
    .packed-switch 0x40
        :pswitch_1
        :pswitch_1
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method private Q(II[C)Ljava/lang/String;
    .locals 7

    .prologue
    .line 1
    add-int/2addr p2, p1

    .line 2
    iget-object v0, p0, Lorg/objectweb/asm/e;->c:[B

    .line 4
    const/4 v1, 0x0

    .line 5
    move v2, v1

    .line 6
    :goto_0
    if-ge p1, p2, :cond_2

    .line 8
    add-int/lit8 v3, p1, 0x1

    .line 10
    aget-byte v4, v0, p1

    .line 12
    and-int/lit16 v5, v4, 0x80

    .line 14
    if-nez v5, :cond_0

    .line 16
    add-int/lit8 p1, v2, 0x1

    .line 18
    and-int/lit8 v4, v4, 0x7f

    .line 20
    int-to-char v4, v4

    .line 21
    aput-char v4, p3, v2

    .line 23
    move v2, p1

    .line 24
    move p1, v3

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    and-int/lit16 v5, v4, 0xe0

    .line 28
    const/16 v6, 0xc0

    .line 30
    if-ne v5, v6, :cond_1

    .line 32
    add-int/lit8 v5, v2, 0x1

    .line 34
    and-int/lit8 v4, v4, 0x1f

    .line 36
    shl-int/lit8 v4, v4, 0x6

    .line 38
    add-int/lit8 p1, p1, 0x2

    .line 40
    aget-byte v3, v0, v3

    .line 42
    and-int/lit8 v3, v3, 0x3f

    .line 44
    add-int/2addr v4, v3

    .line 45
    int-to-char v3, v4

    .line 46
    aput-char v3, p3, v2

    .line 48
    :goto_1
    move v2, v5

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    add-int/lit8 v5, v2, 0x1

    .line 52
    and-int/lit8 v4, v4, 0xf

    .line 54
    shl-int/lit8 v4, v4, 0xc

    .line 56
    add-int/lit8 v6, p1, 0x2

    .line 58
    aget-byte v3, v0, v3

    .line 60
    and-int/lit8 v3, v3, 0x3f

    .line 62
    shl-int/lit8 v3, v3, 0x6

    .line 64
    add-int/2addr v4, v3

    .line 65
    add-int/lit8 p1, p1, 0x3

    .line 67
    aget-byte v3, v0, v6

    .line 69
    and-int/lit8 v3, v3, 0x3f

    .line 71
    add-int/2addr v4, v3

    .line 72
    int-to-char v3, v4

    .line 73
    aput-char v3, p3, v2

    .line 75
    goto :goto_1

    .line 76
    :cond_2
    new-instance p1, Ljava/lang/String;

    .line 78
    invoke-direct {p1, p3, v1, v2}, Ljava/lang/String;-><init>([CII)V

    .line 81
    return-object p1
.end method

.method private S(I[Ljava/lang/Object;I[C[Lorg/objectweb/asm/r;)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/e;->c:[B

    .line 3
    add-int/lit8 v1, p1, 0x1

    .line 5
    aget-byte v0, v0, p1

    .line 7
    and-int/lit16 v0, v0, 0xff

    .line 9
    packed-switch v0, :pswitch_data_0

    .line 12
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 14
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 17
    throw p1

    .line 18
    :pswitch_0
    invoke-virtual {p0, v1}, Lorg/objectweb/asm/e;->P(I)I

    .line 21
    move-result p4

    .line 22
    invoke-direct {p0, p4, p5}, Lorg/objectweb/asm/e;->f(I[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/r;

    .line 25
    move-result-object p4

    .line 26
    aput-object p4, p2, p3

    .line 28
    :goto_0
    add-int/lit8 p1, p1, 0x3

    .line 30
    return p1

    .line 31
    :pswitch_1
    invoke-virtual {p0, v1, p4}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    .line 34
    move-result-object p4

    .line 35
    aput-object p4, p2, p3

    .line 37
    goto :goto_0

    .line 38
    :pswitch_2
    sget-object p1, Lorg/objectweb/asm/w;->F0:Ljava/lang/Integer;

    .line 40
    aput-object p1, p2, p3

    .line 42
    return v1

    .line 43
    :pswitch_3
    sget-object p1, Lorg/objectweb/asm/w;->E0:Ljava/lang/Integer;

    .line 45
    aput-object p1, p2, p3

    .line 47
    return v1

    .line 48
    :pswitch_4
    sget-object p1, Lorg/objectweb/asm/w;->D0:Ljava/lang/Integer;

    .line 50
    aput-object p1, p2, p3

    .line 52
    return v1

    .line 53
    :pswitch_5
    sget-object p1, Lorg/objectweb/asm/w;->C0:Ljava/lang/Integer;

    .line 55
    aput-object p1, p2, p3

    .line 57
    return v1

    .line 58
    :pswitch_6
    sget-object p1, Lorg/objectweb/asm/w;->B0:Ljava/lang/Integer;

    .line 60
    aput-object p1, p2, p3

    .line 62
    return v1

    .line 63
    :pswitch_7
    sget-object p1, Lorg/objectweb/asm/w;->A0:Ljava/lang/Integer;

    .line 65
    aput-object p1, p2, p3

    .line 67
    return v1

    .line 68
    :pswitch_8
    sget-object p1, Lorg/objectweb/asm/w;->z0:Ljava/lang/Integer;

    .line 70
    aput-object p1, p2, p3

    .line 72
    return v1

    .line 9
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static c(Ljava/io/InputStream;)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/io/InputStream;->available()I

    .line 4
    move-result p0

    .line 5
    const/16 v0, 0x100

    .line 7
    if-ge p0, v0, :cond_0

    .line 9
    const/16 p0, 0x1000

    .line 11
    return p0

    .line 12
    :cond_0
    const/high16 v0, 0x100000

    .line 14
    invoke-static {p0, v0}, Ljava/lang/Math;->min(II)I

    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method private d(Lorg/objectweb/asm/j;)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p1, Lorg/objectweb/asm/j;->f:Ljava/lang/String;

    .line 3
    iget-object v1, p1, Lorg/objectweb/asm/j;->q:[Ljava/lang/Object;

    .line 5
    iget v2, p1, Lorg/objectweb/asm/j;->d:I

    .line 7
    and-int/lit8 v2, v2, 0x8

    .line 9
    const/4 v3, 0x1

    .line 10
    const/4 v4, 0x0

    .line 11
    if-nez v2, :cond_1

    .line 13
    const-string v2, "<init>"

    .line 15
    iget-object v5, p1, Lorg/objectweb/asm/j;->e:Ljava/lang/String;

    .line 17
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 23
    sget-object v2, Lorg/objectweb/asm/w;->F0:Ljava/lang/Integer;

    .line 25
    aput-object v2, v1, v4

    .line 27
    :goto_0
    move v4, v3

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    iget v2, p0, Lorg/objectweb/asm/e;->b:I

    .line 31
    add-int/lit8 v2, v2, 0x2

    .line 33
    iget-object v5, p1, Lorg/objectweb/asm/j;->c:[C

    .line 35
    invoke-virtual {p0, v2, v5}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    .line 38
    move-result-object v2

    .line 39
    aput-object v2, v1, v4

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    :goto_1
    move v2, v3

    .line 43
    :goto_2
    add-int/lit8 v5, v2, 0x1

    .line 45
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 48
    move-result v6

    .line 49
    const/16 v7, 0x46

    .line 51
    if-eq v6, v7, :cond_9

    .line 53
    const/16 v7, 0x3b

    .line 55
    const/16 v8, 0x4c

    .line 57
    if-eq v6, v8, :cond_7

    .line 59
    const/16 v9, 0x53

    .line 61
    if-eq v6, v9, :cond_6

    .line 63
    const/16 v9, 0x49

    .line 65
    if-eq v6, v9, :cond_6

    .line 67
    const/16 v9, 0x4a

    .line 69
    if-eq v6, v9, :cond_5

    .line 71
    const/16 v9, 0x5a

    .line 73
    if-eq v6, v9, :cond_6

    .line 75
    const/16 v9, 0x5b

    .line 77
    if-eq v6, v9, :cond_2

    .line 79
    packed-switch v6, :pswitch_data_0

    .line 82
    iput v4, p1, Lorg/objectweb/asm/j;->o:I

    .line 84
    return-void

    .line 85
    :pswitch_0
    add-int/lit8 v2, v4, 0x1

    .line 87
    sget-object v6, Lorg/objectweb/asm/w;->C0:Ljava/lang/Integer;

    .line 89
    aput-object v6, v1, v4

    .line 91
    :goto_3
    move v4, v2

    .line 92
    move v2, v5

    .line 93
    goto :goto_2

    .line 94
    :cond_2
    :goto_4
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 97
    move-result v6

    .line 98
    if-ne v6, v9, :cond_3

    .line 100
    add-int/lit8 v5, v5, 0x1

    .line 102
    goto :goto_4

    .line 103
    :cond_3
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 106
    move-result v6

    .line 107
    if-ne v6, v8, :cond_4

    .line 109
    :goto_5
    add-int/lit8 v5, v5, 0x1

    .line 111
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 114
    move-result v6

    .line 115
    if-eq v6, v7, :cond_4

    .line 117
    goto :goto_5

    .line 118
    :cond_4
    add-int/lit8 v6, v4, 0x1

    .line 120
    add-int/2addr v5, v3

    .line 121
    invoke-virtual {v0, v2, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 124
    move-result-object v2

    .line 125
    aput-object v2, v1, v4

    .line 127
    move v2, v5

    .line 128
    move v4, v6

    .line 129
    goto :goto_2

    .line 130
    :cond_5
    add-int/lit8 v2, v4, 0x1

    .line 132
    sget-object v6, Lorg/objectweb/asm/w;->D0:Ljava/lang/Integer;

    .line 134
    aput-object v6, v1, v4

    .line 136
    goto :goto_3

    .line 137
    :cond_6
    :pswitch_1
    add-int/lit8 v2, v4, 0x1

    .line 139
    sget-object v6, Lorg/objectweb/asm/w;->A0:Ljava/lang/Integer;

    .line 141
    aput-object v6, v1, v4

    .line 143
    goto :goto_3

    .line 144
    :cond_7
    move v2, v5

    .line 145
    :goto_6
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 148
    move-result v6

    .line 149
    if-eq v6, v7, :cond_8

    .line 151
    add-int/lit8 v2, v2, 0x1

    .line 153
    goto :goto_6

    .line 154
    :cond_8
    add-int/lit8 v6, v4, 0x1

    .line 156
    add-int/lit8 v7, v2, 0x1

    .line 158
    invoke-virtual {v0, v5, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 161
    move-result-object v2

    .line 162
    aput-object v2, v1, v4

    .line 164
    move v4, v6

    .line 165
    move v2, v7

    .line 166
    goto :goto_2

    .line 167
    :cond_9
    add-int/lit8 v2, v4, 0x1

    .line 169
    sget-object v6, Lorg/objectweb/asm/w;->B0:Ljava/lang/Integer;

    .line 171
    aput-object v6, v1, v4

    .line 173
    goto :goto_3

    .line 79
    nop

    :pswitch_data_0
    .packed-switch 0x42
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private e(I[Lorg/objectweb/asm/r;)V
    .locals 1

    .prologue
    .line 1
    aget-object v0, p2, p1

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-virtual {p0, p1, p2}, Lorg/objectweb/asm/e;->A(I[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/r;

    .line 8
    move-result-object p1

    .line 9
    iget-short p2, p1, Lorg/objectweb/asm/r;->b:S

    .line 11
    or-int/lit8 p2, p2, 0x1

    .line 13
    int-to-short p2, p2

    .line 14
    iput-short p2, p1, Lorg/objectweb/asm/r;->b:S

    .line 16
    :cond_0
    return-void
.end method

.method private f(I[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/r;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/objectweb/asm/e;->A(I[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/r;

    .line 4
    move-result-object p1

    .line 5
    iget-short p2, p1, Lorg/objectweb/asm/r;->b:S

    .line 7
    and-int/lit8 p2, p2, -0x2

    .line 9
    int-to-short p2, p2

    .line 10
    iput-short p2, p1, Lorg/objectweb/asm/r;->b:S

    .line 12
    return-object p1
.end method

.method private o([II)I
    .locals 2

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    array-length v0, p1

    .line 4
    if-ge p2, v0, :cond_1

    .line 6
    aget v0, p1, p2

    .line 8
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/e;->r(I)I

    .line 11
    move-result v0

    .line 12
    const/16 v1, 0x43

    .line 14
    if-ge v0, v1, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    aget p1, p1, p2

    .line 19
    add-int/lit8 p1, p1, 0x1

    .line 21
    invoke-virtual {p0, p1}, Lorg/objectweb/asm/e;->P(I)I

    .line 24
    move-result p1

    .line 25
    return p1

    .line 26
    :cond_1
    :goto_0
    const/4 p1, -0x1

    .line 27
    return p1
.end method

.method private p([Lorg/objectweb/asm/c;Ljava/lang/String;II[CI[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/c;
    .locals 9

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_1

    .line 5
    aget-object v2, p1, v1

    .line 7
    iget-object v3, v2, Lorg/objectweb/asm/c;->a:Ljava/lang/String;

    .line 9
    invoke-virtual {v3, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_0

    .line 15
    move-object v3, p0

    .line 16
    move v4, p3

    .line 17
    move v5, p4

    .line 18
    move-object v6, p5

    .line 19
    move v7, p6

    .line 20
    move-object/from16 v8, p7

    .line 22
    invoke-virtual/range {v2 .. v8}, Lorg/objectweb/asm/c;->k(Lorg/objectweb/asm/e;II[CI[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/c;

    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    new-instance v0, Lorg/objectweb/asm/c;

    .line 32
    invoke-direct {v0, p2}, Lorg/objectweb/asm/c;-><init>(Ljava/lang/String;)V

    .line 35
    const/4 v6, 0x0

    .line 36
    const/4 v4, 0x0

    .line 37
    const/4 v5, -0x1

    .line 38
    move-object v1, p0

    .line 39
    move v2, p3

    .line 40
    move v3, p4

    .line 41
    invoke-virtual/range {v0 .. v6}, Lorg/objectweb/asm/c;->k(Lorg/objectweb/asm/e;II[CI[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/c;

    .line 44
    move-result-object p1

    .line 45
    return-object p1
.end method

.method private q(I)[I
    .locals 6

    .prologue
    .line 1
    new-array p1, p1, [C

    .line 3
    invoke-virtual {p0}, Lorg/objectweb/asm/e;->i()I

    .line 6
    move-result v0

    .line 7
    add-int/lit8 v1, v0, -0x2

    .line 9
    invoke-virtual {p0, v1}, Lorg/objectweb/asm/e;->P(I)I

    .line 12
    move-result v1

    .line 13
    :goto_0
    if-lez v1, :cond_2

    .line 15
    invoke-virtual {p0, v0, p1}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 18
    move-result-object v2

    .line 19
    add-int/lit8 v3, v0, 0x2

    .line 21
    invoke-virtual {p0, v3}, Lorg/objectweb/asm/e;->z(I)I

    .line 24
    move-result v3

    .line 25
    add-int/lit8 v4, v0, 0x6

    .line 27
    const-string v5, "BootstrapMethods"

    .line 29
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 35
    invoke-virtual {p0, v4}, Lorg/objectweb/asm/e;->P(I)I

    .line 38
    move-result p1

    .line 39
    new-array v1, p1, [I

    .line 41
    add-int/lit8 v0, v0, 0x8

    .line 43
    const/4 v2, 0x0

    .line 44
    :goto_1
    if-ge v2, p1, :cond_0

    .line 46
    aput v0, v1, v2

    .line 48
    add-int/lit8 v3, v0, 0x2

    .line 50
    invoke-virtual {p0, v3}, Lorg/objectweb/asm/e;->P(I)I

    .line 53
    move-result v3

    .line 54
    mul-int/lit8 v3, v3, 0x2

    .line 56
    add-int/lit8 v3, v3, 0x4

    .line 58
    add-int/2addr v0, v3

    .line 59
    add-int/lit8 v2, v2, 0x1

    .line 61
    goto :goto_1

    .line 62
    :cond_0
    return-object v1

    .line 63
    :cond_1
    add-int v0, v4, v3

    .line 65
    add-int/lit8 v1, v1, -0x1

    .line 67
    goto :goto_0

    .line 68
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 70
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 73
    throw p1
.end method

.method private t(Lorg/objectweb/asm/s;Lorg/objectweb/asm/j;I)V
    .locals 39

    .prologue
    move-object/from16 v0, p0

    move-object/from16 v8, p1

    move-object/from16 v9, p2

    move/from16 v6, p3

    .line 1
    iget-object v10, v0, Lorg/objectweb/asm/e;->c:[B

    .line 2
    iget-object v5, v9, Lorg/objectweb/asm/j;->c:[C

    .line 3
    invoke-virtual {v0, v6}, Lorg/objectweb/asm/e;->P(I)I

    move-result v11

    add-int/lit8 v1, v6, 0x2

    .line 4
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/e;->P(I)I

    move-result v12

    add-int/lit8 v1, v6, 0x4

    .line 5
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/e;->z(I)I

    move-result v13

    add-int/lit8 v14, v6, 0x8

    .line 6
    iget-object v1, v0, Lorg/objectweb/asm/e;->c:[B

    array-length v1, v1

    sub-int/2addr v1, v14

    if-gt v13, v1, :cond_41

    add-int v15, v14, v13

    add-int/lit8 v1, v13, 0x1

    .line 7
    new-array v7, v1, [Lorg/objectweb/asm/r;

    iput-object v7, v9, Lorg/objectweb/asm/j;->g:[Lorg/objectweb/asm/r;

    move v1, v14

    :goto_0
    const/4 v2, 0x1

    const/16 v4, 0x84

    if-ge v1, v15, :cond_4

    sub-int v16, v1, v14

    const/16 v17, 0x8

    .line 8
    aget-byte v3, v10, v1

    and-int/lit16 v3, v3, 0xff

    packed-switch v3, :pswitch_data_0

    .line 9
    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-direct {v1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v1

    :pswitch_0
    add-int/lit8 v2, v1, 0x1

    .line 10
    invoke-virtual {v0, v2}, Lorg/objectweb/asm/e;->P(I)I

    move-result v2

    add-int v2, v2, v16

    invoke-direct {v0, v2, v7}, Lorg/objectweb/asm/e;->f(I[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/r;

    :goto_1
    :pswitch_1
    add-int/lit8 v1, v1, 0x3

    goto :goto_0

    :pswitch_2
    add-int/lit8 v2, v1, 0x1

    .line 11
    invoke-virtual {v0, v2}, Lorg/objectweb/asm/e;->z(I)I

    move-result v2

    add-int v2, v2, v16

    invoke-direct {v0, v2, v7}, Lorg/objectweb/asm/e;->f(I[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/r;

    :pswitch_3
    add-int/lit8 v1, v1, 0x5

    goto :goto_0

    :cond_0
    :pswitch_4
    add-int/lit8 v1, v1, 0x4

    goto :goto_0

    :pswitch_5
    add-int/lit8 v2, v1, 0x1

    .line 12
    aget-byte v2, v10, v2

    and-int/lit16 v2, v2, 0xff

    if-eq v2, v4, :cond_1

    const/16 v3, 0xa9

    if-eq v2, v3, :cond_0

    packed-switch v2, :pswitch_data_1

    packed-switch v2, :pswitch_data_2

    .line 13
    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-direct {v1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v1

    :cond_1
    add-int/lit8 v1, v1, 0x6

    goto :goto_0

    :pswitch_6
    and-int/lit8 v2, v16, 0x3

    rsub-int/lit8 v2, v2, 0x4

    add-int/2addr v2, v1

    .line 14
    invoke-virtual {v0, v2}, Lorg/objectweb/asm/e;->z(I)I

    move-result v1

    add-int v1, v1, v16

    invoke-direct {v0, v1, v7}, Lorg/objectweb/asm/e;->f(I[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/r;

    add-int/lit8 v1, v2, 0x4

    .line 15
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/e;->z(I)I

    move-result v1

    add-int/lit8 v2, v2, 0x8

    :goto_2
    add-int/lit8 v3, v1, -0x1

    if-lez v1, :cond_2

    add-int/lit8 v1, v2, 0x4

    .line 16
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/e;->z(I)I

    move-result v1

    add-int v1, v1, v16

    invoke-direct {v0, v1, v7}, Lorg/objectweb/asm/e;->f(I[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/r;

    add-int/lit8 v2, v2, 0x8

    move v1, v3

    goto :goto_2

    :cond_2
    move v1, v2

    goto :goto_0

    :pswitch_7
    and-int/lit8 v3, v16, 0x3

    rsub-int/lit8 v3, v3, 0x4

    add-int/2addr v3, v1

    .line 17
    invoke-virtual {v0, v3}, Lorg/objectweb/asm/e;->z(I)I

    move-result v1

    add-int v1, v1, v16

    invoke-direct {v0, v1, v7}, Lorg/objectweb/asm/e;->f(I[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/r;

    add-int/lit8 v1, v3, 0x8

    .line 18
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/e;->z(I)I

    move-result v1

    add-int/lit8 v4, v3, 0x4

    invoke-virtual {v0, v4}, Lorg/objectweb/asm/e;->z(I)I

    move-result v4

    sub-int/2addr v1, v4

    add-int/2addr v1, v2

    add-int/lit8 v3, v3, 0xc

    :goto_3
    add-int/lit8 v2, v1, -0x1

    if-lez v1, :cond_3

    .line 19
    invoke-virtual {v0, v3}, Lorg/objectweb/asm/e;->z(I)I

    move-result v1

    add-int v1, v1, v16

    invoke-direct {v0, v1, v7}, Lorg/objectweb/asm/e;->f(I[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/r;

    add-int/lit8 v3, v3, 0x4

    move v1, v2

    goto :goto_3

    :cond_3
    move v1, v3

    goto/16 :goto_0

    :pswitch_8
    add-int/lit8 v2, v1, 0x1

    .line 20
    invoke-virtual {v0, v2}, Lorg/objectweb/asm/e;->I(I)S

    move-result v2

    add-int v2, v2, v16

    invoke-direct {v0, v2, v7}, Lorg/objectweb/asm/e;->f(I[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/r;

    goto/16 :goto_1

    :pswitch_9
    add-int/lit8 v1, v1, 0x2

    goto/16 :goto_0

    :pswitch_a
    add-int/lit8 v1, v1, 0x1

    goto/16 :goto_0

    :cond_4
    const/16 v17, 0x8

    .line 21
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/e;->P(I)I

    move-result v3

    add-int/lit8 v1, v1, 0x2

    :goto_4
    add-int/lit8 v16, v3, -0x1

    if-lez v3, :cond_5

    .line 22
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/e;->P(I)I

    move-result v3

    invoke-direct {v0, v3, v7}, Lorg/objectweb/asm/e;->f(I[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/r;

    move-result-object v3

    add-int/lit8 v4, v1, 0x2

    .line 23
    invoke-virtual {v0, v4}, Lorg/objectweb/asm/e;->P(I)I

    move-result v4

    invoke-direct {v0, v4, v7}, Lorg/objectweb/asm/e;->f(I[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/r;

    move-result-object v4

    add-int/lit8 v2, v1, 0x4

    .line 24
    invoke-virtual {v0, v2}, Lorg/objectweb/asm/e;->P(I)I

    move-result v2

    invoke-direct {v0, v2, v7}, Lorg/objectweb/asm/e;->f(I[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/r;

    move-result-object v2

    .line 25
    iget-object v6, v0, Lorg/objectweb/asm/e;->d:[I

    move-object/from16 v20, v6

    add-int/lit8 v6, v1, 0x6

    invoke-virtual {v0, v6}, Lorg/objectweb/asm/e;->P(I)I

    move-result v6

    aget v6, v20, v6

    invoke-virtual {v0, v6, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v6

    add-int/lit8 v1, v1, 0x8

    .line 26
    invoke-virtual {v8, v3, v4, v2, v6}, Lorg/objectweb/asm/s;->C(Lorg/objectweb/asm/r;Lorg/objectweb/asm/r;Lorg/objectweb/asm/r;Ljava/lang/String;)V

    move/from16 v6, p3

    move/from16 v3, v16

    const/4 v2, 0x1

    const/16 v4, 0x84

    goto :goto_4

    .line 27
    :cond_5
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/e;->P(I)I

    move-result v2

    add-int/lit8 v1, v1, 0x2

    const/4 v6, 0x0

    const/16 v16, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x1

    const/16 v25, 0x0

    const/16 v26, 0x0

    :goto_5
    add-int/lit8 v20, v2, -0x1

    if-lez v2, :cond_f

    .line 28
    invoke-virtual {v0, v1, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v2

    add-int/lit8 v3, v1, 0x2

    .line 29
    invoke-virtual {v0, v3}, Lorg/objectweb/asm/e;->z(I)I

    move-result v3

    move/from16 v28, v3

    add-int/lit8 v3, v1, 0x6

    .line 30
    const-string v4, "LocalVariableTable"

    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_8

    .line 31
    iget v2, v9, Lorg/objectweb/asm/j;->b:I

    and-int/lit8 v2, v2, 0x2

    if-nez v2, :cond_7

    .line 32
    invoke-virtual {v0, v3}, Lorg/objectweb/asm/e;->P(I)I

    move-result v2

    add-int/lit8 v1, v1, 0x8

    :goto_6
    add-int/lit8 v4, v2, -0x1

    if-lez v2, :cond_6

    .line 33
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/e;->P(I)I

    move-result v2

    .line 34
    invoke-direct {v0, v2, v7}, Lorg/objectweb/asm/e;->e(I[Lorg/objectweb/asm/r;)V

    move/from16 v25, v1

    add-int/lit8 v1, v25, 0x2

    .line 35
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/e;->P(I)I

    move-result v1

    add-int/2addr v1, v2

    .line 36
    invoke-direct {v0, v1, v7}, Lorg/objectweb/asm/e;->e(I[Lorg/objectweb/asm/r;)V

    add-int/lit8 v1, v25, 0xa

    move v2, v4

    goto :goto_6

    :cond_6
    move/from16 v25, v3

    :cond_7
    :goto_7
    move-object v1, v6

    move/from16 v8, v17

    const/16 v19, 0x1

    :goto_8
    move-object v6, v0

    move-object v0, v7

    goto/16 :goto_a

    .line 37
    :cond_8
    const-string v4, "LocalVariableTypeTable"

    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_9

    move/from16 v26, v3

    goto :goto_7

    .line 38
    :cond_9
    const-string v4, "LineNumberTable"

    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_a

    .line 39
    iget v2, v9, Lorg/objectweb/asm/j;->b:I

    and-int/lit8 v2, v2, 0x2

    if-nez v2, :cond_7

    .line 40
    invoke-virtual {v0, v3}, Lorg/objectweb/asm/e;->P(I)I

    move-result v2

    add-int/lit8 v1, v1, 0x8

    :goto_9
    add-int/lit8 v4, v2, -0x1

    if-lez v2, :cond_7

    .line 41
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/e;->P(I)I

    move-result v2

    move/from16 v29, v1

    add-int/lit8 v1, v29, 0x2

    .line 42
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/e;->P(I)I

    move-result v1

    add-int/lit8 v29, v29, 0x4

    .line 43
    invoke-direct {v0, v2, v7}, Lorg/objectweb/asm/e;->e(I[Lorg/objectweb/asm/r;)V

    .line 44
    aget-object v2, v7, v2

    invoke-virtual {v2, v1}, Lorg/objectweb/asm/r;->c(I)V

    move v2, v4

    move/from16 v1, v29

    goto :goto_9

    .line 45
    :cond_a
    const-string v4, "RuntimeVisibleTypeAnnotations"

    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_b

    const/4 v4, 0x1

    .line 46
    invoke-direct {v0, v8, v9, v3, v4}, Lorg/objectweb/asm/e;->N(Lorg/objectweb/asm/s;Lorg/objectweb/asm/j;IZ)[I

    move-result-object v1

    move-object v6, v0

    move/from16 v19, v4

    move-object v0, v7

    move/from16 v8, v17

    goto/16 :goto_a

    .line 47
    :cond_b
    const-string v4, "RuntimeInvisibleTypeAnnotations"

    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_c

    const/4 v4, 0x0

    .line 48
    invoke-direct {v0, v8, v9, v3, v4}, Lorg/objectweb/asm/e;->N(Lorg/objectweb/asm/s;Lorg/objectweb/asm/j;IZ)[I

    move-result-object v1

    move-object/from16 v21, v1

    goto :goto_7

    .line 49
    :cond_c
    const-string v4, "StackMapTable"

    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_d

    .line 50
    iget v2, v9, Lorg/objectweb/asm/j;->b:I

    and-int/lit8 v2, v2, 0x4

    if-nez v2, :cond_7

    add-int/lit8 v1, v1, 0x8

    add-int v2, v3, v28

    move/from16 v16, v1

    move/from16 v22, v2

    goto/16 :goto_7

    .line 51
    :cond_d
    const-string v4, "StackMap"

    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_e

    .line 52
    iget v2, v9, Lorg/objectweb/asm/j;->b:I

    and-int/lit8 v2, v2, 0x4

    if-nez v2, :cond_7

    add-int/lit8 v1, v1, 0x8

    add-int v2, v3, v28

    move/from16 v16, v1

    move/from16 v22, v2

    move-object v1, v6

    move/from16 v8, v17

    const/16 v19, 0x1

    const/16 v24, 0x0

    goto/16 :goto_8

    .line 53
    :cond_e
    iget-object v1, v9, Lorg/objectweb/asm/j;->a:[Lorg/objectweb/asm/c;

    move-object/from16 v31, v6

    move/from16 v8, v17

    move/from16 v4, v28

    const/16 v19, 0x1

    move/from16 v6, p3

    .line 54
    invoke-direct/range {v0 .. v7}, Lorg/objectweb/asm/e;->p([Lorg/objectweb/asm/c;Ljava/lang/String;II[CI[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/c;

    move-result-object v1

    move-object v6, v0

    move-object v0, v7

    move-object/from16 v7, v23

    .line 55
    iput-object v7, v1, Lorg/objectweb/asm/c;->c:Lorg/objectweb/asm/c;

    move-object/from16 v23, v1

    move-object/from16 v1, v31

    :goto_a
    add-int v2, v3, v28

    move-object v7, v0

    move-object v0, v6

    move/from16 v17, v8

    move-object/from16 v8, p1

    move-object v6, v1

    move v1, v2

    move/from16 v2, v20

    goto/16 :goto_5

    :cond_f
    move-object/from16 v31, v6

    move/from16 v8, v17

    const/16 v19, 0x1

    move-object v6, v0

    move-object v0, v7

    move-object/from16 v7, v23

    .line 56
    iget v1, v9, Lorg/objectweb/asm/j;->b:I

    and-int/2addr v1, v8

    if-eqz v1, :cond_10

    move/from16 v2, v19

    goto :goto_b

    :cond_10
    const/4 v2, 0x0

    :goto_b
    const/4 v1, -0x1

    if-eqz v16, :cond_15

    .line 57
    iput v1, v9, Lorg/objectweb/asm/j;->m:I

    const/4 v4, 0x0

    .line 58
    iput v4, v9, Lorg/objectweb/asm/j;->n:I

    .line 59
    iput v4, v9, Lorg/objectweb/asm/j;->o:I

    .line 60
    iput v4, v9, Lorg/objectweb/asm/j;->p:I

    .line 61
    new-array v3, v12, [Ljava/lang/Object;

    iput-object v3, v9, Lorg/objectweb/asm/j;->q:[Ljava/lang/Object;

    .line 62
    iput v4, v9, Lorg/objectweb/asm/j;->r:I

    .line 63
    new-array v3, v11, [Ljava/lang/Object;

    iput-object v3, v9, Lorg/objectweb/asm/j;->s:[Ljava/lang/Object;

    if-eqz v2, :cond_11

    .line 64
    invoke-direct {v6, v9}, Lorg/objectweb/asm/e;->d(Lorg/objectweb/asm/j;)V

    :cond_11
    move/from16 v3, v16

    :goto_c
    move/from16 v4, v22

    add-int/lit8 v1, v4, -0x2

    if-ge v3, v1, :cond_14

    .line 65
    aget-byte v1, v10, v3

    if-ne v1, v8, :cond_12

    add-int/lit8 v1, v3, 0x1

    .line 66
    invoke-virtual {v6, v1}, Lorg/objectweb/asm/e;->P(I)I

    move-result v1

    if-ltz v1, :cond_12

    if-ge v1, v13, :cond_12

    add-int v17, v14, v1

    move/from16 v18, v8

    .line 67
    aget-byte v8, v10, v17

    and-int/lit16 v8, v8, 0xff

    move/from16 v17, v2

    const/16 v2, 0xbb

    if-ne v8, v2, :cond_13

    .line 68
    invoke-direct {v6, v1, v0}, Lorg/objectweb/asm/e;->f(I[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/r;

    goto :goto_d

    :cond_12
    move/from16 v17, v2

    move/from16 v18, v8

    :cond_13
    :goto_d
    add-int/lit8 v3, v3, 0x1

    move/from16 v22, v4

    move/from16 v2, v17

    move/from16 v8, v18

    const/4 v1, -0x1

    goto :goto_c

    :cond_14
    :goto_e
    move/from16 v17, v2

    move/from16 v18, v8

    goto :goto_f

    :cond_15
    move/from16 v4, v22

    goto :goto_e

    :goto_f
    if-eqz v17, :cond_16

    .line 69
    iget v1, v9, Lorg/objectweb/asm/j;->b:I

    and-int/lit16 v1, v1, 0x100

    if-eqz v1, :cond_16

    const/4 v1, -0x1

    const/4 v3, 0x0

    move/from16 v22, v4

    const/4 v4, 0x0

    move-object v2, v5

    const/4 v5, 0x0

    move-object v8, v2

    move-object/from16 v20, v10

    move v2, v12

    move/from16 v10, v17

    move-object v12, v0

    move-object/from16 v17, v7

    move/from16 v7, v22

    move-object/from16 v0, p1

    move/from16 v22, v13

    const/4 v13, -0x1

    .line 70
    invoke-virtual/range {v0 .. v5}, Lorg/objectweb/asm/s;->h(II[Ljava/lang/Object;I[Ljava/lang/Object;)V

    :goto_10
    move-object/from16 v1, v31

    const/4 v4, 0x0

    goto :goto_11

    :cond_16
    move-object v8, v5

    move-object/from16 v20, v10

    move v2, v12

    move/from16 v22, v13

    move/from16 v10, v17

    const/4 v13, -0x1

    move-object v12, v0

    move-object/from16 v17, v7

    move-object/from16 v0, p1

    move v7, v4

    goto :goto_10

    .line 71
    :goto_11
    invoke-direct {v6, v1, v4}, Lorg/objectweb/asm/e;->o([II)I

    move-result v3

    move-object/from16 v5, v21

    .line 72
    invoke-direct {v6, v5, v4}, Lorg/objectweb/asm/e;->o([II)I

    move-result v21

    .line 73
    iget v4, v9, Lorg/objectweb/asm/j;->b:I

    and-int/lit16 v4, v4, 0x100

    if-nez v4, :cond_17

    const/16 v4, 0x21

    move/from16 v23, v4

    goto :goto_12

    :cond_17
    const/16 v23, 0x0

    :goto_12
    move/from16 v4, v16

    move/from16 v16, v3

    move v3, v4

    move v13, v14

    move/from16 v28, v21

    const/4 v4, 0x0

    const/16 v21, 0x0

    const/16 v27, 0x0

    :goto_13
    if-ge v13, v15, :cond_33

    move/from16 v29, v13

    sub-int v13, v29, v14

    move-object/from16 v31, v1

    .line 74
    aget-object v1, v12, v13

    move/from16 v32, v2

    if-eqz v1, :cond_19

    .line 75
    iget v2, v9, Lorg/objectweb/asm/j;->b:I

    and-int/lit8 v2, v2, 0x2

    if-nez v2, :cond_18

    move/from16 v2, v19

    goto :goto_14

    :cond_18
    const/4 v2, 0x0

    :goto_14
    invoke-virtual {v1, v0, v2}, Lorg/objectweb/asm/r;->a(Lorg/objectweb/asm/s;Z)V

    :cond_19
    :goto_15
    if-eqz v3, :cond_20

    .line 76
    iget v1, v9, Lorg/objectweb/asm/j;->m:I

    const/4 v2, -0x1

    if-eq v1, v13, :cond_1b

    if-ne v1, v2, :cond_1a

    goto :goto_17

    :cond_1a
    move/from16 v34, v2

    :goto_16
    move-object/from16 v35, v5

    move/from16 v36, v14

    move/from16 v14, v24

    move/from16 v24, v15

    move-object/from16 v15, v31

    move/from16 v31, v11

    move v11, v3

    goto/16 :goto_1c

    :cond_1b
    :goto_17
    if-eq v1, v2, :cond_1e

    if-eqz v24, :cond_1c

    if-eqz v10, :cond_1d

    :cond_1c
    move/from16 v34, v2

    move-object/from16 v35, v5

    move/from16 v36, v14

    move/from16 v14, v24

    move/from16 v24, v15

    move-object/from16 v15, v31

    move/from16 v31, v11

    move v11, v3

    goto :goto_18

    .line 77
    :cond_1d
    iget v1, v9, Lorg/objectweb/asm/j;->n:I

    move v4, v2

    iget v2, v9, Lorg/objectweb/asm/j;->p:I

    move/from16 v33, v3

    iget-object v3, v9, Lorg/objectweb/asm/j;->q:[Ljava/lang/Object;

    move/from16 v34, v4

    iget v4, v9, Lorg/objectweb/asm/j;->r:I

    move-object/from16 v35, v5

    iget-object v5, v9, Lorg/objectweb/asm/j;->s:[Ljava/lang/Object;

    move/from16 v36, v14

    move/from16 v14, v24

    move/from16 v24, v15

    move-object/from16 v15, v31

    move/from16 v31, v11

    move/from16 v11, v33

    invoke-virtual/range {v0 .. v5}, Lorg/objectweb/asm/s;->h(II[Ljava/lang/Object;I[Ljava/lang/Object;)V

    goto :goto_19

    .line 78
    :goto_18
    iget v2, v9, Lorg/objectweb/asm/j;->o:I

    iget-object v3, v9, Lorg/objectweb/asm/j;->q:[Ljava/lang/Object;

    iget v4, v9, Lorg/objectweb/asm/j;->r:I

    iget-object v5, v9, Lorg/objectweb/asm/j;->s:[Ljava/lang/Object;

    const/4 v1, -0x1

    move-object/from16 v0, p1

    invoke-virtual/range {v0 .. v5}, Lorg/objectweb/asm/s;->h(II[Ljava/lang/Object;I[Ljava/lang/Object;)V

    :goto_19
    const/4 v4, 0x0

    goto :goto_1a

    :cond_1e
    move/from16 v34, v2

    move-object/from16 v35, v5

    move/from16 v36, v14

    move/from16 v14, v24

    move/from16 v24, v15

    move-object/from16 v15, v31

    move/from16 v31, v11

    move v11, v3

    :goto_1a
    if-ge v11, v7, :cond_1f

    .line 79
    invoke-direct {v6, v11, v14, v10, v9}, Lorg/objectweb/asm/e;->J(IZZLorg/objectweb/asm/j;)I

    move-result v3

    move-object/from16 v0, p1

    move/from16 v11, v31

    move-object/from16 v5, v35

    :goto_1b
    move-object/from16 v31, v15

    move/from16 v15, v24

    move/from16 v24, v14

    move/from16 v14, v36

    goto/16 :goto_15

    :cond_1f
    move-object/from16 v0, p1

    move/from16 v11, v31

    move-object/from16 v5, v35

    const/4 v3, 0x0

    goto :goto_1b

    :cond_20
    const/16 v34, -0x1

    goto/16 :goto_16

    :goto_1c
    if-eqz v4, :cond_22

    .line 80
    iget v0, v9, Lorg/objectweb/asm/j;->b:I

    and-int/lit8 v0, v0, 0x8

    if-eqz v0, :cond_21

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/16 v1, 0x100

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object/from16 v0, p1

    .line 81
    invoke-virtual/range {v0 .. v5}, Lorg/objectweb/asm/s;->h(II[Ljava/lang/Object;I[Ljava/lang/Object;)V

    goto :goto_1d

    :cond_21
    move-object/from16 v0, p1

    :goto_1d
    const/16 v33, 0x0

    goto :goto_1e

    :cond_22
    move-object/from16 v0, p1

    move/from16 v33, v4

    .line 82
    :goto_1e
    aget-byte v1, v20, v29

    and-int/lit16 v1, v1, 0xff

    const/16 v2, 0xc8

    packed-switch v1, :pswitch_data_3

    .line 83
    new-instance v0, Ljava/lang/AssertionError;

    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    throw v0

    :pswitch_b
    add-int/lit8 v1, v29, 0x1

    .line 84
    invoke-virtual {v6, v1}, Lorg/objectweb/asm/e;->z(I)I

    move-result v1

    add-int/2addr v1, v13

    aget-object v1, v12, v1

    .line 85
    invoke-virtual {v0, v2, v1}, Lorg/objectweb/asm/s;->n(ILorg/objectweb/asm/r;)V

    add-int/lit8 v1, v29, 0x5

    move/from16 p3, v7

    move/from16 v37, v10

    move/from16 v2, v16

    move/from16 v4, v19

    :goto_1f
    move/from16 v3, v21

    :goto_20
    const/16 v30, 0x84

    goto/16 :goto_32

    :pswitch_c
    const/16 v3, 0xda

    if-ge v1, v3, :cond_23

    add-int/lit8 v1, v1, -0x31

    goto :goto_21

    :cond_23
    add-int/lit8 v1, v1, -0x14

    :goto_21
    add-int/lit8 v3, v29, 0x1

    .line 86
    invoke-virtual {v6, v3}, Lorg/objectweb/asm/e;->P(I)I

    move-result v3

    add-int/2addr v3, v13

    aget-object v3, v12, v3

    const/16 v4, 0xa7

    if-eq v1, v4, :cond_26

    const/16 v5, 0xa8

    if-ne v1, v5, :cond_24

    goto :goto_23

    :cond_24
    if-ge v1, v4, :cond_25

    add-int/lit8 v1, v1, 0x1

    xor-int/lit8 v1, v1, 0x1

    add-int/lit8 v1, v1, -0x1

    goto :goto_22

    :cond_25
    xor-int/lit8 v1, v1, 0x1

    :goto_22
    add-int/lit8 v4, v13, 0x3

    .line 87
    invoke-direct {v6, v4, v12}, Lorg/objectweb/asm/e;->f(I[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/r;

    move-result-object v4

    .line 88
    invoke-virtual {v0, v1, v4}, Lorg/objectweb/asm/s;->n(ILorg/objectweb/asm/r;)V

    .line 89
    invoke-virtual {v0, v2, v3}, Lorg/objectweb/asm/s;->n(ILorg/objectweb/asm/r;)V

    move/from16 v2, v19

    goto :goto_24

    :cond_26
    :goto_23
    add-int/lit8 v1, v1, 0x21

    .line 90
    invoke-virtual {v0, v1, v3}, Lorg/objectweb/asm/s;->n(ILorg/objectweb/asm/r;)V

    move/from16 v2, v33

    :goto_24
    add-int/lit8 v1, v29, 0x3

    move v4, v2

    move/from16 p3, v7

    move/from16 v37, v10

    move/from16 v2, v16

    goto :goto_1f

    :pswitch_d
    sub-int v1, v1, v23

    add-int/lit8 v2, v29, 0x1

    .line 91
    invoke-virtual {v6, v2}, Lorg/objectweb/asm/e;->z(I)I

    move-result v2

    add-int/2addr v2, v13

    aget-object v2, v12, v2

    .line 92
    invoke-virtual {v0, v1, v2}, Lorg/objectweb/asm/s;->n(ILorg/objectweb/asm/r;)V

    add-int/lit8 v1, v29, 0x5

    :goto_25
    move/from16 p3, v7

    move/from16 v37, v10

    :goto_26
    move/from16 v2, v16

    move/from16 v3, v21

    move/from16 v4, v33

    goto :goto_20

    :pswitch_e
    add-int/lit8 v1, v29, 0x1

    .line 93
    invoke-virtual {v6, v1, v8}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    move-result-object v1

    add-int/lit8 v2, v29, 0x3

    aget-byte v2, v20, v2

    and-int/lit16 v2, v2, 0xff

    .line 94
    invoke-virtual {v0, v1, v2}, Lorg/objectweb/asm/s;->x(Ljava/lang/String;I)V

    add-int/lit8 v1, v29, 0x4

    goto :goto_25

    :pswitch_f
    add-int/lit8 v1, v29, 0x1

    .line 95
    aget-byte v1, v20, v1

    and-int/lit16 v1, v1, 0xff

    const/16 v2, 0x84

    if-ne v1, v2, :cond_27

    add-int/lit8 v1, v29, 0x2

    .line 96
    invoke-virtual {v6, v1}, Lorg/objectweb/asm/e;->P(I)I

    move-result v1

    add-int/lit8 v3, v29, 0x4

    invoke-virtual {v6, v3}, Lorg/objectweb/asm/e;->I(I)S

    move-result v3

    .line 97
    invoke-virtual {v0, v1, v3}, Lorg/objectweb/asm/s;->i(II)V

    add-int/lit8 v1, v29, 0x6

    :goto_27
    move/from16 v30, v2

    move/from16 p3, v7

    move/from16 v37, v10

    :goto_28
    move/from16 v2, v16

    move/from16 v3, v21

    move/from16 v4, v33

    goto/16 :goto_32

    :cond_27
    add-int/lit8 v3, v29, 0x2

    .line 98
    invoke-virtual {v6, v3}, Lorg/objectweb/asm/e;->P(I)I

    move-result v3

    invoke-virtual {v0, v1, v3}, Lorg/objectweb/asm/s;->F(II)V

    add-int/lit8 v1, v29, 0x4

    goto :goto_27

    :pswitch_10
    const/16 v2, 0x84

    add-int/lit8 v3, v29, 0x1

    .line 99
    invoke-virtual {v6, v3, v8}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    add-int/lit8 v1, v29, 0x3

    goto :goto_27

    :pswitch_11
    const/16 v2, 0x84

    .line 100
    iget-object v1, v6, Lorg/objectweb/asm/e;->d:[I

    add-int/lit8 v3, v29, 0x1

    invoke-virtual {v6, v3}, Lorg/objectweb/asm/e;->P(I)I

    move-result v3

    aget v1, v1, v3

    .line 101
    iget-object v3, v6, Lorg/objectweb/asm/e;->d:[I

    add-int/lit8 v4, v1, 0x2

    invoke-virtual {v6, v4}, Lorg/objectweb/asm/e;->P(I)I

    move-result v4

    aget v3, v3, v4

    .line 102
    invoke-virtual {v6, v3, v8}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v4

    add-int/lit8 v3, v3, 0x2

    .line 103
    invoke-virtual {v6, v3, v8}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v3

    .line 104
    iget-object v5, v6, Lorg/objectweb/asm/e;->g:[I

    invoke-virtual {v6, v1}, Lorg/objectweb/asm/e;->P(I)I

    move-result v1

    aget v1, v5, v1

    .line 105
    invoke-virtual {v6, v1}, Lorg/objectweb/asm/e;->P(I)I

    move-result v5

    invoke-virtual {v6, v5, v8}, Lorg/objectweb/asm/e;->u(I[C)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lorg/objectweb/asm/p;

    add-int/lit8 v2, v1, 0x2

    .line 106
    invoke-virtual {v6, v2}, Lorg/objectweb/asm/e;->P(I)I

    move-result v2

    move/from16 p3, v1

    new-array v1, v2, [Ljava/lang/Object;

    add-int/lit8 v37, p3, 0x4

    move/from16 p3, v37

    move/from16 v37, v10

    move/from16 v10, p3

    move/from16 p3, v7

    const/4 v7, 0x0

    :goto_29
    if-ge v7, v2, :cond_28

    move/from16 v38, v2

    .line 107
    invoke-virtual {v6, v10}, Lorg/objectweb/asm/e;->P(I)I

    move-result v2

    invoke-virtual {v6, v2, v8}, Lorg/objectweb/asm/e;->u(I[C)Ljava/lang/Object;

    move-result-object v2

    aput-object v2, v1, v7

    add-int/lit8 v10, v10, 0x2

    add-int/lit8 v7, v7, 0x1

    move/from16 v2, v38

    goto :goto_29

    .line 108
    :cond_28
    invoke-virtual {v0, v4, v3, v5, v1}, Lorg/objectweb/asm/s;->m(Ljava/lang/String;Ljava/lang/String;Lorg/objectweb/asm/p;[Ljava/lang/Object;)V

    add-int/lit8 v1, v29, 0x5

    goto/16 :goto_26

    :pswitch_12
    move/from16 p3, v7

    move/from16 v37, v10

    .line 109
    iget-object v2, v6, Lorg/objectweb/asm/e;->d:[I

    add-int/lit8 v3, v29, 0x1

    invoke-virtual {v6, v3}, Lorg/objectweb/asm/e;->P(I)I

    move-result v3

    aget v2, v2, v3

    .line 110
    iget-object v3, v6, Lorg/objectweb/asm/e;->d:[I

    add-int/lit8 v4, v2, 0x2

    invoke-virtual {v6, v4}, Lorg/objectweb/asm/e;->P(I)I

    move-result v4

    aget v3, v3, v4

    move v4, v2

    .line 111
    invoke-virtual {v6, v4, v8}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    move-result-object v2

    move v5, v3

    .line 112
    invoke-virtual {v6, v5, v8}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v3

    add-int/lit8 v5, v5, 0x2

    .line 113
    invoke-virtual {v6, v5, v8}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v5

    const/16 v7, 0xb6

    if-ge v1, v7, :cond_29

    .line 114
    invoke-virtual {v0, v1, v2, v3, v5}, Lorg/objectweb/asm/s;->g(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const/16 v30, 0x84

    goto :goto_2c

    :cond_29
    add-int/lit8 v4, v4, -0x1

    .line 115
    aget-byte v4, v20, v4

    const/16 v7, 0xb

    if-ne v4, v7, :cond_2a

    move-object v4, v5

    move/from16 v5, v19

    :goto_2a
    const/16 v30, 0x84

    goto :goto_2b

    :cond_2a
    move-object v4, v5

    const/4 v5, 0x0

    goto :goto_2a

    .line 116
    :goto_2b
    invoke-virtual/range {v0 .. v5}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    :goto_2c
    const/16 v2, 0xb9

    if-ne v1, v2, :cond_2b

    add-int/lit8 v1, v29, 0x5

    goto/16 :goto_28

    :cond_2b
    :goto_2d
    add-int/lit8 v1, v29, 0x3

    goto/16 :goto_28

    :pswitch_13
    move/from16 p3, v7

    move/from16 v37, v10

    const/16 v30, 0x84

    and-int/lit8 v1, v13, 0x3

    rsub-int/lit8 v1, v1, 0x4

    add-int v1, v1, v29

    .line 117
    invoke-virtual {v6, v1}, Lorg/objectweb/asm/e;->z(I)I

    move-result v2

    add-int/2addr v2, v13

    aget-object v2, v12, v2

    add-int/lit8 v3, v1, 0x4

    .line 118
    invoke-virtual {v6, v3}, Lorg/objectweb/asm/e;->z(I)I

    move-result v3

    add-int/lit8 v1, v1, 0x8

    .line 119
    new-array v4, v3, [I

    .line 120
    new-array v5, v3, [Lorg/objectweb/asm/r;

    const/4 v7, 0x0

    :goto_2e
    if-ge v7, v3, :cond_2c

    .line 121
    invoke-virtual {v6, v1}, Lorg/objectweb/asm/e;->z(I)I

    move-result v10

    aput v10, v4, v7

    add-int/lit8 v10, v1, 0x4

    .line 122
    invoke-virtual {v6, v10}, Lorg/objectweb/asm/e;->z(I)I

    move-result v10

    add-int/2addr v10, v13

    aget-object v10, v12, v10

    aput-object v10, v5, v7

    add-int/lit8 v1, v1, 0x8

    add-int/lit8 v7, v7, 0x1

    goto :goto_2e

    .line 123
    :cond_2c
    invoke-virtual {v0, v2, v4, v5}, Lorg/objectweb/asm/s;->t(Lorg/objectweb/asm/r;[I[Lorg/objectweb/asm/r;)V

    goto/16 :goto_28

    :pswitch_14
    move/from16 p3, v7

    move/from16 v37, v10

    const/16 v30, 0x84

    and-int/lit8 v1, v13, 0x3

    rsub-int/lit8 v1, v1, 0x4

    add-int v1, v1, v29

    .line 124
    invoke-virtual {v6, v1}, Lorg/objectweb/asm/e;->z(I)I

    move-result v2

    add-int/2addr v2, v13

    aget-object v2, v12, v2

    add-int/lit8 v3, v1, 0x4

    .line 125
    invoke-virtual {v6, v3}, Lorg/objectweb/asm/e;->z(I)I

    move-result v3

    add-int/lit8 v4, v1, 0x8

    .line 126
    invoke-virtual {v6, v4}, Lorg/objectweb/asm/e;->z(I)I

    move-result v4

    add-int/lit8 v1, v1, 0xc

    sub-int v5, v4, v3

    add-int/lit8 v5, v5, 0x1

    .line 127
    new-array v7, v5, [Lorg/objectweb/asm/r;

    const/4 v10, 0x0

    :goto_2f
    if-ge v10, v5, :cond_2d

    .line 128
    invoke-virtual {v6, v1}, Lorg/objectweb/asm/e;->z(I)I

    move-result v29

    add-int v29, v29, v13

    aget-object v29, v12, v29

    aput-object v29, v7, v10

    add-int/lit8 v1, v1, 0x4

    add-int/lit8 v10, v10, 0x1

    goto :goto_2f

    .line 129
    :cond_2d
    invoke-virtual {v0, v3, v4, v2, v7}, Lorg/objectweb/asm/s;->A(IILorg/objectweb/asm/r;[Lorg/objectweb/asm/r;)V

    goto/16 :goto_28

    :pswitch_15
    move/from16 p3, v7

    move/from16 v37, v10

    const/16 v30, 0x84

    add-int/lit8 v2, v29, 0x1

    .line 130
    invoke-virtual {v6, v2}, Lorg/objectweb/asm/e;->I(I)S

    move-result v2

    add-int/2addr v2, v13

    aget-object v2, v12, v2

    .line 131
    invoke-virtual {v0, v1, v2}, Lorg/objectweb/asm/s;->n(ILorg/objectweb/asm/r;)V

    goto/16 :goto_2d

    :pswitch_16
    move/from16 p3, v7

    move/from16 v37, v10

    const/16 v30, 0x84

    add-int/lit8 v1, v29, 0x1

    .line 132
    aget-byte v1, v20, v1

    and-int/lit16 v1, v1, 0xff

    add-int/lit8 v2, v29, 0x2

    aget-byte v2, v20, v2

    invoke-virtual {v0, v1, v2}, Lorg/objectweb/asm/s;->i(II)V

    goto/16 :goto_2d

    :pswitch_17
    move/from16 p3, v7

    move/from16 v37, v10

    const/16 v30, 0x84

    add-int/lit8 v1, v1, -0x3b

    shr-int/lit8 v2, v1, 0x2

    add-int/lit8 v2, v2, 0x36

    and-int/lit8 v1, v1, 0x3

    .line 133
    invoke-virtual {v0, v2, v1}, Lorg/objectweb/asm/s;->F(II)V

    :goto_30
    add-int/lit8 v1, v29, 0x1

    goto/16 :goto_28

    :pswitch_18
    move/from16 p3, v7

    move/from16 v37, v10

    const/16 v30, 0x84

    add-int/lit8 v1, v1, -0x1a

    shr-int/lit8 v2, v1, 0x2

    add-int/lit8 v2, v2, 0x15

    and-int/lit8 v1, v1, 0x3

    .line 134
    invoke-virtual {v0, v2, v1}, Lorg/objectweb/asm/s;->F(II)V

    goto :goto_30

    :pswitch_19
    move/from16 p3, v7

    move/from16 v37, v10

    const/16 v30, 0x84

    add-int/lit8 v2, v29, 0x1

    .line 135
    aget-byte v2, v20, v2

    and-int/lit16 v2, v2, 0xff

    invoke-virtual {v0, v1, v2}, Lorg/objectweb/asm/s;->F(II)V

    :goto_31
    add-int/lit8 v1, v29, 0x2

    goto/16 :goto_28

    :pswitch_1a
    move/from16 p3, v7

    move/from16 v37, v10

    const/16 v30, 0x84

    add-int/lit8 v1, v29, 0x1

    .line 136
    invoke-virtual {v6, v1}, Lorg/objectweb/asm/e;->P(I)I

    move-result v1

    invoke-virtual {v6, v1, v8}, Lorg/objectweb/asm/e;->u(I[C)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/objectweb/asm/s;->p(Ljava/lang/Object;)V

    goto/16 :goto_2d

    :pswitch_1b
    move/from16 p3, v7

    move/from16 v37, v10

    const/16 v30, 0x84

    add-int/lit8 v1, v29, 0x1

    .line 137
    aget-byte v1, v20, v1

    and-int/lit16 v1, v1, 0xff

    invoke-virtual {v6, v1, v8}, Lorg/objectweb/asm/e;->u(I[C)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/objectweb/asm/s;->p(Ljava/lang/Object;)V

    goto :goto_31

    :pswitch_1c
    move/from16 p3, v7

    move/from16 v37, v10

    const/16 v30, 0x84

    add-int/lit8 v2, v29, 0x1

    .line 138
    invoke-virtual {v6, v2}, Lorg/objectweb/asm/e;->I(I)S

    move-result v2

    invoke-virtual {v0, v1, v2}, Lorg/objectweb/asm/s;->l(II)V

    goto/16 :goto_2d

    :pswitch_1d
    move/from16 p3, v7

    move/from16 v37, v10

    const/16 v30, 0x84

    add-int/lit8 v2, v29, 0x1

    .line 139
    aget-byte v2, v20, v2

    invoke-virtual {v0, v1, v2}, Lorg/objectweb/asm/s;->l(II)V

    goto :goto_31

    :pswitch_1e
    move/from16 p3, v7

    move/from16 v37, v10

    const/16 v30, 0x84

    .line 140
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/s;->j(I)V

    goto :goto_30

    :goto_32
    if-eqz v15, :cond_2f

    .line 141
    array-length v5, v15

    if-ge v3, v5, :cond_2f

    if-gt v2, v13, :cond_2f

    if-ne v2, v13, :cond_2e

    .line 142
    aget v2, v15, v3

    .line 143
    invoke-direct {v6, v9, v2}, Lorg/objectweb/asm/e;->M(Lorg/objectweb/asm/j;I)I

    move-result v2

    .line 144
    invoke-virtual {v6, v2, v8}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v5

    add-int/lit8 v2, v2, 0x2

    .line 145
    iget v7, v9, Lorg/objectweb/asm/j;->h:I

    iget-object v10, v9, Lorg/objectweb/asm/j;->i:Lorg/objectweb/asm/c0;

    move/from16 v16, v1

    move/from16 v1, v19

    .line 146
    invoke-virtual {v0, v7, v10, v5, v1}, Lorg/objectweb/asm/s;->k(ILorg/objectweb/asm/c0;Ljava/lang/String;Z)Lorg/objectweb/asm/a;

    move-result-object v5

    .line 147
    invoke-direct {v6, v5, v2, v1, v8}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    goto :goto_33

    :cond_2e
    move/from16 v16, v1

    :goto_33
    add-int/lit8 v3, v3, 0x1

    .line 148
    invoke-direct {v6, v15, v3}, Lorg/objectweb/asm/e;->o([II)I

    move-result v2

    move/from16 v1, v16

    const/16 v19, 0x1

    goto :goto_32

    :cond_2f
    move/from16 v16, v1

    move/from16 v1, v27

    move/from16 v5, v28

    :goto_34
    if-eqz v35, :cond_32

    move-object/from16 v10, v35

    .line 149
    array-length v7, v10

    if-ge v1, v7, :cond_31

    if-gt v5, v13, :cond_31

    if-ne v5, v13, :cond_30

    .line 150
    aget v5, v10, v1

    .line 151
    invoke-direct {v6, v9, v5}, Lorg/objectweb/asm/e;->M(Lorg/objectweb/asm/j;I)I

    move-result v5

    .line 152
    invoke-virtual {v6, v5, v8}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v7

    add-int/lit8 v5, v5, 0x2

    move/from16 v21, v1

    .line 153
    iget v1, v9, Lorg/objectweb/asm/j;->h:I

    move/from16 v27, v2

    iget-object v2, v9, Lorg/objectweb/asm/j;->i:Lorg/objectweb/asm/c0;

    move/from16 v33, v11

    const/4 v11, 0x0

    .line 154
    invoke-virtual {v0, v1, v2, v7, v11}, Lorg/objectweb/asm/s;->k(ILorg/objectweb/asm/c0;Ljava/lang/String;Z)Lorg/objectweb/asm/a;

    move-result-object v1

    const/4 v2, 0x1

    .line 155
    invoke-direct {v6, v1, v5, v2, v8}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    goto :goto_35

    :cond_30
    move/from16 v21, v1

    move/from16 v27, v2

    move/from16 v33, v11

    const/4 v11, 0x0

    :goto_35
    add-int/lit8 v1, v21, 0x1

    .line 156
    invoke-direct {v6, v10, v1}, Lorg/objectweb/asm/e;->o([II)I

    move-result v5

    move-object/from16 v35, v10

    move/from16 v2, v27

    move/from16 v11, v33

    goto :goto_34

    :cond_31
    move/from16 v21, v1

    move/from16 v27, v2

    move/from16 v33, v11

    :goto_36
    const/4 v11, 0x0

    goto :goto_37

    :cond_32
    move/from16 v21, v1

    move/from16 v27, v2

    move/from16 v33, v11

    move-object/from16 v10, v35

    goto :goto_36

    :goto_37
    move/from16 v7, p3

    move/from16 v28, v5

    move-object v5, v10

    move-object v1, v15

    move/from16 v13, v16

    move/from16 v15, v24

    move/from16 v16, v27

    move/from16 v11, v31

    move/from16 v2, v32

    move/from16 v10, v37

    const/16 v19, 0x1

    move/from16 v24, v14

    move/from16 v27, v21

    move/from16 v14, v36

    move/from16 v21, v3

    move/from16 v3, v33

    goto/16 :goto_13

    :cond_33
    move-object v15, v1

    move/from16 v32, v2

    move-object v10, v5

    move/from16 v31, v11

    const/4 v11, 0x0

    .line 157
    aget-object v1, v12, v22

    if-eqz v1, :cond_34

    .line 158
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/s;->o(Lorg/objectweb/asm/r;)V

    :cond_34
    move/from16 v4, v25

    if-eqz v4, :cond_39

    .line 159
    iget v1, v9, Lorg/objectweb/asm/j;->b:I

    and-int/lit8 v1, v1, 0x2

    if-nez v1, :cond_39

    move/from16 v1, v26

    if-eqz v1, :cond_36

    .line 160
    invoke-virtual {v6, v1}, Lorg/objectweb/asm/e;->P(I)I

    move-result v2

    mul-int/lit8 v2, v2, 0x3

    new-array v3, v2, [I

    add-int/lit8 v26, v1, 0x2

    move/from16 v1, v26

    :goto_38
    if-lez v2, :cond_35

    add-int/lit8 v5, v2, -0x1

    add-int/lit8 v7, v1, 0x6

    .line 161
    aput v7, v3, v5

    add-int/lit8 v5, v2, -0x2

    add-int/lit8 v7, v1, 0x8

    .line 162
    invoke-virtual {v6, v7}, Lorg/objectweb/asm/e;->P(I)I

    move-result v7

    aput v7, v3, v5

    add-int/lit8 v2, v2, -0x3

    .line 163
    invoke-virtual {v6, v1}, Lorg/objectweb/asm/e;->P(I)I

    move-result v5

    aput v5, v3, v2

    add-int/lit8 v1, v1, 0xa

    goto :goto_38

    :cond_35
    move-object v7, v3

    goto :goto_39

    :cond_36
    const/4 v7, 0x0

    .line 164
    :goto_39
    invoke-virtual {v6, v4}, Lorg/objectweb/asm/e;->P(I)I

    move-result v1

    add-int/lit8 v25, v4, 0x2

    move/from16 v2, v25

    :goto_3a
    add-int/lit8 v13, v1, -0x1

    if-lez v1, :cond_39

    .line 165
    invoke-virtual {v6, v2}, Lorg/objectweb/asm/e;->P(I)I

    move-result v1

    add-int/lit8 v3, v2, 0x2

    .line 166
    invoke-virtual {v6, v3}, Lorg/objectweb/asm/e;->P(I)I

    move-result v3

    add-int/lit8 v4, v2, 0x4

    .line 167
    invoke-virtual {v6, v4, v8}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v4

    add-int/lit8 v5, v2, 0x6

    .line 168
    invoke-virtual {v6, v5, v8}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v5

    add-int/lit8 v14, v2, 0x8

    .line 169
    invoke-virtual {v6, v14}, Lorg/objectweb/asm/e;->P(I)I

    move-result v14

    add-int/lit8 v16, v2, 0xa

    if-eqz v7, :cond_38

    move v2, v11

    .line 170
    :goto_3b
    array-length v11, v7

    if-ge v2, v11, :cond_38

    .line 171
    aget v11, v7, v2

    if-ne v11, v1, :cond_37

    add-int/lit8 v11, v2, 0x1

    aget v11, v7, v11

    if-ne v11, v14, :cond_37

    add-int/lit8 v2, v2, 0x2

    .line 172
    aget v2, v7, v2

    invoke-virtual {v6, v2, v8}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v2

    move v11, v3

    move-object v3, v2

    move v2, v11

    :goto_3c
    move v11, v1

    move-object v1, v4

    goto :goto_3d

    :cond_37
    add-int/lit8 v2, v2, 0x3

    goto :goto_3b

    :cond_38
    move v2, v3

    const/4 v3, 0x0

    goto :goto_3c

    .line 173
    :goto_3d
    aget-object v4, v12, v11

    add-int/2addr v2, v11

    aget-object v2, v12, v2

    move-object v11, v5

    move-object v5, v2

    move-object v2, v11

    move-object v11, v6

    move v6, v14

    invoke-virtual/range {v0 .. v6}, Lorg/objectweb/asm/s;->r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/objectweb/asm/r;Lorg/objectweb/asm/r;I)V

    move-object/from16 v0, p1

    move-object v6, v11

    move v1, v13

    move/from16 v2, v16

    const/4 v11, 0x0

    goto :goto_3a

    :cond_39
    move-object v11, v6

    const/16 v12, 0x41

    const/16 v13, 0x40

    if-eqz v15, :cond_3c

    .line 174
    array-length v14, v15

    const/4 v0, 0x0

    :goto_3e
    if-ge v0, v14, :cond_3c

    aget v1, v15, v0

    .line 175
    invoke-virtual {v11, v1}, Lorg/objectweb/asm/e;->r(I)I

    move-result v2

    if-eq v2, v13, :cond_3b

    if-ne v2, v12, :cond_3a

    goto :goto_3f

    :cond_3a
    move/from16 v16, v0

    goto :goto_40

    .line 176
    :cond_3b
    :goto_3f
    invoke-direct {v11, v9, v1}, Lorg/objectweb/asm/e;->M(Lorg/objectweb/asm/j;I)I

    move-result v1

    .line 177
    invoke-virtual {v11, v1, v8}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v6

    add-int/lit8 v1, v1, 0x2

    move v2, v1

    .line 178
    iget v1, v9, Lorg/objectweb/asm/j;->h:I

    move v3, v2

    iget-object v2, v9, Lorg/objectweb/asm/j;->i:Lorg/objectweb/asm/c0;

    move v4, v3

    iget-object v3, v9, Lorg/objectweb/asm/j;->j:[Lorg/objectweb/asm/r;

    move v5, v4

    iget-object v4, v9, Lorg/objectweb/asm/j;->k:[Lorg/objectweb/asm/r;

    move v7, v5

    iget-object v5, v9, Lorg/objectweb/asm/j;->l:[I

    move/from16 v16, v7

    const/4 v7, 0x1

    move/from16 v12, v16

    move/from16 v16, v0

    move-object/from16 v0, p1

    .line 179
    invoke-virtual/range {v0 .. v7}, Lorg/objectweb/asm/s;->s(ILorg/objectweb/asm/c0;[Lorg/objectweb/asm/r;[Lorg/objectweb/asm/r;[ILjava/lang/String;Z)Lorg/objectweb/asm/a;

    move-result-object v1

    const/4 v2, 0x1

    .line 180
    invoke-direct {v11, v1, v12, v2, v8}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    :goto_40
    add-int/lit8 v0, v16, 0x1

    const/16 v12, 0x41

    goto :goto_3e

    :cond_3c
    if-eqz v10, :cond_3f

    .line 181
    array-length v12, v10

    const/4 v14, 0x0

    :goto_41
    if-ge v14, v12, :cond_3f

    aget v0, v10, v14

    .line 182
    invoke-virtual {v11, v0}, Lorg/objectweb/asm/e;->r(I)I

    move-result v1

    const/16 v15, 0x41

    if-eq v1, v13, :cond_3e

    if-ne v1, v15, :cond_3d

    goto :goto_42

    :cond_3d
    move-object/from16 v0, p1

    const/4 v2, 0x1

    goto :goto_43

    .line 183
    :cond_3e
    :goto_42
    invoke-direct {v11, v9, v0}, Lorg/objectweb/asm/e;->M(Lorg/objectweb/asm/j;I)I

    move-result v0

    .line 184
    invoke-virtual {v11, v0, v8}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v6

    add-int/lit8 v0, v0, 0x2

    .line 185
    iget v1, v9, Lorg/objectweb/asm/j;->h:I

    iget-object v2, v9, Lorg/objectweb/asm/j;->i:Lorg/objectweb/asm/c0;

    iget-object v3, v9, Lorg/objectweb/asm/j;->j:[Lorg/objectweb/asm/r;

    iget-object v4, v9, Lorg/objectweb/asm/j;->k:[Lorg/objectweb/asm/r;

    iget-object v5, v9, Lorg/objectweb/asm/j;->l:[I

    const/4 v7, 0x0

    move v13, v0

    move-object/from16 v0, p1

    .line 186
    invoke-virtual/range {v0 .. v7}, Lorg/objectweb/asm/s;->s(ILorg/objectweb/asm/c0;[Lorg/objectweb/asm/r;[Lorg/objectweb/asm/r;[ILjava/lang/String;Z)Lorg/objectweb/asm/a;

    move-result-object v1

    const/4 v2, 0x1

    .line 187
    invoke-direct {v11, v1, v13, v2, v8}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    :goto_43
    add-int/lit8 v14, v14, 0x1

    const/16 v13, 0x40

    goto :goto_41

    :cond_3f
    move-object/from16 v0, p1

    move-object/from16 v1, v17

    :goto_44
    if-eqz v1, :cond_40

    .line 188
    iget-object v2, v1, Lorg/objectweb/asm/c;->c:Lorg/objectweb/asm/c;

    const/4 v3, 0x0

    .line 189
    iput-object v3, v1, Lorg/objectweb/asm/c;->c:Lorg/objectweb/asm/c;

    .line 190
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/s;->d(Lorg/objectweb/asm/c;)V

    move-object v1, v2

    goto :goto_44

    :cond_40
    move/from16 v1, v31

    move/from16 v2, v32

    .line 191
    invoke-virtual {v0, v1, v2}, Lorg/objectweb/asm/s;->u(II)V

    return-void

    :cond_41
    move-object v11, v0

    .line 192
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    .line 8
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_1
        :pswitch_9
        :pswitch_1
        :pswitch_1
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_1
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_9
        :pswitch_7
        :pswitch_6
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_3
        :pswitch_3
        :pswitch_1
        :pswitch_9
        :pswitch_1
        :pswitch_a
        :pswitch_a
        :pswitch_1
        :pswitch_1
        :pswitch_a
        :pswitch_a
        :pswitch_5
        :pswitch_4
        :pswitch_8
        :pswitch_8
        :pswitch_2
        :pswitch_2
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_2
    .end packed-switch

    .line 12
    :pswitch_data_1
    .packed-switch 0x15
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x36
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
    .end packed-switch

    .line 82
    :pswitch_data_3
    .packed-switch 0x0
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_1a
        :pswitch_19
        :pswitch_19
        :pswitch_19
        :pswitch_19
        :pswitch_19
        :pswitch_18
        :pswitch_18
        :pswitch_18
        :pswitch_18
        :pswitch_18
        :pswitch_18
        :pswitch_18
        :pswitch_18
        :pswitch_18
        :pswitch_18
        :pswitch_18
        :pswitch_18
        :pswitch_18
        :pswitch_18
        :pswitch_18
        :pswitch_18
        :pswitch_18
        :pswitch_18
        :pswitch_18
        :pswitch_18
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_19
        :pswitch_19
        :pswitch_19
        :pswitch_19
        :pswitch_19
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_16
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_15
        :pswitch_15
        :pswitch_15
        :pswitch_15
        :pswitch_15
        :pswitch_15
        :pswitch_15
        :pswitch_15
        :pswitch_15
        :pswitch_15
        :pswitch_15
        :pswitch_15
        :pswitch_15
        :pswitch_15
        :pswitch_15
        :pswitch_15
        :pswitch_19
        :pswitch_14
        :pswitch_13
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_12
        :pswitch_12
        :pswitch_12
        :pswitch_12
        :pswitch_12
        :pswitch_12
        :pswitch_12
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_1d
        :pswitch_10
        :pswitch_1e
        :pswitch_1e
        :pswitch_10
        :pswitch_10
        :pswitch_1e
        :pswitch_1e
        :pswitch_f
        :pswitch_e
        :pswitch_15
        :pswitch_15
        :pswitch_d
        :pswitch_d
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_b
    .end packed-switch
.end method

.method private v(I[C)Lorg/objectweb/asm/h;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/e;->f:[Lorg/objectweb/asm/h;

    .line 3
    aget-object v0, v0, p1

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v0, p0, Lorg/objectweb/asm/e;->d:[I

    .line 10
    aget v1, v0, p1

    .line 12
    add-int/lit8 v2, v1, 0x2

    .line 14
    invoke-virtual {p0, v2}, Lorg/objectweb/asm/e;->P(I)I

    .line 17
    move-result v2

    .line 18
    aget v0, v0, v2

    .line 20
    invoke-virtual {p0, v0, p2}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 23
    move-result-object v2

    .line 24
    add-int/lit8 v0, v0, 0x2

    .line 26
    invoke-virtual {p0, v0, p2}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 29
    move-result-object v0

    .line 30
    iget-object v3, p0, Lorg/objectweb/asm/e;->g:[I

    .line 32
    invoke-virtual {p0, v1}, Lorg/objectweb/asm/e;->P(I)I

    .line 35
    move-result v1

    .line 36
    aget v1, v3, v1

    .line 38
    invoke-virtual {p0, v1}, Lorg/objectweb/asm/e;->P(I)I

    .line 41
    move-result v3

    .line 42
    invoke-virtual {p0, v3, p2}, Lorg/objectweb/asm/e;->u(I[C)Ljava/lang/Object;

    .line 45
    move-result-object v3

    .line 46
    check-cast v3, Lorg/objectweb/asm/p;

    .line 48
    add-int/lit8 v4, v1, 0x2

    .line 50
    invoke-virtual {p0, v4}, Lorg/objectweb/asm/e;->P(I)I

    .line 53
    move-result v4

    .line 54
    new-array v5, v4, [Ljava/lang/Object;

    .line 56
    add-int/lit8 v1, v1, 0x4

    .line 58
    const/4 v6, 0x0

    .line 59
    :goto_0
    if-ge v6, v4, :cond_1

    .line 61
    invoke-virtual {p0, v1}, Lorg/objectweb/asm/e;->P(I)I

    .line 64
    move-result v7

    .line 65
    invoke-virtual {p0, v7, p2}, Lorg/objectweb/asm/e;->u(I[C)Ljava/lang/Object;

    .line 68
    move-result-object v7

    .line 69
    aput-object v7, v5, v6

    .line 71
    add-int/lit8 v1, v1, 0x2

    .line 73
    add-int/lit8 v6, v6, 0x1

    .line 75
    goto :goto_0

    .line 76
    :cond_1
    iget-object p2, p0, Lorg/objectweb/asm/e;->f:[Lorg/objectweb/asm/h;

    .line 78
    new-instance v1, Lorg/objectweb/asm/h;

    .line 80
    invoke-direct {v1, v2, v0, v3, v5}, Lorg/objectweb/asm/h;-><init>(Ljava/lang/String;Ljava/lang/String;Lorg/objectweb/asm/p;[Ljava/lang/Object;)V

    .line 83
    aput-object v1, p2, p1

    .line 85
    return-object v1
.end method

.method private w(Lorg/objectweb/asm/a;ILjava/lang/String;[C)I
    .locals 10

    .prologue
    .line 1
    const/16 v0, 0x65

    .line 3
    const/16 v1, 0x5b

    .line 5
    const/16 v2, 0x40

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    if-nez p1, :cond_3

    .line 11
    iget-object p1, p0, Lorg/objectweb/asm/e;->c:[B

    .line 13
    aget-byte p1, p1, p2

    .line 15
    and-int/lit16 p1, p1, 0xff

    .line 17
    const/4 p3, 0x0

    .line 18
    if-eq p1, v2, :cond_2

    .line 20
    if-eq p1, v1, :cond_1

    .line 22
    if-eq p1, v0, :cond_0

    .line 24
    add-int/lit8 p2, p2, 0x3

    .line 26
    return p2

    .line 27
    :cond_0
    add-int/lit8 p2, p2, 0x5

    .line 29
    return p2

    .line 30
    :cond_1
    add-int/2addr p2, v4

    .line 31
    invoke-direct {p0, p3, p2, v3, p4}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    .line 34
    move-result p1

    .line 35
    return p1

    .line 36
    :cond_2
    add-int/lit8 p2, p2, 0x3

    .line 38
    invoke-direct {p0, p3, p2, v4, p4}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    .line 41
    move-result p1

    .line 42
    return p1

    .line 43
    :cond_3
    iget-object v5, p0, Lorg/objectweb/asm/e;->c:[B

    .line 45
    add-int/lit8 v6, p2, 0x1

    .line 47
    aget-byte v5, v5, p2

    .line 49
    and-int/lit16 v5, v5, 0xff

    .line 51
    if-eq v5, v2, :cond_1b

    .line 53
    const/16 v2, 0x46

    .line 55
    if-eq v5, v2, :cond_1a

    .line 57
    const/16 v7, 0x53

    .line 59
    if-eq v5, v7, :cond_19

    .line 61
    const/16 v8, 0x63

    .line 63
    if-eq v5, v8, :cond_18

    .line 65
    if-eq v5, v0, :cond_17

    .line 67
    const/16 v0, 0x73

    .line 69
    if-eq v5, v0, :cond_16

    .line 71
    const/16 v0, 0x49

    .line 73
    if-eq v5, v0, :cond_1a

    .line 75
    const/16 v8, 0x4a

    .line 77
    if-eq v5, v8, :cond_1a

    .line 79
    const/16 v9, 0x5a

    .line 81
    if-eq v5, v9, :cond_14

    .line 83
    if-eq v5, v1, :cond_4

    .line 85
    packed-switch v5, :pswitch_data_0

    .line 88
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 90
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 93
    throw p1

    .line 94
    :pswitch_0
    iget-object p4, p0, Lorg/objectweb/asm/e;->d:[I

    .line 96
    invoke-virtual {p0, v6}, Lorg/objectweb/asm/e;->P(I)I

    .line 99
    move-result v0

    .line 100
    aget p4, p4, v0

    .line 102
    invoke-virtual {p0, p4}, Lorg/objectweb/asm/e;->z(I)I

    .line 105
    move-result p4

    .line 106
    int-to-char p4, p4

    .line 107
    invoke-static {p4}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 110
    move-result-object p4

    .line 111
    invoke-virtual {p1, p3, p4}, Lorg/objectweb/asm/a;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 114
    add-int/lit8 p2, p2, 0x3

    .line 116
    return p2

    .line 117
    :pswitch_1
    iget-object p4, p0, Lorg/objectweb/asm/e;->d:[I

    .line 119
    invoke-virtual {p0, v6}, Lorg/objectweb/asm/e;->P(I)I

    .line 122
    move-result v0

    .line 123
    aget p4, p4, v0

    .line 125
    invoke-virtual {p0, p4}, Lorg/objectweb/asm/e;->z(I)I

    .line 128
    move-result p4

    .line 129
    int-to-byte p4, p4

    .line 130
    invoke-static {p4}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 133
    move-result-object p4

    .line 134
    invoke-virtual {p1, p3, p4}, Lorg/objectweb/asm/a;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 137
    add-int/lit8 p2, p2, 0x3

    .line 139
    return p2

    .line 140
    :cond_4
    invoke-virtual {p0, v6}, Lorg/objectweb/asm/e;->P(I)I

    .line 143
    move-result v1

    .line 144
    add-int/lit8 v5, p2, 0x3

    .line 146
    if-nez v1, :cond_5

    .line 148
    invoke-virtual {p1, p3}, Lorg/objectweb/asm/a;->c(Ljava/lang/String;)Lorg/objectweb/asm/a;

    .line 151
    move-result-object p1

    .line 152
    add-int/2addr p2, v4

    .line 153
    invoke-direct {p0, p1, p2, v3, p4}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    .line 156
    move-result p1

    .line 157
    return p1

    .line 158
    :cond_5
    iget-object v6, p0, Lorg/objectweb/asm/e;->c:[B

    .line 160
    aget-byte v6, v6, v5

    .line 162
    and-int/lit16 v6, v6, 0xff

    .line 164
    if-eq v6, v2, :cond_12

    .line 166
    if-eq v6, v7, :cond_10

    .line 168
    if-eq v6, v9, :cond_d

    .line 170
    if-eq v6, v0, :cond_b

    .line 172
    if-eq v6, v8, :cond_9

    .line 174
    packed-switch v6, :pswitch_data_1

    .line 177
    invoke-virtual {p1, p3}, Lorg/objectweb/asm/a;->c(Ljava/lang/String;)Lorg/objectweb/asm/a;

    .line 180
    move-result-object p1

    .line 181
    add-int/2addr p2, v4

    .line 182
    invoke-direct {p0, p1, p2, v3, p4}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    .line 185
    move-result p1

    .line 186
    return p1

    .line 187
    :pswitch_2
    new-array p2, v1, [D

    .line 189
    :goto_0
    if-ge v3, v1, :cond_6

    .line 191
    iget-object p4, p0, Lorg/objectweb/asm/e;->d:[I

    .line 193
    add-int/lit8 v0, v5, 0x1

    .line 195
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/e;->P(I)I

    .line 198
    move-result v0

    .line 199
    aget p4, p4, v0

    .line 201
    invoke-virtual {p0, p4}, Lorg/objectweb/asm/e;->B(I)J

    .line 204
    move-result-wide v6

    .line 205
    invoke-static {v6, v7}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 208
    move-result-wide v6

    .line 209
    aput-wide v6, p2, v3

    .line 211
    add-int/lit8 v5, v5, 0x3

    .line 213
    add-int/lit8 v3, v3, 0x1

    .line 215
    goto :goto_0

    .line 216
    :cond_6
    invoke-virtual {p1, p3, p2}, Lorg/objectweb/asm/a;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 219
    return v5

    .line 220
    :pswitch_3
    new-array p2, v1, [C

    .line 222
    :goto_1
    if-ge v3, v1, :cond_7

    .line 224
    iget-object p4, p0, Lorg/objectweb/asm/e;->d:[I

    .line 226
    add-int/lit8 v0, v5, 0x1

    .line 228
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/e;->P(I)I

    .line 231
    move-result v0

    .line 232
    aget p4, p4, v0

    .line 234
    invoke-virtual {p0, p4}, Lorg/objectweb/asm/e;->z(I)I

    .line 237
    move-result p4

    .line 238
    int-to-char p4, p4

    .line 239
    aput-char p4, p2, v3

    .line 241
    add-int/lit8 v5, v5, 0x3

    .line 243
    add-int/lit8 v3, v3, 0x1

    .line 245
    goto :goto_1

    .line 246
    :cond_7
    invoke-virtual {p1, p3, p2}, Lorg/objectweb/asm/a;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 249
    return v5

    .line 250
    :pswitch_4
    new-array p2, v1, [B

    .line 252
    :goto_2
    if-ge v3, v1, :cond_8

    .line 254
    iget-object p4, p0, Lorg/objectweb/asm/e;->d:[I

    .line 256
    add-int/lit8 v0, v5, 0x1

    .line 258
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/e;->P(I)I

    .line 261
    move-result v0

    .line 262
    aget p4, p4, v0

    .line 264
    invoke-virtual {p0, p4}, Lorg/objectweb/asm/e;->z(I)I

    .line 267
    move-result p4

    .line 268
    int-to-byte p4, p4

    .line 269
    aput-byte p4, p2, v3

    .line 271
    add-int/lit8 v5, v5, 0x3

    .line 273
    add-int/lit8 v3, v3, 0x1

    .line 275
    goto :goto_2

    .line 276
    :cond_8
    invoke-virtual {p1, p3, p2}, Lorg/objectweb/asm/a;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 279
    return v5

    .line 280
    :cond_9
    new-array p2, v1, [J

    .line 282
    :goto_3
    if-ge v3, v1, :cond_a

    .line 284
    iget-object p4, p0, Lorg/objectweb/asm/e;->d:[I

    .line 286
    add-int/lit8 v0, v5, 0x1

    .line 288
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/e;->P(I)I

    .line 291
    move-result v0

    .line 292
    aget p4, p4, v0

    .line 294
    invoke-virtual {p0, p4}, Lorg/objectweb/asm/e;->B(I)J

    .line 297
    move-result-wide v6

    .line 298
    aput-wide v6, p2, v3

    .line 300
    add-int/lit8 v5, v5, 0x3

    .line 302
    add-int/lit8 v3, v3, 0x1

    .line 304
    goto :goto_3

    .line 305
    :cond_a
    invoke-virtual {p1, p3, p2}, Lorg/objectweb/asm/a;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 308
    return v5

    .line 309
    :cond_b
    new-array p2, v1, [I

    .line 311
    :goto_4
    if-ge v3, v1, :cond_c

    .line 313
    iget-object p4, p0, Lorg/objectweb/asm/e;->d:[I

    .line 315
    add-int/lit8 v0, v5, 0x1

    .line 317
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/e;->P(I)I

    .line 320
    move-result v0

    .line 321
    aget p4, p4, v0

    .line 323
    invoke-virtual {p0, p4}, Lorg/objectweb/asm/e;->z(I)I

    .line 326
    move-result p4

    .line 327
    aput p4, p2, v3

    .line 329
    add-int/lit8 v5, v5, 0x3

    .line 331
    add-int/lit8 v3, v3, 0x1

    .line 333
    goto :goto_4

    .line 334
    :cond_c
    invoke-virtual {p1, p3, p2}, Lorg/objectweb/asm/a;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 337
    return v5

    .line 338
    :cond_d
    new-array p2, v1, [Z

    .line 340
    move p4, v3

    .line 341
    :goto_5
    if-ge p4, v1, :cond_f

    .line 343
    iget-object v0, p0, Lorg/objectweb/asm/e;->d:[I

    .line 345
    add-int/lit8 v2, v5, 0x1

    .line 347
    invoke-virtual {p0, v2}, Lorg/objectweb/asm/e;->P(I)I

    .line 350
    move-result v2

    .line 351
    aget v0, v0, v2

    .line 353
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/e;->z(I)I

    .line 356
    move-result v0

    .line 357
    if-eqz v0, :cond_e

    .line 359
    move v0, v4

    .line 360
    goto :goto_6

    .line 361
    :cond_e
    move v0, v3

    .line 362
    :goto_6
    aput-boolean v0, p2, p4

    .line 364
    add-int/lit8 v5, v5, 0x3

    .line 366
    add-int/lit8 p4, p4, 0x1

    .line 368
    goto :goto_5

    .line 369
    :cond_f
    invoke-virtual {p1, p3, p2}, Lorg/objectweb/asm/a;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 372
    return v5

    .line 373
    :cond_10
    new-array p2, v1, [S

    .line 375
    :goto_7
    if-ge v3, v1, :cond_11

    .line 377
    iget-object p4, p0, Lorg/objectweb/asm/e;->d:[I

    .line 379
    add-int/lit8 v0, v5, 0x1

    .line 381
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/e;->P(I)I

    .line 384
    move-result v0

    .line 385
    aget p4, p4, v0

    .line 387
    invoke-virtual {p0, p4}, Lorg/objectweb/asm/e;->z(I)I

    .line 390
    move-result p4

    .line 391
    int-to-short p4, p4

    .line 392
    aput-short p4, p2, v3

    .line 394
    add-int/lit8 v5, v5, 0x3

    .line 396
    add-int/lit8 v3, v3, 0x1

    .line 398
    goto :goto_7

    .line 399
    :cond_11
    invoke-virtual {p1, p3, p2}, Lorg/objectweb/asm/a;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 402
    return v5

    .line 403
    :cond_12
    new-array p2, v1, [F

    .line 405
    :goto_8
    if-ge v3, v1, :cond_13

    .line 407
    iget-object p4, p0, Lorg/objectweb/asm/e;->d:[I

    .line 409
    add-int/lit8 v0, v5, 0x1

    .line 411
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/e;->P(I)I

    .line 414
    move-result v0

    .line 415
    aget p4, p4, v0

    .line 417
    invoke-virtual {p0, p4}, Lorg/objectweb/asm/e;->z(I)I

    .line 420
    move-result p4

    .line 421
    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 424
    move-result p4

    .line 425
    aput p4, p2, v3

    .line 427
    add-int/lit8 v5, v5, 0x3

    .line 429
    add-int/lit8 v3, v3, 0x1

    .line 431
    goto :goto_8

    .line 432
    :cond_13
    invoke-virtual {p1, p3, p2}, Lorg/objectweb/asm/a;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 435
    return v5

    .line 436
    :cond_14
    iget-object p4, p0, Lorg/objectweb/asm/e;->d:[I

    .line 438
    invoke-virtual {p0, v6}, Lorg/objectweb/asm/e;->P(I)I

    .line 441
    move-result v0

    .line 442
    aget p4, p4, v0

    .line 444
    invoke-virtual {p0, p4}, Lorg/objectweb/asm/e;->z(I)I

    .line 447
    move-result p4

    .line 448
    if-nez p4, :cond_15

    .line 450
    sget-object p4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 452
    goto :goto_9

    .line 453
    :cond_15
    sget-object p4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 455
    :goto_9
    invoke-virtual {p1, p3, p4}, Lorg/objectweb/asm/a;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 458
    add-int/lit8 p2, p2, 0x3

    .line 460
    return p2

    .line 461
    :cond_16
    invoke-virtual {p0, v6, p4}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 464
    move-result-object p4

    .line 465
    invoke-virtual {p1, p3, p4}, Lorg/objectweb/asm/a;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 468
    add-int/lit8 p2, p2, 0x3

    .line 470
    return p2

    .line 471
    :cond_17
    invoke-virtual {p0, v6, p4}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 474
    move-result-object v0

    .line 475
    add-int/lit8 v1, p2, 0x3

    .line 477
    invoke-virtual {p0, v1, p4}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 480
    move-result-object p4

    .line 481
    invoke-virtual {p1, p3, v0, p4}, Lorg/objectweb/asm/a;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 484
    add-int/lit8 p2, p2, 0x5

    .line 486
    return p2

    .line 487
    :cond_18
    invoke-virtual {p0, v6, p4}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 490
    move-result-object p4

    .line 491
    invoke-static {p4}, Lorg/objectweb/asm/b0;->C(Ljava/lang/String;)Lorg/objectweb/asm/b0;

    .line 494
    move-result-object p4

    .line 495
    invoke-virtual {p1, p3, p4}, Lorg/objectweb/asm/a;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 498
    add-int/lit8 p2, p2, 0x3

    .line 500
    return p2

    .line 501
    :cond_19
    iget-object p4, p0, Lorg/objectweb/asm/e;->d:[I

    .line 503
    invoke-virtual {p0, v6}, Lorg/objectweb/asm/e;->P(I)I

    .line 506
    move-result v0

    .line 507
    aget p4, p4, v0

    .line 509
    invoke-virtual {p0, p4}, Lorg/objectweb/asm/e;->z(I)I

    .line 512
    move-result p4

    .line 513
    int-to-short p4, p4

    .line 514
    invoke-static {p4}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    .line 517
    move-result-object p4

    .line 518
    invoke-virtual {p1, p3, p4}, Lorg/objectweb/asm/a;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 521
    add-int/lit8 p2, p2, 0x3

    .line 523
    return p2

    .line 524
    :cond_1a
    :pswitch_5
    invoke-virtual {p0, v6}, Lorg/objectweb/asm/e;->P(I)I

    .line 527
    move-result v0

    .line 528
    invoke-virtual {p0, v0, p4}, Lorg/objectweb/asm/e;->u(I[C)Ljava/lang/Object;

    .line 531
    move-result-object p4

    .line 532
    invoke-virtual {p1, p3, p4}, Lorg/objectweb/asm/a;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 535
    add-int/lit8 p2, p2, 0x3

    .line 537
    return p2

    .line 538
    :cond_1b
    invoke-virtual {p0, v6, p4}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 541
    move-result-object v0

    .line 542
    invoke-virtual {p1, p3, v0}, Lorg/objectweb/asm/a;->b(Ljava/lang/String;Ljava/lang/String;)Lorg/objectweb/asm/a;

    .line 545
    move-result-object p1

    .line 546
    add-int/lit8 p2, p2, 0x3

    .line 548
    invoke-direct {p0, p1, p2, v4, p4}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    .line 551
    move-result p1

    .line 552
    return p1

    .line 85
    :pswitch_data_0
    .packed-switch 0x42
        :pswitch_1
        :pswitch_0
        :pswitch_5
    .end packed-switch

    .line 174
    :pswitch_data_1
    .packed-switch 0x42
        :pswitch_4
        :pswitch_3
        :pswitch_2
    .end packed-switch
.end method

.method private x(Lorg/objectweb/asm/a;IZ[C)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p2}, Lorg/objectweb/asm/e;->P(I)I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 p2, p2, 0x2

    .line 7
    if-eqz p3, :cond_0

    .line 9
    :goto_0
    add-int/lit8 p3, v0, -0x1

    .line 11
    if-lez v0, :cond_1

    .line 13
    invoke-virtual {p0, p2, p4}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    add-int/lit8 p2, p2, 0x2

    .line 19
    invoke-direct {p0, p1, p2, v0, p4}, Lorg/objectweb/asm/e;->w(Lorg/objectweb/asm/a;ILjava/lang/String;[C)I

    .line 22
    move-result p2

    .line 23
    move v0, p3

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    :goto_1
    add-int/lit8 p3, v0, -0x1

    .line 27
    if-lez v0, :cond_1

    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-direct {p0, p1, p2, v0, p4}, Lorg/objectweb/asm/e;->w(Lorg/objectweb/asm/a;ILjava/lang/String;[C)I

    .line 33
    move-result p2

    .line 34
    move v0, p3

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    if-eqz p1, :cond_2

    .line 38
    invoke-virtual {p1}, Lorg/objectweb/asm/a;->d()V

    .line 41
    :cond_2
    return p2
.end method

.method private y(Lorg/objectweb/asm/f;Lorg/objectweb/asm/j;I)I
    .locals 21

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v8, p2

    .line 5
    move/from16 v1, p3

    .line 7
    iget-object v5, v8, Lorg/objectweb/asm/j;->c:[C

    .line 9
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/e;->P(I)I

    .line 12
    move-result v2

    .line 13
    add-int/lit8 v3, v1, 0x2

    .line 15
    invoke-virtual {v0, v3, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 18
    move-result-object v11

    .line 19
    add-int/lit8 v3, v1, 0x4

    .line 21
    invoke-virtual {v0, v3, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 24
    move-result-object v12

    .line 25
    add-int/lit8 v3, v1, 0x6

    .line 27
    invoke-virtual {v0, v3}, Lorg/objectweb/asm/e;->P(I)I

    .line 30
    move-result v3

    .line 31
    add-int/lit8 v1, v1, 0x8

    .line 33
    move v10, v2

    .line 34
    const/4 v2, 0x0

    .line 35
    const/4 v4, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    const/4 v7, 0x0

    .line 38
    const/4 v13, 0x0

    .line 39
    const/4 v14, 0x0

    .line 40
    const/4 v15, 0x0

    .line 41
    :goto_0
    add-int/lit8 v16, v3, -0x1

    .line 43
    if-lez v3, :cond_9

    .line 45
    move v3, v2

    .line 46
    invoke-virtual {v0, v1, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 49
    move-result-object v2

    .line 50
    add-int/lit8 v9, v1, 0x2

    .line 52
    invoke-virtual {v0, v9}, Lorg/objectweb/asm/e;->z(I)I

    .line 55
    move-result v9

    .line 56
    add-int/lit8 v1, v1, 0x6

    .line 58
    move/from16 v17, v3

    .line 60
    const-string v3, "ConstantValue"

    .line 62
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    move-result v3

    .line 66
    if-eqz v3, :cond_1

    .line 68
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/e;->P(I)I

    .line 71
    move-result v2

    .line 72
    if-nez v2, :cond_0

    .line 74
    const/4 v14, 0x0

    .line 75
    goto :goto_1

    .line 76
    :cond_0
    invoke-virtual {v0, v2, v5}, Lorg/objectweb/asm/e;->u(I[C)Ljava/lang/Object;

    .line 79
    move-result-object v2

    .line 80
    move-object v14, v2

    .line 81
    :goto_1
    move v3, v1

    .line 82
    :goto_2
    move v1, v4

    .line 83
    :goto_3
    move v4, v9

    .line 84
    move/from16 v2, v17

    .line 86
    goto/16 :goto_5

    .line 88
    :cond_1
    const-string v3, "Signature"

    .line 90
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    move-result v3

    .line 94
    if-eqz v3, :cond_2

    .line 96
    invoke-virtual {v0, v1, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 99
    move-result-object v13

    .line 100
    goto :goto_1

    .line 101
    :cond_2
    const-string v3, "Deprecated"

    .line 103
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    move-result v3

    .line 107
    if-eqz v3, :cond_3

    .line 109
    const/high16 v2, 0x20000

    .line 111
    or-int/2addr v2, v10

    .line 112
    :goto_4
    move v3, v1

    .line 113
    move v10, v2

    .line 114
    goto :goto_2

    .line 115
    :cond_3
    const-string v3, "Synthetic"

    .line 117
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    move-result v3

    .line 121
    if-eqz v3, :cond_4

    .line 123
    or-int/lit16 v2, v10, 0x1000

    .line 125
    goto :goto_4

    .line 126
    :cond_4
    const-string v3, "RuntimeVisibleAnnotations"

    .line 128
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 131
    move-result v3

    .line 132
    if-eqz v3, :cond_5

    .line 134
    move v2, v1

    .line 135
    move v3, v2

    .line 136
    move v1, v4

    .line 137
    move v4, v9

    .line 138
    goto :goto_5

    .line 139
    :cond_5
    const-string v3, "RuntimeVisibleTypeAnnotations"

    .line 141
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 144
    move-result v3

    .line 145
    if-eqz v3, :cond_6

    .line 147
    move v3, v1

    .line 148
    move v6, v3

    .line 149
    goto :goto_2

    .line 150
    :cond_6
    const-string v3, "RuntimeInvisibleAnnotations"

    .line 152
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 155
    move-result v3

    .line 156
    if-eqz v3, :cond_7

    .line 158
    move v3, v1

    .line 159
    goto :goto_3

    .line 160
    :cond_7
    const-string v3, "RuntimeInvisibleTypeAnnotations"

    .line 162
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 165
    move-result v3

    .line 166
    if-eqz v3, :cond_8

    .line 168
    move v3, v1

    .line 169
    move v7, v3

    .line 170
    goto :goto_2

    .line 171
    :cond_8
    move v3, v1

    .line 172
    iget-object v1, v8, Lorg/objectweb/asm/j;->a:[Lorg/objectweb/asm/c;

    .line 174
    move/from16 v18, v6

    .line 176
    const/4 v6, -0x1

    .line 177
    move/from16 v19, v7

    .line 179
    const/4 v7, 0x0

    .line 180
    move v8, v9

    .line 181
    move v9, v4

    .line 182
    move v4, v8

    .line 183
    move/from16 v8, v18

    .line 185
    move/from16 v20, v19

    .line 187
    invoke-direct/range {v0 .. v7}, Lorg/objectweb/asm/e;->p([Lorg/objectweb/asm/c;Ljava/lang/String;II[CI[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/c;

    .line 190
    move-result-object v1

    .line 191
    iput-object v15, v1, Lorg/objectweb/asm/c;->c:Lorg/objectweb/asm/c;

    .line 193
    move-object v15, v1

    .line 194
    move v6, v8

    .line 195
    move v1, v9

    .line 196
    move/from16 v2, v17

    .line 198
    move/from16 v7, v20

    .line 200
    :goto_5
    add-int/2addr v3, v4

    .line 201
    move-object/from16 v8, p2

    .line 203
    move v4, v1

    .line 204
    move v1, v3

    .line 205
    move/from16 v3, v16

    .line 207
    goto/16 :goto_0

    .line 209
    :cond_9
    move-object/from16 v9, p1

    .line 211
    move v3, v2

    .line 212
    move v8, v6

    .line 213
    move/from16 v20, v7

    .line 215
    const/4 v2, 0x0

    .line 216
    invoke-virtual/range {v9 .. v14}, Lorg/objectweb/asm/f;->e(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lorg/objectweb/asm/m;

    .line 219
    move-result-object v6

    .line 220
    if-nez v6, :cond_a

    .line 222
    return v1

    .line 223
    :cond_a
    const/4 v7, 0x1

    .line 224
    if-eqz v3, :cond_b

    .line 226
    invoke-virtual {v0, v3}, Lorg/objectweb/asm/e;->P(I)I

    .line 229
    move-result v9

    .line 230
    add-int/lit8 v3, v3, 0x2

    .line 232
    :goto_6
    add-int/lit8 v10, v9, -0x1

    .line 234
    if-lez v9, :cond_b

    .line 236
    invoke-virtual {v0, v3, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 239
    move-result-object v9

    .line 240
    add-int/lit8 v3, v3, 0x2

    .line 242
    invoke-virtual {v6, v9, v7}, Lorg/objectweb/asm/m;->a(Ljava/lang/String;Z)Lorg/objectweb/asm/a;

    .line 245
    move-result-object v9

    .line 246
    invoke-direct {v0, v9, v3, v7, v5}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    .line 249
    move-result v3

    .line 250
    move v9, v10

    .line 251
    goto :goto_6

    .line 252
    :cond_b
    if-eqz v4, :cond_c

    .line 254
    invoke-virtual {v0, v4}, Lorg/objectweb/asm/e;->P(I)I

    .line 257
    move-result v3

    .line 258
    add-int/lit8 v4, v4, 0x2

    .line 260
    :goto_7
    add-int/lit8 v9, v3, -0x1

    .line 262
    if-lez v3, :cond_c

    .line 264
    invoke-virtual {v0, v4, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 267
    move-result-object v3

    .line 268
    add-int/lit8 v4, v4, 0x2

    .line 270
    invoke-virtual {v6, v3, v2}, Lorg/objectweb/asm/m;->a(Ljava/lang/String;Z)Lorg/objectweb/asm/a;

    .line 273
    move-result-object v3

    .line 274
    invoke-direct {v0, v3, v4, v7, v5}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    .line 277
    move-result v4

    .line 278
    move v3, v9

    .line 279
    goto :goto_7

    .line 280
    :cond_c
    if-eqz v8, :cond_d

    .line 282
    invoke-virtual {v0, v8}, Lorg/objectweb/asm/e;->P(I)I

    .line 285
    move-result v3

    .line 286
    add-int/lit8 v4, v8, 0x2

    .line 288
    :goto_8
    add-int/lit8 v8, v3, -0x1

    .line 290
    if-lez v3, :cond_d

    .line 292
    move-object/from16 v3, p2

    .line 294
    invoke-direct {v0, v3, v4}, Lorg/objectweb/asm/e;->M(Lorg/objectweb/asm/j;I)I

    .line 297
    move-result v4

    .line 298
    invoke-virtual {v0, v4, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 301
    move-result-object v9

    .line 302
    add-int/lit8 v4, v4, 0x2

    .line 304
    iget v10, v3, Lorg/objectweb/asm/j;->h:I

    .line 306
    iget-object v11, v3, Lorg/objectweb/asm/j;->i:Lorg/objectweb/asm/c0;

    .line 308
    invoke-virtual {v6, v10, v11, v9, v7}, Lorg/objectweb/asm/m;->d(ILorg/objectweb/asm/c0;Ljava/lang/String;Z)Lorg/objectweb/asm/a;

    .line 311
    move-result-object v9

    .line 312
    invoke-direct {v0, v9, v4, v7, v5}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    .line 315
    move-result v4

    .line 316
    move v3, v8

    .line 317
    goto :goto_8

    .line 318
    :cond_d
    move-object/from16 v3, p2

    .line 320
    move/from16 v9, v20

    .line 322
    if-eqz v9, :cond_e

    .line 324
    invoke-virtual {v0, v9}, Lorg/objectweb/asm/e;->P(I)I

    .line 327
    move-result v4

    .line 328
    add-int/lit8 v8, v9, 0x2

    .line 330
    :goto_9
    add-int/lit8 v9, v4, -0x1

    .line 332
    if-lez v4, :cond_e

    .line 334
    invoke-direct {v0, v3, v8}, Lorg/objectweb/asm/e;->M(Lorg/objectweb/asm/j;I)I

    .line 337
    move-result v4

    .line 338
    invoke-virtual {v0, v4, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 341
    move-result-object v8

    .line 342
    add-int/lit8 v4, v4, 0x2

    .line 344
    iget v10, v3, Lorg/objectweb/asm/j;->h:I

    .line 346
    iget-object v11, v3, Lorg/objectweb/asm/j;->i:Lorg/objectweb/asm/c0;

    .line 348
    invoke-virtual {v6, v10, v11, v8, v2}, Lorg/objectweb/asm/m;->d(ILorg/objectweb/asm/c0;Ljava/lang/String;Z)Lorg/objectweb/asm/a;

    .line 351
    move-result-object v8

    .line 352
    invoke-direct {v0, v8, v4, v7, v5}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    .line 355
    move-result v8

    .line 356
    move v4, v9

    .line 357
    goto :goto_9

    .line 358
    :cond_e
    :goto_a
    if-eqz v15, :cond_f

    .line 360
    iget-object v2, v15, Lorg/objectweb/asm/c;->c:Lorg/objectweb/asm/c;

    .line 362
    const/4 v3, 0x0

    .line 363
    iput-object v3, v15, Lorg/objectweb/asm/c;->c:Lorg/objectweb/asm/c;

    .line 365
    invoke-virtual {v6, v15}, Lorg/objectweb/asm/m;->b(Lorg/objectweb/asm/c;)V

    .line 368
    move-object v15, v2

    .line 369
    goto :goto_a

    .line 370
    :cond_f
    invoke-virtual {v6}, Lorg/objectweb/asm/m;->c()V

    .line 373
    return v1
.end method


# virtual methods
.method protected A(I[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/r;
    .locals 1

    .prologue
    .line 1
    aget-object v0, p2, p1

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Lorg/objectweb/asm/r;

    .line 7
    invoke-direct {v0}, Lorg/objectweb/asm/r;-><init>()V

    .line 10
    aput-object v0, p2, p1

    .line 12
    :cond_0
    aget-object p1, p2, p1

    .line 14
    return-object p1
.end method

.method public B(I)J
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lorg/objectweb/asm/e;->z(I)I

    .line 4
    move-result v0

    .line 5
    int-to-long v0, v0

    .line 6
    add-int/lit8 p1, p1, 0x4

    .line 8
    invoke-virtual {p0, p1}, Lorg/objectweb/asm/e;->z(I)I

    .line 11
    move-result p1

    .line 12
    int-to-long v2, p1

    .line 13
    const-wide v4, 0xffffffffL

    .line 18
    and-long/2addr v2, v4

    .line 19
    const/16 p1, 0x20

    .line 21
    shl-long/2addr v0, p1

    .line 22
    or-long/2addr v0, v2

    .line 23
    return-wide v0
.end method

.method public D(I[C)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lorg/objectweb/asm/e;->L(I[C)Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public F(I[C)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lorg/objectweb/asm/e;->L(I[C)Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public I(I)S
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/e;->c:[B

    .line 3
    aget-byte v1, v0, p1

    .line 5
    and-int/lit16 v1, v1, 0xff

    .line 7
    shl-int/lit8 v1, v1, 0x8

    .line 9
    add-int/lit8 p1, p1, 0x1

    .line 11
    aget-byte p1, v0, p1

    .line 13
    and-int/lit16 p1, p1, 0xff

    .line 15
    or-int/2addr p1, v1

    .line 16
    int-to-short p1, p1

    .line 17
    return p1
.end method

.method public O(I[C)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lorg/objectweb/asm/e;->P(I)I

    .line 4
    move-result v0

    .line 5
    if-eqz p1, :cond_1

    .line 7
    if-nez v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p0, v0, p2}, Lorg/objectweb/asm/e;->R(I[C)Ljava/lang/String;

    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 16
    return-object p1
.end method

.method public P(I)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/e;->c:[B

    .line 3
    aget-byte v1, v0, p1

    .line 5
    and-int/lit16 v1, v1, 0xff

    .line 7
    shl-int/lit8 v1, v1, 0x8

    .line 9
    add-int/lit8 p1, p1, 0x1

    .line 11
    aget-byte p1, v0, p1

    .line 13
    and-int/lit16 p1, p1, 0xff

    .line 15
    or-int/2addr p1, v1

    .line 16
    return p1
.end method

.method final R(I[C)Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/e;->e:[Ljava/lang/String;

    .line 3
    aget-object v1, v0, p1

    .line 5
    if-eqz v1, :cond_0

    .line 7
    return-object v1

    .line 8
    :cond_0
    iget-object v1, p0, Lorg/objectweb/asm/e;->d:[I

    .line 10
    aget v1, v1, p1

    .line 12
    add-int/lit8 v2, v1, 0x2

    .line 14
    invoke-virtual {p0, v1}, Lorg/objectweb/asm/e;->P(I)I

    .line 17
    move-result v1

    .line 18
    invoke-direct {p0, v2, v1, p2}, Lorg/objectweb/asm/e;->Q(II[C)Ljava/lang/String;

    .line 21
    move-result-object p2

    .line 22
    aput-object p2, v0, p1

    .line 24
    return-object p2
.end method

.method public a(Lorg/objectweb/asm/f;I)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Lorg/objectweb/asm/c;

    .line 4
    invoke-virtual {p0, p1, v0, p2}, Lorg/objectweb/asm/e;->b(Lorg/objectweb/asm/f;[Lorg/objectweb/asm/c;I)V

    .line 7
    return-void
.end method

.method public b(Lorg/objectweb/asm/f;[Lorg/objectweb/asm/c;I)V
    .locals 32

    .prologue
    move-object/from16 v0, p0

    move/from16 v8, p3

    .line 1
    new-instance v9, Lorg/objectweb/asm/j;

    .line 2
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    move-object/from16 v1, p2

    .line 3
    iput-object v1, v9, Lorg/objectweb/asm/j;->a:[Lorg/objectweb/asm/c;

    .line 4
    iput v8, v9, Lorg/objectweb/asm/j;->b:I

    .line 5
    iget v2, v0, Lorg/objectweb/asm/e;->h:I

    new-array v5, v2, [C

    iput-object v5, v9, Lorg/objectweb/asm/j;->c:[C

    .line 6
    iget v2, v0, Lorg/objectweb/asm/e;->b:I

    .line 7
    invoke-virtual {v0, v2}, Lorg/objectweb/asm/e;->P(I)I

    move-result v3

    add-int/lit8 v4, v2, 0x2

    .line 8
    invoke-virtual {v0, v4, v5}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    move-result-object v10

    add-int/lit8 v4, v2, 0x4

    .line 9
    invoke-virtual {v0, v4, v5}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    move-result-object v11

    add-int/lit8 v4, v2, 0x6

    .line 10
    invoke-virtual {v0, v4}, Lorg/objectweb/asm/e;->P(I)I

    move-result v4

    new-array v12, v4, [Ljava/lang/String;

    add-int/lit8 v2, v2, 0x8

    move v14, v2

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v4, :cond_0

    .line 11
    invoke-virtual {v0, v14, v5}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    move-result-object v6

    aput-object v6, v12, v2

    add-int/lit8 v14, v14, 0x2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {v0}, Lorg/objectweb/asm/e;->i()I

    move-result v2

    add-int/lit8 v4, v2, -0x2

    .line 13
    invoke-virtual {v0, v4}, Lorg/objectweb/asm/e;->P(I)I

    move-result v4

    move/from16 v16, v4

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v13, 0x0

    const/4 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    :goto_1
    if-lez v16, :cond_15

    move v1, v2

    .line 14
    invoke-virtual {v0, v1, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v2

    move/from16 v29, v1

    add-int/lit8 v1, v29, 0x2

    .line 15
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/e;->z(I)I

    move-result v1

    move-object/from16 v30, v4

    add-int/lit8 v4, v29, 0x6

    move-object/from16 v29, v6

    .line 16
    const-string v6, "SourceFile"

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    .line 17
    invoke-virtual {v0, v4, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v2

    move-object v8, v2

    move v2, v3

    move v3, v4

    move-object/from16 v30, v10

    move-object/from16 v6, v29

    move v4, v1

    move-object/from16 v29, v9

    goto/16 :goto_7

    .line 18
    :cond_1
    const-string v6, "InnerClasses"

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    move v2, v3

    move v3, v4

    move/from16 v27, v3

    :goto_2
    move-object/from16 v6, v29

    move-object/from16 v8, v30

    move v4, v1

    move-object/from16 v29, v9

    :goto_3
    move-object/from16 v30, v10

    goto/16 :goto_7

    .line 19
    :cond_2
    const-string v6, "EnclosingMethod"

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3

    move v2, v3

    move v3, v4

    move v15, v3

    goto :goto_2

    .line 20
    :cond_3
    const-string v6, "NestHost"

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    .line 21
    invoke-virtual {v0, v4, v5}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    move-result-object v7

    :goto_4
    move v2, v3

    :goto_5
    move v3, v4

    goto :goto_2

    .line 22
    :cond_4
    const-string v6, "NestMembers"

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_5

    move v2, v3

    move v3, v4

    move/from16 v24, v3

    goto :goto_2

    .line 23
    :cond_5
    const-string v6, "PermittedSubclasses"

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_6

    move v2, v3

    move v3, v4

    move/from16 v26, v3

    goto :goto_2

    .line 24
    :cond_6
    const-string v6, "Signature"

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    .line 25
    invoke-virtual {v0, v4, v5}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v17

    goto :goto_4

    .line 26
    :cond_7
    const-string v6, "RuntimeVisibleAnnotations"

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_8

    move v2, v3

    move v3, v4

    move v13, v3

    goto :goto_2

    .line 27
    :cond_8
    const-string v6, "RuntimeVisibleTypeAnnotations"

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_9

    move v2, v3

    move v3, v4

    move/from16 v22, v3

    goto :goto_2

    .line 28
    :cond_9
    const-string v6, "Deprecated"

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_a

    const/high16 v2, 0x20000

    or-int/2addr v2, v3

    goto :goto_5

    .line 29
    :cond_a
    const-string v6, "Synthetic"

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_b

    or-int/lit16 v2, v3, 0x1000

    goto :goto_5

    .line 30
    :cond_b
    const-string v6, "SourceDebugExtension"

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_d

    .line 31
    iget-object v2, v0, Lorg/objectweb/asm/e;->c:[B

    array-length v2, v2

    sub-int/2addr v2, v4

    if-gt v1, v2, :cond_c

    .line 32
    new-array v2, v1, [C

    .line 33
    invoke-direct {v0, v4, v1, v2}, Lorg/objectweb/asm/e;->Q(II[C)Ljava/lang/String;

    move-result-object v6

    move v2, v3

    move v3, v4

    move-object/from16 v29, v9

    move-object/from16 v8, v30

    move v4, v1

    goto/16 :goto_3

    .line 34
    :cond_c
    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-direct {v1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v1

    .line 35
    :cond_d
    const-string v6, "RuntimeInvisibleAnnotations"

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_e

    move v2, v3

    move v3, v4

    move/from16 v21, v3

    goto/16 :goto_2

    .line 36
    :cond_e
    const-string v6, "RuntimeInvisibleTypeAnnotations"

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_f

    move v2, v3

    move v3, v4

    move/from16 v23, v3

    goto/16 :goto_2

    .line 37
    :cond_f
    const-string v6, "Record"

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_10

    const/high16 v2, 0x10000

    or-int/2addr v2, v3

    move v3, v4

    move/from16 v28, v3

    goto/16 :goto_2

    .line 38
    :cond_10
    const-string v6, "Module"

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_11

    move v2, v3

    move v3, v4

    move/from16 v18, v3

    goto/16 :goto_2

    .line 39
    :cond_11
    const-string v6, "ModuleMainClass"

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_12

    .line 40
    invoke-virtual {v0, v4, v5}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    move-result-object v20

    goto/16 :goto_4

    .line 41
    :cond_12
    const-string v6, "ModulePackages"

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_13

    move v2, v3

    move v3, v4

    move/from16 v19, v3

    goto/16 :goto_2

    .line 42
    :cond_13
    const-string v6, "BootstrapMethods"

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_14

    const/4 v6, -0x1

    move-object/from16 v31, v7

    const/4 v7, 0x0

    move-object/from16 v8, v29

    move-object/from16 v29, v9

    move-object v9, v8

    move-object/from16 v8, v30

    move-object/from16 v30, v10

    move-object/from16 v10, v31

    move/from16 v31, v3

    move v3, v4

    move v4, v1

    move-object/from16 v1, p2

    .line 43
    invoke-direct/range {v0 .. v7}, Lorg/objectweb/asm/e;->p([Lorg/objectweb/asm/c;Ljava/lang/String;II[CI[Lorg/objectweb/asm/r;)Lorg/objectweb/asm/c;

    move-result-object v2

    move-object/from16 v7, v25

    .line 44
    iput-object v7, v2, Lorg/objectweb/asm/c;->c:Lorg/objectweb/asm/c;

    move-object/from16 v25, v2

    :goto_6
    move-object v6, v9

    move-object v7, v10

    move/from16 v2, v31

    goto :goto_7

    :cond_14
    move-object/from16 v8, v29

    move-object/from16 v29, v9

    move-object v9, v8

    move/from16 v31, v3

    move v3, v4

    move-object/from16 v8, v30

    move v4, v1

    move-object/from16 v30, v10

    move-object v10, v7

    move-object/from16 v7, v25

    goto :goto_6

    :goto_7
    add-int v1, v3, v4

    add-int/lit8 v16, v16, -0x1

    move v3, v2

    move-object v4, v8

    move-object/from16 v9, v29

    move-object/from16 v10, v30

    move/from16 v8, p3

    move v2, v1

    move-object/from16 v1, p2

    goto/16 :goto_1

    :cond_15
    move/from16 v31, v3

    move-object v8, v4

    move-object/from16 v29, v9

    move-object/from16 v30, v10

    move-object v9, v6

    move-object v10, v7

    move-object/from16 v7, v25

    .line 45
    iget-object v1, v0, Lorg/objectweb/asm/e;->d:[I

    const/4 v2, 0x1

    aget v1, v1, v2

    add-int/lit8 v1, v1, -0x7

    .line 46
    invoke-virtual {v0, v1}, Lorg/objectweb/asm/e;->z(I)I

    move-result v1

    move-object v0, v11

    move-object v11, v5

    move-object v5, v0

    move-object/from16 v0, p1

    move-object v6, v12

    move-object/from16 v4, v17

    move-object/from16 v3, v30

    move v12, v2

    move/from16 v2, v31

    .line 47
    invoke-virtual/range {v0 .. v6}, Lorg/objectweb/asm/f;->a(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    and-int/lit8 v1, p3, 0x2

    if-nez v1, :cond_17

    if-nez v8, :cond_16

    if-eqz v9, :cond_17

    .line 48
    :cond_16
    invoke-virtual {v0, v8, v9}, Lorg/objectweb/asm/f;->n(Ljava/lang/String;Ljava/lang/String;)V

    :cond_17
    move-object v1, v0

    if-eqz v18, :cond_18

    move/from16 v3, v18

    move/from16 v4, v19

    move-object/from16 v5, v20

    move-object/from16 v2, v29

    move-object/from16 v0, p0

    .line 49
    invoke-direct/range {v0 .. v5}, Lorg/objectweb/asm/e;->E(Lorg/objectweb/asm/f;Lorg/objectweb/asm/j;IILjava/lang/String;)V

    goto :goto_8

    :cond_18
    move-object/from16 v2, v29

    move-object/from16 v0, p0

    :goto_8
    if-eqz v10, :cond_19

    .line 50
    invoke-virtual {v1, v10}, Lorg/objectweb/asm/f;->i(Ljava/lang/String;)V

    :cond_19
    if-eqz v15, :cond_1c

    .line 51
    invoke-virtual {v0, v15, v11}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    move-result-object v3

    add-int/lit8 v15, v15, 0x2

    .line 52
    invoke-virtual {v0, v15}, Lorg/objectweb/asm/e;->P(I)I

    move-result v4

    if-nez v4, :cond_1a

    const/4 v5, 0x0

    goto :goto_9

    .line 53
    :cond_1a
    iget-object v5, v0, Lorg/objectweb/asm/e;->d:[I

    aget v5, v5, v4

    invoke-virtual {v0, v5, v11}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v5

    :goto_9
    if-nez v4, :cond_1b

    const/4 v4, 0x0

    goto :goto_a

    .line 54
    :cond_1b
    iget-object v6, v0, Lorg/objectweb/asm/e;->d:[I

    aget v4, v6, v4

    add-int/lit8 v4, v4, 0x2

    invoke-virtual {v0, v4, v11}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v4

    .line 55
    :goto_a
    invoke-virtual {v1, v3, v5, v4}, Lorg/objectweb/asm/f;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_1c
    if-eqz v13, :cond_1d

    .line 56
    invoke-virtual {v0, v13}, Lorg/objectweb/asm/e;->P(I)I

    move-result v3

    add-int/lit8 v13, v13, 0x2

    :goto_b
    add-int/lit8 v4, v3, -0x1

    if-lez v3, :cond_1d

    .line 57
    invoke-virtual {v0, v13, v11}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v3

    add-int/lit8 v13, v13, 0x2

    .line 58
    invoke-virtual {v1, v3, v12}, Lorg/objectweb/asm/f;->b(Ljava/lang/String;Z)Lorg/objectweb/asm/a;

    move-result-object v3

    .line 59
    invoke-direct {v0, v3, v13, v12, v11}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    move-result v13

    move v3, v4

    goto :goto_b

    :cond_1d
    move/from16 v13, v21

    if-eqz v13, :cond_1e

    .line 60
    invoke-virtual {v0, v13}, Lorg/objectweb/asm/e;->P(I)I

    move-result v3

    add-int/lit8 v21, v13, 0x2

    move/from16 v4, v21

    :goto_c
    add-int/lit8 v5, v3, -0x1

    if-lez v3, :cond_1e

    .line 61
    invoke-virtual {v0, v4, v11}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v3

    add-int/lit8 v4, v4, 0x2

    const/4 v6, 0x0

    .line 62
    invoke-virtual {v1, v3, v6}, Lorg/objectweb/asm/f;->b(Ljava/lang/String;Z)Lorg/objectweb/asm/a;

    move-result-object v3

    .line 63
    invoke-direct {v0, v3, v4, v12, v11}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    move-result v4

    move v3, v5

    goto :goto_c

    :cond_1e
    move/from16 v13, v22

    if-eqz v13, :cond_1f

    .line 64
    invoke-virtual {v0, v13}, Lorg/objectweb/asm/e;->P(I)I

    move-result v3

    add-int/lit8 v22, v13, 0x2

    move/from16 v4, v22

    :goto_d
    add-int/lit8 v5, v3, -0x1

    if-lez v3, :cond_1f

    .line 65
    invoke-direct {v0, v2, v4}, Lorg/objectweb/asm/e;->M(Lorg/objectweb/asm/j;I)I

    move-result v3

    .line 66
    invoke-virtual {v0, v3, v11}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v4

    add-int/lit8 v3, v3, 0x2

    .line 67
    iget v6, v2, Lorg/objectweb/asm/j;->h:I

    iget-object v8, v2, Lorg/objectweb/asm/j;->i:Lorg/objectweb/asm/c0;

    .line 68
    invoke-virtual {v1, v6, v8, v4, v12}, Lorg/objectweb/asm/f;->o(ILorg/objectweb/asm/c0;Ljava/lang/String;Z)Lorg/objectweb/asm/a;

    move-result-object v4

    .line 69
    invoke-direct {v0, v4, v3, v12, v11}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    move-result v4

    move v3, v5

    goto :goto_d

    :cond_1f
    move/from16 v13, v23

    if-eqz v13, :cond_20

    .line 70
    invoke-virtual {v0, v13}, Lorg/objectweb/asm/e;->P(I)I

    move-result v3

    add-int/lit8 v23, v13, 0x2

    move/from16 v4, v23

    :goto_e
    add-int/lit8 v5, v3, -0x1

    if-lez v3, :cond_20

    .line 71
    invoke-direct {v0, v2, v4}, Lorg/objectweb/asm/e;->M(Lorg/objectweb/asm/j;I)I

    move-result v3

    .line 72
    invoke-virtual {v0, v3, v11}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v4

    add-int/lit8 v3, v3, 0x2

    .line 73
    iget v6, v2, Lorg/objectweb/asm/j;->h:I

    iget-object v8, v2, Lorg/objectweb/asm/j;->i:Lorg/objectweb/asm/c0;

    const/4 v9, 0x0

    .line 74
    invoke-virtual {v1, v6, v8, v4, v9}, Lorg/objectweb/asm/f;->o(ILorg/objectweb/asm/c0;Ljava/lang/String;Z)Lorg/objectweb/asm/a;

    move-result-object v4

    .line 75
    invoke-direct {v0, v4, v3, v12, v11}, Lorg/objectweb/asm/e;->x(Lorg/objectweb/asm/a;IZ[C)I

    move-result v4

    move v3, v5

    goto :goto_e

    :cond_20
    :goto_f
    if-eqz v7, :cond_21

    .line 76
    iget-object v3, v7, Lorg/objectweb/asm/c;->c:Lorg/objectweb/asm/c;

    const/4 v4, 0x0

    .line 77
    iput-object v4, v7, Lorg/objectweb/asm/c;->c:Lorg/objectweb/asm/c;

    .line 78
    invoke-virtual {v1, v7}, Lorg/objectweb/asm/f;->c(Lorg/objectweb/asm/c;)V

    move-object v7, v3

    goto :goto_f

    :cond_21
    move/from16 v13, v24

    if-eqz v13, :cond_22

    .line 79
    invoke-virtual {v0, v13}, Lorg/objectweb/asm/e;->P(I)I

    move-result v3

    add-int/lit8 v24, v13, 0x2

    move/from16 v4, v24

    :goto_10
    add-int/lit8 v5, v3, -0x1

    if-lez v3, :cond_22

    .line 80
    invoke-virtual {v0, v4, v11}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Lorg/objectweb/asm/f;->j(Ljava/lang/String;)V

    add-int/lit8 v4, v4, 0x2

    move v3, v5

    goto :goto_10

    :cond_22
    move/from16 v13, v26

    if-eqz v13, :cond_23

    .line 81
    invoke-virtual {v0, v13}, Lorg/objectweb/asm/e;->P(I)I

    move-result v3

    add-int/lit8 v26, v13, 0x2

    move/from16 v4, v26

    :goto_11
    add-int/lit8 v5, v3, -0x1

    if-lez v3, :cond_23

    .line 82
    invoke-virtual {v0, v4, v11}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    move-result-object v3

    .line 83
    invoke-virtual {v1, v3}, Lorg/objectweb/asm/f;->l(Ljava/lang/String;)V

    add-int/lit8 v4, v4, 0x2

    move v3, v5

    goto :goto_11

    :cond_23
    move/from16 v13, v27

    if-eqz v13, :cond_24

    .line 84
    invoke-virtual {v0, v13}, Lorg/objectweb/asm/e;->P(I)I

    move-result v3

    add-int/lit8 v27, v13, 0x2

    move/from16 v4, v27

    :goto_12
    add-int/lit8 v5, v3, -0x1

    if-lez v3, :cond_24

    .line 85
    invoke-virtual {v0, v4, v11}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    move-result-object v3

    add-int/lit8 v6, v4, 0x2

    .line 86
    invoke-virtual {v0, v6, v11}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    move-result-object v6

    add-int/lit8 v7, v4, 0x4

    .line 87
    invoke-virtual {v0, v7, v11}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    move-result-object v7

    add-int/lit8 v8, v4, 0x6

    .line 88
    invoke-virtual {v0, v8}, Lorg/objectweb/asm/e;->P(I)I

    move-result v8

    .line 89
    invoke-virtual {v1, v3, v6, v7, v8}, Lorg/objectweb/asm/f;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    add-int/lit8 v4, v4, 0x8

    move v3, v5

    goto :goto_12

    :cond_24
    move/from16 v13, v28

    if-eqz v13, :cond_25

    .line 90
    invoke-virtual {v0, v13}, Lorg/objectweb/asm/e;->P(I)I

    move-result v3

    add-int/lit8 v28, v13, 0x2

    move/from16 v4, v28

    :goto_13
    add-int/lit8 v5, v3, -0x1

    if-lez v3, :cond_25

    .line 91
    invoke-direct {v0, v1, v2, v4}, Lorg/objectweb/asm/e;->H(Lorg/objectweb/asm/f;Lorg/objectweb/asm/j;I)I

    move-result v4

    move v3, v5

    goto :goto_13

    .line 92
    :cond_25
    invoke-virtual {v0, v14}, Lorg/objectweb/asm/e;->P(I)I

    move-result v3

    add-int/lit8 v14, v14, 0x2

    :goto_14
    add-int/lit8 v4, v3, -0x1

    if-lez v3, :cond_26

    .line 93
    invoke-direct {v0, v1, v2, v14}, Lorg/objectweb/asm/e;->y(Lorg/objectweb/asm/f;Lorg/objectweb/asm/j;I)I

    move-result v14

    move v3, v4

    goto :goto_14

    .line 94
    :cond_26
    invoke-virtual {v0, v14}, Lorg/objectweb/asm/e;->P(I)I

    move-result v3

    add-int/lit8 v14, v14, 0x2

    :goto_15
    add-int/lit8 v4, v3, -0x1

    if-lez v3, :cond_27

    .line 95
    invoke-direct {v0, v1, v2, v14}, Lorg/objectweb/asm/e;->C(Lorg/objectweb/asm/f;Lorg/objectweb/asm/j;I)I

    move-result v14

    move v3, v4

    goto :goto_15

    .line 96
    :cond_27
    invoke-virtual {v1}, Lorg/objectweb/asm/f;->d()V

    return-void
.end method

.method public g()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lorg/objectweb/asm/e;->b:I

    .line 3
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/e;->P(I)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public h()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lorg/objectweb/asm/e;->b:I

    .line 3
    add-int/lit8 v0, v0, 0x2

    .line 5
    iget v1, p0, Lorg/objectweb/asm/e;->h:I

    .line 7
    new-array v1, v1, [C

    .line 9
    invoke-virtual {p0, v0, v1}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method final i()I
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Lorg/objectweb/asm/e;->b:I

    .line 3
    add-int/lit8 v1, v0, 0x8

    .line 5
    add-int/lit8 v0, v0, 0x6

    .line 7
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/e;->P(I)I

    .line 10
    move-result v0

    .line 11
    mul-int/lit8 v0, v0, 0x2

    .line 13
    add-int/2addr v0, v1

    .line 14
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/e;->P(I)I

    .line 17
    move-result v1

    .line 18
    add-int/lit8 v0, v0, 0x2

    .line 20
    :goto_0
    add-int/lit8 v2, v1, -0x1

    .line 22
    if-lez v1, :cond_1

    .line 24
    add-int/lit8 v1, v0, 0x6

    .line 26
    invoke-virtual {p0, v1}, Lorg/objectweb/asm/e;->P(I)I

    .line 29
    move-result v1

    .line 30
    add-int/lit8 v0, v0, 0x8

    .line 32
    :goto_1
    add-int/lit8 v3, v1, -0x1

    .line 34
    if-lez v1, :cond_0

    .line 36
    add-int/lit8 v1, v0, 0x2

    .line 38
    invoke-virtual {p0, v1}, Lorg/objectweb/asm/e;->z(I)I

    .line 41
    move-result v1

    .line 42
    add-int/lit8 v1, v1, 0x6

    .line 44
    add-int/2addr v0, v1

    .line 45
    move v1, v3

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    move v1, v2

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/e;->P(I)I

    .line 52
    move-result v1

    .line 53
    add-int/lit8 v0, v0, 0x2

    .line 55
    :goto_2
    add-int/lit8 v2, v1, -0x1

    .line 57
    if-lez v1, :cond_3

    .line 59
    add-int/lit8 v1, v0, 0x6

    .line 61
    invoke-virtual {p0, v1}, Lorg/objectweb/asm/e;->P(I)I

    .line 64
    move-result v1

    .line 65
    add-int/lit8 v0, v0, 0x8

    .line 67
    :goto_3
    add-int/lit8 v3, v1, -0x1

    .line 69
    if-lez v1, :cond_2

    .line 71
    add-int/lit8 v1, v0, 0x2

    .line 73
    invoke-virtual {p0, v1}, Lorg/objectweb/asm/e;->z(I)I

    .line 76
    move-result v1

    .line 77
    add-int/lit8 v1, v1, 0x6

    .line 79
    add-int/2addr v0, v1

    .line 80
    move v1, v3

    .line 81
    goto :goto_3

    .line 82
    :cond_2
    move v1, v2

    .line 83
    goto :goto_2

    .line 84
    :cond_3
    add-int/lit8 v0, v0, 0x2

    .line 86
    return v0
.end method

.method public j()[Ljava/lang/String;
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Lorg/objectweb/asm/e;->b:I

    .line 3
    add-int/lit8 v0, v0, 0x6

    .line 5
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/e;->P(I)I

    .line 8
    move-result v1

    .line 9
    new-array v2, v1, [Ljava/lang/String;

    .line 11
    if-lez v1, :cond_0

    .line 13
    iget v3, p0, Lorg/objectweb/asm/e;->h:I

    .line 15
    new-array v3, v3, [C

    .line 17
    const/4 v4, 0x0

    .line 18
    :goto_0
    if-ge v4, v1, :cond_0

    .line 20
    add-int/lit8 v0, v0, 0x2

    .line 22
    invoke-virtual {p0, v0, v3}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    .line 25
    move-result-object v5

    .line 26
    aput-object v5, v2, v4

    .line 28
    add-int/lit8 v4, v4, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-object v2
.end method

.method public k(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/e;->d:[I

    .line 3
    aget p1, v0, p1

    .line 5
    return p1
.end method

.method public l()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/e;->d:[I

    .line 3
    array-length v0, v0

    .line 4
    return v0
.end method

.method public m()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lorg/objectweb/asm/e;->h:I

    .line 3
    return v0
.end method

.method public n()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lorg/objectweb/asm/e;->b:I

    .line 3
    add-int/lit8 v0, v0, 0x4

    .line 5
    iget v1, p0, Lorg/objectweb/asm/e;->h:I

    .line 7
    new-array v1, v1, [C

    .line 9
    invoke-virtual {p0, v0, v1}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public r(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/e;->c:[B

    .line 3
    aget-byte p1, v0, p1

    .line 5
    and-int/lit16 p1, p1, 0xff

    .line 7
    return p1
.end method

.method public s(I[C)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lorg/objectweb/asm/e;->L(I[C)Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public u(I[C)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/e;->d:[I

    .line 3
    aget v0, v0, p1

    .line 5
    iget-object v1, p0, Lorg/objectweb/asm/e;->c:[B

    .line 7
    add-int/lit8 v2, v0, -0x1

    .line 9
    aget-byte v1, v1, v2

    .line 11
    packed-switch v1, :pswitch_data_0

    .line 14
    packed-switch v1, :pswitch_data_1

    .line 17
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 19
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 22
    throw p1

    .line 23
    :pswitch_0
    invoke-direct {p0, p1, p2}, Lorg/objectweb/asm/e;->v(I[C)Lorg/objectweb/asm/h;

    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :pswitch_1
    invoke-virtual {p0, v0, p2}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 31
    move-result-object p1

    .line 32
    invoke-static {p1}, Lorg/objectweb/asm/b0;->r(Ljava/lang/String;)Lorg/objectweb/asm/b0;

    .line 35
    move-result-object p1

    .line 36
    return-object p1

    .line 37
    :pswitch_2
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/e;->r(I)I

    .line 40
    move-result v1

    .line 41
    iget-object p1, p0, Lorg/objectweb/asm/e;->d:[I

    .line 43
    const/4 v2, 0x1

    .line 44
    add-int/2addr v0, v2

    .line 45
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/e;->P(I)I

    .line 48
    move-result v0

    .line 49
    aget p1, p1, v0

    .line 51
    iget-object v0, p0, Lorg/objectweb/asm/e;->d:[I

    .line 53
    add-int/lit8 v3, p1, 0x2

    .line 55
    invoke-virtual {p0, v3}, Lorg/objectweb/asm/e;->P(I)I

    .line 58
    move-result v3

    .line 59
    aget v0, v0, v3

    .line 61
    move v3, v2

    .line 62
    invoke-virtual {p0, p1, p2}, Lorg/objectweb/asm/e;->s(I[C)Ljava/lang/String;

    .line 65
    move-result-object v2

    .line 66
    move v4, v3

    .line 67
    invoke-virtual {p0, v0, p2}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 70
    move-result-object v3

    .line 71
    add-int/lit8 v0, v0, 0x2

    .line 73
    invoke-virtual {p0, v0, p2}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 76
    move-result-object p2

    .line 77
    iget-object v0, p0, Lorg/objectweb/asm/e;->c:[B

    .line 79
    sub-int/2addr p1, v4

    .line 80
    aget-byte p1, v0, p1

    .line 82
    const/16 v0, 0xb

    .line 84
    if-ne p1, v0, :cond_0

    .line 86
    move v5, v4

    .line 87
    goto :goto_0

    .line 88
    :cond_0
    const/4 p1, 0x0

    .line 89
    move v5, p1

    .line 90
    :goto_0
    new-instance v0, Lorg/objectweb/asm/p;

    .line 92
    move-object v4, p2

    .line 93
    invoke-direct/range {v0 .. v5}, Lorg/objectweb/asm/p;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 96
    return-object v0

    .line 97
    :pswitch_3
    invoke-virtual {p0, v0, p2}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 100
    move-result-object p1

    .line 101
    return-object p1

    .line 102
    :pswitch_4
    invoke-virtual {p0, v0, p2}, Lorg/objectweb/asm/e;->O(I[C)Ljava/lang/String;

    .line 105
    move-result-object p1

    .line 106
    invoke-static {p1}, Lorg/objectweb/asm/b0;->t(Ljava/lang/String;)Lorg/objectweb/asm/b0;

    .line 109
    move-result-object p1

    .line 110
    return-object p1

    .line 111
    :pswitch_5
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/e;->B(I)J

    .line 114
    move-result-wide p1

    .line 115
    invoke-static {p1, p2}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 118
    move-result-wide p1

    .line 119
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 122
    move-result-object p1

    .line 123
    return-object p1

    .line 124
    :pswitch_6
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/e;->B(I)J

    .line 127
    move-result-wide p1

    .line 128
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 131
    move-result-object p1

    .line 132
    return-object p1

    .line 133
    :pswitch_7
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/e;->z(I)I

    .line 136
    move-result p1

    .line 137
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 140
    move-result p1

    .line 141
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 144
    move-result-object p1

    .line 145
    return-object p1

    .line 146
    :pswitch_8
    invoke-virtual {p0, v0}, Lorg/objectweb/asm/e;->z(I)I

    .line 149
    move-result p1

    .line 150
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 153
    move-result-object p1

    .line 154
    return-object p1

    .line 11
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch

    .line 14
    :pswitch_data_1
    .packed-switch 0xf
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public z(I)I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lorg/objectweb/asm/e;->c:[B

    .line 3
    aget-byte v1, v0, p1

    .line 5
    and-int/lit16 v1, v1, 0xff

    .line 7
    shl-int/lit8 v1, v1, 0x18

    .line 9
    add-int/lit8 v2, p1, 0x1

    .line 11
    aget-byte v2, v0, v2

    .line 13
    and-int/lit16 v2, v2, 0xff

    .line 15
    shl-int/lit8 v2, v2, 0x10

    .line 17
    or-int/2addr v1, v2

    .line 18
    add-int/lit8 v2, p1, 0x2

    .line 20
    aget-byte v2, v0, v2

    .line 22
    and-int/lit16 v2, v2, 0xff

    .line 24
    shl-int/lit8 v2, v2, 0x8

    .line 26
    or-int/2addr v1, v2

    .line 27
    add-int/lit8 p1, p1, 0x3

    .line 29
    aget-byte p1, v0, p1

    .line 31
    and-int/lit16 p1, p1, 0xff

    .line 33
    or-int/2addr p1, v1

    .line 34
    return p1
.end method
