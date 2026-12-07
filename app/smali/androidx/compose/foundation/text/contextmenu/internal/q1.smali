.class final Landroidx/compose/foundation/text/contextmenu/internal/q1;
.super Ljava/lang/Object;
.source "AndroidTextContextMenuToolbarProvider.android.kt"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1c
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c3\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J5\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ5\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J-\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "Landroidx/compose/foundation/text/contextmenu/internal/q1;",
        "",
        "<init>",
        "()V",
        "Landroid/view/Menu;",
        "menu",
        "",
        "orderId",
        "Landroid/content/Context;",
        "context",
        "Landroid/view/textclassifier/TextClassification;",
        "textClassification",
        "index",
        "",
        "e",
        "(Landroid/view/Menu;ILandroid/content/Context;Landroid/view/textclassifier/TextClassification;I)V",
        "",
        "isPrimary",
        "Landroid/app/RemoteAction;",
        "remoteAction",
        "f",
        "(Landroid/view/Menu;ILandroid/content/Context;ZLandroid/app/RemoteAction;)V",
        "c",
        "(Landroid/view/Menu;ILandroid/content/Context;Landroid/view/textclassifier/TextClassification;)V",
        "foundation"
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
.field public static final a:Landroidx/compose/foundation/text/contextmenu/internal/q1;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/contextmenu/internal/q1;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/text/contextmenu/internal/q1;->a:Landroidx/compose/foundation/text/contextmenu/internal/q1;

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

