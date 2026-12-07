.class public final Landroidx/compose/material/ko$a;
.super Lkotlin/jvm/internal/Lambda;
.source "InspectableValue.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/ko;->A(Landroidx/compose/ui/g0;ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material/zn;FF)Landroidx/compose/ui/g0;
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
    value = "SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 TextFieldDefaults.kt\nandroidx/compose/material/TextFieldDefaults\n*L\n1#1,110:1\n280#2,8:111\n*E\n"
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
        "SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 TextFieldDefaults.kt\nandroidx/compose/material/TextFieldDefaults\n*L\n1#1,110:1\n280#2,8:111\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Z

.field final synthetic c:Z

.field final synthetic d:Landroidx/compose/foundation/interaction/h;

.field final synthetic e:Landroidx/compose/material/zn;

.field final synthetic f:F

.field final synthetic g:F


# direct methods
.method public constructor <init>(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material/zn;FF)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/material/ko$a;->b:Z

    .line 3
    iput-boolean p2, p0, Landroidx/compose/material/ko$a;->c:Z

    .line 5
    iput-object p3, p0, Landroidx/compose/material/ko$a;->d:Landroidx/compose/foundation/interaction/h;

    .line 7
    iput-object p4, p0, Landroidx/compose/material/ko$a;->e:Landroidx/compose/material/zn;

    .line 9
    iput p5, p0, Landroidx/compose/material/ko$a;->f:F

    .line 11
    iput p6, p0, Landroidx/compose/material/ko$a;->g:F

    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 17
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/platform/n2;)V
    .locals 3

    .prologue
    .line 1
    const-string v0, "indicatorLine"

    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/ui/platform/n2;->d(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 9
    move-result-object v0

    .line 10
    iget-boolean v1, p0, Landroidx/compose/material/ko$a;->b:Z

    .line 12
    const-string v2, "enabled"

    .line 14
    invoke-static {v1, v0, v2, p1}, Landroidx/compose/foundation/s1;->a(ZLandroidx/compose/ui/platform/g5;Ljava/lang/String;Landroidx/compose/ui/platform/n2;)Landroidx/compose/ui/platform/g5;

    .line 17
    move-result-object v0

    .line 18
    iget-boolean v1, p0, Landroidx/compose/material/ko$a;->c:Z

    .line 20
    const-string v2, "isError"

    .line 22
    invoke-static {v1, v0, v2, p1}, Landroidx/compose/foundation/s1;->a(ZLandroidx/compose/ui/platform/g5;Ljava/lang/String;Landroidx/compose/ui/platform/n2;)Landroidx/compose/ui/platform/g5;

    .line 25
    move-result-object v0

    .line 26
    const-string v1, "interactionSource"

    .line 28
    iget-object v2, p0, Landroidx/compose/material/ko$a;->d:Landroidx/compose/foundation/interaction/h;

    .line 30
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 33
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 36
    move-result-object v0

    .line 37
    const-string v1, "colors"

    .line 39
    iget-object v2, p0, Landroidx/compose/material/ko$a;->e:Landroidx/compose/material/zn;

    .line 41
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 44
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 47
    move-result-object v0

    .line 48
    iget v1, p0, Landroidx/compose/material/ko$a;->f:F

    .line 50
    const-string v2, "focusedIndicatorLineThickness"

    .line 52
    invoke-static {v1, v0, v2, p1}, Landroidx/compose/foundation/g4;->a(FLandroidx/compose/ui/platform/g5;Ljava/lang/String;Landroidx/compose/ui/platform/n2;)Landroidx/compose/ui/platform/g5;

    .line 55
    move-result-object p1

    .line 56
    iget v0, p0, Landroidx/compose/material/ko$a;->g:F

    .line 58
    invoke-static {v0}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 61
    move-result-object v0

    .line 62
    const-string v1, "unfocusedIndicatorLineThickness"

    .line 64
    invoke-virtual {p1, v1, v0}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 67
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/platform/n2;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/material/ko$a;->d(Landroidx/compose/ui/platform/n2;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
