.class public final Landroidx/compose/foundation/selection/j$c;
.super Ljava/lang/Object;
.source "Clickable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/selection/j;->j(Landroidx/compose/ui/g0;Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Landroidx/compose/ui/g0;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n*L\n1#1,2354:1\n1047#2,6:2355\n516#3,9:2361\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n638#1:2355,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n*L\n1#1,2354:1\n1047#2,6:2355\n516#3,9:2361\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n638#1:2355,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/foundation/w3;

.field final synthetic b:Lx0/a;

.field final synthetic c:Z

.field final synthetic d:Landroidx/compose/ui/semantics/n;

.field final synthetic e:Lkotlin/jvm/functions/Function0;


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/w3;Lx0/a;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/selection/j$c;->a:Landroidx/compose/foundation/w3;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/selection/j$c;->b:Lx0/a;

    .line 5
    iput-boolean p3, p0, Landroidx/compose/foundation/selection/j$c;->c:Z

    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/selection/j$c;->d:Landroidx/compose/ui/semantics/n;

    .line 9
    iput-object p5, p0, Landroidx/compose/foundation/selection/j$c;->e:Lkotlin/jvm/functions/Function0;

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
    .locals 9
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x7810
        key = -0x5af0b3b9
        startOffset = 0x7711
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    const p1, -0x5af0b3b9

    .line 4
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const/4 v0, -0x1

    .line 14
    const-string v1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:637)"

    .line 16
    invoke-static {p1, p3, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 22
    move-result-object p1

    .line 23
    sget-object p3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 25
    invoke-virtual {p3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 28
    move-result-object p3

    .line 29
    if-ne p1, p3, :cond_1

    .line 31
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    .line 34
    move-result-object p1

    .line 35
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 38
    :cond_1
    move-object v2, p1

    .line 39
    check-cast v2, Landroidx/compose/foundation/interaction/j;

    .line 41
    sget-object p1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 43
    iget-object p3, p0, Landroidx/compose/foundation/selection/j$c;->a:Landroidx/compose/foundation/w3;

    .line 45
    invoke-static {p1, v2, p3}, Landroidx/compose/foundation/a4;->e(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/h;Landroidx/compose/foundation/w3;)Landroidx/compose/ui/g0;

    .line 48
    move-result-object p1

    .line 49
    new-instance v0, Landroidx/compose/foundation/selection/o;

    .line 51
    iget-object v1, p0, Landroidx/compose/foundation/selection/j$c;->b:Lx0/a;

    .line 53
    iget-boolean v5, p0, Landroidx/compose/foundation/selection/j$c;->c:Z

    .line 55
    iget-object v6, p0, Landroidx/compose/foundation/selection/j$c;->d:Landroidx/compose/ui/semantics/n;

    .line 57
    iget-object v7, p0, Landroidx/compose/foundation/selection/j$c;->e:Lkotlin/jvm/functions/Function0;

    .line 59
    const/4 v3, 0x0

    .line 60
    const/4 v4, 0x0

    .line 61
    const/4 v8, 0x0

    .line 62
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/selection/o;-><init>(Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 65
    invoke-interface {p1, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 68
    move-result-object p1

    .line 69
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 72
    move-result p3

    .line 73
    if-eqz p3, :cond_2

    .line 75
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 78
    :cond_2
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 81
    return-object p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/g0;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/selection/j$c;->d(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
