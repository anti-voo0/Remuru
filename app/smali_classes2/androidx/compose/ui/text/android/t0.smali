.class final Landroidx/compose/ui/text/android/t0;
.super Ljava/lang/Object;
.source "StaticLayoutFactory.android.kt"

# interfaces
.implements Landroidx/compose/ui/text/android/i1;


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x17
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\u000c\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Landroidx/compose/ui/text/android/t0;",
        "Landroidx/compose/ui/text/android/i1;",
        "<init>",
        "()V",
        "Landroidx/compose/ui/text/android/k1;",
        "params",
        "Landroid/text/StaticLayout;",
        "a",
        "(Landroidx/compose/ui/text/android/k1;)Landroid/text/StaticLayout;",
        "layout",
        "",
        "useFallbackLineSpacing",
        "b",
        "(Landroid/text/StaticLayout;Z)Z",
        "ui-text"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/ui/text/android/k1;)Landroid/text/StaticLayout;
    .locals 5
    .param p1    # Landroidx/compose/ui/text/android/k1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/k1;->r()Ljava/lang/CharSequence;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/k1;->q()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/k1;->e()I

    .line 12
    move-result v2

    .line 13
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/k1;->o()Landroid/text/TextPaint;

    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/k1;->u()I

    .line 20
    move-result v4

    .line 21
    invoke-static {v0, v1, v2, v3, v4}, Landroid/text/StaticLayout$Builder;->obtain(Ljava/lang/CharSequence;IILandroid/text/TextPaint;I)Landroid/text/StaticLayout$Builder;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/k1;->s()Landroid/text/TextDirectionHeuristic;

    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Landroid/text/StaticLayout$Builder;->setTextDirection(Landroid/text/TextDirectionHeuristic;)Landroid/text/StaticLayout$Builder;

    .line 32
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/k1;->a()Landroid/text/Layout$Alignment;

    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Landroid/text/StaticLayout$Builder;->setAlignment(Landroid/text/Layout$Alignment;)Landroid/text/StaticLayout$Builder;

    .line 39
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/k1;->n()I

    .line 42
    move-result v1

    .line 43
    invoke-virtual {v0, v1}, Landroid/text/StaticLayout$Builder;->setMaxLines(I)Landroid/text/StaticLayout$Builder;

    .line 46
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/k1;->c()Landroid/text/TextUtils$TruncateAt;

    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v0, v1}, Landroid/text/StaticLayout$Builder;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)Landroid/text/StaticLayout$Builder;

    .line 53
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/k1;->d()I

    .line 56
    move-result v1

    .line 57
    invoke-virtual {v0, v1}, Landroid/text/StaticLayout$Builder;->setEllipsizedWidth(I)Landroid/text/StaticLayout$Builder;

    .line 60
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/k1;->l()F

    .line 63
    move-result v1

    .line 64
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/k1;->m()F

    .line 67
    move-result v2

    .line 68
    invoke-virtual {v0, v1, v2}, Landroid/text/StaticLayout$Builder;->setLineSpacing(FF)Landroid/text/StaticLayout$Builder;

    .line 71
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/k1;->g()Z

    .line 74
    move-result v1

    .line 75
    invoke-virtual {v0, v1}, Landroid/text/StaticLayout$Builder;->setIncludePad(Z)Landroid/text/StaticLayout$Builder;

    .line 78
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/k1;->b()I

    .line 81
    move-result v1

    .line 82
    invoke-virtual {v0, v1}, Landroid/text/StaticLayout$Builder;->setBreakStrategy(I)Landroid/text/StaticLayout$Builder;

    .line 85
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/k1;->f()I

    .line 88
    move-result v1

    .line 89
    invoke-virtual {v0, v1}, Landroid/text/StaticLayout$Builder;->setHyphenationFrequency(I)Landroid/text/StaticLayout$Builder;

    .line 92
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/k1;->i()[I

    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/k1;->p()[I

    .line 99
    move-result-object v2

    .line 100
    invoke-virtual {v0, v1, v2}, Landroid/text/StaticLayout$Builder;->setIndents([I[I)Landroid/text/StaticLayout$Builder;

    .line 103
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 105
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/k1;->h()I

    .line 108
    move-result v2

    .line 109
    invoke-virtual {v0, v2}, Landroid/text/StaticLayout$Builder;->setJustificationMode(I)Landroid/text/StaticLayout$Builder;

    .line 112
    const/16 v2, 0x1c

    .line 114
    if-lt v1, v2, :cond_0

    .line 116
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/k1;->t()Z

    .line 119
    move-result v2

    .line 120
    invoke-static {v0, v2}, Landroidx/compose/ui/text/android/v0;->a(Landroid/text/StaticLayout$Builder;Z)Landroid/text/StaticLayout$Builder;

    .line 123
    :cond_0
    const/16 v2, 0x21

    .line 125
    if-lt v1, v2, :cond_1

    .line 127
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/k1;->j()I

    .line 130
    move-result v2

    .line 131
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/k1;->k()I

    .line 134
    move-result p1

    .line 135
    invoke-static {v0, v2, p1}, Landroidx/compose/ui/text/android/d1;->b(Landroid/text/StaticLayout$Builder;II)V

    .line 138
    :cond_1
    const/16 p1, 0x23

    .line 140
    if-lt v1, p1, :cond_2

    .line 142
    const/4 p1, 0x0

    .line 143
    invoke-static {v0, p1}, Landroidx/compose/ui/text/android/e1;->a(Landroid/text/StaticLayout$Builder;Z)Landroid/text/StaticLayout$Builder;

    .line 146
    :cond_2
    invoke-virtual {v0}, Landroid/text/StaticLayout$Builder;->build()Landroid/text/StaticLayout;

    .line 149
    move-result-object p1

    .line 150
    return-object p1
.end method

.method public b(Landroid/text/StaticLayout;Z)Z
    .locals 2
    .param p1    # Landroid/text/StaticLayout;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x21

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    invoke-static {p1}, Landroidx/compose/ui/text/android/x0;->a(Landroid/text/StaticLayout;)Z

    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    const/16 p1, 0x1c

    .line 14
    if-lt v0, p1, :cond_1

    .line 16
    return p2

    .line 17
    :cond_1
    const/4 p1, 0x0

    .line 18
    return p1
.end method
