.class final Landroidx/compose/material3/t;
.super Ljava/lang/Object;
.source "NavigationItem.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNavigationItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationItem.kt\nandroidx/compose/material3/AnimatedMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,1129:1\n563#2,2:1130\n34#2,6:1132\n565#2:1138\n563#2,2:1139\n34#2,6:1141\n565#2:1147\n563#2,2:1153\n34#2,6:1155\n565#2:1161\n563#2,2:1162\n34#2,6:1164\n565#2:1170\n563#2,2:1171\n34#2,6:1173\n565#2:1179\n563#2,2:1180\n34#2,6:1182\n565#2:1188\n68#3:1148\n68#3:1149\n68#3:1150\n49#3:1151\n68#3:1152\n68#3:1189\n49#3:1190\n68#3:1191\n49#3:1192\n*S KotlinDebug\n*F\n+ 1 NavigationItem.kt\nandroidx/compose/material3/AnimatedMeasurePolicy\n*L\n759#1:1130,2\n759#1:1132,6\n759#1:1138\n762#1:1139,2\n762#1:1141,6\n762#1:1147\n787#1:1153,2\n787#1:1155,6\n787#1:1161\n798#1:1162,2\n798#1:1164,6\n798#1:1170\n832#1:1171,2\n832#1:1173,6\n832#1:1179\n834#1:1180,2\n834#1:1182,6\n834#1:1188\n765#1:1148\n767#1:1149\n772#1:1150\n772#1:1151\n776#1:1152\n838#1:1189\n838#1:1190\n842#1:1191\n842#1:1192\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0017\u0008\u0002\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\n\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\u0008\u0012\u0006\u0010\u000c\u001a\u00020\u0008\u0012\u0006\u0010\r\u001a\u00020\u0008\u0012\u0006\u0010\u000e\u001a\u00020\u0008\u0012\u0006\u0010\u000f\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J)\u0010\u0019\u001a\u00020\u0018*\u00020\u00122\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ)\u0010\u001f\u001a\u00020\u001d*\u00020\u001b2\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u00132\u0006\u0010\u001e\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010!\u001a\u0004\u0008\"\u0010#R\u001d\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'R\u001d\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008(\u0010%\u001a\u0004\u0008)\u0010\'R\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008*\u0010+\u001a\u0004\u0008,\u0010-R\u0017\u0010\n\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010+\u001a\u0004\u0008.\u0010-R\u0017\u0010\u000b\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010+\u001a\u0004\u0008/\u0010-R\u0017\u0010\u000c\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008&\u0010+\u001a\u0004\u00080\u0010-R\u0017\u0010\r\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008)\u0010+\u001a\u0004\u00081\u0010-R\u0017\u0010\u000e\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u00082\u0010+\u001a\u0004\u00083\u0010-R\u0017\u0010\u000f\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u00080\u0010+\u001a\u0004\u00082\u0010-\u00a8\u00064"
    }
    d2 = {
        "Landroidx/compose/material3/t;",
        "Landroidx/compose/ui/layout/f1;",
        "Landroidx/compose/material3/yo;",
        "iconPosition",
        "Lkotlin/Function0;",
        "",
        "iconPositionProgress",
        "indicatorAnimationProgress",
        "Landroidx/compose/ui/unit/i;",
        "topIconIndicatorHorizontalPadding",
        "topIconIndicatorVerticalPadding",
        "topIconIndicatorToLabelVerticalPadding",
        "startIconIndicatorHorizontalPadding",
        "startIconIndicatorVerticalPadding",
        "startIconToLabelHorizontalPadding",
        "itemHorizontalPadding",
        "<init>",
        "(ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;FFFFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/layout/h1;",
        "",
        "Landroidx/compose/ui/layout/e1;",
        "measurables",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "a",
        "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/ui/layout/b0;",
        "Landroidx/compose/ui/layout/a0;",
        "",
        "height",
        "e",
        "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I",
        "I",
        "f",
        "()I",
        "b",
        "Lkotlin/jvm/functions/Function0;",
        "g",
        "()Lkotlin/jvm/functions/Function0;",
        "c",
        "h",
        "d",
        "F",
        "n",
        "()F",
        "q",
        "p",
        "j",
        "k",
        "i",
        "l",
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
        "SMAP\nNavigationItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationItem.kt\nandroidx/compose/material3/AnimatedMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,1129:1\n563#2,2:1130\n34#2,6:1132\n565#2:1138\n563#2,2:1139\n34#2,6:1141\n565#2:1147\n563#2,2:1153\n34#2,6:1155\n565#2:1161\n563#2,2:1162\n34#2,6:1164\n565#2:1170\n563#2,2:1171\n34#2,6:1173\n565#2:1179\n563#2,2:1180\n34#2,6:1182\n565#2:1188\n68#3:1148\n68#3:1149\n68#3:1150\n49#3:1151\n68#3:1152\n68#3:1189\n49#3:1190\n68#3:1191\n49#3:1192\n*S KotlinDebug\n*F\n+ 1 NavigationItem.kt\nandroidx/compose/material3/AnimatedMeasurePolicy\n*L\n759#1:1130,2\n759#1:1132,6\n759#1:1138\n762#1:1139,2\n762#1:1141,6\n762#1:1147\n787#1:1153,2\n787#1:1155,6\n787#1:1161\n798#1:1162,2\n798#1:1164,6\n798#1:1170\n832#1:1171,2\n832#1:1173,6\n832#1:1179\n834#1:1180,2\n834#1:1182,6\n834#1:1188\n765#1:1148\n767#1:1149\n772#1:1150\n772#1:1151\n776#1:1152\n838#1:1189\n838#1:1190\n842#1:1191\n842#1:1192\n*E\n"
    }
