.class public final Landroidx/compose/material/ah;
.super Ljava/lang/Object;
.source "RadioButton.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRadioButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RadioButton.kt\nandroidx/compose/material/RadioButtonDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,223:1\n1047#2,6:224\n*S KotlinDebug\n*F\n+ 1 RadioButton.kt\nandroidx/compose/material/RadioButtonDefaults\n*L\n163#1:224,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/compose/material/ah;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/graphics/h2;",
        "selectedColor",
        "unselectedColor",
        "disabledColor",
        "Landroidx/compose/material/zg;",
        "a",
        "(JJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material/zg;",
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
        "SMAP\nRadioButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RadioButton.kt\nandroidx/compose/material/RadioButtonDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,223:1\n1047#2,6:224\n*S KotlinDebug\n*F\n+ 1 RadioButton.kt\nandroidx/compose/material/RadioButtonDefaults\n*L\n163#1:224,6\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material/ah;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/ah;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material/ah;->a:Landroidx/compose/material/ah;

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
.method public final a(JJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material/zg;
    .locals 19
    .param p7    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1aad
        key = 0x51b3583a
        startOffset = 0x18e4
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p7

    .line 3
    move/from16 v1, p8

    .line 5
    and-int/lit8 v2, p9, 0x1

    .line 7
    const/4 v3, 0x6

    .line 8
    if-eqz v2, :cond_0

    .line 10
    sget-object v2, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 12
    invoke-virtual {v2, v0, v3}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2}, Landroidx/compose/material/a6;->l()J

    .line 19
    move-result-wide v4

    .line 20
    move-wide v7, v4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-wide/from16 v7, p1

    .line 24
    :goto_0
    and-int/lit8 v2, p9, 0x2

    .line 26
    if-eqz v2, :cond_1

    .line 28
    sget-object v2, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 30
    invoke-virtual {v2, v0, v3}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v2}, Landroidx/compose/material/a6;->i()J

    .line 37
    move-result-wide v9

    .line 38
    const/4 v13, 0x0

    .line 39
    const/4 v14, 0x0

    .line 40
    const v11, 0x3f19999a    # 0.6f

    .line 43
    const/4 v12, 0x0

    .line 44
    const/16 v15, 0xe

    .line 46
    const/16 v16, 0x0

    .line 48
    invoke-static/range {v9 .. v16}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 51
    move-result-wide v4

    .line 52
    move-wide v9, v4

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    move-wide/from16 v9, p3

    .line 56
    :goto_1
    const/4 v2, 0x4

    .line 57
    and-int/lit8 v4, p9, 0x4

    .line 59
    if-eqz v4, :cond_2

    .line 61
    sget-object v4, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 63
    invoke-virtual {v4, v0, v3}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 66
    move-result-object v4

    .line 67
    invoke-virtual {v4}, Landroidx/compose/material/a6;->i()J

    .line 70
    move-result-wide v11

    .line 71
    sget-object v4, Landroidx/compose/material/a7;->a:Landroidx/compose/material/a7;

    .line 73
    invoke-virtual {v4, v0, v3}, Landroidx/compose/material/a7;->b(Landroidx/compose/runtime/h0;I)F

    .line 76
    move-result v13

    .line 77
    const/4 v15, 0x0

    .line 78
    const/16 v16, 0x0

    .line 80
    const/4 v14, 0x0

    .line 81
    const/16 v17, 0xe

    .line 83
    const/16 v18, 0x0

    .line 85
    invoke-static/range {v11 .. v18}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 88
    move-result-wide v4

    .line 89
    move-wide v11, v4

    .line 90
    goto :goto_2

    .line 91
    :cond_2
    move-wide/from16 v11, p5

    .line 93
    :goto_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 96
    move-result v4

    .line 97
    if-eqz v4, :cond_3

    .line 99
    const-string v4, "androidx.compose.material.RadioButtonDefaults.colors (RadioButton.kt:161)"

    .line 101
    const v5, 0x51b3583a

    .line 104
    const/4 v6, -0x1

    .line 105
    invoke-static {v5, v1, v6, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 108
    :cond_3
    and-int/lit8 v4, v1, 0xe

    .line 110
    xor-int/2addr v3, v4

    .line 111
    const/4 v4, 0x1

    .line 112
    const/4 v5, 0x0

    .line 113
    if-le v3, v2, :cond_4

    .line 115
    invoke-interface {v0, v7, v8}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 118
    move-result v3

    .line 119
    if-nez v3, :cond_5

    .line 121
    :cond_4
    and-int/lit8 v3, v1, 0x6

    .line 123
    if-ne v3, v2, :cond_6

    .line 125
    :cond_5
    move v2, v4

    .line 126
    goto :goto_3

    .line 127
    :cond_6
    move v2, v5

    .line 128
    :goto_3
    and-int/lit8 v3, v1, 0x70

    .line 130
    xor-int/lit8 v3, v3, 0x30

    .line 132
    const/16 v6, 0x20

    .line 134
    if-le v3, v6, :cond_7

    .line 136
    invoke-interface {v0, v9, v10}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 139
    move-result v3

    .line 140
    if-nez v3, :cond_8

    .line 142
    :cond_7
    and-int/lit8 v3, v1, 0x30

    .line 144
    if-ne v3, v6, :cond_9

    .line 146
    :cond_8
    move v3, v4

    .line 147
    goto :goto_4

    .line 148
    :cond_9
    move v3, v5

    .line 149
    :goto_4
    or-int/2addr v2, v3

    .line 150
    and-int/lit16 v3, v1, 0x380

    .line 152
    xor-int/lit16 v3, v3, 0x180

    .line 154
    const/16 v6, 0x100

    .line 156
    if-le v3, v6, :cond_a

    .line 158
    invoke-interface {v0, v11, v12}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 161
    move-result v3

    .line 162
    if-nez v3, :cond_c

    .line 164
    :cond_a
    and-int/lit16 v1, v1, 0x180

    .line 166
    if-ne v1, v6, :cond_b

    .line 168
    goto :goto_5

    .line 169
    :cond_b
    move v4, v5

    .line 170
    :cond_c
    :goto_5
    or-int v1, v2, v4

    .line 172
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 175
    move-result-object v2

    .line 176
    if-nez v1, :cond_d

    .line 178
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 180
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 183
    move-result-object v1

    .line 184
    if-ne v2, v1, :cond_e

    .line 186
    :cond_d
    new-instance v6, Landroidx/compose/material/l7;

    .line 188
    const/4 v13, 0x0

    .line 189
    invoke-direct/range {v6 .. v13}, Landroidx/compose/material/l7;-><init>(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 192
    invoke-interface {v0, v6}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 195
    move-object v2, v6

    .line 196
    :cond_e
    check-cast v2, Landroidx/compose/material/l7;

    .line 198
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 201
    move-result v0

    .line 202
    if-eqz v0, :cond_f

    .line 204
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 207
    :cond_f
    return-object v2
.end method
