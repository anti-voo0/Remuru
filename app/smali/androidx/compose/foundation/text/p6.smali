.class public final Landroidx/compose/foundation/text/p6;
.super Ljava/lang/Object;
.source "TextDelegate.kt"


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/p6$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextDelegate.kt\nandroidx/compose/foundation/text/TextDelegate\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,356:1\n97#2,4:357\n97#2,4:361\n97#2,4:365\n30#3:369\n30#3:371\n80#4:370\n80#4:372\n*S KotlinDebug\n*F\n+ 1 TextDelegate.kt\nandroidx/compose/foundation/text/TextDelegate\n*L\n116#1:357,4\n117#1:361,4\n118#1:365,4\n252#1:369\n265#1:371\n252#1:370\n265#1:372\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u001e\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008\u0001\u0018\u0000 42\u00020\u0001:\u0001%Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u0012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0014\u0008\u0002\u0010\u0014\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00130\u00120\u0011\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001f\u0010 J)\u0010#\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\n\u0008\u0002\u0010\"\u001a\u0004\u0018\u00010!\u00a2\u0006\u0004\u0008#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008%\u0010&\u001a\u0004\u0008\'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008)\u0010*\u001a\u0004\u0008+\u0010,R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008-\u0010.\u001a\u0004\u0008/\u00100R\u0017\u0010\u0008\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u00081\u0010.\u001a\u0004\u00082\u00100R\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008/\u00103\u001a\u0004\u00084\u00105R\u0017\u0010\u000c\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u00086\u0010.\u001a\u0004\u00087\u00100R\u0017\u0010\u000e\u001a\u00020\r8\u0006\u00a2\u0006\u000c\n\u0004\u00082\u00108\u001a\u0004\u0008%\u00109R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006\u00a2\u0006\u000c\n\u0004\u0008:\u0010;\u001a\u0004\u0008)\u0010<R#\u0010\u0014\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00130\u00120\u00118\u0006\u00a2\u0006\u000c\n\u0004\u00087\u0010=\u001a\u0004\u0008>\u0010?R$\u0010F\u001a\u0004\u0018\u00010@8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008A\u0010B\u001a\u0004\u0008A\u0010C\"\u0004\u0008D\u0010ER$\u0010J\u001a\u0004\u0018\u00010\u00198\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008>\u0010G\u001a\u0004\u0008-\u0010H\"\u0004\u0008I\u0010 R\u0014\u0010K\u001a\u00020@8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008:\u0010CR\u0011\u0010L\u001a\u00020\u00068F\u00a2\u0006\u0006\u001a\u0004\u00086\u00100R\u0011\u0010M\u001a\u00020\u00068F\u00a2\u0006\u0006\u001a\u0004\u00081\u00100\u00a8\u0006N"
    }
    d2 = {
        "Landroidx/compose/foundation/text/p6;",
        "",
        "Landroidx/compose/ui/text/f;",
        "text",
        "Landroidx/compose/ui/text/v4;",
        "style",
        "",
        "maxLines",
        "minLines",
        "",
        "softWrap",
        "Landroidx/compose/ui/text/style/z;",
        "overflow",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/text/font/y$b;",
        "fontFamilyResolver",
        "",
        "Landroidx/compose/ui/text/f$e;",
        "Landroidx/compose/ui/text/w0;",
        "placeholders",
        "<init>",
        "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;IIZILandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Landroidx/compose/ui/text/g0;",
        "r",
        "(JLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/g0;",
        "",
        "q",
        "(Landroidx/compose/ui/unit/x;)V",
        "Landroidx/compose/ui/text/m4;",
        "prevResult",
        "o",
        "(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/text/m4;)Landroidx/compose/ui/text/m4;",
        "a",
        "Landroidx/compose/ui/text/f;",
        "n",
        "()Landroidx/compose/ui/text/f;",
        "b",
        "Landroidx/compose/ui/text/v4;",
        "m",
        "()Landroidx/compose/ui/text/v4;",
        "c",
        "I",
        "e",
        "()I",
        "d",
        "g",
        "Z",
        "l",
        "()Z",
        "f",
        "i",
        "Landroidx/compose/ui/unit/e;",
        "()Landroidx/compose/ui/unit/e;",
        "h",
        "Landroidx/compose/ui/text/font/y$b;",
        "()Landroidx/compose/ui/text/font/y$b;",
        "Ljava/util/List;",
        "k",
        "()Ljava/util/List;",
        "Landroidx/compose/ui/text/j0;",
        "j",
        "Landroidx/compose/ui/text/j0;",
        "()Landroidx/compose/ui/text/j0;",
        "t",
        "(Landroidx/compose/ui/text/j0;)V",
        "paragraphIntrinsics",
        "Landroidx/compose/ui/unit/x;",
        "()Landroidx/compose/ui/unit/x;",
        "s",
        "intrinsicsLayoutDirection",
        "nonNullIntrinsics",
        "minIntrinsicWidth",
        "maxIntrinsicWidth",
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
        "SMAP\nTextDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextDelegate.kt\nandroidx/compose/foundation/text/TextDelegate\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,356:1\n97#2,4:357\n97#2,4:361\n97#2,4:365\n30#3:369\n30#3:371\n80#4:370\n80#4:372\n*S KotlinDebug\n*F\n+ 1 TextDelegate.kt\nandroidx/compose/foundation/text/TextDelegate\n*L\n116#1:357,4\n117#1:361,4\n118#1:365,4\n252#1:369\n265#1:371\n252#1:370\n265#1:372\n*E\n"
    }
