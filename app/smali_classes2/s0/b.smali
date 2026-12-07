.class public final Ls0/b;
.super Ljava/lang/Object;
.source "AndroidIndirectPointerEvent.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidIndirectPointerEvent.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidIndirectPointerEvent.android.kt\nandroidx/compose/ui/input/indirect/AndroidIndirectPointerEvent_androidKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,183:1\n30#2:184\n30#2:188\n53#3,3:185\n53#3,3:189\n*S KotlinDebug\n*F\n+ 1 AndroidIndirectPointerEvent.android.kt\nandroidx/compose/ui/input/indirect/AndroidIndirectPointerEvent_androidKt\n*L\n93#1:184\n108#1:188\n93#1:185,3\n108#1:189,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0007\n\u0002\u0008\u0006\u001a-\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0000H\u0007\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001a\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0010\"\u0015\u0010\u0014\u001a\u00020\u0000*\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "Landroid/view/MotionEvent;",
        "motionEvent",
        "Ls0/d;",
        "primaryDirectionalMotionAxis",
        "previousMotionEvent",
        "Ls0/c;",
        "a",
        "(Landroid/view/MotionEvent;ILandroid/view/MotionEvent;)Ls0/c;",
        "",
        "actionMasked",
        "Ls0/e;",
        "c",
        "(I)I",
        "e",
        "(Landroid/view/MotionEvent;)I",
        "",
        "F",
        "RATIO_CUTOFF",
        "d",
        "(Ls0/c;)Landroid/view/MotionEvent;",
        "nativeEvent",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAndroidIndirectPointerEvent.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidIndirectPointerEvent.android.kt\nandroidx/compose/ui/input/indirect/AndroidIndirectPointerEvent_androidKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,183:1\n30#2:184\n30#2:188\n53#3,3:185\n53#3,3:189\n*S KotlinDebug\n*F\n+ 1 AndroidIndirectPointerEvent.android.kt\nandroidx/compose/ui/input/indirect/AndroidIndirectPointerEvent_androidKt\n*L\n93#1:184\n108#1:188\n93#1:185,3\n108#1:189,3\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F = 5.0f


