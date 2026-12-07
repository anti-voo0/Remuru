.class public final Landroidx/compose/foundation/text/input/internal/a7;
.super Landroidx/compose/ui/node/m;
.source "TextFieldTextLayoutModifier.kt"

# interfaces
.implements Landroidx/compose/ui/node/g0;
.implements Landroidx/compose/ui/node/v;
.implements Landroidx/compose/ui/node/h;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextFieldTextLayoutModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldTextLayoutModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldTextLayoutModifierNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,217:1\n54#2:218\n54#2:220\n59#2:222\n59#2:224\n54#2:229\n59#2:231\n85#3:219\n85#3:221\n90#3:223\n90#3:225\n85#3:230\n90#3:232\n118#4:226\n27#5:227\n27#5:228\n*S KotlinDebug\n*F\n+ 1 TextFieldTextLayoutModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldTextLayoutModifierNode\n*L\n185#1:218\n186#1:220\n187#1:222\n188#1:224\n209#1:229\n210#1:231\n185#1:219\n186#1:221\n187#1:223\n188#1:225\n209#1:230\n210#1:232\n200#1:226\n204#1:227\n205#1:228\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004Bg\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u00126\u0010\u0016\u001a2\u0012\u0004\u0012\u00020\u000e\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f\u00a2\u0006\u000c\u0008\u0011\u0012\u0008\u0008\u0012\u0012\u0004\u0008\u0008(\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r\u00a2\u0006\u0002\u0008\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJm\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000b26\u0010\u0016\u001a2\u0012\u0004\u0012\u00020\u000e\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f\u00a2\u0006\u000c\u0008\u0011\u0012\u0008\u0008\u0012\u0012\u0004\u0008\u0008(\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r\u00a2\u0006\u0002\u0008\u00152\u0006\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\u0004\u0008\u001b\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ#\u0010&\u001a\u00020%*\u00020 2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0016\u00a2\u0006\u0004\u0008&\u0010\'R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008(\u0010)R\u0016\u0010\u000c\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R*\u00107\u001a\u0010\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000202\u0018\u0001008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u000c\n\u0004\u00083\u00104\u0012\u0004\u00085\u00106\u00a8\u00068"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/a7;",
        "Landroidx/compose/ui/node/m;",
        "Landroidx/compose/ui/node/g0;",
        "Landroidx/compose/ui/node/v;",
        "Landroidx/compose/ui/node/h;",
        "Landroidx/compose/foundation/text/input/internal/d7;",
        "textLayoutState",
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "textFieldState",
        "Landroidx/compose/ui/text/v4;",
        "textStyle",
        "",
        "singleLine",
        "Lkotlin/Function2;",
        "Landroidx/compose/ui/unit/e;",
        "Lkotlin/Function0;",
        "Landroidx/compose/ui/text/m4;",
        "Lkotlin/ParameterName;",
        "name",
        "getResult",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "onTextLayout",
        "Landroidx/compose/foundation/text/m5;",
        "keyboardOptions",
        "<init>",
        "(Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/v4;ZLkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/m5;)V",
        "uc",
        "Landroidx/compose/ui/layout/j0;",
        "coordinates",
        "t0",
        "(Landroidx/compose/ui/layout/j0;)V",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "s",
        "Landroidx/compose/foundation/text/input/internal/d7;",
        "t",
        "Z",
        "Landroidx/compose/foundation/relocation/h;",
        "u",
        "Landroidx/compose/foundation/relocation/h;",
        "bringIntoViewRequesterNode",
        "",
        "Landroidx/compose/ui/layout/a;",
        "",
        "v",
        "Ljava/util/Map;",
        "sc",
        "()V",
        "baselineCache",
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
        "SMAP\nTextFieldTextLayoutModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldTextLayoutModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldTextLayoutModifierNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,217:1\n54#2:218\n54#2:220\n59#2:222\n59#2:224\n54#2:229\n59#2:231\n85#3:219\n85#3:221\n90#3:223\n90#3:225\n85#3:230\n90#3:232\n118#4:226\n27#5:227\n27#5:228\n*S KotlinDebug\n*F\n+ 1 TextFieldTextLayoutModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldTextLayoutModifierNode\n*L\n185#1:218\n186#1:220\n187#1:222\n188#1:224\n209#1:229\n210#1:231\n185#1:219\n186#1:221\n187#1:223\n188#1:225\n209#1:230\n210#1:232\n200#1:226\n204#1:227\n205#1:228\n*E\n"
    }
.end annotation


# static fields
.field public static final w:I = 0x8


# instance fields
.field private s:Landroidx/compose/foundation/text/input/internal/d7;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private t:Z

