.class public final Landroidx/constraintlayout/compose/v1$b;
.super Lkotlin/jvm/internal/Lambda;
.source "MotionLayout.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/v1;->b(Landroidx/constraintlayout/compose/i2;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/constraintlayout/compose/e2;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMotionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutKt$MotionLayout$contentDelegate$2\n+ 2 MotionCarousel.kt\nandroidx/constraintlayout/compose/MotionCarouselKt\n*L\n1#1,276:1\n233#2,4:277\n247#2:281\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/e2;",
        "",
        "d",
        "(Landroidx/constraintlayout/compose/e2;Landroidx/compose/runtime/h0;I)V",
        "androidx/constraintlayout/compose/d2$b"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nMotionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutKt$MotionLayout$contentDelegate$2\n+ 2 MotionCarousel.kt\nandroidx/constraintlayout/compose/MotionCarouselKt\n*L\n1#1,276:1\n233#2,4:277\n247#2:281\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/runtime/e5;

.field final synthetic c:Landroidx/constraintlayout/compose/c1;

.field final synthetic d:Landroidx/compose/ui/node/h2;

.field final synthetic e:I

.field final synthetic f:I

.field final synthetic g:Landroidx/compose/runtime/d9;

.field final synthetic h:Ljava/lang/String;

.field final synthetic i:Z

.field final synthetic j:I

.field final synthetic k:Landroidx/compose/runtime/c5;


