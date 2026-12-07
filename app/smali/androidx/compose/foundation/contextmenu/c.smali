.class public final Landroidx/compose/foundation/contextmenu/c;
.super Ljava/lang/Object;
.source "ContextMenuUi.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Landroidx/compose/foundation/contextmenu/c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static b:Lkotlin/jvm/functions/Function8;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function8<",
            "Landroidx/compose/ui/g0;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Landroidx/compose/foundation/contextmenu/j;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/ui/graphics/h2;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static c:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/foundation/contextmenu/j;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/contextmenu/c;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/contextmenu/c;->a:Landroidx/compose/foundation/contextmenu/c;

    .line 8
    new-instance v0, Landroidx/compose/foundation/contextmenu/a;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance v1, Landroidx/compose/runtime/internal/z;

    .line 15
    const v2, -0x5da563b0

    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-direct {v1, v2, v3, v0}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 22
    sput-object v1, Landroidx/compose/foundation/contextmenu/c;->b:Lkotlin/jvm/functions/Function8;

    .line 24
    new-instance v0, Landroidx/compose/foundation/contextmenu/b;

    .line 26
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 29
    new-instance v1, Landroidx/compose/runtime/internal/z;

    .line 31
    const v2, -0x56bfabc5

    .line 34
    invoke-direct {v1, v2, v3, v0}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 37
    sput-object v1, Landroidx/compose/foundation/contextmenu/c;->c:Lkotlin/jvm/functions/Function3;

    .line 39
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic a(Landroidx/compose/foundation/contextmenu/j;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/contextmenu/c;->e(Landroidx/compose/foundation/contextmenu/j;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/ui/g0;Ljava/lang/String;ZLandroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/foundation/contextmenu/c;->f(Landroidx/compose/ui/g0;Ljava/lang/String;ZLandroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final e(Landroidx/compose/foundation/contextmenu/j;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 9
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2d6a
        key = -0x56bfabc5
        startOffset = 0x2c26
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p2, 0x6

    .line 3
    if-nez v0, :cond_1

    .line 5
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 v0, 0x4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x2

    .line 14
    :goto_0
    or-int/2addr p2, v0

    .line 15
    :cond_1
    and-int/lit8 v0, p2, 0x13

    .line 17
    const/16 v1, 0x12

    .line 19
    const/4 v2, 0x0

    .line 20
    const/4 v3, 0x1

    .line 21
    if-eq v0, v1, :cond_2

    .line 23
    move v0, v3

    .line 24
    goto :goto_1

    .line 25
    :cond_2
    move v0, v2

    .line 26
    :goto_1
    and-int/lit8 v1, p2, 0x1

    .line 28
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_4

    .line 34
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_3

    .line 40
    const/4 v0, -0x1

    .line 41
    const-string v1, "androidx.compose.foundation.contextmenu.ComposableSingletons$ContextMenuUiKt.lambda$-1455401925.<anonymous> (ContextMenuUi.kt:305)"

    .line 43
    const v4, -0x56bfabc5

    .line 46
    invoke-static {v4, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 49
    :cond_3
    sget-object p2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 51
    sget-object v0, Landroidx/compose/foundation/contextmenu/t;->a:Landroidx/compose/foundation/contextmenu/t;

    .line 53
    invoke-virtual {v0}, Landroidx/compose/foundation/contextmenu/t;->e()F

    .line 56
    move-result v1

    .line 57
    const/4 v4, 0x0

    .line 58
    const/4 v5, 0x0

    .line 59
    invoke-static {p2, v4, v1, v3, v5}, Landroidx/compose/foundation/layout/d8;->u(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 62
    move-result-object p2

    .line 63
    invoke-static {p2, v4, v3, v5}, Landroidx/compose/foundation/layout/u9;->h(Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 66
    move-result-object p2

    .line 67
    invoke-virtual {v0}, Landroidx/compose/foundation/contextmenu/t;->d()F

    .line 70
    move-result v0

    .line 71
    invoke-static {p2, v0}, Landroidx/compose/foundation/layout/u9;->i(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 74
    move-result-object v3

    .line 75
    invoke-virtual {p0}, Landroidx/compose/foundation/contextmenu/j;->d()J

    .line 78
    move-result-wide v4

    .line 79
    const/4 v7, 0x2

    .line 80
    const/4 v8, 0x0

    .line 81
    const/4 v6, 0x0

    .line 82
    invoke-static/range {v3 .. v8}, Landroidx/compose/foundation/y;->d(Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 85
    move-result-object p0

    .line 86
    invoke-static {p0, p1, v2}, Landroidx/compose/foundation/layout/c0;->b(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V

    .line 89
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 92
    move-result p0

    .line 93
    if-eqz p0, :cond_5

    .line 95
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 98
    goto :goto_2

    .line 99
    :cond_4
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 102
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 104
    return-object p0
.end method

.method private static final f(Landroidx/compose/ui/g0;Ljava/lang/String;ZLandroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 9
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x13df
        key = -0x5da563b0
        startOffset = 0x133e
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p7

    .line 3
    and-int/lit8 v1, v0, 0x6

    .line 5
    if-nez v1, :cond_1

    .line 7
    invoke-interface {p6, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v1, 0x4

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v1, 0x2

    .line 16
    :goto_0
    or-int/2addr v1, v0

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    move v1, v0

    .line 19
    :goto_1
    and-int/lit8 v2, v0, 0x30

    .line 21
    if-nez v2, :cond_3

    .line 23
    invoke-interface {p6, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_2

    .line 29
    const/16 v2, 0x20

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    const/16 v2, 0x10

    .line 34
    :goto_2
    or-int/2addr v1, v2

    .line 35
    :cond_3
    and-int/lit16 v2, v0, 0x180

    .line 37
    if-nez v2, :cond_5

    .line 39
    invoke-interface {p6, p2}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_4

    .line 45
    const/16 v2, 0x100

    .line 47
    goto :goto_3

    .line 48
    :cond_4
    const/16 v2, 0x80

    .line 50
    :goto_3
    or-int/2addr v1, v2

    .line 51
    :cond_5
    and-int/lit16 v2, v0, 0xc00

    .line 53
    if-nez v2, :cond_7

    .line 55
    invoke-interface {p6, p3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_6

    .line 61
    const/16 v2, 0x800

    .line 63
    goto :goto_4

    .line 64
    :cond_6
    const/16 v2, 0x400

    .line 66
    :goto_4
    or-int/2addr v1, v2

    .line 67
    :cond_7
    and-int/lit16 v2, v0, 0x6000

    .line 69
    if-nez v2, :cond_9

    .line 71
    invoke-interface {p6, p4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 74
    move-result v2

    .line 75
    if-eqz v2, :cond_8

    .line 77
    const/16 v2, 0x4000

    .line 79
    goto :goto_5

    .line 80
    :cond_8
    const/16 v2, 0x2000

    .line 82
    :goto_5
    or-int/2addr v1, v2

    .line 83
    :cond_9
    const/high16 v2, 0x30000

    .line 85
    and-int/2addr v0, v2

    .line 86
    if-nez v0, :cond_b

    .line 88
    invoke-interface {p6, p5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 91
    move-result v0

    .line 92
    if-eqz v0, :cond_a

    .line 94
    const/high16 v0, 0x20000

    .line 96
    goto :goto_6

    .line 97
    :cond_a
    const/high16 v0, 0x10000

    .line 99
    :goto_6
    or-int/2addr v1, v0

    .line 100
    :cond_b
    const v0, 0x92493

    .line 103
    and-int/2addr v0, v1

    .line 104
    const v2, 0x92492

    .line 107
    if-eq v0, v2, :cond_c

    .line 109
    const/4 v0, 0x1

    .line 110
    goto :goto_7

    .line 111
    :cond_c
    const/4 v0, 0x0

    .line 112
    :goto_7
    and-int/lit8 v2, v1, 0x1

    .line 114
    invoke-interface {p6, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 117
    move-result v0

    .line 118
    if-eqz v0, :cond_e

    .line 120
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_d

    .line 126
    const/4 v0, -0x1

    .line 127
    const-string v2, "androidx.compose.foundation.contextmenu.ComposableSingletons$ContextMenuUiKt.lambda$-1571120048.<anonymous> (ContextMenuUi.kt:136)"

    .line 129
    const v3, -0x5da563b0

    .line 132
    invoke-static {v3, v1, v0, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 135
    :cond_d
    shr-int/lit8 v0, v1, 0x3

    .line 137
    and-int/lit16 v0, v0, 0x3fe

    .line 139
    shl-int/lit8 v2, v1, 0x9

    .line 141
    and-int/lit16 v2, v2, 0x1c00

    .line 143
    or-int/2addr v0, v2

    .line 144
    const v2, 0xe000

    .line 147
    and-int/2addr v2, v1

    .line 148
    or-int/2addr v0, v2

    .line 149
    const/high16 v2, 0x70000

    .line 151
    and-int/2addr v1, v2

    .line 152
    or-int v7, v0, v1

    .line 154
    const/4 v8, 0x0

    .line 155
    move-object v3, p0

    .line 156
    move-object v0, p1

    .line 157
    move v1, p2

    .line 158
    move-object v2, p3

    .line 159
    move-object v4, p4

    .line 160
    move-object v5, p5

    .line 161
    move-object v6, p6

    .line 162
    invoke-static/range {v0 .. v8}, Landroidx/compose/foundation/contextmenu/f0;->n(Ljava/lang/String;ZLandroidx/compose/foundation/contextmenu/j;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V

    .line 165
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 168
    move-result p0

    .line 169
    if-eqz p0, :cond_f

    .line 171
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 174
    goto :goto_8

    .line 175
    :cond_e
    invoke-interface {p6}, Landroidx/compose/runtime/h0;->E()V

    .line 178
    :cond_f
    :goto_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 180
    return-object p0
.end method


# virtual methods
.method public final c()Lkotlin/jvm/functions/Function3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/foundation/contextmenu/j;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/contextmenu/c;->c:Lkotlin/jvm/functions/Function3;

    .line 3
    return-object v0
.end method

.method public final d()Lkotlin/jvm/functions/Function8;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function8<",
            "Landroidx/compose/ui/g0;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Landroidx/compose/foundation/contextmenu/j;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/ui/graphics/h2;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/contextmenu/c;->b:Lkotlin/jvm/functions/Function8;

    .line 3
    return-object v0
.end method
