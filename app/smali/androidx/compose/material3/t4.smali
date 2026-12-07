.class public final Landroidx/compose/material3/t4;
.super Ljava/lang/Object;
.source "Checkbox.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,739:1\n1#2:740\n113#3:741\n*S KotlinDebug\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxDefaults\n*L\n391#1:741\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006JK\u0010\u000e\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\t\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u00072\u0008\u0008\u0002\u0010\r\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00108\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u00020\u0004*\u00020\u00158@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0019"
    }
    d2 = {
        "Landroidx/compose/material3/t4;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/material3/s4;",
        "a",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/s4;",
        "Landroidx/compose/ui/graphics/h2;",
        "checkedColor",
        "uncheckedColor",
        "checkmarkColor",
        "disabledCheckedColor",
        "disabledUncheckedColor",
        "disabledIndeterminateColor",
        "b",
        "(JJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/s4;",
        "Landroidx/compose/ui/unit/i;",
        "F",
        "d",
        "()F",
        "StrokeWidth",
        "Landroidx/compose/material3/o6;",
        "c",
        "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/s4;",
        "defaultCheckboxColors",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,739:1\n1#2:740\n113#3:741\n*S KotlinDebug\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxDefaults\n*L\n391#1:741\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material3/t4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:F

.field public static final c:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/t4;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/t4;->a:Landroidx/compose/material3/t4;

    .line 8
    const/4 v0, 0x2

    .line 9
    int-to-float v0, v0

    .line 10
    sput v0, Landroidx/compose/material3/t4;->b:F

    .line 12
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
.method public final a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/s4;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.CheckboxDefaults.colors (Checkbox.kt:315)"

    .line 10
    const v2, -0x916c82

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 18
    const/4 v0, 0x6

    .line 19
    invoke-virtual {p2, p1, v0}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1}, Landroidx/compose/material3/t4;->c(Landroidx/compose/material3/o6;)Landroidx/compose/material3/s4;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p1
.end method

