.class public final Landroidx/compose/ui/text/o4;
.super Ljava/lang/Object;
.source "TextMeasurer.kt"


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/text/o4$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextMeasurer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextMeasurer.kt\nandroidx/compose/ui/text/TextMeasurer\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,455:1\n30#2:456\n80#3:457\n*S KotlinDebug\n*F\n+ 1 TextMeasurer.kt\nandroidx/compose/ui/text/TextMeasurer\n*L\n178#1:456\n178#1:457\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000 /2\u00020\u0001:\u0001#B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0087\u0001\u0010 \u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u00082\u0014\u0008\u0002\u0010\u0018\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00170\u00160\u00152\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u00192\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u0012H\u0007\u00a2\u0006\u0004\u0008 \u0010!Jq\u0010#\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\"2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u00192\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u0012H\u0007\u00a2\u0006\u0004\u0008#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010\'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008 \u0010(R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010*R\u0016\u0010.\u001a\u0004\u0018\u00010+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010-\u00a8\u00060"
    }
    d2 = {
        "Landroidx/compose/ui/text/o4;",
        "",
        "Landroidx/compose/ui/text/font/y$b;",
        "defaultFontFamilyResolver",
        "Landroidx/compose/ui/unit/e;",
        "defaultDensity",
        "Landroidx/compose/ui/unit/x;",
        "defaultLayoutDirection",
        "",
        "cacheSize",
        "<init>",
        "(Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;I)V",
        "Landroidx/compose/ui/text/f;",
        "text",
        "Landroidx/compose/ui/text/v4;",
        "style",
        "Landroidx/compose/ui/text/style/z;",
        "overflow",
        "",
        "softWrap",
        "maxLines",
        "",
        "Landroidx/compose/ui/text/f$e;",
        "Landroidx/compose/ui/text/w0;",
        "placeholders",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "layoutDirection",
        "density",
        "fontFamilyResolver",
        "skipCache",
        "Landroidx/compose/ui/text/m4;",
        "c",
        "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;IZILjava/util/List;JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Z)Landroidx/compose/ui/text/m4;",
        "",
        "a",
        "(Ljava/lang/String;Landroidx/compose/ui/text/v4;IZIJLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Z)Landroidx/compose/ui/text/m4;",
        "Landroidx/compose/ui/text/font/y$b;",
        "b",
        "Landroidx/compose/ui/unit/e;",
        "Landroidx/compose/ui/unit/x;",
        "d",
        "I",
        "Landroidx/compose/ui/text/k4;",
        "e",
        "Landroidx/compose/ui/text/k4;",
        "textLayoutCache",
        "f",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTextMeasurer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextMeasurer.kt\nandroidx/compose/ui/text/TextMeasurer\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,455:1\n30#2:456\n80#3:457\n*S KotlinDebug\n*F\n+ 1 TextMeasurer.kt\nandroidx/compose/ui/text/TextMeasurer\n*L\n178#1:456\n178#1:457\n*E\n"
    }
.end annotation


# static fields
.field public static final f:Landroidx/compose/ui/text/o4$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final g:I


# instance fields
.field private final a:Landroidx/compose/ui/text/font/y$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/ui/unit/x;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:I

.field private final e:Landroidx/compose/ui/text/k4;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/o4$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/text/o4;->f:Landroidx/compose/ui/text/o4$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;I)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/font/y$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/compose/ui/text/o4;->a:Landroidx/compose/ui/text/font/y$b;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/text/o4;->b:Landroidx/compose/ui/unit/e;

    .line 4
    iput-object p3, p0, Landroidx/compose/ui/text/o4;->c:Landroidx/compose/ui/unit/x;

    .line 5
    iput p4, p0, Landroidx/compose/ui/text/o4;->d:I

    if-lez p4, :cond_0

    .line 6
    new-instance p1, Landroidx/compose/ui/text/k4;

    invoke-direct {p1, p4}, Landroidx/compose/ui/text/k4;-><init>(I)V

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    .line 7
    :goto_0
    iput-object p1, p0, Landroidx/compose/ui/text/o4;->e:Landroidx/compose/ui/text/k4;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    const/16 p6, 0x8

    and-int/2addr p5, p6

    if-eqz p5, :cond_0

    move p4, p6

    .line 8
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/ui/text/o4;-><init>(Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;I)V

    return-void
.end method