# direct methods
.method public static final a(Landroid/view/MotionEvent;ILandroid/view/MotionEvent;)Ls0/c;
    .locals 28
    .param p0    # Landroid/view/MotionEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/view/MotionEvent;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/ui/r;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v4, p0

    .line 3
    move-object/from16 v0, p2

    .line 5
    invoke-virtual {v4}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 8
    move-result v1

    .line 9
    const/4 v3, 0x1

    .line 10
    if-eq v1, v3, :cond_1

    .line 12
    const/4 v6, 0x6

    .line 13
    if-eq v1, v6, :cond_0

    .line 15
    const/4 v6, -0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v4}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 20
    move-result v6

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v6, 0x0

    .line 23
    :goto_0
    if-eqz v0, :cond_2

    .line 25
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 28
    move-result v7

    .line 29
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    move-result-object v7

    .line 33
    goto :goto_1

    .line 34
    :cond_2
    const/4 v7, 0x0

    .line 35
    :goto_1
    if-nez v7, :cond_3

    .line 37
    goto :goto_2

    .line 38
    :cond_3
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 41
    move-result v8

    .line 42
    if-eqz v8, :cond_7

    .line 44
    :goto_2
    if-nez v7, :cond_4

    .line 46
    goto :goto_3

    .line 47
    :cond_4
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 50
    move-result v8

    .line 51
    const/4 v9, 0x5

    .line 52
    if-eq v8, v9, :cond_7

    .line 54
    :goto_3
    if-nez v7, :cond_5

    .line 56
    goto :goto_4

    .line 57
    :cond_5
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 60
    move-result v7

    .line 61
    const/4 v8, 0x2

    .line 62
    if-ne v7, v8, :cond_6

    .line 64
    goto :goto_5

    .line 65
    :cond_6
    :goto_4
    const/4 v7, 0x0

    .line 66
    goto :goto_6

    .line 67
    :cond_7
    :goto_5
    move v7, v3

    .line 68
    :goto_6
    invoke-virtual {v4}, Landroid/view/MotionEvent;->getEventTime()J

    .line 71
    move-result-wide v11

    .line 72
    invoke-virtual {v4}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 75
    move-result v8

    .line 76
    move/from16 v23, v1

    .line 78
    new-instance v1, Ljava/util/ArrayList;

    .line 80
    invoke-direct {v1, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 83
    const/4 v9, 0x0

    .line 84
    :goto_7
    if-ge v9, v8, :cond_b

    .line 86
    invoke-virtual {v4, v9}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 89
    move-result v10

    .line 90
    int-to-long v13, v10

    .line 91
    invoke-virtual {v4, v9}, Landroid/view/MotionEvent;->getX(I)F

    .line 94
    move-result v15

    .line 95
    invoke-virtual {v4, v9}, Landroid/view/MotionEvent;->getY(I)F

    .line 98
    move-result v16

    .line 99
    invoke-static {v15}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 102
    move-result v15

    .line 103
    int-to-long v2, v15

    .line 104
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 107
    move-result v15

    .line 108
    move/from16 v24, v6

    .line 110
    int-to-long v5, v15

    .line 111
    const/16 v15, 0x20

    .line 113
    shl-long/2addr v2, v15

    .line 114
    const-wide v16, 0xffffffffL

    .line 119
    and-long v5, v5, v16

    .line 121
    or-long/2addr v2, v5

    .line 122
    move/from16 v5, v24

    .line 124
    move v6, v15

    .line 125
    if-eq v9, v5, :cond_8

    .line 127
    const/4 v15, 0x1

    .line 128
    goto :goto_8

    .line 129
    :cond_8
    const/4 v15, 0x0

    .line 130
    :goto_8
    if-eqz v0, :cond_9

    .line 132
    invoke-virtual {v0, v10}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 135
    move-result v10

    .line 136
    goto :goto_9

    .line 137
    :cond_9
    const/4 v10, -0x1

    .line 138
    :goto_9
    if-ltz v10, :cond_a

    .line 140
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 143
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getEventTime()J

    .line 146
    move-result-wide v18

    .line 147
    invoke-virtual {v0, v10}, Landroid/view/MotionEvent;->getX(I)F

    .line 150
    move-result v20

    .line 151
    invoke-virtual {v0, v10}, Landroid/view/MotionEvent;->getY(I)F

    .line 154
    move-result v10

    .line 155
    move/from16 v21, v6

    .line 157
    invoke-static/range {v20 .. v20}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 160
    move-result v6

    .line 161
    move-wide/from16 v24, v2

    .line 163
    int-to-long v2, v6

    .line 164
    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 167
    move-result v6

    .line 168
    move-wide/from16 v26, v2

    .line 170
    int-to-long v2, v6

    .line 171
    shl-long v20, v26, v21

    .line 173
    and-long v2, v2, v16

    .line 175
    or-long v2, v20, v2

    .line 177
    move/from16 v21, v7

    .line 179
    move-wide/from16 v17, v18

    .line 181
    move-wide/from16 v19, v2

    .line 183
    :goto_a
    move v2, v8

    .line 184
    goto :goto_b

    .line 185
    :cond_a
    move-wide/from16 v24, v2

    .line 187
    move-wide/from16 v17, v11

    .line 189
    move-wide/from16 v19, v24

    .line 191
    const/16 v21, 0x0

    .line 193
    goto :goto_a

    .line 194
    :goto_b
    new-instance v8, Ls0/f;

    .line 196
    invoke-virtual {v4, v9}, Landroid/view/MotionEvent;->getPressure(I)F

    .line 199
    move-result v16

    .line 200
    const/16 v22, 0x0

    .line 202
    move v3, v9

    .line 203
    move-wide v9, v13

    .line 204
    move-wide/from16 v13, v24

    .line 206
    invoke-direct/range {v8 .. v22}, Ls0/f;-><init>(JJJZFJJZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 209
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 212
    add-int/lit8 v9, v3, 0x1

    .line 214
    move v8, v2

    .line 215
    move v6, v5

    .line 216
    const/4 v3, 0x1

    .line 217
    goto/16 :goto_7

    .line 219
    :cond_b
    new-instance v0, Ls0/a;

    .line 221
    invoke-static/range {v23 .. v23}, Ls0/b;->c(I)I

    .line 224
    move-result v2

    .line 225
    const/4 v5, 0x0

    .line 226
    move/from16 v3, p1

    .line 228
    invoke-direct/range {v0 .. v5}, Ls0/a;-><init>(Ljava/util/List;IILandroid/view/MotionEvent;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 231
    return-object v0
.end method

.method public static b(Landroid/view/MotionEvent;ILandroid/view/MotionEvent;ILjava/lang/Object;)Ls0/c;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p3, 0x2

    .line 3
    if-eqz p4, :cond_0

    .line 5
    sget-object p1, Ls0/d;->b:Ls0/d$a;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Ls0/d;->a()I

    .line 13
    move-result p1

    .line 14
    :cond_0
    and-int/lit8 p3, p3, 0x4

    .line 16
    if-eqz p3, :cond_1

    .line 18
    const/4 p2, 0x0

    .line 19
    :cond_1
    invoke-static {p0, p1, p2}, Ls0/b;->a(Landroid/view/MotionEvent;ILandroid/view/MotionEvent;)Ls0/c;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static final c(I)I
    .locals 1

    .prologue
    .line 1
    if-eqz p0, :cond_2

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_1

    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_0

    .line 9
    const/4 v0, 0x5

    .line 10
    if-eq p0, v0, :cond_2

    .line 12
    const/4 v0, 0x6

    .line 13
    if-eq p0, v0, :cond_1

    .line 15
    sget-object p0, Ls0/e;->b:Ls0/e$a;

    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {}, Ls0/e;->d()I

    .line 23
    move-result p0

    .line 24
    return p0

    .line 25
    :cond_0
    sget-object p0, Ls0/e;->b:Ls0/e$a;

    .line 27
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Ls0/e;->a()I

    .line 33
    move-result p0

    .line 34
    return p0

    .line 35
    :cond_1
    sget-object p0, Ls0/e;->b:Ls0/e$a;

    .line 37
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    invoke-static {}, Ls0/e;->c()I

    .line 43
    move-result p0

    .line 44
    return p0

    .line 45
    :cond_2
    sget-object p0, Ls0/e;->b:Ls0/e$a;

    .line 47
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    invoke-static {}, Ls0/e;->b()I

    .line 53
    move-result p0

    .line 54
    return p0
.end method

.method public static final d(Ls0/c;)Landroid/view/MotionEvent;
    .locals 1
    .param p0    # Ls0/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.input.indirect.AndroidIndirectPointerEvent"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    check-cast p0, Ls0/a;

    .line 8
    invoke-virtual {p0}, Ls0/a;->d()Landroid/view/MotionEvent;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static final e(Landroid/view/MotionEvent;)I
    .locals 4
    .param p0    # Landroid/view/MotionEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/high16 v0, 0x200000

    .line 3
    invoke-virtual {p0, v0}, Landroid/view/InputEvent;->isFromSource(I)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_6

    .line 9
    invoke-virtual {p0}, Landroid/view/InputEvent;->getDevice()Landroid/view/InputDevice;

    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_5

    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-virtual {p0, v0}, Landroid/view/InputDevice;->getMotionRange(I)Landroid/view/InputDevice$MotionRange;

    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-virtual {p0, v1}, Landroid/view/InputDevice;->getMotionRange(I)Landroid/view/InputDevice$MotionRange;

    .line 24
    move-result-object p0

    .line 25
    if-eqz v0, :cond_0

    .line 27
    if-nez p0, :cond_0

    .line 29
    sget-object p0, Ls0/d;->b:Ls0/d$a;

    .line 31
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    invoke-static {}, Ls0/d;->b()I

    .line 37
    move-result p0

    .line 38
    return p0

    .line 39
    :cond_0
    if-eqz p0, :cond_1

    .line 41
    if-nez v0, :cond_1

    .line 43
    sget-object p0, Ls0/d;->b:Ls0/d$a;

    .line 45
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    invoke-static {}, Ls0/d;->c()I

    .line 51
    move-result p0

    .line 52
    return p0

    .line 53
    :cond_1
    if-eqz v0, :cond_5

    .line 55
    if-eqz p0, :cond_5

    .line 57
    invoke-virtual {v0}, Landroid/view/InputDevice$MotionRange;->getRange()F

    .line 60
    move-result v0

    .line 61
    invoke-virtual {p0}, Landroid/view/InputDevice$MotionRange;->getRange()F

    .line 64
    move-result p0

    .line 65
    cmpl-float v1, v0, p0

    .line 67
    const/high16 v2, 0x40a00000    # 5.0f

    .line 69
    const/4 v3, 0x0

    .line 70
    if-lez v1, :cond_3

    .line 72
    cmpg-float v1, p0, v3

    .line 74
    if-nez v1, :cond_2

    .line 76
    goto :goto_0

    .line 77
    :cond_2
    div-float v1, v0, p0

    .line 79
    cmpl-float v1, v1, v2

    .line 81
    if-ltz v1, :cond_3

    .line 83
    :goto_0
    sget-object p0, Ls0/d;->b:Ls0/d$a;

    .line 85
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    invoke-static {}, Ls0/d;->b()I

    .line 91
    move-result p0

    .line 92
    return p0

    .line 93
    :cond_3
    cmpl-float v1, p0, v0

    .line 95
    if-lez v1, :cond_5

    .line 97
    cmpg-float v1, v0, v3

    .line 99
    if-nez v1, :cond_4

    .line 101
    goto :goto_1

    .line 102
    :cond_4
    div-float/2addr p0, v0

    .line 103
    cmpl-float p0, p0, v2

    .line 105
    if-ltz p0, :cond_5

    .line 107
    :goto_1
    sget-object p0, Ls0/d;->b:Ls0/d$a;

    .line 109
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    invoke-static {}, Ls0/d;->c()I

    .line 115
    move-result p0

    .line 116
    return p0

    .line 117
    :cond_5
    sget-object p0, Ls0/d;->b:Ls0/d$a;

    .line 119
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    invoke-static {}, Ls0/d;->a()I

    .line 125
    move-result p0

    .line 126
    return p0

    .line 127
    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 129
    const-string v0, "MotionEvent must be a touch navigation source"

    .line 131
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 134
    throw p0
.end method
