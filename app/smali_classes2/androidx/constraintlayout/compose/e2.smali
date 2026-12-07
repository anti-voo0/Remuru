.class public final Landroidx/constraintlayout/compose/e2;
.super Ljava/lang/Object;
.source "MotionLayout.kt"


# annotations
.annotation runtime Landroidx/compose/foundation/layout/f7;
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation build Landroidx/constraintlayout/compose/s0;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/compose/e2$a;,
        Landroidx/constraintlayout/compose/e2$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMotionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutScope\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1651:1\n135#2:1652\n1225#3,6:1653\n169#4:1659\n169#4:1660\n*S KotlinDebug\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutScope\n*L\n707#1:1652\n874#1:1653,6\n898#1:1659\n956#1:1660\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0007\u0018\u00002\u00020\u0001:\u000224B\u0019\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007JQ\u0010\u0012\u001a\u00020\u0008*\u00020\u00082\u0006\u0010\t\u001a\u00020\u000126\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u000b\u00a2\u0006\u000c\u0008\u000c\u0012\u0008\u0008\r\u0012\u0004\u0008\u0008(\u000e\u0012\u0013\u0012\u00110\u000b\u00a2\u0006\u000c\u0008\u000c\u0012\u0008\u0008\r\u0012\u0004\u0008\u0008(\u000f\u0012\u0004\u0012\u00020\u00100\n\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J!\u0010\u0018\u001a\u000c\u0012\u0008\u0012\u00060\u0017R\u00020\u00000\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0007\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J#\u0010\u001b\u001a\u00060\u0017R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0014H\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ%\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0014H\u0007\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0014H\u0007\u00a2\u0006\u0004\u0008!\u0010\"J\u001f\u0010$\u001a\u00020#2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0014H\u0007\u00a2\u0006\u0004\u0008$\u0010%J%\u0010\'\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0014H\u0007\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008\'\u0010\"J%\u0010)\u001a\u00020(2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0014H\u0007\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008)\u0010\u001fJ\u0019\u0010+\u001a\u00060*R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008+\u0010,J#\u0010-\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0014\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008-\u0010\u001fJ\u001d\u0010.\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0014\u00a2\u0006\u0004\u0008.\u0010\"J\u001d\u0010/\u001a\u00020#2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0014\u00a2\u0006\u0004\u0008/\u0010%J#\u00100\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0014\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u00080\u0010\"J#\u00101\u001a\u00020(2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0014\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u00081\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u00105\u0082\u0002\u000b\n\u0002\u0008!\n\u0005\u0008\u00a1\u001e0\u0001\u00a8\u00066"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/e2;",
        "",
        "Landroidx/constraintlayout/compose/g2;",
        "measurer",
        "Landroidx/compose/runtime/b5;",
        "motionProgress",
        "<init>",
        "(Landroidx/constraintlayout/compose/g2;Landroidx/compose/runtime/b5;)V",
        "Landroidx/compose/ui/g0;",
        "layoutId",
        "Lkotlin/Function2;",
        "Lo0/j;",
        "Lkotlin/ParameterName;",
        "name",
        "startBounds",
        "endBounds",
        "",
        "onBoundsChanged",
        "p",
        "(Landroidx/compose/ui/g0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;",
        "",
        "id",
        "Landroidx/compose/runtime/d9;",
        "Landroidx/constraintlayout/compose/e2$b;",
        "n",
        "(Ljava/lang/String;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;",
        "tag",
        "o",
        "(Ljava/lang/String;Ljava/lang/String;)Landroidx/constraintlayout/compose/e2$b;",
        "Landroidx/compose/ui/graphics/h2;",
        "i",
        "(Ljava/lang/String;Ljava/lang/String;)J",
        "",
        "k",
        "(Ljava/lang/String;Ljava/lang/String;)F",
        "",
        "m",
        "(Ljava/lang/String;Ljava/lang/String;)I",
        "Landroidx/compose/ui/unit/i;",
        "j",
        "Landroidx/compose/ui/unit/a0;",
        "l",
        "Landroidx/constraintlayout/compose/e2$a;",
        "h",
        "(Ljava/lang/String;)Landroidx/constraintlayout/compose/e2$a;",
        "c",
        "e",
        "g",
        "d",
        "f",
        "a",
        "Landroidx/constraintlayout/compose/g2;",
        "b",
        "Landroidx/compose/runtime/b5;",
        "constraintlayout-compose_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nMotionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutScope\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1651:1\n135#2:1652\n1225#3,6:1653\n169#4:1659\n169#4:1660\n*S KotlinDebug\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutScope\n*L\n707#1:1652\n874#1:1653,6\n898#1:1659\n956#1:1660\n*E\n"
    }
.end annotation


# static fields
.field public static final c:I = 0x8


# instance fields
.field private final a:Landroidx/constraintlayout/compose/g2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/runtime/b5;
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