.method public static b(Landroidx/compose/ui/text/o4;Ljava/lang/String;Landroidx/compose/ui/text/v4;IZIJLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;ZILjava/lang/Object;)Landroidx/compose/ui/text/m4;
    .locals 12

    .prologue
    .line 1
    move/from16 v0, p12

    .line 3
    and-int/lit8 v1, v0, 0x2

    .line 5
    if-eqz v1, :cond_0

    .line 7
    sget-object p2, Landroidx/compose/ui/text/v4;->d:Landroidx/compose/ui/text/v4$a;

    .line 9
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Landroidx/compose/ui/text/v4;->a()Landroidx/compose/ui/text/v4;

    .line 15
    move-result-object p2

    .line 16
    :cond_0
    move-object v2, p2

    .line 17
    and-int/lit8 p2, v0, 0x4

    .line 19
    if-eqz p2, :cond_1

    .line 21
    sget-object p2, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 23
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    .line 29
    move-result p3

    .line 30
    :cond_1
    move v3, p3

    .line 31
    and-int/lit8 p2, v0, 0x8

    .line 33
    if-eqz p2, :cond_2

    .line 35
    const/4 p2, 0x1

    .line 36
    move v4, p2

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    move/from16 v4, p4

    .line 40
    :goto_0
    and-int/lit8 p2, v0, 0x10

    .line 42
    if-eqz p2, :cond_3

    .line 44
    const p2, 0x7fffffff

    .line 47
    move v5, p2

    .line 48
    goto :goto_1

    .line 49
    :cond_3
    move/from16 v5, p5

    .line 51
    :goto_1
    and-int/lit8 p2, v0, 0x20

    .line 53
    if-eqz p2, :cond_4

    .line 55
    const/16 v10, 0xf

    .line 57
    const/4 v11, 0x0

    .line 58
    const/4 v6, 0x0

    .line 59
    const/4 v7, 0x0

    .line 60
    const/4 v8, 0x0

    .line 61
    const/4 v9, 0x0

    .line 62
    invoke-static/range {v6 .. v11}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    .line 65
    move-result-wide p2

    .line 66
    move-wide v6, p2

    .line 67
    goto :goto_2

    .line 68
    :cond_4
    move-wide/from16 v6, p6

    .line 70
    :goto_2
    and-int/lit8 p2, v0, 0x40

    .line 72
    if-eqz p2, :cond_5

    .line 74
    iget-object p2, p0, Landroidx/compose/ui/text/o4;->c:Landroidx/compose/ui/unit/x;

    .line 76
    move-object v8, p2

    .line 77
    goto :goto_3

    .line 78
    :cond_5
    move-object/from16 v8, p8

    .line 80
    :goto_3
    and-int/lit16 p2, v0, 0x80

    .line 82
    if-eqz p2, :cond_6

    .line 84
    iget-object p2, p0, Landroidx/compose/ui/text/o4;->b:Landroidx/compose/ui/unit/e;

    .line 86
    move-object v9, p2

    .line 87
    goto :goto_4

    .line 88
    :cond_6
    move-object/from16 v9, p9

    .line 90
    :goto_4
    and-int/lit16 p2, v0, 0x100

    .line 92
    if-eqz p2, :cond_7

    .line 94
    iget-object p2, p0, Landroidx/compose/ui/text/o4;->a:Landroidx/compose/ui/text/font/y$b;

    .line 96
    move-object v10, p2

    .line 97
    goto :goto_5

    .line 98
    :cond_7
    move-object/from16 v10, p10

    .line 100
    :goto_5
    and-int/lit16 p2, v0, 0x200

    .line 102
    if-eqz p2, :cond_8

    .line 104
    const/4 p2, 0x0

    .line 105
    move v11, p2

    .line 106
    :goto_6
    move-object v0, p0

    .line 107
    move-object v1, p1

    .line 108
    goto :goto_7

    .line 109
    :cond_8
    move/from16 v11, p11

    .line 111
    goto :goto_6

    .line 112
    :goto_7
    invoke-virtual/range {v0 .. v11}, Landroidx/compose/ui/text/o4;->a(Ljava/lang/String;Landroidx/compose/ui/text/v4;IZIJLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Z)Landroidx/compose/ui/text/m4;

    .line 115
    move-result-object p0

    .line 116
    return-object p0
.end method

