.class final Landroidx/compose/material/u2;
.super Ljava/lang/Object;
.source "AppBar.kt"

# interfaces
.implements Landroidx/compose/ui/graphics/j5;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material/BottomAppBarCutoutShape\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 AppBar.kt\nandroidx/compose/material/AppBarKt\n*L\n1#1,736:1\n1#2:737\n57#3:738\n61#3:741\n57#3:747\n61#3:750\n60#4:739\n70#4:742\n53#4,3:744\n60#4:748\n70#4:751\n53#4,3:754\n22#5:740\n22#5:749\n22#5:752\n33#6:743\n30#7:753\n609#8:757\n584#8:758\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material/BottomAppBarCutoutShape\n*L\n472#1:738\n472#1:741\n497#1:747\n499#1:750\n472#1:739\n472#1:742\n491#1:744,3\n497#1:748\n499#1:751\n505#1:754,3\n472#1:740\n497#1:749\n499#1:752\n491#1:743\n505#1:753\n540#1:757\n540#1:758\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0008\u0082\u0008\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J#\u0010\r\u001a\u00020\u000c*\u00020\u00072\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ;\u0010\u0015\u001a\u00020\u000c*\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0001H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ$\u0010 \u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001\u00a2\u0006\u0004\u0008 \u0010!J\u0010\u0010#\u001a\u00020\"H\u00d6\u0001\u00a2\u0006\u0004\u0008#\u0010$J\u0010\u0010&\u001a\u00020%H\u00d6\u0001\u00a2\u0006\u0004\u0008&\u0010\'J\u001a\u0010+\u001a\u00020*2\u0008\u0010)\u001a\u0004\u0018\u00010(H\u00d6\u0003\u00a2\u0006\u0004\u0008+\u0010,R\u0017\u0010\u0002\u001a\u00020\u00018\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010-\u001a\u0004\u0008.\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010/\u001a\u0004\u00080\u0010\u001f\u00a8\u00061"
    }
    d2 = {
        "Landroidx/compose/material/u2;",
        "Landroidx/compose/ui/graphics/j5;",
        "cutoutShape",
        "Landroidx/compose/material/db;",
        "fabPlacement",
        "<init>",
        "(Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/db;)V",
        "Landroidx/compose/ui/graphics/d4;",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "",
        "b",
        "(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)V",
        "",
        "cutoutStartPosition",
        "cutoutEndPosition",
        "cutoutRadius",
        "roundedEdgeRadius",
        "verticalOffset",
        "c",
        "(Landroidx/compose/ui/graphics/d4;FFFFF)V",
        "Lo0/n;",
        "size",
        "Landroidx/compose/ui/graphics/y3;",
        "a",
        "(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;",
        "d",
        "()Landroidx/compose/ui/graphics/j5;",
        "e",
        "()Landroidx/compose/material/db;",
        "f",
        "(Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/db;)Landroidx/compose/material/u2;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "",
        "hashCode",
        "()I",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Landroidx/compose/ui/graphics/j5;",
        "h",
        "Landroidx/compose/material/db;",
        "i",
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
        "SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material/BottomAppBarCutoutShape\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 AppBar.kt\nandroidx/compose/material/AppBarKt\n*L\n1#1,736:1\n1#2:737\n57#3:738\n61#3:741\n57#3:747\n61#3:750\n60#4:739\n70#4:742\n53#4,3:744\n60#4:748\n70#4:751\n53#4,3:754\n22#5:740\n22#5:749\n22#5:752\n33#6:743\n30#7:753\n609#8:757\n584#8:758\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material/BottomAppBarCutoutShape\n*L\n472#1:738\n472#1:741\n497#1:747\n499#1:750\n472#1:739\n472#1:742\n491#1:744,3\n497#1:748\n499#1:751\n505#1:754,3\n472#1:740\n497#1:749\n499#1:752\n491#1:743\n505#1:753\n540#1:757\n540#1:758\n*E\n"
    }
