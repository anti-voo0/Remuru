.class public final Lc1/g;
.super Landroid/text/style/CharacterStyle;
.source "ShaderBrushSpan.android.kt"

# interfaces
.implements Landroid/text/style/UpdateAppearance;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nShaderBrushSpan.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShaderBrushSpan.android.kt\nandroidx/compose/ui/text/platform/style/ShaderBrushSpan\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,52:1\n85#2:53\n117#2,2:54\n141#3:56\n*S KotlinDebug\n*F\n+ 1 ShaderBrushSpan.android.kt\nandroidx/compose/ui/text/platform/style/ShaderBrushSpan\n*L\n37#1:53\n37#1:54,2\n40#1:56\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0012\u0010\u0014R+\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019\"\u0004\u0008\u001a\u0010\u001bR\u001c\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u001f\u00a8\u0006!"
    }
    d2 = {
        "Lc1/g;",
        "Landroid/text/style/CharacterStyle;",
        "Landroid/text/style/UpdateAppearance;",
        "Landroidx/compose/ui/graphics/f5;",
        "shaderBrush",
        "",
        "alpha",
        "<init>",
        "(Landroidx/compose/ui/graphics/f5;F)V",
        "Landroid/text/TextPaint;",
        "textPaint",
        "",
        "updateDrawState",
        "(Landroid/text/TextPaint;)V",
        "a",
        "Landroidx/compose/ui/graphics/f5;",
        "c",
        "()Landroidx/compose/ui/graphics/f5;",
        "b",
        "F",
        "()F",
        "Lo0/n;",
        "<set-?>",
        "Landroidx/compose/runtime/e5;",
        "d",
        "()J",
        "e",
        "(J)V",
        "size",
        "Landroidx/compose/runtime/d9;",
        "Landroid/graphics/Shader;",
        "Landroidx/compose/runtime/d9;",
        "shaderState",
        "ui-text"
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
        "SMAP\nShaderBrushSpan.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShaderBrushSpan.android.kt\nandroidx/compose/ui/text/platform/style/ShaderBrushSpan\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,52:1\n85#2:53\n117#2,2:54\n141#3:56\n*S KotlinDebug\n*F\n+ 1 ShaderBrushSpan.android.kt\nandroidx/compose/ui/text/platform/style/ShaderBrushSpan\n*L\n37#1:53\n37#1:54,2\n40#1:56\n*E\n"
    }
.end annotation


# static fields
.field public static final e:I = 0x8


# instance fields
.field private final a:Landroidx/compose/ui/graphics/f5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:F

.field private final c:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Landroid/graphics/Shader;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/graphics/f5;F)V
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/f5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroid/text/style/CharacterStyle;-><init>()V

    .line 4
    iput-object p1, p0, Lc1/g;->a:Landroidx/compose/ui/graphics/f5;

    .line 6
    iput p2, p0, Lc1/g;->b:F

    .line 8
    sget-object p1, Lo0/n;->b:Lo0/n$a;

    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    invoke-static {}, Lo0/n;->a()J

    .line 16
    move-result-wide p1

    .line 17
    invoke-static {p1, p2}, Lo0/n;->c(J)Lo0/n;

    .line 20
    move-result-object p1

    .line 21
    const/4 p2, 0x2

    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-static {p1, v0, p2, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lc1/g;->c:Landroidx/compose/runtime/e5;

    .line 29
    new-instance p1, Lc1/f;

    .line 31
    invoke-direct {p1, p0}, Lc1/f;-><init>(Lc1/g;)V

    .line 34
    invoke-static {p1}, Landroidx/compose/runtime/t8;->e(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lc1/g;->d:Landroidx/compose/runtime/d9;

    .line 40
    return-void
.end method

.method public static synthetic a(Lc1/g;)Landroid/graphics/Shader;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lc1/g;->f(Lc1/g;)Landroid/graphics/Shader;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final f(Lc1/g;)Landroid/graphics/Shader;
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Lc1/g;->d()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 10
    cmp-long v0, v0, v2

    .line 12
    if-nez v0, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p0}, Lc1/g;->d()J

    .line 18
    move-result-wide v0

    .line 19
    invoke-static {v0, v1}, Lo0/n;->v(J)Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    :goto_0
    const/4 p0, 0x0

    .line 26
    return-object p0

    .line 27
    :cond_1
    iget-object v0, p0, Lc1/g;->a:Landroidx/compose/ui/graphics/f5;

    .line 29
    invoke-virtual {p0}, Lc1/g;->d()J

    .line 32
    move-result-wide v1

    .line 33
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/graphics/f5;->d(J)Landroid/graphics/Shader;

    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method


# virtual methods
.method public final b()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lc1/g;->b:F

    .line 3
    return v0
.end method

.method public final c()Landroidx/compose/ui/graphics/f5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lc1/g;->a:Landroidx/compose/ui/graphics/f5;

    .line 3
    return-object v0
.end method

.method public final d()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lc1/g;->c:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lo0/n;

    .line 9
    invoke-virtual {v0}, Lo0/n;->y()J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method public final e(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lc1/g;->c:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1, p2}, Lo0/n;->c(J)Lo0/n;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public updateDrawState(Landroid/text/TextPaint;)V
    .locals 1
    .param p1    # Landroid/text/TextPaint;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lc1/g;->b:F

    .line 3
    invoke-static {p1, v0}, Landroidx/compose/ui/text/platform/p;->a(Landroid/text/TextPaint;F)V

    .line 6
    iget-object v0, p0, Lc1/g;->d:Landroidx/compose/runtime/d9;

    .line 8
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/graphics/Shader;

    .line 14
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 17
    return-void
.end method
