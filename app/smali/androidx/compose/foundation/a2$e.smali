.class public final Landroidx/compose/foundation/a2$e;
.super Ljava/lang/Object;
.source "Clickable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/a2;->x(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLjava/lang/String;Landroidx/compose/ui/semantics/n;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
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
    value = "SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,2354:1\n1047#2,6:2355\n565#3,13:2361\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n638#1:2355,6\n*E\n"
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
        "SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,2354:1\n1047#2,6:2355\n565#3,13:2361\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n638#1:2355,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/foundation/w3;

.field final synthetic b:Z

.field final synthetic c:Ljava/lang/String;

.field final synthetic d:Landroidx/compose/ui/semantics/n;

.field final synthetic e:Lkotlin/jvm/functions/Function0;

.field final synthetic f:Ljava/lang/String;

.field final synthetic g:Lkotlin/jvm/functions/Function0;

.field final synthetic h:Lkotlin/jvm/functions/Function0;

.field final synthetic i:Z


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/w3;ZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Z)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/a2$e;->a:Landroidx/compose/foundation/w3;

    .line 3
    iput-boolean p2, p0, Landroidx/compose/foundation/a2$e;->b:Z

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/a2$e;->c:Ljava/lang/String;

    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/a2$e;->d:Landroidx/compose/ui/semantics/n;

    .line 9
    iput-object p5, p0, Landroidx/compose/foundation/a2$e;->e:Lkotlin/jvm/functions/Function0;

    .line 11
    iput-object p6, p0, Landroidx/compose/foundation/a2$e;->f:Ljava/lang/String;

    .line 13
    iput-object p7, p0, Landroidx/compose/foundation/a2$e;->g:Lkotlin/jvm/functions/Function0;

    .line 15
    iput-object p8, p0, Landroidx/compose/foundation/a2$e;->h:Lkotlin/jvm/functions/Function0;

    .line 17
    iput-boolean p9, p0, Landroidx/compose/foundation/a2$e;->i:Z

    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
    .locals 16
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x7810
        key = -0x5af0b3b9
        startOffset = 0x7711
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p2

    .line 5
    const v2, -0x5af0b3b9

    .line 8
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 11
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_0

    .line 17
    const/4 v3, -0x1

    .line 18
    const-string v4, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:637)"

    .line 20
    move/from16 v5, p3

    .line 22
    invoke-static {v2, v5, v3, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 25
    :cond_0
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 28
    move-result-object v2

    .line 29
    sget-object v3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 31
    invoke-virtual {v3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 34
    move-result-object v3

    .line 35
    if-ne v2, v3, :cond_1

    .line 37
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    .line 40
    move-result-object v2

    .line 41
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 44
    :cond_1
    move-object v4, v2

    .line 45
    check-cast v4, Landroidx/compose/foundation/interaction/j;

    .line 47
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 49
    iget-object v3, v0, Landroidx/compose/foundation/a2$e;->a:Landroidx/compose/foundation/w3;

    .line 51
    invoke-static {v2, v4, v3}, Landroidx/compose/foundation/a4;->e(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/h;Landroidx/compose/foundation/w3;)Landroidx/compose/ui/g0;

    .line 54
    move-result-object v2

    .line 55
    new-instance v3, Landroidx/compose/foundation/e2;

    .line 57
    iget-boolean v7, v0, Landroidx/compose/foundation/a2$e;->b:Z

    .line 59
    iget-object v8, v0, Landroidx/compose/foundation/a2$e;->c:Ljava/lang/String;

    .line 61
    iget-object v9, v0, Landroidx/compose/foundation/a2$e;->d:Landroidx/compose/ui/semantics/n;

    .line 63
    iget-object v10, v0, Landroidx/compose/foundation/a2$e;->e:Lkotlin/jvm/functions/Function0;

    .line 65
    iget-object v11, v0, Landroidx/compose/foundation/a2$e;->f:Ljava/lang/String;

    .line 67
    iget-object v12, v0, Landroidx/compose/foundation/a2$e;->g:Lkotlin/jvm/functions/Function0;

    .line 69
    iget-object v13, v0, Landroidx/compose/foundation/a2$e;->h:Lkotlin/jvm/functions/Function0;

    .line 71
    iget-boolean v14, v0, Landroidx/compose/foundation/a2$e;->i:Z

    .line 73
    const/4 v5, 0x0

    .line 74
    const/4 v6, 0x0

    .line 75
    const/4 v15, 0x0

    .line 76
    invoke-direct/range {v3 .. v15}, Landroidx/compose/foundation/e2;-><init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 79
    invoke-interface {v2, v3}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 82
    move-result-object v2

    .line 83
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 86
    move-result v3

    .line 87
    if-eqz v3, :cond_2

    .line 89
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 92
    :cond_2
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->J()V

    .line 95
    return-object v2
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
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/a2$e;->d(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
