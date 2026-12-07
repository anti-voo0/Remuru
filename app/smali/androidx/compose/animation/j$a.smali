.class final Landroidx/compose/animation/j$a;
.super Lkotlin/jvm/internal/Lambda;
.source "AnimatedContent.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/j;->a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/layout/t2$a;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentMeasurePolicy$measure$3\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,959:1\n13472#2:960\n13473#2:965\n30#3:961\n30#3:963\n80#4:962\n80#4:964\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentMeasurePolicy$measure$3\n*L\n925#1:960\n925#1:965\n929#1:961\n930#1:963\n929#1:962\n930#1:964\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/layout/t2$a;",
        "",
        "d",
        "(Landroidx/compose/ui/layout/t2$a;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentMeasurePolicy$measure$3\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,959:1\n13472#2:960\n13473#2:965\n30#3:961\n30#3:963\n80#4:962\n80#4:964\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentMeasurePolicy$measure$3\n*L\n925#1:960\n925#1:965\n929#1:961\n930#1:963\n929#1:962\n930#1:964\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:[Landroidx/compose/ui/layout/t2;

.field final synthetic c:Landroidx/compose/animation/j;

.field final synthetic d:I

.field final synthetic e:I


# direct methods
.method constructor <init>([Landroidx/compose/ui/layout/t2;Landroidx/compose/animation/j;II)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/j$a;->b:[Landroidx/compose/ui/layout/t2;

    .line 3
    iput-object p2, p0, Landroidx/compose/animation/j$a;->c:Landroidx/compose/animation/j;

    .line 5
    iput p3, p0, Landroidx/compose/animation/j$a;->d:I

    .line 7
    iput p4, p0, Landroidx/compose/animation/j$a;->e:I

    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 13
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/layout/t2$a;)V
    .locals 19

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/animation/j$a;->b:[Landroidx/compose/ui/layout/t2;

    .line 5
    iget-object v2, v0, Landroidx/compose/animation/j$a;->c:Landroidx/compose/animation/j;

    .line 7
    iget v3, v0, Landroidx/compose/animation/j$a;->d:I

    .line 9
    iget v4, v0, Landroidx/compose/animation/j$a;->e:I

    .line 11
    array-length v5, v1

    .line 12
    const/4 v6, 0x0

    .line 13
    :goto_0
    if-ge v6, v5, :cond_1

    .line 15
    aget-object v8, v1, v6

    .line 17
    if-eqz v8, :cond_0

    .line 19
    invoke-virtual {v2}, Landroidx/compose/animation/j;->f()Landroidx/compose/animation/n;

    .line 22
    move-result-object v7

    .line 23
    invoke-virtual {v7}, Landroidx/compose/animation/n;->g()Landroidx/compose/ui/e;

    .line 26
    move-result-object v9

    .line 27
    invoke-virtual {v8}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 30
    move-result v7

    .line 31
    invoke-virtual {v8}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 34
    move-result v10

    .line 35
    int-to-long v11, v7

    .line 36
    const/16 v7, 0x20

    .line 38
    shl-long/2addr v11, v7

    .line 39
    int-to-long v13, v10

    .line 40
    const-wide v15, 0xffffffffL

    .line 45
    and-long/2addr v13, v15

    .line 46
    or-long v10, v11, v13

    .line 48
    int-to-long v12, v3

    .line 49
    shl-long/2addr v12, v7

    .line 50
    move/from16 v18, v7

    .line 52
    move-object/from16 v17, v8

    .line 54
    int-to-long v7, v4

    .line 55
    and-long/2addr v7, v15

    .line 56
    or-long/2addr v12, v7

    .line 57
    sget-object v14, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 59
    invoke-interface/range {v9 .. v14}, Landroidx/compose/ui/e;->a(JJLandroidx/compose/ui/unit/x;)J

    .line 62
    move-result-wide v7

    .line 63
    shr-long v9, v7, v18

    .line 65
    long-to-int v9, v9

    .line 66
    and-long/2addr v7, v15

    .line 67
    long-to-int v10, v7

    .line 68
    const/4 v12, 0x4

    .line 69
    const/4 v13, 0x0

    .line 70
    const/4 v11, 0x0

    .line 71
    move-object/from16 v7, p1

    .line 73
    move-object/from16 v8, v17

    .line 75
    invoke-static/range {v7 .. v13}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 78
    :cond_0
    add-int/lit8 v6, v6, 0x1

    .line 80
    goto :goto_0

    .line 81
    :cond_1
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/layout/t2$a;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/animation/j$a;->d(Landroidx/compose/ui/layout/t2$a;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
