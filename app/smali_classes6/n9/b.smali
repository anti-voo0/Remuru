.class public final Ln9/b;
.super Ljava/lang/Object;
.source "ParentGetFreeTrialRemainHttpData.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ln9/b$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/sand/airdroidkid/common/freetrial/c;",
        "featureModule",
        "",
        "b",
        "(Lcom/sand/airdroidkid/common/freetrial/c;)Ljava/lang/String;",
        "",
        "feature",
        "a",
        "(I)Lcom/sand/airdroidkid/common/freetrial/c;",
        "common_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(I)Lcom/sand/airdroidkid/common/freetrial/c;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x19

    .line 3
    if-eq p0, v0, :cond_2

    .line 5
    const/16 v0, 0x1a

    .line 7
    if-eq p0, v0, :cond_1

    .line 9
    const/16 v0, 0x28

    .line 11
    if-eq p0, v0, :cond_0

    .line 13
    sget-object p0, Lcom/sand/airdroidkid/common/freetrial/c;->Other:Lcom/sand/airdroidkid/common/freetrial/c;

    .line 15
    return-object p0

    .line 16
    :cond_0
    sget-object p0, Lcom/sand/airdroidkid/common/freetrial/c;->ONE_WAY_LISTEN:Lcom/sand/airdroidkid/common/freetrial/c;

    .line 18
    return-object p0

    .line 19
    :cond_1
    sget-object p0, Lcom/sand/airdroidkid/common/freetrial/c;->SCREEN_MIRRORING:Lcom/sand/airdroidkid/common/freetrial/c;

    .line 21
    return-object p0

    .line 22
    :cond_2
    sget-object p0, Lcom/sand/airdroidkid/common/freetrial/c;->REMOTE_CAMERA:Lcom/sand/airdroidkid/common/freetrial/c;

    .line 24
    return-object p0
.end method

.method public static final b(Lcom/sand/airdroidkid/common/freetrial/c;)Ljava/lang/String;
    .locals 1
    .param p0    # Lcom/sand/airdroidkid/common/freetrial/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "featureModule"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Ln9/b$a;->a:[I

    .line 8
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 11
    move-result p0

    .line 12
    aget p0, v0, p0

    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p0, v0, :cond_3

    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p0, v0, :cond_2

    .line 20
    const/4 v0, 0x3

    .line 21
    if-eq p0, v0, :cond_1

    .line 23
    const/4 v0, 0x4

    .line 24
    if-eq p0, v0, :cond_0

    .line 26
    const-string p0, ""

    .line 28
    return-object p0

    .line 29
    :cond_0
    const-string p0, "location.refresh"

    .line 31
    return-object p0

    .line 32
    :cond_1
    const-string p0, "one_way_listen.real_time_connection"

    .line 34
    return-object p0

    .line 35
    :cond_2
    const-string p0, "screen_mirroring.real_time_connection"

    .line 37
    return-object p0

    .line 38
    :cond_3
    const-string p0, "remote_camera.real_time_connection"

    .line 40
    return-object p0
.end method
