.class final Landroidx/compose/animation/n$c$a;
.super Lkotlin/jvm/internal/Lambda;
.source "AnimatedContent.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/n$c;->i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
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
    value = "SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$SizeModifierNode$measure$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,959:1\n30#2:960\n80#3:961\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$SizeModifierNode$measure$1\n*L\n693#1:960\n693#1:961\n*E\n"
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
        "SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$SizeModifierNode$measure$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,959:1\n30#2:960\n80#3:961\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$SizeModifierNode$measure$1\n*L\n693#1:960\n693#1:961\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/animation/n$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/n$c<",
            "TS;>;"
        }
    .end annotation
.end field

.field final synthetic c:Landroidx/compose/ui/layout/t2;

.field final synthetic d:J


# direct methods
.method constructor <init>(Landroidx/compose/animation/n$c;Landroidx/compose/ui/layout/t2;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/n$c<",
            "TS;>;",
            "Landroidx/compose/ui/layout/t2;",
            "J)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/n$c$a;->b:Landroidx/compose/animation/n$c;

    .line 3
    iput-object p2, p0, Landroidx/compose/animation/n$c$a;->c:Landroidx/compose/ui/layout/t2;

    .line 5
    iput-wide p3, p0, Landroidx/compose/animation/n$c$a;->d:J

    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 11
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/layout/t2$a;)V
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n$c$a;->b:Landroidx/compose/animation/n$c;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/n$c;->hc()Landroidx/compose/animation/n;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/animation/n;->g()Landroidx/compose/ui/e;

    .line 10
    move-result-object v1

    .line 11
    iget-object v0, p0, Landroidx/compose/animation/n$c$a;->c:Landroidx/compose/ui/layout/t2;

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 16
    move-result v0

    .line 17
    iget-object v2, p0, Landroidx/compose/animation/n$c$a;->c:Landroidx/compose/ui/layout/t2;

    .line 19
    invoke-virtual {v2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 22
    move-result v2

    .line 23
    int-to-long v3, v0

    .line 24
    const/16 v0, 0x20

    .line 26
    shl-long/2addr v3, v0

    .line 27
    int-to-long v5, v2

    .line 28
    const-wide v7, 0xffffffffL

    .line 33
    and-long/2addr v5, v7

    .line 34
    or-long v2, v3, v5

    .line 36
    iget-wide v4, p0, Landroidx/compose/animation/n$c$a;->d:J

    .line 38
    sget-object v6, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 40
    invoke-interface/range {v1 .. v6}, Landroidx/compose/ui/e;->a(JJLandroidx/compose/ui/unit/x;)J

    .line 43
    move-result-wide v9

    .line 44
    iget-object v8, p0, Landroidx/compose/animation/n$c$a;->c:Landroidx/compose/ui/layout/t2;

    .line 46
    const/4 v12, 0x2

    .line 47
    const/4 v13, 0x0

    .line 48
    const/4 v11, 0x0

    .line 49
    move-object v7, p1

    .line 50
    invoke-static/range {v7 .. v13}, Landroidx/compose/ui/layout/t2$a;->T(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JFILjava/lang/Object;)V

    .line 53
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/layout/t2$a;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/animation/n$c$a;->d(Landroidx/compose/ui/layout/t2$a;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
