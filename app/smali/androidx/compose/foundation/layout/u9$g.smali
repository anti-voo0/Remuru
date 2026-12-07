.class public final Landroidx/compose/foundation/layout/u9$g;
.super Lkotlin/jvm/internal/Lambda;
.source "InspectableValue.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/layout/u9;->r(Landroidx/compose/ui/g0;FFFF)Landroidx/compose/ui/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/platform/n2;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,156:1\n452#2,6:157\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Landroidx/compose/ui/platform/n2;",
        "",
        "d",
        "(Landroidx/compose/ui/platform/n2;)V",
        "androidx/compose/ui/platform/l2$b"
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
        "SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,156:1\n452#2,6:157\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:F

.field final synthetic c:F

.field final synthetic d:F

.field final synthetic e:F


# direct methods
.method public constructor <init>(FFFF)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/u9$g;->b:F

    .line 3
    iput p2, p0, Landroidx/compose/foundation/layout/u9$g;->c:F

    .line 5
    iput p3, p0, Landroidx/compose/foundation/layout/u9$g;->d:F

    .line 7
    iput p4, p0, Landroidx/compose/foundation/layout/u9$g;->e:F

    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 13
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/platform/n2;)V
    .locals 3

    .prologue
    .line 1
    const-string v0, "requiredSizeIn"

    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/ui/platform/n2;->d(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 9
    move-result-object v0

    .line 10
    iget v1, p0, Landroidx/compose/foundation/layout/u9$g;->b:F

    .line 12
    const-string v2, "minWidth"

    .line 14
    invoke-static {v1, v0, v2, p1}, Landroidx/compose/foundation/g4;->a(FLandroidx/compose/ui/platform/g5;Ljava/lang/String;Landroidx/compose/ui/platform/n2;)Landroidx/compose/ui/platform/g5;

    .line 17
    move-result-object v0

    .line 18
    iget v1, p0, Landroidx/compose/foundation/layout/u9$g;->c:F

    .line 20
    const-string v2, "minHeight"

    .line 22
    invoke-static {v1, v0, v2, p1}, Landroidx/compose/foundation/g4;->a(FLandroidx/compose/ui/platform/g5;Ljava/lang/String;Landroidx/compose/ui/platform/n2;)Landroidx/compose/ui/platform/g5;

    .line 25
    move-result-object v0

    .line 26
    iget v1, p0, Landroidx/compose/foundation/layout/u9$g;->d:F

    .line 28
    const-string v2, "maxWidth"

    .line 30
    invoke-static {v1, v0, v2, p1}, Landroidx/compose/foundation/g4;->a(FLandroidx/compose/ui/platform/g5;Ljava/lang/String;Landroidx/compose/ui/platform/n2;)Landroidx/compose/ui/platform/g5;

    .line 33
    move-result-object p1

    .line 34
    iget v0, p0, Landroidx/compose/foundation/layout/u9$g;->e:F

    .line 36
    invoke-static {v0}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 39
    move-result-object v0

    .line 40
    const-string v1, "maxHeight"

    .line 42
    invoke-virtual {p1, v1, v0}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 45
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/platform/n2;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/layout/u9$g;->d(Landroidx/compose/ui/platform/n2;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
