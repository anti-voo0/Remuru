.class final Landroidx/compose/foundation/internal/i;
.super Ljava/lang/Object;
.source "ClipboardUtils.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008@\u0008\u0002\u0018\u00002\u00020\u0001B\u00a7\u0001\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u000c\u0012\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u0004\u0012\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\u0008\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\u0008\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\u0008\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\u0008\u001f\u0010 R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008!\u0010\"\u001a\u0004\u0008#\u0010$\"\u0004\u0008%\u0010&R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\'\u0010\"\u001a\u0004\u0008(\u0010$\"\u0004\u0008)\u0010&R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008#\u0010*\u001a\u0004\u0008+\u0010,\"\u0004\u0008-\u0010.R$\u0010\t\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008/\u00100\u001a\u0004\u00081\u00102\"\u0004\u00083\u00104R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00085\u00106\u001a\u0004\u00087\u00108\"\u0004\u00089\u0010:R$\u0010\r\u001a\u0004\u0018\u00010\u000c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008(\u0010;\u001a\u0004\u0008/\u0010<\"\u0004\u0008=\u0010>R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00081\u0010?\u001a\u0004\u00085\u0010@\"\u0004\u0008A\u0010BR\"\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00087\u0010\"\u001a\u0004\u0008C\u0010$\"\u0004\u0008D\u0010&R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008+\u0010E\u001a\u0004\u0008\'\u0010F\"\u0004\u0008G\u0010HR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008C\u0010I\u001a\u0004\u0008J\u0010K\"\u0004\u0008L\u0010MR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008N\u0010O\u001a\u0004\u0008N\u0010P\"\u0004\u0008Q\u0010RR\"\u0010\u0017\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008S\u0010\"\u001a\u0004\u0008!\u0010$\"\u0004\u0008T\u0010&R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008U\u0010V\u001a\u0004\u0008U\u0010W\"\u0004\u0008X\u0010YR$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008J\u0010Z\u001a\u0004\u0008S\u0010[\"\u0004\u0008\\\u0010]\u00a8\u0006^"
    }
    d2 = {
        "Landroidx/compose/foundation/internal/i;",
        "",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "Landroidx/compose/ui/unit/a0;",
        "fontSize",
        "Landroidx/compose/ui/text/font/v0;",
        "fontWeight",
        "Landroidx/compose/ui/text/font/q0;",
        "fontStyle",
        "Landroidx/compose/ui/text/font/r0;",
        "fontSynthesis",
        "Landroidx/compose/ui/text/font/y;",
        "fontFamily",
        "",
        "fontFeatureSettings",
        "letterSpacing",
        "Landroidx/compose/ui/text/style/a;",
        "baselineShift",
        "Landroidx/compose/ui/text/style/u;",
        "textGeometricTransform",
        "La1/e;",
        "localeList",
        "background",
        "Landroidx/compose/ui/text/style/n;",
        "textDecoration",
        "Landroidx/compose/ui/graphics/h5;",
        "shadow",
        "<init>",
        "(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/text/z3;",
        "C",
        "()Landroidx/compose/ui/text/z3;",
        "a",
        "J",
        "c",
        "()J",
        "q",
        "(J)V",
        "b",
        "f",
        "t",
        "Landroidx/compose/ui/text/font/v0;",
        "i",
        "()Landroidx/compose/ui/text/font/v0;",
        "w",
        "(Landroidx/compose/ui/text/font/v0;)V",
        "d",
        "Landroidx/compose/ui/text/font/q0;",
        "g",
        "()Landroidx/compose/ui/text/font/q0;",
        "u",
        "(Landroidx/compose/ui/text/font/q0;)V",
        "e",
        "Landroidx/compose/ui/text/font/r0;",
        "h",
        "()Landroidx/compose/ui/text/font/r0;",
        "v",
        "(Landroidx/compose/ui/text/font/r0;)V",
        "Landroidx/compose/ui/text/font/y;",
        "()Landroidx/compose/ui/text/font/y;",
        "r",
        "(Landroidx/compose/ui/text/font/y;)V",
        "Ljava/lang/String;",
        "()Ljava/lang/String;",
        "s",
        "(Ljava/lang/String;)V",
        "j",
        "x",
        "Landroidx/compose/ui/text/style/a;",
        "()Landroidx/compose/ui/text/style/a;",
        "p",
        "(Landroidx/compose/ui/text/style/a;)V",
        "Landroidx/compose/ui/text/style/u;",
        "n",
        "()Landroidx/compose/ui/text/style/u;",
        "B",
        "(Landroidx/compose/ui/text/style/u;)V",
        "k",
        "La1/e;",
        "()La1/e;",
        "y",
        "(La1/e;)V",
        "l",
        "o",
        "m",
        "Landroidx/compose/ui/text/style/n;",
        "()Landroidx/compose/ui/text/style/n;",
        "A",
        "(Landroidx/compose/ui/text/style/n;)V",
        "Landroidx/compose/ui/graphics/h5;",
        "()Landroidx/compose/ui/graphics/h5;",
        "z",
        "(Landroidx/compose/ui/graphics/h5;)V",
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


# instance fields
.field private a:J

.field private b:J

.field private c:Landroidx/compose/ui/text/font/v0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:Landroidx/compose/ui/text/font/q0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private e:Landroidx/compose/ui/text/font/r0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:Landroidx/compose/ui/text/font/y;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private g:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private h:J

.field private i:Landroidx/compose/ui/text/style/a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private j:Landroidx/compose/ui/text/style/u;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private k:La1/e;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private l:J

.field private m:Landroidx/compose/ui/text/style/n;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private n:Landroidx/compose/ui/graphics/h5;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method private constructor <init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Landroidx/compose/foundation/internal/i;->a:J

    .line 4
    iput-wide p3, p0, Landroidx/compose/foundation/internal/i;->b:J

    .line 5
    iput-object p5, p0, Landroidx/compose/foundation/internal/i;->c:Landroidx/compose/ui/text/font/v0;

    .line 6
    iput-object p6, p0, Landroidx/compose/foundation/internal/i;->d:Landroidx/compose/ui/text/font/q0;

    .line 7
    iput-object p7, p0, Landroidx/compose/foundation/internal/i;->e:Landroidx/compose/ui/text/font/r0;

    .line 8
    iput-object p8, p0, Landroidx/compose/foundation/internal/i;->f:Landroidx/compose/ui/text/font/y;

    .line 9
    iput-object p9, p0, Landroidx/compose/foundation/internal/i;->g:Ljava/lang/String;

    .line 10
    iput-wide p10, p0, Landroidx/compose/foundation/internal/i;->h:J

    .line 11
    iput-object p12, p0, Landroidx/compose/foundation/internal/i;->i:Landroidx/compose/ui/text/style/a;

    .line 12
    iput-object p13, p0, Landroidx/compose/foundation/internal/i;->j:Landroidx/compose/ui/text/style/u;

    .line 13
    iput-object p14, p0, Landroidx/compose/foundation/internal/i;->k:La1/e;

    move-wide p1, p15

    .line 14
    iput-wide p1, p0, Landroidx/compose/foundation/internal/i;->l:J

    move-object/from16 p1, p17

    .line 15
    iput-object p1, p0, Landroidx/compose/foundation/internal/i;->m:Landroidx/compose/ui/text/style/n;

    move-object/from16 p1, p18

    .line 16
    iput-object p1, p0, Landroidx/compose/foundation/internal/i;->n:Landroidx/compose/ui/graphics/h5;

    return-void
.end method

.method public constructor <init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 18

    .prologue
    move/from16 v0, p19

    and-int/lit8 v1, v0, 0x1

    if-eqz v1, :cond_0

    .line 17
    sget-object v1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v1

    goto :goto_0

    :cond_0
    move-wide/from16 v1, p1

    :goto_0
    and-int/lit8 v3, v0, 0x2

    if-eqz v3, :cond_1

    .line 19
    sget-object v3, Landroidx/compose/ui/unit/a0;->b:Landroidx/compose/ui/unit/a0$a;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {}, Landroidx/compose/ui/unit/a0;->b()J

    move-result-wide v3

    goto :goto_1

    :cond_1
    move-wide/from16 v3, p3

    :goto_1
    and-int/lit8 v5, v0, 0x4

    if-eqz v5, :cond_2

    const/4 v5, 0x0

    goto :goto_2

    :cond_2
    move-object/from16 v5, p5

    :goto_2
    and-int/lit8 v7, v0, 0x8

    if-eqz v7, :cond_3

    const/4 v7, 0x0

    goto :goto_3

    :cond_3
    move-object/from16 v7, p6

    :goto_3
    and-int/lit8 v8, v0, 0x10

    if-eqz v8, :cond_4

    const/4 v8, 0x0

    goto :goto_4

    :cond_4
    move-object/from16 v8, p7

    :goto_4
    and-int/lit8 v9, v0, 0x20

    if-eqz v9, :cond_5

    const/4 v9, 0x0

    goto :goto_5

    :cond_5
    move-object/from16 v9, p8

    :goto_5
    and-int/lit8 v10, v0, 0x40

    if-eqz v10, :cond_6

    const/4 v10, 0x0

    goto :goto_6

    :cond_6
    move-object/from16 v10, p9

    :goto_6
    and-int/lit16 v11, v0, 0x80

    if-eqz v11, :cond_7

    .line 21
    sget-object v11, Landroidx/compose/ui/unit/a0;->b:Landroidx/compose/ui/unit/a0$a;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    invoke-static {}, Landroidx/compose/ui/unit/a0;->b()J

    move-result-wide v11

    goto :goto_7

    :cond_7
    move-wide/from16 v11, p10

    :goto_7
    and-int/lit16 v13, v0, 0x100

    if-eqz v13, :cond_8

    const/4 v13, 0x0

    goto :goto_8

    :cond_8
    move-object/from16 v13, p12

    :goto_8
    and-int/lit16 v14, v0, 0x200

    if-eqz v14, :cond_9

    const/4 v14, 0x0

    goto :goto_9

    :cond_9
    move-object/from16 v14, p13

    :goto_9
    and-int/lit16 v15, v0, 0x400

    if-eqz v15, :cond_a

    const/4 v15, 0x0

    goto :goto_a

    :cond_a
    move-object/from16 v15, p14

    :goto_a
    and-int/lit16 v6, v0, 0x800

    if-eqz v6, :cond_b

    .line 23
    sget-object v6, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v16

    goto :goto_b

    :cond_b
    move-wide/from16 v16, p15

    :goto_b
    and-int/lit16 v6, v0, 0x1000

    if-eqz v6, :cond_c

    const/4 v6, 0x0

    goto :goto_c

    :cond_c
    move-object/from16 v6, p17

    :goto_c
    and-int/lit16 v0, v0, 0x2000

    if-eqz v0, :cond_d

    const/16 p19, 0x0

    :goto_d
    move-object/from16 p1, p0

    move-wide/from16 p2, v1

    move-wide/from16 p4, v3

    move-object/from16 p6, v5

    move-object/from16 p18, v6

    move-object/from16 p7, v7

    move-object/from16 p8, v8

    move-object/from16 p9, v9

    move-object/from16 p10, v10

    move-wide/from16 p11, v11

    move-object/from16 p13, v13

    move-object/from16 p14, v14

    move-object/from16 p15, v15

    move-wide/from16 p16, v16

    goto :goto_e

    :cond_d
    move-object/from16 p19, p18

    goto :goto_d

    .line 25
    :goto_e
    invoke-direct/range {p1 .. p19}, Landroidx/compose/foundation/internal/i;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;)V

    return-void
