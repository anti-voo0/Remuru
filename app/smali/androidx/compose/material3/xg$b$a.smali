.class final Landroidx/compose/material3/xg$b$a;
.super Ljava/lang/Object;
.source "FloatingActionButton.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/xg$b;->d(Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/animation/q;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,815:1\n1282#2,6:816\n99#3:822\n96#3,9:823\n106#3:862\n79#4,6:832\n86#4,3:847\n89#4,2:856\n93#4:861\n347#5,9:838\n356#5,3:858\n4206#6,6:850\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1\n*L\n425#1:816,6\n425#1:822\n425#1:823,9\n425#1:862\n425#1:832,6\n425#1:847,3\n425#1:856,2\n425#1:861\n425#1:838,9\n425#1:858,3\n425#1:850,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,815:1\n1282#2,6:816\n99#3:822\n96#3,9:823\n106#3:862\n79#4,6:832\n86#4,3:847\n89#4,2:856\n93#4:861\n347#5,9:838\n356#5,3:858\n4206#6,6:850\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1\n*L\n425#1:816,6\n425#1:822\n425#1:823,9\n425#1:862\n425#1:832,6\n425#1:847,3\n425#1:856,2\n425#1:861\n425#1:838,9\n425#1:858,3\n425#1:850,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/xg$b$a;->a:Lkotlin/jvm/functions/Function2;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method

.method public static d(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final h(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method


# virtual methods
.method public final e(Landroidx/compose/animation/q;Landroidx/compose/runtime/h0;I)V
    .locals 8
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    const-string p1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:424)"

    .line 9
    const v0, -0x2756eeda

    .line 12
    const/4 v1, -0x1

    .line 13
    invoke-static {v0, p3, v1, p1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 18
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 21
    move-result-object p3

    .line 22
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 24
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 27
    move-result-object v0

    .line 28
    if-ne p3, v0, :cond_1

    .line 30
    new-instance p3, Landroidx/compose/material3/yg;

    .line 32
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 35
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 38
    :cond_1
    check-cast p3, Lkotlin/jvm/functions/Function1;

    .line 40
    invoke-static {p1, p3}, Landroidx/compose/ui/semantics/y;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 43
    move-result-object p3

    .line 44
    iget-object v0, p0, Landroidx/compose/material3/xg$b$a;->a:Lkotlin/jvm/functions/Function2;

    .line 46
    sget-object v1, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 48
    invoke-virtual {v1}, Landroidx/compose/foundation/layout/t;->w()Landroidx/compose/foundation/layout/t$e;

    .line 51
    move-result-object v1

    .line 52
    sget-object v2, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 54
    invoke-virtual {v2}, Landroidx/compose/ui/e$a;->w()Landroidx/compose/ui/e$c;

    .line 57
    move-result-object v2

    .line 58
    const/4 v3, 0x0

    .line 59
    invoke-static {v1, v2, p2, v3}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 62
    move-result-object v1

    .line 63
    invoke-static {p2, v3}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 66
    move-result v2

    .line 67
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 70
    move-result-object v4

    .line 71
    invoke-static {p2, p3}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 74
    move-result-object p3

    .line 75
    sget-object v5, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 77
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 80
    move-result-object v6

    .line 81
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 84
    move-result-object v7

    .line 85
    if-eqz v7, :cond_6

    .line 87
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->A()V

    .line 90
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 93
    move-result v7

    .line 94
    if-eqz v7, :cond_2

    .line 96
    invoke-interface {p2, v6}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 99
    goto :goto_0

    .line 100
    :cond_2
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->v()V

    .line 103
    :goto_0
    invoke-static {v5, p2, v1, p2, v4}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 106
    move-result-object v1

    .line 107
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 110
    move-result v4

    .line 111
    if-nez v4, :cond_3

    .line 113
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 116
    move-result-object v4

    .line 117
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    move-result-object v6

    .line 121
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 124
    move-result v4

    .line 125
    if-nez v4, :cond_4

    .line 127
    :cond_3
    invoke-static {v2, p2, v2, v1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 130
    :cond_4
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 133
    move-result-object v1

    .line 134
    invoke-static {p2, p3, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 137
    invoke-static {}, Landroidx/compose/material3/xg;->z()F

    .line 140
    move-result p3

    .line 141
    invoke-static {p1, p3}, Landroidx/compose/foundation/layout/u9;->B(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 144
    move-result-object p1

    .line 145
    const/4 p3, 0x6

    .line 146
    invoke-static {p1, p2, p3}, Landroidx/compose/foundation/layout/x9;->a(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V

    .line 149
    invoke-static {v3, v0, p2}, Landroidx/compose/foundation/r0;->a(ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;)Z

    .line 152
    move-result p1

    .line 153
    if-eqz p1, :cond_5

    .line 155
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 158
    :cond_5
    return-void

    .line 159
    :cond_6
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 162
    const/4 p1, 0x0

    .line 163
    throw p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/animation/q;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/xg$b$a;->e(Landroidx/compose/animation/q;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method
