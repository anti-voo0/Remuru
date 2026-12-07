.class public Landroidx/core/app/y$q;
.super Landroidx/core/app/y$y;
.source "NotificationCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/app/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "q"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/app/y$q$a;
    }
.end annotation


# static fields
.field private static final e:Ljava/lang/String;

.field private static final f:I = 0x3


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle"

    sput-object v0, Landroidx/core/app/y$q;->e:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/core/app/y$y;-><init>()V

    .line 4
    return-void
.end method

.method private A(Landroid/widget/RemoteViews;Z)Landroid/widget/RemoteViews;
    .locals 6

    .prologue
    .line 1
    sget v0, Lk1/a$g;->f:I

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {p0, v1, v0, v2}, Landroidx/core/app/y$y;->c(ZIZ)Landroid/widget/RemoteViews;

    .line 8
    move-result-object v0

    .line 9
    sget v1, Lk1/a$e;->L:I

    .line 11
    invoke-virtual {v0, v1}, Landroid/widget/RemoteViews;->removeAllViews(I)V

    .line 14
    iget-object v1, p0, Landroidx/core/app/y$y;->a:Landroidx/core/app/y$n;

    .line 16
    iget-object v1, v1, Landroidx/core/app/y$n;->b:Ljava/util/ArrayList;

    .line 18
    invoke-static {v1}, Landroidx/core/app/y$q;->C(Ljava/util/List;)Ljava/util/List;

    .line 21
    move-result-object v1

    .line 22
    if-eqz p2, :cond_0

    .line 24
    if-eqz v1, :cond_0

    .line 26
    check-cast v1, Ljava/util/ArrayList;

    .line 28
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 31
    move-result p2

    .line 32
    const/4 v3, 0x3

    .line 33
    invoke-static {p2, v3}, Ljava/lang/Math;->min(II)I

    .line 36
    move-result p2

    .line 37
    if-lez p2, :cond_0

    .line 39
    move v3, v2

    .line 40
    :goto_0
    if-ge v3, p2, :cond_1

    .line 42
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 45
    move-result-object v4

    .line 46
    check-cast v4, Landroidx/core/app/y$b;

    .line 48
    invoke-direct {p0, v4}, Landroidx/core/app/y$q;->B(Landroidx/core/app/y$b;)Landroid/widget/RemoteViews;

    .line 51
    move-result-object v4

    .line 52
    sget v5, Lk1/a$e;->L:I

    .line 54
    invoke-virtual {v0, v5, v4}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 57
    add-int/lit8 v3, v3, 0x1

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    const/16 v2, 0x8

    .line 62
    :cond_1
    sget p2, Lk1/a$e;->L:I

    .line 64
    invoke-virtual {v0, p2, v2}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 67
    sget p2, Lk1/a$e;->I:I

    .line 69
    invoke-virtual {v0, p2, v2}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 72
    invoke-virtual {p0, v0, p1}, Landroidx/core/app/y$y;->e(Landroid/widget/RemoteViews;Landroid/widget/RemoteViews;)V

    .line 75
    return-object v0
.end method

.method private B(Landroidx/core/app/y$b;)Landroid/widget/RemoteViews;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/core/app/y$b;->k:Landroid/app/PendingIntent;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    new-instance v1, Landroid/widget/RemoteViews;

    .line 10
    iget-object v2, p0, Landroidx/core/app/y$y;->a:Landroidx/core/app/y$n;

    .line 12
    iget-object v2, v2, Landroidx/core/app/y$n;->a:Landroid/content/Context;

    .line 14
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 17
    move-result-object v2

    .line 18
    if-eqz v0, :cond_1

    .line 20
    sget v3, Lk1/a$g;->e:I

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    sget v3, Lk1/a$g;->d:I

    .line 25
    :goto_1
    invoke-direct {v1, v2, v3}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 28
    invoke-virtual {p1}, Landroidx/core/app/y$b;->f()Landroidx/core/graphics/drawable/IconCompat;

    .line 31
    move-result-object v2

    .line 32
    if-eqz v2, :cond_2

    .line 34
    sget v3, Lk1/a$e;->J:I

    .line 36
    sget v4, Lk1/a$b;->e:I

    .line 38
    invoke-virtual {p0, v2, v4}, Landroidx/core/app/y$y;->o(Landroidx/core/graphics/drawable/IconCompat;I)Landroid/graphics/Bitmap;

    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v3, v2}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    .line 45
    :cond_2
    sget v2, Lk1/a$e;->K:I

    .line 47
    iget-object v3, p1, Landroidx/core/app/y$b;->j:Ljava/lang/CharSequence;

    .line 49
    invoke-virtual {v1, v2, v3}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 52
    if-nez v0, :cond_3

    .line 54
    sget v0, Lk1/a$e;->H:I

    .line 56
    iget-object v2, p1, Landroidx/core/app/y$b;->k:Landroid/app/PendingIntent;

    .line 58
    invoke-virtual {v1, v0, v2}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 61
    :cond_3
    sget v0, Lk1/a$e;->H:I

    .line 63
    iget-object p1, p1, Landroidx/core/app/y$b;->j:Ljava/lang/CharSequence;

    .line 65
    invoke-virtual {v1, v0, p1}, Landroid/widget/RemoteViews;->setContentDescription(ILjava/lang/CharSequence;)V

    .line 68
    return-object v1
