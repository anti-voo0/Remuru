.class public final Landroidx/compose/foundation/contextmenu/t;
.super Ljava/lang/Object;
.source "ContextMenuUi.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nContextMenuUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuUi.kt\nandroidx/compose/foundation/contextmenu/ContextMenuSpec\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,378:1\n118#2:379\n118#2:380\n118#2:381\n118#2:382\n118#2:383\n118#2:384\n118#2:385\n118#2:386\n118#2:387\n118#2:388\n*S KotlinDebug\n*F\n+ 1 ContextMenuUi.kt\nandroidx/compose/foundation/contextmenu/ContextMenuSpec\n*L\n62#1:379\n63#1:380\n64#1:381\n65#1:382\n66#1:383\n69#1:384\n70#1:385\n71#1:386\n72#1:387\n73#1:388\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0017\u0010\r\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\n\u0010\u000cR\u0017\u0010\u0010\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000b\u001a\u0004\u0008\u000f\u0010\u000cR\u0017\u0010\u0013\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u000b\u001a\u0004\u0008\u0012\u0010\u000cR\u0017\u0010\u0016\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u000b\u001a\u0004\u0008\u0015\u0010\u000cR\u0017\u0010\u0018\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u000b\u001a\u0004\u0008\u000e\u0010\u000cR\u0017\u0010\u001e\u001a\u00020\u00198\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001dR\u0017\u0010$\u001a\u00020\u001f8\u0006\u00a2\u0006\u000c\n\u0004\u0008 \u0010!\u001a\u0004\u0008\"\u0010#R\u0017\u0010&\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008%\u0010\u000b\u001a\u0004\u0008 \u0010\u000cR\u0017\u0010(\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010\u000b\u001a\u0004\u0008\'\u0010\u000cR\u0017\u0010)\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\u000b\u001a\u0004\u0008%\u0010\u000cR\u0017\u0010+\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008*\u0010\u000b\u001a\u0004\u0008\u0011\u0010\u000cR\u0017\u0010-\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008,\u0010\u000b\u001a\u0004\u0008\u0014\u0010\u000cR\u0017\u00101\u001a\u00020.8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010/\u001a\u0004\u0008\u0017\u00100R\u0017\u00105\u001a\u0002028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u00103\u001a\u0004\u0008\u001a\u00104R\u0017\u00106\u001a\u00020.8\u0006\u00a2\u0006\u000c\n\u0004\u0008\'\u0010/\u001a\u0004\u0008,\u00100R\u0017\u00107\u001a\u00020.8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010/\u001a\u0004\u0008*\u00100\u00a8\u00068"
    }
    d2 = {
        "Landroidx/compose/foundation/contextmenu/t;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "Landroidx/compose/ui/text/v4;",
        "q",
        "(J)Landroidx/compose/ui/text/v4;",
        "Landroidx/compose/ui/unit/i;",
        "b",
        "F",
        "()F",
        "ContainerWidthMin",
        "c",
        "a",
        "ContainerWidthMax",
        "d",
        "n",
        "ListItemHeight",
        "e",
        "o",
        "MenuContainerElevation",
        "f",
        "CornerRadius",
        "Landroidx/compose/ui/e$c;",
        "g",
        "Landroidx/compose/ui/e$c;",
        "k",
        "()Landroidx/compose/ui/e$c;",
        "LabelVerticalTextAlignment",
        "Landroidx/compose/ui/text/style/l;",
        "h",
        "I",
        "j",
        "()I",
        "LabelHorizontalTextAlignment",
        "i",
        "HorizontalPadding",
        "p",
        "VerticalPadding",
        "IconSize",
        "l",
        "DividerHeight",
        "m",
        "DividerVerticalPadding",
        "Landroidx/compose/ui/unit/a0;",
        "J",
        "()J",
        "FontSize",
        "Landroidx/compose/ui/text/font/v0;",
        "Landroidx/compose/ui/text/font/v0;",
        "()Landroidx/compose/ui/text/font/v0;",
        "FontWeight",
        "LineHeight",
        "LetterSpacing",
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
        "SMAP\nContextMenuUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuUi.kt\nandroidx/compose/foundation/contextmenu/ContextMenuSpec\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,378:1\n118#2:379\n118#2:380\n118#2:381\n118#2:382\n118#2:383\n118#2:384\n118#2:385\n118#2:386\n118#2:387\n118#2:388\n*S KotlinDebug\n*F\n+ 1 ContextMenuUi.kt\nandroidx/compose/foundation/contextmenu/ContextMenuSpec\n*L\n62#1:379\n63#1:380\n64#1:381\n65#1:382\n66#1:383\n69#1:384\n70#1:385\n71#1:386\n72#1:387\n73#1:388\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/foundation/contextmenu/t;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:F

.field private static final c:F

.field private static final d:F

.field private static final e:F

.field private static final f:F

.field private static final g:Landroidx/compose/ui/e$c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final h:I

.field private static final i:F

.field private static final j:F

.field private static final k:F

.field private static final l:F

.field private static final m:F

.field private static final n:J

.field private static final o:Landroidx/compose/ui/text/font/v0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final p:J

.field private static final q:J

.field public static final r:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/contextmenu/t;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/contextmenu/t;->a:Landroidx/compose/foundation/contextmenu/t;

    .line 8
    const/16 v0, 0x70

    .line 10
    int-to-float v0, v0

    .line 11
    sput v0, Landroidx/compose/foundation/contextmenu/t;->b:F

    .line 13
    const/16 v0, 0x118

    .line 15
    int-to-float v0, v0

    .line 16
    sput v0, Landroidx/compose/foundation/contextmenu/t;->c:F

    .line 18
    const/16 v0, 0x30

    .line 20
    int-to-float v0, v0

    .line 21
    sput v0, Landroidx/compose/foundation/contextmenu/t;->d:F

    .line 23
    const/4 v0, 0x3

    .line 24
    int-to-float v0, v0

    .line 25
    sput v0, Landroidx/compose/foundation/contextmenu/t;->e:F

    .line 27
    const/4 v0, 0x4

    .line 28
    int-to-float v0, v0

    .line 29
    sput v0, Landroidx/compose/foundation/contextmenu/t;->f:F

    .line 31
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 33
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->q()Landroidx/compose/ui/e$c;

    .line 36
    move-result-object v0

    .line 37
    sput-object v0, Landroidx/compose/foundation/contextmenu/t;->g:Landroidx/compose/ui/e$c;

    .line 39
    sget-object v0, Landroidx/compose/ui/text/style/l;->b:Landroidx/compose/ui/text/style/l$a;

    .line 41
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    invoke-static {}, Landroidx/compose/ui/text/style/l;->f()I

    .line 47
    move-result v0

    .line 48
    sput v0, Landroidx/compose/foundation/contextmenu/t;->h:I

    .line 50
    const/16 v0, 0xc

    .line 52
    int-to-float v0, v0

    .line 53
    sput v0, Landroidx/compose/foundation/contextmenu/t;->i:F

    .line 55
    const/16 v0, 0x8

    .line 57
    int-to-float v0, v0

    .line 58
    sput v0, Landroidx/compose/foundation/contextmenu/t;->j:F

    .line 60
    const/16 v1, 0x18

    .line 62
    int-to-float v1, v1

    .line 63
    sput v1, Landroidx/compose/foundation/contextmenu/t;->k:F

    .line 65
    const/4 v1, 0x1

    .line 66
    int-to-float v1, v1

    .line 67
    sput v1, Landroidx/compose/foundation/contextmenu/t;->l:F

    .line 69
    sput v0, Landroidx/compose/foundation/contextmenu/t;->m:F

    .line 71
    const/16 v0, 0xe

    .line 73
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 76
    move-result-wide v0

    .line 77
    sput-wide v0, Landroidx/compose/foundation/contextmenu/t;->n:J

    .line 79
    sget-object v0, Landroidx/compose/ui/text/font/v0;->b:Landroidx/compose/ui/text/font/v0$a;

    .line 81
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    invoke-static {}, Landroidx/compose/ui/text/font/v0;->f()Landroidx/compose/ui/text/font/v0;

    .line 87
    move-result-object v0

    .line 88
    sput-object v0, Landroidx/compose/foundation/contextmenu/t;->o:Landroidx/compose/ui/text/font/v0;

    .line 90
    const/16 v0, 0x14

    .line 92
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 95
    move-result-wide v0

    .line 96
    sput-wide v0, Landroidx/compose/foundation/contextmenu/t;->p:J

    .line 98
    const-wide v0, 0x100000000L

    .line 103
    const v2, 0x3dcccccd    # 0.1f

    .line 106
    invoke-static {v0, v1, v2}, Landroidx/compose/ui/unit/b0;->v(JF)J

    .line 109
    move-result-wide v0

    .line 110
    sput-wide v0, Landroidx/compose/foundation/contextmenu/t;->q:J

    .line 112
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final a()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/contextmenu/t;->c:F

    .line 3
    return v0
.end method

.method public final b()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/contextmenu/t;->b:F

    .line 3
    return v0
.end method

.method public final c()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/contextmenu/t;->f:F

    .line 3
    return v0
.end method

.method public final d()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/contextmenu/t;->l:F

    .line 3
    return v0
.end method

.method public final e()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/contextmenu/t;->m:F

    .line 3
    return v0
.end method

.method public final f()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Landroidx/compose/foundation/contextmenu/t;->n:J

    .line 3
    return-wide v0
.end method

.method public final g()Landroidx/compose/ui/text/font/v0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/contextmenu/t;->o:Landroidx/compose/ui/text/font/v0;

    .line 3
    return-object v0
.end method

.method public final h()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/contextmenu/t;->i:F

    .line 3
    return v0
.end method

.method public final i()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/contextmenu/t;->k:F

    .line 3
    return v0
.end method

.method public final j()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/contextmenu/t;->h:I

    .line 3
    return v0
.end method

.method public final k()Landroidx/compose/ui/e$c;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/contextmenu/t;->g:Landroidx/compose/ui/e$c;

    .line 3
    return-object v0
.end method

.method public final l()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Landroidx/compose/foundation/contextmenu/t;->q:J

    .line 3
    return-wide v0
.end method

.method public final m()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Landroidx/compose/foundation/contextmenu/t;->p:J

    .line 3
    return-wide v0
.end method

.method public final n()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/contextmenu/t;->d:F

    .line 3
    return v0
.end method

.method public final o()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/contextmenu/t;->e:F

    .line 3
    return v0
.end method

.method public final p()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/contextmenu/t;->j:F

    .line 3
    return v0
.end method

.method public final q(J)Landroidx/compose/ui/text/v4;
    .locals 32
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget v20, Landroidx/compose/foundation/contextmenu/t;->h:I

    .line 3
    sget-wide v3, Landroidx/compose/foundation/contextmenu/t;->n:J

    .line 5
    sget-object v5, Landroidx/compose/foundation/contextmenu/t;->o:Landroidx/compose/ui/text/font/v0;

    .line 7
    sget-wide v22, Landroidx/compose/foundation/contextmenu/t;->p:J

    .line 9
    sget-wide v10, Landroidx/compose/foundation/contextmenu/t;->q:J

    .line 11
    new-instance v0, Landroidx/compose/ui/text/v4;

    .line 13
    const v30, 0xfd7f78

    .line 16
    const/16 v31, 0x0

    .line 18
    const/4 v6, 0x0

    .line 19
    const/4 v7, 0x0

    .line 20
    const/4 v8, 0x0

    .line 21
    const/4 v9, 0x0

    .line 22
    const/4 v12, 0x0

    .line 23
    const/4 v13, 0x0

    .line 24
    const/4 v14, 0x0

    .line 25
    const-wide/16 v15, 0x0

    .line 27
    const/16 v17, 0x0

    .line 29
    const/16 v18, 0x0

    .line 31
    const/16 v19, 0x0

    .line 33
    const/16 v21, 0x0

    .line 35
    const/16 v24, 0x0

    .line 37
    const/16 v25, 0x0

    .line 39
    const/16 v26, 0x0

    .line 41
    const/16 v27, 0x0

    .line 43
    const/16 v28, 0x0

    .line 45
    const/16 v29, 0x0

    .line 47
    move-wide/from16 v1, p1

    .line 49
    invoke-direct/range {v0 .. v31}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 52
    return-object v0
.end method
