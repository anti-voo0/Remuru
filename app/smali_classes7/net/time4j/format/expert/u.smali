.class Lnet/time4j/format/expert/u;
.super Ljava/lang/Object;
.source "NumberProcessor.java"

# interfaces
.implements Lnet/time4j/format/expert/i;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lnet/time4j/format/expert/i<",
        "TV;>;"
    }
.end annotation


# static fields
.field private static final o:[I

.field static final synthetic p:Z


# instance fields
.field private final a:Lnet/time4j/engine/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/q<",
            "TV;>;"
        }
    .end annotation
.end field

.field private final b:Z

.field private final c:I

.field private final d:I

.field private final e:Lnet/time4j/format/expert/b0;

.field private final f:Z

.field private final g:Z

.field private final h:Lnet/time4j/format/g;

.field private final i:I

.field private final j:C

.field private final k:Lnet/time4j/format/j;

.field private final l:I

.field private final m:I

.field private final n:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0xa

    .line 3
    new-array v0, v0, [I

    .line 5
    fill-array-data v0, :array_0

    .line 8
    sput-object v0, Lnet/time4j/format/expert/u;->o:[I

    .line 10
    return-void

    .line 5
    :array_0
    .array-data 4
        0x9
        0x63
        0x3e7
        0x270f
        0x1869f
        0xf423f
        0x98967f
        0x5f5e0ff
        0x3b9ac9ff
        0x7fffffff
    .end array-data
.end method

.method constructor <init>(Lnet/time4j/engine/q;ZIILnet/time4j/format/expert/b0;Z)V
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/q<",
            "TV;>;ZII",
            "Lnet/time4j/format/expert/b0;",
            "Z)V"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v9, Lnet/time4j/format/j;->ARABIC:Lnet/time4j/format/j;

    sget-object v10, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v7, 0x0

    const/16 v8, 0x30

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move/from16 v3, p3

    move/from16 v4, p4

    move-object/from16 v5, p5

    move/from16 v6, p6

    invoke-direct/range {v0 .. v12}, Lnet/time4j/format/expert/u;-><init>(Lnet/time4j/engine/q;ZIILnet/time4j/format/expert/b0;ZICLnet/time4j/format/j;Lnet/time4j/format/g;IZ)V

    return-void
.end method

.method private constructor <init>(Lnet/time4j/engine/q;ZIILnet/time4j/format/expert/b0;ZICLnet/time4j/format/j;Lnet/time4j/format/g;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/q<",
            "TV;>;ZII",
            "Lnet/time4j/format/expert/b0;",
            "ZIC",
            "Lnet/time4j/format/j;",
            "Lnet/time4j/format/g;",
            "IZ)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 4
    iput-boolean p2, p0, Lnet/time4j/format/expert/u;->b:Z

    .line 5
    iput p3, p0, Lnet/time4j/format/expert/u;->c:I

    .line 6
    iput p4, p0, Lnet/time4j/format/expert/u;->d:I

    .line 7
    iput-object p5, p0, Lnet/time4j/format/expert/u;->e:Lnet/time4j/format/expert/b0;

    .line 8
    iput-boolean p6, p0, Lnet/time4j/format/expert/u;->f:Z

    .line 9
    iput-boolean p12, p0, Lnet/time4j/format/expert/u;->n:Z

    if-eqz p1, :cond_a

    if-eqz p5, :cond_9

    const/4 p6, 0x1

    if-lt p3, p6, :cond_8

    if-gt p3, p4, :cond_7

    if-eqz p2, :cond_1

    if-ne p3, p4, :cond_0

    goto :goto_0

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Variable width in fixed-width-mode: "

    const-string p5, " != "

    .line 11
    invoke-static {p2, p4, p5, p3}, Landroidx/compose/foundation/text/input/j;->a(Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 12
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    if-eqz p2, :cond_3

    .line 13
    sget-object p2, Lnet/time4j/format/expert/b0;->SHOW_NEVER:Lnet/time4j/format/expert/b0;

    if-ne p5, p2, :cond_2

    goto :goto_1

    .line 14
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Sign policy must be SHOW_NEVER in fixed-width-mode."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 15
    :cond_3
    :goto_1
    invoke-direct {p0, p9}, Lnet/time4j/format/expert/u;->h(Lnet/time4j/format/j;)I

    move-result p2

    .line 16
    invoke-virtual {p9}, Lnet/time4j/format/j;->l()Z

    move-result p5

    if-eqz p5, :cond_6

    if-gt p3, p2, :cond_5

    if-gt p4, p2, :cond_4

    goto :goto_2

    .line 17
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Max digits out of range: "

    .line 18
    invoke-static {p2, p4}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 19
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 20
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Min digits out of range: "

    .line 21
    invoke-static {p2, p3}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 22
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 23
    :cond_6
    :goto_2
    invoke-interface {p1}, Lnet/time4j/engine/q;->name()Ljava/lang/String;

    move-result-object p1

    const-string p3, "YEAR_OF_ERA"

    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    iput-boolean p1, p0, Lnet/time4j/format/expert/u;->g:Z

    .line 24
    iput p7, p0, Lnet/time4j/format/expert/u;->i:I

    .line 25
    iput-char p8, p0, Lnet/time4j/format/expert/u;->j:C

    .line 26
    iput-object p9, p0, Lnet/time4j/format/expert/u;->k:Lnet/time4j/format/j;

    .line 27
    iput-object p10, p0, Lnet/time4j/format/expert/u;->h:Lnet/time4j/format/g;

    .line 28
    iput p11, p0, Lnet/time4j/format/expert/u;->l:I

    .line 29
    iput p2, p0, Lnet/time4j/format/expert/u;->m:I

    return-void

    .line 30
    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Max smaller than min: "

    const-string p5, " < "

    .line 31
    invoke-static {p2, p4, p5, p3}, Landroidx/compose/foundation/text/input/j;->a(Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 32
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 33
    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Not positive: "

    .line 34
    invoke-static {p2, p3}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 35
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 36
    :cond_9
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "Missing sign policy."

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 37
    :cond_a
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "Missing element."

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private static g(ILjava/lang/Appendable;C)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    mul-int/lit8 v0, p0, 0x67

    .line 3
    ushr-int/lit8 v0, v0, 0xa

    .line 5
    shl-int/lit8 v1, v0, 0x3

    .line 7
    shl-int/lit8 v2, v0, 0x1

    .line 9
    add-int/2addr v1, v2

    .line 10
    sub-int/2addr p0, v1

    .line 11
    add-int/2addr v0, p2

    .line 12
    int-to-char v0, v0

    .line 13
    invoke-interface {p1, v0}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 16
    add-int/2addr p0, p2

    .line 17
    int-to-char p0, p0

    .line 18
    invoke-interface {p1, p0}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 21
    return-void
.end method

.method private h(Lnet/time4j/format/j;)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Lnet/time4j/format/j;->l()Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_2

    .line 7
    iget-object p1, p0, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 9
    invoke-interface {p1}, Lnet/time4j/engine/q;->getType()Ljava/lang/Class;

    .line 12
    move-result-object p1

    .line 13
    const-class v0, Ljava/lang/Integer;

    .line 15
    if-ne p1, v0, :cond_0

    .line 17
    const/16 p1, 0xa

    .line 19
    return p1

    .line 20
    :cond_0
    const-class v0, Ljava/lang/Long;

    .line 22
    if-ne p1, v0, :cond_1

    .line 24
    const/16 p1, 0x12

    .line 26
    return p1

    .line 27
    :cond_1
    const/16 p1, 0x9

    .line 29
    return p1

    .line 30
    :cond_2
    const/16 p1, 0x64

    .line 32
    return p1
.end method

.method private static i(I)I
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    sget-object v1, Lnet/time4j/format/expert/u;->o:[I

    .line 4
    aget v1, v1, v0

    .line 6
    if-gt p0, v1, :cond_0

    .line 8
    add-int/lit8 v0, v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 13
    goto :goto_0
.end method


# virtual methods
.method public a()Lnet/time4j/engine/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/q<",
            "TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 3
    return-object v0
.end method

.method public b(Lnet/time4j/engine/q;)Lnet/time4j/format/expert/i;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/q<",
            "TV;>;)",
            "Lnet/time4j/format/expert/i<",
            "TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lnet/time4j/format/expert/u;->f:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 7
    if-ne v0, p1, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v1, Lnet/time4j/format/expert/u;

    .line 12
    iget-boolean v3, p0, Lnet/time4j/format/expert/u;->b:Z

    .line 14
    iget v4, p0, Lnet/time4j/format/expert/u;->c:I

    .line 16
    iget v5, p0, Lnet/time4j/format/expert/u;->d:I

    .line 18
    iget-object v6, p0, Lnet/time4j/format/expert/u;->e:Lnet/time4j/format/expert/b0;

    .line 20
    const/4 v7, 0x0

    .line 21
    move-object v2, p1

    .line 22
    invoke-direct/range {v1 .. v7}, Lnet/time4j/format/expert/u;-><init>(Lnet/time4j/engine/q;ZIILnet/time4j/format/expert/b0;Z)V

    .line 25
    return-object v1

    .line 26
    :cond_1
    :goto_0
    return-object p0
.end method

.method public c(Lnet/time4j/format/expert/c;Lnet/time4j/engine/d;I)Lnet/time4j/format/expert/i;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/c<",
            "*>;",
            "Lnet/time4j/engine/d;",
            "I)",
            "Lnet/time4j/format/expert/i<",
            "TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p2

    .line 5
    sget-object v2, Lnet/time4j/format/a;->l:Lnet/time4j/engine/c;

    .line 7
    sget-object v3, Lnet/time4j/format/j;->ARABIC:Lnet/time4j/format/j;

    .line 9
    invoke-interface {v1, v2, v3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object v2

    .line 13
    move-object v13, v2

    .line 14
    check-cast v13, Lnet/time4j/format/j;

    .line 16
    sget-object v2, Lnet/time4j/format/a;->m:Lnet/time4j/engine/c;

    .line 18
    invoke-interface {v1, v2}, Lnet/time4j/engine/d;->c(Lnet/time4j/engine/c;)Z

    .line 21
    move-result v4

    .line 22
    const/16 v5, 0x30

    .line 24
    const/4 v6, 0x0

    .line 25
    if-eqz v4, :cond_0

    .line 27
    invoke-interface {v1, v2}, Lnet/time4j/engine/d;->a(Lnet/time4j/engine/c;)Ljava/lang/Object;

    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Ljava/lang/Character;

    .line 33
    invoke-virtual {v2}, Ljava/lang/Character;->charValue()C

    .line 36
    move-result v2

    .line 37
    :goto_0
    move v12, v2

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    invoke-virtual {v13}, Lnet/time4j/format/j;->l()Z

    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_1

    .line 45
    invoke-virtual {v13}, Lnet/time4j/format/j;->j()Ljava/lang/String;

    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v2, v6}, Ljava/lang/String;->charAt(I)C

    .line 52
    move-result v2

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    move v12, v5

    .line 55
    :goto_1
    sget-object v2, Lnet/time4j/format/a;->s:Lnet/time4j/engine/c;

    .line 57
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    move-result-object v4

    .line 61
    invoke-interface {v1, v2, v4}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    move-result-object v2

    .line 65
    check-cast v2, Ljava/lang/Integer;

    .line 67
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 70
    move-result v15

    .line 71
    if-ne v13, v3, :cond_2

    .line 73
    if-ne v12, v5, :cond_2

    .line 75
    iget-boolean v2, v0, Lnet/time4j/format/expert/u;->b:Z

    .line 77
    if-eqz v2, :cond_2

    .line 79
    if-nez v15, :cond_2

    .line 81
    iget-object v2, v0, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 83
    invoke-interface {v2}, Lnet/time4j/engine/q;->getType()Ljava/lang/Class;

    .line 86
    move-result-object v2

    .line 87
    const-class v3, Ljava/lang/Integer;

    .line 89
    if-ne v2, v3, :cond_2

    .line 91
    iget-boolean v2, v0, Lnet/time4j/format/expert/u;->g:Z

    .line 93
    if-nez v2, :cond_2

    .line 95
    const/4 v6, 0x1

    .line 96
    :cond_2
    move/from16 v16, v6

    .line 98
    new-instance v4, Lnet/time4j/format/expert/u;

    .line 100
    iget-object v5, v0, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 102
    iget-boolean v6, v0, Lnet/time4j/format/expert/u;->b:Z

    .line 104
    iget v7, v0, Lnet/time4j/format/expert/u;->c:I

    .line 106
    iget v8, v0, Lnet/time4j/format/expert/u;->d:I

    .line 108
    iget-object v9, v0, Lnet/time4j/format/expert/u;->e:Lnet/time4j/format/expert/b0;

    .line 110
    iget-boolean v10, v0, Lnet/time4j/format/expert/u;->f:Z

    .line 112
    sget-object v2, Lnet/time4j/format/a;->f:Lnet/time4j/engine/c;

    .line 114
    sget-object v3, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    .line 116
    invoke-interface {v1, v2, v3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    move-result-object v1

    .line 120
    move-object v14, v1

    .line 121
    check-cast v14, Lnet/time4j/format/g;

    .line 123
    move/from16 v11, p3

    .line 125
    invoke-direct/range {v4 .. v16}, Lnet/time4j/format/expert/u;-><init>(Lnet/time4j/engine/q;ZIILnet/time4j/format/expert/b0;ZICLnet/time4j/format/j;Lnet/time4j/format/g;IZ)V

    .line 128
    return-object v4
.end method

.method public d(Ljava/lang/CharSequence;Lnet/time4j/format/expert/w;Lnet/time4j/engine/d;Lnet/time4j/format/expert/x;Z)V
    .locals 28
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
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 9
    move-object/from16 v4, p4

    .line 11
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 14
    move-result v5

    .line 15
    invoke-virtual {v2}, Lnet/time4j/format/expert/w;->f()I

    .line 18
    move-result v6

    .line 19
    const-string v7, "Sign not allowed due to sign policy."

    .line 21
    const-string v8, "Not enough digits found for: "

    .line 23
    const-string v9, "Digit expected."

    .line 25
    const-string v10, "Parsed number does not fit into an integer: "

    .line 27
    const-wide/32 v16, 0x7fffffff

    .line 30
    const/16 v11, 0x9

    .line 32
    const-wide/16 v18, 0x0

    .line 34
    const-string v12, "Missing digits for: "

    .line 36
    const-wide/16 v20, 0xa

    .line 38
    const/16 v13, 0x2d

    .line 40
    const/16 v14, 0x2b

    .line 42
    const/16 v22, 0x30

    .line 44
    if-eqz p5, :cond_7

    .line 46
    iget-boolean v15, v1, Lnet/time4j/format/expert/u;->n:Z

    .line 48
    if-eqz v15, :cond_7

    .line 50
    if-lt v6, v5, :cond_0

    .line 52
    new-instance v0, Ljava/lang/StringBuilder;

    .line 54
    invoke-direct {v0, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 57
    iget-object v3, v1, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 59
    invoke-interface {v3}, Lnet/time4j/engine/q;->name()Ljava/lang/String;

    .line 62
    move-result-object v3

    .line 63
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v2, v6, v0}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 73
    invoke-virtual {v2}, Lnet/time4j/format/expert/w;->o()V

    .line 76
    return-void

    .line 77
    :cond_0
    invoke-interface {v0, v6}, Ljava/lang/CharSequence;->charAt(I)C

    .line 80
    move-result v3

    .line 81
    if-eq v3, v13, :cond_6

    .line 83
    if-ne v3, v14, :cond_1

    .line 85
    goto :goto_1

    .line 86
    :cond_1
    iget v3, v1, Lnet/time4j/format/expert/u;->c:I

    .line 88
    add-int/2addr v3, v6

    .line 89
    invoke-static {v5, v3}, Ljava/lang/Math;->min(II)I

    .line 92
    move-result v5

    .line 93
    move v7, v6

    .line 94
    move-wide/from16 v12, v18

    .line 96
    :goto_0
    if-ge v7, v5, :cond_2

    .line 98
    invoke-interface {v0, v7}, Ljava/lang/CharSequence;->charAt(I)C

    .line 101
    move-result v14

    .line 102
    add-int/lit8 v14, v14, -0x30

    .line 104
    if-ltz v14, :cond_2

    .line 106
    if-gt v14, v11, :cond_2

    .line 108
    mul-long v12, v12, v20

    .line 110
    int-to-long v14, v14

    .line 111
    add-long/2addr v12, v14

    .line 112
    add-int/lit8 v7, v7, 0x1

    .line 114
    goto :goto_0

    .line 115
    :cond_2
    cmp-long v0, v12, v16

    .line 117
    if-lez v0, :cond_3

    .line 119
    new-instance v0, Ljava/lang/StringBuilder;

    .line 121
    invoke-direct {v0, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 124
    invoke-virtual {v0, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 127
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    move-result-object v0

    .line 131
    invoke-virtual {v2, v6, v0}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 134
    return-void

    .line 135
    :cond_3
    if-ge v7, v3, :cond_5

    .line 137
    if-ne v7, v6, :cond_4

    .line 139
    invoke-virtual {v2, v6, v9}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 142
    return-void

    .line 143
    :cond_4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 145
    invoke-direct {v0, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 148
    iget-object v3, v1, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 150
    invoke-interface {v3}, Lnet/time4j/engine/q;->name()Ljava/lang/String;

    .line 153
    move-result-object v3

    .line 154
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 160
    move-result-object v0

    .line 161
    invoke-virtual {v2, v6, v0}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 164
    return-void

    .line 165
    :cond_5
    iget-object v0, v1, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 167
    long-to-int v3, v12

    .line 168
    invoke-virtual {v4, v0, v3}, Lnet/time4j/format/expert/x;->M(Lnet/time4j/engine/q;I)V

    .line 171
    invoke-virtual {v2, v7}, Lnet/time4j/format/expert/w;->m(I)V

    .line 174
    return-void

    .line 175
    :cond_6
    :goto_1
    invoke-virtual {v2, v6, v7}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 178
    return-void

    .line 179
    :cond_7
    const/4 v15, 0x0

    .line 180
    if-eqz p5, :cond_8

    .line 182
    iget v11, v1, Lnet/time4j/format/expert/u;->l:I

    .line 184
    goto :goto_2

    .line 185
    :cond_8
    sget-object v11, Lnet/time4j/format/a;->s:Lnet/time4j/engine/c;

    .line 187
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 190
    move-result-object v14

    .line 191
    invoke-interface {v3, v11, v14}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 194
    move-result-object v11

    .line 195
    check-cast v11, Ljava/lang/Integer;

    .line 197
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 200
    move-result v11

    .line 201
    :goto_2
    if-lez v11, :cond_9

    .line 203
    sub-int/2addr v5, v11

    .line 204
    :cond_9
    if-lt v6, v5, :cond_a

    .line 206
    new-instance v0, Ljava/lang/StringBuilder;

    .line 208
    invoke-direct {v0, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 211
    iget-object v3, v1, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 213
    invoke-interface {v3}, Lnet/time4j/engine/q;->name()Ljava/lang/String;

    .line 216
    move-result-object v3

    .line 217
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 223
    move-result-object v0

    .line 224
    invoke-virtual {v2, v6, v0}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 227
    invoke-virtual {v2}, Lnet/time4j/format/expert/w;->o()V

    .line 230
    return-void

    .line 231
    :cond_a
    iget-boolean v14, v1, Lnet/time4j/format/expert/u;->g:Z

    .line 233
    if-eqz v14, :cond_d

    .line 235
    iget-object v14, v1, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 237
    instance-of v13, v14, Lec/a;

    .line 239
    if-eqz v13, :cond_d

    .line 241
    const-class v5, Lec/a;

    .line 243
    invoke-virtual {v5, v14}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 246
    move-result-object v5

    .line 247
    check-cast v5, Lec/a;

    .line 249
    invoke-virtual {v2}, Lnet/time4j/format/expert/w;->e()Ljava/text/ParsePosition;

    .line 252
    move-result-object v7

    .line 253
    invoke-interface {v5, v0, v7, v3, v4}, Lec/a;->F(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;Lnet/time4j/engine/r;)Ljava/lang/Integer;

    .line 256
    move-result-object v0

    .line 257
    invoke-virtual {v2}, Lnet/time4j/format/expert/w;->i()Z

    .line 260
    move-result v3

    .line 261
    if-eqz v3, :cond_b

    .line 263
    invoke-virtual {v2}, Lnet/time4j/format/expert/w;->c()I

    .line 266
    move-result v0

    .line 267
    new-instance v3, Ljava/lang/StringBuilder;

    .line 269
    const-string v4, "Unparseable element: "

    .line 271
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 274
    iget-object v4, v1, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 276
    invoke-interface {v4}, Lnet/time4j/engine/q;->name()Ljava/lang/String;

    .line 279
    move-result-object v4

    .line 280
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 283
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 286
    move-result-object v3

    .line 287
    invoke-virtual {v2, v0, v3}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 290
    return-void

    .line 291
    :cond_b
    if-nez v0, :cond_c

    .line 293
    const-string v0, "No interpretable value."

    .line 295
    invoke-virtual {v2, v6, v0}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 298
    return-void

    .line 299
    :cond_c
    iget-object v2, v1, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 301
    invoke-virtual {v4, v2, v0}, Lnet/time4j/format/expert/x;->N(Lnet/time4j/engine/q;Ljava/lang/Object;)V

    .line 304
    return-void

    .line 305
    :cond_d
    if-eqz p5, :cond_e

    .line 307
    iget-object v13, v1, Lnet/time4j/format/expert/u;->k:Lnet/time4j/format/j;

    .line 309
    invoke-virtual {v13}, Lnet/time4j/format/j;->l()Z

    .line 312
    move-result v14

    .line 313
    iget v15, v1, Lnet/time4j/format/expert/u;->m:I

    .line 315
    move/from16 v23, v11

    .line 317
    iget-char v11, v1, Lnet/time4j/format/expert/u;->j:C

    .line 319
    move/from16 v22, v15

    .line 321
    move v15, v14

    .line 322
    move-object v14, v13

    .line 323
    const/4 v13, 0x0

    .line 324
    goto :goto_4

    .line 325
    :cond_e
    move/from16 v23, v11

    .line 327
    sget-object v11, Lnet/time4j/format/a;->l:Lnet/time4j/engine/c;

    .line 329
    sget-object v13, Lnet/time4j/format/j;->ARABIC:Lnet/time4j/format/j;

    .line 331
    invoke-interface {v3, v11, v13}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 334
    move-result-object v11

    .line 335
    move-object v13, v11

    .line 336
    check-cast v13, Lnet/time4j/format/j;

    .line 338
    invoke-virtual {v13}, Lnet/time4j/format/j;->l()Z

    .line 341
    move-result v14

    .line 342
    invoke-direct {v1, v13}, Lnet/time4j/format/expert/u;->h(Lnet/time4j/format/j;)I

    .line 345
    move-result v15

    .line 346
    sget-object v11, Lnet/time4j/format/a;->m:Lnet/time4j/engine/c;

    .line 348
    invoke-interface {v3, v11}, Lnet/time4j/engine/d;->c(Lnet/time4j/engine/c;)Z

    .line 351
    move-result v24

    .line 352
    if-eqz v24, :cond_f

    .line 354
    invoke-interface {v3, v11}, Lnet/time4j/engine/d;->a(Lnet/time4j/engine/c;)Ljava/lang/Object;

    .line 357
    move-result-object v11

    .line 358
    check-cast v11, Ljava/lang/Character;

    .line 360
    invoke-virtual {v11}, Ljava/lang/Character;->charValue()C

    .line 363
    move-result v11

    .line 364
    move-object/from16 v24, v13

    .line 366
    const/4 v13, 0x0

    .line 367
    goto :goto_3

    .line 368
    :cond_f
    if-eqz v14, :cond_10

    .line 370
    invoke-virtual {v13}, Lnet/time4j/format/j;->j()Ljava/lang/String;

    .line 373
    move-result-object v11

    .line 374
    move-object/from16 v24, v13

    .line 376
    const/4 v13, 0x0

    .line 377
    invoke-virtual {v11, v13}, Ljava/lang/String;->charAt(I)C

    .line 380
    move-result v11

    .line 381
    goto :goto_3

    .line 382
    :cond_10
    move-object/from16 v24, v13

    .line 384
    const/4 v13, 0x0

    .line 385
    move/from16 v11, v22

    .line 387
    :goto_3
    move/from16 v22, v15

    .line 389
    move v15, v14

    .line 390
    move-object/from16 v14, v24

    .line 392
    :goto_4
    if-eqz p5, :cond_11

    .line 394
    iget-object v3, v1, Lnet/time4j/format/expert/u;->h:Lnet/time4j/format/g;

    .line 396
    move/from16 v24, v11

    .line 398
    goto :goto_5

    .line 399
    :cond_11
    sget-object v13, Lnet/time4j/format/a;->f:Lnet/time4j/engine/c;

    .line 401
    move/from16 v24, v11

    .line 403
    sget-object v11, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    .line 405
    invoke-interface {v3, v13, v11}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 408
    move-result-object v3

    .line 409
    check-cast v3, Lnet/time4j/format/g;

    .line 411
    :goto_5
    if-eqz v15, :cond_12

    .line 413
    iget-boolean v13, v1, Lnet/time4j/format/expert/u;->b:Z

    .line 415
    if-nez v13, :cond_13

    .line 417
    invoke-virtual {v3}, Lnet/time4j/format/g;->a()Z

    .line 420
    move-result v13

    .line 421
    if-nez v13, :cond_12

    .line 423
    goto :goto_6

    .line 424
    :cond_12
    const/16 p3, 0x1

    .line 426
    goto :goto_7

    .line 427
    :cond_13
    :goto_6
    iget v13, v1, Lnet/time4j/format/expert/u;->c:I

    .line 429
    const/16 p3, 0x1

    .line 431
    iget v11, v1, Lnet/time4j/format/expert/u;->d:I

    .line 433
    move/from16 p5, v13

    .line 435
    goto :goto_8

    .line 436
    :goto_7
    move/from16 p5, p3

    .line 438
    move/from16 v11, v22

    .line 440
    :goto_8
    invoke-interface {v0, v6}, Ljava/lang/CharSequence;->charAt(I)C

    .line 443
    move-result v13

    .line 444
    move/from16 v22, v15

    .line 446
    const/16 v15, 0x2d

    .line 448
    if-eq v13, v15, :cond_16

    .line 450
    const/16 v15, 0x2b

    .line 452
    if-ne v13, v15, :cond_14

    .line 454
    goto :goto_a

    .line 455
    :cond_14
    iget-object v7, v1, Lnet/time4j/format/expert/u;->e:Lnet/time4j/format/expert/b0;

    .line 457
    sget-object v15, Lnet/time4j/format/expert/b0;->SHOW_ALWAYS:Lnet/time4j/format/expert/b0;

    .line 459
    if-ne v7, v15, :cond_15

    .line 461
    invoke-virtual {v3}, Lnet/time4j/format/g;->c()Z

    .line 464
    move-result v7

    .line 465
    if-eqz v7, :cond_15

    .line 467
    const-string v0, "Missing sign of number."

    .line 469
    invoke-virtual {v2, v6, v0}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 472
    return-void

    .line 473
    :cond_15
    const/4 v4, 0x0

    .line 474
    :goto_9
    move v7, v6

    .line 475
    goto :goto_c

    .line 476
    :cond_16
    :goto_a
    iget-object v15, v1, Lnet/time4j/format/expert/u;->e:Lnet/time4j/format/expert/b0;

    .line 478
    sget-object v4, Lnet/time4j/format/expert/b0;->SHOW_NEVER:Lnet/time4j/format/expert/b0;

    .line 480
    if-ne v15, v4, :cond_18

    .line 482
    iget-boolean v4, v1, Lnet/time4j/format/expert/u;->b:Z

    .line 484
    if-nez v4, :cond_17

    .line 486
    invoke-virtual {v3}, Lnet/time4j/format/g;->c()Z

    .line 489
    move-result v4

    .line 490
    if-eqz v4, :cond_18

    .line 492
    :cond_17
    invoke-virtual {v2, v6, v7}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 495
    return-void

    .line 496
    :cond_18
    iget-object v4, v1, Lnet/time4j/format/expert/u;->e:Lnet/time4j/format/expert/b0;

    .line 498
    sget-object v7, Lnet/time4j/format/expert/b0;->SHOW_WHEN_NEGATIVE:Lnet/time4j/format/expert/b0;

    .line 500
    if-ne v4, v7, :cond_19

    .line 502
    const/16 v15, 0x2b

    .line 504
    if-ne v13, v15, :cond_19

    .line 506
    invoke-virtual {v3}, Lnet/time4j/format/g;->c()Z

    .line 509
    move-result v4

    .line 510
    if-eqz v4, :cond_19

    .line 512
    const-string v0, "Positive sign not allowed due to sign policy."

    .line 514
    invoke-virtual {v2, v6, v0}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 517
    return-void

    .line 518
    :cond_19
    const/16 v15, 0x2d

    .line 520
    if-ne v13, v15, :cond_1a

    .line 522
    move/from16 v4, p3

    .line 524
    goto :goto_b

    .line 525
    :cond_1a
    const/4 v4, 0x0

    .line 526
    :goto_b
    add-int/lit8 v6, v6, 0x1

    .line 528
    goto :goto_9

    .line 529
    :goto_c
    if-lt v6, v5, :cond_1b

    .line 531
    new-instance v0, Ljava/lang/StringBuilder;

    .line 533
    invoke-direct {v0, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 536
    iget-object v3, v1, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 538
    invoke-interface {v3}, Lnet/time4j/engine/q;->name()Ljava/lang/String;

    .line 541
    move-result-object v3

    .line 542
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 545
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 548
    move-result-object v0

    .line 549
    invoke-virtual {v2, v7, v0}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 552
    return-void

    .line 553
    :cond_1b
    iget-boolean v12, v1, Lnet/time4j/format/expert/u;->b:Z

    .line 555
    if-nez v12, :cond_1f

    .line 557
    iget v12, v1, Lnet/time4j/format/expert/u;->i:I

    .line 559
    if-lez v12, :cond_1f

    .line 561
    if-gtz v23, :cond_1f

    .line 563
    if-eqz v22, :cond_1d

    .line 565
    move v12, v6

    .line 566
    const/4 v15, 0x0

    .line 567
    :goto_d
    if-ge v12, v5, :cond_1c

    .line 569
    invoke-interface {v0, v12}, Ljava/lang/CharSequence;->charAt(I)C

    .line 572
    move-result v23

    .line 573
    move/from16 v25, v4

    .line 575
    sub-int v4, v23, v24

    .line 577
    move/from16 v23, v6

    .line 579
    if-ltz v4, :cond_1e

    .line 581
    const/16 v6, 0x9

    .line 583
    if-gt v4, v6, :cond_1e

    .line 585
    add-int/lit8 v15, v15, 0x1

    .line 587
    add-int/lit8 v12, v12, 0x1

    .line 589
    move/from16 v6, v23

    .line 591
    move/from16 v4, v25

    .line 593
    goto :goto_d

    .line 594
    :cond_1c
    move/from16 v25, v4

    .line 596
    move/from16 v23, v6

    .line 598
    goto :goto_f

    .line 599
    :cond_1d
    move/from16 v25, v4

    .line 601
    move/from16 v23, v6

    .line 603
    move/from16 v4, v23

    .line 605
    const/4 v15, 0x0

    .line 606
    :goto_e
    if-ge v4, v5, :cond_1e

    .line 608
    invoke-interface {v0, v4}, Ljava/lang/CharSequence;->charAt(I)C

    .line 611
    move-result v6

    .line 612
    invoke-virtual {v14, v6}, Lnet/time4j/format/j;->h(C)Z

    .line 615
    move-result v6

    .line 616
    if-eqz v6, :cond_1e

    .line 618
    add-int/lit8 v15, v15, 0x1

    .line 620
    add-int/lit8 v4, v4, 0x1

    .line 622
    goto :goto_e

    .line 623
    :cond_1e
    :goto_f
    iget v4, v1, Lnet/time4j/format/expert/u;->i:I

    .line 625
    sub-int/2addr v15, v4

    .line 626
    invoke-static {v11, v15}, Ljava/lang/Math;->min(II)I

    .line 629
    move-result v11

    .line 630
    goto :goto_10

    .line 631
    :cond_1f
    move/from16 v25, v4

    .line 633
    move/from16 v23, v6

    .line 635
    :goto_10
    add-int v6, v23, p5

    .line 637
    add-int v4, v23, v11

    .line 639
    invoke-static {v5, v4}, Ljava/lang/Math;->min(II)I

    .line 642
    move-result v4

    .line 643
    if-eqz v22, :cond_20

    .line 645
    move-wide/from16 v11, v18

    .line 647
    move/from16 v5, v23

    .line 649
    :goto_11
    if-ge v5, v4, :cond_23

    .line 651
    invoke-interface {v0, v5}, Ljava/lang/CharSequence;->charAt(I)C

    .line 654
    move-result v14

    .line 655
    sub-int v14, v14, v24

    .line 657
    if-ltz v14, :cond_23

    .line 659
    const/16 v15, 0x9

    .line 661
    if-gt v14, v15, :cond_23

    .line 663
    mul-long v11, v11, v20

    .line 665
    move-wide/from16 v26, v11

    .line 667
    int-to-long v11, v14

    .line 668
    add-long v11, v26, v11

    .line 670
    add-int/lit8 v5, v5, 0x1

    .line 672
    goto :goto_11

    .line 673
    :cond_20
    move/from16 v5, v23

    .line 675
    const/4 v11, 0x0

    .line 676
    :goto_12
    if-ge v5, v4, :cond_21

    .line 678
    invoke-interface {v0, v5}, Ljava/lang/CharSequence;->charAt(I)C

    .line 681
    move-result v12

    .line 682
    invoke-virtual {v14, v12}, Lnet/time4j/format/j;->h(C)Z

    .line 685
    move-result v12

    .line 686
    if-eqz v12, :cond_21

    .line 688
    add-int/lit8 v11, v11, 0x1

    .line 690
    add-int/lit8 v5, v5, 0x1

    .line 692
    goto :goto_12

    .line 693
    :cond_21
    if-lez v11, :cond_22

    .line 695
    sub-int v4, v5, v11

    .line 697
    :try_start_0
    invoke-interface {v0, v4, v5}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 700
    move-result-object v0

    .line 701
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 704
    move-result-object v0

    .line 705
    invoke-virtual {v14, v0, v3}, Lnet/time4j/format/j;->o(Ljava/lang/String;Lnet/time4j/format/g;)I

    .line 708
    move-result v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 709
    int-to-long v11, v0

    .line 710
    goto :goto_13

    .line 711
    :catch_0
    move-exception v0

    .line 712
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 715
    move-result-object v0

    .line 716
    invoke-virtual {v2, v7, v0}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 719
    return-void

    .line 720
    :cond_22
    move-wide/from16 v11, v18

    .line 722
    :cond_23
    :goto_13
    iget-object v0, v1, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 724
    invoke-interface {v0}, Lnet/time4j/engine/q;->getType()Ljava/lang/Class;

    .line 727
    move-result-object v0

    .line 728
    cmp-long v4, v11, v16

    .line 730
    const-class v14, Ljava/lang/Integer;

    .line 732
    if-lez v4, :cond_24

    .line 734
    if-ne v0, v14, :cond_24

    .line 736
    new-instance v0, Ljava/lang/StringBuilder;

    .line 738
    invoke-direct {v0, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 741
    invoke-virtual {v0, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 744
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 747
    move-result-object v0

    .line 748
    invoke-virtual {v2, v7, v0}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 751
    return-void

    .line 752
    :cond_24
    if-ge v5, v6, :cond_27

    .line 754
    if-ne v5, v7, :cond_25

    .line 756
    invoke-virtual {v2, v7, v9}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 759
    return-void

    .line 760
    :cond_25
    iget-boolean v4, v1, Lnet/time4j/format/expert/u;->b:Z

    .line 762
    if-nez v4, :cond_26

    .line 764
    invoke-virtual {v3}, Lnet/time4j/format/g;->a()Z

    .line 767
    move-result v4

    .line 768
    if-nez v4, :cond_27

    .line 770
    :cond_26
    new-instance v0, Ljava/lang/StringBuilder;

    .line 772
    invoke-direct {v0, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 775
    iget-object v3, v1, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 777
    invoke-interface {v3}, Lnet/time4j/engine/q;->name()Ljava/lang/String;

    .line 780
    move-result-object v3

    .line 781
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 784
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 787
    move-result-object v0

    .line 788
    invoke-virtual {v2, v7, v0}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 791
    return-void

    .line 792
    :cond_27
    if-eqz v25, :cond_29

    .line 794
    cmp-long v4, v11, v18

    .line 796
    if-nez v4, :cond_28

    .line 798
    invoke-virtual {v3}, Lnet/time4j/format/g;->c()Z

    .line 801
    move-result v3

    .line 802
    if-eqz v3, :cond_28

    .line 804
    add-int/lit8 v7, v7, -0x1

    .line 806
    const-string v0, "Negative zero is not allowed."

    .line 808
    invoke-virtual {v2, v7, v0}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 811
    return-void

    .line 812
    :cond_28
    neg-long v11, v11

    .line 813
    goto :goto_14

    .line 814
    :cond_29
    iget-object v4, v1, Lnet/time4j/format/expert/u;->e:Lnet/time4j/format/expert/b0;

    .line 816
    sget-object v8, Lnet/time4j/format/expert/b0;->SHOW_WHEN_BIG_NUMBER:Lnet/time4j/format/expert/b0;

    .line 818
    if-ne v4, v8, :cond_2b

    .line 820
    invoke-virtual {v3}, Lnet/time4j/format/g;->c()Z

    .line 823
    move-result v3

    .line 824
    if-eqz v3, :cond_2b

    .line 826
    if-eqz v22, :cond_2b

    .line 828
    const/16 v15, 0x2b

    .line 830
    if-ne v13, v15, :cond_2a

    .line 832
    if-gt v5, v6, :cond_2a

    .line 834
    add-int/lit8 v3, v7, -0x1

    .line 836
    const-string v4, "Positive sign only allowed for big number."

    .line 838
    invoke-virtual {v2, v3, v4}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 841
    goto :goto_14

    .line 842
    :cond_2a
    if-eq v13, v15, :cond_2b

    .line 844
    if-le v5, v6, :cond_2b

    .line 846
    const-string v3, "Positive sign must be present for big number."

    .line 848
    invoke-virtual {v2, v7, v3}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 851
    :cond_2b
    :goto_14
    if-ne v0, v14, :cond_2c

    .line 853
    iget-object v0, v1, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 855
    long-to-int v3, v11

    .line 856
    move-object/from16 v4, p4

    .line 858
    invoke-virtual {v4, v0, v3}, Lnet/time4j/format/expert/x;->M(Lnet/time4j/engine/q;I)V

    .line 861
    goto :goto_16

    .line 862
    :cond_2c
    move-object/from16 v4, p4

    .line 864
    const-class v3, Ljava/lang/Long;

    .line 866
    if-ne v0, v3, :cond_2d

    .line 868
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 871
    move-result-object v0

    .line 872
    iget-object v3, v1, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 874
    invoke-virtual {v4, v3, v0}, Lnet/time4j/format/expert/x;->N(Lnet/time4j/engine/q;Ljava/lang/Object;)V

    .line 877
    goto :goto_16

    .line 878
    :cond_2d
    iget-object v3, v1, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 880
    sget-object v6, Lnet/time4j/l0;->t:Lnet/time4j/f0;

    .line 882
    if-ne v3, v6, :cond_2e

    .line 884
    sget-object v0, Lnet/time4j/l0;->u:Lnet/time4j/q0;

    .line 886
    long-to-int v3, v11

    .line 887
    invoke-virtual {v4, v0, v3}, Lnet/time4j/format/expert/x;->M(Lnet/time4j/engine/q;I)V

    .line 890
    goto :goto_16

    .line 891
    :cond_2e
    const-class v3, Ljava/lang/Enum;

    .line 893
    invoke-virtual {v3, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 896
    move-result v0

    .line 897
    if-eqz v0, :cond_33

    .line 899
    iget-object v0, v1, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 901
    instance-of v3, v0, Lnet/time4j/format/l;

    .line 903
    if-eqz v3, :cond_2f

    .line 905
    check-cast v0, Lnet/time4j/format/l;

    .line 907
    long-to-int v3, v11

    .line 908
    invoke-interface {v0, v4, v3}, Lnet/time4j/format/l;->L0(Lnet/time4j/engine/r;I)Z

    .line 911
    move-result v15

    .line 912
    goto :goto_15

    .line 913
    :cond_2f
    const/4 v15, 0x0

    .line 914
    :goto_15
    if-nez v15, :cond_32

    .line 916
    const/16 v15, 0x2d

    .line 918
    if-eq v13, v15, :cond_30

    .line 920
    const/16 v15, 0x2b

    .line 922
    if-ne v13, v15, :cond_31

    .line 924
    :cond_30
    add-int/lit8 v7, v7, -0x1

    .line 926
    :cond_31
    new-instance v0, Ljava/lang/StringBuilder;

    .line 928
    const-string v3, "["

    .line 930
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 933
    iget-object v3, v1, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 935
    invoke-interface {v3}, Lnet/time4j/engine/q;->name()Ljava/lang/String;

    .line 938
    move-result-object v3

    .line 939
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 942
    const-string v3, "] No enum found for value: "

    .line 944
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 947
    invoke-virtual {v0, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 950
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 953
    move-result-object v0

    .line 954
    invoke-virtual {v2, v7, v0}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 957
    return-void

    .line 958
    :cond_32
    :goto_16
    invoke-virtual {v2, v5}, Lnet/time4j/format/expert/w;->m(I)V

    .line 961
    return-void

    .line 962
    :cond_33
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 964
    new-instance v2, Ljava/lang/StringBuilder;

    .line 966
    const-string v3, "Not parseable: "

    .line 968
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 971
    iget-object v3, v1, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 973
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 976
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 979
    move-result-object v2

    .line 980
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 983
    throw v0
.end method

.method public e()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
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
    instance-of v1, p1, Lnet/time4j/format/expert/u;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 10
    check-cast p1, Lnet/time4j/format/expert/u;

    .line 12
    iget-object v1, p0, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 14
    iget-object v3, p1, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 16
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 22
    iget-boolean v1, p0, Lnet/time4j/format/expert/u;->b:Z

    .line 24
    iget-boolean v3, p1, Lnet/time4j/format/expert/u;->b:Z

    .line 26
    if-ne v1, v3, :cond_1

    .line 28
    iget v1, p0, Lnet/time4j/format/expert/u;->c:I

    .line 30
    iget v3, p1, Lnet/time4j/format/expert/u;->c:I

    .line 32
    if-ne v1, v3, :cond_1

    .line 34
    iget v1, p0, Lnet/time4j/format/expert/u;->d:I

    .line 36
    iget v3, p1, Lnet/time4j/format/expert/u;->d:I

    .line 38
    if-ne v1, v3, :cond_1

    .line 40
    iget-object v1, p0, Lnet/time4j/format/expert/u;->e:Lnet/time4j/format/expert/b0;

    .line 42
    iget-object v3, p1, Lnet/time4j/format/expert/u;->e:Lnet/time4j/format/expert/b0;

    .line 44
    if-ne v1, v3, :cond_1

    .line 46
    iget-boolean v1, p0, Lnet/time4j/format/expert/u;->f:Z

    .line 48
    iget-boolean p1, p1, Lnet/time4j/format/expert/u;->f:Z

    .line 50
    if-ne v1, p1, :cond_1

    .line 52
    return v0

    .line 53
    :cond_1
    return v2
.end method

.method public f(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;Ljava/util/Set;Z)I
    .locals 21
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
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v2, p1

    .line 5
    move-object/from16 v9, p2

    .line 7
    move-object/from16 v4, p3

    .line 9
    move-object/from16 v10, p4

    .line 11
    instance-of v1, v9, Ljava/lang/CharSequence;

    .line 13
    if-eqz v1, :cond_0

    .line 15
    move-object v1, v9

    .line 16
    check-cast v1, Ljava/lang/CharSequence;

    .line 18
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 21
    move-result v1

    .line 22
    move v12, v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v12, -0x1

    .line 25
    :goto_0
    const/16 v1, 0x30

    .line 27
    const/4 v3, 0x0

    .line 28
    if-eqz p5, :cond_1

    .line 30
    iget-object v5, v0, Lnet/time4j/format/expert/u;->k:Lnet/time4j/format/j;

    .line 32
    iget-char v6, v0, Lnet/time4j/format/expert/u;->j:C

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    sget-object v5, Lnet/time4j/format/a;->l:Lnet/time4j/engine/c;

    .line 37
    sget-object v6, Lnet/time4j/format/j;->ARABIC:Lnet/time4j/format/j;

    .line 39
    invoke-interface {v4, v5, v6}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    move-result-object v5

    .line 43
    check-cast v5, Lnet/time4j/format/j;

    .line 45
    sget-object v6, Lnet/time4j/format/a;->m:Lnet/time4j/engine/c;

    .line 47
    invoke-interface {v4, v6}, Lnet/time4j/engine/d;->c(Lnet/time4j/engine/c;)Z

    .line 50
    move-result v7

    .line 51
    if-eqz v7, :cond_2

    .line 53
    invoke-interface {v4, v6}, Lnet/time4j/engine/d;->a(Lnet/time4j/engine/c;)Ljava/lang/Object;

    .line 56
    move-result-object v6

    .line 57
    check-cast v6, Ljava/lang/Character;

    .line 59
    invoke-virtual {v6}, Ljava/lang/Character;->charValue()C

    .line 62
    move-result v6

    .line 63
    goto :goto_1

    .line 64
    :cond_2
    invoke-virtual {v5}, Lnet/time4j/format/j;->l()Z

    .line 67
    move-result v6

    .line 68
    if-eqz v6, :cond_3

    .line 70
    invoke-virtual {v5}, Lnet/time4j/format/j;->j()Ljava/lang/String;

    .line 73
    move-result-object v6

    .line 74
    invoke-virtual {v6, v3}, Ljava/lang/String;->charAt(I)C

    .line 77
    move-result v6

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    move v6, v1

    .line 80
    :goto_1
    const-string v14, "."

    .line 82
    const-string v15, " exceeds the maximum width of "

    .line 84
    const/16 v16, -0x1

    .line 86
    const-string v11, " cannot be printed as the formatted value "

    .line 88
    const-string v3, "Element "

    .line 90
    const-string v13, "Negative value not allowed according to sign policy."

    .line 92
    const/high16 v8, -0x80000000

    .line 94
    if-eqz p5, :cond_c

    .line 96
    iget-boolean v7, v0, Lnet/time4j/format/expert/u;->n:Z

    .line 98
    if-eqz v7, :cond_c

    .line 100
    iget-object v4, v0, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 102
    invoke-interface {v2, v4}, Lnet/time4j/engine/p;->s(Lnet/time4j/engine/q;)I

    .line 105
    move-result v2

    .line 106
    if-gez v2, :cond_5

    .line 108
    if-ne v2, v8, :cond_4

    .line 110
    goto/16 :goto_5

    .line 112
    :cond_4
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 114
    invoke-direct {v1, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 117
    throw v1

    .line 118
    :cond_5
    invoke-static {v2}, Lnet/time4j/format/expert/u;->i(I)I

    .line 121
    move-result v4

    .line 122
    iget v5, v0, Lnet/time4j/format/expert/u;->d:I

    .line 124
    if-gt v4, v5, :cond_b

    .line 126
    iget v3, v0, Lnet/time4j/format/expert/u;->c:I

    .line 128
    sub-int/2addr v3, v4

    .line 129
    const/4 v5, 0x0

    .line 130
    const/16 v17, 0x0

    .line 132
    :goto_2
    if-ge v5, v3, :cond_6

    .line 134
    invoke-interface {v9, v1}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 137
    add-int/lit8 v17, v17, 0x1

    .line 139
    add-int/lit8 v5, v5, 0x1

    .line 141
    goto :goto_2

    .line 142
    :cond_6
    const/4 v5, 0x2

    .line 143
    if-ne v4, v5, :cond_7

    .line 145
    invoke-static {v2, v9, v1}, Lnet/time4j/format/expert/u;->g(ILjava/lang/Appendable;C)V

    .line 148
    goto :goto_3

    .line 149
    :cond_7
    const/4 v3, 0x1

    .line 150
    if-ne v4, v3, :cond_8

    .line 152
    add-int/2addr v2, v1

    .line 153
    int-to-char v1, v2

    .line 154
    invoke-interface {v9, v1}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 157
    goto :goto_3

    .line 158
    :cond_8
    const/16 v3, 0x7d0

    .line 160
    if-lt v2, v3, :cond_9

    .line 162
    const/16 v5, 0x834

    .line 164
    if-ge v2, v5, :cond_9

    .line 166
    const/16 v5, 0x32

    .line 168
    invoke-interface {v9, v5}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 171
    invoke-interface {v9, v1}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 174
    sub-int/2addr v2, v3

    .line 175
    invoke-static {v2, v9, v1}, Lnet/time4j/format/expert/u;->g(ILjava/lang/Appendable;C)V

    .line 178
    goto :goto_3

    .line 179
    :cond_9
    const/16 v5, 0x76c

    .line 181
    if-lt v2, v5, :cond_a

    .line 183
    if-ge v2, v3, :cond_a

    .line 185
    const/16 v3, 0x31

    .line 187
    invoke-interface {v9, v3}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 190
    const/16 v3, 0x39

    .line 192
    invoke-interface {v9, v3}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 195
    sub-int/2addr v2, v5

    .line 196
    invoke-static {v2, v9, v1}, Lnet/time4j/format/expert/u;->g(ILjava/lang/Appendable;C)V

    .line 199
    goto :goto_3

    .line 200
    :cond_a
    invoke-static {v2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 203
    move-result-object v1

    .line 204
    invoke-interface {v9, v1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 207
    :goto_3
    add-int v17, v17, v4

    .line 209
    :goto_4
    move/from16 v1, v16

    .line 211
    goto/16 :goto_16

    .line 213
    :cond_b
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 215
    new-instance v4, Ljava/lang/StringBuilder;

    .line 217
    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 220
    iget-object v3, v0, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 222
    invoke-interface {v3}, Lnet/time4j/engine/q;->name()Ljava/lang/String;

    .line 225
    move-result-object v3

    .line 226
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 235
    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 238
    iget v2, v0, Lnet/time4j/format/expert/u;->d:I

    .line 240
    invoke-static {v4, v2, v14}, Landroid/support/v4/media/b;->a(Ljava/lang/StringBuilder;ILjava/lang/String;)Ljava/lang/String;

    .line 243
    move-result-object v2

    .line 244
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 247
    throw v1

    .line 248
    :cond_c
    iget-boolean v7, v0, Lnet/time4j/format/expert/u;->g:Z

    .line 250
    if-eqz v7, :cond_d

    .line 252
    iget-object v7, v0, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 254
    instance-of v1, v7, Lec/a;

    .line 256
    if-eqz v1, :cond_d

    .line 258
    const-class v1, Lec/a;

    .line 260
    invoke-virtual {v1, v7}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 263
    move-result-object v1

    .line 264
    check-cast v1, Lec/a;

    .line 266
    new-instance v3, Ljava/lang/StringBuilder;

    .line 268
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 271
    iget v7, v0, Lnet/time4j/format/expert/u;->c:I

    .line 273
    iget v8, v0, Lnet/time4j/format/expert/u;->d:I

    .line 275
    invoke-interface/range {v1 .. v8}, Lec/a;->D0(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;Lnet/time4j/format/j;CII)V

    .line 278
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 281
    move-result-object v1

    .line 282
    invoke-interface {v9, v1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 285
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->length()I

    .line 288
    move-result v17

    .line 289
    goto :goto_4

    .line 290
    :cond_d
    invoke-virtual {v5}, Lnet/time4j/format/j;->j()Ljava/lang/String;

    .line 293
    move-result-object v1

    .line 294
    const/4 v7, 0x0

    .line 295
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    .line 298
    move-result v1

    .line 299
    iget-object v7, v0, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 301
    invoke-interface {v7}, Lnet/time4j/engine/q;->getType()Ljava/lang/Class;

    .line 304
    move-result-object v7

    .line 305
    invoke-virtual {v5}, Lnet/time4j/format/j;->l()Z

    .line 308
    move-result v18

    .line 309
    const-class v8, Ljava/lang/Integer;

    .line 311
    const/16 v19, 0x0

    .line 313
    if-ne v7, v8, :cond_10

    .line 315
    iget-object v4, v0, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 317
    invoke-interface {v2, v4}, Lnet/time4j/engine/p;->s(Lnet/time4j/engine/q;)I

    .line 320
    move-result v2

    .line 321
    const/high16 v4, -0x80000000

    .line 323
    if-ne v2, v4, :cond_e

    .line 325
    :goto_5
    return v16

    .line 326
    :cond_e
    if-gez v2, :cond_f

    .line 328
    const/4 v4, 0x1

    .line 329
    goto :goto_6

    .line 330
    :cond_f
    const/4 v4, 0x0

    .line 331
    :goto_6
    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    .line 334
    move-result v8

    .line 335
    invoke-static {v8}, Lnet/time4j/format/expert/u;->i(I)I

    .line 338
    move-result v2

    .line 339
    goto/16 :goto_c

    .line 341
    :cond_10
    const-class v8, Ljava/lang/Long;

    .line 343
    if-ne v7, v8, :cond_13

    .line 345
    iget-object v1, v0, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 347
    invoke-interface {v2, v1}, Lnet/time4j/engine/p;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 350
    move-result-object v1

    .line 351
    invoke-virtual {v8, v1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 354
    move-result-object v1

    .line 355
    check-cast v1, Ljava/lang/Long;

    .line 357
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 360
    move-result-wide v1

    .line 361
    const-wide/16 v7, 0x0

    .line 363
    cmp-long v4, v1, v7

    .line 365
    if-gez v4, :cond_11

    .line 367
    const/4 v4, 0x1

    .line 368
    goto :goto_7

    .line 369
    :cond_11
    const/4 v4, 0x0

    .line 370
    :goto_7
    const-wide/high16 v7, -0x8000000000000000L

    .line 372
    cmp-long v7, v1, v7

    .line 374
    if-nez v7, :cond_12

    .line 376
    const-string v1, "9223372036854775808"

    .line 378
    :goto_8
    move-object/from16 v19, v1

    .line 380
    goto :goto_9

    .line 381
    :cond_12
    invoke-static {v1, v2}, Ljava/lang/Math;->abs(J)J

    .line 384
    move-result-wide v1

    .line 385
    invoke-static {v1, v2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 388
    move-result-object v1

    .line 389
    goto :goto_8

    .line 390
    :goto_9
    invoke-virtual/range {v19 .. v19}, Ljava/lang/String;->length()I

    .line 393
    move-result v2

    .line 394
    const/16 v1, 0x30

    .line 396
    const/high16 v8, -0x80000000

    .line 398
    goto :goto_c

    .line 399
    :cond_13
    const-class v8, Ljava/lang/Enum;

    .line 401
    invoke-virtual {v8, v7}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 404
    move-result v7

    .line 405
    if-eqz v7, :cond_2b

    .line 407
    iget-object v7, v0, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 409
    instance-of v8, v7, Lnet/time4j/format/l;

    .line 411
    if-eqz v8, :cond_15

    .line 413
    invoke-interface {v2, v7}, Lnet/time4j/engine/p;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 416
    move-result-object v7

    .line 417
    iget-object v8, v0, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 419
    check-cast v8, Lnet/time4j/format/l;

    .line 421
    invoke-interface {v8, v7, v2, v4}, Lnet/time4j/format/l;->E(Ljava/lang/Object;Lnet/time4j/engine/p;Lnet/time4j/engine/d;)I

    .line 424
    move-result v4

    .line 425
    if-gez v4, :cond_14

    .line 427
    const/4 v2, 0x1

    .line 428
    goto :goto_a

    .line 429
    :cond_14
    const/4 v2, 0x0

    .line 430
    :goto_a
    const/high16 v7, -0x80000000

    .line 432
    goto :goto_b

    .line 433
    :cond_15
    const/4 v2, 0x0

    .line 434
    const/high16 v4, -0x80000000

    .line 436
    goto :goto_a

    .line 437
    :goto_b
    if-eq v4, v7, :cond_2a

    .line 439
    invoke-static {v4}, Ljava/lang/Math;->abs(I)I

    .line 442
    move-result v8

    .line 443
    invoke-static {v8}, Lnet/time4j/format/expert/u;->i(I)I

    .line 446
    move-result v4

    .line 447
    move/from16 v20, v4

    .line 449
    move v4, v2

    .line 450
    move/from16 v2, v20

    .line 452
    :goto_c
    if-eqz v18, :cond_1b

    .line 454
    if-eq v6, v1, :cond_18

    .line 456
    sub-int v1, v6, v1

    .line 458
    if-nez v19, :cond_16

    .line 460
    invoke-virtual {v5, v8}, Lnet/time4j/format/j;->q(I)Ljava/lang/String;

    .line 463
    move-result-object v19

    .line 464
    :cond_16
    invoke-virtual/range {v19 .. v19}, Ljava/lang/String;->toCharArray()[C

    .line 467
    move-result-object v7

    .line 468
    move/from16 p1, v1

    .line 470
    move/from16 p3, v4

    .line 472
    const/4 v1, 0x0

    .line 473
    :goto_d
    array-length v4, v7

    .line 474
    if-ge v1, v4, :cond_17

    .line 476
    aget-char v4, v7, v1

    .line 478
    add-int v4, v4, p1

    .line 480
    int-to-char v4, v4

    .line 481
    aput-char v4, v7, v1

    .line 483
    add-int/lit8 v1, v1, 0x1

    .line 485
    goto :goto_d

    .line 486
    :cond_17
    new-instance v1, Ljava/lang/String;

    .line 488
    invoke-direct {v1, v7}, Ljava/lang/String;-><init>([C)V

    .line 491
    move-object/from16 v19, v1

    .line 493
    goto :goto_e

    .line 494
    :cond_18
    move/from16 p3, v4

    .line 496
    :goto_e
    iget v1, v0, Lnet/time4j/format/expert/u;->d:I

    .line 498
    if-le v2, v1, :cond_1a

    .line 500
    if-nez v19, :cond_19

    .line 502
    invoke-virtual {v5, v8}, Lnet/time4j/format/j;->q(I)Ljava/lang/String;

    .line 505
    move-result-object v19

    .line 506
    :cond_19
    move-object/from16 v1, v19

    .line 508
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 510
    new-instance v4, Ljava/lang/StringBuilder;

    .line 512
    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 515
    iget-object v3, v0, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 517
    invoke-interface {v3}, Lnet/time4j/engine/q;->name()Ljava/lang/String;

    .line 520
    move-result-object v3

    .line 521
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 524
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 527
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 530
    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 533
    iget v1, v0, Lnet/time4j/format/expert/u;->d:I

    .line 535
    invoke-static {v4, v1, v14}, Landroid/support/v4/media/b;->a(Ljava/lang/StringBuilder;ILjava/lang/String;)Ljava/lang/String;

    .line 538
    move-result-object v1

    .line 539
    invoke-direct {v2, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 542
    throw v2

    .line 543
    :cond_1a
    :goto_f
    move-object/from16 v1, v19

    .line 545
    goto :goto_10

    .line 546
    :cond_1b
    move/from16 p3, v4

    .line 548
    goto :goto_f

    .line 549
    :goto_10
    if-eqz p3, :cond_1d

    .line 551
    iget-object v3, v0, Lnet/time4j/format/expert/u;->e:Lnet/time4j/format/expert/b0;

    .line 553
    sget-object v4, Lnet/time4j/format/expert/b0;->SHOW_NEVER:Lnet/time4j/format/expert/b0;

    .line 555
    if-eq v3, v4, :cond_1c

    .line 557
    const/16 v3, 0x2d

    .line 559
    invoke-interface {v9, v3}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 562
    :goto_11
    const/4 v3, 0x1

    .line 563
    goto :goto_13

    .line 564
    :cond_1c
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 566
    invoke-direct {v1, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 569
    throw v1

    .line 570
    :cond_1d
    sget-object v3, Lnet/time4j/format/expert/u$a;->a:[I

    .line 572
    iget-object v4, v0, Lnet/time4j/format/expert/u;->e:Lnet/time4j/format/expert/b0;

    .line 574
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 577
    move-result v4

    .line 578
    aget v3, v3, v4

    .line 580
    const/16 v4, 0x2b

    .line 582
    const/4 v7, 0x1

    .line 583
    if-eq v3, v7, :cond_20

    .line 585
    const/4 v7, 0x2

    .line 586
    if-eq v3, v7, :cond_1e

    .line 588
    goto :goto_12

    .line 589
    :cond_1e
    if-eqz v18, :cond_1f

    .line 591
    iget v3, v0, Lnet/time4j/format/expert/u;->c:I

    .line 593
    if-le v2, v3, :cond_1f

    .line 595
    invoke-interface {v9, v4}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 598
    goto :goto_11

    .line 599
    :cond_1f
    :goto_12
    const/4 v3, 0x0

    .line 600
    goto :goto_13

    .line 601
    :cond_20
    invoke-interface {v9, v4}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 604
    goto :goto_11

    .line 605
    :goto_13
    if-eqz v18, :cond_22

    .line 607
    iget v4, v0, Lnet/time4j/format/expert/u;->c:I

    .line 609
    sub-int/2addr v4, v2

    .line 610
    move v7, v3

    .line 611
    const/4 v3, 0x0

    .line 612
    :goto_14
    if-ge v3, v4, :cond_21

    .line 614
    invoke-interface {v9, v6}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 617
    add-int/lit8 v7, v7, 0x1

    .line 619
    add-int/lit8 v3, v3, 0x1

    .line 621
    goto :goto_14

    .line 622
    :cond_21
    move v3, v7

    .line 623
    :cond_22
    if-nez v1, :cond_28

    .line 625
    if-eqz v18, :cond_27

    .line 627
    const/4 v7, 0x2

    .line 628
    if-ne v2, v7, :cond_23

    .line 630
    invoke-static {v8, v9, v6}, Lnet/time4j/format/expert/u;->g(ILjava/lang/Appendable;C)V

    .line 633
    goto :goto_15

    .line 634
    :cond_23
    const/4 v7, 0x1

    .line 635
    if-ne v2, v7, :cond_24

    .line 637
    add-int/2addr v8, v6

    .line 638
    int-to-char v1, v8

    .line 639
    invoke-interface {v9, v1}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 642
    goto :goto_15

    .line 643
    :cond_24
    const/16 v1, 0x7d0

    .line 645
    if-lt v8, v1, :cond_25

    .line 647
    const/16 v4, 0x834

    .line 649
    if-ge v8, v4, :cond_25

    .line 651
    add-int/lit8 v4, v6, 0x2

    .line 653
    int-to-char v4, v4

    .line 654
    invoke-interface {v9, v4}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 657
    invoke-interface {v9, v6}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 660
    sub-int/2addr v8, v1

    .line 661
    invoke-static {v8, v9, v6}, Lnet/time4j/format/expert/u;->g(ILjava/lang/Appendable;C)V

    .line 664
    goto :goto_15

    .line 665
    :cond_25
    const/16 v4, 0x76c

    .line 667
    if-lt v8, v4, :cond_26

    .line 669
    if-ge v8, v1, :cond_26

    .line 671
    add-int/lit8 v1, v6, 0x1

    .line 673
    int-to-char v1, v1

    .line 674
    invoke-interface {v9, v1}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 677
    add-int/lit8 v1, v6, 0x9

    .line 679
    int-to-char v1, v1

    .line 680
    invoke-interface {v9, v1}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 683
    sub-int/2addr v8, v4

    .line 684
    invoke-static {v8, v9, v6}, Lnet/time4j/format/expert/u;->g(ILjava/lang/Appendable;C)V

    .line 687
    goto :goto_15

    .line 688
    :cond_26
    invoke-virtual {v5, v8}, Lnet/time4j/format/j;->q(I)Ljava/lang/String;

    .line 691
    move-result-object v1

    .line 692
    invoke-interface {v9, v1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 695
    goto :goto_15

    .line 696
    :cond_27
    invoke-virtual {v5, v8, v9}, Lnet/time4j/format/j;->p(ILjava/lang/Appendable;)I

    .line 699
    move-result v2

    .line 700
    goto :goto_15

    .line 701
    :cond_28
    invoke-interface {v9, v1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 704
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 707
    move-result v2

    .line 708
    :goto_15
    add-int v17, v3, v2

    .line 710
    goto/16 :goto_4

    .line 712
    :goto_16
    if-eq v12, v1, :cond_29

    .line 714
    if-lez v17, :cond_29

    .line 716
    if-eqz v10, :cond_29

    .line 718
    new-instance v1, Lnet/time4j/format/expert/h;

    .line 720
    iget-object v2, v0, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 722
    add-int v3, v12, v17

    .line 724
    invoke-direct {v1, v2, v12, v3}, Lnet/time4j/format/expert/h;-><init>(Lnet/time4j/engine/q;II)V

    .line 727
    invoke-interface {v10, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 730
    :cond_29
    return v17

    .line 731
    :cond_2a
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 733
    new-instance v2, Ljava/lang/StringBuilder;

    .line 735
    const-string v3, "Cannot print: "

    .line 737
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 740
    iget-object v3, v0, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 742
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 745
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 748
    move-result-object v2

    .line 749
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 752
    throw v1

    .line 753
    :cond_2b
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 755
    new-instance v2, Ljava/lang/StringBuilder;

    .line 757
    const-string v3, "Not formattable: "

    .line 759
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 762
    iget-object v3, v0, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 764
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 767
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 770
    move-result-object v2

    .line 771
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 774
    throw v1
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x7

    .line 9
    iget v1, p0, Lnet/time4j/format/expert/u;->c:I

    .line 11
    iget v2, p0, Lnet/time4j/format/expert/u;->d:I

    .line 13
    mul-int/lit8 v2, v2, 0xa

    .line 15
    add-int/2addr v2, v1

    .line 16
    mul-int/lit8 v2, v2, 0x1f

    .line 18
    add-int/2addr v2, v0

    .line 19
    return v2
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const/16 v1, 0x40

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    const-string v1, "[element="

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    iget-object v1, p0, Lnet/time4j/format/expert/u;->a:Lnet/time4j/engine/q;

    .line 26
    invoke-interface {v1}, Lnet/time4j/engine/q;->name()Ljava/lang/String;

    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    const-string v1, ", fixed-width-mode="

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    iget-boolean v1, p0, Lnet/time4j/format/expert/u;->b:Z

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 43
    const-string v1, ", min-digits="

    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    iget v1, p0, Lnet/time4j/format/expert/u;->c:I

    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    const-string v1, ", max-digits="

    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    iget v1, p0, Lnet/time4j/format/expert/u;->d:I

    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 63
    const-string v1, ", sign-policy="

    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    iget-object v1, p0, Lnet/time4j/format/expert/u;->e:Lnet/time4j/format/expert/b0;

    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 73
    const-string v1, ", protected-mode="

    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    iget-boolean v1, p0, Lnet/time4j/format/expert/u;->f:Z

    .line 80
    const/16 v2, 0x5d

    .line 82
    invoke-static {v0, v1, v2}, Landroidx/camera/core/impl/r3;->a(Ljava/lang/StringBuilder;ZC)Ljava/lang/String;

    .line 85
    move-result-object v0

    .line 86
    return-object v0
.end method
