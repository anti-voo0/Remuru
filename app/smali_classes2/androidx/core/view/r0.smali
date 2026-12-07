.class public final Landroidx/core/view/r0;
.super Ljava/lang/Object;
.source "MenuItemCompat.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/view/r0$c;,
        Landroidx/core/view/r0$b;
    }
.end annotation


# static fields
.field private static final a:Ljava/lang/String;

.field public static final b:I = 0x0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final c:I = 0x1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final d:I = 0x2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final e:I = 0x4
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final f:I = 0x8
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "MenuItemCompat"

    sput-object v0, Landroidx/core/view/r0;->a:Ljava/lang/String;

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

.method public static a(Landroid/view/MenuItem;)Z
    .locals 0
    .annotation runtime Landroidx/annotation/w0;
        expression = "item.collapseActionView()"
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroid/view/MenuItem;->collapseActionView()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static b(Landroid/view/MenuItem;)Z
    .locals 0
    .annotation runtime Landroidx/annotation/w0;
        expression = "item.expandActionView()"
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroid/view/MenuItem;->expandActionView()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static c(Landroid/view/MenuItem;)Landroidx/core/view/b;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lm1/b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lm1/b;

    .line 7
    invoke-interface {p0}, Lm1/b;->a()Landroidx/core/view/b;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public static d(Landroid/view/MenuItem;)Landroid/view/View;
    .locals 0
    .annotation runtime Landroidx/annotation/w0;
        expression = "item.getActionView()"
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroid/view/MenuItem;->getActionView()Landroid/view/View;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static e(Landroid/view/MenuItem;)I
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lm1/b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lm1/b;

    .line 7
    invoke-interface {p0}, Lm1/b;->getAlphabeticModifiers()I

    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    invoke-interface {p0}, Landroid/view/MenuItem;->getAlphabeticModifiers()I

    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public static f(Landroid/view/MenuItem;)Ljava/lang/CharSequence;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lm1/b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lm1/b;

    .line 7
    invoke-interface {p0}, Lm1/b;->getContentDescription()Ljava/lang/CharSequence;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-interface {p0}, Landroid/view/MenuItem;->getContentDescription()Ljava/lang/CharSequence;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static g(Landroid/view/MenuItem;)Landroid/content/res/ColorStateList;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lm1/b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lm1/b;

    .line 7
    invoke-interface {p0}, Lm1/b;->getIconTintList()Landroid/content/res/ColorStateList;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-interface {p0}, Landroid/view/MenuItem;->getIconTintList()Landroid/content/res/ColorStateList;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static h(Landroid/view/MenuItem;)Landroid/graphics/PorterDuff$Mode;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lm1/b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lm1/b;

    .line 7
    invoke-interface {p0}, Lm1/b;->getIconTintMode()Landroid/graphics/PorterDuff$Mode;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-interface {p0}, Landroid/view/MenuItem;->getIconTintMode()Landroid/graphics/PorterDuff$Mode;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static i(Landroid/view/MenuItem;)I
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lm1/b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lm1/b;

    .line 7
    invoke-interface {p0}, Lm1/b;->getNumericModifiers()I

    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    invoke-interface {p0}, Landroid/view/MenuItem;->getNumericModifiers()I

    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public static j(Landroid/view/MenuItem;)Ljava/lang/CharSequence;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lm1/b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lm1/b;

    .line 7
    invoke-interface {p0}, Lm1/b;->getTooltipText()Ljava/lang/CharSequence;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-interface {p0}, Landroid/view/MenuItem;->getTooltipText()Ljava/lang/CharSequence;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static k(Landroid/view/MenuItem;)Z
    .locals 0
    .annotation runtime Landroidx/annotation/w0;
        expression = "item.isActionViewExpanded()"
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroid/view/MenuItem;->isActionViewExpanded()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static l(Landroid/view/MenuItem;Landroidx/core/view/b;)Landroid/view/MenuItem;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lm1/b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lm1/b;

    .line 7
    invoke-interface {p0, p1}, Lm1/b;->c(Landroidx/core/view/b;)Lm1/b;

    .line 10
    move-result-object p0

    .line 11
    :cond_0
    return-object p0
.end method