.method public constructor <init>(Landroidx/constraintlayout/compose/g2;Landroidx/compose/runtime/b5;)V
    .locals 0
    .param p1    # Landroidx/constraintlayout/compose/g2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/b5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/constraintlayout/compose/e2;->a:Landroidx/constraintlayout/compose/g2;

    .line 6
    iput-object p2, p0, Landroidx/constraintlayout/compose/e2;->b:Landroidx/compose/runtime/b5;

    .line 8
    return-void
.end method

.method public static final synthetic a(Landroidx/constraintlayout/compose/e2;)Landroidx/constraintlayout/compose/g2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/constraintlayout/compose/e2;->a:Landroidx/constraintlayout/compose/g2;

    .line 3
    return-object p0
.end method

.method public static final synthetic b(Landroidx/constraintlayout/compose/e2;)Landroidx/compose/runtime/b5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/constraintlayout/compose/e2;->b:Landroidx/compose/runtime/b5;

    .line 3
    return-object p0
.end method


# virtual methods
.method public final c(Ljava/lang/String;Ljava/lang/String;)J
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/e2;->a:Landroidx/constraintlayout/compose/g2;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/compose/e2;->b:Landroidx/compose/runtime/b5;

    .line 5
    invoke-interface {v1}, Landroidx/compose/runtime/b5;->d()F

    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, p1, p2, v1}, Landroidx/constraintlayout/compose/g2;->G(Ljava/lang/String;Ljava/lang/String;F)J

    .line 12
    move-result-wide p1

    .line 13
    return-wide p1
.end method

.method public final d(Ljava/lang/String;Ljava/lang/String;)F
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/e2;->a:Landroidx/constraintlayout/compose/g2;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/compose/e2;->b:Landroidx/compose/runtime/b5;

    .line 5
    invoke-interface {v1}, Landroidx/compose/runtime/b5;->d()F

    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, p1, p2, v1}, Landroidx/constraintlayout/compose/g2;->H(Ljava/lang/String;Ljava/lang/String;F)F

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final e(Ljava/lang/String;Ljava/lang/String;)F
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/e2;->a:Landroidx/constraintlayout/compose/g2;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/compose/e2;->b:Landroidx/compose/runtime/b5;

    .line 5
    invoke-interface {v1}, Landroidx/compose/runtime/b5;->d()F

    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, p1, p2, v1}, Landroidx/constraintlayout/compose/g2;->H(Ljava/lang/String;Ljava/lang/String;F)F

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final f(Ljava/lang/String;Ljava/lang/String;)J
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/e2;->a:Landroidx/constraintlayout/compose/g2;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/compose/e2;->b:Landroidx/compose/runtime/b5;

    .line 5
    invoke-interface {v1}, Landroidx/compose/runtime/b5;->d()F

    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, p1, p2, v1}, Landroidx/constraintlayout/compose/g2;->H(Ljava/lang/String;Ljava/lang/String;F)F

    .line 12
    move-result p1

    .line 13
    const-wide v0, 0x100000000L

    .line 18
    invoke-static {v0, v1, p1}, Landroidx/compose/ui/unit/b0;->v(JF)J

    .line 21
    move-result-wide p1

    .line 22
    return-wide p1
.end method

.method public final g(Ljava/lang/String;Ljava/lang/String;)I
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/e2;->a:Landroidx/constraintlayout/compose/g2;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/compose/e2;->b:Landroidx/compose/runtime/b5;

    .line 5
    invoke-interface {v1}, Landroidx/compose/runtime/b5;->d()F

    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, p1, p2, v1}, Landroidx/constraintlayout/compose/g2;->H(Ljava/lang/String;Ljava/lang/String;F)F

    .line 12
    move-result p1

    .line 13
    float-to-int p1, p1

    .line 14
    return p1
.end method

.method public final h(Ljava/lang/String;)Landroidx/constraintlayout/compose/e2$a;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/compose/e2$a;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/constraintlayout/compose/e2$a;-><init>(Landroidx/constraintlayout/compose/e2;Ljava/lang/String;)V

    .line 6
    return-object v0
.end method

.method public final i(Ljava/lang/String;Ljava/lang/String;)J
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "Deprecated for naming consistency"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "customColor(id, name)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/e2;->a:Landroidx/constraintlayout/compose/g2;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/compose/e2;->b:Landroidx/compose/runtime/b5;

    .line 5
    invoke-interface {v1}, Landroidx/compose/runtime/b5;->d()F

    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, p1, p2, v1}, Landroidx/constraintlayout/compose/g2;->G(Ljava/lang/String;Ljava/lang/String;F)J

    .line 12
    move-result-wide p1

    .line 13
    return-wide p1
.end method

