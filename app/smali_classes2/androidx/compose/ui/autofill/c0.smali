.class public final Landroidx/compose/ui/autofill/c0;
.super Ljava/lang/Object;
.source "FillableData.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a\u001b\u0010\u0008\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a\u001b\u0010\u000c\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001a\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0012*\u00020\u0003\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "Landroidx/compose/ui/autofill/b0$a;",
        "",
        "textValue",
        "Landroidx/compose/ui/autofill/b0;",
        "e",
        "(Landroidx/compose/ui/autofill/b0$a;Ljava/lang/CharSequence;)Landroidx/compose/ui/autofill/b0;",
        "",
        "booleanValue",
        "b",
        "(Landroidx/compose/ui/autofill/b0$a;Z)Landroidx/compose/ui/autofill/b0;",
        "",
        "listIndexValue",
        "d",
        "(Landroidx/compose/ui/autofill/b0$a;I)Landroidx/compose/ui/autofill/b0;",
        "",
        "dateMillisValue",
        "c",
        "(Landroidx/compose/ui/autofill/b0$a;J)Landroidx/compose/ui/autofill/b0;",
        "Landroid/view/autofill/AutofillValue;",
        "autofillValue",
        "a",
        "(Landroidx/compose/ui/autofill/b0$a;Landroid/view/autofill/AutofillValue;)Landroidx/compose/ui/autofill/b0;",
        "f",
        "(Landroidx/compose/ui/autofill/b0;)Landroid/view/autofill/AutofillValue;",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Landroidx/compose/ui/autofill/b0$a;Landroid/view/autofill/AutofillValue;)Landroidx/compose/ui/autofill/b0;
    .locals 0
    .param p0    # Landroidx/compose/ui/autofill/b0$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroid/view/autofill/AutofillValue;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance p0, Landroidx/compose/ui/autofill/i;

    .line 3
    invoke-direct {p0, p1}, Landroidx/compose/ui/autofill/i;-><init>(Landroid/view/autofill/AutofillValue;)V

    .line 6
    return-object p0
.end method

.method public static final b(Landroidx/compose/ui/autofill/b0$a;Z)Landroidx/compose/ui/autofill/b0;
    .locals 0
    .param p0    # Landroidx/compose/ui/autofill/b0$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance p0, Landroidx/compose/ui/autofill/i;

    .line 3
    invoke-static {p1}, Landroid/view/autofill/AutofillValue;->forToggle(Z)Landroid/view/autofill/AutofillValue;

    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1}, Landroidx/compose/ui/autofill/i;-><init>(Landroid/view/autofill/AutofillValue;)V

    .line 10
    return-object p0
.end method

.method public static final c(Landroidx/compose/ui/autofill/b0$a;J)Landroidx/compose/ui/autofill/b0;
    .locals 0
    .param p0    # Landroidx/compose/ui/autofill/b0$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance p0, Landroidx/compose/ui/autofill/i;

    .line 3
    invoke-static {p1, p2}, Landroid/view/autofill/AutofillValue;->forDate(J)Landroid/view/autofill/AutofillValue;

    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1}, Landroidx/compose/ui/autofill/i;-><init>(Landroid/view/autofill/AutofillValue;)V

    .line 10
    return-object p0
.end method

.method public static final d(Landroidx/compose/ui/autofill/b0$a;I)Landroidx/compose/ui/autofill/b0;
    .locals 0
    .param p0    # Landroidx/compose/ui/autofill/b0$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance p0, Landroidx/compose/ui/autofill/i;

    .line 3
    invoke-static {p1}, Landroid/view/autofill/AutofillValue;->forList(I)Landroid/view/autofill/AutofillValue;

    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1}, Landroidx/compose/ui/autofill/i;-><init>(Landroid/view/autofill/AutofillValue;)V

    .line 10
    return-object p0
.end method

.method public static final e(Landroidx/compose/ui/autofill/b0$a;Ljava/lang/CharSequence;)Landroidx/compose/ui/autofill/b0;
    .locals 0
    .param p0    # Landroidx/compose/ui/autofill/b0$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance p0, Landroidx/compose/ui/autofill/i;

    .line 3
    invoke-static {p1}, Landroid/view/autofill/AutofillValue;->forText(Ljava/lang/CharSequence;)Landroid/view/autofill/AutofillValue;

    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1}, Landroidx/compose/ui/autofill/i;-><init>(Landroid/view/autofill/AutofillValue;)V

    .line 10
    return-object p0
.end method

.method public static final f(Landroidx/compose/ui/autofill/b0;)Landroid/view/autofill/AutofillValue;
    .locals 2
    .param p0    # Landroidx/compose/ui/autofill/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p0, Landroidx/compose/ui/autofill/i;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    check-cast p0, Landroidx/compose/ui/autofill/i;

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object p0, v1

    .line 10
    :goto_0
    if-eqz p0, :cond_1

    .line 12
    invoke-virtual {p0}, Landroidx/compose/ui/autofill/i;->g()Landroid/view/autofill/AutofillValue;

    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_1
    return-object v1
.end method