.method public static m(Landroid/view/MenuItem;I)Landroid/view/MenuItem;
    .locals 0
    .annotation runtime Landroidx/annotation/w0;
        expression = "item.setActionView(resId)"
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroid/view/MenuItem;->setActionView(I)Landroid/view/MenuItem;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static n(Landroid/view/MenuItem;Landroid/view/View;)Landroid/view/MenuItem;
    .locals 0
    .annotation runtime Landroidx/annotation/w0;
        expression = "item.setActionView(view)"
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroid/view/MenuItem;->setActionView(Landroid/view/View;)Landroid/view/MenuItem;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static o(Landroid/view/MenuItem;CI)V
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lm1/b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lm1/b;

    .line 7
    invoke-interface {p0, p1, p2}, Lm1/b;->setAlphabeticShortcut(CI)Landroid/view/MenuItem;

    .line 10
    return-void

    .line 11
    :cond_0
    invoke-interface {p0, p1, p2}, Landroid/view/MenuItem;->setAlphabeticShortcut(CI)Landroid/view/MenuItem;

    .line 14
    return-void
.end method

.method public static p(Landroid/view/MenuItem;Ljava/lang/CharSequence;)V
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lm1/b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lm1/b;

    .line 7
    invoke-interface {p0, p1}, Lm1/b;->setContentDescription(Ljava/lang/CharSequence;)Lm1/b;

    .line 10
    return-void

    .line 11
    :cond_0
    invoke-interface {p0, p1}, Landroid/view/MenuItem;->setContentDescription(Ljava/lang/CharSequence;)Landroid/view/MenuItem;

    .line 14
    return-void
.end method

.method public static q(Landroid/view/MenuItem;Landroid/content/res/ColorStateList;)V
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lm1/b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lm1/b;

    .line 7
    invoke-interface {p0, p1}, Lm1/b;->setIconTintList(Landroid/content/res/ColorStateList;)Landroid/view/MenuItem;

    .line 10
    return-void

    .line 11
    :cond_0
    invoke-interface {p0, p1}, Landroid/view/MenuItem;->setIconTintList(Landroid/content/res/ColorStateList;)Landroid/view/MenuItem;

    .line 14
    return-void
.end method

.method public static r(Landroid/view/MenuItem;Landroid/graphics/PorterDuff$Mode;)V
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lm1/b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lm1/b;

    .line 7
    invoke-interface {p0, p1}, Lm1/b;->setIconTintMode(Landroid/graphics/PorterDuff$Mode;)Landroid/view/MenuItem;

    .line 10
    return-void

    .line 11
    :cond_0
    invoke-interface {p0, p1}, Landroid/view/MenuItem;->setIconTintMode(Landroid/graphics/PorterDuff$Mode;)Landroid/view/MenuItem;

    .line 14
    return-void
.end method

.method public static s(Landroid/view/MenuItem;CI)V
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lm1/b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lm1/b;

    .line 7
    invoke-interface {p0, p1, p2}, Lm1/b;->setNumericShortcut(CI)Landroid/view/MenuItem;

    .line 10
    return-void

    .line 11
    :cond_0
    invoke-interface {p0, p1, p2}, Landroid/view/MenuItem;->setNumericShortcut(CI)Landroid/view/MenuItem;

    .line 14
    return-void
.end method

.method public static t(Landroid/view/MenuItem;Landroidx/core/view/r0$c;)Landroid/view/MenuItem;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/core/view/r0$a;

    .line 3
    invoke-direct {v0, p1}, Landroidx/core/view/r0$a;-><init>(Landroidx/core/view/r0$c;)V

    .line 6
    invoke-interface {p0, v0}, Landroid/view/MenuItem;->setOnActionExpandListener(Landroid/view/MenuItem$OnActionExpandListener;)Landroid/view/MenuItem;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static u(Landroid/view/MenuItem;CCII)V
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lm1/b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lm1/b;

    .line 7
    invoke-interface {p0, p1, p2, p3, p4}, Lm1/b;->setShortcut(CCII)Landroid/view/MenuItem;

    .line 10
    return-void

    .line 11
    :cond_0
    invoke-interface {p0, p1, p2, p3, p4}, Landroid/view/MenuItem;->setShortcut(CCII)Landroid/view/MenuItem;

    .line 14
    return-void
.end method

.method public static v(Landroid/view/MenuItem;I)V
    .locals 0
    .annotation runtime Landroidx/annotation/w0;
        expression = "item.setShowAsAction(actionEnum)"
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroid/view/MenuItem;->setShowAsAction(I)V

    .line 4
    return-void
.end method

.method public static w(Landroid/view/MenuItem;Ljava/lang/CharSequence;)V
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lm1/b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lm1/b;

    .line 7
    invoke-interface {p0, p1}, Lm1/b;->setTooltipText(Ljava/lang/CharSequence;)Lm1/b;

    .line 10
    return-void

    .line 11
    :cond_0
    invoke-interface {p0, p1}, Landroid/view/MenuItem;->setTooltipText(Ljava/lang/CharSequence;)Landroid/view/MenuItem;

    .line 14
    return-void
.end method
