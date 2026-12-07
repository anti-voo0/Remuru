.class final Landroidx/compose/animation/k2$c;
.super Lkotlin/jvm/internal/Lambda;
.source "AnimationModifier.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/k2;->i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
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
    value = "SMAP\nAnimationModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationModifier.kt\nandroidx/compose/animation/SizeAnimationModifierNode$measure$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,281:1\n30#2:282\n80#3:283\n*S KotlinDebug\n*F\n+ 1 AnimationModifier.kt\nandroidx/compose/animation/SizeAnimationModifierNode$measure$2\n*L\n224#1:282\n224#1:283\n*E\n"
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
        "SMAP\nAnimationModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationModifier.kt\nandroidx/compose/animation/SizeAnimationModifierNode$measure$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,281:1\n30#2:282\n80#3:283\n*S KotlinDebug\n*F\n+ 1 AnimationModifier.kt\nandroidx/compose/animation/SizeAnimationModifierNode$measure$2\n*L\n224#1:282\n224#1:283\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/animation/k2;

.field final synthetic c:J

.field final synthetic d:I

.field final synthetic e:I

.field final synthetic f:Landroidx/compose/ui/layout/h1;

.field final synthetic g:Landroidx/compose/ui/layout/t2;


# direct methods
.method constructor <init>(Landroidx/compose/animation/k2;JIILandroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/k2$c;->b:Landroidx/compose/animation/k2;

    .line 3
    iput-wide p2, p0, Landroidx/compose/animation/k2$c;->c:J

    .line 5
    iput p4, p0, Landroidx/compose/animation/k2$c;->d:I

    .line 7
    iput p5, p0, Landroidx/compose/animation/k2$c;->e:I

    .line 9
    iput-object p6, p0, Landroidx/compose/animation/k2$c;->f:Landroidx/compose/ui/layout/h1;

    .line 11
    iput-object p7, p0, Landroidx/compose/animation/k2$c;->g:Landroidx/compose/ui/layout/t2;

    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 17
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/layout/t2$a;)V
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/k2$c;->b:Landroidx/compose/animation/k2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/k2;->hc()Landroidx/compose/ui/e;

    .line 6
    move-result-object v1

    .line 7
    iget-wide v2, p0, Landroidx/compose/animation/k2$c;->c:J

    .line 9
    iget v0, p0, Landroidx/compose/animation/k2$c;->d:I

    .line 11
    iget v4, p0, Landroidx/compose/animation/k2$c;->e:I

    .line 13
    int-to-long v5, v0

    .line 14
    const/16 v0, 0x20

    .line 16
    shl-long/2addr v5, v0

    .line 17
    int-to-long v7, v4

    .line 18
    const-wide v9, 0xffffffffL

    .line 23
    and-long/2addr v7, v9

    .line 24
    or-long v4, v5, v7

    .line 26
    iget-object v0, p0, Landroidx/compose/animation/k2$c;->f:Landroidx/compose/ui/layout/h1;

    .line 28
    invoke-interface {v0}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 31
    move-result-object v6

    .line 32
    invoke-interface/range {v1 .. v6}, Landroidx/compose/ui/e;->a(JJLandroidx/compose/ui/unit/x;)J

    .line 35
    move-result-wide v9

    .line 36
    iget-object v8, p0, Landroidx/compose/animation/k2$c;->g:Landroidx/compose/ui/layout/t2;

    .line 38
    const/4 v12, 0x2

    .line 39
    const/4 v13, 0x0

    .line 40
    const/4 v11, 0x0

    .line 41
    move-object v7, p1

    .line 42
    invoke-static/range {v7 .. v13}, Landroidx/compose/ui/layout/t2$a;->T(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JFILjava/lang/Object;)V

    .line 45
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/layout/t2$a;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/animation/k2$c;->d(Landroidx/compose/ui/layout/t2$a;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