.method public final b(JJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/s4;
    .locals 27
    .param p13    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p15, 0x1

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 13
    move-result-wide v0

    .line 14
    move-wide v7, v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-wide/from16 v7, p1

    .line 18
    :goto_0
    and-int/lit8 v0, p15, 0x2

    .line 20
    if-eqz v0, :cond_1

    .line 22
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 30
    move-result-wide v0

    .line 31
    move-wide/from16 v19, v0

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move-wide/from16 v19, p3

    .line 36
    :goto_1
    and-int/lit8 v0, p15, 0x4

    .line 38
    if-eqz v0, :cond_2

    .line 40
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 42
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 48
    move-result-wide v0

    .line 49
    move-wide v3, v0

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    move-wide/from16 v3, p5

    .line 53
    :goto_2
    and-int/lit8 v0, p15, 0x8

    .line 55
    if-eqz v0, :cond_3

    .line 57
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 59
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 65
    move-result-wide v0

    .line 66
    move-wide v11, v0

    .line 67
    goto :goto_3

    .line 68
    :cond_3
    move-wide/from16 v11, p7

    .line 70
    :goto_3
    and-int/lit8 v0, p15, 0x10

    .line 72
    if-eqz v0, :cond_4

    .line 74
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 76
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 82
    move-result-wide v0

    .line 83
    move-wide/from16 v23, v0

    .line 85
    goto :goto_4

    .line 86
    :cond_4
    move-wide/from16 v23, p9

    .line 88
    :goto_4
    and-int/lit8 v0, p15, 0x20

    .line 90
    if-eqz v0, :cond_5

    .line 92
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 94
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 100
    move-result-wide v0

    .line 101
    move-wide v15, v0

    .line 102
    goto :goto_5

    .line 103
    :cond_5
    move-wide/from16 v15, p11

    .line 105
    :goto_5
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 108
    move-result v0

    .line 109
    if-eqz v0, :cond_6

    .line 111
    const/4 v0, -0x1

    .line 112
    const-string v1, "androidx.compose.material3.CheckboxDefaults.colors (Checkbox.kt:341)"

    .line 114
    const v2, -0x55636a0

    .line 117
    move/from16 v5, p14

    .line 119
    invoke-static {v2, v5, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 122
    :cond_6
    sget-object v0, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 124
    const/4 v1, 0x6

    .line 125
    move-object/from16 v2, p13

    .line 127
    invoke-virtual {v0, v2, v1}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 130
    move-result-object v0

    .line 131
    move-object/from16 v1, p0

    .line 133
    invoke-virtual {v1, v0}, Landroidx/compose/material3/t4;->c(Landroidx/compose/material3/o6;)Landroidx/compose/material3/s4;

    .line 136
    move-result-object v2

    .line 137
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 139
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 145
    move-result-wide v5

    .line 146
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 152
    move-result-wide v9

    .line 153
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 159
    move-result-wide v13

    .line 160
    move-wide/from16 v17, v7

    .line 162
    move-wide/from16 v21, v11

    .line 164
    move-wide/from16 v25, v15

    .line 166
    invoke-virtual/range {v2 .. v26}, Landroidx/compose/material3/s4;->e(JJJJJJJJJJJJ)Landroidx/compose/material3/s4;

    .line 169
    move-result-object v0

    .line 170
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 173
    move-result v2

    .line 174
    if-eqz v2, :cond_7

    .line 176
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 179
    :cond_7
    return-object v0
.end method

.method public final c(Landroidx/compose/material3/o6;)Landroidx/compose/material3/s4;
    .locals 34
    .param p1    # Landroidx/compose/material3/o6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material3/o6;->k()Landroidx/compose/material3/s4;

    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    new-instance v2, Landroidx/compose/material3/s4;

    .line 11
    sget-object v1, Lc0/q;->a:Lc0/q;

    .line 13
    invoke-virtual {v1}, Lc0/q;->z()Lc0/u;

    .line 16
    move-result-object v3

    .line 17
    invoke-static {v0, v3}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 20
    move-result-wide v3

    .line 21
    sget-object v5, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 23
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    move-object v7, v5

    .line 27
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 30
    move-result-wide v5

    .line 31
    invoke-virtual {v1}, Lc0/q;->e()Lc0/u;

    .line 34
    move-result-object v8

    .line 35
    invoke-static {v0, v8}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 38
    move-result-wide v8

    .line 39
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    move-object v11, v7

    .line 43
    move-wide v7, v8

    .line 44
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 47
    move-result-wide v9

    .line 48
    invoke-virtual {v1}, Lc0/q;->f()Lc0/u;

    .line 51
    move-result-object v12

    .line 52
    invoke-static {v0, v12}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 55
    move-result-wide v13

    .line 56
    const/16 v19, 0xe

    .line 58
    const/16 v20, 0x0

    .line 60
    const v15, 0x3ec28f5c    # 0.38f

    .line 63
    const/16 v16, 0x0

    .line 65
    const/16 v17, 0x0

    .line 67
    const/16 v18, 0x0

    .line 69
    invoke-static/range {v13 .. v20}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 72
    move-result-wide v12

    .line 73
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    move-wide v11, v12

    .line 77
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 80
    move-result-wide v13

    .line 81
    invoke-virtual {v1}, Lc0/q;->f()Lc0/u;

    .line 84
    move-result-object v15

    .line 85
    invoke-static {v0, v15}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 88
    move-result-wide v16

    .line 89
    const/16 v22, 0xe

    .line 91
    const/16 v23, 0x0

    .line 93
    const v18, 0x3ec28f5c    # 0.38f

    .line 96
    const/16 v19, 0x0

    .line 98
    const/16 v20, 0x0

    .line 100
    const/16 v21, 0x0

    .line 102
    invoke-static/range {v16 .. v23}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 105
    move-result-wide v15

    .line 106
    move-object/from16 v17, v1

    .line 108
    invoke-virtual/range {v17 .. v17}, Lc0/q;->e()Lc0/u;

    .line 111
    move-result-object v1

    .line 112
    invoke-static {v0, v1}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 115
    move-result-wide v18

    .line 116
    invoke-virtual/range {v17 .. v17}, Lc0/q;->T()Lc0/u;

    .line 119
    move-result-object v1

    .line 120
    invoke-static {v0, v1}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 123
    move-result-wide v20

    .line 124
    invoke-virtual/range {v17 .. v17}, Lc0/q;->f()Lc0/u;

    .line 127
    move-result-object v1

    .line 128
    invoke-static {v0, v1}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 131
    move-result-wide v22

    .line 132
    const/16 v28, 0xe

    .line 134
    const/16 v29, 0x0

    .line 136
    const v24, 0x3ec28f5c    # 0.38f

    .line 139
    const/16 v25, 0x0

    .line 141
    const/16 v26, 0x0

    .line 143
    const/16 v27, 0x0

    .line 145
    invoke-static/range {v22 .. v29}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 148
    move-result-wide v22

    .line 149
    invoke-virtual/range {v17 .. v17}, Lc0/q;->G()Lc0/u;

    .line 152
    move-result-object v1

    .line 153
    invoke-static {v0, v1}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 156
    move-result-wide v24

    .line 157
    const/16 v30, 0xe

    .line 159
    const/16 v31, 0x0

    .line 161
    const v26, 0x3ec28f5c    # 0.38f

    .line 164
    const/16 v28, 0x0

    .line 166
    const/16 v29, 0x0

    .line 168
    invoke-static/range {v24 .. v31}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 171
    move-result-wide v24

    .line 172
    invoke-virtual/range {v17 .. v17}, Lc0/q;->f()Lc0/u;

    .line 175
    move-result-object v1

    .line 176
    invoke-static {v0, v1}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 179
    move-result-wide v26

    .line 180
    const/16 v32, 0xe

    .line 182
    const/16 v33, 0x0

    .line 184
    const v28, 0x3ec28f5c    # 0.38f

    .line 187
    const/16 v30, 0x0

    .line 189
    const/16 v31, 0x0

    .line 191
    invoke-static/range {v26 .. v33}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 194
    move-result-wide v26

    .line 195
    move-wide/from16 v17, v18

    .line 197
    move-wide/from16 v19, v20

    .line 199
    move-wide/from16 v21, v22

    .line 201
    move-wide/from16 v23, v24

    .line 203
    move-wide/from16 v25, v26

    .line 205
    const/16 v27, 0x0

    .line 207
    invoke-direct/range {v2 .. v27}, Landroidx/compose/material3/s4;-><init>(JJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 210
    invoke-virtual {v0, v2}, Landroidx/compose/material3/o6;->d1(Landroidx/compose/material3/s4;)V

    .line 213
    return-object v2

    .line 214
    :cond_0
    return-object v1
.end method

.method public final d()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/t4;->b:F

    .line 3
    return v0
.end method
