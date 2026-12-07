.class public Landroidx/emoji2/text/flatbuffer/j;
.super Ljava/lang/Object;
.source "FlexBuffersBuilder.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/emoji2/text/flatbuffer/j$b;
    }
.end annotation


# static fields
.field public static final h:I = 0x0

.field public static final i:I = 0x1

.field public static final j:I = 0x2

.field public static final k:I = 0x3

.field public static final l:I = 0x4

.field public static final m:I = 0x7

.field private static final n:I = 0x0

.field private static final o:I = 0x1

.field private static final p:I = 0x2

.field private static final q:I = 0x3

.field static final synthetic r:Z


# instance fields
.field private final a:Landroidx/emoji2/text/flatbuffer/q;

.field private final b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/emoji2/text/flatbuffer/j$b;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final e:I

.field private f:Z

.field private g:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Landroidx/emoji2/text/flatbuffer/j$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    const/16 v0, 0x100

    .line 2
    invoke-direct {p0, v0}, Landroidx/emoji2/text/flatbuffer/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/emoji2/text/flatbuffer/a;

    invoke-direct {v0, p1}, Landroidx/emoji2/text/flatbuffer/a;-><init>(I)V

    const/4 p1, 0x1

    invoke-direct {p0, v0, p1}, Landroidx/emoji2/text/flatbuffer/j;-><init>(Landroidx/emoji2/text/flatbuffer/q;I)V

    return-void
.end method

.method public constructor <init>(Landroidx/emoji2/text/flatbuffer/q;I)V
    .locals 1

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 6
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->c:Ljava/util/HashMap;

    .line 7
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->d:Ljava/util/HashMap;

    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Landroidx/emoji2/text/flatbuffer/j;->f:Z

    .line 9
    new-instance v0, Landroidx/emoji2/text/flatbuffer/j$a;

    invoke-direct {v0, p0}, Landroidx/emoji2/text/flatbuffer/j$a;-><init>(Landroidx/emoji2/text/flatbuffer/j;)V

    iput-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->g:Ljava/util/Comparator;

    .line 10
    iput-object p1, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 11
    iput p2, p0, Landroidx/emoji2/text/flatbuffer/j;->e:I

    return-void
.end method

.method public constructor <init>(Ljava/nio/ByteBuffer;)V
    .locals 1

    .prologue
    const/4 v0, 0x1

    .line 12
    invoke-direct {p0, p1, v0}, Landroidx/emoji2/text/flatbuffer/j;-><init>(Ljava/nio/ByteBuffer;I)V

    return-void
.end method