.field private final u:Landroidx/compose/foundation/relocation/h;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private v:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/compose/ui/layout/a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/v4;ZLkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/m5;)V
    .locals 6
    .param p1    # Landroidx/compose/foundation/text/input/internal/d7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/text/input/internal/n7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/text/m5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/internal/d7;",
            "Landroidx/compose/foundation/text/input/internal/n7;",
            "Landroidx/compose/ui/text/v4;",
            "Z",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/unit/e;",
            "-",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/text/m4;",
            ">;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/foundation/text/m5;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/m;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/a7;->s:Landroidx/compose/foundation/text/input/internal/d7;

    .line 6
    iput-boolean p4, p0, Landroidx/compose/foundation/text/input/internal/a7;->t:Z

    .line 8
    new-instance p4, Landroidx/compose/foundation/relocation/h;

    .line 10
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/d7;->c()Landroidx/compose/foundation/relocation/a;

    .line 13
    move-result-object p1

    .line 14
    invoke-direct {p4, p1}, Landroidx/compose/foundation/relocation/h;-><init>(Landroidx/compose/foundation/relocation/a;)V

    .line 17
    invoke-virtual {p0, p4}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 20
    iput-object p4, p0, Landroidx/compose/foundation/text/input/internal/a7;->u:Landroidx/compose/foundation/relocation/h;

    .line 22
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/a7;->s:Landroidx/compose/foundation/text/input/internal/d7;

    .line 24
    invoke-virtual {p1, p5}, Landroidx/compose/foundation/text/input/internal/d7;->r(Lkotlin/jvm/functions/Function2;)V

    .line 27
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/a7;->s:Landroidx/compose/foundation/text/input/internal/d7;

    .line 29
    iget-boolean v3, p0, Landroidx/compose/foundation/text/input/internal/a7;->t:Z

    .line 31
    xor-int/lit8 v4, v3, 0x1

    .line 33
    move-object v1, p2

    .line 34
    move-object v2, p3

    .line 35
    move-object v5, p6

    .line 36
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/foundation/text/input/internal/d7;->t(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/v4;ZZLandroidx/compose/foundation/text/m5;)V

    .line 39
    return-void
.end method

