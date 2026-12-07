.class public final Landroidx/compose/ui/graphics/drawscope/b$a;
.super Ljava/lang/Object;
.source "CanvasDrawScope.kt"

# interfaces
.implements Landroidx/compose/ui/graphics/drawscope/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/graphics/drawscope/b;->b(Landroidx/compose/ui/graphics/drawscope/d;)Landroidx/compose/ui/graphics/drawscope/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCanvasDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScopeKt$asDrawTransform$1\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/graphics/InlineClassHelperKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,776:1\n57#2:777\n61#2:780\n57#2:786\n61#2:789\n60#3:778\n70#3:781\n53#3,3:783\n60#3:787\n70#3:790\n60#3:796\n70#3:799\n60#3:801\n70#3:804\n60#3:806\n70#3:809\n60#3:811\n70#3:814\n23#4:779\n23#4:788\n23#4:797\n23#4:802\n23#4:807\n23#4:812\n33#5:782\n34#6,4:791\n65#7:795\n69#7:798\n65#7:800\n69#7:803\n65#7:805\n69#7:808\n65#7:810\n69#7:813\n*S KotlinDebug\n*F\n+ 1 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScopeKt$asDrawTransform$1\n*L\n729#1:777\n729#1:780\n730#1:786\n730#1:789\n729#1:778\n729#1:781\n729#1:783,3\n730#1:787\n730#1:790\n758#1:796\n758#1:799\n760#1:801\n760#1:804\n766#1:806\n766#1:809\n768#1:811\n768#1:814\n729#1:779\n730#1:788\n758#1:797\n760#1:802\n766#1:807\n768#1:812\n729#1:782\n730#1:791,4\n758#1:795\n758#1:798\n760#1:800\n760#1:803\n766#1:805\n766#1:808\n768#1:810\n768#1:813\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000A\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J/\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ7\u0010\u000c\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\'\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 R\u0014\u0010$\u001a\u00020!8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\"\u0010#R\u0014\u0010&\u001a\u00020\u00158VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008%\u0010#\u00a8\u0006\'"
    }
    d2 = {
        "androidx/compose/ui/graphics/drawscope/b$a",
        "Landroidx/compose/ui/graphics/drawscope/j;",
        "",
        "left",
        "top",
        "right",
        "bottom",
        "",
        "i",
        "(FFFF)V",
        "Landroidx/compose/ui/graphics/g2;",
        "clipOp",
        "b",
        "(FFFFI)V",
        "Landroidx/compose/ui/graphics/d4;",
        "path",
        "d",
        "(Landroidx/compose/ui/graphics/d4;I)V",
        "c",
        "(FF)V",
        "degrees",
        "Lo0/g;",
        "pivot",
        "h",
        "(FJ)V",
        "scaleX",
        "scaleY",
        "g",
        "(FFJ)V",
        "Landroidx/compose/ui/graphics/v3;",
        "matrix",
        "a",
        "([F)V",
        "Lo0/n;",
        "e",
        "()J",
        "size",
        "d0",
        "center",
        "ui-graphics"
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
        "SMAP\nCanvasDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScopeKt$asDrawTransform$1\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/graphics/InlineClassHelperKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,776:1\n57#2:777\n61#2:780\n57#2:786\n61#2:789\n60#3:778\n70#3:781\n53#3,3:783\n60#3:787\n70#3:790\n60#3:796\n70#3:799\n60#3:801\n70#3:804\n60#3:806\n70#3:809\n60#3:811\n70#3:814\n23#4:779\n23#4:788\n23#4:797\n23#4:802\n23#4:807\n23#4:812\n33#5:782\n34#6,4:791\n65#7:795\n69#7:798\n65#7:800\n69#7:803\n65#7:805\n69#7:808\n65#7:810\n69#7:813\n*S KotlinDebug\n*F\n+ 1 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScopeKt$asDrawTransform$1\n*L\n729#1:777\n729#1:780\n730#1:786\n730#1:789\n729#1:778\n729#1:781\n729#1:783,3\n730#1:787\n730#1:790\n758#1:796\n758#1:799\n760#1:801\n760#1:804\n766#1:806\n766#1:809\n768#1:811\n768#1:814\n729#1:779\n730#1:788\n758#1:797\n760#1:802\n766#1:807\n768#1:812\n729#1:782\n730#1:791,4\n758#1:795\n758#1:798\n760#1:800\n760#1:803\n766#1:805\n766#1:808\n768#1:810\n768#1:813\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/ui/graphics/drawscope/d;


# direct methods
.method constructor <init>(Landroidx/compose/ui/graphics/drawscope/d;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/graphics/drawscope/b$a;->a:Landroidx/compose/ui/graphics/drawscope/d;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a([F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/drawscope/b$a;->a:Landroidx/compose/ui/graphics/drawscope/d;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/ui/graphics/z1;->J([F)V

    .line 10
    return-void
.end method

.method public b(FFFFI)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/drawscope/b$a;->a:Landroidx/compose/ui/graphics/drawscope/d;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 6
    move-result-object v1

    .line 7
    move v2, p1

    .line 8
    move v3, p2

    .line 9
    move v4, p3

    .line 10
    move v5, p4

    .line 11
    move v6, p5

    .line 12
    invoke-interface/range {v1 .. v6}, Landroidx/compose/ui/graphics/z1;->b(FFFFI)V

    .line 15
    return-void
.end method

.method public c(FF)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/drawscope/b$a;->a:Landroidx/compose/ui/graphics/drawscope/d;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/graphics/z1;->c(FF)V

    .line 10
    return-void
.end method

.method public d(Landroidx/compose/ui/graphics/d4;I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/drawscope/b$a;->a:Landroidx/compose/ui/graphics/drawscope/d;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/graphics/z1;->d(Landroidx/compose/ui/graphics/d4;I)V

    .line 10
    return-void
.end method

.method public d0()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/drawscope/b$a;->a:Landroidx/compose/ui/graphics/drawscope/d;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 6
    move-result-wide v0

    .line 7
    invoke-static {v0, v1}, Lo0/o;->b(J)J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public e()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/drawscope/b$a;->a:Landroidx/compose/ui/graphics/drawscope/d;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public g(FFJ)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/drawscope/b$a;->a:Landroidx/compose/ui/graphics/drawscope/d;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 6
    move-result-object v0

    .line 7
    const/16 v1, 0x20

    .line 9
    shr-long v1, p3, v1

    .line 11
    long-to-int v1, v1

    .line 12
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 15
    move-result v2

    .line 16
    const-wide v3, 0xffffffffL

    .line 21
    and-long/2addr p3, v3

    .line 22
    long-to-int p3, p3

    .line 23
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 26
    move-result p4

    .line 27
    invoke-interface {v0, v2, p4}, Landroidx/compose/ui/graphics/z1;->c(FF)V

    .line 30
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/graphics/z1;->s(FF)V

    .line 33
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 36
    move-result p1

    .line 37
    neg-float p1, p1

    .line 38
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 41
    move-result p2

    .line 42
    neg-float p2, p2

    .line 43
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/graphics/z1;->c(FF)V

    .line 46
    return-void
.end method

.method public h(FJ)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/drawscope/b$a;->a:Landroidx/compose/ui/graphics/drawscope/d;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 6
    move-result-object v0

    .line 7
    const/16 v1, 0x20

    .line 9
    shr-long v1, p2, v1

    .line 11
    long-to-int v1, v1

    .line 12
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 15
    move-result v2

    .line 16
    const-wide v3, 0xffffffffL

    .line 21
    and-long/2addr p2, v3

    .line 22
    long-to-int p2, p2

    .line 23
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 26
    move-result p3

    .line 27
    invoke-interface {v0, v2, p3}, Landroidx/compose/ui/graphics/z1;->c(FF)V

    .line 30
    invoke-interface {v0, p1}, Landroidx/compose/ui/graphics/z1;->F(F)V

    .line 33
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 36
    move-result p1

    .line 37
    neg-float p1, p1

    .line 38
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 41
    move-result p2

    .line 42
    neg-float p2, p2

    .line 43
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/graphics/z1;->c(FF)V

    .line 46
    return-void
.end method

.method public i(FFFF)V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/drawscope/b$a;->a:Landroidx/compose/ui/graphics/drawscope/d;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/graphics/drawscope/b$a;->a:Landroidx/compose/ui/graphics/drawscope/d;

    .line 9
    invoke-interface {v1}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 12
    move-result-wide v2

    .line 13
    const/16 v4, 0x20

    .line 15
    shr-long/2addr v2, v4

    .line 16
    long-to-int v2, v2

    .line 17
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 20
    move-result v2

    .line 21
    add-float/2addr p3, p1

    .line 22
    sub-float/2addr v2, p3

    .line 23
    iget-object p3, p0, Landroidx/compose/ui/graphics/drawscope/b$a;->a:Landroidx/compose/ui/graphics/drawscope/d;

    .line 25
    invoke-interface {p3}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 28
    move-result-wide v5

    .line 29
    const-wide v7, 0xffffffffL

    .line 34
    and-long/2addr v5, v7

    .line 35
    long-to-int p3, v5

    .line 36
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 39
    move-result p3

    .line 40
    add-float/2addr p4, p2

    .line 41
    sub-float/2addr p3, p4

    .line 42
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 45
    move-result p4

    .line 46
    int-to-long v2, p4

    .line 47
    invoke-static {p3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 50
    move-result p3

    .line 51
    int-to-long p3, p3

    .line 52
    shl-long/2addr v2, v4

    .line 53
    and-long/2addr p3, v7

    .line 54
    or-long/2addr p3, v2

    .line 55
    shr-long v2, p3, v4

    .line 57
    long-to-int v2, v2

    .line 58
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 61
    move-result v2

    .line 62
    const/4 v3, 0x0

    .line 63
    cmpl-float v2, v2, v3

    .line 65
    if-ltz v2, :cond_0

    .line 67
    and-long v4, p3, v7

    .line 69
    long-to-int v2, v4

    .line 70
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 73
    move-result v2

    .line 74
    cmpl-float v2, v2, v3

    .line 76
    if-ltz v2, :cond_0

    .line 78
    const/4 v2, 0x1

    .line 79
    goto :goto_0

    .line 80
    :cond_0
    const/4 v2, 0x0

    .line 81
    :goto_0
    if-nez v2, :cond_1

    .line 83
    const-string v2, "Width and height must be greater than or equal to zero"

    .line 85
    invoke-static {v2}, Landroidx/compose/ui/graphics/o3;->b(Ljava/lang/String;)V

    .line 88
    :cond_1
    invoke-interface {v1, p3, p4}, Landroidx/compose/ui/graphics/drawscope/d;->h(J)V

    .line 91
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/graphics/z1;->c(FF)V

    .line 94
    return-void
.end method