# direct methods
.method public constructor <init>(Landroidx/compose/runtime/e5;Landroidx/constraintlayout/compose/c1;Landroidx/compose/ui/node/h2;IILandroidx/compose/runtime/d9;Ljava/lang/String;ZILandroidx/compose/runtime/c5;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/v1$b;->b:Landroidx/compose/runtime/e5;

    .line 3
    iput-object p2, p0, Landroidx/constraintlayout/compose/v1$b;->c:Landroidx/constraintlayout/compose/c1;

    .line 5
    iput-object p3, p0, Landroidx/constraintlayout/compose/v1$b;->d:Landroidx/compose/ui/node/h2;

    .line 7
    iput p4, p0, Landroidx/constraintlayout/compose/v1$b;->e:I

    .line 9
    iput p5, p0, Landroidx/constraintlayout/compose/v1$b;->f:I

    .line 11
    iput-object p6, p0, Landroidx/constraintlayout/compose/v1$b;->g:Landroidx/compose/runtime/d9;

    .line 13
    iput-object p7, p0, Landroidx/constraintlayout/compose/v1$b;->h:Ljava/lang/String;

    .line 15
    iput-boolean p8, p0, Landroidx/constraintlayout/compose/v1$b;->i:Z

    .line 17
    iput p9, p0, Landroidx/constraintlayout/compose/v1$b;->j:I

    .line 19
    iput-object p10, p0, Landroidx/constraintlayout/compose/v1$b;->k:Landroidx/compose/runtime/c5;

    .line 21
    const/4 p1, 0x3

    .line 22
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 25
    return-void
.end method


# virtual methods
.method public final d(Landroidx/constraintlayout/compose/e2;Landroidx/compose/runtime/h0;I)V
    .locals 9
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:264)"

    .line 9
    const v1, -0x163cbd7

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p3, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    iget-object p3, p0, Landroidx/constraintlayout/compose/v1$b;->b:Landroidx/compose/runtime/e5;

    .line 18
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    invoke-interface {p3, v0}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 23
    iget-object p3, p0, Landroidx/constraintlayout/compose/v1$b;->c:Landroidx/constraintlayout/compose/c1;

    .line 25
    invoke-virtual {p3}, Landroidx/constraintlayout/compose/c1;->d()Lkotlin/jvm/functions/Function0;

    .line 28
    move-result-object p3

    .line 29
    if-nez p3, :cond_1

    .line 31
    iget-object p3, p0, Landroidx/constraintlayout/compose/v1$b;->d:Landroidx/compose/ui/node/h2;

    .line 33
    invoke-virtual {p3}, Landroidx/compose/ui/node/h2;->a()Ljava/lang/Object;

    .line 36
    move-result-object p3

    .line 37
    sget-object v0, Landroidx/constraintlayout/compose/o;->Unknown:Landroidx/constraintlayout/compose/o;

    .line 39
    if-ne p3, v0, :cond_1

    .line 41
    iget-object p3, p0, Landroidx/constraintlayout/compose/v1$b;->d:Landroidx/compose/ui/node/h2;

    .line 43
    sget-object v0, Landroidx/constraintlayout/compose/o;->Content:Landroidx/constraintlayout/compose/o;

    .line 45
    invoke-virtual {p3, v0}, Landroidx/compose/ui/node/h2;->b(Ljava/lang/Object;)V

    .line 48
    :cond_1
    const p3, -0x6e87f549

    .line 51
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 54
    const p3, 0x46c1cecc

    .line 57
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 60
    const/4 p3, 0x0

    .line 61
    move v0, p3

    .line 62
    :goto_0
    iget v1, p0, Landroidx/constraintlayout/compose/v1$b;->e:I

    .line 64
    if-ge v0, v1, :cond_3

    .line 66
    iget-object v1, p0, Landroidx/constraintlayout/compose/v1$b;->k:Landroidx/compose/runtime/c5;

    .line 68
    invoke-interface {v1}, Landroidx/compose/runtime/b3;->h()I

    .line 71
    move-result v1

    .line 72
    add-int/2addr v1, v0

    .line 73
    iget v2, p0, Landroidx/constraintlayout/compose/v1$b;->f:I

    .line 75
    sub-int v6, v1, v2

    .line 77
    const/4 v7, 0x1

    .line 78
    if-ltz v6, :cond_2

    .line 80
    iget-object v1, p0, Landroidx/constraintlayout/compose/v1$b;->g:Landroidx/compose/runtime/d9;

    .line 82
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 85
    move-result-object v1

    .line 86
    check-cast v1, Landroidx/constraintlayout/compose/a2;

    .line 88
    invoke-interface {v1}, Landroidx/constraintlayout/compose/a2;->count()I

    .line 91
    move-result v1

    .line 92
    if-ge v6, v1, :cond_2

    .line 94
    move v1, v7

    .line 95
    goto :goto_1

    .line 96
    :cond_2
    move v1, p3

    .line 97
    :goto_1
    iget-object v4, p0, Landroidx/constraintlayout/compose/v1$b;->h:Ljava/lang/String;

    .line 99
    iget-boolean v8, p0, Landroidx/constraintlayout/compose/v1$b;->i:Z

    .line 101
    move v5, v0

    .line 102
    new-instance v0, Landroidx/constraintlayout/compose/v1$g;

    .line 104
    iget-object v2, p0, Landroidx/constraintlayout/compose/v1$b;->g:Landroidx/compose/runtime/d9;

    .line 106
    move-object v3, p1

    .line 107
    invoke-direct/range {v0 .. v6}, Landroidx/constraintlayout/compose/v1$g;-><init>(ZLandroidx/compose/runtime/d9;Landroidx/constraintlayout/compose/e2;Ljava/lang/String;II)V

    .line 110
    move-object v1, v4

    .line 111
    const/16 v2, 0x36

    .line 113
    const v3, -0x786c17f5

    .line 116
    invoke-static {v3, v7, v0, p2, v2}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 119
    move-result-object v3

    .line 120
    iget v0, p0, Landroidx/constraintlayout/compose/v1$b;->j:I

    .line 122
    shr-int/lit8 v0, v0, 0xc

    .line 124
    and-int/lit8 v2, v0, 0x70

    .line 126
    or-int/lit16 v2, v2, 0xc00

    .line 128
    and-int/lit16 v0, v0, 0x380

    .line 130
    or-int/2addr v0, v2

    .line 131
    move v2, v5

    .line 132
    move v5, v0

    .line 133
    move v0, v2

    .line 134
    move-object v4, p2

    .line 135
    move v2, v8

    .line 136
    invoke-static/range {v0 .. v5}, Landroidx/constraintlayout/compose/v1;->a(ILjava/lang/String;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 139
    move v5, v0

    .line 140
    add-int/lit8 v0, v5, 0x1

    .line 142
    goto :goto_0

    .line 143
    :cond_3
    move-object v4, p2

    .line 144
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 147
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 150
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 153
    move-result p1

    .line 154
    if-eqz p1, :cond_4

    .line 156
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 159
    :cond_4
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/constraintlayout/compose/e2;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/constraintlayout/compose/v1$b;->d(Landroidx/constraintlayout/compose/e2;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method