.end annotation


# static fields
.field public static final l:Landroidx/compose/foundation/text/p6$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final m:I


# instance fields
.field private final a:Landroidx/compose/ui/text/f;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/ui/text/v4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:I

.field private final d:I

.field private final e:Z

.field private final f:I

.field private final g:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Landroidx/compose/ui/text/font/y$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private j:Landroidx/compose/ui/text/j0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private k:Landroidx/compose/ui/unit/x;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/p6$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/text/p6;->l:Landroidx/compose/foundation/text/p6$a;

    .line 8
    return-void
.end method

.method private constructor <init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;IIZILandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/f;",
            "Landroidx/compose/ui/text/v4;",
            "IIZI",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/text/font/y$b;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/text/p6;->a:Landroidx/compose/ui/text/f;

    .line 4
    iput-object p2, p0, Landroidx/compose/foundation/text/p6;->b:Landroidx/compose/ui/text/v4;

    .line 5
    iput p3, p0, Landroidx/compose/foundation/text/p6;->c:I

    .line 6
    iput p4, p0, Landroidx/compose/foundation/text/p6;->d:I

    .line 7
    iput-boolean p5, p0, Landroidx/compose/foundation/text/p6;->e:Z

    .line 8
    iput p6, p0, Landroidx/compose/foundation/text/p6;->f:I

    .line 9
    iput-object p7, p0, Landroidx/compose/foundation/text/p6;->g:Landroidx/compose/ui/unit/e;

    .line 10
    iput-object p8, p0, Landroidx/compose/foundation/text/p6;->h:Landroidx/compose/ui/text/font/y$b;

    .line 11
    iput-object p9, p0, Landroidx/compose/foundation/text/p6;->i:Ljava/util/List;

    const/4 p1, 0x0

    const/4 p2, 0x1

    if-lez p3, :cond_0

    move p5, p2

    goto :goto_0

    :cond_0
    move p5, p1

    :goto_0
    if-nez p5, :cond_1

    .line 12
    const-string p5, "no maxLines"

    .line 13
    invoke-static {p5}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    :cond_1
    if-lez p4, :cond_2

    move p5, p2

    goto :goto_1

    :cond_2
    move p5, p1

    :goto_1
    if-nez p5, :cond_3

    .line 14
    const-string p5, "no minLines"

    .line 15
    invoke-static {p5}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    :cond_3
    if-gt p4, p3, :cond_4

    move p1, p2

    :cond_4
    if-nez p1, :cond_5

    .line 16
    const-string p1, "minLines greater than maxLines"

    .line 17
    invoke-static {p1}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    :cond_5
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;IIZILandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 10

    .prologue
    move/from16 v0, p10

    and-int/lit8 v1, v0, 0x4

    if-eqz v1, :cond_0

    const p3, 0x7fffffff

    :cond_0
    move v3, p3

    and-int/lit8 p3, v0, 0x8

    const/4 v1, 0x1

    if-eqz p3, :cond_1

    move v4, v1

    goto :goto_0

    :cond_1
    move v4, p4

    :goto_0
    and-int/lit8 p3, v0, 0x10

    if-eqz p3, :cond_2

    move v5, v1

    goto :goto_1

    :cond_2
    move v5, p5

    :goto_1
    and-int/lit8 p3, v0, 0x20

    if-eqz p3, :cond_3

    .line 18
    sget-object p3, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    move-result p3

    move v6, p3

    goto :goto_2

    :cond_3
    move/from16 v6, p6

    :goto_2
    and-int/lit16 p3, v0, 0x100

    if-eqz p3, :cond_4

    .line 20
    sget-object p3, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    move-object v9, p3

    :goto_3
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    goto :goto_4

    :cond_4
    move-object/from16 v9, p9

    goto :goto_3

    .line 21
    :goto_4
    invoke-direct/range {v0 .. v9}, Landroidx/compose/foundation/text/p6;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;IIZILandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;IIZILandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p9}, Landroidx/compose/foundation/text/p6;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;IIZILandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;)V

    return-void
