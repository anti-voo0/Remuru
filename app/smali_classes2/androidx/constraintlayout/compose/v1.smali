.class public final Landroidx/constraintlayout/compose/v1;
.super Ljava/lang/Object;
.source "MotionCarousel.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMotionCarousel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionCarousel.kt\nandroidx/constraintlayout/compose/MotionCarouselKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,373:1\n1225#2,6:374\n1225#2,6:380\n1225#2,6:386\n1225#2,6:392\n1225#2,6:398\n1225#2,6:404\n1225#2,6:410\n1225#2,6:429\n1225#2,6:492\n249#3:416\n245#3,12:417\n257#3,2:435\n262#3:438\n279#3,10:439\n278#3:449\n290#3:450\n1#4:437\n149#5:451\n149#5:452\n71#6:453\n69#6,5:454\n74#6:487\n78#6:491\n79#7,6:459\n86#7,4:474\n90#7,2:484\n94#7:490\n368#8,9:465\n377#8:486\n378#8,2:488\n4034#9,6:478\n79#10:498\n112#10,2:499\n81#11:501\n107#11,2:502\n78#12:504\n111#12,2:505\n*S KotlinDebug\n*F\n+ 1 MotionCarousel.kt\nandroidx/constraintlayout/compose/MotionCarouselKt\n*L\n156#1:374,6\n160#1:380,6\n163#1:386,6\n178#1:392,6\n194#1:398,6\n205#1:404,6\n231#1:410,6\n216#1:429,6\n310#1:492,6\n216#1:416\n216#1:417,12\n216#1:435,2\n216#1:438\n216#1:439,10\n216#1:449\n216#1:450\n216#1:437\n257#1:451\n258#1:452\n260#1:453\n260#1:454,5\n260#1:487\n260#1:491\n260#1:459,6\n260#1:474,4\n260#1:484,2\n260#1:490\n260#1:465,9\n260#1:486\n260#1:488,2\n260#1:478,6\n156#1:498\n156#1:499,2\n160#1:501\n160#1:502,2\n163#1:504\n163#1:505,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001ah\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00052\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r0\u000b\u00a2\u0006\u0002\u0008\u000eH\u0007\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001a:\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\t2\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\r0\u0014\u00a2\u0006\u0002\u0008\u0015H\u0007\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001aR\u0010 \u001a\u00020\r\"\u0004\u0008\u0000\u0010\u0019*\u00020\u000c2\u000c\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001a2(\u0008\u0004\u0010\u001f\u001a\"\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008\u001c\u0012\u0008\u0008\u001d\u0012\u0004\u0008\u0008(\u001e\u0012\u0004\u0012\u00020\r0\u000b\u00a2\u0006\u0002\u0008\u0015H\u0086\u0008\u00a2\u0006\u0004\u0008 \u0010!\u001aq\u0010\'\u001a\u00020\r\"\u0004\u0008\u0000\u0010\u0019*\u00020\u000c2\u000c\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001a2G\u0008\u0004\u0010\u001f\u001aA\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008\u001c\u0012\u0008\u0008\u001d\u0012\u0004\u0008\u0008(\u001e\u0012\u001d\u0012\u001b\u0012\u0008\u0012\u00060$R\u00020%0#\u00a2\u0006\u000c\u0008\u001c\u0012\u0008\u0008\u001d\u0012\u0004\u0008\u0008(&\u0012\u0004\u0012\u00020\r0\"\u00a2\u0006\u0002\u0008\u0015H\u0086\u0008\u00a2\u0006\u0004\u0008\'\u0010(\u001a.\u0010*\u001a\u0008\u0012\u0004\u0012\u00020)0#2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r0\u000b\u00a2\u0006\u0002\u0008\u000eH\u0003\u00a2\u0006\u0004\u0008*\u0010+\u00a8\u00061\u00b2\u0006\u000e\u0010-\u001a\u00020,8\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010/\u001a\u00020.8\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u00100\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/i2;",
        "motionScene",
        "",
        "initialSlotIndex",
        "numSlots",
        "",
        "backwardTransition",
        "forwardTransition",
        "slotPrefix",
        "",
        "showSlots",
        "Lkotlin/Function1;",
        "Landroidx/constraintlayout/compose/w1;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "content",
        "b",
        "(Landroidx/constraintlayout/compose/i2;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V",
        "i",
        "showSlot",
        "Lkotlin/Function0;",
        "Landroidx/compose/runtime/q;",
        "function",
        "a",
        "(ILjava/lang/String;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
        "T",
        "",
        "items",
        "Lkotlin/ParameterName;",
        "name",
        "item",
        "itemContent",
        "l",
        "(Landroidx/constraintlayout/compose/w1;Ljava/util/List;Lkotlin/jvm/functions/Function3;)V",
        "Lkotlin/Function2;",
        "Landroidx/compose/runtime/d9;",
        "Landroidx/constraintlayout/compose/e2$b;",
        "Landroidx/constraintlayout/compose/e2;",
        "properties",
        "m",
        "(Landroidx/constraintlayout/compose/w1;Ljava/util/List;Lkotlin/jvm/functions/Function4;)V",
        "Landroidx/constraintlayout/compose/a2;",
        "n",
        "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;",
        "",
        "componentWidth",
        "Landroidx/constraintlayout/compose/j;",
        "state",
        "currentIndex",
        "constraintlayout-compose_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nMotionCarousel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionCarousel.kt\nandroidx/constraintlayout/compose/MotionCarouselKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,373:1\n1225#2,6:374\n1225#2,6:380\n1225#2,6:386\n1225#2,6:392\n1225#2,6:398\n1225#2,6:404\n1225#2,6:410\n1225#2,6:429\n1225#2,6:492\n249#3:416\n245#3,12:417\n257#3,2:435\n262#3:438\n279#3,10:439\n278#3:449\n290#3:450\n1#4:437\n149#5:451\n149#5:452\n71#6:453\n69#6,5:454\n74#6:487\n78#6:491\n79#7,6:459\n86#7,4:474\n90#7,2:484\n94#7:490\n368#8,9:465\n377#8:486\n378#8,2:488\n4034#9,6:478\n79#10:498\n112#10,2:499\n81#11:501\n107#11,2:502\n78#12:504\n111#12,2:505\n*S KotlinDebug\n*F\n+ 1 MotionCarousel.kt\nandroidx/constraintlayout/compose/MotionCarouselKt\n*L\n156#1:374,6\n160#1:380,6\n163#1:386,6\n178#1:392,6\n194#1:398,6\n205#1:404,6\n231#1:410,6\n216#1:429,6\n310#1:492,6\n216#1:416\n216#1:417,12\n216#1:435,2\n216#1:438\n216#1:439,10\n216#1:449\n216#1:450\n216#1:437\n257#1:451\n258#1:452\n260#1:453\n260#1:454,5\n260#1:487\n260#1:491\n260#1:459,6\n260#1:474,4\n260#1:484,2\n260#1:490\n260#1:465,9\n260#1:486\n260#1:488,2\n260#1:478,6\n156#1:498\n156#1:499,2\n160#1:501\n160#1:502,2\n163#1:504\n163#1:505,2\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(ILjava/lang/String;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 9
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            "Z",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0x7573b043

    .line 4
    invoke-interface {p4, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p4

    .line 8
    and-int/lit8 v1, p5, 0x6

    .line 10
    const/4 v2, 0x2

    .line 11
    if-nez v1, :cond_1

    .line 13
    invoke-interface {p4, p0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    const/4 v1, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v1, v2

    .line 22
    :goto_0
    or-int/2addr v1, p5

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v1, p5

    .line 25
    :goto_1
    and-int/lit8 v3, p5, 0x30

    .line 27
    if-nez v3, :cond_3

    .line 29
    invoke-interface {p4, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_2

    .line 35
    const/16 v3, 0x20

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    const/16 v3, 0x10

    .line 40
    :goto_2
    or-int/2addr v1, v3

    .line 41
    :cond_3
    and-int/lit16 v3, p5, 0x180

    .line 43
    if-nez v3, :cond_5

    .line 45
    invoke-interface {p4, p2}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_4

    .line 51
    const/16 v3, 0x100

    .line 53
    goto :goto_3

    .line 54
    :cond_4
    const/16 v3, 0x80

    .line 56
    :goto_3
    or-int/2addr v1, v3

    .line 57
    :cond_5
    and-int/lit16 v3, p5, 0xc00

    .line 59
    if-nez v3, :cond_7

    .line 61
    invoke-interface {p4, p3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_6

    .line 67
    const/16 v3, 0x800

    .line 69
    goto :goto_4

    .line 70
    :cond_6
    const/16 v3, 0x400

    .line 72
    :goto_4
    or-int/2addr v1, v3

    .line 73
    :cond_7
    and-int/lit16 v3, v1, 0x493

    .line 75
    const/16 v4, 0x492

    .line 77
    if-ne v3, v4, :cond_9

    .line 79
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->n()Z

    .line 82
    move-result v3

    .line 83
    if-nez v3, :cond_8

    .line 85
    goto :goto_5

    .line 86
    :cond_8
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->E()V

    .line 89
    goto/16 :goto_7

    .line 91
    :cond_9
    :goto_5
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 94
    move-result v3

    .line 95
    if-eqz v3, :cond_a

    .line 97
    const/4 v3, -0x1

    .line 98
    const-string v4, "androidx.constraintlayout.compose.ItemHolder (MotionCarousel.kt:250)"

    .line 100
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 103
    :cond_a
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 105
    new-instance v3, Ljava/lang/StringBuilder;

    .line 107
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 110
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 116
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    move-result-object v3

    .line 120
    const/4 v4, 0x0

    .line 121
    invoke-static {v0, v3, v4, v2, v4}, Landroidx/constraintlayout/compose/y;->d(Landroidx/compose/ui/g0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 124
    move-result-object v0

    .line 125
    const/4 v3, 0x0

    .line 126
    if-eqz p2, :cond_b

    .line 128
    const/16 v5, 0x14

    .line 130
    int-to-float v5, v5

    .line 131
    invoke-static {v5}, Landroidx/compose/foundation/shape/o;->h(F)Landroidx/compose/foundation/shape/n;

    .line 134
    move-result-object v6

    .line 135
    invoke-static {v0, v6}, Landroidx/compose/ui/draw/l;->a(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 138
    move-result-object v0

    .line 139
    int-to-float v2, v2

    .line 140
    const/16 v6, 0x3c

    .line 142
    invoke-static {v3, v3, v3, v6}, Landroidx/compose/ui/graphics/j2;->c(IIII)J

    .line 145
    move-result-wide v6

    .line 146
    invoke-static {v5}, Landroidx/compose/foundation/shape/o;->h(F)Landroidx/compose/foundation/shape/n;

    .line 149
    move-result-object v5

    .line 150
    invoke-static {v0, v2, v6, v7, v5}, Landroidx/compose/foundation/c1;->i(Landroidx/compose/ui/g0;FJLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 153
    move-result-object v0

    .line 154
    :cond_b
    sget-object v2, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 156
    invoke-virtual {v2}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 159
    move-result-object v2

    .line 160
    invoke-static {v2, v3}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 163
    move-result-object v2

    .line 164
    invoke-static {p4, v3}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 167
    move-result v3

    .line 168
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 171
    move-result-object v5

    .line 172
    invoke-static {p4, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 175
    move-result-object v0

    .line 176
    sget-object v6, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 178
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 181
    move-result-object v7

    .line 182
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 185
    move-result-object v8

    .line 186
    if-eqz v8, :cond_11

    .line 188
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->A()V

    .line 191
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->Y()Z

    .line 194
    move-result v4

    .line 195
    if-eqz v4, :cond_c

    .line 197
    invoke-interface {p4, v7}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 200
    goto :goto_6

    .line 201
    :cond_c
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->v()V

    .line 204
    :goto_6
    invoke-static {v6, p4, v2, p4, v5}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 207
    move-result-object v2

    .line 208
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->Y()Z

    .line 211
    move-result v4

    .line 212
    if-nez v4, :cond_d

    .line 214
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 217
    move-result-object v4

    .line 218
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 221
    move-result-object v5

    .line 222
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 225
    move-result v4

    .line 226
    if-nez v4, :cond_e

    .line 228
    :cond_d
    invoke-static {v3, p4, v3, v2}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 231
    :cond_e
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 234
    move-result-object v2

    .line 235
    invoke-static {p4, v0, v2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 238
    shr-int/lit8 v0, v1, 0x9

    .line 240
    and-int/lit8 v0, v0, 0xe

    .line 242
    invoke-static {v0, p3, p4}, Landroidx/compose/foundation/r0;->a(ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;)Z

    .line 245
    move-result v0

    .line 246
    if-eqz v0, :cond_f

    .line 248
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 251
    :cond_f
    :goto_7
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 254
    move-result-object p4

    .line 255
    if-eqz p4, :cond_10

    .line 257
    new-instance v0, Landroidx/constraintlayout/compose/v1$a;

    .line 259
    move v1, p0

    .line 260
    move-object v2, p1

    .line 261
    move v3, p2

    .line 262
    move-object v4, p3

    .line 263
    move v5, p5

    .line 264
    invoke-direct/range {v0 .. v5}, Landroidx/constraintlayout/compose/v1$a;-><init>(ILjava/lang/String;ZLkotlin/jvm/functions/Function2;I)V

    .line 267
    check-cast p4, Landroidx/compose/runtime/m6;

    .line 269
    invoke-virtual {p4, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 272
    :cond_10
    return-void

    .line 273
    :cond_11
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 276
    throw v4
.end method

.method public static final b(Landroidx/constraintlayout/compose/i2;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
    .locals 33
    .param p0    # Landroidx/constraintlayout/compose/i2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/constraintlayout/compose/i2;",
            "II",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/constraintlayout/compose/w1;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v8, p7

    .line 3
    move/from16 v9, p9

    .line 5
    move/from16 v10, p10

    .line 7
    const v0, -0x3dc00740

    .line 10
    move-object/from16 v1, p8

    .line 12
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v4

    .line 16
    and-int/lit8 v1, v10, 0x1

    .line 18
    if-eqz v1, :cond_0

    .line 20
    or-int/lit8 v1, v9, 0x6

    .line 22
    move-object/from16 v11, p0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    and-int/lit8 v1, v9, 0x6

    .line 27
    move-object/from16 v11, p0

    .line 29
    if-nez v1, :cond_2

    .line 31
    invoke-interface {v4, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_1

    .line 37
    const/4 v1, 0x4

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 v1, 0x2

    .line 40
    :goto_0
    or-int/2addr v1, v9

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    move v1, v9

    .line 43
    :goto_1
    and-int/lit8 v2, v10, 0x2

    .line 45
    if-eqz v2, :cond_3

    .line 47
    or-int/lit8 v1, v1, 0x30

    .line 49
    move/from16 v12, p1

    .line 51
    goto :goto_3

    .line 52
    :cond_3
    and-int/lit8 v2, v9, 0x30

    .line 54
    move/from16 v12, p1

    .line 56
    if-nez v2, :cond_5

    .line 58
    invoke-interface {v4, v12}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_4

    .line 64
    const/16 v2, 0x20

    .line 66
    goto :goto_2

    .line 67
    :cond_4
    const/16 v2, 0x10

    .line 69
    :goto_2
    or-int/2addr v1, v2

    .line 70
    :cond_5
    :goto_3
    and-int/lit8 v2, v10, 0x4

    .line 72
    if-eqz v2, :cond_6

    .line 74
    or-int/lit16 v1, v1, 0x180

    .line 76
    move/from16 v13, p2

    .line 78
    goto :goto_5

    .line 79
    :cond_6
    and-int/lit16 v2, v9, 0x180

    .line 81
    move/from16 v13, p2

    .line 83
    if-nez v2, :cond_8

    .line 85
    invoke-interface {v4, v13}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 88
    move-result v2

    .line 89
    if-eqz v2, :cond_7

    .line 91
    const/16 v2, 0x100

    .line 93
    goto :goto_4

    .line 94
    :cond_7
    const/16 v2, 0x80

    .line 96
    :goto_4
    or-int/2addr v1, v2

    .line 97
    :cond_8
    :goto_5
    and-int/lit8 v2, v10, 0x8

    .line 99
    if-eqz v2, :cond_a

    .line 101
    or-int/lit16 v1, v1, 0xc00

    .line 103
    :cond_9
    move-object/from16 v3, p3

    .line 105
    goto :goto_7

    .line 106
    :cond_a
    and-int/lit16 v3, v9, 0xc00

    .line 108
    if-nez v3, :cond_9

    .line 110
    move-object/from16 v3, p3

    .line 112
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 115
    move-result v5

    .line 116
    if-eqz v5, :cond_b

    .line 118
    const/16 v5, 0x800

    .line 120
    goto :goto_6

    .line 121
    :cond_b
    const/16 v5, 0x400

    .line 123
    :goto_6
    or-int/2addr v1, v5

    .line 124
    :goto_7
    and-int/lit8 v5, v10, 0x10

    .line 126
    if-eqz v5, :cond_d

    .line 128
    or-int/lit16 v1, v1, 0x6000

    .line 130
    :cond_c
    move-object/from16 v6, p4

    .line 132
    goto :goto_9

    .line 133
    :cond_d
    and-int/lit16 v6, v9, 0x6000

    .line 135
    if-nez v6, :cond_c

    .line 137
    move-object/from16 v6, p4

    .line 139
    invoke-interface {v4, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 142
    move-result v14

    .line 143
    if-eqz v14, :cond_e

    .line 145
    const/16 v14, 0x4000

    .line 147
    goto :goto_8

    .line 148
    :cond_e
    const/16 v14, 0x2000

    .line 150
    :goto_8
    or-int/2addr v1, v14

    .line 151
    :goto_9
    and-int/lit8 v14, v10, 0x20

    .line 153
    const/high16 v15, 0x30000

    .line 155
    if-eqz v14, :cond_10

    .line 157
    or-int/2addr v1, v15

    .line 158
    :cond_f
    move-object/from16 v15, p5

    .line 160
    goto :goto_b

    .line 161
    :cond_10
    and-int/2addr v15, v9

    .line 162
    if-nez v15, :cond_f

    .line 164
    move-object/from16 v15, p5

    .line 166
    invoke-interface {v4, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 169
    move-result v16

    .line 170
    if-eqz v16, :cond_11

    .line 172
    const/high16 v16, 0x20000

    .line 174
    goto :goto_a

    .line 175
    :cond_11
    const/high16 v16, 0x10000

    .line 177
    :goto_a
    or-int v1, v1, v16

    .line 179
    :goto_b
    and-int/lit8 v16, v10, 0x40

    .line 181
    const/high16 v17, 0x180000

    .line 183
    if-eqz v16, :cond_12

    .line 185
    or-int v1, v1, v17

    .line 187
    move/from16 v7, p6

    .line 189
    goto :goto_d

    .line 190
    :cond_12
    and-int v17, v9, v17

    .line 192
    move/from16 v7, p6

    .line 194
    if-nez v17, :cond_14

    .line 196
    invoke-interface {v4, v7}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 199
    move-result v17

    .line 200
    if-eqz v17, :cond_13

    .line 202
    const/high16 v17, 0x100000

    .line 204
    goto :goto_c

    .line 205
    :cond_13
    const/high16 v17, 0x80000

    .line 207
    :goto_c
    or-int v1, v1, v17

    .line 209
    :cond_14
    :goto_d
    and-int/lit16 v0, v10, 0x80

    .line 211
    const/high16 v18, 0xc00000

    .line 213
    if-eqz v0, :cond_16

    .line 215
    or-int v1, v1, v18

    .line 217
    :cond_15
    :goto_e
    move v0, v1

    .line 218
    goto :goto_10

    .line 219
    :cond_16
    and-int v0, v9, v18

    .line 221
    if-nez v0, :cond_15

    .line 223
    invoke-interface {v4, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 226
    move-result v0

    .line 227
    if-eqz v0, :cond_17

    .line 229
    const/high16 v0, 0x800000

    .line 231
    goto :goto_f

    .line 232
    :cond_17
    const/high16 v0, 0x400000

    .line 234
    :goto_f
    or-int/2addr v1, v0

    .line 235
    goto :goto_e

    .line 236
    :goto_10
    const v1, 0x492493

    .line 239
    and-int/2addr v1, v0

    .line 240
    move/from16 v18, v2

    .line 242
    const v2, 0x492492

    .line 245
    if-ne v1, v2, :cond_19

    .line 247
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->n()Z

    .line 250
    move-result v1

    .line 251
    if-nez v1, :cond_18

    .line 253
    goto :goto_11

    .line 254
    :cond_18
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->E()V

    .line 257
    move-object v5, v6

    .line 258
    move v0, v7

    .line 259
    move-object v6, v15

    .line 260
    move-object v7, v3

    .line 261
    goto/16 :goto_1c

    .line 263
    :cond_19
    :goto_11
    if-eqz v18, :cond_1a

    .line 265
    const-string v1, "backward"

    .line 267
    goto :goto_12

    .line 268
    :cond_1a
    move-object v1, v3

    .line 269
    :goto_12
    if-eqz v5, :cond_1b

    .line 271
    const-string v2, "forward"

    .line 273
    move-object v6, v2

    .line 274
    :cond_1b
    if-eqz v14, :cond_1c

    .line 276
    const-string v2, "slot"

    .line 278
    move-object/from16 v19, v2

    .line 280
    goto :goto_13

    .line 281
    :cond_1c
    move-object/from16 v19, v15

    .line 283
    :goto_13
    if-eqz v16, :cond_1d

    .line 285
    const/16 v20, 0x0

    .line 287
    goto :goto_14

    .line 288
    :cond_1d
    move/from16 v20, v7

    .line 290
    :goto_14
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 293
    move-result v2

    .line 294
    const/4 v7, -0x1

    .line 295
    if-eqz v2, :cond_1e

    .line 297
    const-string v2, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)"

    .line 299
    const v3, -0x3dc00740

    .line 302
    invoke-static {v3, v0, v7, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 305
    :cond_1e
    shr-int/lit8 v2, v0, 0x15

    .line 307
    and-int/lit8 v2, v2, 0xe

    .line 309
    invoke-static {v8, v4, v2}, Landroidx/constraintlayout/compose/v1;->n(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 312
    move-result-object v15

    .line 313
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 316
    move-result-object v2

    .line 317
    sget-object v16, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 319
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 322
    move-result-object v3

    .line 323
    if-ne v2, v3, :cond_1f

    .line 325
    const/high16 v2, 0x447a0000    # 1000.0f

    .line 327
    invoke-static {v2}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    .line 330
    move-result-object v2

    .line 331
    invoke-interface {v4, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 334
    :cond_1f
    check-cast v2, Landroidx/compose/runtime/b5;

    .line 336
    move-object v3, v2

    .line 337
    const/4 v2, 0x0

    .line 338
    move-object v5, v3

    .line 339
    const/4 v3, 0x0

    .line 340
    const-string v24, "start"

    .line 342
    move-object/from16 v17, v5

    .line 344
    const/4 v5, 0x6

    .line 345
    move-object/from16 v18, v6

    .line 347
    const/4 v6, 0x6

    .line 348
    move-object v7, v1

    .line 349
    move-object/from16 p4, v17

    .line 351
    move-object/from16 v1, v24

    .line 353
    move/from16 v17, v0

    .line 355
    move-object/from16 v0, v18

    .line 357
    invoke-static/range {v1 .. v6}, Landroidx/constraintlayout/compose/carousel/a;->j(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/constraintlayout/compose/carousel/b;

    .line 360
    move-result-object v2

    .line 361
    invoke-virtual {v2}, Landroidx/constraintlayout/compose/carousel/b;->u()Landroidx/compose/runtime/d2;

    .line 364
    move-result-object v3

    .line 365
    invoke-interface {v3}, Landroidx/compose/runtime/d2;->d()F

    .line 368
    move-result v3

    .line 369
    invoke-interface/range {p4 .. p4}, Landroidx/compose/runtime/d2;->d()F

    .line 372
    move-result v5

    .line 373
    div-float/2addr v3, v5

    .line 374
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 377
    move-result-object v5

    .line 378
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 381
    move-result-object v6

    .line 382
    const/16 p5, 0x0

    .line 384
    const/4 v14, 0x0

    .line 385
    if-ne v5, v6, :cond_20

    .line 387
    new-instance v21, Landroidx/constraintlayout/compose/j;

    .line 389
    sget-object v22, Landroidx/constraintlayout/compose/u1;->FORWARD:Landroidx/constraintlayout/compose/u1;

    .line 391
    const/16 v23, 0x0

    .line 393
    const/16 v24, 0x0

    .line 395
    const/16 v25, 0x0

    .line 397
    const/16 v26, 0x0

    .line 399
    invoke-direct/range {v21 .. v26}, Landroidx/constraintlayout/compose/j;-><init>(Landroidx/constraintlayout/compose/u1;IIZZ)V

    .line 402
    move-object/from16 v6, v21

    .line 404
    const/4 v5, 0x2

    .line 405
    invoke-static {v6, v14, v5, v14}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 408
    move-result-object v6

    .line 409
    invoke-interface {v4, v6}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 412
    move-object v5, v6

    .line 413
    :cond_20
    move-object/from16 v25, v5

    .line 415
    check-cast v25, Landroidx/compose/runtime/e5;

    .line 417
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 420
    move-result-object v5

    .line 421
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 424
    move-result-object v6

    .line 425
    if-ne v5, v6, :cond_21

    .line 427
    invoke-static/range {p5 .. p5}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    .line 430
    move-result-object v5

    .line 431
    invoke-interface {v4, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 434
    :cond_21
    check-cast v5, Landroidx/compose/runtime/c5;

    .line 436
    invoke-interface {v5}, Landroidx/compose/runtime/b3;->h()I

    .line 439
    move-result v6

    .line 440
    const/16 p6, 0x1

    .line 442
    const/16 v18, 0x0

    .line 444
    const-string v14, "next"

    .line 446
    move/from16 v21, v3

    .line 448
    const-string v3, "previous"

    .line 450
    if-nez v6, :cond_22

    .line 452
    invoke-static/range {v18 .. v18}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 455
    move-result-object v6

    .line 456
    new-instance v8, Lkotlin/Pair;

    .line 458
    invoke-direct {v8, v6, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 461
    invoke-interface/range {p4 .. p4}, Landroidx/compose/runtime/d2;->d()F

    .line 464
    move-result v6

    .line 465
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 468
    move-result-object v6

    .line 469
    new-instance v9, Lkotlin/Pair;

    .line 471
    invoke-direct {v9, v6, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 474
    filled-new-array {v8, v9}, [Lkotlin/Pair;

    .line 477
    move-result-object v6

    .line 478
    invoke-static {v6}, Lkotlin/collections/MapsKt;->W([Lkotlin/Pair;)Ljava/util/Map;

    .line 481
    move-result-object v6

    .line 482
    :goto_15
    move-object/from16 v24, v1

    .line 484
    goto :goto_16

    .line 485
    :cond_22
    invoke-interface {v5}, Landroidx/compose/runtime/b3;->h()I

    .line 488
    move-result v6

    .line 489
    invoke-interface {v15}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 492
    move-result-object v8

    .line 493
    check-cast v8, Landroidx/constraintlayout/compose/a2;

    .line 495
    invoke-interface {v8}, Landroidx/constraintlayout/compose/a2;->count()I

    .line 498
    move-result v8

    .line 499
    add-int/lit8 v8, v8, -0x1

    .line 501
    if-ne v6, v8, :cond_23

    .line 503
    invoke-interface/range {p4 .. p4}, Landroidx/compose/runtime/d2;->d()F

    .line 506
    move-result v6

    .line 507
    neg-float v6, v6

    .line 508
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 511
    move-result-object v6

    .line 512
    new-instance v8, Lkotlin/Pair;

    .line 514
    invoke-direct {v8, v6, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 517
    invoke-static/range {v18 .. v18}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 520
    move-result-object v6

    .line 521
    new-instance v9, Lkotlin/Pair;

    .line 523
    invoke-direct {v9, v6, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 526
    filled-new-array {v8, v9}, [Lkotlin/Pair;

    .line 529
    move-result-object v6

    .line 530
    invoke-static {v6}, Lkotlin/collections/MapsKt;->W([Lkotlin/Pair;)Ljava/util/Map;

    .line 533
    move-result-object v6

    .line 534
    goto :goto_15

    .line 535
    :cond_23
    invoke-interface/range {p4 .. p4}, Landroidx/compose/runtime/d2;->d()F

    .line 538
    move-result v6

    .line 539
    neg-float v6, v6

    .line 540
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 543
    move-result-object v6

    .line 544
    new-instance v8, Lkotlin/Pair;

    .line 546
    invoke-direct {v8, v6, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 549
    invoke-static/range {v18 .. v18}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 552
    move-result-object v6

    .line 553
    new-instance v9, Lkotlin/Pair;

    .line 555
    invoke-direct {v9, v6, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 558
    invoke-interface/range {p4 .. p4}, Landroidx/compose/runtime/d2;->d()F

    .line 561
    move-result v6

    .line 562
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 565
    move-result-object v6

    .line 566
    move-object/from16 v24, v1

    .line 568
    new-instance v1, Lkotlin/Pair;

    .line 570
    invoke-direct {v1, v6, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 573
    filled-new-array {v8, v9, v1}, [Lkotlin/Pair;

    .line 576
    move-result-object v1

    .line 577
    invoke-static {v1}, Lkotlin/collections/MapsKt;->W([Lkotlin/Pair;)Ljava/util/Map;

    .line 580
    move-result-object v6

    .line 581
    :goto_16
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 584
    move-result-object v1

    .line 585
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 588
    move-result-object v8

    .line 589
    if-ne v1, v8, :cond_24

    .line 591
    const/4 v8, 0x2

    .line 592
    const/4 v9, 0x0

    .line 593
    invoke-static {v0, v9, v8, v9}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 596
    move-result-object v1

    .line 597
    invoke-interface {v4, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 600
    :cond_24
    check-cast v1, Landroidx/compose/runtime/e5;

    .line 602
    cmpg-float v8, v21, v18

    .line 604
    if-gez v8, :cond_25

    .line 606
    invoke-interface/range {v25 .. v25}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 609
    move-result-object v8

    .line 610
    check-cast v8, Landroidx/constraintlayout/compose/j;

    .line 612
    invoke-virtual {v8}, Landroidx/constraintlayout/compose/j;->j()I

    .line 615
    move-result v8

    .line 616
    if-lez v8, :cond_25

    .line 618
    invoke-interface/range {v25 .. v25}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 621
    move-result-object v8

    .line 622
    check-cast v8, Landroidx/constraintlayout/compose/j;

    .line 624
    sget-object v9, Landroidx/constraintlayout/compose/u1;->BACKWARD:Landroidx/constraintlayout/compose/u1;

    .line 626
    invoke-virtual {v8, v9}, Landroidx/constraintlayout/compose/j;->n(Landroidx/constraintlayout/compose/u1;)V

    .line 629
    invoke-interface {v1, v7}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 632
    const/4 v8, -0x1

    .line 633
    int-to-float v8, v8

    .line 634
    mul-float v8, v8, v21

    .line 636
    goto :goto_17

    .line 637
    :cond_25
    invoke-interface/range {v25 .. v25}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 640
    move-result-object v8

    .line 641
    check-cast v8, Landroidx/constraintlayout/compose/j;

    .line 643
    sget-object v9, Landroidx/constraintlayout/compose/u1;->FORWARD:Landroidx/constraintlayout/compose/u1;

    .line 645
    invoke-virtual {v8, v9}, Landroidx/constraintlayout/compose/j;->n(Landroidx/constraintlayout/compose/u1;)V

    .line 648
    invoke-interface {v1, v0}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 651
    move/from16 v8, v21

    .line 653
    :goto_17
    const v9, 0x4543ab46

    .line 656
    invoke-interface {v4, v9}, Landroidx/compose/runtime/h0;->N(I)V

    .line 659
    invoke-virtual {v2}, Landroidx/constraintlayout/compose/carousel/b;->B()Z

    .line 662
    move-result v9

    .line 663
    if-nez v9, :cond_2c

    .line 665
    invoke-interface/range {v25 .. v25}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 668
    move-result-object v9

    .line 669
    check-cast v9, Landroidx/constraintlayout/compose/j;

    .line 671
    invoke-virtual {v9}, Landroidx/constraintlayout/compose/j;->i()Landroidx/constraintlayout/compose/u1;

    .line 674
    move-result-object v9

    .line 675
    move-object/from16 p3, v0

    .line 677
    sget-object v0, Landroidx/constraintlayout/compose/u1;->FORWARD:Landroidx/constraintlayout/compose/u1;

    .line 679
    move-object/from16 p8, v1

    .line 681
    const/4 v1, 0x6

    .line 682
    if-ne v9, v0, :cond_28

    .line 684
    invoke-virtual {v2}, Landroidx/constraintlayout/compose/carousel/b;->p()Ljava/lang/Object;

    .line 687
    move-result-object v0

    .line 688
    check-cast v0, Ljava/lang/String;

    .line 690
    invoke-virtual {v0, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 693
    move-result v0

    .line 694
    if-eqz v0, :cond_28

    .line 696
    const v0, 0x633476dd

    .line 699
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 702
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 704
    invoke-interface {v4, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 707
    move-result v3

    .line 708
    invoke-interface {v4, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 711
    move-result v9

    .line 712
    or-int/2addr v3, v9

    .line 713
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 716
    move-result-object v9

    .line 717
    if-nez v3, :cond_27

    .line 719
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 722
    move-result-object v3

    .line 723
    if-ne v9, v3, :cond_26

    .line 725
    goto :goto_18

    .line 726
    :cond_26
    move/from16 v14, v18

    .line 728
    move-object/from16 v18, v15

    .line 730
    move v15, v14

    .line 731
    move-object/from16 v14, v25

    .line 733
    goto :goto_19

    .line 734
    :cond_27
    :goto_18
    new-instance v21, Landroidx/constraintlayout/compose/v1$c;

    .line 736
    const/16 v26, 0x0

    .line 738
    move-object/from16 v23, v2

    .line 740
    move-object/from16 v22, v15

    .line 742
    invoke-direct/range {v21 .. v26}, Landroidx/constraintlayout/compose/v1$c;-><init>(Landroidx/compose/runtime/d9;Landroidx/constraintlayout/compose/carousel/b;Ljava/lang/String;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V

    .line 745
    move/from16 v15, v18

    .line 747
    move-object/from16 v9, v21

    .line 749
    move-object/from16 v18, v22

    .line 751
    move-object/from16 v14, v25

    .line 753
    invoke-interface {v4, v9}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 756
    :goto_19
    check-cast v9, Lkotlin/jvm/functions/Function2;

    .line 758
    invoke-static {v0, v9, v4, v1}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 761
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 764
    goto :goto_1a

    .line 765
    :cond_28
    move/from16 v0, v18

    .line 767
    move-object/from16 v18, v15

    .line 769
    move v15, v0

    .line 770
    move-object/from16 v0, v24

    .line 772
    move-object/from16 v14, v25

    .line 774
    invoke-interface {v14}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 777
    move-result-object v9

    .line 778
    check-cast v9, Landroidx/constraintlayout/compose/j;

    .line 780
    invoke-virtual {v9}, Landroidx/constraintlayout/compose/j;->i()Landroidx/constraintlayout/compose/u1;

    .line 783
    move-result-object v9

    .line 784
    sget-object v15, Landroidx/constraintlayout/compose/u1;->BACKWARD:Landroidx/constraintlayout/compose/u1;

    .line 786
    if-ne v9, v15, :cond_2b

    .line 788
    invoke-virtual {v2}, Landroidx/constraintlayout/compose/carousel/b;->p()Ljava/lang/Object;

    .line 791
    move-result-object v9

    .line 792
    check-cast v9, Ljava/lang/String;

    .line 794
    invoke-virtual {v9, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 797
    move-result v3

    .line 798
    if-eqz v3, :cond_2b

    .line 800
    const v3, 0x633b78de

    .line 803
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 806
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 808
    invoke-interface {v4, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 811
    move-result v9

    .line 812
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 815
    move-result-object v15

    .line 816
    if-nez v9, :cond_29

    .line 818
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 821
    move-result-object v9

    .line 822
    if-ne v15, v9, :cond_2a

    .line 824
    :cond_29
    new-instance v15, Landroidx/constraintlayout/compose/v1$d;

    .line 826
    const/4 v9, 0x0

    .line 827
    invoke-direct {v15, v2, v0, v14, v9}, Landroidx/constraintlayout/compose/v1$d;-><init>(Landroidx/constraintlayout/compose/carousel/b;Ljava/lang/String;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V

    .line 830
    invoke-interface {v4, v15}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 833
    :cond_2a
    check-cast v15, Lkotlin/jvm/functions/Function2;

    .line 835
    invoke-static {v3, v15, v4, v1}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 838
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 841
    goto :goto_1a

    .line 842
    :cond_2b
    const v0, 0x633f75ee

    .line 845
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 848
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 851
    :goto_1a
    invoke-interface {v14}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 854
    move-result-object v0

    .line 855
    check-cast v0, Landroidx/constraintlayout/compose/j;

    .line 857
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/j;->j()I

    .line 860
    move-result v0

    .line 861
    invoke-interface {v5, v0}, Landroidx/compose/runtime/c5;->o(I)V

    .line 864
    goto :goto_1b

    .line 865
    :cond_2c
    move-object/from16 p3, v0

    .line 867
    move-object/from16 p8, v1

    .line 869
    move-object/from16 v18, v15

    .line 871
    :goto_1b
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 874
    invoke-interface/range {p8 .. p8}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 877
    move-result-object v0

    .line 878
    check-cast v0, Ljava/lang/String;

    .line 880
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 882
    move/from16 v3, p6

    .line 884
    const/4 v9, 0x0

    .line 885
    const/4 v15, 0x0

    .line 886
    invoke-static {v1, v15, v3, v9}, Landroidx/compose/foundation/layout/u9;->f(Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 889
    move-result-object v21

    .line 890
    sget-object v1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 892
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 895
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->l()J

    .line 898
    move-result-wide v22

    .line 899
    const/16 v26, 0x0

    .line 901
    const/16 v24, 0x0

    .line 903
    const/16 v25, 0x2

    .line 905
    invoke-static/range {v21 .. v26}, Landroidx/compose/foundation/y;->d(Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 908
    move-result-object v21

    .line 909
    sget-object v24, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 911
    sget-object v28, Landroidx/constraintlayout/compose/v1$e;->b:Landroidx/constraintlayout/compose/v1$e;

    .line 913
    const/16 v29, 0x0

    .line 915
    const/16 v30, 0x0

    .line 917
    const/16 v25, 0x0

    .line 919
    const/16 v26, 0x1

    .line 921
    const/16 v27, 0x0

    .line 923
    const/16 v31, 0x1a8

    .line 925
    const/16 v32, 0x0

    .line 927
    move-object/from16 v22, v2

    .line 929
    move-object/from16 v23, v6

    .line 931
    invoke-static/range {v21 .. v32}, Landroidx/constraintlayout/compose/carousel/a;->e(Landroidx/compose/ui/g0;Landroidx/constraintlayout/compose/carousel/b;Ljava/util/Map;Landroidx/compose/foundation/gestures/u3;ZZLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/constraintlayout/compose/carousel/e;FILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 934
    move-result-object v1

    .line 935
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 938
    move-result-object v2

    .line 939
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 942
    move-result-object v6

    .line 943
    if-ne v2, v6, :cond_2d

    .line 945
    new-instance v2, Landroidx/constraintlayout/compose/v1$f;

    .line 947
    move-object/from16 v6, p4

    .line 949
    invoke-direct {v2, v6}, Landroidx/constraintlayout/compose/v1$f;-><init>(Landroidx/compose/runtime/b5;)V

    .line 952
    invoke-interface {v4, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 955
    :cond_2d
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 957
    invoke-static {v1, v2}, Landroidx/compose/ui/layout/h2;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 960
    move-result-object v1

    .line 961
    sget-object v2, Landroidx/constraintlayout/compose/h0;->b:Landroidx/constraintlayout/compose/h0$a;

    .line 963
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 966
    invoke-static {}, Landroidx/constraintlayout/compose/h0;->b()I

    .line 969
    move-result v2

    .line 970
    sget-object v6, Landroidx/constraintlayout/compose/c1;->e:Landroidx/constraintlayout/compose/c1$a;

    .line 972
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 975
    invoke-static {}, Landroidx/constraintlayout/compose/c1;->a()Landroidx/constraintlayout/compose/c1;

    .line 978
    move-result-object v14

    .line 979
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 982
    move-result-object v6

    .line 983
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 986
    move-result-object v9

    .line 987
    if-ne v6, v9, :cond_2e

    .line 989
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 991
    invoke-static {}, Landroidx/compose/runtime/t8;->o()Landroidx/compose/runtime/r8;

    .line 994
    move-result-object v9

    .line 995
    invoke-static {v6, v9}, Landroidx/compose/runtime/t8;->k(Ljava/lang/Object;Landroidx/compose/runtime/r8;)Landroidx/compose/runtime/e5;

    .line 998
    move-result-object v6

    .line 999
    invoke-interface {v4, v6}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 1002
    :cond_2e
    check-cast v6, Landroidx/compose/runtime/e5;

    .line 1004
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 1007
    move-result-object v9

    .line 1008
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 1011
    move-result-object v15

    .line 1012
    if-ne v9, v15, :cond_2f

    .line 1014
    new-instance v9, Landroidx/compose/ui/node/h2;

    .line 1016
    invoke-direct {v9}, Landroidx/compose/ui/node/h2;-><init>()V

    .line 1019
    sget-object v15, Landroidx/constraintlayout/compose/o;->Unknown:Landroidx/constraintlayout/compose/o;

    .line 1021
    invoke-virtual {v9, v15}, Landroidx/compose/ui/node/h2;->b(Ljava/lang/Object;)V

    .line 1024
    invoke-interface {v4, v9}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 1027
    :cond_2f
    move-object v15, v9

    .line 1028
    check-cast v15, Landroidx/compose/ui/node/h2;

    .line 1030
    new-instance v12, Landroidx/constraintlayout/compose/v1$b;

    .line 1032
    move-object/from16 v22, v5

    .line 1034
    move/from16 v16, v13

    .line 1036
    move/from16 v21, v17

    .line 1038
    move/from16 v17, p1

    .line 1040
    move-object v13, v6

    .line 1041
    invoke-direct/range {v12 .. v22}, Landroidx/constraintlayout/compose/v1$b;-><init>(Landroidx/compose/runtime/e5;Landroidx/constraintlayout/compose/c1;Landroidx/compose/ui/node/h2;IILandroidx/compose/runtime/d9;Ljava/lang/String;ZILandroidx/compose/runtime/c5;)V

    .line 1044
    move-object/from16 v5, v19

    .line 1046
    move/from16 v6, v20

    .line 1048
    const/16 v9, 0x36

    .line 1050
    move-object/from16 p4, v0

    .line 1052
    const v0, -0x163cbd7

    .line 1055
    invoke-static {v0, v3, v12, v4, v9}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 1058
    move-result-object v20

    .line 1059
    const/high16 v0, 0x30180000

    .line 1061
    and-int/lit8 v3, v21, 0xe

    .line 1063
    or-int/2addr v0, v3

    .line 1064
    sget v3, Landroidx/compose/ui/node/h2;->b:I

    .line 1066
    shl-int/lit8 v3, v3, 0x15

    .line 1068
    or-int v22, v0, v3

    .line 1070
    move-object/from16 v19, v14

    .line 1072
    const/16 v14, 0x101

    .line 1074
    move-object/from16 v16, v1

    .line 1076
    move-object/from16 v21, v4

    .line 1078
    move v12, v8

    .line 1079
    move-object/from16 v17, v13

    .line 1081
    move-object/from16 v18, v15

    .line 1083
    move-object/from16 v13, p4

    .line 1085
    move v15, v2

    .line 1086
    invoke-static/range {v11 .. v22}, Landroidx/constraintlayout/compose/d2;->e(Landroidx/constraintlayout/compose/i2;FLjava/lang/String;IILandroidx/compose/ui/g0;Landroidx/compose/runtime/e5;Landroidx/compose/ui/node/h2;Landroidx/constraintlayout/compose/c1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V

    .line 1089
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 1092
    move-result v0

    .line 1093
    if-eqz v0, :cond_30

    .line 1095
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 1098
    :cond_30
    move v0, v6

    .line 1099
    move-object v6, v5

    .line 1100
    move-object/from16 v5, p3

    .line 1102
    :goto_1c
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 1105
    move-result-object v11

    .line 1106
    if-eqz v11, :cond_31

    .line 1108
    move-object v4, v7

    .line 1109
    move v7, v0

    .line 1110
    new-instance v0, Landroidx/constraintlayout/compose/v1$h;

    .line 1112
    move-object/from16 v1, p0

    .line 1114
    move/from16 v2, p1

    .line 1116
    move/from16 v3, p2

    .line 1118
    move-object/from16 v8, p7

    .line 1120
    move/from16 v9, p9

    .line 1122
    invoke-direct/range {v0 .. v10}, Landroidx/constraintlayout/compose/v1$h;-><init>(Landroidx/constraintlayout/compose/i2;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;II)V

    .line 1125
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 1127
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 1130
    :cond_31
    return-void
.end method

.method private static final c(Landroidx/compose/runtime/b5;)F
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d2;->d()F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final d(Landroidx/compose/runtime/b5;F)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 4
    return-void
.end method

.method private static final e(Landroidx/compose/runtime/e5;)Landroidx/constraintlayout/compose/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/constraintlayout/compose/j;",
            ">;)",
            "Landroidx/constraintlayout/compose/j;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/constraintlayout/compose/j;

    .line 7
    return-object p0
.end method

.method private static final f(Landroidx/compose/runtime/e5;Landroidx/constraintlayout/compose/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/constraintlayout/compose/j;",
            ">;",
            "Landroidx/constraintlayout/compose/j;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method private static final g(Landroidx/compose/runtime/c5;)I
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/b3;->h()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final h(Landroidx/compose/runtime/c5;I)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 4
    return-void
.end method

.method public static final i(Landroidx/compose/runtime/b5;F)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 4
    return-void
.end method

.method public static final j(Landroidx/compose/runtime/e5;)Landroidx/constraintlayout/compose/j;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/constraintlayout/compose/j;

    .line 7
    return-object p0
.end method

.method public static final k(Landroidx/compose/runtime/c5;)I
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/b3;->h()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final l(Landroidx/constraintlayout/compose/w1;Ljava/util/List;Lkotlin/jvm/functions/Function3;)V
    .locals 3
    .param p0    # Landroidx/constraintlayout/compose/w1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/constraintlayout/compose/w1;",
            "Ljava/util/List<",
            "+TT;>;",
            "Lkotlin/jvm/functions/Function3<",
            "-TT;-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    new-instance v1, Landroidx/constraintlayout/compose/v1$i;

    .line 7
    invoke-direct {v1, p2, p1}, Landroidx/constraintlayout/compose/v1$i;-><init>(Lkotlin/jvm/functions/Function3;Ljava/util/List;)V

    .line 10
    new-instance p1, Landroidx/compose/runtime/internal/z;

    .line 12
    const p2, 0x51a8316

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {p1, p2, v2, v1}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 19
    invoke-interface {p0, v0, p1}, Landroidx/constraintlayout/compose/w1;->a(ILkotlin/jvm/functions/Function3;)V

    .line 22
    return-void
.end method

.method public static final m(Landroidx/constraintlayout/compose/w1;Ljava/util/List;Lkotlin/jvm/functions/Function4;)V
    .locals 3
    .param p0    # Landroidx/constraintlayout/compose/w1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/constraintlayout/compose/w1;",
            "Ljava/util/List<",
            "+TT;>;",
            "Lkotlin/jvm/functions/Function4<",
            "-TT;-",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/constraintlayout/compose/e2$b;",
            ">;-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    new-instance v1, Landroidx/constraintlayout/compose/v1$j;

    .line 7
    invoke-direct {v1, p2, p1}, Landroidx/constraintlayout/compose/v1$j;-><init>(Lkotlin/jvm/functions/Function4;Ljava/util/List;)V

    .line 10
    new-instance p1, Landroidx/compose/runtime/internal/z;

    .line 12
    const p2, 0x4dbc1840    # 3.9446323E8f

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {p1, p2, v2, v1}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 19
    invoke-interface {p0, v0, p1}, Landroidx/constraintlayout/compose/w1;->e(ILkotlin/jvm/functions/Function4;)V

    .line 22
    return-void
.end method

.method private static final n(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;
    .locals 3
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/constraintlayout/compose/w1;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/constraintlayout/compose/a2;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.constraintlayout.compose.rememberStateOfItemsProvider (MotionCarousel.kt:307)"

    .line 9
    const v1, 0x59e05de2

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    and-int/lit8 p2, p2, 0xe

    .line 18
    invoke-static {p0, p1, p2}, Landroidx/compose/runtime/t8;->w(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 21
    move-result-object p0

    .line 22
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 25
    move-result-object p2

    .line 26
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 28
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 31
    move-result-object v0

    .line 32
    if-ne p2, v0, :cond_1

    .line 34
    new-instance p2, Landroidx/constraintlayout/compose/v1$k;

    .line 36
    invoke-direct {p2, p0}, Landroidx/constraintlayout/compose/v1$k;-><init>(Landroidx/compose/runtime/d9;)V

    .line 39
    invoke-static {p2}, Landroidx/compose/runtime/t8;->e(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    .line 42
    move-result-object p2

    .line 43
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 46
    :cond_1
    check-cast p2, Landroidx/compose/runtime/d9;

    .line 48
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 51
    move-result p0

    .line 52
    if-eqz p0, :cond_2

    .line 54
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 57
    :cond_2
    return-object p2
.end method
