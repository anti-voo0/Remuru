.class public final Landroidx/compose/runtime/composer/linkbuffer/changelist/n;
.super Le0/a;
.source "Operations.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;,
        Landroidx/compose/runtime/composer/linkbuffer/changelist/n$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nOperations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operations.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operations\n+ 2 ArrayUtils.android.kt\nandroidx/compose/runtime/collection/ArrayUtils_androidKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,680:1\n168#1,5:681\n181#1,5:686\n278#1:695\n278#1:696\n357#1,7:704\n348#1,16:711\n380#1:727\n380#1:728\n357#1,7:729\n27#2,2:691\n27#2,2:693\n27#2,2:702\n1409#3,4:697\n1#4:701\n*S KotlinDebug\n*F\n+ 1 Operations.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operations\n*L\n144#1:681,5\n145#1:686,5\n235#1:695\n236#1:696\n348#1:704,7\n371#1:711,16\n383#1:727\n386#1:728\n618#1:729,7\n164#1:691,2\n189#1:693,2\n318#1:702,2\n234#1:697,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u001c\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010\u0011\n\u0002\u0008\u0006\n\u0002\u0010\u0015\n\u0002\u0008\u0011\u0008\u0001\u0018\u00002\u00020\u0001:\u0002TRB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\n\u0010\u0003J\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0004H\u0082\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0004H\u0082\u0008\u00a2\u0006\u0004\u0008\u000f\u0010\u000cJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0015J\u0018\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0082\u0008\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u0013*\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0011H\u0082\u0008\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u001c\u0010 \u001a\u00020\u00042\n\u0010\u001f\u001a\u00060\u0004j\u0002`\u001eH\u0082\u0008\u00a2\u0006\u0004\u0008 \u0010\u0019J\u001c\u0010\"\u001a\u00020\u00042\n\u0010\u001f\u001a\u0006\u0012\u0002\u0008\u00030!H\u0082\u0008\u00a2\u0006\u0004\u0008\"\u0010\u0019J\u001f\u0010%\u001a\u00020\u0013*\u00060#R\u00020\u00002\u0006\u0010$\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008%\u0010&J\u001d\u0010(\u001a\u00020\u0013*\u0004\u0018\u00010\'2\u0006\u0010$\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008(\u0010)J\'\u0010,\u001a\u00020\u0013\"\u0004\u0008\u0000\u0010**\u0008\u0012\u0004\u0012\u00028\u00000+2\u0006\u0010$\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008,\u0010-J\r\u0010/\u001a\u00020.\u00a2\u0006\u0004\u0008/\u00100J\r\u00101\u001a\u00020.\u00a2\u0006\u0004\u00081\u00100J\r\u00102\u001a\u00020\t\u00a2\u0006\u0004\u00082\u0010\u0003J\u0017\u00103\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007\u00a2\u0006\u0004\u00083\u00104J\u0015\u00105\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u00085\u00104J>\u0010:\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0017\u00109\u001a\u0013\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\t06\u00a2\u0006\u0002\u00088H\u0086\u0008\u0082\u0002\n\n\u0008\u0008\u0001\u0012\u0002\u0010\u0002 \u0001\u00a2\u0006\u0004\u0008:\u0010;J\u0015\u0010<\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008<\u00104J\r\u0010=\u001a\u00020\t\u00a2\u0006\u0004\u0008=\u0010\u0003J\u0015\u0010?\u001a\u00020\t2\u0006\u0010>\u001a\u00020\u0000\u00a2\u0006\u0004\u0008?\u0010@J-\u0010B\u001a\u00020\t2\u001b\u0010A\u001a\u0017\u0012\u0008\u0012\u00060#R\u00020\u0000\u0012\u0004\u0012\u00020\t06\u00a2\u0006\u0002\u00088H\u0086\u0008\u00a2\u0006\u0004\u0008B\u0010CJ-\u0010E\u001a\u00020\t2\u001b\u0010D\u001a\u0017\u0012\u0008\u0012\u00060#R\u00020\u0000\u0012\u0004\u0012\u00020\t06\u00a2\u0006\u0002\u00088H\u0086\u0008\u00a2\u0006\u0004\u0008E\u0010CJ3\u0010N\u001a\u00020\t2\n\u0010G\u001a\u0006\u0012\u0002\u0008\u00030F2\u0006\u0010I\u001a\u00020H2\u0006\u0010K\u001a\u00020J2\u0008\u0010M\u001a\u0004\u0018\u00010L\u00a2\u0006\u0004\u0008N\u0010OJ\u000f\u0010P\u001a\u00020\u0013H\u0017\u00a2\u0006\u0004\u0008P\u0010QJ\u0017\u0010R\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008R\u0010\u001bR$\u0010W\u001a\u00020.2\u0006\u0010S\u001a\u00020.8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008T\u0010U\u001a\u0004\u0008V\u00100R\"\u0010\\\u001a\u0008\u0012\u0004\u0012\u00020\u00110X8\u0000@\u0000X\u0081\u000e\u00a2\u0006\u000c\n\u0004\u0008Y\u0010Z\u0012\u0004\u0008[\u0010\u0003R\u0016\u0010^\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0006\n\u0004\u0008]\u0010\rR\u0016\u0010b\u001a\u00020_8\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0006\n\u0004\u0008`\u0010aR\u0016\u0010d\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0006\n\u0004\u0008c\u0010\rR\u001e\u0010g\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\'0X8\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0006\n\u0004\u0008e\u0010fR\u0016\u0010i\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0006\n\u0004\u0008h\u0010\rR\u0016\u0010k\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008j\u0010\rR\u0016\u0010l\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00082\u0010\rR\u0011\u0010o\u001a\u00020\u00048F\u00a2\u0006\u0006\u001a\u0004\u0008m\u0010n\u00a8\u0006p"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/linkbuffer/changelist/n;",
        "Le0/a;",
        "<init>",
        "()V",
        "",
        "currentSize",
        "requiredSize",
        "m",
        "(II)I",
        "",
        "K",
        "p",
        "(I)V",
        "I",
        "(II)V",
        "q",
        "J",
        "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;",
        "operation",
        "",
        "r",
        "(Landroidx/compose/runtime/composer/linkbuffer/changelist/f;)Ljava/lang/String;",
        "s",
        "paramCount",
        "k",
        "(I)I",
        "z",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "C",
        "()Landroidx/compose/runtime/composer/linkbuffer/changelist/f;",
        "Landroidx/compose/runtime/composer/linkbuffer/changelist/IntParameter;",
        "parameter",
        "N",
        "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;",
        "O",
        "Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;",
        "linePrefix",
        "l",
        "(Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;Ljava/lang/String;)Ljava/lang/String;",
        "",
        "v",
        "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;",
        "T",
        "",
        "L",
        "(Ljava/lang/Iterable;Ljava/lang/String;)Ljava/lang/String;",
        "",
        "A",
        "()Z",
        "B",
        "j",
        "H",
        "(Landroidx/compose/runtime/composer/linkbuffer/changelist/f;)V",
        "F",
        "Lkotlin/Function1;",
        "Landroidx/compose/runtime/composer/linkbuffer/changelist/n$b;",
        "Lkotlin/ExtensionFunctionType;",
        "args",
        "G",
        "(Landroidx/compose/runtime/composer/linkbuffer/changelist/f;Lkotlin/jvm/functions/Function1;)V",
        "o",
        "D",
        "other",
        "E",
        "(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;)V",
        "sink",
        "n",
        "(Lkotlin/jvm/functions/Function1;)V",
        "action",
        "u",
        "Landroidx/compose/runtime/h;",
        "applier",
        "Landroidx/compose/runtime/composer/linkbuffer/w;",
        "slots",
        "Le0/e;",
        "rememberManager",
        "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;",
        "errorContext",
        "t",
        "(Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V",
        "toString",
        "()Ljava/lang/String;",
        "a",
        "value",
        "b",
        "Z",
        "x",
        "requiresApplication",
        "",
        "c",
        "[Landroidx/compose/runtime/composer/linkbuffer/changelist/f;",
        "w",
        "opCodes",
        "d",
        "opCodesSize",
        "",
        "e",
        "[I",
        "intArgs",
        "f",
        "intArgsSize",
        "g",
        "[Ljava/lang/Object;",
        "objectArgs",
        "h",
        "objectArgsSize",
        "i",
        "pushedIntMask",
        "pushedObjectMask",
        "y",
        "()I",
        "size",
        "runtime"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nOperations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operations.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operations\n+ 2 ArrayUtils.android.kt\nandroidx/compose/runtime/collection/ArrayUtils_androidKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,680:1\n168#1,5:681\n181#1,5:686\n278#1:695\n278#1:696\n357#1,7:704\n348#1,16:711\n380#1:727\n380#1:728\n357#1,7:729\n27#2,2:691\n27#2,2:693\n27#2,2:702\n1409#3,4:697\n1#4:701\n*S KotlinDebug\n*F\n+ 1 Operations.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operations\n*L\n144#1:681,5\n145#1:686,5\n235#1:695\n236#1:696\n348#1:704,7\n371#1:711,16\n383#1:727\n386#1:728\n618#1:729,7\n164#1:691,2\n189#1:693,2\n318#1:702,2\n234#1:697,4\n*E\n"
    }