.end method

.method public synthetic constructor <init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p18}, Landroidx/compose/foundation/internal/i;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;)V

    return-void
.end method


# virtual methods
.method public final A(Landroidx/compose/ui/text/style/n;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/style/n;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/internal/i;->m:Landroidx/compose/ui/text/style/n;

    .line 3
    return-void
.end method

.method public final B(Landroidx/compose/ui/text/style/u;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/style/u;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/internal/i;->j:Landroidx/compose/ui/text/style/u;

    .line 3
    return-void
.end method

.method public final C()Landroidx/compose/ui/text/z3;
    .locals 26
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/compose/ui/text/z3;

    .line 5
    iget-wide v2, v0, Landroidx/compose/foundation/internal/i;->a:J

    .line 7
    iget-wide v4, v0, Landroidx/compose/foundation/internal/i;->b:J

    .line 9
    iget-object v6, v0, Landroidx/compose/foundation/internal/i;->c:Landroidx/compose/ui/text/font/v0;

    .line 11
    iget-object v7, v0, Landroidx/compose/foundation/internal/i;->d:Landroidx/compose/ui/text/font/q0;

    .line 13
    iget-object v8, v0, Landroidx/compose/foundation/internal/i;->e:Landroidx/compose/ui/text/font/r0;

    .line 15
    iget-object v9, v0, Landroidx/compose/foundation/internal/i;->f:Landroidx/compose/ui/text/font/y;

    .line 17
    iget-object v10, v0, Landroidx/compose/foundation/internal/i;->g:Ljava/lang/String;

    .line 19
    iget-wide v11, v0, Landroidx/compose/foundation/internal/i;->h:J

    .line 21
    iget-object v13, v0, Landroidx/compose/foundation/internal/i;->i:Landroidx/compose/ui/text/style/a;

    .line 23
    iget-object v14, v0, Landroidx/compose/foundation/internal/i;->j:Landroidx/compose/ui/text/style/u;

    .line 25
    iget-object v15, v0, Landroidx/compose/foundation/internal/i;->k:La1/e;

    .line 27
    move-object/from16 v16, v1

    .line 29
    move-wide/from16 v17, v2

    .line 31
    iget-wide v1, v0, Landroidx/compose/foundation/internal/i;->l:J

    .line 33
    iget-object v3, v0, Landroidx/compose/foundation/internal/i;->m:Landroidx/compose/ui/text/style/n;

    .line 35
    move-wide/from16 v19, v1

    .line 37
    iget-object v1, v0, Landroidx/compose/foundation/internal/i;->n:Landroidx/compose/ui/graphics/h5;

    .line 39
    const v22, 0xc000

    .line 42
    const/16 v23, 0x0

    .line 44
    move-wide/from16 v24, v17

    .line 46
    move-object/from16 v18, v3

    .line 48
    move-wide/from16 v2, v24

    .line 50
    move-wide/from16 v24, v19

    .line 52
    move-object/from16 v19, v1

    .line 54
    move-object/from16 v1, v16

    .line 56
    move-wide/from16 v16, v24

    .line 58
    const/16 v20, 0x0

    .line 60
    const/16 v21, 0x0

    .line 62
    invoke-direct/range {v1 .. v23}, Landroidx/compose/ui/text/z3;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/z0;Landroidx/compose/ui/graphics/drawscope/i;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 65
    return-object v1
.end method

.method public final a()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/internal/i;->l:J

    .line 3
    return-wide v0
.end method

.method public final b()Landroidx/compose/ui/text/style/a;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/internal/i;->i:Landroidx/compose/ui/text/style/a;

    .line 3
    return-object v0
.end method

.method public final c()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/internal/i;->a:J

    .line 3
    return-wide v0
.end method

.method public final d()Landroidx/compose/ui/text/font/y;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/internal/i;->f:Landroidx/compose/ui/text/font/y;

    .line 3
    return-object v0
.end method

.method public final e()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/internal/i;->g:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final f()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/internal/i;->b:J

    .line 3
    return-wide v0
.end method

.method public final g()Landroidx/compose/ui/text/font/q0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/internal/i;->d:Landroidx/compose/ui/text/font/q0;

    .line 3
    return-object v0
.end method

.method public final h()Landroidx/compose/ui/text/font/r0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/internal/i;->e:Landroidx/compose/ui/text/font/r0;

    .line 3
    return-object v0
.end method

.method public final i()Landroidx/compose/ui/text/font/v0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/internal/i;->c:Landroidx/compose/ui/text/font/v0;

    .line 3
    return-object v0
.end method

.method public final j()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/internal/i;->h:J

    .line 3
    return-wide v0
.end method

.method public final k()La1/e;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/internal/i;->k:La1/e;

    .line 3
    return-object v0
.end method

.method public final l()Landroidx/compose/ui/graphics/h5;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/internal/i;->n:Landroidx/compose/ui/graphics/h5;

    .line 3
    return-object v0
.end method

.method public final m()Landroidx/compose/ui/text/style/n;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/internal/i;->m:Landroidx/compose/ui/text/style/n;

    .line 3
    return-object v0
.end method

.method public final n()Landroidx/compose/ui/text/style/u;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/internal/i;->j:Landroidx/compose/ui/text/style/u;

    .line 3
    return-object v0
.end method

.method public final o(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/internal/i;->l:J

    .line 3
    return-void
.end method

.method public final p(Landroidx/compose/ui/text/style/a;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/style/a;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/internal/i;->i:Landroidx/compose/ui/text/style/a;

    .line 3
    return-void
.end method

.method public final q(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/internal/i;->a:J

    .line 3
    return-void
.end method

.method public final r(Landroidx/compose/ui/text/font/y;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/font/y;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/internal/i;->f:Landroidx/compose/ui/text/font/y;

    .line 3
    return-void
.end method

.method public final s(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/internal/i;->g:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public final t(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/internal/i;->b:J

    .line 3
    return-void
.end method

.method public final u(Landroidx/compose/ui/text/font/q0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/font/q0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/internal/i;->d:Landroidx/compose/ui/text/font/q0;

    .line 3
    return-void
.end method

.method public final v(Landroidx/compose/ui/text/font/r0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/font/r0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/internal/i;->e:Landroidx/compose/ui/text/font/r0;

    .line 3
    return-void
.end method

.method public final w(Landroidx/compose/ui/text/font/v0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/font/v0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/internal/i;->c:Landroidx/compose/ui/text/font/v0;

    .line 3
    return-void
.end method

.method public final x(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/internal/i;->h:J

    .line 3
    return-void
.end method

.method public final y(La1/e;)V
    .locals 0
    .param p1    # La1/e;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/internal/i;->k:La1/e;

    .line 3
    return-void
.end method

.method public final z(Landroidx/compose/ui/graphics/h5;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/h5;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/internal/i;->n:Landroidx/compose/ui/graphics/h5;

    .line 3
    return-void
.end method
