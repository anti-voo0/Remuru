.class public final Landroidx/compose/foundation/layout/d8$b;
.super Ljava/lang/Object;
.source "Padding.kt"

# interfaces
.implements Landroidx/compose/foundation/layout/g8;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/layout/d8;->A(Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/layout/g8;)Landroidx/compose/foundation/layout/g8;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingKt$plus$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,520:1\n49#2:521\n49#2:522\n49#2:523\n49#2:524\n*S KotlinDebug\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingKt$plus$1\n*L\n253#1:521\n257#1:522\n260#1:523\n264#1:524\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u0008\u00a8\u0006\u000b"
    }
    d2 = {
        "androidx/compose/foundation/layout/d8$b",
        "Landroidx/compose/foundation/layout/g8;",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Landroidx/compose/ui/unit/i;",
        "b",
        "(Landroidx/compose/ui/unit/x;)F",
        "d",
        "()F",
        "c",
        "a",
        "foundation-layout"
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
        "SMAP\nPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingKt$plus$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,520:1\n49#2:521\n49#2:522\n49#2:523\n49#2:524\n*S KotlinDebug\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingKt$plus$1\n*L\n253#1:521\n257#1:522\n260#1:523\n264#1:524\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/foundation/layout/g8;

.field final synthetic c:Landroidx/compose/foundation/layout/g8;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/layout/g8;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/layout/d8$b;->b:Landroidx/compose/foundation/layout/g8;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/layout/d8$b;->c:Landroidx/compose/foundation/layout/g8;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public a()F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/d8$b;->b:Landroidx/compose/foundation/layout/g8;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/layout/g8;->a()F

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/layout/d8$b;->c:Landroidx/compose/foundation/layout/g8;

    .line 9
    invoke-interface {v1}, Landroidx/compose/foundation/layout/g8;->a()F

    .line 12
    move-result v1

    .line 13
    add-float/2addr v1, v0

    .line 14
    return v1
.end method

.method public b(Landroidx/compose/ui/unit/x;)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/d8$b;->b:Landroidx/compose/foundation/layout/g8;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/foundation/layout/g8;->b(Landroidx/compose/ui/unit/x;)F

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/layout/d8$b;->c:Landroidx/compose/foundation/layout/g8;

    .line 9
    invoke-interface {v1, p1}, Landroidx/compose/foundation/layout/g8;->b(Landroidx/compose/ui/unit/x;)F

    .line 12
    move-result p1

    .line 13
    add-float/2addr p1, v0

    .line 14
    return p1
.end method

.method public c(Landroidx/compose/ui/unit/x;)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/d8$b;->b:Landroidx/compose/foundation/layout/g8;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/foundation/layout/g8;->c(Landroidx/compose/ui/unit/x;)F

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/layout/d8$b;->c:Landroidx/compose/foundation/layout/g8;

    .line 9
    invoke-interface {v1, p1}, Landroidx/compose/foundation/layout/g8;->c(Landroidx/compose/ui/unit/x;)F

    .line 12
    move-result p1

    .line 13
    add-float/2addr p1, v0

    .line 14
    return p1
.end method

.method public d()F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/d8$b;->b:Landroidx/compose/foundation/layout/g8;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/layout/g8;->d()F

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/layout/d8$b;->c:Landroidx/compose/foundation/layout/g8;

    .line 9
    invoke-interface {v1}, Landroidx/compose/foundation/layout/g8;->d()F

    .line 12
    move-result v1

    .line 13
    add-float/2addr v1, v0

    .line 14
    return v1
.end method