.method public static synthetic rc(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/a7;->tc(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static synthetic sc()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private static final tc(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    const/4 v5, 0x4

    .line 2
    const/4 v6, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, 0x0

    .line 6
    move-object v1, p0

    .line 7
    move-object v0, p1

    .line 8
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p0
.end method


# virtual methods
.method public i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 9
    .param p1    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/a7;->s:Landroidx/compose/foundation/text/input/internal/d7;

    .line 3
    invoke-interface {p1}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 6
    move-result-object v2

    .line 7
    invoke-static {}, Landroidx/compose/ui/platform/o1;->o()Landroidx/compose/runtime/g6;

    .line 10
    move-result-object v1

    .line 11
    invoke-static {p0, v1}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 14
    move-result-object v1

    .line 15
    move-object v3, v1

    .line 16
    check-cast v3, Landroidx/compose/ui/text/font/y$b;

    .line 18
    move-object v1, p1

    .line 19
    move-wide v4, p3

    .line 20
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/foundation/text/input/internal/d7;->m(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/font/y$b;J)Landroidx/compose/ui/text/m4;

    .line 23
    move-result-object p1

    .line 24
    sget-object p3, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 26
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->C()J

    .line 29
    move-result-wide v2

    .line 30
    const/16 p4, 0x20

    .line 32
    shr-long/2addr v2, p4

    .line 33
    long-to-int v0, v2

    .line 34
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->C()J

    .line 37
    move-result-wide v2

    .line 38
    shr-long/2addr v2, p4

    .line 39
    long-to-int v2, v2

    .line 40
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->C()J

    .line 43
    move-result-wide v3

    .line 44
    const-wide v5, 0xffffffffL

    .line 49
    and-long/2addr v3, v5

    .line 50
    long-to-int v3, v3

    .line 51
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->C()J

    .line 54
    move-result-wide v7

    .line 55
    and-long/2addr v7, v5

    .line 56
    long-to-int v4, v7

    .line 57
    invoke-virtual {p3, v0, v2, v3, v4}, Landroidx/compose/ui/unit/c$a;->b(IIII)J

    .line 60
    move-result-wide v2

    .line 61
    invoke-interface {p2, v2, v3}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 64
    move-result-object p2

    .line 65
    iget-object p3, p0, Landroidx/compose/foundation/text/input/internal/a7;->s:Landroidx/compose/foundation/text/input/internal/d7;

    .line 67
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/a7;->t:Z

    .line 69
    const/4 v2, 0x0

    .line 70
    if-eqz v0, :cond_0

    .line 72
    invoke-virtual {p1, v2}, Landroidx/compose/ui/text/m4;->n(I)F

    .line 75
    move-result v0

    .line 76
    invoke-static {v0}, Landroidx/compose/foundation/text/q6;->a(F)I

    .line 79
    move-result v0

    .line 80
    invoke-interface {v1, v0}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 83
    move-result v0

    .line 84
    goto :goto_0

    .line 85
    :cond_0
    int-to-float v0, v2

    .line 86
    :goto_0
    invoke-virtual {p3, v0}, Landroidx/compose/foundation/text/input/internal/d7;->q(F)V

    .line 89
    iget-object p3, p0, Landroidx/compose/foundation/text/input/internal/a7;->v:Ljava/util/Map;

    .line 91
    if-nez p3, :cond_1

    .line 93
    new-instance p3, Ljava/util/LinkedHashMap;

    .line 95
    const/4 v0, 0x2

    .line 96
    invoke-direct {p3, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 99
    :cond_1
    invoke-static {}, Landroidx/compose/ui/layout/b;->a()Landroidx/compose/ui/layout/u;

    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->h()F

    .line 106
    move-result v2

    .line 107
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 110
    move-result v2

    .line 111
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 114
    move-result-object v2

    .line 115
    invoke-interface {p3, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    invoke-static {}, Landroidx/compose/ui/layout/b;->b()Landroidx/compose/ui/layout/u;

    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->k()F

    .line 125
    move-result v2

    .line 126
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 129
    move-result v2

    .line 130
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 133
    move-result-object v2

    .line 134
    invoke-interface {p3, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/a7;->v:Ljava/util/Map;

    .line 139
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->C()J

    .line 142
    move-result-wide v2

    .line 143
    shr-long p3, v2, p4

    .line 145
    long-to-int p3, p3

    .line 146
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->C()J

    .line 149
    move-result-wide v2

    .line 150
    and-long/2addr v2, v5

    .line 151
    long-to-int p1, v2

    .line 152
    iget-object p4, p0, Landroidx/compose/foundation/text/input/internal/a7;->v:Ljava/util/Map;

    .line 154
    invoke-static {p4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 157
    new-instance v0, Landroidx/compose/foundation/text/input/internal/z6;

    .line 159
    invoke-direct {v0, p2}, Landroidx/compose/foundation/text/input/internal/z6;-><init>(Landroidx/compose/ui/layout/t2;)V

    .line 162
    invoke-interface {v1, p3, p1, p4, v0}, Landroidx/compose/ui/layout/h1;->k9(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;

    .line 165
    move-result-object p1

    .line 166
    return-object p1
.end method

.method public t0(Landroidx/compose/ui/layout/j0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/a7;->s:Landroidx/compose/foundation/text/input/internal/d7;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/input/internal/d7;->s(Landroidx/compose/ui/layout/j0;)V

    .line 6
    return-void
.end method

.method public final uc(Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/v4;ZLkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/m5;)V
    .locals 7
    .param p1    # Landroidx/compose/foundation/text/input/internal/d7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/text/input/internal/n7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/text/m5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/internal/d7;",
            "Landroidx/compose/foundation/text/input/internal/n7;",
            "Landroidx/compose/ui/text/v4;",
            "Z",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/unit/e;",
            "-",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/text/m4;",
            ">;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/foundation/text/m5;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/a7;->s:Landroidx/compose/foundation/text/input/internal/d7;

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/a7;->s:Landroidx/compose/foundation/text/input/internal/d7;

    .line 5
    invoke-virtual {p1, p5}, Landroidx/compose/foundation/text/input/internal/d7;->r(Lkotlin/jvm/functions/Function2;)V

    .line 8
    iput-boolean p4, p0, Landroidx/compose/foundation/text/input/internal/a7;->t:Z

    .line 10
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/a7;->s:Landroidx/compose/foundation/text/input/internal/d7;

    .line 12
    xor-int/lit8 v5, p4, 0x1

    .line 14
    move-object v2, p2

    .line 15
    move-object v3, p3

    .line 16
    move v4, p4

    .line 17
    move-object v6, p6

    .line 18
    invoke-virtual/range {v1 .. v6}, Landroidx/compose/foundation/text/input/internal/d7;->t(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/v4;ZZLandroidx/compose/foundation/text/m5;)V

    .line 21
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    move-result p2

    .line 25
    if-nez p2, :cond_0

    .line 27
    iget-object p2, p0, Landroidx/compose/foundation/text/input/internal/a7;->u:Landroidx/compose/foundation/relocation/h;

    .line 29
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/d7;->c()Landroidx/compose/foundation/relocation/a;

    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/relocation/h;->hc(Landroidx/compose/foundation/relocation/a;)V

    .line 36
    :cond_0
    return-void
.end method