.end annotation


# instance fields
.field private final b:Landroidx/compose/ui/graphics/j5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/material/db;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/db;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/material/db;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/u2;->b:Landroidx/compose/ui/graphics/j5;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/u2;->c:Landroidx/compose/material/db;

    .line 8
    return-void
.end method

.method private final b(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)V
    .locals 14

    .prologue
    .line 1
    move-object/from16 v2, p3

    .line 3
    invoke-static {}, Landroidx/compose/material/y0;->G()F

    .line 6
    move-result v3

    .line 7
    invoke-interface {v2, v3}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 10
    move-result v3

    .line 11
    iget-object v4, p0, Landroidx/compose/material/u2;->c:Landroidx/compose/material/db;

    .line 13
    invoke-virtual {v4}, Landroidx/compose/material/db;->c()I

    .line 16
    move-result v4

    .line 17
    int-to-float v4, v4

    .line 18
    const/4 v5, 0x2

    .line 19
    int-to-float v5, v5

    .line 20
    mul-float/2addr v5, v3

    .line 21
    add-float/2addr v4, v5

    .line 22
    iget-object v6, p0, Landroidx/compose/material/u2;->c:Landroidx/compose/material/db;

    .line 24
    invoke-virtual {v6}, Landroidx/compose/material/db;->a()I

    .line 27
    move-result v6

    .line 28
    int-to-float v6, v6

    .line 29
    add-float/2addr v6, v5

    .line 30
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 33
    move-result v4

    .line 34
    int-to-long v4, v4

    .line 35
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 38
    move-result v6

    .line 39
    int-to-long v6, v6

    .line 40
    const/16 v8, 0x20

    .line 42
    shl-long/2addr v4, v8

    .line 43
    const-wide v9, 0xffffffffL

    .line 48
    and-long/2addr v6, v9

    .line 49
    or-long/2addr v4, v6

    .line 50
    iget-object v6, p0, Landroidx/compose/material/u2;->c:Landroidx/compose/material/db;

    .line 52
    invoke-virtual {v6}, Landroidx/compose/material/db;->b()I

    .line 55
    move-result v6

    .line 56
    int-to-float v6, v6

    .line 57
    sub-float/2addr v6, v3

    .line 58
    shr-long v11, v4, v8

    .line 60
    long-to-int v3, v11

    .line 61
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 64
    move-result v3

    .line 65
    add-float/2addr v3, v6

    .line 66
    and-long v11, v4, v9

    .line 68
    long-to-int v7, v11

    .line 69
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 72
    move-result v7

    .line 73
    const/high16 v11, 0x40000000    # 2.0f

    .line 75
    div-float/2addr v7, v11

    .line 76
    neg-float v11, v7

    .line 77
    iget-object v12, p0, Landroidx/compose/material/u2;->b:Landroidx/compose/ui/graphics/j5;

    .line 79
    move-object/from16 v13, p2

    .line 81
    invoke-interface {v12, v4, v5, v13, v2}, Landroidx/compose/ui/graphics/j5;->a(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;

    .line 84
    move-result-object v4

    .line 85
    invoke-static {p1, v4}, Landroidx/compose/ui/graphics/z3;->a(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/y3;)V

    .line 88
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 91
    move-result v4

    .line 92
    int-to-long v4, v4

    .line 93
    invoke-static {v11}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 96
    move-result v11

    .line 97
    int-to-long v11, v11

    .line 98
    shl-long/2addr v4, v8

    .line 99
    and-long v8, v11, v9

    .line 101
    or-long/2addr v4, v8

    .line 102
    invoke-interface {p1, v4, v5}, Landroidx/compose/ui/graphics/d4;->m(J)V

    .line 105
    iget-object v4, p0, Landroidx/compose/material/u2;->b:Landroidx/compose/ui/graphics/j5;

    .line 107
    invoke-static {}, Landroidx/compose/foundation/shape/o;->k()Landroidx/compose/foundation/shape/n;

    .line 110
    move-result-object v5

    .line 111
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 114
    move-result v4

    .line 115
    if-eqz v4, :cond_0

    .line 117
    invoke-static {}, Landroidx/compose/material/y0;->H()F

    .line 120
    move-result v4

    .line 121
    invoke-interface {v2, v4}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 124
    move-result v5

    .line 125
    move v2, v6

    .line 126
    const/4 v6, 0x0

    .line 127
    move-object v0, p0

    .line 128
    move-object v1, p1

    .line 129
    move v4, v7

    .line 130
    invoke-direct/range {v0 .. v6}, Landroidx/compose/material/u2;->c(Landroidx/compose/ui/graphics/d4;FFFFF)V

    .line 133
    :cond_0
    return-void
.end method

.method private final c(Landroidx/compose/ui/graphics/d4;FFFFF)V
    .locals 5

    .prologue
    .line 1
    mul-float v0, p4, p4

    .line 3
    mul-float v1, p6, p6

    .line 5
    sub-float/2addr v0, v1

    .line 6
    float-to-double v0, v0

    .line 7
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 10
    move-result-wide v0

    .line 11
    double-to-float v0, v0

    .line 12
    neg-float v0, v0

    .line 13
    add-float v1, p4, v0

    .line 15
    add-float v2, p2, v1

    .line 17
    sub-float v1, p3, v1

    .line 19
    const/high16 v3, 0x3f800000    # 1.0f

    .line 21
    sub-float/2addr v0, v3

    .line 22
    invoke-static {v0, p6, p4}, Landroidx/compose/material/y0;->J(FFF)Lkotlin/Pair;

    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 29
    move-result-object v4

    .line 30
    check-cast v4, Ljava/lang/Number;

    .line 32
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 35
    move-result v4

    .line 36
    invoke-virtual {v0}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Ljava/lang/Number;

    .line 42
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 45
    move-result v0

    .line 46
    add-float/2addr v4, p4

    .line 47
    add-float/2addr p2, v4

    .line 48
    sub-float/2addr p3, v4

    .line 49
    sub-float/2addr v0, p6

    .line 50
    sub-float p4, v2, p5

    .line 52
    add-float/2addr p5, v1

    .line 53
    const/4 p6, 0x0

    .line 54
    invoke-interface {p1, p4, p6}, Landroidx/compose/ui/graphics/d4;->E(FF)V

    .line 57
    sub-float/2addr v2, v3

    .line 58
    invoke-interface {p1, v2, p6, p2, v0}, Landroidx/compose/ui/graphics/d4;->O(FFFF)V

    .line 61
    invoke-interface {p1, p3, v0}, Landroidx/compose/ui/graphics/d4;->I(FF)V

    .line 64
    add-float/2addr v1, v3

    .line 65
    invoke-interface {p1, v1, p6, p5, p6}, Landroidx/compose/ui/graphics/d4;->O(FFFF)V

    .line 68
    invoke-interface {p1}, Landroidx/compose/ui/graphics/d4;->close()V

    .line 71
    return-void
.end method

.method public static g(Landroidx/compose/material/u2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/db;ILjava/lang/Object;)Landroidx/compose/material/u2;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    iget-object p1, p0, Landroidx/compose/material/u2;->b:Landroidx/compose/ui/graphics/j5;

    .line 7
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 9
    if-eqz p3, :cond_1

    .line 11
    iget-object p2, p0, Landroidx/compose/material/u2;->c:Landroidx/compose/material/db;

    .line 13
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    new-instance p0, Landroidx/compose/material/u2;

    .line 18
    invoke-direct {p0, p1, p2}, Landroidx/compose/material/u2;-><init>(Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/db;)V

    .line 21
    return-object p0
.end method


# virtual methods
.method public a(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;
    .locals 5
    .param p3    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lo0/j;

    .line 7
    const/16 v2, 0x20

    .line 9
    shr-long v2, p1, v2

    .line 11
    long-to-int v2, v2

    .line 12
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 15
    move-result v2

    .line 16
    const-wide v3, 0xffffffffL

    .line 21
    and-long/2addr p1, v3

    .line 22
    long-to-int p1, p1

    .line 23
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 26
    move-result p1

    .line 27
    const/4 p2, 0x0

    .line 28
    invoke-direct {v1, p2, p2, v2, p1}, Lo0/j;-><init>(FFFF)V

    .line 31
    const/4 p1, 0x0

    .line 32
    const/4 p2, 0x2

    .line 33
    invoke-static {v0, v1, p1, p2, p1}, Landroidx/compose/ui/graphics/d4;->s(Landroidx/compose/ui/graphics/d4;Lo0/j;Landroidx/compose/ui/graphics/d4$c;ILjava/lang/Object;)V

    .line 36
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    .line 39
    move-result-object p1

    .line 40
    invoke-direct {p0, p1, p3, p4}, Landroidx/compose/material/u2;->b(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)V

    .line 43
    sget-object p2, Landroidx/compose/ui/graphics/m4;->b:Landroidx/compose/ui/graphics/m4$a;

    .line 45
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    invoke-static {}, Landroidx/compose/ui/graphics/m4;->a()I

    .line 51
    move-result p2

    .line 52
    move-object p3, p1

    .line 53
    check-cast p3, Landroidx/compose/ui/graphics/v0;

    .line 55
    invoke-virtual {p3, v0, p3, p2}, Landroidx/compose/ui/graphics/v0;->V(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;I)Z

    .line 58
    new-instance p2, Landroidx/compose/ui/graphics/y3$a;

    .line 60
    invoke-direct {p2, p1}, Landroidx/compose/ui/graphics/y3$a;-><init>(Landroidx/compose/ui/graphics/d4;)V

    .line 63
    return-object p2
.end method

.method public final d()Landroidx/compose/ui/graphics/j5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/u2;->b:Landroidx/compose/ui/graphics/j5;

    .line 3
    return-object v0
.end method

.method public final e()Landroidx/compose/material/db;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/u2;->c:Landroidx/compose/material/db;

    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/compose/material/u2;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/compose/material/u2;

    .line 13
    iget-object v1, p0, Landroidx/compose/material/u2;->b:Landroidx/compose/ui/graphics/j5;

    .line 15
    iget-object v3, p1, Landroidx/compose/material/u2;->b:Landroidx/compose/ui/graphics/j5;

    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Landroidx/compose/material/u2;->c:Landroidx/compose/material/db;

    .line 26
    iget-object p1, p1, Landroidx/compose/material/u2;->c:Landroidx/compose/material/db;

    .line 28
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_3

    .line 34
    return v2

    .line 35
    :cond_3
    return v0
.end method

.method public final f(Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/db;)Landroidx/compose/material/u2;
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/material/db;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/u2;

    .line 3
    invoke-direct {v0, p1, p2}, Landroidx/compose/material/u2;-><init>(Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/db;)V

    .line 6
    return-object v0
.end method

.method public final h()Landroidx/compose/ui/graphics/j5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/u2;->b:Landroidx/compose/ui/graphics/j5;

    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/u2;->b:Landroidx/compose/ui/graphics/j5;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    iget-object v1, p0, Landroidx/compose/material/u2;->c:Landroidx/compose/material/db;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    return v1
.end method

.method public final i()Landroidx/compose/material/db;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/u2;->c:Landroidx/compose/material/db;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "BottomAppBarCutoutShape(cutoutShape="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/compose/material/u2;->b:Landroidx/compose/ui/graphics/j5;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", fabPlacement="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Landroidx/compose/material/u2;->c:Landroidx/compose/material/db;

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    const/16 v1, 0x29

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    move-result-object v0

    .line 32
    return-object v0
.end method
