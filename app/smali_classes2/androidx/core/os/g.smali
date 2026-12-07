.class public final Landroidx/core/os/g;
.super Ljava/lang/Object;
.source "ConfigurationCompat.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/os/g$a;
    }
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

.method public static a(Landroid/content/res/Configuration;)Landroidx/core/os/p;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Landroidx/core/os/p;->o(Landroid/os/LocaleList;)Landroidx/core/os/p;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static b(Landroid/content/res/Configuration;Landroidx/core/os/p;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/core/os/g$a;->b(Landroid/content/res/Configuration;Landroidx/core/os/p;)V

    .line 4
    return-void
.end method
