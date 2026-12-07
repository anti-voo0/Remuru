.class final Landroidx/compose/material3/ca0;
.super Ljava/lang/Object;
.source "AppBar.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/TopAppBarMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,3517:1\n563#2,2:3518\n34#2,6:3520\n565#2:3526\n563#2,2:3527\n34#2,6:3529\n565#2:3535\n563#2,2:3536\n34#2,6:3538\n565#2:3544\n133#2,3:3545\n34#2,6:3548\n136#2:3554\n320#2,8:3555\n133#2,3:3563\n34#2,6:3566\n136#2:3572\n320#2,8:3573\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/TopAppBarMeasurePolicy\n*L\n3085#1:3518,2\n3085#1:3520,6\n3085#1:3526\n3089#1:3527,2\n3089#1:3529,6\n3089#1:3535\n3101#1:3536,2\n3101#1:3538,6\n3101#1:3544\n3139#1:3545,3\n3139#1:3548,6\n3139#1:3554\n3147#1:3555,8\n3154#1:3563,3\n3154#1:3566,6\n3154#1:3572\n3162#1:3573,8\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0016\u0008\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJK\u0010\u0019\u001a\u00020\u0018*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00082\u0006\u0010\u0012\u001a\u00020\u00082\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ)\u0010\u001e\u001a\u00020\u0018*\u00020\u000e2\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ)\u0010\"\u001a\u00020\u0008*\u00020 2\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020!0\u001b2\u0006\u0010\u000b\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\"\u0010#J)\u0010%\u001a\u00020\u0008*\u00020 2\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020!0\u001b2\u0006\u0010$\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008%\u0010#J)\u0010&\u001a\u00020\u0008*\u00020 2\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020!0\u001b2\u0006\u0010\u000b\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008&\u0010#J)\u0010\'\u001a\u00020\u0008*\u00020 2\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020!0\u001b2\u0006\u0010$\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\'\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010(\u001a\u0004\u0008)\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008%\u0010+\u001a\u0004\u0008,\u0010-R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010.\u001a\u0004\u0008/\u00100R\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\'\u00101\u001a\u0004\u00082\u00103R\u0017\u0010\u000b\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008&\u00104\u001a\u0004\u00085\u00106\u00a8\u00067"
    }
    d2 = {
        "Landroidx/compose/material3/ca0;",
        "Landroidx/compose/ui/layout/f1;",
        "Landroidx/compose/material3/internal/o2;",
        "scrolledOffset",
        "Landroidx/compose/foundation/layout/t$n;",
        "titleVerticalArrangement",
        "Landroidx/compose/ui/e$b;",
        "titleHorizontalAlignment",
        "",
        "titleBottomPadding",
        "Landroidx/compose/ui/unit/i;",
        "height",
        "<init>",
        "(Landroidx/compose/material3/internal/o2;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$b;IFLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "layoutHeight",
        "maxLayoutHeight",
        "Landroidx/compose/ui/layout/t2;",
        "navigationIconPlaceable",
        "titlePlaceable",
        "actionIconsPlaceable",
        "titleBaseline",
        "Landroidx/compose/ui/layout/g1;",
        "l",
        "(Landroidx/compose/ui/layout/h1;JIILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;I)Landroidx/compose/ui/layout/g1;",
        "",
        "Landroidx/compose/ui/layout/e1;",
        "measurables",
        "a",
        "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/ui/layout/b0;",
        "Landroidx/compose/ui/layout/a0;",
        "c",
        "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I",
        "width",
        "b",
        "e",
        "d",
        "Landroidx/compose/material3/internal/o2;",
        "h",
        "()Landroidx/compose/material3/internal/o2;",
        "Landroidx/compose/foundation/layout/t$n;",
        "k",
        "()Landroidx/compose/foundation/layout/t$n;",
        "Landroidx/compose/ui/e$b;",
        "j",
        "()Landroidx/compose/ui/e$b;",
        "I",
        "i",
        "()I",
        "F",
        "g",
        "()F",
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
        "SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/TopAppBarMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,3517:1\n563#2,2:3518\n34#2,6:3520\n565#2:3526\n563#2,2:3527\n34#2,6:3529\n565#2:3535\n563#2,2:3536\n34#2,6:3538\n565#2:3544\n133#2,3:3545\n34#2,6:3548\n136#2:3554\n320#2,8:3555\n133#2,3:3563\n34#2,6:3566\n136#2:3572\n320#2,8:3573\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/TopAppBarMeasurePolicy\n*L\n3085#1:3518,2\n3085#1:3520,6\n3085#1:3526\n3089#1:3527,2\n3089#1:3529,6\n3089#1:3535\n3101#1:3536,2\n3101#1:3538,6\n3101#1:3544\n3139#1:3545,3\n3139#1:3548,6\n3139#1:3554\n3147#1:3555,8\n3154#1:3563,3\n3154#1:3566,6\n3154#1:3572\n3162#1:3573,8\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/compose/material3/internal/o2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/foundation/layout/t$n;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/ui/e$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:I

.field private final e:F


# direct methods
.method private constructor <init>(Landroidx/compose/material3/internal/o2;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$b;IF)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/material3/ca0;->a:Landroidx/compose/material3/internal/o2;

    .line 4
    iput-object p2, p0, Landroidx/compose/material3/ca0;->b:Landroidx/compose/foundation/layout/t$n;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/ca0;->c:Landroidx/compose/ui/e$b;

    .line 6
    iput p4, p0, Landroidx/compose/material3/ca0;->d:I

    .line 7
    iput p5, p0, Landroidx/compose/material3/ca0;->e:F

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/material3/internal/o2;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$b;IFLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Landroidx/compose/material3/ca0;-><init>(Landroidx/compose/material3/internal/o2;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$b;IF)V

    return-void
.end method

.method public static synthetic f(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JLandroidx/compose/ui/layout/h1;Landroidx/compose/material3/ca0;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/material3/ca0;->n(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JLandroidx/compose/ui/layout/h1;Landroidx/compose/material3/ca0;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final l(Landroidx/compose/ui/layout/h1;JIILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;I)Landroidx/compose/ui/layout/g1;
    .locals 13

    .prologue
    .line 1
    invoke-static/range {p2 .. p3}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 4
    move-result v1

    .line 5
    new-instance v2, Landroidx/compose/material3/ba0;

    .line 7
    move-object v10, p0

    .line 8
    move-object v9, p1

    .line 9
    move-wide v7, p2

    .line 10
    move/from16 v4, p4

    .line 12
    move/from16 v12, p5

    .line 14
    move-object/from16 v3, p6

    .line 16
    move-object/from16 v5, p7

    .line 18
    move-object/from16 v6, p8

    .line 20
    move/from16 v11, p9

    .line 22
    invoke-direct/range {v2 .. v12}, Landroidx/compose/material3/ba0;-><init>(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JLandroidx/compose/ui/layout/h1;Landroidx/compose/material3/ca0;II)V

    .line 25
    const/4 v5, 0x4

    .line 26
    const/4 v6, 0x0

    .line 27
    const/4 v3, 0x0

    .line 28
    move-object v0, p1

    .line 29
    move-object v4, v2

    .line 30
    move/from16 v2, p4

    .line 32
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method private static final n(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JLandroidx/compose/ui/layout/h1;Landroidx/compose/material3/ca0;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 10

    .prologue
    .line 1
    move-object/from16 v0, p7

    .line 3
    move/from16 v1, p9

    .line 5
    const/4 v2, 0x2

    .line 6
    invoke-static {p0, p1, v2}, Landroidx/compose/material/p3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 9
    move-result v6

    .line 10
    const/4 v8, 0x4

    .line 11
    const/4 v9, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v7, 0x0

    .line 14
    move-object v4, p0

    .line 15
    move-object/from16 v3, p10

    .line 17
    invoke-static/range {v3 .. v9}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 20
    invoke-static {}, Landroidx/compose/material3/p1;->R0()F

    .line 23
    move-result v3

    .line 24
    move-object/from16 v4, p6

    .line 26
    invoke-interface {v4, v3}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 29
    move-result v3

    .line 30
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 33
    move-result p0

    .line 34
    invoke-static {v3, p0}, Ljava/lang/Math;->max(II)I

    .line 37
    move-result p0

    .line 38
    invoke-virtual {p3}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 41
    move-result v3

    .line 42
    iget-object v4, v0, Landroidx/compose/material3/ca0;->c:Landroidx/compose/ui/e$b;

    .line 44
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 47
    move-result v5

    .line 48
    invoke-static {p4, p5}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 51
    move-result v6

    .line 52
    sget-object v7, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 54
    invoke-interface {v4, v5, v6, v7}, Landroidx/compose/ui/e$b;->a(IILandroidx/compose/ui/unit/x;)I

    .line 57
    move-result v4

    .line 58
    if-ge v4, p0, :cond_1

    .line 60
    sub-int/2addr p0, v4

    .line 61
    :goto_0
    add-int/2addr v4, p0

    .line 62
    :cond_0
    move v5, v4

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 67
    move-result p0

    .line 68
    add-int/2addr p0, v4

    .line 69
    invoke-static {p4, p5}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 72
    move-result v5

    .line 73
    sub-int/2addr v5, v3

    .line 74
    if-le p0, v5, :cond_0

    .line 76
    invoke-static {p4, p5}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 79
    move-result p0

    .line 80
    sub-int/2addr p0, v3

    .line 81
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 84
    move-result v3

    .line 85
    add-int/2addr v3, v4

    .line 86
    sub-int/2addr p0, v3

    .line 87
    goto :goto_0

    .line 88
    :goto_1
    iget-object p0, v0, Landroidx/compose/material3/ca0;->b:Landroidx/compose/foundation/layout/t$n;

    .line 90
    sget-object v3, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 92
    invoke-virtual {v3}, Landroidx/compose/foundation/layout/t;->m()Landroidx/compose/foundation/layout/t$f;

    .line 95
    move-result-object v4

    .line 96
    invoke-static {p0, v4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 99
    move-result v4

    .line 100
    if-eqz v4, :cond_2

    .line 102
    invoke-static {p2, p1, v2}, Landroidx/compose/material/p3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 105
    move-result p0

    .line 106
    :goto_2
    move v6, p0

    .line 107
    goto :goto_3

    .line 108
    :cond_2
    invoke-virtual {v3}, Landroidx/compose/foundation/layout/t;->k()Landroidx/compose/foundation/layout/t$n;

    .line 111
    move-result-object v3

    .line 112
    invoke-static {p0, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 115
    move-result p0

    .line 116
    const/4 v3, 0x0

    .line 117
    if-eqz p0, :cond_5

    .line 119
    iget p0, v0, Landroidx/compose/material3/ca0;->d:I

    .line 121
    if-nez p0, :cond_3

    .line 123
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 126
    move-result p0

    .line 127
    sub-int p0, p1, p0

    .line 129
    goto :goto_2

    .line 130
    :cond_3
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 133
    move-result v0

    .line 134
    sub-int v0, v0, p8

    .line 136
    sub-int/2addr p0, v0

    .line 137
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 140
    move-result v0

    .line 141
    add-int/2addr v0, p0

    .line 142
    if-le v0, v1, :cond_4

    .line 144
    sub-int/2addr v0, v1

    .line 145
    sub-int/2addr p0, v0

    .line 146
    :cond_4
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 149
    move-result v0

    .line 150
    sub-int v0, p1, v0

    .line 152
    invoke-static {v3, p0}, Ljava/lang/Math;->max(II)I

    .line 155
    move-result p0

    .line 156
    sub-int p0, v0, p0

    .line 158
    goto :goto_2

    .line 159
    :cond_5
    move v6, v3

    .line 160
    :goto_3
    const/4 v8, 0x4

    .line 161
    const/4 v9, 0x0

    .line 162
    const/4 v7, 0x0

    .line 163
    move-object v4, p2

    .line 164
    move-object/from16 v3, p10

    .line 166
    invoke-static/range {v3 .. v9}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 169
    invoke-static {p4, p5}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 172
    move-result p0

    .line 173
    invoke-virtual {p3}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 176
    move-result p2

    .line 177
    sub-int v5, p0, p2

    .line 179
    invoke-static {p3, p1, v2}, Landroidx/compose/material/p3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 182
    move-result v6

    .line 183
    move-object v4, p3

    .line 184
    invoke-static/range {v3 .. v9}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 187
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 189
    return-object p0
.end method


# virtual methods
.method public a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 20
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
    move-object/from16 v1, p2

    .line 5
    move-object v2, v1

    .line 6
    check-cast v2, Ljava/util/Collection;

    .line 8
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x0

    .line 13
    move v4, v3

    .line 14
    :goto_0
    const-string v5, "Collection contains no element matching the predicate."

    .line 16
    if-ge v4, v2, :cond_b

    .line 18
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v6

    .line 22
    check-cast v6, Landroidx/compose/ui/layout/e1;

    .line 24
    invoke-static {v6}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 27
    move-result-object v7

    .line 28
    const-string v8, "navigationIcon"

    .line 30
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    move-result v7

    .line 34
    if-eqz v7, :cond_a

    .line 36
    const/4 v12, 0x0

    .line 37
    const/4 v13, 0x0

    .line 38
    const/4 v10, 0x0

    .line 39
    const/4 v11, 0x0

    .line 40
    const/16 v14, 0xe

    .line 42
    const/4 v15, 0x0

    .line 43
    move-wide/from16 v8, p3

    .line 45
    invoke-static/range {v8 .. v15}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 48
    move-result-wide v10

    .line 49
    invoke-interface {v6, v10, v11}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 52
    move-result-object v6

    .line 53
    move-object v2, v1

    .line 54
    check-cast v2, Ljava/util/Collection;

    .line 56
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 59
    move-result v4

    .line 60
    move v7, v3

    .line 61
    :goto_1
    if-ge v7, v4, :cond_9

    .line 63
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    move-result-object v8

    .line 67
    check-cast v8, Landroidx/compose/ui/layout/e1;

    .line 69
    invoke-static {v8}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 72
    move-result-object v9

    .line 73
    const-string v10, "actionIcons"

    .line 75
    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    move-result v9

    .line 79
    if-eqz v9, :cond_8

    .line 81
    const/16 v16, 0x0

    .line 83
    const/16 v17, 0x0

    .line 85
    const/4 v14, 0x0

    .line 86
    const/4 v15, 0x0

    .line 87
    const/16 v18, 0xe

    .line 89
    const/16 v19, 0x0

    .line 91
    move-wide/from16 v12, p3

    .line 93
    invoke-static/range {v12 .. v19}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 96
    move-result-wide v9

    .line 97
    invoke-interface {v8, v9, v10}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 100
    move-result-object v8

    .line 101
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 104
    move-result v4

    .line 105
    const v7, 0x7fffffff

    .line 108
    if-ne v4, v7, :cond_1

    .line 110
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 113
    move-result v4

    .line 114
    :cond_0
    :goto_2
    move v15, v4

    .line 115
    goto :goto_3

    .line 116
    :cond_1
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 119
    move-result v4

    .line 120
    invoke-virtual {v6}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 123
    move-result v9

    .line 124
    sub-int/2addr v4, v9

    .line 125
    invoke-virtual {v8}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 128
    move-result v9

    .line 129
    sub-int/2addr v4, v9

    .line 130
    if-gez v4, :cond_0

    .line 132
    move v4, v3

    .line 133
    goto :goto_2

    .line 134
    :goto_3
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 137
    move-result v2

    .line 138
    move v4, v3

    .line 139
    :goto_4
    if-ge v4, v2, :cond_7

    .line 141
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 144
    move-result-object v9

    .line 145
    check-cast v9, Landroidx/compose/ui/layout/e1;

    .line 147
    invoke-static {v9}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 150
    move-result-object v10

    .line 151
    const-string v11, "title"

    .line 153
    invoke-static {v10, v11}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 156
    move-result v10

    .line 157
    if-eqz v10, :cond_6

    .line 159
    const/16 v16, 0x0

    .line 161
    const/16 v17, 0x0

    .line 163
    const/4 v14, 0x0

    .line 164
    const/16 v18, 0xc

    .line 166
    const/16 v19, 0x0

    .line 168
    move-wide/from16 v12, p3

    .line 170
    invoke-static/range {v12 .. v19}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 173
    move-result-wide v1

    .line 174
    invoke-interface {v9, v1, v2}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 177
    move-result-object v1

    .line 178
    invoke-static {}, Landroidx/compose/ui/layout/b;->b()Landroidx/compose/ui/layout/u;

    .line 181
    move-result-object v2

    .line 182
    invoke-interface {v1, v2}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 185
    move-result v2

    .line 186
    const/high16 v4, -0x80000000

    .line 188
    if-eq v2, v4, :cond_2

    .line 190
    invoke-static {}, Landroidx/compose/ui/layout/b;->b()Landroidx/compose/ui/layout/u;

    .line 193
    move-result-object v2

    .line 194
    invoke-interface {v1, v2}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 197
    move-result v2

    .line 198
    move v9, v2

    .line 199
    goto :goto_5

    .line 200
    :cond_2
    move v9, v3

    .line 201
    :goto_5
    iget-object v2, v0, Landroidx/compose/material3/ca0;->a:Landroidx/compose/material3/internal/o2;

    .line 203
    invoke-interface {v2}, Landroidx/compose/material3/internal/o2;->invoke()F

    .line 206
    move-result v2

    .line 207
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 210
    move-result v4

    .line 211
    if-eqz v4, :cond_3

    .line 213
    move v2, v3

    .line 214
    goto :goto_6

    .line 215
    :cond_3
    invoke-static {v2}, Lkotlin/math/MathKt;->L0(F)I

    .line 218
    move-result v2

    .line 219
    :goto_6
    iget v4, v0, Landroidx/compose/material3/ca0;->e:F

    .line 221
    move-object/from16 v5, p1

    .line 223
    invoke-interface {v5, v4}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 226
    move-result v4

    .line 227
    invoke-virtual {v1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 230
    move-result v10

    .line 231
    invoke-static {v4, v10}, Ljava/lang/Math;->max(II)I

    .line 234
    move-result v4

    .line 235
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 238
    move-result v10

    .line 239
    if-ne v10, v7, :cond_4

    .line 241
    move-object v7, v1

    .line 242
    move-object v1, v5

    .line 243
    move v5, v4

    .line 244
    :goto_7
    move-wide/from16 v2, p3

    .line 246
    goto :goto_9

    .line 247
    :cond_4
    add-int/2addr v2, v4

    .line 248
    if-gez v2, :cond_5

    .line 250
    goto :goto_8

    .line 251
    :cond_5
    move v3, v2

    .line 252
    :goto_8
    move-object v7, v1

    .line 253
    move-object v1, v5

    .line 254
    move v5, v4

    .line 255
    move v4, v3

    .line 256
    goto :goto_7

    .line 257
    :goto_9
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/ca0;->l(Landroidx/compose/ui/layout/h1;JIILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;I)Landroidx/compose/ui/layout/g1;

    .line 260
    move-result-object v1

    .line 261
    return-object v1

    .line 262
    :cond_6
    add-int/lit8 v4, v4, 0x1

    .line 264
    move-object/from16 v0, p0

    .line 266
    goto :goto_4

    .line 267
    :cond_7
    invoke-static {v5}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 270
    move-result-object v0

    .line 271
    throw v0

    .line 272
    :cond_8
    add-int/lit8 v7, v7, 0x1

    .line 274
    move-object/from16 v0, p0

    .line 276
    goto/16 :goto_1

    .line 278
    :cond_9
    invoke-static {v5}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 281
    move-result-object v0

    .line 282
    throw v0

    .line 283
    :cond_a
    add-int/lit8 v4, v4, 0x1

    .line 285
    move-object/from16 v0, p0

    .line 287
    goto/16 :goto_0

    .line 289
    :cond_b
    invoke-static {v5}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 292
    move-result-object v0

    .line 293
    throw v0
.end method

.method public b(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I
    .locals 6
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
    iget v0, p0, Landroidx/compose/material3/ca0;->e:F

    .line 3
    invoke-interface {p1, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 6
    move-result p1

    .line 7
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    const/4 p2, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroidx/compose/ui/layout/a0;

    .line 22
    invoke-interface {v0, p3}, Landroidx/compose/ui/layout/a0;->K0(I)I

    .line 25
    move-result v0

    .line 26
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    move-result-object v0

    .line 30
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 33
    move-result v2

    .line 34
    const/4 v3, 0x1

    .line 35
    if-gt v3, v2, :cond_2

    .line 37
    :goto_0
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Landroidx/compose/ui/layout/a0;

    .line 43
    invoke-interface {v4, p3}, Landroidx/compose/ui/layout/a0;->K0(I)I

    .line 46
    move-result v4

    .line 47
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    move-result-object v4

    .line 51
    invoke-interface {v4, v0}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    .line 54
    move-result v5

    .line 55
    if-lez v5, :cond_1

    .line 57
    move-object v0, v4

    .line 58
    :cond_1
    if-eq v3, v2, :cond_2

    .line 60
    add-int/lit8 v3, v3, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    move-object p2, v0

    .line 64
    :goto_1
    if-eqz p2, :cond_3

    .line 66
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 69
    move-result v1

    .line 70
    :cond_3
    invoke-static {p1, v1}, Ljava/lang/Math;->max(II)I

    .line 73
    move-result p1

    .line 74
    return p1
.end method

.method public c(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I
    .locals 3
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
    move-object p1, p2

    .line 2
    check-cast p1, Ljava/util/Collection;

    .line 4
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 7
    move-result p1

    .line 8
    const/4 v0, 0x0

    .line 9
    move v1, v0

    .line 10
    :goto_0
    if-ge v0, p1, :cond_0

    .line 12
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Landroidx/compose/ui/layout/a0;

    .line 18
    invoke-interface {v2, p3}, Landroidx/compose/ui/layout/a0;->U0(I)I

    .line 21
    move-result v2

    .line 22
    add-int/2addr v1, v2

    .line 23
    add-int/lit8 v0, v0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return v1
.end method

.method public d(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I
    .locals 6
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
    iget v0, p0, Landroidx/compose/material3/ca0;->e:F

    .line 3
    invoke-interface {p1, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 6
    move-result p1

    .line 7
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    const/4 p2, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroidx/compose/ui/layout/a0;

    .line 22
    invoke-interface {v0, p3}, Landroidx/compose/ui/layout/a0;->r0(I)I

    .line 25
    move-result v0

    .line 26
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    move-result-object v0

    .line 30
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 33
    move-result v2

    .line 34
    const/4 v3, 0x1

    .line 35
    if-gt v3, v2, :cond_2

    .line 37
    :goto_0
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Landroidx/compose/ui/layout/a0;

    .line 43
    invoke-interface {v4, p3}, Landroidx/compose/ui/layout/a0;->r0(I)I

    .line 46
    move-result v4

    .line 47
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    move-result-object v4

    .line 51
    invoke-interface {v4, v0}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    .line 54
    move-result v5

    .line 55
    if-lez v5, :cond_1

    .line 57
    move-object v0, v4

    .line 58
    :cond_1
    if-eq v3, v2, :cond_2

    .line 60
    add-int/lit8 v3, v3, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    move-object p2, v0

    .line 64
    :goto_1
    if-eqz p2, :cond_3

    .line 66
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 69
    move-result v1

    .line 70
    :cond_3
    invoke-static {p1, v1}, Ljava/lang/Math;->max(II)I

    .line 73
    move-result p1

    .line 74
    return p1
.end method

.method public e(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I
    .locals 3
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
    move-object p1, p2

    .line 2
    check-cast p1, Ljava/util/Collection;

    .line 4
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 7
    move-result p1

    .line 8
    const/4 v0, 0x0

    .line 9
    move v1, v0

    .line 10
    :goto_0
    if-ge v0, p1, :cond_0

    .line 12
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Landroidx/compose/ui/layout/a0;

    .line 18
    invoke-interface {v2, p3}, Landroidx/compose/ui/layout/a0;->Y0(I)I

    .line 21
    move-result v2

    .line 22
    add-int/2addr v1, v2

    .line 23
    add-int/lit8 v0, v0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return v1
.end method

.method public final g()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/ca0;->e:F

    .line 3
    return v0
.end method

.method public final h()Landroidx/compose/material3/internal/o2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ca0;->a:Landroidx/compose/material3/internal/o2;

    .line 3
    return-object v0
.end method

.method public final i()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/ca0;->d:I

    .line 3
    return v0
.end method

.method public final j()Landroidx/compose/ui/e$b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ca0;->c:Landroidx/compose/ui/e$b;

    .line 3
    return-object v0
.end method

.method public final k()Landroidx/compose/foundation/layout/t$n;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ca0;->b:Landroidx/compose/foundation/layout/t$n;

    .line 3
    return-object v0
.end method