.method public final j(Ljava/lang/String;Ljava/lang/String;)F
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "Deprecated for naming consistency"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "customDistance(id, name)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/e2;->a:Landroidx/constraintlayout/compose/g2;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/compose/e2;->b:Landroidx/compose/runtime/b5;

    .line 5
    invoke-interface {v1}, Landroidx/compose/runtime/b5;->d()F

    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, p1, p2, v1}, Landroidx/constraintlayout/compose/g2;->H(Ljava/lang/String;Ljava/lang/String;F)F

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final k(Ljava/lang/String;Ljava/lang/String;)F
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "Deprecated for naming consistency"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "customFloat(id, name)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/e2;->a:Landroidx/constraintlayout/compose/g2;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/compose/e2;->b:Landroidx/compose/runtime/b5;

    .line 5
    invoke-interface {v1}, Landroidx/compose/runtime/b5;->d()F

    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, p1, p2, v1}, Landroidx/constraintlayout/compose/g2;->H(Ljava/lang/String;Ljava/lang/String;F)F

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final l(Ljava/lang/String;Ljava/lang/String;)J
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "Deprecated for naming consistency"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "customFontSize(id, name)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/e2;->a:Landroidx/constraintlayout/compose/g2;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/compose/e2;->b:Landroidx/compose/runtime/b5;

    .line 5
    invoke-interface {v1}, Landroidx/compose/runtime/b5;->d()F

    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, p1, p2, v1}, Landroidx/constraintlayout/compose/g2;->H(Ljava/lang/String;Ljava/lang/String;F)F

    .line 12
    move-result p1

    .line 13
    const-wide v0, 0x100000000L

    .line 18
    invoke-static {v0, v1, p1}, Landroidx/compose/ui/unit/b0;->v(JF)J

    .line 21
    move-result-wide p1

    .line 22
    return-wide p1
.end method

.method public final m(Ljava/lang/String;Ljava/lang/String;)I
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "Deprecated for naming consistency"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "customInt(id, name)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/e2;->a:Landroidx/constraintlayout/compose/g2;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/compose/e2;->b:Landroidx/compose/runtime/b5;

    .line 5
    invoke-interface {v1}, Landroidx/compose/runtime/b5;->d()F

    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, p1, p2, v1}, Landroidx/constraintlayout/compose/g2;->H(Ljava/lang/String;Ljava/lang/String;F)F

    .line 12
    move-result p1

    .line 13
    float-to-int p1, p1

    .line 14
    return p1
.end method

.method public final n(Ljava/lang/String;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;
    .locals 3
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/constraintlayout/compose/e2$b;",
            ">;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Unnecessary composable, name is also inconsistent for custom properties"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "customProperties(id)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.constraintlayout.compose.MotionLayoutScope.motionProperties (MotionLayout.kt:873)"

    .line 9
    const v1, -0x547a4065

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p3, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    and-int/lit8 v0, p3, 0xe

    .line 18
    xor-int/lit8 v0, v0, 0x6

    .line 20
    const/4 v1, 0x4

    .line 21
    if-le v0, v1, :cond_1

    .line 23
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 29
    :cond_1
    and-int/lit8 p3, p3, 0x6

    .line 31
    if-ne p3, v1, :cond_3

    .line 33
    :cond_2
    const/4 p3, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_3
    const/4 p3, 0x0

    .line 36
    :goto_0
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 39
    move-result-object v0

    .line 40
    if-nez p3, :cond_4

    .line 42
    sget-object p3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 44
    invoke-virtual {p3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 47
    move-result-object p3

    .line 48
    if-ne v0, p3, :cond_5

    .line 50
    :cond_4
    new-instance p3, Landroidx/constraintlayout/compose/e2$b;

    .line 52
    const/4 v0, 0x0

    .line 53
    invoke-direct {p3, p0, p1, v0}, Landroidx/constraintlayout/compose/e2$b;-><init>(Landroidx/constraintlayout/compose/e2;Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    const/4 p1, 0x2

    .line 57
    invoke-static {p3, v0, p1, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 60
    move-result-object v0

    .line 61
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 64
    :cond_5
    check-cast v0, Landroidx/compose/runtime/e5;

    .line 66
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 69
    move-result p1

    .line 70
    if-eqz p1, :cond_6

    .line 72
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 75
    :cond_6
    return-object v0
.end method

.method public final o(Ljava/lang/String;Ljava/lang/String;)Landroidx/constraintlayout/compose/e2$b;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "Deprecated for naming consistency"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "customProperties(id)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/compose/e2$b;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/constraintlayout/compose/e2$b;-><init>(Landroidx/constraintlayout/compose/e2;Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    return-object v0
.end method

.method public final p(Landroidx/compose/ui/g0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;
    .locals 2
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Ljava/lang/Object;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Lo0/j;",
            "-",
            "Lo0/j;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/platform/l2;->e()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance v0, Landroidx/constraintlayout/compose/e2$c;

    .line 9
    invoke-direct {v0, p2, p3}, Landroidx/constraintlayout/compose/e2$c;-><init>(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {}, Landroidx/compose/ui/platform/l2;->b()Lkotlin/jvm/functions/Function1;

    .line 16
    move-result-object v0

    .line 17
    :goto_0
    new-instance v1, Landroidx/constraintlayout/compose/e2$d;

    .line 19
    invoke-direct {v1, p2, p0, p3}, Landroidx/constraintlayout/compose/e2$d;-><init>(Ljava/lang/Object;Landroidx/constraintlayout/compose/e2;Lkotlin/jvm/functions/Function2;)V

    .line 22
    invoke-static {p1, v0, v1}, Landroidx/compose/ui/n;->f(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
