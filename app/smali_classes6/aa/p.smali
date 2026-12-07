.class public final Laa/p;
.super Ljava/lang/Object;
.source "SnapshotDataEntity.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Laa/o;",
        "Lcom/sand/airdroidkids/requests/response/KidUploadSnapshotHttpData$SnapshotData;",
        "a",
        "(Laa/o;)Lcom/sand/airdroidkids/requests/response/KidUploadSnapshotHttpData$SnapshotData;",
        "AirDroid_Kids_1.8.7.0_intlRelease"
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
.method public static final a(Laa/o;)Lcom/sand/airdroidkids/requests/response/KidUploadSnapshotHttpData$SnapshotData;
    .locals 12
    .param p0    # Laa/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v1, Lcom/sand/airdroidkids/requests/response/KidUploadSnapshotHttpData$SnapshotData;

    .line 8
    invoke-virtual {p0}, Laa/o;->o()I

    .line 11
    move-result v0

    .line 12
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {p0}, Laa/o;->q()I

    .line 19
    move-result v0

    .line 20
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {p0}, Laa/o;->k()Ljava/lang/Integer;

    .line 27
    move-result-object v4

    .line 28
    invoke-virtual {p0}, Laa/o;->p()I

    .line 31
    move-result v0

    .line 32
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    move-result-object v5

    .line 36
    invoke-virtual {p0}, Laa/o;->l()Ljava/lang/Integer;

    .line 39
    move-result-object v6

    .line 40
    invoke-virtual {p0}, Laa/o;->n()Ljava/lang/String;

    .line 43
    move-result-object v7

    .line 44
    invoke-virtual {p0}, Laa/o;->r()J

    .line 47
    move-result-wide v8

    .line 48
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 51
    move-result-object v9

    .line 52
    const/16 v10, 0x40

    .line 54
    const/4 v11, 0x0

    .line 55
    const/4 v8, 0x0

    .line 56
    invoke-direct/range {v1 .. v11}, Lcom/sand/airdroidkids/requests/response/KidUploadSnapshotHttpData$SnapshotData;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/sand/airdroidkids/requests/response/KidUploadSnapshotHttpData$SnapshotImage;Ljava/lang/Long;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 59
    return-object v1
.end method