.method public static d(Landroidx/compose/ui/text/o4;Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;IZILjava/util/List;JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;ZILjava/lang/Object;)Landroidx/compose/ui/text/m4;
    .locals 13

    .prologue
    .line 1
    move/from16 v0, p13

    .line 3
    and-int/lit8 v1, v0, 0x2

    .line 5
    if-eqz v1, :cond_0

    .line 7
    sget-object p2, Landroidx/compose/ui/text/v4;->d:Landroidx/compose/ui/text/v4$a;

    .line 9
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Landroidx/compose/ui/text/v4;->a()Landroidx/compose/ui/text/v4;

    .line 15
    move-result-object p2

    .line 16
    :cond_0
    move-object v2, p2

    .line 17
    and-int/lit8 p2, v0, 0x4

    .line 19
    if-eqz p2, :cond_1

    .line 21
    sget-object p2, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 23
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    .line 29
    move-result p2

    .line 30
    move v3, p2

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    move/from16 v3, p3

    .line 34
    :goto_0
    and-int/lit8 p2, v0, 0x8

    .line 36
    if-eqz p2, :cond_2

    .line 38
    const/4 p2, 0x1

    .line 39
    move v4, p2

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move/from16 v4, p4

    .line 43
    :goto_1
    and-int/lit8 p2, v0, 0x10

    .line 45
    if-eqz p2, :cond_3

    .line 47
    const p2, 0x7fffffff

    .line 50
    move v5, p2

    .line 51
    goto :goto_2

    .line 52
    :cond_3
    move/from16 v5, p5

    .line 54
    :goto_2
    and-int/lit8 p2, v0, 0x20

    .line 56
    if-eqz p2, :cond_4

    .line 58
    sget-object p2, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 60
    move-object v6, p2

    .line 61
    goto :goto_3

    .line 62
    :cond_4
    move-object/from16 v6, p6

    .line 64
    :goto_3
    and-int/lit8 p2, v0, 0x40

    .line 66
    if-eqz p2, :cond_5

    .line 68
    const/16 p2, 0xf

    .line 70
    const/4 v1, 0x0

    .line 71
    const/4 v7, 0x0

    .line 72
    const/4 v8, 0x0

    .line 73
    const/4 v9, 0x0

    .line 74
    const/4 v10, 0x0

    .line 75
    move/from16 p7, p2

    .line 77
    move-object/from16 p8, v1

    .line 79
    move/from16 p3, v7

    .line 81
    move/from16 p4, v8

    .line 83
    move/from16 p5, v9

    .line 85
    move/from16 p6, v10

    .line 87
    invoke-static/range {p3 .. p8}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    .line 90
    move-result-wide v7

    .line 91
    goto :goto_4

    .line 92
    :cond_5
    move-wide/from16 v7, p7

    .line 94
    :goto_4
    and-int/lit16 p2, v0, 0x80

    .line 96
    if-eqz p2, :cond_6

    .line 98
    iget-object p2, p0, Landroidx/compose/ui/text/o4;->c:Landroidx/compose/ui/unit/x;

    .line 100
    move-object v9, p2

    .line 101
    goto :goto_5

    .line 102
    :cond_6
    move-object/from16 v9, p9

    .line 104
    :goto_5
    and-int/lit16 p2, v0, 0x100

    .line 106
    if-eqz p2, :cond_7

    .line 108
    iget-object p2, p0, Landroidx/compose/ui/text/o4;->b:Landroidx/compose/ui/unit/e;

    .line 110
    move-object v10, p2

    .line 111
    goto :goto_6

    .line 112
    :cond_7
    move-object/from16 v10, p10

    .line 114
    :goto_6
    and-int/lit16 p2, v0, 0x200

    .line 116
    if-eqz p2, :cond_8

    .line 118
    iget-object p2, p0, Landroidx/compose/ui/text/o4;->a:Landroidx/compose/ui/text/font/y$b;

    .line 120
    move-object v11, p2

    .line 121
    goto :goto_7

    .line 122
    :cond_8
    move-object/from16 v11, p11

    .line 124
    :goto_7
    and-int/lit16 p2, v0, 0x400

    .line 126
    if-eqz p2, :cond_9

    .line 128
    const/4 p2, 0x0

    .line 129
    move v12, p2

    .line 130
    :goto_8
    move-object v0, p0

    .line 131
    move-object v1, p1

    .line 132
    goto :goto_9

    .line 133
    :cond_9
    move/from16 v12, p12

    .line 135
    goto :goto_8

    .line 136
    :goto_9
    invoke-virtual/range {v0 .. v12}, Landroidx/compose/ui/text/o4;->c(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;IZILjava/util/List;JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Z)Landroidx/compose/ui/text/m4;

    .line 139
    move-result-object p0

    .line 140
    return-object p0
.end method


