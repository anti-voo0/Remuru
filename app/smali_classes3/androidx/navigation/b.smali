.class public final Landroidx/navigation/b;
.super Ljava/lang/Object;
.source "Activity.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "androidx/navigation/c"
    }
    d2 = {}
    k = 0x4
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Landroid/app/Activity;I)Landroidx/navigation/y0;
    .locals 0
    .param p0    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Landroidx/annotation/d0;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/navigation/c;->a(Landroid/app/Activity;I)Landroidx/navigation/y0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
