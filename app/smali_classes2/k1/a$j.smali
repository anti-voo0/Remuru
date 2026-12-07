.class public final Lk1/a$j;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "j"
.end annotation


# static fields
.field public static A:I = 0x7

.field public static B:I = 0x8

.field public static C:I = 0x9

.field public static D:[I = null

.field public static E:I = 0x0

.field public static F:I = 0x1

.field public static G:I = 0x2

.field public static H:I = 0x3

.field public static I:I = 0x4

.field public static J:I = 0x5

.field public static K:I = 0x6

.field public static L:I = 0x7

.field public static M:I = 0x8

.field public static N:I = 0x9

.field public static O:I = 0xa

.field public static P:I = 0xb

.field public static Q:[I = null

.field public static R:I = 0x0

.field public static S:I = 0x1

.field public static a:[I = null

.field public static b:I = 0x0

.field public static c:I = 0x1

.field public static d:[I = null

.field public static e:I = 0x0

.field public static f:I = 0x1

.field public static g:I = 0x2

.field public static h:I = 0x3

.field public static i:I = 0x4

.field public static j:[I = null

.field public static k:I = 0x0

.field public static l:I = 0x1

.field public static m:I = 0x2

.field public static n:I = 0x3

.field public static o:I = 0x4

.field public static p:I = 0x5

.field public static q:I = 0x6

.field public static r:I = 0x7

.field public static s:[I = null

.field public static t:I = 0x0

.field public static u:I = 0x1

.field public static v:I = 0x2

.field public static w:I = 0x3

.field public static x:I = 0x4

.field public static y:I = 0x5

.field public static z:I = 0x6


# direct methods
.method public static constructor <clinit>()V
    .locals 5

    .prologue
    .line 1
    const v0, 0x7f0404e5

    .line 4
    const v1, 0x7f04053b

    .line 7
    filled-new-array {v0, v1}, [I

    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lk1/a$j;->a:[I

    .line 13
    const v0, 0x7f040038

    .line 16
    const v1, 0x7f04031c

    .line 19
    const v2, 0x10101a5

    .line 22
    const v3, 0x101031f

    .line 25
    const v4, 0x1010647

    .line 28
    filled-new-array {v2, v3, v4, v0, v1}, [I

    .line 31
    move-result-object v0

    .line 32
    sput-object v0, Lk1/a$j;->d:[I

    .line 34
    const/16 v0, 0x8

    .line 36
    new-array v0, v0, [I

    .line 38
    fill-array-data v0, :array_0

    .line 41
    sput-object v0, Lk1/a$j;->j:[I

    .line 43
    const/16 v0, 0xa

    .line 45
    new-array v0, v0, [I

    .line 47
    fill-array-data v0, :array_1

    .line 50
    sput-object v0, Lk1/a$j;->s:[I

    .line 52
    const/16 v0, 0xc

    .line 54
    new-array v0, v0, [I

    .line 56
    fill-array-data v0, :array_2

    .line 59
    sput-object v0, Lk1/a$j;->D:[I

    .line 61
    const v0, 0x1010514

    .line 64
    filled-new-array {v2, v0}, [I

    .line 67
    move-result-object v0

    .line 68
    sput-object v0, Lk1/a$j;->Q:[I

    .line 70
    return-void

    .line 38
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

    .line 47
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

    .line 56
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
