.class final Landroidx/compose/animation/n1$a;
.super Ljava/lang/Object;
.source "RenderInTransitionOverlayNodeElement.kt"

# interfaces
.implements Landroidx/compose/animation/a1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/animation/n1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRenderInTransitionOverlayNodeElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderInTransitionOverlayNodeElement.kt\nandroidx/compose/animation/RenderInTransitionOverlayNode$LayerWithRenderer\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,192:1\n65#2:193\n69#2:196\n60#3:194\n70#3:197\n22#4:195\n120#5,7:198\n*S KotlinDebug\n*F\n+ 1 RenderInTransitionOverlayNodeElement.kt\nandroidx/compose/animation/RenderInTransitionOverlayNode$LayerWithRenderer\n*L\n129#1:193\n129#1:196\n129#1:194\n129#1:197\n129#1:195\n129#1:198,7\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0004\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000eR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000b\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/compose/animation/n1$a;",
        "Landroidx/compose/animation/a1;",
        "Landroidx/compose/ui/graphics/layer/c;",
        "layer",
        "<init>",
        "(Landroidx/compose/animation/n1;Landroidx/compose/ui/graphics/layer/c;)V",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "drawScope",
        "",
        "b",
        "(Landroidx/compose/ui/graphics/drawscope/f;)V",
        "a",
        "Landroidx/compose/ui/graphics/layer/c;",
        "c",
        "()Landroidx/compose/ui/graphics/layer/c;",
        "Landroidx/compose/animation/x1;",
        "()Landroidx/compose/animation/x1;",
        "parentState",
        "",
        "getZIndex",
        "()F",
        "zIndex",
        "animation"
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
        "SMAP\nRenderInTransitionOverlayNodeElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderInTransitionOverlayNodeElement.kt\nandroidx/compose/animation/RenderInTransitionOverlayNode$LayerWithRenderer\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,192:1\n65#2:193\n69#2:196\n60#3:194\n70#3:197\n22#4:195\n120#5,7:198\n*S KotlinDebug\n*F\n+ 1 RenderInTransitionOverlayNodeElement.kt\nandroidx/compose/animation/RenderInTransitionOverlayNode$LayerWithRenderer\n*L\n129#1:193\n129#1:196\n129#1:194\n129#1:197\n129#1:195\n129#1:198,7\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/compose/ui/graphics/layer/c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field final synthetic b:Landroidx/compose/animation/n1;


# direct methods
.method public constructor <init>(Landroidx/compose/animation/n1;Landroidx/compose/ui/graphics/layer/c;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/n1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/graphics/layer/c;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/n1$a;->b:Landroidx/compose/animation/n1;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p2, p0, Landroidx/compose/animation/n1$a;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 8
    return-void
.end method


# virtual methods
.method public a()Landroidx/compose/animation/x1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n1$a;->b:Landroidx/compose/animation/n1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/n1;->lc()Landroidx/compose/animation/x1;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public b(Landroidx/compose/ui/graphics/drawscope/f;)V
    .locals 6
    .param p1    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n1$a;->b:Landroidx/compose/animation/n1;

    .line 3
    invoke-static {v0}, Landroidx/compose/animation/n1;->gc(Landroidx/compose/animation/n1;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/animation/n1$a;->b:Landroidx/compose/animation/n1;

    .line 11
    invoke-static {v0}, Landroidx/compose/animation/n1;->hc(Landroidx/compose/animation/n1;)J

    .line 14
    move-result-wide v1

    .line 15
    const/16 v3, 0x20

    .line 17
    shr-long/2addr v1, v3

    .line 18
    long-to-int v1, v1

    .line 19
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 22
    move-result v1

    .line 23
    invoke-static {v0}, Landroidx/compose/animation/n1;->hc(Landroidx/compose/animation/n1;)J

    .line 26
    move-result-wide v2

    .line 27
    const-wide v4, 0xffffffffL

    .line 32
    and-long/2addr v2, v4

    .line 33
    long-to-int v0, v2

    .line 34
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 37
    move-result v0

    .line 38
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 41
    move-result-object v2

    .line 42
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 45
    move-result-object v2

    .line 46
    invoke-interface {v2, v1, v0}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 49
    :try_start_0
    iget-object v2, p0, Landroidx/compose/animation/n1$a;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 51
    invoke-static {p1, v2}, Landroidx/compose/ui/graphics/layer/e;->a(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/layer/c;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 57
    move-result-object p1

    .line 58
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 61
    move-result-object p1

    .line 62
    neg-float v1, v1

    .line 63
    neg-float v0, v0

    .line 64
    invoke-interface {p1, v1, v0}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 67
    return-void

    .line 68
    :catchall_0
    move-exception v2

    .line 69
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 72
    move-result-object p1

    .line 73
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 76
    move-result-object p1

    .line 77
    neg-float v1, v1

    .line 78
    neg-float v0, v0

    .line 79
    invoke-interface {p1, v1, v0}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 82
    throw v2

    .line 83
    :cond_0
    return-void
.end method

.method public final c()Landroidx/compose/ui/graphics/layer/c;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n1$a;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 3
    return-object v0
.end method

.method public getZIndex()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n1$a;->b:Landroidx/compose/animation/n1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/n1;->oc()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method
