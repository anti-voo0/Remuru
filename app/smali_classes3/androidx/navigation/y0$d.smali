.class public final Landroidx/navigation/y0$d;
.super Landroidx/activity/f1;
.source "NavController.android.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/navigation/y0;-><init>(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "androidx/navigation/y0$d",
        "Landroidx/activity/f1;",
        "",
        "handleOnBackPressed",
        "()V",
        "navigation-runtime_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/navigation/y0;


# direct methods
.method constructor <init>(Landroidx/navigation/y0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/navigation/y0$d;->a:Landroidx/navigation/y0;

    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Landroidx/activity/f1;-><init>(Z)V

    .line 7
    return-void
.end method


# virtual methods
.method public handleOnBackPressed()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/y0$d;->a:Landroidx/navigation/y0;

    .line 3
    invoke-virtual {v0}, Landroidx/navigation/y0;->A0()Z

    .line 6
    return-void
.end method
