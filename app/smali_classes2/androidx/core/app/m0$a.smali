.class Landroidx/core/app/m0$a;
.super Ljava/lang/Object;
.source "RemoteInput.java"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x14
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/app/m0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static a(Ljava/lang/Object;Landroid/content/Intent;Landroid/os/Bundle;)V
    .locals 0

    .prologue
    .line 1
    check-cast p0, [Landroid/app/RemoteInput;

    .line 3
    invoke-static {p0, p1, p2}, Landroid/app/RemoteInput;->addResultsToIntent([Landroid/app/RemoteInput;Landroid/content/Intent;Landroid/os/Bundle;)V

    .line 6
    return-void
.end method

.method public static b(Landroidx/core/app/m0;)Landroid/app/RemoteInput;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroid/app/RemoteInput$Builder;

    .line 3
    invoke-virtual {p0}, Landroidx/core/app/m0;->o()Ljava/lang/String;

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroid/app/RemoteInput$Builder;-><init>(Ljava/lang/String;)V

    .line 10
    invoke-virtual {p0}, Landroidx/core/app/m0;->n()Ljava/lang/CharSequence;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Landroid/app/RemoteInput$Builder;->setLabel(Ljava/lang/CharSequence;)Landroid/app/RemoteInput$Builder;

    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0}, Landroidx/core/app/m0;->h()[Ljava/lang/CharSequence;

    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Landroid/app/RemoteInput$Builder;->setChoices([Ljava/lang/CharSequence;)Landroid/app/RemoteInput$Builder;

    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0}, Landroidx/core/app/m0;->f()Z

    .line 29
    move-result v1

    .line 30
    invoke-virtual {v0, v1}, Landroid/app/RemoteInput$Builder;->setAllowFreeFormInput(Z)Landroid/app/RemoteInput$Builder;

    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p0}, Landroidx/core/app/m0;->m()Landroid/os/Bundle;

    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, Landroid/app/RemoteInput$Builder;->addExtras(Landroid/os/Bundle;)Landroid/app/RemoteInput$Builder;

    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {p0}, Landroidx/core/app/m0;->g()Ljava/util/Set;

    .line 45
    move-result-object v1

    .line 46
    if-eqz v1, :cond_0

    .line 48
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 51
    move-result-object v1

    .line 52
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_0

    .line 58
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    move-result-object v2

    .line 62
    check-cast v2, Ljava/lang/String;

    .line 64
    const/4 v3, 0x1

    .line 65
    invoke-virtual {v0, v2, v3}, Landroid/app/RemoteInput$Builder;->setAllowDataType(Ljava/lang/String;Z)Landroid/app/RemoteInput$Builder;

    .line 68
    goto :goto_0

    .line 69
    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 71
    const/16 v2, 0x1d

    .line 73
    if-lt v1, v2, :cond_1

    .line 75
    invoke-virtual {p0}, Landroidx/core/app/m0;->k()I

    .line 78
    move-result p0

    .line 79
    invoke-static {v0, p0}, Landroidx/core/app/m0$d;->b(Landroid/app/RemoteInput$Builder;I)Landroid/app/RemoteInput$Builder;

    .line 82
    :cond_1
    invoke-virtual {v0}, Landroid/app/RemoteInput$Builder;->build()Landroid/app/RemoteInput;

    .line 85
    move-result-object p0

    .line 86
    return-object p0
.end method

.method static c(Ljava/lang/Object;)Landroidx/core/app/m0;
    .locals 4

    .prologue
    .line 1
    check-cast p0, Landroid/app/RemoteInput;

    .line 3
    new-instance v0, Landroidx/core/app/m0$e;

    .line 5
    invoke-virtual {p0}, Landroid/app/RemoteInput;->getResultKey()Ljava/lang/String;

    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, Landroidx/core/app/m0$e;-><init>(Ljava/lang/String;)V

    .line 12
    invoke-virtual {p0}, Landroid/app/RemoteInput;->getLabel()Ljava/lang/CharSequence;

    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Landroidx/core/app/m0$e;->h(Ljava/lang/CharSequence;)Landroidx/core/app/m0$e;

    .line 19
    invoke-virtual {p0}, Landroid/app/RemoteInput;->getChoices()[Ljava/lang/CharSequence;

    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Landroidx/core/app/m0$e;->f([Ljava/lang/CharSequence;)Landroidx/core/app/m0$e;

    .line 26
    invoke-virtual {p0}, Landroid/app/RemoteInput;->getAllowFreeFormInput()Z

    .line 29
    move-result v1

    .line 30
    invoke-virtual {v0, v1}, Landroidx/core/app/m0$e;->e(Z)Landroidx/core/app/m0$e;

    .line 33
    invoke-virtual {p0}, Landroid/app/RemoteInput;->getExtras()Landroid/os/Bundle;

    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Landroidx/core/app/m0$e;->a(Landroid/os/Bundle;)Landroidx/core/app/m0$e;

    .line 40
    invoke-virtual {p0}, Landroid/app/RemoteInput;->getAllowedDataTypes()Ljava/util/Set;

    .line 43
    move-result-object v1

    .line 44
    if-eqz v1, :cond_0

    .line 46
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 49
    move-result-object v1

    .line 50
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_0

    .line 56
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    move-result-object v2

    .line 60
    check-cast v2, Ljava/lang/String;

    .line 62
    const/4 v3, 0x1

    .line 63
    invoke-virtual {v0, v2, v3}, Landroidx/core/app/m0$e;->d(Ljava/lang/String;Z)Landroidx/core/app/m0$e;

    .line 66
    goto :goto_0

    .line 67
    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 69
    const/16 v2, 0x1d

    .line 71
    if-lt v1, v2, :cond_1

    .line 73
    invoke-static {p0}, Landroidx/core/app/m0$d;->a(Ljava/lang/Object;)I

    .line 76
    move-result p0

    .line 77
    invoke-virtual {v0, p0}, Landroidx/core/app/m0$e;->g(I)Landroidx/core/app/m0$e;

    .line 80
    :cond_1
    invoke-virtual {v0}, Landroidx/core/app/m0$e;->b()Landroidx/core/app/m0;

    .line 83
    move-result-object p0

    .line 84
    return-object p0
.end method

.method static d(Landroid/content/Intent;)Landroid/os/Bundle;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroid/app/RemoteInput;->getResultsFromIntent(Landroid/content/Intent;)Landroid/os/Bundle;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
