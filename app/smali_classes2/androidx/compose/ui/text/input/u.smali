.class public final Landroidx/compose/ui/text/input/u;
.super Ljava/lang/Object;
.source "ImeOptions.kt"


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/text/input/u$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0015\u0008\u0007\u0018\u0000 )2\u00020\u0001:\u0001\"BO\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u0012\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u0012\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010BG\u0008\u0017\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u0012\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\u000f\u0010\u0011B;\u0008\u0017\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000f\u0010\u0012JU\u0010\u0013\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0013\u0010\u0014JM\u0010\u0015\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000bH\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0016JA\u0010\u0017\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\tH\u0007\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00022\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008 \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010#\u001a\u0004\u0008$\u0010%R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010&\u001a\u0004\u0008\'\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008(\u0010#\u001a\u0004\u0008)\u0010%R\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010&\u001a\u0004\u0008*\u0010\u001eR\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008+\u0010&\u001a\u0004\u0008,\u0010\u001eR\u0019\u0010\u000c\u001a\u0004\u0018\u00010\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010-\u001a\u0004\u0008.\u0010/R\u0017\u0010\u000e\u001a\u00020\r8\u0006\u00a2\u0006\u000c\n\u0004\u00080\u00101\u001a\u0004\u00082\u00103\u00a8\u00064"
    }
    d2 = {
        "Landroidx/compose/ui/text/input/u;",
        "",
        "",
        "singleLine",
        "Landroidx/compose/ui/text/input/a0;",
        "capitalization",
        "autoCorrect",
        "Landroidx/compose/ui/text/input/b0;",
        "keyboardType",
        "Landroidx/compose/ui/text/input/t;",
        "imeAction",
        "Landroidx/compose/ui/text/input/p0;",
        "platformImeOptions",
        "La1/e;",
        "hintLocales",
        "<init>",
        "(ZIZIILandroidx/compose/ui/text/input/p0;La1/e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "(ZIZIILandroidx/compose/ui/text/input/p0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "(ZIZIILkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "f",
        "(ZIZIILandroidx/compose/ui/text/input/p0;La1/e;)Landroidx/compose/ui/text/input/u;",
        "b",
        "(ZIZIILandroidx/compose/ui/text/input/p0;)Landroidx/compose/ui/text/input/u;",
        "d",
        "(ZIZII)Landroidx/compose/ui/text/input/u;",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "",
        "toString",
        "()Ljava/lang/String;",
        "a",
        "Z",
        "n",
        "()Z",
        "I",
        "i",
        "c",
        "h",
        "l",
        "e",
        "k",
        "Landroidx/compose/ui/text/input/p0;",
        "m",
        "()Landroidx/compose/ui/text/input/p0;",
        "g",
        "La1/e;",
        "j",
        "()La1/e;",
        "ui-text"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final h:Landroidx/compose/ui/text/input/u$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final i:I

.field private static final j:Landroidx/compose/ui/text/input/u;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Z

.field private final b:I

.field private final c:Z

.field private final d:I

.field private final e:I

.field private final f:Landroidx/compose/ui/text/input/p0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final g:La1/e;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 11

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/input/u$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/text/input/u;->h:Landroidx/compose/ui/text/input/u$a;

    .line 8
    new-instance v1, Landroidx/compose/ui/text/input/u;

    .line 10
    const/16 v9, 0x7f

    .line 12
    const/4 v10, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v7, 0x0

    .line 19
    const/4 v8, 0x0

    .line 20
    invoke-direct/range {v1 .. v10}, Landroidx/compose/ui/text/input/u;-><init>(ZIZIILandroidx/compose/ui/text/input/p0;La1/e;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 23
    sput-object v1, Landroidx/compose/ui/text/input/u;->j:Landroidx/compose/ui/text/input/u;

    .line 25
    return-void
.end method

.method private constructor <init>(ZIZII)V
    .locals 10

    .prologue
    const/16 v8, 0x40

    const/4 v9, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    move v5, p5

    .line 38
    invoke-direct/range {v0 .. v9}, Landroidx/compose/ui/text/input/u;-><init>(ZIZIILandroidx/compose/ui/text/input/p0;La1/e;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(ZIZIIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p7, p6, 0x1

    if-eqz p7, :cond_0

    const/4 p1, 0x0

    :cond_0
    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_1

    .line 31
    sget-object p2, Landroidx/compose/ui/text/input/a0;->b:Landroidx/compose/ui/text/input/a0$a;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-static {}, Landroidx/compose/ui/text/input/a0;->b()I

    move-result p2

    :cond_1
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_2

    const/4 p3, 0x1

    :cond_2
    and-int/lit8 p7, p6, 0x8

    if-eqz p7, :cond_3

    .line 33
    sget-object p4, Landroidx/compose/ui/text/input/b0;->b:Landroidx/compose/ui/text/input/b0$a;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->h()I

    move-result p4

    :cond_3
    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_4

    .line 35
    sget-object p5, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    invoke-static {}, Landroidx/compose/ui/text/input/t;->a()I

    move-result p5

    :cond_4
    move p6, p4

    move p7, p5

    move p4, p2

    move p5, p3

    move-object p2, p0

    move p3, p1

    .line 37
    invoke-direct/range {p2 .. p7}, Landroidx/compose/ui/text/input/u;-><init>(ZIZII)V

    return-void
.end method

.method private constructor <init>(ZIZIILandroidx/compose/ui/text/input/p0;)V
    .locals 9

    .prologue
    .line 28
    sget-object v0, La1/e;->c:La1/e$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-static {}, La1/e;->b()La1/e;

    move-result-object v8

    move-object v1, p0

    move v2, p1

    move v3, p2

    move v4, p3

    move v5, p4

    move v6, p5

    move-object v7, p6

    .line 30
    invoke-direct/range {v1 .. v8}, Landroidx/compose/ui/text/input/u;-><init>(ZIZIILandroidx/compose/ui/text/input/p0;La1/e;)V

    return-void
.end method

.method public constructor <init>(ZIZIILandroidx/compose/ui/text/input/p0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p8, p7, 0x1

    if-eqz p8, :cond_0

    const/4 p1, 0x0

    :cond_0
    and-int/lit8 p8, p7, 0x2

    if-eqz p8, :cond_1

    .line 21
    sget-object p2, Landroidx/compose/ui/text/input/a0;->b:Landroidx/compose/ui/text/input/a0$a;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    invoke-static {}, Landroidx/compose/ui/text/input/a0;->b()I

    move-result p2

    :cond_1
    and-int/lit8 p8, p7, 0x4

    if-eqz p8, :cond_2

    const/4 p3, 0x1

    :cond_2
    and-int/lit8 p8, p7, 0x8

    if-eqz p8, :cond_3

    .line 23
    sget-object p4, Landroidx/compose/ui/text/input/b0;->b:Landroidx/compose/ui/text/input/b0$a;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->h()I

    move-result p4

    :cond_3
    and-int/lit8 p8, p7, 0x10

    if-eqz p8, :cond_4

    .line 25
    sget-object p5, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Landroidx/compose/ui/text/input/t;->a()I

    move-result p5

    :cond_4
    and-int/lit8 p7, p7, 0x20

    if-eqz p7, :cond_5

    const/4 p6, 0x0

    :cond_5
    move p7, p5

    move-object p8, p6

    move p5, p3

    move p6, p4

    move p3, p1

    move p4, p2

    move-object p2, p0

    .line 27
    invoke-direct/range {p2 .. p8}, Landroidx/compose/ui/text/input/u;-><init>(ZIZIILandroidx/compose/ui/text/input/p0;)V

    return-void
.end method

.method private constructor <init>(ZIZIILandroidx/compose/ui/text/input/p0;La1/e;)V
    .locals 0

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-boolean p1, p0, Landroidx/compose/ui/text/input/u;->a:Z

    .line 6
    iput p2, p0, Landroidx/compose/ui/text/input/u;->b:I

    .line 7
    iput-boolean p3, p0, Landroidx/compose/ui/text/input/u;->c:Z

    .line 8
    iput p4, p0, Landroidx/compose/ui/text/input/u;->d:I

    .line 9
    iput p5, p0, Landroidx/compose/ui/text/input/u;->e:I

    .line 10
    iput-object p6, p0, Landroidx/compose/ui/text/input/u;->f:Landroidx/compose/ui/text/input/p0;

    .line 11
    iput-object p7, p0, Landroidx/compose/ui/text/input/u;->g:La1/e;

    return-void
.end method

.method public constructor <init>(ZIZIILandroidx/compose/ui/text/input/p0;La1/e;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p9, p8, 0x1

    if-eqz p9, :cond_0

    const/4 p1, 0x0

    :cond_0
    and-int/lit8 p9, p8, 0x2

    if-eqz p9, :cond_1

    .line 12
    sget-object p2, Landroidx/compose/ui/text/input/a0;->b:Landroidx/compose/ui/text/input/a0$a;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    invoke-static {}, Landroidx/compose/ui/text/input/a0;->b()I

    move-result p2

    :cond_1
    and-int/lit8 p9, p8, 0x4

    if-eqz p9, :cond_2

    const/4 p3, 0x1

    :cond_2
    and-int/lit8 p9, p8, 0x8

    if-eqz p9, :cond_3

    .line 14
    sget-object p4, Landroidx/compose/ui/text/input/b0;->b:Landroidx/compose/ui/text/input/b0$a;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->h()I

    move-result p4

    :cond_3
    and-int/lit8 p9, p8, 0x10

    if-eqz p9, :cond_4

    .line 16
    sget-object p5, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {}, Landroidx/compose/ui/text/input/t;->a()I

    move-result p5

    :cond_4
    and-int/lit8 p9, p8, 0x20

    if-eqz p9, :cond_5

    const/4 p6, 0x0

    :cond_5
    and-int/lit8 p8, p8, 0x40

    if-eqz p8, :cond_6

    .line 18
    sget-object p7, La1/e;->c:La1/e$a;

    invoke-virtual {p7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    invoke-static {}, La1/e;->b()La1/e;

    move-result-object p7

    :cond_6
    move-object p8, p6

    move-object p9, p7

    move p6, p4

    move p7, p5

    move p4, p2

    move p5, p3

    move-object p2, p0

    move p3, p1

    .line 20
    invoke-direct/range {p2 .. p9}, Landroidx/compose/ui/text/input/u;-><init>(ZIZIILandroidx/compose/ui/text/input/p0;La1/e;)V

    return-void
.end method

.method public synthetic constructor <init>(ZIZIILandroidx/compose/ui/text/input/p0;La1/e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p7}, Landroidx/compose/ui/text/input/u;-><init>(ZIZIILandroidx/compose/ui/text/input/p0;La1/e;)V

    return-void
.end method

.method public synthetic constructor <init>(ZIZIILandroidx/compose/ui/text/input/p0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Please use the new constructor that takes optional hintLocales parameter."
    .end annotation

    .prologue
    .line 2
    invoke-direct/range {p0 .. p6}, Landroidx/compose/ui/text/input/u;-><init>(ZIZIILandroidx/compose/ui/text/input/p0;)V

    return-void
.end method

.method public synthetic constructor <init>(ZIZIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Please use the new constructor that takes optional platformImeOptions parameter."
    .end annotation

    .prologue
    .line 3
    invoke-direct/range {p0 .. p5}, Landroidx/compose/ui/text/input/u;-><init>(ZIZII)V

    return-void
.end method

.method public static final synthetic a()Landroidx/compose/ui/text/input/u;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/input/u;->j:Landroidx/compose/ui/text/input/u;

    .line 3
    return-object v0
.end method

.method public static synthetic c(Landroidx/compose/ui/text/input/u;ZIZIILandroidx/compose/ui/text/input/p0;ILjava/lang/Object;)Landroidx/compose/ui/text/input/u;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p8, p7, 0x1

    .line 3
    if-eqz p8, :cond_0

    .line 5
    iget-boolean p1, p0, Landroidx/compose/ui/text/input/u;->a:Z

    .line 7
    :cond_0
    and-int/lit8 p8, p7, 0x2

    .line 9
    if-eqz p8, :cond_1

    .line 11
    iget p2, p0, Landroidx/compose/ui/text/input/u;->b:I

    .line 13
    :cond_1
    and-int/lit8 p8, p7, 0x4

    .line 15
    if-eqz p8, :cond_2

    .line 17
    iget-boolean p3, p0, Landroidx/compose/ui/text/input/u;->c:Z

    .line 19
    :cond_2
    and-int/lit8 p8, p7, 0x8

    .line 21
    if-eqz p8, :cond_3

    .line 23
    iget p4, p0, Landroidx/compose/ui/text/input/u;->d:I

    .line 25
    :cond_3
    and-int/lit8 p8, p7, 0x10

    .line 27
    if-eqz p8, :cond_4

    .line 29
    iget p5, p0, Landroidx/compose/ui/text/input/u;->e:I

    .line 31
    :cond_4
    and-int/lit8 p7, p7, 0x20

    .line 33
    if-eqz p7, :cond_5

    .line 35
    iget-object p6, p0, Landroidx/compose/ui/text/input/u;->f:Landroidx/compose/ui/text/input/p0;

    .line 37
    :cond_5
    move p7, p5

    .line 38
    move-object p8, p6

    .line 39
    move p5, p3

    .line 40
    move p6, p4

    .line 41
    move p3, p1

    .line 42
    move p4, p2

    .line 43
    move-object p2, p0

    .line 44
    invoke-virtual/range {p2 .. p8}, Landroidx/compose/ui/text/input/u;->b(ZIZIILandroidx/compose/ui/text/input/p0;)Landroidx/compose/ui/text/input/u;

    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/ui/text/input/u;ZIZIIILjava/lang/Object;)Landroidx/compose/ui/text/input/u;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 3
    if-eqz p7, :cond_0

    .line 5
    iget-boolean p1, p0, Landroidx/compose/ui/text/input/u;->a:Z

    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x2

    .line 9
    if-eqz p7, :cond_1

    .line 11
    iget p2, p0, Landroidx/compose/ui/text/input/u;->b:I

    .line 13
    :cond_1
    and-int/lit8 p7, p6, 0x4

    .line 15
    if-eqz p7, :cond_2

    .line 17
    iget-boolean p3, p0, Landroidx/compose/ui/text/input/u;->c:Z

    .line 19
    :cond_2
    and-int/lit8 p7, p6, 0x8

    .line 21
    if-eqz p7, :cond_3

    .line 23
    iget p4, p0, Landroidx/compose/ui/text/input/u;->d:I

    .line 25
    :cond_3
    and-int/lit8 p6, p6, 0x10

    .line 27
    if-eqz p6, :cond_4

    .line 29
    iget p5, p0, Landroidx/compose/ui/text/input/u;->e:I

    .line 31
    :cond_4
    move p6, p4

    .line 32
    move p7, p5

    .line 33
    move p4, p2

    .line 34
    move p5, p3

    .line 35
    move-object p2, p0

    .line 36
    move p3, p1

    .line 37
    invoke-virtual/range {p2 .. p7}, Landroidx/compose/ui/text/input/u;->d(ZIZII)Landroidx/compose/ui/text/input/u;

    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method public static g(Landroidx/compose/ui/text/input/u;ZIZIILandroidx/compose/ui/text/input/p0;La1/e;ILjava/lang/Object;)Landroidx/compose/ui/text/input/u;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p9, p8, 0x1

    .line 3
    if-eqz p9, :cond_0

    .line 5
    iget-boolean p1, p0, Landroidx/compose/ui/text/input/u;->a:Z

    .line 7
    :cond_0
    and-int/lit8 p9, p8, 0x2

    .line 9
    if-eqz p9, :cond_1

    .line 11
    iget p2, p0, Landroidx/compose/ui/text/input/u;->b:I

    .line 13
    :cond_1
    and-int/lit8 p9, p8, 0x4

    .line 15
    if-eqz p9, :cond_2

    .line 17
    iget-boolean p3, p0, Landroidx/compose/ui/text/input/u;->c:Z

    .line 19
    :cond_2
    and-int/lit8 p9, p8, 0x8

    .line 21
    if-eqz p9, :cond_3

    .line 23
    iget p4, p0, Landroidx/compose/ui/text/input/u;->d:I

    .line 25
    :cond_3
    and-int/lit8 p9, p8, 0x10

    .line 27
    if-eqz p9, :cond_4

    .line 29
    iget p5, p0, Landroidx/compose/ui/text/input/u;->e:I

    .line 31
    :cond_4
    and-int/lit8 p9, p8, 0x20

    .line 33
    if-eqz p9, :cond_5

    .line 35
    iget-object p6, p0, Landroidx/compose/ui/text/input/u;->f:Landroidx/compose/ui/text/input/p0;

    .line 37
    :cond_5
    and-int/lit8 p8, p8, 0x40

    .line 39
    if-eqz p8, :cond_6

    .line 41
    iget-object p7, p0, Landroidx/compose/ui/text/input/u;->g:La1/e;

    .line 43
    :cond_6
    move-object p9, p7

    .line 44
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    move-object p8, p6

    .line 48
    move p6, p4

    .line 49
    move p4, p2

    .line 50
    new-instance p2, Landroidx/compose/ui/text/input/u;

    .line 52
    move p7, p5

    .line 53
    move p5, p3

    .line 54
    move p3, p1

    .line 55
    invoke-direct/range {p2 .. p9}, Landroidx/compose/ui/text/input/u;-><init>(ZIZIILandroidx/compose/ui/text/input/p0;La1/e;)V

    .line 58
    return-object p2
.end method


# virtual methods
.method public final synthetic b(ZIZIILandroidx/compose/ui/text/input/p0;)Landroidx/compose/ui/text/input/u;
    .locals 8
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Please use the new copy function that takes optional hintLocales parameter."
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/input/u;

    .line 3
    iget-object v7, p0, Landroidx/compose/ui/text/input/u;->g:La1/e;

    .line 5
    move v1, p1

    .line 6
    move v2, p2

    .line 7
    move v3, p3

    .line 8
    move v4, p4

    .line 9
    move v5, p5

    .line 10
    move-object v6, p6

    .line 11
    invoke-direct/range {v0 .. v7}, Landroidx/compose/ui/text/input/u;-><init>(ZIZIILandroidx/compose/ui/text/input/p0;La1/e;)V

    .line 14
    return-object v0
.end method

.method public final synthetic d(ZIZII)Landroidx/compose/ui/text/input/u;
    .locals 8
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Please use the new copy function that takes optional platformImeOptions parameter."
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/input/u;

    .line 3
    iget-object v6, p0, Landroidx/compose/ui/text/input/u;->f:Landroidx/compose/ui/text/input/p0;

    .line 5
    iget-object v7, p0, Landroidx/compose/ui/text/input/u;->g:La1/e;

    .line 7
    move v1, p1

    .line 8
    move v2, p2

    .line 9
    move v3, p3

    .line 10
    move v4, p4

    .line 11
    move v5, p5

    .line 12
    invoke-direct/range {v0 .. v7}, Landroidx/compose/ui/text/input/u;-><init>(ZIZIILandroidx/compose/ui/text/input/p0;La1/e;)V

    .line 15
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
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
    instance-of v1, p1, Landroidx/compose/ui/text/input/u;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    iget-boolean v1, p0, Landroidx/compose/ui/text/input/u;->a:Z

    .line 13
    check-cast p1, Landroidx/compose/ui/text/input/u;

    .line 15
    iget-boolean v3, p1, Landroidx/compose/ui/text/input/u;->a:Z

    .line 17
    if-eq v1, v3, :cond_2

    .line 19
    return v2

    .line 20
    :cond_2
    iget v1, p0, Landroidx/compose/ui/text/input/u;->b:I

    .line 22
    iget v3, p1, Landroidx/compose/ui/text/input/u;->b:I

    .line 24
    if-ne v1, v3, :cond_6

    .line 26
    iget-boolean v1, p0, Landroidx/compose/ui/text/input/u;->c:Z

    .line 28
    iget-boolean v3, p1, Landroidx/compose/ui/text/input/u;->c:Z

    .line 30
    if-eq v1, v3, :cond_3

    .line 32
    return v2

    .line 33
    :cond_3
    iget v1, p0, Landroidx/compose/ui/text/input/u;->d:I

    .line 35
    iget v3, p1, Landroidx/compose/ui/text/input/u;->d:I

    .line 37
    if-ne v1, v3, :cond_6

    .line 39
    iget v1, p0, Landroidx/compose/ui/text/input/u;->e:I

    .line 41
    iget v3, p1, Landroidx/compose/ui/text/input/u;->e:I

    .line 43
    if-ne v1, v3, :cond_6

    .line 45
    iget-object v1, p0, Landroidx/compose/ui/text/input/u;->f:Landroidx/compose/ui/text/input/p0;

    .line 47
    iget-object v3, p1, Landroidx/compose/ui/text/input/u;->f:Landroidx/compose/ui/text/input/p0;

    .line 49
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    move-result v1

    .line 53
    if-nez v1, :cond_4

    .line 55
    return v2

    .line 56
    :cond_4
    iget-object v1, p0, Landroidx/compose/ui/text/input/u;->g:La1/e;

    .line 58
    iget-object p1, p1, Landroidx/compose/ui/text/input/u;->g:La1/e;

    .line 60
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 63
    move-result p1

    .line 64
    if-nez p1, :cond_5

    .line 66
    return v2

    .line 67
    :cond_5
    return v0

    .line 68
    :cond_6
    return v2
.end method

.method public final f(ZIZIILandroidx/compose/ui/text/input/p0;La1/e;)Landroidx/compose/ui/text/input/u;
    .locals 8
    .param p6    # Landroidx/compose/ui/text/input/p0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # La1/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/input/u;

    .line 3
    move v1, p1

    .line 4
    move v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    move v5, p5

    .line 8
    move-object v6, p6

    .line 9
    move-object v7, p7

    .line 10
    invoke-direct/range {v0 .. v7}, Landroidx/compose/ui/text/input/u;-><init>(ZIZIILandroidx/compose/ui/text/input/p0;La1/e;)V

    .line 13
    return-object v0
.end method

.method public final h()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/text/input/u;->c:Z

    .line 3
    return v0
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/text/input/u;->a:Z

    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget v2, p0, Landroidx/compose/ui/text/input/u;->b:I

    .line 12
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 15
    move-result v0

    .line 16
    iget-boolean v2, p0, Landroidx/compose/ui/text/input/u;->c:Z

    .line 18
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 21
    move-result v0

    .line 22
    iget v2, p0, Landroidx/compose/ui/text/input/u;->d:I

    .line 24
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 27
    move-result v0

    .line 28
    iget v2, p0, Landroidx/compose/ui/text/input/u;->e:I

    .line 30
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 33
    move-result v0

    .line 34
    iget-object v2, p0, Landroidx/compose/ui/text/input/u;->f:Landroidx/compose/ui/text/input/p0;

    .line 36
    if-eqz v2, :cond_0

    .line 38
    invoke-virtual {v2}, Landroidx/compose/ui/text/input/p0;->hashCode()I

    .line 41
    move-result v2

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 v2, 0x0

    .line 44
    :goto_0
    add-int/2addr v0, v2

    .line 45
    mul-int/2addr v0, v1

    .line 46
    iget-object v1, p0, Landroidx/compose/ui/text/input/u;->g:La1/e;

    .line 48
    invoke-virtual {v1}, La1/e;->hashCode()I

    .line 51
    move-result v1

    .line 52
    add-int/2addr v1, v0

    .line 53
    return v1
.end method

.method public final i()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/input/u;->b:I

    .line 3
    return v0
.end method

.method public final j()La1/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/input/u;->g:La1/e;

    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/input/u;->e:I

    .line 3
    return v0
.end method

.method public final l()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/input/u;->d:I

    .line 3
    return v0
.end method

.method public final m()Landroidx/compose/ui/text/input/p0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/input/u;->f:Landroidx/compose/ui/text/input/p0;

    .line 3
    return-object v0
.end method

.method public final n()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/text/input/u;->a:Z

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "ImeOptions(singleLine="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-boolean v1, p0, Landroidx/compose/ui/text/input/u;->a:Z

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", capitalization="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget v1, p0, Landroidx/compose/ui/text/input/u;->b:I

    .line 20
    invoke-static {v1}, Landroidx/compose/ui/text/input/a0;->k(I)Ljava/lang/String;

    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    const-string v1, ", autoCorrect="

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    iget-boolean v1, p0, Landroidx/compose/ui/text/input/u;->c:Z

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 37
    const-string v1, ", keyboardType="

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    iget v1, p0, Landroidx/compose/ui/text/input/u;->d:I

    .line 44
    invoke-static {v1}, Landroidx/compose/ui/text/input/b0;->p(I)Ljava/lang/String;

    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    const-string v1, ", imeAction="

    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    iget v1, p0, Landroidx/compose/ui/text/input/u;->e:I

    .line 58
    invoke-static {v1}, Landroidx/compose/ui/text/input/t;->o(I)Ljava/lang/String;

    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    const-string v1, ", platformImeOptions="

    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    iget-object v1, p0, Landroidx/compose/ui/text/input/u;->f:Landroidx/compose/ui/text/input/p0;

    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    const-string v1, ", hintLocales="

    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    iget-object v1, p0, Landroidx/compose/ui/text/input/u;->g:La1/e;

    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 85
    const/16 v1, 0x29

    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 90
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    move-result-object v0

    .line 94
    return-object v0
.end method
