.class final Landroidx/compose/ui/platform/q$b;
.super Ljava/lang/Object;
.source "AndroidComposeViewAccessibilityDelegateCompat.android.kt"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1d
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/platform/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\u00c3\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/compose/ui/platform/q$b;",
        "",
        "<init>",
        "()V",
        "Landroidx/core/view/accessibility/b0;",
        "info",
        "Landroidx/compose/ui/semantics/z;",
        "semanticsNode",
        "",
        "a",
        "(Landroidx/core/view/accessibility/b0;Landroidx/compose/ui/semantics/z;)V",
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


# static fields
.field public static final a:Landroidx/compose/ui/platform/q$b;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/platform/q$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/platform/q$b;->a:Landroidx/compose/ui/platform/q$b;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static final a(Landroidx/core/view/accessibility/b0;Landroidx/compose/ui/semantics/z;)V
    .locals 4
    .param p0    # Landroidx/core/view/accessibility/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/semantics/z;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->H()Landroidx/compose/ui/semantics/j0;

    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/compose/ui/semantics/n;

    .line 17
    invoke-static {p1}, Landroidx/compose/ui/platform/r;->b(Landroidx/compose/ui/semantics/z;)Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_5

    .line 23
    sget-object v1, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    .line 25
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Landroidx/compose/ui/semantics/n;->b()I

    .line 31
    move-result v1

    .line 32
    if-nez v0, :cond_0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/n;->p()I

    .line 38
    move-result v0

    .line 39
    if-ne v0, v1, :cond_1

    .line 41
    goto/16 :goto_1

    .line 43
    :cond_1
    :goto_0
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 46
    move-result-object v0

    .line 47
    sget-object v1, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    .line 49
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/r;->t()Landroidx/compose/ui/semantics/j0;

    .line 52
    move-result-object v2

    .line 53
    invoke-static {v0, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Landroidx/compose/ui/semantics/a;

    .line 59
    if-eqz v0, :cond_2

    .line 61
    new-instance v2, Landroidx/core/view/accessibility/b0$a;

    .line 63
    const v3, 0x1020046

    .line 66
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/a;->b()Ljava/lang/String;

    .line 69
    move-result-object v0

    .line 70
    invoke-direct {v2, v3, v0}, Landroidx/core/view/accessibility/b0$a;-><init>(ILjava/lang/CharSequence;)V

    .line 73
    invoke-virtual {p0, v2}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 76
    :cond_2
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/r;->q()Landroidx/compose/ui/semantics/j0;

    .line 83
    move-result-object v2

    .line 84
    invoke-static {v0, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Landroidx/compose/ui/semantics/a;

    .line 90
    if-eqz v0, :cond_3

    .line 92
    new-instance v2, Landroidx/core/view/accessibility/b0$a;

    .line 94
    const v3, 0x1020047

    .line 97
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/a;->b()Ljava/lang/String;

    .line 100
    move-result-object v0

    .line 101
    invoke-direct {v2, v3, v0}, Landroidx/core/view/accessibility/b0$a;-><init>(ILjava/lang/CharSequence;)V

    .line 104
    invoke-virtual {p0, v2}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 107
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/r;->r()Landroidx/compose/ui/semantics/j0;

    .line 114
    move-result-object v2

    .line 115
    invoke-static {v0, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 118
    move-result-object v0

    .line 119
    check-cast v0, Landroidx/compose/ui/semantics/a;

    .line 121
    if-eqz v0, :cond_4

    .line 123
    new-instance v2, Landroidx/core/view/accessibility/b0$a;

    .line 125
    const v3, 0x1020048

    .line 128
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/a;->b()Ljava/lang/String;

    .line 131
    move-result-object v0

    .line 132
    invoke-direct {v2, v3, v0}, Landroidx/core/view/accessibility/b0$a;-><init>(ILjava/lang/CharSequence;)V

    .line 135
    invoke-virtual {p0, v2}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 138
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 141
    move-result-object p1

    .line 142
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/r;->s()Landroidx/compose/ui/semantics/j0;

    .line 145
    move-result-object v0

    .line 146
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 149
    move-result-object p1

    .line 150
    check-cast p1, Landroidx/compose/ui/semantics/a;

    .line 152
    if-eqz p1, :cond_5

    .line 154
    new-instance v0, Landroidx/core/view/accessibility/b0$a;

    .line 156
    const v1, 0x1020049

    .line 159
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/a;->b()Ljava/lang/String;

    .line 162
    move-result-object p1

    .line 163
    invoke-direct {v0, v1, p1}, Landroidx/core/view/accessibility/b0$a;-><init>(ILjava/lang/CharSequence;)V

    .line 166
    invoke-virtual {p0, v0}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 169
    :cond_5
    :goto_1
    return-void
.end method