.end annotation


# instance fields
.field private final a:I

.field private final b:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:F

.field private final e:F

.field private final f:F

.field private final g:F

.field private final h:F

.field private final i:F

.field private final j:F


# direct methods
.method private constructor <init>(ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;FFFFFFF)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;FFFFFFF)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Landroidx/compose/material3/t;->a:I

    .line 4
    iput-object p2, p0, Landroidx/compose/material3/t;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/t;->c:Lkotlin/jvm/functions/Function0;

    .line 6
    iput p4, p0, Landroidx/compose/material3/t;->d:F

    .line 7
    iput p5, p0, Landroidx/compose/material3/t;->e:F

    .line 8
    iput p6, p0, Landroidx/compose/material3/t;->f:F

    .line 9
    iput p7, p0, Landroidx/compose/material3/t;->g:F

    .line 10
    iput p8, p0, Landroidx/compose/material3/t;->h:F

    .line 11
    iput p9, p0, Landroidx/compose/material3/t;->i:F

    .line 12
    iput p10, p0, Landroidx/compose/material3/t;->j:F

    return-void
.end method

.method public synthetic constructor <init>(ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;FFFFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p10}, Landroidx/compose/material3/t;-><init>(ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;FFFFFFF)V

    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 18
    .param p1    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/h1;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/e1;",
            ">;J)",
            "Landroidx/compose/ui/layout/g1;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    iget-object v3, v0, Landroidx/compose/material3/t;->c:Lkotlin/jvm/functions/Function0;

    .line 9
    invoke-interface {v3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 12
    move-result-object v3

    .line 13
    check-cast v3, Ljava/lang/Number;

    .line 15
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 18
    move-result v3

    .line 19
    iget-object v4, v0, Landroidx/compose/material3/t;->b:Lkotlin/jvm/functions/Function0;

    .line 21
    invoke-interface {v4}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 24
    move-result-object v4

    .line 25
    check-cast v4, Ljava/lang/Number;

    .line 27
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 30
    move-result v4

    .line 31
    const/4 v9, 0x0

    .line 32
    const/4 v10, 0x0

    .line 33
    const/4 v7, 0x0

    .line 34
    const/4 v8, 0x0

    .line 35
    const/16 v11, 0xa

    .line 37
    const/4 v12, 0x0

    .line 38
    move-wide/from16 v5, p3

    .line 40
    invoke-static/range {v5 .. v12}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 43
    move-result-wide v9

    .line 44
    move-object v5, v2

    .line 45
    check-cast v5, Ljava/util/Collection;

    .line 47
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 50
    move-result v5

    .line 51
    const/4 v7, 0x0

    .line 52
    :goto_0
    const-string v8, "Collection contains no element matching the predicate."

    .line 54
    if-ge v7, v5, :cond_7

    .line 56
    invoke-interface {v2, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    move-result-object v11

    .line 60
    check-cast v11, Landroidx/compose/ui/layout/e1;

    .line 62
    invoke-static {v11}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 65
    move-result-object v12

    .line 66
    const-string v13, "icon"

    .line 68
    invoke-static {v12, v13}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    move-result v12

    .line 72
    if-eqz v12, :cond_6

    .line 74
    invoke-interface {v11, v9, v10}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 77
    move-result-object v5

    .line 78
    move-object v7, v2

    .line 79
    check-cast v7, Ljava/util/Collection;

    .line 81
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 84
    move-result v11

    .line 85
    const/4 v12, 0x0

    .line 86
    :goto_1
    if-ge v12, v11, :cond_5

    .line 88
    invoke-interface {v2, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 91
    move-result-object v13

    .line 92
    check-cast v13, Landroidx/compose/ui/layout/e1;

    .line 94
    invoke-static {v13}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 97
    move-result-object v14

    .line 98
    const-string v15, "label"

    .line 100
    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 103
    move-result v14

    .line 104
    if-eqz v14, :cond_4

    .line 106
    invoke-interface {v13, v9, v10}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 109
    move-result-object v11

    .line 110
    invoke-virtual {v5}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 113
    move-result v12

    .line 114
    iget v13, v0, Landroidx/compose/material3/t;->d:F

    .line 116
    const/4 v14, 0x2

    .line 117
    int-to-float v14, v14

    .line 118
    mul-float/2addr v13, v14

    .line 119
    invoke-interface {v1, v13}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 122
    move-result v13

    .line 123
    add-int/2addr v13, v12

    .line 124
    invoke-virtual {v5}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 127
    move-result v12

    .line 128
    iget v15, v0, Landroidx/compose/material3/t;->e:F

    .line 130
    mul-float/2addr v15, v14

    .line 131
    invoke-interface {v1, v15}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 134
    move-result v15

    .line 135
    add-int/2addr v15, v12

    .line 136
    invoke-virtual {v5}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 139
    move-result v12

    .line 140
    invoke-virtual {v11}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 143
    move-result v16

    .line 144
    add-int v16, v16, v12

    .line 146
    iget v12, v0, Landroidx/compose/material3/t;->i:F

    .line 148
    iget v6, v0, Landroidx/compose/material3/t;->g:F

    .line 150
    mul-float/2addr v6, v14

    .line 151
    add-float/2addr v6, v12

    .line 152
    invoke-interface {v1, v6}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 155
    move-result v6

    .line 156
    add-int v6, v6, v16

    .line 158
    invoke-virtual {v5}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 161
    move-result v12

    .line 162
    move/from16 v16, v3

    .line 164
    invoke-virtual {v11}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 167
    move-result v3

    .line 168
    invoke-static {v12, v3}, Ljava/lang/Math;->max(II)I

    .line 171
    move-result v3

    .line 172
    iget v12, v0, Landroidx/compose/material3/t;->h:F

    .line 174
    mul-float/2addr v12, v14

    .line 175
    invoke-interface {v1, v12}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 178
    move-result v12

    .line 179
    add-int/2addr v12, v3

    .line 180
    invoke-static {v13, v6, v4}, Landroidx/compose/ui/util/f;->s(IIF)I

    .line 183
    move-result v3

    .line 184
    int-to-float v6, v3

    .line 185
    mul-float v6, v6, v16

    .line 187
    invoke-static {v6}, Lkotlin/math/MathKt;->L0(F)I

    .line 190
    move-result v6

    .line 191
    invoke-static {v15, v12, v4}, Landroidx/compose/ui/util/f;->s(IIF)I

    .line 194
    move-result v4

    .line 195
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 198
    move-result v12

    .line 199
    const/4 v14, 0x0

    .line 200
    :goto_2
    if-ge v14, v12, :cond_3

    .line 202
    invoke-interface {v2, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 205
    move-result-object v15

    .line 206
    check-cast v15, Landroidx/compose/ui/layout/e1;

    .line 208
    invoke-static {v15}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 211
    move-result-object v1

    .line 212
    move-object/from16 p4, v5

    .line 214
    const-string v5, "indicatorRipple"

    .line 216
    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 219
    move-result v1

    .line 220
    if-eqz v1, :cond_2

    .line 222
    sget-object v1, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 224
    move-object v5, v7

    .line 225
    move-object/from16 v17, v8

    .line 227
    invoke-virtual {v1, v3, v4}, Landroidx/compose/ui/unit/c$a;->c(II)J

    .line 230
    move-result-wide v7

    .line 231
    invoke-static {v9, v10, v7, v8}, Landroidx/compose/ui/unit/d;->g(JJ)J

    .line 234
    move-result-wide v7

    .line 235
    invoke-interface {v15, v7, v8}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 238
    move-result-object v1

    .line 239
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 242
    move-result v3

    .line 243
    const/4 v5, 0x0

    .line 244
    :goto_3
    if-ge v5, v3, :cond_1

    .line 246
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 249
    move-result-object v7

    .line 250
    check-cast v7, Landroidx/compose/ui/layout/e1;

    .line 252
    invoke-static {v7}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 255
    move-result-object v8

    .line 256
    const-string v12, "indicator"

    .line 258
    invoke-static {v8, v12}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 261
    move-result v8

    .line 262
    if-eqz v8, :cond_0

    .line 264
    sget-object v2, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 266
    invoke-virtual {v2, v6, v4}, Landroidx/compose/ui/unit/c$a;->c(II)J

    .line 269
    move-result-wide v2

    .line 270
    invoke-static {v9, v10, v2, v3}, Landroidx/compose/ui/unit/d;->g(JJ)J

    .line 273
    move-result-wide v2

    .line 274
    invoke-interface {v7, v2, v3}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 277
    move-result-object v7

    .line 278
    iget v2, v0, Landroidx/compose/material3/t;->a:I

    .line 280
    iget-object v3, v0, Landroidx/compose/material3/t;->b:Lkotlin/jvm/functions/Function0;

    .line 282
    move-object v4, v11

    .line 283
    iget v11, v0, Landroidx/compose/material3/t;->f:F

    .line 285
    iget v12, v0, Landroidx/compose/material3/t;->e:F

    .line 287
    move v8, v13

    .line 288
    iget v13, v0, Landroidx/compose/material3/t;->d:F

    .line 290
    iget v14, v0, Landroidx/compose/material3/t;->g:F

    .line 292
    iget v15, v0, Landroidx/compose/material3/t;->h:F

    .line 294
    iget v5, v0, Landroidx/compose/material3/t;->i:F

    .line 296
    iget v6, v0, Landroidx/compose/material3/t;->j:F

    .line 298
    move/from16 v16, v5

    .line 300
    move/from16 v17, v6

    .line 302
    move-object/from16 v5, p4

    .line 304
    move-object v6, v1

    .line 305
    move-object/from16 v1, p1

    .line 307
    invoke-static/range {v1 .. v17}, Landroidx/compose/material3/sp;->W(Landroidx/compose/ui/layout/h1;ILkotlin/jvm/functions/Function0;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;IJFFFFFFF)Landroidx/compose/ui/layout/g1;

    .line 310
    move-result-object v1

    .line 311
    return-object v1

    .line 312
    :cond_0
    move-object v7, v11

    .line 313
    move v8, v13

    .line 314
    move-object v11, v1

    .line 315
    move-object/from16 v1, p4

    .line 317
    add-int/lit8 v5, v5, 0x1

    .line 319
    move-object v1, v11

    .line 320
    move-object v11, v7

    .line 321
    goto :goto_3

    .line 322
    :cond_1
    invoke-static/range {v17 .. v17}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 325
    move-result-object v1

    .line 326
    throw v1

    .line 327
    :cond_2
    move-object/from16 v1, p4

    .line 329
    move-object v5, v7

    .line 330
    move-object/from16 v17, v8

    .line 332
    move-object v7, v11

    .line 333
    move v8, v13

    .line 334
    add-int/lit8 v14, v14, 0x1

    .line 336
    move-object/from16 v8, v17

    .line 338
    move-object v7, v5

    .line 339
    move-object v5, v1

    .line 340
    move-object/from16 v1, p1

    .line 342
    goto/16 :goto_2

    .line 344
    :cond_3
    move-object/from16 v17, v8

    .line 346
    invoke-static/range {v17 .. v17}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 349
    move-result-object v1

    .line 350
    throw v1

    .line 351
    :cond_4
    move/from16 v16, v3

    .line 353
    move-object v1, v5

    .line 354
    move-object v5, v7

    .line 355
    move-object/from16 v17, v8

    .line 357
    add-int/lit8 v12, v12, 0x1

    .line 359
    move-object v5, v1

    .line 360
    move-object/from16 v1, p1

    .line 362
    goto/16 :goto_1

    .line 364
    :cond_5
    move-object/from16 v17, v8

    .line 366
    invoke-static/range {v17 .. v17}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 369
    move-result-object v1

    .line 370
    throw v1

    .line 371
    :cond_6
    move/from16 v16, v3

    .line 373
    add-int/lit8 v7, v7, 0x1

    .line 375
    move-object/from16 v1, p1

    .line 377
    goto/16 :goto_0

    .line 379
    :cond_7
    move-object/from16 v17, v8

    .line 381
    invoke-static/range {v17 .. v17}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 384
    move-result-object v1

    .line 385
    throw v1
.end method

.method public e(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I
    .locals 7
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/b0;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;I)I"
        }
    .end annotation

    .prologue
    .line 1
    move-object v0, p2

    .line 2
    check-cast v0, Ljava/util/Collection;

    .line 4
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    move v2, v1

    .line 10
    :goto_0
    const-string v3, "Collection contains no element matching the predicate."

    .line 12
    if-ge v2, v0, :cond_4

    .line 14
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v4

    .line 18
    check-cast v4, Landroidx/compose/ui/layout/a0;

    .line 20
    invoke-static {v4}, Landroidx/compose/material3/internal/u2;->b(Landroidx/compose/ui/layout/a0;)Ljava/lang/Object;

    .line 23
    move-result-object v5

    .line 24
    const-string v6, "icon"

    .line 26
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    move-result v5

    .line 30
    if-eqz v5, :cond_3

    .line 32
    invoke-interface {v4, p3}, Landroidx/compose/ui/layout/a0;->Y0(I)I

    .line 35
    move-result v0

    .line 36
    move-object v2, p2

    .line 37
    check-cast v2, Ljava/util/Collection;

    .line 39
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 42
    move-result v2

    .line 43
    :goto_1
    if-ge v1, v2, :cond_2

    .line 45
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    move-result-object v4

    .line 49
    check-cast v4, Landroidx/compose/ui/layout/a0;

    .line 51
    invoke-static {v4}, Landroidx/compose/material3/internal/u2;->b(Landroidx/compose/ui/layout/a0;)Ljava/lang/Object;

    .line 54
    move-result-object v5

    .line 55
    const-string v6, "label"

    .line 57
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    move-result v5

    .line 61
    if-eqz v5, :cond_1

    .line 63
    invoke-interface {v4, p3}, Landroidx/compose/ui/layout/a0;->Y0(I)I

    .line 66
    move-result p2

    .line 67
    iget p3, p0, Landroidx/compose/material3/t;->a:I

    .line 69
    sget-object v1, Landroidx/compose/material3/yo;->b:Landroidx/compose/material3/yo$a;

    .line 71
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    invoke-static {}, Landroidx/compose/material3/yo;->b()I

    .line 77
    move-result v1

    .line 78
    const/4 v2, 0x2

    .line 79
    if-ne p3, v1, :cond_0

    .line 81
    iget p3, p0, Landroidx/compose/material3/t;->d:F

    .line 83
    int-to-float v1, v2

    .line 84
    mul-float/2addr p3, v1

    .line 85
    iget v2, p0, Landroidx/compose/material3/t;->j:F

    .line 87
    mul-float/2addr v2, v1

    .line 88
    add-float/2addr v2, p3

    .line 89
    invoke-interface {p1, v2}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 92
    move-result p1

    .line 93
    add-int/2addr p1, v0

    .line 94
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 97
    move-result p1

    .line 98
    return p1

    .line 99
    :cond_0
    iget p3, p0, Landroidx/compose/material3/t;->g:F

    .line 101
    int-to-float v1, v2

    .line 102
    mul-float/2addr p3, v1

    .line 103
    iget v1, p0, Landroidx/compose/material3/t;->i:F

    .line 105
    add-float/2addr p3, v1

    .line 106
    iget v1, p0, Landroidx/compose/material3/t;->j:F

    .line 108
    add-float/2addr p3, v1

    .line 109
    invoke-interface {p1, p3}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 112
    move-result p1

    .line 113
    add-int/2addr v0, p2

    .line 114
    add-int/2addr v0, p1

    .line 115
    return v0

    .line 116
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 118
    goto :goto_1

    .line 119
    :cond_2
    invoke-static {v3}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 122
    move-result-object p1

    .line 123
    throw p1

    .line 124
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 126
    goto :goto_0

    .line 127
    :cond_4
    invoke-static {v3}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 130
    move-result-object p1

    .line 131
    throw p1
.end method

.method public final f()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/t;->a:I

    .line 3
    return v0
.end method

.method public final g()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/t;->b:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final h()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/t;->c:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final i()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/t;->j:F

    .line 3
    return v0
.end method

.method public final j()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/t;->g:F

    .line 3
    return v0
.end method

.method public final k()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/t;->h:F

    .line 3
    return v0
.end method

.method public final l()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/t;->i:F

    .line 3
    return v0
.end method

.method public final n()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/t;->d:F

    .line 3
    return v0
.end method

.method public final p()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/t;->f:F

    .line 3
    return v0
.end method

.method public final q()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/t;->e:F

    .line 3
    return v0
.end method