.method public static synthetic a(Landroid/app/RemoteAction;Landroid/view/MenuItem;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/contextmenu/internal/q1;->g(Landroid/app/RemoteAction;Landroid/view/MenuItem;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static synthetic b(Landroid/content/Context;Landroid/view/textclassifier/TextClassification;Landroid/view/MenuItem;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/contextmenu/internal/q1;->d(Landroid/content/Context;Landroid/view/textclassifier/TextClassification;Landroid/view/MenuItem;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method private static final d(Landroid/content/Context;Landroid/view/textclassifier/TextClassification;Landroid/view/MenuItem;)Z
    .locals 0

    .prologue
    .line 1
    sget-object p2, Landroidx/compose/foundation/text/contextmenu/internal/z0;->a:Landroidx/compose/foundation/text/contextmenu/internal/z0;

    .line 3
    invoke-virtual {p2, p0, p1}, Landroidx/compose/foundation/text/contextmenu/internal/z0;->a(Landroid/content/Context;Landroid/view/textclassifier/TextClassification;)V

    .line 6
    const/4 p0, 0x1

    .line 7
    return p0
.end method

.method private static final g(Landroid/app/RemoteAction;Landroid/view/MenuItem;)Z
    .locals 0

    .prologue
    .line 1
    sget-object p1, Landroidx/compose/foundation/text/contextmenu/internal/z0;->a:Landroidx/compose/foundation/text/contextmenu/internal/z0;

    .line 3
    invoke-virtual {p0}, Landroid/app/RemoteAction;->getActionIntent()Landroid/app/PendingIntent;

    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p1, p0}, Landroidx/compose/foundation/text/contextmenu/internal/z0;->b(Landroid/app/PendingIntent;)V

    .line 10
    const/4 p0, 0x1

    .line 11
    return p0
.end method


# virtual methods
.method public final c(Landroid/view/Menu;ILandroid/content/Context;Landroid/view/textclassifier/TextClassification;)V
    .locals 2
    .param p1    # Landroid/view/Menu;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroid/view/textclassifier/TextClassification;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p4}, Landroid/view/textclassifier/TextClassification;->getLabel()Ljava/lang/CharSequence;

    .line 4
    move-result-object v0

    .line 5
    const v1, 0x1020041

    .line 8
    invoke-interface {p1, v1, v1, p2, v0}, Landroid/view/Menu;->add(IIILjava/lang/CharSequence;)Landroid/view/MenuItem;

    .line 11
    move-result-object p1

    .line 12
    const/4 p2, 0x2

    .line 13
    invoke-interface {p1, p2}, Landroid/view/MenuItem;->setShowAsAction(I)V

    .line 16
    invoke-virtual {p4}, Landroid/view/textclassifier/TextClassification;->getIcon()Landroid/graphics/drawable/Drawable;

    .line 19
    move-result-object p2

    .line 20
    invoke-interface {p1, p2}, Landroid/view/MenuItem;->setIcon(Landroid/graphics/drawable/Drawable;)Landroid/view/MenuItem;

    .line 23
    new-instance p2, Landroidx/compose/foundation/text/contextmenu/internal/o1;

    .line 25
    invoke-direct {p2, p3, p4}, Landroidx/compose/foundation/text/contextmenu/internal/o1;-><init>(Landroid/content/Context;Landroid/view/textclassifier/TextClassification;)V

    .line 28
    invoke-interface {p1, p2}, Landroid/view/MenuItem;->setOnMenuItemClickListener(Landroid/view/MenuItem$OnMenuItemClickListener;)Landroid/view/MenuItem;

    .line 31
    return-void
.end method

.method public final e(Landroid/view/Menu;ILandroid/content/Context;Landroid/view/textclassifier/TextClassification;I)V
    .locals 7
    .param p1    # Landroid/view/Menu;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroid/view/textclassifier/TextClassification;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    if-gez p5, :cond_0

    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/contextmenu/internal/q1;->c(Landroid/view/Menu;ILandroid/content/Context;Landroid/view/textclassifier/TextClassification;)V

    .line 6
    return-void

    .line 7
    :cond_0
    if-nez p5, :cond_1

    .line 9
    const/4 v0, 0x1

    .line 10
    :goto_0
    move v5, v0

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    const/4 v0, 0x0

    .line 13
    goto :goto_0

    .line 14
    :goto_1
    invoke-static {p4}, Landroidx/compose/foundation/text/contextmenu/internal/a1;->a(Landroid/view/textclassifier/TextClassification;)Ljava/util/List;

    .line 17
    move-result-object p4

    .line 18
    invoke-interface {p4, p5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object p4

    .line 22
    move-object v6, p4

    .line 23
    check-cast v6, Landroid/app/RemoteAction;

    .line 25
    move-object v1, p0

    .line 26
    move-object v2, p1

    .line 27
    move v3, p2

    .line 28
    move-object v4, p3

    .line 29
    invoke-virtual/range {v1 .. v6}, Landroidx/compose/foundation/text/contextmenu/internal/q1;->f(Landroid/view/Menu;ILandroid/content/Context;ZLandroid/app/RemoteAction;)V

    .line 32
    return-void
.end method

.method public final f(Landroid/view/Menu;ILandroid/content/Context;ZLandroid/app/RemoteAction;)V
    .locals 4
    .param p1    # Landroid/view/Menu;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroid/app/RemoteAction;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const v1, 0x1020041

    .line 5
    if-eqz p4, :cond_0

    .line 7
    move v2, v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v2, v0

    .line 10
    :goto_0
    invoke-virtual {p5}, Landroid/app/RemoteAction;->getTitle()Ljava/lang/CharSequence;

    .line 13
    move-result-object v3

    .line 14
    invoke-interface {p1, v1, v2, p2, v3}, Landroid/view/Menu;->add(IIILjava/lang/CharSequence;)Landroid/view/MenuItem;

    .line 17
    move-result-object p1

    .line 18
    if-eqz p4, :cond_1

    .line 20
    const/4 v0, 0x2

    .line 21
    :cond_1
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setShowAsAction(I)V

    .line 24
    if-nez p4, :cond_2

    .line 26
    invoke-static {p5}, Landroidx/compose/foundation/text/contextmenu/internal/b1;->a(Landroid/app/RemoteAction;)Z

    .line 29
    move-result p2

    .line 30
    if-eqz p2, :cond_3

    .line 32
    :cond_2
    invoke-virtual {p5}, Landroid/app/RemoteAction;->getIcon()Landroid/graphics/drawable/Icon;

    .line 35
    move-result-object p2

    .line 36
    invoke-virtual {p2, p3}, Landroid/graphics/drawable/Icon;->loadDrawable(Landroid/content/Context;)Landroid/graphics/drawable/Drawable;

    .line 39
    move-result-object p2

    .line 40
    invoke-interface {p1, p2}, Landroid/view/MenuItem;->setIcon(Landroid/graphics/drawable/Drawable;)Landroid/view/MenuItem;

    .line 43
    :cond_3
    new-instance p2, Landroidx/compose/foundation/text/contextmenu/internal/p1;

    .line 45
    invoke-direct {p2, p5}, Landroidx/compose/foundation/text/contextmenu/internal/p1;-><init>(Landroid/app/RemoteAction;)V

    .line 48
    invoke-interface {p1, p2}, Landroid/view/MenuItem;->setOnMenuItemClickListener(Landroid/view/MenuItem$OnMenuItemClickListener;)Landroid/view/MenuItem;

    .line 51
    return-void
.end method
