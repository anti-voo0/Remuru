.class public final Landroidx/compose/material/ib;
.super Ljava/lang/Object;
.source "FloatingActionButton.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,398:1\n113#2:399\n113#2:400\n113#2:401\n113#2:402\n113#2:403\n113#2:404\n113#2:405\n113#2:406\n1047#3,6:407\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonDefaults\n*L\n213#1:399\n214#1:400\n219#1:401\n220#1:402\n235#1:403\n236#1:404\n237#1:405\n238#1:406\n240#1:407,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J#\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\tJ7\u0010\u000c\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\u0008\u0008\u0002\u0010\n\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Landroidx/compose/material/ib;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/unit/i;",
        "defaultElevation",
        "pressedElevation",
        "Landroidx/compose/material/jb;",
        "a",
        "(FFLandroidx/compose/runtime/h0;II)Landroidx/compose/material/jb;",
        "hoveredElevation",
        "focusedElevation",
        "b",
        "(FFFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material/jb;",
        "material"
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
        "SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,398:1\n113#2:399\n113#2:400\n113#2:401\n113#2:402\n113#2:403\n113#2:404\n113#2:405\n113#2:406\n1047#3,6:407\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonDefaults\n*L\n213#1:399\n214#1:400\n219#1:401\n220#1:402\n235#1:403\n236#1:404\n237#1:405\n238#1:406\n240#1:407,6\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material/ib;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/ib;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material/ib;->a:Landroidx/compose/material/ib;

    .line 8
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
.method public final a(FFLandroidx/compose/runtime/h0;II)Landroidx/compose/material/jb;
    .locals 10
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x25de
        key = -0x26fd465c
        startOffset = 0x24bb
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Use another overload of elevation"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p5, 0x1

    .line 3
    const/4 v1, 0x6

    .line 4
    if-eqz v0, :cond_0

    .line 6
    int-to-float p1, v1

    .line 7
    :cond_0
    move v3, p1

    .line 8
    and-int/lit8 p1, p5, 0x2

    .line 10
    if-eqz p1, :cond_1

    .line 12
    const/16 p1, 0xc

    .line 14
    int-to-float p2, p1

    .line 15
    :cond_1
    move v4, p2

    .line 16
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_2

    .line 22
    const/4 p1, -0x1

    .line 23
    const-string p2, "androidx.compose.material.FloatingActionButtonDefaults.elevation (FloatingActionButton.kt:215)"

    .line 25
    const p5, -0x26fd465c

    .line 28
    invoke-static {p5, p4, p1, p2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 31
    :cond_2
    const/16 p1, 0x8

    .line 33
    int-to-float v5, p1

    .line 34
    and-int/lit8 p1, p4, 0xe

    .line 36
    or-int/lit16 p1, p1, 0xd80

    .line 38
    and-int/lit8 p2, p4, 0x70

    .line 40
    or-int/2addr p1, p2

    .line 41
    const p2, 0xe000

    .line 44
    shl-int/2addr p4, v1

    .line 45
    and-int/2addr p2, p4

    .line 46
    or-int v8, p1, p2

    .line 48
    const/4 v9, 0x0

    .line 49
    move v6, v5

    .line 50
    move-object v2, p0

    .line 51
    move-object v7, p3

    .line 52
    invoke-virtual/range {v2 .. v9}, Landroidx/compose/material/ib;->b(FFFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material/jb;

    .line 55
    move-result-object p1

    .line 56
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 59
    move-result p2

    .line 60
    if-eqz p2, :cond_3

    .line 62
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 65
    :cond_3
    return-object p1
.end method

.method public final b(FFFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material/jb;
    .locals 8
    .param p5    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2a7d
        key = 0x16ac8064
        startOffset = 0x282d
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p7, 0x1

    .line 3
    const/4 v1, 0x6

    .line 4
    if-eqz v0, :cond_0

    .line 6
    int-to-float p1, v1

    .line 7
    :cond_0
    move v3, p1

    .line 8
    and-int/lit8 p1, p7, 0x2

    .line 10
    if-eqz p1, :cond_1

    .line 12
    const/16 p1, 0xc

    .line 14
    int-to-float p2, p1

    .line 15
    :cond_1
    move v4, p2

    .line 16
    and-int/lit8 p1, p7, 0x4

    .line 18
    const/16 p2, 0x8

    .line 20
    if-eqz p1, :cond_2

    .line 22
    int-to-float p3, p2

    .line 23
    :cond_2
    move v5, p3

    .line 24
    and-int/lit8 p1, p7, 0x8

    .line 26
    if-eqz p1, :cond_3

    .line 28
    int-to-float p4, p2

    .line 29
    :cond_3
    move v6, p4

    .line 30
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_4

    .line 36
    const-string p1, "androidx.compose.material.FloatingActionButtonDefaults.elevation (FloatingActionButton.kt:238)"

    .line 38
    const p2, 0x16ac8064

    .line 41
    const/4 p3, -0x1

    .line 42
    invoke-static {p2, p6, p3, p1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 45
    :cond_4
    and-int/lit8 p1, p6, 0xe

    .line 47
    xor-int/2addr p1, v1

    .line 48
    const/4 p2, 0x4

    .line 49
    const/4 p3, 0x1

    .line 50
    const/4 p4, 0x0

    .line 51
    if-le p1, p2, :cond_5

    .line 53
    invoke-interface {p5, v3}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 56
    move-result p1

    .line 57
    if-nez p1, :cond_6

    .line 59
    :cond_5
    and-int/lit8 p1, p6, 0x6

    .line 61
    if-ne p1, p2, :cond_7

    .line 63
    :cond_6
    move p1, p3

    .line 64
    goto :goto_0

    .line 65
    :cond_7
    move p1, p4

    .line 66
    :goto_0
    and-int/lit8 p2, p6, 0x70

    .line 68
    xor-int/lit8 p2, p2, 0x30

    .line 70
    const/16 p7, 0x20

    .line 72
    if-le p2, p7, :cond_8

    .line 74
    invoke-interface {p5, v4}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 77
    move-result p2

    .line 78
    if-nez p2, :cond_9

    .line 80
    :cond_8
    and-int/lit8 p2, p6, 0x30

    .line 82
    if-ne p2, p7, :cond_a

    .line 84
    :cond_9
    move p2, p3

    .line 85
    goto :goto_1

    .line 86
    :cond_a
    move p2, p4

    .line 87
    :goto_1
    or-int/2addr p1, p2

    .line 88
    and-int/lit16 p2, p6, 0x380

    .line 90
    xor-int/lit16 p2, p2, 0x180

    .line 92
    const/16 p7, 0x100

    .line 94
    if-le p2, p7, :cond_b

    .line 96
    invoke-interface {p5, v5}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 99
    move-result p2

    .line 100
    if-nez p2, :cond_c

    .line 102
    :cond_b
    and-int/lit16 p2, p6, 0x180

    .line 104
    if-ne p2, p7, :cond_d

    .line 106
    :cond_c
    move p2, p3

    .line 107
    goto :goto_2

    .line 108
    :cond_d
    move p2, p4

    .line 109
    :goto_2
    or-int/2addr p1, p2

    .line 110
    and-int/lit16 p2, p6, 0x1c00

    .line 112
    xor-int/lit16 p2, p2, 0xc00

    .line 114
    const/16 p7, 0x800

    .line 116
    if-le p2, p7, :cond_e

    .line 118
    invoke-interface {p5, v6}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 121
    move-result p2

    .line 122
    if-nez p2, :cond_10

    .line 124
    :cond_e
    and-int/lit16 p2, p6, 0xc00

    .line 126
    if-ne p2, p7, :cond_f

    .line 128
    goto :goto_3

    .line 129
    :cond_f
    move p3, p4

    .line 130
    :cond_10
    :goto_3
    or-int/2addr p1, p3

    .line 131
    invoke-interface {p5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 134
    move-result-object p2

    .line 135
    if-nez p1, :cond_11

    .line 137
    sget-object p1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 139
    invoke-virtual {p1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 142
    move-result-object p1

    .line 143
    if-ne p2, p1, :cond_12

    .line 145
    :cond_11
    new-instance v2, Landroidx/compose/material/j7;

    .line 147
    const/4 v7, 0x0

    .line 148
    invoke-direct/range {v2 .. v7}, Landroidx/compose/material/j7;-><init>(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 151
    invoke-interface {p5, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 154
    move-object p2, v2

    .line 155
    :cond_12
    check-cast p2, Landroidx/compose/material/j7;

    .line 157
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 160
    move-result p1

    .line 161
    if-eqz p1, :cond_13

    .line 163
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 166
    :cond_13
    return-object p2
.end method
