.class public final Landroidx/compose/ui/autofill/k;
.super Ljava/lang/Object;
.source "AutofillUtils.android.kt"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1a
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010\r\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u00085\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\u0008\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ=\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00062\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014JG\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0007\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010%\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0007\u00a2\u0006\u0004\u0008%\u0010$J\u0017\u0010&\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0007\u00a2\u0006\u0004\u0008&\u0010$J\u0017\u0010\'\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0007\u00a2\u0006\u0004\u0008\'\u0010$J\u001f\u0010*\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H\u0007\u00a2\u0006\u0004\u0008*\u0010+J%\u0010.\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u000c\u0010-\u001a\u0008\u0012\u0004\u0012\u00020\u000e0,H\u0007\u00a2\u0006\u0004\u0008.\u0010/J\'\u00102\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u00082\u00103J\u001f\u00105\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u00085\u00106J\u001f\u00107\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 H\u0007\u00a2\u0006\u0004\u00087\u00108J\u001f\u0010:\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00109\u001a\u00020\"H\u0007\u00a2\u0006\u0004\u0008:\u0010;J\u001f\u0010=\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\"H\u0007\u00a2\u0006\u0004\u0008=\u0010;J\u001f\u0010?\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008?\u00106J\u001f\u0010A\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u000eH\u0007\u00a2\u0006\u0004\u0008A\u0010BJ\u001f\u0010D\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010C\u001a\u00020\"H\u0007\u00a2\u0006\u0004\u0008D\u0010;J\u001f\u0010F\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\"H\u0007\u00a2\u0006\u0004\u0008F\u0010;J\u001f\u0010H\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\"H\u0007\u00a2\u0006\u0004\u0008H\u0010;J\u001f\u0010J\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010I\u001a\u00020\"H\u0007\u00a2\u0006\u0004\u0008J\u0010;J\u001f\u0010L\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010K\u001a\u00020\"H\u0007\u00a2\u0006\u0004\u0008L\u0010;J\u001f\u0010M\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008M\u00106J\u001f\u0010O\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010N\u001a\u00020\"H\u0007\u00a2\u0006\u0004\u0008O\u0010;J\u001f\u0010Q\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\"H\u0007\u00a2\u0006\u0004\u0008Q\u0010;J\u001f\u0010S\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010R\u001a\u00020\"H\u0007\u00a2\u0006\u0004\u0008S\u0010;J\u001f\u0010U\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010T\u001a\u00020(H\u0007\u00a2\u0006\u0004\u0008U\u0010+J\u001f\u0010W\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010V\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008W\u00106J\u0017\u0010X\u001a\u00020(2\u0006\u0010!\u001a\u00020 H\u0007\u00a2\u0006\u0004\u0008X\u0010YJ\u0017\u0010Z\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0007\u00a2\u0006\u0004\u0008Z\u0010$J\u0017\u0010[\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0007\u00a2\u0006\u0004\u0008[\u0010\\J\u0017\u0010]\u001a\u00020 2\u0006\u0010!\u001a\u00020\u000eH\u0007\u00a2\u0006\u0004\u0008]\u0010^J\u0017\u0010_\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0007\u00a2\u0006\u0004\u0008_\u0010`\u00a8\u0006a"
    }
    d2 = {
        "Landroidx/compose/ui/autofill/k;",
        "",
        "<init>",
        "()V",
        "Landroid/view/ViewStructure;",
        "structure",
        "",
        "index",
        "k",
        "(Landroid/view/ViewStructure;I)Landroid/view/ViewStructure;",
        "num",
        "a",
        "(Landroid/view/ViewStructure;I)I",
        "id",
        "",
        "packageName",
        "typeName",
        "entryName",
        "",
        "A",
        "(Landroid/view/ViewStructure;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
        "left",
        "top",
        "scrollX",
        "scrollY",
        "width",
        "height",
        "w",
        "(Landroid/view/ViewStructure;IIIIII)V",
        "Landroid/view/autofill/AutofillId;",
        "c",
        "(Landroid/view/ViewStructure;)Landroid/view/autofill/AutofillId;",
        "Landroid/view/autofill/AutofillValue;",
        "value",
        "",
        "f",
        "(Landroid/view/autofill/AutofillValue;)Z",
        "g",
        "h",
        "i",
        "",
        "contentDescription",
        "u",
        "(Landroid/view/ViewStructure;Ljava/lang/CharSequence;)V",
        "",
        "hints",
        "l",
        "(Landroid/view/ViewStructure;[Ljava/lang/String;)V",
        "parent",
        "virtualId",
        "m",
        "(Landroid/view/ViewStructure;Landroid/view/autofill/AutofillId;I)V",
        "type",
        "n",
        "(Landroid/view/ViewStructure;I)V",
        "o",
        "(Landroid/view/ViewStructure;Landroid/view/autofill/AutofillValue;)V",
        "checkable",
        "p",
        "(Landroid/view/ViewStructure;Z)V",
        "checked",
        "q",
        "numChildren",
        "r",
        "classname",
        "s",
        "(Landroid/view/ViewStructure;Ljava/lang/String;)V",
        "clickable",
        "t",
        "isSensitive",
        "v",
        "enabled",
        "x",
        "focusable",
        "y",
        "focused",
        "z",
        "B",
        "longClickable",
        "C",
        "isOpaque",
        "D",
        "isSelected",
        "E",
        "text",
        "F",
        "visibility",
        "G",
        "H",
        "(Landroid/view/autofill/AutofillValue;)Ljava/lang/CharSequence;",
        "b",
        "j",
        "(Landroid/view/autofill/AutofillValue;)I",
        "d",
        "(Ljava/lang/String;)Landroid/view/autofill/AutofillValue;",
        "e",
        "(Z)Landroid/view/autofill/AutofillValue;",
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
.field public static final a:Landroidx/compose/ui/autofill/k;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/autofill/k;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/autofill/k;->a:Landroidx/compose/ui/autofill/k;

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


# virtual methods
.method public final A(Landroid/view/ViewStructure;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2, p3, p4, p5}, Landroid/view/ViewStructure;->setId(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    return-void
.end method

.method public final B(Landroid/view/ViewStructure;I)V
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/view/ViewStructure;->setInputType(I)V

    .line 4
    return-void
.end method

.method public final C(Landroid/view/ViewStructure;Z)V
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/view/ViewStructure;->setLongClickable(Z)V

    .line 4
    return-void
.end method

.method public final D(Landroid/view/ViewStructure;Z)V
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/view/ViewStructure;->setOpaque(Z)V

    .line 4
    return-void
.end method

.method public final E(Landroid/view/ViewStructure;Z)V
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/view/ViewStructure;->setSelected(Z)V

    .line 4
    return-void
.end method

.method public final F(Landroid/view/ViewStructure;Ljava/lang/CharSequence;)V
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/CharSequence;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/view/ViewStructure;->setText(Ljava/lang/CharSequence;)V

    .line 4
    return-void
.end method

.method public final G(Landroid/view/ViewStructure;I)V
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/view/ViewStructure;->setVisibility(I)V

    .line 4
    return-void
.end method

.method public final H(Landroid/view/autofill/AutofillValue;)Ljava/lang/CharSequence;
    .locals 0
    .param p1    # Landroid/view/autofill/AutofillValue;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/autofill/AutofillValue;->getTextValue()Ljava/lang/CharSequence;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final a(Landroid/view/ViewStructure;I)I
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/view/ViewStructure;->addChildCount(I)I

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final b(Landroid/view/autofill/AutofillValue;)Z
    .locals 0
    .param p1    # Landroid/view/autofill/AutofillValue;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/autofill/AutofillValue;->getToggleValue()Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final c(Landroid/view/ViewStructure;)Landroid/view/autofill/AutofillId;
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/ViewStructure;->getAutofillId()Landroid/view/autofill/AutofillId;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final d(Ljava/lang/String;)Landroid/view/autofill/AutofillValue;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/autofill/w;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Landroid/view/autofill/AutofillValue;->forText(Ljava/lang/CharSequence;)Landroid/view/autofill/AutofillValue;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final e(Z)Landroid/view/autofill/AutofillValue;
    .locals 0
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroid/view/autofill/AutofillValue;->forToggle(Z)Landroid/view/autofill/AutofillValue;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final f(Landroid/view/autofill/AutofillValue;)Z
    .locals 0
    .param p1    # Landroid/view/autofill/AutofillValue;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/autofill/AutofillValue;->isDate()Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final g(Landroid/view/autofill/AutofillValue;)Z
    .locals 0
    .param p1    # Landroid/view/autofill/AutofillValue;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/autofill/AutofillValue;->isList()Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final h(Landroid/view/autofill/AutofillValue;)Z
    .locals 0
    .param p1    # Landroid/view/autofill/AutofillValue;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/autofill/AutofillValue;->isText()Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final i(Landroid/view/autofill/AutofillValue;)Z
    .locals 0
    .param p1    # Landroid/view/autofill/AutofillValue;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/autofill/AutofillValue;->isToggle()Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final j(Landroid/view/autofill/AutofillValue;)I
    .locals 0
    .param p1    # Landroid/view/autofill/AutofillValue;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/autofill/AutofillValue;->getListValue()I

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final k(Landroid/view/ViewStructure;I)Landroid/view/ViewStructure;
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/view/ViewStructure;->newChild(I)Landroid/view/ViewStructure;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final l(Landroid/view/ViewStructure;[Ljava/lang/String;)V
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # [Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/view/ViewStructure;->setAutofillHints([Ljava/lang/String;)V

    .line 4
    return-void
.end method

.method public final m(Landroid/view/ViewStructure;Landroid/view/autofill/AutofillId;I)V
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/view/autofill/AutofillId;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2, p3}, Landroid/view/ViewStructure;->setAutofillId(Landroid/view/autofill/AutofillId;I)V

    .line 4
    return-void
.end method

.method public final n(Landroid/view/ViewStructure;I)V
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/view/ViewStructure;->setAutofillType(I)V

    .line 4
    return-void
.end method

.method public final o(Landroid/view/ViewStructure;Landroid/view/autofill/AutofillValue;)V
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/view/autofill/AutofillValue;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/view/ViewStructure;->setAutofillValue(Landroid/view/autofill/AutofillValue;)V

    .line 4
    return-void
.end method

.method public final p(Landroid/view/ViewStructure;Z)V
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/view/ViewStructure;->setCheckable(Z)V

    .line 4
    return-void
.end method

.method public final q(Landroid/view/ViewStructure;Z)V
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/view/ViewStructure;->setChecked(Z)V

    .line 4
    return-void
.end method

.method public final r(Landroid/view/ViewStructure;I)V
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/view/ViewStructure;->setChildCount(I)V

    .line 4
    return-void
.end method

.method public final s(Landroid/view/ViewStructure;Ljava/lang/String;)V
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/view/ViewStructure;->setClassName(Ljava/lang/String;)V

    .line 4
    return-void
.end method

.method public final t(Landroid/view/ViewStructure;Z)V
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/view/ViewStructure;->setClickable(Z)V

    .line 4
    return-void
.end method

.method public final u(Landroid/view/ViewStructure;Ljava/lang/CharSequence;)V
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/CharSequence;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/view/ViewStructure;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 4
    return-void
.end method

.method public final v(Landroid/view/ViewStructure;Z)V
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/view/ViewStructure;->setDataIsSensitive(Z)V

    .line 4
    return-void
.end method

.method public final w(Landroid/view/ViewStructure;IIIIII)V
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual/range {p1 .. p7}, Landroid/view/ViewStructure;->setDimens(IIIIII)V

    .line 4
    return-void
.end method

.method public final x(Landroid/view/ViewStructure;Z)V
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/view/ViewStructure;->setEnabled(Z)V

    .line 4
    return-void
.end method

.method public final y(Landroid/view/ViewStructure;Z)V
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/view/ViewStructure;->setFocusable(Z)V

    .line 4
    return-void
.end method

.method public final z(Landroid/view/ViewStructure;Z)V
    .locals 0
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/view/ViewStructure;->setFocused(Z)V

    .line 4
    return-void
.end method
