.class public final Landroidx/compose/foundation/text/m5;
.super Ljava/lang/Object;
.source "KeyboardOptions.kt"


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/m5$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nKeyboardOptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeyboardOptions.kt\nandroidx/compose/foundation/text/KeyboardOptions\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,395:1\n1#2:396\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008.\u0008\u0007\u0018\u0000 T2\u00020\u0001:\u0001-BU\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u0004\u0012\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010BS\u0008\u0017\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u0004\u0012\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0012B1\u0008\u0017\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000f\u0010\u0013B=\u0008\u0017\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u000f\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00162\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J[\u0010\u0019\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ[\u0010\u001b\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJC\u0010\u001d\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ7\u0010\u001f\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008H\u0007\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u00042\u0008\u0010!\u001a\u0004\u0018\u00010\u0001H\u0096\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u000f\u0010(\u001a\u00020\'H\u0016\u00a2\u0006\u0004\u0008(\u0010)J\u0017\u0010*\u001a\u00020\u00002\u0008\u0010!\u001a\u0004\u0018\u00010\u0000\u00a2\u0006\u0004\u0008*\u0010+J\u0019\u0010,\u001a\u00020\u00002\u0008\u0010!\u001a\u0004\u0018\u00010\u0000H\u0001\u00a2\u0006\u0004\u0008,\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008-\u0010.\u001a\u0004\u0008/\u0010&R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u00080\u00101\u001a\u0004\u00082\u00103R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010.\u001a\u0004\u00084\u0010&R\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u00085\u0010.\u001a\u0004\u00086\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u00107\u001a\u0004\u00088\u00109R\u0019\u0010\u000c\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u00101\u001a\u0004\u0008:\u00103R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006\u00a2\u0006\u000c\n\u0004\u0008;\u0010<\u001a\u0004\u0008=\u0010>R\u001a\u0010\u0011\u001a\u00020\u00048FX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008A\u0010B\u001a\u0004\u0008?\u0010@R\u001a\u0010E\u001a\u00020\u00048FX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008D\u0010B\u001a\u0004\u0008C\u0010@R\u0014\u0010G\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008F\u0010@R\u0014\u0010I\u001a\u00020\u00028BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008H\u0010&R\u0014\u0010K\u001a\u00020\u00068BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008J\u0010&R\u0014\u0010M\u001a\u00020\r8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008L\u0010>R\u0014\u0010O\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008N\u0010@R\u0014\u0010Q\u001a\u00020\u00088@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008P\u0010&R\u0014\u0010S\u001a\u00020\u00048@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008R\u0010@\u00a8\u0006U"
    }
    d2 = {
        "Landroidx/compose/foundation/text/m5;",
        "",
        "Landroidx/compose/ui/text/input/a0;",
        "capitalization",
        "",
        "autoCorrectEnabled",
        "Landroidx/compose/ui/text/input/b0;",
        "keyboardType",
        "Landroidx/compose/ui/text/input/t;",
        "imeAction",
        "Landroidx/compose/ui/text/input/p0;",
        "platformImeOptions",
        "showKeyboardOnFocus",
        "La1/e;",
        "hintLocales",
        "<init>",
        "(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "autoCorrect",
        "(IZIILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "(IZIILkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "(IZIILandroidx/compose/ui/text/input/p0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "singleLine",
        "Landroidx/compose/ui/text/input/u;",
        "E",
        "(Z)Landroidx/compose/ui/text/input/u;",
        "e",
        "(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;)Landroidx/compose/foundation/text/m5;",
        "f",
        "(IZIILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;)Landroidx/compose/foundation/text/m5;",
        "i",
        "(IZIILandroidx/compose/ui/text/input/p0;)Landroidx/compose/foundation/text/m5;",
        "c",
        "(IZII)Landroidx/compose/foundation/text/m5;",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "",
        "toString",
        "()Ljava/lang/String;",
        "D",
        "(Landroidx/compose/foundation/text/m5;)Landroidx/compose/foundation/text/m5;",
        "k",
        "a",
        "I",
        "p",
        "b",
        "Ljava/lang/Boolean;",
        "n",
        "()Ljava/lang/Boolean;",
        "v",
        "d",
        "t",
        "Landroidx/compose/ui/text/input/p0;",
        "x",
        "()Landroidx/compose/ui/text/input/p0;",
        "A",
        "g",
        "La1/e;",
        "r",
        "()La1/e;",
        "l",
        "()Z",
        "m",
        "()V",
        "y",
        "z",
        "shouldShowKeyboardOnFocus",
        "o",
        "autoCorrectOrDefault",
        "q",
        "capitalizationOrDefault",
        "w",
        "keyboardTypeOrDefault",
        "s",
        "hintLocalesOrDefault",
        "C",
        "isCompletelyUnspecified",
        "u",
        "imeActionOrDefault",
        "B",
        "showKeyboardOnFocusOrDefault",
        "h",
        "foundation"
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
        "SMAP\nKeyboardOptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeyboardOptions.kt\nandroidx/compose/foundation/text/KeyboardOptions\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,395:1\n1#2:396\n*E\n"
    }
.end annotation


# static fields
.field public static final h:Landroidx/compose/foundation/text/m5$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final i:I

.field private static final j:Landroidx/compose/foundation/text/m5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final k:Landroidx/compose/foundation/text/m5;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:I

.field private final b:Ljava/lang/Boolean;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:I

.field private final d:I

.field private final e:Landroidx/compose/ui/text/input/p0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final f:Ljava/lang/Boolean;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final g:La1/e;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/m5$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/text/m5;->h:Landroidx/compose/foundation/text/m5$a;

    .line 8
    new-instance v1, Landroidx/compose/foundation/text/m5;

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
    invoke-direct/range {v1 .. v10}, Landroidx/compose/foundation/text/m5;-><init>(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 23
    sput-object v1, Landroidx/compose/foundation/text/m5;->j:Landroidx/compose/foundation/text/m5;

    .line 25
    new-instance v2, Landroidx/compose/foundation/text/m5;

    .line 27
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 29
    sget-object v0, Landroidx/compose/ui/text/input/b0;->b:Landroidx/compose/ui/text/input/b0$a;

    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->f()I

    .line 37
    move-result v5

    .line 38
    const/16 v10, 0x79

    .line 40
    const/4 v11, 0x0

    .line 41
    const/4 v3, 0x0

    .line 42
    const/4 v6, 0x0

    .line 43
    const/4 v7, 0x0

    .line 44
    const/4 v8, 0x0

    .line 45
    const/4 v9, 0x0

    .line 46
    invoke-direct/range {v2 .. v11}, Landroidx/compose/foundation/text/m5;-><init>(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 49
    sput-object v2, Landroidx/compose/foundation/text/m5;->k:Landroidx/compose/foundation/text/m5;

    .line 51
    return-void
.end method

.method private constructor <init>(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;)V
    .locals 0

    .prologue
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput p1, p0, Landroidx/compose/foundation/text/m5;->a:I

    .line 7
    iput-object p2, p0, Landroidx/compose/foundation/text/m5;->b:Ljava/lang/Boolean;

    .line 8
    iput p3, p0, Landroidx/compose/foundation/text/m5;->c:I

    .line 9
    iput p4, p0, Landroidx/compose/foundation/text/m5;->d:I

    .line 10
    iput-object p5, p0, Landroidx/compose/foundation/text/m5;->e:Landroidx/compose/ui/text/input/p0;

    .line 11
    iput-object p6, p0, Landroidx/compose/foundation/text/m5;->f:Ljava/lang/Boolean;

    .line 12
    iput-object p7, p0, Landroidx/compose/foundation/text/m5;->g:La1/e;

    return-void
.end method

.method public constructor <init>(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p9, p8, 0x1

    if-eqz p9, :cond_0

    .line 13
    sget-object p1, Landroidx/compose/ui/text/input/a0;->b:Landroidx/compose/ui/text/input/a0$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/text/input/a0;->d()I

    move-result p1

    :cond_0
    and-int/lit8 p9, p8, 0x2

    const/4 v0, 0x0

    if-eqz p9, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p9, p8, 0x4

    if-eqz p9, :cond_2

    .line 15
    sget-object p3, Landroidx/compose/ui/text/input/b0;->b:Landroidx/compose/ui/text/input/b0$a;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->i()I

    move-result p3

    :cond_2
    and-int/lit8 p9, p8, 0x8

    if-eqz p9, :cond_3

    .line 17
    sget-object p4, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/ui/text/input/t;->i()I

    move-result p4

    :cond_3
    and-int/lit8 p9, p8, 0x10

    if-eqz p9, :cond_4

    move-object p5, v0

    :cond_4
    and-int/lit8 p9, p8, 0x20

    if-eqz p9, :cond_5

    move-object p6, v0

    :cond_5
    and-int/lit8 p8, p8, 0x40

    if-eqz p8, :cond_6

    move-object p9, v0

    move-object p7, p5

    move-object p8, p6

    move p5, p3

    move p6, p4

    move p3, p1

    move-object p4, p2

    move-object p2, p0

    goto :goto_0

    :cond_6
    move-object p9, p7

    move-object p8, p6

    move p6, p4

    move-object p7, p5

    move-object p4, p2

    move p5, p3

    move-object p2, p0

    move p3, p1

    .line 19
    :goto_0
    invoke-direct/range {p2 .. p9}, Landroidx/compose/foundation/text/m5;-><init>(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p7}, Landroidx/compose/foundation/text/m5;-><init>(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;)V

    return-void
.end method

.method private constructor <init>(IZII)V
    .locals 10

    .prologue
    .line 37
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    const/16 v8, 0x60

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    move v1, p1

    move v3, p3

    move v4, p4

    .line 38
    invoke-direct/range {v0 .. v9}, Landroidx/compose/foundation/text/m5;-><init>(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(IZIIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    .line 29
    sget-object p1, Landroidx/compose/ui/text/input/a0;->b:Landroidx/compose/ui/text/input/a0$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Landroidx/compose/ui/text/input/a0;->d()I

    move-result p1

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    .line 31
    sget-object p2, Landroidx/compose/foundation/text/m5;->j:Landroidx/compose/foundation/text/m5;

    invoke-direct {p2}, Landroidx/compose/foundation/text/m5;->o()Z

    move-result p2

    :cond_1
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_2

    .line 32
    sget-object p3, Landroidx/compose/ui/text/input/b0;->b:Landroidx/compose/ui/text/input/b0$a;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->i()I

    move-result p3

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    .line 34
    sget-object p4, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    invoke-static {}, Landroidx/compose/ui/text/input/t;->a()I

    move-result p4

    .line 36
    :cond_3
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/m5;-><init>(IZII)V

    return-void
.end method

.method private constructor <init>(IZIILandroidx/compose/ui/text/input/p0;)V
    .locals 10

    .prologue
    .line 47
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    .line 48
    sget-object p2, Landroidx/compose/foundation/text/m5;->j:Landroidx/compose/foundation/text/m5;

    invoke-virtual {p2}, Landroidx/compose/foundation/text/m5;->B()Z

    move-result p2

    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    const/16 v8, 0x40

    const/4 v9, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    move v1, p1

    move v3, p3

    move v4, p4

    move-object v5, p5

    .line 49
    invoke-direct/range {v0 .. v9}, Landroidx/compose/foundation/text/m5;-><init>(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(IZIILandroidx/compose/ui/text/input/p0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p7, p6, 0x1

    if-eqz p7, :cond_0

    .line 39
    sget-object p1, Landroidx/compose/ui/text/input/a0;->b:Landroidx/compose/ui/text/input/a0$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    invoke-static {}, Landroidx/compose/ui/text/input/a0;->b()I

    move-result p1

    :cond_0
    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_1

    .line 41
    sget-object p2, Landroidx/compose/foundation/text/m5;->j:Landroidx/compose/foundation/text/m5;

    invoke-direct {p2}, Landroidx/compose/foundation/text/m5;->o()Z

    move-result p2

    :cond_1
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_2

    .line 42
    sget-object p3, Landroidx/compose/ui/text/input/b0;->b:Landroidx/compose/ui/text/input/b0$a;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->h()I

    move-result p3

    :cond_2
    and-int/lit8 p7, p6, 0x8

    if-eqz p7, :cond_3

    .line 44
    sget-object p4, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    invoke-static {}, Landroidx/compose/ui/text/input/t;->a()I

    move-result p4

    :cond_3
    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_4

    const/4 p5, 0x0

    :cond_4
    move p6, p4

    move-object p7, p5

    move p4, p2

    move p5, p3

    move-object p2, p0

    move p3, p1

    .line 46
    invoke-direct/range {p2 .. p7}, Landroidx/compose/foundation/text/m5;-><init>(IZIILandroidx/compose/ui/text/input/p0;)V

    return-void
.end method

.method private constructor <init>(IZIILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;)V
    .locals 8

    .prologue
    .line 27
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    move-object v0, p0

    move v1, p1

    move v3, p3

    move v4, p4

    move-object v5, p5

    move-object v6, p6

    move-object v7, p7

    .line 28
    invoke-direct/range {v0 .. v7}, Landroidx/compose/foundation/text/m5;-><init>(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;)V

    return-void
.end method

.method public constructor <init>(IZIILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p9, p8, 0x1

    if-eqz p9, :cond_0

    .line 20
    sget-object p1, Landroidx/compose/ui/text/input/a0;->b:Landroidx/compose/ui/text/input/a0$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    invoke-static {}, Landroidx/compose/ui/text/input/a0;->d()I

    move-result p1

    :cond_0
    and-int/lit8 p9, p8, 0x4

    if-eqz p9, :cond_1

    .line 22
    sget-object p3, Landroidx/compose/ui/text/input/b0;->b:Landroidx/compose/ui/text/input/b0$a;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->i()I

    move-result p3

    :cond_1
    and-int/lit8 p9, p8, 0x8

    if-eqz p9, :cond_2

    .line 24
    sget-object p4, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    invoke-static {}, Landroidx/compose/ui/text/input/t;->i()I

    move-result p4

    :cond_2
    and-int/lit8 p9, p8, 0x10

    const/4 v0, 0x0

    if-eqz p9, :cond_3

    move-object p5, v0

    :cond_3
    and-int/lit8 p9, p8, 0x20

    if-eqz p9, :cond_4

    move-object p6, v0

    :cond_4
    and-int/lit8 p8, p8, 0x40

    if-eqz p8, :cond_5

    move-object p9, v0

    move-object p7, p5

    move-object p8, p6

    move p5, p3

    move p6, p4

    move p3, p1

    move p4, p2

    move-object p2, p0

    goto :goto_0

    :cond_5
    move-object p9, p7

    move-object p8, p6

    move p6, p4

    move-object p7, p5

    move p4, p2

    move p5, p3

    move-object p2, p0

    move p3, p1

    .line 26
    :goto_0
    invoke-direct/range {p2 .. p9}, Landroidx/compose/foundation/text/m5;-><init>(IZIILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;)V

    return-void
.end method

.method public synthetic constructor <init>(IZIILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->WARNING:Lkotlin/DeprecationLevel;
        message = "Please use the new constructor that takes optional autoCorrectEnabled parameter."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "KeyboardOptions(capitalization = capitalization, autoCorrectEnabled = autoCorrect, keyboardType = keyboardType, imeAction = imeAction,platformImeOptions = platformImeOptions, showKeyboardOnFocus = showKeyboardOnFocus,hintLocales = hintLocales)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 2
    invoke-direct/range {p0 .. p7}, Landroidx/compose/foundation/text/m5;-><init>(IZIILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;)V

    return-void
.end method

.method public synthetic constructor <init>(IZIILandroidx/compose/ui/text/input/p0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compat"
    .end annotation

    .prologue
    .line 3
    invoke-direct/range {p0 .. p5}, Landroidx/compose/foundation/text/m5;-><init>(IZIILandroidx/compose/ui/text/input/p0;)V

    return-void
.end method

.method public synthetic constructor <init>(IZIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Please use the new constructor that takes optional platformImeOptions parameter."
    .end annotation

    .prologue
    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/m5;-><init>(IZII)V

    return-void
.end method

.method private final C()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/m5;->a:I

    .line 3
    sget-object v1, Landroidx/compose/ui/text/input/a0;->b:Landroidx/compose/ui/text/input/a0$a;

    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/ui/text/input/a0;->d()I

    .line 11
    move-result v1

    .line 12
    if-ne v0, v1, :cond_0

    .line 14
    iget-object v0, p0, Landroidx/compose/foundation/text/m5;->b:Ljava/lang/Boolean;

    .line 16
    if-nez v0, :cond_0

    .line 18
    iget v0, p0, Landroidx/compose/foundation/text/m5;->c:I

    .line 20
    sget-object v1, Landroidx/compose/ui/text/input/b0;->b:Landroidx/compose/ui/text/input/b0$a;

    .line 22
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->i()I

    .line 28
    move-result v1

    .line 29
    if-ne v0, v1, :cond_0

    .line 31
    iget v0, p0, Landroidx/compose/foundation/text/m5;->d:I

    .line 33
    sget-object v1, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    .line 35
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-static {}, Landroidx/compose/ui/text/input/t;->i()I

    .line 41
    move-result v1

    .line 42
    if-ne v0, v1, :cond_0

    .line 44
    iget-object v0, p0, Landroidx/compose/foundation/text/m5;->e:Landroidx/compose/ui/text/input/p0;

    .line 46
    if-nez v0, :cond_0

    .line 48
    iget-object v0, p0, Landroidx/compose/foundation/text/m5;->f:Ljava/lang/Boolean;

    .line 50
    if-nez v0, :cond_0

    .line 52
    iget-object v0, p0, Landroidx/compose/foundation/text/m5;->g:La1/e;

    .line 54
    if-nez v0, :cond_0

    .line 56
    const/4 v0, 0x1

    .line 57
    return v0

    .line 58
    :cond_0
    const/4 v0, 0x0

    .line 59
    return v0
.end method

.method public static F(Landroidx/compose/foundation/text/m5;ZILjava/lang/Object;)Landroidx/compose/ui/text/input/u;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/ui/text/input/u;->h:Landroidx/compose/ui/text/input/u$a;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/text/input/u;->a()Landroidx/compose/ui/text/input/u;

    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/u;->n()Z

    .line 17
    move-result p1

    .line 18
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/m5;->E(Z)Landroidx/compose/ui/text/input/u;

    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static final synthetic a()Landroidx/compose/foundation/text/m5;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/m5;->j:Landroidx/compose/foundation/text/m5;

    .line 3
    return-object v0
.end method

.method public static final synthetic b()Landroidx/compose/foundation/text/m5;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/m5;->k:Landroidx/compose/foundation/text/m5;

    .line 3
    return-object v0
.end method

.method public static synthetic d(Landroidx/compose/foundation/text/m5;IZIIILjava/lang/Object;)Landroidx/compose/foundation/text/m5;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 3
    if-eqz p6, :cond_0

    .line 5
    iget p1, p0, Landroidx/compose/foundation/text/m5;->a:I

    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x2

    .line 9
    if-eqz p6, :cond_1

    .line 11
    invoke-direct {p0}, Landroidx/compose/foundation/text/m5;->o()Z

    .line 14
    move-result p2

    .line 15
    :cond_1
    and-int/lit8 p6, p5, 0x4

    .line 17
    if-eqz p6, :cond_2

    .line 19
    iget p3, p0, Landroidx/compose/foundation/text/m5;->c:I

    .line 21
    :cond_2
    and-int/lit8 p5, p5, 0x8

    .line 23
    if-eqz p5, :cond_3

    .line 25
    iget p4, p0, Landroidx/compose/foundation/text/m5;->d:I

    .line 27
    :cond_3
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/m5;->c(IZII)Landroidx/compose/foundation/text/m5;

    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method public static g(Landroidx/compose/foundation/text/m5;ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;ILjava/lang/Object;)Landroidx/compose/foundation/text/m5;
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p9, p8, 0x1

    .line 3
    if-eqz p9, :cond_0

    .line 5
    iget p1, p0, Landroidx/compose/foundation/text/m5;->a:I

    .line 7
    :cond_0
    and-int/lit8 p9, p8, 0x2

    .line 9
    if-eqz p9, :cond_1

    .line 11
    iget-object p2, p0, Landroidx/compose/foundation/text/m5;->b:Ljava/lang/Boolean;

    .line 13
    :cond_1
    and-int/lit8 p9, p8, 0x4

    .line 15
    if-eqz p9, :cond_2

    .line 17
    iget p3, p0, Landroidx/compose/foundation/text/m5;->c:I

    .line 19
    :cond_2
    and-int/lit8 p9, p8, 0x8

    .line 21
    if-eqz p9, :cond_3

    .line 23
    iget p4, p0, Landroidx/compose/foundation/text/m5;->d:I

    .line 25
    :cond_3
    and-int/lit8 p9, p8, 0x10

    .line 27
    if-eqz p9, :cond_4

    .line 29
    iget-object p5, p0, Landroidx/compose/foundation/text/m5;->e:Landroidx/compose/ui/text/input/p0;

    .line 31
    :cond_4
    and-int/lit8 p9, p8, 0x20

    .line 33
    const/4 v0, 0x0

    .line 34
    if-eqz p9, :cond_5

    .line 36
    move-object p6, v0

    .line 37
    :cond_5
    and-int/lit8 p8, p8, 0x40

    .line 39
    if-eqz p8, :cond_6

    .line 41
    move-object p9, v0

    .line 42
    goto :goto_0

    .line 43
    :cond_6
    move-object p9, p7

    .line 44
    :goto_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    move-object p8, p6

    .line 48
    move p6, p4

    .line 49
    move-object p4, p2

    .line 50
    new-instance p2, Landroidx/compose/foundation/text/m5;

    .line 52
    move-object p7, p5

    .line 53
    move p5, p3

    .line 54
    move p3, p1

    .line 55
    invoke-direct/range {p2 .. p9}, Landroidx/compose/foundation/text/m5;-><init>(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;)V

    .line 58
    return-object p2
.end method

.method public static synthetic h(Landroidx/compose/foundation/text/m5;IZIILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;ILjava/lang/Object;)Landroidx/compose/foundation/text/m5;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p9, p8, 0x1

    .line 3
    if-eqz p9, :cond_0

    .line 5
    iget p1, p0, Landroidx/compose/foundation/text/m5;->a:I

    .line 7
    :cond_0
    and-int/lit8 p9, p8, 0x2

    .line 9
    if-eqz p9, :cond_1

    .line 11
    invoke-direct {p0}, Landroidx/compose/foundation/text/m5;->o()Z

    .line 14
    move-result p2

    .line 15
    :cond_1
    and-int/lit8 p9, p8, 0x4

    .line 17
    if-eqz p9, :cond_2

    .line 19
    iget p3, p0, Landroidx/compose/foundation/text/m5;->c:I

    .line 21
    :cond_2
    and-int/lit8 p9, p8, 0x8

    .line 23
    if-eqz p9, :cond_3

    .line 25
    iget p4, p0, Landroidx/compose/foundation/text/m5;->d:I

    .line 27
    :cond_3
    and-int/lit8 p9, p8, 0x10

    .line 29
    if-eqz p9, :cond_4

    .line 31
    iget-object p5, p0, Landroidx/compose/foundation/text/m5;->e:Landroidx/compose/ui/text/input/p0;

    .line 33
    :cond_4
    and-int/lit8 p9, p8, 0x20

    .line 35
    if-eqz p9, :cond_5

    .line 37
    invoke-virtual {p0}, Landroidx/compose/foundation/text/m5;->B()Z

    .line 40
    move-result p6

    .line 41
    invoke-static {p6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 44
    move-result-object p6

    .line 45
    :cond_5
    and-int/lit8 p8, p8, 0x40

    .line 47
    if-eqz p8, :cond_6

    .line 49
    iget-object p7, p0, Landroidx/compose/foundation/text/m5;->g:La1/e;

    .line 51
    :cond_6
    move-object p8, p6

    .line 52
    move-object p9, p7

    .line 53
    move p6, p4

    .line 54
    move-object p7, p5

    .line 55
    move p4, p2

    .line 56
    move p5, p3

    .line 57
    move-object p2, p0

    .line 58
    move p3, p1

    .line 59
    invoke-virtual/range {p2 .. p9}, Landroidx/compose/foundation/text/m5;->f(IZIILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;)Landroidx/compose/foundation/text/m5;

    .line 62
    move-result-object p0

    .line 63
    return-object p0
.end method

.method public static synthetic j(Landroidx/compose/foundation/text/m5;IZIILandroidx/compose/ui/text/input/p0;ILjava/lang/Object;)Landroidx/compose/foundation/text/m5;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 3
    if-eqz p7, :cond_0

    .line 5
    iget p1, p0, Landroidx/compose/foundation/text/m5;->a:I

    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x2

    .line 9
    if-eqz p7, :cond_1

    .line 11
    invoke-direct {p0}, Landroidx/compose/foundation/text/m5;->o()Z

    .line 14
    move-result p2

    .line 15
    :cond_1
    and-int/lit8 p7, p6, 0x4

    .line 17
    if-eqz p7, :cond_2

    .line 19
    iget p3, p0, Landroidx/compose/foundation/text/m5;->c:I

    .line 21
    :cond_2
    and-int/lit8 p7, p6, 0x8

    .line 23
    if-eqz p7, :cond_3

    .line 25
    iget p4, p0, Landroidx/compose/foundation/text/m5;->d:I

    .line 27
    :cond_3
    and-int/lit8 p6, p6, 0x10

    .line 29
    if-eqz p6, :cond_4

    .line 31
    iget-object p5, p0, Landroidx/compose/foundation/text/m5;->e:Landroidx/compose/ui/text/input/p0;

    .line 33
    :cond_4
    move p6, p4

    .line 34
    move-object p7, p5

    .line 35
    move p4, p2

    .line 36
    move p5, p3

    .line 37
    move-object p2, p0

    .line 38
    move p3, p1

    .line 39
    invoke-virtual/range {p2 .. p7}, Landroidx/compose/foundation/text/m5;->i(IZIILandroidx/compose/ui/text/input/p0;)Landroidx/compose/foundation/text/m5;

    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method public static synthetic m()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->WARNING:Lkotlin/DeprecationLevel;
        message = "Please use the autoCorrectEnabled property."
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private final o()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/m5;->b:Ljava/lang/Boolean;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x1

    .line 11
    return v0
.end method

.method private final q()I
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/m5;->a:I

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/text/input/a0;->f(I)Landroidx/compose/ui/text/input/a0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/a0;->l()I

    .line 10
    move-result v1

    .line 11
    sget-object v2, Landroidx/compose/ui/text/input/a0;->b:Landroidx/compose/ui/text/input/a0$a;

    .line 13
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/ui/text/input/a0;->d()I

    .line 19
    move-result v3

    .line 20
    if-ne v1, v3, :cond_0

    .line 22
    const/4 v0, 0x0

    .line 23
    :cond_0
    if-eqz v0, :cond_1

    .line 25
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/a0;->l()I

    .line 28
    move-result v0

    .line 29
    return v0

    .line 30
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Landroidx/compose/ui/text/input/a0;->b()I

    .line 36
    move-result v0

    .line 37
    return v0
.end method

.method private final s()La1/e;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/m5;->g:La1/e;

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object v0, La1/e;->c:La1/e$a;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, La1/e;->b()La1/e;

    .line 13
    move-result-object v0

    .line 14
    :cond_0
    return-object v0
.end method

.method private final w()I
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/m5;->c:I

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/text/input/b0;->k(I)Landroidx/compose/ui/text/input/b0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/b0;->q()I

    .line 10
    move-result v1

    .line 11
    sget-object v2, Landroidx/compose/ui/text/input/b0;->b:Landroidx/compose/ui/text/input/b0$a;

    .line 13
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->i()I

    .line 19
    move-result v3

    .line 20
    if-ne v1, v3, :cond_0

    .line 22
    const/4 v0, 0x0

    .line 23
    :cond_0
    if-eqz v0, :cond_1

    .line 25
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/b0;->q()I

    .line 28
    move-result v0

    .line 29
    return v0

    .line 30
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->h()I

    .line 36
    move-result v0

    .line 37
    return v0
.end method

.method public static synthetic z()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Included for binary compatibility. Use showKeyboardOnFocus."
    .end annotation

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public final A()Ljava/lang/Boolean;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/m5;->f:Ljava/lang/Boolean;

    .line 3
    return-object v0
.end method

.method public final B()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/m5;->f:Ljava/lang/Boolean;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x1

    .line 11
    return v0
.end method

.method public final D(Landroidx/compose/foundation/text/m5;)Landroidx/compose/foundation/text/m5;
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/m5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1, p0}, Landroidx/compose/foundation/text/m5;->k(Landroidx/compose/foundation/text/m5;)Landroidx/compose/foundation/text/m5;

    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    return-object p0
.end method

.method public final E(Z)Landroidx/compose/ui/text/input/u;
    .locals 9
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/input/u;

    .line 3
    invoke-direct {p0}, Landroidx/compose/foundation/text/m5;->q()I

    .line 6
    move-result v2

    .line 7
    invoke-direct {p0}, Landroidx/compose/foundation/text/m5;->o()Z

    .line 10
    move-result v3

    .line 11
    invoke-direct {p0}, Landroidx/compose/foundation/text/m5;->w()I

    .line 14
    move-result v4

    .line 15
    invoke-virtual {p0}, Landroidx/compose/foundation/text/m5;->u()I

    .line 18
    move-result v5

    .line 19
    iget-object v6, p0, Landroidx/compose/foundation/text/m5;->e:Landroidx/compose/ui/text/input/p0;

    .line 21
    invoke-direct {p0}, Landroidx/compose/foundation/text/m5;->s()La1/e;

    .line 24
    move-result-object v7

    .line 25
    const/4 v8, 0x0

    .line 26
    move v1, p1

    .line 27
    invoke-direct/range {v0 .. v8}, Landroidx/compose/ui/text/input/u;-><init>(ZIZIILandroidx/compose/ui/text/input/p0;La1/e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 30
    return-object v0
.end method

.method public final synthetic c(IZII)Landroidx/compose/foundation/text/m5;
    .locals 8
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Please use the new copy function that takes optional platformImeOptions parameter."
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/m5;

    .line 3
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object v2

    .line 7
    iget-object v5, p0, Landroidx/compose/foundation/text/m5;->e:Landroidx/compose/ui/text/input/p0;

    .line 9
    iget-object v6, p0, Landroidx/compose/foundation/text/m5;->f:Ljava/lang/Boolean;

    .line 11
    iget-object v7, p0, Landroidx/compose/foundation/text/m5;->g:La1/e;

    .line 13
    move v1, p1

    .line 14
    move v3, p3

    .line 15
    move v4, p4

    .line 16
    invoke-direct/range {v0 .. v7}, Landroidx/compose/foundation/text/m5;-><init>(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;)V

    .line 19
    return-object v0
.end method

.method public final e(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;)Landroidx/compose/foundation/text/m5;
    .locals 8
    .param p2    # Ljava/lang/Boolean;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/text/input/p0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Ljava/lang/Boolean;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # La1/e;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/m5;

    .line 3
    move v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    move-object v5, p5

    .line 8
    move-object v6, p6

    .line 9
    move-object v7, p7

    .line 10
    invoke-direct/range {v0 .. v7}, Landroidx/compose/foundation/text/m5;-><init>(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;)V

    .line 13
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
    instance-of v1, p1, Landroidx/compose/foundation/text/m5;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    iget v1, p0, Landroidx/compose/foundation/text/m5;->a:I

    .line 13
    check-cast p1, Landroidx/compose/foundation/text/m5;

    .line 15
    iget v3, p1, Landroidx/compose/foundation/text/m5;->a:I

    .line 17
    if-ne v1, v3, :cond_6

    .line 19
    iget-object v1, p0, Landroidx/compose/foundation/text/m5;->b:Ljava/lang/Boolean;

    .line 21
    iget-object v3, p1, Landroidx/compose/foundation/text/m5;->b:Ljava/lang/Boolean;

    .line 23
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_2

    .line 29
    return v2

    .line 30
    :cond_2
    iget v1, p0, Landroidx/compose/foundation/text/m5;->c:I

    .line 32
    iget v3, p1, Landroidx/compose/foundation/text/m5;->c:I

    .line 34
    if-ne v1, v3, :cond_6

    .line 36
    iget v1, p0, Landroidx/compose/foundation/text/m5;->d:I

    .line 38
    iget v3, p1, Landroidx/compose/foundation/text/m5;->d:I

    .line 40
    if-ne v1, v3, :cond_6

    .line 42
    iget-object v1, p0, Landroidx/compose/foundation/text/m5;->e:Landroidx/compose/ui/text/input/p0;

    .line 44
    iget-object v3, p1, Landroidx/compose/foundation/text/m5;->e:Landroidx/compose/ui/text/input/p0;

    .line 46
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_3

    .line 52
    return v2

    .line 53
    :cond_3
    iget-object v1, p0, Landroidx/compose/foundation/text/m5;->f:Ljava/lang/Boolean;

    .line 55
    iget-object v3, p1, Landroidx/compose/foundation/text/m5;->f:Ljava/lang/Boolean;

    .line 57
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    move-result v1

    .line 61
    if-nez v1, :cond_4

    .line 63
    return v2

    .line 64
    :cond_4
    iget-object v1, p0, Landroidx/compose/foundation/text/m5;->g:La1/e;

    .line 66
    iget-object p1, p1, Landroidx/compose/foundation/text/m5;->g:La1/e;

    .line 68
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    move-result p1

    .line 72
    if-nez p1, :cond_5

    .line 74
    return v2

    .line 75
    :cond_5
    return v0

    .line 76
    :cond_6
    return v2
.end method

.method public final synthetic f(IZIILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;)Landroidx/compose/foundation/text/m5;
    .locals 8
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Please use the copy function that takes an autoCorrectEnabled parameter."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "copy(capitalization = capitalization, autoCorrectEnabled = autoCorrect, keyboardType = keyboardType, imeAction = imeAction,platformImeOptions = platformImeOptions, showKeyboardOnFocus = showKeyboardOnFocus ?: true,hintLocales = hintLocales)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/m5;

    .line 3
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object v2

    .line 7
    move v1, p1

    .line 8
    move v3, p3

    .line 9
    move v4, p4

    .line 10
    move-object v5, p5

    .line 11
    move-object v6, p6

    .line 12
    move-object v7, p7

    .line 13
    invoke-direct/range {v0 .. v7}, Landroidx/compose/foundation/text/m5;-><init>(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;)V

    .line 16
    return-object v0
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/m5;->a:I

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Landroidx/compose/foundation/text/m5;->b:Ljava/lang/Boolean;

    .line 12
    const/4 v3, 0x0

    .line 13
    if-eqz v2, :cond_0

    .line 15
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 18
    move-result v2

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v2, v3

    .line 21
    :goto_0
    add-int/2addr v0, v2

    .line 22
    mul-int/2addr v0, v1

    .line 23
    iget v2, p0, Landroidx/compose/foundation/text/m5;->c:I

    .line 25
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 28
    move-result v0

    .line 29
    iget v2, p0, Landroidx/compose/foundation/text/m5;->d:I

    .line 31
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 34
    move-result v0

    .line 35
    iget-object v2, p0, Landroidx/compose/foundation/text/m5;->e:Landroidx/compose/ui/text/input/p0;

    .line 37
    if-eqz v2, :cond_1

    .line 39
    invoke-virtual {v2}, Landroidx/compose/ui/text/input/p0;->hashCode()I

    .line 42
    move-result v2

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    move v2, v3

    .line 45
    :goto_1
    add-int/2addr v0, v2

    .line 46
    mul-int/2addr v0, v1

    .line 47
    iget-object v2, p0, Landroidx/compose/foundation/text/m5;->f:Ljava/lang/Boolean;

    .line 49
    if-eqz v2, :cond_2

    .line 51
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 54
    move-result v2

    .line 55
    goto :goto_2

    .line 56
    :cond_2
    move v2, v3

    .line 57
    :goto_2
    add-int/2addr v0, v2

    .line 58
    mul-int/2addr v0, v1

    .line 59
    iget-object v1, p0, Landroidx/compose/foundation/text/m5;->g:La1/e;

    .line 61
    if-eqz v1, :cond_3

    .line 63
    invoke-virtual {v1}, La1/e;->hashCode()I

    .line 66
    move-result v3

    .line 67
    :cond_3
    add-int/2addr v0, v3

    .line 68
    return v0
.end method

.method public final synthetic i(IZIILandroidx/compose/ui/text/input/p0;)Landroidx/compose/foundation/text/m5;
    .locals 8
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/m5;

    .line 3
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object v2

    .line 7
    iget-object v6, p0, Landroidx/compose/foundation/text/m5;->f:Ljava/lang/Boolean;

    .line 9
    iget-object v7, p0, Landroidx/compose/foundation/text/m5;->g:La1/e;

    .line 11
    move v1, p1

    .line 12
    move v3, p3

    .line 13
    move v4, p4

    .line 14
    move-object v5, p5

    .line 15
    invoke-direct/range {v0 .. v7}, Landroidx/compose/foundation/text/m5;-><init>(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;)V

    .line 18
    return-object v0
.end method

.method public final k(Landroidx/compose/foundation/text/m5;)Landroidx/compose/foundation/text/m5;
    .locals 12
    .param p1    # Landroidx/compose/foundation/text/m5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_c

    .line 3
    invoke-direct {p1}, Landroidx/compose/foundation/text/m5;->C()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_c

    .line 9
    invoke-virtual {p1, p0}, Landroidx/compose/foundation/text/m5;->equals(Ljava/lang/Object;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    goto/16 :goto_7

    .line 17
    :cond_0
    invoke-direct {p0}, Landroidx/compose/foundation/text/m5;->C()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    return-object p1

    .line 24
    :cond_1
    iget v0, p0, Landroidx/compose/foundation/text/m5;->a:I

    .line 26
    invoke-static {v0}, Landroidx/compose/ui/text/input/a0;->f(I)Landroidx/compose/ui/text/input/a0;

    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/a0;->l()I

    .line 33
    move-result v1

    .line 34
    sget-object v2, Landroidx/compose/ui/text/input/a0;->b:Landroidx/compose/ui/text/input/a0$a;

    .line 36
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    invoke-static {}, Landroidx/compose/ui/text/input/a0;->d()I

    .line 42
    move-result v2

    .line 43
    const/4 v3, 0x0

    .line 44
    if-ne v1, v2, :cond_2

    .line 46
    move-object v0, v3

    .line 47
    :cond_2
    if-eqz v0, :cond_3

    .line 49
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/a0;->l()I

    .line 52
    move-result v0

    .line 53
    :goto_0
    move v5, v0

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    iget v0, p1, Landroidx/compose/foundation/text/m5;->a:I

    .line 57
    goto :goto_0

    .line 58
    :goto_1
    iget-object v0, p0, Landroidx/compose/foundation/text/m5;->b:Ljava/lang/Boolean;

    .line 60
    if-nez v0, :cond_4

    .line 62
    iget-object v0, p1, Landroidx/compose/foundation/text/m5;->b:Ljava/lang/Boolean;

    .line 64
    :cond_4
    move-object v6, v0

    .line 65
    iget v0, p0, Landroidx/compose/foundation/text/m5;->c:I

    .line 67
    invoke-static {v0}, Landroidx/compose/ui/text/input/b0;->k(I)Landroidx/compose/ui/text/input/b0;

    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/b0;->q()I

    .line 74
    move-result v1

    .line 75
    sget-object v2, Landroidx/compose/ui/text/input/b0;->b:Landroidx/compose/ui/text/input/b0$a;

    .line 77
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->i()I

    .line 83
    move-result v2

    .line 84
    if-ne v1, v2, :cond_5

    .line 86
    move-object v0, v3

    .line 87
    :cond_5
    if-eqz v0, :cond_6

    .line 89
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/b0;->q()I

    .line 92
    move-result v0

    .line 93
    :goto_2
    move v7, v0

    .line 94
    goto :goto_3

    .line 95
    :cond_6
    iget v0, p1, Landroidx/compose/foundation/text/m5;->c:I

    .line 97
    goto :goto_2

    .line 98
    :goto_3
    iget v0, p0, Landroidx/compose/foundation/text/m5;->d:I

    .line 100
    invoke-static {v0}, Landroidx/compose/ui/text/input/t;->j(I)Landroidx/compose/ui/text/input/t;

    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/t;->p()I

    .line 107
    move-result v1

    .line 108
    sget-object v2, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    .line 110
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    invoke-static {}, Landroidx/compose/ui/text/input/t;->i()I

    .line 116
    move-result v2

    .line 117
    if-ne v1, v2, :cond_7

    .line 119
    goto :goto_4

    .line 120
    :cond_7
    move-object v3, v0

    .line 121
    :goto_4
    if-eqz v3, :cond_8

    .line 123
    invoke-virtual {v3}, Landroidx/compose/ui/text/input/t;->p()I

    .line 126
    move-result v0

    .line 127
    :goto_5
    move v8, v0

    .line 128
    goto :goto_6

    .line 129
    :cond_8
    iget v0, p1, Landroidx/compose/foundation/text/m5;->d:I

    .line 131
    goto :goto_5

    .line 132
    :goto_6
    iget-object v0, p0, Landroidx/compose/foundation/text/m5;->e:Landroidx/compose/ui/text/input/p0;

    .line 134
    if-nez v0, :cond_9

    .line 136
    iget-object v0, p1, Landroidx/compose/foundation/text/m5;->e:Landroidx/compose/ui/text/input/p0;

    .line 138
    :cond_9
    move-object v9, v0

    .line 139
    iget-object v0, p0, Landroidx/compose/foundation/text/m5;->f:Ljava/lang/Boolean;

    .line 141
    if-nez v0, :cond_a

    .line 143
    iget-object v0, p1, Landroidx/compose/foundation/text/m5;->f:Ljava/lang/Boolean;

    .line 145
    :cond_a
    move-object v10, v0

    .line 146
    iget-object v0, p0, Landroidx/compose/foundation/text/m5;->g:La1/e;

    .line 148
    if-nez v0, :cond_b

    .line 150
    iget-object v0, p1, Landroidx/compose/foundation/text/m5;->g:La1/e;

    .line 152
    :cond_b
    move-object v11, v0

    .line 153
    new-instance v4, Landroidx/compose/foundation/text/m5;

    .line 155
    invoke-direct/range {v4 .. v11}, Landroidx/compose/foundation/text/m5;-><init>(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;)V

    .line 158
    return-object v4

    .line 159
    :cond_c
    :goto_7
    return-object p0
.end method

.method public final l()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/m5;->o()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final n()Ljava/lang/Boolean;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/m5;->b:Ljava/lang/Boolean;

    .line 3
    return-object v0
.end method

.method public final p()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/m5;->a:I

    .line 3
    return v0
.end method

.method public final r()La1/e;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/m5;->g:La1/e;

    .line 3
    return-object v0
.end method

.method public final t()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/m5;->d:I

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
    const-string v1, "KeyboardOptions(capitalization="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Landroidx/compose/foundation/text/m5;->a:I

    .line 10
    invoke-static {v1}, Landroidx/compose/ui/text/input/a0;->k(I)Ljava/lang/String;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    const-string v1, ", autoCorrectEnabled="

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    iget-object v1, p0, Landroidx/compose/foundation/text/m5;->b:Ljava/lang/Boolean;

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    const-string v1, ", keyboardType="

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    iget v1, p0, Landroidx/compose/foundation/text/m5;->c:I

    .line 34
    invoke-static {v1}, Landroidx/compose/ui/text/input/b0;->p(I)Ljava/lang/String;

    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    const-string v1, ", imeAction="

    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    iget v1, p0, Landroidx/compose/foundation/text/m5;->d:I

    .line 48
    invoke-static {v1}, Landroidx/compose/ui/text/input/t;->o(I)Ljava/lang/String;

    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    const-string v1, ", platformImeOptions="

    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    iget-object v1, p0, Landroidx/compose/foundation/text/m5;->e:Landroidx/compose/ui/text/input/p0;

    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    const-string v1, "showKeyboardOnFocus="

    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    iget-object v1, p0, Landroidx/compose/foundation/text/m5;->f:Ljava/lang/Boolean;

    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    const-string v1, ", hintLocales="

    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    iget-object v1, p0, Landroidx/compose/foundation/text/m5;->g:La1/e;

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

.method public final u()I
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/m5;->d:I

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/text/input/t;->j(I)Landroidx/compose/ui/text/input/t;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/t;->p()I

    .line 10
    move-result v1

    .line 11
    sget-object v2, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    .line 13
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/ui/text/input/t;->i()I

    .line 19
    move-result v3

    .line 20
    if-ne v1, v3, :cond_0

    .line 22
    const/4 v0, 0x0

    .line 23
    :cond_0
    if-eqz v0, :cond_1

    .line 25
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/t;->p()I

    .line 28
    move-result v0

    .line 29
    return v0

    .line 30
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Landroidx/compose/ui/text/input/t;->a()I

    .line 36
    move-result v0

    .line 37
    return v0
.end method

.method public final v()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/m5;->c:I

    .line 3
    return v0
.end method

.method public final x()Landroidx/compose/ui/text/input/p0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/m5;->e:Landroidx/compose/ui/text/input/p0;

    .line 3
    return-object v0
.end method

.method public final synthetic y()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/m5;->f:Ljava/lang/Boolean;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x1

    .line 11
    return v0
.end method
