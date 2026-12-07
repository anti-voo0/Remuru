.class public final Landroidx/compose/ui/platform/AndroidComposeView$e;
.super Landroidx/core/view/a;
.source "AndroidComposeView.android.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/AndroidComposeView;->r1(Landroidx/compose/ui/viewinterop/AndroidViewHolder;Landroidx/compose/ui/node/l0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidComposeView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/AndroidComposeView$addAndroidView$1\n+ 2 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNodeKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,4174:1\n537#2,3:4175\n540#2,7:4179\n91#3:4178\n*S KotlinDebug\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/AndroidComposeView$addAndroidView$1\n*L\n1743#1:4175,3\n1743#1:4179,7\n1743#1:4178\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "androidx/compose/ui/platform/AndroidComposeView$e",
        "Landroidx/core/view/a;",
        "Landroid/view/View;",
        "host",
        "Landroidx/core/view/accessibility/b0;",
        "info",
        "",
        "onInitializeAccessibilityNodeInfo",
        "(Landroid/view/View;Landroidx/core/view/accessibility/b0;)V",
        "ui"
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
        "SMAP\nAndroidComposeView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/AndroidComposeView$addAndroidView$1\n+ 2 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNodeKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,4174:1\n537#2,3:4175\n540#2,7:4179\n91#3:4178\n*S KotlinDebug\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/AndroidComposeView$addAndroidView$1\n*L\n1743#1:4175,3\n1743#1:4179,7\n1743#1:4178\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/ui/platform/AndroidComposeView;

.field final synthetic b:Landroidx/compose/ui/node/l0;

.field final synthetic c:Landroidx/compose/ui/platform/AndroidComposeView;


