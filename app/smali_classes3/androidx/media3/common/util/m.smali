.class public final Landroidx/media3/common/util/m;
.super Ljava/lang/Object;
.source "CodecSpecificDataUtil.java"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "InlinedApi"
    }
.end annotation

.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field private static final A:I = 0x2

.field private static final B:I = 0x4

.field private static final C:I = 0x8

.field private static final D:I = 0x10

.field private static final E:I = 0x20

.field private static final F:I = 0x40

.field private static final G:I = 0x80

.field private static final H:I = 0x100

.field private static final I:I = 0x200

.field private static final J:I = 0x400

.field private static final K:I = 0x800

.field private static final L:I = 0x1000

.field private static final M:I = 0x2000

.field private static final N:I = 0x4000

.field private static final O:I = 0x8000

.field private static final P:I = 0x10000

.field private static final Q:I = 0x20000

.field private static final R:I = 0x40000

.field private static final S:I = 0x80000

.field private static final T:I = 0x100000

.field private static final U:I = 0x200000

.field private static final V:I = 0x400000

.field private static final W:Ljava/util/regex/Pattern;

.field private static final X:Ljava/lang/String;

.field private static final a:[B

.field private static final b:[Ljava/lang/String;

.field private static final c:I = 0x1

.field private static final d:I = 0x20

.field private static final e:I = 0xf

.field private static final f:I = 0x0

.field private static final g:I = 0x0

.field private static final h:I = 0x1f

.field private static final i:Ljava/lang/String;

.field private static final j:Ljava/lang/String;

.field private static final k:Ljava/lang/String;

.field private static final l:Ljava/lang/String;

.field private static final m:Ljava/lang/String;

.field private static final n:Ljava/lang/String;

.field private static final o:Ljava/lang/String;

.field private static final p:Ljava/lang/String;

.field private static final q:Ljava/lang/String;

.field private static final r:Ljava/lang/String;

.field private static final s:Ljava/lang/String;

.field private static final t:Ljava/lang/String;

.field private static final u:Ljava/lang/String;

.field private static final v:I = 0x1

.field private static final w:I = 0x2

.field private static final x:I = 0x4

.field private static final y:I = 0x1000

.field private static final z:I = 0x1


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    const-string v0, "s263"

    sput-object v0, Landroidx/media3/common/util/m;->i:Ljava/lang/String;

    const-string v0, "avc1"

    sput-object v0, Landroidx/media3/common/util/m;->j:Ljava/lang/String;

    const-string v0, "avc2"

    sput-object v0, Landroidx/media3/common/util/m;->k:Ljava/lang/String;

    const-string v0, "vp09"

    sput-object v0, Landroidx/media3/common/util/m;->l:Ljava/lang/String;

    const-string v0, "hev1"

    sput-object v0, Landroidx/media3/common/util/m;->m:Ljava/lang/String;

    const-string v0, "hvc1"

    sput-object v0, Landroidx/media3/common/util/m;->n:Ljava/lang/String;

    const-string v0, "vvc1"

    sput-object v0, Landroidx/media3/common/util/m;->o:Ljava/lang/String;

    const-string v0, "vvi1"

    sput-object v0, Landroidx/media3/common/util/m;->p:Ljava/lang/String;

    const-string v0, "av01"

    sput-object v0, Landroidx/media3/common/util/m;->q:Ljava/lang/String;

    const-string v0, "apv1"

    sput-object v0, Landroidx/media3/common/util/m;->r:Ljava/lang/String;

    const-string v0, "mp4a"

    sput-object v0, Landroidx/media3/common/util/m;->s:Ljava/lang/String;

    const-string v0, "ac-4"

    sput-object v0, Landroidx/media3/common/util/m;->t:Ljava/lang/String;

    const-string v0, "iamf"

    sput-object v0, Landroidx/media3/common/util/m;->u:Ljava/lang/String;

    const-string v0, "CodecSpecificDataUtil"

    sput-object v0, Landroidx/media3/common/util/m;->X:Ljava/lang/String;

    .line 1
    const/4 v0, 0x4

    .line 2
    new-array v0, v0, [B

    .line 4
    fill-array-data v0, :array_0

    .line 7
    sput-object v0, Landroidx/media3/common/util/m;->a:[B

    .line 9
    const-string v0, "B"

    .line 11
    const-string v1, "C"

    .line 13
    const-string v2, ""

    .line 15
    const-string v3, "A"

    .line 17
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Landroidx/media3/common/util/m;->b:[Ljava/lang/String;

    .line 23
    const-string v0, "^\\D?(\\d+)$"

    .line 25
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Landroidx/media3/common/util/m;->W:Ljava/util/regex/Pattern;

    .line 31
    return-void

    .line 4
    nop

    :array_0
    .array-data 1
        0x0t
        0x0t
        0x0t
        0x1t
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static A(Landroidx/media3/common/m0;)Ljava/lang/String;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 3
    const-string v1, "video/dolby-vision"

    .line 5
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 12
    return-object v1

    .line 13
    :cond_0
    invoke-static {p0}, Landroidx/media3/common/util/m;->z(Landroidx/media3/common/m0;)Landroid/util/Pair;

    .line 16
    move-result-object p0

    .line 17
    if-nez p0, :cond_1

    .line 19
    return-object v1

    .line 20
    :cond_1
    iget-object p0, p0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 22
    check-cast p0, Ljava/lang/Integer;

    .line 24
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 27
    move-result p0

    .line 28
    const/16 v0, 0x10

    .line 30
    if-eq p0, v0, :cond_4

    .line 32
    const/16 v0, 0x20

    .line 34
    if-eq p0, v0, :cond_4

    .line 36
    const/16 v0, 0x100

    .line 38
    if-eq p0, v0, :cond_4

    .line 40
    const/16 v0, 0x200

    .line 42
    if-eq p0, v0, :cond_3

    .line 44
    const/16 v0, 0x400

    .line 46
    if-eq p0, v0, :cond_2

    .line 48
    return-object v1

    .line 49
    :cond_2
    const-string p0, "video/av01"

    .line 51
    return-object p0

    .line 52
    :cond_3
    const-string p0, "video/avc"

    .line 54
    return-object p0

    .line 55
    :cond_4
    const-string p0, "video/hevc"

    .line 57
    return-object p0
.end method

.method private static B(Ljava/lang/String;[Ljava/lang/String;)Landroid/util/Pair;
    .locals 6
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x3

    .line 3
    const-string v2, "Ignoring malformed Dolby Vision codec string: "

    .line 5
    const/4 v3, 0x0

    .line 6
    const-string v4, "CodecSpecificDataUtil"

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    invoke-static {v2, p0, v4}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    return-object v3

    .line 14
    :cond_0
    sget-object v0, Landroidx/media3/common/util/m;->W:Ljava/util/regex/Pattern;

    .line 16
    const/4 v1, 0x1

    .line 17
    aget-object v5, p1, v1

    .line 19
    invoke-virtual {v0, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    .line 26
    move-result v5

    .line 27
    if-nez v5, :cond_1

    .line 29
    invoke-static {v2, p0, v4}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    return-object v3

    .line 33
    :cond_1
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 36
    move-result-object p0

    .line 37
    invoke-static {p0}, Landroidx/media3/common/util/m;->s(Ljava/lang/String;)Ljava/lang/Integer;

    .line 40
    move-result-object v0

    .line 41
    if-nez v0, :cond_2

    .line 43
    const-string p1, "Unknown Dolby Vision profile string: "

    .line 45
    invoke-static {p1, p0, v4}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    return-object v3

    .line 49
    :cond_2
    const/4 p0, 0x2

    .line 50
    aget-object p0, p1, p0

    .line 52
    invoke-static {p0}, Landroidx/media3/common/util/m;->r(Ljava/lang/String;)Ljava/lang/Integer;

    .line 55
    move-result-object p1

    .line 56
    if-nez p1, :cond_3

    .line 58
    const-string p1, "Unknown Dolby Vision level string: "

    .line 60
    invoke-static {p1, p0, v4}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    return-object v3

    .line 64
    :cond_3
    new-instance p0, Landroid/util/Pair;

    .line 66
    invoke-direct {p0, v0, p1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 69
    return-object p0
.end method

.method private static C(Ljava/lang/String;[Ljava/lang/String;)Landroid/util/Pair;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/util/Pair;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    move-result-object v2

    .line 8
    invoke-direct {v0, v2, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 11
    array-length v2, p1

    .line 12
    const/4 v3, 0x3

    .line 13
    const-string v4, "Ignoring malformed H263 codec string: "

    .line 15
    const-string v5, "CodecSpecificDataUtil"

    .line 17
    if-ge v2, v3, :cond_0

    .line 19
    invoke-static {v4, p0, v5}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    return-object v0

    .line 23
    :cond_0
    :try_start_0
    aget-object v1, p1, v1

    .line 25
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 28
    move-result v1

    .line 29
    const/4 v2, 0x2

    .line 30
    aget-object p1, p1, v2

    .line 32
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 35
    move-result p1

    .line 36
    new-instance v2, Landroid/util/Pair;

    .line 38
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    move-result-object v1

    .line 42
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    move-result-object p1

    .line 46
    invoke-direct {v2, v1, p1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    return-object v2

    .line 50
    :catch_0
    invoke-static {v4, p0, v5}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    return-object v0
.end method

.method public static D(Ljava/lang/String;[Ljava/lang/String;Landroidx/media3/common/a0;)Landroid/util/Pair;
    .locals 6
    .param p2    # Landroidx/media3/common/a0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            "Landroidx/media3/common/a0;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x4

    .line 3
    const-string v2, "Ignoring malformed HEVC codec string: "

    .line 5
    const/4 v3, 0x0

    .line 6
    const-string v4, "CodecSpecificDataUtil"

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    invoke-static {v2, p0, v4}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    return-object v3

    .line 14
    :cond_0
    sget-object v0, Landroidx/media3/common/util/m;->W:Ljava/util/regex/Pattern;

    .line 16
    const/4 v1, 0x1

    .line 17
    aget-object v5, p1, v1

    .line 19
    invoke-virtual {v0, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    .line 26
    move-result v5

    .line 27
    if-nez v5, :cond_1

    .line 29
    invoke-static {v2, p0, v4}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    return-object v3

    .line 33
    :cond_1
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 36
    move-result-object p0

    .line 37
    const-string v0, "1"

    .line 39
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_2

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    const-string v0, "2"

    .line 48
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    move-result v0

    .line 52
    const/4 v1, 0x6

    .line 53
    if-eqz v0, :cond_4

    .line 55
    if-eqz p2, :cond_3

    .line 57
    iget p0, p2, Landroidx/media3/common/a0;->c:I

    .line 59
    if-ne p0, v1, :cond_3

    .line 61
    const/16 v1, 0x1000

    .line 63
    goto :goto_0

    .line 64
    :cond_3
    const/4 v1, 0x2

    .line 65
    goto :goto_0

    .line 66
    :cond_4
    const-string p2, "6"

    .line 68
    invoke-virtual {p2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    move-result p2

    .line 72
    if-eqz p2, :cond_6

    .line 74
    :goto_0
    const/4 p0, 0x3

    .line 75
    aget-object p0, p1, p0

    .line 77
    invoke-static {p0}, Landroidx/media3/common/util/m;->K(Ljava/lang/String;)Ljava/lang/Integer;

    .line 80
    move-result-object p1

    .line 81
    if-nez p1, :cond_5

    .line 83
    const-string p1, "Unknown HEVC level string: "

    .line 85
    invoke-static {p1, p0, v4}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    return-object v3

    .line 89
    :cond_5
    new-instance p0, Landroid/util/Pair;

    .line 91
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 94
    move-result-object p2

    .line 95
    invoke-direct {p0, p2, p1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 98
    return-object p0

    .line 99
    :cond_6
    const-string p1, "Unknown HEVC profile string: "

    .line 101
    invoke-static {p1, p0, v4}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 104
    return-object v3
.end method

.method private static E(Ljava/lang/String;[Ljava/lang/String;)Landroid/util/Pair;
    .locals 10
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x3

    .line 4
    const/4 v3, 0x1

    .line 5
    array-length v4, p1

    .line 6
    const/4 v5, 0x0

    .line 7
    const-string v6, "CodecSpecificDataUtil"

    .line 9
    const/4 v7, 0x4

    .line 10
    if-ge v4, v7, :cond_0

    .line 12
    const-string p1, "Ignoring malformed IAMF codec string: "

    .line 14
    invoke-static {p1, p0, v6}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    return-object v5

    .line 18
    :cond_0
    :try_start_0
    aget-object p0, p1, v3

    .line 20
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 23
    move-result p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    add-int/lit8 p0, p0, 0x10

    .line 26
    shl-int p0, v3, p0

    .line 28
    aget-object v4, p1, v2

    .line 30
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    const/4 v8, -0x1

    .line 34
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 37
    move-result v9

    .line 38
    sparse-switch v9, :sswitch_data_0

    .line 41
    goto :goto_0

    .line 42
    :sswitch_0
    const-string v9, "mp4a"

    .line 44
    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    move-result v4

    .line 48
    if-nez v4, :cond_1

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    move v8, v2

    .line 52
    goto :goto_0

    .line 53
    :sswitch_1
    const-string v9, "ipcm"

    .line 55
    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    move-result v4

    .line 59
    if-nez v4, :cond_2

    .line 61
    goto :goto_0

    .line 62
    :cond_2
    move v8, v0

    .line 63
    goto :goto_0

    .line 64
    :sswitch_2
    const-string v9, "fLaC"

    .line 66
    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    move-result v4

    .line 70
    if-nez v4, :cond_3

    .line 72
    goto :goto_0

    .line 73
    :cond_3
    move v8, v3

    .line 74
    goto :goto_0

    .line 75
    :sswitch_3
    const-string v9, "Opus"

    .line 77
    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    move-result v4

    .line 81
    if-nez v4, :cond_4

    .line 83
    goto :goto_0

    .line 84
    :cond_4
    move v8, v1

    .line 85
    :goto_0
    packed-switch v8, :pswitch_data_0

    .line 88
    new-instance p0, Ljava/lang/StringBuilder;

    .line 90
    const-string v0, "Ignoring unknown codec identifier for IAMF auxiliary profile: "

    .line 92
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 95
    aget-object p1, p1, v2

    .line 97
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    move-result-object p0

    .line 104
    invoke-static {v6, p0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 107
    return-object v5

    .line 108
    :pswitch_0
    const/16 v0, 0x8

    .line 110
    goto :goto_1

    .line 111
    :pswitch_1
    move v0, v7

    .line 112
    goto :goto_1

    .line 113
    :pswitch_2
    move v0, v3

    .line 114
    :goto_1
    :pswitch_3
    new-instance p1, Landroid/util/Pair;

    .line 116
    const/high16 v2, 0x1000000

    .line 118
    or-int/2addr p0, v2

    .line 119
    or-int/2addr p0, v0

    .line 120
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 123
    move-result-object p0

    .line 124
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    move-result-object v0

    .line 128
    invoke-direct {p1, p0, v0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 131
    return-object p1

    .line 132
    :catch_0
    move-exception p0

    .line 133
    new-instance v0, Ljava/lang/StringBuilder;

    .line 135
    const-string v1, "Ignoring malformed primary profile in IAMF codec string: "

    .line 137
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 140
    aget-object p1, p1, v3

    .line 142
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 148
    move-result-object p1

    .line 149
    invoke-static {v6, p1, p0}, Landroidx/media3/common/util/c0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 152
    return-object v5

    .line 38
    :sswitch_data_0
    .sparse-switch
        0x259c5f -> :sswitch_3
        0x2f8728 -> :sswitch_2
        0x316bd1 -> :sswitch_1
        0x333790 -> :sswitch_0
    .end sparse-switch

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_3
    .end packed-switch
.end method

.method public static F(Landroidx/media3/common/m0;)[B
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/m0;->s:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    xor-int/2addr v0, v1

    .line 9
    const-string v2, "csd-0 must be present for Opus."

    .line 11
    invoke-static {v0, v2}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 14
    iget-object p0, p0, Landroidx/media3/common/m0;->s:Ljava/util/List;

    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object p0

    .line 21
    check-cast p0, [B

    .line 23
    array-length v2, p0

    .line 24
    const/16 v3, 0x8

    .line 26
    if-lt v2, v3, :cond_0

    .line 28
    move v2, v1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v2, v0

    .line 31
    :goto_0
    invoke-static {v2}, Lcom/google/common/base/j0;->d(Z)V

    .line 34
    new-instance v2, Landroidx/media3/common/util/s0;

    .line 36
    invoke-direct {v2, p0}, Landroidx/media3/common/util/s0;-><init>([B)V

    .line 39
    array-length v4, p0

    .line 40
    sget-object v5, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 42
    invoke-virtual {v2, v3, v5}, Landroidx/media3/common/util/s0;->S(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 45
    move-result-object v3

    .line 46
    const-string v5, "AOPUSHDR"

    .line 48
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    move-result v5

    .line 52
    if-eqz v5, :cond_3

    .line 54
    array-length v3, p0

    .line 55
    const/16 v4, 0x18

    .line 57
    if-lt v3, v4, :cond_1

    .line 59
    move v3, v1

    .line 60
    goto :goto_1

    .line 61
    :cond_1
    move v3, v0

    .line 62
    :goto_1
    invoke-static {v3}, Lcom/google/common/base/j0;->d(Z)V

    .line 65
    invoke-virtual {v2}, Landroidx/media3/common/util/s0;->H()J

    .line 68
    move-result-wide v2

    .line 69
    const/16 v4, 0x10

    .line 71
    int-to-long v5, v4

    .line 72
    add-long/2addr v5, v2

    .line 73
    array-length v7, p0

    .line 74
    int-to-long v7, v7

    .line 75
    cmp-long v5, v5, v7

    .line 77
    if-gtz v5, :cond_2

    .line 79
    goto :goto_2

    .line 80
    :cond_2
    move v1, v0

    .line 81
    :goto_2
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 84
    long-to-int v0, v2

    .line 85
    move v9, v4

    .line 86
    move v4, v0

    .line 87
    move v0, v9

    .line 88
    goto :goto_3

    .line 89
    :cond_3
    const-string v1, "OpusHead"

    .line 91
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    move-result v1

    .line 95
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 98
    :goto_3
    add-int/2addr v4, v0

    .line 99
    invoke-static {p0, v0, v4}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 102
    move-result-object p0

    .line 103
    return-object p0
.end method

.method public static G([B)Landroid/util/Pair;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B)",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/util/s0;

    .line 3
    invoke-direct {v0, p0}, Landroidx/media3/common/util/s0;-><init>([B)V

    .line 6
    const/4 v1, 0x0

    .line 7
    move v2, v1

    .line 8
    :goto_0
    add-int/lit8 v3, v2, 0x3

    .line 10
    array-length v4, p0

    .line 11
    const/4 v5, 0x2

    .line 12
    const/4 v6, 0x1

    .line 13
    if-ge v3, v4, :cond_2

    .line 15
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->X()I

    .line 18
    move-result v4

    .line 19
    if-ne v4, v6, :cond_1

    .line 21
    aget-byte v3, p0, v3

    .line 23
    and-int/lit16 v3, v3, 0xf0

    .line 25
    const/16 v4, 0x20

    .line 27
    if-eq v3, v4, :cond_0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    move v0, v6

    .line 31
    goto :goto_2

    .line 32
    :cond_1
    :goto_1
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->g()I

    .line 35
    move-result v3

    .line 36
    sub-int/2addr v3, v5

    .line 37
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 40
    add-int/lit8 v2, v2, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    move v0, v1

    .line 44
    :goto_2
    const-string v3, "Invalid input: VOL not found."

    .line 46
    invoke-static {v0, v3}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 49
    new-instance v0, Landroidx/media3/common/util/r0;

    .line 51
    array-length v3, p0

    .line 52
    invoke-direct {v0, p0, v3}, Landroidx/media3/common/util/r0;-><init>([BI)V

    .line 55
    const/4 p0, 0x4

    .line 56
    add-int/2addr v2, p0

    .line 57
    const/16 v3, 0x8

    .line 59
    mul-int/2addr v2, v3

    .line 60
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/r0;->s(I)V

    .line 63
    invoke-virtual {v0, v6}, Landroidx/media3/common/util/r0;->s(I)V

    .line 66
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/r0;->s(I)V

    .line 69
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 72
    move-result v2

    .line 73
    if-eqz v2, :cond_3

    .line 75
    invoke-virtual {v0, p0}, Landroidx/media3/common/util/r0;->s(I)V

    .line 78
    const/4 v2, 0x3

    .line 79
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/r0;->s(I)V

    .line 82
    :cond_3
    invoke-virtual {v0, p0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 85
    move-result p0

    .line 86
    const/16 v2, 0xf

    .line 88
    if-ne p0, v2, :cond_4

    .line 90
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/r0;->s(I)V

    .line 93
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/r0;->s(I)V

    .line 96
    :cond_4
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 99
    move-result p0

    .line 100
    if-eqz p0, :cond_5

    .line 102
    invoke-virtual {v0, v5}, Landroidx/media3/common/util/r0;->s(I)V

    .line 105
    invoke-virtual {v0, v6}, Landroidx/media3/common/util/r0;->s(I)V

    .line 108
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 111
    move-result p0

    .line 112
    if-eqz p0, :cond_5

    .line 114
    const/16 p0, 0x4f

    .line 116
    invoke-virtual {v0, p0}, Landroidx/media3/common/util/r0;->s(I)V

    .line 119
    :cond_5
    invoke-virtual {v0, v5}, Landroidx/media3/common/util/r0;->h(I)I

    .line 122
    move-result p0

    .line 123
    if-nez p0, :cond_6

    .line 125
    move p0, v6

    .line 126
    goto :goto_3

    .line 127
    :cond_6
    move p0, v1

    .line 128
    :goto_3
    const-string v2, "Only supports rectangular video object layer shape."

    .line 130
    invoke-static {p0, v2}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 133
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 136
    move-result p0

    .line 137
    invoke-static {p0}, Lcom/google/common/base/j0;->d(Z)V

    .line 140
    const/16 p0, 0x10

    .line 142
    invoke-virtual {v0, p0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 145
    move-result p0

    .line 146
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 149
    move-result v2

    .line 150
    invoke-static {v2}, Lcom/google/common/base/j0;->d(Z)V

    .line 153
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 156
    move-result v2

    .line 157
    if-eqz v2, :cond_9

    .line 159
    if-lez p0, :cond_7

    .line 161
    move v2, v6

    .line 162
    goto :goto_4

    .line 163
    :cond_7
    move v2, v1

    .line 164
    :goto_4
    invoke-static {v2}, Lcom/google/common/base/j0;->d(Z)V

    .line 167
    add-int/lit8 p0, p0, -0x1

    .line 169
    :goto_5
    if-lez p0, :cond_8

    .line 171
    add-int/lit8 v1, v1, 0x1

    .line 173
    shr-int/lit8 p0, p0, 0x1

    .line 175
    goto :goto_5

    .line 176
    :cond_8
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/r0;->s(I)V

    .line 179
    :cond_9
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 182
    move-result p0

    .line 183
    invoke-static {p0}, Lcom/google/common/base/j0;->d(Z)V

    .line 186
    const/16 p0, 0xd

    .line 188
    invoke-virtual {v0, p0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 191
    move-result v1

    .line 192
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 195
    move-result v2

    .line 196
    invoke-static {v2}, Lcom/google/common/base/j0;->d(Z)V

    .line 199
    invoke-virtual {v0, p0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 202
    move-result p0

    .line 203
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 206
    move-result v2

    .line 207
    invoke-static {v2}, Lcom/google/common/base/j0;->d(Z)V

    .line 210
    invoke-virtual {v0, v6}, Landroidx/media3/common/util/r0;->s(I)V

    .line 213
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 216
    move-result-object v0

    .line 217
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 220
    move-result-object p0

    .line 221
    invoke-static {v0, p0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 224
    move-result-object p0

    .line 225
    return-object p0
.end method

.method public static H(Landroidx/media3/common/m0;)Ljava/nio/ByteBuffer;
    .locals 9

    .prologue
    .line 1
    const/16 v0, 0x17

    .line 3
    iget-object v1, p0, Landroidx/media3/common/m0;->s:Ljava/util/List;

    .line 5
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x1

    .line 11
    if-le v1, v3, :cond_0

    .line 13
    move v1, v3

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v1, v2

    .line 16
    :goto_0
    const-string v4, "csd-0 and csd-1 must be present for Vorbis."

    .line 18
    invoke-static {v1, v4}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 21
    iget-object v1, p0, Landroidx/media3/common/m0;->s:Ljava/util/List;

    .line 23
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    move-result-object v1

    .line 27
    check-cast v1, [B

    .line 29
    iget-object p0, p0, Landroidx/media3/common/m0;->s:Ljava/util/List;

    .line 31
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    move-result-object p0

    .line 35
    check-cast p0, [B

    .line 37
    new-array v2, v0, [B

    .line 39
    fill-array-data v2, :array_0

    .line 42
    array-length v4, v1

    .line 43
    array-length v5, p0

    .line 44
    invoke-static {v4}, Landroidx/media3/common/util/m;->T(I)[B

    .line 47
    move-result-object v6

    .line 48
    invoke-static {v0}, Landroidx/media3/common/util/m;->T(I)[B

    .line 51
    move-result-object v7

    .line 52
    array-length v8, v6

    .line 53
    add-int/2addr v8, v3

    .line 54
    array-length v3, v7

    .line 55
    add-int/2addr v8, v3

    .line 56
    add-int/2addr v8, v4

    .line 57
    add-int/2addr v8, v0

    .line 58
    add-int/2addr v8, v5

    .line 59
    invoke-static {v8}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 62
    move-result-object v0

    .line 63
    const/4 v3, 0x2

    .line 64
    invoke-virtual {v0, v3}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 67
    invoke-virtual {v0, v6}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 70
    invoke-virtual {v0, v7}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 73
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 76
    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 79
    invoke-virtual {v0, p0}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 82
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 85
    return-object v0

    .line 39
    nop

    :array_0
    .array-data 1
        0x3t
        0x76t
        0x6ft
        0x72t
        0x62t
        0x69t
        0x73t
        0x7t
        0x0t
        0x0t
        0x0t
        0x61t
        0x6et
        0x64t
        0x72t
        0x6ft
        0x69t
        0x64t
        0x0t
        0x0t
        0x0t
        0x0t
        0x1t
    .end array-data
.end method

.method private static I(Ljava/lang/String;[Ljava/lang/String;)Landroid/util/Pair;
    .locals 5
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x3

    .line 3
    const-string v2, "Ignoring malformed VP9 codec string: "

    .line 5
    const/4 v3, 0x0

    .line 6
    const-string v4, "CodecSpecificDataUtil"

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    invoke-static {v2, p0, v4}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    return-object v3

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    :try_start_0
    aget-object v0, p1, v0

    .line 17
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x2

    .line 22
    aget-object p1, p1, v1

    .line 24
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 27
    move-result p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    invoke-static {v0}, Landroidx/media3/common/util/m;->R(I)I

    .line 31
    move-result p1

    .line 32
    const/4 v1, -0x1

    .line 33
    if-ne p1, v1, :cond_1

    .line 35
    const-string p0, "Unknown VP9 profile: "

    .line 37
    invoke-static {p0, v0, v4}, Landroidx/media3/common/audio/g;->a(Ljava/lang/String;ILjava/lang/String;)V

    .line 40
    return-object v3

    .line 41
    :cond_1
    invoke-static {p0}, Landroidx/media3/common/util/m;->Q(I)I

    .line 44
    move-result v0

    .line 45
    if-ne v0, v1, :cond_2

    .line 47
    const-string p1, "Unknown VP9 level: "

    .line 49
    invoke-static {p1, p0, v4}, Landroidx/media3/common/audio/g;->a(Ljava/lang/String;ILjava/lang/String;)V

    .line 52
    return-object v3

    .line 53
    :cond_2
    new-instance p0, Landroid/util/Pair;

    .line 55
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    move-result-object p1

    .line 59
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    move-result-object v0

    .line 63
    invoke-direct {p0, p1, v0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 66
    return-object p0

    .line 67
    :catch_0
    invoke-static {v2, p0, v4}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    return-object v3
.end method

.method private static J(Ljava/lang/String;[Ljava/lang/String;Landroidx/media3/common/a0;)Landroid/util/Pair;
    .locals 5
    .param p2    # Landroidx/media3/common/a0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            "Landroidx/media3/common/a0;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x3

    .line 3
    const-string v2, "Ignoring malformed VVC codec string: "

    .line 5
    const/4 v3, 0x0

    .line 6
    const-string v4, "CodecSpecificDataUtil"

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    invoke-static {v2, p0, v4}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    return-object v3

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    :try_start_0
    aget-object v1, p1, v0

    .line 17
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 20
    move-result p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    const/4 v1, 0x2

    .line 22
    if-ne p0, v0, :cond_3

    .line 24
    if-eqz p2, :cond_1

    .line 26
    iget p0, p2, Landroidx/media3/common/a0;->c:I

    .line 28
    const/4 v2, 0x6

    .line 29
    if-ne p0, v2, :cond_1

    .line 31
    const/16 v0, 0x1000

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    if-eqz p2, :cond_2

    .line 36
    iget p0, p2, Landroidx/media3/common/a0;->e:I

    .line 38
    const/16 p2, 0x8

    .line 40
    if-ne p0, p2, :cond_2

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    move v0, v1

    .line 44
    goto :goto_0

    .line 45
    :cond_3
    const/16 p2, 0x41

    .line 47
    if-ne p0, p2, :cond_5

    .line 49
    const/4 v0, 0x4

    .line 50
    :goto_0
    aget-object p0, p1, v1

    .line 52
    invoke-static {p0}, Landroidx/media3/common/util/m;->S(Ljava/lang/String;)Ljava/lang/Integer;

    .line 55
    move-result-object p1

    .line 56
    if-nez p1, :cond_4

    .line 58
    const-string p1, "Unknown VVC level string: "

    .line 60
    invoke-static {p1, p0, v4}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    return-object v3

    .line 64
    :cond_4
    new-instance p0, Landroid/util/Pair;

    .line 66
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    move-result-object p2

    .line 70
    invoke-direct {p0, p2, p1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 73
    return-object p0

    .line 74
    :cond_5
    new-instance p0, Ljava/lang/StringBuilder;

    .line 76
    const-string p2, "Unknown VVC profile IDC: "

    .line 78
    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 81
    aget-object p1, p1, v0

    .line 83
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    move-result-object p0

    .line 90
    invoke-static {v4, p0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 93
    return-object v3

    .line 94
    :catch_0
    invoke-static {v2, p0, v4}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    return-object v3
.end method

.method private static K(Ljava/lang/String;)Ljava/lang/Integer;
    .locals 8
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    const/16 v1, 0x8

    .line 5
    const/4 v2, 0x4

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    if-nez p0, :cond_0

    .line 11
    return-object v5

    .line 12
    :cond_0
    const/4 v6, -0x1

    .line 13
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 16
    move-result v7

    .line 17
    sparse-switch v7, :sswitch_data_0

    .line 20
    goto/16 :goto_0

    .line 22
    :sswitch_0
    const-string v7, "L186"

    .line 24
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    move-result p0

    .line 28
    if-nez p0, :cond_1

    .line 30
    goto/16 :goto_0

    .line 32
    :cond_1
    const/16 v6, 0x19

    .line 34
    goto/16 :goto_0

    .line 36
    :sswitch_1
    const-string v7, "L183"

    .line 38
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    move-result p0

    .line 42
    if-nez p0, :cond_2

    .line 44
    goto/16 :goto_0

    .line 46
    :cond_2
    const/16 v6, 0x18

    .line 48
    goto/16 :goto_0

    .line 50
    :sswitch_2
    const-string v7, "L180"

    .line 52
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    move-result p0

    .line 56
    if-nez p0, :cond_3

    .line 58
    goto/16 :goto_0

    .line 60
    :cond_3
    const/16 v6, 0x17

    .line 62
    goto/16 :goto_0

    .line 64
    :sswitch_3
    const-string v7, "L156"

    .line 66
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    move-result p0

    .line 70
    if-nez p0, :cond_4

    .line 72
    goto/16 :goto_0

    .line 74
    :cond_4
    const/16 v6, 0x16

    .line 76
    goto/16 :goto_0

    .line 78
    :sswitch_4
    const-string v7, "L153"

    .line 80
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    move-result p0

    .line 84
    if-nez p0, :cond_5

    .line 86
    goto/16 :goto_0

    .line 88
    :cond_5
    const/16 v6, 0x15

    .line 90
    goto/16 :goto_0

    .line 92
    :sswitch_5
    const-string v7, "L150"

    .line 94
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    move-result p0

    .line 98
    if-nez p0, :cond_6

    .line 100
    goto/16 :goto_0

    .line 102
    :cond_6
    const/16 v6, 0x14

    .line 104
    goto/16 :goto_0

    .line 106
    :sswitch_6
    const-string v7, "L123"

    .line 108
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    move-result p0

    .line 112
    if-nez p0, :cond_7

    .line 114
    goto/16 :goto_0

    .line 116
    :cond_7
    const/16 v6, 0x13

    .line 118
    goto/16 :goto_0

    .line 120
    :sswitch_7
    const-string v7, "L120"

    .line 122
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 125
    move-result p0

    .line 126
    if-nez p0, :cond_8

    .line 128
    goto/16 :goto_0

    .line 130
    :cond_8
    const/16 v6, 0x12

    .line 132
    goto/16 :goto_0

    .line 134
    :sswitch_8
    const-string v7, "H186"

    .line 136
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    move-result p0

    .line 140
    if-nez p0, :cond_9

    .line 142
    goto/16 :goto_0

    .line 144
    :cond_9
    const/16 v6, 0x11

    .line 146
    goto/16 :goto_0

    .line 148
    :sswitch_9
    const-string v7, "H183"

    .line 150
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 153
    move-result p0

    .line 154
    if-nez p0, :cond_a

    .line 156
    goto/16 :goto_0

    .line 158
    :cond_a
    move v6, v0

    .line 159
    goto/16 :goto_0

    .line 161
    :sswitch_a
    const-string v7, "H180"

    .line 163
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 166
    move-result p0

    .line 167
    if-nez p0, :cond_b

    .line 169
    goto/16 :goto_0

    .line 171
    :cond_b
    const/16 v6, 0xf

    .line 173
    goto/16 :goto_0

    .line 175
    :sswitch_b
    const-string v7, "H156"

    .line 177
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 180
    move-result p0

    .line 181
    if-nez p0, :cond_c

    .line 183
    goto/16 :goto_0

    .line 185
    :cond_c
    const/16 v6, 0xe

    .line 187
    goto/16 :goto_0

    .line 189
    :sswitch_c
    const-string v7, "H153"

    .line 191
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 194
    move-result p0

    .line 195
    if-nez p0, :cond_d

    .line 197
    goto/16 :goto_0

    .line 199
    :cond_d
    const/16 v6, 0xd

    .line 201
    goto/16 :goto_0

    .line 203
    :sswitch_d
    const-string v7, "H150"

    .line 205
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 208
    move-result p0

    .line 209
    if-nez p0, :cond_e

    .line 211
    goto/16 :goto_0

    .line 213
    :cond_e
    const/16 v6, 0xc

    .line 215
    goto/16 :goto_0

    .line 217
    :sswitch_e
    const-string v7, "H123"

    .line 219
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 222
    move-result p0

    .line 223
    if-nez p0, :cond_f

    .line 225
    goto/16 :goto_0

    .line 227
    :cond_f
    const/16 v6, 0xb

    .line 229
    goto/16 :goto_0

    .line 231
    :sswitch_f
    const-string v7, "H120"

    .line 233
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 236
    move-result p0

    .line 237
    if-nez p0, :cond_10

    .line 239
    goto/16 :goto_0

    .line 241
    :cond_10
    const/16 v6, 0xa

    .line 243
    goto/16 :goto_0

    .line 245
    :sswitch_10
    const-string v7, "L93"

    .line 247
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 250
    move-result p0

    .line 251
    if-nez p0, :cond_11

    .line 253
    goto/16 :goto_0

    .line 255
    :cond_11
    const/16 v6, 0x9

    .line 257
    goto/16 :goto_0

    .line 259
    :sswitch_11
    const-string v7, "L90"

    .line 261
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 264
    move-result p0

    .line 265
    if-nez p0, :cond_12

    .line 267
    goto/16 :goto_0

    .line 269
    :cond_12
    move v6, v1

    .line 270
    goto/16 :goto_0

    .line 272
    :sswitch_12
    const-string v7, "L63"

    .line 274
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 277
    move-result p0

    .line 278
    if-nez p0, :cond_13

    .line 280
    goto :goto_0

    .line 281
    :cond_13
    const/4 v6, 0x7

    .line 282
    goto :goto_0

    .line 283
    :sswitch_13
    const-string v7, "L60"

    .line 285
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 288
    move-result p0

    .line 289
    if-nez p0, :cond_14

    .line 291
    goto :goto_0

    .line 292
    :cond_14
    const/4 v6, 0x6

    .line 293
    goto :goto_0

    .line 294
    :sswitch_14
    const-string v7, "L30"

    .line 296
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 299
    move-result p0

    .line 300
    if-nez p0, :cond_15

    .line 302
    goto :goto_0

    .line 303
    :cond_15
    const/4 v6, 0x5

    .line 304
    goto :goto_0

    .line 305
    :sswitch_15
    const-string v7, "H93"

    .line 307
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 310
    move-result p0

    .line 311
    if-nez p0, :cond_16

    .line 313
    goto :goto_0

    .line 314
    :cond_16
    move v6, v2

    .line 315
    goto :goto_0

    .line 316
    :sswitch_16
    const-string v7, "H90"

    .line 318
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 321
    move-result p0

    .line 322
    if-nez p0, :cond_17

    .line 324
    goto :goto_0

    .line 325
    :cond_17
    const/4 v6, 0x3

    .line 326
    goto :goto_0

    .line 327
    :sswitch_17
    const-string v7, "H63"

    .line 329
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 332
    move-result p0

    .line 333
    if-nez p0, :cond_18

    .line 335
    goto :goto_0

    .line 336
    :cond_18
    move v6, v3

    .line 337
    goto :goto_0

    .line 338
    :sswitch_18
    const-string v7, "H60"

    .line 340
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 343
    move-result p0

    .line 344
    if-nez p0, :cond_19

    .line 346
    goto :goto_0

    .line 347
    :cond_19
    move v6, v4

    .line 348
    goto :goto_0

    .line 349
    :sswitch_19
    const-string v7, "H30"

    .line 351
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 354
    move-result p0

    .line 355
    if-nez p0, :cond_1a

    .line 357
    goto :goto_0

    .line 358
    :cond_1a
    const/4 v6, 0x0

    .line 359
    :goto_0
    packed-switch v6, :pswitch_data_0

    .line 362
    return-object v5

    .line 363
    :pswitch_0
    const/high16 p0, 0x1000000

    .line 365
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 368
    move-result-object p0

    .line 369
    return-object p0

    .line 370
    :pswitch_1
    const/high16 p0, 0x400000

    .line 372
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 375
    move-result-object p0

    .line 376
    return-object p0

    .line 377
    :pswitch_2
    const/high16 p0, 0x100000

    .line 379
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 382
    move-result-object p0

    .line 383
    return-object p0

    .line 384
    :pswitch_3
    const/high16 p0, 0x40000

    .line 386
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 389
    move-result-object p0

    .line 390
    return-object p0

    .line 391
    :pswitch_4
    const/high16 p0, 0x10000

    .line 393
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 396
    move-result-object p0

    .line 397
    return-object p0

    .line 398
    :pswitch_5
    const/16 p0, 0x4000

    .line 400
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 403
    move-result-object p0

    .line 404
    return-object p0

    .line 405
    :pswitch_6
    const/16 p0, 0x1000

    .line 407
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 410
    move-result-object p0

    .line 411
    return-object p0

    .line 412
    :pswitch_7
    const/16 p0, 0x400

    .line 414
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 417
    move-result-object p0

    .line 418
    return-object p0

    .line 419
    :pswitch_8
    const/high16 p0, 0x2000000

    .line 421
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 424
    move-result-object p0

    .line 425
    return-object p0

    .line 426
    :pswitch_9
    const/high16 p0, 0x800000

    .line 428
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 431
    move-result-object p0

    .line 432
    return-object p0

    .line 433
    :pswitch_a
    const/high16 p0, 0x200000

    .line 435
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 438
    move-result-object p0

    .line 439
    return-object p0

    .line 440
    :pswitch_b
    const/high16 p0, 0x80000

    .line 442
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 445
    move-result-object p0

    .line 446
    return-object p0

    .line 447
    :pswitch_c
    const/high16 p0, 0x20000

    .line 449
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 452
    move-result-object p0

    .line 453
    return-object p0

    .line 454
    :pswitch_d
    const p0, 0x8000

    .line 457
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 460
    move-result-object p0

    .line 461
    return-object p0

    .line 462
    :pswitch_e
    const/16 p0, 0x2000

    .line 464
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 467
    move-result-object p0

    .line 468
    return-object p0

    .line 469
    :pswitch_f
    const/16 p0, 0x800

    .line 471
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 474
    move-result-object p0

    .line 475
    return-object p0

    .line 476
    :pswitch_10
    const/16 p0, 0x100

    .line 478
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 481
    move-result-object p0

    .line 482
    return-object p0

    .line 483
    :pswitch_11
    const/16 p0, 0x40

    .line 485
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 488
    move-result-object p0

    .line 489
    return-object p0

    .line 490
    :pswitch_12
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 493
    move-result-object p0

    .line 494
    return-object p0

    .line 495
    :pswitch_13
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 498
    move-result-object p0

    .line 499
    return-object p0

    .line 500
    :pswitch_14
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 503
    move-result-object p0

    .line 504
    return-object p0

    .line 505
    :pswitch_15
    const/16 p0, 0x200

    .line 507
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 510
    move-result-object p0

    .line 511
    return-object p0

    .line 512
    :pswitch_16
    const/16 p0, 0x80

    .line 514
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 517
    move-result-object p0

    .line 518
    return-object p0

    .line 519
    :pswitch_17
    const/16 p0, 0x20

    .line 521
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 524
    move-result-object p0

    .line 525
    return-object p0

    .line 526
    :pswitch_18
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 529
    move-result-object p0

    .line 530
    return-object p0

    .line 531
    :pswitch_19
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 534
    move-result-object p0

    .line 535
    return-object p0

    .line 17
    nop

    :sswitch_data_0
    .sparse-switch
        0x114a5 -> :sswitch_19
        0x11502 -> :sswitch_18
        0x11505 -> :sswitch_17
        0x1155f -> :sswitch_16
        0x11562 -> :sswitch_15
        0x123a9 -> :sswitch_14
        0x12406 -> :sswitch_13
        0x12409 -> :sswitch_12
        0x12463 -> :sswitch_11
        0x12466 -> :sswitch_10
        0x2178e7 -> :sswitch_f
        0x2178ea -> :sswitch_e
        0x217944 -> :sswitch_d
        0x217947 -> :sswitch_c
        0x21794a -> :sswitch_b
        0x2179a1 -> :sswitch_a
        0x2179a4 -> :sswitch_9
        0x2179a7 -> :sswitch_8
        0x234a63 -> :sswitch_7
        0x234a66 -> :sswitch_6
        0x234ac0 -> :sswitch_5
        0x234ac3 -> :sswitch_4
        0x234ac6 -> :sswitch_3
        0x234b1d -> :sswitch_2
        0x234b20 -> :sswitch_1
        0x234b23 -> :sswitch_0
    .end sparse-switch

    .line 359
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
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

.method private static L([BI)Z
    .locals 4

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    sub-int/2addr v0, p1

    .line 3
    sget-object v1, Landroidx/media3/common/util/m;->a:[B

    .line 5
    array-length v1, v1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-gt v0, v1, :cond_0

    .line 9
    return v2

    .line 10
    :cond_0
    move v0, v2

    .line 11
    :goto_0
    sget-object v1, Landroidx/media3/common/util/m;->a:[B

    .line 13
    array-length v3, v1

    .line 14
    if-ge v0, v3, :cond_2

    .line 16
    add-int v3, p1, v0

    .line 18
    aget-byte v3, p0, v3

    .line 20
    aget-byte v1, v1, v0

    .line 22
    if-eq v3, v1, :cond_1

    .line 24
    return v2

    .line 25
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_2
    const/4 p0, 0x1

    .line 29
    return p0
.end method

.method private static M(I)I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x11

    .line 3
    if-eq p0, v0, :cond_0

    .line 5
    const/16 v0, 0x14

    .line 7
    if-eq p0, v0, :cond_0

    .line 9
    const/16 v0, 0x17

    .line 11
    if-eq p0, v0, :cond_0

    .line 13
    const/16 v0, 0x1d

    .line 15
    if-eq p0, v0, :cond_0

    .line 17
    const/16 v0, 0x27

    .line 19
    if-eq p0, v0, :cond_0

    .line 21
    const/16 v0, 0x2a

    .line 23
    if-eq p0, v0, :cond_0

    .line 25
    packed-switch p0, :pswitch_data_0

    .line 28
    const/4 p0, -0x1

    .line 29
    return p0

    .line 30
    :pswitch_0
    const/4 p0, 0x6

    .line 31
    return p0

    .line 32
    :pswitch_1
    const/4 p0, 0x5

    .line 33
    return p0

    .line 34
    :pswitch_2
    const/4 p0, 0x4

    .line 35
    return p0

    .line 36
    :pswitch_3
    const/4 p0, 0x3

    .line 37
    return p0

    .line 38
    :pswitch_4
    const/4 p0, 0x2

    .line 39
    return p0

    .line 40
    :pswitch_5
    const/4 p0, 0x1

    .line 41
    return p0

    .line 42
    :cond_0
    return v0

    .line 25
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static N([B)[I
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/util/s0;

    .line 3
    invoke-direct {v0, p0}, Landroidx/media3/common/util/s0;-><init>([B)V

    .line 6
    const/4 p0, 0x5

    .line 7
    invoke-virtual {v0, p0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 10
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 13
    move-result p0

    .line 14
    const/16 v1, 0x9

    .line 16
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 19
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 22
    move-result v1

    .line 23
    const/16 v2, 0x14

    .line 25
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 28
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->Y()I

    .line 31
    move-result v0

    .line 32
    filled-new-array {v0, v1, p0}, [I

    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public static O(Ljava/util/List;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "[B>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-ne v0, v2, :cond_0

    .line 9
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, [B

    .line 15
    array-length v0, v0

    .line 16
    if-ne v0, v2, :cond_0

    .line 18
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object p0

    .line 22
    check-cast p0, [B

    .line 24
    aget-byte p0, p0, v1

    .line 26
    if-ne p0, v2, :cond_0

    .line 28
    return v2

    .line 29
    :cond_0
    return v1
.end method

.method public static P([B)[[B
    .locals 7
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Landroidx/media3/common/util/m;->L([BI)Z

    .line 5
    move-result v1

    .line 6
    if-nez v1, :cond_0

    .line 8
    const/4 p0, 0x0

    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    .line 12
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 15
    move v2, v0

    .line 16
    :cond_1
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    sget-object v3, Landroidx/media3/common/util/m;->a:[B

    .line 25
    array-length v3, v3

    .line 26
    add-int/2addr v2, v3

    .line 27
    invoke-static {p0, v2}, Landroidx/media3/common/util/m;->t([BI)I

    .line 30
    move-result v2

    .line 31
    const/4 v3, -0x1

    .line 32
    if-ne v2, v3, :cond_1

    .line 34
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 37
    move-result v2

    .line 38
    new-array v2, v2, [[B

    .line 40
    move v3, v0

    .line 41
    :goto_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 44
    move-result v4

    .line 45
    if-ge v3, v4, :cond_3

    .line 47
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 50
    move-result-object v4

    .line 51
    check-cast v4, Ljava/lang/Integer;

    .line 53
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 56
    move-result v4

    .line 57
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 60
    move-result v5

    .line 61
    add-int/lit8 v5, v5, -0x1

    .line 63
    if-ge v3, v5, :cond_2

    .line 65
    add-int/lit8 v5, v3, 0x1

    .line 67
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 70
    move-result-object v5

    .line 71
    check-cast v5, Ljava/lang/Integer;

    .line 73
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 76
    move-result v5

    .line 77
    goto :goto_1

    .line 78
    :cond_2
    array-length v5, p0

    .line 79
    :goto_1
    sub-int/2addr v5, v4

    .line 80
    new-array v6, v5, [B

    .line 82
    invoke-static {p0, v4, v6, v0, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 85
    aput-object v6, v2, v3

    .line 87
    add-int/lit8 v3, v3, 0x1

    .line 89
    goto :goto_0

    .line 90
    :cond_3
    return-object v2
.end method

.method private static Q(I)I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0xa

    .line 3
    if-eq p0, v0, :cond_9

    .line 5
    const/16 v0, 0xb

    .line 7
    if-eq p0, v0, :cond_8

    .line 9
    const/16 v0, 0x14

    .line 11
    if-eq p0, v0, :cond_7

    .line 13
    const/16 v0, 0x15

    .line 15
    if-eq p0, v0, :cond_6

    .line 17
    const/16 v0, 0x1e

    .line 19
    if-eq p0, v0, :cond_5

    .line 21
    const/16 v0, 0x1f

    .line 23
    if-eq p0, v0, :cond_4

    .line 25
    const/16 v0, 0x28

    .line 27
    if-eq p0, v0, :cond_3

    .line 29
    const/16 v0, 0x29

    .line 31
    if-eq p0, v0, :cond_2

    .line 33
    const/16 v0, 0x32

    .line 35
    if-eq p0, v0, :cond_1

    .line 37
    const/16 v0, 0x33

    .line 39
    if-eq p0, v0, :cond_0

    .line 41
    packed-switch p0, :pswitch_data_0

    .line 44
    const/4 p0, -0x1

    .line 45
    return p0

    .line 46
    :pswitch_0
    const/16 p0, 0x2000

    .line 48
    return p0

    .line 49
    :pswitch_1
    const/16 p0, 0x1000

    .line 51
    return p0

    .line 52
    :pswitch_2
    const/16 p0, 0x800

    .line 54
    return p0

    .line 55
    :cond_0
    const/16 p0, 0x200

    .line 57
    return p0

    .line 58
    :cond_1
    const/16 p0, 0x100

    .line 60
    return p0

    .line 61
    :cond_2
    const/16 p0, 0x80

    .line 63
    return p0

    .line 64
    :cond_3
    const/16 p0, 0x40

    .line 66
    return p0

    .line 67
    :cond_4
    const/16 p0, 0x20

    .line 69
    return p0

    .line 70
    :cond_5
    const/16 p0, 0x10

    .line 72
    return p0

    .line 73
    :cond_6
    const/16 p0, 0x8

    .line 75
    return p0

    .line 76
    :cond_7
    const/4 p0, 0x4

    .line 77
    return p0

    .line 78
    :cond_8
    const/4 p0, 0x2

    .line 79
    return p0

    .line 80
    :cond_9
    const/4 p0, 0x1

    .line 81
    return p0

    .line 41
    nop

    :pswitch_data_0
    .packed-switch 0x3c
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static R(I)I
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p0, :cond_3

    .line 4
    const/4 v1, 0x2

    .line 5
    if-eq p0, v0, :cond_2

    .line 7
    if-eq p0, v1, :cond_1

    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p0, v0, :cond_0

    .line 12
    const/4 p0, -0x1

    .line 13
    return p0

    .line 14
    :cond_0
    const/16 p0, 0x8

    .line 16
    return p0

    .line 17
    :cond_1
    const/4 p0, 0x4

    .line 18
    return p0

    .line 19
    :cond_2
    return v1

    .line 20
    :cond_3
    return v0
.end method

.method private static S(Ljava/lang/String;)Ljava/lang/Integer;
    .locals 8
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    const/16 v1, 0x8

    .line 5
    const/4 v2, 0x4

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    if-nez p0, :cond_0

    .line 11
    return-object v5

    .line 12
    :cond_0
    const/4 v6, -0x1

    .line 13
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 16
    move-result v7

    .line 17
    sparse-switch v7, :sswitch_data_0

    .line 20
    goto/16 :goto_0

    .line 22
    :sswitch_0
    const-string v7, "L144"

    .line 24
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    move-result p0

    .line 28
    if-nez p0, :cond_1

    .line 30
    goto/16 :goto_0

    .line 32
    :cond_1
    const/16 v6, 0x16

    .line 34
    goto/16 :goto_0

    .line 36
    :sswitch_1
    const-string v7, "L128"

    .line 38
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    move-result p0

    .line 42
    if-nez p0, :cond_2

    .line 44
    goto/16 :goto_0

    .line 46
    :cond_2
    const/16 v6, 0x15

    .line 48
    goto/16 :goto_0

    .line 50
    :sswitch_2
    const-string v7, "L112"

    .line 52
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    move-result p0

    .line 56
    if-nez p0, :cond_3

    .line 58
    goto/16 :goto_0

    .line 60
    :cond_3
    const/16 v6, 0x14

    .line 62
    goto/16 :goto_0

    .line 64
    :sswitch_3
    const-string v7, "H144"

    .line 66
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    move-result p0

    .line 70
    if-nez p0, :cond_4

    .line 72
    goto/16 :goto_0

    .line 74
    :cond_4
    const/16 v6, 0x13

    .line 76
    goto/16 :goto_0

    .line 78
    :sswitch_4
    const-string v7, "H128"

    .line 80
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    move-result p0

    .line 84
    if-nez p0, :cond_5

    .line 86
    goto/16 :goto_0

    .line 88
    :cond_5
    const/16 v6, 0x12

    .line 90
    goto/16 :goto_0

    .line 92
    :sswitch_5
    const-string v7, "H112"

    .line 94
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    move-result p0

    .line 98
    if-nez p0, :cond_6

    .line 100
    goto/16 :goto_0

    .line 102
    :cond_6
    const/16 v6, 0x11

    .line 104
    goto/16 :goto_0

    .line 106
    :sswitch_6
    const-string v7, "L96"

    .line 108
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    move-result p0

    .line 112
    if-nez p0, :cond_7

    .line 114
    goto/16 :goto_0

    .line 116
    :cond_7
    move v6, v0

    .line 117
    goto/16 :goto_0

    .line 119
    :sswitch_7
    const-string v7, "L86"

    .line 121
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    move-result p0

    .line 125
    if-nez p0, :cond_8

    .line 127
    goto/16 :goto_0

    .line 129
    :cond_8
    const/16 v6, 0xf

    .line 131
    goto/16 :goto_0

    .line 133
    :sswitch_8
    const-string v7, "L83"

    .line 135
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 138
    move-result p0

    .line 139
    if-nez p0, :cond_9

    .line 141
    goto/16 :goto_0

    .line 143
    :cond_9
    const/16 v6, 0xe

    .line 145
    goto/16 :goto_0

    .line 147
    :sswitch_9
    const-string v7, "L80"

    .line 149
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 152
    move-result p0

    .line 153
    if-nez p0, :cond_a

    .line 155
    goto/16 :goto_0

    .line 157
    :cond_a
    const/16 v6, 0xd

    .line 159
    goto/16 :goto_0

    .line 161
    :sswitch_a
    const-string v7, "L67"

    .line 163
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 166
    move-result p0

    .line 167
    if-nez p0, :cond_b

    .line 169
    goto/16 :goto_0

    .line 171
    :cond_b
    const/16 v6, 0xc

    .line 173
    goto/16 :goto_0

    .line 175
    :sswitch_b
    const-string v7, "L64"

    .line 177
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 180
    move-result p0

    .line 181
    if-nez p0, :cond_c

    .line 183
    goto/16 :goto_0

    .line 185
    :cond_c
    const/16 v6, 0xb

    .line 187
    goto/16 :goto_0

    .line 189
    :sswitch_c
    const-string v7, "L51"

    .line 191
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 194
    move-result p0

    .line 195
    if-nez p0, :cond_d

    .line 197
    goto/16 :goto_0

    .line 199
    :cond_d
    const/16 v6, 0xa

    .line 201
    goto/16 :goto_0

    .line 203
    :sswitch_d
    const-string v7, "L48"

    .line 205
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 208
    move-result p0

    .line 209
    if-nez p0, :cond_e

    .line 211
    goto/16 :goto_0

    .line 213
    :cond_e
    const/16 v6, 0x9

    .line 215
    goto/16 :goto_0

    .line 217
    :sswitch_e
    const-string v7, "L35"

    .line 219
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 222
    move-result p0

    .line 223
    if-nez p0, :cond_f

    .line 225
    goto/16 :goto_0

    .line 227
    :cond_f
    move v6, v1

    .line 228
    goto/16 :goto_0

    .line 230
    :sswitch_f
    const-string v7, "L32"

    .line 232
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 235
    move-result p0

    .line 236
    if-nez p0, :cond_10

    .line 238
    goto :goto_0

    .line 239
    :cond_10
    const/4 v6, 0x7

    .line 240
    goto :goto_0

    .line 241
    :sswitch_10
    const-string v7, "L16"

    .line 243
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 246
    move-result p0

    .line 247
    if-nez p0, :cond_11

    .line 249
    goto :goto_0

    .line 250
    :cond_11
    const/4 v6, 0x6

    .line 251
    goto :goto_0

    .line 252
    :sswitch_11
    const-string v7, "H96"

    .line 254
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 257
    move-result p0

    .line 258
    if-nez p0, :cond_12

    .line 260
    goto :goto_0

    .line 261
    :cond_12
    const/4 v6, 0x5

    .line 262
    goto :goto_0

    .line 263
    :sswitch_12
    const-string v7, "H86"

    .line 265
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 268
    move-result p0

    .line 269
    if-nez p0, :cond_13

    .line 271
    goto :goto_0

    .line 272
    :cond_13
    move v6, v2

    .line 273
    goto :goto_0

    .line 274
    :sswitch_13
    const-string v7, "H83"

    .line 276
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 279
    move-result p0

    .line 280
    if-nez p0, :cond_14

    .line 282
    goto :goto_0

    .line 283
    :cond_14
    const/4 v6, 0x3

    .line 284
    goto :goto_0

    .line 285
    :sswitch_14
    const-string v7, "H80"

    .line 287
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 290
    move-result p0

    .line 291
    if-nez p0, :cond_15

    .line 293
    goto :goto_0

    .line 294
    :cond_15
    move v6, v3

    .line 295
    goto :goto_0

    .line 296
    :sswitch_15
    const-string v7, "H67"

    .line 298
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 301
    move-result p0

    .line 302
    if-nez p0, :cond_16

    .line 304
    goto :goto_0

    .line 305
    :cond_16
    move v6, v4

    .line 306
    goto :goto_0

    .line 307
    :sswitch_16
    const-string v7, "H64"

    .line 309
    invoke-virtual {p0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 312
    move-result p0

    .line 313
    if-nez p0, :cond_17

    .line 315
    goto :goto_0

    .line 316
    :cond_17
    const/4 v6, 0x0

    .line 317
    :goto_0
    packed-switch v6, :pswitch_data_0

    .line 320
    return-object v5

    .line 321
    :pswitch_0
    const/high16 p0, 0x200000

    .line 323
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 326
    move-result-object p0

    .line 327
    return-object p0

    .line 328
    :pswitch_1
    const/high16 p0, 0x80000

    .line 330
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 333
    move-result-object p0

    .line 334
    return-object p0

    .line 335
    :pswitch_2
    const/high16 p0, 0x20000

    .line 337
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 340
    move-result-object p0

    .line 341
    return-object p0

    .line 342
    :pswitch_3
    const/high16 p0, 0x400000

    .line 344
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 347
    move-result-object p0

    .line 348
    return-object p0

    .line 349
    :pswitch_4
    const/high16 p0, 0x100000

    .line 351
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 354
    move-result-object p0

    .line 355
    return-object p0

    .line 356
    :pswitch_5
    const/high16 p0, 0x40000

    .line 358
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 361
    move-result-object p0

    .line 362
    return-object p0

    .line 363
    :pswitch_6
    const p0, 0x8000

    .line 366
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 369
    move-result-object p0

    .line 370
    return-object p0

    .line 371
    :pswitch_7
    const/16 p0, 0x2000

    .line 373
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 376
    move-result-object p0

    .line 377
    return-object p0

    .line 378
    :pswitch_8
    const/16 p0, 0x800

    .line 380
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 383
    move-result-object p0

    .line 384
    return-object p0

    .line 385
    :pswitch_9
    const/16 p0, 0x200

    .line 387
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 390
    move-result-object p0

    .line 391
    return-object p0

    .line 392
    :pswitch_a
    const/16 p0, 0x80

    .line 394
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 397
    move-result-object p0

    .line 398
    return-object p0

    .line 399
    :pswitch_b
    const/16 p0, 0x20

    .line 401
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 404
    move-result-object p0

    .line 405
    return-object p0

    .line 406
    :pswitch_c
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 409
    move-result-object p0

    .line 410
    return-object p0

    .line 411
    :pswitch_d
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 414
    move-result-object p0

    .line 415
    return-object p0

    .line 416
    :pswitch_e
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 419
    move-result-object p0

    .line 420
    return-object p0

    .line 421
    :pswitch_f
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 424
    move-result-object p0

    .line 425
    return-object p0

    .line 426
    :pswitch_10
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 429
    move-result-object p0

    .line 430
    return-object p0

    .line 431
    :pswitch_11
    const/high16 p0, 0x10000

    .line 433
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 436
    move-result-object p0

    .line 437
    return-object p0

    .line 438
    :pswitch_12
    const/16 p0, 0x4000

    .line 440
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 443
    move-result-object p0

    .line 444
    return-object p0

    .line 445
    :pswitch_13
    const/16 p0, 0x1000

    .line 447
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 450
    move-result-object p0

    .line 451
    return-object p0

    .line 452
    :pswitch_14
    const/16 p0, 0x400

    .line 454
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 457
    move-result-object p0

    .line 458
    return-object p0

    .line 459
    :pswitch_15
    const/16 p0, 0x100

    .line 461
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 464
    move-result-object p0

    .line 465
    return-object p0

    .line 466
    :pswitch_16
    const/16 p0, 0x40

    .line 468
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 471
    move-result-object p0

    .line 472
    return-object p0

    .line 17
    :sswitch_data_0
    .sparse-switch
        0x11506 -> :sswitch_16
        0x11509 -> :sswitch_15
        0x11540 -> :sswitch_14
        0x11543 -> :sswitch_13
        0x11546 -> :sswitch_12
        0x11565 -> :sswitch_11
        0x12371 -> :sswitch_10
        0x123ab -> :sswitch_f
        0x123ae -> :sswitch_e
        0x123d0 -> :sswitch_d
        0x123e8 -> :sswitch_c
        0x1240a -> :sswitch_b
        0x1240d -> :sswitch_a
        0x12444 -> :sswitch_9
        0x12447 -> :sswitch_8
        0x1244a -> :sswitch_7
        0x12469 -> :sswitch_6
        0x2178ca -> :sswitch_5
        0x2178ef -> :sswitch_4
        0x217929 -> :sswitch_3
        0x234a46 -> :sswitch_2
        0x234a6b -> :sswitch_1
        0x234aa5 -> :sswitch_0
    .end sparse-switch

    .line 317
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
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

.method private static T(I)[B
    .locals 3

    .prologue
    .line 1
    div-int/lit16 v0, p0, 0xff

    .line 3
    add-int/lit8 v1, v0, 0x1

    .line 5
    new-array v1, v1, [B

    .line 7
    const/4 v2, -0x1

    .line 8
    invoke-static {v1, v2}, Ljava/util/Arrays;->fill([BB)V

    .line 11
    rem-int/lit16 p0, p0, 0xff

    .line 13
    int-to-byte p0, p0

    .line 14
    aput-byte p0, v1, v0

    .line 16
    return-object v1
.end method

.method private static a(II)I
    .locals 2

    .prologue
    .line 1
    if-eqz p0, :cond_4

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_2

    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p0, v1, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    if-ne p1, v0, :cond_1

    .line 12
    const/16 p0, 0x402

    .line 14
    return p0

    .line 15
    :cond_1
    if-ne p1, v1, :cond_5

    .line 17
    const/16 p0, 0x404

    .line 19
    return p0

    .line 20
    :cond_2
    if-nez p1, :cond_3

    .line 22
    const/16 p0, 0x201

    .line 24
    return p0

    .line 25
    :cond_3
    if-ne p1, v0, :cond_5

    .line 27
    const/16 p0, 0x202

    .line 29
    return p0

    .line 30
    :cond_4
    if-nez p1, :cond_5

    .line 32
    const/16 p0, 0x101

    .line 34
    return p0

    .line 35
    :cond_5
    :goto_0
    const/4 p0, -0x1

    .line 36
    return p0
.end method

.method private static b(I)I
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p0, :cond_4

    .line 4
    const/4 v1, 0x2

    .line 5
    if-eq p0, v0, :cond_3

    .line 7
    const/4 v0, 0x4

    .line 8
    if-eq p0, v1, :cond_2

    .line 10
    const/4 v1, 0x3

    .line 11
    if-eq p0, v1, :cond_1

    .line 13
    if-eq p0, v0, :cond_0

    .line 15
    const/4 p0, -0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/16 p0, 0x10

    .line 19
    return p0

    .line 20
    :cond_1
    const/16 p0, 0x8

    .line 22
    return p0

    .line 23
    :cond_2
    return v0

    .line 24
    :cond_3
    return v1

    .line 25
    :cond_4
    return v0
.end method

.method private static c(I)I
    .locals 0

    .prologue
    .line 1
    packed-switch p0, :pswitch_data_0

    .line 4
    const/4 p0, -0x1

    .line 5
    return p0

    .line 6
    :pswitch_0
    const/high16 p0, 0x800000

    .line 8
    return p0

    .line 9
    :pswitch_1
    const/high16 p0, 0x400000

    .line 11
    return p0

    .line 12
    :pswitch_2
    const/high16 p0, 0x200000

    .line 14
    return p0

    .line 15
    :pswitch_3
    const/high16 p0, 0x100000

    .line 17
    return p0

    .line 18
    :pswitch_4
    const/high16 p0, 0x80000

    .line 20
    return p0

    .line 21
    :pswitch_5
    const/high16 p0, 0x40000

    .line 23
    return p0

    .line 24
    :pswitch_6
    const/high16 p0, 0x20000

    .line 26
    return p0

    .line 27
    :pswitch_7
    const/high16 p0, 0x10000

    .line 29
    return p0

    .line 30
    :pswitch_8
    const p0, 0x8000

    .line 33
    return p0

    .line 34
    :pswitch_9
    const/16 p0, 0x4000

    .line 36
    return p0

    .line 37
    :pswitch_a
    const/16 p0, 0x2000

    .line 39
    return p0

    .line 40
    :pswitch_b
    const/16 p0, 0x1000

    .line 42
    return p0

    .line 43
    :pswitch_c
    const/16 p0, 0x800

    .line 45
    return p0

    .line 46
    :pswitch_d
    const/16 p0, 0x400

    .line 48
    return p0

    .line 49
    :pswitch_e
    const/16 p0, 0x200

    .line 51
    return p0

    .line 52
    :pswitch_f
    const/16 p0, 0x100

    .line 54
    return p0

    .line 55
    :pswitch_10
    const/16 p0, 0x80

    .line 57
    return p0

    .line 58
    :pswitch_11
    const/16 p0, 0x40

    .line 60
    return p0

    .line 61
    :pswitch_12
    const/16 p0, 0x20

    .line 63
    return p0

    .line 64
    :pswitch_13
    const/16 p0, 0x10

    .line 66
    return p0

    .line 67
    :pswitch_14
    const/16 p0, 0x8

    .line 69
    return p0

    .line 70
    :pswitch_15
    const/4 p0, 0x4

    .line 71
    return p0

    .line 72
    :pswitch_16
    const/4 p0, 0x2

    .line 73
    return p0

    .line 74
    :pswitch_17
    const/4 p0, 0x1

    .line 75
    return p0

    .line 1
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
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

.method private static d(I)I
    .locals 0

    .prologue
    .line 1
    packed-switch p0, :pswitch_data_0

    .line 4
    packed-switch p0, :pswitch_data_1

    .line 7
    packed-switch p0, :pswitch_data_2

    .line 10
    packed-switch p0, :pswitch_data_3

    .line 13
    packed-switch p0, :pswitch_data_4

    .line 16
    const/4 p0, -0x1

    .line 17
    return p0

    .line 18
    :pswitch_0
    const/high16 p0, 0x10000

    .line 20
    return p0

    .line 21
    :pswitch_1
    const p0, 0x8000

    .line 24
    return p0

    .line 25
    :pswitch_2
    const/16 p0, 0x4000

    .line 27
    return p0

    .line 28
    :pswitch_3
    const/16 p0, 0x2000

    .line 30
    return p0

    .line 31
    :pswitch_4
    const/16 p0, 0x1000

    .line 33
    return p0

    .line 34
    :pswitch_5
    const/16 p0, 0x800

    .line 36
    return p0

    .line 37
    :pswitch_6
    const/16 p0, 0x400

    .line 39
    return p0

    .line 40
    :pswitch_7
    const/16 p0, 0x200

    .line 42
    return p0

    .line 43
    :pswitch_8
    const/16 p0, 0x100

    .line 45
    return p0

    .line 46
    :pswitch_9
    const/16 p0, 0x80

    .line 48
    return p0

    .line 49
    :pswitch_a
    const/16 p0, 0x40

    .line 51
    return p0

    .line 52
    :pswitch_b
    const/16 p0, 0x20

    .line 54
    return p0

    .line 55
    :pswitch_c
    const/16 p0, 0x10

    .line 57
    return p0

    .line 58
    :pswitch_d
    const/16 p0, 0x8

    .line 60
    return p0

    .line 61
    :pswitch_e
    const/4 p0, 0x4

    .line 62
    return p0

    .line 63
    :pswitch_f
    const/4 p0, 0x1

    .line 64
    return p0

    .line 1
    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
    .end packed-switch

    .line 4
    :pswitch_data_1
    .packed-switch 0x14
        :pswitch_b
        :pswitch_a
        :pswitch_9
    .end packed-switch

    .line 7
    :pswitch_data_2
    .packed-switch 0x1e
        :pswitch_8
        :pswitch_7
        :pswitch_6
    .end packed-switch

    .line 10
    :pswitch_data_3
    .packed-switch 0x28
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch

    .line 13
    :pswitch_data_4
    .packed-switch 0x32
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static e(I)I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x42

    .line 3
    if-eq p0, v0, :cond_6

    .line 5
    const/16 v0, 0x4d

    .line 7
    if-eq p0, v0, :cond_5

    .line 9
    const/16 v0, 0x58

    .line 11
    if-eq p0, v0, :cond_4

    .line 13
    const/16 v0, 0x64

    .line 15
    if-eq p0, v0, :cond_3

    .line 17
    const/16 v0, 0x6e

    .line 19
    if-eq p0, v0, :cond_2

    .line 21
    const/16 v0, 0x7a

    .line 23
    if-eq p0, v0, :cond_1

    .line 25
    const/16 v0, 0xf4

    .line 27
    if-eq p0, v0, :cond_0

    .line 29
    const/4 p0, -0x1

    .line 30
    return p0

    .line 31
    :cond_0
    const/16 p0, 0x40

    .line 33
    return p0

    .line 34
    :cond_1
    const/16 p0, 0x20

    .line 36
    return p0

    .line 37
    :cond_2
    const/16 p0, 0x10

    .line 39
    return p0

    .line 40
    :cond_3
    const/16 p0, 0x8

    .line 42
    return p0

    .line 43
    :cond_4
    const/4 p0, 0x4

    .line 44
    return p0

    .line 45
    :cond_5
    const/4 p0, 0x2

    .line 46
    return p0

    .line 47
    :cond_6
    const/4 p0, 0x1

    .line 48
    return p0
.end method

.method public static f([B)Ljava/lang/String;
    .locals 5

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    const/16 v1, 0x11

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    if-lt v0, v1, :cond_0

    .line 8
    move v0, v3

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v0, v2

    .line 11
    :goto_0
    const-string v1, "Invalid APV CSD length: %s"

    .line 13
    array-length v4, p0

    .line 14
    invoke-static {v0, v1, v4}, Lcom/google/common/base/j0;->k(ZLjava/lang/String;I)V

    .line 17
    aget-byte v0, p0, v2

    .line 19
    if-ne v0, v3, :cond_1

    .line 21
    move v2, v3

    .line 22
    :cond_1
    const-string v1, "Invalid APV CSD version: %s"

    .line 24
    invoke-static {v2, v1, v0}, Lcom/google/common/base/j0;->k(ZLjava/lang/String;I)V

    .line 27
    const/4 v0, 0x5

    .line 28
    aget-byte v0, p0, v0

    .line 30
    and-int/lit16 v0, v0, 0xff

    .line 32
    const/4 v1, 0x6

    .line 33
    aget-byte v1, p0, v1

    .line 35
    and-int/lit16 v1, v1, 0xff

    .line 37
    const/4 v2, 0x7

    .line 38
    aget-byte p0, p0, v2

    .line 40
    and-int/lit16 p0, p0, 0xff

    .line 42
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    move-result-object v0

    .line 46
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    move-result-object v1

    .line 50
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 53
    move-result-object p0

    .line 54
    filled-new-array {v0, v1, p0}, [Ljava/lang/Object;

    .line 57
    move-result-object p0

    .line 58
    const-string v0, "apv1.apvf%d.apvl%d.apvb%d"

    .line 60
    invoke-static {v0, p0}, Landroidx/media3/common/util/r1;->V(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 63
    move-result-object p0

    .line 64
    return-object p0
.end method

.method public static g(III)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    move-result-object p1

    .line 9
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object p2

    .line 13
    filled-new-array {p0, p1, p2}, [Ljava/lang/Object;

    .line 16
    move-result-object p0

    .line 17
    const-string p1, "avc1.%02X%02X%02X"

    .line 19
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static h(Z)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Ljava/util/List<",
            "[B>;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p0, :cond_0

    .line 5
    new-array p0, v1, [B

    .line 7
    aput-byte v1, p0, v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-array p0, v1, [B

    .line 12
    aput-byte v0, p0, v0

    .line 14
    :goto_0
    invoke-static {p0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static i(II)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x9

    .line 3
    if-le p0, v0, :cond_0

    .line 5
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    move-result-object p0

    .line 9
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object p1

    .line 13
    filled-new-array {p0, p1}, [Ljava/lang/Object;

    .line 16
    move-result-object p0

    .line 17
    const-string p1, "dvh1.%02d.%02d"

    .line 19
    invoke-static {p1, p0}, Landroidx/media3/common/util/r1;->V(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    const/16 v0, 0x8

    .line 26
    if-le p0, v0, :cond_1

    .line 28
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    move-result-object p0

    .line 32
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    move-result-object p1

    .line 36
    filled-new-array {p0, p1}, [Ljava/lang/Object;

    .line 39
    move-result-object p0

    .line 40
    const-string p1, "dvav.%02d.%02d"

    .line 42
    invoke-static {p1, p0}, Landroidx/media3/common/util/r1;->V(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    move-result-object p0

    .line 46
    return-object p0

    .line 47
    :cond_1
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    move-result-object p0

    .line 51
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    move-result-object p1

    .line 55
    filled-new-array {p0, p1}, [Ljava/lang/Object;

    .line 58
    move-result-object p0

    .line 59
    const-string p1, "dvhe.%02d.%02d"

    .line 61
    invoke-static {p1, p0}, Landroidx/media3/common/util/r1;->V(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 64
    move-result-object p0

    .line 65
    return-object p0
.end method

.method public static j(II)[B
    .locals 7

    .prologue
    .line 1
    const/16 v0, 0x18

    .line 3
    new-array v0, v0, [B

    .line 5
    const/16 v1, 0x8

    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x4

    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    if-ne p0, v1, :cond_0

    .line 13
    move v1, v3

    .line 14
    move v6, v5

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/16 v1, 0x9

    .line 18
    if-ne p0, v1, :cond_1

    .line 20
    move v1, v2

    .line 21
    move v6, v4

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    move v1, v5

    .line 24
    move v6, v1

    .line 25
    :goto_0
    aput-byte v4, v0, v5

    .line 27
    aput-byte v5, v0, v4

    .line 29
    and-int/lit8 p0, p0, 0x7f

    .line 31
    shl-int/2addr p0, v4

    .line 32
    int-to-byte p0, p0

    .line 33
    aput-byte p0, v0, v2

    .line 35
    shr-int/lit8 v5, p1, 0x5

    .line 37
    and-int/2addr v5, v4

    .line 38
    or-int/2addr p0, v5

    .line 39
    and-int/lit16 p0, p0, 0xff

    .line 41
    int-to-byte p0, p0

    .line 42
    aput-byte p0, v0, v2

    .line 44
    and-int/lit8 p0, p1, 0x1f

    .line 46
    const/4 p1, 0x3

    .line 47
    shl-int/2addr p0, p1

    .line 48
    int-to-byte p0, p0

    .line 49
    aput-byte p0, v0, p1

    .line 51
    or-int/2addr p0, v3

    .line 52
    int-to-byte p0, p0

    .line 53
    aput-byte p0, v0, p1

    .line 55
    int-to-byte p0, p0

    .line 56
    aput-byte p0, v0, p1

    .line 58
    or-int/2addr p0, v4

    .line 59
    int-to-byte p0, p0

    .line 60
    aput-byte p0, v0, p1

    .line 62
    shl-int/lit8 p0, v1, 0x4

    .line 64
    int-to-byte p0, p0

    .line 65
    aput-byte p0, v0, v3

    .line 67
    shl-int/lit8 p1, v6, 0x2

    .line 69
    or-int/2addr p0, p1

    .line 70
    int-to-byte p0, p0

    .line 71
    aput-byte p0, v0, v3

    .line 73
    return-object v0
.end method

.method public static k(II)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    move-result-object p1

    .line 9
    filled-new-array {p0, p1}, [Ljava/lang/Object;

    .line 12
    move-result-object p0

    .line 13
    const-string p1, "s263.%d.%d"

    .line 15
    invoke-static {p1, p0}, Landroidx/media3/common/util/r1;->V(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static l(IZII[II)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    sget-object v1, Landroidx/media3/common/util/m;->b:[Ljava/lang/String;

    .line 5
    aget-object p0, v1, p0

    .line 7
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    move-result-object p2

    .line 11
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    move-result-object p3

    .line 15
    if-eqz p1, :cond_0

    .line 17
    const/16 p1, 0x48

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/16 p1, 0x4c

    .line 22
    :goto_0
    invoke-static {p1}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 25
    move-result-object p1

    .line 26
    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    move-result-object p5

    .line 30
    filled-new-array {p0, p2, p3, p1, p5}, [Ljava/lang/Object;

    .line 33
    move-result-object p0

    .line 34
    const-string p1, "hvc1.%s%d.%X.%c%d"

    .line 36
    invoke-static {p1, p0}, Landroidx/media3/common/util/r1;->V(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 39
    move-result-object p0

    .line 40
    invoke-direct {v0, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    array-length p0, p4

    .line 44
    :goto_1
    if-lez p0, :cond_1

    .line 46
    add-int/lit8 p1, p0, -0x1

    .line 48
    aget p1, p4, p1

    .line 50
    if-nez p1, :cond_1

    .line 52
    add-int/lit8 p0, p0, -0x1

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    const/4 p1, 0x0

    .line 56
    :goto_2
    if-ge p1, p0, :cond_2

    .line 58
    aget p2, p4, p1

    .line 60
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    move-result-object p2

    .line 64
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 67
    move-result-object p2

    .line 68
    const-string p3, ".%02X"

    .line 70
    invoke-static {p3, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 73
    move-result-object p2

    .line 74
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    add-int/lit8 p1, p1, 0x1

    .line 79
    goto :goto_2

    .line 80
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    move-result-object p0

    .line 84
    return-object p0
.end method

.method public static m([B)Ljava/lang/String;
    .locals 9
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/util/s0;

    .line 3
    invoke-direct {v0, p0}, Landroidx/media3/common/util/s0;-><init>([B)V

    .line 6
    const/4 p0, 0x0

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, v1

    .line 9
    :goto_0
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->a()I

    .line 12
    move-result v3

    .line 13
    if-lez v3, :cond_8

    .line 15
    if-eqz v1, :cond_0

    .line 17
    if-nez v2, :cond_8

    .line 19
    :cond_0
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 22
    move-result v3

    .line 23
    shr-int/lit8 v4, v3, 0x3

    .line 25
    and-int/lit8 v5, v3, 0x2

    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v7, 0x1

    .line 29
    if-eqz v5, :cond_1

    .line 31
    move v5, v7

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v5, v6

    .line 34
    :goto_1
    and-int/lit8 v3, v3, 0x1

    .line 36
    if-eqz v3, :cond_2

    .line 38
    move v6, v7

    .line 39
    :cond_2
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->Z()I

    .line 42
    move-result v3

    .line 43
    const/4 v7, 0x4

    .line 44
    if-le v4, v7, :cond_3

    .line 46
    const/16 v8, 0x18

    .line 48
    if-ge v4, v8, :cond_3

    .line 50
    if-eqz v5, :cond_3

    .line 52
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->m0()V

    .line 55
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->m0()V

    .line 58
    :cond_3
    if-eqz v6, :cond_4

    .line 60
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->Z()I

    .line 63
    move-result v5

    .line 64
    invoke-virtual {v0, v5}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 67
    :cond_4
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->g()I

    .line 70
    move-result v5

    .line 71
    add-int/2addr v5, v3

    .line 72
    const/16 v3, 0x1f

    .line 74
    if-ne v4, v3, :cond_5

    .line 76
    invoke-virtual {v0, v7}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 79
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 82
    move-result v1

    .line 83
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 86
    move-result v3

    .line 87
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 90
    move-result-object v1

    .line 91
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 94
    move-result-object v3

    .line 95
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 98
    move-result-object v1

    .line 99
    const-string v3, "iamf.%03X.%03X"

    .line 101
    invoke-static {v3, v1}, Landroidx/media3/common/util/r1;->V(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 104
    move-result-object v1

    .line 105
    goto :goto_2

    .line 106
    :cond_5
    if-nez v4, :cond_7

    .line 108
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->m0()V

    .line 111
    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 113
    invoke-virtual {v0, v7, v2}, Landroidx/media3/common/util/s0;->S(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 116
    move-result-object v2

    .line 117
    const-string v4, "mp4a"

    .line 119
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    move-result v4

    .line 123
    if-eqz v4, :cond_7

    .line 125
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->m0()V

    .line 128
    const/4 v4, 0x2

    .line 129
    invoke-virtual {v0, v4}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 132
    new-instance v4, Landroidx/media3/common/util/r0;

    .line 134
    invoke-direct {v4}, Landroidx/media3/common/util/r0;-><init>()V

    .line 137
    invoke-virtual {v4, v0}, Landroidx/media3/common/util/r0;->n(Landroidx/media3/common/util/s0;)V

    .line 140
    const/4 v6, 0x5

    .line 141
    invoke-virtual {v4, v6}, Landroidx/media3/common/util/r0;->h(I)I

    .line 144
    move-result v6

    .line 145
    if-ne v6, v3, :cond_6

    .line 147
    const/4 v3, 0x6

    .line 148
    invoke-virtual {v4, v3}, Landroidx/media3/common/util/r0;->h(I)I

    .line 151
    move-result v3

    .line 152
    add-int/lit8 v6, v3, 0x20

    .line 154
    :cond_6
    new-instance v3, Ljava/lang/StringBuilder;

    .line 156
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 159
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    const-string v2, ".40."

    .line 164
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 170
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 173
    move-result-object v2

    .line 174
    :cond_7
    :goto_2
    invoke-virtual {v0, v5}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 177
    goto/16 :goto_0

    .line 179
    :cond_8
    if-eqz v1, :cond_9

    .line 181
    if-eqz v2, :cond_9

    .line 183
    const-string p0, "."

    .line 185
    invoke-static {v1, p0, v2}, Landroidx/camera/core/impl/utils/i;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 188
    move-result-object p0

    .line 189
    :cond_9
    return-object p0
.end method

.method public static n([BII)[B
    .locals 4

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/util/m;->a:[B

    .line 3
    array-length v1, v0

    .line 4
    add-int/2addr v1, p2

    .line 5
    new-array v1, v1, [B

    .line 7
    const/4 v2, 0x0

    .line 8
    array-length v3, v0

    .line 9
    invoke-static {v0, v2, v1, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 12
    array-length v0, v0

    .line 13
    invoke-static {p0, p1, v1, v0, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 16
    return-object v1
.end method

.method public static o(BBBB)Lcom/google/common/collect/k6;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(BBBB)",
            "Lcom/google/common/collect/k6<",
            "[B>;"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0xc

    .line 3
    new-array v0, v0, [B

    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    aput-byte v1, v0, v2

    .line 9
    aput-byte v1, v0, v1

    .line 11
    const/4 v2, 0x2

    .line 12
    aput-byte p0, v0, v2

    .line 14
    const/4 p0, 0x3

    .line 15
    aput-byte v2, v0, p0

    .line 17
    const/4 v2, 0x4

    .line 18
    aput-byte v1, v0, v2

    .line 20
    const/4 v3, 0x5

    .line 21
    aput-byte p1, v0, v3

    .line 23
    const/4 p1, 0x6

    .line 24
    aput-byte p0, v0, p1

    .line 26
    const/4 p0, 0x7

    .line 27
    aput-byte v1, v0, p0

    .line 29
    const/16 p0, 0x8

    .line 31
    aput-byte p2, v0, p0

    .line 33
    const/16 p0, 0x9

    .line 35
    aput-byte v2, v0, p0

    .line 37
    const/16 p0, 0xa

    .line 39
    aput-byte v1, v0, p0

    .line 41
    const/16 p0, 0xb

    .line 43
    aput-byte p3, v0, p0

    .line 45
    invoke-static {v0}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method

.method public static p(I)I
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_0

    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p0, v0, :cond_0

    .line 7
    sparse-switch p0, :sswitch_data_0

    .line 10
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 12
    const-string v1, "Unknown Dolby Vision level: "

    .line 14
    invoke-static {v1, p0}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 17
    move-result-object p0

    .line 18
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    throw v0

    .line 22
    :sswitch_0
    const/16 p0, 0xd

    .line 24
    return p0

    .line 25
    :sswitch_1
    const/16 p0, 0xc

    .line 27
    return p0

    .line 28
    :sswitch_2
    const/16 p0, 0xb

    .line 30
    return p0

    .line 31
    :sswitch_3
    const/16 p0, 0xa

    .line 33
    return p0

    .line 34
    :sswitch_4
    const/16 p0, 0x9

    .line 36
    return p0

    .line 37
    :sswitch_5
    const/16 p0, 0x8

    .line 39
    return p0

    .line 40
    :sswitch_6
    const/4 p0, 0x7

    .line 41
    return p0

    .line 42
    :sswitch_7
    const/4 p0, 0x6

    .line 43
    return p0

    .line 44
    :sswitch_8
    const/4 p0, 0x5

    .line 45
    return p0

    .line 46
    :sswitch_9
    const/4 p0, 0x4

    .line 47
    return p0

    .line 48
    :sswitch_a
    const/4 p0, 0x3

    .line 49
    return p0

    .line 50
    :cond_0
    return v0

    .line 7
    :sswitch_data_0
    .sparse-switch
        0x4 -> :sswitch_a
        0x8 -> :sswitch_9
        0x10 -> :sswitch_8
        0x20 -> :sswitch_7
        0x40 -> :sswitch_6
        0x80 -> :sswitch_5
        0x100 -> :sswitch_4
        0x200 -> :sswitch_3
        0x400 -> :sswitch_2
        0x800 -> :sswitch_1
        0x1000 -> :sswitch_0
    .end sparse-switch
.end method

.method public static q(I)I
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_a

    .line 4
    const/4 v1, 0x2

    .line 5
    if-eq p0, v1, :cond_9

    .line 7
    const/4 v0, 0x4

    .line 8
    if-eq p0, v0, :cond_8

    .line 10
    const/16 v1, 0x8

    .line 12
    if-eq p0, v1, :cond_7

    .line 14
    const/16 v2, 0x10

    .line 16
    if-eq p0, v2, :cond_6

    .line 18
    const/16 v0, 0x20

    .line 20
    if-eq p0, v0, :cond_5

    .line 22
    const/16 v0, 0x40

    .line 24
    if-eq p0, v0, :cond_4

    .line 26
    const/16 v0, 0x80

    .line 28
    if-eq p0, v0, :cond_3

    .line 30
    const/16 v0, 0x100

    .line 32
    if-eq p0, v0, :cond_2

    .line 34
    const/16 v0, 0x200

    .line 36
    if-eq p0, v0, :cond_1

    .line 38
    const/16 v0, 0x400

    .line 40
    if-ne p0, v0, :cond_0

    .line 42
    const/16 p0, 0xa

    .line 44
    return p0

    .line 45
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 47
    const-string v1, "Unknown Dolby Vision profile: "

    .line 49
    invoke-static {v1, p0}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 52
    move-result-object p0

    .line 53
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 56
    throw v0

    .line 57
    :cond_1
    const/16 p0, 0x9

    .line 59
    return p0

    .line 60
    :cond_2
    return v1

    .line 61
    :cond_3
    const/4 p0, 0x7

    .line 62
    return p0

    .line 63
    :cond_4
    const/4 p0, 0x6

    .line 64
    return p0

    .line 65
    :cond_5
    const/4 p0, 0x5

    .line 66
    return p0

    .line 67
    :cond_6
    return v0

    .line 68
    :cond_7
    const/4 p0, 0x3

    .line 69
    return p0

    .line 70
    :cond_8
    return v1

    .line 71
    :cond_9
    return v0

    .line 72
    :cond_a
    const/4 p0, 0x0

    .line 73
    return p0
.end method

.method private static r(Ljava/lang/String;)Ljava/lang/Integer;
    .locals 7
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x1

    .line 6
    const/4 v4, 0x0

    .line 7
    if-nez p0, :cond_0

    .line 9
    return-object v4

    .line 10
    :cond_0
    const/4 v5, -0x1

    .line 11
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 14
    move-result v6

    .line 15
    sparse-switch v6, :sswitch_data_0

    .line 18
    goto/16 :goto_0

    .line 20
    :sswitch_0
    const-string v6, "13"

    .line 22
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    move-result p0

    .line 26
    if-nez p0, :cond_1

    .line 28
    goto/16 :goto_0

    .line 30
    :cond_1
    const/16 v5, 0xc

    .line 32
    goto/16 :goto_0

    .line 34
    :sswitch_1
    const-string v6, "12"

    .line 36
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    move-result p0

    .line 40
    if-nez p0, :cond_2

    .line 42
    goto/16 :goto_0

    .line 44
    :cond_2
    const/16 v5, 0xb

    .line 46
    goto/16 :goto_0

    .line 48
    :sswitch_2
    const-string v6, "11"

    .line 50
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    move-result p0

    .line 54
    if-nez p0, :cond_3

    .line 56
    goto/16 :goto_0

    .line 58
    :cond_3
    const/16 v5, 0xa

    .line 60
    goto/16 :goto_0

    .line 62
    :sswitch_3
    const-string v6, "10"

    .line 64
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    move-result p0

    .line 68
    if-nez p0, :cond_4

    .line 70
    goto/16 :goto_0

    .line 72
    :cond_4
    const/16 v5, 0x9

    .line 74
    goto/16 :goto_0

    .line 76
    :sswitch_4
    const-string v6, "09"

    .line 78
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    move-result p0

    .line 82
    if-nez p0, :cond_5

    .line 84
    goto/16 :goto_0

    .line 86
    :cond_5
    move v5, v0

    .line 87
    goto/16 :goto_0

    .line 89
    :sswitch_5
    const-string v6, "08"

    .line 91
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    move-result p0

    .line 95
    if-nez p0, :cond_6

    .line 97
    goto :goto_0

    .line 98
    :cond_6
    const/4 v5, 0x7

    .line 99
    goto :goto_0

    .line 100
    :sswitch_6
    const-string v6, "07"

    .line 102
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    move-result p0

    .line 106
    if-nez p0, :cond_7

    .line 108
    goto :goto_0

    .line 109
    :cond_7
    const/4 v5, 0x6

    .line 110
    goto :goto_0

    .line 111
    :sswitch_7
    const-string v6, "06"

    .line 113
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    move-result p0

    .line 117
    if-nez p0, :cond_8

    .line 119
    goto :goto_0

    .line 120
    :cond_8
    const/4 v5, 0x5

    .line 121
    goto :goto_0

    .line 122
    :sswitch_8
    const-string v6, "05"

    .line 124
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    move-result p0

    .line 128
    if-nez p0, :cond_9

    .line 130
    goto :goto_0

    .line 131
    :cond_9
    move v5, v1

    .line 132
    goto :goto_0

    .line 133
    :sswitch_9
    const-string v6, "04"

    .line 135
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 138
    move-result p0

    .line 139
    if-nez p0, :cond_a

    .line 141
    goto :goto_0

    .line 142
    :cond_a
    const/4 v5, 0x3

    .line 143
    goto :goto_0

    .line 144
    :sswitch_a
    const-string v6, "03"

    .line 146
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 149
    move-result p0

    .line 150
    if-nez p0, :cond_b

    .line 152
    goto :goto_0

    .line 153
    :cond_b
    move v5, v2

    .line 154
    goto :goto_0

    .line 155
    :sswitch_b
    const-string v6, "02"

    .line 157
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 160
    move-result p0

    .line 161
    if-nez p0, :cond_c

    .line 163
    goto :goto_0

    .line 164
    :cond_c
    move v5, v3

    .line 165
    goto :goto_0

    .line 166
    :sswitch_c
    const-string v6, "01"

    .line 168
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 171
    move-result p0

    .line 172
    if-nez p0, :cond_d

    .line 174
    goto :goto_0

    .line 175
    :cond_d
    const/4 v5, 0x0

    .line 176
    :goto_0
    packed-switch v5, :pswitch_data_0

    .line 179
    return-object v4

    .line 180
    :pswitch_0
    const/16 p0, 0x1000

    .line 182
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 185
    move-result-object p0

    .line 186
    return-object p0

    .line 187
    :pswitch_1
    const/16 p0, 0x800

    .line 189
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 192
    move-result-object p0

    .line 193
    return-object p0

    .line 194
    :pswitch_2
    const/16 p0, 0x400

    .line 196
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 199
    move-result-object p0

    .line 200
    return-object p0

    .line 201
    :pswitch_3
    const/16 p0, 0x200

    .line 203
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 206
    move-result-object p0

    .line 207
    return-object p0

    .line 208
    :pswitch_4
    const/16 p0, 0x100

    .line 210
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 213
    move-result-object p0

    .line 214
    return-object p0

    .line 215
    :pswitch_5
    const/16 p0, 0x80

    .line 217
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 220
    move-result-object p0

    .line 221
    return-object p0

    .line 222
    :pswitch_6
    const/16 p0, 0x40

    .line 224
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 227
    move-result-object p0

    .line 228
    return-object p0

    .line 229
    :pswitch_7
    const/16 p0, 0x20

    .line 231
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 234
    move-result-object p0

    .line 235
    return-object p0

    .line 236
    :pswitch_8
    const/16 p0, 0x10

    .line 238
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 241
    move-result-object p0

    .line 242
    return-object p0

    .line 243
    :pswitch_9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 246
    move-result-object p0

    .line 247
    return-object p0

    .line 248
    :pswitch_a
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 251
    move-result-object p0

    .line 252
    return-object p0

    .line 253
    :pswitch_b
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 256
    move-result-object p0

    .line 257
    return-object p0

    .line 258
    :pswitch_c
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 261
    move-result-object p0

    .line 262
    return-object p0

    .line 15
    :sswitch_data_0
    .sparse-switch
        0x601 -> :sswitch_c
        0x602 -> :sswitch_b
        0x603 -> :sswitch_a
        0x604 -> :sswitch_9
        0x605 -> :sswitch_8
        0x606 -> :sswitch_7
        0x607 -> :sswitch_6
        0x608 -> :sswitch_5
        0x609 -> :sswitch_4
        0x61f -> :sswitch_3
        0x620 -> :sswitch_2
        0x621 -> :sswitch_1
        0x622 -> :sswitch_0
    .end sparse-switch

    .line 176
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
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

.method private static s(Ljava/lang/String;)Ljava/lang/Integer;
    .locals 7
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x1

    .line 6
    const/4 v4, 0x0

    .line 7
    if-nez p0, :cond_0

    .line 9
    return-object v4

    .line 10
    :cond_0
    const/4 v5, -0x1

    .line 11
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 14
    move-result v6

    .line 15
    sparse-switch v6, :sswitch_data_0

    .line 18
    goto/16 :goto_0

    .line 20
    :sswitch_0
    const-string v6, "10"

    .line 22
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    move-result p0

    .line 26
    if-nez p0, :cond_1

    .line 28
    goto/16 :goto_0

    .line 30
    :cond_1
    const/16 v5, 0xa

    .line 32
    goto/16 :goto_0

    .line 34
    :sswitch_1
    const-string v6, "09"

    .line 36
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    move-result p0

    .line 40
    if-nez p0, :cond_2

    .line 42
    goto/16 :goto_0

    .line 44
    :cond_2
    const/16 v5, 0x9

    .line 46
    goto/16 :goto_0

    .line 48
    :sswitch_2
    const-string v6, "08"

    .line 50
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    move-result p0

    .line 54
    if-nez p0, :cond_3

    .line 56
    goto/16 :goto_0

    .line 58
    :cond_3
    move v5, v0

    .line 59
    goto/16 :goto_0

    .line 61
    :sswitch_3
    const-string v6, "07"

    .line 63
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    move-result p0

    .line 67
    if-nez p0, :cond_4

    .line 69
    goto :goto_0

    .line 70
    :cond_4
    const/4 v5, 0x7

    .line 71
    goto :goto_0

    .line 72
    :sswitch_4
    const-string v6, "06"

    .line 74
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 77
    move-result p0

    .line 78
    if-nez p0, :cond_5

    .line 80
    goto :goto_0

    .line 81
    :cond_5
    const/4 v5, 0x6

    .line 82
    goto :goto_0

    .line 83
    :sswitch_5
    const-string v6, "05"

    .line 85
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    move-result p0

    .line 89
    if-nez p0, :cond_6

    .line 91
    goto :goto_0

    .line 92
    :cond_6
    const/4 v5, 0x5

    .line 93
    goto :goto_0

    .line 94
    :sswitch_6
    const-string v6, "04"

    .line 96
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 99
    move-result p0

    .line 100
    if-nez p0, :cond_7

    .line 102
    goto :goto_0

    .line 103
    :cond_7
    move v5, v1

    .line 104
    goto :goto_0

    .line 105
    :sswitch_7
    const-string v6, "03"

    .line 107
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 110
    move-result p0

    .line 111
    if-nez p0, :cond_8

    .line 113
    goto :goto_0

    .line 114
    :cond_8
    const/4 v5, 0x3

    .line 115
    goto :goto_0

    .line 116
    :sswitch_8
    const-string v6, "02"

    .line 118
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 121
    move-result p0

    .line 122
    if-nez p0, :cond_9

    .line 124
    goto :goto_0

    .line 125
    :cond_9
    move v5, v2

    .line 126
    goto :goto_0

    .line 127
    :sswitch_9
    const-string v6, "01"

    .line 129
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 132
    move-result p0

    .line 133
    if-nez p0, :cond_a

    .line 135
    goto :goto_0

    .line 136
    :cond_a
    move v5, v3

    .line 137
    goto :goto_0

    .line 138
    :sswitch_a
    const-string v6, "00"

    .line 140
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 143
    move-result p0

    .line 144
    if-nez p0, :cond_b

    .line 146
    goto :goto_0

    .line 147
    :cond_b
    const/4 v5, 0x0

    .line 148
    :goto_0
    packed-switch v5, :pswitch_data_0

    .line 151
    return-object v4

    .line 152
    :pswitch_0
    const/16 p0, 0x400

    .line 154
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 157
    move-result-object p0

    .line 158
    return-object p0

    .line 159
    :pswitch_1
    const/16 p0, 0x200

    .line 161
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 164
    move-result-object p0

    .line 165
    return-object p0

    .line 166
    :pswitch_2
    const/16 p0, 0x100

    .line 168
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 171
    move-result-object p0

    .line 172
    return-object p0

    .line 173
    :pswitch_3
    const/16 p0, 0x80

    .line 175
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 178
    move-result-object p0

    .line 179
    return-object p0

    .line 180
    :pswitch_4
    const/16 p0, 0x40

    .line 182
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 185
    move-result-object p0

    .line 186
    return-object p0

    .line 187
    :pswitch_5
    const/16 p0, 0x20

    .line 189
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 192
    move-result-object p0

    .line 193
    return-object p0

    .line 194
    :pswitch_6
    const/16 p0, 0x10

    .line 196
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 199
    move-result-object p0

    .line 200
    return-object p0

    .line 201
    :pswitch_7
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 204
    move-result-object p0

    .line 205
    return-object p0

    .line 206
    :pswitch_8
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 209
    move-result-object p0

    .line 210
    return-object p0

    .line 211
    :pswitch_9
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 214
    move-result-object p0

    .line 215
    return-object p0

    .line 216
    :pswitch_a
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 219
    move-result-object p0

    .line 220
    return-object p0

    .line 15
    :sswitch_data_0
    .sparse-switch
        0x600 -> :sswitch_a
        0x601 -> :sswitch_9
        0x602 -> :sswitch_8
        0x603 -> :sswitch_7
        0x604 -> :sswitch_6
        0x605 -> :sswitch_5
        0x606 -> :sswitch_4
        0x607 -> :sswitch_3
        0x608 -> :sswitch_2
        0x609 -> :sswitch_1
        0x61f -> :sswitch_0
    .end sparse-switch

    .line 148
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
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

.method private static t([BI)I
    .locals 2

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    sget-object v1, Landroidx/media3/common/util/m;->a:[B

    .line 4
    array-length v1, v1

    .line 5
    sub-int/2addr v0, v1

    .line 6
    :goto_0
    if-gt p1, v0, :cond_1

    .line 8
    invoke-static {p0, p1}, Landroidx/media3/common/util/m;->L([BI)Z

    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 14
    return p1

    .line 15
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 p0, -0x1

    .line 19
    return p0
.end method

.method private static u(Ljava/lang/String;[Ljava/lang/String;)Landroid/util/Pair;
    .locals 5
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x3

    .line 3
    const/4 v2, 0x0

    .line 4
    const-string v3, "Ignoring malformed MP4A codec string: "

    .line 6
    const-string v4, "CodecSpecificDataUtil"

    .line 8
    if-eq v0, v1, :cond_0

    .line 10
    invoke-static {v3, p0, v4}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    return-object v2

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    :try_start_0
    aget-object v0, p1, v0

    .line 17
    const/16 v1, 0x10

    .line 19
    invoke-static {v0, v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 22
    move-result v0

    .line 23
    invoke-static {v0}, Landroidx/media3/common/h1;->i(I)Ljava/lang/String;

    .line 26
    move-result-object v0

    .line 27
    const-string v1, "audio/mp4a-latm"

    .line 29
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 35
    const/4 v0, 0x2

    .line 36
    aget-object p1, p1, v0

    .line 38
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 41
    move-result p1

    .line 42
    invoke-static {p1}, Landroidx/media3/common/util/m;->M(I)I

    .line 45
    move-result p1

    .line 46
    const/4 v0, -0x1

    .line 47
    if-eq p1, v0, :cond_1

    .line 49
    new-instance v0, Landroid/util/Pair;

    .line 51
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    move-result-object p1

    .line 55
    const/4 v1, 0x0

    .line 56
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    move-result-object v1

    .line 60
    invoke-direct {v0, p1, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    return-object v0

    .line 64
    :catch_0
    invoke-static {v3, p0, v4}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    :cond_1
    return-object v2
.end method

.method private static v(Ljava/lang/String;[Ljava/lang/String;)Landroid/util/Pair;
    .locals 6
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x4

    .line 3
    const-string v2, "Ignoring malformed AC-4 codec string: "

    .line 5
    const/4 v3, 0x0

    .line 6
    const-string v4, "CodecSpecificDataUtil"

    .line 8
    if-eq v0, v1, :cond_0

    .line 10
    invoke-static {v2, p0, v4}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    return-object v3

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    :try_start_0
    aget-object v0, p1, v0

    .line 17
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x2

    .line 22
    aget-object v1, p1, v1

    .line 24
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 27
    move-result v1

    .line 28
    const/4 v5, 0x3

    .line 29
    aget-object p1, p1, v5

    .line 31
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 34
    move-result p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    invoke-static {v0, v1}, Landroidx/media3/common/util/m;->a(II)I

    .line 38
    move-result p1

    .line 39
    const/4 v2, -0x1

    .line 40
    if-ne p1, v2, :cond_1

    .line 42
    new-instance p0, Ljava/lang/StringBuilder;

    .line 44
    const-string p1, "Unknown AC-4 profile: "

    .line 46
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    const-string p1, "."

    .line 54
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 60
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    move-result-object p0

    .line 64
    invoke-static {v4, p0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    return-object v3

    .line 68
    :cond_1
    invoke-static {p0}, Landroidx/media3/common/util/m;->b(I)I

    .line 71
    move-result v0

    .line 72
    if-ne v0, v2, :cond_2

    .line 74
    const-string p1, "Unknown AC-4 level: "

    .line 76
    invoke-static {p1, p0, v4}, Landroidx/media3/common/audio/g;->a(Ljava/lang/String;ILjava/lang/String;)V

    .line 79
    return-object v3

    .line 80
    :cond_2
    new-instance p0, Landroid/util/Pair;

    .line 82
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    move-result-object p1

    .line 86
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    move-result-object v0

    .line 90
    invoke-direct {p0, p1, v0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 93
    return-object p0

    .line 94
    :catch_0
    invoke-static {v2, p0, v4}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    return-object v3
.end method

.method private static w(Ljava/lang/String;[Ljava/lang/String;)Landroid/util/Pair;
    .locals 9
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const-string v1, "Ignoring malformed APV codec string: "

    .line 4
    const/4 v2, 0x0

    .line 5
    const-string v3, "CodecSpecificDataUtil"

    .line 7
    const/4 v4, 0x4

    .line 8
    if-ge v0, v4, :cond_0

    .line 10
    invoke-static {v1, p0, v3}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    return-object v2

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    :try_start_0
    aget-object v5, p1, v0

    .line 17
    invoke-virtual {v5, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 20
    move-result-object v5

    .line 21
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 24
    move-result v5

    .line 25
    const/4 v6, 0x2

    .line 26
    aget-object v7, p1, v6

    .line 28
    invoke-virtual {v7, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 31
    move-result-object v7

    .line 32
    invoke-static {v7}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 35
    move-result v7

    .line 36
    const/4 v8, 0x3

    .line 37
    aget-object p1, p1, v8

    .line 39
    invoke-virtual {p1, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 42
    move-result-object p1

    .line 43
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 46
    move-result p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    const/16 p1, 0x21

    .line 49
    if-ne v5, p1, :cond_1

    .line 51
    move p1, v0

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const/16 p1, 0x2c

    .line 55
    if-ne v5, p1, :cond_3

    .line 57
    const/16 p1, 0x2000

    .line 59
    :goto_0
    div-int/lit8 v1, v7, 0x1e

    .line 61
    mul-int/2addr v1, v6

    .line 62
    rem-int/lit8 v7, v7, 0x1e

    .line 64
    if-nez v7, :cond_2

    .line 66
    add-int/lit8 v1, v1, -0x1

    .line 68
    :cond_2
    const/16 v2, 0x100

    .line 70
    sub-int/2addr v1, v0

    .line 71
    shl-int v1, v2, v1

    .line 73
    shl-int p0, v0, p0

    .line 75
    or-int/2addr p0, v1

    .line 76
    new-instance v0, Landroid/util/Pair;

    .line 78
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 81
    move-result-object p1

    .line 82
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    move-result-object p0

    .line 86
    invoke-direct {v0, p1, p0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 89
    return-object v0

    .line 90
    :cond_3
    const-string p0, "Ignoring invalid APV profile: "

    .line 92
    invoke-static {p0, v5, v3}, Landroidx/media3/common/audio/g;->a(Ljava/lang/String;ILjava/lang/String;)V

    .line 95
    return-object v2

    .line 96
    :catch_0
    move-exception p1

    .line 97
    new-instance v0, Ljava/lang/StringBuilder;

    .line 99
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 102
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 108
    move-result-object p0

    .line 109
    invoke-static {v3, p0, p1}, Landroidx/media3/common/util/c0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 112
    return-object v2
.end method

.method private static x(Ljava/lang/String;[Ljava/lang/String;Landroidx/media3/common/a0;)Landroid/util/Pair;
    .locals 8
    .param p2    # Landroidx/media3/common/a0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            "Landroidx/media3/common/a0;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x4

    .line 3
    const-string v2, "Ignoring malformed AV1 codec string: "

    .line 5
    const/4 v3, 0x0

    .line 6
    const-string v4, "CodecSpecificDataUtil"

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    invoke-static {v2, p0, v4}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    return-object v3

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    :try_start_0
    aget-object v1, p1, v0

    .line 17
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 20
    move-result v1

    .line 21
    const/4 v5, 0x2

    .line 22
    aget-object v6, p1, v5

    .line 24
    const/4 v7, 0x0

    .line 25
    invoke-virtual {v6, v7, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 28
    move-result-object v6

    .line 29
    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 32
    move-result v6

    .line 33
    const/4 v7, 0x3

    .line 34
    aget-object p1, p1, v7

    .line 36
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 39
    move-result p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    if-eqz v1, :cond_1

    .line 42
    const-string p0, "Unknown AV1 profile: "

    .line 44
    invoke-static {p0, v1, v4}, Landroidx/media3/common/audio/g;->a(Ljava/lang/String;ILjava/lang/String;)V

    .line 47
    return-object v3

    .line 48
    :cond_1
    const/16 p1, 0x8

    .line 50
    if-eq p0, p1, :cond_2

    .line 52
    const/16 v1, 0xa

    .line 54
    if-eq p0, v1, :cond_2

    .line 56
    const-string p1, "Unknown AV1 bit depth: "

    .line 58
    invoke-static {p1, p0, v4}, Landroidx/media3/common/audio/g;->a(Ljava/lang/String;ILjava/lang/String;)V

    .line 61
    return-object v3

    .line 62
    :cond_2
    if-ne p0, p1, :cond_3

    .line 64
    goto :goto_0

    .line 65
    :cond_3
    if-eqz p2, :cond_5

    .line 67
    iget-object p0, p2, Landroidx/media3/common/a0;->d:[B

    .line 69
    if-nez p0, :cond_4

    .line 71
    iget p0, p2, Landroidx/media3/common/a0;->c:I

    .line 73
    const/4 p1, 0x7

    .line 74
    if-eq p0, p1, :cond_4

    .line 76
    const/4 p1, 0x6

    .line 77
    if-ne p0, p1, :cond_5

    .line 79
    :cond_4
    const/16 v0, 0x1000

    .line 81
    goto :goto_0

    .line 82
    :cond_5
    move v0, v5

    .line 83
    :goto_0
    invoke-static {v6}, Landroidx/media3/common/util/m;->c(I)I

    .line 86
    move-result p0

    .line 87
    const/4 p1, -0x1

    .line 88
    if-ne p0, p1, :cond_6

    .line 90
    const-string p0, "Unknown AV1 level: "

    .line 92
    invoke-static {p0, v6, v4}, Landroidx/media3/common/audio/g;->a(Ljava/lang/String;ILjava/lang/String;)V

    .line 95
    return-object v3

    .line 96
    :cond_6
    new-instance p1, Landroid/util/Pair;

    .line 98
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    move-result-object p2

    .line 102
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    move-result-object p0

    .line 106
    invoke-direct {p1, p2, p0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 109
    return-object p1

    .line 110
    :catch_0
    invoke-static {v2, p0, v4}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 113
    return-object v3
.end method

.method private static y(Ljava/lang/String;[Ljava/lang/String;)Landroid/util/Pair;
    .locals 7
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    const-string v2, "CodecSpecificDataUtil"

    .line 5
    const-string v3, "Ignoring malformed AVC codec string: "

    .line 7
    const/4 v4, 0x2

    .line 8
    if-ge v0, v4, :cond_0

    .line 10
    invoke-static {v3, p0, v2}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    return-object v1

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    :try_start_0
    aget-object v5, p1, v0

    .line 17
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 20
    move-result v5

    .line 21
    const/4 v6, 0x6

    .line 22
    if-ne v5, v6, :cond_1

    .line 24
    aget-object v5, p1, v0

    .line 26
    const/4 v6, 0x0

    .line 27
    invoke-virtual {v5, v6, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 30
    move-result-object v4

    .line 31
    const/16 v5, 0x10

    .line 33
    invoke-static {v4, v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 36
    move-result v4

    .line 37
    aget-object p1, p1, v0

    .line 39
    const/4 v0, 0x4

    .line 40
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 43
    move-result-object p1

    .line 44
    invoke-static {p1, v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 47
    move-result p0

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    array-length v5, p1

    .line 50
    const/4 v6, 0x3

    .line 51
    if-lt v5, v6, :cond_4

    .line 53
    aget-object v0, p1, v0

    .line 55
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 58
    move-result v0

    .line 59
    aget-object p1, p1, v4

    .line 61
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 64
    move-result p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 65
    move v4, v0

    .line 66
    :goto_0
    invoke-static {v4}, Landroidx/media3/common/util/m;->e(I)I

    .line 69
    move-result p1

    .line 70
    const/4 v0, -0x1

    .line 71
    if-ne p1, v0, :cond_2

    .line 73
    const-string p0, "Unknown AVC profile: "

    .line 75
    invoke-static {p0, v4, v2}, Landroidx/media3/common/audio/g;->a(Ljava/lang/String;ILjava/lang/String;)V

    .line 78
    return-object v1

    .line 79
    :cond_2
    invoke-static {p0}, Landroidx/media3/common/util/m;->d(I)I

    .line 82
    move-result v3

    .line 83
    if-ne v3, v0, :cond_3

    .line 85
    const-string p1, "Unknown AVC level: "

    .line 87
    invoke-static {p1, p0, v2}, Landroidx/media3/common/audio/g;->a(Ljava/lang/String;ILjava/lang/String;)V

    .line 90
    return-object v1

    .line 91
    :cond_3
    new-instance p0, Landroid/util/Pair;

    .line 93
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    move-result-object p1

    .line 97
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    move-result-object v0

    .line 101
    invoke-direct {p0, p1, v0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 104
    return-object p0

    .line 105
    :cond_4
    :try_start_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 107
    invoke-direct {p1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 110
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    move-result-object p1

    .line 117
    invoke-static {v2, p1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    .line 120
    return-object v1

    .line 121
    :catch_0
    invoke-static {v3, p0, v2}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 124
    return-object v1
.end method

.method public static z(Landroidx/media3/common/m0;)Landroid/util/Pair;
    .locals 6
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/m0;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 4
    const/4 v2, 0x0

    .line 5
    if-nez v1, :cond_0

    .line 7
    return-object v2

    .line 8
    :cond_0
    const-string v3, "\\."

    .line 10
    invoke-virtual {v1, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 13
    move-result-object v1

    .line 14
    const-string v3, "video/dolby-vision"

    .line 16
    iget-object v4, p0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 18
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_1

    .line 24
    iget-object p0, p0, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 26
    invoke-static {p0, v1}, Landroidx/media3/common/util/m;->B(Ljava/lang/String;[Ljava/lang/String;)Landroid/util/Pair;

    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_1
    aget-object v3, v1, v0

    .line 33
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    const/4 v4, -0x1

    .line 37
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 40
    move-result v5

    .line 41
    sparse-switch v5, :sswitch_data_0

    .line 44
    :goto_0
    move v0, v4

    .line 45
    goto/16 :goto_1

    .line 47
    :sswitch_0
    const-string v0, "vvi1"

    .line 49
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    move-result v0

    .line 53
    if-nez v0, :cond_2

    .line 55
    goto :goto_0

    .line 56
    :cond_2
    const/16 v0, 0xc

    .line 58
    goto/16 :goto_1

    .line 60
    :sswitch_1
    const-string v0, "vvc1"

    .line 62
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    move-result v0

    .line 66
    if-nez v0, :cond_3

    .line 68
    goto :goto_0

    .line 69
    :cond_3
    const/16 v0, 0xb

    .line 71
    goto/16 :goto_1

    .line 73
    :sswitch_2
    const-string v0, "vp09"

    .line 75
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    move-result v0

    .line 79
    if-nez v0, :cond_4

    .line 81
    goto :goto_0

    .line 82
    :cond_4
    const/16 v0, 0xa

    .line 84
    goto/16 :goto_1

    .line 86
    :sswitch_3
    const-string v0, "s263"

    .line 88
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    move-result v0

    .line 92
    if-nez v0, :cond_5

    .line 94
    goto :goto_0

    .line 95
    :cond_5
    const/16 v0, 0x9

    .line 97
    goto/16 :goto_1

    .line 99
    :sswitch_4
    const-string v0, "mp4a"

    .line 101
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    move-result v0

    .line 105
    if-nez v0, :cond_6

    .line 107
    goto :goto_0

    .line 108
    :cond_6
    const/16 v0, 0x8

    .line 110
    goto :goto_1

    .line 111
    :sswitch_5
    const-string v0, "iamf"

    .line 113
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    move-result v0

    .line 117
    if-nez v0, :cond_7

    .line 119
    goto :goto_0

    .line 120
    :cond_7
    const/4 v0, 0x7

    .line 121
    goto :goto_1

    .line 122
    :sswitch_6
    const-string v0, "hvc1"

    .line 124
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    move-result v0

    .line 128
    if-nez v0, :cond_8

    .line 130
    goto :goto_0

    .line 131
    :cond_8
    const/4 v0, 0x6

    .line 132
    goto :goto_1

    .line 133
    :sswitch_7
    const-string v0, "hev1"

    .line 135
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 138
    move-result v0

    .line 139
    if-nez v0, :cond_9

    .line 141
    goto :goto_0

    .line 142
    :cond_9
    const/4 v0, 0x5

    .line 143
    goto :goto_1

    .line 144
    :sswitch_8
    const-string v0, "avc2"

    .line 146
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 149
    move-result v0

    .line 150
    if-nez v0, :cond_a

    .line 152
    goto :goto_0

    .line 153
    :cond_a
    const/4 v0, 0x4

    .line 154
    goto :goto_1

    .line 155
    :sswitch_9
    const-string v0, "avc1"

    .line 157
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 160
    move-result v0

    .line 161
    if-nez v0, :cond_b

    .line 163
    goto :goto_0

    .line 164
    :cond_b
    const/4 v0, 0x3

    .line 165
    goto :goto_1

    .line 166
    :sswitch_a
    const-string v0, "av01"

    .line 168
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 171
    move-result v0

    .line 172
    if-nez v0, :cond_c

    .line 174
    goto/16 :goto_0

    .line 176
    :cond_c
    const/4 v0, 0x2

    .line 177
    goto :goto_1

    .line 178
    :sswitch_b
    const-string v0, "apv1"

    .line 180
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 183
    move-result v0

    .line 184
    if-nez v0, :cond_d

    .line 186
    goto/16 :goto_0

    .line 188
    :cond_d
    const/4 v0, 0x1

    .line 189
    goto :goto_1

    .line 190
    :sswitch_c
    const-string v5, "ac-4"

    .line 192
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 195
    move-result v3

    .line 196
    if-nez v3, :cond_e

    .line 198
    goto/16 :goto_0

    .line 200
    :cond_e
    :goto_1
    packed-switch v0, :pswitch_data_0

    .line 203
    return-object v2

    .line 204
    :pswitch_0
    iget-object v0, p0, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 206
    iget-object p0, p0, Landroidx/media3/common/m0;->F:Landroidx/media3/common/a0;

    .line 208
    invoke-static {v0, v1, p0}, Landroidx/media3/common/util/m;->J(Ljava/lang/String;[Ljava/lang/String;Landroidx/media3/common/a0;)Landroid/util/Pair;

    .line 211
    move-result-object p0

    .line 212
    return-object p0

    .line 213
    :pswitch_1
    iget-object p0, p0, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 215
    invoke-static {p0, v1}, Landroidx/media3/common/util/m;->I(Ljava/lang/String;[Ljava/lang/String;)Landroid/util/Pair;

    .line 218
    move-result-object p0

    .line 219
    return-object p0

    .line 220
    :pswitch_2
    iget-object p0, p0, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 222
    invoke-static {p0, v1}, Landroidx/media3/common/util/m;->C(Ljava/lang/String;[Ljava/lang/String;)Landroid/util/Pair;

    .line 225
    move-result-object p0

    .line 226
    return-object p0

    .line 227
    :pswitch_3
    iget-object p0, p0, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 229
    invoke-static {p0, v1}, Landroidx/media3/common/util/m;->u(Ljava/lang/String;[Ljava/lang/String;)Landroid/util/Pair;

    .line 232
    move-result-object p0

    .line 233
    return-object p0

    .line 234
    :pswitch_4
    iget-object p0, p0, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 236
    invoke-static {p0, v1}, Landroidx/media3/common/util/m;->E(Ljava/lang/String;[Ljava/lang/String;)Landroid/util/Pair;

    .line 239
    move-result-object p0

    .line 240
    return-object p0

    .line 241
    :pswitch_5
    iget-object v0, p0, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 243
    iget-object p0, p0, Landroidx/media3/common/m0;->F:Landroidx/media3/common/a0;

    .line 245
    invoke-static {v0, v1, p0}, Landroidx/media3/common/util/m;->D(Ljava/lang/String;[Ljava/lang/String;Landroidx/media3/common/a0;)Landroid/util/Pair;

    .line 248
    move-result-object p0

    .line 249
    return-object p0

    .line 250
    :pswitch_6
    iget-object p0, p0, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 252
    invoke-static {p0, v1}, Landroidx/media3/common/util/m;->y(Ljava/lang/String;[Ljava/lang/String;)Landroid/util/Pair;

    .line 255
    move-result-object p0

    .line 256
    return-object p0

    .line 257
    :pswitch_7
    iget-object v0, p0, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 259
    iget-object p0, p0, Landroidx/media3/common/m0;->F:Landroidx/media3/common/a0;

    .line 261
    invoke-static {v0, v1, p0}, Landroidx/media3/common/util/m;->x(Ljava/lang/String;[Ljava/lang/String;Landroidx/media3/common/a0;)Landroid/util/Pair;

    .line 264
    move-result-object p0

    .line 265
    return-object p0

    .line 266
    :pswitch_8
    iget-object p0, p0, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 268
    invoke-static {p0, v1}, Landroidx/media3/common/util/m;->w(Ljava/lang/String;[Ljava/lang/String;)Landroid/util/Pair;

    .line 271
    move-result-object p0

    .line 272
    return-object p0

    .line 273
    :pswitch_9
    iget-object p0, p0, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 275
    invoke-static {p0, v1}, Landroidx/media3/common/util/m;->v(Ljava/lang/String;[Ljava/lang/String;)Landroid/util/Pair;

    .line 278
    move-result-object p0

    .line 279
    return-object p0

    .line 41
    nop

    :sswitch_data_0
    .sparse-switch
        0x2d9149 -> :sswitch_c
        0x2dcaea -> :sswitch_b
        0x2dd8f6 -> :sswitch_a
        0x2ddf23 -> :sswitch_9
        0x2ddf24 -> :sswitch_8
        0x30d038 -> :sswitch_7
        0x310dbc -> :sswitch_6
        0x3134b1 -> :sswitch_5
        0x333790 -> :sswitch_4
        0x35091c -> :sswitch_3
        0x374e43 -> :sswitch_2
        0x376aee -> :sswitch_1
        0x376ba8 -> :sswitch_0
    .end sparse-switch

    .line 200
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