# virtual methods
.method public final a(Ljava/lang/String;Landroidx/compose/ui/text/v4;IZIJLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Z)Landroidx/compose/ui/text/m4;
    .locals 15
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/ui/text/font/y$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v1, Landroidx/compose/ui/text/f;

    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    move-object/from16 v3, p1

    .line 7
    invoke-direct {v1, v3, v0, v2, v0}, Landroidx/compose/ui/text/f;-><init>(Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 10
    const/16 v13, 0x20

    .line 12
    const/4 v14, 0x0

    .line 13
    const/4 v6, 0x0

    .line 14
    move-object v0, p0

    .line 15
    move-object/from16 v2, p2

    .line 17
    move/from16 v3, p3

    .line 19
    move/from16 v4, p4

    .line 21
    move/from16 v5, p5

    .line 23
    move-wide/from16 v7, p6

    .line 25
    move-object/from16 v9, p8

    .line 27
    move-object/from16 v10, p9

    .line 29
    move-object/from16 v11, p10

    .line 31
    move/from16 v12, p11

    .line 33
    invoke-static/range {v0 .. v14}, Landroidx/compose/ui/text/o4;->d(Landroidx/compose/ui/text/o4;Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;IZILjava/util/List;JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;ZILjava/lang/Object;)Landroidx/compose/ui/text/m4;

    .line 36
    move-result-object v1

    .line 37
    return-object v1
.end method

.method public final c(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;IZILjava/util/List;JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Z)Landroidx/compose/ui/text/m4;
    .locals 13
    .param p1    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/ui/text/font/y$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/f;",
            "Landroidx/compose/ui/text/v4;",
            "IZI",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;J",
            "Landroidx/compose/ui/unit/x;",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/text/font/y$b;",
            "Z)",
            "Landroidx/compose/ui/text/m4;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/l4;

    .line 3
    const/4 v12, 0x0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move/from16 v6, p3

    .line 8
    move/from16 v5, p4

    .line 10
    move/from16 v4, p5

    .line 12
    move-object/from16 v3, p6

    .line 14
    move-wide/from16 v10, p7

    .line 16
    move-object/from16 v8, p9

    .line 18
    move-object/from16 v7, p10

    .line 20
    move-object/from16 v9, p11

    .line 22
    invoke-direct/range {v0 .. v12}, Landroidx/compose/ui/text/l4;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;IZILandroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/font/y$b;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 25
    if-nez p12, :cond_0

    .line 27
    iget-object p1, p0, Landroidx/compose/ui/text/o4;->e:Landroidx/compose/ui/text/k4;

    .line 29
    if-eqz p1, :cond_0

    .line 31
    invoke-virtual {p1, v0}, Landroidx/compose/ui/text/k4;->a(Landroidx/compose/ui/text/l4;)Landroidx/compose/ui/text/m4;

    .line 34
    move-result-object p1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 p1, 0x0

    .line 37
    :goto_0
    if-eqz p1, :cond_1

    .line 39
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->x()Landroidx/compose/ui/text/g0;

    .line 42
    move-result-object p2

    .line 43
    invoke-virtual {p2}, Landroidx/compose/ui/text/g0;->L()F

    .line 46
    move-result p2

    .line 47
    invoke-static {p2}, Landroidx/compose/ui/text/t0;->o(F)I

    .line 50
    move-result p2

    .line 51
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->x()Landroidx/compose/ui/text/g0;

    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v1}, Landroidx/compose/ui/text/g0;->k()F

    .line 58
    move-result v1

    .line 59
    invoke-static {v1}, Landroidx/compose/ui/text/t0;->o(F)I

    .line 62
    move-result v1

    .line 63
    int-to-long v2, p2

    .line 64
    const/16 p2, 0x20

    .line 66
    shl-long/2addr v2, p2

    .line 67
    int-to-long v4, v1

    .line 68
    const-wide v6, 0xffffffffL

    .line 73
    and-long/2addr v4, v6

    .line 74
    or-long v1, v2, v4

    .line 76
    move-wide/from16 v10, p7

    .line 78
    invoke-static {v10, v11, v1, v2}, Landroidx/compose/ui/unit/d;->f(JJ)J

    .line 81
    move-result-wide v1

    .line 82
    invoke-virtual {p1, v0, v1, v2}, Landroidx/compose/ui/text/m4;->a(Landroidx/compose/ui/text/l4;J)Landroidx/compose/ui/text/m4;

    .line 85
    move-result-object p1

    .line 86
    return-object p1

    .line 87
    :cond_1
    sget-object p1, Landroidx/compose/ui/text/o4;->f:Landroidx/compose/ui/text/o4$a;

    .line 89
    invoke-static {p1, v0}, Landroidx/compose/ui/text/o4$a;->a(Landroidx/compose/ui/text/o4$a;Landroidx/compose/ui/text/l4;)Landroidx/compose/ui/text/m4;

    .line 92
    move-result-object p1

    .line 93
    iget-object p2, p0, Landroidx/compose/ui/text/o4;->e:Landroidx/compose/ui/text/k4;

    .line 95
    if-eqz p2, :cond_2

    .line 97
    invoke-virtual {p2, v0, p1}, Landroidx/compose/ui/text/k4;->b(Landroidx/compose/ui/text/l4;Landroidx/compose/ui/text/m4;)V

    .line 100
    :cond_2
    return-object p1
.end method
