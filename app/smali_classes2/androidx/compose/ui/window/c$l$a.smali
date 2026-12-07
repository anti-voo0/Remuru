.class final Landroidx/compose/ui/window/c$l$a;
.super Lkotlin/jvm/internal/Lambda;
.source "AndroidPopup.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/window/c$l;->d(Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$popupLayout$1$1$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,1140:1\n1047#2,6:1141\n1047#2,6:1147\n1047#2,6:1155\n568#3,2:1153\n595#3:1186\n81#4,6:1161\n88#4,6:1176\n96#4:1185\n402#5,9:1167\n411#5,3:1182\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$popupLayout$1$1$1$1\n*L\n443#1:1141,6\n445#1:1147,6\n442#1:1155,6\n442#1:1153,2\n442#1:1186\n442#1:1161,6\n442#1:1176,6\n442#1:1185\n442#1:1167,9\n442#1:1182,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "",
        "d",
        "(Landroidx/compose/runtime/h0;I)V"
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
        "SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$popupLayout$1$1$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,1140:1\n1047#2,6:1141\n1047#2,6:1147\n1047#2,6:1155\n568#3,2:1153\n595#3:1186\n81#4,6:1161\n88#4,6:1176\n96#4:1185\n402#5,9:1167\n411#5,3:1182\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$popupLayout$1$1$1$1\n*L\n443#1:1141,6\n445#1:1147,6\n442#1:1155,6\n442#1:1153,2\n442#1:1186\n442#1:1161,6\n442#1:1176,6\n442#1:1185\n442#1:1167,9\n442#1:1182,3\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/window/PopupLayout;

.field final synthetic c:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/ui/window/PopupLayout;Landroidx/compose/runtime/d9;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/window/PopupLayout;",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/window/c$l$a;->b:Landroidx/compose/ui/window/PopupLayout;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/window/c$l$a;->c:Landroidx/compose/runtime/d9;

    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 9
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x550e
        key = 0x3ceea85c
        startOffset = 0x52a6
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p2, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    move v0, v2

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v0, v3

    .line 11
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 13
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_a

    .line 19
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    const-string v0, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:441)"

    .line 27
    const v1, 0x3ceea85c

    .line 30
    const/4 v4, -0x1

    .line 31
    invoke-static {v1, p2, v4, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 34
    :cond_1
    sget-object p2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 36
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 39
    move-result-object v0

    .line 40
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 42
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 45
    move-result-object v4

    .line 46
    if-ne v0, v4, :cond_2

    .line 48
    sget-object v0, Landroidx/compose/ui/window/c$l$a$a;->b:Landroidx/compose/ui/window/c$l$a$a;

    .line 50
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 53
    :cond_2
    check-cast v0, Lkotlin/jvm/functions/Function1;

    .line 55
    const/4 v4, 0x0

    .line 56
    invoke-static {p2, v3, v0, v2, v4}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 59
    move-result-object p2

    .line 60
    iget-object v0, p0, Landroidx/compose/ui/window/c$l$a;->b:Landroidx/compose/ui/window/PopupLayout;

    .line 62
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 65
    move-result v0

    .line 66
    iget-object v2, p0, Landroidx/compose/ui/window/c$l$a;->b:Landroidx/compose/ui/window/PopupLayout;

    .line 68
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 71
    move-result-object v5

    .line 72
    if-nez v0, :cond_3

    .line 74
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 77
    move-result-object v0

    .line 78
    if-ne v5, v0, :cond_4

    .line 80
    :cond_3
    new-instance v5, Landroidx/compose/ui/window/c$l$a$b;

    .line 82
    invoke-direct {v5, v2}, Landroidx/compose/ui/window/c$l$a$b;-><init>(Landroidx/compose/ui/window/PopupLayout;)V

    .line 85
    invoke-interface {p1, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 88
    :cond_4
    check-cast v5, Lkotlin/jvm/functions/Function1;

    .line 90
    invoke-static {p2, v5}, Landroidx/compose/ui/layout/h2;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 93
    move-result-object p2

    .line 94
    iget-object v0, p0, Landroidx/compose/ui/window/c$l$a;->b:Landroidx/compose/ui/window/PopupLayout;

    .line 96
    invoke-virtual {v0}, Landroidx/compose/ui/window/PopupLayout;->M()Z

    .line 99
    move-result v0

    .line 100
    if-eqz v0, :cond_5

    .line 102
    const/high16 v0, 0x3f800000    # 1.0f

    .line 104
    goto :goto_1

    .line 105
    :cond_5
    const/4 v0, 0x0

    .line 106
    :goto_1
    invoke-static {p2, v0}, Landroidx/compose/ui/draw/a;->a(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 109
    move-result-object p2

    .line 110
    iget-object v0, p0, Landroidx/compose/ui/window/c$l$a;->c:Landroidx/compose/runtime/d9;

    .line 112
    invoke-static {v0}, Landroidx/compose/ui/window/c;->f(Landroidx/compose/runtime/d9;)Lkotlin/jvm/functions/Function2;

    .line 115
    move-result-object v0

    .line 116
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 119
    move-result-object v2

    .line 120
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 123
    move-result-object v1

    .line 124
    if-ne v2, v1, :cond_6

    .line 126
    sget-object v2, Landroidx/compose/ui/window/c$n;->a:Landroidx/compose/ui/window/c$n;

    .line 128
    invoke-interface {p1, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 131
    :cond_6
    check-cast v2, Landroidx/compose/ui/layout/f1;

    .line 133
    invoke-static {p1, v3}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 136
    move-result-wide v5

    .line 137
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 140
    move-result v1

    .line 141
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 144
    move-result-object v5

    .line 145
    invoke-static {p1, p2}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 148
    move-result-object p2

    .line 149
    sget-object v6, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 151
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 154
    move-result-object v7

    .line 155
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 158
    move-result-object v8

    .line 159
    if-eqz v8, :cond_9

    .line 161
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->A()V

    .line 164
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 167
    move-result v4

    .line 168
    if-eqz v4, :cond_7

    .line 170
    invoke-interface {p1, v7}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 173
    goto :goto_2

    .line 174
    :cond_7
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->v()V

    .line 177
    :goto_2
    invoke-static {v6, p1, v2, p1, v5}, Landroidx/compose/animation/h0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)V

    .line 180
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 183
    move-result-object v1

    .line 184
    invoke-static {v6, p1, v1, p1}, Landroidx/compose/foundation/q0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Ljava/lang/Integer;Landroidx/compose/runtime/h0;)Lkotlin/jvm/functions/Function2;

    .line 187
    move-result-object v1

    .line 188
    invoke-static {p1, p2, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 191
    invoke-static {v3, v0, p1}, Landroidx/compose/foundation/r0;->a(ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;)Z

    .line 194
    move-result p1

    .line 195
    if-eqz p1, :cond_8

    .line 197
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 200
    :cond_8
    return-void

    .line 201
    :cond_9
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 204
    throw v4

    .line 205
    :cond_a
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 208
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/window/c$l$a;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
