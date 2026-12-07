.class public final Landroidx/media3/common/b$b;
.super Ljava/lang/Object;
.source "AdPlaybackState.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field private static final m:Ljava/lang/String;

.field private static final n:Ljava/lang/String;

.field private static final o:Ljava/lang/String;

.field private static final p:Ljava/lang/String;

.field private static final q:Ljava/lang/String;

.field private static final r:Ljava/lang/String;

.field private static final s:Ljava/lang/String;

.field private static final t:Ljava/lang/String;

.field static final u:Ljava/lang/String;
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field static final v:Ljava/lang/String;

.field static final w:Ljava/lang/String;

.field private static final x:Ljava/lang/String;


# instance fields
.field public final a:J

.field public final b:I

.field public final c:I

.field public final d:[Landroid/net/Uri;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public final e:[Landroidx/media3/common/z0;

.field public final f:[I

.field public final g:[J

.field public final h:[Ljava/lang/String;

.field public final i:[Landroidx/media3/common/b$d;

.field public final j:J

.field public final k:Z

.field public final l:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Landroidx/media3/common/util/r1;->k1(I)Ljava/lang/String;

    .line 5
    move-result-object v0

    .line 6
    sput-object v0, Landroidx/media3/common/b$b;->m:Ljava/lang/String;

    .line 8
    const/4 v0, 0x1

    .line 9
    const/16 v1, 0x24

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Landroidx/media3/common/b$b;->n:Ljava/lang/String;

    .line 17
    const/4 v0, 0x2

    .line 18
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Landroidx/media3/common/b$b;->o:Ljava/lang/String;

    .line 24
    const/4 v0, 0x3

    .line 25
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Landroidx/media3/common/b$b;->p:Ljava/lang/String;

    .line 31
    const/4 v0, 0x4

    .line 32
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 35
    move-result-object v0

    .line 36
    sput-object v0, Landroidx/media3/common/b$b;->q:Ljava/lang/String;

    .line 38
    const/4 v0, 0x5

    .line 39
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 42
    move-result-object v0

    .line 43
    sput-object v0, Landroidx/media3/common/b$b;->r:Ljava/lang/String;

    .line 45
    const/4 v0, 0x6

    .line 46
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 49
    move-result-object v0

    .line 50
    sput-object v0, Landroidx/media3/common/b$b;->s:Ljava/lang/String;

    .line 52
    const/4 v0, 0x7

    .line 53
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 56
    move-result-object v0

    .line 57
    sput-object v0, Landroidx/media3/common/b$b;->t:Ljava/lang/String;

    .line 59
    const/16 v0, 0x8

    .line 61
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Landroidx/media3/common/b$b;->u:Ljava/lang/String;

    .line 67
    const/16 v0, 0x9

    .line 69
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 72
    move-result-object v0

    .line 73
    sput-object v0, Landroidx/media3/common/b$b;->v:Ljava/lang/String;

    .line 75
    const/16 v0, 0xa

    .line 77
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 80
    move-result-object v0

    .line 81
    sput-object v0, Landroidx/media3/common/b$b;->w:Ljava/lang/String;

    .line 83
    const/16 v0, 0xb

    .line 85
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 88
    move-result-object v0

    .line 89
    sput-object v0, Landroidx/media3/common/b$b;->x:Ljava/lang/String;

    .line 91
    return-void
.end method

.method public constructor <init>(J)V
    .locals 15

    .prologue
    const/4 v0, 0x0

    .line 2
    new-array v6, v0, [I

    new-array v7, v0, [Landroidx/media3/common/z0;

    new-array v8, v0, [J

    new-array v12, v0, [Ljava/lang/String;

    new-array v13, v0, [Landroidx/media3/common/b$d;

    const/4 v14, 0x0

    const/4 v4, -0x1

    const/4 v5, -0x1

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    move-object v1, p0

    move-wide/from16 v2, p1

    invoke-direct/range {v1 .. v14}, Landroidx/media3/common/b$b;-><init>(JII[I[Landroidx/media3/common/z0;[JJZ[Ljava/lang/String;[Landroidx/media3/common/b$d;Z)V

    return-void
.end method

.method private constructor <init>(JII[I[Landroidx/media3/common/z0;[JJZ[Ljava/lang/String;[Landroidx/media3/common/b$d;Z)V
    .locals 5

    .prologue
    move-object/from16 v0, p12

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    array-length v1, p5

    array-length v2, p6

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-ne v1, v2, :cond_0

    move v1, v4

    goto :goto_0

    :cond_0
    move v1, v3

    :goto_0
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 5
    array-length v1, p5

    array-length v2, v0

    if-ne v1, v2, :cond_1

    goto :goto_1

    :cond_1
    move v4, v3

    :goto_1
    invoke-static {v4}, Lcom/google/common/base/j0;->d(Z)V

    .line 6
    iput-wide p1, p0, Landroidx/media3/common/b$b;->a:J

    .line 7
    iput p3, p0, Landroidx/media3/common/b$b;->b:I

    .line 8
    iput p4, p0, Landroidx/media3/common/b$b;->c:I

    .line 9
    iput-object p5, p0, Landroidx/media3/common/b$b;->f:[I

    .line 10
    iput-object p6, p0, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 11
    iput-object p7, p0, Landroidx/media3/common/b$b;->g:[J

    .line 12
    iput-wide p8, p0, Landroidx/media3/common/b$b;->j:J

    .line 13
    iput-boolean p10, p0, Landroidx/media3/common/b$b;->k:Z

    .line 14
    array-length p1, p6

    new-array p1, p1, [Landroid/net/Uri;

    iput-object p1, p0, Landroidx/media3/common/b$b;->d:[Landroid/net/Uri;

    .line 15
    :goto_2
    iget-object p1, p0, Landroidx/media3/common/b$b;->d:[Landroid/net/Uri;

    array-length p2, p1

    if-ge v3, p2, :cond_3

    .line 16
    aget-object p2, p6, v3

    if-nez p2, :cond_2

    const/4 p2, 0x0

    goto :goto_3

    :cond_2
    iget-object p2, p2, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 17
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    iget-object p2, p2, Landroidx/media3/common/z0$h;->a:Landroid/net/Uri;

    :goto_3
    aput-object p2, p1, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_3
    move-object/from16 p1, p11

    .line 19
    iput-object p1, p0, Landroidx/media3/common/b$b;->h:[Ljava/lang/String;

    .line 20
    iput-object v0, p0, Landroidx/media3/common/b$b;->i:[Landroidx/media3/common/b$d;

    move/from16 p1, p13

    .line 21
    iput-boolean p1, p0, Landroidx/media3/common/b$b;->l:Z

    return-void
.end method

.method synthetic constructor <init>(JII[I[Landroidx/media3/common/z0;[JJZ[Ljava/lang/String;[Landroidx/media3/common/b$d;ZLandroidx/media3/common/b$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p13}, Landroidx/media3/common/b$b;-><init>(JII[I[Landroidx/media3/common/z0;[JJZ[Ljava/lang/String;[Landroidx/media3/common/b$d;Z)V

    return-void
.end method

.method private E(ZZ)Landroidx/media3/common/b$b;
    .locals 14

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/b$b;

    .line 3
    iget-wide v1, p0, Landroidx/media3/common/b$b;->a:J

    .line 5
    iget v3, p0, Landroidx/media3/common/b$b;->b:I

    .line 7
    iget v4, p0, Landroidx/media3/common/b$b;->c:I

    .line 9
    iget-object v5, p0, Landroidx/media3/common/b$b;->f:[I

    .line 11
    iget-object v6, p0, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 13
    iget-object v7, p0, Landroidx/media3/common/b$b;->g:[J

    .line 15
    iget-wide v8, p0, Landroidx/media3/common/b$b;->j:J

    .line 17
    iget-object v11, p0, Landroidx/media3/common/b$b;->h:[Ljava/lang/String;

    .line 19
    iget-object v12, p0, Landroidx/media3/common/b$b;->i:[Landroidx/media3/common/b$d;

    .line 21
    move v13, p1

    .line 22
    move/from16 v10, p2

    .line 24
    invoke-direct/range {v0 .. v13}, Landroidx/media3/common/b$b;-><init>(JII[I[Landroidx/media3/common/z0;[JJZ[Ljava/lang/String;[Landroidx/media3/common/b$d;Z)V

    .line 27
    return-object v0
.end method

.method static synthetic a(Landroidx/media3/common/b$b;ZZ)Landroidx/media3/common/b$b;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/common/b$b;->E(ZZ)Landroidx/media3/common/b$b;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static c([JI)[J
    .locals 3
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 5
    move-result p1

    .line 6
    invoke-static {p0, p1}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 9
    move-result-object p0

    .line 10
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 15
    invoke-static {p0, v0, p1, v1, v2}, Ljava/util/Arrays;->fill([JIIJ)V

    .line 18
    return-object p0
.end method

.method private static d([Landroidx/media3/common/b$d;I)[Landroidx/media3/common/b$d;
    .locals 1
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 5
    move-result p1

    .line 6
    invoke-static {p0, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    check-cast p0, [Landroidx/media3/common/b$d;

    .line 12
    return-object p0
.end method

.method private static e([II)[I
    .locals 2
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 5
    move-result p1

    .line 6
    invoke-static {p0, p1}, Ljava/util/Arrays;->copyOf([II)[I

    .line 9
    move-result-object p0

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {p0, v0, p1, v1}, Ljava/util/Arrays;->fill([IIII)V

    .line 14
    return-object p0
.end method

.method public static f(Landroid/os/Bundle;)Landroidx/media3/common/b$b;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x9

    .line 3
    invoke-static {p0, v0}, Landroidx/media3/common/b$b;->g(Landroid/os/Bundle;I)Landroidx/media3/common/b$b;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static g(Landroid/os/Bundle;I)Landroidx/media3/common/b$b;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    sget-object v1, Landroidx/media3/common/b$b;->m:Ljava/lang/String;

    .line 5
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 8
    move-result-wide v3

    .line 9
    sget-object v1, Landroidx/media3/common/b$b;->n:Ljava/lang/String;

    .line 11
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 14
    move-result v5

    .line 15
    sget-object v1, Landroidx/media3/common/b$b;->t:Ljava/lang/String;

    .line 17
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 20
    move-result v6

    .line 21
    sget-object v1, Landroidx/media3/common/b$b;->o:Ljava/lang/String;

    .line 23
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 26
    move-result-object v1

    .line 27
    sget-object v2, Landroidx/media3/common/b$b;->u:Ljava/lang/String;

    .line 29
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 32
    move-result-object v2

    .line 33
    sget-object v7, Landroidx/media3/common/b$b;->p:Ljava/lang/String;

    .line 35
    invoke-virtual {v0, v7}, Landroid/os/BaseBundle;->getIntArray(Ljava/lang/String;)[I

    .line 38
    move-result-object v7

    .line 39
    sget-object v8, Landroidx/media3/common/b$b;->q:Ljava/lang/String;

    .line 41
    invoke-virtual {v0, v8}, Landroid/os/BaseBundle;->getLongArray(Ljava/lang/String;)[J

    .line 44
    move-result-object v8

    .line 45
    sget-object v9, Landroidx/media3/common/b$b;->r:Ljava/lang/String;

    .line 47
    invoke-virtual {v0, v9}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 50
    move-result-wide v10

    .line 51
    sget-object v9, Landroidx/media3/common/b$b;->s:Ljava/lang/String;

    .line 53
    invoke-virtual {v0, v9}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 56
    move-result v12

    .line 57
    sget-object v9, Landroidx/media3/common/b$b;->v:Ljava/lang/String;

    .line 59
    invoke-virtual {v0, v9}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 62
    move-result-object v9

    .line 63
    sget-object v13, Landroidx/media3/common/b$b;->x:Ljava/lang/String;

    .line 65
    invoke-virtual {v0, v13}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 68
    move-result-object v13

    .line 69
    sget-object v14, Landroidx/media3/common/b$b;->w:Ljava/lang/String;

    .line 71
    invoke-virtual {v0, v14}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 74
    move-result v15

    .line 75
    new-instance v0, Landroidx/media3/common/b$b;

    .line 77
    const/4 v14, 0x0

    .line 78
    if-nez v7, :cond_0

    .line 80
    new-array v7, v14, [I

    .line 82
    :cond_0
    move/from16 v14, p1

    .line 84
    invoke-static {v2, v1, v14}, Landroidx/media3/common/b$b;->k(Ljava/util/ArrayList;Ljava/util/ArrayList;I)[Landroidx/media3/common/z0;

    .line 87
    move-result-object v1

    .line 88
    const/4 v2, 0x0

    .line 89
    if-nez v8, :cond_1

    .line 91
    new-array v8, v2, [J

    .line 93
    :cond_1
    if-nez v9, :cond_2

    .line 95
    new-array v9, v2, [Ljava/lang/String;

    .line 97
    goto :goto_0

    .line 98
    :cond_2
    new-array v14, v2, [Ljava/lang/String;

    .line 100
    invoke-virtual {v9, v14}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 103
    move-result-object v9

    .line 104
    check-cast v9, [Ljava/lang/String;

    .line 106
    :goto_0
    if-nez v13, :cond_3

    .line 108
    new-array v2, v2, [Landroidx/media3/common/b$d;

    .line 110
    :goto_1
    move-object v14, v2

    .line 111
    move-object v13, v9

    .line 112
    move-object v2, v0

    .line 113
    move-object v9, v8

    .line 114
    move-object v8, v1

    .line 115
    goto :goto_2

    .line 116
    :cond_3
    invoke-static {v13}, Landroidx/media3/common/b$b;->n(Ljava/util/List;)[Landroidx/media3/common/b$d;

    .line 119
    move-result-object v2

    .line 120
    goto :goto_1

    .line 121
    :goto_2
    invoke-direct/range {v2 .. v15}, Landroidx/media3/common/b$b;-><init>(JII[I[Landroidx/media3/common/z0;[JJZ[Ljava/lang/String;[Landroidx/media3/common/b$d;Z)V

    .line 124
    return-object v2
.end method

.method private j(I)Ljava/util/ArrayList;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/ArrayList<",
            "Landroid/os/Bundle;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 8
    array-length v2, v1

    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    if-ge v3, v2, :cond_1

    .line 12
    aget-object v4, v1, v3

    .line 14
    if-nez v4, :cond_0

    .line 16
    const/4 v4, 0x0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    invoke-virtual {v4, p1}, Landroidx/media3/common/z0;->j(I)Landroid/os/Bundle;

    .line 21
    move-result-object v4

    .line 22
    :goto_1
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 25
    add-int/lit8 v3, v3, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    return-object v0
.end method

.method private static k(Ljava/util/ArrayList;Ljava/util/ArrayList;I)[Landroidx/media3/common/z0;
    .locals 3
    .param p0    # Ljava/util/ArrayList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p1    # Ljava/util/ArrayList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroid/os/Bundle;",
            ">;",
            "Ljava/util/ArrayList<",
            "Landroid/net/Uri;",
            ">;I)[",
            "Landroidx/media3/common/z0;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p0, :cond_2

    .line 5
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 8
    move-result p1

    .line 9
    new-array p1, p1, [Landroidx/media3/common/z0;

    .line 11
    :goto_0
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 14
    move-result v2

    .line 15
    if-ge v1, v2, :cond_1

    .line 17
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Landroid/os/Bundle;

    .line 23
    if-nez v2, :cond_0

    .line 25
    move-object v2, v0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    invoke-static {v2, p2}, Landroidx/media3/common/z0;->c(Landroid/os/Bundle;I)Landroidx/media3/common/z0;

    .line 30
    move-result-object v2

    .line 31
    :goto_1
    aput-object v2, p1, v1

    .line 33
    add-int/lit8 v1, v1, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-object p1

    .line 37
    :cond_2
    if-eqz p1, :cond_5

    .line 39
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 42
    move-result p0

    .line 43
    new-array p0, p0, [Landroidx/media3/common/z0;

    .line 45
    :goto_2
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 48
    move-result p2

    .line 49
    if-ge v1, p2, :cond_4

    .line 51
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 54
    move-result-object p2

    .line 55
    check-cast p2, Landroid/net/Uri;

    .line 57
    if-nez p2, :cond_3

    .line 59
    move-object p2, v0

    .line 60
    goto :goto_3

    .line 61
    :cond_3
    invoke-static {p2}, Landroidx/media3/common/z0;->d(Landroid/net/Uri;)Landroidx/media3/common/z0;

    .line 64
    move-result-object p2

    .line 65
    :goto_3
    aput-object p2, p0, v1

    .line 67
    add-int/lit8 v1, v1, 0x1

    .line 69
    goto :goto_2

    .line 70
    :cond_4
    return-object p0

    .line 71
    :cond_5
    new-array p0, v1, [Landroidx/media3/common/z0;

    .line 73
    return-object p0
.end method

.method private m()Ljava/util/ArrayList;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Landroid/os/Bundle;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/media3/common/b$b;->i:[Landroidx/media3/common/b$d;

    .line 8
    array-length v2, v1

    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    if-ge v3, v2, :cond_1

    .line 12
    aget-object v4, v1, v3

    .line 14
    if-nez v4, :cond_0

    .line 16
    const/4 v4, 0x0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    invoke-virtual {v4}, Landroidx/media3/common/b$d;->b()Landroid/os/Bundle;

    .line 21
    move-result-object v4

    .line 22
    :goto_1
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 25
    add-int/lit8 v3, v3, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    return-object v0
.end method

.method private static n(Ljava/util/List;)[Landroidx/media3/common/b$d;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/os/Bundle;",
            ">;)[",
            "Landroidx/media3/common/b$d;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    new-array v0, v0, [Landroidx/media3/common/b$d;

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 11
    move-result v2

    .line 12
    if-ge v1, v2, :cond_1

    .line 14
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Landroid/os/Bundle;

    .line 20
    if-nez v2, :cond_0

    .line 22
    const/4 v2, 0x0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    invoke-static {v2}, Landroidx/media3/common/b$d;->a(Landroid/os/Bundle;)Landroidx/media3/common/b$d;

    .line 27
    move-result-object v2

    .line 28
    :goto_1
    aput-object v2, v0, v1

    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    return-object v0
.end method


# virtual methods
.method public A(Landroid/net/Uri;I)Landroidx/media3/common/b$b;
    .locals 0
    .param p2    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Landroidx/annotation/j;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/common/z0;->d(Landroid/net/Uri;)Landroidx/media3/common/z0;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/media3/common/b$b;->x(Landroidx/media3/common/z0;I)Landroidx/media3/common/b$b;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public B()Landroidx/media3/common/b$b;
    .locals 15
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/b$b;->b:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    return-object p0

    .line 7
    :cond_0
    iget-object v0, p0, Landroidx/media3/common/b$b;->f:[I

    .line 9
    array-length v4, v0

    .line 10
    invoke-static {v0, v4}, Ljava/util/Arrays;->copyOf([II)[I

    .line 13
    move-result-object v6

    .line 14
    const/4 v0, 0x0

    .line 15
    move v1, v0

    .line 16
    :goto_0
    if-ge v1, v4, :cond_4

    .line 18
    aget v2, v6, v1

    .line 20
    const/4 v3, 0x3

    .line 21
    if-eq v2, v3, :cond_1

    .line 23
    const/4 v3, 0x2

    .line 24
    if-eq v2, v3, :cond_1

    .line 26
    const/4 v3, 0x4

    .line 27
    if-ne v2, v3, :cond_3

    .line 29
    :cond_1
    iget-object v2, p0, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 31
    aget-object v2, v2, v1

    .line 33
    if-nez v2, :cond_2

    .line 35
    move v2, v0

    .line 36
    goto :goto_1

    .line 37
    :cond_2
    const/4 v2, 0x1

    .line 38
    :goto_1
    aput v2, v6, v1

    .line 40
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_4
    new-instance v1, Landroidx/media3/common/b$b;

    .line 45
    iget-wide v2, p0, Landroidx/media3/common/b$b;->a:J

    .line 47
    iget v5, p0, Landroidx/media3/common/b$b;->c:I

    .line 49
    iget-object v7, p0, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 51
    iget-object v8, p0, Landroidx/media3/common/b$b;->g:[J

    .line 53
    iget-wide v9, p0, Landroidx/media3/common/b$b;->j:J

    .line 55
    iget-boolean v11, p0, Landroidx/media3/common/b$b;->k:Z

    .line 57
    iget-object v12, p0, Landroidx/media3/common/b$b;->h:[Ljava/lang/String;

    .line 59
    iget-object v13, p0, Landroidx/media3/common/b$b;->i:[Landroidx/media3/common/b$d;

    .line 61
    iget-boolean v14, p0, Landroidx/media3/common/b$b;->l:Z

    .line 63
    invoke-direct/range {v1 .. v14}, Landroidx/media3/common/b$b;-><init>(JII[I[Landroidx/media3/common/z0;[JJZ[Ljava/lang/String;[Landroidx/media3/common/b$d;Z)V

    .line 66
    return-object v1
.end method

.method public C()Landroidx/media3/common/b$b;
    .locals 18
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget v1, v0, Landroidx/media3/common/b$b;->b:I

    .line 5
    const/4 v2, -0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-ne v1, v2, :cond_0

    .line 9
    new-instance v4, Landroidx/media3/common/b$b;

    .line 11
    iget-wide v5, v0, Landroidx/media3/common/b$b;->a:J

    .line 13
    iget v8, v0, Landroidx/media3/common/b$b;->c:I

    .line 15
    new-array v9, v3, [I

    .line 17
    new-array v10, v3, [Landroidx/media3/common/z0;

    .line 19
    new-array v11, v3, [J

    .line 21
    iget-wide v12, v0, Landroidx/media3/common/b$b;->j:J

    .line 23
    iget-boolean v14, v0, Landroidx/media3/common/b$b;->k:Z

    .line 25
    iget-object v15, v0, Landroidx/media3/common/b$b;->h:[Ljava/lang/String;

    .line 27
    iget-object v1, v0, Landroidx/media3/common/b$b;->i:[Landroidx/media3/common/b$d;

    .line 29
    iget-boolean v2, v0, Landroidx/media3/common/b$b;->l:Z

    .line 31
    const/4 v7, 0x0

    .line 32
    move-object/from16 v16, v1

    .line 34
    move/from16 v17, v2

    .line 36
    invoke-direct/range {v4 .. v17}, Landroidx/media3/common/b$b;-><init>(JII[I[Landroidx/media3/common/z0;[JJZ[Ljava/lang/String;[Landroidx/media3/common/b$d;Z)V

    .line 39
    return-object v4

    .line 40
    :cond_0
    iget-object v1, v0, Landroidx/media3/common/b$b;->f:[I

    .line 42
    array-length v7, v1

    .line 43
    invoke-static {v1, v7}, Ljava/util/Arrays;->copyOf([II)[I

    .line 46
    move-result-object v9

    .line 47
    :goto_0
    if-ge v3, v7, :cond_3

    .line 49
    aget v1, v9, v3

    .line 51
    const/4 v2, 0x1

    .line 52
    if-eq v1, v2, :cond_1

    .line 54
    if-nez v1, :cond_2

    .line 56
    :cond_1
    const/4 v1, 0x2

    .line 57
    aput v1, v9, v3

    .line 59
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_3
    new-instance v4, Landroidx/media3/common/b$b;

    .line 64
    iget-wide v5, v0, Landroidx/media3/common/b$b;->a:J

    .line 66
    iget v8, v0, Landroidx/media3/common/b$b;->c:I

    .line 68
    iget-object v10, v0, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 70
    iget-object v11, v0, Landroidx/media3/common/b$b;->g:[J

    .line 72
    iget-wide v12, v0, Landroidx/media3/common/b$b;->j:J

    .line 74
    iget-boolean v14, v0, Landroidx/media3/common/b$b;->k:Z

    .line 76
    iget-object v15, v0, Landroidx/media3/common/b$b;->h:[Ljava/lang/String;

    .line 78
    iget-object v1, v0, Landroidx/media3/common/b$b;->i:[Landroidx/media3/common/b$d;

    .line 80
    iget-boolean v2, v0, Landroidx/media3/common/b$b;->l:Z

    .line 82
    move-object/from16 v16, v1

    .line 84
    move/from16 v17, v2

    .line 86
    invoke-direct/range {v4 .. v17}, Landroidx/media3/common/b$b;-><init>(JII[I[Landroidx/media3/common/z0;[JJZ[Ljava/lang/String;[Landroidx/media3/common/b$d;Z)V

    .line 89
    return-object v4
.end method

.method public D(J)Landroidx/media3/common/b$b;
    .locals 14
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/b$b;

    .line 3
    iget-wide v1, p0, Landroidx/media3/common/b$b;->a:J

    .line 5
    iget v3, p0, Landroidx/media3/common/b$b;->b:I

    .line 7
    iget v4, p0, Landroidx/media3/common/b$b;->c:I

    .line 9
    iget-object v5, p0, Landroidx/media3/common/b$b;->f:[I

    .line 11
    iget-object v6, p0, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 13
    iget-object v7, p0, Landroidx/media3/common/b$b;->g:[J

    .line 15
    iget-boolean v10, p0, Landroidx/media3/common/b$b;->k:Z

    .line 17
    iget-object v11, p0, Landroidx/media3/common/b$b;->h:[Ljava/lang/String;

    .line 19
    iget-object v12, p0, Landroidx/media3/common/b$b;->i:[Landroidx/media3/common/b$d;

    .line 21
    iget-boolean v13, p0, Landroidx/media3/common/b$b;->l:Z

    .line 23
    move-wide v8, p1

    .line 24
    invoke-direct/range {v0 .. v13}, Landroidx/media3/common/b$b;-><init>(JII[I[Landroidx/media3/common/z0;[JJZ[Ljava/lang/String;[Landroidx/media3/common/b$d;Z)V

    .line 27
    return-object v0
.end method

.method public F(Z)Landroidx/media3/common/b$b;
    .locals 14
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/b$b;

    .line 3
    iget-wide v1, p0, Landroidx/media3/common/b$b;->a:J

    .line 5
    iget v3, p0, Landroidx/media3/common/b$b;->b:I

    .line 7
    iget v4, p0, Landroidx/media3/common/b$b;->c:I

    .line 9
    iget-object v5, p0, Landroidx/media3/common/b$b;->f:[I

    .line 11
    iget-object v6, p0, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 13
    iget-object v7, p0, Landroidx/media3/common/b$b;->g:[J

    .line 15
    iget-wide v8, p0, Landroidx/media3/common/b$b;->j:J

    .line 17
    iget-object v11, p0, Landroidx/media3/common/b$b;->h:[Ljava/lang/String;

    .line 19
    iget-object v12, p0, Landroidx/media3/common/b$b;->i:[Landroidx/media3/common/b$d;

    .line 21
    iget-boolean v13, p0, Landroidx/media3/common/b$b;->l:Z

    .line 23
    move v10, p1

    .line 24
    invoke-direct/range {v0 .. v13}, Landroidx/media3/common/b$b;-><init>(JII[I[Landroidx/media3/common/z0;[JJZ[Ljava/lang/String;[Landroidx/media3/common/b$d;Z)V

    .line 27
    return-object v0
.end method

.method public G()Landroidx/media3/common/b$b;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/media3/common/b$b;->f:[I

    .line 5
    array-length v2, v1

    .line 6
    add-int/lit8 v6, v2, -0x1

    .line 8
    invoke-static {v1, v6}, Ljava/util/Arrays;->copyOf([II)[I

    .line 11
    move-result-object v8

    .line 12
    iget-object v1, v0, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 14
    invoke-static {v1, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 17
    move-result-object v1

    .line 18
    move-object v9, v1

    .line 19
    check-cast v9, [Landroidx/media3/common/z0;

    .line 21
    iget-object v1, v0, Landroidx/media3/common/b$b;->g:[J

    .line 23
    array-length v2, v1

    .line 24
    if-le v2, v6, :cond_0

    .line 26
    invoke-static {v1, v6}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 29
    move-result-object v1

    .line 30
    :cond_0
    move-object v10, v1

    .line 31
    iget-object v1, v0, Landroidx/media3/common/b$b;->h:[Ljava/lang/String;

    .line 33
    invoke-static {v1, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 36
    move-result-object v1

    .line 37
    move-object v14, v1

    .line 38
    check-cast v14, [Ljava/lang/String;

    .line 40
    iget-object v1, v0, Landroidx/media3/common/b$b;->i:[Landroidx/media3/common/b$d;

    .line 42
    invoke-static {v1, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 45
    move-result-object v1

    .line 46
    move-object v15, v1

    .line 47
    check-cast v15, [Landroidx/media3/common/b$d;

    .line 49
    new-instance v3, Landroidx/media3/common/b$b;

    .line 51
    iget-wide v4, v0, Landroidx/media3/common/b$b;->a:J

    .line 53
    iget v7, v0, Landroidx/media3/common/b$b;->c:I

    .line 55
    invoke-static {v10}, Landroidx/media3/common/util/r1;->F2([J)J

    .line 58
    move-result-wide v11

    .line 59
    iget-boolean v13, v0, Landroidx/media3/common/b$b;->k:Z

    .line 61
    iget-boolean v1, v0, Landroidx/media3/common/b$b;->l:Z

    .line 63
    move/from16 v16, v1

    .line 65
    invoke-direct/range {v3 .. v16}, Landroidx/media3/common/b$b;-><init>(JII[I[Landroidx/media3/common/z0;[JJZ[Ljava/lang/String;[Landroidx/media3/common/b$d;Z)V

    .line 68
    return-object v3
.end method

.method public H(I)Landroidx/media3/common/b$b;
    .locals 14

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/b$b;

    .line 3
    iget-wide v1, p0, Landroidx/media3/common/b$b;->a:J

    .line 5
    iget v3, p0, Landroidx/media3/common/b$b;->b:I

    .line 7
    iget-object v5, p0, Landroidx/media3/common/b$b;->f:[I

    .line 9
    iget-object v6, p0, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 11
    iget-object v7, p0, Landroidx/media3/common/b$b;->g:[J

    .line 13
    iget-wide v8, p0, Landroidx/media3/common/b$b;->j:J

    .line 15
    iget-boolean v10, p0, Landroidx/media3/common/b$b;->k:Z

    .line 17
    iget-object v11, p0, Landroidx/media3/common/b$b;->h:[Ljava/lang/String;

    .line 19
    iget-object v12, p0, Landroidx/media3/common/b$b;->i:[Landroidx/media3/common/b$d;

    .line 21
    iget-boolean v13, p0, Landroidx/media3/common/b$b;->l:Z

    .line 23
    move v4, p1

    .line 24
    invoke-direct/range {v0 .. v13}, Landroidx/media3/common/b$b;-><init>(JII[I[Landroidx/media3/common/z0;[JJZ[Ljava/lang/String;[Landroidx/media3/common/b$d;Z)V

    .line 27
    return-object v0
.end method

.method public I(J)Landroidx/media3/common/b$b;
    .locals 14
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/b$b;

    .line 3
    iget v3, p0, Landroidx/media3/common/b$b;->b:I

    .line 5
    iget v4, p0, Landroidx/media3/common/b$b;->c:I

    .line 7
    iget-object v5, p0, Landroidx/media3/common/b$b;->f:[I

    .line 9
    iget-object v6, p0, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 11
    iget-object v7, p0, Landroidx/media3/common/b$b;->g:[J

    .line 13
    iget-wide v8, p0, Landroidx/media3/common/b$b;->j:J

    .line 15
    iget-boolean v10, p0, Landroidx/media3/common/b$b;->k:Z

    .line 17
    iget-object v11, p0, Landroidx/media3/common/b$b;->h:[Ljava/lang/String;

    .line 19
    iget-object v12, p0, Landroidx/media3/common/b$b;->i:[Landroidx/media3/common/b$d;

    .line 21
    iget-boolean v13, p0, Landroidx/media3/common/b$b;->l:Z

    .line 23
    move-wide v1, p1

    .line 24
    invoke-direct/range {v0 .. v13}, Landroidx/media3/common/b$b;-><init>(JII[I[Landroidx/media3/common/z0;[JJZ[Ljava/lang/String;[Landroidx/media3/common/b$d;Z)V

    .line 27
    return-object v0
.end method

.method public b()Landroidx/media3/common/b$b;
    .locals 14

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/b$b;

    .line 3
    iget-wide v1, p0, Landroidx/media3/common/b$b;->a:J

    .line 5
    iget v3, p0, Landroidx/media3/common/b$b;->b:I

    .line 7
    iget v4, p0, Landroidx/media3/common/b$b;->c:I

    .line 9
    iget-object v5, p0, Landroidx/media3/common/b$b;->f:[I

    .line 11
    array-length v6, v5

    .line 12
    invoke-static {v5, v6}, Ljava/util/Arrays;->copyOf([II)[I

    .line 15
    move-result-object v5

    .line 16
    iget-object v6, p0, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 18
    array-length v7, v6

    .line 19
    invoke-static {v6, v7}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 22
    move-result-object v6

    .line 23
    check-cast v6, [Landroidx/media3/common/z0;

    .line 25
    iget-object v7, p0, Landroidx/media3/common/b$b;->g:[J

    .line 27
    array-length v8, v7

    .line 28
    invoke-static {v7, v8}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 31
    move-result-object v7

    .line 32
    iget-wide v8, p0, Landroidx/media3/common/b$b;->j:J

    .line 34
    iget-boolean v10, p0, Landroidx/media3/common/b$b;->k:Z

    .line 36
    iget-object v11, p0, Landroidx/media3/common/b$b;->h:[Ljava/lang/String;

    .line 38
    array-length v12, v11

    .line 39
    invoke-static {v11, v12}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 42
    move-result-object v11

    .line 43
    check-cast v11, [Ljava/lang/String;

    .line 45
    iget-object v12, p0, Landroidx/media3/common/b$b;->i:[Landroidx/media3/common/b$d;

    .line 47
    array-length v13, v12

    .line 48
    invoke-static {v12, v13}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 51
    move-result-object v12

    .line 52
    check-cast v12, [Landroidx/media3/common/b$d;

    .line 54
    iget-boolean v13, p0, Landroidx/media3/common/b$b;->l:Z

    .line 56
    invoke-direct/range {v0 .. v13}, Landroidx/media3/common/b$b;-><init>(JII[I[Landroidx/media3/common/z0;[JJZ[Ljava/lang/String;[Landroidx/media3/common/b$d;Z)V

    .line 59
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 6
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    move-result-object v2

    .line 12
    const-class v3, Landroidx/media3/common/b$b;

    .line 14
    if-eq v3, v2, :cond_1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    check-cast p1, Landroidx/media3/common/b$b;

    .line 19
    iget-wide v2, p0, Landroidx/media3/common/b$b;->a:J

    .line 21
    iget-wide v4, p1, Landroidx/media3/common/b$b;->a:J

    .line 23
    cmp-long v2, v2, v4

    .line 25
    if-nez v2, :cond_2

    .line 27
    iget v2, p0, Landroidx/media3/common/b$b;->b:I

    .line 29
    iget v3, p1, Landroidx/media3/common/b$b;->b:I

    .line 31
    if-ne v2, v3, :cond_2

    .line 33
    iget v2, p0, Landroidx/media3/common/b$b;->c:I

    .line 35
    iget v3, p1, Landroidx/media3/common/b$b;->c:I

    .line 37
    if-ne v2, v3, :cond_2

    .line 39
    iget-object v2, p0, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 41
    iget-object v3, p1, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 43
    invoke-static {v2, v3}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_2

    .line 49
    iget-object v2, p0, Landroidx/media3/common/b$b;->f:[I

    .line 51
    iget-object v3, p1, Landroidx/media3/common/b$b;->f:[I

    .line 53
    invoke-static {v2, v3}, Ljava/util/Arrays;->equals([I[I)Z

    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_2

    .line 59
    iget-object v2, p0, Landroidx/media3/common/b$b;->g:[J

    .line 61
    iget-object v3, p1, Landroidx/media3/common/b$b;->g:[J

    .line 63
    invoke-static {v2, v3}, Ljava/util/Arrays;->equals([J[J)Z

    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_2

    .line 69
    iget-wide v2, p0, Landroidx/media3/common/b$b;->j:J

    .line 71
    iget-wide v4, p1, Landroidx/media3/common/b$b;->j:J

    .line 73
    cmp-long v2, v2, v4

    .line 75
    if-nez v2, :cond_2

    .line 77
    iget-boolean v2, p0, Landroidx/media3/common/b$b;->k:Z

    .line 79
    iget-boolean v3, p1, Landroidx/media3/common/b$b;->k:Z

    .line 81
    if-ne v2, v3, :cond_2

    .line 83
    iget-object v2, p0, Landroidx/media3/common/b$b;->h:[Ljava/lang/String;

    .line 85
    iget-object v3, p1, Landroidx/media3/common/b$b;->h:[Ljava/lang/String;

    .line 87
    invoke-static {v2, v3}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 90
    move-result v2

    .line 91
    if-eqz v2, :cond_2

    .line 93
    iget-object v2, p0, Landroidx/media3/common/b$b;->i:[Landroidx/media3/common/b$d;

    .line 95
    iget-object v3, p1, Landroidx/media3/common/b$b;->i:[Landroidx/media3/common/b$d;

    .line 97
    invoke-static {v2, v3}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 100
    move-result v2

    .line 101
    if-eqz v2, :cond_2

    .line 103
    iget-boolean v2, p0, Landroidx/media3/common/b$b;->l:Z

    .line 105
    iget-boolean p1, p1, Landroidx/media3/common/b$b;->l:Z

    .line 107
    if-ne v2, p1, :cond_2

    .line 109
    return v0

    .line 110
    :cond_2
    :goto_0
    return v1
.end method

.method public h()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-virtual {p0, v0}, Landroidx/media3/common/b$b;->l(I)I

    .line 5
    move-result v0

    .line 6
    return v0
.end method

.method public hashCode()I
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/b$b;->b:I

    .line 3
    mul-int/lit8 v0, v0, 0x1f

    .line 5
    iget v1, p0, Landroidx/media3/common/b$b;->c:I

    .line 7
    add-int/2addr v0, v1

    .line 8
    mul-int/lit8 v0, v0, 0x1f

    .line 10
    iget-wide v1, p0, Landroidx/media3/common/b$b;->a:J

    .line 12
    const/16 v3, 0x20

    .line 14
    ushr-long v4, v1, v3

    .line 16
    xor-long/2addr v1, v4

    .line 17
    long-to-int v1, v1

    .line 18
    add-int/2addr v0, v1

    .line 19
    mul-int/lit8 v0, v0, 0x1f

    .line 21
    iget-object v1, p0, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 23
    invoke-static {v1}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 26
    move-result v1

    .line 27
    add-int/2addr v1, v0

    .line 28
    mul-int/lit8 v1, v1, 0x1f

    .line 30
    iget-object v0, p0, Landroidx/media3/common/b$b;->f:[I

    .line 32
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([I)I

    .line 35
    move-result v0

    .line 36
    add-int/2addr v0, v1

    .line 37
    mul-int/lit8 v0, v0, 0x1f

    .line 39
    iget-object v1, p0, Landroidx/media3/common/b$b;->g:[J

    .line 41
    invoke-static {v1}, Ljava/util/Arrays;->hashCode([J)I

    .line 44
    move-result v1

    .line 45
    add-int/2addr v1, v0

    .line 46
    mul-int/lit8 v1, v1, 0x1f

    .line 48
    iget-wide v4, p0, Landroidx/media3/common/b$b;->j:J

    .line 50
    ushr-long v2, v4, v3

    .line 52
    xor-long/2addr v2, v4

    .line 53
    long-to-int v0, v2

    .line 54
    add-int/2addr v1, v0

    .line 55
    mul-int/lit8 v1, v1, 0x1f

    .line 57
    iget-boolean v0, p0, Landroidx/media3/common/b$b;->k:Z

    .line 59
    add-int/2addr v1, v0

    .line 60
    mul-int/lit8 v1, v1, 0x1f

    .line 62
    iget-object v0, p0, Landroidx/media3/common/b$b;->h:[Ljava/lang/String;

    .line 64
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 67
    move-result v0

    .line 68
    add-int/2addr v1, v0

    .line 69
    mul-int/lit8 v1, v1, 0x1f

    .line 71
    iget-object v0, p0, Landroidx/media3/common/b$b;->i:[Landroidx/media3/common/b$d;

    .line 73
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 76
    move-result v0

    .line 77
    add-int/2addr v0, v1

    .line 78
    mul-int/lit8 v0, v0, 0x1f

    .line 80
    iget-boolean v1, p0, Landroidx/media3/common/b$b;->l:Z

    .line 82
    add-int/2addr v0, v1

    .line 83
    return v0
.end method

.method public i(Ljava/lang/String;)I
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/media3/common/b$b;->h:[Ljava/lang/String;

    .line 4
    array-length v2, v1

    .line 5
    if-ge v0, v2, :cond_1

    .line 7
    aget-object v1, v1, v0

    .line 9
    invoke-static {v1, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 15
    return v0

    .line 16
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 p1, -0x1

    .line 20
    return p1
.end method

.method public l(I)I
    .locals 3
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = -0x1L
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    add-int/2addr p1, v0

    .line 3
    :goto_0
    iget-object v1, p0, Landroidx/media3/common/b$b;->f:[I

    .line 5
    array-length v2, v1

    .line 6
    if-ge p1, v2, :cond_1

    .line 8
    iget-boolean v2, p0, Landroidx/media3/common/b$b;->k:Z

    .line 10
    if-nez v2, :cond_1

    .line 12
    aget v1, v1, p1

    .line 14
    if-eqz v1, :cond_1

    .line 16
    if-ne v1, v0, :cond_0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    :goto_1
    return p1
.end method

.method public o()Z
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/b$b;->b:I

    .line 3
    const/4 v1, -0x1

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    return v2

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    move v1, v0

    .line 10
    :goto_0
    iget v3, p0, Landroidx/media3/common/b$b;->b:I

    .line 12
    if-ge v1, v3, :cond_3

    .line 14
    iget-object v3, p0, Landroidx/media3/common/b$b;->f:[I

    .line 16
    aget v3, v3, v1

    .line 18
    if-eqz v3, :cond_2

    .line 20
    if-ne v3, v2, :cond_1

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_2
    :goto_1
    return v2

    .line 27
    :cond_3
    return v0
.end method

.method public p()Z
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/common/b$b;->l:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-wide v0, p0, Landroidx/media3/common/b$b;->a:J

    .line 7
    const-wide/high16 v2, -0x8000000000000000L

    .line 9
    cmp-long v0, v0, v2

    .line 11
    if-nez v0, :cond_0

    .line 13
    iget v0, p0, Landroidx/media3/common/b$b;->b:I

    .line 15
    const/4 v1, -0x1

    .line 16
    if-ne v0, v1, :cond_0

    .line 18
    const/4 v0, 0x1

    .line 19
    return v0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    return v0
.end method

.method public q(Z)Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/common/b$b;->k:Z

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    invoke-virtual {p0}, Landroidx/media3/common/b$b;->p()Z

    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method public r()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/b$b;->b:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 6
    invoke-virtual {p0, v1}, Landroidx/media3/common/b$b;->l(I)I

    .line 9
    move-result v0

    .line 10
    iget v1, p0, Landroidx/media3/common/b$b;->b:I

    .line 12
    if-ge v0, v1, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0

    .line 17
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 18
    return v0
.end method

.method public s()Landroid/os/Bundle;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x9

    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/common/b$b;->t(I)Landroid/os/Bundle;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public t(I)Landroid/os/Bundle;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 6
    sget-object v1, Landroidx/media3/common/b$b;->m:Ljava/lang/String;

    .line 8
    iget-wide v2, p0, Landroidx/media3/common/b$b;->a:J

    .line 10
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 13
    sget-object v1, Landroidx/media3/common/b$b;->n:Ljava/lang/String;

    .line 15
    iget v2, p0, Landroidx/media3/common/b$b;->b:I

    .line 17
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 20
    sget-object v1, Landroidx/media3/common/b$b;->t:Ljava/lang/String;

    .line 22
    iget v2, p0, Landroidx/media3/common/b$b;->c:I

    .line 24
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 27
    sget-object v1, Landroidx/media3/common/b$b;->o:Ljava/lang/String;

    .line 29
    new-instance v2, Ljava/util/ArrayList;

    .line 31
    iget-object v3, p0, Landroidx/media3/common/b$b;->d:[Landroid/net/Uri;

    .line 33
    invoke-static {v3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 36
    move-result-object v3

    .line 37
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 40
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 43
    sget-object v1, Landroidx/media3/common/b$b;->u:Ljava/lang/String;

    .line 45
    invoke-direct {p0, p1}, Landroidx/media3/common/b$b;->j(I)Ljava/util/ArrayList;

    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {v0, v1, p1}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 52
    sget-object p1, Landroidx/media3/common/b$b;->p:Ljava/lang/String;

    .line 54
    iget-object v1, p0, Landroidx/media3/common/b$b;->f:[I

    .line 56
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putIntArray(Ljava/lang/String;[I)V

    .line 59
    sget-object p1, Landroidx/media3/common/b$b;->q:Ljava/lang/String;

    .line 61
    iget-object v1, p0, Landroidx/media3/common/b$b;->g:[J

    .line 63
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putLongArray(Ljava/lang/String;[J)V

    .line 66
    sget-object p1, Landroidx/media3/common/b$b;->r:Ljava/lang/String;

    .line 68
    iget-wide v1, p0, Landroidx/media3/common/b$b;->j:J

    .line 70
    invoke-virtual {v0, p1, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 73
    sget-object p1, Landroidx/media3/common/b$b;->s:Ljava/lang/String;

    .line 75
    iget-boolean v1, p0, Landroidx/media3/common/b$b;->k:Z

    .line 77
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 80
    sget-object p1, Landroidx/media3/common/b$b;->v:Ljava/lang/String;

    .line 82
    new-instance v1, Ljava/util/ArrayList;

    .line 84
    iget-object v2, p0, Landroidx/media3/common/b$b;->h:[Ljava/lang/String;

    .line 86
    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 89
    move-result-object v2

    .line 90
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 93
    invoke-virtual {v0, p1, v1}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 96
    sget-object p1, Landroidx/media3/common/b$b;->x:Ljava/lang/String;

    .line 98
    invoke-direct {p0}, Landroidx/media3/common/b$b;->m()Ljava/util/ArrayList;

    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {v0, p1, v1}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 105
    sget-object p1, Landroidx/media3/common/b$b;->w:Ljava/lang/String;

    .line 107
    iget-boolean v1, p0, Landroidx/media3/common/b$b;->l:Z

    .line 109
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 112
    return-object v0
.end method

.method public u(I)Landroidx/media3/common/b$b;
    .locals 14
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    move v3, p1

    .line 2
    iget-object v0, p0, Landroidx/media3/common/b$b;->f:[I

    .line 4
    invoke-static {v0, p1}, Landroidx/media3/common/b$b;->e([II)[I

    .line 7
    move-result-object v5

    .line 8
    iget-object v0, p0, Landroidx/media3/common/b$b;->g:[J

    .line 10
    invoke-static {v0, p1}, Landroidx/media3/common/b$b;->c([JI)[J

    .line 13
    move-result-object v7

    .line 14
    iget-object v0, p0, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 16
    invoke-static {v0, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    move-object v6, v0

    .line 21
    check-cast v6, [Landroidx/media3/common/z0;

    .line 23
    iget-object v0, p0, Landroidx/media3/common/b$b;->h:[Ljava/lang/String;

    .line 25
    invoke-static {v0, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 28
    move-result-object v0

    .line 29
    move-object v11, v0

    .line 30
    check-cast v11, [Ljava/lang/String;

    .line 32
    iget-object v0, p0, Landroidx/media3/common/b$b;->i:[Landroidx/media3/common/b$d;

    .line 34
    invoke-static {v0, p1}, Landroidx/media3/common/b$b;->d([Landroidx/media3/common/b$d;I)[Landroidx/media3/common/b$d;

    .line 37
    move-result-object v12

    .line 38
    new-instance v0, Landroidx/media3/common/b$b;

    .line 40
    iget-wide v1, p0, Landroidx/media3/common/b$b;->a:J

    .line 42
    iget v4, p0, Landroidx/media3/common/b$b;->c:I

    .line 44
    iget-wide v8, p0, Landroidx/media3/common/b$b;->j:J

    .line 46
    iget-boolean v10, p0, Landroidx/media3/common/b$b;->k:Z

    .line 48
    iget-boolean v13, p0, Landroidx/media3/common/b$b;->l:Z

    .line 50
    invoke-direct/range {v0 .. v13}, Landroidx/media3/common/b$b;-><init>(JII[I[Landroidx/media3/common/z0;[JJZ[Ljava/lang/String;[Landroidx/media3/common/b$d;Z)V

    .line 53
    return-object v0
.end method

.method public v([J)Landroidx/media3/common/b$b;
    .locals 14
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    iget-object v1, p0, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 4
    array-length v2, v1

    .line 5
    if-ge v0, v2, :cond_1

    .line 7
    array-length v0, v1

    .line 8
    invoke-static {p1, v0}, Landroidx/media3/common/b$b;->c([JI)[J

    .line 11
    move-result-object p1

    .line 12
    :cond_0
    :goto_0
    move-object v7, p1

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    iget v0, p0, Landroidx/media3/common/b$b;->b:I

    .line 16
    const/4 v2, -0x1

    .line 17
    if-eq v0, v2, :cond_0

    .line 19
    array-length v0, p1

    .line 20
    array-length v2, v1

    .line 21
    if-le v0, v2, :cond_0

    .line 23
    array-length v0, v1

    .line 24
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 27
    move-result-object p1

    .line 28
    goto :goto_0

    .line 29
    :goto_1
    new-instance v0, Landroidx/media3/common/b$b;

    .line 31
    iget-wide v1, p0, Landroidx/media3/common/b$b;->a:J

    .line 33
    iget v3, p0, Landroidx/media3/common/b$b;->b:I

    .line 35
    iget v4, p0, Landroidx/media3/common/b$b;->c:I

    .line 37
    iget-object v5, p0, Landroidx/media3/common/b$b;->f:[I

    .line 39
    iget-object v6, p0, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 41
    iget-wide v8, p0, Landroidx/media3/common/b$b;->j:J

    .line 43
    iget-boolean v10, p0, Landroidx/media3/common/b$b;->k:Z

    .line 45
    iget-object v11, p0, Landroidx/media3/common/b$b;->h:[Ljava/lang/String;

    .line 47
    iget-object v12, p0, Landroidx/media3/common/b$b;->i:[Landroidx/media3/common/b$d;

    .line 49
    iget-boolean v13, p0, Landroidx/media3/common/b$b;->l:Z

    .line 51
    invoke-direct/range {v0 .. v13}, Landroidx/media3/common/b$b;-><init>(JII[I[Landroidx/media3/common/z0;[JJZ[Ljava/lang/String;[Landroidx/media3/common/b$d;Z)V

    .line 54
    return-object v0
.end method

.method public w(Ljava/lang/String;I)Landroidx/media3/common/b$b;
    .locals 17
    .param p2    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/media3/common/b$b;->f:[I

    .line 5
    add-int/lit8 v2, p2, 0x1

    .line 7
    invoke-static {v1, v2}, Landroidx/media3/common/b$b;->e([II)[I

    .line 10
    move-result-object v8

    .line 11
    iget-object v1, v0, Landroidx/media3/common/b$b;->g:[J

    .line 13
    array-length v2, v1

    .line 14
    array-length v3, v8

    .line 15
    if-ne v2, v3, :cond_0

    .line 17
    :goto_0
    move-object v10, v1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    array-length v2, v8

    .line 20
    invoke-static {v1, v2}, Landroidx/media3/common/b$b;->c([JI)[J

    .line 23
    move-result-object v1

    .line 24
    goto :goto_0

    .line 25
    :goto_1
    iget-object v1, v0, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 27
    array-length v2, v1

    .line 28
    array-length v3, v8

    .line 29
    if-ne v2, v3, :cond_1

    .line 31
    :goto_2
    move-object v9, v1

    .line 32
    goto :goto_3

    .line 33
    :cond_1
    array-length v2, v8

    .line 34
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 37
    move-result-object v1

    .line 38
    check-cast v1, [Landroidx/media3/common/z0;

    .line 40
    goto :goto_2

    .line 41
    :goto_3
    iget-object v1, v0, Landroidx/media3/common/b$b;->h:[Ljava/lang/String;

    .line 43
    array-length v2, v8

    .line 44
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 47
    move-result-object v1

    .line 48
    move-object v14, v1

    .line 49
    check-cast v14, [Ljava/lang/String;

    .line 51
    aput-object p1, v14, p2

    .line 53
    new-instance v3, Landroidx/media3/common/b$b;

    .line 55
    iget-wide v4, v0, Landroidx/media3/common/b$b;->a:J

    .line 57
    iget v6, v0, Landroidx/media3/common/b$b;->b:I

    .line 59
    iget v7, v0, Landroidx/media3/common/b$b;->c:I

    .line 61
    iget-wide v11, v0, Landroidx/media3/common/b$b;->j:J

    .line 63
    iget-boolean v13, v0, Landroidx/media3/common/b$b;->k:Z

    .line 65
    iget-object v15, v0, Landroidx/media3/common/b$b;->i:[Landroidx/media3/common/b$d;

    .line 67
    iget-boolean v1, v0, Landroidx/media3/common/b$b;->l:Z

    .line 69
    move/from16 v16, v1

    .line 71
    invoke-direct/range {v3 .. v16}, Landroidx/media3/common/b$b;-><init>(JII[I[Landroidx/media3/common/z0;[JJZ[Ljava/lang/String;[Landroidx/media3/common/b$d;Z)V

    .line 74
    return-object v3
.end method

.method public x(Landroidx/media3/common/z0;I)Landroidx/media3/common/b$b;
    .locals 17
    .param p2    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/media3/common/b$b;->f:[I

    .line 5
    add-int/lit8 v2, p2, 0x1

    .line 7
    invoke-static {v1, v2}, Landroidx/media3/common/b$b;->e([II)[I

    .line 10
    move-result-object v8

    .line 11
    iget-object v1, v0, Landroidx/media3/common/b$b;->g:[J

    .line 13
    array-length v2, v1

    .line 14
    array-length v3, v8

    .line 15
    if-ne v2, v3, :cond_0

    .line 17
    :goto_0
    move-object v10, v1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    array-length v2, v8

    .line 20
    invoke-static {v1, v2}, Landroidx/media3/common/b$b;->c([JI)[J

    .line 23
    move-result-object v1

    .line 24
    goto :goto_0

    .line 25
    :goto_1
    iget-object v1, v0, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 27
    array-length v2, v8

    .line 28
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 31
    move-result-object v1

    .line 32
    move-object v9, v1

    .line 33
    check-cast v9, [Landroidx/media3/common/z0;

    .line 35
    aput-object p1, v9, p2

    .line 37
    const/4 v1, 0x1

    .line 38
    aput v1, v8, p2

    .line 40
    iget-object v1, v0, Landroidx/media3/common/b$b;->h:[Ljava/lang/String;

    .line 42
    array-length v2, v1

    .line 43
    array-length v3, v8

    .line 44
    if-ne v2, v3, :cond_1

    .line 46
    :goto_2
    move-object v14, v1

    .line 47
    goto :goto_3

    .line 48
    :cond_1
    array-length v2, v8

    .line 49
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 52
    move-result-object v1

    .line 53
    check-cast v1, [Ljava/lang/String;

    .line 55
    goto :goto_2

    .line 56
    :goto_3
    iget-object v1, v0, Landroidx/media3/common/b$b;->i:[Landroidx/media3/common/b$d;

    .line 58
    array-length v2, v1

    .line 59
    array-length v3, v8

    .line 60
    if-ne v2, v3, :cond_2

    .line 62
    :goto_4
    move-object v15, v1

    .line 63
    goto :goto_5

    .line 64
    :cond_2
    array-length v2, v8

    .line 65
    invoke-static {v1, v2}, Landroidx/media3/common/b$b;->d([Landroidx/media3/common/b$d;I)[Landroidx/media3/common/b$d;

    .line 68
    move-result-object v1

    .line 69
    goto :goto_4

    .line 70
    :goto_5
    new-instance v3, Landroidx/media3/common/b$b;

    .line 72
    iget-wide v4, v0, Landroidx/media3/common/b$b;->a:J

    .line 74
    iget v6, v0, Landroidx/media3/common/b$b;->b:I

    .line 76
    iget v7, v0, Landroidx/media3/common/b$b;->c:I

    .line 78
    iget-wide v11, v0, Landroidx/media3/common/b$b;->j:J

    .line 80
    iget-boolean v13, v0, Landroidx/media3/common/b$b;->k:Z

    .line 82
    iget-boolean v1, v0, Landroidx/media3/common/b$b;->l:Z

    .line 84
    move/from16 v16, v1

    .line 86
    invoke-direct/range {v3 .. v16}, Landroidx/media3/common/b$b;-><init>(JII[I[Landroidx/media3/common/z0;[JJZ[Ljava/lang/String;[Landroidx/media3/common/b$d;Z)V

    .line 89
    return-object v3
.end method

.method public y(Landroidx/media3/common/b$d;I)Landroidx/media3/common/b$b;
    .locals 17
    .param p2    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/media3/common/b$b;->f:[I

    .line 5
    add-int/lit8 v2, p2, 0x1

    .line 7
    invoke-static {v1, v2}, Landroidx/media3/common/b$b;->e([II)[I

    .line 10
    move-result-object v8

    .line 11
    iget-object v1, v0, Landroidx/media3/common/b$b;->g:[J

    .line 13
    array-length v2, v1

    .line 14
    array-length v3, v8

    .line 15
    if-ne v2, v3, :cond_0

    .line 17
    :goto_0
    move-object v10, v1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    array-length v2, v8

    .line 20
    invoke-static {v1, v2}, Landroidx/media3/common/b$b;->c([JI)[J

    .line 23
    move-result-object v1

    .line 24
    goto :goto_0

    .line 25
    :goto_1
    iget-object v1, v0, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 27
    array-length v2, v1

    .line 28
    array-length v3, v8

    .line 29
    if-ne v2, v3, :cond_1

    .line 31
    :goto_2
    move-object v9, v1

    .line 32
    goto :goto_3

    .line 33
    :cond_1
    array-length v2, v8

    .line 34
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 37
    move-result-object v1

    .line 38
    check-cast v1, [Landroidx/media3/common/z0;

    .line 40
    goto :goto_2

    .line 41
    :goto_3
    iget-object v1, v0, Landroidx/media3/common/b$b;->h:[Ljava/lang/String;

    .line 43
    array-length v2, v1

    .line 44
    array-length v3, v8

    .line 45
    if-ne v2, v3, :cond_2

    .line 47
    :goto_4
    move-object v14, v1

    .line 48
    goto :goto_5

    .line 49
    :cond_2
    array-length v2, v8

    .line 50
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 53
    move-result-object v1

    .line 54
    check-cast v1, [Ljava/lang/String;

    .line 56
    goto :goto_4

    .line 57
    :goto_5
    iget-object v1, v0, Landroidx/media3/common/b$b;->i:[Landroidx/media3/common/b$d;

    .line 59
    array-length v2, v8

    .line 60
    invoke-static {v1, v2}, Landroidx/media3/common/b$b;->d([Landroidx/media3/common/b$d;I)[Landroidx/media3/common/b$d;

    .line 63
    move-result-object v15

    .line 64
    aput-object p1, v15, p2

    .line 66
    new-instance v3, Landroidx/media3/common/b$b;

    .line 68
    iget-wide v4, v0, Landroidx/media3/common/b$b;->a:J

    .line 70
    iget v6, v0, Landroidx/media3/common/b$b;->b:I

    .line 72
    iget v7, v0, Landroidx/media3/common/b$b;->c:I

    .line 74
    iget-wide v11, v0, Landroidx/media3/common/b$b;->j:J

    .line 76
    iget-boolean v13, v0, Landroidx/media3/common/b$b;->k:Z

    .line 78
    iget-boolean v1, v0, Landroidx/media3/common/b$b;->l:Z

    .line 80
    move/from16 v16, v1

    .line 82
    invoke-direct/range {v3 .. v16}, Landroidx/media3/common/b$b;-><init>(JII[I[Landroidx/media3/common/z0;[JJZ[Ljava/lang/String;[Landroidx/media3/common/b$d;Z)V

    .line 85
    return-object v3
.end method

.method public z(II)Landroidx/media3/common/b$b;
    .locals 21
    .param p2    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p1

    .line 5
    move/from16 v2, p2

    .line 7
    iget v3, v0, Landroidx/media3/common/b$b;->b:I

    .line 9
    const/4 v4, -0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x1

    .line 12
    if-eq v3, v4, :cond_1

    .line 14
    if-ge v2, v3, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v3, v5

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    :goto_0
    move v3, v6

    .line 20
    :goto_1
    invoke-static {v3}, Lcom/google/common/base/j0;->d(Z)V

    .line 23
    iget-object v3, v0, Landroidx/media3/common/b$b;->f:[I

    .line 25
    add-int/lit8 v4, v2, 0x1

    .line 27
    invoke-static {v3, v4}, Landroidx/media3/common/b$b;->e([II)[I

    .line 30
    move-result-object v12

    .line 31
    aget v3, v12, v2

    .line 33
    if-eqz v3, :cond_2

    .line 35
    if-eq v3, v6, :cond_2

    .line 37
    if-ne v3, v1, :cond_3

    .line 39
    :cond_2
    move v5, v6

    .line 40
    :cond_3
    invoke-static {v5}, Lcom/google/common/base/j0;->d(Z)V

    .line 43
    iget-object v3, v0, Landroidx/media3/common/b$b;->g:[J

    .line 45
    array-length v4, v3

    .line 46
    array-length v5, v12

    .line 47
    if-ne v4, v5, :cond_4

    .line 49
    :goto_2
    move-object v14, v3

    .line 50
    goto :goto_3

    .line 51
    :cond_4
    array-length v4, v12

    .line 52
    invoke-static {v3, v4}, Landroidx/media3/common/b$b;->c([JI)[J

    .line 55
    move-result-object v3

    .line 56
    goto :goto_2

    .line 57
    :goto_3
    iget-object v3, v0, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 59
    array-length v4, v3

    .line 60
    array-length v5, v12

    .line 61
    if-ne v4, v5, :cond_5

    .line 63
    :goto_4
    move-object v13, v3

    .line 64
    goto :goto_5

    .line 65
    :cond_5
    array-length v4, v12

    .line 66
    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 69
    move-result-object v3

    .line 70
    check-cast v3, [Landroidx/media3/common/z0;

    .line 72
    goto :goto_4

    .line 73
    :goto_5
    iget-object v3, v0, Landroidx/media3/common/b$b;->h:[Ljava/lang/String;

    .line 75
    array-length v4, v3

    .line 76
    array-length v5, v12

    .line 77
    if-ne v4, v5, :cond_6

    .line 79
    :goto_6
    move-object/from16 v18, v3

    .line 81
    goto :goto_7

    .line 82
    :cond_6
    array-length v4, v12

    .line 83
    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 86
    move-result-object v3

    .line 87
    check-cast v3, [Ljava/lang/String;

    .line 89
    goto :goto_6

    .line 90
    :goto_7
    aput v1, v12, v2

    .line 92
    iget-object v1, v0, Landroidx/media3/common/b$b;->i:[Landroidx/media3/common/b$d;

    .line 94
    array-length v2, v1

    .line 95
    array-length v3, v12

    .line 96
    if-ne v2, v3, :cond_7

    .line 98
    :goto_8
    move-object/from16 v19, v1

    .line 100
    goto :goto_9

    .line 101
    :cond_7
    array-length v2, v12

    .line 102
    invoke-static {v1, v2}, Landroidx/media3/common/b$b;->d([Landroidx/media3/common/b$d;I)[Landroidx/media3/common/b$d;

    .line 105
    move-result-object v1

    .line 106
    goto :goto_8

    .line 107
    :goto_9
    new-instance v7, Landroidx/media3/common/b$b;

    .line 109
    iget-wide v8, v0, Landroidx/media3/common/b$b;->a:J

    .line 111
    iget v10, v0, Landroidx/media3/common/b$b;->b:I

    .line 113
    iget v11, v0, Landroidx/media3/common/b$b;->c:I

    .line 115
    iget-wide v1, v0, Landroidx/media3/common/b$b;->j:J

    .line 117
    iget-boolean v3, v0, Landroidx/media3/common/b$b;->k:Z

    .line 119
    iget-boolean v4, v0, Landroidx/media3/common/b$b;->l:Z

    .line 121
    move-wide v15, v1

    .line 122
    move/from16 v17, v3

    .line 124
    move/from16 v20, v4

    .line 126
    invoke-direct/range {v7 .. v20}, Landroidx/media3/common/b$b;-><init>(JII[I[Landroidx/media3/common/z0;[JJZ[Ljava/lang/String;[Landroidx/media3/common/b$d;Z)V

    .line 129
    return-object v7
.end method