.end annotation


# static fields
.field public static final k:I = 0x8


# instance fields
.field private b:Z

.field public c:[Landroidx/compose/runtime/composer/linkbuffer/changelist/f;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public d:I
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation
.end field

.field public e:[I
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public f:I
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation
.end field

.field public g:[Ljava/lang/Object;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public h:I
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation
.end field

.field private i:I

.field private j:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Le0/a;-><init>()V

    .line 4
    const/16 v0, 0x10

    .line 6
    new-array v1, v0, [Landroidx/compose/runtime/composer/linkbuffer/changelist/f;

    .line 8
    iput-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->c:[Landroidx/compose/runtime/composer/linkbuffer/changelist/f;

    .line 10
    new-array v1, v0, [I

    .line 12
    iput-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->e:[I

    .line 14
    new-array v0, v0, [Ljava/lang/Object;

    .line 16
    iput-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->g:[Ljava/lang/Object;

    .line 18
    return-void
.end method

.method private final C()Landroidx/compose/runtime/composer/linkbuffer/changelist/f;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->c:[Landroidx/compose/runtime/composer/linkbuffer/changelist/f;

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->d:I

    .line 5
    add-int/lit8 v1, v1, -0x1

    .line 7
    aget-object v0, v0, v1

    .line 9
    return-object v0
.end method

.method private final I(II)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->m(II)I

    .line 4
    move-result p2

    .line 5
    new-array p2, p2, [I

    .line 7
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->e:[I

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {v0, p2, v1, v1, p1}, Lkotlin/collections/ArraysKt;->z0([I[IIII)[I

    .line 13
    iput-object p2, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->e:[I

    .line 15
    return-void
.end method

.method private final J(II)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->m(II)I

    .line 4
    move-result p2

    .line 5
    new-array p2, p2, [Ljava/lang/Object;

    .line 7
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->g:[Ljava/lang/Object;

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {v0, v1, p2, v1, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 13
    iput-object p2, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->g:[Ljava/lang/Object;

    .line 15
    return-void
.end method

.method private final K()V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->d:I

    .line 3
    const/16 v1, 0x400

    .line 5
    if-le v0, v1, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move v1, v0

    .line 9
    :goto_0
    add-int/2addr v1, v0

    .line 10
    new-array v1, v1, [Landroidx/compose/runtime/composer/linkbuffer/changelist/f;

    .line 12
    iget-object v2, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->c:[Landroidx/compose/runtime/composer/linkbuffer/changelist/f;

    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-static {v2, v3, v1, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 18
    iput-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->c:[Landroidx/compose/runtime/composer/linkbuffer/changelist/f;

    .line 20
    return-void
.end method

.method private final L(Ljava/lang/Iterable;Ljava/lang/String;)Ljava/lang/String;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+TT;>;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v6, Landroidx/compose/runtime/composer/linkbuffer/changelist/m;

    .line 3
    invoke-direct {v6, p0, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/m;-><init>(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;Ljava/lang/String;)V

    .line 6
    const/16 v7, 0x18

    .line 8
    const/4 v8, 0x0

    .line 9
    const-string v1, ", "

    .line 11
    const-string v2, "["

    .line 13
    const-string v3, "]"

    .line 15
    const/4 v4, 0x0

    .line 16
    const/4 v5, 0x0

    .line 17
    move-object v0, p1

    .line 18
    invoke-static/range {v0 .. v8}, Lkotlin/collections/CollectionsKt;->r3(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method private static final M(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/CharSequence;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p2, p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->v(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final N(I)I
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->f:I

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->c:[Landroidx/compose/runtime/composer/linkbuffer/changelist/f;

    .line 5
    iget v2, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->d:I

    .line 7
    add-int/lit8 v2, v2, -0x1

    .line 9
    aget-object v1, v1, v2

    .line 11
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->d()I

    .line 14
    move-result v1

    .line 15
    sub-int/2addr v0, v1

    .line 16
    add-int/2addr v0, p1

    .line 17
    return v0
.end method

.method private final O(I)I
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->h:I

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->c:[Landroidx/compose/runtime/composer/linkbuffer/changelist/f;

    .line 5
    iget v2, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->d:I

    .line 7
    add-int/lit8 v2, v2, -0x1

    .line 9
    aget-object v1, v1, v2

    .line 11
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->f()I

    .line 14
    move-result v1

    .line 15
    sub-int/2addr v0, v1

    .line 16
    add-int/2addr v0, p1

    .line 17
    return v0
.end method

.method public static c(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/CharSequence;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p2, p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->v(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic d(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->l(Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->i:I

    .line 3
    return p0
.end method

.method public static final synthetic f(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->j:I

    .line 3
    return p0
.end method

.method public static final synthetic g(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->i:I

    .line 3
    return-void
.end method

.method public static final synthetic h(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->j:I

    .line 3
    return-void
.end method

.method public static final synthetic i(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->b:Z

    .line 3
    return-void
.end method

.method private final k(I)I
    .locals 1

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 v0, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 v0, -0x1

    .line 6
    :goto_0
    rsub-int/lit8 p1, p1, 0x20

    .line 8
    ushr-int p1, v0, p1

    .line 10
    return p1
.end method

.method private final l(Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;Ljava/lang/String;)Ljava/lang/String;
    .locals 11

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->c()Landroidx/compose/runtime/composer/linkbuffer/changelist/f;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->d()I

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 11
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->f()I

    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 17
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->e()Ljava/lang/String;

    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->e()Ljava/lang/String;

    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    const/16 v2, 0x28

    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 39
    invoke-direct {p0, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->z(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->d()I

    .line 46
    move-result v3

    .line 47
    const/4 v4, 0x1

    .line 48
    const/4 v5, 0x0

    .line 49
    move v6, v5

    .line 50
    :goto_0
    const-string v7, " = "

    .line 52
    const-string v8, ", "

    .line 54
    const/16 v9, 0xa

    .line 56
    if-ge v6, v3, :cond_2

    .line 58
    invoke-virtual {v0, v6}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->g(I)Ljava/lang/String;

    .line 61
    move-result-object v10

    .line 62
    if-nez v4, :cond_1

    .line 64
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    goto :goto_1

    .line 68
    :cond_1
    move v4, v5

    .line 69
    :goto_1
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 72
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    invoke-virtual {p1, v6}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->getInt(I)I

    .line 84
    move-result v7

    .line 85
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 88
    add-int/lit8 v6, v6, 0x1

    .line 90
    goto :goto_0

    .line 91
    :cond_2
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->f()I

    .line 94
    move-result v3

    .line 95
    move v6, v5

    .line 96
    :goto_2
    if-ge v6, v3, :cond_4

    .line 98
    invoke-virtual {v0, v6}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->i(I)Ljava/lang/String;

    .line 101
    move-result-object v10

    .line 102
    if-nez v4, :cond_3

    .line 104
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    goto :goto_3

    .line 108
    :cond_3
    move v4, v5

    .line 109
    :goto_3
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 112
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    invoke-virtual {p1, v6}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->a(I)Ljava/lang/Object;

    .line 124
    move-result-object v10

    .line 125
    invoke-direct {p0, v10, v2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->v(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 128
    move-result-object v10

    .line 129
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    add-int/lit8 v6, v6, 0x1

    .line 134
    goto :goto_2

    .line 135
    :cond_4
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 138
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    const-string p1, ")"

    .line 143
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    move-result-object p1

    .line 150
    return-object p1
.end method

.method private final m(II)I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x400

    .line 3
    if-le p1, v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    move v0, p1

    .line 7
    :goto_0
    add-int/2addr p1, v0

    .line 8
    if-ge p1, p2, :cond_1

    .line 10
    return p2

    .line 11
    :cond_1
    return p1
.end method

.method private final p(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->e:[I

    .line 3
    array-length v0, v0

    .line 4
    if-le p1, v0, :cond_0

    .line 6
    invoke-direct {p0, v0, p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->I(II)V

    .line 9
    :cond_0
    return-void
.end method

.method private final q(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->g:[Ljava/lang/Object;

    .line 3
    array-length v0, v0

    .line 4
    if-le p1, v0, :cond_0

    .line 6
    invoke-direct {p0, v0, p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->J(II)V

    .line 9
    :cond_0
    return-void
.end method

.method private final r(Landroidx/compose/runtime/composer/linkbuffer/changelist/f;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "Cannot push "

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    const-string v1, " without arguments because it expects "

    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->d()I

    .line 19
    move-result v1

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, " ints and "

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->f()I

    .line 31
    move-result p1

    .line 32
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    const-string p1, " objects."

    .line 37
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    move-result-object p1

    .line 44
    return-object p1
.end method

.method private final s(Landroidx/compose/runtime/composer/linkbuffer/changelist/f;)Ljava/lang/String;
    .locals 10

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->d()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    move v3, v2

    .line 12
    move v4, v3

    .line 13
    :goto_0
    const-string v5, ", "

    .line 15
    const/4 v6, 0x1

    .line 16
    if-ge v3, v1, :cond_2

    .line 18
    shl-int/2addr v6, v3

    .line 19
    iget v7, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->i:I

    .line 21
    and-int/2addr v6, v7

    .line 22
    if-nez v6, :cond_1

    .line 24
    if-lez v4, :cond_0

    .line 26
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    :cond_0
    invoke-virtual {p1, v3}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->g(I)Ljava/lang/String;

    .line 32
    move-result-object v5

    .line 33
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    add-int/lit8 v4, v4, 0x1

    .line 38
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    move-result-object v0

    .line 45
    new-instance v1, Ljava/lang/StringBuilder;

    .line 47
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->f()I

    .line 53
    move-result v3

    .line 54
    move v7, v2

    .line 55
    :goto_1
    if-ge v2, v3, :cond_5

    .line 57
    shl-int v8, v6, v2

    .line 59
    iget v9, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->j:I

    .line 61
    and-int/2addr v8, v9

    .line 62
    if-nez v8, :cond_4

    .line 64
    if-lez v4, :cond_3

    .line 66
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    :cond_3
    invoke-virtual {p1, v2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->i(I)Ljava/lang/String;

    .line 72
    move-result-object v8

    .line 73
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    add-int/lit8 v7, v7, 0x1

    .line 78
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 80
    goto :goto_1

    .line 81
    :cond_5
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    move-result-object v1

    .line 85
    new-instance v2, Ljava/lang/StringBuilder;

    .line 87
    const-string v3, "Error while pushing "

    .line 89
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 92
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 95
    const-string p1, ". Not all arguments were provided. Missing "

    .line 97
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 103
    const-string p1, " int arguments ("

    .line 105
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    const-string p1, ") and "

    .line 110
    const-string v3, " object arguments ("

    .line 112
    invoke-static {v2, v0, p1, v7, v3}, Landroidx/compose/runtime/composer/gapbuffer/changelist/l;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 115
    const-string p1, ")."

    .line 117
    invoke-static {v2, v1, p1}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 120
    move-result-object p1

    .line 121
    return-object p1
.end method

.method private final v(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const-string p1, "null"

    .line 5
    return-object p1

    .line 6
    :cond_0
    instance-of v0, p1, [Ljava/lang/Object;

    .line 8
    if-eqz v0, :cond_1

    .line 10
    check-cast p1, [Ljava/lang/Object;

    .line 12
    invoke-static {p1}, Lkotlin/collections/ArraysKt;->K5([Ljava/lang/Object;)Ljava/lang/Iterable;

    .line 15
    move-result-object p1

    .line 16
    invoke-direct {p0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->L(Ljava/lang/Iterable;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    move-result-object p1

    .line 20
    return-object p1

    .line 21
    :cond_1
    instance-of v0, p1, [I

    .line 23
    if-eqz v0, :cond_2

    .line 25
    check-cast p1, [I

    .line 27
    invoke-static {p1}, Lkotlin/collections/ArraysKt;->I5([I)Ljava/lang/Iterable;

    .line 30
    move-result-object p1

    .line 31
    invoke-direct {p0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->L(Ljava/lang/Iterable;Ljava/lang/String;)Ljava/lang/String;

    .line 34
    move-result-object p1

    .line 35
    return-object p1

    .line 36
    :cond_2
    instance-of v0, p1, [J

    .line 38
    if-eqz v0, :cond_3

    .line 40
    check-cast p1, [J

    .line 42
    invoke-static {p1}, Lkotlin/collections/ArraysKt;->J5([J)Ljava/lang/Iterable;

    .line 45
    move-result-object p1

    .line 46
    invoke-direct {p0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->L(Ljava/lang/Iterable;Ljava/lang/String;)Ljava/lang/String;

    .line 49
    move-result-object p1

    .line 50
    return-object p1

    .line 51
    :cond_3
    instance-of v0, p1, [F

    .line 53
    if-eqz v0, :cond_4

    .line 55
    check-cast p1, [F

    .line 57
    invoke-static {p1}, Lkotlin/collections/ArraysKt;->H5([F)Ljava/lang/Iterable;

    .line 60
    move-result-object p1

    .line 61
    invoke-direct {p0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->L(Ljava/lang/Iterable;Ljava/lang/String;)Ljava/lang/String;

    .line 64
    move-result-object p1

    .line 65
    return-object p1

    .line 66
    :cond_4
    instance-of v0, p1, [D

    .line 68
    if-eqz v0, :cond_5

    .line 70
    check-cast p1, [D

    .line 72
    invoke-static {p1}, Lkotlin/collections/ArraysKt;->G5([D)Ljava/lang/Iterable;

    .line 75
    move-result-object p1

    .line 76
    invoke-direct {p0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->L(Ljava/lang/Iterable;Ljava/lang/String;)Ljava/lang/String;

    .line 79
    move-result-object p1

    .line 80
    return-object p1

    .line 81
    :cond_5
    instance-of v0, p1, Ljava/lang/Iterable;

    .line 83
    if-eqz v0, :cond_6

    .line 85
    check-cast p1, Ljava/lang/Iterable;

    .line 87
    invoke-direct {p0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->L(Ljava/lang/Iterable;Ljava/lang/String;)Ljava/lang/String;

    .line 90
    move-result-object p1

    .line 91
    return-object p1

    .line 92
    :cond_6
    instance-of v0, p1, Le0/a;

    .line 94
    if-eqz v0, :cond_7

    .line 96
    check-cast p1, Le0/a;

    .line 98
    invoke-virtual {p1, p2}, Le0/a;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 101
    move-result-object p1

    .line 102
    return-object p1

    .line 103
    :cond_7
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 106
    move-result-object p1

    .line 107
    return-object p1
.end method

.method public static synthetic w()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private final z(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "    "

    .line 3
    invoke-static {p1, v0}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method


# virtual methods
.method public final A()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->d:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final B()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->d:I

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final D()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->c:[Landroidx/compose/runtime/composer/linkbuffer/changelist/f;

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->d:I

    .line 5
    add-int/lit8 v1, v1, -0x1

    .line 7
    iput v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->d:I

    .line 9
    aget-object v2, v0, v1

    .line 11
    const/4 v3, 0x0

    .line 12
    aput-object v3, v0, v1

    .line 14
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->f()I

    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x0

    .line 19
    :goto_0
    if-ge v1, v0, :cond_0

    .line 21
    iget-object v4, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->g:[Ljava/lang/Object;

    .line 23
    iget v5, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->h:I

    .line 25
    add-int/lit8 v5, v5, -0x1

    .line 27
    iput v5, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->h:I

    .line 29
    aput-object v3, v4, v5

    .line 31
    add-int/lit8 v1, v1, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->f:I

    .line 36
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->d()I

    .line 39
    move-result v1

    .line 40
    sub-int/2addr v0, v1

    .line 41
    iput v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->f:I

    .line 43
    return-void
.end method

.method public final E(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;)V
    .locals 7
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/changelist/n;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->c:[Landroidx/compose/runtime/composer/linkbuffer/changelist/f;

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->d:I

    .line 5
    add-int/lit8 v1, v1, -0x1

    .line 7
    iput v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->d:I

    .line 9
    aget-object v2, v0, v1

    .line 11
    const/4 v3, 0x0

    .line 12
    aput-object v3, v0, v1

    .line 14
    invoke-virtual {p1, v2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->H(Landroidx/compose/runtime/composer/linkbuffer/changelist/f;)V

    .line 17
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->g:[Ljava/lang/Object;

    .line 19
    iget-object v1, p1, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->g:[Ljava/lang/Object;

    .line 21
    iget v4, p1, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->h:I

    .line 23
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->f()I

    .line 26
    move-result v5

    .line 27
    sub-int/2addr v4, v5

    .line 28
    iget v5, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->h:I

    .line 30
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->f()I

    .line 33
    move-result v6

    .line 34
    sub-int/2addr v5, v6

    .line 35
    iget v6, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->h:I

    .line 37
    sub-int/2addr v6, v5

    .line 38
    invoke-static {v0, v5, v1, v4, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 41
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->g:[Ljava/lang/Object;

    .line 43
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->h:I

    .line 45
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->f()I

    .line 48
    move-result v4

    .line 49
    sub-int/2addr v1, v4

    .line 50
    iget v4, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->h:I

    .line 52
    invoke-static {v0, v3, v1, v4}, Lkotlin/collections/ArraysKt;->M1([Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 55
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->e:[I

    .line 57
    iget-object v1, p1, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->e:[I

    .line 59
    iget p1, p1, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->f:I

    .line 61
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->d()I

    .line 64
    move-result v3

    .line 65
    sub-int/2addr p1, v3

    .line 66
    iget v3, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->f:I

    .line 68
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->d()I

    .line 71
    move-result v4

    .line 72
    sub-int/2addr v3, v4

    .line 73
    iget v4, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->f:I

    .line 75
    invoke-static {v0, v1, p1, v3, v4}, Lkotlin/collections/ArraysKt;->z0([I[IIII)[I

    .line 78
    iget p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->h:I

    .line 80
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->f()I

    .line 83
    move-result v0

    .line 84
    sub-int/2addr p1, v0

    .line 85
    iput p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->h:I

    .line 87
    iget p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->f:I

    .line 89
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->d()I

    .line 92
    move-result v0

    .line 93
    sub-int/2addr p1, v0

    .line 94
    iput p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->f:I

    .line 96
    return-void
.end method

.method public final F(Landroidx/compose/runtime/composer/linkbuffer/changelist/f;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/changelist/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->H(Landroidx/compose/runtime/composer/linkbuffer/changelist/f;)V

    .line 4
    return-void
.end method

.method public final G(Landroidx/compose/runtime/composer/linkbuffer/changelist/f;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/changelist/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/runtime/composer/linkbuffer/changelist/n$b;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->H(Landroidx/compose/runtime/composer/linkbuffer/changelist/f;)V

    .line 4
    invoke-static {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$b;->a(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;)Landroidx/compose/runtime/composer/linkbuffer/changelist/n$b;

    .line 7
    move-result-object p1

    .line 8
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    return-void
.end method

.method public final H(Landroidx/compose/runtime/composer/linkbuffer/changelist/f;)V
    .locals 3
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/changelist/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/c3;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->d:I

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->c:[Landroidx/compose/runtime/composer/linkbuffer/changelist/f;

    .line 5
    array-length v1, v1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->K()V

    .line 11
    :cond_0
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->f:I

    .line 13
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->d()I

    .line 16
    move-result v1

    .line 17
    add-int/2addr v1, v0

    .line 18
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->e:[I

    .line 20
    array-length v0, v0

    .line 21
    if-le v1, v0, :cond_1

    .line 23
    invoke-direct {p0, v0, v1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->I(II)V

    .line 26
    :cond_1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->h:I

    .line 28
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->f()I

    .line 31
    move-result v1

    .line 32
    add-int/2addr v1, v0

    .line 33
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->g:[Ljava/lang/Object;

    .line 35
    array-length v0, v0

    .line 36
    if-le v1, v0, :cond_2

    .line 38
    invoke-direct {p0, v0, v1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->J(II)V

    .line 41
    :cond_2
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->c:[Landroidx/compose/runtime/composer/linkbuffer/changelist/f;

    .line 43
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->d:I

    .line 45
    add-int/lit8 v2, v1, 0x1

    .line 47
    iput v2, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->d:I

    .line 49
    aput-object p1, v0, v1

    .line 51
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->f:I

    .line 53
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->d()I

    .line 56
    move-result v1

    .line 57
    add-int/2addr v1, v0

    .line 58
    iput v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->f:I

    .line 60
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->h:I

    .line 62
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->f()I

    .line 65
    move-result v1

    .line 66
    add-int/2addr v1, v0

    .line 67
    iput v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->h:I

    .line 69
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->h()Z

    .line 72
    move-result p1

    .line 73
    if-eqz p1, :cond_3

    .line 75
    const/4 p1, 0x1

    .line 76
    iput-boolean p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->b:Z

    .line 78
    :cond_3
    return-void
.end method

.method public a(Ljava/lang/String;)Ljava/lang/String;
    .locals 4
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->B()Z

    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_1

    .line 12
    new-instance v1, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;

    .line 14
    invoke-direct {v1, p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;-><init>(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;)V

    .line 17
    const/4 v2, 0x0

    .line 18
    :goto_0
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    add-int/lit8 v3, v2, 0x1

    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    const-string v2, ". "

    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    invoke-direct {p0, v1, p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->l(Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;Ljava/lang/String;)Ljava/lang/String;

    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    const/16 v2, 0xa

    .line 40
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 43
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->d()Z

    .line 46
    move-result v2

    .line 47
    if-nez v2, :cond_0

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    move v2, v3

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    :goto_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    move-result-object p1

    .line 56
    return-object p1
.end method

.method public final j()V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->d:I

    .line 4
    iput v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->f:I

    .line 6
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->g:[Ljava/lang/Object;

    .line 8
    const/4 v2, 0x0

    .line 9
    iget v3, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->h:I

    .line 11
    invoke-static {v1, v2, v0, v3}, Lkotlin/collections/ArraysKt;->M1([Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 14
    iput v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->h:I

    .line 16
    iput-boolean v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->b:Z

    .line 18
    return-void
.end method

.method public final n(Lkotlin/jvm/functions/Function1;)V
    .locals 2
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->B()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;

    .line 9
    invoke-direct {v0, p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;-><init>(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;)V

    .line 12
    :cond_0
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->d()Z

    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 21
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->j()V

    .line 24
    return-void
.end method

.method public final o(Landroidx/compose/runtime/composer/linkbuffer/changelist/f;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/changelist/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->d()I

    .line 4
    return-void
.end method

.method public final t(Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V
    .locals 7
    .param p1    # Landroidx/compose/runtime/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/composer/linkbuffer/w;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Le0/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/runtime/composer/gapbuffer/changelist/h;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/h<",
            "*>;",
            "Landroidx/compose/runtime/composer/linkbuffer/w;",
            "Le0/e;",
            "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->B()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    new-instance v2, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;

    .line 9
    invoke-direct {v2, p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;-><init>(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;)V

    .line 12
    :goto_0
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->c()Landroidx/compose/runtime/composer/linkbuffer/changelist/f;

    .line 15
    move-result-object v1

    .line 16
    move-object v3, p1

    .line 17
    move-object v4, p2

    .line 18
    move-object v5, p3

    .line 19
    move-object v6, p4

    .line 20
    invoke-virtual/range {v1 .. v6}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->b(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V

    .line 23
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->d()Z

    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    move-object p1, v3

    .line 31
    move-object p2, v4

    .line 32
    move-object p3, v5

    .line 33
    move-object p4, v6

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    :goto_1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->j()V

    .line 38
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation runtime Lkotlin/Deprecated;
        message = "toString() will return the default implementation from Any. Did you mean to use toDebugString()?"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "toDebugString()"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final u(Lkotlin/jvm/functions/Function1;)V
    .locals 2
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->B()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;

    .line 9
    invoke-direct {v0, p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;-><init>(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;)V

    .line 12
    :cond_0
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->d()Z

    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 21
    :cond_1
    return-void
.end method

.method public final x()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->b:Z

    .line 3
    return v0
.end method

.method public final y()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->d:I

    .line 3
    return v0
.end method
