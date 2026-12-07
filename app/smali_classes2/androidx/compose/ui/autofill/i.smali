.class public final Landroidx/compose/ui/autofill/i;
.super Ljava/lang/Object;
.source "FillableData.android.kt"

# interfaces
.implements Landroidx/compose/ui/autofill/b0;


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1a
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0010\r\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010\t\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\u0008\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\rR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u000e8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00128VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\u0013R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00188VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001c"
    }
    d2 = {
        "Landroidx/compose/ui/autofill/i;",
        "Landroidx/compose/ui/autofill/b0;",
        "Landroid/view/autofill/AutofillValue;",
        "autofillValue",
        "<init>",
        "(Landroid/view/autofill/AutofillValue;)V",
        "",
        "defaultValue",
        "a",
        "(I)I",
        "b",
        "Landroid/view/autofill/AutofillValue;",
        "g",
        "()Landroid/view/autofill/AutofillValue;",
        "",
        "c",
        "()Ljava/lang/CharSequence;",
        "textValue",
        "",
        "()Ljava/lang/Boolean;",
        "booleanValue",
        "d",
        "()Ljava/lang/Integer;",
        "listIndexValue",
        "",
        "f",
        "()Ljava/lang/Long;",
        "dateMillisValue",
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
.field public static final c:I = 0x8


# instance fields
.field private final b:Landroid/view/autofill/AutofillValue;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroid/view/autofill/AutofillValue;)V
    .locals 0
    .param p1    # Landroid/view/autofill/AutofillValue;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/autofill/i;->b:Landroid/view/autofill/AutofillValue;

    .line 6
    return-void
.end method


# virtual methods
.method public a(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/autofill/i;->b:Landroid/view/autofill/AutofillValue;

    .line 3
    invoke-virtual {v0}, Landroid/view/autofill/AutofillValue;->isList()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object p1, p0, Landroidx/compose/ui/autofill/i;->b:Landroid/view/autofill/AutofillValue;

    .line 11
    invoke-virtual {p1}, Landroid/view/autofill/AutofillValue;->getListValue()I

    .line 14
    move-result p1

    .line 15
    :cond_0
    return p1
.end method

.method public b()Ljava/lang/Boolean;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/autofill/i;->b:Landroid/view/autofill/AutofillValue;

    .line 3
    invoke-virtual {v0}, Landroid/view/autofill/AutofillValue;->isToggle()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/autofill/i;->b:Landroid/view/autofill/AutofillValue;

    .line 11
    invoke-virtual {v0}, Landroid/view/autofill/AutofillValue;->getToggleValue()Z

    .line 14
    move-result v0

    .line 15
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    return-object v0
.end method

.method public c()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/autofill/i;->b:Landroid/view/autofill/AutofillValue;

    .line 3
    invoke-virtual {v0}, Landroid/view/autofill/AutofillValue;->isText()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/autofill/i;->b:Landroid/view/autofill/AutofillValue;

    .line 11
    invoke-virtual {v0}, Landroid/view/autofill/AutofillValue;->getTextValue()Ljava/lang/CharSequence;

    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return-object v0
.end method

.method public d()Ljava/lang/Integer;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/autofill/i;->b:Landroid/view/autofill/AutofillValue;

    .line 3
    invoke-virtual {v0}, Landroid/view/autofill/AutofillValue;->isList()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/autofill/i;->b:Landroid/view/autofill/AutofillValue;

    .line 11
    invoke-virtual {v0}, Landroid/view/autofill/AutofillValue;->getListValue()I

    .line 14
    move-result v0

    .line 15
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    return-object v0
.end method

.method public f()Ljava/lang/Long;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/autofill/i;->b:Landroid/view/autofill/AutofillValue;

    .line 3
    invoke-virtual {v0}, Landroid/view/autofill/AutofillValue;->isDate()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/autofill/i;->b:Landroid/view/autofill/AutofillValue;

    .line 11
    invoke-virtual {v0}, Landroid/view/autofill/AutofillValue;->getDateValue()J

    .line 14
    move-result-wide v0

    .line 15
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    return-object v0
.end method

.method public final g()Landroid/view/autofill/AutofillValue;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/autofill/i;->b:Landroid/view/autofill/AutofillValue;

    .line 3
    return-object v0
.end method
