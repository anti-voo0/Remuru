.class public final synthetic Landroidx/camera/core/g1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"


# direct methods
.method public static a(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;II)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 7
    add-int/2addr p3, p4

    .line 8
    return p3
.end method