.end method

.method private static C(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/core/app/y$b;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/core/app/y$b;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 13
    move-result-object p0

    .line 14
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_2

    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Landroidx/core/app/y$b;

    .line 26
    invoke-virtual {v1}, Landroidx/core/app/y$b;->l()Z

    .line 29
    move-result v2

    .line 30
    if-nez v2, :cond_1

    .line 32
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    return-object v0
.end method

.method public static D(Landroid/content/Context;Landroid/app/Notification;)Ljava/util/List;
    .locals 3
    .annotation build Landroidx/annotation/x0;
        value = 0x18
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/app/Notification;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/CharSequence;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    .line 3
    const-string v1, "android.template"

    .line 5
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    const-class v1, Landroid/app/Notification$DecoratedCustomViewStyle;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 21
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 23
    return-object p0

    .line 24
    :cond_0
    iget-object v0, p1, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 26
    if-nez v0, :cond_1

    .line 28
    iget-object v1, p1, Landroid/app/Notification;->bigContentView:Landroid/widget/RemoteViews;

    .line 30
    if-nez v1, :cond_1

    .line 32
    iget-object v1, p1, Landroid/app/Notification;->headsUpContentView:Landroid/widget/RemoteViews;

    .line 34
    if-nez v1, :cond_1

    .line 36
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 38
    return-object p0

    .line 39
    :cond_1
    iget-object v1, p1, Landroid/app/Notification;->bigContentView:Landroid/widget/RemoteViews;

    .line 41
    if-eqz v1, :cond_2

    .line 43
    move-object v0, v1

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    if-eqz v0, :cond_3

    .line 47
    goto :goto_0

    .line 48
    :cond_3
    iget-object v0, p1, Landroid/app/Notification;->headsUpContentView:Landroid/widget/RemoteViews;

    .line 50
    :goto_0
    invoke-virtual {v0}, Landroid/widget/RemoteViews;->getPackage()Ljava/lang/String;

    .line 53
    move-result-object p1

    .line 54
    const/4 v1, 0x0

    .line 55
    :try_start_0
    invoke-virtual {p0, p1, v1}, Landroid/content/Context;->createPackageContext(Ljava/lang/String;I)Landroid/content/Context;

    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {p0, p1, v1}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 66
    move-result-object p0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    iget p0, p0, Landroid/content/pm/ApplicationInfo;->theme:I

    .line 69
    invoke-virtual {v2, p0}, Landroid/content/Context;->setTheme(I)V

    .line 72
    const/4 p0, 0x0

    .line 73
    invoke-virtual {v0, v2, p0}, Landroid/widget/RemoteViews;->apply(Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;

    .line 76
    move-result-object p0

    .line 77
    new-instance p1, Ljava/util/ArrayList;

    .line 79
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 82
    invoke-static {p0, p1}, Landroidx/core/app/y$q;->E(Landroid/view/View;Ljava/util/ArrayList;)V

    .line 85
    return-object p1

    .line 86
    :catch_0
    move-exception p0

    .line 87
    new-instance p1, Ljava/lang/RuntimeException;

    .line 89
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 92
    throw p1
.end method

.method private static E(Landroid/view/View;Ljava/util/ArrayList;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/CharSequence;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p0, Landroid/view/ViewGroup;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_1

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :goto_0
    move-object v1, p0

    .line 8
    check-cast v1, Landroid/view/ViewGroup;

    .line 10
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 13
    move-result v2

    .line 14
    if-ge v0, v2, :cond_3

    .line 16
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 19
    move-result-object v1

    .line 20
    instance-of v2, v1, Landroid/widget/TextView;

    .line 22
    if-eqz v2, :cond_1

    .line 24
    move-object v2, v1

    .line 25
    check-cast v2, Landroid/widget/TextView;

    .line 27
    invoke-virtual {v2}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 30
    move-result-object v2

    .line 31
    if-eqz v2, :cond_1

    .line 33
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 36
    move-result v3

    .line 37
    if-lez v3, :cond_1

    .line 39
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    :cond_1
    instance-of v2, v1, Landroid/view/ViewGroup;

    .line 44
    if-eqz v2, :cond_2

    .line 46
    invoke-static {v1, p1}, Landroidx/core/app/y$q;->E(Landroid/view/View;Ljava/util/ArrayList;)V

    .line 49
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_3
    :goto_1
    return-void
.end method


# virtual methods
.method public b(Landroidx/core/app/u;)V
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/core/app/u;->a()Landroid/app/Notification$Builder;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {}, Landroidx/core/app/y$q$a;->a()Landroid/app/Notification$Style;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1, v0}, Landroid/app/Notification$Builder;->setStyle(Landroid/app/Notification$Style;)Landroid/app/Notification$Builder;

    .line 12
    return-void
.end method

.method public r()Z
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method protected t()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle"

    .line 3
    return-object v0
.end method

.method public v(Landroidx/core/app/u;)Landroid/widget/RemoteViews;
    .locals 0
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public w(Landroidx/core/app/u;)Landroid/widget/RemoteViews;
    .locals 0
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public x(Landroidx/core/app/u;)Landroid/widget/RemoteViews;
    .locals 0
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method
