.class public final synthetic Landroidx/camera/core/b1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"


# direct methods
.method public static synthetic a([Ljava/lang/Object;)Ljava/util/List;
    .locals 5

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    array-length v1, p0

    .line 4
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 7
    array-length v1, p0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_0

    .line 11
    aget-object v3, p0, v2

    .line 13
    const/4 v4, 0x1

    .line 14
    invoke-static {v3, v0, v3, v2, v4}, Landroidx/camera/core/g1;->a(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;II)I

    .line 17
    move-result v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method