# direct methods
.method constructor <init>(Landroidx/compose/ui/platform/AndroidComposeView;Landroidx/compose/ui/node/l0;Landroidx/compose/ui/platform/AndroidComposeView;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView$e;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/platform/AndroidComposeView$e;->b:Landroidx/compose/ui/node/l0;

    .line 5
    iput-object p3, p0, Landroidx/compose/ui/platform/AndroidComposeView$e;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 7
    invoke-direct {p0}, Landroidx/core/view/a;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/b0;)V
    .locals 4

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/core/view/a;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/b0;)V

    .line 4
    iget-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView$e;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 6
    invoke-static {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->Y0(Landroidx/compose/ui/platform/AndroidComposeView;)Landroidx/compose/ui/platform/q;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroidx/compose/ui/platform/q;->g0()Z

    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-virtual {p2, p1}, Landroidx/core/view/accessibility/b0;->r2(Z)V

    .line 20
    :cond_0
    iget-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView$e;->b:Landroidx/compose/ui/node/l0;

    .line 22
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 25
    move-result-object p1

    .line 26
    :goto_0
    const/4 v0, 0x0

    .line 27
    if-eqz p1, :cond_2

    .line 29
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 32
    move-result-object v1

    .line 33
    const/16 v2, 0x8

    .line 35
    invoke-virtual {v1, v2}, Landroidx/compose/ui/node/k1;->s(I)Z

    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 45
    move-result-object p1

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    move-object p1, v0

    .line 48
    :goto_1
    if-eqz p1, :cond_3

    .line 50
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->Z()I

    .line 53
    move-result p1

    .line 54
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    move-result-object v0

    .line 58
    :cond_3
    const/4 p1, -0x1

    .line 59
    if-eqz v0, :cond_4

    .line 61
    iget-object v1, p0, Landroidx/compose/ui/platform/AndroidComposeView$e;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 63
    invoke-virtual {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->b()Landroidx/compose/ui/semantics/d0;

    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/d0;->e()Landroidx/compose/ui/semantics/z;

    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/z;->s()I

    .line 74
    move-result v1

    .line 75
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 78
    move-result v2

    .line 79
    if-ne v2, v1, :cond_5

    .line 81
    :cond_4
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 84
    move-result-object v0

    .line 85
    :cond_5
    iget-object v1, p0, Landroidx/compose/ui/platform/AndroidComposeView$e;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 87
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 90
    move-result v0

    .line 91
    invoke-virtual {p2, v1, v0}, Landroidx/core/view/accessibility/b0;->S1(Landroid/view/View;I)V

    .line 94
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView$e;->b:Landroidx/compose/ui/node/l0;

    .line 96
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->Z()I

    .line 99
    move-result v0

    .line 100
    iget-object v1, p0, Landroidx/compose/ui/platform/AndroidComposeView$e;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 102
    invoke-static {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->Y0(Landroidx/compose/ui/platform/AndroidComposeView;)Landroidx/compose/ui/platform/q;

    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {v1}, Landroidx/compose/ui/platform/q;->T()Landroidx/collection/x1;

    .line 109
    move-result-object v1

    .line 110
    invoke-virtual {v1, v0, p1}, Landroidx/collection/h0;->r(II)I

    .line 113
    move-result v1

    .line 114
    if-eq v1, p1, :cond_7

    .line 116
    iget-object v2, p0, Landroidx/compose/ui/platform/AndroidComposeView$e;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 118
    invoke-virtual {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->J1()Landroidx/compose/ui/platform/AndroidViewsHandler;

    .line 121
    move-result-object v2

    .line 122
    invoke-static {v2, v1}, Landroidx/compose/ui/platform/t4;->d(Landroidx/compose/ui/platform/AndroidViewsHandler;I)Landroid/view/View;

    .line 125
    move-result-object v2

    .line 126
    if-eqz v2, :cond_6

    .line 128
    invoke-virtual {p2, v2}, Landroidx/core/view/accessibility/b0;->n2(Landroid/view/View;)V

    .line 131
    goto :goto_2

    .line 132
    :cond_6
    iget-object v2, p0, Landroidx/compose/ui/platform/AndroidComposeView$e;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 134
    invoke-virtual {p2, v2, v1}, Landroidx/core/view/accessibility/b0;->o2(Landroid/view/View;I)V

    .line 137
    :goto_2
    iget-object v1, p0, Landroidx/compose/ui/platform/AndroidComposeView$e;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 139
    invoke-virtual {p2}, Landroidx/core/view/accessibility/b0;->s2()Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 142
    move-result-object v2

    .line 143
    iget-object v3, p0, Landroidx/compose/ui/platform/AndroidComposeView$e;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 145
    invoke-static {v3}, Landroidx/compose/ui/platform/AndroidComposeView;->Y0(Landroidx/compose/ui/platform/AndroidComposeView;)Landroidx/compose/ui/platform/q;

    .line 148
    move-result-object v3

    .line 149
    invoke-virtual {v3}, Landroidx/compose/ui/platform/q;->N()Ljava/lang/String;

    .line 152
    move-result-object v3

    .line 153
    invoke-static {v1, v0, v2, v3}, Landroidx/compose/ui/platform/AndroidComposeView;->T0(Landroidx/compose/ui/platform/AndroidComposeView;ILandroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;)V

    .line 156
    :cond_7
    iget-object v1, p0, Landroidx/compose/ui/platform/AndroidComposeView$e;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 158
    invoke-static {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->Y0(Landroidx/compose/ui/platform/AndroidComposeView;)Landroidx/compose/ui/platform/q;

    .line 161
    move-result-object v1

    .line 162
    invoke-virtual {v1}, Landroidx/compose/ui/platform/q;->S()Landroidx/collection/x1;

    .line 165
    move-result-object v1

    .line 166
    invoke-virtual {v1, v0, p1}, Landroidx/collection/h0;->r(II)I

    .line 169
    move-result v1

    .line 170
    if-eq v1, p1, :cond_9

    .line 172
    iget-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView$e;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 174
    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->J1()Landroidx/compose/ui/platform/AndroidViewsHandler;

    .line 177
    move-result-object p1

    .line 178
    invoke-static {p1, v1}, Landroidx/compose/ui/platform/t4;->d(Landroidx/compose/ui/platform/AndroidViewsHandler;I)Landroid/view/View;

    .line 181
    move-result-object p1

    .line 182
    if-eqz p1, :cond_8

    .line 184
    invoke-virtual {p2, p1}, Landroidx/core/view/accessibility/b0;->l2(Landroid/view/View;)V

    .line 187
    goto :goto_3

    .line 188
    :cond_8
    iget-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView$e;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 190
    invoke-virtual {p2, p1, v1}, Landroidx/core/view/accessibility/b0;->m2(Landroid/view/View;I)V

    .line 193
    :goto_3
    iget-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView$e;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 195
    invoke-virtual {p2}, Landroidx/core/view/accessibility/b0;->s2()Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 198
    move-result-object p2

    .line 199
    iget-object v1, p0, Landroidx/compose/ui/platform/AndroidComposeView$e;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 201
    invoke-static {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->Y0(Landroidx/compose/ui/platform/AndroidComposeView;)Landroidx/compose/ui/platform/q;

    .line 204
    move-result-object v1

    .line 205
    invoke-virtual {v1}, Landroidx/compose/ui/platform/q;->M()Ljava/lang/String;

    .line 208
    move-result-object v1

    .line 209
    invoke-static {p1, v0, p2, v1}, Landroidx/compose/ui/platform/AndroidComposeView;->T0(Landroidx/compose/ui/platform/AndroidComposeView;ILandroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;)V

    .line 212
    :cond_9
    return-void
.end method
