.class public final Li2/a$k;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li2/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "k"
.end annotation


# static fields
.field public static A:[I = null

.field public static B:I = 0x0

.field public static C:I = 0x1

.field public static D:I = 0x2

.field public static E:[I = null

.field public static F:I = 0x0

.field public static G:I = 0x1

.field public static H:[I = null

.field public static I:I = 0x0

.field public static J:I = 0x1

.field public static K:I = 0x2

.field public static L:I = 0x3

.field public static M:I = 0x4

.field public static N:I = 0x5

.field public static O:I = 0x6

.field public static P:I = 0x7

.field public static Q:I = 0x8

.field public static R:I = 0x9

.field public static S:I = 0xa

.field public static T:I = 0xb

.field public static U:[I = null

.field public static V:I = 0x0

.field public static W:I = 0x1

.field public static a:[I = null

.field public static b:I = 0x0

.field public static c:I = 0x1

.field public static d:I = 0x2

.field public static e:I = 0x3

.field public static f:I = 0x4

.field public static g:[I = null

.field public static h:I = 0x0

.field public static i:I = 0x1

.field public static j:I = 0x2

.field public static k:I = 0x3

.field public static l:I = 0x4

.field public static m:I = 0x5

.field public static n:I = 0x6

.field public static o:I = 0x7

.field public static p:[I = null

.field public static q:I = 0x0

.field public static r:I = 0x1

.field public static s:I = 0x2

.field public static t:I = 0x3

.field public static u:I = 0x4

.field public static v:I = 0x5

.field public static w:I = 0x6

.field public static x:I = 0x7

.field public static y:I = 0x8

.field public static z:I = 0x9


# direct methods
.method public static constructor <clinit>()V
    .locals 5

    .prologue
    .line 1
    const v0, 0x7f040038

    .line 4
    const v1, 0x7f04031c

    .line 7
    const v2, 0x10101a5

    .line 10
    const v3, 0x101031f

    .line 13
    const v4, 0x1010647

    .line 16
    filled-new-array {v2, v3, v4, v0, v1}, [I

    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Li2/a$k;->a:[I

    .line 22
    const/16 v0, 0x8

    .line 24
    new-array v0, v0, [I

    .line 26
    fill-array-data v0, :array_0

    .line 29
    sput-object v0, Li2/a$k;->g:[I

    .line 31
    const/16 v0, 0xa

    .line 33
    new-array v0, v0, [I

    .line 35
    fill-array-data v0, :array_1

    .line 38
    sput-object v0, Li2/a$k;->p:[I

    .line 40
    const v0, 0x1010003

    .line 43
    const v1, 0x10100d0

    .line 46
    const v3, 0x10100d1

    .line 49
    filled-new-array {v0, v1, v3}, [I

    .line 52
    move-result-object v1

    .line 53
    sput-object v1, Li2/a$k;->A:[I

    .line 55
    filled-new-array {v0, v3}, [I

    .line 58
    move-result-object v0

    .line 59
    sput-object v0, Li2/a$k;->E:[I

    .line 61
    const/16 v0, 0xc

    .line 63
    new-array v0, v0, [I

    .line 65
    fill-array-data v0, :array_2

    .line 68
    sput-object v0, Li2/a$k;->H:[I

    .line 70
    const v0, 0x1010514

    .line 73
    filled-new-array {v2, v0}, [I

    .line 76
    move-result-object v0

    .line 77
    sput-object v0, Li2/a$k;->U:[I

    .line 79
    return-void

    .line 26
    nop

    :array_0
    .array-data 4
        0x7f04028a
        0x7f04028b
        0x7f04028c
        0x7f04028d
        0x7f04028e
        0x7f04028f
        0x7f040290
        0x7f040291
    .end array-data

    .line 35
    :array_1
    .array-data 4
        0x1010532
        0x1010533
        0x101053f
        0x101056f
        0x1010570
        0x7f040288
        0x7f040292
        0x7f040293
        0x7f040294
        0x7f040692
    .end array-data

    .line 65
    :array_2
    .array-data 4
        0x101019d
        0x101019e
        0x10101a1
        0x10101a2
        0x10101a3
        0x10101a4
        0x1010201
        0x101020b
        0x1010510
        0x1010511
        0x1010512
        0x1010513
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
