.class public final Landroidx/compose/material3/vp;
.super Ljava/lang/Object;
.source "NavigationRail.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailItemDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,838:1\n1#2:839\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006JU\u0010\u000f\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\t\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u00072\u0008\u0008\u0002\u0010\r\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010JA\u0010\u0011\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\t\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u00020\u0004*\u00020\u00138@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/compose/material3/vp;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/material3/up;",
        "a",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/up;",
        "Landroidx/compose/ui/graphics/h2;",
        "selectedIconColor",
        "selectedTextColor",
        "indicatorColor",
        "unselectedIconColor",
        "unselectedTextColor",
        "disabledIconColor",
        "disabledTextColor",
        "b",
        "(JJJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/up;",
        "c",
        "(JJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/up;",
        "Landroidx/compose/material3/o6;",
        "d",
        "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/up;",
        "defaultNavigationRailItemColors",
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
        "SMAP\nNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailItemDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,838:1\n1#2:839\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material3/vp;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/vp;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/vp;->a:Landroidx/compose/material3/vp;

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
.method public final a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/up;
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
    const-string v1, "androidx.compose.material3.NavigationRailItemDefaults.colors (NavigationRail.kt:346)"

    .line 10
    const v2, -0x78104565    # -3.60704E-34f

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
    invoke-virtual {p0, p1}, Landroidx/compose/material3/vp;->d(Landroidx/compose/material3/o6;)Landroidx/compose/material3/up;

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