.method public constructor <init>(Ljava/nio/ByteBuffer;I)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 3
    new-instance v0, Landroidx/emoji2/text/flatbuffer/a;

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object p1

    invoke-direct {v0, p1}, Landroidx/emoji2/text/flatbuffer/a;-><init>([B)V

    invoke-direct {p0, v0, p2}, Landroidx/emoji2/text/flatbuffer/j;-><init>(Landroidx/emoji2/text/flatbuffer/q;I)V

    return-void
.end method

.method private A(Ljava/lang/String;J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 3
    invoke-direct {p0, p1}, Landroidx/emoji2/text/flatbuffer/j;->u(Ljava/lang/String;)I

    .line 6
    move-result p1

    .line 7
    invoke-static {p1, p2, p3}, Landroidx/emoji2/text/flatbuffer/j$b;->w(IJ)Landroidx/emoji2/text/flatbuffer/j$b;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    return-void
.end method

.method static E(J)I
    .locals 4

    .prologue
    .line 1
    const/16 v0, 0xff

    .line 3
    int-to-long v0, v0

    .line 4
    cmp-long v0, p0, v0

    .line 6
    if-gtz v0, :cond_0

    .line 8
    const/4 p0, 0x0

    .line 9
    return p0

    .line 10
    :cond_0
    const v0, 0xffff

    .line 13
    int-to-long v0, v0

    .line 14
    cmp-long v0, p0, v0

    .line 16
    if-gtz v0, :cond_1

    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_1
    const/4 v0, -0x1

    .line 21
    int-to-long v0, v0

    .line 22
    const-wide v2, 0xffffffffL

    .line 27
    and-long/2addr v0, v2

    .line 28
    cmp-long p0, p0, v0

    .line 30
    if-gtz p0, :cond_2

    .line 32
    const/4 p0, 0x2

    .line 33
    return p0

    .line 34
    :cond_2
    const/4 p0, 0x3

    .line 35
    return p0
.end method

.method private F(Landroidx/emoji2/text/flatbuffer/j$b;I)V
    .locals 2

    .prologue
    .line 1
    iget v0, p1, Landroidx/emoji2/text/flatbuffer/j$b;->a:I

    .line 3
    if-eqz v0, :cond_1

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_1

    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_1

    .line 11
    const/4 v1, 0x3

    .line 12
    if-eq v0, v1, :cond_0

    .line 14
    const/16 v1, 0x1a

    .line 16
    if-eq v0, v1, :cond_1

    .line 18
    iget-wide v0, p1, Landroidx/emoji2/text/flatbuffer/j$b;->d:J

    .line 20
    invoke-direct {p0, v0, v1, p2}, Landroidx/emoji2/text/flatbuffer/j;->J(JI)V

    .line 23
    return-void

    .line 24
    :cond_0
    iget-wide v0, p1, Landroidx/emoji2/text/flatbuffer/j$b;->c:D

    .line 26
    invoke-direct {p0, v0, v1, p2}, Landroidx/emoji2/text/flatbuffer/j;->H(DI)V

    .line 29
    return-void

    .line 30
    :cond_1
    iget-wide v0, p1, Landroidx/emoji2/text/flatbuffer/j$b;->d:J

    .line 32
    invoke-direct {p0, v0, v1, p2}, Landroidx/emoji2/text/flatbuffer/j;->I(JI)V

    .line 35
    return-void
.end method

.method private G(I[BIZ)Landroidx/emoji2/text/flatbuffer/j$b;
    .locals 5

    .prologue
    .line 1
    array-length v0, p2

    .line 2
    int-to-long v0, v0

    .line 3
    invoke-static {v0, v1}, Landroidx/emoji2/text/flatbuffer/j;->E(J)I

    .line 6
    move-result v0

    .line 7
    invoke-direct {p0, v0}, Landroidx/emoji2/text/flatbuffer/j;->b(I)I

    .line 10
    move-result v1

    .line 11
    array-length v2, p2

    .line 12
    int-to-long v2, v2

    .line 13
    invoke-direct {p0, v2, v3, v1}, Landroidx/emoji2/text/flatbuffer/j;->I(JI)V

    .line 16
    iget-object v1, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 18
    invoke-interface {v1}, Landroidx/emoji2/text/flatbuffer/q;->j()I

    .line 21
    move-result v1

    .line 22
    iget-object v2, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 24
    array-length v3, p2

    .line 25
    const/4 v4, 0x0

    .line 26
    invoke-interface {v2, p2, v4, v3}, Landroidx/emoji2/text/flatbuffer/q;->q([BII)V

    .line 29
    if-eqz p4, :cond_0

    .line 31
    iget-object p2, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 33
    invoke-interface {p2, v4}, Landroidx/emoji2/text/flatbuffer/q;->k(B)V

    .line 36
    :cond_0
    invoke-static {p1, v1, p3, v0}, Landroidx/emoji2/text/flatbuffer/j$b;->f(IIII)Landroidx/emoji2/text/flatbuffer/j$b;

    .line 39
    move-result-object p1

    .line 40
    return-object p1
.end method

.method private H(DI)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    if-ne p3, v0, :cond_0

    .line 4
    iget-object p3, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 6
    double-to-float p1, p1

    .line 7
    invoke-interface {p3, p1}, Landroidx/emoji2/text/flatbuffer/q;->a(F)V

    .line 10
    return-void

    .line 11
    :cond_0
    const/16 v0, 0x8

    .line 13
    if-ne p3, v0, :cond_1

    .line 15
    iget-object p3, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 17
    invoke-interface {p3, p1, p2}, Landroidx/emoji2/text/flatbuffer/q;->d(D)V

    .line 20
    :cond_1
    return-void
.end method

.method private I(JI)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p3, v0, :cond_3

    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p3, v0, :cond_2

    .line 7
    const/4 v0, 0x4

    .line 8
    if-eq p3, v0, :cond_1

    .line 10
    const/16 v0, 0x8

    .line 12
    if-eq p3, v0, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    iget-object p3, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 17
    invoke-interface {p3, p1, p2}, Landroidx/emoji2/text/flatbuffer/q;->c(J)V

    .line 20
    return-void

    .line 21
    :cond_1
    iget-object p3, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 23
    long-to-int p1, p1

    .line 24
    invoke-interface {p3, p1}, Landroidx/emoji2/text/flatbuffer/q;->b(I)V

    .line 27
    return-void

    .line 28
    :cond_2
    iget-object p3, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 30
    long-to-int p1, p1

    .line 31
    int-to-short p1, p1

    .line 32
    invoke-interface {p3, p1}, Landroidx/emoji2/text/flatbuffer/q;->e(S)V

    .line 35
    return-void

    .line 36
    :cond_3
    iget-object p3, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 38
    long-to-int p1, p1

    .line 39
    int-to-byte p1, p1

    .line 40
    invoke-interface {p3, p1}, Landroidx/emoji2/text/flatbuffer/q;->k(B)V

    .line 43
    return-void
.end method

.method private J(JI)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 3
    invoke-interface {v0}, Landroidx/emoji2/text/flatbuffer/q;->j()I

    .line 6
    move-result v0

    .line 7
    int-to-long v0, v0

    .line 8
    sub-long/2addr v0, p1

    .line 9
    long-to-int p1, v0

    .line 10
    int-to-long p1, p1

    .line 11
    invoke-direct {p0, p1, p2, p3}, Landroidx/emoji2/text/flatbuffer/j;->I(JI)V

    .line 14
    return-void
.end method

.method private K(ILjava/lang/String;)Landroidx/emoji2/text/flatbuffer/j$b;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 3
    invoke-virtual {p2, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 6
    move-result-object p2

    .line 7
    const/4 v0, 0x5

    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {p0, p1, p2, v0, v1}, Landroidx/emoji2/text/flatbuffer/j;->G(I[BIZ)Landroidx/emoji2/text/flatbuffer/j$b;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method static synthetic a(Landroidx/emoji2/text/flatbuffer/j;)Landroidx/emoji2/text/flatbuffer/q;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 3
    return-object p0
.end method

.method private b(I)I
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    shl-int p1, v0, p1

    .line 4
    iget-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 6
    invoke-interface {v0}, Landroidx/emoji2/text/flatbuffer/q;->j()I

    .line 9
    move-result v0

    .line 10
    invoke-static {v0, p1}, Landroidx/emoji2/text/flatbuffer/j$b;->a(II)I

    .line 13
    move-result v0

    .line 14
    :goto_0
    add-int/lit8 v1, v0, -0x1

    .line 16
    if-eqz v0, :cond_0

    .line 18
    iget-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-interface {v0, v2}, Landroidx/emoji2/text/flatbuffer/q;->k(B)V

    .line 24
    move v0, v1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return p1
.end method

.method private c(II)Landroidx/emoji2/text/flatbuffer/j$b;
    .locals 13

    .prologue
    .line 1
    int-to-long v0, p2

    .line 2
    invoke-static {v0, v1}, Landroidx/emoji2/text/flatbuffer/j;->E(J)I

    .line 5
    move-result p2

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {v2, p2}, Ljava/lang/Math;->max(II)I

    .line 10
    move-result p2

    .line 11
    move v6, p2

    .line 12
    move p2, p1

    .line 13
    :goto_0
    iget-object v3, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 15
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 18
    move-result v3

    .line 19
    if-ge p2, v3, :cond_0

    .line 21
    iget-object v3, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 23
    invoke-virtual {v3, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 26
    move-result-object v3

    .line 27
    check-cast v3, Landroidx/emoji2/text/flatbuffer/j$b;

    .line 29
    iget v3, v3, Landroidx/emoji2/text/flatbuffer/j$b;->e:I

    .line 31
    int-to-long v9, v3

    .line 32
    iget-object v3, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 34
    invoke-interface {v3}, Landroidx/emoji2/text/flatbuffer/q;->j()I

    .line 37
    move-result v11

    .line 38
    add-int/lit8 v12, p2, 0x1

    .line 40
    const/4 v7, 0x4

    .line 41
    const/4 v8, 0x0

    .line 42
    invoke-static/range {v7 .. v12}, Landroidx/emoji2/text/flatbuffer/j$b;->e(IIJII)I

    .line 45
    move-result p2

    .line 46
    invoke-static {v6, p2}, Ljava/lang/Math;->max(II)I

    .line 49
    move-result v6

    .line 50
    move p2, v12

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    invoke-direct {p0, v6}, Landroidx/emoji2/text/flatbuffer/j;->b(I)I

    .line 55
    move-result p2

    .line 56
    invoke-direct {p0, v0, v1, p2}, Landroidx/emoji2/text/flatbuffer/j;->I(JI)V

    .line 59
    iget-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 61
    invoke-interface {v0}, Landroidx/emoji2/text/flatbuffer/q;->j()I

    .line 64
    move-result v0

    .line 65
    :goto_1
    iget-object v1, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 67
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 70
    move-result v1

    .line 71
    if-ge p1, v1, :cond_1

    .line 73
    iget-object v1, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 75
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 78
    move-result-object v1

    .line 79
    check-cast v1, Landroidx/emoji2/text/flatbuffer/j$b;

    .line 81
    iget v1, v1, Landroidx/emoji2/text/flatbuffer/j$b;->e:I

    .line 83
    iget-object v1, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 85
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 88
    move-result-object v1

    .line 89
    check-cast v1, Landroidx/emoji2/text/flatbuffer/j$b;

    .line 91
    iget v1, v1, Landroidx/emoji2/text/flatbuffer/j$b;->e:I

    .line 93
    int-to-long v3, v1

    .line 94
    invoke-direct {p0, v3, v4, p2}, Landroidx/emoji2/text/flatbuffer/j;->J(JI)V

    .line 97
    add-int/lit8 p1, p1, 0x1

    .line 99
    goto :goto_1

    .line 100
    :cond_1
    new-instance v3, Landroidx/emoji2/text/flatbuffer/j$b;

    .line 102
    const/4 p1, 0x4

    .line 103
    invoke-static {p1, v2}, Landroidx/emoji2/text/flatbuffer/FlexBuffers;->q(II)I

    .line 106
    move-result v5

    .line 107
    int-to-long v7, v0

    .line 108
    const/4 v4, -0x1

    .line 109
    invoke-direct/range {v3 .. v8}, Landroidx/emoji2/text/flatbuffer/j$b;-><init>(IIIJ)V

    .line 112
    return-object v3
.end method

.method private d(IIIZZLandroidx/emoji2/text/flatbuffer/j$b;)Landroidx/emoji2/text/flatbuffer/j$b;
    .locals 14

    .prologue
    .line 1
    move-object/from16 v0, p6

    .line 3
    move/from16 v1, p3

    .line 5
    int-to-long v2, v1

    .line 6
    invoke-static {v2, v3}, Landroidx/emoji2/text/flatbuffer/j;->E(J)I

    .line 9
    move-result v4

    .line 10
    const/4 v5, 0x0

    .line 11
    invoke-static {v5, v4}, Ljava/lang/Math;->max(II)I

    .line 14
    move-result v4

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object v6, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 19
    invoke-interface {v6}, Landroidx/emoji2/text/flatbuffer/q;->j()I

    .line 22
    move-result v6

    .line 23
    invoke-static {v0, v6, v5}, Landroidx/emoji2/text/flatbuffer/j$b;->b(Landroidx/emoji2/text/flatbuffer/j$b;II)I

    .line 26
    move-result v6

    .line 27
    invoke-static {v4, v6}, Ljava/lang/Math;->max(II)I

    .line 30
    move-result v4

    .line 31
    const/4 v6, 0x3

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v6, 0x1

    .line 34
    :goto_0
    const/4 v7, 0x4

    .line 35
    move v11, v4

    .line 36
    move/from16 v4, p2

    .line 38
    :goto_1
    iget-object v8, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 40
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 43
    move-result v8

    .line 44
    if-ge v4, v8, :cond_3

    .line 46
    iget-object v8, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 48
    invoke-virtual {v8, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 51
    move-result-object v8

    .line 52
    check-cast v8, Landroidx/emoji2/text/flatbuffer/j$b;

    .line 54
    iget-object v9, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 56
    invoke-interface {v9}, Landroidx/emoji2/text/flatbuffer/q;->j()I

    .line 59
    move-result v9

    .line 60
    add-int v10, v4, v6

    .line 62
    invoke-static {v8, v9, v10}, Landroidx/emoji2/text/flatbuffer/j$b;->b(Landroidx/emoji2/text/flatbuffer/j$b;II)I

    .line 65
    move-result v8

    .line 66
    invoke-static {v11, v8}, Ljava/lang/Math;->max(II)I

    .line 69
    move-result v11

    .line 70
    move/from16 v8, p2

    .line 72
    if-eqz p4, :cond_2

    .line 74
    if-ne v4, v8, :cond_2

    .line 76
    iget-object v7, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 78
    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 81
    move-result-object v7

    .line 82
    check-cast v7, Landroidx/emoji2/text/flatbuffer/j$b;

    .line 84
    iget v7, v7, Landroidx/emoji2/text/flatbuffer/j$b;->a:I

    .line 86
    invoke-static {v7}, Landroidx/emoji2/text/flatbuffer/FlexBuffers;->l(I)Z

    .line 89
    move-result v9

    .line 90
    if-eqz v9, :cond_1

    .line 92
    goto :goto_2

    .line 93
    :cond_1
    new-instance p1, Landroidx/emoji2/text/flatbuffer/FlexBuffers$FlexBufferException;

    .line 95
    const-string v0, "TypedVector does not support this element type"

    .line 97
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 100
    throw p1

    .line 101
    :cond_2
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 103
    goto :goto_1

    .line 104
    :cond_3
    move/from16 v8, p2

    .line 106
    invoke-direct {p0, v11}, Landroidx/emoji2/text/flatbuffer/j;->b(I)I

    .line 109
    move-result v4

    .line 110
    if-eqz v0, :cond_4

    .line 112
    iget-wide v9, v0, Landroidx/emoji2/text/flatbuffer/j$b;->d:J

    .line 114
    invoke-direct {p0, v9, v10, v4}, Landroidx/emoji2/text/flatbuffer/j;->J(JI)V

    .line 117
    const-wide/16 v9, 0x1

    .line 119
    iget v6, v0, Landroidx/emoji2/text/flatbuffer/j$b;->b:I

    .line 121
    shl-long/2addr v9, v6

    .line 122
    invoke-direct {p0, v9, v10, v4}, Landroidx/emoji2/text/flatbuffer/j;->I(JI)V

    .line 125
    :cond_4
    if-nez p5, :cond_5

    .line 127
    invoke-direct {p0, v2, v3, v4}, Landroidx/emoji2/text/flatbuffer/j;->I(JI)V

    .line 130
    :cond_5
    iget-object v2, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 132
    invoke-interface {v2}, Landroidx/emoji2/text/flatbuffer/q;->j()I

    .line 135
    move-result v2

    .line 136
    move v3, v8

    .line 137
    :goto_3
    iget-object v6, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 139
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 142
    move-result v6

    .line 143
    if-ge v3, v6, :cond_6

    .line 145
    iget-object v6, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 147
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 150
    move-result-object v6

    .line 151
    check-cast v6, Landroidx/emoji2/text/flatbuffer/j$b;

    .line 153
    invoke-direct {p0, v6, v4}, Landroidx/emoji2/text/flatbuffer/j;->F(Landroidx/emoji2/text/flatbuffer/j$b;I)V

    .line 156
    add-int/lit8 v3, v3, 0x1

    .line 158
    goto :goto_3

    .line 159
    :cond_6
    if-nez p4, :cond_7

    .line 161
    :goto_4
    iget-object v3, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 163
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 166
    move-result v3

    .line 167
    if-ge v8, v3, :cond_7

    .line 169
    iget-object v3, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 171
    iget-object v4, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 173
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 176
    move-result-object v4

    .line 177
    check-cast v4, Landroidx/emoji2/text/flatbuffer/j$b;

    .line 179
    invoke-static {v4, v11}, Landroidx/emoji2/text/flatbuffer/j$b;->d(Landroidx/emoji2/text/flatbuffer/j$b;I)B

    .line 182
    move-result v4

    .line 183
    invoke-interface {v3, v4}, Landroidx/emoji2/text/flatbuffer/q;->k(B)V

    .line 186
    add-int/lit8 v8, v8, 0x1

    .line 188
    goto :goto_4

    .line 189
    :cond_7
    new-instance v8, Landroidx/emoji2/text/flatbuffer/j$b;

    .line 191
    if-eqz v0, :cond_8

    .line 193
    const/16 v0, 0x9

    .line 195
    :goto_5
    move v10, v0

    .line 196
    goto :goto_7

    .line 197
    :cond_8
    if-eqz p4, :cond_a

    .line 199
    if-eqz p5, :cond_9

    .line 201
    goto :goto_6

    .line 202
    :cond_9
    move v1, v5

    .line 203
    :goto_6
    invoke-static {v7, v1}, Landroidx/emoji2/text/flatbuffer/FlexBuffers;->q(II)I

    .line 206
    move-result v0

    .line 207
    goto :goto_5

    .line 208
    :cond_a
    const/16 v0, 0xa

    .line 210
    goto :goto_5

    .line 211
    :goto_7
    int-to-long v12, v2

    .line 212
    move v9, p1

    .line 213
    invoke-direct/range {v8 .. v13}, Landroidx/emoji2/text/flatbuffer/j$b;-><init>(IIIJ)V

    .line 216
    return-object v8
.end method

.method private u(Ljava/lang/String;)I
    .locals 5

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 p1, -0x1

    .line 4
    return p1

    .line 5
    :cond_0
    iget-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 7
    invoke-interface {v0}, Landroidx/emoji2/text/flatbuffer/q;->j()I

    .line 10
    move-result v0

    .line 11
    iget v1, p0, Landroidx/emoji2/text/flatbuffer/j;->e:I

    .line 13
    and-int/lit8 v1, v1, 0x1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v1, :cond_2

    .line 18
    iget-object v1, p0, Landroidx/emoji2/text/flatbuffer/j;->c:Ljava/util/HashMap;

    .line 20
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/lang/Integer;

    .line 26
    if-nez v1, :cond_1

    .line 28
    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 30
    invoke-virtual {p1, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 33
    move-result-object v1

    .line 34
    iget-object v3, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 36
    array-length v4, v1

    .line 37
    invoke-interface {v3, v1, v2, v4}, Landroidx/emoji2/text/flatbuffer/q;->q([BII)V

    .line 40
    iget-object v1, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 42
    invoke-interface {v1, v2}, Landroidx/emoji2/text/flatbuffer/q;->k(B)V

    .line 45
    iget-object v1, p0, Landroidx/emoji2/text/flatbuffer/j;->c:Ljava/util/HashMap;

    .line 47
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v1, p1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    return v0

    .line 55
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 58
    move-result p1

    .line 59
    return p1

    .line 60
    :cond_2
    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 62
    invoke-virtual {p1, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 65
    move-result-object v1

    .line 66
    iget-object v3, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 68
    array-length v4, v1

    .line 69
    invoke-interface {v3, v1, v2, v4}, Landroidx/emoji2/text/flatbuffer/q;->q([BII)V

    .line 72
    iget-object v1, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 74
    invoke-interface {v1, v2}, Landroidx/emoji2/text/flatbuffer/q;->k(B)V

    .line 77
    iget-object v1, p0, Landroidx/emoji2/text/flatbuffer/j;->c:Ljava/util/HashMap;

    .line 79
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    move-result-object v2

    .line 83
    invoke-virtual {v1, p1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    return v0
.end method

.method private z(Ljava/lang/String;J)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/emoji2/text/flatbuffer/j;->u(Ljava/lang/String;)I

    .line 4
    move-result p1

    .line 5
    invoke-static {p2, p3}, Landroidx/emoji2/text/flatbuffer/j;->E(J)I

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    long-to-int p2, p2

    .line 12
    invoke-static {p1, p2}, Landroidx/emoji2/text/flatbuffer/j$b;->x(II)Landroidx/emoji2/text/flatbuffer/j$b;

    .line 15
    move-result-object p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v1, 0x1

    .line 18
    if-ne v0, v1, :cond_1

    .line 20
    long-to-int p2, p2

    .line 21
    invoke-static {p1, p2}, Landroidx/emoji2/text/flatbuffer/j$b;->u(II)Landroidx/emoji2/text/flatbuffer/j$b;

    .line 24
    move-result-object p1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v1, 0x2

    .line 27
    if-ne v0, v1, :cond_2

    .line 29
    long-to-int p2, p2

    .line 30
    invoke-static {p1, p2}, Landroidx/emoji2/text/flatbuffer/j$b;->v(II)Landroidx/emoji2/text/flatbuffer/j$b;

    .line 33
    move-result-object p1

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    invoke-static {p1, p2, p3}, Landroidx/emoji2/text/flatbuffer/j$b;->w(IJ)Landroidx/emoji2/text/flatbuffer/j$b;

    .line 38
    move-result-object p1

    .line 39
    :goto_0
    iget-object p2, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 41
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    return-void
.end method


# virtual methods
.method public B(Ljava/math/BigInteger;)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1}, Ljava/math/BigInteger;->longValue()J

    .line 5
    move-result-wide v1

    .line 6
    invoke-direct {p0, v0, v1, v2}, Landroidx/emoji2/text/flatbuffer/j;->A(Ljava/lang/String;J)V

    .line 9
    return-void
.end method

.method public C()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public D()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public e(Ljava/lang/String;I)I
    .locals 7

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/emoji2/text/flatbuffer/j;->u(Ljava/lang/String;)I

    .line 4
    move-result v1

    .line 5
    iget-object p1, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 7
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 10
    move-result v0

    .line 11
    invoke-virtual {p1, p2, v0}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    .line 14
    move-result-object p1

    .line 15
    iget-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->g:Ljava/util/Comparator;

    .line 17
    invoke-static {p1, v0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 20
    iget-object p1, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 22
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 25
    move-result p1

    .line 26
    sub-int/2addr p1, p2

    .line 27
    invoke-direct {p0, p2, p1}, Landroidx/emoji2/text/flatbuffer/j;->c(II)Landroidx/emoji2/text/flatbuffer/j$b;

    .line 30
    move-result-object v6

    .line 31
    iget-object p1, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 33
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 36
    move-result p1

    .line 37
    sub-int v3, p1, p2

    .line 39
    const/4 v4, 0x0

    .line 40
    const/4 v5, 0x0

    .line 41
    move-object v0, p0

    .line 42
    move v2, p2

    .line 43
    invoke-direct/range {v0 .. v6}, Landroidx/emoji2/text/flatbuffer/j;->d(IIIZZLandroidx/emoji2/text/flatbuffer/j$b;)Landroidx/emoji2/text/flatbuffer/j$b;

    .line 46
    move-result-object p1

    .line 47
    :goto_0
    iget-object p2, v0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 49
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 52
    move-result p2

    .line 53
    if-le p2, v2, :cond_0

    .line 55
    iget-object p2, v0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 57
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 60
    move-result v1

    .line 61
    add-int/lit8 v1, v1, -0x1

    .line 63
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 66
    goto :goto_0

    .line 67
    :cond_0
    iget-object p2, v0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 69
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 72
    iget-wide p1, p1, Landroidx/emoji2/text/flatbuffer/j$b;->d:J

    .line 74
    long-to-int p1, p1

    .line 75
    return p1
.end method

.method public f(Ljava/lang/String;IZZ)I
    .locals 7

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/emoji2/text/flatbuffer/j;->u(Ljava/lang/String;)I

    .line 4
    move-result v1

    .line 5
    iget-object p1, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 7
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 10
    move-result p1

    .line 11
    sub-int v3, p1, p2

    .line 13
    const/4 v6, 0x0

    .line 14
    move-object v0, p0

    .line 15
    move v2, p2

    .line 16
    move v4, p3

    .line 17
    move v5, p4

    .line 18
    invoke-direct/range {v0 .. v6}, Landroidx/emoji2/text/flatbuffer/j;->d(IIIZZLandroidx/emoji2/text/flatbuffer/j$b;)Landroidx/emoji2/text/flatbuffer/j$b;

    .line 21
    move-result-object p1

    .line 22
    :goto_0
    iget-object p2, v0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 24
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 27
    move-result p2

    .line 28
    if-le p2, v2, :cond_0

    .line 30
    iget-object p2, v0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 32
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 35
    move-result p3

    .line 36
    add-int/lit8 p3, p3, -0x1

    .line 38
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    iget-object p2, v0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 44
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    iget-wide p1, p1, Landroidx/emoji2/text/flatbuffer/j$b;->d:J

    .line 49
    long-to-int p1, p1

    .line 50
    return p1
.end method

.method public g()Ljava/nio/ByteBuffer;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/emoji2/text/flatbuffer/j$b;

    .line 10
    iget-object v2, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 12
    invoke-interface {v2}, Landroidx/emoji2/text/flatbuffer/q;->j()I

    .line 15
    move-result v2

    .line 16
    invoke-static {v0, v2, v1}, Landroidx/emoji2/text/flatbuffer/j$b;->b(Landroidx/emoji2/text/flatbuffer/j$b;II)I

    .line 19
    move-result v0

    .line 20
    invoke-direct {p0, v0}, Landroidx/emoji2/text/flatbuffer/j;->b(I)I

    .line 23
    move-result v0

    .line 24
    iget-object v2, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 26
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Landroidx/emoji2/text/flatbuffer/j$b;

    .line 32
    invoke-direct {p0, v2, v0}, Landroidx/emoji2/text/flatbuffer/j;->F(Landroidx/emoji2/text/flatbuffer/j$b;I)V

    .line 35
    iget-object v2, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 37
    iget-object v3, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 39
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Landroidx/emoji2/text/flatbuffer/j$b;

    .line 45
    invoke-static {v3}, Landroidx/emoji2/text/flatbuffer/j$b;->c(Landroidx/emoji2/text/flatbuffer/j$b;)B

    .line 48
    move-result v3

    .line 49
    invoke-interface {v2, v3}, Landroidx/emoji2/text/flatbuffer/q;->k(B)V

    .line 52
    iget-object v2, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 54
    int-to-byte v0, v0

    .line 55
    invoke-interface {v2, v0}, Landroidx/emoji2/text/flatbuffer/q;->k(B)V

    .line 58
    const/4 v0, 0x1

    .line 59
    iput-boolean v0, p0, Landroidx/emoji2/text/flatbuffer/j;->f:Z

    .line 61
    iget-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 63
    invoke-interface {v0}, Landroidx/emoji2/text/flatbuffer/p;->o()[B

    .line 66
    move-result-object v0

    .line 67
    iget-object v2, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 69
    invoke-interface {v2}, Landroidx/emoji2/text/flatbuffer/q;->j()I

    .line 72
    move-result v2

    .line 73
    invoke-static {v0, v1, v2}, Ljava/nio/ByteBuffer;->wrap([BII)Ljava/nio/ByteBuffer;

    .line 76
    move-result-object v0

    .line 77
    return-object v0
.end method

.method public h()Landroidx/emoji2/text/flatbuffer/q;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->a:Landroidx/emoji2/text/flatbuffer/q;

    .line 3
    return-object v0
.end method

.method public i(Ljava/lang/String;[B)I
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/emoji2/text/flatbuffer/j;->u(Ljava/lang/String;)I

    .line 4
    move-result p1

    .line 5
    const/16 v0, 0x19

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {p0, p1, p2, v0, v1}, Landroidx/emoji2/text/flatbuffer/j;->G(I[BIZ)Landroidx/emoji2/text/flatbuffer/j$b;

    .line 11
    move-result-object p1

    .line 12
    iget-object p2, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 14
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 17
    iget-wide p1, p1, Landroidx/emoji2/text/flatbuffer/j$b;->d:J

    .line 19
    long-to-int p1, p1

    .line 20
    return p1
.end method

.method public j([B)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/emoji2/text/flatbuffer/j;->i(Ljava/lang/String;[B)I

    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public k(Ljava/lang/String;Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 3
    invoke-direct {p0, p1}, Landroidx/emoji2/text/flatbuffer/j;->u(Ljava/lang/String;)I

    .line 6
    move-result p1

    .line 7
    invoke-static {p1, p2}, Landroidx/emoji2/text/flatbuffer/j$b;->g(IZ)Landroidx/emoji2/text/flatbuffer/j$b;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    return-void
.end method

.method public l(Z)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/emoji2/text/flatbuffer/j;->k(Ljava/lang/String;Z)V

    .line 5
    return-void
.end method

.method public m(D)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1, p2}, Landroidx/emoji2/text/flatbuffer/j;->o(Ljava/lang/String;D)V

    .line 5
    return-void
.end method

.method public n(F)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/emoji2/text/flatbuffer/j;->p(Ljava/lang/String;F)V

    .line 5
    return-void
.end method

.method public o(Ljava/lang/String;D)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 3
    invoke-direct {p0, p1}, Landroidx/emoji2/text/flatbuffer/j;->u(Ljava/lang/String;)I

    .line 6
    move-result p1

    .line 7
    invoke-static {p1, p2, p3}, Landroidx/emoji2/text/flatbuffer/j$b;->k(ID)Landroidx/emoji2/text/flatbuffer/j$b;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    return-void
.end method

.method public p(Ljava/lang/String;F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 3
    invoke-direct {p0, p1}, Landroidx/emoji2/text/flatbuffer/j;->u(Ljava/lang/String;)I

    .line 6
    move-result p1

    .line 7
    invoke-static {p1, p2}, Landroidx/emoji2/text/flatbuffer/j$b;->j(IF)Landroidx/emoji2/text/flatbuffer/j$b;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    return-void
.end method

.method public q(I)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/emoji2/text/flatbuffer/j;->s(Ljava/lang/String;I)V

    .line 5
    return-void
.end method

.method public r(J)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1, p2}, Landroidx/emoji2/text/flatbuffer/j;->t(Ljava/lang/String;J)V

    .line 5
    return-void
.end method

.method public s(Ljava/lang/String;I)V
    .locals 2

    .prologue
    .line 1
    int-to-long v0, p2

    .line 2
    invoke-virtual {p0, p1, v0, v1}, Landroidx/emoji2/text/flatbuffer/j;->t(Ljava/lang/String;J)V

    .line 5
    return-void
.end method

.method public t(Ljava/lang/String;J)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/emoji2/text/flatbuffer/j;->u(Ljava/lang/String;)I

    .line 4
    move-result p1

    .line 5
    const-wide/16 v0, -0x80

    .line 7
    cmp-long v0, v0, p2

    .line 9
    if-gtz v0, :cond_0

    .line 11
    const-wide/16 v0, 0x7f

    .line 13
    cmp-long v0, p2, v0

    .line 15
    if-gtz v0, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 19
    long-to-int p2, p2

    .line 20
    invoke-static {p1, p2}, Landroidx/emoji2/text/flatbuffer/j$b;->o(II)Landroidx/emoji2/text/flatbuffer/j$b;

    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    return-void

    .line 28
    :cond_0
    const-wide/16 v0, -0x8000

    .line 30
    cmp-long v0, v0, p2

    .line 32
    if-gtz v0, :cond_1

    .line 34
    const-wide/16 v0, 0x7fff

    .line 36
    cmp-long v0, p2, v0

    .line 38
    if-gtz v0, :cond_1

    .line 40
    iget-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 42
    long-to-int p2, p2

    .line 43
    invoke-static {p1, p2}, Landroidx/emoji2/text/flatbuffer/j$b;->l(II)Landroidx/emoji2/text/flatbuffer/j$b;

    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 50
    return-void

    .line 51
    :cond_1
    const-wide/32 v0, -0x80000000

    .line 54
    cmp-long v0, v0, p2

    .line 56
    if-gtz v0, :cond_2

    .line 58
    const-wide/32 v0, 0x7fffffff

    .line 61
    cmp-long v0, p2, v0

    .line 63
    if-gtz v0, :cond_2

    .line 65
    iget-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 67
    long-to-int p2, p2

    .line 68
    invoke-static {p1, p2}, Landroidx/emoji2/text/flatbuffer/j$b;->m(II)Landroidx/emoji2/text/flatbuffer/j$b;

    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    return-void

    .line 76
    :cond_2
    iget-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 78
    invoke-static {p1, p2, p3}, Landroidx/emoji2/text/flatbuffer/j$b;->n(IJ)Landroidx/emoji2/text/flatbuffer/j$b;

    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 85
    return-void
.end method

.method public v(Ljava/lang/String;)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/emoji2/text/flatbuffer/j;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public w(Ljava/lang/String;Ljava/lang/String;)I
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/emoji2/text/flatbuffer/j;->u(Ljava/lang/String;)I

    .line 4
    move-result p1

    .line 5
    iget v0, p0, Landroidx/emoji2/text/flatbuffer/j;->e:I

    .line 7
    and-int/lit8 v0, v0, 0x2

    .line 9
    if-eqz v0, :cond_1

    .line 11
    iget-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->d:Ljava/util/HashMap;

    .line 13
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/lang/Integer;

    .line 19
    if-nez v0, :cond_0

    .line 21
    invoke-direct {p0, p1, p2}, Landroidx/emoji2/text/flatbuffer/j;->K(ILjava/lang/String;)Landroidx/emoji2/text/flatbuffer/j$b;

    .line 24
    move-result-object p1

    .line 25
    iget-object v0, p0, Landroidx/emoji2/text/flatbuffer/j;->d:Ljava/util/HashMap;

    .line 27
    iget-wide v1, p1, Landroidx/emoji2/text/flatbuffer/j$b;->d:J

    .line 29
    long-to-int v1, v1

    .line 30
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, p2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    iget-object p2, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 39
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    iget-wide p1, p1, Landroidx/emoji2/text/flatbuffer/j$b;->d:J

    .line 44
    long-to-int p1, p1

    .line 45
    return p1

    .line 46
    :cond_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 49
    move-result p2

    .line 50
    int-to-long v1, p2

    .line 51
    invoke-static {v1, v2}, Landroidx/emoji2/text/flatbuffer/j;->E(J)I

    .line 54
    move-result p2

    .line 55
    iget-object v1, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 57
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 60
    move-result v2

    .line 61
    const/4 v3, 0x5

    .line 62
    invoke-static {p1, v2, v3, p2}, Landroidx/emoji2/text/flatbuffer/j$b;->f(IIII)Landroidx/emoji2/text/flatbuffer/j$b;

    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 69
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 72
    move-result p1

    .line 73
    return p1

    .line 74
    :cond_1
    invoke-direct {p0, p1, p2}, Landroidx/emoji2/text/flatbuffer/j;->K(ILjava/lang/String;)Landroidx/emoji2/text/flatbuffer/j$b;

    .line 77
    move-result-object p1

    .line 78
    iget-object p2, p0, Landroidx/emoji2/text/flatbuffer/j;->b:Ljava/util/ArrayList;

    .line 80
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 83
    iget-wide p1, p1, Landroidx/emoji2/text/flatbuffer/j$b;->d:J

    .line 85
    long-to-int p1, p1

    .line 86
    return p1
.end method

.method public x(I)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    int-to-long v1, p1

    .line 3
    invoke-direct {p0, v0, v1, v2}, Landroidx/emoji2/text/flatbuffer/j;->z(Ljava/lang/String;J)V

    .line 6
    return-void
.end method

.method public y(J)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0, p1, p2}, Landroidx/emoji2/text/flatbuffer/j;->z(Ljava/lang/String;J)V

    .line 5
    return-void
.end method