.end method

.method private final h()Landroidx/compose/ui/text/j0;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/p6;->j:Landroidx/compose/ui/text/j0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 8
    const-string v1, "layoutIntrinsics must be called first"

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    throw v0
.end method

.method public static synthetic p(Landroidx/compose/foundation/text/p6;JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/text/m4;ILjava/lang/Object;)Landroidx/compose/ui/text/m4;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p5, 0x4

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/p6;->o(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/text/m4;)Landroidx/compose/ui/text/m4;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final r(JLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/g0;
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p0, p3}, Landroidx/compose/foundation/text/p6;->q(Landroidx/compose/ui/unit/x;)V

    .line 4
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 7
    move-result p3

    .line 8
    iget-boolean v0, p0, Landroidx/compose/foundation/text/p6;->e:Z

    .line 10
    if-nez v0, :cond_0

    .line 12
    iget v0, p0, Landroidx/compose/foundation/text/p6;->f:I

    .line 14
    sget-object v1, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    invoke-static {}, Landroidx/compose/ui/text/style/z;->b()I

    .line 22
    move-result v1

    .line 23
    if-ne v0, v1, :cond_1

    .line 25
    :cond_0
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->j(J)Z

    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 31
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 34
    move-result v0

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const v0, 0x7fffffff

    .line 39
    :goto_0
    iget-boolean v1, p0, Landroidx/compose/foundation/text/p6;->e:Z

    .line 41
    if-nez v1, :cond_2

    .line 43
    iget v1, p0, Landroidx/compose/foundation/text/p6;->f:I

    .line 45
    sget-object v2, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 47
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    invoke-static {}, Landroidx/compose/ui/text/style/z;->b()I

    .line 53
    move-result v2

    .line 54
    if-ne v1, v2, :cond_2

    .line 56
    const/4 v1, 0x1

    .line 57
    :goto_1
    move v6, v1

    .line 58
    goto :goto_2

    .line 59
    :cond_2
    iget v1, p0, Landroidx/compose/foundation/text/p6;->c:I

    .line 61
    goto :goto_1

    .line 62
    :goto_2
    if-ne p3, v0, :cond_3

    .line 64
    goto :goto_3

    .line 65
    :cond_3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/p6;->d()I

    .line 68
    move-result v1

    .line 69
    invoke-static {v1, p3, v0}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 72
    move-result v0

    .line 73
    :goto_3
    new-instance v2, Landroidx/compose/ui/text/g0;

    .line 75
    invoke-direct {p0}, Landroidx/compose/foundation/text/p6;->h()Landroidx/compose/ui/text/j0;

    .line 78
    move-result-object v3

    .line 79
    sget-object p3, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 81
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 84
    move-result p1

    .line 85
    const/4 p2, 0x0

    .line 86
    invoke-virtual {p3, p2, v0, p2, p1}, Landroidx/compose/ui/unit/c$a;->b(IIII)J

    .line 89
    move-result-wide v4

    .line 90
    iget v7, p0, Landroidx/compose/foundation/text/p6;->f:I

    .line 92
    const/4 v8, 0x0

    .line 93
    invoke-direct/range {v2 .. v8}, Landroidx/compose/ui/text/g0;-><init>(Landroidx/compose/ui/text/j0;JIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 96
    return-object v2
.end method


# virtual methods
.method public final a()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/p6;->g:Landroidx/compose/ui/unit/e;

    .line 3
    return-object v0
.end method

.method public final b()Landroidx/compose/ui/text/font/y$b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/p6;->h:Landroidx/compose/ui/text/font/y$b;

    .line 3
    return-object v0
.end method

.method public final c()Landroidx/compose/ui/unit/x;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/p6;->k:Landroidx/compose/ui/unit/x;

    .line 3
    return-object v0
.end method

.method public final d()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/p6;->h()Landroidx/compose/ui/text/j0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/text/j0;->e()F

    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Landroidx/compose/foundation/text/q6;->a(F)I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/p6;->c:I

    .line 3
    return v0
.end method

.method public final f()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/p6;->h()Landroidx/compose/ui/text/j0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/text/j0;->b()F

    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Landroidx/compose/foundation/text/q6;->a(F)I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final g()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/p6;->d:I

    .line 3
    return v0
.end method

.method public final i()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/p6;->f:I

    .line 3
    return v0
.end method

.method public final j()Landroidx/compose/ui/text/j0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/p6;->j:Landroidx/compose/ui/text/j0;

    .line 3
    return-object v0
.end method

.method public final k()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/p6;->i:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final l()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/p6;->e:Z

    .line 3
    return v0
.end method

.method public final m()Landroidx/compose/ui/text/v4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/p6;->b:Landroidx/compose/ui/text/v4;

    .line 3
    return-object v0
.end method

.method public final n()Landroidx/compose/ui/text/f;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/p6;->a:Landroidx/compose/ui/text/f;

    .line 3
    return-object v0
.end method

.method public final o(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/text/m4;)Landroidx/compose/ui/text/m4;
    .locals 19
    .param p3    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/text/m4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const/16 v16, 0x20

    .line 5
    if-eqz p4, :cond_0

    .line 7
    iget-object v2, v0, Landroidx/compose/foundation/text/p6;->a:Landroidx/compose/ui/text/f;

    .line 9
    iget-object v3, v0, Landroidx/compose/foundation/text/p6;->b:Landroidx/compose/ui/text/v4;

    .line 11
    iget-object v4, v0, Landroidx/compose/foundation/text/p6;->i:Ljava/util/List;

    .line 13
    iget v5, v0, Landroidx/compose/foundation/text/p6;->c:I

    .line 15
    iget-boolean v6, v0, Landroidx/compose/foundation/text/p6;->e:Z

    .line 17
    iget v7, v0, Landroidx/compose/foundation/text/p6;->f:I

    .line 19
    iget-object v8, v0, Landroidx/compose/foundation/text/p6;->g:Landroidx/compose/ui/unit/e;

    .line 21
    iget-object v10, v0, Landroidx/compose/foundation/text/p6;->h:Landroidx/compose/ui/text/font/y$b;

    .line 23
    move-wide/from16 v11, p1

    .line 25
    move-object/from16 v9, p3

    .line 27
    move-object/from16 v1, p4

    .line 29
    invoke-static/range {v1 .. v12}, Landroidx/compose/foundation/text/q8;->a(Landroidx/compose/ui/text/m4;Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;IZILandroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/font/y$b;J)Z

    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_0

    .line 35
    new-instance v1, Landroidx/compose/ui/text/l4;

    .line 37
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v2}, Landroidx/compose/ui/text/l4;->n()Landroidx/compose/ui/text/f;

    .line 44
    move-result-object v2

    .line 45
    iget-object v3, v0, Landroidx/compose/foundation/text/p6;->b:Landroidx/compose/ui/text/v4;

    .line 47
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v4}, Landroidx/compose/ui/text/l4;->i()Ljava/util/List;

    .line 54
    move-result-object v4

    .line 55
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 58
    move-result-object v5

    .line 59
    invoke-virtual {v5}, Landroidx/compose/ui/text/l4;->g()I

    .line 62
    move-result v5

    .line 63
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 66
    move-result-object v6

    .line 67
    invoke-virtual {v6}, Landroidx/compose/ui/text/l4;->l()Z

    .line 70
    move-result v6

    .line 71
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 74
    move-result-object v7

    .line 75
    invoke-virtual {v7}, Landroidx/compose/ui/text/l4;->h()I

    .line 78
    move-result v7

    .line 79
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 82
    move-result-object v8

    .line 83
    invoke-virtual {v8}, Landroidx/compose/ui/text/l4;->d()Landroidx/compose/ui/unit/e;

    .line 86
    move-result-object v8

    .line 87
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 90
    move-result-object v9

    .line 91
    invoke-virtual {v9}, Landroidx/compose/ui/text/l4;->f()Landroidx/compose/ui/unit/x;

    .line 94
    move-result-object v9

    .line 95
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 98
    move-result-object v10

    .line 99
    invoke-virtual {v10}, Landroidx/compose/ui/text/l4;->e()Landroidx/compose/ui/text/font/y$b;

    .line 102
    move-result-object v10

    .line 103
    const/4 v13, 0x0

    .line 104
    move-wide/from16 v11, p1

    .line 106
    move-object/from16 v14, p4

    .line 108
    const-wide v17, 0xffffffffL

    .line 113
    invoke-direct/range {v1 .. v13}, Landroidx/compose/ui/text/l4;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;IZILandroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/font/y$b;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 116
    invoke-virtual {v14}, Landroidx/compose/ui/text/m4;->x()Landroidx/compose/ui/text/g0;

    .line 119
    move-result-object v2

    .line 120
    invoke-virtual {v2}, Landroidx/compose/ui/text/g0;->L()F

    .line 123
    move-result v2

    .line 124
    invoke-static {v2}, Landroidx/compose/foundation/text/q6;->a(F)I

    .line 127
    move-result v2

    .line 128
    invoke-virtual {v14}, Landroidx/compose/ui/text/m4;->x()Landroidx/compose/ui/text/g0;

    .line 131
    move-result-object v3

    .line 132
    invoke-virtual {v3}, Landroidx/compose/ui/text/g0;->k()F

    .line 135
    move-result v3

    .line 136
    invoke-static {v3}, Landroidx/compose/foundation/text/q6;->a(F)I

    .line 139
    move-result v3

    .line 140
    int-to-long v4, v2

    .line 141
    shl-long v4, v4, v16

    .line 143
    int-to-long v2, v3

    .line 144
    and-long v2, v2, v17

    .line 146
    or-long/2addr v2, v4

    .line 147
    invoke-static {v11, v12, v2, v3}, Landroidx/compose/ui/unit/d;->f(JJ)J

    .line 150
    move-result-wide v2

    .line 151
    invoke-virtual {v14, v1, v2, v3}, Landroidx/compose/ui/text/m4;->a(Landroidx/compose/ui/text/l4;J)Landroidx/compose/ui/text/m4;

    .line 154
    move-result-object v1

    .line 155
    return-object v1

    .line 156
    :cond_0
    move-wide/from16 v11, p1

    .line 158
    const-wide v17, 0xffffffffL

    .line 163
    invoke-direct/range {p0 .. p3}, Landroidx/compose/foundation/text/p6;->r(JLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/g0;

    .line 166
    move-result-object v14

    .line 167
    invoke-virtual {v14}, Landroidx/compose/ui/text/g0;->L()F

    .line 170
    move-result v1

    .line 171
    invoke-static {v1}, Landroidx/compose/foundation/text/q6;->a(F)I

    .line 174
    move-result v1

    .line 175
    invoke-virtual {v14}, Landroidx/compose/ui/text/g0;->k()F

    .line 178
    move-result v2

    .line 179
    invoke-static {v2}, Landroidx/compose/foundation/text/q6;->a(F)I

    .line 182
    move-result v2

    .line 183
    int-to-long v3, v1

    .line 184
    shl-long v3, v3, v16

    .line 186
    int-to-long v1, v2

    .line 187
    and-long v1, v1, v17

    .line 189
    or-long/2addr v1, v3

    .line 190
    invoke-static {v11, v12, v1, v2}, Landroidx/compose/ui/unit/d;->f(JJ)J

    .line 193
    move-result-wide v15

    .line 194
    new-instance v17, Landroidx/compose/ui/text/m4;

    .line 196
    new-instance v1, Landroidx/compose/ui/text/l4;

    .line 198
    iget-object v2, v0, Landroidx/compose/foundation/text/p6;->a:Landroidx/compose/ui/text/f;

    .line 200
    iget-object v3, v0, Landroidx/compose/foundation/text/p6;->b:Landroidx/compose/ui/text/v4;

    .line 202
    iget-object v4, v0, Landroidx/compose/foundation/text/p6;->i:Ljava/util/List;

    .line 204
    iget v5, v0, Landroidx/compose/foundation/text/p6;->c:I

    .line 206
    iget-boolean v6, v0, Landroidx/compose/foundation/text/p6;->e:Z

    .line 208
    iget v7, v0, Landroidx/compose/foundation/text/p6;->f:I

    .line 210
    iget-object v8, v0, Landroidx/compose/foundation/text/p6;->g:Landroidx/compose/ui/unit/e;

    .line 212
    iget-object v10, v0, Landroidx/compose/foundation/text/p6;->h:Landroidx/compose/ui/text/font/y$b;

    .line 214
    const/4 v13, 0x0

    .line 215
    move-object/from16 v9, p3

    .line 217
    invoke-direct/range {v1 .. v13}, Landroidx/compose/ui/text/l4;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;IZILandroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/font/y$b;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 220
    const/4 v7, 0x0

    .line 221
    move-object v3, v1

    .line 222
    move-object v4, v14

    .line 223
    move-wide v5, v15

    .line 224
    move-object/from16 v2, v17

    .line 226
    invoke-direct/range {v2 .. v7}, Landroidx/compose/ui/text/m4;-><init>(Landroidx/compose/ui/text/l4;Landroidx/compose/ui/text/g0;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 229
    return-object v2
.end method

.method public final q(Landroidx/compose/ui/unit/x;)V
    .locals 8
    .param p1    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/p6;->j:Landroidx/compose/ui/text/j0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/text/p6;->k:Landroidx/compose/ui/unit/x;

    .line 7
    if-ne p1, v1, :cond_0

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/text/j0;->a()Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 15
    :cond_0
    iput-object p1, p0, Landroidx/compose/foundation/text/p6;->k:Landroidx/compose/ui/unit/x;

    .line 17
    iget-object v3, p0, Landroidx/compose/foundation/text/p6;->a:Landroidx/compose/ui/text/f;

    .line 19
    iget-object v0, p0, Landroidx/compose/foundation/text/p6;->b:Landroidx/compose/ui/text/v4;

    .line 21
    invoke-static {v0, p1}, Landroidx/compose/ui/text/w4;->d(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/v4;

    .line 24
    move-result-object v4

    .line 25
    iget-object v6, p0, Landroidx/compose/foundation/text/p6;->g:Landroidx/compose/ui/unit/e;

    .line 27
    iget-object v7, p0, Landroidx/compose/foundation/text/p6;->h:Landroidx/compose/ui/text/font/y$b;

    .line 29
    iget-object v5, p0, Landroidx/compose/foundation/text/p6;->i:Ljava/util/List;

    .line 31
    new-instance v2, Landroidx/compose/ui/text/j0;

    .line 33
    invoke-direct/range {v2 .. v7}, Landroidx/compose/ui/text/j0;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)V

    .line 36
    move-object v0, v2

    .line 37
    :cond_1
    iput-object v0, p0, Landroidx/compose/foundation/text/p6;->j:Landroidx/compose/ui/text/j0;

    .line 39
    return-void
.end method

.method public final s(Landroidx/compose/ui/unit/x;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/p6;->k:Landroidx/compose/ui/unit/x;

    .line 3
    return-void
.end method

.method public final t(Landroidx/compose/ui/text/j0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/j0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/p6;->j:Landroidx/compose/ui/text/j0;

    .line 3
    return-void
.end method