.method public final b(JJJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/up;
    .locals 20
    .param p15    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p15

    .line 3
    and-int/lit8 v1, p17, 0x1

    .line 5
    const/4 v2, 0x6

    .line 6
    if-eqz v1, :cond_0

    .line 8
    sget-object v1, Lc0/p1;->a:Lc0/p1;

    .line 10
    invoke-virtual {v1}, Lc0/p1;->c()Lc0/u;

    .line 13
    move-result-object v1

    .line 14
    invoke-static {v1, v0, v2}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 17
    move-result-wide v3

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-wide/from16 v3, p1

    .line 21
    :goto_0
    and-int/lit8 v1, p17, 0x2

    .line 23
    if-eqz v1, :cond_1

    .line 25
    sget-object v1, Lc0/p1;->a:Lc0/p1;

    .line 27
    invoke-virtual {v1}, Lc0/p1;->e()Lc0/u;

    .line 30
    move-result-object v1

    .line 31
    invoke-static {v1, v0, v2}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 34
    move-result-wide v5

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move-wide/from16 v5, p3

    .line 38
    :goto_1
    and-int/lit8 v1, p17, 0x4

    .line 40
    if-eqz v1, :cond_2

    .line 42
    sget-object v1, Lc0/p1;->a:Lc0/p1;

    .line 44
    invoke-virtual {v1}, Lc0/p1;->d()Lc0/u;

    .line 47
    move-result-object v1

    .line 48
    invoke-static {v1, v0, v2}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 51
    move-result-wide v7

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    move-wide/from16 v7, p5

    .line 55
    :goto_2
    and-int/lit8 v1, p17, 0x8

    .line 57
    if-eqz v1, :cond_3

    .line 59
    sget-object v1, Lc0/p1;->a:Lc0/p1;

    .line 61
    invoke-virtual {v1}, Lc0/p1;->i()Lc0/u;

    .line 64
    move-result-object v1

    .line 65
    invoke-static {v1, v0, v2}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 68
    move-result-wide v9

    .line 69
    goto :goto_3

    .line 70
    :cond_3
    move-wide/from16 v9, p7

    .line 72
    :goto_3
    and-int/lit8 v1, p17, 0x10

    .line 74
    if-eqz v1, :cond_4

    .line 76
    sget-object v1, Lc0/p1;->a:Lc0/p1;

    .line 78
    invoke-virtual {v1}, Lc0/p1;->j()Lc0/u;

    .line 81
    move-result-object v1

    .line 82
    invoke-static {v1, v0, v2}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 85
    move-result-wide v11

    .line 86
    goto :goto_4

    .line 87
    :cond_4
    move-wide/from16 v11, p9

    .line 89
    :goto_4
    and-int/lit8 v1, p17, 0x20

    .line 91
    if-eqz v1, :cond_5

    .line 93
    const/16 v1, 0xe

    .line 95
    const/4 v13, 0x0

    .line 96
    const v14, 0x3ec28f5c    # 0.38f

    .line 99
    const/4 v15, 0x0

    .line 100
    const/16 v16, 0x0

    .line 102
    const/16 v17, 0x0

    .line 104
    move/from16 p7, v1

    .line 106
    move-wide/from16 p1, v9

    .line 108
    move-object/from16 p8, v13

    .line 110
    move/from16 p3, v14

    .line 112
    move/from16 p4, v15

    .line 114
    move/from16 p5, v16

    .line 116
    move/from16 p6, v17

    .line 118
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 121
    move-result-wide v9

    .line 122
    move-wide/from16 v13, p1

    .line 124
    goto :goto_5

    .line 125
    :cond_5
    move-wide v13, v9

    .line 126
    move-wide/from16 v9, p11

    .line 128
    :goto_5
    and-int/lit8 v1, p17, 0x40

    .line 130
    if-eqz v1, :cond_6

    .line 132
    const/16 v1, 0xe

    .line 134
    const/4 v15, 0x0

    .line 135
    const v16, 0x3ec28f5c    # 0.38f

    .line 138
    const/16 v17, 0x0

    .line 140
    const/16 v18, 0x0

    .line 142
    const/16 v19, 0x0

    .line 144
    move/from16 p7, v1

    .line 146
    move-wide/from16 p1, v11

    .line 148
    move-object/from16 p8, v15

    .line 150
    move/from16 p3, v16

    .line 152
    move/from16 p4, v17

    .line 154
    move/from16 p5, v18

    .line 156
    move/from16 p6, v19

    .line 158
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 161
    move-result-wide v11

    .line 162
    move-wide/from16 v15, p1

    .line 164
    goto :goto_6

    .line 165
    :cond_6
    move-wide v15, v11

    .line 166
    move-wide/from16 v11, p13

    .line 168
    :goto_6
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 171
    move-result v1

    .line 172
    if-eqz v1, :cond_7

    .line 174
    const/4 v1, -0x1

    .line 175
    const-string v2, "androidx.compose.material3.NavigationRailItemDefaults.colors (NavigationRail.kt:371)"

    .line 177
    move-wide/from16 v18, v3

    .line 179
    const v3, -0x7d6df66c

    .line 182
    move/from16 v4, p16

    .line 184
    invoke-static {v3, v4, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 187
    goto :goto_7

    .line 188
    :cond_7
    move-wide/from16 v18, v3

    .line 190
    :goto_7
    sget-object v1, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 192
    const/4 v2, 0x6

    .line 193
    invoke-virtual {v1, v0, v2}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 196
    move-result-object v0

    .line 197
    move-object/from16 v1, p0

    .line 199
    invoke-virtual {v1, v0}, Landroidx/compose/material3/vp;->d(Landroidx/compose/material3/o6;)Landroidx/compose/material3/up;

    .line 202
    move-result-object v0

    .line 203
    move-object/from16 p1, v0

    .line 205
    move-wide/from16 p4, v5

    .line 207
    move-wide/from16 p6, v7

    .line 209
    move-wide/from16 p12, v9

    .line 211
    move-wide/from16 p14, v11

    .line 213
    move-wide/from16 p8, v13

    .line 215
    move-wide/from16 p10, v15

    .line 217
    move-wide/from16 p2, v18

    .line 219
    invoke-virtual/range {p1 .. p15}, Landroidx/compose/material3/up;->a(JJJJJJJ)Landroidx/compose/material3/up;

    .line 222
    move-result-object v0

    .line 223
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 226
    move-result v2

    .line 227
    if-eqz v2, :cond_8

    .line 229
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 232
    :cond_8
    return-object v0
.end method

.method public final synthetic c(JJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/up;
    .locals 21
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Use overload with disabledIconColor and disabledTextColor"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p11

    .line 3
    and-int/lit8 v1, p13, 0x1

    .line 5
    const/4 v2, 0x6

    .line 6
    if-eqz v1, :cond_0

    .line 8
    sget-object v1, Lc0/p1;->a:Lc0/p1;

    .line 10
    invoke-virtual {v1}, Lc0/p1;->c()Lc0/u;

    .line 13
    move-result-object v1

    .line 14
    invoke-static {v1, v0, v2}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 17
    move-result-wide v3

    .line 18
    move-wide v6, v3

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-wide/from16 v6, p1

    .line 22
    :goto_0
    and-int/lit8 v1, p13, 0x2

    .line 24
    if-eqz v1, :cond_1

    .line 26
    sget-object v1, Lc0/p1;->a:Lc0/p1;

    .line 28
    invoke-virtual {v1}, Lc0/p1;->e()Lc0/u;

    .line 31
    move-result-object v1

    .line 32
    invoke-static {v1, v0, v2}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 35
    move-result-wide v3

    .line 36
    move-wide v8, v3

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move-wide/from16 v8, p3

    .line 40
    :goto_1
    and-int/lit8 v1, p13, 0x4

    .line 42
    if-eqz v1, :cond_2

    .line 44
    sget-object v1, Lc0/p1;->a:Lc0/p1;

    .line 46
    invoke-virtual {v1}, Lc0/p1;->d()Lc0/u;

    .line 49
    move-result-object v1

    .line 50
    invoke-static {v1, v0, v2}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 53
    move-result-wide v3

    .line 54
    move-wide v10, v3

    .line 55
    goto :goto_2

    .line 56
    :cond_2
    move-wide/from16 v10, p5

    .line 58
    :goto_2
    and-int/lit8 v1, p13, 0x8

    .line 60
    if-eqz v1, :cond_3

    .line 62
    sget-object v1, Lc0/p1;->a:Lc0/p1;

    .line 64
    invoke-virtual {v1}, Lc0/p1;->i()Lc0/u;

    .line 67
    move-result-object v1

    .line 68
    invoke-static {v1, v0, v2}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 71
    move-result-wide v3

    .line 72
    move-wide v12, v3

    .line 73
    goto :goto_3

    .line 74
    :cond_3
    move-wide/from16 v12, p7

    .line 76
    :goto_3
    and-int/lit8 v1, p13, 0x10

    .line 78
    if-eqz v1, :cond_4

    .line 80
    sget-object v1, Lc0/p1;->a:Lc0/p1;

    .line 82
    invoke-virtual {v1}, Lc0/p1;->j()Lc0/u;

    .line 85
    move-result-object v1

    .line 86
    invoke-static {v1, v0, v2}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 89
    move-result-wide v0

    .line 90
    move-wide v14, v0

    .line 91
    goto :goto_4

    .line 92
    :cond_4
    move-wide/from16 v14, p9

    .line 94
    :goto_4
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_5

    .line 100
    const/4 v0, -0x1

    .line 101
    const-string v1, "androidx.compose.material3.NavigationRailItemDefaults.colors (NavigationRail.kt:415)"

    .line 103
    const v2, 0x60a7ad26

    .line 106
    move/from16 v3, p12

    .line 108
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 111
    :cond_5
    new-instance v5, Landroidx/compose/material3/up;

    .line 113
    const/16 v0, 0xe

    .line 115
    const/4 v1, 0x0

    .line 116
    const v2, 0x3ec28f5c    # 0.38f

    .line 119
    const/4 v3, 0x0

    .line 120
    const/4 v4, 0x0

    .line 121
    const/16 v16, 0x0

    .line 123
    move/from16 p7, v0

    .line 125
    move-object/from16 p8, v1

    .line 127
    move/from16 p3, v2

    .line 129
    move/from16 p4, v3

    .line 131
    move/from16 p5, v4

    .line 133
    move-wide/from16 p1, v12

    .line 135
    move/from16 p6, v16

    .line 137
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 140
    move-result-wide v16

    .line 141
    const/16 v18, 0x0

    .line 143
    move-wide/from16 p1, v14

    .line 145
    move/from16 p6, v18

    .line 147
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 150
    move-result-wide v18

    .line 151
    const/16 v20, 0x0

    .line 153
    invoke-direct/range {v5 .. v20}, Landroidx/compose/material3/up;-><init>(JJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 156
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 159
    move-result v0

    .line 160
    if-eqz v0, :cond_6

    .line 162
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 165
    :cond_6
    return-object v5
.end method

.method public final d(Landroidx/compose/material3/o6;)Landroidx/compose/material3/up;
    .locals 23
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
    invoke-virtual {v0}, Landroidx/compose/material3/o6;->G()Landroidx/compose/material3/up;

    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    new-instance v2, Landroidx/compose/material3/up;

    .line 11
    sget-object v1, Lc0/p1;->a:Lc0/p1;

    .line 13
    invoke-virtual {v1}, Lc0/p1;->c()Lc0/u;

    .line 16
    move-result-object v3

    .line 17
    invoke-static {v0, v3}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 20
    move-result-wide v3

    .line 21
    invoke-virtual {v1}, Lc0/p1;->e()Lc0/u;

    .line 24
    move-result-object v5

    .line 25
    invoke-static {v0, v5}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 28
    move-result-wide v5

    .line 29
    invoke-virtual {v1}, Lc0/p1;->d()Lc0/u;

    .line 32
    move-result-object v7

    .line 33
    invoke-static {v0, v7}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 36
    move-result-wide v7

    .line 37
    invoke-virtual {v1}, Lc0/p1;->i()Lc0/u;

    .line 40
    move-result-object v9

    .line 41
    invoke-static {v0, v9}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 44
    move-result-wide v9

    .line 45
    invoke-virtual {v1}, Lc0/p1;->j()Lc0/u;

    .line 48
    move-result-object v11

    .line 49
    invoke-static {v0, v11}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 52
    move-result-wide v11

    .line 53
    invoke-virtual {v1}, Lc0/p1;->i()Lc0/u;

    .line 56
    move-result-object v13

    .line 57
    invoke-static {v0, v13}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 60
    move-result-wide v14

    .line 61
    const/16 v20, 0xe

    .line 63
    const/16 v21, 0x0

    .line 65
    const v16, 0x3ec28f5c    # 0.38f

    .line 68
    const/16 v17, 0x0

    .line 70
    const/16 v18, 0x0

    .line 72
    const/16 v19, 0x0

    .line 74
    invoke-static/range {v14 .. v21}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 77
    move-result-wide v13

    .line 78
    invoke-virtual {v1}, Lc0/p1;->j()Lc0/u;

    .line 81
    move-result-object v1

    .line 82
    invoke-static {v0, v1}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 85
    move-result-wide v15

    .line 86
    const/16 v21, 0xe

    .line 88
    const/16 v22, 0x0

    .line 90
    const v17, 0x3ec28f5c    # 0.38f

    .line 93
    const/16 v20, 0x0

    .line 95
    invoke-static/range {v15 .. v22}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 98
    move-result-wide v15

    .line 99
    const/16 v17, 0x0

    .line 101
    invoke-direct/range {v2 .. v17}, Landroidx/compose/material3/up;-><init>(JJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 104
    invoke-virtual {v0, v2}, Landroidx/compose/material3/o6;->y1(Landroidx/compose/material3/up;)V

    .line 107
    return-object v2

    .line 108
    :cond_0
    return-object v1
.end method
